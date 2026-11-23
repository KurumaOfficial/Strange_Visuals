package me.mioclient.portable;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.Color;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.MethodType;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class NativeBridge {
    private static final String CORE = "me.mioclient.MioClient";
    private static final String SETTING = "me.mioclient.MioType0042";
    private static final String COMPARATOR = "me.mioclient.MioEnum0731";
    private static final String PARENT = "m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM";
    private static final String FOLDER = "m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt";
    private static final String EXPANDABLE = "m$$Adtz1J125PDDlvAVLHhEOhj87ReClOarM6v31DYFrq2CHdICDSXqn0YoXVJYAKzEvs5AFH8rKovUKLNdjDsLZYb1suAWFq8eI";
    private static final String UNIT = "m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA";
    private static final Map<String, JsonObject> SETTINGS = settings();
    private static final Map<String, JsonObject> REGISTRIES = registries();
    private static final Map<Class<?>, Object> EARLY_MODULES = new HashMap<>();
    private static boolean servicesReady;
    private static boolean servicesStarting;

    private NativeBridge() { }

    public static synchronized Object module(Class<?> requested) {
        Object existing = EARLY_MODULES.get(requested);
        if (existing != null) return existing;
        boolean registered = REGISTRIES.values().stream().flatMap(r -> r.getAsJsonArray("entries").asList().stream())
                .anyMatch(e -> e.getAsJsonObject().get("type").getAsString().replace('/', '.').equals(requested.getName()));
        if (!registered) throw new IllegalArgumentException("Unregistered client module: " + requested.getName());
        try {
            Constructor<?> constructor = requested.getDeclaredConstructor();
            constructor.setAccessible(true);
            Object created = constructor.newInstance();
            EARLY_MODULES.put(requested, created);
            return created;
        } catch (ReflectiveOperationException exception) {
            throw failure("Cannot initialize early client module " + requested.getName(), exception);
        }
    }

    private static JsonArray json(String name) {
        try (InputStream input = NativeBridge.class.getResourceAsStream("/" + name)) {
            if (input == null) throw new IllegalStateException("Missing client definitions: " + name);
            return JsonParser.parseReader(new InputStreamReader(input, StandardCharsets.UTF_8)).getAsJsonArray();
        } catch (java.io.IOException exception) {
            throw new IllegalStateException("Cannot read client definitions: " + name, exception);
        }
    }

    private static Map<String, JsonObject> settings() {
        Map<String, JsonObject> result = new HashMap<>();
        for (JsonElement element : json("mio-settings.json")) {
            JsonObject row = element.getAsJsonObject();
            if (!row.get("owner").isJsonNull()) result.put(row.get("owner").getAsString().replace('/', '.'), row);
        }
        return Map.copyOf(result);
    }

    private static Map<String, JsonObject> registries() {
        Map<String, JsonObject> result = new HashMap<>();
        for (JsonElement element : json("mio-registries.json")) {
            JsonObject row = element.getAsJsonObject();
            result.put(row.get("manager").getAsString().replace('/', '.'), row);
        }
        return Map.copyOf(result);
    }

    private static Class<?> type(String name, ClassLoader loader) throws ClassNotFoundException {
        return Class.forName(name.replace('/', '.'), true, loader);
    }

    private static Field field(Class<?> owner, String name) throws NoSuchFieldException {
        for (Class<?> current = owner; current != null; current = current.getSuperclass()) {
            try {
                Field result = current.getDeclaredField(name);
                result.setAccessible(true);
                return result;
            } catch (NoSuchFieldException ignored) { }
        }
        throw new NoSuchFieldException(owner.getName() + "." + name);
    }

    private static Method method(Class<?> owner, String name, Class<?>... parameters) throws NoSuchMethodException {
        for (Class<?> current = owner; current != null; current = current.getSuperclass()) {
            try {
                Method result = current.getDeclaredMethod(name, parameters);
                result.setAccessible(true);
                return result;
            } catch (NoSuchMethodException ignored) { }
        }
        throw new NoSuchMethodException(owner.getName() + "." + name);
    }

    private static Object invoke(Object receiver, String name, Class<?>[] parameters, Object[] arguments) throws ReflectiveOperationException {
        return method(receiver.getClass(), name, parameters).invoke(receiver, arguments);
    }

    private static Object staticField(JsonObject definition, ClassLoader loader) throws ReflectiveOperationException {
        Class<?> owner = type(definition.get("owner").getAsString(), loader);
        Field member = field(owner, definition.get("field").getAsString());
        if (definition.has("descriptor") && !member.getType().descriptorString().equals(definition.get("descriptor").getAsString())) {
            throw new NoSuchFieldException("Client registry field type changed: " + member.getName());
        }
        return member.get(null);
    }

    public static void initializeSettings(Object module) {
        try {
            JsonObject definition = null;
            for (Class<?> current = module.getClass(); current != null; current = current.getSuperclass()) {
                definition = SETTINGS.get(current.getName());
                if (definition != null) break;
            }
            if (definition == null) throw new IllegalStateException("Missing settings schema for " + module.getClass().getName());
            ClassLoader loader = module.getClass().getClassLoader();
            List<JsonObject> properties = new ArrayList<>();
            List<Object> created = new ArrayList<>();
            for (JsonElement element : definition.getAsJsonArray("settings")) {
                JsonObject p = element.getAsJsonObject().getAsJsonObject("properties");
                Object setting = createSetting(module, p, loader);
                field(module.getClass(), p.get("1").getAsString()).set(module, setting);
                if (p.has("32") && p.get("32").getAsBoolean()) invoke(setting, FOLDER, new Class<?>[0], new Object[0]);
                if (p.has("34") && p.get("34").getAsBoolean()) invoke(setting, EXPANDABLE, new Class<?>[0], new Object[0]);
                if (p.has("35")) invoke(setting, UNIT, new Class<?>[]{String.class}, new Object[]{p.get("35").getAsString()});
                if (p.has("17")) {
                    JsonObject replacement = p.getAsJsonObject("17");
                    Class<?> comparator = type(COMPARATOR, loader);
                    int index = replacement.get("value").getAsInt() - 1;
                    Object[] values = comparator.getEnumConstants();
                    if (index < 0 || index >= values.length) throw new IllegalStateException("Invalid setting replacement mode");
                    invoke(setting, PARENT, new Class<?>[]{String.class, comparator}, new Object[]{replacement.get("label").getAsString(), values[index]});
                }
                properties.add(p);
                created.add(setting);
            }
            Class<?> settingType = type(SETTING, loader);
            for (int i = 0; i < created.size(); i++) {
                JsonObject p = properties.get(i);
                if (p.has("33")) {
                    JsonArray names = p.getAsJsonArray("33");
                    Object parents = Array.newInstance(settingType, names.size());
                    for (int j = 0; j < names.size(); j++) {
                        Object parent = field(module.getClass(), names.get(j).getAsString()).get(module);
                        if (parent == null) throw new IllegalStateException("Setting dependency has not been created");
                        Array.set(parents, j, parent);
                    }
                    invoke(created.get(i), PARENT, new Class<?>[]{parents.getClass()}, new Object[]{parents});
                }
                invoke(module, "register", new Class<?>[]{Object.class}, new Object[]{created.get(i)});
            }
        } catch (ReflectiveOperationException exception) {
            throw failure("Cannot initialize settings for " + module.getClass().getName(), exception);
        }
    }

    private static Object createSetting(Object module, JsonObject p, ClassLoader loader) throws ReflectiveOperationException {
        Class<?>[] parameters = MethodType.fromMethodDescriptorString(p.get("36").getAsString(), loader).parameterArray();
        List<Object> arguments = new ArrayList<>();
        arguments.add(p.get("2").getAsString());
        switch (p.get("38").getAsInt()) {
            case 1 -> arguments.add(field(type(p.get("4").getAsString(), loader), p.get("5").getAsString()).get(null));
            case 2 -> arguments.add(new Color(p.get("7").getAsInt(), true));
            case 3 -> {
                if (p.has("8")) {
                    arguments.add(Integer.valueOf(p.get("8").getAsInt()));
                    arguments.add(Integer.valueOf(p.get("9").getAsInt()));
                    arguments.add(Integer.valueOf(p.get("10").getAsInt()));
                } else if (p.has("11")) {
                    arguments.add(Float.valueOf(p.get("11").getAsFloat()));
                    arguments.add(Float.valueOf(p.get("12").getAsFloat()));
                    arguments.add(Float.valueOf(p.get("13").getAsFloat()));
                } else {
                    arguments.add(Double.valueOf(p.get("14").getAsDouble()));
                    arguments.add(Double.valueOf(p.get("15").getAsDouble()));
                    arguments.add(Double.valueOf(p.get("16").getAsDouble()));
                }
            }
            case 4 -> arguments.add(Boolean.valueOf(p.get("6").getAsBoolean()));
            case 5 -> arguments.add(p.get("30").getAsString());
            case 6 -> {
                Object value = field(type(p.get("18").getAsString(), loader), p.get("19").getAsString()).get(null);
                if (!parameters[1].isInstance(value)) {
                    List<Method> getters = java.util.Arrays.stream(value.getClass().getDeclaredMethods())
                            .filter(m -> !java.lang.reflect.Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == 0 && parameters[1].isAssignableFrom(m.getReturnType())).toList();
                    if (getters.size() != 1) throw new IllegalStateException("Ambiguous custom setting default conversion");
                    getters.getFirst().setAccessible(true);
                    value = getters.getFirst().invoke(value);
                }
                arguments.add(value);
            }
            case 7 -> {
                JsonObject registry = p.getAsJsonObject("20");
                arguments.add(staticField(registry, loader));
                JsonArray defaults = registry.getAsJsonArray("defaults");
                Object array = Array.newInstance(type(registry.get("element").getAsString(), loader), defaults.size());
                for (int i = 0; i < defaults.size(); i++) Array.set(array, i, staticField(defaults.get(i).getAsJsonObject(), loader));
                arguments.add(array);
            }
            case 8 -> {
                JsonArray defaults = p.getAsJsonArray("21");
                String[] array = new String[defaults.size()];
                for (int i = 0; i < array.length; i++) array[i] = defaults.get(i).getAsString();
                arguments.add(array);
            }
            default -> throw new IllegalStateException("Unknown setting constructor kind");
        }
        if (p.has("39")) {
            Class<?> predicate = type(p.get("39").getAsString(), loader);
            Constructor<?>[] constructors = predicate.getDeclaredConstructors();
            if (constructors.length != 1 || constructors[0].getParameterCount() != 1 || !constructors[0].getParameterTypes()[0].isInstance(module)) {
                throw new IllegalStateException("Unexpected setting predicate constructor: " + predicate.getName());
            }
            constructors[0].setAccessible(true);
            arguments.add(constructors[0].newInstance(module));
        }
        Class<?> owner = type(p.get("37").getAsString(), loader);
        Constructor<?> constructor = owner.getDeclaredConstructor(parameters);
        constructor.setAccessible(true);
        return constructor.newInstance(arguments.toArray());
    }

    public static void initializeRegistry(Object manager) {
        try {
            JsonObject definition = REGISTRIES.get(manager.getClass().getName());
            if (definition == null) throw new IllegalStateException("Unknown client registry: " + manager.getClass().getName());
            ClassLoader loader = manager.getClass().getClassLoader();
            field(type(definition.get("root_owner").getAsString(), loader), definition.get("root_field").getAsString()).set(null, manager);
            for (JsonElement element : definition.getAsJsonArray("entries")) {
                JsonObject entry = element.getAsJsonObject();
                String name = entry.get("type").getAsString();
                if (Boolean.getBoolean("mioclient.portable.skipBaritone") && name.equals("me/mioclient/BaritoneModule")) {
                    System.err.println("[Mio] Baritone settings integration is disabled for this launch.");
                    continue;
                }
                Class<?> owner = type(name, loader);
                Object instance;
                if (entry.has("enum_argument")) {
                    JsonObject enumArgument = entry.getAsJsonObject("enum_argument");
                    Class<?> enumType = type(enumArgument.get("type").getAsString(), loader);
                    Object constant = null;
                    for (Object value : enumType.getEnumConstants()) {
                        if (((Enum<?>) value).name().equals(enumArgument.get("name").getAsString())) constant = value;
                    }
                    if (constant == null) throw new IllegalStateException("Registry enum argument was not found");
                    Constructor<?> constructor = owner.getDeclaredConstructor(enumType);
                    constructor.setAccessible(true);
                    instance = constructor.newInstance(constant);
                } else {
                    Constructor<?> constructor = owner.getDeclaredConstructor();
                    constructor.setAccessible(true);
                    instance = EARLY_MODULES.get(owner);
                    if (instance == null) {
                        instance = constructor.newInstance();
                        EARLY_MODULES.put(owner, instance);
                    }
                }
                invoke(manager, "register", new Class<?>[]{Object.class}, new Object[]{instance});
            }
        } catch (ReflectiveOperationException exception) {
            throw failure("Cannot initialize client registry " + manager.getClass().getName(), exception);
        }
    }

    public static synchronized void initializeServices() {
        if (servicesReady || servicesStarting) return;
        servicesStarting = true;
        try {
            Class<?> core = type(CORE, NativeBridge.class.getClassLoader());
            method(core, "m$$FVjvCVigxplZM029dF6MocfhIWCW6OL2kyofnmGSjVSOkHHPmGm9hHunU0tXSm3Yi6kB743uDAjsxOXj8QvjGEMPXqQwwAZHL", int.class).invoke(null, 0);
            servicesReady = true;
        } catch (ReflectiveOperationException exception) {
            throw failure("Cannot initialize client services", exception);
        } finally {
            servicesStarting = false;
        }
    }

    public static void startClient() {
        initializeServices();
        try {
            Class<?> core = type(CORE, NativeBridge.class.getClassLoader());
            method(core, "m$$nopytHfvE3OP7MwXNs9YhLcyp5TQoKVXPlADeR2du79mYDvpDpUk60oAgKsgNtQThCPRuGcW4Arso1A1HtjrkgdLnNbddZuoV").invoke(null);
            System.err.println("[Mio] Client initialization completed.");
        } catch (ReflectiveOperationException exception) {
            throw failure("Cannot start Mio client", exception);
        }
    }

    private static IllegalStateException failure(String message, ReflectiveOperationException exception) {
        Throwable cause = exception instanceof InvocationTargetException invocation ? invocation.getCause() : exception;
        cause.printStackTrace(System.err);
        return new IllegalStateException(message, cause);
    }
}

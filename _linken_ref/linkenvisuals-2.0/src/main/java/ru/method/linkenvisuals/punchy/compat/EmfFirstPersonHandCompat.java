package ru.method.linkenvisuals.punchy.compat;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import ru.method.linkenvisuals.punchy.platform.Services;

public final class EmfFirstPersonHandCompat {
  private static final String EMF_MOD_ID = "entity_model_features";
  private static final String EMF_SHORT_MOD_ID = "emf";
  private static final String ETF_MOD_ID = "entity_texture_features";
  private static final String ETF_SHORT_MOD_ID = "etf";
  private static final String CONTEXT_CLASS = "traben.entity_model_features.models.animation.EMFAnimationEntityContext";
  private static final String EMF_STATE_CLASS = "traben.entity_model_features.models.animation.state.EMFEntityRenderState";
  private static final String ETF_ENTITY_CLASS = "traben.entity_texture_features.utils.ETFEntity";
  private static final String ETF_STATE_CLASS = "traben.entity_texture_features.features.state.ETFEntityRenderState";
  private static boolean checked;
  private static Field firstPersonHandField;
  private static Method setCurrentEntityIterationMethod;
  private static Method resetMethod;
  private static Method etfForEntityMethod;

  private EmfFirstPersonHandCompat() {
  }

  public static EmfFirstPersonHandCompat.Scope enter(Object player) {
    Field field = getField();
    if (field == null) {
      return EmfFirstPersonHandCompat.Scope.NOOP;
    } else {
      try {
        boolean previous = field.getBoolean(null);
        setPlayerContext(player);
        field.setBoolean(null, true);
        return new EmfFirstPersonHandCompat.Scope(field, previous);
      } catch (Throwable var3) {
        return EmfFirstPersonHandCompat.Scope.NOOP;
      }
    }
  }

  private static Field getField() {
    if (checked) {
      return firstPersonHandField;
    } else {
      checked = true;
      if (Services.PLATFORM != null && (Services.PLATFORM.isModLoaded("entity_model_features") || Services.PLATFORM.isModLoaded("emf"))) {
        try {
          Class<?> context = Class.forName("traben.entity_model_features.models.animation.EMFAnimationEntityContext");
          Field field = context.getField("isFirstPersonHand");
          if (field.getType() == boolean.class) {
            firstPersonHandField = field;
          }

          resetMethod = context.getMethod("reset");
          Class<?> emfState = Class.forName("traben.entity_model_features.models.animation.state.EMFEntityRenderState");
          setCurrentEntityIterationMethod = context.getMethod("setCurrentEntityIteration", emfState);
          if (Services.PLATFORM.isModLoaded("entity_texture_features") || Services.PLATFORM.isModLoaded("etf")) {
            Class<?> etfEntity = Class.forName("traben.entity_texture_features.utils.ETFEntity");
            Class<?> etfState = Class.forName("traben.entity_texture_features.features.state.ETFEntityRenderState");
            etfForEntityMethod = etfState.getMethod("forEntity", etfEntity);
          }
        } catch (Throwable var5) {
          firstPersonHandField = null;
          setCurrentEntityIterationMethod = null;
          resetMethod = null;
          etfForEntityMethod = null;
        }

        return firstPersonHandField;
      } else {
        return null;
      }
    }
  }

  private static void setPlayerContext(Object player) {
    if (player != null && setCurrentEntityIterationMethod != null && etfForEntityMethod != null) {
      try {
        Object state = etfForEntityMethod.invoke(null, player);
        if (state != null) {
          setCurrentEntityIterationMethod.invoke(null, state);
        }
      } catch (Throwable var2) {
      }
    }
  }

  private static void resetContext() {
    if (resetMethod != null) {
      try {
        resetMethod.invoke(null);
      } catch (Throwable var1) {
      }
    }
  }

  public static final class Scope implements AutoCloseable {
    private static final EmfFirstPersonHandCompat.Scope NOOP = new EmfFirstPersonHandCompat.Scope(null, false);
    private final Field field;
    private final boolean previous;

    private Scope(Field field, boolean previous) {
      this.field = field;
      this.previous = previous;
    }

    @Override
    public void close() {
      if (this.field != null) {
        try {
          this.field.setBoolean(null, this.previous);
        } catch (Throwable var2) {
        }

        EmfFirstPersonHandCompat.resetContext();
      }
    }
  }
}

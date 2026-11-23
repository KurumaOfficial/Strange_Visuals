package kotakbaz.rain.config;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;

import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.ui.inventory.InventoryPreset;
import kotakbaz.rain.ui.inventory.InventorySnapshot;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.text.StringsKt;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.io.Closeable;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public final class LocalConfigStorage {
    private static final int ITEM_COUNT = 41;
    @NotNull private static final String EXTENSION = ".nbt";
    private static final int VERSION = 1;
    private static final long MAX_NBT_SIZE = 16777216L;
    @NotNull public static final LocalConfigStorage INSTANCE;
    private static final Codec<List<ItemStack>> itemsCodec;
    private static final Path directory;

    public final boolean delete(@NotNull UUID var1) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Path var2 = this.file(var1);
        LocalConfigStorage var3 = this;

        Object var4;
        try {
            var4 = var3;
            boolean var5 = false;
            var4 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            Files.deleteIfExists(var2));
        } catch (Throwable var7) {
            var4 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var7));
        }

        Object var8 = var4;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var8);
        if (var10000 != null) {
            var4 = var10000;
            Throwable var11 = (Throwable) var4;
            boolean var6 = false;
            INSTANCE.report("delete", var2, var11);
        }

        return InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var8);
    }

    private final NbtCompound encode(InventoryPreset var1, WrapperLookup var2) {
        try {

            NbtCompound var3 = new NbtCompound();
            RegistryOps var10000 = var2.getOps((DynamicOps) NbtOps.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var10000, "createSerializationContext(...)");
            RegistryOps var4 = var10000;
            InventorySnapshot var6 = var1.getSnapshot();
            boolean var7 = false;
            List var5 =
                    CollectionsKt.plus(
                            (Collection)
                                    CollectionsKt.plus(
                                            (Collection)
                                                    CollectionsKt.plus(
                                                            (Collection) var6.getArmor(),
                                                            var6.getOffhand()),
                                            (Iterable) var6.getInventory()),
                            (Iterable) var6.getHotbar());
            var3.putInt("version", 1);
            var3.putString("name", var1.getName());
            var3.putLong("createdAt", var1.getCreatedAt());
            var3.put(
                    "items",
                    (NbtElement)
                            itemsCodec
                                    .encodeStart((DynamicOps) var4, var5)
                                    .getOrThrow(
                                            (java.util.function.Function<
                                                            String, IllegalArgumentException>)
                                                    IllegalArgumentException::new));
            return var3;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final void writeAtomically(NbtCompound var1, Path var2) {
        try {

            Path var3 = var2.resolveSibling(var2.getFileName() + ".tmp");

            try {
                NbtIo.writeCompressed(var1, var3);

                try {
                    CopyOption[] var11 =
                            new CopyOption[] {
                                StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING
                            };
                    Path var12 = Files.move(var3, var2, var11);
                } catch (AtomicMoveNotSupportedException var9) {
                    CopyOption[] var6 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
                    Path var4 = Files.move(var3, var2, var6);
                }
            } finally {
                Files.deleteIfExists(var3);
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final Path file(UUID var1) {
        Path var10000 = directory.resolve(var1 + ".nbt");
        Intrinsics.checkNotNullExpressionValue(var10000, "resolve(...)");
        return var10000;
    }

    private final List<InventoryPreset> readAll(WrapperLookup var1) {
        try {

            List var2 = (List) (new ArrayList());
            Files.createDirectories(directory);
            var var3 = (Closeable & DirectoryStream) Files.newDirectoryStream(directory, "*.nbt");
            Throwable var4 = null;

            try {
                DirectoryStream var5 = (DirectoryStream) var3;
                boolean var6 = false;
                Intrinsics.checkNotNull(var5);
                Iterable var7 = (Iterable) var5;
                boolean var8 = false;

                for (Object var10 : var7) {
                    Path var11 = (Path) var10;
                    boolean var12 = false;
                    LocalConfigStorage var13 = INSTANCE;

                    Object var14;
                    try {
                        var14 = var13;
                        boolean var15 = false;
                        Intrinsics.checkNotNull(var11);
                        var14 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ((LocalConfigStorage) var14).read(var11, var1));
                    } catch (Throwable var20) {
                        var14 =
                                InlineResult.constructor_impl /* $VF was: constructor-impl */(
                                        ResultKt.createFailure(var20));
                    }

                    Object var35 = var14;
                    if (InlineResult.isSuccess_impl /* $VF was: isSuccess-impl */(var35)) {
                        InventoryPreset var38 = (InventoryPreset) var35;
                        boolean var40 = false;
                        var2.add(var38);
                    }

                    var35 = var35;
                    Throwable var10000 =
                            InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(
                                    var35);
                    if (var10000 != null) {
                        Throwable var39 = var10000;
                        Throwable var41 = var39;
                        boolean var16 = false;
                        LocalConfigStorage var42 = INSTANCE;
                        String var10001 = "load";
                        Intrinsics.checkNotNull(var11);
                        var42.report(var10001, var11, var41);
                    }
                }

                Unit var27 = Unit.INSTANCE;
            } catch (Throwable var21) {
                var4 = var21;
                throw var21;
            } finally {
                CloseableKt.closeFinally(var3, var4);
            }

            Iterable var23 = (Iterable) var2;
            boolean var25 = false;
            Iterable var24 =
                    (Iterable)
                            CollectionsKt.sortedWith(
                                    var23, new LocalConfigStorageReadAllComparator());
            boolean var26 = false;
            HashSet var28 = new HashSet();
            ArrayList var29 = new ArrayList();

            for (Object var31 : var24) {
                InventoryPreset var32 = (InventoryPreset) var31;
                boolean var34 = false;
                String var43 = var32.getName().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(var43, "toLowerCase(...)");
                String var33 = var43;
                if (var28.add(var33)) {
                    var29.add(var31);
                }
            }

            return (List<InventoryPreset>) var29;

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private final void report(String var1, Path var2, Throwable var3) {
        System.err.println(var1 + var2.getFileName() + var3.getMessage());
    }

    @Nullable
    public final InventoryPreset save(
            @NotNull String var1, @NotNull InventorySnapshot var2, @NotNull WrapperLookup var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "snapshot");
        Intrinsics.checkNotNullParameter(var3, "registries");
        UUID var10002 = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(var10002, "randomUUID(...)");
        InventoryPreset var4 =
                new InventoryPreset(var10002, var1, var2.deepCopy(), System.currentTimeMillis());
        Path var5 = this.file(var4.getId());
        LocalConfigStorage var6 = this;

        Object var7;
        try {
            var7 = var6;
            boolean var8 = false;
            Files.createDirectories(directory);
            ((LocalConfigStorage) var7)
                    .writeAtomically(((LocalConfigStorage) var7).encode(var4, var3), var5);
            var7 = InlineResult.constructor_impl /* $VF was: constructor-impl */(var4);
        } catch (Throwable var10) {
            var7 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var10));
        }

        Object var11 = var7;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var11);
        if (var10000 != null) {
            Throwable var14 = var10000;
            Throwable var15 = var14;
            boolean var9 = false;
            INSTANCE.report("save", var5, var15);
        }

        var11 = var11;
        return (InventoryPreset)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var11) ? null : var11);
    }

    @NotNull
    public final List<InventoryPreset> loadAll(@NotNull WrapperLookup var1) {
        Intrinsics.checkNotNullParameter(var1, "registries");
        LocalConfigStorage var2 = this;

        Object var3;
        try {
            var3 = var2;
            boolean var4 = false;
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ((LocalConfigStorage) var3).readAll(var1));
        } catch (Throwable var6) {
            var3 =
                    InlineResult.constructor_impl /* $VF was: constructor-impl */(
                            ResultKt.createFailure(var6));
        }

        Object var7 = var3;
        Throwable var10000 =
                InlineResult.exceptionOrNull_impl /* $VF was: exceptionOrNull-impl */(var7);
        if (var10000 != null) {
            Throwable var10 = var10000;
            Throwable var12 = var10;
            boolean var5 = false;
            LocalConfigStorage var13 = INSTANCE;
            String var10001 = "open";
            Path var10002 = directory;
            Intrinsics.checkNotNullExpressionValue(directory, "directory");
            var13.report(var10001, var10002, var12);
        }

        var7 = var7;
        List var11 = CollectionsKt.emptyList();
        return (List<InventoryPreset>)
                (InlineResult.isFailure_impl /* $VF was: isFailure-impl */(var7) ? var11 : var7);
    }

    private final InventoryPreset read(Path var1, WrapperLookup var2) {
        try {

            UUID var3 =
                    UUID.fromString(
                            StringsKt.removeSuffix(
                                    var1.getFileName().toString(), (CharSequence) ".nbt"));
            NbtCompound var10000 = NbtIo.readCompressed(var1, NbtSizeTracker.of(16777216L));
            Intrinsics.checkNotNullExpressionValue(var10000, "readCompressed(...)");
            NbtCompound var4 = var10000;
            if (var4.getInt("version", 0) != 1) {
                boolean var11 = false;
                String var12 = "Unsupported inventory version";
                throw new IllegalArgumentException(var12.toString());
            } else {
                String var17 = var4.getString("name", "");
                Intrinsics.checkNotNullExpressionValue(var17, "getStringOr(...)");
                String var5 = StringsKt.trim((CharSequence) var17).toString();
                if (((CharSequence) var5).length() <= 0) {
                    boolean var13 = false;
                    String var14 = "Inventory name is empty";
                    throw new IllegalArgumentException(var14.toString());
                } else {
                    RegistryOps var18 = var2.getOps((DynamicOps) NbtOps.INSTANCE);
                    Intrinsics.checkNotNullExpressionValue(
                            var18, "createSerializationContext(...)");
                    RegistryOps var6 = var18;
                    NbtElement var19 = var4.get("items");
                    if (var19 == null) {
                        boolean var9 = false;
                        String var15 = "Inventory items are missing";
                        throw new IllegalArgumentException(var15.toString());
                    } else {
                        NbtElement var7 = var19;
                        List var8 =
                                (List)
                                        itemsCodec
                                                .parse((DynamicOps) var6, var7)
                                                .getOrThrow(
                                                        (java.util.function.Function<
                                                                        String,
                                                                        IllegalArgumentException>)
                                                                IllegalArgumentException::new);
                        if (var8.size() != 41) {
                            boolean var10 = false;
                            String var16 = var8.size() + "";
                            throw new IllegalArgumentException(var16.toString());
                        } else {
                            Intrinsics.checkNotNull(var3);
                            Intrinsics.checkNotNull(var8);
                            return new InventoryPreset(
                                    var3,
                                    var5,
                                    this.snapshot(var8),
                                    var4.getLong(
                                            "createdAt",
                                            Files.getLastModifiedTime(var1).toMillis()));
                        }
                    }
                }
            }

        } catch (Throwable rainUncheckedException) {
            throw kotakbaz.rain.compat.Unchecked.rethrow(rainUncheckedException);
        }
    }

    private LocalConfigStorage() {}

    private final InventorySnapshot snapshot(List<ItemStack> var1) {
        IntRef var2 = new IntRef();
        List var3 = snapshot$take(var1, var2, 4);
        int var5 = var2.element++;
        ItemStack var10000 = ((ItemStack) var1.get(var5)).copy();
        Intrinsics.checkNotNullExpressionValue(var10000, "copy(...)");
        ItemStack var4 = var10000;
        return new InventorySnapshot(
                var3, var4, snapshot$take(var1, var2, 27), snapshot$take(var1, var2, 9));
    }

    private static final List<ItemStack> snapshot$take(
            List<ItemStack> var0, IntRef var1, int var2) {
        ArrayList var3 = new ArrayList(var2);

        for (int var4 = 0; var4 < var2; var4++) {
            ArrayList var9 = var3;
            boolean var7 = false;
            int var8 = var1.element++;
            var9.add(((ItemStack) var0.get(var8)).copy());
        }

        return (List<ItemStack>) var3;
    }

    static {
        INSTANCE = new LocalConfigStorage();
        itemsCodec = ItemStack.OPTIONAL_CODEC.listOf();
        directory =
                FabricLoader.getInstance()
                        .getGameDir()
                        .resolve("rain")
                        .resolve("inventories")
                        .normalize();
    }
}

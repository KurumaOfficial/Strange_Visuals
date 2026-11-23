package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.render.layer.RainRenderLayers;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SequencedMap;

public final class HitParticlesModuleParticleRenderResources implements AutoCloseable {
    @NotNull private final RenderLayer[] layers;
    @NotNull private final LinkedHashMap<RenderLayer, BufferAllocator> layerBuffers;
    @NotNull private final BufferAllocator fallbackBuffer;
    @NotNull private final Immediate consumers;

    @NotNull
    public final Immediate getConsumers() {
        return this.consumers;
    }

    @NotNull
    public final RenderLayer[] getLayers() {
        return this.layers;
    }

    public HitParticlesModuleParticleRenderResources() {
        Iterable var1 = (Iterable) HitParticlesModule.access$getPARTICLE_TEXTURES$p();
        HitParticlesModuleParticleRenderResources var10 = this;
        boolean var2 = false;
        Iterable var3 = var1;
        Collection var4 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
        boolean var5 = false;

        for (Object var7 : var3) {
            Identifier var8 = (Identifier) var7;
            Collection var11 = var4;
            boolean var9 = false;
            var11.add(RainRenderLayers.getHitParticle(var8));
        }

        var var12 = (Collection & List) var4;
        var2 = false;
        Collection var16 = var12;
        this.layers = (RenderLayer[]) var16.toArray(new RenderLayer[0]);
        this.fallbackBuffer = new BufferAllocator(1024);
        this.layerBuffers = new LinkedHashMap(this.layers.length);
        RenderLayer[] var13 = this.layers;
        var2 = false;
        int var17 = 0;

        for (int var18 = var13.length; var17 < var18; var17++) {
            RenderLayer var19 = var13[var17];
            RenderLayer var20 = var19;
            boolean var21 = false;
            ((Map) this.layerBuffers).put(var20, new BufferAllocator(131072));
        }

        Immediate var10001 =
                VertexConsumerProvider.immediate(
                        (SequencedMap) this.layerBuffers, this.fallbackBuffer);
        Intrinsics.checkNotNullExpressionValue(var10001, "immediateWithBuffers(...)");
        this.consumers = var10001;
    }

    public void close() {
        Immediate var1 = this.consumers;
        boolean var2 = false;
        var1.draw();
        Collection var10000 = this.layerBuffers.values();
        Intrinsics.checkNotNullExpressionValue(var10000, "<get-values>(...)");
        Iterable var7 = (Iterable) var10000;
        var2 = false;

        for (Object var4 : var7) {
            BufferAllocator var5 = (BufferAllocator) var4;
            boolean var6 = false;
            var5.close();
        }

        this.fallbackBuffer.close();
    }
}

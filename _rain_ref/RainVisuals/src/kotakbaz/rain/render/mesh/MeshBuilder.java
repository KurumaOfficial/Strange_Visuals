package kotakbaz.rain.render.mesh;

import kotakbaz.rain.render.buffer.GlDataType;
import kotakbaz.rain.render.exception.InvalidVertexFormatException;
import kotakbaz.rain.render.exception.MeshBuilderStateException;
import kotakbaz.rain.render.exception.RenderErrorPrinter;
import kotakbaz.rain.render.exception.VertexBufferOverflowException;

import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

import java.util.function.Consumer;
import java.util.stream.Collectors;

public class MeshBuilder implements VertexWriter<MeshBuilder, GpuMesh> {
    private int vertexSize;
    private BufferAllocator bufferAllocator;
    public static final int MAX_VERTICES = 16777215;
    private MeshVertexFormat vertexFormat;
    private int[] elementOffsets;
    private final Vector3f tempVector;
    private Consumer<BufferAllocator> allocatorFinalizer;
    private PrimitiveDrawMode drawMode;
    private int vertexCount;
    private boolean closeAllocatorAfterBuild;
    private boolean closed;
    private int requiredMask;
    private long vertexPointer = -1L;
    private int currentMask;

    private GpuMesh build() {
        if (this.vertexCount == 0) {
            return null;
        }

        CloseableBuffer var1 = this.bufferAllocator.getAllocated();
        if (var1 == null) {
            return null;
        }

        CloseableBuffer var2 = var1;

        GpuMesh var4;
        try {
            int var3 = this.drawMode.indexCountFunction().applyAsInt(this.vertexCount);
            var4 =
                    new GpuMesh(
                            var1.getBuffer(),
                            this.vertexFormat,
                            this.vertexCount,
                            var3,
                            this.drawMode);
        } catch (Throwable var6) {
            if (var2 != null) {
                try {
                    var2.close();
                } catch (Throwable var5) {
                    var6.addSuppressed(var5);
                }
            }

            throw var6;
        }

        if (var2 != null) {
            var2.close();
        }

        return var4;
    }

    private void ensureBuilding() {
        if (this.closed) {
            RenderErrorPrinter.printAndExit(
                    new MeshBuilderStateException(
                            "Attempt to interact with MeshBuilder, which does not building.",
                            new String[] {
                                "You are trying to use MeshBuilder after it has been built."
                            },
                            new String[] {
                                "Check your build or usage MeshBuilder method and fix it."
                            }));
        }
    }

    public <T> MeshBuilder element(String var1, GlDataType<T> var2, T... var3) {
        return this.element(this.vertexFormat.getVertexElement(var1), var2, var3);
    }

    public BufferAllocator getBufferAllocator() {
        return this.bufferAllocator;
    }

    public MeshBuilder set(
            BufferAllocator var1, PrimitiveDrawMode var2, MeshVertexFormat var3, boolean var4) {
        return this.set(var1, var2, var3, var4, null);
    }

    public MeshBuilder elementFloat(VertexElement var1, float var2, float var3, float var4) {
        long var5 = this.beginElement(var1);
        if (var5 != -1L) {
            MemoryUtil.memPutFloat(var5, var2);
            MemoryUtil.memPutFloat(var5 + 4L, var3);
            MemoryUtil.memPutFloat(var5 + 8L, var4);
        }

        return this;
    }

    // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control
    // flow.

    public GpuMesh buildNullable() {
        this.ensureBuilding();
        boolean var4 = false /* VF: Semaphore variable */;

        GpuMesh var1;
        try {
            var4 = true;
            this.endVertex();
            var1 = this.build();
            var4 = false;
        } finally {
            if (var4) {
                this.finishAllocator();
                this.closed = true;
                this.vertexPointer = -1L;
            }
        }

        this.finishAllocator();
        this.closed = true;
        this.vertexPointer = -1L;
        return var1;
    }

    private long beginVertex() {
        this.ensureBuilding();
        this.endVertex();
        if (this.vertexCount >= 16777215) {
            RenderErrorPrinter.printAndExit(new VertexBufferOverflowException());
            return -1L;
        } else {
            this.vertexCount++;
            long var1 = this.bufferAllocator.allocate(this.vertexSize);
            this.vertexPointer = var1;
            return var1;
        }
    }

    private void finishAllocator() {
        if (this.bufferAllocator != null) {
            if (this.allocatorFinalizer != null) {
                this.allocatorFinalizer.accept(this.bufferAllocator);
            } else if (this.closeAllocatorAfterBuild) {
                this.bufferAllocator.close();
            }
        }
    }

    private long beginElement(VertexElement var1) {
        int var2 = this.currentMask;
        int var3 = var2 & ~var1.mask();
        if (var3 == var2) {
            return -1L;
        } else {
            this.currentMask = var3;
            long var4 = this.vertexPointer;
            if (var4 == -1L) {
                RenderErrorPrinter.printAndExit(
                        new MeshBuilderStateException(
                                "Not currently building vertex.",
                                new String[] {
                                    "You are trying to add data to vertex that has already been built."
                                },
                                new String[] {"Check your vertex building method and fix it."}));
                return -1L;
            } else {
                return var4 + this.elementOffsets[var1.getId()];
            }
        }
    }

    public MeshBuilder(
            BufferAllocator var1,
            PrimitiveDrawMode var2,
            MeshVertexFormat var3,
            boolean var4,
            Consumer<BufferAllocator> var5) {
        this.closed = false;
        this.tempVector = new Vector3f();
        this.bufferAllocator = var1;
        this.drawMode = var2;
        this.vertexFormat = var3;
        this.vertexSize = var3.getVertexSize();
        this.elementOffsets = var3.getElementOffsets();
        this.requiredMask = var3.getElementsMask() & -2;
        this.closeAllocatorAfterBuild = var4;
        this.allocatorFinalizer = var5;
    }

    public <T> MeshBuilder element(VertexElement var1, GlDataType<T> var2, T... var3) {
        long var4 = this.beginElement(var1);
        if (var4 != -1L) {
            var2.uploadConsumer().accept(var4, var3);
        }

        return this;
    }

    public MeshBuilder vertex(float var1, float var2, float var3) {
        long var4 = this.beginVertex() + this.elementOffsets[0];
        this.currentMask = this.requiredMask;
        MemoryUtil.memPutFloat(var4, var1);
        MemoryUtil.memPutFloat(var4 + 4L, var2);
        MemoryUtil.memPutFloat(var4 + 8L, var3);
        return this;
    }

    public MeshBuilder elementFloat(
            VertexElement var1, float var2, float var3, float var4, float var5) {
        long var6 = this.beginElement(var1);
        if (var6 != -1L) {
            MemoryUtil.memPutFloat(var6, var2);
            MemoryUtil.memPutFloat(var6 + 4L, var3);
            MemoryUtil.memPutFloat(var6 + 8L, var4);
            MemoryUtil.memPutFloat(var6 + 12L, var5);
        }

        return this;
    }

    public GpuMesh buildOrThrow() {
        GpuMesh var1 = this.buildNullable();
        if (var1 == null) {
            RenderErrorPrinter.printAndExit(
                    new MeshBuilderStateException(
                            "MeshBuilder was empty.",
                            new String[] {
                                "You haven't built any vertices in MeshBuilder and called MeshBuilder build via the 'buildThrowable' method, which throw an exception about the MeshBuilder being empty."
                            },
                            new String[] {
                                "If your rendering method assumes an empty MeshBuilder, call the builder via the 'buildNullable' method. If not, check your MeshBuilder method and fix it."
                            }));
            return null;
        } else {
            return var1;
        }
    }

    public MeshBuilder set(
            BufferAllocator var1,
            PrimitiveDrawMode var2,
            MeshVertexFormat var3,
            boolean var4,
            Consumer<BufferAllocator> var5) {
        this.bufferAllocator = var1;
        this.drawMode = var2;
        this.vertexFormat = var3;
        this.vertexSize = var3.getVertexSize();
        this.elementOffsets = var3.getElementOffsets();
        this.requiredMask = var3.getElementsMask() & -2;
        this.closeAllocatorAfterBuild = var4;
        this.allocatorFinalizer = var5;
        this.closed = false;
        this.vertexCount = 0;
        this.vertexPointer = -1L;
        this.currentMask = 0;
        return this;
    }

    public MeshBuilder elementFloat(VertexElement var1, float var2) {
        long var3 = this.beginElement(var1);
        if (var3 != -1L) {
            MemoryUtil.memPutFloat(var3, var2);
        }

        return this;
    }

    public MeshBuilder elementFloat(VertexElement var1, float var2, float var3) {
        long var4 = this.beginElement(var1);
        if (var4 != -1L) {
            MemoryUtil.memPutFloat(var4, var2);
            MemoryUtil.memPutFloat(var4 + 4L, var3);
        }

        return this;
    }

    public MeshBuilder vertex(Matrix4f var1, float var2, float var3, float var4) {
        var1.transformPosition(var2, var3, var4, this.tempVector);
        return this.vertex(this.tempVector.x, this.tempVector.y, this.tempVector.z);
    }

    public MeshBuilder(
            BufferAllocator var1, PrimitiveDrawMode var2, MeshVertexFormat var3, boolean var4) {
        this(var1, var2, var3, var4, null);
    }

    private void endVertex() {
        if (this.vertexCount != 0 && this.currentMask != 0) {
            String var1 =
                    (String)
                            this.vertexFormat
                                    .getElementsFromMask(this.currentMask)
                                    .map(this.vertexFormat::getVertexElementName)
                                    .collect(Collectors.joining(", "));
            RenderErrorPrinter.printAndExit(new InvalidVertexFormatException(var1));
        }
    }
}

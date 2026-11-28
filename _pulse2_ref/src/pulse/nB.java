package pulse;

import com.mojang.renderpearl.api.vertex.VertexFormat;

public interface nB {
   boolean pulse$accepts(VertexFormat var1);

   void pulse$push(long var1, int var3);

   boolean pulse$quads(VertexFormat var1);

   long pulse$reserve(int var1);
}

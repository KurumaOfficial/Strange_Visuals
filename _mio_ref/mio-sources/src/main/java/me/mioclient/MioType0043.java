package me.mioclient;

import java.util.Optional;
import java.util.Set;
import net.minecraft.resource.InputSupplier;
import net.minecraft.resource.ResourcePack;
import net.minecraft.resource.ResourcePackInfo;
import net.minecraft.resource.ResourcePackSource;
import net.minecraft.resource.ResourceType;
import net.minecraft.resource.ResourcePack.ResultConsumer;
import net.minecraft.resource.metadata.ResourceMetadataSerializer;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class MioType0043 implements ResourcePack {
   ResourcePackInfo m$$FVjvCVigxplZM029dF6MocfhIWCW6OL2kyofnmGSjVSOkHHPmGm9hHunU0tXSm3Yi6kB743uDAjsxOXj8QvjGEMPXqQwwAZHL;

   public MioType0043() {
      String var1;
      this.m$$FVjvCVigxplZM029dF6MocfhIWCW6OL2kyofnmGSjVSOkHHPmGm9hHunU0tXSm3Yi6kB743uDAjsxOXj8QvjGEMPXqQwwAZHL = new ResourcePackInfo(
         var1 = recoveredText$0(), Text.literal(var1), ResourcePackSource.BUILTIN, Optional.empty()
      );
   }

   @Nullable
   public InputSupplier openRoot(String... var1) {
      return null;
   }

   @Nullable
   public InputSupplier open(ResourceType var1, Identifier var2) {
      return null;
   }

   public void findResources(ResourceType var1, String var2, String var3, ResultConsumer var4) {
   }

   public Set getNamespaces(ResourceType var1) {
      return null;
   }

   @Nullable
   public Object parseMetadata(ResourceMetadataSerializer var1) {
      return null;
   }

   public ResourcePackInfo getInfo() {
      return this.m$$FVjvCVigxplZM029dF6MocfhIWCW6OL2kyofnmGSjVSOkHHPmGm9hHunU0tXSm3Yi6kB743uDAjsxOXj8QvjGEMPXqQwwAZHL;
   }

   public void close() {
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "mio";
   }
}

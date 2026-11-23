package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import net.minecraft.command.DataCommandObject;
import net.minecraft.command.EntityDataObject;
import net.minecraft.command.argument.NbtPathArgumentType.NbtPath;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class NbtComponent extends MioType0758 {
   public NbtComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var0 -> {
         short var10000 = -31918;
         EntityDataObject var1x = new EntityDataObject(
            m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
         );
         String var5 = recoveredText$1();
         NbtPath var2x = NbtPath.parse(var5);
         MutableText var3x = Text.empty();
         String var7 = recoveredText$2();
         MutableText var6 = var3x;
         var3x = var6.append(var7);

         try {
            EntityDataObject var8 = var1x;
            NbtCompound var10 = ((DataCommandObject)var8).getNbt();
            NbtPath var9 = var2x;
            List var4 = var9.get((NbtElement)var10);
            List var11 = var4;
            if (!var11.isEmpty()) {
               List var12 = var4;
               NbtElement var13 = (NbtElement)var12.getFirst();
               Text var15 = NbtHelper.toPrettyPrintedText(var13);
               MutableText var14 = var3x;
               var14.append(var15);
            }
         } catch (CommandSyntaxException var20) {
            String var17 = recoveredText$3();
            MutableText var16 = var3x;
            var16.append(var17);
         }

         MessageSignatureData var19 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var18 = var3x;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var18, var19);
         return 1;
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
   }

   private static CommandSyntaxException a(CommandSyntaxException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "nbt";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "SelectedItem";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Nbt: ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "{}";
   }
}

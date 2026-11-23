package me.mioclient;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.behavior.IPathingBehavior;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.Goal;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import baritone.api.process.IElytraProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import baritone.api.selection.ISelection;
import baritone.api.selection.ISelectionManager;
import baritone.api.utils.BetterBlockPos;
import baritone.api.utils.interfaces.IGoalRenderPos;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import it.unimi.dsi.fastutil.objects.ObjectSets;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.MessageIndicator;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class MioType0451 implements MioContract0829, MioContract1416 {
   private final ObjectSet m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;

   public MioType0451() {
      ObjectOpenHashSet var1 = new ObjectOpenHashSet();
      this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq = ObjectSets.synchronize(var1);
      MioType0451 var3 = this;
      MioType0280 var2 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
      IBaritoneProvider var4 = BaritoneAPI.getProvider();
      IBaritone var5 = var4.getPrimaryBaritone();
      IPathingControlManager var10000 = var5.getPathingControlManager();
      MioType0451.MioType0452 var7 = new MioType0451.MioType0452();
      IPathingControlManager var6 = var10000;
      var6.registerProcess(var7);
      boolean var8 = false;
      BaritoneAPI.getSettings().useMessageTag.value = var8;
      BaritoneAPI.getSettings().logger.value = var0 -> {
         Text var2x = var0;
         MutableText var1x = var2x.copy();
         MutableText var3x = var1x;
         List var10000x = var3x.getSiblings();
         String var4x = " ";
         MutableText var6x = Text.literal(var4x);
         List var5x = var10000x;
         var5x.addFirst(var6x);
         MutableText var7x = var1x;
         var10000x = var7x.getSiblings();
         int var8x = 85128120;
         Text var10 = MioType0941.m$$hz6jzE1f5dPOQRvjOyXj2V0KKNEOGkGqkzM72mJenu00MFC05S9Zy3Jz93wiYTWHA1rtPcEPTFWBUB5Fvl3UtuzR5YC0Hpc0f(var8x);
         List var9 = var10000x;
         var9.addFirst(var10);
         InGameHud var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.inGameHud;
         ChatHud var17 = var11.getChatHud();
         MessageIndicator var15 = MioType0941.m$$mNYHjJfAbif8fI3LWbuoLy97jbNbuUJDp7Ynryo2psxBiqne5dDUqCGZ0Fywsxs1Y9O6rIdtaeDuWYhPDSWEJpOs6Bs9xuVtS;
         Object var14 = null;
         MutableText var13 = var1x;
         ChatHud var12 = var17;
         var12.addMessage((Text)var13, (MessageSignatureData)var14, var15);
      };
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1695 var1) {
      MioType1695 var3 = var1;
      ObjectSet var2 = this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
      if (!var2.contains(var3)) {
         MioType1695 var5 = var1;
         ObjectSet var4 = this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
         var4.add(var5);
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1695 var1) {
      MioType1695 var3 = var1;
      ObjectSet var2 = this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
      if (var2.contains(var3)) {
         MioType1695 var5 = var1;
         ObjectSet var4 = this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
         var4.remove(var5);
      }
   }

   @Override
   public boolean m$$sNAyAYQfZcilaxAwMOWLQMu8TljPEEahxTsJnJFVHU3xZDmwuy6V7bJuU6RfYx2ByOrs3iDqluGyNZErxc7Q583CVYhMexJQV() {
      ObjectSet var1 = this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
      return !var1.isEmpty();
   }

   @Override
   public boolean m$$WHF2NeNNdDAKVpggxN1fDLpGKQy36bOqkXNwWa2UbnN7A4u3ZEuze9Yo0UTOOkUMZY4ptbsUEpKSlaF57MK1YIHs08rO1rvyA() {
      IBaritoneProvider var2 = BaritoneAPI.getProvider();
      IBaritone var3 = var2.getPrimaryBaritone();
      IPathingBehavior var1 = var3.getPathingBehavior();
      IPathingBehavior var4 = var1;
      if (!var4.isPathing()) {
         IPathingBehavior var5 = var1;
         Optional var6 = var5.getInProgress();
         if (!var6.isPresent()) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(double var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var4).getEntityPos();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10001 = ((Entity)var5).getYaw();
      long var6 = 4617315517961601024L;
      double var10 = 5.0;
      float var9 = var10001;
      Vec3d var8 = var10000;
      GoalXZ var3 = GoalXZ.fromDirection(var8, var9, var10);
      IBaritoneProvider var12 = BaritoneAPI.getProvider();
      IBaritone var13 = var12.getPrimaryBaritone();
      ICustomGoalProcess var16 = var13.getCustomGoalProcess();
      GoalXZ var15 = var3;
      ICustomGoalProcess var14 = var16;
      var14.setGoalAndPath(var15);
   }

   @Override
   public void m$$TZdLWGqc28JEwLCQyjmI2KZqqFWHG7Yct1O5ilGk15CC5Pzrz0N02lqp3gMxPZu9QIZjqx31WkkqqJJCPjGpAF5JCgXucLCtG(BlockPos var1) {
      GoalBlock var2 = new GoalBlock(var1);
      IBaritoneProvider var3 = BaritoneAPI.getProvider();
      IBaritone var4 = var3.getPrimaryBaritone();
      ICustomGoalProcess var10000 = var4.getCustomGoalProcess();
      GoalBlock var6 = var2;
      ICustomGoalProcess var5 = var10000;
      var5.setGoalAndPath(var6);
   }

   @Override
   public void m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(BlockPos var1) {
      IBaritoneProvider var2 = BaritoneAPI.getProvider();
      IBaritone var3 = var2.getPrimaryBaritone();
      IElytraProcess var10000 = var3.getElytraProcess();
      BlockPos var5 = var1;
      IElytraProcess var4 = var10000;
      var4.pathTo(var5);
   }

   @Override
   public void m$$PTJ1nc7zJorb2Muzsyqqbl269MGUDIUQRGDIHB221JYQ3c88VctaYmvDiU7D13Efv4I49nb9v9C5EpDZ44EYUUyJS2IT6VxwR(BlockPos var1) {
      GoalBlock var2 = new GoalBlock(var1);
      IBaritoneProvider var3 = BaritoneAPI.getProvider();
      IBaritone var4 = var3.getPrimaryBaritone();
      ICustomGoalProcess var10000 = var4.getCustomGoalProcess();
      GoalBlock var6 = var2;
      ICustomGoalProcess var5 = var10000;
      var5.setGoal(var6);
   }

   @Override
   public void m$$ClVluPXuCsCdElRfFzoHqvNiCwwppodKnLXFYaGLOgbHFyIyBlCzNeObBk6cSJLboIiy1UPStb1tJ7AMq8L97zkTl8u6eg90f() {
      IBaritoneProvider var2 = BaritoneAPI.getProvider();
      IBaritone var3 = var2.getPrimaryBaritone();
      IPathingBehavior var1 = var3.getPathingBehavior();
      IPathingBehavior var4 = var1;
      var4.cancelEverything();
      IPathingBehavior var5 = var1;
      var5.forceCancel();
   }

   @Override
   public boolean m$$On5texqjZTmJqDi3my5D0B5FX8ZnGVoxsSCP6VOg3iJqsAkkNcClfSzTw6sAmStNgW7bJ1V8BZmy6lGMGxqsUzg66ESbFg13N(BlockPos var1) {
      IBaritoneProvider var8 = BaritoneAPI.getProvider();
      IBaritone var2 = var8.getPrimaryBaritone();
      IBaritone var9 = var2;
      ISelectionManager var10 = var9.getSelectionManager();
      if (var10.getLastSelection() == null) {
         return false;
      }

      IBaritone var11 = var2;
      ISelectionManager var12 = var11.getSelectionManager();
      ISelection[] var3 = var12.getSelections();

      for (ISelection var7 : var3) {
         ISelection var13 = var7;
         BetterBlockPos var10000 = var13.min();
         ISelection var14 = var7;
         BetterBlockPos var16 = var14.max();
         BetterBlockPos var15 = var10000;
         Box var20 = Box.enclosing(var15, var16);
         BlockPos var17 = var1;
         Vec3d var19 = var17.toCenterPos();
         Box var18 = var20;
         if (var18.contains(var19)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public BlockPos m$$EmtytwcvQ9y2tAg7LNPQvEE68rImb6d1IqFn9jEFTzTawOFnCWaAhyGTxPvp3NsCqP7zNRq9CEWDsAup6OGZfMDzRjZ3gvMcg() {
      IBaritoneProvider var4 = BaritoneAPI.getProvider();
      IBaritone var5 = var4.getPrimaryBaritone();
      IPathingBehavior var6 = var5.getPathingBehavior();
      Goal var1 = var6.getGoal();
      if (var1 instanceof IGoalRenderPos var2) {
         IGoalRenderPos var7 = var2;
         return var7.getGoalPos();
      } else if (var1 instanceof GoalXZ var3) {
         GoalXZ var8 = var3;
         double var10000 = var8.getX();
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var9).getY();
         GoalXZ var10 = var3;
         double var15 = var10.getZ();
         double var13 = var10001;
         double var11 = var10000;
         return BlockPos.ofFloored(var11, var13, var15);
      } else {
         return null;
      }
   }

   @Override
   public boolean m$$AfYItpiBfiprGUmAttdm5qIAHyaMTzpkeXtqqheCkkz8dQOoOCJnlbufG80RzaIU5WaCUyiP6T6xU5T2GC1TVGUqmVeGgISap() {
      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private class MioType0452 implements IBaritoneProcess {
      private static final String a = "Mio pause service";

      @Override
      public boolean isActive() {
         ObjectSet var1 = MioType0451.this.m$$QJWqPTmOPNO1YF5oZHxbskiNlpQdlsy9wagXYqADjEcelIxXKY4DpTtcrD2fcRFmK6pstHKYZOfYSaeNYyp1e9JsAtmxQzBuq;
         return !var1.isEmpty();
      }

      @Override
      public PathingCommand onTick(boolean var1, boolean var2) {
         return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
      }

      @Override
      public boolean isTemporary() {
         return true;
      }

      @Override
      public void onLostControl() {
      }

      @Override
      public String displayName0() {
         return a;
      }

      @Override
      public double priority() {
         long var1 = 4651998512748167168L;
         return 999.0;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

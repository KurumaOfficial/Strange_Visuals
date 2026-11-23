package me.mioclient;

import java.awt.Color;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.ColorHelper;

public class MioType1029 extends MioType0380 implements MioContract1416 {
   private static final int[] m$$sKpsgph6ce82HvF1usOBudAHhh7MwBRnWRHNpR79DvWARHFgdL0XcTJRHZnrA3baLvhv553rqk6erLaGTQWuESh0yvKtVJ7Pa;
   private static HUDModule m$$SmbN20citd6vui0MDnv8zZFhBpNlxSBqULXkaMPNxUKGZhS7qfQ0XzpfvY8ac8wZEjFeEEusVwRwHgd8pAnvWhvFWzA2ekk3N;
   private MioType0618 m$$Nr6MPHO5ePMJHfqH9nzZ8mIPaYrw3b5sQxDBHJNSVt3cT50wtCkrb483KMDbjcYSp3TjcjYivqtsRv3WTkjfnYwhouiCyZFZu = null;
   private int m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
   private boolean m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK;
   private boolean m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa;
   private final MioType1456 m$$8x1otkW9QeKCbzz68Ib4KQsuvO5lae8GQeslBCmcjrpntF83gZAWRWMHRiIZZWlAdMPF9WdcXrBJ9dYztwRLcNOEfPT4nQSVx = new MioType1456();
   private final MioType0557 m$$9ELhDoq9UUCNLkY9iTSCgNoZatOxYHRT1P3bj2WArbVCJsMhrB6jnShM23hDMaNwHo3ch8eXX7eLz9HL0iW3anAbSuclRlunP = new MioType0557();
   public TextFieldWidget m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm;
   private String m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu;
   public List m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m = new ArrayList();
   private static int protectionSeed = -1959900581;

   public MioType1029() {
      this.m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK = MioType0151.m$$ndnrYlCb91dqsKHpEWAqzZfUgsImAzUPAk862ile4qVoqYlNZLS90wyOWgTXDmQbeQhF85MR25MLRmtGULsNkj6ZFb8lxzFVQ
         .toFile()
         .exists();
      int var1 = 10;

      for (MioEnum1311 var5 : MioEnum1311.values()) {
         if (var5 != MioEnum1311.HUD) {
            MioType0058 var6 = new MioType0058(var5);
            var6.m$$8mSwEcZDrm83dcfpwIKUGFvcSWzWRseSlxemtK8gvMXfrg9wJopz005R39efJbqfzJSYm1nXWjIgNIUnJQLTKpMs0QDZsxE14(var1, 994767074);
            this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.add(var6);
            var1 += var6.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo() + 3;
         }
      }

      if (this.m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK) {
         this.m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg(-438093888);
      }
   }

   @Override
   public void init() {
      super.init();
      this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu = "";
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm = new TextFieldWidget(
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer,
         7,
         -100,
         100,
         9,
         Text.literal("Search")
      );
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setVisible(true);
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setEditable(true);
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setMaxLength(64);
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm
         .setChangedListener(
            var1 -> {
               if (!var1.isEmpty()) {
                  for (Module var3 : (java.util.List<Module>)(List)MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf
                     .getRegistry()) {
                     if (!(var3 instanceof HUDModule)
                        && !(var3 instanceof MioType1768)
                        && var3.getName()
                           .toLowerCase(Locale.ROOT)
                           .startsWith(
                              MioType1510.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(
                                 var1.toLowerCase(Locale.ROOT), -1215319162
                              )
                           )) {
                        this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu = var3.getName()
                           .substring(this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.getCursor());
                        return;
                     }
                  }
               }

               this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu = "";
            }
         );
      this.addDrawableChild(this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, MatrixStack var2, int var3, int var4, float var5
   ) {
      this.m$$8x1otkW9QeKCbzz68Ib4KQsuvO5lae8GQeslBCmcjrpntF83gZAWRWMHRiIZZWlAdMPF9WdcXrBJ9dYztwRLcNOEfPT4nQSVx
         .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused(), 300L
         );
      this.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var2, 2056753811);
      int var6 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt();
      if (this.m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m.size() >= 3) {
         ((MioType0074)this.m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m.getFirst())
            .m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(false, -1911680652);
      }

      this.m$$Mll3dduE5sgpyli32k9ZPVE95U5xYjLbVOYYBFDTlh0aycWk0dhqZa2gVxJ7Zzkd6B8ItUAbTOUrmAiwoOO8kiTgNGK6t8u9m.removeIf(((java.util.function.Predicate<me.mioclient.MioType0074>) (MioType0074::isClosed)));
      if (this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused()) {
         MioType0674 var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
         String var10001 = this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.getText();
         String var10002 = this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu;
         float var7 = var10000.m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001_")
         );
         var10000 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td;
         var10002 = this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.getText();
         String var10003 = String.valueOf(Formatting.GRAY);
         String var10004 = this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu;
         var10000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var2,
            new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  this.m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(-828260102)
               )
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.WHITE))
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10004)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10003)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001\u0001\u0001\u0001"),
            MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833) / 2.0F - var7 / 2.0F,
            MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325) / 2.0F - var6 / 2.0F,
            Color.white
         );
      } else if (MioClient.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg
            .m$$tvoZyXLqSszl5ZKFI4LaDbz5GR0JgZWF1J2lRlWWRuqI7hx7fyQdVaOFfu7rvhr05pYm4mKfa6TdQvXFC812R7gXNcU4DPIWH(-601738308)
         != 8) {
         String var11 = MioClient.m$$j35BCGx0n9z1zfwMPxtSIXyBKGMzWVqehts7hnixhakgOWNgxkcDo5dzGLI4P1fk7XHULOXTmO5dsw1d2soKKQSWzvGqGjEYq
            .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT("ui.Search", "Ctrl + F to activate search");
         float var8 = MioType0375.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt(-316349325) - var6 - 1;
         if (this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV(-2035956164) instanceof TitleScreen) {
            var8 -= var6 + 1;
         }

         Color var9 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            Color.GRAY, Color.WHITE, 2000.0, 250.0
         );
         int var10 = ((HUDModule)NativeBridge.module(HUDModule.class))
            .m$$vpncm1fJaHXcphveMiWCteDLuBPveWoCMyAqGvWylZD7dPf168YCKeQTsAstFyjtusUzoGZtxFVVI0KMrtRREgiDBrG6Hv9Qy(1175070475);
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var2,
               var11,
               MioType0375.m$$GBu0tBdQoCAhfmIGvKjmXr1vrp53xDuK7FDlRXgwlWxaNzQIwmosDbvjEALqZmNTqGpkr1wCt5hqhF8gHFUFbmMDFyKdoLOSo(1262428833)
                  - MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
                     .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var11)
                  - var10,
               var8 - 1.0F,
               var9
            );
      }
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      super.keyPressed(var1);
      Keybind var2 = UIModule.m$$u8jVGYB5jJW2zXj0x8KT8BsMDmKa8J99KWnsoAPZDo56XfOg7svu1tElfZMgdYlJ0XzVCRb2simgHGTnt5W93KfrPxR8N55qc.getKeybind();
      if (var2.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(-1423410056) == var1.key()
         && !var2.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(-235941614)
         && this.m$$aGcERo2ZAFn8PAlTs8MWJwKoPmiLtWnSr8VOLapt7ZXkgPPZhDFhCU8lzi81xXrS8EI4uDayv3KHnDjwITIXzgDM2LPDkAojz
         && !this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused()) {
         this.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
         return true;
      } else {
         this.m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2(var1.key(), 1399565268);
         this.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var1.key(), 1491313718);
         this.m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(var1.key(), 33561395);
         return true;
      }
   }

   public void onFilesDropped(List var1) {
      MioType1427.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this, var1);
   }

   @Override
   protected void reset() {
      super.reset();
      this.setFocused(null);
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setFocused(false);
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setText("");
      this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setSuggestion("");
   }

   @Override
   public void m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR() {
      super.m$$yyKw8LKFkQOlj71W2frNBq5dzovl7ZiBfb8OLALVc8WbaxVpW5ousEicDou8wLWUOoNV7CIvOt5eEKn4dn57J7LSJCyGXHESR();
      m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB.submit(
         () -> MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt
            .m$$811cbq2DSULo3HBpVFCpUjhH3GZPt4PpbTgxcq2elQzhLChUFSsSnngf8YvaCS4Df07chMfdcXj6J5ey5BOAFCfZJiZioE0FE(-435288147)
      );
   }

   private void m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(int var1, int var2) {
      String var3 = this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.getText();
      switch (var1) {
         case 70:
            if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(
               (int)(1722227235L ^ var2 >>> 8)
            )) {
               if (this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused()) {
                  this.reset();
               } else {
                  this.setInitialFocus(this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm);
               }
            }
            break;
         case 257:
         case 335:
            label43:
            for (MioType0051 var5 : ((java.util.ArrayList<me.mioclient.MioType0051>) (java.util.ArrayList) (this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57))) {
               for (MioContract0271 var7 : ((java.util.ArrayList<me.mioclient.MioContract0271>) (java.util.ArrayList) (var5.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG(
                  (-1119325302 + (~var2 & protectionSeed) ^ var2 >>> 3) - 750332268
               )))) {
                  if (var7 instanceof MioType0074 var8) {
                     String var10000 = var8.m$$r0xySvlnVAjQ6WKxDbeNdr0N7XKLpSj35AujsSAP2kHqVSKGJqpvsRXeBxkbeinLtzOi9VuoYmUUIG6WpqwTMtphzHjT1fQ1k(
                           (
                                 (((131100632 ^ protectionSeed + var2) >>> 7 | (131100632 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                                    | (((131100632 ^ protectionSeed + var2) >>> 7 | (131100632 ^ protectionSeed + var2) << 25) ^ var2) << 29
                              )
                              ^ protectionSeed
                        )
                        .getName();
                     String var9 = this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu;
                     if (var10000.equalsIgnoreCase(
                        MioType1510.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(
                           new MioType1511()
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9)
                              .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
                              .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001"),
                           (
                                 (((304382287 ^ protectionSeed + var2) >>> 7 | (304382287 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                                    | (((304382287 ^ protectionSeed + var2) >>> 7 | (304382287 ^ protectionSeed + var2) << 25) ^ var2) << 29
                              )
                              ^ protectionSeed
                        )
                     )) {
                        var8.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(
                           true, (1560075701 ^ var2 >>> 4) - -750332272 ^ protectionSeed & var2
                        );
                        var8.m$$7yPxRoOMIYQECvCMra7UZzVG4nMmDopqHuE26WftHQ8QJYpUiWpDwgyc7HglnByogC27Uw5uhi3khNSMUZsyNfOpxB8LYTFSl(
                           ((-1197625929 + (protectionSeed ^ var2) ^ 37) >>> 10 | (-1197625929 + (protectionSeed ^ var2) ^ 37) << 22) - (var2 << 21) ^ 35630
                        );
                        break label43;
                     }
                  }
               }
            }

            this.reset();
            break;
         case 258:
            if (this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused()) {
               String var10002 = this.m$$9stlXpamlXkxPfcCgmCJaRJgLJ7v7SYW6MRDkrrVRVupjFSefN4Vfsw8yU36Vx1J6cENE1vHLqpOdMdUsmufQYcUjlQcUxCQu;
               this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm
                  .setText(
                     MioType1510.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(
                        new MioType1511()
                           .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10002)
                           .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3)
                           .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ("\u0001\u0001"),
                        ((1001181742 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1001181742 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1959900564
                     )
                  );
            }
            break;
         case 259:
         case 261:
            if (this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.isFocused() && !var3.isEmpty()) {
               if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(
                  (((540941933 ^ var2 + 22) + 21 >>> 21 | (540941933 ^ var2 + 22) + 21 << 11) ^ protectionSeed) - 22
               )) {
                  this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm.setText("");
               } else {
                  this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm
                     .setText(var3.substring(0, var3.length() - 1));
               }
            }
      }
   }

   private void m$$p9GWRGChVaVpm5P6yRGtdlNKDcGtrJpifQ555svBWmWdYTSq8Mp9BqWhGQCZpy0fCBIoXgWD5yPDm3kjJ500p5IZDkwbRrCV2(int var1, int var2) {
      if (!this.m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK
         && m$$sKpsgph6ce82HvF1usOBudAHhh7MwBRnWRHNpR79DvWARHFgdL0XcTJRHZnrA3baLvhv553rqk6erLaGTQWuESh0yvKtVJ7Pa[this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe]
            == var1) {
         this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe++;
         if (this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe
            == m$$sKpsgph6ce82HvF1usOBudAHhh7MwBRnWRHNpR79DvWARHFgdL0XcTJRHZnrA3baLvhv553rqk6erLaGTQWuESh0yvKtVJ7Pa.length) {
            try {
               Path var3 = MioType0151.m$$ndnrYlCb91dqsKHpEWAqzZfUgsImAzUPAk862ile4qVoqYlNZLS90wyOWgTXDmQbeQhF85MR25MLRmtGULsNkj6ZFb8lxzFVQ;
               var3.toFile().createNewFile();
               Files.setAttribute(var3, "dos:hidden", Boolean.TRUE, LinkOption.NOFOLLOW_LINKS);
            } catch (IOException var4) {
            }

            this.m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK = true;
            this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
            this.m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg(
               ((1223134783 + var2 >>> 15 | 1223134783 + var2 << 17) ^ var2 >>> 4) - protectionSeed
            );
            this.m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU(
               1780977530 - (1959900580 | var2) ^ var2 >>> 1
            );
         }
      } else {
         this.m$$mYL94bMTJMeMVkMQ2CC8fKl7wBoCuEuVJ0ztsKi8tHi1IMqKL5o9gAw4FcnFHFI5SGFw64Din1iGKCUwtItTDD9k39U7QoQMe = 0;
      }
   }

   private void m$$VeovpCz8Cvq4BOHZQbLUyrcV2Zgo4T53uQDoOGsGj1z6Zlr0FG7dELmwhaE2vRA07K3gKEKBpc41wgr3Hdkc7CnS84QMKq8t2(int var1, int var2) {
      if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(
            -556682283 - (1959900580 | var2) ^ var2 >>> 1
         )
         && var1 == Integer.reverse((-1631086592 ^ var2 << 3) + 9121354 ^ var2) - protectionSeed) {
         MioType0028 var3 = MioClient.m$$tj2kCotmAdXegFtooUDbf0EuduuV32sWMu9luczIfPgcW6VC1U4oG4u5QjSt28RSsfKzHxaWEh8uJJeu094hf6avIdnvK2nYt
            .m$$6BmKeUXPNlacg2RuZmVLOHIuAydhzukGk8c61bvS5H0fqhtawlXLwqOlmVNhiuKSkDmwUzAE5POkKnfLAGdSylFFPGQSoXkGf(
               (254365459 + (~var2 & protectionSeed) ^ var2 >>> 3) - 750332268
            );

         try {
            MioType0028.MioType0029 var4 = var3.m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(
               m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.keyboard.getClipboard(),
               ((-440937707 + var2 >>> 15 | -440937707 + var2 << 17) ^ var2 >>> 4) - protectionSeed
            );
            MioType1703 var5 = new MioType1703(
               MioClient.m$$iy0cu0p1Kb75nwyxvj1d7QecszznXC2SjxST4jQu8yWZhWutVMkKtFv0CCS3Ft9fDM1ToULsV8KxkO81SY9UkrKOW9XzMWJqA((int)(-263989962L ^ var2 >>> 8)),
               var4.a(),
               var4.b()
            );
            var5.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx(
               (-1846229592 + (~var2 & protectionSeed) ^ var2 >>> 3) - 750332268
            );
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }
   }

   private void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(MatrixStack var1, int var2) {
      float var3 = this.m$$8x1otkW9QeKCbzz68Ib4KQsuvO5lae8GQeslBCmcjrpntF83gZAWRWMHRiIZZWlAdMPF9WdcXrBJ9dYztwRLcNOEfPT4nQSVx
            .m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(
               Integer.reverse(
                     ((Integer.reverseBytes(-1745662733) ^ var2 - 37) + 43 << 16 | (Integer.reverseBytes(-1745662733) ^ var2 - 37) + 43 >>> 16) ^ -1959900540
                  )
                  - 37
            )
         * Float.intBitsToFloat(((-1516731194 + var2 >>> 5 | -1516731194 + var2 << 27) ^ var2 >>> 8) - protectionSeed);
      int var4 = ColorHelper.withAlpha(var3, 0);
      MioType0235.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
         var1,
         0.0F,
         0.0F,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth(),
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledHeight(),
         var4
      );
   }

   public TextFieldWidget m$$AxNqxM9U7hOhAKkMwsL7tzGQSrxthPKCvJTacNuKHEMypYDVYdbuGBD9rPeUt5gbebyPdAyBj9raYdhiq7Hm2WO3xLORYUYBf(int var1) {
      return this.m$$QbQupczkUcjDELsId7r0umnzjnTaJYMrzaCwfN4fQgYkA7HKAkt51SVY3JiJVqPZNGou8gxDPRS8zpolmEGvhBXD7cJvhBPIm;
   }

   private String m$$RmJHlNaPYEuyRzFUdgLTbiIyy9LqCbCnJIBWPiG6qDgNrPrPy7FFN49HFFcq1dTMjDTvFrFYihXRa46eEWMyjrtRUYQdT7fVe(int var1) {
      if (this.m$$9ELhDoq9UUCNLkY9iTSCgNoZatOxYHRT1P3bj2WArbVCJsMhrB6jnShM23hDMaNwHo3ch8eXX7eLz9HL0iW3anAbSuclRlunP
         .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
            500L, (-772194404 + (~var1 & protectionSeed) ^ var1 >>> 3) - 750332268
         )) {
         this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa = !this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa;
         this.m$$9ELhDoq9UUCNLkY9iTSCgNoZatOxYHRT1P3bj2WArbVCJsMhrB6jnShM23hDMaNwHo3ch8eXX7eLz9HL0iW3anAbSuclRlunP
            .reset((-165743470 + (~var1 & protectionSeed) ^ var1 >>> 3) - 750332268);
      }

      return this.m$$MFllKYOLfSqYWckceoa6L05BEO6eHPOLG37DEvmF736ovLGg6qd2CVP80U684yP8J9ZTTraqkDMC9q91eVFpNmwfIcE7Sxgxa ? "_" : "";
   }

   public MioType0618 m$$nL58P0XKKKA4hBHMKwBq3pJDEFieCjbx0L8MjxWfSCp4QUQ57EiKbpVPa0fMrJS4ePmlM4WL3teq4mrvX1yB1YSsWmEwnBUtI(int var1) {
      return this.m$$Nr6MPHO5ePMJHfqH9nzZ8mIPaYrw3b5sQxDBHJNSVt3cT50wtCkrb483KMDbjcYSp3TjcjYivqtsRv3WTkjfnYwhouiCyZFZu;
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0618 var1) {
      this.m$$Nr6MPHO5ePMJHfqH9nzZ8mIPaYrw3b5sQxDBHJNSVt3cT50wtCkrb483KMDbjcYSp3TjcjYivqtsRv3WTkjfnYwhouiCyZFZu = var1;
   }

   public void m$$kPR15y4UjAddISfOUsLK6C1L6iVsPs0u6u67ixmgYWpBfRXheTyfubfLdafzbFRiji7Qr2pqS6dHaW3uHmwsNmsnEhud7dwMg(int var1) {
      MioType0305 var2 = new MioType0305();
      this.m$$WOy8lnkLfswNX4955U3NVaD06b4QEXIjfSYQ7L4uTzxJJJUdm0iycUnTa5dX00GGvdIKhv5HQCVAsge2R0KvbGwwSzfVTch57.add(var2);
      this.m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU(
         ((-1252825154 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
            - ((protectionSeed ^ var1) & 0xFF)
      );
   }

   public boolean m$$R56i3wdPw9gvzcxJhdkbfNKN8VNryTiCzzBcxzNcchJDlsFhn7vgVtJnvSYMsuInRYyc7OODoFKLbJOCzHRitx9UQD6qH3fos(int var1) {
      return this.m$$ENaWaz8hRkJeVCS2mLyXpXmqrfs7g4xhQLYTIeKzXVhMyt99GRmC63NZIom1zW8SGAahC8UGvDCGKkmT6giaqOg6bQaXvPUMK;
   }

   static {
      int[] var0 = new int[]{265, 265, 264, 264, 263, 262, 263, 262, 66, 65};
      m$$sKpsgph6ce82HvF1usOBudAHhh7MwBRnWRHNpR79DvWARHFgdL0XcTJRHZnrA3baLvhv553rqk6erLaGTQWuESh0yvKtVJ7Pa = var0;
   }
}

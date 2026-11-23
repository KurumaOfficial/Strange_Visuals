package me.mioclient;

import java.util.function.Predicate;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PiercingWeaponComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.CollisionView;

public class LongJumpModule extends Module {
   public MioType0042 m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
   public MioType0042 m$$qeaYZrUwa9e8ljTJ8TPqHvOC3rsvkZkiC3CWuxxYpUBYBcpNKj9v2l3NTIWhnZqYJqZ9hZz0ZS1vRGcbiAYlYuiwxX9BBeerk;
   public MioType0042 m$$kw4iQ5mIlHpd0hYchOdy3QOaKdg1oWMv37eQwWcdZ0lvSicrAXUrsC0ElgvLjq082QETyz0h7F8FoP5l9yr0Qf7Jfyo24yBgj;
   public MioType0042 m$$FwsjABo9qGWJgcwgKXJg92lm2iha0koWdeoUPs0GoiiCGUrrkKHwBP5BdYqnmfPyQVL4Z3ZzxXMzPvH9fsSd3fxM9dm5Mgwoy;
   public MioType0042 m$$BjiQiFaNuuUqc9wAmxYRBIcPz6xYzZMvov5JKZvamHk98XyLyqqWcELxMdOwnllQgtBCyQuxlQpm9vGewRvlxikieuNcRy0id;
   public MioType0042 m$$TImqWpMm8jwl2eTIPOnAJNFUkgrIhjmHsL9o2h7t7RsEbFthryg5d57MuDtGpkajXMswlCvJpQrweW1TdQPxydHX9IJlj9ZBc;
   public MioType0042 m$$EblQhhFRiFQMzfdsZrFHJrJcUgH48rmr1idFXSS5PphWIIzwnArm5C5czTmy2rXGmTKxyOiu0fGHSkjqR8HV0ceOsfEYHGnlp;
   protected double m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
   protected double m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96;
   protected int m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
   private boolean m$$fWeTTrFe1KERwDI15K0XAIn3vyRXTnScfkbK1mS7yAFkspgVpFWozAqcJUWQBq5455qhhcO76GTeORuX0cy4iA7z7lcQ4hb0y;
   private boolean m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9;
   private int m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91;
   private static int protectionSeed = -925699207;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public LongJumpModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      LongJumpModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 4;
   }

   @Override
   public void onEnable() {
      this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9 = false;
      this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91 = 0;
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1362 var1) {
      MioType0042 var11 = this.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
      if (var11.getValue() == LongJumpModule.MioEnum0649.PLAIN) {
         int var13 = 1370545102;
         LongJumpModule var12 = this;
         if (!var12.m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7(var13)) {
            int var15 = -1111726727;
            LongJumpModule var14 = this;
            if (!var14.m$$KOKxj6b3ft7PUEavTj9ScjJcuzJb1pUWgURF7Swy0kr3CwnwqbYrkfAdwl2NVO4dBAADFaNgrCFFm48bgemTREkpCipqgo31B(var15)) {
               ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var16).isGliding()) {
                  ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!((PlayerEntity)var17).isSpectator()) {
                     double var6;
                     label92: {
                        MioType1362 var18 = var1;
                        var6 = var18.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb();
                        MioType0042 var19 = this.m$$TImqWpMm8jwl2eTIPOnAJNFUkgrIhjmHsL9o2h7t7RsEbFthryg5d57MuDtGpkajXMswlCvJpQrweW1TdQPxydHX9IJlj9ZBc;
                        Boolean var20 = (Boolean)var19.getValue();
                        if (var20) {
                           int var22 = -1272949615;
                           MioType0431 var21 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                           MioType0557 var10000 = var21.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(
                              var22
                           );
                           int var26 = -1642444778;
                           long var24 = 250L;
                           MioType0557 var23 = var10000;
                           if (var23.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var24, var26)) {
                              int var27 = 1066098124;
                              float var30 = 1.0888F;
                              LongJumpModule var29 = this;
                              MioType1530 var28 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                              var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
                              break label92;
                           }
                        }

                        MioType0042 var31 = this.m$$TImqWpMm8jwl2eTIPOnAJNFUkgrIhjmHsL9o2h7t7RsEbFthryg5d57MuDtGpkajXMswlCvJpQrweW1TdQPxydHX9IJlj9ZBc;
                        Boolean var32 = (Boolean)var31.getValue();
                        if (var32) {
                           LongJumpModule var34 = this;
                           MioType1530 var33 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                           var33.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var34);
                        }
                     }

                     int var36 = -1272949615;
                     MioType0431 var35 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                     MioType0557 var111 = var35.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var36);
                     int var40 = -1642444778;
                     long var38 = 250L;
                     MioType0557 var37 = var111;
                     if (!var37.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var38, var40)) {
                        MioType0042 var41 = this.m$$EblQhhFRiFQMzfdsZrFHJrJcUgH48rmr1idFXSS5PphWIIzwnArm5C5czTmy2rXGmTKxyOiu0fGHSkjqR8HV0ceOsfEYHGnlp;
                        Boolean var42 = (Boolean)var41.getValue();
                        if (var42) {
                           LongJumpModule var43 = this;
                           var43.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq();
                        }
                     }

                     double var8;
                     label102: {
                        int var44 = 1073741824;
                        MioType0042 var45 = this.m$$qeaYZrUwa9e8ljTJ8TPqHvOC3rsvkZkiC3CWuxxYpUBYBcpNKj9v2l3NTIWhnZqYJqZ9hZz0ZS1vRGcbiAYlYuiwxX9BBeerk;
                        Float var46 = (Float)var45.getValue();
                        var8 = 2.0F * var46;
                        if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 1) {
                           int var47 = -1661869041;
                           if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var47)) {
                              long var48 = 4608758678669597082L;
                              long var50 = 4598847156609680094L;
                              double var53 = 0.2873 * var8;
                              boolean var52 = false;
                              double var116 = 1.35
                                 * MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                    var52, var53
                                 );
                              long var55 = 4576918229304087675L;
                              this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = var116 - 0.01;
                              break label102;
                           }
                        }

                        if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 2) {
                           int var57 = -1661869041;
                           if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var57)) {
                              long var58 = 4601237667291888353L;
                              int var60 = 1243302162;
                              var6 = 0.42
                                 + MioType0993.m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB(var60);
                              double var10002;
                              if (this.m$$fWeTTrFe1KERwDI15K0XAIn3vyRXTnScfkbK1mS7yAFkspgVpFWozAqcJUWQBq5455qhhcO76GTeORuX0cy4iA7z7lcQ4hb0y) {
                                 long var61 = 4610260629145325142L;
                                 var10002 = 1.6835;
                              } else {
                                 long var63 = 4608961340652828754L;
                                 var10002 = 1.395;
                              }

                              this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR *= var10002;
                              break label102;
                           }
                        }

                        if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU == 3) {
                           long var65 = 4604119971289628672L;
                           long var67 = 4598847156609680094L;
                           double var70 = 0.2873 * var8;
                           boolean var69 = true;
                           this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                              - 0.66F
                                 * (
                                    this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                                       - MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                                          var69, var70
                                       )
                                 );
                           this.m$$fWeTTrFe1KERwDI15K0XAIn3vyRXTnScfkbK1mS7yAFkspgVpFWozAqcJUWQBq5455qhhcO76GTeORuX0cy4iA7z7lcQ4hb0y = !this.m$$fWeTTrFe1KERwDI15K0XAIn3vyRXTnScfkbK1mS7yAFkspgVpFWozAqcJUWQBq5455qhhcO76GTeORuX0cy4iA7z7lcQ4hb0y;
                        } else {
                           label76: {
                              if (!m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision
                                 )
                               {
                                 ClientWorld var112 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                                 ClientPlayerEntity var72 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                 Box var10001 = ((Entity)var72).getBoundingBox();
                                 ClientPlayerEntity var73 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                                 double var79 = 0.0;
                                 double var77 = ((Entity)var73).getVelocity().y;
                                 double var75 = 0.0;
                                 Box var74 = var10001;
                                 Box var82 = var74.offset(var75, var77, var79);
                                 ClientWorld var81 = var112;
                                 if (((CollisionView)var81).isSpaceEmpty(var82)) {
                                    break label76;
                                 }
                              }

                              if (this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU > 0) {
                                 int var83 = -1661869041;
                                 this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(
                                       var83
                                    )
                                    ? 1
                                    : 0;
                              }
                           }

                           long var84 = 4639798331726364672L;
                           this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96
                              - this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 / 159.0;
                        }
                     }

                     double var117 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                     long var86 = 4598847156609680094L;
                     double var89 = 0.2873 * var8;
                     boolean var88 = false;
                     double var93 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var88, var89
                     );
                     double var91 = var117;
                     this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR = Math.max(var91, var93);
                     int var95 = -1661869041;
                     double var2;
                     double var4;
                     if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var95)) {
                        var2 = 0.0;
                        var4 = 0.0;
                     } else {
                        ClientPlayerEntity var113 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        float var97 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
                        ClientPlayerEntity var96 = var113;
                        float var114 = var96.getYaw(var97);
                        double var100 = this.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR;
                        Input var99 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
                        float var98 = var114;
                        double[] var10 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var98, var99, var100
                        );
                        var2 = var10[0];
                        var4 = var10[1];
                     }

                     MioType1362 var102 = var1;
                     Vec3d var115 = var102.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
                     double var108 = var4;
                     double var106 = var6;
                     double var104 = var2;
                     Vec3d var103 = var115;
                     MioType0527.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var103, var104, var106, var108
                     );
                     int var110 = -1661869041;
                     if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var110)) {
                        this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU++;
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0515 var6 = var1;
      if (var6.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         MioType0042 var7 = this.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
         if (var7.getValue() == LongJumpModule.MioEnum0649.PLAIN) {
            int var8 = -1661869041;
            if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var8)) {
               this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 4;
            }

            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var2 = ((Entity)var9).getX()
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastX;
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var4 = ((Entity)var10).getZ()
               - m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.lastZ;
            double var11 = var2 * var2 + var4 * var4;
            this.m$$UaWzG66HrKOFN6UWStiAt8uRwUM5du1tiStJZXPNxO3tSftY13RZpS3t6K9awC6T9MabEMFva7IRLYZ82VLTlXJ598EAxvl96 = Math.sqrt(var11);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioType0042 var4 = this.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
      if (var4.getValue() == LongJumpModule.MioEnum0649.SPEAR) {
         int var5 = 1517428458;
         int var2 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var5);
         int var7 = -1612696464;
         LongJumpModule var6 = this;
         MioType1253.MioType1254 var3 = var6.m$$HDHLJqGjb8AfSxfk7odUTSxhzU9NIucUNRDt8NfSXFtwsf7y0uF1OMuP6ac5Axtw1M3r9vKLO60r9J5fOJIYqnrZxiNziG0pr(var7);
         MioType1253.MioType1254 var8 = var3;
         if (var8.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((Entity)var9).isOnGround()) {
               int var11 = 1675578622;
               LongJumpModule var10 = this;
               var10.m$$zAcGXlG2raYw2CpsS1yBbNelQ5Unuh2AUeuDKwU4qaApB5DHjysZgr6V8x4AkAQUKF9KV2f2tMMTvAFAd2a2vRUImv5s1Kowo(var11);
            } else if (this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var12).isGliding()) {
                  int var13 = 1262329694;
                  if (!MioType0342.m$$EFqldQg2shL2M4Rne8cO9bL7gmrkQjRt3U6Fey3i9uI7UyEiE1ljnKCSifJAgmtPWm6kWuno7zpM4CcvYzwKoMQ4GbchQohNH(var13)) {
                     int var10000 = this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91;
                     MioType0042 var14 = this.m$$FwsjABo9qGWJgcwgKXJg92lm2iha0koWdeoUPs0GoiiCGUrrkKHwBP5BdYqnmfPyQVL4Z3ZzxXMzPvH9fsSd3fxM9dm5Mgwoy;
                     Integer var15 = (Integer)var14.getValue();
                     if (var10000 < var15) {
                        ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (!MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                           (PlayerEntity)var16
                        )) {
                           int var17 = 1065353216;
                           float var19 = 1.0F;
                           ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                           float var29 = ((PlayerEntity)var18).getAttackCooldownProgress(var19);
                           int var20 = 1065353216;
                           if (!(var29 < 1.0F)) {
                              int var23 = var2;
                              MioType1253.MioType1254 var22 = var3;
                              LongJumpModule var21 = this;
                              var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23);
                              this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91++;
                              MioType0042 var24 = this.m$$EblQhhFRiFQMzfdsZrFHJrJcUgH48rmr1idFXSS5PphWIIzwnArm5C5czTmy2rXGmTKxyOiu0fGHSkjqR8HV0ceOsfEYHGnlp;
                              Boolean var25 = (Boolean)var24.getValue();
                              if (var25) {
                                 var10000 = this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91;
                                 MioType0042 var26 = this.m$$FwsjABo9qGWJgcwgKXJg92lm2iha0koWdeoUPs0GoiiCGUrrkKHwBP5BdYqnmfPyQVL4Z3ZzxXMzPvH9fsSd3fxM9dm5Mgwoy;
                                 Integer var27 = (Integer)var26.getValue();
                                 if (var10000 >= var27) {
                                    LongJumpModule var28 = this;
                                    var28.disable();
                                 }
                              }

                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 100)
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1470 var1) {
      MioType1470 var2 = var1;
      PlayerInput var3 = var2.m$$hj5oyKTZFzggN0KaFF0r24SH0jWRq33IpInpLwM69svQenG6ybdNhzrLPJM0YhlUtpzSxzQcnW8dZTR6YnMFhrWa698wr3sqq().playerInput;
      if (var3.jump()) {
         this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9 = true;
      }
   }

   public boolean m$$KOKxj6b3ft7PUEavTj9ScjJcuzJb1pUWgURF7Swy0kr3CwnwqbYrkfAdwl2NVO4dBAADFaNgrCFFm48bgemTREkpCipqgo31B(int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((PlayerEntity)var2)) {
         MioType0042 var3 = this.m$$kw4iQ5mIlHpd0hYchOdy3QOaKdg1oWMv37eQwWcdZ0lvSicrAXUrsC0ElgvLjq082QETyz0h7F8FoP5l9yr0Qf7Jfyo24yBgj;
         Boolean var4 = (Boolean)var3.getValue();
         if (!var4) {
            return true;
         }
      }

      return false;
   }

   public boolean m$$INrlSwSKCnYmyvqVxNJZYowIPIYbEbMYdDPwUuXMwyQd34eKDNNafEzwJdIXVLmPrws3UwypXxg6UaQdxC7zXeXsoUl0ioBg7(int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var2 = ((Entity)var4).getBoundingBox();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var6 = ((Entity)var5).getBlockPos();
      double var10002 = ((Vec3i)var6).getX();
      double var10003 = var2.minY;
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var8 = ((Entity)var7).getBlockPos();
      double var10004 = ((Vec3i)var8).getZ();
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var10 = ((Entity)var9).getBlockPos();
      double var10005 = ((Vec3i)var10).getX();
      long var11 = 4607182418800017408L;
      var10005 += 1.0;
      double var10006 = var2.maxY;
      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var14 = ((Entity)var13).getBlockPos();
      double var10007 = ((Vec3i)var14).getZ();
      long var15 = 4607182418800017408L;
      Box var10000 = new Box(var10002, var10003, var10004, var10005, var10006, var10007 + 1.0);
      long var17 = 4502148214488346440L;
      double var20 = 1.0E-7;
      Box var19 = var10000;
      Box var3 = var19.contract(var20);
      Box var24 = var3;
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return ((CollisionView)var22).canCollide((Entity)var23, var24);
   }

   private MioType1253.MioType1254 m$$HDHLJqGjb8AfSxfk7odUTSxhzU9NIucUNRDt8NfSXFtwsf7y0uF1OMuP6ac5Axtw1M3r9vKLO60r9J5fOJIYqnrZxiNziG0pr(int var1) {
      Predicate<ItemStack> var10000 = var0 -> {
         int var2x = -1024422903;
         ItemStack var1x = var0;
         if (MioType0373.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var1x, var2x)) {
            ItemStack var4 = var0;
            RegistryKey var3x = Enchantments.LUNGE;
            if (MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3x, var4)) {
               return true;
            }
         }

         return false;
      };
      boolean var3 = true;
      Predicate<ItemStack> lambdaLocal2 = var10000;
      return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal2, var3);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1253.MioType1254 var1, int var2) {
      MioType1253.MioType1254 var4 = var1;
      ItemStack var10000 = var4.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
      ComponentType var6 = DataComponentTypes.PIERCING_WEAPON;
      ItemStack var5 = var10000;
      PiercingWeaponComponent var3 = (PiercingWeaponComponent)((ComponentHolder)var5).get(var6);
      MioType1253.MioType1254 var7 = var1;
      if (var7.c() == Hand.OFF_HAND) {
         int var9 = -1867425045;
         int var8 = var2;
         int var27 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var8, var9);
         SlotActionType var12 = SlotActionType.SWAP;
         byte var11 = 40;
         int var10 = var27;
         MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11, var12);
      } else {
         MioType1253.MioType1254 var13 = var1;
         MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13);
      }

      PiercingWeaponComponent var15 = var3;
      ClientPlayerInteractionManager var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      var14.attackWithPiercingWeapon(var15);
      Hand var17 = Hand.MAIN_HAND;
      ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var16.swingHand(var17);
      ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ((PlayerEntity)var18).resetTicksSinceLastAttack();
      MioType1253.MioType1254 var19 = var1;
      if (var19.c() == Hand.OFF_HAND) {
         int var21 = -1867425045;
         int var20 = var2;
         int var28 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var20, var21);
         SlotActionType var24 = SlotActionType.SWAP;
         byte var23 = 40;
         int var22 = var28;
         MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23, var24);
      } else {
         MioType1253.MioType1254 var26 = var1;
         int var25 = var2;
         MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26);
      }
   }

   private void m$$zAcGXlG2raYw2CpsS1yBbNelQ5Unuh2AUeuDKwU4qaApB5DHjysZgr6V8x4AkAQUKF9KV2f2tMMTvAFAd2a2vRUImv5s1Kowo(int var1) {
      MioType0042 var3 = this.m$$EblQhhFRiFQMzfdsZrFHJrJcUgH48rmr1idFXSS5PphWIIzwnArm5C5czTmy2rXGmTKxyOiu0fGHSkjqR8HV0ceOsfEYHGnlp;
      Boolean var4 = (Boolean)var3.getValue();
      boolean var2 = var4
         ? this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9
         : this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91 > 0;
      MioType0042 var5 = this.m$$EblQhhFRiFQMzfdsZrFHJrJcUgH48rmr1idFXSS5PphWIIzwnArm5C5czTmy2rXGmTKxyOiu0fGHSkjqR8HV0ceOsfEYHGnlp;
      Boolean var6 = (Boolean)var5.getValue();
      if (var6 && var2) {
         LongJumpModule var7 = this;
         var7.disable();
      } else {
         MioType0042 var8 = this.m$$BjiQiFaNuuUqc9wAmxYRBIcPz6xYzZMvov5JKZvamHk98XyLyqqWcELxMdOwnllQgtBCyQuxlQpm9vGewRvlxikieuNcRy0id;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9) {
            int var12 = ((599442609 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
               - ((protectionSeed ^ var1) & 0xFF);
            boolean var11 = true;
            MioType1739 var10 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var10.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var11, var12);
            this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9 = true;
         } else {
            this.m$$yijDMxHPohYXq2OTPM1x2I7hIpGdAd2l3GtBFTS6gweWRGGYabwQoAsWmVpbvPRue2NwyvTLPethWu5Y29tqdi8hkbyNS6be9 = false;
         }

         this.m$$ISmJ75rxTj9TJIzI9KyuYs79aHGetWVV2uZmPxwXDPgsAe4txNycWHSmHcBMIphy5vyvK1LmQ8UVaUin9TvWImdoqZtFx5n91 = 0;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u0013>\u00ed\u00ef\u00c8\u0014}\u00c9\u008c\u009b \"N\u00ef)\u00e5`e5\u0091{x\u008c\u00ca\u00d4\u0081\u00f9", "\u00bb\u0093\u00dc\u0097r\f *"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -5655558418618345955L,
         -4356448152602164522L,
         5474741660156350905L,
         4697623997882824078L,
         2537959621096287431L,
         9017433448407449598L,
         -6855023391687849501L,
         -2247055926837286095L,
         4843473491158151066L,
         -2575732958935010937L,
         -4257867948140586683L,
         -2365313310777097262L,
         -1492088796612784603L,
         2323491003723734651L,
         -4776467235364710467L,
         240912953664923242L,
         -6024196756769182707L,
         -8413834402449363543L,
         -7742373099563005050L,
         -5315046028957977144L,
         -7022996964438500777L,
         -5596687172679597543L,
         3530508177984890524L,
         -8143621476609559985L,
         -2266891151772280307L,
         222820674267477836L,
         5406043223094236639L,
         9117262323504118869L,
         -4980665748254915694L,
         -3344990252902633353L,
         6042089725457577408L,
         2959706611907001599L,
         -2328809524941589657L,
         7210059533178811948L,
         -2338671273035148412L,
         -8884284106500269425L,
         -3436046302758779007L,
         3697786410094911078L,
         53355304968752298L,
         -890859635043230557L,
         -7954872059266998791L,
         2140810633029903470L,
         8527827022649703773L,
         7557096321184119699L,
         7580681827718793637L,
         -7670629501482126983L,
         5257276317857061841L,
         6156880450240384821L,
         5279902301839904683L,
         3586599825408776729L,
         -8412506451794222646L,
         7530115924480411035L,
         -2223317298536353410L,
         5678933155787213022L,
         -708053195542721297L,
         -2484302658541912350L,
         7934565582199258235L,
         4839924407142471837L,
         -3276913694302679495L,
         4164244496740327126L,
         -3707264258953951114L,
         -8009495479420407262L,
         7785350732992798761L,
         -1995734778983015576L,
         -6214547356544388655L,
         -4598077981728386085L,
         8271243012113833264L,
         -1145341136777813645L,
         -7906710879529984766L,
         -7956405244673687493L
      };
      g = var2;
      Integer[] var3 = new Integer[70];
      h = var3;
      long[] var4 = new long[]{
         8425952008426625152L,
         7861491519169047058L,
         969685653446168971L,
         4486866830724476412L,
         8419741207600949410L,
         7354284892242384602L,
         4221895937173041551L,
         2188468446153033388L,
         6106663778188960109L,
         4953023134831896901L,
         1769868893413505830L,
         1792668064469178307L,
         6506116740804608319L,
         2789437722106848688L,
         6508433046046270193L,
         4906623887746349958L,
         5944433018271530046L,
         2392823612497624887L,
         6828536909755574118L,
         6201069970428942162L,
         2910100298535304490L,
         2275571006183955512L,
         8170118558124361520L,
         1182909287602445163L,
         3379678862120386301L,
         5834759244157443192L,
         -6207304917790054799L,
         5725433393137701760L,
         7967547613649414066L
      };
      i = var4;
      Long[] var5 = new Long[29];
      j = var5;
      Object[] var6 = new Object[]{
         "I\u001f5>o[B\u0010$q\fVW\u0016",
         double.class,
         "&vH\u0019GJ(\u007f\u000f\u0011@Qe~BPf_\u001b[\u000f\u0000Zd:x!<WM\u001cx\u000e\u001cBIxuU7l\u0011\u0019C.Djly\u007f\u000f\u001dFm\fA'\u001c\u0017B \"R\u0019{A#c\u0007\u0012\u001bp1IW2^R&T\n:h\u00153}\u0004=dL=]+BKU,$\u001e&_w9z\fL}o\u001cV\u0007\r|",
         "x\u0010wYy v\u00190Q~;;\u0018}\u0010E(|G\tbw\u0019B\u0010\u0014\u0003YwP@!EA&!B1Ae;mA\u0016bZ\rb\rjGR\u0004s\u001b\u0010sC\u001d|\u0005\u001a\u0006U\n|!\u0001Z@\u000eo&/\\I<$-!Ba%&\u0002\u0001ve5P#jUs~o>/BY6c\u0001n}#,\\$\f_%",
         "I\u0017XIc\u000eI\u0017O\u0015o\u0001S\\O\u000bo\u0014T-\u001bS8",
         "\u000b\u0005\"s\u001e\\\u0005\fe{\u0019GH\r(:-{TPkI\u001dW\u001e\u0015n]8ER)=*&x?R_k\u0010v\nTnsG\u0000\u0016,4N\u0015^\f.Zt6K\b\u0001]U3IP\u0007g\u007f&x4&Y&\u001cG(*M-;A\b$cy=t>&uU\u001fw\u0015\nBo\u000fq\u0013/cu?p\u0002)5+$",
         int.class,
         boolean.class,
         "<\b5.c\f2\u0001r&d\u0017\u007f\u0000?g:4\u001f7o\u00199\u0002\u0014\u0007\"49Zc_s(F\u0019;\u001dO\r\\\fb(S\u0004B\u0013#\nh\ry\n( W c.\u000b\u001dp6P\ri\u0005+0>\u000b\u0015\u0001)\u0012k6%9]wK\b\u001e\u000e\u007f3LQ\u000b>C\u0006R3\u00185\"\u0005C(\u001eU-${\u001b<\u0002|\nn",
         "J\u001b \n\u00134A\u00141Er:J\u001f5\u001f",
         "?K1cZ\u007f4D ,6|:F\"c\u001a",
         ";4\nY9\u00015=MQ>\u001ax<\u0000\u0010\u0013\"\u0002\u0017U\u0000h94\u001bLAc\r\u001e\u0001fd\b('\u0017]\u0006\"8a!C\u007f\u001a_0\u0004\\c\u001e\u0002/`IX\u0004;\u0007\u0012cx<7\f)\u0010W#^0(]b4%\u0000\u0007PGc)/$b~\u0019\u0019 5Od\u0007\u001d\u0018\u001b@P#'\u001a0P\u0007\b\u00023\u0004\\\u0004a",
         "XhG:\u0010bXhPf\u001cmB#Px\u001cxER\u0002\"H<",
         " b}}?i.k:u8rcjw4\u0012T9@?X4h\"HaV\u000338A\u0006$%D\u001cdeWo4\u0019\u007f\u0010#3a96<YnT\u001fW\u001ev037j\u001fW:3*i4s/r\u0003J\u0015Q\u000fs!L6t3q\u000b_\u0019|;\\$l6W`P'p%t>N\u001bV\u001aj\u0004i\u007fd`G`",
         "b\rR\\\u001b\u0006b\rE\u0000\u0017\txFE\u001e\u0017\u001c\u007f7\u0017EOV",
         "u\u0001Z\tFL{\b\u001d\u0001AW6\tP@MHB\u0001'&}BA!\"\u0000mAO5\"*dzl\u0010GUF\u0017(<\u0012\u0001B\u0017J'2PuzI\n\u0002]FQJ\u0006\u00060{Qr+-&XtL\u0013\u0001\u0010X\u0017s\\>\u0007k\u0013\\&2\u0006\u001beu*A<BuKW>\u0007ms,=\u0000<ms-*\u001f+]",
         "t\u001aOG&)t\u001aX\u001b*&nQX\u0005*3i \u000eZyq",
         "9^-o)H7Wjg.SzV'&1d\u000eBIR\u0018\u0014\u0001k2r\nh:]0L\u000f_\u0013u:{6se\u000b7X9\u0013\u0012h77,Bl_DJ\nu\u0007_2;1\u0014`\u0003SQ*\u0012#Y75to;KST\u0006~\u0001\f1m8u\u0011rkV\u0005s6X@@\u0015w\u0003lek/E\u0017LM@$",
         "e|9\u0013t\re|.Ox\u0002\u007f7.Qx\u0017xFz\t-",
         "\u0003\u000bk\u000fj!\u0003\u000b|Sf.\u0019@|Mf;\u001e1.\u00116pX",
         "?\u0007\u0010\u001bU\u001b1\u000eW\u0013R\u0000|\u000f\u001aRy7%'[\u001awB\u001d\u000f{EP3=\u0006o\u0010rLd%Z\u001dE% UI\u0002\t\u001a0\u0011V u1\u001c\u0004X1~;\u0010UK\u001c~;\n&Y\u001c]'!\u0003j1}#\u0017\u0015WNq=\u0003\u0000U7vC`\u0005V \n-&2t\u001a[\u0012f7\t;p\u0011\u0006[{;}",
         long.class,
         "V\u000b@\u000ffxV\u000bWSjwL@WMjbK1\u0006\u00128)",
         "\tY\u0006x<\u0015\tY\u0011$0\u001a\u0013\u0012\u0011:0\u000f\u0014c@ei",
         "\u000f\u000f\u0002<\u00068\u000f\u000f\u0015`\n7\u0015D\u0015~\n\"\u00125@!S",
         "{}:\u0019\u0005I{}-E\tFa6-[\tSfG\u007f\u0005Q\u0017",
         "\bmL}\nR\u0003b]2`Q\u0017nVy",
         void.class,
         "&#pl\"b(*7d%ye+z%8C17'W\rj\u0019 ,n\u001c@~\t<1\u0005_\u0012\u00022X\t[&\u00142D\u0018z\u001f<\u0007w\u0002K(3/D(8)~\u0004K\ng,\u0003+[\u0012T\t\u000f\u0014gse\u00015;`\u0019w\u0019,\u0007d\u0003Y*\u000e(p.kx(*u\u0006b\u001a\u007ffU':;\u0007&9~",
         "LO\u000eFf|BFINag\u000fG\u0004\u000fNC\u0012\u001bbmgqs\u0012nn?pO}YCa T\u0013TgXpmFByk\u007f\u0014Bk\u001du]OFDS;GbEBY:%jEXOaxignyaf\u0019\u001fQLE&Ba\u0017{:#Py\u0017aLc\u0019kOj]`y^Mhj'\u0016F\u0018}W",
         "|\u0018\u0007,~|w\u0017\u0016c\u0016|y\u0018\u0005",
         float.class,
         "Gw\u001eq*gI~Yy-|\u0004\u007f\u001481^P~\u0001d\u0017M]u\u0004rpjd$\u0000i\u001bQ\\c\u0004s\u00028\u0019*@V\u0004yfdt,t_]Sup2AhX\tn4mCJHr\bbCc\bM\u0017;Ga\u0007y\tdg&WK(g@@T{5l\u001byaY\u0013Z\u001c t,\u001a1]]YJ7",
         "S}/kB\u0003]thcE\u0018\u0010u%\"a4s_SB\u007f!_QeQ\u001f\u001bHLt\\q\u001f\nIdQ\u0013=j\u007fKq`\u0019\\hv7s\u001a]kv_\u0019/V*G@]-X`FGX\n\u007fo70i.gQut\u0018TJRXoJ%uMTBi#zA@h~\u0006t|vS\u001d/z*3ve",
         "KI\u0016b0TE@Qj7O\bA\u001c+\u001fSc[ti\u0010vKO]=4\u000eN\u001aj\u007f\u000ftP\u0014\tF8wNgZe\u001dtGU\n?`yC\u001biM\u000exI\u001eL7\u000fOH\u007f[Y\u0014PS\u007frB*cHzS{)uwB`B!C\u0016ij~jy\u001eVSI\f\nc{\fw\u0013\u000b\u0015UOx.",
         "f]>1xUf])mtZ|\u0016)stO{gx+&",
         "R\u000fQ\\\u0006B\\\u0006\u0016T\u0001Y\u0011\u0007[\u0015\u0002jq/\u001dg5i\r/\u0016\u0004)l[\"'\u0006-Ys\u000b(wY^w\u0010*A\u000e\u001f\u000e\u0012Is\u001a\u0019s\u0013\u0015rWax Jb%\u0015}\t3S)U^ZH\u0001\u000e|L,2\\\tbG_NW\u0000\u0019{X\fG\u0004IR[:K)]\u000f[\fw!ZP-4\u0005(",
         "H\bXZI!F\u0001\u001fRN:\u000b\u0000R\u0013m#V\t\f\\E\u000fk\u001d\"{F}AY;vj+b\u000f=D\u00119p\u001dGXU\"L\u0017\u0017ub,c9Axx>S\u0014=Ee\u0019\u0016#\u0013UJ9\u001d\"/FA\tP'\u0012\u0004\u0017>SX;SQ\u0003g\u0001\u0014TAxm$$DG\u000bi\u001e\u0018Ga4@^\u000fbQ",
         "!\n",
         "sa\u0013A\u0013z}hTI\u0014a0i\u0019\b3L'Nv^\u001b#lC\u000eX)tM=_t\u0017F}F[v\u001d@&Uk[6]]2Ig(ViSq\\\u001c$OUr\u00194XJ2rf.m{TD\u0015<[k6l@L@+F\u000ef\u000bTfw~j\u0010sHbOe\u0014tZNPtOYNWIa\u0002",
         "2\u0017=d\u001cq<\u001ezl\u001bjq\u001f7-\fZ;J}o\u0013)\u0007D&^\u001bV\u001b9^O\u001bW'\u0004G9@Kg$p8\u001cr\n3#k3}/\u0013YM\u0011g\u001e>ZH6jk8fn\u0007|=G`E4Dm\bra:v\u000b\u0004T[$f>\u001aAaCv5\u0011*K#+=>@B\u0005p>JEg1",
         "W6\u0011.!\rY?V&&\u0016\u0014>\u001bg!(\t8Z\n\u00022|\u001el4\u0019;\t=w-,\u0007o=Y(: \n?F\ry\u001aQ\u0002|9\u000eP\t0{,:Um\u0005^9*\u0007^+j'\u0018P\\cu\u0000\u0006$@e}*=4_\u0001y\t2P\u007f\u001en\u0016yRw6l0{#k%M+\u001cURcM6\u0010",
         "P|j*#\u0004^u-\"$\u001f\u0013t`c#!\u000er!\u000e\u0000;{T\u00170\u001b2\u000ew\f).\u000ehw\",8)\ru=\t{\u0013VH\u0007=\fY\u000ez\u0000(8\\jO%=(\u000eYa\u0011#\u001aY[)\u000e\u0004\u0004-G/\u0006.?=XK\u0002\r0YxT\u0015\u0012{[p|\u00174y*lo6/\u001e\\U)62\u0012OP=`\u0013\u00022^Cq)\u001e\u0005Tq/&\"\u0002H_\u001d\u0016'/OM\"s/\u001e\u000f]\u0007\u0016>/Si%7=*~~\t6y\u0002Il\u001ew?ZJz\u001e~\u001d\u0006pZ\u001d\rz8I.1.\u001d\tXV\u0017>\u001b3lK)\t)\u0000gj\t(\u001b\u001fn\u007f24}\\s[-\n",
         "u\u0017\u0002fTvu\u0017\u0015:Xyo\\\u0015$Xlh-G\u007f\b,",
         "D\bD+H5D\bSwD:^CSiD/Y2\t6\u0016m",
         "\u0019\u0013;\u0006z>\u0019\u0013,Zv1\u0003X,Dv$\u0004)~\u001a!o",
         "\u0017mGg{w\u0017mP;wx\r&P%wm\nW\u0005z ",
         "V}gTz\u0015V}p\bv\u001aL6p\u0016v\u000fKG\"H&N\r",
         "W\\/*\u0003C\\S>edAIX>._",
         "A\u0001q\nRn_\tkE\u001anE\u0003s\u0002\u0013u\u00050u\u000e\u0018rH\u0001s\u000e",
         "\u0014\u0012\u0013']4\b\u001a\u0015}-(\u0017\u0016\u0019'A\u001aCRC~\u0015MF\u0006\u00018Nv\u0007\r\u0015|-",
         "#IBE\u0013 l\u001f\u001cMz\u007f5S,I\u001ec>/NL\u0002f0\u0014\u000fG\u0016\"S",
         "GCrx\to\\\u0011dpto\u0017VuBOiV;VX:O`\u0005MQOl{\u001cxm)lU\u0019nJLnJ<-p\u0017Sp\bZ:Oaw\u001dn?+TR\b~m\u0018zf\u0016L:\u001a2y1RN\u00064q\u001bi^\u0019Pu8f:9Ob'-81g`\u0001/I-tA\u001aH?\u00142A\u0007D\u0000HfC\u0002w;\tmWF\u0014<\u0018rC\u0019/}\u0013f\u0007z",
         "c,qT${(6y@Y|tg@k\br\nvzw?x8(uK8d\u0016\u001aEN\u0015c\u0004% F$#\u0014\u0000EW\u0015\u007f \"dT\u0010R7\u000ee\u00108e%\u0019$V`f3\u0019-t<\\\u0013\u001a^\u0013\u0002eg6}t3t\u001f\u0010mr\t@\u0002.Z@:K#\u000e{r%B65g\u0014f_\u0012*Y+dx`'m\u00177b8 \u001cP6$20 E8hX0s\u00163bd%}ZY",
         "2\\ED.X)\u000eSLSXbIYM4A\u0002=fN\u0011e48ebi\u0000\u0017?\\U\rL\u0017\t\\}\fR$\t\u007f~-\u0001\"/Bu\u0019m5\u0005\u0018m+V!+LX/C\f\u0005FEnG\b\u0019\u001e\u0007.\u00072=\u0019c+p6\u001e\u0019s\u0017F$\u0019FQ=w\n\f~\u0006\u0016lsZNG>S?(q</S3\t\u0019\u0007\"G)U#^8S*T]]8D'e",
         "=x0^\t\u0019#~ \u0004k\u0019?k\u001b\u0006\u0017\u0003\u0005p\u001f\u0003\f\u0011%\u0017m\u000b\u0013\u0000:,,\u0000\u0007DYrl\fV\u0005dg5\n\fx",
         "_I\u001b!\tQZI@sx\u0005\u0016Z\u001cvI.GJO[\u001f\u001f~4@R;?f\u001bbvB/xJ]r\u0015^GFGt9*a4c~\u001e-a']a>\u0011E\u0007L\\\u0012!\u0007\u0013B_\u0005\u0000[8kO\u0013\u001bH,Kh?0\u000b(AQ!/\u000b\u0013o %$U\nMI28XHd\u007f\u0007)b?Y\u0011\u001a\u000bT\u0012\u0011o\u0019\u000bC\u001f ",
         "GeQg\u0014\b\u001f*\u0000\"%\u0001\u0010hQ~I3@+\t$%\u0001@\u007f\fd\u0018\u0014\u0019yV\u0019@Y\u0016)L$U\u0000\u0010s1",
         "KF5C-3\u0010\u001e.P\\.VUbN\u0005:;\u001c5qbr\u0001\u0016\u001dP8\u0005A$4h\u0010w\u001e\t*\u001f0,%C7h35C\u0014\rM-%&\b/L\u000e%9>lt\u0011(\u001b\u0003\fL`1\u001389B0u&\u000bj|=7\u0004>(A\u0001\u0015\u0004\u00135\u0011\u0013\u0013J\u0014\u000bs&\u001a%\u001b\u000fV\u0007*4I0.m6\u0001\u000b=E.w\u0003GS\u001203\u0002\u001ahS;'FynOd'\u000bE=U< z",
         "N\u0003qjJ\u0011K\u0004!e8yf\u0004\u0010JY@M\u001f|A\u0005\u0012\\<\u001e_\u0007r{\u001b%`]\u0013\u001f<&iI\u0013{<{{qpS\"\u0011&Grk1(pEO`B+'vFl\u001b\u000eatQ{\u0013\u001cG`P},pQ|NbC#aJE\u001e?&FhmLE\u0010@x@h;1\"x[B0\u0001\u001bV\u0015\u0018\u001d1\"\bJK\u0015A'TSZ\u001fzf_G\u001e|",
         "\u0004hEM\bXG)G\u0001fVXi^X\nd\b%\u0000\u000eZ3HsUQVPUdP\\f\r\\lN\u0000\u000fUS%N?",
         "\u0011~7Qzs\u0013yqI\u000bi\u001c<)Rg[Jqu\b7\f\u0011$,_t3A'+P\u000bc\u0013/x\u000b`}H;$56mI,8\tew\u0011+I",
         "Q_cyy4\u0019\u000ew*\u000bk\u0004\u0019O\rKJjL@#a>a[T1em\u0017Rc\u001cWUXU}\u001c:HiHd\u001cMTdI?\u0007eUx{s>p`\u0017D7<E7opr\u00195gC\bF1wq\u0011p4;:pkqH\u007f3t\u0019w2/LLidv'q\\XTI3jA\u0010MuA7bPMlzviD\t\u000f=esD\u000f40qi\u00185",
         ".~\u0013\u0017K*j'Y\n*wybJ\u000eLr3\u0002I\u0010zJ\u0016\u000eH\bs(\n\u000f@@dMe2D\nxvj\u000eW:eS*\ru,m^\f$D\u0017VW\u0004\u0017G \u001bi\u0005\nd5`T1\u0007r\bmR\b\fH2K-/.v(\u0013#4\u0012o2C`+\u0011p:iT7wgO{ke\u0012Up\u0017sm\"XLDi5%)LFj--\u0012\rM~iNK\u001bDvd0H\u001bS{U",
         "\u001cpK<Hu\u00195I2\"*VfI\u0016Yt'\u0017A\u0018k=15]4\u0012\n\u001b5|\u0006X\u0004\u0005\u0014\\2F(K\u0007b\u000fX\n\u001dt\u0011ic*'-B\u0011\u0019\u0014\"\u0017]2\u001d\u001e\u001e7@$m7Gzdl]\u0006\u00061Z\u0016i\u0000F\u0011X)l7\u0014 E4l\r>\tl\n@\u0001K6xfA=+\u0010\u0010VLq@+Po\u0012.\u0013# jN7\u0002)\u001b+E#FJ\u001d7\u001a#\u000bvN-B$z",
         "R+3>8U\ndb{\t\\\u0005&3'enWgix29\n1=$8G\t1*)\t",
         ":VM\u000f>w)\u0011\u0018\rSn\u007f\u0006\u000e\u00104w\u001fr1\u0013\u0011S)w2?i6\np\u000b\b\rz\nF\u000b \fd9F(#-7?`\u0015(\u0019[(JO0+`<d\u001b\u0005/u\u0011J\u0011\u0018nq\u0015VIZ.1/rN>+F+QN.\u0017p9V\u0011\f=A\u0017C)[\u0016Zn\u0015\u0019\u001a>e\"g&a9m(K\u001a\u0010mg!FtP.p!D\u001f\u0013orm*I\u0000kg\"\u0016\u001a\u001a3`S",
         "\u0004y8[2\u0012_rh[T\u001fT~\n\u000f0\rT\u0002j\u000f-\u0000\u0006k2\u0000d\u00009",
         "\u0014\u0007\u0000\u00128g\u000fU\u0016\u001aEgD\u0012:*\u0014i:\u0003\u00006#c\b]\u000f\n$\u007f&o?\u000f\tx4PZ\u000788$u?\u0016\td\u0010W\u001e\u0015\fI\u0007{\u001fQ$~\u0015l^\u0017|}\u0003lW5 G#o$R\u001e~WC\u00075/o/e\u00173\u0015[2[ \u0001&P\u0013{\u000139Y\u0006@\u001dUzD\"_#jyn\u0010F\u0005Q8e\u0004\u0002f\u0016+\u007f\u0004\u0004]\u001b?eX>\u0004\u0001+fY@\u0007\u0001<kh",
         ":CQm\u000eTr\u0012E>|\u000bo\u0005a\u0015-\u0005\u0011\u0014[\t\u001a\u000f#JT5\u001d\u0013\rxd00\u0014\u001fG\u00018\u0001T\u000fbd)0\b;@E*5%,lDn\u001d\u0012>{\u0005(E\u0011({\f\n\u0019+\bx\u007fm'\u0012|T\\\n\u0016\u0003\u0004rL\f,7\u0019L{>\u001f<8lZ\f\u00005-WFjC(\tHxU\u0000\u0000>E\u0007n\r\u0014$\u0019=i\u0010\u0016;J\u0006(\u001b\u0002\u007f)_>\u0012\nrW\\>\u0005\u0007C",
         "3t{\u0016\"<k;*S\u00135dy{\u000f\u007f\u000705$Y#Pn}%Yu<{ow\u0014\u0013",
         "ddS90g\u007f6E1Mg4qO0*~T\u0005p3\u000fZb\u0000s\u001fw?A\u0007J(\u0013sA1J\u0000\u0012mr1i\u00033>t\u0017T\b\u0007Rc=\u000e\u00105iw\u0013Z%1|Z=P8px^!\bz08d\u0005\u000f\u001e5O`&\u000f\u000e\tyr!P,#H\\4h{\bS%bX: li\u0010gA<`(3V+*; '5|,:t,\t/6bs]I/0n\"fD;*2\u0018",
         "\"yy\u001c.89+o\u0014S8rlC$\u00026\f}y85<>#v\u00042 \u0010\u0011F\u0001\u001f'\u0002.#\t.g\u0012\u000bF\u0018\u001f;&)g\u001b\u001a\u00161\u0005f_2!#\u0012'\u0019j\"5\u0012.;6\u0018\u0015\u0011]\\\b!a=~;90\u0019\u001bn=\u0003\u0004\u0004%Y\u000f0\u000f%\u0005x=/\u00060>d[l\u001b\u0014!Zdo1&8|_.:2|\u001fX?%&#$\u001941b@c\u0016,3:!dX29^\"t\n7l !t\u001d:]",
         "&9=g`>8k8d\u000e?rx;Gi#d>\"bG>\u0003\b\u0019kk'\u0000i\u001ebC0.h&kC\u001c\u0006\u0012\"j?a4\u001b!ig$'9xrKj\u000ed)No\u001d.\u001eym~\u0007\u0014l-R?\u0016c3xA1\u0018\u0000d-KB\u0018\u001a&\tu^\u0014\u001c,:Wc\u001a?e*g5\u0005>\u000bx\ri\"`e\"a|02(D",
         "K.\b\u0000\"(\u00004\u0000\u0014_/\\e\u0017=\u001d&>\u0011/\u0007:\u000bL\u0017\u001d-\u0010:1\u0015<\u0005\u0000'\u001b8\u0005-$\u0003:u\\?c\u0018@\u0002\u001cD;\u0000\u0010\u000f\t:c0!\u0010\u0004\u0005\u000f:L;=\u0016\u00037<6\n&&.\u0016(\u0003\u0015\u001a+,v:Gg'-\r\nF`\u0004\u000e/(9\u001e4:.\u0000\u0010o%N\u0015/\u007fc&\b1\u0006D\"-\u001cue\u00040w\u001a2Y\u0011>;p",
         "*\u001c|Tg\u00004\u001al\u000e\u0005\u000f*\u0014t\u0011[\b*\u000epm`\\%N`Pu\u0005#\u0014\u001d",
         "n\u001fGY\u0016y&NS\nd&;Yh&'3uKAZ\n?(-v,\r=K\u0017\u001a:\u000f!U\u001eV\u0013&).\rv>\u000b\u001eM;\u0014:\u001b2/\u0016QZ/<q\nR\u000b59t\u001bb\r\u001b'-3u&X/]<b-**Q\u001aQ**\rrI\u001b\u000b\u000b.r)q,\u0007;\\\u0014S\u0018\u000b$,LaaX/o\rHZ\u0019${I+\\\u0005{{\u0004\u0017\u000f\u001f#|u",
         "\u0018\tVm\u00143\u001d\u0017A8r?V[a\u0011#1(J[\r\u0014;\u001a\u0014T1\u0013'4&d4> &\u0019\u0001<\u000f`6<d-><\u0002\u001eE.;\u0011\u00152Dj\u0013&\u0007%\u0005,K%\u0011%\f\u000e\u0017\u001f1&\u007fi)&E\n\\\u000e\u00187=,L\b\"\u0003 \u0012{:\u0011\b\u00012Z\b\u000e\u0001\u0014\tFnM\u001c0\u0016xQ\u00117\u0003\nQ6\fj\u0000\u001c=4O1G\n\u0000!\u00167\u001dw_:\u001c>K\t\\:\u000b3z",
         "t\u0006$\u0012\u0007;j]0N95v\u0018+DU\u0007*Tz#B?&\u000e0\u001fW1jd0L\u0004:`X%BHP`\u000bvIBlu\u0005:#V2tUuHHi`\tK",
         "b.dJ$^g)4EV\u0002u4\tF\t\"sm\fq\n=M83v88_,:B\n(R\r5g$=g\u0016\u000ec\u0015<7\u001e1\n:\u0007C;-e4\u000416oz\t;6\u0016kq\u000b\u0007ji?}84U=hck\u001fD/*IoX@:\u0010v2+t,\u000bI:\u000eO\n\u001av,\u001eu5&;h\rw!kR0\u0002>!TY=\nj`*Z=\u001dgQ",
         "\u001e*h=\u0019\u001f\u0013>ra#ANhJ8\u001f~#\u0018WlNJ8;,\u0000yzXuS\u0016JuS\u0015[jrBR\u0002s\u0011\\E2yq2FU\r\u001be4\u001bv2zT n@0\u001fg\u001aZY[\nO?`|\\\u0006_\u001dM\u001c=\u001cT\u001f\u001c~\\\u0001% `i?*^\tR^\"=j;X\u0015?=LQ]N^!*l\u0013\u0019\u0006=\u0015",
         "hh~_]9t`x\u0005-%klt_A\u0017?(.\u0006\u0016@:|l@N{{wx\u0004-",
         "\u001fF\u001f!l\u001e\u0001\u0014\u001a\"\u0002\u001fK\u0007\n\tF*6U\u0019\u001be4\u001c\u001bW!A\u000b:T$\ny: A\u001cwm>(l\u001cpK3\u0001h\u0005 p+[\u0017/ [#\u0017M\u001c)`?\u001fb\u0004;O\u000b\u000e`\u00197CD_tZ6:4Zi_q{1\tp\f\"H\u001f\u001cV=3y\u0006Vu[0@5\u0002D\fKy\u0015ZA\u001dwl\u001b\u0016+",
         "0=x{jK=)b'P\u0015`\u007fWWjH#\fg{ \r&\u0018Bil1uo\\T\u0001J\u0017.jZ4L&6=,(4|\u000bor26\u00121Lg6\u0019\u0015\u0010Ien\u001f/:\\T\n>\u0011cfk\u00162\u0005hAm6<+<GX\u0000>=\u0010e[+\u0012\n*u]-7+0E\\<1}n^\u0017m\u0011t?t+>\u000b,8\u0005",
         "&PR\u001d^\u0013{\u0007WH;\u000f \u000eC=Z\u0017<4K;\\\u0016-\fAwUU}\t\\N\u000b\n.\u0001,\fTV-\u0013\u0010\u0019Z\u001aG",
         "\u0004dJ\u0001\u001cAO~B\u0015aF\u0013/{>0Hm>A\"\u0007B_`N\u001e\u0000^qR~\u001b-Ycm\u001b\u0013\u001c\u0019sH~\u0002-EGj_\u0001(hPF^E\u0000_BQ\u001f\u0003X\\TQ\u0016!\u0004ftReF:_\u0000~F!\u000bNxXV'1zefa\u0015\u0002qDF@'\u001dxQ}\\A^eubb~\u0004\u001eT>ZC\u0011GRd'\u0015\u001fY\u0002mN\u0018\u000fD\u0002\u0003\\\u0011\\ID?I\u001f\u0010#FzI\u0017\u0019@Yb]\u0000a",
         "\u00073RVDt_|\u0003\u0013u}P>RO\u0019O\u0003{\n\u0014ufW~W\u0017H(\u0000&K(\u0017sS&\u0003V\u0014sD+2",
         "\t H\u0006+OP%\u0013}?_GG\u0002\u0012g\\L{\u0017\u001c+6L(D\u0017!\nY&\b}!Y\n-\u0002A4WFG",
         "`\u0000$iNH8Ou,\u007fA7\r$p\u0013sdH~'\u007f\u0019;I(fCJ!\u0011/\u0017",
         "1{d:\u001fs3|\"\"ni<9z9\u0002[hu\"dP\f>'uoPg |a3n10}v/Rb*%q^",
         "PX&\u0005BzM\u0005%\u0013.qRN6\u0012Jp3W4\u0016J,MT4\u0001G\u001d",
         "z2\u0004s\u001aG\"}U6+N-?\u0004jG|zx_7\u0012+;,YgP\u0017.\"\u0015\r",
         ".BL\u0018CB-\u0002M\u001f!WxRo$pY\u0006CU8GS4\u001dZ\u0004@O\u001a/j\u0001mH\b\u0010\u000f\t\\\b\u00185j\u0018mT,\u0017K\u001bhy;;J_@N),\u000b\u0019\u0018M?,\u0002;Dw\u001f/q\\zNk\u0003R;K_\u0013%B=qk\u000e\u001bu\u000fB`/;T=]i:\u0000H[\u001et\u001e\u001fvdFJjOU\bSX8\u00023\u001fN\u000f>\u0005\u000f\n@CT\u0005\\YKIh\u0010R\u0015!I;CY\u001f\u001d\\5\u000f3\u0006J\\0OM\u0005JK=~",
         "oO\u0014\u001az*uN\u001a\u001e\u001ft(\u000f\u0016G\"vu`*wQckL0\u001d\\xJmN_%-_cNG@K}\u0018MdgPb[2ZZ/5X\b|rwK\u001d\u0007OsWdQ\faGSA\u001b'E{Lx[\u0004~oc]H\u0010z/}V\u007f,\u001bNwAm\u0016_@x:\u0012FZe*\u007fZ\u000f%to~\u001e\u0018Ly\u007fc\u001ev",
         " 2&\u000f9|%,1Z_pn`#v\u0013m|r)C.L\u001e \nm9e\f\u001c7P&Qy=\u001dQ\u001eL\u001b%\u000eT;*\u0007/\u0001ZcX}\u0010p\n0I\u001a\u0011wx\u0003\\\u0004)\u0000J>(!\u0010v}\u0014d|\b\u0002^\u001eS <r\u000b=X\u000777X\u0001I\u000b\u0002q\n\u0018gzt0\f\u0016S\u000e+\u00113<x;1!T!%8'MQ4{&}3R4l+L",
         "Fg5H\u0017aCx`\tljU;\u0019r\fM\u0016u\u0016VVo('\u0005\u0003\u000f]\u001dP>BPiC+7~ H#H\u0010d\u0010CIZ`\u0005\u000f6Ip\u0013y\u000bL\u0005/\u0001R\u0013`\u0006/\u0006]+u=\\aC&nGr0\u0005\u0012K!i:[\u0016T5*1`\u0000JHs\u000e`,S#L\u0018b+K?|\u00189\\p\u0012f6\t\u00013\u001fp\\\u0004\r7\u0015f`W\u0017o\u0012\u0017",
         "{\rx\u001f\u0018(#B)Z)!,\u0000x\u0006E\u0013|L\"P)+#\u0013)_B5x\u0007ua",
         "\u0016{I\u0018G\u0018^*]K5GC=Wi^m?uj\u001aOK>n\u001fkMY4(Tj_d\u0002u|\u001dhD\u0012q\u001fihO\u0012]f_h\u001e\u0016xlX\u007f\u001f#QGQNp\u0000k\u001b~\u0005RSXFil\u007f,_\u0014ck\u0018\u0001+Yep~\u0011XkiY\u0018\u0006+[zhc\no\u0018[\fa\bnB \tN\u0017iF\u001bHE\u0003-%B^L\u000b [A^[\u0006\u0011",
         "NbD;D^\u00118\u00183t\u0002[)k0,\u0002\u000fY\u001f\u001f5Z0@m5L5*Ih\b\u0010(\u0011Ij++\u0001\u0012E}\u0015\u00107\u0013yL\u000b:.LCO?;68CX\u0005\n+.\\m\u0004\u0005\u00155Az3$+N:\u0011l&<\u0011LX\u0004E9\u001ax@\n6\u0004\u001b5G0,Z\u0011hl5\u0019)\u0017jcUNY\u000b{\u001fe\u0017\u001b\u001c?!",
         "R\u00103V\u001d3LK'\n#=P\u000e<\u0000O\u000f\u0004Je^##RO6\u001c\u001f6\\\u0003\\\bA7\fL7\u0016\u001a#Pr",
         "\"z1&yu'edg\u0002~1&\u0015\u0019{\u007fqS7my{Y0\u001dkX}p:3\u00103qY572xxDh\u0002+9F#D5&9z,w\u0019h_jPk\u0015nfy{I\u0013\fcu_C72~CBof4]f{mg%z^!A3)SibI?\u0012['R`37[|}L\u0018W>wer;l\u007f|q6Xjc#q{d9y{v\n",
         "`E%p@6+_-d=1w\u000e3DLm\tY\u00115\fd>r\u000bvY\u0006\u0000^se\u00036\u0014Byda06Dqra.\u0015g,b\r\u001b\u0005y\"tD\u001e\u0000s9KO\u0015*l-?m%\tZ&L_\u000f;I#lZ\u0014\u0005Z-u|\u001a\u001e[*`Slc|8ug\r+@x4T\u0005\u0016F\u000e\u000f\u00018#Z+4@37\u001eH2\\l7StaF40\"",
         "\u001e\u000eW*|\u0004FA\u0006oM\rI\u0003W3!?\u001eC\nmphJ\u0007]3=\u0011V\u000f[iM",
         "\t(!IlO\u0011~z\u001c\tK\u001b>~AeyI\u007f\"\u001e6.\t&sD3\u0011\u000f(w\u001c\tL\u001d,z\u0017wO\u001d;w&",
         "\u0007!Yau!\u000b \u0015\"\u0016$Mi\u0004i&\u001c\r=2\u001eY\u001d$\b,\u0018D\u0002]\u000e*\u0018.\u0018>\u0015/\u0005k\u001b>\u001e+\u0015q\r,\b\u0005)f#\u0013\u0015#\u001fOz\b:$eG\u001bP\u0007\b\bk\u0004\u0003|\u001a?o\u0011/\u00013:&\u0007\u0002#P9R#,\u001fW\u001eI\u007f3:Xal\u0010\u0005\u0002+`x9 ,1Y*-\u0019=\u000bbk&\ryh?,*\u000b/R:i(\u0005E",
         "F\u0004;@]jK\u0010!\u001cg4\u0016F\u0005j\\\u0012~\u001a\u0018\u0016)6v\f\nm,iA\u0005-JY:Z\f\u0018B\"i}\n/^\u0003+A \u001cF[1@\u0014\u0001h^\u001cb$\u0016P\u000e?_.xU\u0001\u000fj(w\u0015]1SU}q\\h\u0001\u000e#V.iz\u0015\u001b|W\u001dz:6\u001d.\u0010\u007fS\u001b`\u0019\u0015|\u001a\u0018,V,A\u0018(G\u0015mCTF",
         "\u001d\u00100\u0011\u0000uE_aT1|J\u001d0\b]N\u0018[nV1|\u001a\nm\u0012\fiC\f7oT$L\\-RA}J\u0006P",
         "\u0011NJ\u0000GjOYB]>xHYKSWtqWKCS\u0012\u0012_\u0017RO.AEOU>",
         "|\u0003/-\u0014[4R;~f\u0004)E\u0002S\u001c\u0005^\u0016\u0018V-\u0007T\f2k\u001f?u/\u0001G7\u0006z(\u001bT7\u000bH\u0003\u0006D\n-]\u0016\u001eh6$z\u0018\u001ay]]h*\u000fS \bk$1j$\rD9\u001dQ\u00039\u007f\u00168.;\u001et\u0011\u0013e\t_X\u0000\u001ay\u0016*:\u001b\u0013x6\u001ab4'-\u0007\u0006O\u0006|\u0015Z\r}\u0011 .\u001b\u0006iUC(\u0007Yi\u0018\u007f{\u001d\u0001ni",
         "\u0006AK2k:_D\u0010Ia:BZz2u~R]F'{28]\u0015tp8\u0004H\u001b8\u001a",
         "s@?A\r\rh\u0012)Ip\r#U9]7\u0019i\u00155i\"+2$\u000b^KUM@(B\u0015\u00176\u0003iI.'?\u001c4gM-qC\u0007c2\"]5\u0019~H,^'\u0012\u0005\u001eRq@iP)\u0006bFbS\"\u000efA\u0014\u0002?/h\u0001&uI:V\u0001\u0004@\u001b%BD\u0017T\u0001\no\u001d%H0\u0013J>g9L\u0004w\u0001:\u0002\r\u000fcEY\u0005\u001c\u0010w\u001abD\u0017\u00043yeU\b\u0010lB$^\u001cT\u000f",
         "$iX$\u0010B\"%\u000bwzY/=\u0018\u001fA\u000bvc`u\u001b\n$)\\&\u0001R#X",
         "4\"]\u001d\u001aLlm\fX+Ec/]\u0004Gw1h\u0007^+\u001dokQ\u0012\u0017Nu3Vc",
         "Xh\t\u001a\u0019p\u0000'X_(y\u000fe\t\u0003DKX\"R]\u0017\u001c\u0019vT\u000eS \fx\u0018d",
         "-RM\u0018X.u\u001d\u001c]i'z_M\u0001\u0005\u0015-\u001f\u001d\\YB*B\u0015\n\u0018~yXM\ri"
      };
      m = var6;
      String[] var7 = new String[115];
      var7[1] = "java/lang/Double";
      var7[6] = "java/lang/Integer";
      var7[7] = "java/lang/Boolean";
      var7[21] = "java/lang/Long";
      var7[27] = "java/lang/Void";
      var7[31] = "java/lang/Float";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "LongJump";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you jump fast 'n far.";
   }

   public enum MioEnum0649 implements MioContract1193 {
      PLAIN("Plain"),
      SPEAR("Spear");

      private final String m$$YioHjbXxgKSNyowAxLAu8zcBAcIfYyHxwVfBSijJc5GcGF4coHGTssIUxqdB0VFJszvJPRzouPfzvdWDhzbeNJNGsc45oPxmS;

      MioEnum0649(String var3) {
         this.m$$YioHjbXxgKSNyowAxLAu8zcBAcIfYyHxwVfBSijJc5GcGF4coHGTssIUxqdB0VFJszvJPRzouPfzvdWDhzbeNJNGsc45oPxmS = var3;
      }

      @Override
      public String getName() {
         return this.m$$YioHjbXxgKSNyowAxLAu8zcBAcIfYyHxwVfBSijJc5GcGF4coHGTssIUxqdB0VFJszvJPRzouPfzvdWDhzbeNJNGsc45oPxmS;
      }

      // $VF: synthetic method
      private static LongJumpModule.MioEnum0649[] m$$RnVmxyanHJFDbwNZyANAT7DW7fPOsW6C9LGBmojgSyVXv8gTvTktufyz7rJjL1dDTgqdu1lSxnS4Up3v0RVQzcI5nobfcId2o() {
         return new LongJumpModule.MioEnum0649[]{PLAIN, SPEAR};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private LongJumpModule m$$I8bl8kODlgeJ4eMTHlK0iKS5DqN2uNP9cE8hcfb3PddtVOnDhtLzVrHVsOlrA7kSst5CuFD6plqax9ab8m8iTME5aj8cLBEZP;

      public VisibilityRule01(LongJumpModule var1) {
         this.m$$I8bl8kODlgeJ4eMTHlK0iKS5DqN2uNP9cE8hcfb3PddtVOnDhtLzVrHVsOlrA7kSst5CuFD6plqax9ab8m8iTME5aj8cLBEZP = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$I8bl8kODlgeJ4eMTHlK0iKS5DqN2uNP9cE8hcfb3PddtVOnDhtLzVrHVsOlrA7kSst5CuFD6plqax9ab8m8iTME5aj8cLBEZP.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
         return var2.getValue() == LongJumpModule.MioEnum0649.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private LongJumpModule m$$xAg0cgkFAB89jfGitIEn0Dw4qXWTY3Zn4dWf47rP5ldMRMzswf3KoUElvMvrLBnd7Zn51fyv41rxRYPJ3crgYnBrLCoE7Uu31;

      public VisibilityRule02(LongJumpModule var1) {
         this.m$$xAg0cgkFAB89jfGitIEn0Dw4qXWTY3Zn4dWf47rP5ldMRMzswf3KoUElvMvrLBnd7Zn51fyv41rxRYPJ3crgYnBrLCoE7Uu31 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$xAg0cgkFAB89jfGitIEn0Dw4qXWTY3Zn4dWf47rP5ldMRMzswf3KoUElvMvrLBnd7Zn51fyv41rxRYPJ3crgYnBrLCoE7Uu31.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
         return var2.getValue() == LongJumpModule.MioEnum0649.PLAIN;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private LongJumpModule m$$pvE8cbpo8h6ux08WTNj9Br9MSOyOaNnG2hdW2FaWkhfzwShf5k6DPOT62V5TNpQOgEgDE5iOiuPvtxcOA2Q0jWo9nDD1jdECd;

      public VisibilityRule03(LongJumpModule var1) {
         this.m$$pvE8cbpo8h6ux08WTNj9Br9MSOyOaNnG2hdW2FaWkhfzwShf5k6DPOT62V5TNpQOgEgDE5iOiuPvtxcOA2Q0jWo9nDD1jdECd = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$pvE8cbpo8h6ux08WTNj9Br9MSOyOaNnG2hdW2FaWkhfzwShf5k6DPOT62V5TNpQOgEgDE5iOiuPvtxcOA2Q0jWo9nDD1jdECd.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
         return var2.getValue() == LongJumpModule.MioEnum0649.SPEAR;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private LongJumpModule m$$IGqUTCSPYgxy0UTgvR0L6c6fzoXb1f3e5WGfbdyiiYcm6JryCYc0nfhglK2Ey5NMiJCzZ0nQe5dED784RRM0MoiGC1xiNzxHc;

      public VisibilityRule04(LongJumpModule var1) {
         this.m$$IGqUTCSPYgxy0UTgvR0L6c6fzoXb1f3e5WGfbdyiiYcm6JryCYc0nfhglK2Ey5NMiJCzZ0nQe5dED784RRM0MoiGC1xiNzxHc = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType0042 var2 = this.m$$IGqUTCSPYgxy0UTgvR0L6c6fzoXb1f3e5WGfbdyiiYcm6JryCYc0nfhglK2Ey5NMiJCzZ0nQe5dED784RRM0MoiGC1xiNzxHc.m$$D6YQzfqH6qzkILv6szYWaChnqgA6nhBJACMyn0upy0z4FvqPCYY4VtPn452mB9gZd3ulndvZ87B9SLUicEMKO8XwG3Kv2iBms;
         return var2.getValue() == LongJumpModule.MioEnum0649.SPEAR;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}

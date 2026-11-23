package me.mioclient;

import java.awt.Color;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;

public final class MioType0362 extends MioType0380 {
   private static final Color m$$qUOIzVKHkmEFofTdS1Rm23ogcYg3Gg6emrm499ojg3egSFzsLp3wWawUqFFg20hYnHpGxFh0gbPtJGGw4ryyr9qH5daFguaDP = new Color(
      255, 255, 255, 100
   );
   private final ViewModelModule viewmodel;
   private final LinkedList m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap = new LinkedList();
   private final MioType0557 m$$rGmeYVrEZPqIStqOLDTTh0426PTYxpnN28M7WlkN4CsjDvgScDGjnJ52oFsiX50L3nqC1qCqx8LU3Zfk19HEH4QPWX7T3n7KF = new MioType0557();
   private MioEnum0089 m$$DDz1QvqTnWx3sqZu9tWT0LQ12QPThfKfYtwIA4q1H1qjDedCrtPwQT9MRFqzSYhQF32HTB0csyXfOgtkSBkJXkAGLoUjQYOCS;
   private MioType1506 m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT;
   private double m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
   private double m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
   private boolean m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd;
   private static int protectionSeed = -1050272317;

   public MioType0362(ViewModelModule var1) {
      this.viewmodel = var1;
      this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT = MioType1506.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1
      );
      this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap
         .add(this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      DrawContext var1, MatrixStack var2, int var3, int var4, float var5
   ) {
      MioType1506 var6 = this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT;
      if (this.m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(-1342102057) != MioEnum0089.NONE) {
         float var7 = (float)MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               (this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8 - var3) * 0.005F, 2
            )
            * (this.m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd ? -1 : 1);
         float var8 = (float)MioType1663.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            (this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n - var4) * 0.005F, 2
         );
         if (MioType1213.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(1317633767)) {
            if (Math.abs(var7) > Math.abs(var8)) {
               var8 = 0.0F;
            } else {
               var7 = 0.0F;
            }
         }

         if (this.m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(-1342102057) == MioEnum0089.TRANSLATE) {
            if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
               if (this.m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd) {
                  this.viewmodel
                     .m$$0MUP9MEbSKj9k4vz76MJiQsJWvBYleoXI8sUMOrEtyPknv6rBIiC1jeKDK29gfKISiU5qKS0edpIZiZmBb8sO8Ppkus0A1ayW
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ(2115941137) + var7
                     );
                  this.viewmodel
                     .m$$StZyYE1k20FX8omCxFeHKU7eA43bdjRUPwcyNHA5EFKMbVTrOe2j1UnjoSF0TvK69Li4MI2VS9n0oMPCbXIyjJ9lso98BQzuh
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$vkbjta3gP5z6nC8JTR5cFNi21Xn8bMK5GOu3TUrX5MZApGGgGFz5ghZGGZnp8CwmDNC1qeW89rPyVGFNXi9A7ALA93kE46t1s(13073868) + var8
                     );
               } else {
                  this.viewmodel
                     .m$$JmSkmLkzCJgW82gv2rIBvozVbqlgBrqZ5MAG8kyzOcvdrqKcFCGgK6DWEBMDFhj7JktWB3SkVTVMnyffZ6cAqSwy5fC6yfLUg
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$181gtOG1vd5Qi1NU4xZ1JiLdmd821aJmUcteQUUCM89Tq9jtjE8WhnqrcU9SxekEzosrTtLGYImAQwxDrFXNkjdqLiUekyoMo(-1871721057) + var7
                     );
                  this.viewmodel
                     .m$$uLBG7XGetmm5DDHM1obhFTETeDqggbXS6YJdjttZYQa2Vin50GbKBsBxSCVpySvlxza88GUwoZ974b9jMzJ3ZQOJXd16ESinh
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$kVSeo2u4Qj6UURu05ZPcB9xqXT5aJcj5vYrLOi66pzi0pJZAdrlFOwgA7zzYVW4hmzoi3CRQiRhz7qa1Dqu2Sbf1986qklnzM(668337350) + var8
                     );
               }
            } else {
               this.viewmodel
                  .m$$0MUP9MEbSKj9k4vz76MJiQsJWvBYleoXI8sUMOrEtyPknv6rBIiC1jeKDK29gfKISiU5qKS0edpIZiZmBb8sO8Ppkus0A1ayW
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$pR26MbE7ZlNIj8Ze5KbJsXUgAe5mcJK9j5wYT1BNS1cpcmmU7vk4oT73sfpPy6eeupLhbJ8Si8s4Q7GrK3K9POzl8MHWoDfFJ(2115941137) + var7
                  );
               this.viewmodel
                  .m$$StZyYE1k20FX8omCxFeHKU7eA43bdjRUPwcyNHA5EFKMbVTrOe2j1UnjoSF0TvK69Li4MI2VS9n0oMPCbXIyjJ9lso98BQzuh
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$vkbjta3gP5z6nC8JTR5cFNi21Xn8bMK5GOu3TUrX5MZApGGgGFz5ghZGGZnp8CwmDNC1qeW89rPyVGFNXi9A7ALA93kE46t1s(13073868) + var8
                  );
               this.viewmodel
                  .m$$JmSkmLkzCJgW82gv2rIBvozVbqlgBrqZ5MAG8kyzOcvdrqKcFCGgK6DWEBMDFhj7JktWB3SkVTVMnyffZ6cAqSwy5fC6yfLUg
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$181gtOG1vd5Qi1NU4xZ1JiLdmd821aJmUcteQUUCM89Tq9jtjE8WhnqrcU9SxekEzosrTtLGYImAQwxDrFXNkjdqLiUekyoMo(-1871721057) + var7
                  );
               this.viewmodel
                  .m$$uLBG7XGetmm5DDHM1obhFTETeDqggbXS6YJdjttZYQa2Vin50GbKBsBxSCVpySvlxza88GUwoZ974b9jMzJ3ZQOJXd16ESinh
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$kVSeo2u4Qj6UURu05ZPcB9xqXT5aJcj5vYrLOi66pzi0pJZAdrlFOwgA7zzYVW4hmzoi3CRQiRhz7qa1Dqu2Sbf1986qklnzM(668337350) + var8
                  );
            }
         } else if (this.m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(-1342102057) == MioEnum0089.SCALE
            )
          {
            if (MioType1213.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(1317633767)) {
               var7 = Math.abs(Math.max(var7, var8)) * Math.signum(var7);
               var8 = Math.abs(Math.max(var7, var8)) * Math.signum(var8);
            }

            var7 = -var7;
            if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
               if (this.m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd) {
                  this.viewmodel
                     .m$$weRjp1ZqNKYeUrqQkIVPPAynzF3VymG21QHTNix6OxKD4ACNHUVN1Ad2EzoKyWY1Pi5uvfAEgaIE6ekNhICNczSYydT7gyKdf
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856(524779798) + var7
                     );
                  this.viewmodel
                     .m$$7UHInuelKYhnxeLiKmRSRg7Sgsfcb60IwwoSE0XwR6Mligl6AKZZmbCGEE1rwuSpUkTIpklWUsg3ixvbYqsE5iXwemQHMB4uU
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$qnIn4RaFNoSxbb8HEJlwezVJ04pW2bsPsanjvxsU9c0wAVOHvwBHyL0lIguZuJHrIsLlZEO4cSmBIcvJzgwok7sajbPC6hJ9T(719761820) + var8
                     );
               } else {
                  this.viewmodel
                     .m$$uePAZ6l4LiYHTdDv67je0JfodaYxOFWmiEvTFQFsUIlnQGBXqZZlIR0juUFXisPwMLl0TrbUxJEF8V7FdvcsHoN7IFwew37zX
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$ws6lgtyIoAQZAiaLGPIZPEUMY54KWzKoxjxS1yGyMOSirDdThOhfLuMMeNFAoY08ZRHYulquadQRE6idd2OoKjGnGcRojxEjz(180285093) + var7
                     );
                  this.viewmodel
                     .m$$JdOD3ys90oOm7Q9LJrcEczcpmpZSMtimXTHoWBFMbXr8gDiwWIK3WwLMYlGKHf5sP51FtGFk6Hbuq6DIeW34SPdYEQ61xH65W
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        var6.m$$agIOcDkMe9WW6l4MuS3o4X84wca6PwIq5CAHDbUa0QtM7FdEjS2Nf9SsXRCjvxbBLIFYac5B0to5kYja1kyRXzQIuo5g7fa90(1497799578) + var8
                     );
               }
            } else {
               this.viewmodel
                  .m$$weRjp1ZqNKYeUrqQkIVPPAynzF3VymG21QHTNix6OxKD4ACNHUVN1Ad2EzoKyWY1Pi5uvfAEgaIE6ekNhICNczSYydT7gyKdf
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$UKR0FwQ35OON8lEoz14TaBavADIunCavDUDmmidkHBxOiclZmMDtgSlLEOqut2n9TItchXVRc9wEsiY5eI1uPK2ArwnFzw856(524779798) + var7
                  );
               this.viewmodel
                  .m$$7UHInuelKYhnxeLiKmRSRg7Sgsfcb60IwwoSE0XwR6Mligl6AKZZmbCGEE1rwuSpUkTIpklWUsg3ixvbYqsE5iXwemQHMB4uU
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$qnIn4RaFNoSxbb8HEJlwezVJ04pW2bsPsanjvxsU9c0wAVOHvwBHyL0lIguZuJHrIsLlZEO4cSmBIcvJzgwok7sajbPC6hJ9T(719761820) + var8
                  );
               this.viewmodel
                  .m$$uePAZ6l4LiYHTdDv67je0JfodaYxOFWmiEvTFQFsUIlnQGBXqZZlIR0juUFXisPwMLl0TrbUxJEF8V7FdvcsHoN7IFwew37zX
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$ws6lgtyIoAQZAiaLGPIZPEUMY54KWzKoxjxS1yGyMOSirDdThOhfLuMMeNFAoY08ZRHYulquadQRE6idd2OoKjGnGcRojxEjz(180285093) + var7
                  );
               this.viewmodel
                  .m$$JdOD3ys90oOm7Q9LJrcEczcpmpZSMtimXTHoWBFMbXr8gDiwWIK3WwLMYlGKHf5sP51FtGFk6Hbuq6DIeW34SPdYEQ61xH65W
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     var6.m$$agIOcDkMe9WW6l4MuS3o4X84wca6PwIq5CAHDbUa0QtM7FdEjS2Nf9SsXRCjvxbBLIFYac5B0to5kYja1kyRXzQIuo5g7fa90(1497799578) + var8
                  );
            }
         } else if (this.m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(-1342102057)
            == MioEnum0089.ROTATE) {
            var7 /= 0.005F;
            var8 /= 0.005F;
            if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
               if (this.m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd) {
                  this.viewmodel
                     .m$$bGRqagB4mNBwKWpiWjrBaEDB22kcrIA3tcFAe1PCYCI592w4GjfUo6voJ4YVJpzT9hFAjS0ozNZQQIhbeREfTT2Es3kAFnq7v
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                           var6.m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8(-1003997051) + var8,
                           1528890763
                        )
                     );
                  this.viewmodel
                     .m$$mKTeXSUvtUPIAa2yBEOZthFtJJElPiLuHsKstuSFLFpyGOtNjrYecNwd2xfTi5DrCKNAsD1aFRnoqd9mAHlMmnjvATkkQpSFQ
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                           var6.m$$jBn8BpvfDvSdMRS365BUoOPtryW7BQxizr4beKmRb7cSmL7JcwbCkfmClSIIojUnMNngIbXAwjzUvTN7RZgnGqx5pGqvdr7gi(1870545875) + var7,
                           1528890763
                        )
                     );
               } else {
                  this.viewmodel
                     .m$$MdKi6JA06jAZP0UwSDvL5pfLPvpQKhioHz1i5ducEeLJKDwuw3Ql9mz6FRpVLeiCrooKqf5Xwvf41akNvy9ZnghOChA5JHN3i
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                           var6.m$$FWyXOl7c56I2Mf1v8oNiW2jvhuXX4QRYs3Hs9ZynVltUmcjr8o1gtTJkHEgNsJTsax54VKYd7ZodsUBJvq6BO9fbgnZE4jywY(-551685858) + var8,
                           1528890763
                        )
                     );
                  this.viewmodel
                     .m$$J48JznejGkyNKgfAY2HitD493p9O0VAiHW1hV854vJODDSaoUzUMhoLKw2L8pLJNTUXIz9aR2kqlh2YR7DOyRvDSntR8VSkoM
                     .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                        MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                           var6.m$$sGdSgaUifYjPw2lSJ2hezHs9yVa1ERB9l51maHD9R43KRZhaGiDE5NyH8D6bDgFhbg7icISR6mi139LtARyXm20kMR9yUj0AJ(-2085789285) + var7,
                           1528890763
                        )
                     );
               }
            } else {
               this.viewmodel
                  .m$$bGRqagB4mNBwKWpiWjrBaEDB22kcrIA3tcFAe1PCYCI592w4GjfUo6voJ4YVJpzT9hFAjS0ozNZQQIhbeREfTT2Es3kAFnq7v
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        var6.m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8(-1003997051) + var8,
                        1528890763
                     )
                  );
               this.viewmodel
                  .m$$mKTeXSUvtUPIAa2yBEOZthFtJJElPiLuHsKstuSFLFpyGOtNjrYecNwd2xfTi5DrCKNAsD1aFRnoqd9mAHlMmnjvATkkQpSFQ
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        var6.m$$jBn8BpvfDvSdMRS365BUoOPtryW7BQxizr4beKmRb7cSmL7JcwbCkfmClSIIojUnMNngIbXAwjzUvTN7RZgnGqx5pGqvdr7gi(1870545875) + var7,
                        1528890763
                     )
                  );
               this.viewmodel
                  .m$$MdKi6JA06jAZP0UwSDvL5pfLPvpQKhioHz1i5ducEeLJKDwuw3Ql9mz6FRpVLeiCrooKqf5Xwvf41akNvy9ZnghOChA5JHN3i
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        var6.m$$FWyXOl7c56I2Mf1v8oNiW2jvhuXX4QRYs3Hs9ZynVltUmcjr8o1gtTJkHEgNsJTsax54VKYd7ZodsUBJvq6BO9fbgnZE4jywY(-551685858) + var8,
                        1528890763
                     )
                  );
               this.viewmodel
                  .m$$J48JznejGkyNKgfAY2HitD493p9O0VAiHW1hV854vJODDSaoUzUMhoLKw2L8pLJNTUXIz9aR2kqlh2YR7DOyRvDSntR8VSkoM
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
                     MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        var6.m$$sGdSgaUifYjPw2lSJ2hezHs9yVa1ERB9l51maHD9R43KRZhaGiDE5NyH8D6bDgFhbg7icISR6mi139LtARyXm20kMR9yUj0AJ(-2085789285) + var7,
                        1528890763
                     )
                  );
            }
         }
      }
   }

   @Override
   public void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(double var1, double var3, int var5) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         this.m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt(var5, 1118906620)
      );
      if (this.m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(-1342102057) != MioEnum0089.NONE) {
         this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT = MioType1506.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.viewmodel
         );
         this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap
            .add(this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT);
         this.m$$EdQXqYp6SRfMtt2lGOVPjfxZvLkvzG7HLMEMavL4TOL3GH4OLfPaTnuc7mZd6X6X71rVEebl3wXMvqpDQGrrdGlNIqAiyIldd = var1
               * MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                  this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
               )
            < m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth() / 2.0F;
         this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8 = var1;
         this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = var3;
      }
   }

   @Override
   public void m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(double var1, double var3, int var5) {
      this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0089.NONE);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      if (var7 > -1.0 && var7 < 1.0) {
         return super.mouseScrolled(var1, var3, var5, var7);
      }

      boolean var9 = var1
            * MioType0375.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
               this.m$$k4XIzZw5DgyIgXnNIN3dBblEGLg3umFwCyja6O4ETXi68d3qiU7dbOQafyFHRF5z4SSv7GFWTHgTM75NFzot0RxJzQlUKz2Ik, -1441590597
            )
         < m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth() / 2.0F;
      float var10 = (float)(var7 * -0.1F);
      if (this.m$$rGmeYVrEZPqIStqOLDTTh0426PTYxpnN28M7WlkN4CsjDvgScDGjnJ52oFsiX50L3nqC1qCqx8LU3Zfk19HEH4QPWX7T3n7KF
         .m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(100L, -1642444778)) {
         this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap
            .add(MioType1506.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(this.viewmodel));
      }

      this.m$$rGmeYVrEZPqIStqOLDTTh0426PTYxpnN28M7WlkN4CsjDvgScDGjnJ52oFsiX50L3nqC1qCqx8LU3Zfk19HEH4QPWX7T3n7KF.reset(-1036018400);
      if (MioType1213.m$$PSivWM9N49gB1bIhNzK0BDMUuvIeap3UEWyiwbdtqqHthcJFTpLcsPEyZgWwLYDfOEbAJ6LBoZTPV1uP7CcpqeKz5JOI9z3SE(1317633767)) {
         float var11 = MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            (Float)this.viewmodel.m$$wfOJ9hSpnm1Brn4t1OrAcVYRUMMS3xt6BvhqrOZ0kWWE1pdbHv4qbtIk2b555r6VQz4Dfc20m2gyxEtaKRh4x3uiMBtvGnvW7.getValue()
               + (float)var7 * 10.0F,
            1528890763
         );
         float var12 = MioType1663.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            (Float)this.viewmodel.m$$Z3UxZYwqqyHV2f6nDrLRpB0rGZvieGv6aiISVU1GQe1Dm89g1e5sqJxe9DkAjthw7aK641x4lv7wLR3xTM7IZcNeX64db0zRq.getValue()
               + (float)var7 * 10.0F,
            1528890763
         );
         if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
            if (var9) {
               this.viewmodel
                  .m$$wfOJ9hSpnm1Brn4t1OrAcVYRUMMS3xt6BvhqrOZ0kWWE1pdbHv4qbtIk2b555r6VQz4Dfc20m2gyxEtaKRh4x3uiMBtvGnvW7
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
            } else {
               this.viewmodel
                  .m$$Z3UxZYwqqyHV2f6nDrLRpB0rGZvieGv6aiISVU1GQe1Dm89g1e5sqJxe9DkAjthw7aK641x4lv7wLR3xTM7IZcNeX64db0zRq
                  .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var12);
            }
         } else {
            this.viewmodel
               .m$$wfOJ9hSpnm1Brn4t1OrAcVYRUMMS3xt6BvhqrOZ0kWWE1pdbHv4qbtIk2b555r6VQz4Dfc20m2gyxEtaKRh4x3uiMBtvGnvW7
               .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var11);
            this.viewmodel
               .m$$Z3UxZYwqqyHV2f6nDrLRpB0rGZvieGv6aiISVU1GQe1Dm89g1e5sqJxe9DkAjthw7aK641x4lv7wLR3xTM7IZcNeX64db0zRq
               .m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var12);
         }

         return super.mouseScrolled(var1, var3, var5, var7);
      } else if (MioType1213.m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F(1867759246)) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.viewmodel.m$$rn8SqXWW0a5IY8gprEv1Aw8GllR9piUskYU4WeTmAcbqDlv0GXUh8B66N0Ay3ar8i7I9RFXC22XGOnxhRfCS2HvmdWb4LAs7Y,
            this.viewmodel.m$$FtisM2k9xKEJrfoL1QJWtaG8QOJIq2OLsfiZbN4SFdDSMmsuel9IlhI7yiVNYS9VLtas1jHnCQBGHd6OUTfKVO9PGEK5uBPC7,
            var9,
            var10
         );
         return super.mouseScrolled(var1, var3, var5, var7);
      } else {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            this.viewmodel.m$$wkjzvMTPb0UIl2SeQtt7PHWEkMT45gOzepmYDgKgCP6jouHJVkuURxYXsYAumWVxrMZsesNM8HMXg6pfKvA8vJg1tzlkUr8ac,
            this.viewmodel.m$$NWfaQhzUf14RVgljAB8HDLrwyk5Krv6lITWObiafkXO2SbJrrP5RXmzqjT74s0eG6zSIYEXkyyB5UloCtPjf0HMhboukkuMhF,
            var9,
            var10
         );
         return super.mouseScrolled(var1, var3, var5, var7);
      }
   }

   @Override
   public boolean keyPressed(KeyInput var1) {
      if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)
         && var1.key() == 90
         && !this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap.isEmpty()) {
         ((MioType1506)this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap.getLast())
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(this.viewmodel);
         if (this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap.size() != 1) {
            this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap.removeLast();
         }
      }

      if (var1.key() == 261) {
         this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT = MioType1506.m$$v0CQGbXiWCf4dV62KK22wsNTrmbrypZO8roopzIiUkIo03JhLJ90lpEBQMw97EpABVig2yOf92dVIbV6Rv4EOYE4SsqP5PN85(
            128612150
         );
         this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(this.viewmodel);
         this.m$$zXozb1FOBETe1BzRV8P39CQZ9QVfU7Un2URJOmwV3B3xdfEMbsDrllPSQEN9dwpqjCTt5y3wiYfLv7U5XnlW2gwNbF29ANIap
            .add(this.m$$TSxsqiFEufrZpn4XJAEfWaTEDgVQOn6o6nY1LEhgb4ucAzUn0JIFW7zlRvZJcNZGourW3HEbWS7hteugQNPTWBfvnv5vTDiqT);
      }

      return super.keyPressed(var1);
   }

   @Override
   public void m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(MatrixStack var1) {
      float var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getScaledWidth();
      float var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.getWindow().getHeight();
      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var2 / 2.0F - 1.0F,
            0.0F,
            var2 / 2.0F + 1.0F,
            48.0F,
            m$$qUOIzVKHkmEFofTdS1Rm23ogcYg3Gg6emrm499ojg3egSFzsLp3wWawUqFFg20hYnHpGxFh0gbPtJGGw4ryyr9qH5daFguaDP
         );
      List var4 = List.of(
         "Left Click - Rotate",
         "Right Click - Move",
         "Middle Click - Scale",
         "Mouse Scroll - Move by Z",
         "Mouse Scroll + Shift - Rotate by Z",
         "Mouse Scroll + Alt - Scale by Z",
         "Hold Ctrl - Modify one",
         "Hold Shift - Lock axis",
         "Ctrl + Z - Undo",
         "Delete - Reset to defaults"
      );
      int var5 = 2;

      for (String var7 : ((java.util.List<java.lang.String>) (java.util.List) (var4))) {
         float var8 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var7);
         MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var1,
               var7,
               (var2 - var8) / 2.0F,
               50 + var5,
               MioType1030.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Color.white, 180)
            );
         var5 += MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
               .m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt()
            + 1;
      }

      MioType0910.m$$cu6i1rWG6Qct7qeAI3Q5diRyXunlw3oPVXDajLwSGQFBq1h3bbQdk2yOsPEPwt85PBxjp2rDnKMBjN44HGBCW0wM2mZ5Qhlvg
         .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var1,
            var2 / 2.0F - 1.0F,
            var5 + 52,
            var2 / 2.0F + 1.0F,
            var3,
            m$$qUOIzVKHkmEFofTdS1Rm23ogcYg3Gg6emrm499ojg3egSFzsLp3wWawUqFFg20hYnHpGxFh0gbPtJGGw4ryyr9qH5daFguaDP
         );
   }

   public MioEnum0089 m$$NVm3n7BrNSMTq54Uy6V54Jpf0rY1yl7DgVx5lUx3uRRfb9KFPll7OfikszsGOzag3GaO2IKWA7CrZ6z6n9iWMGBkwCTAfa0bM(int var1) {
      return this.m$$DDz1QvqTnWx3sqZu9tWT0LQ12QPThfKfYtwIA4q1H1qjDedCrtPwQT9MRFqzSYhQF32HTB0csyXfOgtkSBkJXkAGLoUjQYOCS;
   }

   private MioEnum0089 m$$6gCTpY2RuCZNLprjAvpqj7V6ra03n0Nx82lsnHq5a3DNSRZBh8Aq8LD26Ur2Bsbn6t1pCKkOFRhNwjIUOe6SrD72ycJVJ1WEt(int var1, int var2) {
      return switch (var1) {
         case 0 -> MioEnum0089.ROTATE;
         case 1 -> MioEnum0089.TRANSLATE;
         case 2 -> MioEnum0089.SCALE;
         default -> MioEnum0089.NONE;
      };
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType0042 var1, MioType0042 var2, boolean var3, float var4
   ) {
      if (MioType1213.m$$CLTFq48WbJhu3cHPBPXFqFy2rV7pgKJ1fUxWNly1mlTUQCGLlYZx4cs0fyyVdKVVts3GyuFJIwvdkPWsNJddsILat3XleUx01(1728051591)) {
         if (var3) {
            var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Float)var2.getValue() + var4);
         } else {
            var1.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Float)var1.getValue() + var4);
         }
      } else {
         var1.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Float)var1.getValue() + var4);
         var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT((Float)var2.getValue() + var4);
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioEnum0089 var1) {
      this.m$$DDz1QvqTnWx3sqZu9tWT0LQ12QPThfKfYtwIA4q1H1qjDedCrtPwQT9MRFqzSYhQF32HTB0csyXfOgtkSBkJXkAGLoUjQYOCS = var1;
   }
}

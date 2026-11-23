package me.mioclient;

import java.io.InputStream;

public enum MioEnum0333 {
   SPECIAL(new MioType0061('\u221e', '\u266b', '\u266a')),
   LATIN(new MioType1687(0, 383)),
   CYRILLIC(new MioType1687(1024, 1327)),
   CHINESE(new MioType1390(19968, m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F("font/range_cn.bin"))),
   JAPANESE(new MioType1390(19968, m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F("font/range_jp.bin"))),
   JAPANESE_ALPHABET(new MioType1687(12288, 12543));

   private final MioContract0199 m$$qLUlgPNlygQFHd2jp6yPsg3xdvw7v6DjXIaxB7vV9f4UTp2d4kLmf4wkcZnXFHdFelEuUSIjFDbTZWv1izOsqanSWSr02f9hm;

   MioEnum0333(MioContract0199 var3) {
      this.m$$qLUlgPNlygQFHd2jp6yPsg3xdvw7v6DjXIaxB7vV9f4UTp2d4kLmf4wkcZnXFHdFelEuUSIjFDbTZWv1izOsqanSWSr02f9hm = var3;
   }

   public MioContract0199 m$$qlGLVsIAvU85NMPhdX6bqNSgejVDCMaF3aVxbrRNwAJ1jxmGPVP7y7PH87GzCmEjRTjxL6897HocMghIlLBoDXgJ7iLTJK0Pw() {
      return this.m$$qLUlgPNlygQFHd2jp6yPsg3xdvw7v6DjXIaxB7vV9f4UTp2d4kLmf4wkcZnXFHdFelEuUSIjFDbTZWv1izOsqanSWSr02f9hm;
   }

   private static InputStream m$$UFHktAeURm2p60FKzmLd8dpC6NzJvUI72c4oW4DbQJhy0XKHDjsEyMMu9Qd3vCz4h1ouzyqRvKAvkfZPFKyhZtmVRZ3xpj15F(String var0) {
      return MioType0836.class.getClassLoader().getResourceAsStream("assets/mio/" + var0);
   }

   // $VF: synthetic method
   private static MioEnum0333[] m$$tFDl6ZbYe6nZuVGiKSUtnlPtwNNRG1SGzhQG03riBwwRN56g9Uy27Gh0Gdyl2zgcvcySEasxr4nXvrHw6sDl2xBjz0AUwiMUs() {
      return new MioEnum0333[]{SPECIAL, LATIN, CYRILLIC, CHINESE, JAPANESE, JAPANESE_ALPHABET};
   }
}

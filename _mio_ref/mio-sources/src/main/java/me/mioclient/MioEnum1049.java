package me.mioclient;

import net.minecraft.util.crash.CrashException;

public enum MioEnum1049 implements MioContract1193 {
   ALWAYS("Always"),
   STRICT("Strict"),
   NONE("None");

   private final String m$$RwCLTN4OpoHdxQxveVzjfdeB42WFUqWUWDVMuzNeaHNuKXgMaSpvqmo9zJqz2CvvrIZoByigoevcQrY5Qajjyew03zfUojjvl;

   MioEnum1049(String var3) {
      this.m$$RwCLTN4OpoHdxQxveVzjfdeB42WFUqWUWDVMuzNeaHNuKXgMaSpvqmo9zJqz2CvvrIZoByigoevcQrY5Qajjyew03zfUojjvl = var3;
   }

   @Override
   public String getName() {
      return this.m$$RwCLTN4OpoHdxQxveVzjfdeB42WFUqWUWDVMuzNeaHNuKXgMaSpvqmo9zJqz2CvvrIZoByigoevcQrY5Qajjyew03zfUojjvl;
   }

   public boolean m$$KXTKnUaSKvCTCQQzzovEL4knq153SSxpu8M9jJNWdnuoK5T6cHz3RAvxX9ckcv1KUOb0f9PnvEgkxTYIjjpef36oIy6HROX0Z() {
      return this != NONE;
   }

   // $VF: synthetic method
   private static MioEnum1049[] m$$srnTvLiJwmXJMigLMgmiKK6OadwKcSt6q8sNw47Y6d5NNJklBSW0F0LQO4WxAHbEgjyqKfc986QeMWxd0biemGpwFeeJUetSs() {
      return new MioEnum1049[]{ALWAYS, STRICT, NONE};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}

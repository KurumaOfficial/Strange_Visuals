package me.mioclient;

import net.minecraft.client.util.math.MatrixStack;

public abstract class MioType0556 extends MioType0051 implements MioContract1416 {
   protected final MioType0847 m$$NU3tCvMYZhqHLB4BfjzFaWeHRf47k3L2Ook3gRzffa8WUS220Kfk2tEBRv8Hugukzfa4mG1mkD29YfjO9wRjSroPrlctgOFQN;
   protected final MioType1578 m$$4u0i7mjG1hGFiVv5tzdAVX5dFQlwDoisy1KrDkwameJHhsCgs20H7D2bvtpus0d1kM8iA3fZCeSV5wlO6cmqeweORWUxkudhb;
   private final boolean m$$QA0JPmJDNDvWFnGWXzQimldSAiBgIUoaOwUBcPitcd6A5hedS5dWKQ3gN6b2dcIVGcVcJBblAuCoUHOJzjlwAkizWTxqs64tM;

   public MioType0556(MioType0847 var1, boolean var2) {
      super(var2 ? "From" : "To");
      MioType0231 var3 = new MioType0231("Search", "");
      this.m$$QA0JPmJDNDvWFnGWXzQimldSAiBgIUoaOwUBcPitcd6A5hedS5dWKQ3gN6b2dcIVGcVcJBblAuCoUHOJzjlwAkizWTxqs64tM = var2;
      this.m$$NU3tCvMYZhqHLB4BfjzFaWeHRf47k3L2Ook3gRzffa8WUS220Kfk2tEBRv8Hugukzfa4mG1mkD29YfjO9wRjSroPrlctgOFQN = var1;
      this.m$$4u0i7mjG1hGFiVv5tzdAVX5dFQlwDoisy1KrDkwameJHhsCgs20H7D2bvtpus0d1kM8iA3fZCeSV5wlO6cmqeweORWUxkudhb = new MioType1578(
         this, MioContract0389.m$$2Mfb2rtyOhaXwfDOlDWhkaOCCwOxou471lYl46lAbbOuyPtOPZ64zTmuIxSrKR8ka854F6Ltz6gHZHdCa6hqTknbUBig6pVMR, var3
      );
      this.m$$YybeJiXPZ67sE6CDj5juEocU09gpWzIZQoqbJJAVJ0Z3G00TnAYAE84ToynLbQxbnKFzhpJ2UggUH4r5rqcw5KCXuhqFB9Vmc
         .add(this.m$$4u0i7mjG1hGFiVv5tzdAVX5dFQlwDoisy1KrDkwameJHhsCgs20H7D2bvtpus0d1kM8iA3fZCeSV5wlO6cmqeweORWUxkudhb);
      this.m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2(-1922099743);
   }

   protected abstract void m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(Object var1);

   protected abstract Object m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2();

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, double var2, double var4) {
      super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, var2, var4);
      MioType0380 var6 = (MioType0380)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
      if (!this.m$$NU3tCvMYZhqHLB4BfjzFaWeHRf47k3L2Ook3gRzffa8WUS220Kfk2tEBRv8Hugukzfa4mG1mkD29YfjO9wRjSroPrlctgOFQN
         .m$$mbUkC9sMLqYJWHY06VXzNwED2jHhKcQ4b7zPrJ54pOXwGq7WBc499EYIvrwKe3ypKmtgO8rkPZy911KKOwhxpZeLSroTPoqLL(-711031088)) {
         MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               () -> var6.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330).remove(this), 0
            );
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var1, double var3, int var5) {
      super.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var3, var5);
      Object var6 = this.m$$AOzbK3xJgiBxPvw5PqeLRKMne9eJ2c6IxwMCEyyG01k2n9PVyZuOUX29cW5EPfH7VUTOyr8UM1OP5ZzYhfNIxDkKakCmc5yW2();
      if (var6 != null) {
         MioType0380 var7 = (MioType0380)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen;
         MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               () -> {
                  var7.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU(551646330).remove(this);
                  this.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var6);
                  this.m$$NU3tCvMYZhqHLB4BfjzFaWeHRf47k3L2Ook3gRzffa8WUS220Kfk2tEBRv8Hugukzfa4mG1mkD29YfjO9wRjSroPrlctgOFQN
                     .m$$jWzI4hhtSBA6FRtoXCcqknWT3aFLwJ7gXQM0eCyeQn4Vb7PdfC7gLUPVIGRmkPBIUwe1xRk26wz8HQLfqB01IEacZQXSexCpI(1072012487);
               },
               0
            );
      }
   }

   public boolean m$$UHda892iyBOWEoPE0ahnRn1DBTK0G3JKoz2Ck8TkDd4ZgeAKzkkyww0ENGYi1Oo69PbragFFYc7PAcA1UoFs72SdEMilkQS4w(int var1) {
      return this.m$$QA0JPmJDNDvWFnGWXzQimldSAiBgIUoaOwUBcPitcd6A5hedS5dWKQ3gN6b2dcIVGcVcJBblAuCoUHOJzjlwAkizWTxqs64tM;
   }
}

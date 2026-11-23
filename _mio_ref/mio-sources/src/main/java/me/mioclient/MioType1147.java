package me.mioclient;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;

public final class MioType1147 extends MioType0065 {
   private final Screen m$$aANZrcKT7sQaVsfta1qBmif8sDcGvJawQXrqv8Ywrxr8ILkRatKol45tdU7pcJIvGUlIMU4GMA0WZoS0BwMZSqqdxW4AxgnK8;
   private DrawContext m$$qOXbP1FQxIB0ds9jKnrFADCehy5Hdl2i9LxdNmWzU2Ubs5GKgFTnfhyp6JwQXcre7E0KbGqvhc3EORY0u8zbflwOOTa1JIWBV;
   private MatrixStack m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN;
   private float m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN;
   private float m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z;
   private Runnable m$$d7Fxv3FvK5l0p4mlhwmSXFDTpgUYUghInlDEQanx4gNdFK0FZhCqu1F3vBIcgCvyYuDXwCEG5Uusvs7oVpFyFEVd7RZBFIV71 = null;
   private static int protectionSeed;

   public MioType1147(Screen var1) {
      this.m$$aANZrcKT7sQaVsfta1qBmif8sDcGvJawQXrqv8Ywrxr8ILkRatKol45tdU7pcJIvGUlIMU4GMA0WZoS0BwMZSqqdxW4AxgnK8 = var1;
   }

   public Screen m$$zbrQxMjQU9dQSKKG5P3SRmDqxa4QcXHEH08MLyr5wP8TM9TqEmNJMvKVwhCGLLGRTdtjH51wcSFozG3ji7h8nAXnBrxJWCesX() {
      return this.m$$aANZrcKT7sQaVsfta1qBmif8sDcGvJawQXrqv8Ywrxr8ILkRatKol45tdU7pcJIvGUlIMU4GMA0WZoS0BwMZSqqdxW4AxgnK8;
   }

   public MatrixStack m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7() {
      return this.m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN;
   }

   public float m$$VhArybzXdGbkbCPw5ovYOffxN9FjxacetTbzY60lJ196buUqip1LOwiGKgysvsrHCh34WVtPKdMiyUfHA2lbYKxBveam5SXkd() {
      return this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN;
   }

   public float m$$ZcXTJYHdhjvUs1n1dze7japPn9vehYu3f8luOhvx5uWCIJESktDK54bwP6yoRDjl8r12n0TtZlXmC86gy1rKYn12k6rZTJXbK() {
      return this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z;
   }

   public DrawContext m$$hmR5499KmAyYCmY0w3itapWMo8JaYHYPjeUDrnEYMSOyCSC0vdpFrRrMsFuvJhNKkhKoGYhDZq45k0tQsjub2vRlWhdHvVsVd() {
      return this.m$$qOXbP1FQxIB0ds9jKnrFADCehy5Hdl2i9LxdNmWzU2Ubs5GKgFTnfhyp6JwQXcre7E0KbGqvhc3EORY0u8zbflwOOTa1JIWBV;
   }

   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(DrawContext var1) {
      this.m$$qOXbP1FQxIB0ds9jKnrFADCehy5Hdl2i9LxdNmWzU2Ubs5GKgFTnfhyp6JwQXcre7E0KbGqvhc3EORY0u8zbflwOOTa1JIWBV = var1;
      this.m$$XCmOKYPEkDtR0Kw46EpqiyM0P6nRgHMD4um98zoBXugABxI12mYVRhQu5fhJCAaJm6O1wNc1pDLSn744283Ga8PV4GxUBFkIN = MioType1674.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var1
      );
   }

   public void m$$wse7CHyQfkqi4pJVn1DQZnlc7asXhxvJH8K0GHtRFZcwdktfUACQQosUB68OCfSPHsyENMroOhnBkeSaGEG2RyOEyzhaFhafb(float var1) {
      this.m$$0pdDd5BWonYIB8L8PLsOUjPf3R7XmGt3tPj8FzJGpYOFoJ9k26VHamkcHlwbgct3ZDqUHuVv1qItZQrucC971JEAA3TmMxHpN = var1;
   }

   public void m$$zAvTj10yGsBx4fkSSTSvlspSHfukzFsLKh1usse5vbaFwNkGkLi9RCWToTOsGhuB8wPwGI1aVg2uTLXvnqdr8J0bYy488GBqZ(float var1) {
      this.m$$NMbldumWoPuM41N8NpoelvXyYwNQYklTDpWZ65bmRCLvtJy5b2KHukgifloutbRYOkiRWs2FJdekLcxtSSmfe1RkVieAmRn6z = var1;
   }

   public void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(Runnable var1) {
      this.m$$d7Fxv3FvK5l0p4mlhwmSXFDTpgUYUghInlDEQanx4gNdFK0FZhCqu1F3vBIcgCvyYuDXwCEG5Uusvs7oVpFyFEVd7RZBFIV71 = var1;
   }

   public void m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU() {
      if (this.m$$d7Fxv3FvK5l0p4mlhwmSXFDTpgUYUghInlDEQanx4gNdFK0FZhCqu1F3vBIcgCvyYuDXwCEG5Uusvs7oVpFyFEVd7RZBFIV71 != null) {
         this.m$$d7Fxv3FvK5l0p4mlhwmSXFDTpgUYUghInlDEQanx4gNdFK0FZhCqu1F3vBIcgCvyYuDXwCEG5Uusvs7oVpFyFEVd7RZBFIV71.run();
      }
   }
}

package com.wmedia.lyrics;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;

final class Json {
   private final String s;
   private int pos;

   private Json(String var1) {
      this.compiled$init$40e0ac4f$1959(var1);
   }

   static native Object parse(String var0);

   static native String quote(String var0);

   static native String string(Map<?, ?> var0, String var1);

   static native double number(Map<?, ?> var0, String var1);

   static native boolean bool(Map<?, ?> var0, String var1);

   private native Object readValue();

   private native Map<String, Object> readObject();

   private native List<Object> readArray();

   private native String readString();

   private native Double readNumber();

   private native void expect(String var1);

   private native char peek();

   private native void skipWhitespace();

   private native IllegalArgumentException error(String var1);

   static {
      NativeMethodLookup.lookup(Json.class, 1829);
   }
}

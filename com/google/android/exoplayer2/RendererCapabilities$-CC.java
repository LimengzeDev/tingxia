package com.google.android.exoplayer2;

// $VF: synthetic class
public final class RendererCapabilities$-CC {
   public static int create(int var0) {
      return create(var0, 0, 0);
   }

   public static int create(int var0, int var1, int var2) {
      return create(var0, var1, var2, 0, 128);
   }

   public static int create(int var0, int var1, int var2, int var3, int var4) {
      return var0 | var1 | var2 | var3 | var4;
   }

   public static int getAdaptiveSupport(int var0) {
      return var0 & 24;
   }

   public static int getDecoderSupport(int var0) {
      return var0 & 128;
   }

   public static int getFormatSupport(int var0) {
      return var0 & 7;
   }

   public static int getHardwareAccelerationSupport(int var0) {
      return var0 & 64;
   }

   public static int getTunnelingSupport(int var0) {
      return var0 & 32;
   }
}

package com.nmmedit.protect;

public class NativeUtil {
   static {
      System.loadLibrary("nmmp");
   }

   public static native void classes2Init0(int var0);

   public static native void classes3Init0(int var0);

   public static native void classesInit0(int var0);
}

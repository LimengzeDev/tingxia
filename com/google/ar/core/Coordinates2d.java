package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public enum Coordinates2d {
   IMAGE_NORMALIZED(3),
   IMAGE_PIXELS(2),
   OPENGL_NORMALIZED_DEVICE_COORDINATES(6),
   TEXTURE_NORMALIZED(1),
   TEXTURE_TEXELS(0),
   VIEW(7),
   VIEW_NORMALIZED(8);

   private static final Coordinates2d[] $VALUES = $values();
   final int nativeCode;

   private Coordinates2d(int var3) {
      this.nativeCode = var3;
   }

   static Coordinates2d forNumber(int var0) {
      for (Coordinates2d var4 : values()) {
         if (var4.nativeCode == var0) {
            return var4;
         }
      }

      StringBuilder var5 = new StringBuilder(60);
      var5.append("Unexpected value for native Coordinates2d, value=");
      var5.append(var0);
      throw new FatalException(var5.toString());
   }
}

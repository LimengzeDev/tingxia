package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public enum PlaybackStatus {
   FINISHED(3),
   IO_ERROR(2),
   NONE(0),
   OK(1);

   private static final PlaybackStatus[] $VALUES = $values();
   final int nativeCode;

   private PlaybackStatus(int var3) {
      this.nativeCode = var3;
   }

   static PlaybackStatus forNumber(int var0) {
      for (PlaybackStatus var3 : values()) {
         if (var3.nativeCode == var0) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder(61);
      var5.append("Unexpected value for native PlaybackStatus, value=");
      var5.append(var0);
      throw new FatalException(var5.toString());
   }
}

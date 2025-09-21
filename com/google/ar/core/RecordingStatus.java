package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public enum RecordingStatus {
   IO_ERROR(2),
   NONE(0),
   OK(1);

   private static final RecordingStatus[] $VALUES = $values();
   final int nativeCode;

   private RecordingStatus(int var3) {
      this.nativeCode = var3;
   }

   static RecordingStatus forNumber(int var0) {
      for (RecordingStatus var4 : values()) {
         if (var4.nativeCode == var0) {
            return var4;
         }
      }

      StringBuilder var5 = new StringBuilder(62);
      var5.append("Unexpected value for native RecordingStatus, value=");
      var5.append(var0);
      throw new FatalException(var5.toString());
   }
}

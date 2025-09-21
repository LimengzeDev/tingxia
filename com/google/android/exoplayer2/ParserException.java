package com.google.android.exoplayer2;

import java.io.IOException;

public class ParserException extends IOException {
   public final boolean contentIsMalformed;
   public final int dataType;

   protected ParserException(String var1, Throwable var2, boolean var3, int var4) {
      super(var1, var2);
      this.contentIsMalformed = var3;
      this.dataType = var4;
   }

   public static ParserException createForMalformedContainer(String var0, Throwable var1) {
      return new ParserException(var0, var1, true, 1);
   }

   public static ParserException createForMalformedDataOfUnknownType(String var0, Throwable var1) {
      return new ParserException(var0, var1, true, 0);
   }

   public static ParserException createForMalformedManifest(String var0, Throwable var1) {
      return new ParserException(var0, var1, true, 4);
   }

   public static ParserException createForManifestWithUnsupportedFeature(String var0, Throwable var1) {
      return new ParserException(var0, var1, false, 4);
   }

   public static ParserException createForUnsupportedContainerFeature(String var0) {
      return new ParserException(var0, null, false, 1);
   }
}

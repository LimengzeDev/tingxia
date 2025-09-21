package com.google.android.exoplayer2.upstream;

import java.io.IOException;

public class DataSourceException extends IOException {
   @Deprecated
   public static final int POSITION_OUT_OF_RANGE = 2008;
   public final int reason;

   public DataSourceException(int var1) {
      this.reason = var1;
   }

   public DataSourceException(String var1, int var2) {
      super(var1);
      this.reason = var2;
   }

   public DataSourceException(String var1, Throwable var2, int var3) {
      super(var1, var2);
      this.reason = var3;
   }

   public DataSourceException(Throwable var1, int var2) {
      super(var1);
      this.reason = var2;
   }

   public static boolean isCausedByPositionOutOfRange(IOException var0) {
      while (var0 != null) {
         if (var0 instanceof DataSourceException && ((DataSourceException)var0).reason == 2008) {
            return true;
         }

         var0 = var0.getCause();
      }

      return false;
   }
}

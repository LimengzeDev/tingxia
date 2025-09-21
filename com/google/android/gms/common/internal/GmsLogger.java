package com.google.android.gms.common.internal;

import android.util.Log;

public final class GmsLogger {
   private final String zza;
   private final String zzb;

   public GmsLogger(String var1) {
      this(var1, null);
   }

   public GmsLogger(String var1, String var2) {
      Preconditions.checkNotNull(var1, "log tag cannot be null");
      boolean var3;
      if (var1.length() <= 23) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "tag \"%s\" is longer than the %d character maximum", var1, 23);
      this.zza = var1;
      if (var2 != null && var2.length() > 0) {
         this.zzb = var2;
      } else {
         this.zzb = null;
      }
   }

   private final String zza(String var1) {
      String var2 = this.zzb;
      return var2 == null ? var1 : var2.concat(var1);
   }

   private final String zzb(String var1, Object... var2) {
      String var4 = String.format(var1, var2);
      var1 = this.zzb;
      return var1 == null ? var4 : var1.concat(var4);
   }

   public boolean canLog(int var1) {
      return Log.isLoggable(this.zza, var1);
   }

   public boolean canLogPii() {
      return false;
   }

   public void d(String var1, String var2) {
      if (this.canLog(3)) {
         Log.d(var1, this.zza(var2));
      }
   }

   public void d(String var1, String var2, Throwable var3) {
      if (this.canLog(3)) {
         Log.d(var1, this.zza(var2), var3);
      }
   }

   public void e(String var1, String var2) {
      if (this.canLog(6)) {
         Log.e(var1, this.zza(var2));
      }
   }

   public void e(String var1, String var2, Throwable var3) {
      if (this.canLog(6)) {
         Log.e(var1, this.zza(var2), var3);
      }
   }

   public void efmt(String var1, String var2, Object... var3) {
      if (this.canLog(6)) {
         Log.e(var1, this.zzb(var2, var3));
      }
   }

   public void i(String var1, String var2) {
      if (this.canLog(4)) {
         Log.i(var1, this.zza(var2));
      }
   }

   public void i(String var1, String var2, Throwable var3) {
      if (this.canLog(4)) {
         Log.i(var1, this.zza(var2), var3);
      }
   }

   public void pii(String var1, String var2) {
   }

   public void pii(String var1, String var2, Throwable var3) {
   }

   public void v(String var1, String var2) {
      if (this.canLog(2)) {
         Log.v(var1, this.zza(var2));
      }
   }

   public void v(String var1, String var2, Throwable var3) {
      if (this.canLog(2)) {
         Log.v(var1, this.zza(var2), var3);
      }
   }

   public void w(String var1, String var2) {
      if (this.canLog(5)) {
         Log.w(var1, this.zza(var2));
      }
   }

   public void w(String var1, String var2, Throwable var3) {
      if (this.canLog(5)) {
         Log.w(var1, this.zza(var2), var3);
      }
   }

   public void wfmt(String var1, String var2, Object... var3) {
      if (this.canLog(5)) {
         Log.w(this.zza, this.zzb(var2, var3));
      }
   }

   public void wtf(String var1, String var2, Throwable var3) {
      if (this.canLog(7)) {
         Log.e(var1, this.zza(var2), var3);
         Log.wtf(var1, this.zza(var2), var3);
      }
   }
}

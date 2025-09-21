package com.google.android.gms.common.api.internal;

import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

final class zacd<T> implements OnCompleteListener<T> {
   private final GoogleApiManager zaa;
   private final int zab;
   private final ApiKey<?> zac;
   private final long zad;
   private final long zae;

   zacd(GoogleApiManager var1, int var2, ApiKey<?> var3, long var4, long var6, String var8, String var9) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = var4;
      this.zae = var6;
   }

   static <T> zacd<T> zaa(GoogleApiManager var0, int var1, ApiKey<?> var2) {
      if (!var0.zaF()) {
         return null;
      } else {
         RootTelemetryConfiguration var9 = RootTelemetryConfigManager.getInstance().getConfig();
         boolean var7;
         if (var9 != null) {
            if (!var9.getMethodInvocationTelemetryEnabled()) {
               return null;
            }

            boolean var8 = var9.getMethodTimingTelemetryEnabled();
            zabq var11 = var0.zak(var2);
            var7 = var8;
            if (var11 != null) {
               if (!(var11.zaf() instanceof BaseGmsClient)) {
                  return null;
               }

               BaseGmsClient var10 = (BaseGmsClient)var11.zaf();
               var7 = var8;
               if (var10.hasConnectionInfo()) {
                  var7 = var8;
                  if (!var10.isConnecting()) {
                     ConnectionTelemetryConfiguration var12 = zab(var11, var10, var1);
                     if (var12 == null) {
                        return null;
                     }

                     var11.zaq();
                     var7 = var12.getMethodTimingTelemetryEnabled();
                  }
               }
            }
         } else {
            var7 = true;
         }

         long var3;
         if (var7) {
            var3 = System.currentTimeMillis();
         } else {
            var3 = 0L;
         }

         long var5;
         if (var7) {
            var5 = SystemClock.elapsedRealtime();
         } else {
            var5 = 0L;
         }

         return new zacd<>(var0, var1, var2, var3, var5, null, null);
      }
   }

   private static ConnectionTelemetryConfiguration zab(zabq<?> var0, BaseGmsClient<?> var1, int var2) {
      ConnectionTelemetryConfiguration var4 = var1.getTelemetryConfiguration();
      if (var4 != null && var4.getMethodInvocationTelemetryEnabled()) {
         int[] var3 = var4.getMethodInvocationMethodKeyAllowlist();
         if (var3 == null) {
            var3 = var4.getMethodInvocationMethodKeyDisallowlist();
            if (var3 != null && ArrayUtils.contains(var3, var2)) {
               return null;
            }
         } else if (!ArrayUtils.contains(var3, var2)) {
            return null;
         }

         if (var0.zac() < var4.getMaxMethodInvocationsLogged()) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public final void onComplete(Task<T> var1) {
      if (this.zaa.zaF()) {
         RootTelemetryConfiguration var15 = RootTelemetryConfigManager.getInstance().getConfig();
         if (var15 == null || var15.getMethodInvocationTelemetryEnabled()) {
            zabq var16 = this.zaa.zak(this.zac);
            if (var16 != null && var16.zaf() instanceof BaseGmsClient) {
               BaseGmsClient var14 = (BaseGmsClient)var16.zaf();
               long var10 = this.zad;
               int var4 = 1;
               boolean var2;
               if (var10 > 0L) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               int var9 = var14.getGCoreServiceId();
               int var5;
               int var6;
               boolean var25;
               if (var15 == null) {
                  var5 = 0;
                  var6 = 5000;
                  var4 = 100;
                  var25 = var2;
               } else {
                  var25 = (boolean)(var2 & var15.getMethodTimingTelemetryEnabled());
                  var6 = var15.getBatchPeriodMillis();
                  int var8 = var15.getMaxMethodInvocationsInBatch();
                  var5 = var15.getVersion();
                  var2 = var25;
                  int var3 = var8;
                  if (var14.hasConnectionInfo()) {
                     var2 = var25;
                     var3 = var8;
                     if (!var14.isConnecting()) {
                        ConnectionTelemetryConfiguration var29 = zab(var16, var14, this.zab);
                        if (var29 == null) {
                           return;
                        }

                        if (var29.getMethodTimingTelemetryEnabled() && this.zad > 0L) {
                           var2 = (boolean)var4;
                        } else {
                           var2 = (boolean)0;
                        }

                        var3 = var29.getMaxMethodInvocationsLogged();
                     }
                  }

                  var4 = var3;
                  var25 = var2;
               }

               GoogleApiManager var30 = this.zaa;
               int var23;
               if (var1.isSuccessful()) {
                  var2 = 0;
                  var23 = 0;
               } else {
                  label87: {
                     if (var1.isCanceled()) {
                        var2 = 100;
                     } else {
                        Exception var17 = var1.getException();
                        if (var17 instanceof ApiException) {
                           Status var18 = ((ApiException)var17).getStatus();
                           int var27 = var18.getStatusCode();
                           ConnectionResult var19 = var18.getConnectionResult();
                           if (var19 == null) {
                              var2 = -1;
                           } else {
                              var2 = var19.getErrorCode();
                           }

                           var23 = var2;
                           var2 = var27;
                           break label87;
                        }

                        var2 = 101;
                     }

                     var23 = -1;
                  }
               }

               long var12;
               if (var25) {
                  var12 = this.zad;
                  var10 = System.currentTimeMillis();
                  var25 = (int)(SystemClock.elapsedRealtime() - this.zae);
               } else {
                  var12 = 0L;
                  var10 = 0L;
                  var25 = -1;
               }

               var30.zay(new MethodInvocation(this.zab, var2, var23, var12, var10, null, null, var9, var25), var5, (long)var6, var4);
            }
         }
      }
   }
}

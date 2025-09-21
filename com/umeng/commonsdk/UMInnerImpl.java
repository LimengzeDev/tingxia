package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.internal.d;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.internal.utils.b;
import com.umeng.commonsdk.internal.utils.j;
import com.umeng.commonsdk.statistics.common.ULog;

public class UMInnerImpl {
   private static boolean isInternal;

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void initAndSendInternal(Context var0) {
      Class<UMInnerImpl> var1 = UMInnerImpl.class;
      synchronized (var1){} // $VF: monitorenter 
      if (var0 != null) {
         try {
            if (!isInternal) {
               Runnable var10 = new Runnable(var0) {
                  final Context a;

                  {
                     this.a = var1;
                  }

                  // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                  // $VF: Could not inline inconsistent finally blocks
                  // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                  @Override
                  public void run() {
                     Throwable var10000;
                     label198: {
                        boolean var1;
                        try {
                           String var3 = UMFrUtils.getCurrentProcessName(this.a);
                           String var2 = this.a.getPackageName();
                           if (TextUtils.isEmpty(var3) || TextUtils.isEmpty(var2)) {
                              return;
                           }

                           var1 = var3.equals(var2);
                        } catch (Throwable var33) {
                           var10000 = var33;
                           boolean var10001 = false;
                           break label198;
                        }

                        if (!var1) {
                           return;
                        }

                        try {
                           if (!b.a(this.a).a()) {
                              b.a(this.a).b();
                           }
                        } catch (Throwable var32) {
                           Throwable var37 = var32;

                           label187:
                           try {
                              StringBuilder var34 = new StringBuilder();
                              var34.append("e is ");
                              var34.append(var37);
                              ULog.e("internal", var34.toString());
                              break label187;
                           } catch (Throwable var31) {
                              var10000 = var31;
                              boolean var39 = false;
                              break label198;
                           }
                        }

                        try {
                           j.b(this.a);
                           return;
                        } catch (Throwable var30) {
                           Throwable var35 = var30;

                           label182:
                           try {
                              StringBuilder var38 = new StringBuilder();
                              var38.append("e is ");
                              var38.append(var35);
                              ULog.e("internal", var38.toString());
                              return;
                           } catch (Throwable var29) {
                              var10000 = var29;
                              boolean var40 = false;
                              break label182;
                           }
                        }
                     }

                     Throwable var36 = var10000;
                     UMCrashManager.reportCrash(this.a, var36);
                  }
               };
               Thread var11 = new Thread(var10);
               var11.start();
               isInternal = true;
               sendInternal(var0);
            }
         } catch (Throwable var9) {
            Throwable var2 = var9;

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("e is ");
               var3.append(var2.getMessage());
               ULog.e("internal", var3.toString());
               UMCrashManager.reportCrash(var0, var2);
               return;
            } finally {
               // $VF: monitorexit
            }
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void sendInternal(Context var0) {
      Class<UMInnerImpl> var1 = UMInnerImpl.class;
      synchronized (var1){} // $VF: monitorenter 
      if (var0 != null) {
         try {
            Runnable var10 = new Runnable(var0) {
               final Context a;

               {
                  this.a = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  Throwable var10000;
                  label104: {
                     boolean var1;
                     try {
                        String var3 = UMFrUtils.getCurrentProcessName(this.a);
                        String var2 = this.a.getPackageName();
                        if (TextUtils.isEmpty(var3) || TextUtils.isEmpty(var2)) {
                           return;
                        }

                        var1 = var3.equals(var2);
                     } catch (Throwable var15) {
                        var10000 = var15;
                        boolean var10001 = false;
                        break label104;
                     }

                     if (!var1) {
                        return;
                     }

                     try {
                        d.b(this.a);
                        return;
                     } catch (Throwable var14) {
                        Throwable var16 = var14;

                        label94:
                        try {
                           StringBuilder var18 = new StringBuilder();
                           var18.append("e is ");
                           var18.append(var16);
                           ULog.e("internal", var18.toString());
                           return;
                        } catch (Throwable var13) {
                           var10000 = var13;
                           boolean var19 = false;
                           break label94;
                        }
                     }
                  }

                  Throwable var17 = var10000;
                  UMCrashManager.reportCrash(this.a, var17);
               }
            };
            Thread var11 = new Thread(var10);
            var11.start();
            isInternal = true;
         } catch (Throwable var9) {
            Throwable var2 = var9;

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append("e is ");
               var3.append(var2.getMessage());
               ULog.e("internal", var3.toString());
               UMCrashManager.reportCrash(var0, var2);
               return;
            } finally {
               // $VF: monitorexit
            }
         }
      }
   }
}

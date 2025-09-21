package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMLogDataProtocol;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.b;
import com.umeng.commonsdk.statistics.common.ULog;

public class UMConfigureInternation {
   private static boolean isInternal;

   public static void doSelfCheck(Context var0) {
      try {
         String var2 = UMFrUtils.getCurrentProcessName(var0);
         String var1 = var0.getPackageName();
         if (!TextUtils.isEmpty(var2) && !TextUtils.isEmpty(var1) && var2.equals(var1)) {
            UMWorkDispatch.sendEvent(var0, 32801, b.a(var0).a(), null);
         }
      } finally {
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void sendInternal(Context var0) {
      Class<UMConfigureInternation> var1 = UMConfigureInternation.class;
      synchronized (var1){} // $VF: monitorenter 
      if (var0 != null) {
         try {
            if (!isInternal) {
               Runnable var3 = new Runnable(var0) {
                  final Context a;

                  {
                     this.a = var1;
                  }

                  @Override
                  public void run() {
                     try {
                        String var1 = UMFrUtils.getCurrentProcessName(this.a);
                        String var2 = this.a.getPackageName();
                        if (!TextUtils.isEmpty(var1)
                           && !TextUtils.isEmpty(var2)
                           && var1.equals(var2)
                           && UMEnvelopeBuild.isReadyBuild(this.a, UMLogDataProtocol.UMBusinessType.U_INTERNAL)) {
                           Context var5 = this.a;
                           UMWorkDispatch.sendEvent(var5, 32777, b.a(var5).a(), null);
                        }
                     } finally {
                        return;
                     }
                  }
               };
               Thread var11 = new Thread(var3);
               var11.start();
               isInternal = true;
            }
         } catch (Throwable var9) {
            Throwable var10 = var9;

            try {
               StringBuilder var2 = new StringBuilder();
               var2.append("e is ");
               var2.append(var10.getMessage());
               ULog.e("internal", var2.toString());
               return;
            } finally {
               // $VF: monitorexit
            }
         }
      }
   }
}

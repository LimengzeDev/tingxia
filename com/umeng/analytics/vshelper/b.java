package com.umeng.analytics.vshelper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.CoreProtocol;
import com.umeng.analytics.pro.ap;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import java.util.HashMap;
import org.json.JSONObject;

public class b implements ap {
   private static final String a = "RealTimeDebugSwitch";
   private static int b;

   @Override
   public void a() {
   }

   @Override
   public void a(Activity var1) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(Activity var1, Bundle var2) {
      if (b == 0) {
         Intent var38 = var1.getIntent();
         if (var38 != null) {
            Uri var8 = var38.getData();
            if (var8 != null) {
               String var39 = var8.getScheme();
               if (var39 != null && var39.startsWith("um.")) {
                  String var40 = var8.getQueryParameter("debugkey");
                  String var43 = var8.getQueryParameter("sendaging");
                  if (!TextUtils.isEmpty(var40)) {
                     long var4;
                     label244: {
                        if (!TextUtils.isEmpty(var43)) {
                           label242:
                           try {
                              var4 = Long.valueOf(var43);
                              break label244;
                           } finally {
                              break label242;
                           }
                        }

                        var4 = 0L;
                     }

                     HashMap var44 = new HashMap();
                     var44.put("debugkey", var40);
                     long var48;
                     int var3 = (var48 = var4 - 0L) == 0L ? 0 : (var48 < 0L ? -1 : 1);
                     if (var3 < 0) {
                        if (AnalyticsConfig.isRealTimeDebugMode()) {
                           UMRTLog.i("MobclickRT", "--->>> call turnOffRealTimeDebug because sendaging < 0");
                           AnalyticsConfig.turnOffRealTimeDebug();
                           Context var31 = var1.getApplicationContext();
                           UMWorkDispatch.sendEvent(var31, 8215, CoreProtocol.getInstance(var31), null);
                        } else {
                           UMRTLog.i("MobclickRT", "--->>> Not currently in RealTimeDebug mode and doing nothing.");
                        }
                     } else if (var3 > 0) {
                        AnalyticsConfig.turnOnRealTimeDebug(var44);
                        JSONObject var45 = new JSONObject();
                        long var6 = var4;

                        label235: {
                           label257: {
                              try {
                                 var45.put("startTime", System.currentTimeMillis());
                              } catch (Throwable var28) {
                                 boolean var10001 = false;
                                 break label257;
                              }

                              var6 = var4;
                              if (var4 < 60L) {
                                 var6 = 60L;
                              }

                              var4 = var6;
                              if (var6 > 240L) {
                                 var4 = 240L;
                              }

                              var6 = var4;

                              try {
                                 var45.put("period", var4);
                              } catch (Throwable var27) {
                                 boolean var46 = false;
                                 break label257;
                              }

                              var6 = var4;

                              label226:
                              try {
                                 var45.put("debugkey", var40);
                                 break label235;
                              } catch (Throwable var26) {
                                 boolean var47 = false;
                                 break label226;
                              }
                           }

                           var4 = var6;
                        }

                        Context var32 = var1.getApplicationContext();
                        UMWorkDispatch.sendEvent(var32, 8214, CoreProtocol.getInstance(var32), var45);
                        StringBuilder var33 = new StringBuilder();
                        var33.append("--->>> turnOnRealTimeDebug[persistent] dk: ");
                        var33.append(var40);
                        var33.append("; period: ");
                        var33.append(var4);
                        UMRTLog.i("MobclickRT", var33.toString());
                     } else {
                        AnalyticsConfig.turnOnRealTimeDebug(var44);
                        Context var34 = var1.getApplicationContext();
                        UMWorkDispatch.sendEvent(var34, 8215, CoreProtocol.getInstance(var34), null);
                        StringBuilder var35 = new StringBuilder();
                        var35.append("--->>> turnOnRealTimeDebug[non-persistent] dk: ");
                        var35.append(var40);
                        UMRTLog.i("MobclickRT", var35.toString());
                     }
                  }
               } else {
                  StringBuilder var30 = new StringBuilder();
                  var30.append("--->>> scheme: ");
                  var30.append(var39);
                  UMRTLog.i("MobclickRT", var30.toString());
               }
            } else {
               StringBuilder var36 = new StringBuilder();
               var36.append("--->>> uri: ");
               var36.append(var8);
               UMRTLog.i("MobclickRT", var36.toString());
            }
         } else {
            StringBuilder var37 = new StringBuilder();
            var37.append("--->>> intent: ");
            var37.append(var38);
            UMRTLog.i("MobclickRT", var37.toString());
         }
      }
   }

   @Override
   public void b() {
   }

   @Override
   public void b(Activity var1) {
   }

   @Override
   public void b(Activity var1, Bundle var2) {
   }

   @Override
   public void c() {
   }

   @Override
   public void c(Activity var1) {
      b++;
   }

   @Override
   public void d(Activity var1) {
      b--;
   }

   @Override
   public void e(Activity var1) {
   }
}

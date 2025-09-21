package com.umeng.commonsdk.vchannel;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

public class Sender {
   private static long INTERVAL_THRESHOLD;
   public static final String VCHANNEL_VERSION = "1.0.0";
   private static Map<String, String> customHeader;
   private static long lastTriggerTime;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void handleEvent(Context var0, b var1) {
      if (var0 == null) {
         UMRTLog.e("MobclickRT", "--->>> Sender:handleEvent: context is null.");
      } else {
         Throwable var10000;
         label238: {
            JSONObject var2;
            try {
               var2 = new JSONObject();
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label238;
            }

            label236: {
               Map var3;
               try {
                  var2.put("v_sdk_v", "1.0.0");
                  var3 = customHeader;
               } catch (Throwable var32) {
                  boolean var38 = false;
                  break label236;
               }

               label210:
               if (var3 != null) {
                  Iterator var4;
                  try {
                     if (var3.size() <= 0) {
                        break label210;
                     }

                     var4 = customHeader.keySet().iterator();
                  } catch (Throwable var31) {
                     boolean var39 = false;
                     break label210;
                  }

                  while (true) {
                     try {
                        if (!var4.hasNext()) {
                           break;
                        }

                        String var36 = (String)var4.next();
                        var2.put(var36, customHeader.get(var36));
                     } catch (Throwable var30) {
                        boolean var40 = false;
                        break;
                     }
                  }
               }
            }

            label225:
            try {
               JSONObject var37 = new JSONObject();
               var37.put("analytics", var1.d());
               UMEnvelopeBuild.buildEnvelopeWithExtHeader(var0, var2, var37, a.c, "v", "1.0.0");
               return;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var41 = false;
               break label225;
            }
         }

         Throwable var35 = var10000;
         UMCrashManager.reportCrash(var0, var35);
      }
   }

   public static void onEvent(Context var0, String var1, Map<String, Object> var2) {
      if (var0 == null) {
         UMRTLog.e("MobclickRT", "--->>> Sender: onEvent: context is null.");
      } else if (TextUtils.isEmpty(var1)) {
         UMRTLog.e("MobclickRT", "--->>> Sender: onEvent: eventID is null or an empty string.");
      } else if (var2 == null) {
         UMRTLog.e("MobclickRT", "--->>> Sender: onEvent: map is null.");
      } else if (!UMFrUtils.isOnline(var0)) {
         UMRTLog.e("MobclickRT", "--->>> Sender: onEvent: Network unavailable.");
      } else if (System.currentTimeMillis() - lastTriggerTime < INTERVAL_THRESHOLD) {
         UMRTLog.e("MobclickRT", "--->>> Sender: onEvent: The interval between events is less than 500 milliseconds.");
      } else {
         b var3 = new b(var0);
         var3.a(var1);
         var3.a(System.currentTimeMillis());
         var3.a(var2);

         label41:
         try {
            UMWorkDispatch.sendEvent(var0, 32779, com.umeng.commonsdk.internal.b.a(var0).a(), var3);
         } finally {
            break label41;
         }

         lastTriggerTime = System.currentTimeMillis();
      }
   }

   public static void setCustomHeader(Map<String, String> var0) {
      if (var0 != null) {
         customHeader = var0;
      }
   }
}

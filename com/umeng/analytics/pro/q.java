package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMRTLog;
import org.json.JSONArray;
import org.json.JSONObject;

public class q {
   public static long a(JSONArray var0) {
      return (long)var0.toString().getBytes().length;
   }

   public static long a(JSONObject var0) {
      return (long)var0.toString().getBytes().length;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static JSONObject a(Context var0, long var1, JSONObject var3) {
      JSONObject var6 = new JSONObject();
      JSONObject var5 = var6;

      try {
         if (!var3.has("content")) {
            return var5;
         }
      } catch (Throwable var427) {
         boolean var10001 = false;
         return var6;
      }

      JSONObject var7;
      try {
         var7 = var3.getJSONObject("content");
      } catch (Throwable var426) {
         boolean var430 = false;
         return var6;
      }

      label2074: {
         try {
            if (!var7.has("analytics")) {
               break label2074;
            }
         } catch (Throwable var425) {
            boolean var431 = false;
            return var6;
         }

         try {
            var5 = var7.getJSONObject("analytics");
         } catch (Throwable var421) {
            boolean var432 = false;
            return var6;
         }

         label2075: {
            try {
               if (!var5.has("ekv")) {
                  break label2075;
               }
            } catch (Throwable var424) {
               boolean var433 = false;
               return var6;
            }

            try {
               var5.remove("ekv");
            } catch (Throwable var420) {
               boolean var434 = false;
               return var6;
            }
         }

         label2076: {
            try {
               if (!var5.has("gkv")) {
                  break label2076;
               }
            } catch (Throwable var423) {
               boolean var435 = false;
               return var6;
            }

            try {
               var5.remove("gkv");
            } catch (Throwable var419) {
               boolean var436 = false;
               return var6;
            }
         }

         label2077: {
            try {
               if (!var5.has("error")) {
                  break label2077;
               }
            } catch (Throwable var422) {
               boolean var437 = false;
               return var6;
            }

            try {
               var5.remove("error");
            } catch (Throwable var418) {
               boolean var438 = false;
               return var6;
            }
         }

         try {
            var7.put("analytics", var5);
         } catch (Throwable var417) {
            boolean var439 = false;
            return var6;
         }
      }

      try {
         var6.put("content", var7);
      } catch (Throwable var416) {
         boolean var440 = false;
         return var6;
      }

      label2078: {
         try {
            if (!var3.has("header")) {
               break label2078;
            }
         } catch (Throwable var415) {
            boolean var441 = false;
            return var6;
         }

         try {
            var6.put("header", var3.getJSONObject("header"));
         } catch (Throwable var414) {
            boolean var442 = false;
            return var6;
         }
      }

      var5 = var6;

      try {
         if (a(var6) <= var1) {
            return var5;
         }
      } catch (Throwable var413) {
         boolean var443 = false;
         return var6;
      }

      var3 = null;
      var5 = null;

      try {
         i.a(var0).i();
      } catch (Throwable var412) {
         boolean var444 = false;
         return var3;
      }

      try {
         i.a(var0).h();
      } catch (Throwable var411) {
         boolean var445 = false;
         return var3;
      }

      try {
         i.a(var0).b(true, false);
      } catch (Throwable var410) {
         boolean var446 = false;
         return var3;
      }

      try {
         i.a(var0).a();
      } catch (Throwable var409) {
         boolean var447 = false;
         return var3;
      }

      try {
         UMRTLog.i("MobclickRT", "--->>> u-app packet overload !!! ");
         return var5;
      } catch (Throwable var408) {
         boolean var448 = false;
         return var3;
      }
   }
}

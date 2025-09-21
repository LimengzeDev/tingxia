package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.service.UMGlobalContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class r {
   private static final int a = 0;
   private static final int b = 1;
   private static final int c = 2;
   private static final int d = 3;
   private final long e = 60000L;

   private r() {
   }

   public static r a() {
      return r.a.a;
   }

   private void a(JSONObject var1, boolean var2) {
      if (!var2 && var1.has("sessions")) {
         var1.remove("sessions");
      }

      if (var1.has("active_user")) {
         var1.remove("active_user");
      }

      if (var1.has("error")) {
         var1.remove("error");
      }

      if (var1.has("ekv")) {
         var1.remove("ekv");
      }

      if (var1.has("gkv")) {
         var1.remove("gkv");
      }

      if (var1.has("active_user")) {
         var1.remove("active_user");
      }

      if (var1.has("userlevel")) {
         var1.remove("userlevel");
      }
   }

   private JSONArray b() {
      JSONArray var3 = new JSONArray();

      try {
         long var1 = System.currentTimeMillis();
         JSONObject var4 = new JSONObject();
         var4.put("id", y.a().a(UMGlobalContext.getAppContext(null)));
         var4.put("start_time", var1);
         var4.put("end_time", var1 + 60000L);
         var4.put("duration", 60000L);
         var3.put(var4);
      } catch (JSONException var5) {
      }

      return var3;
   }

   private JSONArray c() {
      JSONArray var3 = new JSONArray();

      try {
         long var1 = System.currentTimeMillis();
         JSONObject var4 = new JSONObject();
         var4.put("id", y.a().d(UMGlobalContext.getAppContext(null)));
         var4.put("start_time", var1);
         var3.put(var4);
      } catch (JSONException var5) {
      }

      return var3;
   }

   public int a(Context var1) {
      return Integer.valueOf(UMEnvelopeBuild.imprintProperty(var1, "defcon", String.valueOf(0)));
   }

   public void a(JSONObject var1, Context var2) {
      int var3 = this.a(var2);
      if (var3 == 1) {
         this.a(var1, true);
         i.a(var2).b(false, true);
      } else if (var3 == 2) {
         var1.remove("sessions");

         try {
            var1.put("sessions", this.b());
         } catch (Exception var5) {
         }

         this.a(var1, true);
         i.a(var2).b(false, true);
      } else if (var3 == 3) {
         this.a(var1, false);
         i.a(var2).b(false, true);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void b(JSONObject var1, Context var2) {
      int var3 = this.a(var2);
      if (var3 == 1) {
         if (var1.has("active_user")) {
            var1.remove("active_user");
         }

         label53:
         if (var1.has("sessions")) {
            int var4;
            JSONArray var5;
            try {
               var5 = var1.getJSONArray("sessions");
               var4 = var5.length();
            } catch (JSONException var9) {
               boolean var10001 = false;
               break label53;
            }

            for (int var11 = 0; var11 < var4; var11++) {
               try {
                  var1 = var5.getJSONObject(var11);
                  if (var1.has("_$sp")) {
                     var1.remove("_$sp");
                  }
               } catch (JSONException var7) {
                  boolean var12 = false;
                  break;
               }

               try {
                  if (var1.has("_$pp")) {
                     var1.remove("_$pp");
                  }
               } catch (JSONException var8) {
                  boolean var13 = false;
                  break;
               }
            }
         }

         i.a(var2).a(false, true);
      } else if (var3 == 2) {
         if (var1.has("active_user")) {
            var1.remove("active_user");
         }

         if (var1.has("sessions")) {
            var1.remove("sessions");
         }

         try {
            var1.put("sessions", this.c());
         } catch (Exception var6) {
         }

         i.a(var2).a(false, true);
      } else if (var3 == 3) {
         if (var1.has("active_user")) {
            var1.remove("active_user");
         }

         var1.remove("sessions");
         i.a(var2).a(false, true);
      }
   }

   private static class a {
      public static final r a = new r();
   }
}

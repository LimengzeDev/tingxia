package com.umeng.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

public final class b {
   private static b a;
   private static Context b;
   private static String c;
   private static final String d = "mobclick_agent_user_";

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static b a(Context var0) {
      Class<b> var1 = b.class;
      synchronized (var1){} // $VF: monitorenter 

      label139: {
         Throwable var10000;
         label143: {
            label137: {
               try {
                  if (b != null) {
                     break label137;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label143;
               }

               if (var0 != null) {
                  try {
                     b = var0.getApplicationContext();
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var24 = false;
                     break label143;
                  }
               }
            }

            try {
               if (b != null) {
                  c = var0.getPackageName();
               }
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label143;
            }

            label127:
            try {
               var23 = b.a.a;
               break label139;
            } catch (Throwable var18) {
               var10000 = var18;
               boolean var26 = false;
               break label127;
            }
         }

         Throwable var22 = var10000;
         // $VF: monitorexit
         throw var22;
      }

      // $VF: monitorexit
      return var23;
   }

   public static String a(Context var0, String var1, String var2) {
      if (var0 == null) {
         return "";
      } else {
         SharedPreferences var3 = var0.getApplicationContext().getSharedPreferences(var1, 0);
         return var3 != null ? var3.getString(var2, "") : "";
      }
   }

   public static void a(Context var0, String var1) {
      Editor var2 = var0.getApplicationContext().getSharedPreferences(var1, 0).edit();
      var2.remove("debugkey");
      var2.remove("period");
      var2.remove("startTime");
      var2.clear();
      var2.commit();
   }

   public static void a(Context var0, String var1, String var2, String var3) {
      if (var0 != null) {
         SharedPreferences var4 = var0.getApplicationContext().getSharedPreferences(var1, 0);
         if (var4 != null) {
            Editor var5 = var4.edit();
            if (var5 != null) {
               var5.putString(var2, var3);
               var5.commit();
            }
         }
      }
   }

   private SharedPreferences e() {
      Context var1 = b;
      if (var1 == null) {
         return null;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("mobclick_agent_user_");
         var2.append(c);
         return var1.getSharedPreferences(var2.toString(), 0);
      }
   }

   public void a(int var1) {
      SharedPreferences var2 = PreferenceWrapper.getDefault(b);
      if (var2 != null) {
         var2.edit().putInt("vt", var1).commit();
      }
   }

   public void a(String var1) {
      SharedPreferences var2 = PreferenceWrapper.getDefault(b);
      if (var2 != null) {
         var2.edit().putString("st", var1).commit();
      }
   }

   public void a(String var1, String var2) {
      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         Editor var3 = this.e().edit();
         var3.putString("au_p", var1);
         var3.putString("au_u", var2);
         var3.commit();
      }
   }

   public String[] a() {
      SharedPreferences var4 = this.e();
      Object var2 = null;
      String[] var1 = (String[])var2;
      if (var4 != null) {
         String var3 = var4.getString("au_p", null);
         String var5 = var4.getString("au_u", null);
         var1 = (String[])var2;
         if (!TextUtils.isEmpty(var3)) {
            var1 = (String[])var2;
            if (!TextUtils.isEmpty(var5)) {
               var1 = new String[]{var3, var5};
            }
         }
      }

      return var1;
   }

   public void b() {
      SharedPreferences var1 = this.e();
      if (var1 != null) {
         var1.edit().remove("au_p").remove("au_u").commit();
      }
   }

   public String c() {
      SharedPreferences var1 = PreferenceWrapper.getDefault(b);
      return var1 != null ? var1.getString("st", null) : null;
   }

   public int d() {
      SharedPreferences var1 = PreferenceWrapper.getDefault(b);
      return var1 != null ? var1.getInt("vt", 0) : 0;
   }

   private static final class a {
      private static final b a = new b();
   }
}

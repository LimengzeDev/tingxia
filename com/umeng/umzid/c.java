package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;

public class c {
   public static String a(Context var0) {
      if (var0 != null) {
         SharedPreferences var1 = a.a(var0);
         if (var1 != null) {
            return var1.getString("aaid", null);
         }
      }

      return null;
   }

   public static String a(String var0) {
      try {
         return new String(Base64.decode(var0.getBytes("UTF-8"), 2));
      } catch (UnsupportedEncodingException var1) {
         return "";
      }
   }

   public static void a(Context var0, String var1) {
      var1 = b(var1);
      if (var0 != null && var1 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("mac", var1).commit();
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String b(Context var0) {
      Class var1;
      try {
         var1 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
      } catch (Throwable var22) {
         boolean var10001 = false;
         return "";
      }

      if (var1 != null) {
         Method var2;
         try {
            var2 = var1.getDeclaredMethod("getMac", Context.class);
         } catch (Throwable var21) {
            boolean var25 = false;
            return "";
         }

         if (var2 != null) {
            try {
               var2.setAccessible(true);
               var23 = var2.invoke(var1, var0);
            } catch (Throwable var20) {
               boolean var26 = false;
               return "";
            }

            if (var23 != null) {
               try {
                  if (var23 instanceof String) {
                     return (String)var23;
                  }
               } catch (Throwable var19) {
                  boolean var27 = false;
                  return "";
               }
            }
         }
      }

      return "";
   }

   public static String b(String var0) {
      try {
         return Base64.encodeToString(var0.getBytes("UTF-8"), 2);
      } catch (UnsupportedEncodingException var1) {
         return "";
      }
   }

   public static void b(Context var0, String var1) {
      var1 = b(var1);
      if (var0 != null && var1 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("oaid", var1).commit();
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c(Context var0) {
      Class var1;
      try {
         var1 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
      } catch (Throwable var22) {
         boolean var10001 = false;
         return "";
      }

      if (var1 != null) {
         Method var2;
         try {
            var2 = var1.getDeclaredMethod("getOaid", Context.class);
         } catch (Throwable var21) {
            boolean var25 = false;
            return "";
         }

         if (var2 != null) {
            try {
               var2.setAccessible(true);
               var23 = var2.invoke(var1, var0);
            } catch (Throwable var20) {
               boolean var26 = false;
               return "";
            }

            if (var23 != null) {
               try {
                  if (var23 instanceof String) {
                     return (String)var23;
                  }
               } catch (Throwable var19) {
                  boolean var27 = false;
                  return "";
               }
            }
         }
      }

      return "";
   }

   public static void c(Context var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("resetToken", var1).commit();
            }
         }
      }
   }

   public static boolean c(String var0) {
      return TextUtils.isEmpty(var0) ? false : var0.equals(b(a(var0)));
   }

   public static void d(Context var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("uabc", var1).commit();
            }
         }
      }
   }

   public static void e(Context var0, String var1) {
      if (var0 != null && var1 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("aaid", var1).commit();
            }
         }
      }
   }

   public static void f(Context var0, String var1) {
      if (var0 != null && var1 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = a.a(var0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("zdata", var1).commit();
            }
         }
      }
   }
}

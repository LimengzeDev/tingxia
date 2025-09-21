package com.umeng.umcrash;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.uc.crashsdk.export.CrashApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

public class UMCrashUtils {
   public static final String UNKNOW = "";

   public static boolean checkPermission(Context var0, String var1) {
      boolean var3 = false;
      if (var0 == null) {
         return false;
      } else {
         if (VERSION.SDK_INT >= 23) {
            int var2;
            try {
               var2 = (Integer)Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(var0, var1);
            } finally {
               return var3;
            }

            if (var2 != 0) {
               return var3;
            }
         } else if (var0.getPackageManager().checkPermission(var1, var0.getPackageName()) != 0) {
            return var3;
         }

         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String[] getActiveUser(Context var0) {
      Object var3 = null;
      if (var0 == null) {
         return null;
      } else {
         Class var2;
         try {
            var2 = Class.forName("com.umeng.commonsdk.utils.UMUtils");
         } catch (ClassNotFoundException var5) {
            var2 = null;
         }

         String var1 = (String)var3;
         if (var2 != null) {
            try {
               var9 = var2.getMethod("getActiveUser", Context.class);
            } catch (NoSuchMethodException var4) {
               var9 = null;
            }

            var1 = (String)var3;
            if (var9 != null) {
               label45: {
                  try {
                     var8 = var9.invoke(null, var0);
                  } catch (InvocationTargetException | IllegalAccessException var7) {
                     boolean var10001 = false;
                     break label45;
                  }

                  if (var8 == null) {
                     return (String[])var3;
                  }

                  try {
                     var1 = (String[])var8;
                     return var1;
                  } catch (InvocationTargetException | IllegalAccessException var6) {
                     boolean var10 = false;
                  }
               }

               var1 = (String)var3;
            }
         }

         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getInnerConfig(Context var0, String var1, int var2) {
      int var3 = var2;
      if (var0 != null) {
         var3 = var2;

         Throwable var10000;
         label71: {
            try {
               if (TextUtils.isEmpty(var1)) {
                  return var3;
               }

               var10 = var0.getSharedPreferences("um_umcrash", 0);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label71;
            }

            if (var10 == null) {
               return var2;
            }

            label61:
            try {
               var3 = var10.getInt(var1, var2);
               return var3;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var12 = false;
               break label61;
            }
         }

         Throwable var11 = var10000;
         var11.printStackTrace();
         var3 = var2;
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getNetworkOperatorName(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         TelephonyManager var1;
         try {
            var1 = (TelephonyManager)var0.getSystemService("phone");
            if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
               return "";
            }
         } catch (Throwable var7) {
            boolean var10001 = false;
            return "";
         }

         if (var1 != null) {
            try {
               return var1.getNetworkOperatorName();
            } catch (Throwable var6) {
               boolean var8 = false;
               return "";
            }
         } else {
            return "";
         }
      }
   }

   public static boolean isHarmony(Context var0) {
      try {
         return var0.getString(Resources.getSystem().getIdentifier("config_os_brand", "string", "android")).equals("harmony");
      } finally {
         ;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void saveInnerConfig(Context var0, String var1, Object var2) {
      if (var0 != null) {
         Throwable var10000;
         label150: {
            try {
               if (TextUtils.isEmpty(var1)) {
                  return;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label150;
            }

            if (var2 == null) {
               return;
            }

            try {
               var23 = var0.getSharedPreferences("um_umcrash", 0);
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break label150;
            }

            if (var23 == null) {
               return;
            }

            try {
               var24 = var23.edit();
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label150;
            }

            if (var24 == null) {
               return;
            }

            label134:
            try {
               var24.putInt(var1, Integer.parseInt(var2.toString()));
               var24.commit();
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               break label134;
            }
         }

         Throwable var25 = var10000;
         var25.printStackTrace();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setCommonTag(String var0, String var1) {
      Throwable var10000;
      label235: {
         Class var5;
         try {
            var5 = Class.forName("com.umeng.commonsdk.UMConfigure");
         } catch (Throwable var37) {
            var10000 = var37;
            boolean var10001 = false;
            break label235;
         }

         if (var5 == null) {
            return;
         }

         Class var6;
         try {
            var6 = Class.forName("com.umeng.commonsdk.UMConfigure$BS_TYPE");
         } catch (Throwable var36) {
            var10000 = var36;
            boolean var40 = false;
            break label235;
         }

         if (var6 == null) {
            return;
         }

         Method var4;
         try {
            var4 = var5.getDeclaredMethod("setModuleTag", var6, String.class, String.class);
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var41 = false;
            break label235;
         }

         if (var4 == null) {
            return;
         }

         int var3;
         Enum[] var7;
         try {
            var4.setAccessible(true);
            var7 = (Enum[])var6.getEnumConstants();
            var3 = var7.length;
         } catch (Throwable var34) {
            var10000 = var34;
            boolean var42 = false;
            break label235;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               return;
            }

            Enum var39 = var7[var2];
            if (var39 != null) {
               try {
                  if (var39.name().equals("APM")) {
                     var4.invoke(var5, var39, var0, var1);
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var43 = false;
                  break;
               }
            }

            var2++;
         }
      }

      Throwable var38 = var10000;
      var38.printStackTrace();
   }

   public static void setIntegrationTesingParams(String var0) {
      if (CrashApi.getInstance() != null) {
         CrashApi.getInstance().addHeaderInfo("um_dk", var0);
      }

      if (UMCrash.getReporter() != null) {
         HashMap var1 = new HashMap();
         var1.put("um_dk", var0);
         UMCrash.getReporter().addPublicParams(var1);
      }
   }

   public static void setPuidAndProvider(String var0, String var1) {
      if (CrashApi.getInstance() != null) {
         CrashApi.getInstance().addHeaderInfo("um_app_puid", var0);
         CrashApi.getInstance().addHeaderInfo("um_app_provider", var1);
      }

      HashMap var2 = new HashMap();
      var2.put("um_app_puid", var0);
      var2.put("um_app_provider", var1);
      if (UMCrash.getReporter() != null) {
         UMCrash.getReporter().addPublicParams(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String splitByByte(String var0, int var1) {
      StringBuffer var5 = new StringBuffer(var1);

      int var4;
      try {
         var4 = var0.length();
      } catch (Throwable var18) {
         boolean var10001 = false;
         return var5.toString();
      }

      int var2 = 0;

      for (int var3 = 0; var2 < var4; var2++) {
         String var6;
         try {
            var6 = String.valueOf(var0.charAt(var2));
            var3 += var6.getBytes().length;
         } catch (Throwable var17) {
            boolean var19 = false;
            break;
         }

         if (var1 < var3) {
            break;
         }

         try {
            var5.append(var6);
         } catch (Throwable var16) {
            boolean var20 = false;
            break;
         }
      }

      return var5.toString();
   }
}

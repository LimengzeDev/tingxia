package com.efs.sdk.base.core.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkInfo.State;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;

public class NetworkUtil {
   public static final String MOBILE_NETWORK = "2G/3G";
   public static final String NETWORK_CLASS_2G = "2g";
   public static final String NETWORK_CLASS_3G = "3g";
   public static final String NETWORK_CLASS_4G = "4g";
   public static final String NETWORK_CLASS_5G = "5g";
   public static final String NETWORK_CLASS_DENIED = "denied";
   public static final String NETWORK_CLASS_DISCONNECTED = "disconnected";
   public static final String NETWORK_CLASS_UNKNOWN = "unknown";
   public static final String NETWORK_TYPE_WIFI = "wifi";
   public static final String UNKNOW = "";
   public static final String WIFI = "Wi-Fi";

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
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static NetworkInfo getActiveNetworkInfo(Context var0) {
      NetworkInfo var3 = null;
      NetworkInfo var2 = var3;

      Throwable var10000;
      label425: {
         ConnectivityManager var4;
         try {
            var4 = (ConnectivityManager)var0.getSystemService("connectivity");
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var10001 = false;
            break label425;
         }

         if (var4 == null) {
            var2 = var3;

            label388:
            try {
               Log.w("efs.base", "get CONNECTIVITY_SERVICE is null");
               return null;
            } catch (Throwable var54) {
               var10000 = var54;
               boolean var65 = false;
               break label388;
            }
         } else {
            label430: {
               var2 = var3;

               try {
                  var3 = var4.getActiveNetworkInfo();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var66 = false;
                  break label430;
               }

               if (var3 != null) {
                  var2 = var3;
                  NetworkInfo var61 = var3;

                  try {
                     if (var3.isConnected()) {
                        return var61;
                     }
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var67 = false;
                     break label430;
                  }
               }

               var2 = var3;

               try {
                  var64 = var4.getAllNetworkInfo();
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var68 = false;
                  break label430;
               }

               if (var64 == null) {
                  return var3;
               }

               int var1 = 0;

               while (true) {
                  var2 = var3;
                  NetworkInfo var71 = var3;

                  try {
                     if (var1 >= var64.length) {
                        return var71;
                     }
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var69 = false;
                     break;
                  }

                  label404: {
                     if (var64[var1] != null) {
                        var2 = var3;

                        try {
                           if (var64[var1].isConnected()) {
                              break label404;
                           }
                        } catch (Throwable var56) {
                           var10000 = var56;
                           boolean var70 = false;
                           break;
                        }
                     }

                     var1++;
                     continue;
                  }

                  NetworkInfo var72 = var64[var1];
                  return var72;
               }
            }
         }
      }

      Throwable var62 = var10000;
      Log.e("efs.base", "get network info error", var62);
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] getNetworkAccessMode(Context var0) {
      String[] var1 = new String[]{"", ""};
      if (var0 == null) {
         return var1;
      } else {
         label396: {
            label422: {
               try {
                  if (!checkPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
                     break label396;
                  }
               } catch (Throwable var58) {
                  boolean var10001 = false;
                  return var1;
               }

               try {
                  var59 = (ConnectivityManager)var0.getSystemService("connectivity");
               } catch (Throwable var57) {
                  boolean var61 = false;
                  return var1;
               }

               if (var59 == null) {
                  var1[0] = "";
                  return var1;
               }

               NetworkInfo var2;
               try {
                  var2 = var59.getNetworkInfo(1);
               } catch (Throwable var56) {
                  boolean var62 = false;
                  return var1;
               }

               if (var2 != null) {
                  try {
                     if (var2.getState() == State.CONNECTED) {
                        break label422;
                     }
                  } catch (Throwable var55) {
                     boolean var63 = false;
                     return var1;
                  }
               }

               try {
                  var60 = var59.getNetworkInfo(0);
               } catch (Throwable var54) {
                  boolean var64 = false;
                  return var1;
               }

               if (var60 != null) {
                  try {
                     if (var60.getState() != State.CONNECTED) {
                        return var1;
                     }
                  } catch (Throwable var53) {
                     boolean var65 = false;
                     return var1;
                  }

                  var1[0] = "2G/3G";

                  try {
                     var1[1] = var60.getSubtypeName();
                  } catch (Throwable var52) {
                     boolean var66 = false;
                     return var1;
                  }
               }

               return var1;
            }

            var1[0] = "Wi-Fi";
            return var1;
         }

         var1[0] = "";
         return var1;
      }
   }

   public static String getNetworkType(Context var0) {
      if (isRejectAccessNetworkState(var0)) {
         return "denied";
      } else {
         NetworkInfo var2 = getActiveNetworkInfo(var0);
         if (var2 == null) {
            return "disconnected";
         } else if (var2.getType() == 1) {
            return "wifi";
         } else {
            int var1 = var2.getSubtype();
            if (var1 != 20) {
               switch (var1) {
                  case 1:
                  case 2:
                  case 4:
                  case 7:
                  case 11:
                     return "2g";
                  case 3:
                  case 5:
                  case 6:
                  case 8:
                  case 9:
                  case 10:
                  case 12:
                  case 14:
                  case 15:
                     return "3g";
                  case 13:
                     return "4g";
                  default:
                     String var3 = var2.getSubtypeName();
                     if (TextUtils.isEmpty(var3)) {
                        return "unknown";
                     } else {
                        return !var3.equalsIgnoreCase("TD-SCDMA") && !var3.equalsIgnoreCase("WCDMA") && !var3.equalsIgnoreCase("CDMA2000") ? var3 : "3g";
                     }
               }
            } else {
               return "5g";
            }
         }
      }
   }

   public static int getNetworkTypeUmeng(Context var0) {
      try {
         TelephonyManager var2 = (TelephonyManager)var0.getSystemService("phone");
         if (checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
            return var2.getNetworkType();
         }
      } catch (Exception var3) {
         return -100;
      }

      return 0;
   }

   public static boolean hasAccessNetworkState(Context var0) {
      int var1;
      try {
         var1 = var0.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", var0.getPackageName());
      } finally {
         return false;
      }

      return var1 == 0;
   }

   public static boolean isConnected(Context var0) {
      NetworkInfo var1 = getActiveNetworkInfo(var0);
      return var1 != null && var1.isConnected() && var1.getState() == State.CONNECTED;
   }

   public static boolean isRejectAccessNetworkState(Context var0) {
      return !hasAccessNetworkState(var0);
   }

   public static boolean isWifi(Context var0) {
      if (isRejectAccessNetworkState(var0)) {
         return false;
      } else {
         NetworkInfo var1 = getActiveNetworkInfo(var0);
         return var1 != null && var1.isConnected() && var1.getType() == 1;
      }
   }
}

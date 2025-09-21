package com.umeng.commonsdk.statistics.common;

import android.app.Activity;
import android.content.Context;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo.State;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.provider.Settings.System;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import javax.microedition.khronos.opengles.GL10;

public class DeviceConfig {
   public static final int DEFAULT_TIMEZONE = 8;
   private static final String KEY_EMUI_VERSION_CODE = "ro.build.hw_emui_api_level";
   private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
   protected static final String LOG_TAG = "com.umeng.commonsdk.statistics.common.DeviceConfig";
   public static final String MOBILE_NETWORK = "2G/3G";
   public static final String UNKNOW = "";
   public static final String WIFI = "Wi-Fi";
   private static DeviceTypeEnum deviceTypeEnum = DeviceTypeEnum.DEFAULT;
   private static volatile String sAndroidID = "";
   private static volatile String sIDFA = "";
   private static volatile String sImei = "";
   private static volatile boolean sImeiOrMeidFlag = false;
   private static volatile String sImsi = "";
   private static volatile boolean sImsiFlag = false;
   private static volatile String sMeid = "";
   private static volatile String sOAID = "";
   private static volatile String sSecondImei = "";
   private static volatile boolean sSecondImeiFlag = false;
   private static volatile boolean sSerialFlag = false;
   private static volatile String sSerialNo = "";
   private static volatile String sSimSerialNumber = "";
   private static volatile boolean sSimSerialNumberFlag = false;
   private static volatile String sWifiMac = "";

   private static String byte2HexFormatted(byte[] var0) {
      StringBuilder var5 = new StringBuilder(var0.length * 2);

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var4 = Integer.toHexString(var0[var1]);
         int var2 = var4.length();
         String var3 = var4;
         if (var2 == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append("0");
            var6.append(var4);
            var3 = var6.toString();
         }

         var4 = var3;
         if (var2 > 2) {
            var4 = var3.substring(var2 - 2, var2);
         }

         var5.append(var4.toUpperCase(Locale.getDefault()));
         if (var1 < var0.length - 1) {
            var5.append(':');
         }
      }

      return var5.toString();
   }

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
   public static String getAndroidId(Context var0) {
      if (!TextUtils.isEmpty(sAndroidID)) {
         return sAndroidID;
      } else {
         Object var3 = null;
         String var1 = null;
         String var2 = (String)var3;
         if (FieldManager.allow("header_device_id_android_id")) {
            var2 = (String)var3;
            if (var0 != null) {
               label35: {
                  try {
                     var2 = Secure.getString(var0.getContentResolver(), "android_id");
                  } catch (Exception var5) {
                     boolean var10001 = false;
                     break label35;
                  }

                  var1 = var2;

                  try {
                     sAndroidID = var2;
                     return var2;
                  } catch (Exception var4) {
                     boolean var6 = false;
                  }
               }

               var2 = var1;
               if (AnalyticsConstants.UM_DEBUG) {
                  MLog.w("can't read android id");
                  var2 = var1;
               }
            }
         }

         return var2;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppHashKey(Context var0) {
      try {
         var8 = var0.getPackageManager().getPackageInfo(getPackageName(var0), 64).signatures;
         if (var8.length <= 0) {
            return null;
         }
      } catch (Throwable var7) {
         boolean var10001 = false;
         return null;
      }

      Signature var9 = var8[0];

      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA");
         var1.update(var9.toByteArray());
         return Base64.encodeToString(var1.digest(), 0).trim();
      } catch (Throwable var6) {
         boolean var10 = false;
         return null;
      }
   }

   public static String getAppMD5Signature(Context var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else {
         try {
            byte[] var5 = var0.getPackageManager().getPackageInfo(getPackageName(var0), 64).signatures[0].toByteArray();
            ByteArrayInputStream var2 = new ByteArrayInputStream(var5);
            X509Certificate var6 = (X509Certificate)CertificateFactory.getInstance("X509").generateCertificate(var2);
            var7 = byte2HexFormatted(MessageDigest.getInstance("MD5").digest(var6.getEncoded()));
         } finally {
            ;
         }

         return var7;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getAppName(Context var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else {
         label29:
         try {
            var5 = var0.getPackageManager().getPackageInfo(var0.getPackageName(), 0).applicationInfo.loadLabel(var0.getPackageManager()).toString();
         } catch (Throwable var4) {
            var5 = (String)var1;
            if (AnalyticsConstants.UM_DEBUG) {
               MLog.i(LOG_TAG, var4);
               var5 = (String)var1;
            }
            break label29;
         }

         return var5;
      }
   }

   public static String getAppSHA1Key(Context var0) {
      try {
         byte[] var4 = var0.getPackageManager().getPackageInfo(getPackageName(var0), 64).signatures[0].toByteArray();
         ByteArrayInputStream var1 = new ByteArrayInputStream(var4);
         X509Certificate var5 = (X509Certificate)CertificateFactory.getInstance("X509").generateCertificate(var1);
         var3 = byte2HexFormatted(MessageDigest.getInstance("SHA1").digest(var5.getEncoded()));
      } catch (Exception var2) {
         var3 = null;
      }

      return var3;
   }

   public static String getAppVersionCode(Context var0) {
      return UMUtils.getAppVersionCode(var0);
   }

   public static String getAppVersionName(Context var0) {
      return UMUtils.getAppVersionName(var0);
   }

   public static String getApplicationLable(Context var0) {
      return var0 == null ? "" : var0.getPackageManager().getApplicationLabel(var0.getApplicationInfo()).toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Properties getBuildProp() {
      Properties var2 = new Properties();
      Object var1 = null;

      FileInputStream var0;
      try {
         File var3 = new File(Environment.getRootDirectory(), "build.prop");
         var0 = new FileInputStream(var3);
      } finally {
         ;
      }

      try {
         var2.load(var0);
      } finally {
         if (var0 != null) {
            try {
               var0.close();
            } catch (Throwable var21) {
               boolean var10001 = false;
               return var2;
            }
         }

         return var2;
      }

      try {
         var0.close();
      } catch (Throwable var22) {
         boolean var24 = false;
         return var2;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getCPU() {
      Object var0 = null;
      Object var2 = null;
      String var1 = (String)var0;

      FileNotFoundException var10000;
      label308: {
         FileReader var3;
         try {
            var3 = new FileReader;
         } catch (FileNotFoundException var52) {
            var10000 = var52;
            boolean var10001 = false;
            break label308;
         }

         var1 = (String)var0;

         try {
            var3./* $VF: Unable to resugar constructor */<init>("/proc/cpuinfo");
         } catch (FileNotFoundException var51) {
            var10000 = var51;
            boolean var58 = false;
            break label308;
         }

         var0 = var2;

         label309: {
            BufferedReader var4;
            try {
               var4 = new BufferedReader;
            } catch (Throwable var50) {
               var10000 = var50;
               boolean var59 = false;
               break label309;
            }

            var0 = var2;

            try {
               var4./* $VF: Unable to resugar constructor */<init>(var3, 1024);
            } catch (Throwable var49) {
               var10000 = var49;
               boolean var60 = false;
               break label309;
            }

            var0 = var2;

            try {
               var1 = var4.readLine();
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var61 = false;
               break label309;
            }

            var0 = var1;

            try {
               var4.close();
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var62 = false;
               break label309;
            }

            var0 = var1;

            label276:
            try {
               var3.close();
               return var1 != null ? var1.substring(var1.indexOf(58) + 1).trim() : "";
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var63 = false;
               break label276;
            }
         }

         var2 = var10000;
         var1 = (String)var0;

         try {
            MLog.e(LOG_TAG, "Could not read from file /proc/cpuinfo", (Throwable)var2);
            return var0 != null ? var0.substring(var0.indexOf(58) + 1).trim() : "";
         } catch (FileNotFoundException var45) {
            var10000 = var45;
            boolean var64 = false;
         }
      }

      var0 = var10000;
      MLog.e(LOG_TAG, "Could not open file /proc/cpuinfo", (Throwable)var0);
      return var1 != null ? var1.substring(var1.indexOf(58) + 1).trim() : "";
   }

   public static String getDBencryptID(Context var0) {
      return UMUtils.genId();
   }

   public static String getDeviceId(Context var0) {
      return AnalyticsConstants.getDeviceType() == 2 ? getDeviceIdForBox(var0) : getDeviceIdForGeneral(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDeviceIdForBox(Context var0) {
      String var3 = "";
      if (var0 == null) {
         return "";
      } else {
         int var1;
         try {
            var1 = VERSION.SDK_INT;
         } catch (Throwable var11561) {
            boolean var10001 = false;
            return var3;
         }

         if (var1 < 23) {
            String var4 = var3;

            label48817: {
               try {
                  if (!FieldManager.allow("header_device_id_android_id")) {
                     break label48817;
                  }
               } catch (Throwable var11480) {
                  boolean var11593 = false;
                  return var3;
               }

               try {
                  var3 = getAndroidId(var0);
               } catch (Throwable var11478) {
                  boolean var11594 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
               } catch (Throwable var11477) {
                  boolean var11595 = false;
                  return var3;
               }

               var4 = var3;

               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label48817;
                  }
               } catch (Throwable var11479) {
                  boolean var11596 = false;
                  return var3;
               }

               try {
                  var4 = LOG_TAG;
               } catch (Throwable var11476) {
                  boolean var11597 = false;
                  return var3;
               }

               StringBuilder var5;
               try {
                  var5 = new StringBuilder;
               } catch (Throwable var11475) {
                  boolean var11598 = false;
                  return var3;
               }

               try {
                  var5./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var11474) {
                  boolean var11599 = false;
                  return var3;
               }

               try {
                  var5.append("getDeviceId, ANDROID_ID: ");
               } catch (Throwable var11473) {
                  boolean var11600 = false;
                  return var3;
               }

               try {
                  var5.append(var3);
               } catch (Throwable var11472) {
                  boolean var11601 = false;
                  return var3;
               }

               try {
                  MLog.i(var4, var5.toString());
               } catch (Throwable var11471) {
                  boolean var11602 = false;
                  return var3;
               }

               var4 = var3;
            }

            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  return var3;
               }
            } catch (Throwable var11470) {
               boolean var11603 = false;
               return var4;
            }

            try {
               var4 = getMacBySystemInterface(var0);
            } catch (Throwable var11469) {
               boolean var11604 = false;
               return var4;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.MAC;
            } catch (Throwable var11468) {
               boolean var11605 = false;
               return var4;
            }

            label48818: {
               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label48818;
                  }
               } catch (Throwable var11467) {
                  boolean var11606 = false;
                  return var4;
               }

               try {
                  var3 = LOG_TAG;
               } catch (Throwable var11466) {
                  boolean var11607 = false;
                  return var4;
               }

               StringBuilder var11589;
               try {
                  var11589 = new StringBuilder;
               } catch (Throwable var11465) {
                  boolean var11608 = false;
                  return var4;
               }

               try {
                  var11589./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var11464) {
                  boolean var11609 = false;
                  return var4;
               }

               try {
                  var11589.append("getDeviceId, MAC: ");
               } catch (Throwable var11463) {
                  boolean var11610 = false;
                  return var4;
               }

               try {
                  var11589.append(var4);
               } catch (Throwable var11462) {
                  boolean var11611 = false;
                  return var4;
               }

               try {
                  MLog.i(var3, var11589.toString());
               } catch (Throwable var11461) {
                  boolean var11612 = false;
                  return var4;
               }
            }

            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  return var3;
               }
            } catch (Throwable var11460) {
               boolean var11613 = false;
               return var4;
            }

            try {
               var4 = getSerialNo();
            } catch (Throwable var11459) {
               boolean var11614 = false;
               return var4;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.SERIALNO;
            } catch (Throwable var11458) {
               boolean var11615 = false;
               return var4;
            }

            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  return var3;
               }
            } catch (Throwable var11457) {
               boolean var11616 = false;
               return var4;
            }

            try {
               var3 = getIMEI(var0);
            } catch (Throwable var11456) {
               boolean var11617 = false;
               return var4;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.IMEI;
            } catch (Throwable var11455) {
               boolean var11618 = false;
               return var3;
            }
         } else {
            label48820: {
               try {
                  if (VERSION.SDK_INT == 23) {
                     break label48820;
                  }
               } catch (Throwable var11560) {
                  boolean var11619 = false;
                  return var3;
               }

               label48852: {
                  try {
                     if (VERSION.SDK_INT >= 29) {
                        break label48852;
                     }
                  } catch (Throwable var11559) {
                     boolean var11620 = false;
                     return var3;
                  }

                  String var11574 = var3;

                  label48822: {
                     try {
                        if (!FieldManager.allow("header_device_id_android_id")) {
                           break label48822;
                        }
                     } catch (Throwable var11558) {
                        boolean var11621 = false;
                        return var3;
                     }

                     try {
                        var3 = getAndroidId(var0);
                     } catch (Throwable var11556) {
                        boolean var11622 = false;
                        return var3;
                     }

                     try {
                        deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
                     } catch (Throwable var11555) {
                        boolean var11623 = false;
                        return var3;
                     }

                     var11574 = var3;

                     try {
                        if (!AnalyticsConstants.UM_DEBUG) {
                           break label48822;
                        }
                     } catch (Throwable var11557) {
                        boolean var11624 = false;
                        return var3;
                     }

                     try {
                        var11574 = LOG_TAG;
                     } catch (Throwable var11554) {
                        boolean var11625 = false;
                        return var3;
                     }

                     StringBuilder var11590;
                     try {
                        var11590 = new StringBuilder;
                     } catch (Throwable var11553) {
                        boolean var11626 = false;
                        return var3;
                     }

                     try {
                        var11590./* $VF: Unable to resugar constructor */<init>();
                     } catch (Throwable var11552) {
                        boolean var11627 = false;
                        return var3;
                     }

                     try {
                        var11590.append("getDeviceId: ANDROID_ID: ");
                     } catch (Throwable var11551) {
                        boolean var11628 = false;
                        return var3;
                     }

                     try {
                        var11590.append(var3);
                     } catch (Throwable var11550) {
                        boolean var11629 = false;
                        return var3;
                     }

                     try {
                        MLog.i(var11574, var11590.toString());
                     } catch (Throwable var11549) {
                        boolean var11630 = false;
                        return var3;
                     }

                     var11574 = var3;
                  }

                  var3 = var11574;

                  try {
                     if (!TextUtils.isEmpty(var11574)) {
                        return var3;
                     }
                  } catch (Throwable var11548) {
                     boolean var11631 = false;
                     return var11574;
                  }

                  try {
                     var11574 = getSerialNo();
                  } catch (Throwable var11547) {
                     boolean var11632 = false;
                     return var11574;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.SERIALNO;
                  } catch (Throwable var11546) {
                     boolean var11633 = false;
                     return var11574;
                  }

                  var3 = var11574;

                  try {
                     if (!TextUtils.isEmpty(var11574)) {
                        return var3;
                     }
                  } catch (Throwable var11545) {
                     boolean var11634 = false;
                     return var11574;
                  }

                  try {
                     var11574 = getIMEI(var0);
                  } catch (Throwable var11544) {
                     boolean var11635 = false;
                     return var11574;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.IMEI;
                  } catch (Throwable var11543) {
                     boolean var11636 = false;
                     return var11574;
                  }

                  var3 = var11574;

                  try {
                     if (!TextUtils.isEmpty(var11574)) {
                        return var3;
                     }
                  } catch (Throwable var11542) {
                     boolean var11637 = false;
                     return var11574;
                  }

                  try {
                     var11574 = getMacByJavaAPI();
                  } catch (Throwable var11541) {
                     boolean var11638 = false;
                     return var11574;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                  } catch (Throwable var11540) {
                     boolean var11639 = false;
                     return var11574;
                  }

                  var3 = var11574;

                  try {
                     if (!TextUtils.isEmpty(var11574)) {
                        return var3;
                     }
                  } catch (Throwable var11539) {
                     boolean var11640 = false;
                     return var11574;
                  }

                  try {
                     var11562 = getMacBySystemInterface(var0);
                  } catch (Throwable var11538) {
                     boolean var11641 = false;
                     return var11574;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                  } catch (Throwable var11537) {
                     boolean var11642 = false;
                     return var11562;
                  }

                  var3 = var11562;

                  try {
                     if (!AnalyticsConstants.UM_DEBUG) {
                        return var3;
                     }
                  } catch (Throwable var11536) {
                     boolean var11643 = false;
                     return var11562;
                  }

                  try {
                     var11574 = LOG_TAG;
                  } catch (Throwable var11535) {
                     boolean var11644 = false;
                     return var11562;
                  }

                  try {
                     var11567 = new StringBuilder;
                  } catch (Throwable var11534) {
                     boolean var11645 = false;
                     return var11562;
                  }

                  try {
                     var11567./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var11533) {
                     boolean var11646 = false;
                     return var11562;
                  }

                  try {
                     var11567.append("getDeviceId, MAC: ");
                  } catch (Throwable var11532) {
                     boolean var11647 = false;
                     return var11562;
                  }

                  try {
                     var11567.append(var11562);
                  } catch (Throwable var11531) {
                     boolean var11648 = false;
                     return var11562;
                  }

                  try {
                     MLog.i(var11574, var11567.toString());
                  } catch (Throwable var11530) {
                     boolean var11649 = false;
                     return var11562;
                  }

                  return var11562;
               }

               String var11580;
               try {
                  var11580 = getOaid(var0);
               } catch (Throwable var11529) {
                  boolean var11650 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.OAID;
               } catch (Throwable var11528) {
                  boolean var11651 = false;
                  return var11580;
               }

               var3 = var11580;

               try {
                  if (!TextUtils.isEmpty(var11580)) {
                     return var3;
                  }
               } catch (Throwable var11527) {
                  boolean var11652 = false;
                  return var11580;
               }

               try {
                  var11580 = getIdfa(var0);
               } catch (Throwable var11526) {
                  boolean var11653 = false;
                  return var11580;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.IDFA;
               } catch (Throwable var11525) {
                  boolean var11654 = false;
                  return var11580;
               }

               var3 = var11580;

               try {
                  if (!TextUtils.isEmpty(var11580)) {
                     return var3;
                  }
               } catch (Throwable var11524) {
                  boolean var11655 = false;
                  return var11580;
               }

               try {
                  var11580 = getAndroidId(var0);
               } catch (Throwable var11523) {
                  boolean var11656 = false;
                  return var11580;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
               } catch (Throwable var11522) {
                  boolean var11657 = false;
                  return var11580;
               }

               var3 = var11580;

               try {
                  if (!TextUtils.isEmpty(var11580)) {
                     return var3;
                  }
               } catch (Throwable var11521) {
                  boolean var11658 = false;
                  return var11580;
               }

               try {
                  var11580 = getSerialNo();
               } catch (Throwable var11520) {
                  boolean var11659 = false;
                  return var11580;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.SERIALNO;
               } catch (Throwable var11519) {
                  boolean var11660 = false;
                  return var11580;
               }

               var3 = var11580;

               try {
                  if (!TextUtils.isEmpty(var11580)) {
                     return var3;
                  }
               } catch (Throwable var11518) {
                  boolean var11661 = false;
                  return var11580;
               }

               try {
                  var11580 = getMacByJavaAPI();
               } catch (Throwable var11517) {
                  boolean var11662 = false;
                  return var11580;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
               } catch (Throwable var11516) {
                  boolean var11663 = false;
                  return var11580;
               }

               var3 = var11580;

               try {
                  if (!TextUtils.isEmpty(var11580)) {
                     return var3;
                  }
               } catch (Throwable var11515) {
                  boolean var11664 = false;
                  return var11580;
               }

               try {
                  var3 = getMacBySystemInterface(var0);
               } catch (Throwable var11514) {
                  boolean var11665 = false;
                  return var11580;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
                  return var3;
               } catch (Throwable var11513) {
                  boolean var11666 = false;
                  return var3;
               }
            }

            String var11585 = var3;

            label48823: {
               try {
                  if (!FieldManager.allow("header_device_id_android_id")) {
                     break label48823;
                  }
               } catch (Throwable var11512) {
                  boolean var11667 = false;
                  return var3;
               }

               try {
                  var3 = getAndroidId(var0);
               } catch (Throwable var11510) {
                  boolean var11668 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
               } catch (Throwable var11509) {
                  boolean var11669 = false;
                  return var3;
               }

               var11585 = var3;

               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label48823;
                  }
               } catch (Throwable var11511) {
                  boolean var11670 = false;
                  return var3;
               }

               try {
                  var11585 = LOG_TAG;
               } catch (Throwable var11508) {
                  boolean var11671 = false;
                  return var3;
               }

               StringBuilder var11591;
               try {
                  var11591 = new StringBuilder;
               } catch (Throwable var11507) {
                  boolean var11672 = false;
                  return var3;
               }

               try {
                  var11591./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var11506) {
                  boolean var11673 = false;
                  return var3;
               }

               try {
                  var11591.append("getDeviceId, ANDROID_ID: ");
               } catch (Throwable var11505) {
                  boolean var11674 = false;
                  return var3;
               }

               try {
                  var11591.append(var3);
               } catch (Throwable var11504) {
                  boolean var11675 = false;
                  return var3;
               }

               try {
                  MLog.i(var11585, var11591.toString());
               } catch (Throwable var11503) {
                  boolean var11676 = false;
                  return var3;
               }

               var11585 = var3;
            }

            var3 = var11585;

            try {
               if (!TextUtils.isEmpty(var11585)) {
                  return var3;
               }
            } catch (Throwable var11502) {
               boolean var11677 = false;
               return var11585;
            }

            try {
               var3 = getMacByJavaAPI();
            } catch (Throwable var11501) {
               boolean var11678 = false;
               return var11585;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.MAC;
            } catch (Throwable var11500) {
               boolean var11679 = false;
               return var3;
            }

            var11585 = var3;

            label48824: {
               try {
                  if (!TextUtils.isEmpty(var3)) {
                     break label48824;
                  }
               } catch (Throwable var11499) {
                  boolean var11680 = false;
                  return var3;
               }

               label48825: {
                  try {
                     if (!AnalyticsConstants.CHECK_DEVICE) {
                        break label48825;
                     }
                  } catch (Throwable var11498) {
                     boolean var11681 = false;
                     return var3;
                  }

                  try {
                     var11585 = getMacShell();
                  } catch (Throwable var11497) {
                     boolean var11682 = false;
                     return var3;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                     break label48824;
                  } catch (Throwable var11496) {
                     boolean var11683 = false;
                     return var11585;
                  }
               }

               try {
                  var11585 = getMacBySystemInterface(var0);
               } catch (Throwable var11495) {
                  boolean var11684 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
               } catch (Throwable var11494) {
                  boolean var11685 = false;
                  return var11585;
               }
            }

            label48826: {
               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label48826;
                  }
               } catch (Throwable var11493) {
                  boolean var11686 = false;
                  return var11585;
               }

               try {
                  var3 = LOG_TAG;
               } catch (Throwable var11492) {
                  boolean var11687 = false;
                  return var11585;
               }

               StringBuilder var11592;
               try {
                  var11592 = new StringBuilder;
               } catch (Throwable var11491) {
                  boolean var11688 = false;
                  return var11585;
               }

               try {
                  var11592./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var11490) {
                  boolean var11689 = false;
                  return var11585;
               }

               try {
                  var11592.append("getDeviceId, MAC: ");
               } catch (Throwable var11489) {
                  boolean var11690 = false;
                  return var11585;
               }

               try {
                  var11592.append(var11585);
               } catch (Throwable var11488) {
                  boolean var11691 = false;
                  return var11585;
               }

               try {
                  MLog.i(var3, var11592.toString());
               } catch (Throwable var11487) {
                  boolean var11692 = false;
                  return var11585;
               }
            }

            var3 = var11585;

            try {
               if (!TextUtils.isEmpty(var11585)) {
                  return var3;
               }
            } catch (Throwable var11486) {
               boolean var11693 = false;
               return var11585;
            }

            try {
               var11585 = getSerialNo();
            } catch (Throwable var11485) {
               boolean var11694 = false;
               return var11585;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.SERIALNO;
            } catch (Throwable var11484) {
               boolean var11695 = false;
               return var11585;
            }

            var3 = var11585;

            try {
               if (!TextUtils.isEmpty(var11585)) {
                  return var3;
               }
            } catch (Throwable var11483) {
               boolean var11696 = false;
               return var11585;
            }

            try {
               var3 = getIMEI(var0);
            } catch (Throwable var11482) {
               boolean var11697 = false;
               return var11585;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.IMEI;
            } catch (Throwable var11481) {
               boolean var11698 = false;
               return var3;
            }
         }

         return var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDeviceIdForGeneral(Context var0) {
      String var3 = "";
      if (var0 == null) {
         return "";
      } else {
         int var1;
         try {
            var1 = VERSION.SDK_INT;
         } catch (Throwable var10511) {
            boolean var10001 = false;
            return var3;
         }

         if (var1 < 23) {
            String var4;
            try {
               var4 = getIMEI(var0);
            } catch (Throwable var10430) {
               boolean var10542 = false;
               return var3;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.IMEI;
            } catch (Throwable var10429) {
               boolean var10543 = false;
               return var4;
            }

            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  return var3;
               }
            } catch (Throwable var10428) {
               boolean var10544 = false;
               return var4;
            }

            label44909: {
               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label44909;
                  }
               } catch (Throwable var10427) {
                  boolean var10545 = false;
                  return var4;
               }

               try {
                  MLog.w(LOG_TAG, "No IMEI.");
               } catch (Throwable var10426) {
                  boolean var10546 = false;
                  return var4;
               }
            }

            String var5;
            try {
               var5 = getMacBySystemInterface(var0);
            } catch (Throwable var10425) {
               boolean var10547 = false;
               return var4;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.MAC;
            } catch (Throwable var10424) {
               boolean var10548 = false;
               return var5;
            }

            var3 = var5;

            try {
               if (!TextUtils.isEmpty(var5)) {
                  return var3;
               }
            } catch (Throwable var10423) {
               boolean var10549 = false;
               return var5;
            }

            var4 = var5;

            label44910: {
               try {
                  if (!FieldManager.allow("header_device_id_android_id")) {
                     break label44910;
                  }
               } catch (Throwable var10422) {
                  boolean var10550 = false;
                  return var5;
               }

               try {
                  var10512 = getAndroidId(var0);
               } catch (Throwable var10420) {
                  boolean var10551 = false;
                  return var5;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
               } catch (Throwable var10419) {
                  boolean var10552 = false;
                  return var10512;
               }

               var4 = var10512;

               try {
                  if (!AnalyticsConstants.UM_DEBUG) {
                     break label44910;
                  }
               } catch (Throwable var10421) {
                  boolean var10553 = false;
                  return var10512;
               }

               try {
                  var4 = LOG_TAG;
               } catch (Throwable var10418) {
                  boolean var10554 = false;
                  return var10512;
               }

               try {
                  var10517 = new StringBuilder;
               } catch (Throwable var10417) {
                  boolean var10555 = false;
                  return var10512;
               }

               try {
                  var10517./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var10416) {
                  boolean var10556 = false;
                  return var10512;
               }

               try {
                  var10517.append("getDeviceId, ANDROID_ID: ");
               } catch (Throwable var10415) {
                  boolean var10557 = false;
                  return var10512;
               }

               try {
                  var10517.append(var10512);
               } catch (Throwable var10414) {
                  boolean var10558 = false;
                  return var10512;
               }

               try {
                  MLog.i(var4, var10517.toString());
               } catch (Throwable var10413) {
                  boolean var10559 = false;
                  return var10512;
               }

               var4 = var10512;
            }

            var3 = var4;

            try {
               if (!TextUtils.isEmpty(var4)) {
                  return var3;
               }
            } catch (Throwable var10412) {
               boolean var10560 = false;
               return var4;
            }

            try {
               var3 = getSerialNo();
            } catch (Throwable var10411) {
               boolean var10561 = false;
               return var4;
            }

            try {
               deviceTypeEnum = DeviceTypeEnum.SERIALNO;
            } catch (Throwable var10410) {
               boolean var10562 = false;
               return var3;
            }
         } else {
            try {
               var1 = VERSION.SDK_INT;
            } catch (Throwable var10510) {
               boolean var10563 = false;
               return var3;
            }

            if (var1 == 23) {
               String var10525;
               try {
                  var10525 = getIMEI(var0);
               } catch (Throwable var10462) {
                  boolean var10564 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.IMEI;
               } catch (Throwable var10461) {
                  boolean var10565 = false;
                  return var10525;
               }

               var3 = var10525;

               try {
                  if (!TextUtils.isEmpty(var10525)) {
                     return var3;
                  }
               } catch (Throwable var10460) {
                  boolean var10566 = false;
                  return var10525;
               }

               try {
                  var3 = getMacByJavaAPI();
               } catch (Throwable var10459) {
                  boolean var10567 = false;
                  return var10525;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
               } catch (Throwable var10458) {
                  boolean var10568 = false;
                  return var3;
               }

               var10525 = var3;

               label44913: {
                  try {
                     if (!TextUtils.isEmpty(var3)) {
                        break label44913;
                     }
                  } catch (Throwable var10457) {
                     boolean var10569 = false;
                     return var3;
                  }

                  label44914: {
                     try {
                        if (!AnalyticsConstants.CHECK_DEVICE) {
                           break label44914;
                        }
                     } catch (Throwable var10456) {
                        boolean var10570 = false;
                        return var3;
                     }

                     try {
                        var10525 = getMacShell();
                     } catch (Throwable var10455) {
                        boolean var10571 = false;
                        return var3;
                     }

                     try {
                        deviceTypeEnum = DeviceTypeEnum.MAC;
                        break label44913;
                     } catch (Throwable var10454) {
                        boolean var10572 = false;
                        return var10525;
                     }
                  }

                  try {
                     var10525 = getMacBySystemInterface(var0);
                  } catch (Throwable var10453) {
                     boolean var10573 = false;
                     return var3;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                  } catch (Throwable var10452) {
                     boolean var10574 = false;
                     return var10525;
                  }
               }

               label44915: {
                  try {
                     if (!AnalyticsConstants.UM_DEBUG) {
                        break label44915;
                     }
                  } catch (Throwable var10451) {
                     boolean var10575 = false;
                     return var10525;
                  }

                  String var10538;
                  try {
                     var10538 = LOG_TAG;
                  } catch (Throwable var10450) {
                     boolean var10576 = false;
                     return var10525;
                  }

                  try {
                     var10519 = new StringBuilder;
                  } catch (Throwable var10449) {
                     boolean var10577 = false;
                     return var10525;
                  }

                  try {
                     var10519./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var10448) {
                     boolean var10578 = false;
                     return var10525;
                  }

                  try {
                     var10519.append("getDeviceId, MAC: ");
                  } catch (Throwable var10447) {
                     boolean var10579 = false;
                     return var10525;
                  }

                  try {
                     var10519.append(var10525);
                  } catch (Throwable var10446) {
                     boolean var10580 = false;
                     return var10525;
                  }

                  try {
                     MLog.i(var10538, var10519.toString());
                  } catch (Throwable var10445) {
                     boolean var10581 = false;
                     return var10525;
                  }
               }

               var3 = var10525;

               try {
                  if (!TextUtils.isEmpty(var10525)) {
                     return var3;
                  }
               } catch (Throwable var10444) {
                  boolean var10582 = false;
                  return var10525;
               }

               String var10539 = var10525;

               label44916: {
                  try {
                     if (!FieldManager.allow("header_device_id_android_id")) {
                        break label44916;
                     }
                  } catch (Throwable var10443) {
                     boolean var10583 = false;
                     return var10525;
                  }

                  try {
                     var10513 = getAndroidId(var0);
                  } catch (Throwable var10441) {
                     boolean var10584 = false;
                     return var10525;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
                  } catch (Throwable var10440) {
                     boolean var10585 = false;
                     return var10513;
                  }

                  var10539 = var10513;

                  try {
                     if (!AnalyticsConstants.UM_DEBUG) {
                        break label44916;
                     }
                  } catch (Throwable var10442) {
                     boolean var10586 = false;
                     return var10513;
                  }

                  try {
                     var10525 = LOG_TAG;
                  } catch (Throwable var10439) {
                     boolean var10587 = false;
                     return var10513;
                  }

                  try {
                     var10520 = new StringBuilder;
                  } catch (Throwable var10438) {
                     boolean var10588 = false;
                     return var10513;
                  }

                  try {
                     var10520./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var10437) {
                     boolean var10589 = false;
                     return var10513;
                  }

                  try {
                     var10520.append("getDeviceId, ANDROID_ID: ");
                  } catch (Throwable var10436) {
                     boolean var10590 = false;
                     return var10513;
                  }

                  try {
                     var10520.append(var10513);
                  } catch (Throwable var10435) {
                     boolean var10591 = false;
                     return var10513;
                  }

                  try {
                     MLog.i(var10525, var10520.toString());
                  } catch (Throwable var10434) {
                     boolean var10592 = false;
                     return var10513;
                  }

                  var10539 = var10513;
               }

               var3 = var10539;

               try {
                  if (!TextUtils.isEmpty(var10539)) {
                     return var3;
                  }
               } catch (Throwable var10433) {
                  boolean var10593 = false;
                  return var10539;
               }

               try {
                  var3 = getSerialNo();
               } catch (Throwable var10432) {
                  boolean var10594 = false;
                  return var10539;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.SERIALNO;
               } catch (Throwable var10431) {
                  boolean var10595 = false;
                  return var3;
               }
            } else {
               label44942: {
                  try {
                     if (VERSION.SDK_INT >= 29) {
                        break label44942;
                     }
                  } catch (Throwable var10509) {
                     boolean var10596 = false;
                     return var3;
                  }

                  String var10528;
                  try {
                     var10528 = getIMEI(var0);
                  } catch (Throwable var10508) {
                     boolean var10597 = false;
                     return var3;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.IMEI;
                  } catch (Throwable var10507) {
                     boolean var10598 = false;
                     return var10528;
                  }

                  var3 = var10528;

                  try {
                     if (!TextUtils.isEmpty(var10528)) {
                        return var3;
                     }
                  } catch (Throwable var10506) {
                     boolean var10599 = false;
                     return var10528;
                  }

                  String var10540;
                  try {
                     var10540 = getSerialNo();
                  } catch (Throwable var10505) {
                     boolean var10600 = false;
                     return var10528;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.SERIALNO;
                  } catch (Throwable var10504) {
                     boolean var10601 = false;
                     return var10540;
                  }

                  var3 = var10540;

                  try {
                     if (!TextUtils.isEmpty(var10540)) {
                        return var3;
                     }
                  } catch (Throwable var10503) {
                     boolean var10602 = false;
                     return var10540;
                  }

                  var10528 = var10540;

                  label44919: {
                     try {
                        if (!FieldManager.allow("header_device_id_android_id")) {
                           break label44919;
                        }
                     } catch (Throwable var10502) {
                        boolean var10603 = false;
                        return var10540;
                     }

                     try {
                        var3 = getAndroidId(var0);
                     } catch (Throwable var10500) {
                        boolean var10604 = false;
                        return var10540;
                     }

                     try {
                        deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
                     } catch (Throwable var10499) {
                        boolean var10605 = false;
                        return var3;
                     }

                     var10528 = var3;

                     try {
                        if (!AnalyticsConstants.UM_DEBUG) {
                           break label44919;
                        }
                     } catch (Throwable var10501) {
                        boolean var10606 = false;
                        return var3;
                     }

                     try {
                        var10540 = LOG_TAG;
                     } catch (Throwable var10498) {
                        boolean var10607 = false;
                        return var3;
                     }

                     try {
                        var10530 = new StringBuilder;
                     } catch (Throwable var10497) {
                        boolean var10608 = false;
                        return var3;
                     }

                     try {
                        var10530./* $VF: Unable to resugar constructor */<init>();
                     } catch (Throwable var10496) {
                        boolean var10609 = false;
                        return var3;
                     }

                     try {
                        var10530.append("getDeviceId, ANDROID_ID: ");
                     } catch (Throwable var10495) {
                        boolean var10610 = false;
                        return var3;
                     }

                     try {
                        var10530.append(var3);
                     } catch (Throwable var10494) {
                        boolean var10611 = false;
                        return var3;
                     }

                     try {
                        MLog.i(var10540, var10530.toString());
                     } catch (Throwable var10493) {
                        boolean var10612 = false;
                        return var3;
                     }

                     var10528 = var3;
                  }

                  var3 = var10528;

                  try {
                     if (!TextUtils.isEmpty(var10528)) {
                        return var3;
                     }
                  } catch (Throwable var10492) {
                     boolean var10613 = false;
                     return var10528;
                  }

                  try {
                     var10528 = getMacByJavaAPI();
                  } catch (Throwable var10491) {
                     boolean var10614 = false;
                     return var10528;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                  } catch (Throwable var10490) {
                     boolean var10615 = false;
                     return var10528;
                  }

                  var3 = var10528;

                  try {
                     if (!TextUtils.isEmpty(var10528)) {
                        return var3;
                     }
                  } catch (Throwable var10489) {
                     boolean var10616 = false;
                     return var10528;
                  }

                  try {
                     var10514 = getMacBySystemInterface(var0);
                  } catch (Throwable var10488) {
                     boolean var10617 = false;
                     return var10528;
                  }

                  try {
                     deviceTypeEnum = DeviceTypeEnum.MAC;
                  } catch (Throwable var10487) {
                     boolean var10618 = false;
                     return var10514;
                  }

                  var3 = var10514;

                  try {
                     if (!AnalyticsConstants.UM_DEBUG) {
                        return var3;
                     }
                  } catch (Throwable var10486) {
                     boolean var10619 = false;
                     return var10514;
                  }

                  try {
                     var10528 = LOG_TAG;
                  } catch (Throwable var10485) {
                     boolean var10620 = false;
                     return var10514;
                  }

                  try {
                     var10522 = new StringBuilder;
                  } catch (Throwable var10484) {
                     boolean var10621 = false;
                     return var10514;
                  }

                  try {
                     var10522./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var10483) {
                     boolean var10622 = false;
                     return var10514;
                  }

                  try {
                     var10522.append("getDeviceId, MAC: ");
                  } catch (Throwable var10482) {
                     boolean var10623 = false;
                     return var10514;
                  }

                  try {
                     var10522.append(var10514);
                  } catch (Throwable var10481) {
                     boolean var10624 = false;
                     return var10514;
                  }

                  try {
                     MLog.i(var10528, var10522.toString());
                  } catch (Throwable var10480) {
                     boolean var10625 = false;
                     return var10514;
                  }

                  return var10514;
               }

               String var10533;
               try {
                  var10533 = getOaid(var0);
               } catch (Throwable var10479) {
                  boolean var10626 = false;
                  return var3;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.OAID;
               } catch (Throwable var10478) {
                  boolean var10627 = false;
                  return var10533;
               }

               var3 = var10533;

               try {
                  if (!TextUtils.isEmpty(var10533)) {
                     return var3;
                  }
               } catch (Throwable var10477) {
                  boolean var10628 = false;
                  return var10533;
               }

               try {
                  var10533 = getIdfa(var0);
               } catch (Throwable var10476) {
                  boolean var10629 = false;
                  return var10533;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.IDFA;
               } catch (Throwable var10475) {
                  boolean var10630 = false;
                  return var10533;
               }

               var3 = var10533;

               try {
                  if (!TextUtils.isEmpty(var10533)) {
                     return var3;
                  }
               } catch (Throwable var10474) {
                  boolean var10631 = false;
                  return var10533;
               }

               try {
                  var10533 = getAndroidId(var0);
               } catch (Throwable var10473) {
                  boolean var10632 = false;
                  return var10533;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.ANDROIDID;
               } catch (Throwable var10472) {
                  boolean var10633 = false;
                  return var10533;
               }

               var3 = var10533;

               try {
                  if (!TextUtils.isEmpty(var10533)) {
                     return var3;
                  }
               } catch (Throwable var10471) {
                  boolean var10634 = false;
                  return var10533;
               }

               try {
                  var10533 = getSerialNo();
               } catch (Throwable var10470) {
                  boolean var10635 = false;
                  return var10533;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.SERIALNO;
               } catch (Throwable var10469) {
                  boolean var10636 = false;
                  return var10533;
               }

               var3 = var10533;

               try {
                  if (!TextUtils.isEmpty(var10533)) {
                     return var3;
                  }
               } catch (Throwable var10468) {
                  boolean var10637 = false;
                  return var10533;
               }

               try {
                  var10533 = getMacByJavaAPI();
               } catch (Throwable var10467) {
                  boolean var10638 = false;
                  return var10533;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
               } catch (Throwable var10466) {
                  boolean var10639 = false;
                  return var10533;
               }

               var3 = var10533;

               try {
                  if (!TextUtils.isEmpty(var10533)) {
                     return var3;
                  }
               } catch (Throwable var10465) {
                  boolean var10640 = false;
                  return var10533;
               }

               try {
                  var3 = getMacBySystemInterface(var0);
               } catch (Throwable var10464) {
                  boolean var10641 = false;
                  return var10533;
               }

               try {
                  deviceTypeEnum = DeviceTypeEnum.MAC;
               } catch (Throwable var10463) {
                  boolean var10642 = false;
                  return var3;
               }
            }

            return var3;
         }

         return var3;
      }
   }

   public static String getDeviceIdType() {
      return deviceTypeEnum.getDeviceIdType();
   }

   public static String getDeviceIdUmengMD5(Context var0) {
      return HelperUtils.getUmengMD5(getDeviceId(var0));
   }

   public static String getDeviceType(Context var0) {
      String var2 = "Phone";
      if (var0 == null) {
         return "Phone";
      } else {
         boolean var1;
         label39: {
            label38: {
               try {
                  if ((var0.getResources().getConfiguration().screenLayout & 15) >= 3) {
                     break label38;
                  }
               } finally {
                  ;
               }

               var1 = false;
               break label39;
            }

            var1 = true;
         }

         String var5 = var2;
         if (var1) {
            var5 = "Tablet";
         }

         return var5;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getDisplayResolution(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         DisplayMetrics var3;
         try {
            var3 = new DisplayMetrics();
            var10 = (WindowManager)var0.getSystemService("window");
         } catch (Throwable var9) {
            boolean var10001 = false;
            return "";
         }

         if (var10 != null) {
            try {
               var10.getDefaultDisplay().getMetrics(var3);
               int var1 = var3.widthPixels;
               int var2 = var3.heightPixels;
               StringBuilder var11 = new StringBuilder();
               var11.append(String.valueOf(var2));
               var11.append("*");
               var11.append(String.valueOf(var1));
               return var11.toString();
            } catch (Throwable var8) {
               boolean var12 = false;
               return "";
            }
         } else {
            return "";
         }
      }
   }

   private static String getEmuiVersion(Properties var0) {
      Object var1 = null;

      try {
         var3 = var0.getProperty("ro.build.hw_emui_api_level", null);
      } catch (Exception var2) {
         var3 = (String)var1;
      }

      return var3;
   }

   private static String getFlymeVersion(Properties var0) {
      try {
         String var3 = var0.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
         if (var3.contains("flyme os")) {
            return var3.split(" ")[2];
         }
      } finally {
         return null;
      }

      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] getGPU(GL10 var0) {
      String var1;
      try {
         var1 = var0.glGetString(7936);
         var4 = var0.glGetString(7937);
      } catch (Throwable var3) {
         if (AnalyticsConstants.UM_DEBUG) {
            MLog.e(LOG_TAG, "Could not read gpu infor:", var3);
         }

         return new String[0];
      }

      return new String[]{var1, var4};
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Activity getGlobleActivity(Context var0) {
      Activity var2 = null;
      Activity var216 = null;

      Class var4;
      try {
         var4 = Class.forName("android.app.ActivityThread");
      } catch (Throwable var215) {
         boolean var10001 = false;
         return var2;
      }

      Object var3;
      try {
         var3 = (Iterator)var4.getMethod("currentActivityThread").invoke(null);
      } catch (Throwable var214) {
         boolean var223 = false;
         return var2;
      }

      try {
         var220 = var4.getDeclaredField("mActivities");
      } catch (Throwable var213) {
         boolean var224 = false;
         return var2;
      }

      try {
         var220.setAccessible(true);
      } catch (Throwable var212) {
         boolean var225 = false;
         return var2;
      }

      try {
         var3 = ((Map)var220.get(var3)).values().iterator();
      } catch (Throwable var211) {
         boolean var226 = false;
         return var2;
      }

      Activity var1;
      while (true) {
         var2 = var216;
         var1 = var216;

         try {
            if (!var3.hasNext()) {
               return var2;
            }
         } catch (Throwable var210) {
            boolean var227 = false;
            break;
         }

         var1 = var216;

         try {
            var218 = var3.next();
         } catch (Throwable var209) {
            boolean var228 = false;
            break;
         }

         var1 = var216;

         Class var5;
         try {
            var5 = var218.getClass();
         } catch (Throwable var208) {
            boolean var229 = false;
            break;
         }

         var1 = var216;

         try {
            var221 = var5.getDeclaredField("paused");
         } catch (Throwable var207) {
            boolean var230 = false;
            break;
         }

         var1 = var216;

         try {
            var221.setAccessible(true);
         } catch (Throwable var206) {
            boolean var231 = false;
            break;
         }

         var1 = var216;

         try {
            if (var221.getBoolean(var218)) {
               continue;
            }
         } catch (Throwable var205) {
            boolean var232 = false;
            break;
         }

         var1 = var216;

         try {
            var222 = var5.getDeclaredField("activity");
         } catch (Throwable var204) {
            boolean var233 = false;
            break;
         }

         var1 = var216;

         try {
            var222.setAccessible(true);
         } catch (Throwable var203) {
            boolean var234 = false;
            break;
         }

         var1 = var216;

         try {
            var216 = (Activity)var222.get(var218);
         } catch (Throwable var202) {
            boolean var235 = false;
            break;
         }
      }

      return var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getIMEI(Context var0) {
      if (!TextUtils.isEmpty(sImei)) {
         return sImei;
      } else {
         int var1 = VERSION.SDK_INT;
         String var4 = "";
         if (var1 >= 29 && sImeiOrMeidFlag) {
            return "";
         } else {
            Object var2 = var4;
            if (FieldManager.allow("header_device_id_imei")) {
               if (var0 == null) {
                  return "";
               }

               TelephonyManager var5 = (TelephonyManager)var0.getSystemService("phone");
               var2 = var4;
               label207:
               if (var5 != null) {
                  String var3 = var4;

                  label216: {
                     label217: {
                        try {
                           if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                              break label217;
                           }

                           var19 = var5.getDeviceId();
                        } finally {
                           ;
                        }

                        try {
                           if (AnalyticsConstants.UM_DEBUG) {
                              var3 = LOG_TAG;
                              var2 = new StringBuilder();
                              var2.append("getDeviceId, IMEI: ");
                              var2.append(var19);
                              MLog.i(var3, var2.toString());
                           }
                        } finally {
                           boolean var9 = false /* VF: Semaphore variable */;

                           try {
                              var9 = true;
                              if (AnalyticsConstants.UM_DEBUG) {
                                 MLog.w(LOG_TAG, "No IMEI.", (Throwable)var2);
                                 var9 = false;
                              } else {
                                 var9 = false;
                              }
                           } finally {
                              if (var9) {
                                 if (VERSION.SDK_INT >= 29) {
                                    sImeiOrMeidFlag = true;
                                 }
                              }
                           }

                           var2 = var19;
                           if (VERSION.SDK_INT < 29) {
                              break label207;
                           }
                           break label216;
                        }

                        var3 = var19;
                     }

                     var2 = var3;
                     if (VERSION.SDK_INT < 29) {
                        break label207;
                     }

                     var19 = var3;
                  }

                  sImeiOrMeidFlag = true;
                  var2 = var19;
               }
            }

            sImei = (String)var2;
            return sImei;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String getIPAddress(Context var0) {
      String var23 = null;
      String var4 = null;

      String var3;
      String var5;
      label145: {
         label149: {
            Iterator var6;
            try {
               var6 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            } catch (SocketException var22) {
               break label149;
            }

            String var24 = null;

            label140:
            while (true) {
               String var2 = var24;
               var3 = var24;
               var5 = var4;

               label151: {
                  try {
                     if (!var6.hasNext()) {
                        break label145;
                     }
                  } catch (SocketException var21) {
                     boolean var10001 = false;
                     break label151;
                  }

                  var2 = var24;

                  NetworkInterface var7;
                  try {
                     var7 = (NetworkInterface)var6.next();
                  } catch (SocketException var20) {
                     boolean var30 = false;
                     break label151;
                  }

                  var2 = var24;

                  Iterator var8;
                  try {
                     var8 = Collections.list(var7.getInetAddresses()).iterator();
                  } catch (SocketException var19) {
                     boolean var31 = false;
                     break label151;
                  }

                  var5 = var4;
                  var3 = var24;

                  while (true) {
                     var24 = var3;
                     var4 = var5;
                     var2 = var3;

                     try {
                        if (!var8.hasNext()) {
                           continue label140;
                        }
                     } catch (SocketException var16) {
                        boolean var32 = false;
                        break;
                     }

                     var2 = var3;

                     try {
                        var28 = (InetAddress)var8.next();
                     } catch (SocketException var15) {
                        boolean var33 = false;
                        break;
                     }

                     var2 = var3;

                     boolean var1;
                     try {
                        var1 = var28.isLoopbackAddress();
                     } catch (SocketException var14) {
                        boolean var34 = false;
                        break;
                     }

                     var25 = var5;
                     label122:
                     if (!var1) {
                        var25 = var5;
                        var2 = var3;

                        try {
                           if (!(var28 instanceof Inet4Address)) {
                              break label122;
                           }
                        } catch (SocketException var18) {
                           boolean var35 = false;
                           break;
                        }

                        var25 = var5;
                        var2 = var3;

                        try {
                           if (var7.getDisplayName().contains("dummy")) {
                              break label122;
                           }
                        } catch (SocketException var17) {
                           boolean var36 = false;
                           break;
                        }

                        var25 = var5;
                        if (var5 == null) {
                           var2 = var3;

                           try {
                              var25 = var28.getHostAddress();
                           } catch (SocketException var13) {
                              boolean var37 = false;
                              break;
                           }
                        }
                     }

                     var5 = var25;
                     var2 = var3;

                     try {
                        if (var28.isLoopbackAddress()) {
                           continue;
                        }
                     } catch (SocketException var12) {
                        boolean var38 = false;
                        break;
                     }

                     var5 = var25;
                     var2 = var3;

                     try {
                        if (!(var28 instanceof Inet6Address)) {
                           continue;
                        }
                     } catch (SocketException var11) {
                        boolean var39 = false;
                        break;
                     }

                     var5 = var25;
                     var2 = var3;

                     try {
                        if (var7.getDisplayName().contains("dummy")) {
                           continue;
                        }
                     } catch (SocketException var10) {
                        boolean var40 = false;
                        break;
                     }

                     var5 = var25;
                     if (var3 == null) {
                        var2 = var3;

                        try {
                           var3 = var28.getHostAddress();
                        } catch (SocketException var9) {
                           boolean var41 = false;
                           break;
                        }

                        var5 = var25;
                     }
                  }
               }

               var23 = var2;
               break;
            }
         }

         var5 = "SocketException";
         var3 = var23;
      }

      if (var5 != null) {
         return var5;
      } else {
         String var26 = var3;
         if (var3 == null) {
            var26 = "null";
         }

         return var26;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getIdfa(Context var0) {
      if (!TextUtils.isEmpty(sIDFA)) {
         return sIDFA;
      } else {
         String var3 = "";
         String var2 = var3;

         try {
            if (!FieldManager.allow("header_tracking_idfa")) {
               return var2;
            }
         } catch (Throwable var15) {
            boolean var10001 = false;
            return var3;
         }

         try {
            var2 = a.a(var0);
         } catch (Throwable var14) {
            boolean var16 = false;
            return var3;
         }

         try {
            sIDFA = var2;
            return var2;
         } catch (Throwable var13) {
            boolean var17 = false;
            return var2;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getImei(Context var0) {
      if (!TextUtils.isEmpty(sImei)) {
         return sImei;
      } else {
         Object var3 = null;
         Object var4 = null;
         Object var5 = null;

         label361: {
            label367: {
               String var2;
               label368: {
                  Throwable var10000;
                  label369: {
                     label357: {
                        boolean var1;
                        try {
                           if (VERSION.SDK_INT < 29) {
                              break label357;
                           }

                           var1 = sImeiOrMeidFlag;
                        } catch (Throwable var37) {
                           var10000 = var37;
                           boolean var10001 = false;
                           break label369;
                        }

                        if (var1) {
                           if (VERSION.SDK_INT >= 29) {
                              sImeiOrMeidFlag = true;
                           }

                           return null;
                        }
                     }

                     var2 = (String)var5;

                     try {
                        if (!FieldManager.allow("header_device_id_imei")) {
                           break label368;
                        }
                     } catch (Throwable var36) {
                        var10000 = var36;
                        boolean var43 = false;
                        break label369;
                     }

                     var2 = (String)var5;
                     if (var0 == null) {
                        break label368;
                     }

                     TelephonyManager var6;
                     try {
                        var6 = (TelephonyManager)var0.getSystemService("phone");
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var44 = false;
                        break label369;
                     }

                     var2 = (String)var5;
                     if (var6 == null) {
                        break label368;
                     }

                     var2 = (String)var5;

                     label342:
                     try {
                        if (checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                           var2 = var6.getDeviceId();
                        }
                        break label368;
                     } catch (Throwable var34) {
                        var10000 = var34;
                        boolean var45 = false;
                        break label342;
                     }
                  }

                  Throwable var38 = var10000;
                  boolean var12 = false /* VF: Semaphore variable */;

                  try {
                     var12 = true;
                     if (AnalyticsConstants.UM_DEBUG) {
                        MLog.w("No IMEI.", var38);
                        var12 = false;
                     } else {
                        var12 = false;
                     }
                  } finally {
                     if (var12) {
                        if (VERSION.SDK_INT >= 29) {
                           sImeiOrMeidFlag = true;
                        }
                     }
                  }

                  var39 = (String)var4;
                  if (VERSION.SDK_INT < 29) {
                     break label361;
                  }

                  var39 = (String)var3;
                  break label367;
               }

               var39 = var2;
               if (VERSION.SDK_INT < 29) {
                  break label361;
               }

               var39 = var2;
            }

            sImeiOrMeidFlag = true;
         }

         sImei = var39;
         return var39;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getImeiNew(Context var0) {
      if (!TextUtils.isEmpty(sImei)) {
         return sImei;
      } else {
         Object var6 = null;
         Object var7 = null;
         Object var5 = null;
         String var4 = (String)var7;

         label1006: {
            label1012: {
               String var3;
               label1013: {
                  Throwable var10000;
                  label1014: {
                     label1015: {
                        try {
                           if (VERSION.SDK_INT < 29) {
                              break label1015;
                           }
                        } catch (Throwable var141) {
                           var10000 = var141;
                           boolean var10001 = false;
                           break label1014;
                        }

                        var4 = (String)var7;

                        boolean var2;
                        try {
                           var2 = sImeiOrMeidFlag;
                        } catch (Throwable var140) {
                           var10000 = var140;
                           boolean var149 = false;
                           break label1014;
                        }

                        if (var2) {
                           if (VERSION.SDK_INT >= 29) {
                              sImeiOrMeidFlag = true;
                           }

                           return null;
                        }
                     }

                     var3 = (String)var6;
                     var4 = (String)var7;

                     try {
                        if (!FieldManager.allow("header_device_id_imei")) {
                           break label1013;
                        }
                     } catch (Throwable var139) {
                        var10000 = var139;
                        boolean var150 = false;
                        break label1014;
                     }

                     var3 = (String)var6;
                     if (var0 == null) {
                        break label1013;
                     }

                     var4 = (String)var7;

                     TelephonyManager var8;
                     try {
                        var8 = (TelephonyManager)var0.getSystemService("phone");
                     } catch (Throwable var138) {
                        var10000 = var138;
                        boolean var151 = false;
                        break label1014;
                     }

                     var3 = (String)var6;
                     if (var8 == null) {
                        break label1013;
                     }

                     var3 = (String)var6;
                     var4 = (String)var7;

                     try {
                        if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                           break label1013;
                        }
                     } catch (Throwable var137) {
                        var10000 = var137;
                        boolean var152 = false;
                        break label1014;
                     }

                     var4 = (String)var7;

                     int var1;
                     try {
                        var1 = VERSION.SDK_INT;
                     } catch (Throwable var136) {
                        var10000 = var136;
                        boolean var153 = false;
                        break label1014;
                     }

                     if (var1 >= 26) {
                        label1016: {
                           try {
                              Method var142 = var8.getClass().getMethod("getImei");
                              var142.setAccessible(true);
                              var143 = (String)var142.invoke(var8);
                           } finally {
                              ;
                           }

                           var3 = var143;
                           var4 = var143;

                           try {
                              if (!TextUtils.isEmpty(var143)) {
                                 break label1013;
                              }
                           } catch (Throwable var134) {
                              var10000 = var134;
                              boolean var154 = false;
                              break label1016;
                           }

                           var4 = var143;

                           label969:
                           try {
                              var3 = var8.getDeviceId();
                           } catch (Throwable var133) {
                              var10000 = var133;
                              boolean var155 = false;
                              break label969;
                           }
                        }
                     } else {
                        var4 = (String)var7;

                        label976:
                        try {
                           var3 = var8.getDeviceId();
                        } catch (Throwable var135) {
                           var10000 = var135;
                           boolean var156 = false;
                           break label976;
                        }
                     }
                     break label1013;
                  }

                  Throwable var144 = var10000;
                  boolean var20 = false /* VF: Semaphore variable */;

                  try {
                     var20 = true;
                     if (AnalyticsConstants.UM_DEBUG) {
                        MLog.w("No IMEI.", var144);
                        var20 = false;
                     } else {
                        var20 = false;
                     }
                  } finally {
                     if (var20) {
                        if (VERSION.SDK_INT >= 29) {
                           sImeiOrMeidFlag = true;
                        }
                     }
                  }

                  var145 = var4;
                  if (VERSION.SDK_INT < 29) {
                     break label1006;
                  }

                  var145 = var4;
                  break label1012;
               }

               var145 = var3;
               if (VERSION.SDK_INT < 29) {
                  break label1006;
               }

               var145 = var3;
            }

            sImeiOrMeidFlag = true;
         }

         sImei = var145;
         return var145;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getImsi(Context var0) {
      if (!TextUtils.isEmpty(sImsi)) {
         return sImsi;
      } else {
         Object var3 = null;
         Object var4 = null;
         Object var5 = null;
         if (var0 == null) {
            return null;
         } else if (VERSION.SDK_INT >= 29 && sImsiFlag) {
            return null;
         } else {
            String var2;
            TelephonyManager var6 = (TelephonyManager)var0.getSystemService("phone");
            var2 = (String)var4;
            label115:
            if (FieldManager.allow("internal_imsi")) {
               String var1 = (String)var5;

               label112: {
                  label123: {
                     label124: {
                        try {
                           if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                              break label123;
                           }
                        } catch (Throwable var12) {
                           boolean var10001 = false;
                           break label124;
                        }

                        var1 = (String)var5;
                        if (var6 == null) {
                           break label123;
                        }

                        label106:
                        try {
                           var1 = var6.getSubscriberId();
                           break label123;
                        } catch (Throwable var11) {
                           boolean var13 = false;
                           break label106;
                        }
                     }

                     var2 = (String)var4;
                     if (VERSION.SDK_INT < 29) {
                        break label115;
                     }

                     var1 = (String)var3;
                     break label112;
                  }

                  var2 = var1;
                  if (VERSION.SDK_INT < 29) {
                     break label115;
                  }
               }

               sImsiFlag = true;
               var2 = var1;
            }

            sImsi = var2;
            return sImsi;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Locale getLocale(Context var0) {
      if (var0 == null) {
         return Locale.getDefault();
      } else {
         boolean var3 = false /* VF: Semaphore variable */;

         label28:
         try {
            var3 = true;
            Configuration var1 = new Configuration();
            var1.setToDefaults();
            System.getConfiguration(var0.getContentResolver(), var1);
            var5 = var1.locale;
            var3 = false;
         } finally {
            if (var3) {
               MLog.e(LOG_TAG, "fail to read user config locale");
               var5 = null;
               break label28;
            }
         }

         Locale var6 = var5;
         if (var5 == null) {
            var6 = Locale.getDefault();
         }

         return var6;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String[] getLocaleInfo(Context var0) {
      String[] var1 = new String[]{"Unknown", "Unknown"};
      if (var0 == null) {
         return var1;
      } else {
         label154: {
            Throwable var10000;
            label160: {
               try {
                  var22 = getLocale(var0);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var10001 = false;
                  break label160;
               }

               if (var22 != null) {
                  try {
                     var1[0] = var22.getCountry();
                     var1[1] = var22.getLanguage();
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var24 = false;
                     break label160;
                  }
               }

               label145: {
                  try {
                     if (!TextUtils.isEmpty(var1[0])) {
                        break label145;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     boolean var25 = false;
                     break label160;
                  }

                  var1[0] = "Unknown";
               }

               label140:
               try {
                  if (!TextUtils.isEmpty(var1[1])) {
                     return var1;
                  }
                  break label154;
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var26 = false;
                  break label140;
               }
            }

            Throwable var23 = var10000;
            MLog.e(LOG_TAG, "error in getLocaleInfo", var23);
            return var1;
         }

         var1[1] = "Unknown";
         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getMCCMNC(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            if (getImsi(var0) == null) {
               return null;
            }
         } catch (Throwable var33) {
            boolean var10001 = false;
            return null;
         }

         int var1;
         int var2;
         try {
            var1 = var0.getResources().getConfiguration().mcc;
            var2 = var0.getResources().getConfiguration().mnc;
         } catch (Throwable var32) {
            boolean var35 = false;
            return null;
         }

         if (var1 != 0) {
            try {
               var34 = String.valueOf(var2);
            } catch (Throwable var31) {
               boolean var36 = false;
               return null;
            }

            if (var2 < 10) {
               try {
                  var34 = String.format("%02d", var2);
               } catch (Throwable var30) {
                  boolean var37 = false;
                  return null;
               }
            }

            try {
               StringBuffer var3 = new StringBuffer();
               var3.append(String.valueOf(var1));
               var3.append(var34);
               return var3.toString();
            } catch (Throwable var29) {
               boolean var38 = false;
               return null;
            }
         } else {
            return null;
         }
      }
   }

   public static String getMac(Context var0) {
      if (!TextUtils.isEmpty(sWifiMac)) {
         return sWifiMac;
      } else {
         String var1 = "";
         if (FieldManager.allow("header_device_id_mac")) {
            if (var0 == null) {
               return "";
            }

            if (VERSION.SDK_INT < 23) {
               var1 = getMacBySystemInterface(var0);
            } else if (VERSION.SDK_INT == 23) {
               String var2 = getMacByJavaAPI();
               var1 = var2;
               if (TextUtils.isEmpty(var2)) {
                  if (AnalyticsConstants.CHECK_DEVICE) {
                     var1 = getMacShell();
                  } else {
                     var1 = getMacBySystemInterface(var0);
                  }
               }
            } else {
               String var3 = getMacByJavaAPI();
               var1 = var3;
               if (TextUtils.isEmpty(var3)) {
                  var1 = getMacBySystemInterface(var0);
               }
            }
         }

         sWifiMac = var1;
         return sWifiMac;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getMacByJavaAPI() {
      Object var3 = null;
      Object var2 = var3;

      Enumeration var4;
      try {
         if (!FieldManager.allow("header_device_id_mac")) {
            return (String)var2;
         }

         var4 = NetworkInterface.getNetworkInterfaces();
      } catch (Throwable var75) {
         boolean var10001 = false;
         return (String)var3;
      }

      while (true) {
         var2 = var3;

         try {
            if (!var4.hasMoreElements()) {
               return (String)var2;
            }

            var77 = (NetworkInterface)var4.nextElement();
            if (!"wlan0".equals(var77.getName()) && !"eth0".equals(var77.getName())) {
               continue;
            }
         } catch (Throwable var76) {
            boolean var80 = false;
            break;
         }

         try {
            var79 = var77.getHardwareAddress();
         } catch (Throwable var74) {
            boolean var81 = false;
            break;
         }

         if (var79 == null) {
            return (String)var3;
         }

         try {
            if (var79.length == 0) {
               return (String)var3;
            }
         } catch (Throwable var73) {
            boolean var82 = false;
            break;
         }

         int var1;
         try {
            var78 = new StringBuilder();
            var1 = var79.length;
         } catch (Throwable var72) {
            boolean var83 = false;
            break;
         }

         for (int var0 = 0; var0 < var1; var0++) {
            try {
               var78.append(String.format("%02X:", var79[var0]));
            } catch (Throwable var71) {
               boolean var84 = false;
               return (String)var3;
            }
         }

         try {
            if (var78.length() > 0) {
               var78.deleteCharAt(var78.length() - 1);
            }
         } catch (Throwable var70) {
            boolean var85 = false;
            break;
         }

         try {
            return var78.toString().toLowerCase(Locale.getDefault());
         } catch (Throwable var69) {
            boolean var86 = false;
            break;
         }
      }

      return (String)var3;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getMacBySystemInterface(Context var0) {
      if (var0 == null) {
         return "";
      } else {
         Throwable var10000;
         label166: {
            WifiManager var1;
            label161: {
               label160: {
                  try {
                     if (!FieldManager.allow("header_device_id_mac")) {
                        break label160;
                     }

                     var1 = (WifiManager)var0.getSystemService("wifi");
                     if (checkPermission(var0, "android.permission.ACCESS_WIFI_STATE")) {
                        break label161;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var10001 = false;
                     break label166;
                  }

                  try {
                     if (AnalyticsConstants.UM_DEBUG) {
                        MLog.w(LOG_TAG, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
                     }
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var25 = false;
                     break label166;
                  }
               }

               try {
                  return "";
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  break label166;
               }
            }

            if (var1 == null) {
               return "";
            }

            label147:
            try {
               return var1.getConnectionInfo().getMacAddress();
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               break label147;
            }
         }

         Throwable var23 = var10000;
         if (AnalyticsConstants.UM_DEBUG) {
            String var2 = LOG_TAG;
            StringBuilder var24 = new StringBuilder();
            var24.append("Could not get mac address.");
            var24.append(var23.toString());
            MLog.w(var2, var24.toString());
         }

         return "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getMacShell() {
      try {
         if (!FieldManager.allow("header_device_id_mac")) {
            return null;
         }
      } catch (Throwable var13) {
         boolean var10001 = false;
         return null;
      }

      for (int var0 = 0; var0 < 3; var0++) {
         String var14;
         try {
            var14 = reaMac(new String[]{"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"}[var0]);
         } catch (Throwable var12) {
            Throwable var1 = var12;

            try {
               if (AnalyticsConstants.UM_DEBUG) {
                  MLog.e(LOG_TAG, "open file  Failed", var1);
               }
               continue;
            } catch (Throwable var11) {
               boolean var15 = false;
               break;
            }
         }

         if (var14 != null) {
            return var14;
         }
      }

      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getMeid(Context var0) {
      Object var3 = null;
      Object var4 = null;
      if (var0 == null) {
         return null;
      } else {
         TelephonyManager var5 = (TelephonyManager)var0.getSystemService("phone");
         if (var5 == null) {
            return null;
         } else {
            String var1 = (String)var4;
            if (FieldManager.allow("internal_meid")) {
               var1 = (String)var4;
               String var2 = (String)var3;

               label341: {
                  try {
                     if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                        return var1;
                     }
                  } catch (Throwable var47) {
                     boolean var10001 = false;
                     break label341;
                  }

                  if (var5 == null) {
                     return (String)var4;
                  }

                  var2 = (String)var3;

                  label342: {
                     try {
                        if (VERSION.SDK_INT < 26) {
                           break label342;
                        }
                     } catch (Throwable var46) {
                        boolean var49 = false;
                        break label341;
                     }

                     var2 = (String)var3;

                     try {
                        var3 = meid(var0);
                     } catch (Throwable var45) {
                        boolean var50 = false;
                        break label341;
                     }

                     var1 = (String)var3;
                     var2 = (String)var3;

                     try {
                        if (!TextUtils.isEmpty((CharSequence)var3)) {
                           return var1;
                        }
                     } catch (Throwable var44) {
                        boolean var51 = false;
                        break label341;
                     }

                     var2 = (String)var3;

                     try {
                        var1 = getIMEI(var0);
                        return var1;
                     } catch (Throwable var43) {
                        boolean var52 = false;
                        break label341;
                     }
                  }

                  var2 = (String)var3;

                  label309:
                  try {
                     var1 = getIMEI(var0);
                     return var1;
                  } catch (Throwable var42) {
                     boolean var53 = false;
                     break label309;
                  }
               }

               var1 = var2;
            }

            return var1;
         }
      }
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

               ConnectivityManager var2;
               try {
                  var2 = (ConnectivityManager)var0.getSystemService("connectivity");
               } catch (Throwable var57) {
                  boolean var61 = false;
                  return var1;
               }

               if (var2 == null) {
                  var1[0] = "";
                  return var1;
               }

               try {
                  var59 = var2.getNetworkInfo(1);
               } catch (Throwable var56) {
                  boolean var62 = false;
                  return var1;
               }

               if (var59 != null) {
                  try {
                     if (var59.getState() == State.CONNECTED) {
                        break label422;
                     }
                  } catch (Throwable var55) {
                     boolean var63 = false;
                     return var1;
                  }
               }

               try {
                  var60 = var2.getNetworkInfo(0);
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

   public static int getNetworkType(Context var0) {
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

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getOaid(Context var0) {
      if (!TextUtils.isEmpty(sOAID)) {
         return sOAID;
      } else {
         boolean var1 = FieldManager.allow("header_device_oaid");
         String var3 = "";
         String var2 = var3;
         if (var1) {
            try {
               var16 = var0.getSharedPreferences("umeng_sp_oaid", 0);
            } catch (Throwable var15) {
               boolean var10001 = false;
               return var3;
            }

            if (var16 == null) {
               return var3;
            }

            try {
               var2 = var16.getString("key_umeng_sp_oaid", "");
            } catch (Throwable var14) {
               boolean var17 = false;
               return var3;
            }

            try {
               sOAID = var2;
            } finally {
               return var2;
            }
         }

         return var2;
      }
   }

   public static String getPackageName(Context var0) {
      return var0 == null ? null : var0.getPackageName();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getRegisteredOperator(Context var0) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         TelephonyManager var3;
         try {
            var3 = (TelephonyManager)var0.getSystemService("phone");
         } catch (Throwable var15) {
            boolean var10001 = false;
            return (String)var2;
         }

         Object var1 = var2;

         try {
            if (!checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
               return (String)var1;
            }
         } catch (Throwable var14) {
            boolean var16 = false;
            return (String)var2;
         }

         if (var3 == null) {
            return (String)var2;
         } else {
            try {
               return var3.getNetworkOperator();
            } catch (Throwable var13) {
               boolean var17 = false;
               return (String)var2;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int[] getResolutionArray(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         int[] var4 = new int[2];
         WindowManager var5 = (WindowManager)var0.getSystemService("window");
         if (var5 == null) {
            return null;
         } else if (VERSION.SDK_INT >= 17) {
            Display var52 = var5.getDefaultDisplay();
            DisplayMetrics var49 = new DisplayMetrics();

            Class var53;
            try {
               var53 = Class.forName("android.view.Display");
            } catch (Throwable var48) {
               boolean var56 = false;
               return null;
            }

            if (var53 == null) {
               return null;
            } else {
               try {
                  var54 = var53.getMethod("getRealMetrics", DisplayMetrics.class);
               } catch (Throwable var47) {
                  boolean var57 = false;
                  return null;
               }

               if (var54 == null) {
                  return null;
               } else {
                  int var50;
                  int var51;
                  try {
                     var54.invoke(var52, var49);
                     var51 = var49.widthPixels;
                     var50 = var49.heightPixels;
                  } catch (Throwable var44) {
                     boolean var58 = false;
                     return null;
                  }

                  if (var51 > var50) {
                     var4[0] = var50;
                     var4[1] = var51;
                  } else {
                     var4[0] = var51;
                     var4[1] = var50;
                  }

                  try {
                     var4[0] = var49.widthPixels;
                     var4[1] = var49.heightPixels;
                     return var4;
                  } catch (Throwable var43) {
                     boolean var59 = false;
                     return null;
                  }
               }
            }
         } else {
            int var1;
            int var2;
            DisplayMetrics var6;
            label401: {
               try {
                  var6 = new DisplayMetrics();
                  var5.getDefaultDisplay().getMetrics(var6);
                  if ((var0.getApplicationInfo().flags & 8192) == 0) {
                     var2 = reflectMetrics(var6, "noncompatWidthPixels");
                     var1 = reflectMetrics(var6, "noncompatHeightPixels");
                     break label401;
                  }
               } catch (Throwable var46) {
                  boolean var10001 = false;
                  return null;
               }

               var2 = -1;
               var1 = -1;
            }

            int var3;
            label392: {
               if (var2 != -1) {
                  var3 = var1;
                  if (var1 != -1) {
                     break label392;
                  }
               }

               try {
                  var2 = var6.widthPixels;
                  var3 = var6.heightPixels;
               } catch (Throwable var45) {
                  boolean var55 = false;
                  return null;
               }
            }

            if (var2 > var3) {
               var4[0] = var3;
               var4[1] = var2;
            } else {
               var4[0] = var2;
               var4[1] = var3;
            }

            return var4;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getSecondSimIMEi(Context var0) {
      if (!TextUtils.isEmpty(sSecondImei)) {
         return sSecondImei;
      } else if (VERSION.SDK_INT >= 29 && sSecondImeiFlag) {
         return null;
      } else {
         if (var0 != null && FieldManager.allow("inner_imei2") && VERSION.SDK_INT >= 23 && UMUtils.checkPermission(var0, "android.permission.READ_PHONE_STATE")
            )
          {
            label144: {
               label143: {
                  label155: {
                     try {
                        var8 = (TelephonyManager)var0.getSystemService("phone");
                     } catch (Throwable var7) {
                        boolean var10001 = false;
                        break label155;
                     }

                     if (var8 == null) {
                        if (VERSION.SDK_INT >= 29) {
                           sSecondImeiFlag = true;
                        }

                        return null;
                     }

                     label138:
                     try {
                        Class var1 = var8.getClass();
                        if ((Integer)var1.getMethod("getPhoneCount").invoke(var8) == 2) {
                           sSecondImei = (String)var1.getMethod("getDeviceId", int.class).invoke(var8, 2);
                        }
                        break label143;
                     } catch (Throwable var6) {
                        boolean var9 = false;
                        break label138;
                     }
                  }

                  if (VERSION.SDK_INT < 29) {
                     return sSecondImei;
                  }
                  break label144;
               }

               if (VERSION.SDK_INT < 29) {
                  return sSecondImei;
               }
            }

            sSecondImeiFlag = true;
         }

         return sSecondImei;
      }
   }

   public static String getSerial() {
      return getSerialNo();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getSerialNo() {
      if (!TextUtils.isEmpty(sSerialNo)) {
         return sSerialNo;
      } else {
         int var0 = VERSION.SDK_INT;
         String var4 = "";
         if (var0 >= 29 && sSerialFlag) {
            return "";
         } else {
            String var2;
            var2 = var4;
            label287:
            if (FieldManager.allow("header_device_id_serialNo")) {
               String var1 = var4;
               String var3 = var4;

               label284: {
                  label294: {
                     label295: {
                        label296: {
                           try {
                              if (VERSION.SDK_INT < 9) {
                                 break label296;
                              }
                           } catch (Throwable var34) {
                              boolean var10001 = false;
                              break label295;
                           }

                           var3 = var4;

                           try {
                              var0 = VERSION.SDK_INT;
                           } catch (Throwable var33) {
                              boolean var39 = false;
                              break label295;
                           }

                           if (var0 >= 26) {
                              try {
                                 Class var36 = Class.forName("android.os.Build");
                                 var1 = (String)var36.getMethod("getSerial").invoke(var36);
                              } finally {
                                 ;
                              }
                           } else {
                              var3 = var4;

                              try {
                                 var1 = Build.SERIAL;
                              } catch (Throwable var32) {
                                 boolean var40 = false;
                                 break label295;
                              }
                           }
                        }

                        var3 = var1;

                        label269:
                        try {
                           sSerialNo = var1;
                           break label294;
                        } catch (Throwable var31) {
                           boolean var41 = false;
                           break label269;
                        }
                     }

                     var2 = var3;
                     if (VERSION.SDK_INT < 29) {
                        break label287;
                     }

                     var1 = var3;
                     break label284;
                  }

                  var2 = var1;
                  if (VERSION.SDK_INT < 29) {
                     break label287;
                  }
               }

               sSerialFlag = true;
               var2 = var1;
            }

            if (AnalyticsConstants.UM_DEBUG) {
               String var37 = LOG_TAG;
               StringBuilder var38 = new StringBuilder();
               var38.append("getDeviceId, serial no: ");
               var38.append(var2);
               MLog.i(var37, var38.toString());
            }

            return sSerialNo;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getSimICCID(Context var0) {
      if (!TextUtils.isEmpty(sSimSerialNumber)) {
         return sSimSerialNumber;
      } else if (VERSION.SDK_INT >= 29 && sSimSerialNumberFlag) {
         return null;
      } else {
         if (FieldManager.allow("inner_iccid")) {
            label156: {
               label129:
               if (var0 != null) {
                  label151: {
                     try {
                        if (!UMUtils.checkPermission(var0, "android.permission.READ_PHONE_STATE")) {
                           break label129;
                        }

                        var7 = (TelephonyManager)var0.getSystemService("phone");
                     } catch (Throwable var6) {
                        boolean var10001 = false;
                        break label151;
                     }

                     if (var7 == null) {
                        if (VERSION.SDK_INT >= 29) {
                           sSimSerialNumberFlag = true;
                        }

                        return null;
                     }

                     label132:
                     try {
                        sSimSerialNumber = var7.getSimSerialNumber();
                        break label129;
                     } catch (Throwable var5) {
                        boolean var8 = false;
                        break label132;
                     }
                  }

                  if (VERSION.SDK_INT < 29) {
                     return sSimSerialNumber;
                  }
                  break label156;
               }

               if (VERSION.SDK_INT < 29) {
                  return sSimSerialNumber;
               }
            }

            sSimSerialNumberFlag = true;
         }

         return sSimSerialNumber;
      }
   }

   public static String getSubOSName(Context var0) {
      Properties var1 = getBuildProp();

      try {
         String var4 = var1.getProperty("ro.miui.ui.version.name");
         if (TextUtils.isEmpty(var4)) {
            if (isFlyMe()) {
               return "Flyme";
            }

            if (isEmui(var1)) {
               return "Emui";
            }

            if (TextUtils.isEmpty(getYunOSVersion(var1))) {
               return var4;
            }

            return "YunOS";
         }
      } finally {
         ;
      }

      return "MIUI";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getSubOSVersion(Context var0) {
      Properties var3 = getBuildProp();

      String var2;
      try {
         var2 = var3.getProperty("ro.miui.ui.version.name");
      } catch (Throwable var45) {
         boolean var10001 = false;
         return null;
      }

      String var46 = var2;

      boolean var1;
      try {
         if (!TextUtils.isEmpty(var2)) {
            return var46;
         }

         var1 = isFlyMe();
      } catch (Throwable var44) {
         boolean var48 = false;
         return null;
      }

      if (var1) {
         try {
            return getFlymeVersion(var3);
         } catch (Throwable var40) {
            boolean var49 = false;
            return var2;
         }
      } else {
         try {
            var1 = isEmui(var3);
         } catch (Throwable var43) {
            boolean var50 = false;
            return null;
         }

         String var54;
         if (var1) {
            try {
               var54 = getEmuiVersion(var3);
            } catch (Throwable var41) {
               boolean var51 = false;
               return var2;
            }
         } else {
            try {
               var54 = getYunOSVersion(var3);
            } catch (Throwable var42) {
               boolean var52 = false;
               return var2;
            }
         }

         return var54;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getTimeZone(Context var0) {
      if (var0 == null) {
         return 8;
      } else {
         Throwable var10000;
         label67: {
            try {
               var8 = Calendar.getInstance(getLocale(var0));
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label67;
            }

            if (var8 == null) {
               return 8;
            }

            label55:
            try {
               return var8.getTimeZone().getRawOffset() / 3600000;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var10 = false;
               break label55;
            }
         }

         Throwable var9 = var10000;
         MLog.i(LOG_TAG, "error in getTimeZone", var9);
         return 8;
      }
   }

   private static String getYunOSVersion(Properties var0) {
      boolean var1;
      try {
         var4 = var0.getProperty("ro.yunos.version");
         var1 = TextUtils.isEmpty(var4);
      } finally {
         return null;
      }

      return !var1 ? var4 : null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isChineseAera(Context var0) {
      if (var0 == null) {
         return false;
      } else {
         boolean var2;
         String var3;
         try {
            var3 = UMEnvelopeBuild.imprintProperty(var0, "country", "");
            var2 = TextUtils.isEmpty(var3);
         } catch (Throwable var32) {
            boolean var10001 = false;
            return false;
         }

         if (!var2) {
            try {
               if (var3.equals("cn")) {
                  return true;
               }

               return false;
            } catch (Throwable var29) {
               boolean var40 = false;
               return false;
            }
         } else {
            try {
               if (getImsi(var0) == null) {
                  String var35 = getLocaleInfo(var0)[0];
                  if (!TextUtils.isEmpty(var35) && var35.equalsIgnoreCase("cn")) {
                     return true;
                  }

                  return false;
               }
            } catch (Throwable var33) {
               boolean var37 = false;
               return false;
            }

            int var1;
            try {
               var1 = var0.getResources().getConfiguration().mcc;
            } catch (Throwable var31) {
               boolean var38 = false;
               return false;
            }

            if (var1 == 460 || var1 == 461) {
               return true;
            }

            if (var1 == 0) {
               try {
                  String var34 = getLocaleInfo(var0)[0];
                  if (TextUtils.isEmpty(var34)) {
                     return false;
                  }

                  var2 = var34.equalsIgnoreCase("cn");
               } catch (Throwable var30) {
                  boolean var39 = false;
                  return false;
               }

               if (var2) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private static boolean isEmui(Properties var0) {
      try {
         var2 = var0.getProperty("ro.build.hw_emui_api_level", null);
      } catch (Exception var1) {
         return false;
      }

      return var2 != null;
   }

   private static boolean isFlyMe() {
      boolean var0 = false;

      try {
         Build.class.getMethod("hasSmartBar");
      } finally {
         return var0;
      }

      return true;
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
   public static boolean isOnline(Context var0) {
      if (var0 == null) {
         return false;
      } else {
         try {
            if (!checkPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
               return false;
            }

            var14 = (ConnectivityManager)var0.getSystemService("connectivity");
         } catch (Throwable var13) {
            boolean var10001 = false;
            return false;
         }

         if (var14 != null) {
            try {
               var15 = var14.getActiveNetworkInfo();
            } catch (Throwable var12) {
               boolean var16 = false;
               return false;
            }

            if (var15 != null) {
               try {
                  return var15.isConnectedOrConnecting();
               } catch (Throwable var11) {
                  boolean var17 = false;
                  return false;
               }
            }
         }

         return false;
      }
   }

   public static boolean isWiFiAvailable(Context var0) {
      return var0 == null ? false : "Wi-Fi".equals(getNetworkAccessMode(var0)[0]);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String meid(Context var0) {
      if (TextUtils.isEmpty(sMeid)) {
         return sMeid;
      } else {
         int var1 = VERSION.SDK_INT;
         Object var3 = null;
         String var2 = null;
         Object var4 = null;
         if (var1 >= 29 && sImeiOrMeidFlag) {
            return null;
         } else if (var0 == null) {
            return null;
         } else {
            label175: {
               label174: {
                  label183: {
                     Throwable var10000;
                     label184: {
                        Object var5;
                        try {
                           var5 = Class.forName("android.telephony.TelephonyManager").getMethod("getMeid").invoke(null);
                        } catch (Throwable var18) {
                           var10000 = var18;
                           boolean var10001 = false;
                           break label184;
                        }

                        var19 = (String)var4;
                        if (var5 == null) {
                           break label183;
                        }

                        var19 = (String)var4;

                        label168:
                        try {
                           if (var5 instanceof String) {
                              var19 = (String)var5;
                           }
                           break label183;
                        } catch (Throwable var17) {
                           var10000 = var17;
                           boolean var24 = false;
                           break label168;
                        }
                     }

                     var4 = var10000;
                     boolean var9 = false /* VF: Semaphore variable */;

                     try {
                        var9 = true;
                        StringBuilder var20 = new StringBuilder();
                        var20.append("meid:");
                        var20.append(var4.getMessage());
                        ULog.e(var20.toString());
                        var9 = false;
                     } finally {
                        if (var9) {
                           if (VERSION.SDK_INT >= 29) {
                              sImeiOrMeidFlag = true;
                           }
                        }
                     }

                     if (VERSION.SDK_INT < 29) {
                        break label175;
                     }

                     var19 = (String)var3;
                     break label174;
                  }

                  var2 = var19;
                  if (VERSION.SDK_INT < 29) {
                     break label175;
                  }
               }

               sImeiOrMeidFlag = true;
               var2 = var19;
            }

            sMeid = var2;
            return sMeid;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String reaMac(String var0) {
      Object var2 = null;

      FileReader var4;
      try {
         var4 = new FileReader;
      } catch (Throwable var92) {
         boolean var10001 = false;
         return (String)var2;
      }

      try {
         var4./* $VF: Unable to resugar constructor */<init>(var0);
      } catch (Throwable var91) {
         boolean var97 = false;
         return (String)var2;
      }

      boolean var68 = false /* VF: Semaphore variable */;

      BufferedReader var3;
      try {
         var68 = true;
         var3 = new BufferedReader(var4, 1024);
         var68 = false;
      } finally {
         if (var68) {
            Object var94 = null;

            label417:
            try {
               var4.close();
            } finally {
               break label417;
            }

            if (var94 != null) {
               label413:
               try {
                  var94.close();
               } finally {
                  break label413;
               }
            }
         }
      }

      try {
         var0 = var3.readLine();
      } finally {
         ;
      }

      label424:
      try {
         var4.close();
      } finally {
         break label424;
      }

      try {
         var3.close();
         return var0;
      } catch (Throwable var90) {
         boolean var98 = false;
         return var0;
      }
   }

   private static int reflectMetrics(Object var0, String var1) {
      try {
         Field var5 = DisplayMetrics.class.getDeclaredField(var1);
         var5.setAccessible(true);
         return var5.getInt(var0);
      } finally {
         ;
      }
   }
}

package com.umeng.umcrash;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.NetworkUtil;
import com.efs.sdk.base.integrationtesting.IntegrationTestingUtil;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import com.efs.sdk.base.observer.IConfigCallback;
import com.efs.sdk.launch.LaunchManager;
import com.efs.sdk.memoryinfo.UMMemoryMonitor;
import com.efs.sdk.net.NetManager;
import com.efs.sdk.pa.PAFactory;
import com.efs.sdk.pa.PAFactory.Builder;
import com.efs.sdk.pa.config.IEfsReporter;
import com.efs.sdk.pa.config.PackageLevel;
import com.uc.crashsdk.export.CrashApi;
import com.uc.crashsdk.export.CustomLogInfo;
import com.uc.crashsdk.export.ICrashClient;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONObject;

public class UMCrash {
   private static final boolean DEFAULT_VALUE_CRASH_ANR = true;
   private static final boolean DEFAULT_VALUE_CRASH_JAVA = true;
   private static final boolean DEFAULT_VALUE_CRASH_NATIVE = true;
   private static final boolean DEFAULT_VALUE_CRASH_UNEXP = false;
   private static final boolean DEFAULT_VALUE_LAUNCH = true;
   private static final boolean DEFAULT_VALUE_MEM = true;
   private static final boolean DEFAULT_VALUE_NET = true;
   private static final boolean DEFAULT_VALUE_PA = true;
   private static final String INTEGRATIONTESTING_SP = "itconfig";
   private static final String IT_DEBUGKEY = "apm_debugkey";
   private static final String IT_SENDAGING = "apm_sendaging";
   private static final String KEY_ACTIITY_ON_CREATED = "onCreated";
   private static final String KEY_ACTIITY_ON_DESTROYED = "onDestroyed";
   private static final String KEY_ACTIITY_ON_PAUSED = "onPaused";
   private static final String KEY_ACTIITY_ON_RESUMED = "onResumed";
   private static final String KEY_ACTIITY_ON_STARTED = "onStarted";
   private static final String KEY_ACTIITY_ON_STOPPED = "onStopped";
   public static final String KEY_APM_DEFAULT_SECRET = "NEej8y@anWa*8hep";
   public static final String KEY_APM_ROOT_NAME = "UApm";
   public static final String KEY_CALLBACK_PAGE_ACTION = "um_action_log";
   public static final String KEY_CALLBACK_UMID = "um_umid";
   private static final String KEY_CALLBACK_USER_STRING = "um_user_string";
   public static final String KEY_DEBUGKEY = "um_dk";
   public static final String KEY_ENABLE_ANR = "enableANRLog";
   public static final String KEY_ENABLE_CRASH_JAVA = "enableJavaLog";
   public static final String KEY_ENABLE_CRASH_NATIVE = "enableNativeLog";
   public static final String KEY_ENABLE_CRASH_UNEXP = "enableUnexpLog";
   public static final String KEY_ENABLE_LAUNCH = "enableLaunchLog";
   public static final String KEY_ENABLE_MEM = "enableMemLog";
   public static final String KEY_ENABLE_NET = "enableNetLog";
   public static final String KEY_ENABLE_PA = "enablePaLog";
   public static final String KEY_HEADER_ACCESS = "um_access";
   public static final String KEY_HEADER_ACCESS_SUBTYPE = "um_access_subtype";
   public static final String KEY_HEADER_APPKEY = "um_app_key";
   public static final String KEY_HEADER_BESRIAL = "um_bserial";
   public static final String KEY_HEADER_BSVER = "um_bsver";
   public static final String KEY_HEADER_BVER = "um_bver";
   public static final String KEY_HEADER_CARRIER = "um_app_carrier";
   public static final String KEY_HEADER_CHANNEL = "um_app_channel";
   public static final String KEY_HEADER_CRASH_VERSION = "um_crash_sdk_version";
   public static final String KEY_HEADER_DEBUGKEY = "um_dk";
   public static final String KEY_HEADER_NETWORK_TYPE = "um_network_type";
   public static final String KEY_HEADER_OS = "um_os";
   public static final String KEY_HEADER_PROVIDER = "um_app_provider";
   public static final String KEY_HEADER_PUID = "um_app_puid";
   public static final String KEY_HEADER_START_TIME = "um_app_start_time";
   public static final String KEY_HEADER_UMID = "um_umid_header";
   private static final int KEY_MAX_LENGTH = 256;
   private static final int KEY_MAX_LENGTH_128 = 128;
   public static final String SP_KEY_DEBUG = "debugkey";
   public static final String SP_KEY_TIMESTAMP = "timestamp";
   private static final String TAG = "UMCrash";
   private static String crashSdkVersion;
   private static boolean enableANRLog = true;
   private static boolean enableJavaLog = true;
   private static boolean enableLaunchLog = true;
   private static boolean enableMemLog = true;
   private static boolean enableNativeLog = true;
   private static boolean enableNetLog = true;
   private static boolean enablePaLog = true;
   private static int index = 0;
   private static boolean isDebug;
   private static boolean isEncrypt;
   private static boolean isIntl;
   private static boolean isLa = false;
   private static boolean isNet = false;
   private static boolean isPA = false;
   private static boolean isZip;
   private static ArrayList<String> mArrayList = new ArrayList<>(10);
   private static Context mContext;
   private static UMCrashCallback mUMCrashCallback;
   private static Object pageArrayLock = new Object();
   public static EfsReporter sReporter;
   private static String userBesrial;
   private static String userBsver;
   private static String userBver;

   public static void enableANRLog(boolean var0) {
      enableANRLog = var0;
   }

   public static void enableMemoryMonitor(boolean var0) {
      UMMemoryMonitor.get().setEnable(var0);
   }

   public static void enableNativeLog(boolean var0) {
      enableNativeLog = var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void generateCustomLog(String var0, String var1) {
      if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
         CustomLogInfo var3;
         Iterator var66;
         try {
            var3 = new CustomLogInfo(null, "exception");
            ArrayList var4 = new ArrayList();
            var4.add("um_umid");
            var4.add("um_action_log");
            var3.mCallbacks = var4;
            HashMap var65 = new HashMap(20);
            var65.put("k_ct", "exception");
            var65.put("k_ac", var1);
            var64 = new StringBuffer();
            var66 = var65.entrySet().iterator();
         } catch (Throwable var61) {
            boolean var10001 = false;
            return;
         }

         while (true) {
            boolean var2;
            try {
               var2 = var66.hasNext();
            } catch (Throwable var59) {
               boolean var68 = false;
               break;
            }

            if (!var2) {
               try {
                  StringBuilder var67 = new StringBuilder();
                  var67.append("Exception message:\nBack traces starts.\n");
                  var67.append(var0);
                  var67.append("\n");
                  var67.append("Back traces ends.");
                  var0 = var67.toString();
                  if (!TextUtils.isEmpty(var0)) {
                     var64.append(var0);
                     var64.append("\n");
                  }
               } catch (Throwable var58) {
                  boolean var70 = false;
                  break;
               }

               try {
                  var3.mData = var64;
                  var63 = CrashApi.getInstance();
               } catch (Throwable var57) {
                  boolean var71 = false;
                  break;
               }

               if (var63 == null) {
                  try {
                     Log.e(TAG, "CrashApi is null, not init .");
                  } catch (Throwable var55) {
                     boolean var72 = false;
                     break;
                  }
               } else {
                  try {
                     var63.generateCustomLog(var3);
                  } catch (Throwable var56) {
                     boolean var73 = false;
                     break;
                  }
               }
               break;
            }

            try {
               Entry var5 = (Entry)var66.next();
               var64.append((String)var5.getKey());
               var64.append(":");
               var64.append((String)var5.getValue());
               var64.append("\n");
            } catch (Throwable var60) {
               boolean var69 = false;
               break;
            }
         }
      } else {
         Log.e(TAG, "generate custom log failed ! e is null or type is empty");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void generateCustomLog(Throwable var0, String var1) {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         try {
            UMCustomLogInfoBuilder var2 = new UMCustomLogInfoBuilder(var1);
            var15 = var2.stack(var0).build();
            ArrayList var16 = new ArrayList();
            var16.add("um_umid");
            var16.add("um_action_log");
            var15.mCallbacks = var16;
            var17 = CrashApi.getInstance();
         } catch (Throwable var14) {
            boolean var10001 = false;
            return;
         }

         if (var17 == null) {
            try {
               Log.e(TAG, "CrashApi is null, not init .");
            } catch (Throwable var12) {
               boolean var18 = false;
               return;
            }
         } else {
            try {
               var17.generateCustomLog(var15);
            } catch (Throwable var13) {
               boolean var19 = false;
               return;
            }
         }
      } else {
         Log.e(TAG, "generate custom log failed ! e is null or type is empty");
      }
   }

   public static EfsReporter getReporter() {
      return sReporter;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getUMAPMFlag() {
      JSONObject var2 = new JSONObject();

      boolean var0;
      try {
         var2.put("version", 0);
         var2.put("crash", 1);
         var0 = enableNativeLog;
      } catch (Throwable var344) {
         boolean var10001 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("crashNative", 1);
         } catch (Throwable var343) {
            boolean var350 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("crashNative", 0);
         } catch (Throwable var342) {
            boolean var351 = false;
            return var2.toString();
         }
      }

      try {
         var0 = enableANRLog;
      } catch (Throwable var341) {
         boolean var352 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("anr", 1);
         } catch (Throwable var340) {
            boolean var353 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("anr", 0);
         } catch (Throwable var339) {
            boolean var354 = false;
            return var2.toString();
         }
      }

      try {
         var0 = isPA;
      } catch (Throwable var338) {
         boolean var355 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("pa", 1);
         } catch (Throwable var337) {
            boolean var356 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("pa", 0);
         } catch (Throwable var336) {
            boolean var357 = false;
            return var2.toString();
         }
      }

      try {
         var0 = isLa;
      } catch (Throwable var335) {
         boolean var358 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("la", 1);
         } catch (Throwable var334) {
            boolean var359 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("la", 0);
         } catch (Throwable var333) {
            boolean var360 = false;
            return var2.toString();
         }
      }

      try {
         var0 = UMMemoryMonitor.get().isEnable();
      } catch (Throwable var332) {
         boolean var361 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("mem", 1);
         } catch (Throwable var331) {
            boolean var362 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("mem", 0);
         } catch (Throwable var330) {
            boolean var363 = false;
            return var2.toString();
         }
      }

      try {
         var0 = isNet;
      } catch (Throwable var329) {
         boolean var364 = false;
         return var2.toString();
      }

      if (var0) {
         try {
            var2.put("net", 1);
         } catch (Throwable var327) {
            boolean var365 = false;
            return var2.toString();
         }
      } else {
         try {
            var2.put("net", 0);
         } catch (Throwable var328) {
            boolean var366 = false;
            return var2.toString();
         }
      }

      return var2.toString();
   }

   private static String getUMID(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/umcrash/UMCrash
      // 02: astore 4
      // 04: aload 4
      // 06: monitorenter
      // 07: aconst_null
      // 08: astore 3
      // 09: aload 0
      // 0a: ifnonnull 12
      // 0d: aload 4
      // 0f: monitorexit
      // 10: aconst_null
      // 11: areturn
      // 12: ldc_w "com.umeng.commonsdk.UMConfigure"
      // 15: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 18: astore 2
      // 19: goto 23
      // 1c: astore 0
      // 1d: goto 63
      // 20: astore 1
      // 21: aconst_null
      // 22: astore 2
      // 23: aload 3
      // 24: astore 1
      // 25: aload 2
      // 26: ifnull 68
      // 29: aload 2
      // 2a: ldc_w "getUMIDString"
      // 2d: bipush 1
      // 2e: anewarray 431
      // 31: dup
      // 32: bipush 0
      // 33: ldc_w android/content/Context
      // 36: aastore
      // 37: invokevirtual java/lang/Class.getMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 3a: astore 2
      // 3b: goto 41
      // 3e: astore 1
      // 3f: aconst_null
      // 40: astore 2
      // 41: aload 3
      // 42: astore 1
      // 43: aload 2
      // 44: ifnull 68
      // 47: aload 2
      // 48: aconst_null
      // 49: bipush 1
      // 4a: anewarray 4
      // 4d: dup
      // 4e: bipush 0
      // 4f: aload 0
      // 50: aastore
      // 51: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 54: astore 0
      // 55: aload 3
      // 56: astore 1
      // 57: aload 0
      // 58: ifnull 68
      // 5b: aload 0
      // 5c: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 5f: astore 1
      // 60: goto 68
      // 63: aload 4
      // 65: monitorexit
      // 66: aload 0
      // 67: athrow
      // 68: aload 4
      // 6a: monitorexit
      // 6b: aload 1
      // 6c: areturn
      // 6d: astore 0
      // 6e: aload 3
      // 6f: astore 1
      // 70: goto 68
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void init(Context var0, String var1, String var2) {
      if (var0 != null && var1 != null) {
         mContext = var0;
         SharedPreferences var5 = SharedPreferencesUtils.getSharedPreferences(var0, "itconfig");

         label9912: {
            CrashApi var2009;
            try {
               Bundle var6 = new Bundle();
               var6.putBoolean("mDebug", isDebug);
               var6.putBoolean("mEncryptLog", isEncrypt);
               var6.putBoolean("mZipLog", isZip);
               var6.putBoolean("enableJavaLog", enableJavaLog);
               var6.putBoolean("enableNativeLog", enableNativeLog);
               var6.putBoolean("enableANRLog", enableANRLog);
               var6.putBoolean("enableUnexpLog", false);
               var6.putBoolean("mIsInternational", isIntl);
               boolean var4 = isDebug;
               UMCrash.CrashClientImpl var7 = new UMCrash.CrashClientImpl();
               var2009 = CrashApi.createInstanceEx(var0, var1, var4, var6, var7);
            } catch (Throwable var1976) {
               boolean var10001 = false;
               break label9912;
            }

            label9902:
            if (var2009 != null) {
               try {
                  var2009.addHeaderInfo("um_app_key", var1);
                  var2009.addHeaderInfo("um_app_channel", var2);
                  var2009.addHeaderInfo("um_os", "android");
                  var2009.addHeaderInfo("um_crash_sdk_version", crashSdkVersion);
                  var2009.addHeaderInfo("um_umid_header", getUMID(var0));
               } catch (Throwable var1975) {
                  boolean var2023 = false;
                  break label9902;
               }

               label9914: {
                  label9915: {
                     String[] var2010;
                     try {
                        var2010 = UMCrashUtils.getActiveUser(var0);
                     } catch (Throwable var1988) {
                        boolean var2024 = false;
                        break label9915;
                     }

                     if (var2010 == null) {
                        break label9914;
                     }

                     label9894:
                     try {
                        if (var2010.length == 2) {
                           var2009.addHeaderInfo("um_app_puid", var2010[1]);
                           var2009.addHeaderInfo("um_app_provider", var2010[0]);
                        }
                        break label9914;
                     } catch (Throwable var1987) {
                        boolean var2025 = false;
                        break label9894;
                     }
                  }

                  try {
                     var2009.addHeaderInfo("um_app_puid", "");
                     var2009.addHeaderInfo("um_app_provider", "");
                  } catch (Throwable var1974) {
                     boolean var2026 = false;
                     break label9902;
                  }
               }

               try {
                  var2009.addHeaderInfo("um_app_carrier", UMCrashUtils.getNetworkOperatorName(var0));
                  if (!TextUtils.isEmpty(userBver)) {
                     var2009.addHeaderInfo("um_bver", userBver);
                  }
               } catch (Throwable var1973) {
                  boolean var2027 = false;
                  break label9902;
               }

               try {
                  if (!TextUtils.isEmpty(userBsver)) {
                     var2009.addHeaderInfo("um_bsver", userBsver);
                  }
               } catch (Throwable var1972) {
                  boolean var2028 = false;
                  break label9902;
               }

               try {
                  if (!TextUtils.isEmpty(userBesrial)) {
                     var2009.addHeaderInfo("um_bserial", userBesrial);
                  }
               } catch (Throwable var1971) {
                  boolean var2029 = false;
                  break label9902;
               }

               label9916: {
                  Throwable var10000;
                  label9917: {
                     boolean var2006;
                     String[] var2011;
                     try {
                        var2011 = NetworkUtil.getNetworkAccessMode(var0);
                        var2006 = "Wi-Fi".equals(var2011[0]);
                     } catch (Throwable var1986) {
                        var10000 = var1986;
                        boolean var2030 = false;
                        break label9917;
                     }

                     if (var2006) {
                        try {
                           var2009.addHeaderInfo("um_access", "wifi");
                        } catch (Throwable var1984) {
                           var10000 = var1984;
                           boolean var2031 = false;
                           break label9917;
                        }
                     } else {
                        label9881: {
                           try {
                              if ("2G/3G".equals(var2011[0])) {
                                 var2009.addHeaderInfo("um_access", "2G/3G");
                                 break label9881;
                              }
                           } catch (Throwable var1985) {
                              var10000 = var1985;
                              boolean var2032 = false;
                              break label9917;
                           }

                           try {
                              var2009.addHeaderInfo("um_access", "unknow");
                           } catch (Throwable var1983) {
                              var10000 = var1983;
                              boolean var2033 = false;
                              break label9917;
                           }
                        }
                     }

                     try {
                        if (!"".equals(var2011[1])) {
                           var2009.addHeaderInfo("um_access_subtype", var2011[1]);
                        }
                     } catch (Throwable var1982) {
                        var10000 = var1982;
                        boolean var2034 = false;
                        break label9917;
                     }

                     label9867:
                     try {
                        int var3 = NetworkUtil.getNetworkTypeUmeng(var0);
                        StringBuilder var2013 = new StringBuilder();
                        var2013.append("");
                        var2013.append(var3);
                        var2009.addHeaderInfo("um_network_type", var2013.toString());
                        break label9916;
                     } catch (Throwable var1981) {
                        var10000 = var1981;
                        boolean var2035 = false;
                        break label9867;
                     }
                  }

                  Throwable var2012 = var10000;

                  try {
                     var2012.printStackTrace();
                  } catch (Throwable var1970) {
                     boolean var2036 = false;
                     break label9902;
                  }
               }

               label9918: {
                  Throwable var2016;
                  label9859: {
                     boolean var2007;
                     try {
                        var2007 = UMCrashUtils.isHarmony(var0);
                     } catch (Throwable var1980) {
                        var2016 = var1980;
                        boolean var2037 = false;
                        break label9859;
                     }

                     if (var2007) {
                        label9853:
                        try {
                           var2009.addHeaderInfo("others_OS", "harmony");
                        } catch (Throwable var1978) {
                           var2016 = var1978;
                           boolean var2038 = false;
                           break label9853;
                        }
                     } else {
                        label9855:
                        try {
                           var2009.addHeaderInfo("others_OS", "Android");
                        } catch (Throwable var1979) {
                           var2016 = var1979;
                           boolean var2039 = false;
                           break label9855;
                        }
                     }
                     break label9918;
                  }

                  Throwable var2014 = var2016;

                  try {
                     var2014.printStackTrace();
                  } catch (Throwable var1969) {
                     boolean var2040 = false;
                     break label9902;
                  }
               }

               try {
                  if (var0 instanceof Application) {
                     Application var8 = (Application)var0;
                     ActivityLifecycleCallbacks var2015 = new ActivityLifecycleCallbacks(var1, var5) {
                        final String val$appkey;
                        final SharedPreferences val$sharedPreferences;

                        {
                           this.val$appkey = var1;
                           this.val$sharedPreferences = var2;
                        }

                        public void onActivityCreated(Activity var1, Bundle var2) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onCreated");
                           if (UMCrash.index == 0) {
                              Intent var9 = var1.getIntent();
                              if (var9 != null) {
                                 Uri var10 = var9.getData();
                                 if (var10 != null) {
                                    String var12 = var10.getScheme();
                                    if (var12 != null && !var12.isEmpty()) {
                                       StringBuilder var7 = new StringBuilder();
                                       var7.append("um.");
                                       var7.append(this.val$appkey);
                                       if (var12.contains(var7.toString())) {
                                          Set var13 = var10.getQueryParameterNames();
                                          if (var13.contains("apm_debugkey") && var13.contains("apm_sendaging")) {
                                             String var14 = var10.getQueryParameter("apm_debugkey");
                                             String var11 = var10.getQueryParameter("apm_sendaging");

                                             long var3;
                                             try {
                                                var3 = Long.parseLong(var11);
                                             } catch (NumberFormatException var8) {
                                                var3 = 0L;
                                             }

                                             if (var3 < 0L) {
                                                this.val$sharedPreferences.edit().clear().apply();
                                                IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
                                             } else {
                                                long var5 = var3;
                                                if (var3 > 6L) {
                                                   var5 = 6L;
                                                }

                                                this.val$sharedPreferences.edit().putString("debugkey", var14).apply();
                                                this.val$sharedPreferences
                                                   .edit()
                                                   .putLong("timestamp", System.currentTimeMillis() + var5 * 60L * 60L * 1000L)
                                                   .apply();
                                                UMCrashUtils.setIntegrationTesingParams(var14);
                                                IntegrationTestingUtil.setIntegrationTestingInPeriod(true);
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        public void onActivityDestroyed(Activity var1) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onDestroyed");
                        }

                        public void onActivityPaused(Activity var1) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onPaused");
                           UMCrash.index--;
                        }

                        public void onActivityResumed(Activity var1) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onResumed");
                           UMMemoryMonitor.get().onActivityResumed(var1);
                           UMCrash.index++;
                        }

                        public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
                        }

                        public void onActivityStarted(Activity var1) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onStarted");
                           UMMemoryMonitor.get().onActivityStarted(var1);
                        }

                        public void onActivityStopped(Activity var1) {
                           UMCrash.saveActivityState(var1.getLocalClassName(), "onStopped");
                           UMMemoryMonitor.get().onActivityStopped(var1);
                        }
                     };
                     var8.registerActivityLifecycleCallbacks(var2015);
                     var2009.registerInfoCallback("um_umid", 1048593);
                     var2009.registerInfoCallback("um_action_log", 1048593);
                     break label9902;
                  }
               } catch (Throwable var1977) {
                  boolean var2041 = false;
                  break label9902;
               }

               label9828:
               try {
                  Log.e(TAG, "context not instanceof application.");
               } catch (Throwable var1967) {
                  boolean var2042 = false;
                  break label9828;
               }
            } else {
               label9830:
               try {
                  Log.e(TAG, "create CrashAPI is null.");
               } catch (Throwable var1968) {
                  boolean var2022 = false;
                  break label9830;
               }
            }
         }

         label9818:
         try {
            initReporter(var0, var1, var2);
         } catch (Throwable var1966) {
            var1966.printStackTrace();
            break label9818;
         }

         label9815: {
            Throwable var2017;
            label9814: {
               try {
                  var1 = var5.getString("debugkey", "");
                  if (var5.getLong("timestamp", 0L) - System.currentTimeMillis() >= 0L && !TextUtils.isEmpty(var1)) {
                     IntegrationTestingUtil.setIntegrationTestingInPeriod(true);
                     UMCrashUtils.setIntegrationTesingParams(var1);
                     break label9815;
                  }
               } catch (Throwable var1965) {
                  var2017 = var1965;
                  boolean var2043 = false;
                  break label9814;
               }

               label9811:
               try {
                  var5.edit().clear().apply();
                  IntegrationTestingUtil.setIntegrationTestingInPeriod(false);
                  break label9815;
               } catch (Throwable var1964) {
                  var2017 = var1964;
                  boolean var2044 = false;
                  break label9811;
               }
            }

            Throwable var1992 = var2017;
            var1992.printStackTrace();
         }

         label9803: {
            Throwable var2018;
            label9802: {
               try {
                  if (enablePaLog) {
                     Context var1994 = var0.getApplicationContext();
                     IEfsReporter var2008 = new IEfsReporter() {
                        public EfsReporter getReporter() {
                           return UMCrash.sReporter;
                        }
                     };
                     Builder var2002 = new Builder(var1994, var2008);
                     var2002.packageLevel(PackageLevel.RELEASE);
                     PAFactory var1995 = var2002.build();
                     var1995.getPaInstance().start();
                     isPA = var1995.getConfigManager().enableTracer();
                     break label9803;
                  }
               } catch (Throwable var1963) {
                  var2018 = var1963;
                  boolean var2045 = false;
                  break label9802;
               }

               label9796:
               try {
                  if (isDebug) {
                     Log.e(TAG, "enablePaLog is false");
                  }
                  break label9803;
               } catch (Throwable var1962) {
                  var2018 = var1962;
                  boolean var2046 = false;
                  break label9796;
               }
            }

            Throwable var1993 = var2018;
            var1993.printStackTrace();
         }

         label9792: {
            Throwable var2019;
            label9919: {
               label9790: {
                  try {
                     if (enableLaunchLog) {
                        LaunchManager.init(var0, sReporter);
                        break label9790;
                     }
                  } catch (Throwable var1961) {
                     var2019 = var1961;
                     boolean var2047 = false;
                     break label9919;
                  }

                  try {
                     if (isDebug) {
                        Log.e(TAG, "enableLaunchLog is false");
                     }
                     break label9792;
                  } catch (Throwable var1960) {
                     var2019 = var1960;
                     boolean var2048 = false;
                     break label9919;
                  }
               }

               try {
                  if (LaunchManager.getLaunchConfigManager() != null) {
                     isLa = LaunchManager.getLaunchConfigManager().enableTracer();
                  }
               } catch (Throwable var1959) {
                  Throwable var1996 = var1959;

                  label9777:
                  try {
                     var1996.printStackTrace();
                     break label9777;
                  } catch (Throwable var1958) {
                     var2019 = var1958;
                     boolean var2049 = false;
                     break label9919;
                  }
               }

               try {
                  var1 = UMUtils.getUMId(var0);
               } catch (Throwable var1957) {
                  var2019 = var1957;
                  boolean var2050 = false;
                  break label9919;
               }

               if (var1 != null) {
                  try {
                     if (!TextUtils.isEmpty(var1)) {
                        break label9792;
                     }
                  } catch (Throwable var1956) {
                     var2019 = var1956;
                     boolean var2051 = false;
                     break label9919;
                  }
               }

               try {
                  if (isDebug) {
                     Log.i(TAG, "begin register common callback.  key is umid.");
                  }
               } catch (Throwable var1955) {
                  var2019 = var1955;
                  boolean var2052 = false;
                  break label9919;
               }

               label9765:
               try {
                  ImprintHandler var2003 = ImprintHandler.getImprintService(var0);
                  UMImprintChangeCallback var1999 = new UMImprintChangeCallback(var0) {
                     final Context val$context;

                     {
                        this.val$context = var1;
                     }

                     // $VF: Could not inline inconsistent finally blocks
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     @Override
                     public void onImprintValueChanged(String var1, String var2) {
                        if (UMCrash.isDebug) {
                           String var4 = UMCrash.TAG;
                           StringBuilder var3 = new StringBuilder();
                           var3.append("common callback.  key is ");
                           var3.append(var1);
                           var3.append("; value is ");
                           var3.append(var2);
                           Log.i(var4, var3.toString());
                        }

                        try {
                           if ("umid".equals(var1)) {
                              LaunchManager.sendLaunchCache(this.val$context, var2);
                              ImprintHandler.getImprintService(this.val$context).unregistImprintCallback("umid", this);
                           }
                        } catch (Throwable var6) {
                           var6.printStackTrace();
                           return;
                        }
                     }
                  };
                  var2003.registImprintCallback("umid", var1999);
                  break label9792;
               } catch (Throwable var1954) {
                  var2019 = var1954;
                  boolean var2053 = false;
                  break label9765;
               }
            }

            Throwable var1998 = var2019;
            var1998.printStackTrace();
         }

         label9757: {
            Throwable var2020;
            label9756: {
               try {
                  if (enableMemLog) {
                     UMMemoryMonitor.get().start(var0, sReporter);
                     break label9757;
                  }
               } catch (Throwable var1953) {
                  var2020 = var1953;
                  boolean var2054 = false;
                  break label9756;
               }

               label9750:
               try {
                  if (isDebug) {
                     Log.e(TAG, "enableMemLog is false");
                  }
                  break label9757;
               } catch (Throwable var1952) {
                  var2020 = var1952;
                  boolean var2055 = false;
                  break label9750;
               }
            }

            Throwable var2000 = var2020;
            var2000.printStackTrace();
         }

         Throwable var2021;
         label9929: {
            int var2005;
            try {
               var2005 = UMCrashUtils.getInnerConfig(var0.getApplicationContext(), "apm_net_state", -1);
               if (isDebug) {
                  var1 = TAG;
                  StringBuilder var2004 = new StringBuilder();
                  var2004.append("inner config : net rate is ");
                  var2004.append(var2005);
                  Log.i(var1, var2004.toString());
               }
            } catch (Throwable var1951) {
               var2021 = var1951;
               boolean var2056 = false;
               break label9929;
            }

            if (var2005 == 0) {
               try {
                  if (isDebug) {
                     Log.i(TAG, "inner config : net close.");
                     return;
                  }
               } catch (Throwable var1946) {
                  var2021 = var1946;
                  boolean var2057 = false;
                  break label9929;
               }
            } else {
               if (var2005 != 100) {
                  return;
               }

               try {
                  if (isDebug) {
                     Log.i(TAG, "inner config : net open.");
                  }
               } catch (Throwable var1950) {
                  var2021 = var1950;
                  boolean var2058 = false;
                  break label9929;
               }

               label9736: {
                  try {
                     if (enableNetLog) {
                        NetManager.init(var0, sReporter);
                        break label9736;
                     }
                  } catch (Throwable var1949) {
                     var2021 = var1949;
                     boolean var2059 = false;
                     break label9929;
                  }

                  try {
                     if (isDebug) {
                        Log.e(TAG, "enableNetLog is false");
                     }

                     return;
                  } catch (Throwable var1948) {
                     var2021 = var1948;
                     boolean var2060 = false;
                     break label9929;
                  }
               }

               try {
                  if (NetManager.getNetConfigManager() != null) {
                     isNet = NetManager.getNetConfigManager().enableTracer();
                     return;
                  }
               } catch (Throwable var1947) {
                  Throwable var1989 = var1947;

                  try {
                     var1989.printStackTrace();
                     return;
                  } catch (Throwable var1945) {
                     var2021 = var1945;
                     boolean var2061 = false;
                     break label9929;
                  }
               }
            }

            return;
         }

         Throwable var1990 = var2021;
         var1990.printStackTrace();
      } else {
         Log.e(TAG, "context is null or appkey is null, init failed.");
      }
   }

   public static void initConfig(Bundle var0) {
      if (var0 != null) {
         if (var0.getBoolean("enableJavaLog", true)) {
            enableJavaLog = true;
         } else {
            enableJavaLog = false;
         }

         if (var0.getBoolean("enableNativeLog", true)) {
            enableNativeLog = true;
         } else {
            enableNativeLog = false;
         }

         if (var0.getBoolean("enableANRLog", true)) {
            enableANRLog = true;
         } else {
            enableANRLog = false;
         }

         if (var0.getBoolean("enablePaLog", true)) {
            enablePaLog = true;
         } else {
            enablePaLog = false;
         }

         if (var0.getBoolean("enableLaunchLog", true)) {
            enableLaunchLog = true;
         } else {
            enableLaunchLog = false;
         }

         if (var0.getBoolean("enableMemLog", true)) {
            enableMemLog = true;
         } else {
            enableMemLog = false;
         }

         if (var0.getBoolean("enableNetLog", true)) {
            enableNetLog = true;
         } else {
            enableNetLog = false;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void initReporter(Context var0, String var1, String var2) {
      HashMap var4 = new HashMap(1);
      var4.put("um_umid_header", getUMID(var0));
      var4.put("um_app_channel", var2);
      var4.put("um_app_carrier", UMCrashUtils.getNetworkOperatorName(var0));
      var4.put("um_os", "android");
      var4.put("um_crash_sdk_version", crashSdkVersion);

      label299: {
         label303: {
            try {
               var2 = UMCrashUtils.getActiveUser(var0);
            } catch (Throwable var46) {
               boolean var10001 = false;
               break label303;
            }

            if (var2 == null) {
               break label299;
            }

            label294:
            try {
               if (var2.length == 2) {
                  var4.put("um_app_puid", var2[1]);
                  var4.put("um_app_provider", var2[0]);
               }
               break label299;
            } catch (Throwable var45) {
               boolean var52 = false;
               break label294;
            }
         }

         var4.put("um_app_puid", "");
         var4.put("um_app_provider", "");
      }

      if (!TextUtils.isEmpty(userBver)) {
         var4.put("um_bver", userBver);
      }

      if (!TextUtils.isEmpty(userBsver)) {
         var4.put("um_bsver", userBsver);
      }

      if (!TextUtils.isEmpty(userBesrial)) {
         var4.put("um_bserial", userBesrial);
      }

      label284: {
         Throwable var10000;
         label283: {
            boolean var3;
            try {
               var3 = UMCrashUtils.isHarmony(var0);
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var53 = false;
               break label283;
            }

            if (var3) {
               label277:
               try {
                  var4.put("others_OS", "harmony");
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var54 = false;
                  break label277;
               }
            } else {
               label279:
               try {
                  var4.put("others_OS", "Android");
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var55 = false;
                  break label279;
               }
            }
            break label284;
         }

         Throwable var50 = var10000;
         var50.printStackTrace();
      }

      EfsReporter var47 = new com.efs.sdk.base.EfsReporter.Builder(var0.getApplicationContext(), var1, "NEej8y@anWa*8hep")
         .debug(isDebug)
         .efsDirRootName("UApm")
         .printLogDetail(isDebug)
         .intl(isIntl)
         .enableWaStat(false)
         .build();
      sReporter = var47;
      var47.addPublicParams(var4);

      try {
         EfsReporter var51 = sReporter;
         IConfigCallback var48 = new IConfigCallback(var0) {
            final Context val$context;

            {
               this.val$context = var1;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            public void onChange(Map<String, Object> var1) {
               Throwable var10000;
               label95: {
                  Object var2;
                  try {
                     var2 = var1.get("apm_net_state");
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label95;
                  }

                  if (var2 == null) {
                     return;
                  }

                  try {
                     if (UMCrash.isDebug) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append("callback net rate is ");
                        var15.append(var2.toString());
                        Log.i("efs.config", var15.toString());
                     }
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var17 = false;
                     break label95;
                  }

                  label85:
                  try {
                     UMCrashUtils.saveInnerConfig(this.val$context.getApplicationContext(), "apm_net_state", var2);
                     return;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break label85;
                  }
               }

               Throwable var16 = var10000;
               var16.printStackTrace();
            }
         };
         var51.getAllSdkConfig(new String[]{"apm_net_state"}, var48);
      } catch (Throwable var41) {
         var41.printStackTrace();
         return;
      }
   }

   public static void registerUMCrashCallback(UMCrashCallback var0) {
      if (var0 != null) {
         mUMCrashCallback = var0;
         if (CrashApi.getInstance() != null) {
            CrashApi.getInstance().registerInfoCallback("um_user_string", 1048593);
         } else {
            Log.e(TAG, "callback error, instance is null.");
         }
      } else {
         Log.e(TAG, "callback error.");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void saveActivityState(String var0, String var1) {
      ArrayList var2;
      try {
         var2 = mArrayList;
      } catch (Throwable var15) {
         boolean var10001 = false;
         return;
      }

      if (var2 != null) {
         try {
            if (var2.size() >= 20) {
               mArrayList.remove(0);
            }
         } catch (Throwable var14) {
            boolean var17 = false;
            return;
         }

         try {
            var2 = mArrayList;
            StringBuilder var3 = new StringBuilder();
            var3.append(var0);
            var3.append("-");
            var3.append(System.currentTimeMillis());
            var3.append("-");
            var3.append(var1);
            var2.add(var3.toString());
         } catch (Throwable var13) {
            boolean var18 = false;
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setAppVersion(String var0, String var1, String var2) {
      Throwable var10000;
      label3507: {
         label3503: {
            label3508: {
               try {
                  if (TextUtils.isEmpty(var0)) {
                     break label3508;
                  }
               } catch (Throwable var705) {
                  var10000 = var705;
                  boolean var10001 = false;
                  break label3507;
               }

               String var3 = var0;

               try {
                  if (var0.trim().getBytes().length > 128) {
                     var3 = UMCrashUtils.splitByByte(var0, 128);
                  }
               } catch (Throwable var704) {
                  var10000 = var704;
                  boolean var712 = false;
                  break label3507;
               }

               try {
                  userBver = var3;
                  break label3503;
               } catch (Throwable var703) {
                  var10000 = var703;
                  boolean var713 = false;
                  break label3507;
               }
            }

            try {
               if (isDebug) {
                  Log.e(TAG, "version is null or empty !");
               }
            } catch (Throwable var702) {
               var10000 = var702;
               boolean var714 = false;
               break label3507;
            }
         }

         label3485: {
            label3509: {
               try {
                  if (TextUtils.isEmpty(var1)) {
                     break label3509;
                  }
               } catch (Throwable var701) {
                  var10000 = var701;
                  boolean var715 = false;
                  break label3507;
               }

               var0 = var1;

               try {
                  if (var1.trim().getBytes().length > 128) {
                     var0 = UMCrashUtils.splitByByte(var1, 128);
                  }
               } catch (Throwable var700) {
                  var10000 = var700;
                  boolean var716 = false;
                  break label3507;
               }

               try {
                  userBsver = var0;
                  break label3485;
               } catch (Throwable var699) {
                  var10000 = var699;
                  boolean var717 = false;
                  break label3507;
               }
            }

            try {
               if (isDebug) {
                  Log.e(TAG, "sub version is null or empty !");
               }
            } catch (Throwable var698) {
               var10000 = var698;
               boolean var718 = false;
               break label3507;
            }
         }

         label3468: {
            label3510: {
               try {
                  if (TextUtils.isEmpty(var2)) {
                     break label3510;
                  }
               } catch (Throwable var697) {
                  var10000 = var697;
                  boolean var719 = false;
                  break label3507;
               }

               var0 = var2;

               try {
                  if (var2.trim().getBytes().length > 128) {
                     var0 = UMCrashUtils.splitByByte(var2, 128);
                  }
               } catch (Throwable var696) {
                  var10000 = var696;
                  boolean var720 = false;
                  break label3507;
               }

               try {
                  userBesrial = var0;
                  break label3468;
               } catch (Throwable var695) {
                  var10000 = var695;
                  boolean var721 = false;
                  break label3507;
               }
            }

            try {
               if (isDebug) {
                  Log.e(TAG, "build id is null or empty !");
               }
            } catch (Throwable var694) {
               var10000 = var694;
               boolean var722 = false;
               break label3507;
            }
         }

         try {
            var708 = CrashApi.getInstance();
         } catch (Throwable var693) {
            var10000 = var693;
            boolean var723 = false;
            break label3507;
         }

         if (var708 != null) {
            try {
               if (!TextUtils.isEmpty(userBver)) {
                  var708.addHeaderInfo("um_bver", userBver);
               }
            } catch (Throwable var692) {
               var10000 = var692;
               boolean var724 = false;
               break label3507;
            }

            try {
               if (!TextUtils.isEmpty(userBsver)) {
                  var708.addHeaderInfo("um_bsver", userBsver);
               }
            } catch (Throwable var690) {
               var10000 = var690;
               boolean var725 = false;
               break label3507;
            }

            try {
               if (!TextUtils.isEmpty(userBesrial)) {
                  var708.addHeaderInfo("um_bserial", userBesrial);
               }
            } catch (Throwable var691) {
               var10000 = var691;
               boolean var726 = false;
               break label3507;
            }
         } else {
            try {
               if (isDebug) {
                  Log.e(TAG, "set app version. crashApi is null");
               }
            } catch (Throwable var689) {
               var10000 = var689;
               boolean var727 = false;
               break label3507;
            }
         }

         try {
            var711 = new HashMap(1);
            if (!TextUtils.isEmpty(userBver)) {
               var711.put("um_bver", userBver);
            }
         } catch (Throwable var688) {
            var10000 = var688;
            boolean var728 = false;
            break label3507;
         }

         try {
            if (!TextUtils.isEmpty(userBsver)) {
               var711.put("um_bsver", userBsver);
            }
         } catch (Throwable var687) {
            var10000 = var687;
            boolean var729 = false;
            break label3507;
         }

         try {
            if (!TextUtils.isEmpty(userBesrial)) {
               var711.put("um_bserial", userBesrial);
            }
         } catch (Throwable var686) {
            var10000 = var686;
            boolean var730 = false;
            break label3507;
         }

         try {
            var709 = sReporter;
         } catch (Throwable var685) {
            var10000 = var685;
            boolean var731 = false;
            break label3507;
         }

         if (var709 != null) {
            try {
               var709.addPublicParams(var711);
            } catch (Throwable var684) {
               var10000 = var684;
               boolean var732 = false;
               break label3507;
            }
         } else {
            try {
               if (isDebug) {
                  Log.e(TAG, "set app version.  sReporter is null");
               }
            } catch (Throwable var683) {
               var10000 = var683;
               boolean var733 = false;
               break label3507;
            }
         }

         try {
            if (!TextUtils.isEmpty(userBver)) {
               UMCrashUtils.setCommonTag("um_bver", userBver);
            }
         } catch (Throwable var682) {
            var10000 = var682;
            boolean var734 = false;
            break label3507;
         }

         try {
            if (!TextUtils.isEmpty(userBsver)) {
               UMCrashUtils.setCommonTag("um_bsver", userBsver);
            }
         } catch (Throwable var681) {
            var10000 = var681;
            boolean var735 = false;
            break label3507;
         }

         label3409:
         try {
            if (!TextUtils.isEmpty(userBesrial)) {
               UMCrashUtils.setCommonTag("um_bserial", userBesrial);
            }

            return;
         } catch (Throwable var680) {
            var10000 = var680;
            boolean var736 = false;
            break label3409;
         }
      }

      Throwable var710 = var10000;
      var710.printStackTrace();
   }

   public static void setDebug(boolean var0) {
      isDebug = var0;
      LaunchManager.isDebug = var0;
   }

   private static void useIntlServices(boolean var0) {
      isIntl = var0;
      if (isDebug) {
         String var2 = TAG;
         StringBuilder var1 = new StringBuilder();
         var1.append("useIntlServices is ");
         var1.append(isIntl);
         Log.i(var2, var1.toString());
      }
   }

   private static class CrashClientImpl implements ICrashClient {
      private CrashClientImpl() {
      }

      @Override
      public void onAddCrashStats(String var1, int var2, int var3) {
      }

      @Override
      public File onBeforeUploadLog(File var1) {
         return var1;
      }

      @Override
      public void onClientProcessLogGenerated(String var1, File var2, String var3) {
      }

      @Override
      public void onCrashRestarting(boolean var1) {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public String onGetCallbackInfo(String var1, boolean var2) {
         var2 = "um_action_log".equals(var1);
         String var5 = null;
         Object var6 = null;
         if (var2) {
            String var564 = (String)var6;

            try {
               if (UMCrash.mArrayList == null) {
                  return var564;
               }
            } catch (Throwable var560) {
               boolean var10001 = false;
               return var5;
            }

            var564 = var6;

            try {
               if (UMCrash.mArrayList.size() <= 0) {
                  return (String)var564;
               }
            } catch (Throwable var559) {
               boolean var570 = false;
               return var5;
            }

            JSONObject var7;
            try {
               var7 = new JSONObject;
            } catch (Throwable var558) {
               boolean var571 = false;
               return var5;
            }

            try {
               var7./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var557) {
               boolean var572 = false;
               return var5;
            }

            int var3 = 0;

            try {
               var7.put("source", 0);
            } catch (Throwable var556) {
               boolean var573 = false;
               return var5;
            }

            try {
               var7.put("action_name", "page_view");
            } catch (Throwable var555) {
               boolean var574 = false;
               return var5;
            }

            JSONArray var8;
            try {
               var8 = new JSONArray;
            } catch (Throwable var554) {
               boolean var575 = false;
               return var5;
            }

            try {
               var8./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var552) {
               boolean var576 = false;
               return var5;
            }

            while (true) {
               try {
                  if (var3 >= UMCrash.mArrayList.size()) {
                     break;
                  }
               } catch (Throwable var553) {
                  boolean var577 = false;
                  return var5;
               }

               try {
                  var6 = UMCrash.mArrayList.get(var3);
               } catch (Throwable var551) {
                  boolean var578 = false;
                  return var5;
               }

               if (var6 != null) {
                  try {
                     var565 = new JSONObject;
                  } catch (Throwable var550) {
                     boolean var579 = false;
                     return var5;
                  }

                  try {
                     var565./* $VF: Unable to resugar constructor */<init>();
                  } catch (Throwable var549) {
                     boolean var580 = false;
                     return var5;
                  }

                  try {
                     var565.put("name", var6);
                  } catch (Throwable var548) {
                     boolean var581 = false;
                     return var5;
                  }

                  try {
                     var8.put(var565);
                  } catch (Throwable var547) {
                     boolean var582 = false;
                     return var5;
                  }
               }

               var3++;
            }

            try {
               var7.put("action_parameter", var8);
            } catch (Throwable var546) {
               boolean var583 = false;
               return var5;
            }

            try {
               var5 = var7.toString();
            } catch (Throwable var545) {
               boolean var584 = false;
               return var5;
            }

            var564 = var5;

            try {
               if (!UMCrash.isDebug) {
                  return var564;
               }
            } catch (Throwable var544) {
               boolean var585 = false;
               return var5;
            }

            try {
               var6 = UMCrash.TAG;
            } catch (Throwable var543) {
               boolean var586 = false;
               return var5;
            }

            try {
               var566 = new StringBuilder;
            } catch (Throwable var542) {
               boolean var587 = false;
               return var5;
            }

            try {
               var566./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var541) {
               boolean var588 = false;
               return var5;
            }

            try {
               var566.append("page json is ");
            } catch (Throwable var540) {
               boolean var589 = false;
               return var5;
            }

            try {
               var566.append(var5);
            } catch (Throwable var539) {
               boolean var590 = false;
               return var5;
            }

            try {
               Log.i((String)var6, var566.toString());
               return var5;
            } catch (Throwable var538) {
               boolean var591 = false;
               return var5;
            }
         } else if ("um_umid".equals(var1)) {
            return UMCrash.getUMID(UMCrash.mContext);
         } else if ("um_user_string".equals(var1) && UMCrash.mUMCrashCallback != null) {
            String var4 = UMCrash.mUMCrashCallback.onCallback();
            if (var4 == null) {
               return null;
            } else {
               var1 = var4;
               if (var4.trim().getBytes().length > 256) {
                  var1 = UMCrashUtils.splitByByte(var4, 256);
               }

               return var1;
            }
         } else {
            return null;
         }
      }

      @Override
      public void onLogGenerated(File var1, String var2) {
      }
   }
}

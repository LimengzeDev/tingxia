package com.uc.crashsdk;

import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Build.VERSION;
import com.uc.crashsdk.a.h;
import com.uc.crashsdk.export.CustomInfo;
import com.uc.crashsdk.export.VersionInfo;
import java.io.File;
import java.lang.reflect.Field;
import java.util.zip.ZipFile;

public class g {
   public static RuntimeException a;
   public static RuntimeException b;
   static final boolean c = true;
   private static CustomInfo d;
   private static VersionInfo e;
   private static final Object f = new Object();
   private static String g;
   private static String h;
   private static String i;
   private static String j;
   private static final Object k = new Object();

   static long A() {
      return d.mMaxUploadBytesPerDay;
   }

   static int B() {
      return d.mMaxUploadBuiltinLogCountPerDay;
   }

   static int C() {
      return d.mMaxUploadCustomLogCountPerDay;
   }

   static int D() {
      return d.mMaxCustomLogCountPerTypePerDay;
   }

   static int E() {
      return d.mInfoUpdateInterval;
   }

   static int F() {
      return d.mInfoSaveFrequency;
   }

   static int G() {
      return d.mReservedJavaFileHandleCount;
   }

   static int H() {
      return d.mFdDumpMinLimit;
   }

   static int I() {
      return d.mThreadsDumpMinLimit;
   }

   static boolean J() {
      return d.mAutoDetectLifeCycle;
   }

   static boolean K() {
      return d.mMonitorBattery;
   }

   static int L() {
      return d.mAnrTraceStrategy;
   }

   public static boolean M() {
      CustomInfo var0 = d;
      return var0 == null || var0.mDebug;
   }

   static boolean N() {
      CustomInfo var0 = d;
      return var0 == null || var0.mPrintStackInfos;
   }

   public static boolean O() {
      return d.mEnableStatReport;
   }

   public static boolean P() {
      return d.mIsInternational;
   }

   public static boolean Q() {
      return d.mAddPvForNewDay;
   }

   public static String R() {
      return com.uc.crashsdk.a.g.a(e.mVersion) ? com.uc.crashsdk.a.a() : a(e.mVersion);
   }

   public static String S() {
      return com.uc.crashsdk.a.g.a(e.mSubVersion) ? "release" : e.mSubVersion;
   }

   public static String T() {
      return com.uc.crashsdk.a.g.a(e.mBuildId) ? ab() : a(e.mBuildId);
   }

   public static String U() {
      if (h == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.a.g.b());
         var0.append(File.separatorChar);
         var0.append(d.mTagFilesFolderName);
         var0.append(File.separatorChar);
         h = var0.toString();
      }

      return h;
   }

   static String V() {
      if (i == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.a.g.b());
         var0.append(File.separatorChar);
         var0.append(d.mCrashLogsFolderName);
         var0.append(File.separatorChar);
         i = var0.toString();
      }

      return i;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String W() {
      if (j == null) {
         if (!com.uc.crashsdk.a.g.a(d.mLogsBackupPathName)) {
            String var1 = d.mLogsBackupPathName.trim();
            String var0 = var1;
            if (!var1.endsWith(File.separator)) {
               StringBuilder var4 = new StringBuilder();
               var4.append(var1);
               var4.append(File.separator);
               var0 = var4.toString();
            }

            j = var0;
         } else {
            String var5;
            label38: {
               if (!com.uc.crashsdk.b.L()) {
                  label36:
                  try {
                     var5 = Environment.getExternalStorageDirectory().getPath();
                     break label38;
                  } catch (Throwable var3) {
                     com.uc.crashsdk.a.g.a(var3);
                     break label36;
                  }
               }

               var5 = "/sdcard";
            }

            StringBuilder var6 = new StringBuilder();
            var6.append(var5);
            var6.append(File.separatorChar);
            var6.append(d.mCrashLogsFolderName);
            var6.append(File.separatorChar);
            j = var6.toString();
         }
      }

      return j;
   }

   public static boolean X() {
      return d.mEnableCrpStat;
   }

   public static boolean Y() {
      return d.mEnableStatToWPKDirect;
   }

   public static String Z() {
      return d.mUserId;
   }

   public static CustomInfo a(CustomInfo var0, Bundle var1) {
      CustomInfo var4 = var0;
      if (var0 == null) {
         var0 = d;
         if (var0 == null) {
            var4 = new CustomInfo();
         } else {
            var4 = new CustomInfo(var0);
         }
      }

      Field[] var8 = var4.getClass().getFields();

      for (String var6 : var1.keySet()) {
         for (Field var5 : var8) {
            if (var5.getName().equals(var6)) {
               Object var11 = var1.get(var6);

               try {
                  var5.set(var4, var11);
               } catch (Exception var9) {
                  com.uc.crashsdk.a.g.a(var9);
                  StringBuilder var13 = new StringBuilder("Field ");
                  var13.append(var6);
                  var13.append(" must be a ");
                  var13.append(var5.getType().getName());
                  var13.append(", but give a ");
                  if (var11 != null) {
                     var11 = var11.getClass().getName();
                  } else {
                     var11 = "(null)";
                  }

                  var13.append((String)var11);
                  throw new IllegalArgumentException(var13.toString());
               }
            }
         }
      }

      return var4;
   }

   public static VersionInfo a(Bundle var0) {
      VersionInfo var1 = e;
      if (var1 == null) {
         var1 = new VersionInfo();
      } else {
         var1 = new VersionInfo(var1);
      }

      String var2 = var0.getString("mVersion");
      if (!com.uc.crashsdk.a.g.a(var2)) {
         var1.mVersion = var2;
      }

      var2 = var0.getString("mSubVersion");
      if (!com.uc.crashsdk.a.g.a(var2)) {
         var1.mSubVersion = var2;
      }

      var2 = var0.getString("mBuildId");
      if (!com.uc.crashsdk.a.g.a(var2)) {
         var1.mBuildId = var2;
      }

      String var3 = var0.getString("crver");
      if (!com.uc.crashsdk.a.g.a(var3)) {
         com.uc.crashsdk.a.b = var3;
         ac();
      }

      return var1;
   }

   private static String a(String var0) {
      String var1 = var0;
      if (var0 != null) {
         var1 = var0;
         if (var0.contains("_")) {
            var1 = var0.replaceAll("_", "-");
         }
      }

      return var1;
   }

   static void a() {
      com.uc.crashsdk.b.y();
      com.uc.crashsdk.b.x();
      if (d.mBackupLogs) {
         File var0 = new File(W());
         if (!var0.exists()) {
            var0.mkdirs();
         }
      }
   }

   public static void a(CustomInfo var0) {
      boolean var1 = c;
      if (!var1 && var0.mTagFilesFolderName == null) {
         throw new AssertionError();
      } else if (!var1 && var0.mCrashLogsFolderName == null) {
         throw new AssertionError();
      } else if (var0.mTagFilesFolderName.equals(var0.mCrashLogsFolderName)) {
         throw new IllegalArgumentException("mTagFilesFolderName and mCrashLogsFolderName can not be set to the same!");
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(CustomInfo var0, VersionInfo var1) {
      CustomInfo var2 = new CustomInfo(var0);
      d = var2;
      c(var2);
      if (!d.mZipLog) {
         StringBuilder var5 = new StringBuilder("initialize set mZipLog to false, info.mZipLog: ");
         var5.append(var0.mZipLog);
         a = new RuntimeException(var5.toString());
      }

      if (d.mEncryptLog) {
         StringBuilder var6 = new StringBuilder("initialize set mEncryptLog to true, info.mEncryptLog: ");
         var6.append(var0.mEncryptLog);
         b = new RuntimeException(var6.toString());
      }

      e = new VersionInfo(var1);
      if (!com.uc.crashsdk.b.L()) {
         try {
            a();
         } catch (Throwable var4) {
            com.uc.crashsdk.a.g.a(var4);
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(VersionInfo var0) {
      Object var1 = f;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            VersionInfo var2 = new VersionInfo(var0);
            e = var2;
            com.uc.crashsdk.e.c();
            if (com.uc.crashsdk.b.d) {
               JNIBridge.set(109, R());
               JNIBridge.set(110, S());
               JNIBridge.set(111, T());
               JNIBridge.set(112, "210916105822");
               JNIBridge.cmd(2);
            }

            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   private static boolean a(String var0, String var1) {
      if (var0 == var1) {
         return true;
      } else {
         return var0 != null && var1 != null ? var0.equals(var1) : false;
      }
   }

   public static String aa() {
      return d.mChannel;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String ab() {
      String var0 = g;
      if (var0 != null) {
         return var0;
      } else {
         Throwable var1;
         label166: {
            try {
               var29 = new ZipFile(com.uc.crashsdk.a.g.c());
            } catch (Throwable var28) {
               var1 = var28;
               var29 = null;
               break label166;
            }

            label163:
            try {
               g = Long.toHexString(var29.getEntry("classes.dex").getCrc());
               StringBuilder var30 = new StringBuilder("version unique build id: ");
               var30.append(g);
               com.uc.crashsdk.a.a.a("crashsdk", var30.toString());
            } finally {
               break label163;
            }
         }

         try {
            g = "";
            com.uc.crashsdk.a.g.a(var1);
         } finally {
            if (var29 != null) {
               label154:
               try {
                  var29.close();
               } finally {
                  break label154;
               }
            }
         }

         return g;
      }
   }

   private static void ac() {
      if (com.uc.crashsdk.b.d) {
         JNIBridge.nativeSet(24, 1L, com.uc.crashsdk.a.b, null);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int b(CustomInfo var0) {
      Object var9;
      Throwable var10000;
      label33990: {
         var9 = k;
         synchronized (var9){} // $VF: monitorenter 
         int var1 = 0;
         if (var0 != null) {
            try {
               c(var0);
               if (d == null) {
                  CustomInfo var10 = new CustomInfo();
                  d = var10;
               }
            } catch (Throwable var4043) {
               var10000 = var4043;
               boolean var10001 = false;
               break label33990;
            }

            boolean var8;
            CustomInfo var4096;
            try {
               var4096 = d;
               var8 = a(var0.mAppId, var4096.mAppId);
            } catch (Throwable var3987) {
               var10000 = var3987;
               boolean var4098 = false;
               break label33990;
            }

            boolean var5 = true;
            byte var2;
            boolean var4045;
            if (!var8) {
               try {
                  var4096.mAppId = var0.mAppId;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(102, var4096.mAppId);
                  }
               } catch (Throwable var4042) {
                  var10000 = var4042;
                  boolean var4099 = false;
                  break label33990;
               }

               var2 = 1;
               var4045 = 1;
            } else {
               var2 = 0;
               var4045 = 0;
            }

            int var3 = var2;

            label33938: {
               try {
                  if (a(var0.mJavaCrashLogFileName, var4096.mJavaCrashLogFileName)) {
                     break label33938;
                  }

                  var4096.mJavaCrashLogFileName = var0.mJavaCrashLogFileName;
               } catch (Throwable var4041) {
                  var10000 = var4041;
                  boolean var4100 = false;
                  break label33990;
               }

               var3 = var2 + 1;
            }

            var2 = var3;
            boolean var4 = (boolean)var4045;

            label33931: {
               try {
                  if (a(var0.mNativeCrashLogFileName, var4096.mNativeCrashLogFileName)) {
                     break label33931;
                  }

                  var4096.mNativeCrashLogFileName = var0.mNativeCrashLogFileName;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(100, var4096.mNativeCrashLogFileName);
                  }
               } catch (Throwable var4040) {
                  var10000 = var4040;
                  boolean var4101 = false;
                  break label33990;
               }

               var2 = var3 + 1;
               var4 = true;
            }

            var4045 = var2;

            label33921: {
               try {
                  if (a(var0.mUnexpCrashLogFileName, var4096.mUnexpCrashLogFileName)) {
                     break label33921;
                  }

                  var4096.mUnexpCrashLogFileName = var0.mUnexpCrashLogFileName;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(101, var4096.mUnexpCrashLogFileName);
                  }
               } catch (Throwable var4039) {
                  var10000 = var4039;
                  boolean var4102 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
               var4 = true;
            }

            if (var4) {
               try {
                  com.uc.crashsdk.e.c();
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.cmd(2);
                  }
               } catch (Throwable var3986) {
                  var10000 = var3986;
                  boolean var4103 = false;
                  break label33990;
               }
            }

            var2 = var4045;

            label33909: {
               try {
                  if (var4096.mPrintStackInfos == var0.mPrintStackInfos) {
                     break label33909;
                  }

                  var4096.mPrintStackInfos = var0.mPrintStackInfos;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(11, var4096.mPrintStackInfos);
                  }
               } catch (Throwable var4038) {
                  var10000 = var4038;
                  boolean var4104 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33899: {
               try {
                  if (var4096.mDebug == var0.mDebug) {
                     break label33899;
                  }

                  var4096.mDebug = var0.mDebug;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(18, var4096.mDebug);
                  }
               } catch (Throwable var4037) {
                  var10000 = var4037;
                  boolean var4105 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33889: {
               try {
                  if (var4096.mBackupLogs == var0.mBackupLogs) {
                     break label33889;
                  }

                  var4096.mBackupLogs = var0.mBackupLogs;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(12, var4096.mBackupLogs);
                  }
               } catch (Throwable var4036) {
                  var10000 = var4036;
                  boolean var4106 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var3 = var2;

            label33879: {
               try {
                  if (var4096.mOmitNativeCrash == var0.mOmitNativeCrash) {
                     break label33879;
                  }

                  var4096.mOmitNativeCrash = var0.mOmitNativeCrash;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(21, var4096.mOmitNativeCrash);
                  }
               } catch (Throwable var4035) {
                  var10000 = var4035;
                  boolean var4107 = false;
                  break label33990;
               }

               var3 = var2 + 1;
            }

            var4045 = var3;

            label33965: {
               try {
                  if (var4096.mCrashRestartInterval == var0.mCrashRestartInterval) {
                     break label33965;
                  }

                  var4096.mCrashRestartInterval = var0.mCrashRestartInterval;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(13, (long)var4096.mCrashRestartInterval);
                  }
               } catch (Throwable var4034) {
                  var10000 = var4034;
                  boolean var4108 = false;
                  break label33990;
               }

               try {
                  if (var4096.mCrashRestartInterval >= 0) {
                     com.uc.crashsdk.b.M();
                  }
               } catch (Throwable var4033) {
                  var10000 = var4033;
                  boolean var4109 = false;
                  break label33990;
               }

               var4045 = var3 + 1;
            }

            var2 = var4045;

            label33857: {
               try {
                  if (var4096.mMaxBuiltinLogFilesCount == var0.mMaxBuiltinLogFilesCount) {
                     break label33857;
                  }

                  var4096.mMaxBuiltinLogFilesCount = var0.mMaxBuiltinLogFilesCount;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(14, (long)var4096.mMaxBuiltinLogFilesCount);
                  }
               } catch (Throwable var4032) {
                  var10000 = var4032;
                  boolean var4110 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33847: {
               try {
                  if (var4096.mMaxNativeLogcatLineCount == var0.mMaxNativeLogcatLineCount) {
                     break label33847;
                  }

                  var4096.mMaxNativeLogcatLineCount = var0.mMaxNativeLogcatLineCount;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(15, (long)var4096.mMaxNativeLogcatLineCount);
                  }
               } catch (Throwable var4031) {
                  var10000 = var4031;
                  boolean var4111 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33837: {
               try {
                  if (var4096.mMaxJavaLogcatLineCount == var0.mMaxJavaLogcatLineCount) {
                     break label33837;
                  }

                  var4096.mMaxJavaLogcatLineCount = var0.mMaxJavaLogcatLineCount;
               } catch (Throwable var4030) {
                  var10000 = var4030;
                  boolean var4112 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var3 = var2;

            label33830: {
               try {
                  if (var4096.mMaxUnexpLogcatLineCount == var0.mMaxUnexpLogcatLineCount) {
                     break label33830;
                  }

                  var4096.mMaxUnexpLogcatLineCount = var0.mMaxUnexpLogcatLineCount;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(16, (long)var4096.mMaxUnexpLogcatLineCount);
                  }
               } catch (Throwable var4029) {
                  var10000 = var4029;
                  boolean var4113 = false;
                  break label33990;
               }

               var3 = var2 + 1;
            }

            var4045 = var3;

            label33820: {
               try {
                  if (var4096.mMaxAnrLogcatLineCount == var0.mMaxAnrLogcatLineCount) {
                     break label33820;
                  }

                  var4096.mMaxAnrLogcatLineCount = var0.mMaxAnrLogcatLineCount;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(31, (long)var4096.mMaxAnrLogcatLineCount);
                  }
               } catch (Throwable var4028) {
                  var10000 = var4028;
                  boolean var4114 = false;
                  break label33990;
               }

               var4045 = var3 + 1;
            }

            label33811: {
               label33810: {
                  try {
                     if (var4096.mZipLog != var0.mZipLog) {
                        var4096.mZipLog = var0.mZipLog;
                        if (!var4096.mZipLog) {
                           com.uc.crashsdk.a.a.d("DEBUG", "updateCustomInfoImpl set mZipLog to false");
                           RuntimeException var11 = new RuntimeException("updateCustomInfoImpl set mZipLog to false");
                           a = var11;
                        }
                        break label33810;
                     }
                  } catch (Throwable var4027) {
                     var10000 = var4027;
                     boolean var4115 = false;
                     break label33990;
                  }

                  var4072 = false;
                  break label33811;
               }

               var4045++;
               var4072 = true;
            }

            label33799: {
               try {
                  if (a(var0.mZippedLogExtension, var4096.mZippedLogExtension)) {
                     break label33799;
                  }

                  var4096.mZippedLogExtension = var0.mZippedLogExtension;
               } catch (Throwable var4026) {
                  var10000 = var4026;
                  boolean var4116 = false;
                  break label33990;
               }

               var4045++;
               var4072 = var5;
            }

            label33793:
            if (var4072) {
               long var6;
               label33791: {
                  label33790: {
                     try {
                        if (!com.uc.crashsdk.b.d) {
                           break label33793;
                        }

                        if (var4096.mZipLog) {
                           break label33790;
                        }
                     } catch (Throwable var4025) {
                        var10000 = var4025;
                        boolean var4117 = false;
                        break label33990;
                     }

                     var6 = 0L;
                     break label33791;
                  }

                  var6 = 1L;
               }

               try {
                  JNIBridge.nativeSet(3, var6, var4096.mZippedLogExtension, null);
               } catch (Throwable var3985) {
                  var10000 = var3985;
                  boolean var4118 = false;
                  break label33990;
               }
            }

            var2 = var4045;

            label33780: {
               try {
                  if (var4096.mLogMaxBytesLimit == var0.mLogMaxBytesLimit) {
                     break label33780;
                  }

                  var4096.mLogMaxBytesLimit = var0.mLogMaxBytesLimit;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(4, (long)var4096.mLogMaxBytesLimit);
                  }
               } catch (Throwable var4024) {
                  var10000 = var4024;
                  boolean var4119 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var3 = var2;

            label33770: {
               try {
                  if (var4096.mEncryptLog == var0.mEncryptLog) {
                     break label33770;
                  }

                  var4096.mEncryptLog = var0.mEncryptLog;
                  if (var4096.mEncryptLog) {
                     com.uc.crashsdk.a.a.d("DEBUG", "updateCustomInfoImpl set mEncryptLog to true");
                     RuntimeException var4097 = new RuntimeException("updateCustomInfoImpl set mEncryptLog to true");
                     b = var4097;
                  }
               } catch (Throwable var4023) {
                  var10000 = var4023;
                  boolean var4120 = false;
                  break label33990;
               }

               var3 = var2 + 1;
            }

            var4045 = var3;

            label33760: {
               try {
                  if (var4096.mSyncUploadSetupCrashLogs == var0.mSyncUploadSetupCrashLogs) {
                     break label33760;
                  }

                  var4096.mSyncUploadSetupCrashLogs = var0.mSyncUploadSetupCrashLogs;
               } catch (Throwable var4022) {
                  var10000 = var4022;
                  boolean var4121 = false;
                  break label33990;
               }

               var4045 = var3 + 1;
            }

            var2 = var4045;

            label33753: {
               try {
                  if (var4096.mSyncUploadLogs == var0.mSyncUploadLogs) {
                     break label33753;
                  }

                  var4096.mSyncUploadLogs = var0.mSyncUploadLogs;
               } catch (Throwable var4021) {
                  var10000 = var4021;
                  boolean var4122 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33746: {
               try {
                  if (var4096.mMaxCustomLogFilesCount == var0.mMaxCustomLogFilesCount) {
                     break label33746;
                  }

                  var4096.mMaxCustomLogFilesCount = var0.mMaxCustomLogFilesCount;
               } catch (Throwable var4020) {
                  var10000 = var4020;
                  boolean var4123 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33739: {
               try {
                  if (var4096.mOmitJavaCrash == var0.mOmitJavaCrash) {
                     break label33739;
                  }

                  var4096.mOmitJavaCrash = var0.mOmitJavaCrash;
               } catch (Throwable var4019) {
                  var10000 = var4019;
                  boolean var4124 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33732: {
               try {
                  if (var4096.mLogMaxUploadBytesLimit == var0.mLogMaxUploadBytesLimit) {
                     break label33732;
                  }

                  var4096.mLogMaxUploadBytesLimit = var0.mLogMaxUploadBytesLimit;
               } catch (Throwable var4018) {
                  var10000 = var4018;
                  boolean var4125 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var3 = var4045;

            label33725: {
               try {
                  if (var4096.mMaxUploadBytesPerDay == var0.mMaxUploadBytesPerDay) {
                     break label33725;
                  }

                  var4096.mMaxUploadBytesPerDay = var0.mMaxUploadBytesPerDay;
               } catch (Throwable var4017) {
                  var10000 = var4017;
                  boolean var4126 = false;
                  break label33990;
               }

               var3 = var4045 + 1;
            }

            var2 = var3;

            label33718: {
               try {
                  if (var4096.mMaxUploadBuiltinLogCountPerDay == var0.mMaxUploadBuiltinLogCountPerDay) {
                     break label33718;
                  }

                  var4096.mMaxUploadBuiltinLogCountPerDay = var0.mMaxUploadBuiltinLogCountPerDay;
               } catch (Throwable var4016) {
                  var10000 = var4016;
                  boolean var4127 = false;
                  break label33990;
               }

               var2 = var3 + 1;
            }

            var4045 = var2;

            label33711: {
               try {
                  if (var4096.mMaxUploadCustomLogCountPerDay == var0.mMaxUploadCustomLogCountPerDay) {
                     break label33711;
                  }

                  var4096.mMaxUploadCustomLogCountPerDay = var0.mMaxUploadCustomLogCountPerDay;
               } catch (Throwable var4015) {
                  var10000 = var4015;
                  boolean var4128 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33704: {
               try {
                  if (var4096.mMaxCustomLogCountPerTypePerDay == var0.mMaxCustomLogCountPerTypePerDay) {
                     break label33704;
                  }

                  var4096.mMaxCustomLogCountPerTypePerDay = var0.mMaxCustomLogCountPerTypePerDay;
               } catch (Throwable var4014) {
                  var10000 = var4014;
                  boolean var4129 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33697: {
               try {
                  if (var4096.mMaxAnrLogCountPerProcess == var0.mMaxAnrLogCountPerProcess) {
                     break label33697;
                  }

                  var4096.mMaxAnrLogCountPerProcess = var0.mMaxAnrLogCountPerProcess;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(32, (long)d.mMaxAnrLogCountPerProcess);
                  }
               } catch (Throwable var4013) {
                  var10000 = var4013;
                  boolean var4130 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33687: {
               try {
                  if (var4096.mCallJavaDefaultHandler == var0.mCallJavaDefaultHandler) {
                     break label33687;
                  }

                  var4096.mCallJavaDefaultHandler = var0.mCallJavaDefaultHandler;
               } catch (Throwable var4012) {
                  var10000 = var4012;
                  boolean var4131 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33974: {
               try {
                  if (var4096.mCallNativeDefaultHandler == var0.mCallNativeDefaultHandler) {
                     break label33974;
                  }

                  var4096.mCallNativeDefaultHandler = var0.mCallNativeDefaultHandler;
               } catch (Throwable var4011) {
                  var10000 = var4011;
                  boolean var4132 = false;
                  break label33990;
               }

               var4045 = ++var2;

               try {
                  if (!com.uc.crashsdk.b.d) {
                     break label33974;
                  }

                  JNIBridge.set(5, d.mCallNativeDefaultHandler);
               } catch (Throwable var4010) {
                  var10000 = var4010;
                  boolean var4133 = false;
                  break label33990;
               }

               var4045 = var2;
            }

            var2 = var4045;

            label33975: {
               try {
                  if (var4096.mDumpUserSolibBuildId == var0.mDumpUserSolibBuildId) {
                     break label33975;
                  }

                  var4096.mDumpUserSolibBuildId = var0.mDumpUserSolibBuildId;
               } catch (Throwable var4009) {
                  var10000 = var4009;
                  boolean var4134 = false;
                  break label33990;
               }

               var2 = ++var4045;

               try {
                  if (!com.uc.crashsdk.b.d) {
                     break label33975;
                  }

                  JNIBridge.set(6, d.mDumpUserSolibBuildId);
               } catch (Throwable var4008) {
                  var10000 = var4008;
                  boolean var4135 = false;
                  break label33990;
               }

               var2 = var4045;
            }

            var4045 = var2;

            label33654: {
               try {
                  if (var4096.mDumpHprofDataForJavaOOM == var0.mDumpHprofDataForJavaOOM) {
                     break label33654;
                  }

                  var4096.mDumpHprofDataForJavaOOM = var0.mDumpHprofDataForJavaOOM;
               } catch (Throwable var4007) {
                  var10000 = var4007;
                  boolean var4136 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33647: {
               try {
                  if (var4096.mRenameFileToDefaultName == var0.mRenameFileToDefaultName) {
                     break label33647;
                  }

                  var4096.mRenameFileToDefaultName = var0.mRenameFileToDefaultName;
               } catch (Throwable var4006) {
                  var10000 = var4006;
                  boolean var4137 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33640: {
               try {
                  if (var4096.mAutoDeleteOldVersionStats == var0.mAutoDeleteOldVersionStats) {
                     break label33640;
                  }

                  var4096.mAutoDeleteOldVersionStats = var0.mAutoDeleteOldVersionStats;
               } catch (Throwable var4005) {
                  var10000 = var4005;
                  boolean var4138 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var3 = var4045;

            label33633: {
               try {
                  if (var4096.mFdDumpMinLimit == var0.mFdDumpMinLimit) {
                     break label33633;
                  }

                  var4096.mFdDumpMinLimit = var0.mFdDumpMinLimit;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(10, (long)var4096.mFdDumpMinLimit);
                  }
               } catch (Throwable var4004) {
                  var10000 = var4004;
                  boolean var4139 = false;
                  break label33990;
               }

               var3 = var4045 + 1;
            }

            var2 = var3;

            label33623: {
               try {
                  if (var4096.mThreadsDumpMinLimit == var0.mThreadsDumpMinLimit) {
                     break label33623;
                  }

                  var4096.mThreadsDumpMinLimit = var0.mThreadsDumpMinLimit;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(22, (long)var4096.mThreadsDumpMinLimit);
                  }
               } catch (Throwable var4003) {
                  var10000 = var4003;
                  boolean var4140 = false;
                  break label33990;
               }

               var2 = var3 + 1;
            }

            var4045 = var2;

            label33978: {
               try {
                  if (var4096.mInfoUpdateInterval == var0.mInfoUpdateInterval) {
                     break label33978;
                  }

                  if (var4096.mInfoUpdateInterval <= 0 && var0.mInfoUpdateInterval > 0) {
                     com.uc.crashsdk.a.a(false);
                  }
               } catch (Throwable var4002) {
                  var10000 = var4002;
                  boolean var4141 = false;
                  break label33990;
               }

               try {
                  var4096.mInfoUpdateInterval = var0.mInfoUpdateInterval;
               } catch (Throwable var3984) {
                  var10000 = var3984;
                  boolean var4142 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33603: {
               try {
                  if (var4096.mInfoSaveFrequency == var0.mInfoSaveFrequency) {
                     break label33603;
                  }

                  var4096.mInfoSaveFrequency = var0.mInfoSaveFrequency;
               } catch (Throwable var4001) {
                  var10000 = var4001;
                  boolean var4143 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33596: {
               try {
                  if (var4096.mDisableBackgroundSignals == var0.mDisableBackgroundSignals) {
                     break label33596;
                  }

                  var4096.mDisableBackgroundSignals = var0.mDisableBackgroundSignals;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(9, var4096.mDisableBackgroundSignals);
                  }
               } catch (Throwable var4000) {
                  var10000 = var4000;
                  boolean var4144 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33586: {
               try {
                  if (var4096.mEnableStatReport == var0.mEnableStatReport) {
                     break label33586;
                  }

                  var4096.mEnableStatReport = var0.mEnableStatReport;
                  if (var4096.mEnableStatReport) {
                     com.uc.crashsdk.e.B();
                  }
               } catch (Throwable var3999) {
                  var10000 = var3999;
                  boolean var4145 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33576: {
               try {
                  if (var4096.mEnableCrpStat == var0.mEnableCrpStat) {
                     break label33576;
                  }

                  var4096.mEnableCrpStat = var0.mEnableCrpStat;
               } catch (Throwable var3998) {
                  var10000 = var3998;
                  boolean var4146 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33569: {
               try {
                  if (var4096.mEnableStatToWPKDirect == var0.mEnableStatToWPKDirect) {
                     break label33569;
                  }

                  var4096.mEnableStatToWPKDirect = var0.mEnableStatToWPKDirect;
               } catch (Throwable var3997) {
                  var10000 = var3997;
                  boolean var4147 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33982: {
               try {
                  if (var4096.mIsInternational == var0.mIsInternational) {
                     break label33982;
                  }

                  var4096.mIsInternational = var0.mIsInternational;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(23, var4096.mIsInternational);
                  }
               } catch (Throwable var3996) {
                  var10000 = var3996;
                  boolean var4148 = false;
                  break label33990;
               }

               try {
                  com.uc.crashsdk.e.l();
                  com.uc.crashsdk.a.d.c();
                  com.uc.crashsdk.a.h.k();
               } catch (Throwable var3983) {
                  var10000 = var3983;
                  boolean var4149 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33552: {
               try {
                  if (var4096.mAutoDetectLifeCycle == var0.mAutoDetectLifeCycle) {
                     break label33552;
                  }

                  var4096.mAutoDetectLifeCycle = var0.mAutoDetectLifeCycle;
                  if (var4096.mAutoDetectLifeCycle) {
                     com.uc.crashsdk.b.C();
                  }
               } catch (Throwable var3995) {
                  var10000 = var3995;
                  boolean var4150 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33542: {
               try {
                  if (var4096.mMonitorBattery == var0.mMonitorBattery) {
                     break label33542;
                  }

                  var4096.mMonitorBattery = var0.mMonitorBattery;
                  com.uc.crashsdk.e.c(com.uc.crashsdk.b.B());
               } catch (Throwable var3994) {
                  var10000 = var3994;
                  boolean var4151 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33535: {
               try {
                  if (var4096.mUnexpSubTypes == var0.mUnexpSubTypes) {
                     break label33535;
                  }

                  var4096.mUnexpSubTypes = var0.mUnexpSubTypes;
               } catch (Throwable var3993) {
                  var10000 = var3993;
                  boolean var4152 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var3 = var2;

            label33528: {
               try {
                  if (var4096.mEnableMemoryGroup == var0.mEnableMemoryGroup) {
                     break label33528;
                  }

                  var4096.mEnableMemoryGroup = var0.mEnableMemoryGroup;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(35, var4096.mEnableMemoryGroup);
                  }
               } catch (Throwable var3992) {
                  var10000 = var3992;
                  boolean var4153 = false;
                  break label33990;
               }

               var3 = var2 + 1;
            }

            var4045 = var3;

            label33518: {
               try {
                  if (var4096.mEnableLibcMallocDetail == var0.mEnableLibcMallocDetail) {
                     break label33518;
                  }

                  var4096.mEnableLibcMallocDetail = var0.mEnableLibcMallocDetail;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(36, var4096.mEnableLibcMallocDetail);
                  }
               } catch (Throwable var3991) {
                  var10000 = var3991;
                  boolean var4154 = false;
                  break label33990;
               }

               var4045 = var3 + 1;
            }

            var2 = var4045;

            label33508: {
               try {
                  if (var4096.mLibcMallocDetailConfig == var0.mLibcMallocDetailConfig) {
                     break label33508;
                  }

                  var4096.mLibcMallocDetailConfig = var0.mLibcMallocDetailConfig;
                  if (com.uc.crashsdk.b.d) {
                     JNIBridge.set(131, var4096.mLibcMallocDetailConfig);
                  }
               } catch (Throwable var3990) {
                  var10000 = var3990;
                  boolean var4155 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var4045 = var2;

            label33498: {
               try {
                  if (a(var0.mUserId, var4096.mUserId)) {
                     break label33498;
                  }

                  var4096.mUserId = var0.mUserId;
               } catch (Throwable var3989) {
                  var10000 = var3989;
                  boolean var4156 = false;
                  break label33990;
               }

               var4045 = var2 + 1;
            }

            var2 = var4045;

            label33491: {
               try {
                  if (a(var0.mChannel, var4096.mChannel)) {
                     break label33491;
                  }

                  var4096.mChannel = var0.mChannel;
               } catch (Throwable var3988) {
                  var10000 = var3988;
                  boolean var4157 = false;
                  break label33990;
               }

               var2 = var4045 + 1;
            }

            var1 = var2;
         }

         label33475:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var3982) {
            var10000 = var3982;
            boolean var4158 = false;
            break label33475;
         }
      }

      while (true) {
         Throwable var4044 = var10000;

         try {
            // $VF: monitorexit
            throw var4044;
         } catch (Throwable var3981) {
            var10000 = var3981;
            boolean var4159 = false;
            continue;
         }
      }
   }

   public static void b() {
      JNIBridge.set(103, com.uc.crashsdk.a.g.b());
      JNIBridge.set(104, d.mTagFilesFolderName);
      JNIBridge.set(105, d.mCrashLogsFolderName);
      JNIBridge.set(106, W());
      JNIBridge.set(107, com.uc.crashsdk.e.h());
      JNIBridge.set(108, com.uc.crashsdk.b.a());
      JNIBridge.set(109, R());
      JNIBridge.set(110, S());
      JNIBridge.set(111, T());
      JNIBridge.set(112, "210916105822");
      JNIBridge.set(116, Build.MODEL);
      JNIBridge.set(117, VERSION.RELEASE);
      JNIBridge.set(118, com.uc.crashsdk.e.q());
      JNIBridge.set(5, d.mCallNativeDefaultHandler);
      JNIBridge.set(6, d.mDumpUserSolibBuildId);
      JNIBridge.set(7, d.mReservedNativeMemoryBytes);
      JNIBridge.set(100, d.mNativeCrashLogFileName);
      JNIBridge.set(101, d.mUnexpCrashLogFileName);
      JNIBridge.set(35, d.mEnableMemoryGroup);
      JNIBridge.set(36, d.mEnableLibcMallocDetail);
      JNIBridge.set(131, d.mLibcMallocDetailConfig);
      JNIBridge.set(102, d.mAppId);
   }

   public static void c() {
      JNIBridge.set(11, N());
      JNIBridge.set(12, d.mBackupLogs);
      JNIBridge.set(13, (long)d.mCrashRestartInterval);
      JNIBridge.set(14, (long)d.mMaxBuiltinLogFilesCount);
      JNIBridge.set(15, (long)d.mMaxNativeLogcatLineCount);
      JNIBridge.set(16, (long)d.mMaxUnexpLogcatLineCount);
      JNIBridge.set(31, (long)d.mMaxAnrLogcatLineCount);
      JNIBridge.set(18, M());
      JNIBridge.set(20, (long)VERSION.SDK_INT);
      JNIBridge.set(21, d.mOmitNativeCrash);
      JNIBridge.set(32, (long)d.mMaxAnrLogCountPerProcess);
      JNIBridge.set(8, d.mDisableSignals);
      JNIBridge.set(9, d.mDisableBackgroundSignals);
      long var0;
      if (d.mZipLog) {
         var0 = 1L;
      } else {
         var0 = 0L;
      }

      JNIBridge.nativeSet(3, var0, d.mZippedLogExtension, null);
      JNIBridge.set(4, (long)d.mLogMaxBytesLimit);
      JNIBridge.set(119, Build.FINGERPRINT);
   }

   private static void c(CustomInfo var0) {
      if (var0.mZippedLogExtension == null) {
         var0.mZippedLogExtension = "";
      }

      if (!var0.mZippedLogExtension.equals(".tmp")) {
         if (var0.mOmitJavaCrash) {
            var0.mCallJavaDefaultHandler = false;
         }

         if (var0.mOmitNativeCrash) {
            var0.mCallNativeDefaultHandler = false;
         }

         long var1 = com.uc.crashsdk.e.b();
         if (var1 >= 1L) {
            var0.mMaxBuiltinLogFilesCount = 200;
            var0.mMaxCustomLogFilesCount = 100;
            var0.mMaxUploadBytesPerDay = 268435456L;
            var0.mMaxUploadBuiltinLogCountPerDay = 2000;
            var0.mMaxUploadCustomLogCountPerDay = 2000;
            var0.mMaxCustomLogCountPerTypePerDay = 100;
            var0.mMaxAnrLogCountPerProcess = 100;
            var0.mAnrTraceStrategy = 2;
            if (var1 >= 2L) {
               var0.mSyncUploadSetupCrashLogs = true;
               var0.mSyncUploadLogs = true;
               if (var1 >= 3L) {
                  var0.mBackupLogs = true;
                  var0.mPrintStackInfos = true;
                  var0.mDebug = true;
               }
            }
         }
      } else {
         throw new IllegalArgumentException("mZippedLogExtension can not be '.tmp'!");
      }
   }

   public static void d() {
      JNIBridge.set(23, d.mIsInternational);
      if (com.uc.crashsdk.b.H()) {
         JNIBridge.set(34, true);
      }

      if (com.uc.crashsdk.e.i()) {
         JNIBridge.set(1, true);
      }

      JNIBridge.set(10, (long)d.mFdDumpMinLimit);
      JNIBridge.nativeCmd(3, (long)d.mReservedNativeFileHandleCount, null, null);
      JNIBridge.nativeSetForeground(com.uc.crashsdk.b.B());
      JNIBridge.set(2, com.uc.crashsdk.b.F());
      com.uc.crashsdk.a.e();
      com.uc.crashsdk.a.g();
      com.uc.crashsdk.a.i();
      com.uc.crashsdk.a.k();
      JNIBridge.set(113, com.uc.crashsdk.a.a);
      JNIBridge.cmd(1);
      JNIBridge.set(22, (long)d.mThreadsDumpMinLimit);
      JNIBridge.set(122, com.uc.crashsdk.a.a());
      JNIBridge.set(33, (long)com.uc.crashsdk.a.c());
      ac();
      com.uc.crashsdk.b.K();
      com.uc.crashsdk.b.D();
      com.uc.crashsdk.a.g.k();
   }

   public static String e() {
      return d.mAppId;
   }

   static boolean f() {
      if (com.uc.crashsdk.a.g.b(d.mJavaCrashLogFileName)) {
         return true;
      } else {
         return com.uc.crashsdk.a.g.b(d.mNativeCrashLogFileName) ? true : com.uc.crashsdk.a.g.b(d.mUnexpCrashLogFileName);
      }
   }

   static String g() {
      return d.mJavaCrashLogFileName;
   }

   static int h() {
      return d.mCrashRestartInterval;
   }

   static boolean i() {
      return d.mCallJavaDefaultHandler;
   }

   static boolean j() {
      return d.mDumpHprofDataForJavaOOM;
   }

   static boolean k() {
      return d.mRenameFileToDefaultName;
   }

   static int l() {
      return d.mMaxBuiltinLogFilesCount;
   }

   static int m() {
      return d.mMaxCustomLogFilesCount;
   }

   static int n() {
      return d.mMaxJavaLogcatLineCount;
   }

   static int o() {
      return d.mUnexpDelayMillSeconds;
   }

   static int p() {
      return d.mUnexpSubTypes;
   }

   static boolean q() {
      return d.mBackupLogs;
   }

   public static boolean r() {
      return d.mSyncUploadSetupCrashLogs;
   }

   static boolean s() {
      return d.mSyncUploadLogs;
   }

   static boolean t() {
      return d.mOmitJavaCrash;
   }

   static boolean u() {
      return d.mAutoDeleteOldVersionStats;
   }

   static boolean v() {
      return d.mZipLog;
   }

   static String w() {
      return d.mZippedLogExtension;
   }

   static boolean x() {
      return d.mEncryptLog;
   }

   static int y() {
      return d.mLogMaxBytesLimit;
   }

   static int z() {
      return d.mLogMaxUploadBytesLimit;
   }
}

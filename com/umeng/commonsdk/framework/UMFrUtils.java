package com.umeng.commonsdk.framework;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

public class UMFrUtils {
   private static final String KEY_LAST_INSTANT_SUCC_BUILD_TIME = "last_instant_build_time";
   private static final String KEY_LAST_SUCC_BUILD_TIME = "last_successful_build_time";
   private static String mDefaultEnvelopeDir;
   private static String mDefaultEnvelopeDirPath;
   private static Object mEnvelopeBuildTimeLock = new Object();
   private static Object mEnvelopeFileLock = new Object();
   private static String sCurrentProcessName;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean checkPermission(Context var0, String var1) {
      boolean var4 = false;
      boolean var3 = var4;
      if (var0 != null) {
         Context var5 = var0.getApplicationContext();
         if (VERSION.SDK_INT >= 23) {
            int var2;
            try {
               var2 = (Integer)Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(var0, var1);
            } catch (Throwable var11) {
               UMCrashManager.reportCrash(var5, var11);
               return var4;
            }

            if (var2 != 0) {
               return var4;
            }
         } else {
            int var12;
            try {
               var12 = var5.getPackageManager().checkPermission(var1, var5.getPackageName());
            } catch (Throwable var10) {
               UMCrashManager.reportCrash(var5, var10);
               return var4;
            }

            if (var12 != 0) {
               return var4;
            }
         }

         var3 = true;
      }

      return var3;
   }

   public static int envelopeFileNumber(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnull 3d
      // 04: new java/io/File
      // 07: astore 3
      // 08: aload 3
      // 09: aload 0
      // 0a: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getEnvelopeDirPath (Landroid/content/Context;)Ljava/lang/String;
      // 0d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 10: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeFileLock Ljava/lang/Object;
      // 13: astore 2
      // 14: aload 2
      // 15: monitorenter
      // 16: aload 3
      // 17: invokevirtual java/io/File.isDirectory ()Z
      // 1a: ifeq 2d
      // 1d: aload 3
      // 1e: invokevirtual java/io/File.list ()[Ljava/lang/String;
      // 21: astore 3
      // 22: aload 3
      // 23: ifnull 2d
      // 26: aload 3
      // 27: arraylength
      // 28: istore 1
      // 29: aload 2
      // 2a: monitorexit
      // 2b: iload 1
      // 2c: ireturn
      // 2d: aload 2
      // 2e: monitorexit
      // 2f: goto 3d
      // 32: astore 3
      // 33: aload 2
      // 34: monitorexit
      // 35: aload 3
      // 36: athrow
      // 37: astore 2
      // 38: aload 0
      // 39: aload 2
      // 3a: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 3d: bipush 0
      // 3e: ireturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getCurrentProcessName(Context var0) {
      if (TextUtils.isEmpty(sCurrentProcessName)) {
         Throwable var10000;
         label237: {
            int var1;
            try {
               var1 = Process.myPid();
               String var2 = getProcessName(var1);
               if (!TextUtils.isEmpty(var2)) {
                  sCurrentProcessName = var2;
                  return sCurrentProcessName;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label237;
            }

            ActivityManager var34;
            try {
               var34 = (ActivityManager)var0.getSystemService("activity");
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var38 = false;
               break label237;
            }

            if (var34 == null) {
               return sCurrentProcessName;
            }

            try {
               var35 = var34.getRunningAppProcesses();
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var39 = false;
               break label237;
            }

            if (var35 == null) {
               return sCurrentProcessName;
            }

            try {
               if (var35.size() <= 0) {
                  return sCurrentProcessName;
               }

               var36 = var35.iterator();
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var40 = false;
               break label237;
            }

            label216:
            try {
               RunningAppProcessInfo var3;
               do {
                  if (!var36.hasNext()) {
                     return sCurrentProcessName;
                  }

                  var3 = (RunningAppProcessInfo)var36.next();
               } while (var3.pid != var1);

               sCurrentProcessName = var3.processName;
               return sCurrentProcessName;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var41 = false;
               break label216;
            }
         }

         Throwable var37 = var10000;
         UMCrashManager.reportCrash(var0.getApplicationContext(), var37);
      }

      return sCurrentProcessName;
   }

   private static long getDistanceDays(long var0, long var2) {
      if (var0 < var2) {
         var0 = var2 - var0;
      } else {
         var0 -= var2;
      }

      return var0 / 86400000L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getEnvelopeDirPath(Context var0) {
      Object var1 = mEnvelopeFileLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var37;
      label207: {
         label211: {
            label205: {
               try {
                  if (mDefaultEnvelopeDirPath == null) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append(var0.getFilesDir().getAbsolutePath());
                     var2.append(File.separator);
                     var2.append(".");
                     var2.append(mDefaultEnvelopeDir);
                     mDefaultEnvelopeDirPath = var2.toString();
                  }
               } catch (Throwable var32) {
                  var37 = var32;
                  boolean var10001 = false;
                  break label205;
               }

               label202:
               try {
                  File var36 = new File(mDefaultEnvelopeDirPath);
                  if (!var36.exists() && !var36.mkdir()) {
                     ULog.d("--->>> Create Envelope Directory failed!!!");
                  }
                  break label211;
               } catch (Throwable var31) {
                  var37 = var31;
                  boolean var38 = false;
                  break label202;
               }
            }

            Throwable var35 = var37;

            try {
               UMCrashManager.reportCrash(var0, var35);
            } catch (Throwable var30) {
               var37 = var30;
               boolean var39 = false;
               break label207;
            }
         }

         label196:
         try {
            String var34 = mDefaultEnvelopeDirPath;
            // $VF: monitorexit
            return var34;
         } catch (Throwable var29) {
            var37 = var29;
            boolean var40 = false;
            break label196;
         }
      }

      while (true) {
         Throwable var33 = var37;

         try {
            // $VF: monitorexit
            throw var33;
         } catch (Throwable var28) {
            var37 = var28;
            boolean var41 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static File getEnvelopeFile(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         File[] var1 = new File(getEnvelopeDirPath(var0));
         Object var45 = mEnvelopeFileLock;
         synchronized (var45){} // $VF: monitorenter 

         Throwable var10000;
         label267: {
            try {
               var1 = var1.listFiles();
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label267;
            }

            label257: {
               if (var1 != null) {
                  try {
                     if (var1.length != 0) {
                        break label257;
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var49 = false;
                     break label267;
                  }
               }

               try {
                  // $VF: monitorexit
                  return null;
               } catch (Throwable var42) {
                  var10000 = var42;
                  boolean var50 = false;
                  break label267;
               }
            }

            try {
               Comparator var2 = new Comparator<File>() {
                  public int a(File var1, File var2) {
                     long var4;
                     int var3 = (var4 = var1.lastModified() - var2.lastModified() - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
                     if (var3 > 0) {
                        return 1;
                     } else {
                        return var3 == 0 ? 0 : -1;
                     }
                  }
               };
               Arrays.sort(var1, var2);
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var51 = false;
               break label267;
            }

            File var47 = var1[0];

            label244:
            try {
               // $VF: monitorexit
               return var47;
            } catch (Throwable var40) {
               var10000 = var40;
               boolean var52 = false;
               break label244;
            }
         }

         while (true) {
            Throwable var48 = var10000;

            try {
               // $VF: monitorexit
               throw var48;
            } catch (Throwable var39) {
               var10000 = var39;
               boolean var53 = false;
               continue;
            }
         }
      }
   }

   public static long getLastInstantBuildTime(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeBuildTimeLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 0a: ldc "last_instant_build_time"
      // 0c: lconst_0
      // 0d: invokeinterface android/content/SharedPreferences.getLong (Ljava/lang/String;J)J 4
      // 12: lstore 1
      // 13: aload 3
      // 14: monitorexit
      // 15: lload 1
      // 16: lreturn
      // 17: astore 0
      // 18: aload 3
      // 19: monitorexit
      // 1a: aload 0
      // 1b: athrow
   }

   public static long getLastSuccessfulBuildTime(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeBuildTimeLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 0a: ldc "last_successful_build_time"
      // 0c: lconst_0
      // 0d: invokeinterface android/content/SharedPreferences.getLong (Ljava/lang/String;J)J 4
      // 12: lstore 1
      // 13: aload 3
      // 14: monitorexit
      // 15: lload 1
      // 16: lreturn
      // 17: astore 0
      // 18: aload 3
      // 19: monitorexit
      // 1a: aload 0
      // 1b: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getLegacyEnvelopeDir(Context var0) {
      Throwable var10000;
      label481: {
         boolean var1;
         String var2;
         try {
            var2 = getProcessName(Process.myPid());
            var1 = TextUtils.isEmpty(var2);
         } catch (Throwable var92) {
            var10000 = var92;
            boolean var10001 = false;
            break label481;
         }

         if (!var1) {
            label443:
            try {
               var2 = var2.replace(':', '_');
               ULog.d("--->>> getEnvelopeDir: use current process name as envelope directory.");
               return var2;
            } catch (Throwable var85) {
               var10000 = var85;
               boolean var109 = false;
               break label443;
            }
         } else {
            label482: {
               try {
                  var94 = (ActivityManager)var0.getSystemService("activity");
               } catch (Throwable var91) {
                  var10000 = var91;
                  boolean var102 = false;
                  break label482;
               }

               if (var94 == null) {
                  return mDefaultEnvelopeDir;
               }

               try {
                  var95 = var94.getRunningAppProcesses();
               } catch (Throwable var90) {
                  var10000 = var90;
                  boolean var103 = false;
                  break label482;
               }

               if (var95 == null) {
                  label445:
                  try {
                     ULog.d("--->>> getEnvelopeDir: can't get process name, use default envelope directory.");
                     return mDefaultEnvelopeDir;
                  } catch (Throwable var86) {
                     var10000 = var86;
                     boolean var108 = false;
                     break label445;
                  }
               } else {
                  label483: {
                     try {
                        if (var95.size() == 0) {
                           return mDefaultEnvelopeDir;
                        }
                     } catch (Throwable var93) {
                        var10000 = var93;
                        boolean var104 = false;
                        break label483;
                     }

                     label459: {
                        Iterator var3;
                        try {
                           var3 = var95.iterator();
                        } catch (Throwable var89) {
                           var10000 = var89;
                           boolean var105 = false;
                           break label459;
                        }

                        label455:
                        try {
                           do {
                              if (!var3.hasNext()) {
                                 return mDefaultEnvelopeDir;
                              }

                              var97 = (RunningAppProcessInfo)var3.next();
                           } while (var97.pid != Process.myPid());

                           var2 = var97.processName.replace(':', '_');
                           ULog.d("--->>> getEnvelopeDir: use current process name as envelope directory.");
                           return var2;
                        } catch (Throwable var88) {
                           var10000 = var88;
                           boolean var106 = false;
                           break label455;
                        }
                     }

                     Throwable var96 = var10000;

                     label452:
                     try {
                        UMCrashManager.reportCrash(var0, var96);
                        return mDefaultEnvelopeDir;
                     } catch (Throwable var87) {
                        var10000 = var87;
                        boolean var107 = false;
                        break label452;
                     }
                  }
               }
            }
         }
      }

      Throwable var99 = var10000;
      UMCrashManager.reportCrash(var0, var99);
      return mDefaultEnvelopeDir;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getProcessName(int var0) {
      BufferedReader var2;
      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("/proc/");
         var3.append(var0);
         var3.append("/cmdline");
         FileReader var1 = new FileReader(var3.toString());
         var2 = new BufferedReader(var1);
      } finally {
         ;
      }

      String var34;
      label199: {
         label200: {
            String var36;
            try {
               var36 = var2.readLine();
            } catch (Throwable var33) {
               boolean var10001 = false;
               break label200;
            }

            var34 = var36;

            label190:
            try {
               if (!TextUtils.isEmpty(var36)) {
                  var34 = var36.trim();
               }
               break label199;
            } catch (Throwable var32) {
               boolean var37 = false;
               break label190;
            }
         }

         BufferedReader var35 = var2;
         if (var2 != null) {
            try {
               var35.close();
            } finally {
               return null;
            }
         }

         return null;
      }

      try {
         var2.close();
      } finally {
         return var34;
      }

      return var34;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String getSubProcessName(Context var0) {
      String var4 = "";
      String var3 = var4;

      Throwable var10000;
      label363: {
         String var5;
         try {
            var5 = getCurrentProcessName(var0);
         } catch (Throwable var62) {
            var10000 = var62;
            boolean var10001 = false;
            break label363;
         }

         var3 = var4;

         int var1;
         try {
            var1 = var5.indexOf(":");
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var66 = false;
            break label363;
         }

         String var2 = var4;
         if (var1 >= 0) {
            var3 = var4;

            try {
               var2 = var5.substring(var1 + 1);
            } catch (Throwable var60) {
               var10000 = var60;
               boolean var67 = false;
               break label363;
            }
         }

         if (var1 >= 0) {
            return var2;
         }

         var3 = var2;

         String var6;
         try {
            var6 = var0.getPackageName();
         } catch (Throwable var59) {
            var10000 = var59;
            boolean var68 = false;
            break label363;
         }

         var3 = var2;

         try {
            var1 = var6.length();
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var69 = false;
            break label363;
         }

         var3 = var2;
         var4 = var5;

         try {
            if (var5.length() <= var1) {
               return var4;
            }
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var70 = false;
            break label363;
         }

         var3 = var2;

         label329:
         try {
            return var5.substring(var6.length() + 1, var5.length());
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var71 = false;
            break label329;
         }
      }

      Throwable var64 = var10000;
      UMCrashManager.reportCrash(var0.getApplicationContext(), var64);
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean hasEnvelopeFile(Context var0, UMLogDataProtocol.UMBusinessType var1) {
      String var5 = "a";
      if (var1 == UMLogDataProtocol.UMBusinessType.U_INTERNAL) {
         var5 = "i";
      }

      if (var1 == UMLogDataProtocol.UMBusinessType.U_ZeroEnv) {
         var5 = "z";
      }

      String var98 = getEnvelopeDirPath(var0);
      if (var98 != null) {
         File[] var6 = new File(var98);
         Object var99 = mEnvelopeFileLock;
         synchronized (var99){} // $VF: monitorenter 

         Throwable var102;
         label605: {
            label604: {
               label615: {
                  label616: {
                     try {
                        var6 = var6.listFiles();
                     } catch (Throwable var96) {
                        var102 = var96;
                        boolean var10001 = false;
                        break label616;
                     }

                     if (var6 == null) {
                        break label615;
                     }

                     try {
                        if (var6.length == 0) {
                           break label615;
                        }
                     } catch (Throwable var95) {
                        var102 = var95;
                        boolean var103 = false;
                        break label616;
                     }

                     int var3;
                     try {
                        var3 = var6.length;
                     } catch (Throwable var94) {
                        var102 = var94;
                        boolean var104 = false;
                        break label616;
                     }

                     int var2 = 0;

                     while (true) {
                        if (var2 >= var3) {
                           break label604;
                        }

                        boolean var4;
                        try {
                           var4 = var6[var2].getName().startsWith(var5);
                        } catch (Throwable var93) {
                           var102 = var93;
                           boolean var105 = false;
                           break;
                        }

                        if (var4) {
                           try {
                              // $VF: monitorexit
                              return true;
                           } catch (Throwable var89) {
                              var102 = var89;
                              boolean var107 = false;
                              break label605;
                           }
                        }

                        var2++;
                     }
                  }

                  Throwable var100 = var102;

                  try {
                     UMCrashManager.reportCrash(var0, var100);
                     break label604;
                  } catch (Throwable var92) {
                     var102 = var92;
                     boolean var106 = false;
                     break label605;
                  }
               }

               try {
                  // $VF: monitorexit
                  return false;
               } catch (Throwable var91) {
                  var102 = var91;
                  boolean var109 = false;
                  break label605;
               }
            }

            label574:
            try {
               // $VF: monitorexit
               return false;
            } catch (Throwable var90) {
               var102 = var90;
               boolean var108 = false;
               break label574;
            }
         }

         while (true) {
            Throwable var97 = var102;

            try {
               // $VF: monitorexit
               throw var97;
            } catch (Throwable var88) {
               var102 = var88;
               boolean var110 = false;
               continue;
            }
         }
      } else {
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean isOnline(Context var0) {
      Throwable var10000;
      label100: {
         ConnectivityManager var2;
         try {
            if (!checkPermission(var0, "android.permission.ACCESS_NETWORK_STATE")) {
               return false;
            }

            var2 = (ConnectivityManager)var0.getSystemService("connectivity");
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label100;
         }

         if (var2 == null) {
            return false;
         }

         try {
            var15 = var2.getActiveNetworkInfo();
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label100;
         }

         if (var15 == null) {
            return false;
         }

         label84:
         try {
            return var15.isConnectedOrConnecting();
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            break label84;
         }
      }

      Throwable var16 = var10000;
      UMCrashManager.reportCrash(var0.getApplicationContext(), var16);
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean removeEnvelopeFile(File var0) {
      Object var2;
      Throwable var10000;
      label164: {
         boolean var1;
         label163: {
            Context var3 = UMModuleRegister.getAppContext();
            var2 = mEnvelopeFileLock;
            synchronized (var2){} // $VF: monitorenter 
            if (var0 != null) {
               try {
                  if (var0.exists()) {
                     var1 = var0.delete();
                     break label163;
                  }
               } catch (Throwable var33) {
                  Throwable var34 = var33;

                  label156:
                  try {
                     UMCrashManager.reportCrash(var3, var34);
                     break label156;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var10001 = false;
                     break label164;
                  }
               }
            }

            try {
               // $VF: monitorexit
               return true;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var36 = false;
               break label164;
            }
         }

         label152:
         try {
            // $VF: monitorexit
            return var1;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var37 = false;
            break label152;
         }
      }

      while (true) {
         Throwable var35 = var10000;

         try {
            // $VF: monitorexit
            throw var35;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var38 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void removeRedundantEnvelopeFiles(Context var0, int var1) {
      File[] var4 = new File(getEnvelopeDirPath(var0));
      Object var3 = mEnvelopeFileLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label459: {
         try {
            var4 = var4.listFiles();
         } catch (Throwable var77) {
            var10000 = var77;
            boolean var10001 = false;
            break label459;
         }

         label451: {
            if (var4 != null) {
               try {
                  if (var4.length > var1) {
                     break label451;
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var83 = false;
                  break label459;
               }
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var84 = false;
               break label459;
            }
         }

         int var2;
         try {
            Comparator var5 = new Comparator<File>() {
               public int a(File var1, File var2) {
                  long var4;
                  int var3 = (var4 = var1.lastModified() - var2.lastModified() - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
                  if (var3 > 0) {
                     return 1;
                  } else {
                     return var3 == 0 ? 0 : -1;
                  }
               }
            };
            Arrays.sort(var4, var5);
            var2 = var4.length;
         } catch (Throwable var74) {
            var10000 = var74;
            boolean var85 = false;
            break label459;
         }

         if (var2 > var1) {
            var2 = 0;

            while (true) {
               try {
                  if (var2 >= var4.length - var1) {
                     break;
                  }

                  if (!var4[var2].delete()) {
                     StringBuilder var82 = new StringBuilder();
                     var82.append("--->>> remove [");
                     var82.append(var2);
                     var82.append("] file fail.");
                     ULog.d(var82.toString());
                  }
               } catch (Throwable var73) {
                  Throwable var81 = var73;

                  try {
                     UMCrashManager.reportCrash(var0, var81);
                     break;
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var86 = false;
                     break label459;
                  }
               }

               var2++;
            }
         }

         label424:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var71) {
            var10000 = var71;
            boolean var87 = false;
            break label424;
         }
      }

      while (true) {
         Throwable var78 = var10000;

         try {
            // $VF: monitorexit
            throw var78;
         } catch (Throwable var70) {
            var10000 = var70;
            boolean var88 = false;
            continue;
         }
      }
   }

   public static int saveEnvelopeFile(Context param0, String param1, byte[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 2
      // 01: ifnonnull 07
      // 04: bipush 101
      // 06: ireturn
      // 07: new java/lang/StringBuilder
      // 0a: dup
      // 0b: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e: astore 5
      // 10: aload 5
      // 12: aload 0
      // 13: invokestatic com/umeng/commonsdk/framework/UMFrUtils.getEnvelopeDirPath (Landroid/content/Context;)Ljava/lang/String;
      // 16: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 19: pop
      // 1a: aload 5
      // 1c: getstatic java/io/File.separator Ljava/lang/String;
      // 1f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 22: pop
      // 23: aload 5
      // 25: aload 1
      // 26: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 29: pop
      // 2a: new java/io/File
      // 2d: dup
      // 2e: aload 5
      // 30: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 33: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 36: astore 10
      // 38: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeFileLock Ljava/lang/Object;
      // 3b: astore 9
      // 3d: aload 9
      // 3f: monitorenter
      // 40: aconst_null
      // 41: astore 7
      // 43: aconst_null
      // 44: astore 8
      // 46: aload 8
      // 48: astore 5
      // 4a: new java/io/FileOutputStream
      // 4d: astore 6
      // 4f: aload 8
      // 51: astore 5
      // 53: aload 6
      // 55: aload 10
      // 57: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 5a: aload 6
      // 5c: aload 2
      // 5d: invokevirtual java/io/FileOutputStream.write ([B)V
      // 60: aload 6
      // 62: invokevirtual java/io/FileOutputStream.close ()V
      // 65: aload 0
      // 66: invokestatic com/umeng/commonsdk/statistics/internal/a.a (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/internal/a;
      // 69: aload 1
      // 6a: invokevirtual com/umeng/commonsdk/statistics/internal/a.a (Ljava/lang/String;)Z
      // 6d: istore 3
      // 6e: aload 0
      // 6f: invokestatic com/umeng/commonsdk/statistics/internal/a.a (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/internal/a;
      // 72: aload 1
      // 73: invokevirtual com/umeng/commonsdk/statistics/internal/a.b (Ljava/lang/String;)Z
      // 76: istore 4
      // 78: iload 3
      // 79: ifeq 80
      // 7c: aload 0
      // 7d: invokestatic com/umeng/commonsdk/framework/UMFrUtils.updateLastSuccessfulBuildTime (Landroid/content/Context;)V
      // 80: iload 4
      // 82: ifeq 89
      // 85: aload 0
      // 86: invokestatic com/umeng/commonsdk/framework/UMFrUtils.updateLastInstantBuildTime (Landroid/content/Context;)V
      // 89: aload 9
      // 8b: monitorexit
      // 8c: bipush 0
      // 8d: ireturn
      // 8e: astore 1
      // 8f: aload 6
      // 91: astore 5
      // 93: goto c4
      // 96: astore 2
      // 97: aload 6
      // 99: astore 1
      // 9a: goto a5
      // 9d: astore 1
      // 9e: goto c4
      // a1: astore 2
      // a2: aload 7
      // a4: astore 1
      // a5: aload 1
      // a6: astore 5
      // a8: aload 0
      // a9: aload 2
      // aa: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // ad: aload 1
      // ae: ifnull be
      // b1: aload 1
      // b2: invokevirtual java/io/FileOutputStream.close ()V
      // b5: goto be
      // b8: astore 1
      // b9: aload 0
      // ba: aload 1
      // bb: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // be: aload 9
      // c0: monitorexit
      // c1: bipush 101
      // c3: ireturn
      // c4: aload 5
      // c6: ifnull d7
      // c9: aload 5
      // cb: invokevirtual java/io/FileOutputStream.close ()V
      // ce: goto d7
      // d1: astore 2
      // d2: aload 0
      // d3: aload 2
      // d4: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // d7: aload 1
      // d8: athrow
      // d9: astore 0
      // da: aload 9
      // dc: monitorexit
      // dd: aload 0
      // de: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void syncLegacyEnvelopeIfNeeded(Context var0) {
      if (var0 != null) {
         Throwable var10000;
         label925: {
            String var3;
            try {
               var3 = getLegacyEnvelopeDir(var0);
               if (TextUtils.isEmpty(var3)) {
                  return;
               }
            } catch (Throwable var162) {
               var10000 = var162;
               boolean var10001 = false;
               break label925;
            }

            try {
               if (var3.equals(mDefaultEnvelopeDir)) {
                  return;
               }
            } catch (Throwable var161) {
               var10000 = var161;
               boolean var172 = false;
               break label925;
            }

            File var165;
            try {
               StringBuilder var2 = new StringBuilder();
               var2.append(var0.getFilesDir().getAbsolutePath());
               var2.append("/.");
               var2.append(var3);
               var3 = var2.toString();
               var165 = new File(var3);
               if (!var165.exists()) {
                  return;
               }
            } catch (Throwable var163) {
               var10000 = var163;
               boolean var173 = false;
               break label925;
            }

            File[] var7;
            try {
               var7 = var165.listFiles();
            } catch (Throwable var160) {
               var10000 = var160;
               boolean var174 = false;
               break label925;
            }

            if (var7 != null) {
               int var1;
               try {
                  var1 = var7.length;
               } catch (Throwable var159) {
                  var10000 = var159;
                  boolean var175 = false;
                  break label925;
               }

               if (var1 != 0) {
                  label927: {
                     String var6;
                     try {
                        var6 = getEnvelopeDirPath(var0);
                     } catch (Throwable var158) {
                        var10000 = var158;
                        boolean var177 = false;
                        break label927;
                     }

                     var1 = 0;

                     while (true) {
                        try {
                           if (var1 >= var7.length) {
                              break;
                           }
                        } catch (Throwable var157) {
                           var10000 = var157;
                           boolean var178 = false;
                           break label927;
                        }

                        File var170 = var7[var1];

                        try {
                           StringBuilder var4 = new StringBuilder();
                           var4.append(var6);
                           var4.append(File.separator);
                           var4.append(var7[var1].getName());
                           File var5 = new File(var4.toString());
                           var170.renameTo(var5);
                        } catch (Throwable var156) {
                           var10000 = var156;
                           boolean var179 = false;
                           break label927;
                        }

                        var1++;
                     }

                     label884:
                     try {
                        if (var165.isDirectory()) {
                           var165.delete();
                        }

                        return;
                     } catch (Throwable var155) {
                        var10000 = var155;
                        boolean var180 = false;
                        break label884;
                     }
                  }

                  Throwable var167 = var10000;

                  try {
                     UMCrashManager.reportCrash(var0, var167);
                     return;
                  } catch (Throwable var154) {
                     var10000 = var154;
                     boolean var181 = false;
                     break label925;
                  }
               }
            }

            try {
               if (var165.isDirectory()) {
                  var165.delete();
               }
            } catch (Throwable var153) {
               Throwable var166 = var153;

               try {
                  UMCrashManager.reportCrash(var0, var166);
                  return;
               } catch (Throwable var152) {
                  var10000 = var152;
                  boolean var176 = false;
                  break label925;
               }
            }

            return;
         }

         Throwable var168 = var10000;
         UMCrashManager.reportCrash(var0, var168);
      }
   }

   public static byte[] toByteArray(String param0) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic com/umeng/commonsdk/framework/UMModuleRegister.getAppContext ()Landroid/content/Context;
      // 03: astore 6
      // 05: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeFileLock Ljava/lang/Object;
      // 08: astore 5
      // 0a: aload 5
      // 0c: monitorenter
      // 0d: aconst_null
      // 0e: astore 3
      // 0f: aconst_null
      // 10: astore 4
      // 12: aload 4
      // 14: astore 1
      // 15: aload 3
      // 16: astore 2
      // 17: new java/io/RandomAccessFile
      // 1a: astore 7
      // 1c: aload 4
      // 1e: astore 1
      // 1f: aload 3
      // 20: astore 2
      // 21: aload 7
      // 23: aload 0
      // 24: ldc_w "r"
      // 27: invokespecial java/io/RandomAccessFile.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 2a: aload 4
      // 2c: astore 1
      // 2d: aload 3
      // 2e: astore 2
      // 2f: aload 7
      // 31: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 34: astore 0
      // 35: aload 0
      // 36: astore 1
      // 37: aload 0
      // 38: astore 2
      // 39: aload 0
      // 3a: getstatic java/nio/channels/FileChannel$MapMode.READ_ONLY Ljava/nio/channels/FileChannel$MapMode;
      // 3d: lconst_0
      // 3e: aload 0
      // 3f: invokevirtual java/nio/channels/FileChannel.size ()J
      // 42: invokevirtual java/nio/channels/FileChannel.map (Ljava/nio/channels/FileChannel$MapMode;JJ)Ljava/nio/MappedByteBuffer;
      // 45: invokevirtual java/nio/MappedByteBuffer.load ()Ljava/nio/MappedByteBuffer;
      // 48: astore 4
      // 4a: aload 0
      // 4b: astore 1
      // 4c: aload 0
      // 4d: astore 2
      // 4e: aload 0
      // 4f: invokevirtual java/nio/channels/FileChannel.size ()J
      // 52: l2i
      // 53: newarray 8
      // 55: astore 3
      // 56: aload 0
      // 57: astore 1
      // 58: aload 0
      // 59: astore 2
      // 5a: aload 4
      // 5c: invokevirtual java/nio/MappedByteBuffer.remaining ()I
      // 5f: ifle 73
      // 62: aload 0
      // 63: astore 1
      // 64: aload 0
      // 65: astore 2
      // 66: aload 4
      // 68: aload 3
      // 69: bipush 0
      // 6a: aload 4
      // 6c: invokevirtual java/nio/MappedByteBuffer.remaining ()I
      // 6f: invokevirtual java/nio/MappedByteBuffer.get ([BII)Ljava/nio/ByteBuffer;
      // 72: pop
      // 73: aload 0
      // 74: invokevirtual java/nio/channels/FileChannel.close ()V
      // 77: goto 81
      // 7a: astore 0
      // 7b: aload 6
      // 7d: aload 0
      // 7e: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 81: aload 5
      // 83: monitorexit
      // 84: aload 3
      // 85: areturn
      // 86: astore 0
      // 87: goto 97
      // 8a: astore 0
      // 8b: aload 2
      // 8c: astore 1
      // 8d: aload 6
      // 8f: aload 0
      // 90: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // 93: aload 2
      // 94: astore 1
      // 95: aload 0
      // 96: athrow
      // 97: aload 1
      // 98: invokevirtual java/nio/channels/FileChannel.close ()V
      // 9b: goto a5
      // 9e: astore 1
      // 9f: aload 6
      // a1: aload 1
      // a2: invokestatic com/umeng/commonsdk/internal/crash/UMCrashManager.reportCrash (Landroid/content/Context;Ljava/lang/Throwable;)V
      // a5: aload 0
      // a6: athrow
      // a7: astore 0
      // a8: aload 5
      // aa: monitorexit
      // ab: aload 0
      // ac: athrow
   }

   private static void updateLastInstantBuildTime(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeBuildTimeLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 0a: astore 0
      // 0b: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e: lstore 1
      // 0f: aload 0
      // 10: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 15: ldc "last_instant_build_time"
      // 17: lload 1
      // 18: invokeinterface android/content/SharedPreferences$Editor.putLong (Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor; 4
      // 1d: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 22: pop
      // 23: aload 3
      // 24: monitorexit
      // 25: return
      // 26: astore 0
      // 27: aload 3
      // 28: monitorexit
      // 29: aload 0
      // 2a: athrow
   }

   private static void updateLastSuccessfulBuildTime(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/framework/UMFrUtils.mEnvelopeBuildTimeLock Ljava/lang/Object;
      // 03: astore 3
      // 04: aload 3
      // 05: monitorenter
      // 06: aload 0
      // 07: invokestatic com/umeng/commonsdk/statistics/internal/PreferenceWrapper.getDefault (Landroid/content/Context;)Landroid/content/SharedPreferences;
      // 0a: astore 0
      // 0b: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e: lstore 1
      // 0f: aload 0
      // 10: invokeinterface android/content/SharedPreferences.edit ()Landroid/content/SharedPreferences$Editor; 1
      // 15: ldc "last_successful_build_time"
      // 17: lload 1
      // 18: invokeinterface android/content/SharedPreferences$Editor.putLong (Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor; 4
      // 1d: invokeinterface android/content/SharedPreferences$Editor.commit ()Z 1
      // 22: pop
      // 23: aload 3
      // 24: monitorexit
      // 25: return
      // 26: astore 0
      // 27: aload 3
      // 28: monitorexit
      // 29: aload 0
      // 2a: athrow
   }
}

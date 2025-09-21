package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.Map.Entry;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public final class ap {
   private static Map<String, String> a;

   public static Context a(Context var0) {
      if (var0 == null) {
         return var0;
      } else {
         Context var1 = var0.getApplicationContext();
         return var1 == null ? var0 : var1;
      }
   }

   public static SharedPreferences a(String var0, Context var1) {
      return var1 != null ? var1.getSharedPreferences(var0, 0) : null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static BufferedReader a(File var0) {
      if (var0.exists() && var0.canRead()) {
         try {
            FileInputStream var1 = new FileInputStream(var0);
            InputStreamReader var2 = new InputStreamReader(var1, "utf-8");
            return new BufferedReader(var2);
         } catch (Throwable var4) {
            al.a(var4);
            return null;
         }
      } else {
         return null;
      }
   }

   public static Object a(String var0, String var1, Class<?>[] var2, Object[] var3) {
      try {
         Method var5 = Class.forName(var0).getDeclaredMethod(var1, var2);
         var5.setAccessible(true);
         return var5.invoke(null, var3);
      } catch (Exception var4) {
         return null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T> T a(byte[] var0, Creator<T> var1) {
      Parcel var2 = Parcel.obtain();
      var2.unmarshall(var0, 0, var0.length);
      var2.setDataPosition(0);

      try {
         var10 = var1.createFromParcel(var2);
      } catch (Throwable var8) {
         Throwable var9 = var8;

         try {
            var9.printStackTrace();
         } finally {
            if (var2 != null) {
               var2.recycle();
            }
         }

         return null;
      }

      if (var2 != null) {
         var2.recycle();
      }

      return (T)var10;
   }

   public static String a() {
      return a(System.currentTimeMillis());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(int var0, String var1) {
      String[] var2;
      if (var1 == null) {
         var2 = new String[]{"logcat", "-d", "-v", "threadtime"};
      } else {
         var2 = new String[]{"logcat", "-d", "-v", "threadtime", "-s", var1};
      }

      Process var314 = null;
      StringBuilder var3 = new StringBuilder();

      String var319;
      label1411: {
         Throwable var10000;
         label1412: {
            try {
               var315 = Runtime.getRuntime().exec(var2);
            } catch (Throwable var313) {
               var10000 = var313;
               boolean var10001 = false;
               break label1412;
            }

            var314 = var315;

            try {
               var4 = new BufferedReader;
            } catch (Throwable var312) {
               var10000 = var312;
               boolean var322 = false;
               break label1412;
            }

            var314 = var315;

            InputStreamReader var5;
            try {
               var5 = new InputStreamReader;
            } catch (Throwable var311) {
               var10000 = var311;
               boolean var323 = false;
               break label1412;
            }

            var314 = var315;

            try {
               var5./* $VF: Unable to resugar constructor */<init>(var315.getInputStream());
            } catch (Throwable var310) {
               var10000 = var310;
               boolean var324 = false;
               break label1412;
            }

            var314 = var315;

            try {
               var4./* $VF: Unable to resugar constructor */<init>(var5);
            } catch (Throwable var308) {
               var10000 = var308;
               boolean var325 = false;
               break label1412;
            }

            while (true) {
               var314 = var315;

               try {
                  var320 = var4.readLine();
               } catch (Throwable var304) {
                  var10000 = var304;
                  boolean var326 = false;
                  break;
               }

               if (var320 == null) {
                  var314 = var315;

                  try {
                     var319 = var3.toString();
                     break label1411;
                  } catch (Throwable var303) {
                     var10000 = var303;
                     boolean var331 = false;
                     break;
                  }
               }

               var314 = var315;

               try {
                  var3.append(var320);
               } catch (Throwable var307) {
                  var10000 = var307;
                  boolean var327 = false;
                  break;
               }

               var314 = var315;

               try {
                  var3.append("\n");
               } catch (Throwable var306) {
                  var10000 = var306;
                  boolean var328 = false;
                  break;
               }

               if (var0 > 0) {
                  var314 = var315;

                  try {
                     if (var3.length() <= var0) {
                        continue;
                     }
                  } catch (Throwable var309) {
                     var10000 = var309;
                     boolean var329 = false;
                     break;
                  }

                  var314 = var315;

                  try {
                     var3.delete(0, var3.length() - var0);
                  } catch (Throwable var305) {
                     var10000 = var305;
                     boolean var330 = false;
                     break;
                  }
               }
            }
         }

         Throwable var316 = var10000;

         label1414: {
            label1358: {
               try {
                  if (!al.a(var316)) {
                     var316.printStackTrace();
                  }
               } catch (Throwable var302) {
                  var10000 = var302;
                  boolean var332 = false;
                  break label1358;
               }

               label1355:
               try {
                  var3.append("\n[error:");
                  var3.append(var316.toString());
                  var3.append("]");
                  var2 = var3.toString();
                  break label1414;
               } catch (Throwable var301) {
                  var10000 = var301;
                  boolean var333 = false;
                  break label1355;
               }
            }

            Throwable var317 = var10000;
            if (var314 != null) {
               try {
                  var314.getOutputStream().close();
               } catch (IOException var294) {
                  var294.printStackTrace();
               }

               try {
                  var314.getInputStream().close();
               } catch (IOException var293) {
                  var293.printStackTrace();
               }

               try {
                  var314.getErrorStream().close();
               } catch (IOException var292) {
                  var292.printStackTrace();
               }
            }

            throw var317;
         }

         if (var314 != null) {
            try {
               var314.getOutputStream().close();
            } catch (IOException var297) {
               var297.printStackTrace();
            }

            try {
               var314.getInputStream().close();
            } catch (IOException var296) {
               var296.printStackTrace();
            }

            try {
               var314.getErrorStream().close();
            } catch (IOException var295) {
               var295.printStackTrace();
            }
         }

         return var2;
      }

      if (var315 != null) {
         try {
            var315.getOutputStream().close();
         } catch (IOException var300) {
            var300.printStackTrace();
         }

         try {
            var315.getInputStream().close();
         } catch (IOException var299) {
            var299.printStackTrace();
         }

         try {
            var315.getErrorStream().close();
         } catch (IOException var298) {
            var298.printStackTrace();
         }
      }

      return var319;
   }

   public static String a(long var0) {
      try {
         SimpleDateFormat var3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
         Date var2 = new Date(var0);
         return var3.format(var2);
      } catch (Exception var4) {
         return new Date().toString();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(File var0, int var1, boolean var2) {
      if (var0 != null && var0.exists() && var0.canRead()) {
         StringBuilder var3;
         BufferedReader var4;
         try {
            var3 = new StringBuilder();
            FileInputStream var5 = new FileInputStream(var0);
            InputStreamReader var6 = new InputStreamReader(var5, "utf-8");
            var4 = new BufferedReader(var6);
         } finally {
            ;
         }

         label502: {
            Throwable var10000;
            while (true) {
               try {
                  var98 = var4.readLine();
               } catch (Throwable var97) {
                  var10000 = var97;
                  boolean var10001 = false;
                  break;
               }

               if (var98 != null) {
                  try {
                     var3.append(var98);
                     var3.append("\n");
                  } catch (Throwable var96) {
                     var10000 = var96;
                     boolean var102 = false;
                     break;
                  }

                  if (var1 <= 0) {
                     continue;
                  }

                  try {
                     if (var3.length() <= var1) {
                        continue;
                     }
                  } catch (Throwable var95) {
                     var10000 = var95;
                     boolean var103 = false;
                     break;
                  }

                  if (!var2) {
                     try {
                        var3.delete(0, var3.length() - var1);
                        continue;
                     } catch (Throwable var92) {
                        var10000 = var92;
                        boolean var106 = false;
                        break;
                     }
                  }

                  try {
                     var3.delete(var1, var3.length());
                  } catch (Throwable var94) {
                     var10000 = var94;
                     boolean var104 = false;
                     break;
                  }
               }

               try {
                  var99 = var3.toString();
                  break label502;
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var105 = false;
                  break;
               }
            }

            Throwable var101 = var10000;
            BufferedReader var100 = var4;

            try {
               al.a(var101);
            } finally {
               if (var4 != null) {
                  try {
                     var100.close();
                  } catch (Exception var88) {
                     al.a(var88);
                  }
               }
            }

            return null;
         }

         try {
            var4.close();
         } catch (Exception var89) {
            al.a(var89);
         }

         return var99;
      } else {
         return null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(String var0) {
      if (var0.trim().equals("")) {
         return "";
      } else {
         try {
            if (a == null) {
               HashMap var1 = new HashMap();
               a = var1;
            }

            if (a.containsKey(var0)) {
               return a.get(var0);
            } else {
               String var4 = NativeCrashHandler.getInstance().getSystemProperty(var0);
               if (!TextUtils.isEmpty(var4) && !var4.equals("fail")) {
                  a.put(var0, var4);
               }

               return var4;
            }
         } catch (Throwable var3) {
            al.b(var3);
            return "fail";
         }
      }
   }

   public static String a(Thread var0) {
      if (var0 == null) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder();
         StackTraceElement[] var4 = var0.getStackTrace();
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3.append(var4[var1].toString());
            var3.append("\n");
         }

         return var3.toString();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(Throwable var0) {
      if (var0 == null) {
         return "";
      } else {
         try {
            StringWriter var2 = new StringWriter();
            PrintWriter var1 = new PrintWriter(var2);
            var0.printStackTrace(var1);
            return var2.getBuffer().toString();
         } catch (Throwable var4) {
            if (!al.a(var4)) {
               var4.printStackTrace();
            }

            return "fail";
         }
      }
   }

   public static String a(Date var0) {
      try {
         SimpleDateFormat var1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
         return var1.format(var0);
      } catch (Exception var2) {
         return new Date().toString();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Thread a(Runnable var0, String var1) {
      try {
         Thread var2 = new Thread(var0);
         var2.setName(var1);
         var2.start();
         return var2;
      } catch (Throwable var4) {
         al.e("[Util] Failed to start a thread to execute task with message: %s", var4.getMessage());
         return null;
      }
   }

   private static Map<String, String> a(int var0) {
      HashMap var3 = new HashMap(12);
      Map var5 = Thread.getAllStackTraces();
      if (var5 == null) {
         return null;
      } else {
         Thread var4 = Looper.getMainLooper().getThread();
         if (!var5.containsKey(var4)) {
            var5.put(var4, var4.getStackTrace());
         }

         Thread.currentThread().getId();
         StringBuilder var9 = new StringBuilder();

         for (Entry var10 : var5.entrySet()) {
            int var1 = 0;
            var9.setLength(0);
            if (var10.getValue() != null && ((StackTraceElement[])var10.getValue()).length != 0) {
               StackTraceElement[] var7 = (StackTraceElement[])var10.getValue();

               for (int var2 = var7.length; var1 < var2; var1++) {
                  StackTraceElement var8 = var7[var1];
                  if (var0 > 0 && var9.length() >= var0) {
                     StringBuilder var11 = new StringBuilder("\n[Stack over limit size :");
                     var11.append(var0);
                     var11.append(" , has been cut!]");
                     var9.append(var11.toString());
                     break;
                  }

                  var9.append(var8.toString());
                  var9.append("\n");
               }

               StringBuilder var12 = new StringBuilder();
               var12.append(((Thread)var10.getKey()).getName());
               var12.append("(");
               var12.append(((Thread)var10.getKey()).getId());
               var12.append(")");
               var3.put(var12.toString(), var9.toString());
            }
         }

         return var3;
      }
   }

   public static Map<String, PlugInBean> a(Parcel var0) {
      Bundle var4 = var0.readBundle();
      HashMap var10 = null;
      if (var4 == null) {
         return null;
      } else {
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         int var3 = (Integer)var4.get("pluginNum");
         byte var2 = 0;

         for (int var1 = 0; var1 < var3; var1++) {
            var5.add(var4.getString("pluginKey".concat(String.valueOf(var1))));
         }

         for (int var11 = 0; var11 < var3; var11++) {
            StringBuilder var7 = new StringBuilder("pluginVal");
            var7.append(var11);
            var7.append("plugInId");
            String var14 = var4.getString(var7.toString());
            StringBuilder var8 = new StringBuilder("pluginVal");
            var8.append(var11);
            var8.append("plugInUUID");
            String var15 = var4.getString(var8.toString());
            StringBuilder var9 = new StringBuilder("pluginVal");
            var9.append(var11);
            var9.append("plugInVersion");
            var6.add(new PlugInBean(var14, var4.getString(var9.toString()), var15));
         }

         if (var5.size() == var6.size()) {
            HashMap var13 = new HashMap(var5.size());
            int var12 = var2;

            while (true) {
               var10 = var13;
               if (var12 >= var5.size()) {
                  break;
               }

               var13.put(var5.get(var12), PlugInBean.class.cast(var6.get(var12)));
               var12++;
            }
         } else {
            al.e("map plugin parcel error!");
         }

         return var10;
      }
   }

   public static Map<String, String> a(boolean var0, int var1) {
      if (!var0) {
         al.c("get all thread stack not enable");
         return new HashMap<>();
      } else {
         Map var3 = a(var1);
         Object var2 = var3;
         if (var3 == null) {
            var2 = new HashMap();
         }

         return (Map<String, String>)var2;
      }
   }

   public static void a(Parcel var0, Map<String, PlugInBean> var1) {
      if (var1 != null && var1.size() > 0) {
         int var2 = var1.size();
         ArrayList var6 = new ArrayList(var2);
         ArrayList var5 = new ArrayList(var2);

         for (Entry var8 : var1.entrySet()) {
            var6.add(var8.getKey());
            var5.add(var8.getValue());
         }

         Bundle var9 = new Bundle();
         var9.putInt("pluginNum", var6.size());
         byte var4 = 0;
         var2 = 0;

         while (true) {
            int var3 = var4;
            if (var2 >= var6.size()) {
               while (var3 < var6.size()) {
                  StringBuilder var11 = new StringBuilder("pluginVal");
                  var11.append(var3);
                  var11.append("plugInId");
                  var9.putString(var11.toString(), ((PlugInBean)var5.get(var3)).a);
                  var11 = new StringBuilder("pluginVal");
                  var11.append(var3);
                  var11.append("plugInUUID");
                  var9.putString(var11.toString(), ((PlugInBean)var5.get(var3)).c);
                  var11 = new StringBuilder("pluginVal");
                  var11.append(var3);
                  var11.append("plugInVersion");
                  var9.putString(var11.toString(), ((PlugInBean)var5.get(var3)).b);
                  var3++;
               }

               var0.writeBundle(var9);
               return;
            }

            var9.putString("pluginKey".concat(String.valueOf(var2)), (String)var6.get(var2));
            var2++;
         }
      } else {
         var0.writeBundle(null);
      }
   }

   public static void a(Class<?> var0, String var1, Object var2) {
      try {
         Field var4 = var0.getDeclaredField(var1);
         var4.setAccessible(true);
         var4.set(null, var2);
      } catch (Exception var3) {
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(Context var0, String var1) {
      al.c("[Util] Try to lock file:%s (pid=%d | tid=%d)", var1, android.os.Process.myPid(), android.os.Process.myTid());

      try {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0.getFilesDir());
         var2.append(File.separator);
         var2.append(var1);
         String var3 = var2.toString();
         File var6 = new File(var3);
         if (var6.exists()) {
            if (System.currentTimeMillis() - var6.lastModified() < 10000L) {
               return false;
            }

            al.c("[Util] Lock file (%s) is expired, unlock it.", var1);
            b(var0, var1);
         }

         if (var6.createNewFile()) {
            al.c("[Util] Successfully locked file: %s (pid=%d | tid=%d)", var1, android.os.Process.myPid(), android.os.Process.myTid());
            return true;
         } else {
            al.c("[Util] Failed to locked file: %s (pid=%d | tid=%d)", var1, android.os.Process.myPid(), android.os.Process.myTid());
            return false;
         }
      } catch (Throwable var5) {
         al.a(var5);
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(File var0, File var1) {
      al.c("rqdp{  ZF start}");
      if (!b((File)var0, var1)) {
         return false;
      } else {
         ZipOutputStream var4 = null;
         boolean var86 = false /* VF: Semaphore variable */;

         FileInputStream var3;
         label454: {
            label455: {
               try {
                  var86 = true;
                  var3 = new FileInputStream((File)var0);
                  var86 = false;
               } finally {
                  if (var86) {
                     var99 = null;
                     var3 = var4;
                     break label455;
                  }
               }

               try {
                  FileOutputStream var6 = new FileOutputStream(var1);
                  BufferedOutputStream var5 = new BufferedOutputStream(var6);
                  var4 = new ZipOutputStream(var5);
               } finally {
                  ;
               }

               Throwable var10000;
               label442: {
                  try {
                     var4.setMethod(8);
                     ZipEntry var100 = new ZipEntry(var0.getName());
                     var4.putNextEntry(var100);
                     var98 = new byte[Math.max(5000, 1000)];
                  } catch (Throwable var96) {
                     var10000 = var96;
                     boolean var10001 = false;
                     break label442;
                  }

                  while (true) {
                     int var2;
                     try {
                        var2 = var3.read(var98);
                     } catch (Throwable var94) {
                        var10000 = var94;
                        boolean var104 = false;
                        break;
                     }

                     if (var2 <= 0) {
                        try {
                           var4.flush();
                           var4.closeEntry();
                           break label454;
                        } catch (Throwable var93) {
                           var10000 = var93;
                           boolean var106 = false;
                           break;
                        }
                     }

                     try {
                        var4.write(var98, 0, var2);
                     } catch (Throwable var95) {
                        var10000 = var95;
                        boolean var105 = false;
                        break;
                     }
                  }
               }

               var0 = var10000;
               var99 = var4;
            }

            try {
               if (!al.a((Throwable)var0)) {
                  var0.printStackTrace();
               }
            } finally {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (IOException var88) {
                     var88.printStackTrace();
                  }
               }

               if (var99 != null) {
                  try {
                     var99.close();
                  } catch (IOException var87) {
                     var87.printStackTrace();
                  }
               }

               al.c("rqdp{  ZF end}");
            }

            return false;
         }

         try {
            var3.close();
         } catch (IOException var90) {
            var90.printStackTrace();
         }

         try {
            var4.close();
         } catch (IOException var89) {
            var89.printStackTrace();
         }

         al.c("rqdp{  ZF end}");
         return true;
      }
   }

   public static boolean a(Runnable var0) {
      ak var1 = ak.a();
      if (var1 != null) {
         return var1.a(var0);
      } else {
         String[] var2 = var0.getClass().getName().split("\\.");
         return a(var0, var2[var2.length - 1]) != null;
      }
   }

   public static byte[] a(Parcelable var0) {
      Parcel var1 = Parcel.obtain();
      var0.writeToParcel(var1, 0);
      byte[] var2 = var1.marshall();
      var1.recycle();
      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(String var0, String var1) {
      if (var0 != null && var0.length() != 0) {
         al.c("rqdp{  ZF start}");

         ByteArrayInputStream var3;
         ByteArrayOutputStream var4;
         try {
            byte[] var63 = var0.getBytes("UTF-8");
            var3 = new ByteArrayInputStream(var63);
            var4 = new ByteArrayOutputStream();
            var64 = new ZipOutputStream(var4);
         } finally {
            ;
         }

         label332: {
            Throwable var10000;
            label324: {
               try {
                  var64.setMethod(8);
                  ZipEntry var5 = new ZipEntry(var1);
                  var64.putNextEntry(var5);
                  var65 = new byte[1024];
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var10001 = false;
                  break label324;
               }

               while (true) {
                  int var2;
                  try {
                     var2 = var3.read(var65);
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var68 = false;
                     break;
                  }

                  if (var2 <= 0) {
                     try {
                        var64.closeEntry();
                        var64.flush();
                        var64.finish();
                        var67 = var4.toByteArray();
                        break label332;
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var70 = false;
                        break;
                     }
                  }

                  try {
                     var64.write(var65, 0, var2);
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var69 = false;
                     break;
                  }
               }
            }

            Throwable var66 = var10000;

            try {
               if (!al.a(var66)) {
                  var66.printStackTrace();
               }
            } finally {
               if (var64 != null) {
                  try {
                     var64.close();
                  } catch (IOException var55) {
                     var55.printStackTrace();
                  }
               }

               al.c("rqdp{  ZF end}");
            }

            return null;
         }

         try {
            var64.close();
         } catch (IOException var56) {
            var56.printStackTrace();
         }

         al.c("rqdp{  ZF end}");
         return var67;
      } else {
         return null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(byte[] var0) {
      if (var0 == null) {
         return var0;
      } else {
         al.c("[Util] Zip %d bytes data with type %s", var0.length, "Gzip");

         try {
            return bh.a().a(var0);
         } catch (Throwable var2) {
            if (!al.a(var2)) {
               var2.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static long b() {
      int var0;
      long var1;
      try {
         var1 = (System.currentTimeMillis() + (long)TimeZone.getDefault().getRawOffset()) / 86400000L;
         var0 = TimeZone.getDefault().getRawOffset();
      } catch (Throwable var5) {
         if (!al.a(var5)) {
            var5.printStackTrace();
         }

         return -1L;
      }

      return var1 * 86400000L - (long)var0;
   }

   public static BufferedReader b(String var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         try {
            File var2 = new File(var0, var1);
            return var2.exists() && var2.canRead() ? a(var2) : null;
         } catch (NullPointerException var3) {
            al.a(var3);
            return null;
         }
      }
   }

   public static String b(Throwable var0) {
      if (var0 == null) {
         return "";
      } else {
         StringWriter var2 = new StringWriter();
         PrintWriter var1 = new PrintWriter(var2);
         var0.printStackTrace(var1);
         var1.flush();
         return var2.toString();
      }
   }

   public static Map<String, String> b(Parcel var0) {
      Bundle var2 = var0.readBundle();
      HashMap var5 = null;
      if (var2 == null) {
         return null;
      } else {
         ArrayList var3 = var2.getStringArrayList("keys");
         ArrayList var4 = var2.getStringArrayList("values");
         int var1 = 0;
         if (var3 != null && var4 != null && var3.size() == var4.size()) {
            HashMap var6 = new HashMap(var3.size());

            while (true) {
               var5 = var6;
               if (var1 >= var3.size()) {
                  break;
               }

               var6.put(var3.get(var1), var4.get(var1));
               var1++;
            }
         } else {
            al.e("map parcel error!");
         }

         return var5;
      }
   }

   public static void b(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         var3.printStackTrace();
      }
   }

   public static void b(Parcel var0, Map<String, String> var1) {
      if (var1 != null && var1.size() > 0) {
         int var2 = var1.size();
         ArrayList var3 = new ArrayList(var2);
         ArrayList var4 = new ArrayList(var2);

         for (Entry var6 : var1.entrySet()) {
            var3.add(var6.getKey());
            var4.add(var6.getValue());
         }

         Bundle var7 = new Bundle();
         var7.putStringArrayList("keys", var3);
         var7.putStringArrayList("values", var4);
         var0.writeBundle(var7);
      } else {
         var0.writeBundle(null);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean b(Context var0, String var1) {
      al.c("[Util] Try to unlock file: %s (pid=%d | tid=%d)", var1, android.os.Process.myPid(), android.os.Process.myTid());

      try {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0.getFilesDir());
         var2.append(File.separator);
         var2.append(var1);
         String var6 = var2.toString();
         File var5 = new File(var6);
         if (var5.exists()) {
            if (var5.delete()) {
               al.c("[Util] Successfully unlocked file: %s (pid=%d | tid=%d)", var1, android.os.Process.myPid(), android.os.Process.myTid());
               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      } catch (Throwable var4) {
         al.a(var4);
         return false;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean b(File var0, File var1) {
      if (var0 == null || var1 == null || var0.equals(var1)) {
         al.d("rqdp{  err ZF 1R!}");
         return false;
      } else if (var0.exists() && var0.canRead()) {
         label63:
         try {
            if (var1.getParentFile() != null && !var1.getParentFile().exists()) {
               var1.getParentFile().mkdirs();
            }

            if (!var1.exists()) {
               var1.createNewFile();
            }
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }
            break label63;
         }

         return var1.exists() && var1.canWrite();
      } else {
         al.d("rqdp{  !sFile.exists() || !sFile.canRead(),pls check ,return!}");
         return false;
      }
   }

   public static boolean b(String var0) {
      return var0 == null || var0.trim().length() <= 0;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] b(byte[] var0) {
      if (var0 == null) {
         return var0;
      } else {
         al.c("[Util] Unzip %d bytes data with type %s", var0.length, "Gzip");

         try {
            return bh.a().b(var0);
         } catch (Throwable var2) {
            if (var2.getMessage() != null && var2.getMessage().contains("Not in GZIP format")) {
               al.d(var2.getMessage());
            } else if (!al.a(var2)) {
               var2.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c(byte[] var0) {
      if (var0 != null && var0.length != 0) {
         Throwable var10000;
         label256: {
            byte[] var36;
            try {
               MessageDigest var2 = MessageDigest.getInstance("SHA-1");
               var2.update(var0);
               var36 = var2.digest();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label256;
            }

            if (var36 == null) {
               return "";
            }

            try {
               var34 = new StringBuffer();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var37 = false;
               break label256;
            }

            int var1 = 0;

            while (true) {
               String var3;
               try {
                  if (var1 >= var36.length) {
                     break;
                  }

                  var3 = Integer.toHexString(var36[var1] & 255);
                  if (var3.length() == 1) {
                     var34.append("0");
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var38 = false;
                  break label256;
               }

               try {
                  var34.append(var3);
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var39 = false;
                  break label256;
               }

               var1++;
            }

            label228:
            try {
               return var34.toString().toUpperCase();
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var40 = false;
               break label228;
            }
         }

         Throwable var35 = var10000;
         if (!al.a(var35)) {
            var35.printStackTrace();
         }

         return null;
      } else {
         return "NULL";
      }
   }

   public static void c(String var0) {
      if (var0 != null) {
         File var1 = new File(var0);
         if (var1.isFile() && var1.exists() && var1.canWrite()) {
            var1.delete();
         }
      }
   }

   public static void c(String var0, String var1) {
      if (aa.b() != null && aa.b().O != null) {
         aa.b().O.edit().putString(var0, var1).apply();
      }
   }

   public static byte[] c(long var0) {
      try {
         return String.valueOf(var0).getBytes("utf-8");
      } catch (UnsupportedEncodingException var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public static long d(byte[] var0) {
      if (var0 == null) {
         return -1L;
      } else {
         try {
            String var3 = new String(var0, "utf-8");
            return Long.parseLong(var3);
         } catch (UnsupportedEncodingException var4) {
            var4.printStackTrace();
            return -1L;
         }
      }
   }

   public static String d(String var0, String var1) {
      return aa.b() != null && aa.b().O != null ? aa.b().O.getString(var0, var1) : "";
   }

   public static boolean d(String var0) {
      if (b(var0)) {
         return false;
      } else if (var0.length() > 255) {
         al.a("URL(%s)'s length is larger than 255.", var0);
         return false;
      } else if (!var0.toLowerCase().startsWith("http")) {
         al.a("URL(%s) is not start with \"http\".", var0);
         return false;
      } else {
         return true;
      }
   }
}

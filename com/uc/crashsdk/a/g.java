package com.uc.crashsdk.a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.uc.crashsdk.JNIBridge;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.util.ArrayList;

public class g {
   static final boolean a = true;
   private static Context b;
   private static String c;
   private static String d;
   private static String e;
   private static String f;
   private static String g;
   private static boolean h;
   private static final Object i = new Object();
   private static final char[] j = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

   public static long a(String var0, boolean var1) {
      boolean var2 = a(var0);
      long var3 = 0L;
      if (!var2) {
         long var5;
         try {
            var5 = Long.parseLong(var0.trim());
         } catch (NumberFormatException var7) {
            if (var1) {
               a(var7, false);
            }

            return 0L;
         }

         if (var5 >= 0L) {
            var3 = var5;
         }

         return var3;
      } else {
         return 0L;
      }
   }

   public static Context a() {
      return b;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(File var0, int var1, boolean var2) {
      FileInputStream var3;
      try {
         var3 = new FileInputStream(var0);
      } finally {
         ;
      }

      FileInputStream var4;
      label142: {
         Throwable var10000;
         label143: {
            try {
               var26 = new byte[var1];
               var1 = var3.read(var26);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var10001 = false;
               break label143;
            }

            var4 = var3;
            if (var1 <= 0) {
               break label142;
            }

            try {
               var28 = new String(var26, 0, var1);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var34 = false;
               break label143;
            }

            a(var3);
            return var28;
         }

         Throwable var31 = var10000;
         Throwable var30 = var31;
         var4 = var3;
         if (var2) {
            boolean var9 = false /* VF: Semaphore variable */;

            try {
               var9 = true;
               a(var30, false);
               var9 = false;
            } finally {
               if (var9) {
                  a(var3);
               }
            }

            var4 = var3;
         }
      }

      a(var4);
      return null;
   }

   public static String a(String var0, String var1, boolean var2) {
      boolean var3 = new File(var0).exists();
      Object var5 = null;
      String var4 = (String)var5;
      if (var3) {
         var4 = com.uc.crashsdk.a.b.a(var0);
         if (a(var4)) {
            var4 = (String)var5;
         } else {
            label19: {
               var0 = var4;
               if (var2) {
                  var0 = var4.trim();
                  var4 = (String)var5;
                  if (!var0.toLowerCase().startsWith("http")) {
                     break label19;
                  }
               }

               var4 = var0;
            }
         }
      }

      if (var4 != null) {
         var1 = var4;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String a(String[] var0) {
      boolean var53 = false /* VF: Semaphore variable */;

      BufferedReader var1;
      InputStreamReader var2;
      label258: {
         label259: {
            try {
               var53 = true;
               var0 = Runtime.getRuntime().exec(var0);
               var2 = new InputStreamReader(var0.getInputStream());
               var53 = false;
            } finally {
               if (var53) {
                  var1 = null;
                  var2 = null;
                  break label259;
               }
            }

            try {
               var1 = new BufferedReader(var2, 512);
            } finally {
               ;
            }

            Throwable var10000;
            label248: {
               try {
                  var61 = new StringBuilder();
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var10001 = false;
                  break label248;
               }

               while (true) {
                  String var3;
                  try {
                     var3 = var1.readLine();
                  } catch (Throwable var57) {
                     var10000 = var57;
                     boolean var65 = false;
                     break;
                  }

                  if (var3 == null) {
                     try {
                        var0 = var61.toString().trim();
                        break label258;
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var67 = false;
                        break;
                     }
                  }

                  try {
                     var61.append(var3);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var66 = false;
                     break;
                  }
               }
            }

            var0 = var10000;
         }

         try {
            a((Throwable)var0, false);
         } finally {
            a(var1);
            a(var2);
         }

         return null;
      }

      a(var1);
      a(var2);
      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ArrayList<String> a(File var0, int var1) {
      ArrayList var7 = new ArrayList();
      Object var6 = null;
      boolean var34 = false /* VF: Semaphore variable */;

      BufferedReader var4;
      label222: {
         FileReader var5;
         label226: {
            label227: {
               try {
                  var34 = true;
                  var5 = new FileReader((File)var0);
                  var34 = false;
               } finally {
                  if (var34) {
                     var4 = null;
                     var5 = (FileReader)var6;
                     break label227;
                  }
               }

               try {
                  var4 = new BufferedReader(var5, 512);
               } finally {
                  ;
               }

               int var2 = 0;

               Throwable var10000;
               while (true) {
                  try {
                     var40 = var4.readLine();
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var10001 = false;
                     break;
                  }

                  if (var40 == null) {
                     break label226;
                  }

                  try {
                     var7.add(var40);
                  } catch (Throwable var37) {
                     var10000 = var37;
                     boolean var45 = false;
                     break;
                  }

                  int var3 = var2 + 1;
                  var2 = var3;
                  if (var1 > 0) {
                     var2 = var3;
                     if (var3 >= var1) {
                        break label226;
                     }
                  }
               }

               var0 = var10000;
            }

            boolean var13 = false /* VF: Semaphore variable */;

            try {
               var13 = true;
               a((Throwable)var0, false);
               var13 = false;
            } finally {
               if (var13) {
                  a(var5);
                  a(var4);
               }
            }

            a(var5);
            break label222;
         }

         a(var5);
      }

      a(var4);
      return var7;
   }

   public static void a(int var0) {
      if (var0 != 800) {
         if (!a) {
            throw new AssertionError();
         }
      } else {
         l();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0) {
      if (b != null) {
         com.uc.crashsdk.a.a.b("mContext is existed");
      }

      b = var0;
      ApplicationInfo var8 = var0.getApplicationInfo();
      c = var8.dataDir;
      d = var8.sourceDir;

      Throwable var10000;
      label71: {
         try {
            Field var1 = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            var1.setAccessible(true);
            var9 = var1.get(var8);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label71;
         }

         if (var9 == null) {
            return;
         }

         label60:
         try {
            if (var9 instanceof String) {
               e = (String)var9;
            }

            return;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var11 = false;
            break label60;
         }
      }

      Throwable var10 = var10000;
      a(var10, false);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (Throwable var2) {
            a(var2, true);
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(File var0, File var1) {
      byte[] var6 = new byte[524288];
      File var3 = var1.getParentFile();
      if (!var3.exists()) {
         var3.mkdirs();
      }

      var3 = var1;
      if (var1.isDirectory()) {
         var3 = new File(var1, var0.getName());
      }

      Object var5 = null;
      boolean var23 = false /* VF: Semaphore variable */;

      label182: {
         FileInputStream var4;
         try {
            var23 = true;
            var4 = new FileInputStream((File)var0);
            var23 = false;
         } finally {
            if (var23) {
               var28 = null;
               var30 = (FileInputStream)var5;
               break label182;
            }
         }

         try {
            var28 = new FileOutputStream(var3);
         } finally {
            ;
         }

         Throwable var10000;
         while (true) {
            int var2;
            try {
               var2 = var4.read(var6);
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break;
            }

            if (var2 == -1) {
               a(var4);
               a(var28);
               return;
            }

            try {
               var28.write(var6, 0, var2);
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var33 = false;
               break;
            }
         }

         var0 = var10000;
         var30 = var4;
      }

      a(var30);
      a(var28);
      throw var0;
   }

   public static void a(Throwable var0) {
      a(var0, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(Throwable var0, boolean var1) {
      if (!var1) {
         try {
            if (!com.uc.crashsdk.g.M()) {
               return;
            }
         } catch (Throwable var7) {
            boolean var10001 = false;
            return;
         }
      }

      try {
         var0.printStackTrace();
      } catch (Throwable var6) {
         boolean var8 = false;
         return;
      }
   }

   public static boolean a(File var0) {
      if (var0.isDirectory()) {
         String[] var3 = var0.list();
         if (var3 != null) {
            int var2 = var3.length;

            for (int var1 = 0; var1 < var2; var1++) {
               if (!a(new File(var0, var3[var1]))) {
                  return false;
               }
            }
         }
      }

      return var0.delete();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(File var0, String var1) {
      boolean var2 = false;
      Object var3 = null;

      FileWriter var4;
      try {
         var4 = new FileWriter(var0);
      } catch (Throwable var16) {
         Throwable var17 = var16;

         try {
            a(var17, false);
            return var2;
         } finally {
            a((Closeable)var3);
         }
      }

      try {
         var4.write(var1, 0, var1.length());
      } finally {
         ;
      }

      var2 = true;
      a(var4);
      return var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(File var0, byte[] var1) {
      boolean var2 = false;
      Object var3 = null;

      FileOutputStream var4;
      try {
         var4 = new FileOutputStream(var0);
      } catch (Throwable var16) {
         Throwable var17 = var16;

         try {
            a(var17, false);
            return var2;
         } finally {
            a((Closeable)var3);
         }
      }

      try {
         var4.write(var1);
         var4.flush();
      } finally {
         ;
      }

      var2 = true;
      a(var4);
      return var2;
   }

   public static boolean a(String var0) {
      return var0 == null || var0.trim().length() == 0;
   }

   public static boolean a(StringBuffer var0) {
      return var0 == null || var0.length() == 0;
   }

   public static String b() {
      return c;
   }

   public static void b(File var0) {
      a(var0, "");
   }

   public static void b(Throwable var0) {
      a(var0, true);
   }

   public static boolean b(String var0) {
      return !a(var0);
   }

   public static String c() {
      return d;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c(File var0) {
      boolean var2 = var0.exists();
      String var4 = "";
      if (!var2) {
         return "";
      } else {
         Object var5 = null;

         FileInputStream var3;
         try {
            var3 = new FileInputStream(var0);
         } finally {
            ;
         }

         label256: {
            Throwable var10000;
            label242: {
               try {
                  var5 = new byte[256];
                  var49 = new StringBuilder();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var10001 = false;
                  break label242;
               }

               while (true) {
                  int var1;
                  try {
                     var1 = var3.read((byte[])var5);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var53 = false;
                     break;
                  }

                  if (var1 <= 0) {
                     try {
                        var51 = var49.toString();
                        break label256;
                     } catch (Throwable var45) {
                        var10000 = var45;
                        boolean var55 = false;
                        break;
                     }
                  }

                  try {
                     String var6 = new String((byte[])var5, 0, var1);
                     var49.append(var6);
                  } catch (Throwable var47) {
                     var10000 = var47;
                     boolean var54 = false;
                     break;
                  }
               }
            }

            Throwable var50 = var10000;

            try {
               a(var50, false);
            } finally {
               a(var3);
            }

            return var4;
         }

         a(var3);
         return var51;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String c(String var0) {
      Exception var10000;
      label46: {
         int var4;
         StringBuilder var7;
         byte[] var16;
         try {
            byte[] var12 = var0.getBytes("utf-8");
            MessageDigest var6 = MessageDigest.getInstance("MD5");
            var6.update(var12);
            var16 = var6.digest();
            var4 = var16.length;
            var7 = new StringBuilder(var4 * 2);
         } catch (Exception var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label46;
         }

         for (int var3 = 0; var3 < var4 + 0; var3++) {
            byte var5 = var16[var3];

            try {
               var13 = j;
            } catch (Exception var10) {
               var10000 = var10;
               boolean var17 = false;
               break label46;
            }

            char var2 = var13[(var5 & 240) >> 4];
            char var1 = var13[var5 & 15];

            try {
               var7.append(var2);
               var7.append(var1);
            } catch (Exception var9) {
               var10000 = var9;
               boolean var18 = false;
               break label46;
            }
         }

         try {
            return var7.toString();
         } catch (Exception var8) {
            var10000 = var8;
            boolean var19 = false;
         }
      }

      Exception var14 = var10000;
      com.uc.crashsdk.a.a.a("crashsdk", "getMD5: ", var14);
      return null;
   }

   public static String d() {
      String var0 = e;
      return var0 != null ? var0 : "";
   }

   public static String d(File var0) {
      return a(var0, 64, true);
   }

   public static boolean e() {
      return g() ? true : f();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] e(File var0) {
      boolean var1 = var0.exists();
      Object var3 = null;
      if (!var1) {
         return null;
      } else {
         FileInputStream var4;
         byte[] var19;
         try {
            var19 = new byte[(int)var0.length()];
            var4 = new FileInputStream(var0);
         } catch (Throwable var16) {
            Throwable var2 = var16;
            Object var17 = null;

            try {
               a(var2, false);
            } finally {
               a((Closeable)var17);
            }

            return (byte[])var3;
         }

         try {
            var4.read(var19);
         } finally {
            ;
         }

         a(var4);
         return var19;
      }
   }

   public static boolean f() {
      return Build.TAGS != null && Build.TAGS.contains("test-keys");
   }

   public static boolean g() {
      String var1 = i();
      if (!a(var1)) {
         int var0 = var1.indexOf(" root ");
         if (var0 > 0) {
            var1 = var1.substring(0, var0);
            if (var1.contains("x") || var1.contains("s")) {
               return true;
            }
         }
      }

      return false;
   }

   public static String h() {
      l();
      return a(f) ? "" : f;
   }

   public static String i() {
      l();
      return a(g) ? "" : g;
   }

   public static void j() {
      com.uc.crashsdk.a.f.a(0, new e(800), 15000L);
   }

   public static void k() {
      if (com.uc.crashsdk.b.d && h) {
         JNIBridge.set(123, f);
         JNIBridge.set(124, g);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void l() {
      if (!h) {
         Object var1 = i;
         synchronized (var1){} // $VF: monitorenter 

         label304: {
            Throwable var10000;
            label305: {
               try {
                  if (h) {
                     // $VF: monitorexit
                     return;
                  }
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var10001 = false;
                  break label305;
               }

               label293: {
                  int var0;
                  String var46;
                  try {
                     var46 = a(new String[]{"sh", "-c", "type su"});
                     if (a(var46)) {
                        break label293;
                     }

                     var46 = var46.trim();
                     var0 = var46.indexOf(32);
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var50 = false;
                     break label305;
                  }

                  label288:
                  if (var0 > 0) {
                     try {
                        if (!var46.contains("/su")) {
                           break label288;
                        }

                        var0 = var46.indexOf(47, var0 + 1);
                     } catch (Throwable var42) {
                        var10000 = var42;
                        boolean var51 = false;
                        break label305;
                     }

                     if (var0 > 0) {
                        try {
                           var46 = var46.substring(var0);
                           f = var46;
                           var46 = a(new String[]{"ls", "-l", var46});
                           if (!a(var46)) {
                              g = var46.trim();
                           }
                        } catch (Throwable var41) {
                           var10000 = var41;
                           boolean var52 = false;
                           break label305;
                        }
                     }
                  }
               }

               label279:
               try {
                  h = true;
                  // $VF: monitorexit
                  break label304;
               } catch (Throwable var40) {
                  var10000 = var40;
                  boolean var53 = false;
                  break label279;
               }
            }

            while (true) {
               Throwable var49 = var10000;

               try {
                  // $VF: monitorexit
                  throw var49;
               } catch (Throwable var39) {
                  var10000 = var39;
                  boolean var54 = false;
                  continue;
               }
            }
         }

         k();
      }
   }
}

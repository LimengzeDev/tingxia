package io.objectbox.internal;

import io.objectbox.BoxStore;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.Arrays;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.greenrobot.essentials.io.IoUtils;

public class NativeLibraryLoader {
   private static final String OBJECTBOX_JNI = "objectbox-jni";

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static {
      boolean var0;
      boolean var1;
      String var3;
      String var5;
      String var6;
      String var19;
      label80: {
         label87: {
            StringBuilder var2 = new StringBuilder();
            var2.append("objectbox-jni");
            var2.append(".so");
            var3 = var2.toString();
            var6 = System.getProperty("java.vendor");
            var5 = System.getProperty("os.name").toLowerCase();
            var1 = var6.contains("Android");
            label77:
            if (!var1) {
               if (var5.contains("mac")) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append("objectbox-jni");
                  var13.append("-macos");
                  var3 = var13.toString();
                  StringBuilder var14 = new StringBuilder();
                  var14.append("lib");
                  var14.append(var3);
                  var14.append(".dylib");
                  var19 = var14.toString();
                  checkUnpackLib(var19);
               } else {
                  StringBuilder var16 = new StringBuilder();
                  var16.append("-");
                  var16.append(getCpuArch());
                  var19 = var16.toString();
                  if (!var5.contains("windows")) {
                     if (var5.contains("linux")) {
                        StringBuilder var26 = new StringBuilder();
                        var26.append("objectbox-jni");
                        var26.append("-linux");
                        var26.append(var19);
                        var3 = var26.toString();
                        StringBuilder var20 = new StringBuilder();
                        var20.append("lib");
                        var20.append(var3);
                        var20.append(".so");
                        var19 = var20.toString();
                        checkUnpackLib(var19);
                        var0 = true;
                        break label87;
                     }
                     break label77;
                  }

                  StringBuilder var25 = new StringBuilder();
                  var25.append("objectbox-jni");
                  var25.append("-windows");
                  var25.append(var19);
                  var3 = var25.toString();
                  StringBuilder var18 = new StringBuilder();
                  var18.append(var3);
                  var18.append(".dll");
                  var19 = var18.toString();
                  checkUnpackLib(var19);
               }

               var0 = false;
               break label87;
            }

            var19 = "objectbox-jni";
            var0 = true;
            break label80;
         }

         var3 = var19;
         var19 = var3;
      }

      label84: {
         UnsatisfiedLinkError var10000;
         label85: {
            File var29;
            try {
               var29 = new File(var3);
               if (var29.exists()) {
                  System.load(var29.getAbsolutePath());
                  break label84;
               }
            } catch (UnsatisfiedLinkError var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label85;
            }

            if (var1) {
               try {
                  if (!loadLibraryAndroid()) {
                     System.loadLibrary(var19);
                  }
                  break label84;
               } catch (UnsatisfiedLinkError var10) {
                  var10000 = var10;
                  boolean var31 = false;
               }
            } else {
               try {
                  PrintStream var7 = System.err;
                  StringBuilder var28 = new StringBuilder();
                  var28.append("File not available: ");
                  var28.append(var29.getAbsolutePath());
                  var7.println(var28.toString());
                  System.loadLibrary(var19);
                  break label84;
               } catch (UnsatisfiedLinkError var11) {
                  var10000 = var11;
                  boolean var32 = false;
               }
            }

            UnsatisfiedLinkError var21 = var10000;
            if (!var1 && var0) {
               try {
                  if (!loadLibraryAndroid()) {
                     System.loadLibrary("objectbox-jni");
                  }
                  break label84;
               } catch (UnsatisfiedLinkError var8) {
                  var10000 = var8;
                  boolean var34 = false;
               }
            } else {
               try {
                  throw var21;
               } catch (UnsatisfiedLinkError var9) {
                  var10000 = var9;
                  boolean var33 = false;
               }
            }
         }

         UnsatisfiedLinkError var27 = var10000;
         var19 = System.getProperty("os.arch");
         if (var1) {
            var19 = String.format(
               "[ObjectBox] Android failed to load native library, check your APK/App Bundle includes a supported ABI or use ReLinker https://docs.objectbox.io/android/app-bundle-and-split-apk (vendor=%s,os=%s,os.arch=%s,SUPPORTED_ABIS=%s)",
               var6,
               var5,
               var19,
               getSupportedABIsAndroid()
            );
         } else {
            var19 = String.format(
               "[ObjectBox] Loading native library failed, please report this to us: vendor=%s,os=%s,os.arch=%s,model=%s,linux=%s,machine=%s",
               var6,
               var5,
               var19,
               System.getProperty("sun.arch.data.model"),
               var0,
               getCpuArchOSOrNull()
            );
         }

         throw new LinkageError(var19, var27);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void checkUnpackLib(String var0) {
      StringBuilder var4 = new StringBuilder();
      var4.append("/native/");
      var4.append(var0);
      String var53 = var4.toString();
      URL var5 = NativeLibraryLoader.class.getResource(var53);
      if (var5 == null) {
         PrintStream var52 = System.err;
         StringBuilder var58 = new StringBuilder();
         var58.append("Not available in classpath: ");
         var58.append(var53);
         var52.println(var58.toString());
      } else {
         File var54 = new File(var0);

         IOException var10000;
         label279: {
            long var2;
            try {
               var56 = var5.openConnection();
               int var1 = var56.getContentLength();
               var2 = var56.getLastModified();
               if (var54.exists() && var54.length() == (long)var1 && var54.lastModified() == var2) {
                  return;
               }
            } catch (IOException var49) {
               var10000 = var49;
               boolean var10001 = false;
               break label279;
            }

            try {
               var50 = new BufferedInputStream(var56.getInputStream());
            } catch (IOException var48) {
               var10000 = var48;
               boolean var60 = false;
               break label279;
            }

            label280: {
               label264: {
                  try {
                     FileOutputStream var6 = new FileOutputStream(var54);
                     var57 = new BufferedOutputStream(var6);
                  } catch (Throwable var47) {
                     var10000 = var47;
                     boolean var61 = false;
                     break label264;
                  }

                  try {
                     IoUtils.copyAllBytes(var50, var57);
                     break label280;
                  } finally {
                     label250:
                     try {
                        IoUtils.safeClose(var57);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        boolean var62 = false;
                        break label250;
                     }
                  }
               }

               Throwable var55 = var10000;

               try {
                  IoUtils.safeClose(var50);
                  throw var55;
               } catch (IOException var42) {
                  var10000 = var42;
                  boolean var63 = false;
                  break label279;
               }
            }

            try {
               IoUtils.safeClose(var50);
            } catch (IOException var45) {
               var10000 = var45;
               boolean var64 = false;
               break label279;
            }

            if (var2 <= 0L) {
               return;
            }

            try {
               var54.setLastModified(var2);
               return;
            } catch (IOException var44) {
               var10000 = var44;
               boolean var65 = false;
            }
         }

         IOException var51 = var10000;
         var51.printStackTrace();
      }
   }

   public static void ensureLoaded() {
   }

   private static String getCpuArch() {
      String var3;
      String var4;
      String var6;
      label79: {
         var6 = System.getProperty("os.arch");
         String var5 = "arm64";
         var4 = "x64";
         String var1 = var6;
         if (var6 != null) {
            String var2 = var6.toLowerCase();
            if (var2.equalsIgnoreCase("amd64") || var2.equalsIgnoreCase("x86_64")) {
               var6 = "x64";
               var3 = var2;
               break label79;
            }

            if (var2.equalsIgnoreCase("x86")) {
               var6 = "x86";
               var3 = var2;
               break label79;
            }

            var3 = var2;
            var6 = var5;
            if ("aarch64".equals(var2)) {
               break label79;
            }

            var3 = var2;
            var6 = var5;
            if (var2.startsWith("armv8")) {
               break label79;
            }

            if (var2.startsWith("arm64")) {
               var3 = var2;
               var6 = var5;
               break label79;
            }

            var1 = var2;
            if (var2.startsWith("arm")) {
               label61: {
                  label60: {
                     label59: {
                        if (!var2.startsWith("armv7") && !var2.startsWith("armeabi-v7")) {
                           if (var2.startsWith("armv6")) {
                              break label60;
                           }

                           if (!"arm".equals(var2)) {
                              break label59;
                           }

                           var6 = getCpuArchOSOrNull();
                           if (var6 == null) {
                              break label59;
                           }

                           var6 = var6.toLowerCase();
                           if (!var6.startsWith("armv7")) {
                              if (var6.startsWith("armv6")) {
                                 break label60;
                              }
                              break label59;
                           }
                        }

                        var1 = "armv7";
                        break label61;
                     }

                     var1 = null;
                     break label61;
                  }

                  var1 = "armv6";
               }

               var3 = var2;
               var6 = var1;
               if (var1 == null) {
                  System.err
                     .printf(
                        "[ObjectBox] 32-bit ARM os.arch unknown (will use %s), please report this to us: os.arch=%s, machine=%s%n",
                        "armv6",
                        var2,
                        getCpuArchOSOrNull()
                     );
                  var6 = "armv6";
                  var3 = var2;
               }
               break label79;
            }
         }

         var6 = null;
         var3 = var1;
      }

      String var11 = var6;
      if (var6 == null) {
         var11 = System.getProperty("sun.arch.data.model");
         if ("64".equals(var11)) {
            var6 = var4;
         } else if ("32".equals(var11)) {
            var6 = "x86";
         } else {
            var6 = "unknown";
         }

         System.err
            .printf(
               "[ObjectBox] os.arch unknown (will use %s), please report this to us: os.arch=%s, model=%s, machine=%s%n",
               var6,
               var3,
               var11,
               getCpuArchOSOrNull()
            );
         var11 = var6;
      }

      return var11;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Nullable
   private static String getCpuArchOSOrNull() {
      String var1 = null;

      Process var4;
      try {
         var4 = Runtime.getRuntime().exec("uname -m");
      } catch (Exception var11) {
         boolean var10001 = false;
         return var1;
      }

      BufferedReader var2;
      try {
         var2 = new BufferedReader;
      } catch (Exception var10) {
         boolean var13 = false;
         return var1;
      }

      InputStreamReader var3;
      try {
         var3 = new InputStreamReader;
      } catch (Exception var9) {
         boolean var14 = false;
         return var1;
      }

      try {
         var3./* $VF: Unable to resugar constructor */<init>(var4.getInputStream());
      } catch (Exception var8) {
         boolean var15 = false;
         return var1;
      }

      try {
         var2./* $VF: Unable to resugar constructor */<init>(var3);
      } catch (Exception var7) {
         boolean var16 = false;
         return var1;
      }

      try {
         var1 = var2.readLine();
      } catch (Exception var6) {
         boolean var17 = false;
         return var1;
      }

      try {
         var2.close();
      } catch (Exception var5) {
         boolean var18 = false;
         return var1;
      }

      return var1;
   }

   @Nonnull
   private static String getSupportedABIsAndroid() {
      Object var0 = null;

      String[] var1;
      try {
         var1 = (String[])Class.forName("android.os.Build").getField("SUPPORTED_ABIS").get(null);
      } catch (IllegalAccessException | ClassNotFoundException | NoSuchFieldException var2) {
         return var0 != null ? Arrays.toString((Object[])var0) : "";
      }

      return var1 != null ? Arrays.toString((Object[])var1) : "";
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean loadLibraryAndroid() {
      if (BoxStore.getContext() == null) {
         return false;
      } else {
         Class var0;
         Object var1;
         try {
            var0 = Class.forName("android.content.Context");
            var1 = BoxStore.getRelinker();
         } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var5) {
            boolean var10001 = false;
            return false;
         }

         if (var1 == null) {
            try {
               Class.forName("com.getkeepsafe.relinker.ReLinker")
                  .getMethod("loadLibrary", var0, String.class, String.class)
                  .invoke(null, BoxStore.getContext(), "objectbox-jni", "3.5.0");
            } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var4) {
               boolean var6 = false;
               return false;
            }
         } else {
            try {
               BoxStore.getRelinker()
                  .getClass()
                  .getMethod("loadLibrary", var0, String.class, String.class)
                  .invoke(BoxStore.getRelinker(), BoxStore.getContext(), "objectbox-jni", "3.5.0");
            } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var3) {
               boolean var7 = false;
               return false;
            }
         }

         try {
            return true;
         } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var2) {
            boolean var8 = false;
            return false;
         }
      }
   }
}

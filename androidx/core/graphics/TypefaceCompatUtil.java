package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Process;
import androidx.core.provider.FontsContractCompat;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class TypefaceCompatUtil {
   private static final String CACHE_FILE_PREFIX = ".font";
   private static final String TAG = "TypefaceCompatUtil";

   private TypefaceCompatUtil() {
   }

   public static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ByteBuffer copyToDirectBuffer(Context var0, Resources var1, int var2) {
      File var10 = getTempFile(var0);
      if (var10 == null) {
         return null;
      } else {
         Throwable var10000;
         label64: {
            boolean var3;
            try {
               var3 = copyToFile(var10, var1, var2);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label64;
            }

            if (!var3) {
               var10.delete();
               return null;
            }

            try {
               var12 = mmap(var10);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var13 = false;
               break label64;
            }

            var10.delete();
            return var12;
         }

         Throwable var11 = var10000;
         var10.delete();
         throw var11;
      }
   }

   public static boolean copyToFile(File var0, Resources var1, int var2) {
      try {
         var10 = var1.openRawResource(var2);
      } finally {
         ;
      }

      boolean var3;
      try {
         var3 = copyToFile(var0, var10);
      } finally {
         closeQuietly(var10);
         throw var0;
      }

      closeQuietly(var10);
      return var3;
   }

   public static boolean copyToFile(File param0, InputStream param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic android/os/StrictMode.allowThreadDiskWrites ()Landroid/os/StrictMode$ThreadPolicy;
      // 03: astore 7
      // 05: aconst_null
      // 06: astore 5
      // 08: aconst_null
      // 09: astore 6
      // 0b: aload 6
      // 0d: astore 3
      // 0e: new java/io/FileOutputStream
      // 11: astore 4
      // 13: aload 6
      // 15: astore 3
      // 16: aload 4
      // 18: aload 0
      // 19: bipush 0
      // 1a: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;Z)V
      // 1d: sipush 1024
      // 20: newarray 8
      // 22: astore 0
      // 23: aload 1
      // 24: aload 0
      // 25: invokevirtual java/io/InputStream.read ([B)I
      // 28: istore 2
      // 29: iload 2
      // 2a: bipush -1
      // 2b: if_icmpeq 39
      // 2e: aload 4
      // 30: aload 0
      // 31: bipush 0
      // 32: iload 2
      // 33: invokevirtual java/io/FileOutputStream.write ([BII)V
      // 36: goto 23
      // 39: aload 4
      // 3b: invokestatic androidx/core/graphics/TypefaceCompatUtil.closeQuietly (Ljava/io/Closeable;)V
      // 3e: aload 7
      // 40: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 43: bipush 1
      // 44: ireturn
      // 45: astore 0
      // 46: aload 4
      // 48: astore 3
      // 49: goto 97
      // 4c: astore 1
      // 4d: aload 4
      // 4f: astore 0
      // 50: goto 5b
      // 53: astore 0
      // 54: goto 97
      // 57: astore 1
      // 58: aload 5
      // 5a: astore 0
      // 5b: aload 0
      // 5c: astore 3
      // 5d: new java/lang/StringBuilder
      // 60: astore 4
      // 62: aload 0
      // 63: astore 3
      // 64: aload 4
      // 66: invokespecial java/lang/StringBuilder.<init> ()V
      // 69: aload 0
      // 6a: astore 3
      // 6b: aload 4
      // 6d: ldc "Error copying resource contents to temp file: "
      // 6f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 72: pop
      // 73: aload 0
      // 74: astore 3
      // 75: aload 4
      // 77: aload 1
      // 78: invokevirtual java/io/IOException.getMessage ()Ljava/lang/String;
      // 7b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 0
      // 80: astore 3
      // 81: ldc "TypefaceCompatUtil"
      // 83: aload 4
      // 85: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 88: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 8b: pop
      // 8c: aload 0
      // 8d: invokestatic androidx/core/graphics/TypefaceCompatUtil.closeQuietly (Ljava/io/Closeable;)V
      // 90: aload 7
      // 92: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // 95: bipush 0
      // 96: ireturn
      // 97: aload 3
      // 98: invokestatic androidx/core/graphics/TypefaceCompatUtil.closeQuietly (Ljava/io/Closeable;)V
      // 9b: aload 7
      // 9d: invokestatic android/os/StrictMode.setThreadPolicy (Landroid/os/StrictMode$ThreadPolicy;)V
      // a0: aload 0
      // a1: athrow
   }

   public static File getTempFile(Context var0) {
      File var6 = var0.getCacheDir();
      if (var6 == null) {
         return null;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(".font");
         var3.append(Process.myPid());
         var3.append("-");
         var3.append(Process.myTid());
         var3.append("-");
         String var7 = var3.toString();

         for (int var1 = 0; var1 < 100; var1++) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var7);
            var4.append(var1);
            File var8 = new File(var6, var4.toString());

            boolean var2;
            try {
               var2 = var8.createNewFile();
            } catch (IOException var5) {
               continue;
            }

            if (var2) {
               return var8;
            }
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ByteBuffer mmap(Context var0, CancellationSignal var1, Uri var2) {
      ContentResolver var101 = var0.getContentResolver();

      try {
         var102 = var101.openFileDescriptor(var2, "r", var1);
      } catch (IOException var100) {
         boolean var10001 = false;
         return null;
      }

      if (var102 == null) {
         if (var102 != null) {
            try {
               var102.close();
            } catch (IOException var93) {
               boolean var110 = false;
               return null;
            }
         }

         return null;
      } else {
         label469: {
            Throwable var10000;
            label470: {
               try {
                  var104 = new FileInputStream(var102.getFileDescriptor());
               } catch (Throwable var99) {
                  var10000 = var99;
                  boolean var111 = false;
                  break label470;
               }

               try {
                  FileChannel var108 = var104.getChannel();
                  long var3 = var108.size();
                  var109 = var108.map(MapMode.READ_ONLY, 0L, var3);
               } catch (Throwable var98) {
                  Throwable var107 = var98;

                  try {
                     var104.close();
                  } catch (Throwable var96) {
                     Throwable var105 = var96;

                     label444:
                     try {
                        var107.addSuppressed(var105);
                        break label444;
                     } catch (Throwable var95) {
                        var10000 = var95;
                        boolean var112 = false;
                        break label470;
                     }
                  }

                  try {
                     throw var107;
                  } catch (Throwable var92) {
                     var10000 = var92;
                     boolean var113 = false;
                     break label470;
                  }
               }

               label452:
               try {
                  var104.close();
                  break label469;
               } catch (Throwable var97) {
                  var10000 = var97;
                  boolean var114 = false;
                  break label452;
               }
            }

            Throwable var106 = var10000;
            if (var102 != null) {
               try {
                  var102.close();
               } catch (Throwable var91) {
                  Throwable var103 = var91;

                  label426:
                  try {
                     var106.addSuppressed(var103);
                     break label426;
                  } catch (IOException var90) {
                     boolean var115 = false;
                     return null;
                  }
               }
            }

            try {
               throw var106;
            } catch (IOException var89) {
               boolean var116 = false;
               return null;
            }
         }

         if (var102 != null) {
            try {
               var102.close();
            } catch (IOException var94) {
               boolean var117 = false;
               return null;
            }
         }

         return var109;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ByteBuffer mmap(File var0) {
      FileInputStream var3;
      try {
         var3 = new FileInputStream(var0);
      } catch (IOException var21) {
         boolean var10001 = false;
         return null;
      }

      try {
         FileChannel var23 = var3.getChannel();
         long var1 = var23.size();
         var24 = var23.map(MapMode.READ_ONLY, 0L, var1);
      } catch (Throwable var20) {
         Throwable var22 = var20;

         try {
            var3.close();
         } catch (Throwable var18) {
            Throwable var25 = var18;

            label75:
            try {
               var22.addSuppressed(var25);
               break label75;
            } catch (IOException var17) {
               boolean var26 = false;
               return null;
            }
         }

         try {
            throw var22;
         } catch (IOException var16) {
            boolean var27 = false;
            return null;
         }
      }

      try {
         var3.close();
         return var24;
      } catch (IOException var19) {
         boolean var28 = false;
         return null;
      }
   }

   public static Map<Uri, ByteBuffer> readFontInfoIntoByteBuffer(Context var0, FontsContractCompat.FontInfo[] var1, CancellationSignal var2) {
      HashMap var5 = new HashMap();

      for (FontsContractCompat.FontInfo var6 : var1) {
         if (var6.getResultCode() == 0) {
            Uri var7 = var6.getUri();
            if (!var5.containsKey(var7)) {
               var5.put(var7, mmap(var0, var2, var7));
            }
         }
      }

      return Collections.unmodifiableMap(var5);
   }
}

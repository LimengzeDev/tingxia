package com.yfoo.appupdate.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.os.StrictMode;
import android.os.Build.VERSION;
import android.os.StrictMode.VmPolicy.Builder;
import android.text.TextUtils;
import android.widget.Toast;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FileUtils {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static byte[] ReadAssetsFile(Context var0, String var1) {
      Object var2 = null;

      Exception var10000;
      label27: {
         try {
            var7 = var0.getAssets().open(var1);
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label27;
         }

         if (var7 == null) {
            return (byte[])var2;
         }

         try {
            byte[] var5 = new byte[var7.available()];
            var7.read(var5);
            var7.close();
            return var5;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var8 = false;
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String ReadAssetsString(Context var0, String var1, String var2) {
      Exception var10000;
      label36: {
         InputStream var4;
         try {
            var4 = var0.getAssets().open(var1);
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label36;
         }

         if (var4 == null) {
            return "";
         }

         try {
            int var3 = var4.available();
            byte[] var12 = new byte[var3];
            var4.read(var12);
            var9 = new String(var12, 0, var3, var2);
         } catch (Exception var7) {
            var10000 = var7;
            boolean var13 = false;
            break label36;
         }

         try {
            var4.close();
            return var9;
         } catch (Exception var6) {
            Exception var10 = var6;

            try {
               var10.printStackTrace();
               return "";
            } catch (Exception var5) {
               var10000 = var5;
               boolean var14 = false;
            }
         }
      }

      Exception var11 = var10000;
      var11.printStackTrace();
      return "";
   }

   public static void appendText(String param0, String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 9
      // 003: aconst_null
      // 004: astore 8
      // 006: ldc "tmp"
      // 008: aconst_null
      // 009: invokestatic java/io/File.createTempFile (Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
      // 00c: astore 10
      // 00e: aload 10
      // 010: invokevirtual java/io/File.deleteOnExit ()V
      // 013: new java/io/RandomAccessFile
      // 016: astore 6
      // 018: aload 6
      // 01a: aload 0
      // 01b: ldc "rw"
      // 01d: invokespecial java/io/RandomAccessFile.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 020: new java/io/FileOutputStream
      // 023: astore 7
      // 025: aload 7
      // 027: aload 10
      // 029: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 02c: new java/io/FileInputStream
      // 02f: astore 0
      // 030: aload 0
      // 031: aload 10
      // 033: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 036: lconst_0
      // 037: lstore 4
      // 039: iload 2
      // 03a: ifne 044
      // 03d: aload 6
      // 03f: invokevirtual java/io/RandomAccessFile.length ()J
      // 042: lstore 4
      // 044: aload 6
      // 046: lload 4
      // 048: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 04b: sipush 1024
      // 04e: newarray 8
      // 050: astore 8
      // 052: aload 6
      // 054: aload 8
      // 056: invokevirtual java/io/RandomAccessFile.read ([B)I
      // 059: istore 3
      // 05a: iload 3
      // 05b: ifle 06a
      // 05e: aload 7
      // 060: aload 8
      // 062: bipush 0
      // 063: iload 3
      // 064: invokevirtual java/io/FileOutputStream.write ([BII)V
      // 067: goto 052
      // 06a: aload 6
      // 06c: lload 4
      // 06e: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 071: aload 6
      // 073: aload 1
      // 074: invokevirtual java/lang/String.getBytes ()[B
      // 077: invokevirtual java/io/RandomAccessFile.write ([B)V
      // 07a: aload 0
      // 07b: aload 8
      // 07d: invokevirtual java/io/FileInputStream.read ([B)I
      // 080: istore 3
      // 081: iload 3
      // 082: ifle 091
      // 085: aload 6
      // 087: aload 8
      // 089: bipush 0
      // 08a: iload 3
      // 08b: invokevirtual java/io/RandomAccessFile.write ([BII)V
      // 08e: goto 07a
      // 091: aload 7
      // 093: invokevirtual java/io/FileOutputStream.close ()V
      // 096: goto 09e
      // 099: astore 1
      // 09a: aload 1
      // 09b: invokevirtual java/io/IOException.printStackTrace ()V
      // 09e: aload 0
      // 09f: invokevirtual java/io/FileInputStream.close ()V
      // 0a2: goto 0aa
      // 0a5: astore 0
      // 0a6: aload 0
      // 0a7: invokevirtual java/io/IOException.printStackTrace ()V
      // 0aa: aload 6
      // 0ac: invokevirtual java/io/RandomAccessFile.close ()V
      // 0af: goto 129
      // 0b2: astore 1
      // 0b3: goto 0bd
      // 0b6: astore 1
      // 0b7: goto 0c3
      // 0ba: astore 1
      // 0bb: aconst_null
      // 0bc: astore 0
      // 0bd: goto 12b
      // 0c0: astore 1
      // 0c1: aconst_null
      // 0c2: astore 0
      // 0c3: goto 0f1
      // 0c6: astore 1
      // 0c7: aconst_null
      // 0c8: astore 0
      // 0c9: aload 9
      // 0cb: astore 7
      // 0cd: goto 12b
      // 0d0: astore 1
      // 0d1: aconst_null
      // 0d2: astore 0
      // 0d3: aload 8
      // 0d5: astore 7
      // 0d7: goto 0f1
      // 0da: astore 1
      // 0db: aconst_null
      // 0dc: astore 6
      // 0de: aconst_null
      // 0df: astore 0
      // 0e0: aload 9
      // 0e2: astore 7
      // 0e4: goto 12b
      // 0e7: astore 1
      // 0e8: aconst_null
      // 0e9: astore 6
      // 0eb: aconst_null
      // 0ec: astore 0
      // 0ed: aload 8
      // 0ef: astore 7
      // 0f1: aload 1
      // 0f2: invokevirtual java/lang/Exception.printStackTrace ()V
      // 0f5: aload 7
      // 0f7: ifnull 107
      // 0fa: aload 7
      // 0fc: invokevirtual java/io/FileOutputStream.close ()V
      // 0ff: goto 107
      // 102: astore 1
      // 103: aload 1
      // 104: invokevirtual java/io/IOException.printStackTrace ()V
      // 107: aload 0
      // 108: ifnull 117
      // 10b: aload 0
      // 10c: invokevirtual java/io/FileInputStream.close ()V
      // 10f: goto 117
      // 112: astore 0
      // 113: aload 0
      // 114: invokevirtual java/io/IOException.printStackTrace ()V
      // 117: aload 6
      // 119: ifnull 129
      // 11c: aload 6
      // 11e: invokevirtual java/io/RandomAccessFile.close ()V
      // 121: goto 129
      // 124: astore 0
      // 125: aload 0
      // 126: invokevirtual java/io/IOException.printStackTrace ()V
      // 129: return
      // 12a: astore 1
      // 12b: aload 7
      // 12d: ifnull 13f
      // 130: aload 7
      // 132: invokevirtual java/io/FileOutputStream.close ()V
      // 135: goto 13f
      // 138: astore 7
      // 13a: aload 7
      // 13c: invokevirtual java/io/IOException.printStackTrace ()V
      // 13f: aload 0
      // 140: ifnull 14f
      // 143: aload 0
      // 144: invokevirtual java/io/FileInputStream.close ()V
      // 147: goto 14f
      // 14a: astore 0
      // 14b: aload 0
      // 14c: invokevirtual java/io/IOException.printStackTrace ()V
      // 14f: aload 6
      // 151: ifnull 161
      // 154: aload 6
      // 156: invokevirtual java/io/RandomAccessFile.close ()V
      // 159: goto 161
      // 15c: astore 0
      // 15d: aload 0
      // 15e: invokevirtual java/io/IOException.printStackTrace ()V
      // 161: aload 1
      // 162: athrow
   }

   public static boolean appendText(File param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/yfoo/appupdate/util/FileUtils.creatFile (Ljava/io/File;)Z
      // 04: pop
      // 05: aconst_null
      // 06: astore 4
      // 08: aconst_null
      // 09: astore 5
      // 0b: aload 5
      // 0d: astore 2
      // 0e: new java/io/FileWriter
      // 11: astore 3
      // 12: aload 5
      // 14: astore 2
      // 15: aload 3
      // 16: aload 0
      // 17: bipush 1
      // 18: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
      // 1b: aload 3
      // 1c: aload 1
      // 1d: invokevirtual java/io/FileWriter.write (Ljava/lang/String;)V
      // 20: aload 3
      // 21: invokevirtual java/io/FileWriter.close ()V
      // 24: goto 2c
      // 27: astore 0
      // 28: aload 0
      // 29: invokevirtual java/io/IOException.printStackTrace ()V
      // 2c: bipush 1
      // 2d: ireturn
      // 2e: astore 0
      // 2f: aload 3
      // 30: astore 2
      // 31: goto 5a
      // 34: astore 1
      // 35: aload 3
      // 36: astore 0
      // 37: goto 42
      // 3a: astore 0
      // 3b: goto 5a
      // 3e: astore 1
      // 3f: aload 4
      // 41: astore 0
      // 42: aload 0
      // 43: astore 2
      // 44: aload 1
      // 45: invokevirtual java/io/IOException.printStackTrace ()V
      // 48: aload 0
      // 49: ifnull 58
      // 4c: aload 0
      // 4d: invokevirtual java/io/FileWriter.close ()V
      // 50: goto 58
      // 53: astore 0
      // 54: aload 0
      // 55: invokevirtual java/io/IOException.printStackTrace ()V
      // 58: bipush 0
      // 59: ireturn
      // 5a: aload 2
      // 5b: ifnull 6a
      // 5e: aload 2
      // 5f: invokevirtual java/io/FileWriter.close ()V
      // 62: goto 6a
      // 65: astore 1
      // 66: aload 1
      // 67: invokevirtual java/io/IOException.printStackTrace ()V
      // 6a: aload 0
      // 6b: athrow
   }

   private static void checkFileUriExposure() {
      if (VERSION.SDK_INT >= 18) {
         Builder var0 = new Builder();
         StrictMode.setVmPolicy(var0.build());
         var0.detectFileUriExposure();
      }
   }

   public static boolean copyFileTo(File param0, File param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual java/io/File.exists ()Z
      // 04: istore 6
      // 06: bipush 0
      // 07: istore 4
      // 09: bipush 0
      // 0a: istore 5
      // 0c: iload 4
      // 0e: istore 3
      // 0f: iload 6
      // 11: ifeq f1
      // 14: iload 4
      // 16: istore 3
      // 17: aload 0
      // 18: invokevirtual java/io/File.isDirectory ()Z
      // 1b: ifne f1
      // 1e: aload 1
      // 1f: invokevirtual java/io/File.isDirectory ()Z
      // 22: ifeq 2b
      // 25: iload 4
      // 27: istore 3
      // 28: goto f1
      // 2b: aconst_null
      // 2c: astore 9
      // 2e: aconst_null
      // 2f: astore 8
      // 31: new java/io/FileInputStream
      // 34: astore 7
      // 36: aload 7
      // 38: aload 0
      // 39: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 3c: new java/io/FileOutputStream
      // 3f: astore 0
      // 40: aload 0
      // 41: aload 1
      // 42: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 45: sipush 1024
      // 48: newarray 8
      // 4a: astore 1
      // 4b: aload 7
      // 4d: aload 1
      // 4e: invokevirtual java/io/FileInputStream.read ([B)I
      // 51: istore 2
      // 52: iload 2
      // 53: ifle 60
      // 56: aload 0
      // 57: aload 1
      // 58: bipush 0
      // 59: iload 2
      // 5a: invokevirtual java/io/FileOutputStream.write ([BII)V
      // 5d: goto 4b
      // 60: bipush 1
      // 61: istore 4
      // 63: bipush 1
      // 64: istore 3
      // 65: aload 7
      // 67: invokevirtual java/io/FileInputStream.close ()V
      // 6a: goto 72
      // 6d: astore 1
      // 6e: aload 1
      // 6f: invokevirtual java/io/IOException.printStackTrace ()V
      // 72: aload 0
      // 73: invokevirtual java/io/FileOutputStream.close ()V
      // 76: iload 4
      // 78: istore 3
      // 79: goto f1
      // 7c: astore 0
      // 7d: aload 0
      // 7e: invokevirtual java/io/IOException.printStackTrace ()V
      // 81: goto f1
      // 84: astore 8
      // 86: aload 0
      // 87: astore 1
      // 88: aload 8
      // 8a: astore 0
      // 8b: goto 91
      // 8e: astore 0
      // 8f: aconst_null
      // 90: astore 1
      // 91: goto a4
      // 94: astore 0
      // 95: aconst_null
      // 96: astore 0
      // 97: aload 7
      // 99: astore 1
      // 9a: goto d0
      // 9d: astore 0
      // 9e: aconst_null
      // 9f: astore 1
      // a0: aload 8
      // a2: astore 7
      // a4: aload 7
      // a6: ifnull b8
      // a9: aload 7
      // ab: invokevirtual java/io/FileInputStream.close ()V
      // ae: goto b8
      // b1: astore 7
      // b3: aload 7
      // b5: invokevirtual java/io/IOException.printStackTrace ()V
      // b8: aload 1
      // b9: ifnull c8
      // bc: aload 1
      // bd: invokevirtual java/io/FileOutputStream.close ()V
      // c0: goto c8
      // c3: astore 1
      // c4: aload 1
      // c5: invokevirtual java/io/IOException.printStackTrace ()V
      // c8: aload 0
      // c9: athrow
      // ca: astore 0
      // cb: aconst_null
      // cc: astore 0
      // cd: aload 9
      // cf: astore 1
      // d0: aload 1
      // d1: ifnull e0
      // d4: aload 1
      // d5: invokevirtual java/io/FileInputStream.close ()V
      // d8: goto e0
      // db: astore 1
      // dc: aload 1
      // dd: invokevirtual java/io/IOException.printStackTrace ()V
      // e0: iload 4
      // e2: istore 3
      // e3: aload 0
      // e4: ifnull f1
      // e7: iload 5
      // e9: istore 3
      // ea: aload 0
      // eb: invokevirtual java/io/FileOutputStream.close ()V
      // ee: iload 4
      // f0: istore 3
      // f1: iload 3
      // f2: ireturn
      // f3: astore 1
      // f4: goto 97
   }

   public static boolean copyFileTo(String var0, String var1) {
      return copyFileTo(new File(var0), new File(var1));
   }

   public static boolean copyFilesTo(File var0, File var1) {
      boolean var3 = var0.exists();
      int var2 = 0;
      if (var3 && var0.isDirectory() && var1.isDirectory()) {
         for (File[] var5 = var0.listFiles(); var2 < var5.length; var2++) {
            if (var5[var2].isFile()) {
               File var4 = new File(var1.getAbsolutePath(), var5[var2].getName());
               copyFileTo(var5[var2], var4);
            } else {
               File var6 = new File(var1.getAbsolutePath(), var5[var2].getName());
               copyFilesTo(var5[var2], var6);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean creatFile(File var0) {
      boolean var3 = var0.exists();
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         try {
            var1 = var0.createNewFile();
         } catch (IOException var4) {
            var4.printStackTrace();
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean creatFile(String var0) {
      File var5 = new File(var0);
      boolean var3 = var5.exists();
      boolean var2 = false;
      boolean var1 = var2;
      if (!var3) {
         try {
            var1 = var5.createNewFile();
         } catch (IOException var4) {
            var1 = var2;
         }
      }

      return var1;
   }

   public static boolean creatFile(String var0, String var1) {
      File var6 = new File(var0, var1);
      boolean var4 = var6.exists();
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         try {
            var2 = var6.createNewFile();
         } catch (IOException var5) {
            var2 = var3;
         }
      }

      return var2;
   }

   public static boolean delDir(String var0) {
      return deleteDirWihtFile(new File(var0));
   }

   public static boolean delFile(File var0) {
      boolean var1;
      if (var0 != null && var0.exists() && !var0.isDirectory()) {
         var1 = var0.delete();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean delFile(String var0) {
      File var2 = new File(var0);
      boolean var1;
      if (var2.exists() && !var2.isDirectory()) {
         var1 = var2.delete();
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean delFile(String var0, String var1) {
      File var3 = new File(var0, var1);
      boolean var2;
      if (var3.exists() && !var3.isDirectory()) {
         var2 = var3.delete();
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean deleteDirWihtFile(File var0) {
      boolean var3 = false;
      int var1 = 0;
      boolean var2 = var3;
      if (var0 != null) {
         var2 = var3;
         if (var0.exists()) {
            if (!var0.isDirectory()) {
               var2 = var3;
            } else {
               File[] var4 = var0.listFiles();

               for (var2 = false; var1 < var4.length; var1++) {
                  if (var4[var1].isFile()) {
                     var4[var1].delete();
                  } else if (var4[var1].isDirectory()) {
                     deleteDirWihtFile(var4[var1]);
                  }

                  var2 = var0.delete();
               }
            }
         }
      }

      return var2;
   }

   public static boolean exists(String var0) {
      return new File(var0).exists();
   }

   public static InputStream file2Inp(String var0) {
      File var3 = new File(var0);
      if (!var3.exists()) {
         return null;
      } else {
         try {
            FileInputStream var1 = new FileInputStream(var3);
            return new BufferedInputStream(var1);
         } catch (FileNotFoundException var2) {
            var2.printStackTrace();
            return null;
         }
      }
   }

   public static byte[] file2byte(File var0) throws IOException {
      byte[] var4 = null;
      if (var0 != null) {
         FileInputStream var5 = new FileInputStream(var0);
         int var2 = (int)var0.length();
         if (var2 > Integer.MAX_VALUE) {
            System.out.println("this file is max ");
            var5.close();
            return null;
         }

         var4 = new byte[var2];
         int var1 = 0;

         while (var1 < var2) {
            int var3 = var5.read(var4, var1, var2 - var1);
            if (var3 < 0) {
               break;
            }

            var1 += var3;
         }

         var5.close();
         if (var1 < var2) {
            System.out.println("file length is error");
            return null;
         }
      }

      return var4;
   }

   public static File[] fileNameFilter(File var0, String var1) {
      return !var0.isDirectory() ? null : var0.listFiles(new FileFilter(var1) {
         final String val$filterName;

         {
            this.val$filterName = var1;
         }

         @Override
         public boolean accept(File var1) {
            return var1.getName().contains(this.val$filterName);
         }
      });
   }

   public static List<File> filter(File[] var0, String var1) {
      ArrayList var3 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            if (var0[var2].getName().contains(var1)) {
               var3.add(var0[var2]);
            }
         }
      }

      return var3;
   }

   private static Intent getAllIntent(String var0) {
      Intent var1 = new Intent();
      var1.addFlags(268435456);
      var1.setAction("android.intent.action.VIEW");
      var1.setDataAndType(Uri.fromFile(new File(var0)), "*/*");
      return var1;
   }

   private static Intent getApkFileIntent(String var0) {
      Intent var1 = new Intent();
      var1.addFlags(268435456);
      var1.setAction("android.intent.action.VIEW");
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/vnd.android.package-archive");
      return var1;
   }

   private static String getAppDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(Environment.getExternalStorageDirectory());
      var0.append("/白噪音/");
      return var0.toString();
   }

   public static Intent getAudioFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addFlags(67108864);
      var1.putExtra("oneshot", 0);
      var1.putExtra("configchange", 0);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "audio/*");
      return var1;
   }

   private static Intent getChmFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/x-chm");
      return var1;
   }

   private static Intent getExcelFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/vnd.ms-excel");
      return var1;
   }

   public static String getExternalStorageDir() {
      return Environment.getExternalStorageDirectory().getAbsolutePath();
   }

   public static String getFileName(String var0) {
      File var1 = new File(var0);
      return !var1.exists() ? null : var1.getName();
   }

   public static File[] getFiles(File var0) {
      return !var0.isDirectory() ? null : var0.listFiles();
   }

   public static File[] getFiles(String var0) {
      return getFiles(new File(var0));
   }

   private static Intent getHtmlFileIntent(String var0) {
      Uri var1 = Uri.parse(var0).buildUpon().encodedAuthority("com.android.htmlfileprovider").scheme("content").encodedPath(var0).build();
      Intent var2 = new Intent("android.intent.action.VIEW");
      var2.setDataAndType(var1, "text/html");
      return var2;
   }

   public static String getImageDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(getAppDir());
      var0.append("cache/");
      return mkdirs(var0.toString());
   }

   private static Intent getImageFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "image/*");
      return var1;
   }

   public static long getLength(File var0) {
      return !var0.exists() ? -1L : var0.length();
   }

   public static long getLength(String var0) {
      return getLength(new File(var0));
   }

   public static String getLogDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(getAppDir());
      var0.append("Log/");
      return mkdirs(var0.toString());
   }

   public static String getLrcDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(getAppDir());
      var0.append("Lyric/");
      return mkdirs(var0.toString());
   }

   public static String getMusicCacheDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(getAppDir());
      var0.append("MusicCache/");
      return mkdirs(var0.toString());
   }

   public static String getMusicDir() {
      StringBuilder var0 = new StringBuilder();
      var0.append(getAppDir());
      var0.append("下载/");
      return mkdirs(var0.toString());
   }

   private static Intent getPdfFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/pdf");
      return var1;
   }

   private static Intent getPptFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/vnd.ms-powerpoint");
      return var1;
   }

   public static String getRelativeMusicDir() {
      return mkdirs("hkMusic/Music/");
   }

   public static String getSplashDir(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getFilesDir());
      var1.append("/splash/");
      return mkdirs(var1.toString());
   }

   private static Intent getTextFileIntent(String var0, boolean var1) {
      Intent var2 = new Intent("android.intent.action.VIEW");
      var2.addCategory("android.intent.category.DEFAULT");
      var2.addFlags(268435456);
      if (var1) {
         var2.setDataAndType(Uri.parse(var0), "text/plain");
      } else {
         var2.setDataAndType(Uri.fromFile(new File(var0)), "text/plain");
      }

      return var2;
   }

   public static String getThisAppInstallDir(Context var0) {
      return !"mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()
         ? var0.getFilesDir().getPath()
         : var0.getExternalFilesDir(null).getPath();
   }

   private static Intent getVideoFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addFlags(67108864);
      var1.putExtra("oneshot", 0);
      var1.putExtra("configchange", 0);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "video/*");
      return var1;
   }

   private static Intent getWordFileIntent(String var0) {
      Intent var1 = new Intent("android.intent.action.VIEW");
      var1.addCategory("android.intent.category.DEFAULT");
      var1.addFlags(268435456);
      var1.setDataAndType(Uri.fromFile(new File(var0)), "application/msword");
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static byte[] inputStreamToByteArray(InputStream var0) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      byte[] var3 = new byte[1024];

      while (true) {
         int var1;
         try {
            var1 = var0.read(var3);
         } catch (IOException var6) {
            boolean var10001 = false;
            break;
         }

         if (var1 != -1) {
            try {
               var2.write(var3, 0, var1);
            } catch (IOException var4) {
               boolean var7 = false;
               break;
            }
         } else {
            try {
               var2.close();
               var0.close();
            } catch (IOException var5) {
               boolean var8 = false;
            }
            break;
         }
      }

      return var2.toByteArray();
   }

   public static boolean inputStreamToFile(InputStream param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aconst_null
      // 01: astore 4
      // 03: aconst_null
      // 04: astore 5
      // 06: aload 5
      // 08: astore 2
      // 09: new java/io/FileOutputStream
      // 0c: astore 3
      // 0d: aload 5
      // 0f: astore 2
      // 10: aload 3
      // 11: aload 1
      // 12: bipush 0
      // 13: invokespecial java/io/FileOutputStream.<init> (Ljava/lang/String;Z)V
      // 16: aload 3
      // 17: aload 0
      // 18: invokestatic com/yfoo/appupdate/util/FileUtils.inputStreamToByteArray (Ljava/io/InputStream;)[B
      // 1b: invokevirtual java/io/FileOutputStream.write ([B)V
      // 1e: aload 3
      // 1f: invokevirtual java/io/FileOutputStream.close ()V
      // 22: goto 2a
      // 25: astore 0
      // 26: aload 0
      // 27: invokevirtual java/io/IOException.printStackTrace ()V
      // 2a: bipush 1
      // 2b: ireturn
      // 2c: astore 0
      // 2d: aload 3
      // 2e: astore 2
      // 2f: goto 58
      // 32: astore 1
      // 33: aload 3
      // 34: astore 0
      // 35: goto 40
      // 38: astore 0
      // 39: goto 58
      // 3c: astore 1
      // 3d: aload 4
      // 3f: astore 0
      // 40: aload 0
      // 41: astore 2
      // 42: aload 1
      // 43: invokevirtual java/io/IOException.printStackTrace ()V
      // 46: aload 0
      // 47: ifnull 56
      // 4a: aload 0
      // 4b: invokevirtual java/io/FileOutputStream.close ()V
      // 4e: goto 56
      // 51: astore 0
      // 52: aload 0
      // 53: invokevirtual java/io/IOException.printStackTrace ()V
      // 56: bipush 0
      // 57: ireturn
      // 58: aload 2
      // 59: ifnull 68
      // 5c: aload 2
      // 5d: invokevirtual java/io/FileOutputStream.close ()V
      // 60: goto 68
      // 63: astore 1
      // 64: aload 1
      // 65: invokevirtual java/io/IOException.printStackTrace ()V
      // 68: aload 0
      // 69: athrow
   }

   public static boolean isSDcardAvailable() {
      return "mounted".equals(Environment.getExternalStorageState());
   }

   public static boolean mkDir(String var0) {
      String[] var3 = var0.split("/");
      var0 = "";
      int var1 = 0;

      boolean var2;
      for (var2 = false; var1 < var3.length; var1++) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var0);
         var4.append("/");
         var4.append(var3[var1]);
         var0 = var4.toString();
         var4 = new StringBuilder();
         var4.append(var3[0]);
         var4.append(var0);
         File var7 = new File(var4.toString());
         if (!var7.exists()) {
            var2 = var7.mkdir();
         }
      }

      return var2;
   }

   private static String mkdirs(String var0) {
      File var1 = new File(var0);
      if (!var1.exists()) {
         var1.mkdirs();
      }

      return var0;
   }

   public static boolean moveFileTo(File var0, File var1) {
      if (!var0.exists() || var0.isDirectory() || var1.isDirectory()) {
         return false;
      } else if (!copyFileTo(var0, var1)) {
         return false;
      } else {
         delFile(var0);
         return true;
      }
   }

   public static boolean moveFilesTo(File var0, File var1) {
      boolean var3 = var0.exists();
      int var2 = 0;
      if (var3 && var0.isDirectory() && var1.isDirectory()) {
         for (File[] var5 = var0.listFiles(); var2 < var5.length; var2++) {
            if (var5[var2].isFile()) {
               File var4 = new File(var1.getAbsolutePath(), var5[var2].getName());
               moveFileTo(var5[var2], var4);
            } else {
               File var6 = new File(var1.getAbsolutePath(), var5[var2].getName());
               moveFilesTo(var5[var2], var6);
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static Intent openFile(String var0) {
      File var1 = new File(var0);
      if (var1.exists() && !var1.isDirectory()) {
         String var2 = var1.getName().substring(var1.getName().lastIndexOf(".") + 1, var1.getName().length()).toLowerCase();
         if (var2.equals("m4a") || var2.equals("mp3") || var2.equals("mid") || var2.equals("xmf") || var2.equals("ogg") || var2.equals("wav")) {
            return getAudioFileIntent(var0);
         } else if (var2.equals("3gp") || var2.equals("mp4")) {
            return getVideoFileIntent(var0);
         } else if (var2.equals("jpg") || var2.equals("gif") || var2.equals("png") || var2.equals("jpeg") || var2.equals("bmp")) {
            return getImageFileIntent(var0);
         } else if (var2.equals("apk")) {
            return getApkFileIntent(var0);
         } else if (var2.equals("ppt")) {
            return getPptFileIntent(var0);
         } else if (var2.equals("xls")) {
            return getExcelFileIntent(var0);
         } else if (var2.equals("doc")) {
            return getWordFileIntent(var0);
         } else if (var2.equals("pdf")) {
            return getPdfFileIntent(var0);
         } else if (var2.equals("chm")) {
            return getChmFileIntent(var0);
         } else {
            return var2.equals("txt") ? getTextFileIntent(var0, false) : getAllIntent(var0);
         }
      } else {
         return null;
      }
   }

   public static void openFile(Context var0, String var1) {
      if (VERSION.SDK_INT >= 24) {
         StrictMode.setVmPolicy(new Builder().build());
      }

      var0.startActivity(openFile(var1));
   }

   public static File[] orderByDate(File var0, boolean var1) {
      File[] var3 = var0.listFiles();
      Arrays.sort(var3, new Comparator<File>() {
         public int compare(File var1, File var2) {
            long var4;
            int var3 = (var4 = var1.lastModified() - var2.lastModified() - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
            if (var3 > 0) {
               return 1;
            } else {
               return var3 == 0 ? 0 : -1;
            }
         }

         @Override
         public boolean equals(Object var1) {
            return true;
         }
      });
      if (!var1) {
         return var3;
      } else {
         File[] var4 = new File[var3.length];

         for (int var2 = var3.length - 1; var2 > -1; var2--) {
            var4[var3.length - 1 - var2] = var3[var2];
         }

         return var4;
      }
   }

   public static File[] orderByLength(File var0, boolean var1) {
      File[] var4 = var0.listFiles();
      Arrays.sort(var4, new Comparator<File>() {
         public int compare(File var1, File var2) {
            long var4;
            int var3 = (var4 = var1.length() - var2.length() - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
            if (var3 > 0) {
               return 1;
            } else {
               return var3 == 0 ? 0 : -1;
            }
         }

         @Override
         public boolean equals(Object var1) {
            return true;
         }
      });
      if (!var1) {
         return var4;
      } else {
         File[] var3 = new File[var4.length];

         for (int var2 = var4.length - 1; var2 > -1; var2--) {
            var3[var4.length - 1 - var2] = var4[var2];
         }

         return var3;
      }
   }

   public static File[] orderByName(File var0, boolean var1) {
      File[] var4 = var0.listFiles();
      Arrays.sort(var4, new Comparator<File>() {
         public int compare(File var1, File var2) {
            if (var1.isDirectory() && var2.isFile()) {
               return -1;
            } else {
               return var1.isFile() && var2.isDirectory() ? 1 : var1.getName().compareTo(var2.getName());
            }
         }
      });
      if (!var1) {
         return var4;
      } else {
         File[] var3 = new File[var4.length];

         for (int var2 = var4.length - 1; var2 > -1; var2--) {
            var3[var4.length - 1 - var2] = var4[var2];
         }

         return var3;
      }
   }

   public static String readBuff(BufferedReader param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc ""
      // 02: astore 1
      // 03: aload 0
      // 04: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 07: astore 3
      // 08: aload 3
      // 09: ifnull 28
      // 0c: new java/lang/StringBuilder
      // 0f: astore 2
      // 10: aload 2
      // 11: invokespecial java/lang/StringBuilder.<init> ()V
      // 14: aload 2
      // 15: aload 1
      // 16: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 19: pop
      // 1a: aload 2
      // 1b: aload 3
      // 1c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1f: pop
      // 20: aload 2
      // 21: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 24: astore 1
      // 25: goto 03
      // 28: aload 0
      // 29: ifnull 38
      // 2c: aload 0
      // 2d: invokevirtual java/io/BufferedReader.close ()V
      // 30: goto 38
      // 33: astore 0
      // 34: aload 0
      // 35: invokevirtual java/io/IOException.printStackTrace ()V
      // 38: aload 1
      // 39: areturn
      // 3a: astore 1
      // 3b: aload 1
      // 3c: invokevirtual java/lang/Exception.printStackTrace ()V
      // 3f: aload 0
      // 40: ifnull 4f
      // 43: aload 0
      // 44: invokevirtual java/io/BufferedReader.close ()V
      // 47: goto 4f
      // 4a: astore 0
      // 4b: aload 0
      // 4c: invokevirtual java/io/IOException.printStackTrace ()V
      // 4f: aconst_null
      // 50: areturn
      // 51: astore 1
      // 52: aload 0
      // 53: ifnull 62
      // 56: aload 0
      // 57: invokevirtual java/io/BufferedReader.close ()V
      // 5a: goto 62
      // 5d: astore 0
      // 5e: aload 0
      // 5f: invokevirtual java/io/IOException.printStackTrace ()V
      // 62: aload 1
      // 63: athrow
   }

   public static String readFile(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/lang/StringBuilder
      // 03: dup
      // 04: invokespecial java/lang/StringBuilder.<init> ()V
      // 07: astore 4
      // 09: aload 0
      // 0a: invokevirtual java/io/File.exists ()Z
      // 0d: istore 1
      // 0e: aconst_null
      // 0f: astore 3
      // 10: iload 1
      // 11: ifeq a3
      // 14: aload 0
      // 15: invokevirtual java/io/File.isDirectory ()Z
      // 18: ifeq 1e
      // 1b: goto a3
      // 1e: new java/io/BufferedReader
      // 21: astore 2
      // 22: new java/io/FileReader
      // 25: astore 5
      // 27: aload 5
      // 29: aload 0
      // 2a: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 2d: aload 2
      // 2e: aload 5
      // 30: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 33: aload 2
      // 34: astore 0
      // 35: aload 2
      // 36: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 39: astore 3
      // 3a: aload 3
      // 3b: ifnull 55
      // 3e: aload 2
      // 3f: astore 0
      // 40: aload 4
      // 42: aload 3
      // 43: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 46: pop
      // 47: aload 2
      // 48: astore 0
      // 49: aload 4
      // 4b: ldc_w "\n"
      // 4e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 51: pop
      // 52: goto 33
      // 55: aload 2
      // 56: invokevirtual java/io/BufferedReader.close ()V
      // 59: goto 61
      // 5c: astore 0
      // 5d: aload 0
      // 5e: invokevirtual java/io/IOException.printStackTrace ()V
      // 61: aload 4
      // 63: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 66: areturn
      // 67: astore 3
      // 68: goto 74
      // 6b: astore 0
      // 6c: aload 3
      // 6d: astore 2
      // 6e: goto 91
      // 71: astore 3
      // 72: aconst_null
      // 73: astore 2
      // 74: aload 2
      // 75: astore 0
      // 76: aload 3
      // 77: invokevirtual java/lang/Exception.printStackTrace ()V
      // 7a: aload 2
      // 7b: ifnull 8a
      // 7e: aload 2
      // 7f: invokevirtual java/io/BufferedReader.close ()V
      // 82: goto 8a
      // 85: astore 0
      // 86: aload 0
      // 87: invokevirtual java/io/IOException.printStackTrace ()V
      // 8a: aconst_null
      // 8b: areturn
      // 8c: astore 3
      // 8d: aload 0
      // 8e: astore 2
      // 8f: aload 3
      // 90: astore 0
      // 91: aload 2
      // 92: ifnull a1
      // 95: aload 2
      // 96: invokevirtual java/io/BufferedReader.close ()V
      // 99: goto a1
      // 9c: astore 2
      // 9d: aload 2
      // 9e: invokevirtual java/io/IOException.printStackTrace ()V
      // a1: aload 0
      // a2: athrow
      // a3: aconst_null
      // a4: areturn
   }

   public static String readFile(String var0) {
      return readFile(new File(var0));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String readInp(InputStream var0) {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      byte[] var3 = new byte[1024];

      while (true) {
         int var1;
         try {
            var1 = var0.read(var3);
         } catch (IOException var6) {
            boolean var10001 = false;
            break;
         }

         if (var1 != -1) {
            try {
               var2.write(var3, 0, var1);
            } catch (IOException var4) {
               boolean var7 = false;
               break;
            }
         } else {
            try {
               var0.close();
               var2.close();
            } catch (IOException var5) {
               boolean var8 = false;
            }
            break;
         }
      }

      return var2.toString();
   }

   public static boolean renameFile(String var0, String var1) {
      return new File(var0).renameTo(new File(var1));
   }

   public static void shareFile(String var0, Context var1) {
      if (TextUtils.isEmpty(var0)) {
         Toast.makeText(var1, "文件不存在,请重新选择!!", 0).show();
      } else {
         File var3 = new File(var0);
         checkFileUriExposure();
         Intent var2 = new Intent("android.intent.action.SEND");
         var2.setFlags(268435456);
         var2.putExtra("android.intent.extra.STREAM", Uri.fromFile(var3));
         var2.setType("*/*");
         var1.startActivity(Intent.createChooser(var2, "分享"));
      }
   }

   public static boolean writeByteArrayToFile(byte[] var0, String var1) {
      try {
         File var2 = new File(var1);
         FileOutputStream var4 = new FileOutputStream(var2.getCanonicalPath());
         var4.write(var0);
         var4.close();
         return true;
      } catch (Exception var3) {
         return false;
      }
   }

   public static boolean writeText(File param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic com/yfoo/appupdate/util/FileUtils.creatFile (Ljava/io/File;)Z
      // 04: pop
      // 05: aconst_null
      // 06: astore 4
      // 08: aconst_null
      // 09: astore 5
      // 0b: aload 5
      // 0d: astore 2
      // 0e: new java/io/BufferedWriter
      // 11: astore 3
      // 12: aload 5
      // 14: astore 2
      // 15: new java/io/FileWriter
      // 18: astore 6
      // 1a: aload 5
      // 1c: astore 2
      // 1d: aload 6
      // 1f: aload 0
      // 20: invokespecial java/io/FileWriter.<init> (Ljava/io/File;)V
      // 23: aload 5
      // 25: astore 2
      // 26: aload 3
      // 27: aload 6
      // 29: invokespecial java/io/BufferedWriter.<init> (Ljava/io/Writer;)V
      // 2c: aload 3
      // 2d: aload 1
      // 2e: invokevirtual java/io/BufferedWriter.write (Ljava/lang/String;)V
      // 31: aload 3
      // 32: invokevirtual java/io/BufferedWriter.close ()V
      // 35: goto 3d
      // 38: astore 0
      // 39: aload 0
      // 3a: invokevirtual java/io/IOException.printStackTrace ()V
      // 3d: bipush 1
      // 3e: ireturn
      // 3f: astore 0
      // 40: aload 3
      // 41: astore 2
      // 42: goto 6b
      // 45: astore 1
      // 46: aload 3
      // 47: astore 0
      // 48: goto 53
      // 4b: astore 0
      // 4c: goto 6b
      // 4f: astore 1
      // 50: aload 4
      // 52: astore 0
      // 53: aload 0
      // 54: astore 2
      // 55: aload 1
      // 56: invokevirtual java/io/IOException.printStackTrace ()V
      // 59: aload 0
      // 5a: ifnull 69
      // 5d: aload 0
      // 5e: invokevirtual java/io/BufferedWriter.close ()V
      // 61: goto 69
      // 64: astore 0
      // 65: aload 0
      // 66: invokevirtual java/io/IOException.printStackTrace ()V
      // 69: bipush 0
      // 6a: ireturn
      // 6b: aload 2
      // 6c: ifnull 7b
      // 6f: aload 2
      // 70: invokevirtual java/io/BufferedWriter.close ()V
      // 73: goto 7b
      // 76: astore 1
      // 77: aload 1
      // 78: invokevirtual java/io/IOException.printStackTrace ()V
      // 7b: aload 0
      // 7c: athrow
   }

   public static boolean writeText(String var0, String var1) {
      return writeText(new File(var0), var1);
   }
}

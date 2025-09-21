package com.umeng.commonsdk.internal.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.InputStream;

public class c {
   public static c.a a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 9
      // 003: bipush 0
      // 004: istore 0
      // 005: new com/umeng/commonsdk/internal/utils/c$a
      // 008: astore 8
      // 00a: aload 8
      // 00c: invokespecial com/umeng/commonsdk/internal/utils/c$a.<init> ()V
      // 00f: new java/io/FileReader
      // 012: astore 6
      // 014: aload 6
      // 016: ldc "/proc/cpuinfo"
      // 018: invokespecial java/io/FileReader.<init> (Ljava/lang/String;)V
      // 01b: new java/io/BufferedReader
      // 01e: astore 7
      // 020: aload 7
      // 022: aload 6
      // 024: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 027: aload 7
      // 029: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 02c: astore 9
      // 02e: bipush 0
      // 02f: istore 5
      // 031: bipush 1
      // 032: istore 3
      // 033: bipush 0
      // 034: istore 0
      // 035: iload 0
      // 036: istore 2
      // 037: aload 9
      // 039: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 03c: ifne 23e
      // 03f: iinc 5 1
      // 042: iload 5
      // 044: bipush 30
      // 046: if_icmplt 04c
      // 049: goto 23e
      // 04c: iload 0
      // 04d: istore 2
      // 04e: aload 9
      // 050: ldc ":\\s+"
      // 052: bipush 2
      // 053: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 056: astore 9
      // 058: iload 3
      // 059: istore 4
      // 05b: iload 3
      // 05c: ifeq 081
      // 05f: iload 3
      // 060: istore 4
      // 062: aload 9
      // 064: ifnull 081
      // 067: iload 3
      // 068: istore 4
      // 06a: iload 0
      // 06b: istore 2
      // 06c: aload 9
      // 06e: arraylength
      // 06f: bipush 1
      // 070: if_icmple 081
      // 073: iload 0
      // 074: istore 2
      // 075: aload 8
      // 077: aload 9
      // 079: bipush 1
      // 07a: aaload
      // 07b: putfield com/umeng/commonsdk/internal/utils/c$a.a Ljava/lang/String;
      // 07e: bipush 0
      // 07f: istore 4
      // 081: iload 0
      // 082: istore 1
      // 083: aload 9
      // 085: ifnull 0a7
      // 088: iload 0
      // 089: istore 1
      // 08a: iload 0
      // 08b: istore 2
      // 08c: aload 9
      // 08e: arraylength
      // 08f: bipush 1
      // 090: if_icmple 0a7
      // 093: iload 0
      // 094: istore 1
      // 095: iload 0
      // 096: istore 2
      // 097: aload 9
      // 099: bipush 0
      // 09a: aaload
      // 09b: ldc "processor"
      // 09d: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0a0: ifeq 0a7
      // 0a3: iload 0
      // 0a4: bipush 1
      // 0a5: iadd
      // 0a6: istore 1
      // 0a7: aload 9
      // 0a9: ifnull 0ce
      // 0ac: iload 1
      // 0ad: istore 2
      // 0ae: aload 9
      // 0b0: arraylength
      // 0b1: bipush 1
      // 0b2: if_icmple 0ce
      // 0b5: iload 1
      // 0b6: istore 2
      // 0b7: aload 9
      // 0b9: bipush 0
      // 0ba: aaload
      // 0bb: ldc "Features"
      // 0bd: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0c0: ifeq 0ce
      // 0c3: iload 1
      // 0c4: istore 2
      // 0c5: aload 8
      // 0c7: aload 9
      // 0c9: bipush 1
      // 0ca: aaload
      // 0cb: putfield com/umeng/commonsdk/internal/utils/c$a.d Ljava/lang/String;
      // 0ce: aload 9
      // 0d0: ifnull 0f5
      // 0d3: iload 1
      // 0d4: istore 2
      // 0d5: aload 9
      // 0d7: arraylength
      // 0d8: bipush 1
      // 0d9: if_icmple 0f5
      // 0dc: iload 1
      // 0dd: istore 2
      // 0de: aload 9
      // 0e0: bipush 0
      // 0e1: aaload
      // 0e2: ldc "implementer"
      // 0e4: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0e7: ifeq 0f5
      // 0ea: iload 1
      // 0eb: istore 2
      // 0ec: aload 8
      // 0ee: aload 9
      // 0f0: bipush 1
      // 0f1: aaload
      // 0f2: putfield com/umeng/commonsdk/internal/utils/c$a.e Ljava/lang/String;
      // 0f5: aload 9
      // 0f7: ifnull 11c
      // 0fa: iload 1
      // 0fb: istore 2
      // 0fc: aload 9
      // 0fe: arraylength
      // 0ff: bipush 1
      // 100: if_icmple 11c
      // 103: iload 1
      // 104: istore 2
      // 105: aload 9
      // 107: bipush 0
      // 108: aaload
      // 109: ldc "architecture"
      // 10b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 10e: ifeq 11c
      // 111: iload 1
      // 112: istore 2
      // 113: aload 8
      // 115: aload 9
      // 117: bipush 1
      // 118: aaload
      // 119: putfield com/umeng/commonsdk/internal/utils/c$a.f Ljava/lang/String;
      // 11c: aload 9
      // 11e: ifnull 143
      // 121: iload 1
      // 122: istore 2
      // 123: aload 9
      // 125: arraylength
      // 126: bipush 1
      // 127: if_icmple 143
      // 12a: iload 1
      // 12b: istore 2
      // 12c: aload 9
      // 12e: bipush 0
      // 12f: aaload
      // 130: ldc "variant"
      // 132: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 135: ifeq 143
      // 138: iload 1
      // 139: istore 2
      // 13a: aload 8
      // 13c: aload 9
      // 13e: bipush 1
      // 13f: aaload
      // 140: putfield com/umeng/commonsdk/internal/utils/c$a.g Ljava/lang/String;
      // 143: aload 9
      // 145: ifnull 16a
      // 148: iload 1
      // 149: istore 2
      // 14a: aload 9
      // 14c: arraylength
      // 14d: bipush 1
      // 14e: if_icmple 16a
      // 151: iload 1
      // 152: istore 2
      // 153: aload 9
      // 155: bipush 0
      // 156: aaload
      // 157: ldc "part"
      // 159: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 15c: ifeq 16a
      // 15f: iload 1
      // 160: istore 2
      // 161: aload 8
      // 163: aload 9
      // 165: bipush 1
      // 166: aaload
      // 167: putfield com/umeng/commonsdk/internal/utils/c$a.h Ljava/lang/String;
      // 16a: aload 9
      // 16c: ifnull 191
      // 16f: iload 1
      // 170: istore 2
      // 171: aload 9
      // 173: arraylength
      // 174: bipush 1
      // 175: if_icmple 191
      // 178: iload 1
      // 179: istore 2
      // 17a: aload 9
      // 17c: bipush 0
      // 17d: aaload
      // 17e: ldc "revision"
      // 180: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 183: ifeq 191
      // 186: iload 1
      // 187: istore 2
      // 188: aload 8
      // 18a: aload 9
      // 18c: bipush 1
      // 18d: aaload
      // 18e: putfield com/umeng/commonsdk/internal/utils/c$a.i Ljava/lang/String;
      // 191: aload 9
      // 193: ifnull 1b8
      // 196: iload 1
      // 197: istore 2
      // 198: aload 9
      // 19a: arraylength
      // 19b: bipush 1
      // 19c: if_icmple 1b8
      // 19f: iload 1
      // 1a0: istore 2
      // 1a1: aload 9
      // 1a3: bipush 0
      // 1a4: aaload
      // 1a5: ldc "Hardware"
      // 1a7: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1aa: ifeq 1b8
      // 1ad: iload 1
      // 1ae: istore 2
      // 1af: aload 8
      // 1b1: aload 9
      // 1b3: bipush 1
      // 1b4: aaload
      // 1b5: putfield com/umeng/commonsdk/internal/utils/c$a.j Ljava/lang/String;
      // 1b8: aload 9
      // 1ba: ifnull 1df
      // 1bd: iload 1
      // 1be: istore 2
      // 1bf: aload 9
      // 1c1: arraylength
      // 1c2: bipush 1
      // 1c3: if_icmple 1df
      // 1c6: iload 1
      // 1c7: istore 2
      // 1c8: aload 9
      // 1ca: bipush 0
      // 1cb: aaload
      // 1cc: ldc "Revision"
      // 1ce: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1d1: ifeq 1df
      // 1d4: iload 1
      // 1d5: istore 2
      // 1d6: aload 8
      // 1d8: aload 9
      // 1da: bipush 1
      // 1db: aaload
      // 1dc: putfield com/umeng/commonsdk/internal/utils/c$a.k Ljava/lang/String;
      // 1df: aload 9
      // 1e1: ifnull 206
      // 1e4: iload 1
      // 1e5: istore 2
      // 1e6: aload 9
      // 1e8: arraylength
      // 1e9: bipush 1
      // 1ea: if_icmple 206
      // 1ed: iload 1
      // 1ee: istore 2
      // 1ef: aload 9
      // 1f1: bipush 0
      // 1f2: aaload
      // 1f3: ldc "Serial"
      // 1f5: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1f8: ifeq 206
      // 1fb: iload 1
      // 1fc: istore 2
      // 1fd: aload 8
      // 1ff: aload 9
      // 201: bipush 1
      // 202: aaload
      // 203: putfield com/umeng/commonsdk/internal/utils/c$a.l Ljava/lang/String;
      // 206: aload 9
      // 208: ifnull 22d
      // 20b: iload 1
      // 20c: istore 2
      // 20d: aload 9
      // 20f: arraylength
      // 210: bipush 1
      // 211: if_icmple 22d
      // 214: iload 1
      // 215: istore 2
      // 216: aload 9
      // 218: bipush 0
      // 219: aaload
      // 21a: ldc "implementer"
      // 21c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 21f: ifeq 22d
      // 222: iload 1
      // 223: istore 2
      // 224: aload 8
      // 226: aload 9
      // 228: bipush 1
      // 229: aaload
      // 22a: putfield com/umeng/commonsdk/internal/utils/c$a.e Ljava/lang/String;
      // 22d: iload 1
      // 22e: istore 2
      // 22f: aload 7
      // 231: invokevirtual java/io/BufferedReader.readLine ()Ljava/lang/String;
      // 234: astore 9
      // 236: iload 4
      // 238: istore 3
      // 239: iload 1
      // 23a: istore 0
      // 23b: goto 035
      // 23e: aload 6
      // 240: invokevirtual java/io/FileReader.close ()V
      // 243: aload 7
      // 245: invokevirtual java/io/BufferedReader.close ()V
      // 248: goto 2c9
      // 24b: astore 9
      // 24d: iload 2
      // 24e: istore 0
      // 24f: aload 6
      // 251: astore 9
      // 253: aload 7
      // 255: astore 6
      // 257: goto 2b0
      // 25a: astore 8
      // 25c: goto 28c
      // 25f: astore 7
      // 261: goto 281
      // 264: astore 7
      // 266: aconst_null
      // 267: astore 7
      // 269: aload 6
      // 26b: astore 9
      // 26d: aload 7
      // 26f: astore 6
      // 271: goto 2b0
      // 274: astore 6
      // 276: aconst_null
      // 277: astore 6
      // 279: goto 2b0
      // 27c: astore 7
      // 27e: aconst_null
      // 27f: astore 6
      // 281: aconst_null
      // 282: astore 9
      // 284: aload 7
      // 286: astore 8
      // 288: aload 9
      // 28a: astore 7
      // 28c: aload 6
      // 28e: ifnull 29b
      // 291: aload 6
      // 293: invokevirtual java/io/FileReader.close ()V
      // 296: goto 29b
      // 299: astore 6
      // 29b: aload 7
      // 29d: ifnull 2a5
      // 2a0: aload 7
      // 2a2: invokevirtual java/io/BufferedReader.close ()V
      // 2a5: aload 8
      // 2a7: athrow
      // 2a8: astore 6
      // 2aa: aconst_null
      // 2ab: astore 8
      // 2ad: aconst_null
      // 2ae: astore 6
      // 2b0: aload 9
      // 2b2: ifnull 2bf
      // 2b5: aload 9
      // 2b7: invokevirtual java/io/FileReader.close ()V
      // 2ba: goto 2bf
      // 2bd: astore 7
      // 2bf: aload 6
      // 2c1: ifnull 2c9
      // 2c4: aload 6
      // 2c6: invokevirtual java/io/BufferedReader.close ()V
      // 2c9: aload 8
      // 2cb: iload 0
      // 2cc: putfield com/umeng/commonsdk/internal/utils/c$a.c I
      // 2cf: aload 8
      // 2d1: areturn
      // 2d2: astore 9
      // 2d4: goto 269
      // 2d7: astore 6
      // 2d9: goto 243
      // 2dc: astore 6
      // 2de: goto 2c9
      // 2e1: astore 6
      // 2e3: goto 2a5
      // 2e6: astore 6
      // 2e8: goto 2c9
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String b() {
      String var0 = "";

      ProcessBuilder var2;
      try {
         var2 = new ProcessBuilder;
      } catch (Exception var18) {
         boolean var10001 = false;
         return var0.trim();
      }

      try {
         var2./* $VF: Unable to resugar constructor */<init>("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
      } catch (Exception var17) {
         boolean var20 = false;
         return var0.trim();
      }

      try {
         var19 = var2.start().getInputStream();
      } catch (Exception var16) {
         boolean var21 = false;
         return var0.trim();
      }

      byte[] var3;
      try {
         var3 = new byte[24];
      } catch (Exception var14) {
         boolean var22 = false;
         return var0.trim();
      }

      while (true) {
         try {
            if (var19.read(var3) == -1) {
               break;
            }
         } catch (Exception var15) {
            boolean var23 = false;
            return var0.trim();
         }

         StringBuilder var4;
         try {
            var4 = new StringBuilder;
         } catch (Exception var13) {
            boolean var24 = false;
            return var0.trim();
         }

         try {
            var4./* $VF: Unable to resugar constructor */<init>();
         } catch (Exception var12) {
            boolean var25 = false;
            return var0.trim();
         }

         try {
            var4.append(var0);
         } catch (Exception var11) {
            boolean var26 = false;
            return var0.trim();
         }

         String var5;
         try {
            var5 = new String;
         } catch (Exception var10) {
            boolean var27 = false;
            return var0.trim();
         }

         try {
            var5./* $VF: Unable to resugar constructor */<init>(var3);
         } catch (Exception var9) {
            boolean var28 = false;
            return var0.trim();
         }

         try {
            var4.append(var5);
         } catch (Exception var8) {
            boolean var29 = false;
            return var0.trim();
         }

         String var1 = var0;

         try {
            var0 = var4.toString();
         } catch (Exception var7) {
            boolean var30 = false;
            return var1.trim();
         }
      }

      try {
         var19.close();
         return var0.trim();
      } catch (Exception var6) {
         boolean var31 = false;
         return var0.trim();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String c() {
      String var0 = "";

      ProcessBuilder var2;
      try {
         var2 = new ProcessBuilder;
      } catch (Exception var18) {
         boolean var10001 = false;
         return var0.trim();
      }

      try {
         var2./* $VF: Unable to resugar constructor */<init>("/system/bin/cat", "/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq");
      } catch (Exception var17) {
         boolean var20 = false;
         return var0.trim();
      }

      InputStream var3;
      try {
         var3 = var2.start().getInputStream();
      } catch (Exception var16) {
         boolean var21 = false;
         return var0.trim();
      }

      try {
         var19 = new byte[24];
      } catch (Exception var14) {
         boolean var22 = false;
         return var0.trim();
      }

      while (true) {
         try {
            if (var3.read(var19) == -1) {
               break;
            }
         } catch (Exception var15) {
            boolean var23 = false;
            return var0.trim();
         }

         StringBuilder var5;
         try {
            var5 = new StringBuilder;
         } catch (Exception var13) {
            boolean var24 = false;
            return var0.trim();
         }

         try {
            var5./* $VF: Unable to resugar constructor */<init>();
         } catch (Exception var12) {
            boolean var25 = false;
            return var0.trim();
         }

         try {
            var5.append(var0);
         } catch (Exception var11) {
            boolean var26 = false;
            return var0.trim();
         }

         String var4;
         try {
            var4 = new String;
         } catch (Exception var10) {
            boolean var27 = false;
            return var0.trim();
         }

         try {
            var4./* $VF: Unable to resugar constructor */<init>(var19);
         } catch (Exception var9) {
            boolean var28 = false;
            return var0.trim();
         }

         try {
            var5.append(var4);
         } catch (Exception var8) {
            boolean var29 = false;
            return var0.trim();
         }

         String var1 = var0;

         try {
            var0 = var5.toString();
         } catch (Exception var7) {
            boolean var30 = false;
            return var1.trim();
         }
      }

      try {
         var3.close();
         return var0.trim();
      } catch (Exception var6) {
         boolean var31 = false;
         return var0.trim();
      }
   }

   public static String d() {
      Object var1 = null;

      Object var0;
      label251: {
         label236: {
            label235: {
               try {
                  FileReader var2 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/scaling_cur_freq");
                  var0 = new BufferedReader(var2);
                  break label235;
               } catch (Exception var43) {
               } finally {
                  ;
               }

               var0 = var1;
               break label236;
            }

            try {
               var1 = var0.readLine().trim();
               break label251;
            } catch (Exception var41) {
               var1 = var41;
            } finally {
               if (var0 != null) {
                  try {
                     var0.close();
                  } finally {
                     throw var1;
                  }
               }

               throw var1;
            }
         }

         if (var0 != null) {
            try {
               var0.close();
            } finally {
               return "";
            }
         }

         return "";
      }

      try {
         var0.close();
      } finally {
         ;
      }

      return (String)var1;
   }

   public static class a {
      public String a;
      public String b;
      public int c;
      public String d;
      public String e;
      public String f;
      public String g;
      public String h;
      public String i;
      public String j;
      public String k;
      public String l;
   }
}

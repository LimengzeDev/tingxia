package com.tencent.bugly.crashreport.crash.anr;

import com.tencent.bugly.proguard.al;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class TraceFileHelper {
   private static String a(BufferedReader var0) throws IOException {
      StringBuffer var3 = new StringBuffer();

      for (int var1 = 0; var1 < 3; var1++) {
         String var2 = var0.readLine();
         if (var2 == null) {
            return null;
         }

         StringBuilder var4 = new StringBuilder();
         var4.append(var2);
         var4.append("\n");
         var3.append(var4.toString());
      }

      return var3.toString();
   }

   private static Object[] a(BufferedReader var0, Pattern... var1) throws IOException {
      label19:
      while (true) {
         String var4 = var0.readLine();
         if (var4 != null) {
            int var3 = var1.length;
            int var2 = 0;

            while (true) {
               if (var2 >= var3) {
                  continue label19;
               }

               Pattern var5 = var1[var2];
               if (var5.matcher(var4).matches()) {
                  return new Object[]{var5, var4};
               }

               var2++;
            }
         }

         return null;
      }
   }

   private static String b(BufferedReader var0) throws IOException {
      StringBuffer var1 = new StringBuffer();

      while (true) {
         String var2 = var0.readLine();
         if (var2 == null || var2.trim().length() <= 0) {
            return var1.toString();
         }

         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append("\n");
         var1.append(var3.toString());
      }
   }

   public static TraceFileHelper.a readFirstDumpInfo(String var0, boolean var1) {
      if (var0 == null) {
         al.e("path:%s", var0);
         return null;
      } else {
         TraceFileHelper.a var2 = new TraceFileHelper.a();
         readTraceFile(var0, new TraceFileHelper.b(var2, var1) {
            final TraceFileHelper.a a;
            final boolean b;

            {
               this.a = var1;
               this.b = var2;
            }

            @Override
            public final boolean a(long var1) {
               al.c("process end %d", var1);
               return false;
            }

            @Override
            public final boolean a(long var1, long var3, String var5) {
               al.c("new process %s", var5);
               this.a.a = var1;
               this.a.b = var5;
               this.a.c = var3;
               return this.b;
            }

            @Override
            public final boolean a(String var1, int var2, String var3, String var4) {
               al.c("new thread %s", var1);
               if (this.a.d == null) {
                  this.a.d = new HashMap<>();
               }

               this.a.d.put(var1, new String[]{var3, var4, String.valueOf(var2)});
               return true;
            }
         });
         if (var2.a > 0L && var2.c > 0L && var2.b != null) {
            return var2;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var2.a);
            var3.append(" ");
            var3.append(var2.c);
            var3.append(" ");
            var3.append(var2.b);
            al.e("first dump error %s", var3.toString());
            return null;
         }
      }
   }

   public static TraceFileHelper.a readTargetDumpInfo(String var0, String var1, boolean var2) {
      if (var0 != null && var1 != null) {
         TraceFileHelper.a var3 = new TraceFileHelper.a();
         readTraceFile(var1, new TraceFileHelper.b(var3, var0, var2) {
            final TraceFileHelper.a a;
            final String b;
            final boolean c;

            {
               this.a = var1;
               this.b = var2;
               this.c = var3;
            }

            @Override
            public final boolean a(long var1) {
               al.c("process end %d", var1);
               return this.a.a <= 0L || this.a.c <= 0L || this.a.b == null;
            }

            @Override
            public final boolean a(long var1, long var3, String var5) {
               al.c("new process %s", var5);
               if (!var5.equals(this.b)) {
                  return true;
               } else {
                  this.a.a = var1;
                  this.a.b = var5;
                  this.a.c = var3;
                  return this.c;
               }
            }

            @Override
            public final boolean a(String var1, int var2, String var3, String var4) {
               al.c("new thread %s", var1);
               if (this.a.a > 0L && this.a.c > 0L && this.a.b != null) {
                  if (this.a.d == null) {
                     this.a.d = new HashMap<>();
                  }

                  this.a.d.put(var1, new String[]{var3, var4, String.valueOf(var2)});
               }

               return true;
            }
         });
         if (var3.a > 0L && var3.c > 0L && var3.b != null) {
            return var3;
         }
      }

      return null;
   }

   public static void readTraceFile(String param0, TraceFileHelper.b param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ifnull 2d0
      // 004: aload 1
      // 005: ifnonnull 00b
      // 008: goto 2d0
      // 00b: new java/io/File
      // 00e: dup
      // 00f: aload 0
      // 010: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 013: astore 11
      // 015: aload 11
      // 017: invokevirtual java/io/File.exists ()Z
      // 01a: ifne 01e
      // 01d: return
      // 01e: aload 11
      // 020: invokevirtual java/io/File.lastModified ()J
      // 023: pop2
      // 024: aload 11
      // 026: invokevirtual java/io/File.length ()J
      // 029: pop2
      // 02a: aconst_null
      // 02b: astore 8
      // 02d: aconst_null
      // 02e: astore 9
      // 030: aload 9
      // 032: astore 0
      // 033: new java/io/BufferedReader
      // 036: astore 7
      // 038: aload 9
      // 03a: astore 0
      // 03b: new java/io/FileReader
      // 03e: astore 10
      // 040: aload 9
      // 042: astore 0
      // 043: aload 10
      // 045: aload 11
      // 047: invokespecial java/io/FileReader.<init> (Ljava/io/File;)V
      // 04a: aload 9
      // 04c: astore 0
      // 04d: aload 7
      // 04f: aload 10
      // 051: invokespecial java/io/BufferedReader.<init> (Ljava/io/Reader;)V
      // 054: ldc "-{5}\\spid\\s\\d+\\sat\\s\\d+-\\d+-\\d+\\s\\d{2}:\\d{2}:\\d{2}\\s-{5}"
      // 056: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 059: astore 9
      // 05b: ldc "-{5}\\send\\s\\d+\\s-{5}"
      // 05d: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 060: astore 10
      // 062: ldc "Cmd\\sline:\\s(\\S+)"
      // 064: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 067: astore 8
      // 069: ldc "\".+\"\\s(daemon\\s){0,1}prio=\\d+\\stid=\\d+\\s.*"
      // 06b: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 06e: astore 11
      // 070: new java/text/SimpleDateFormat
      // 073: astore 0
      // 074: aload 0
      // 075: ldc "yyyy-MM-dd HH:mm:ss"
      // 077: getstatic java/util/Locale.US Ljava/util/Locale;
      // 07a: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;Ljava/util/Locale;)V
      // 07d: aload 7
      // 07f: bipush 1
      // 080: anewarray 51
      // 083: dup
      // 084: bipush 0
      // 085: aload 9
      // 087: aastore
      // 088: invokestatic com/tencent/bugly/crashreport/crash/anr/TraceFileHelper.a (Ljava/io/BufferedReader;[Ljava/util/regex/Pattern;)[Ljava/lang/Object;
      // 08b: astore 13
      // 08d: aload 13
      // 08f: ifnull 222
      // 092: aload 7
      // 094: bipush 1
      // 095: anewarray 51
      // 098: dup
      // 099: bipush 0
      // 09a: aload 8
      // 09c: aastore
      // 09d: invokestatic com/tencent/bugly/crashreport/crash/anr/TraceFileHelper.a (Ljava/io/BufferedReader;[Ljava/util/regex/Pattern;)[Ljava/lang/Object;
      // 0a0: astore 12
      // 0a2: aload 12
      // 0a4: ifnonnull 0c4
      // 0a7: ldc "Failed to find process name."
      // 0a9: bipush 0
      // 0aa: anewarray 4
      // 0ad: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0b0: pop
      // 0b1: aload 7
      // 0b3: invokevirtual java/io/BufferedReader.close ()V
      // 0b6: return
      // 0b7: astore 0
      // 0b8: aload 0
      // 0b9: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 0bc: ifne 0c3
      // 0bf: aload 0
      // 0c0: invokevirtual java/io/IOException.printStackTrace ()V
      // 0c3: return
      // 0c4: aload 13
      // 0c6: bipush 1
      // 0c7: aaload
      // 0c8: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 0cb: ldc "\\s"
      // 0cd: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 0d0: astore 13
      // 0d2: aload 13
      // 0d4: bipush 2
      // 0d5: aaload
      // 0d6: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 0d9: lstore 4
      // 0db: new java/lang/StringBuilder
      // 0de: astore 14
      // 0e0: aload 14
      // 0e2: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e5: aload 14
      // 0e7: aload 13
      // 0e9: bipush 4
      // 0ea: aaload
      // 0eb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ee: pop
      // 0ef: aload 14
      // 0f1: ldc " "
      // 0f3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f6: pop
      // 0f7: aload 14
      // 0f9: aload 13
      // 0fb: bipush 5
      // 0fc: aaload
      // 0fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 100: pop
      // 101: aload 0
      // 102: aload 14
      // 104: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 107: invokevirtual java/text/SimpleDateFormat.parse (Ljava/lang/String;)Ljava/util/Date;
      // 10a: invokevirtual java/util/Date.getTime ()J
      // 10d: lstore 2
      // 10e: aload 8
      // 110: aload 12
      // 112: bipush 1
      // 113: aaload
      // 114: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 117: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 11a: astore 12
      // 11c: aload 12
      // 11e: invokevirtual java/util/regex/Matcher.find ()Z
      // 121: pop
      // 122: aload 12
      // 124: bipush 1
      // 125: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 128: pop
      // 129: aload 1
      // 12a: lload 4
      // 12c: lload 2
      // 12d: aload 12
      // 12f: bipush 1
      // 130: invokevirtual java/util/regex/Matcher.group (I)Ljava/lang/String;
      // 133: invokeinterface com/tencent/bugly/crashreport/crash/anr/TraceFileHelper$b.a (JJLjava/lang/String;)Z 6
      // 138: istore 6
      // 13a: iload 6
      // 13c: ifne 152
      // 13f: aload 7
      // 141: invokevirtual java/io/BufferedReader.close ()V
      // 144: return
      // 145: astore 0
      // 146: aload 0
      // 147: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 14a: ifne 151
      // 14d: aload 0
      // 14e: invokevirtual java/io/IOException.printStackTrace ()V
      // 151: return
      // 152: aload 7
      // 154: bipush 2
      // 155: anewarray 51
      // 158: dup
      // 159: bipush 0
      // 15a: aload 11
      // 15c: aastore
      // 15d: dup
      // 15e: bipush 1
      // 15f: aload 10
      // 161: aastore
      // 162: invokestatic com/tencent/bugly/crashreport/crash/anr/TraceFileHelper.a (Ljava/io/BufferedReader;[Ljava/util/regex/Pattern;)[Ljava/lang/Object;
      // 165: astore 12
      // 167: aload 12
      // 169: ifnull 21f
      // 16c: aload 12
      // 16e: bipush 0
      // 16f: aaload
      // 170: aload 11
      // 172: if_acmpne 1ee
      // 175: aload 12
      // 177: bipush 1
      // 178: aaload
      // 179: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 17c: astore 12
      // 17e: ldc "\".+\""
      // 180: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 183: aload 12
      // 185: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 188: astore 13
      // 18a: aload 13
      // 18c: invokevirtual java/util/regex/Matcher.find ()Z
      // 18f: pop
      // 190: aload 13
      // 192: invokevirtual java/util/regex/Matcher.group ()Ljava/lang/String;
      // 195: astore 13
      // 197: aload 13
      // 199: bipush 1
      // 19a: aload 13
      // 19c: invokevirtual java/lang/String.length ()I
      // 19f: bipush 1
      // 1a0: isub
      // 1a1: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 1a4: astore 13
      // 1a6: aload 12
      // 1a8: ldc "NATIVE"
      // 1aa: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1ad: pop
      // 1ae: ldc "tid=\\d+"
      // 1b0: invokestatic java/util/regex/Pattern.compile (Ljava/lang/String;)Ljava/util/regex/Pattern;
      // 1b3: aload 12
      // 1b5: invokevirtual java/util/regex/Pattern.matcher (Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;
      // 1b8: astore 12
      // 1ba: aload 12
      // 1bc: invokevirtual java/util/regex/Matcher.find ()Z
      // 1bf: pop
      // 1c0: aload 12
      // 1c2: invokevirtual java/util/regex/Matcher.group ()Ljava/lang/String;
      // 1c5: astore 12
      // 1c7: aload 1
      // 1c8: aload 13
      // 1ca: aload 12
      // 1cc: aload 12
      // 1ce: ldc "="
      // 1d0: invokevirtual java/lang/String.indexOf (Ljava/lang/String;)I
      // 1d3: bipush 1
      // 1d4: iadd
      // 1d5: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 1d8: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 1db: aload 7
      // 1dd: invokestatic com/tencent/bugly/crashreport/crash/anr/TraceFileHelper.a (Ljava/io/BufferedReader;)Ljava/lang/String;
      // 1e0: aload 7
      // 1e2: invokestatic com/tencent/bugly/crashreport/crash/anr/TraceFileHelper.b (Ljava/io/BufferedReader;)Ljava/lang/String;
      // 1e5: invokeinterface com/tencent/bugly/crashreport/crash/anr/TraceFileHelper$b.a (Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Z 5
      // 1ea: pop
      // 1eb: goto 152
      // 1ee: aload 1
      // 1ef: aload 12
      // 1f1: bipush 1
      // 1f2: aaload
      // 1f3: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 1f6: ldc "\\s"
      // 1f8: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 1fb: bipush 2
      // 1fc: aaload
      // 1fd: invokestatic java/lang/Long.parseLong (Ljava/lang/String;)J
      // 200: invokeinterface com/tencent/bugly/crashreport/crash/anr/TraceFileHelper$b.a (J)Z 3
      // 205: istore 6
      // 207: iload 6
      // 209: ifne 21f
      // 20c: aload 7
      // 20e: invokevirtual java/io/BufferedReader.close ()V
      // 211: return
      // 212: astore 0
      // 213: aload 0
      // 214: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 217: ifne 21e
      // 21a: aload 0
      // 21b: invokevirtual java/io/IOException.printStackTrace ()V
      // 21e: return
      // 21f: goto 07d
      // 222: aload 7
      // 224: invokevirtual java/io/BufferedReader.close ()V
      // 227: return
      // 228: astore 0
      // 229: aload 0
      // 22a: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 22d: ifne 234
      // 230: aload 0
      // 231: invokevirtual java/io/IOException.printStackTrace ()V
      // 234: return
      // 235: astore 1
      // 236: aload 7
      // 238: astore 0
      // 239: goto 2b7
      // 23c: astore 0
      // 23d: aload 7
      // 23f: astore 1
      // 240: aload 0
      // 241: astore 7
      // 243: goto 24f
      // 246: astore 1
      // 247: goto 2b7
      // 24a: astore 7
      // 24c: aload 8
      // 24e: astore 1
      // 24f: aload 1
      // 250: astore 0
      // 251: aload 7
      // 253: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 256: ifne 260
      // 259: aload 1
      // 25a: astore 0
      // 25b: aload 7
      // 25d: invokevirtual java/lang/Exception.printStackTrace ()V
      // 260: aload 1
      // 261: astore 0
      // 262: aload 7
      // 264: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 267: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 26a: astore 8
      // 26c: aload 1
      // 26d: astore 0
      // 26e: new java/lang/StringBuilder
      // 271: astore 9
      // 273: aload 1
      // 274: astore 0
      // 275: aload 9
      // 277: invokespecial java/lang/StringBuilder.<init> ()V
      // 27a: aload 1
      // 27b: astore 0
      // 27c: aload 9
      // 27e: aload 7
      // 280: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 283: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 286: pop
      // 287: aload 1
      // 288: astore 0
      // 289: ldc_w "trace open fail:%s : %s"
      // 28c: bipush 2
      // 28d: anewarray 4
      // 290: dup
      // 291: bipush 0
      // 292: aload 8
      // 294: aastore
      // 295: dup
      // 296: bipush 1
      // 297: aload 9
      // 299: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 29c: aastore
      // 29d: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2a0: pop
      // 2a1: aload 1
      // 2a2: ifnull 2b6
      // 2a5: aload 1
      // 2a6: invokevirtual java/io/BufferedReader.close ()V
      // 2a9: return
      // 2aa: astore 0
      // 2ab: aload 0
      // 2ac: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 2af: ifne 2b6
      // 2b2: aload 0
      // 2b3: invokevirtual java/io/IOException.printStackTrace ()V
      // 2b6: return
      // 2b7: aload 0
      // 2b8: ifnull 2ce
      // 2bb: aload 0
      // 2bc: invokevirtual java/io/BufferedReader.close ()V
      // 2bf: goto 2ce
      // 2c2: astore 0
      // 2c3: aload 0
      // 2c4: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 2c7: ifne 2ce
      // 2ca: aload 0
      // 2cb: invokevirtual java/io/IOException.printStackTrace ()V
      // 2ce: aload 1
      // 2cf: athrow
      // 2d0: return
   }

   public static final class a {
      public long a;
      public String b;
      public long c;
      public Map<String, String[]> d;
   }

   public interface b {
      boolean a(long var1);

      boolean a(long var1, long var3, String var5);

      boolean a(String var1, int var2, String var3, String var4);
   }
}

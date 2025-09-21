package com.uc.crashsdk.a;

public class d {
   static final boolean a = true;
   private static boolean b;
   private static final Object c = new Object();
   private static boolean d;
   private static String e;
   private static String f;
   private static String g;
   private static final Object h = new Object();
   private static String i;

   private static StringBuilder a(StringBuilder var0, String var1, String var2) {
      if (var0.length() > 0) {
         var0.append("`");
      }

      var0.append(var1);
      var0.append("=");
      var0.append(var2);
      return var0;
   }

   public static void a() {
      long var0;
      if (com.uc.crashsdk.b.H()) {
         var0 = 900000L;
      } else {
         var0 = 90000L;
      }

      com.uc.crashsdk.a.f.a(0, new e(500), var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(int var0) {
      if (var0 != 500) {
         if (!a) {
            throw new AssertionError();
         }
      } else {
         Object var2 = c;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label189: {
            boolean var1;
            label182: {
               label181: {
                  try {
                     g = null;
                     if (!com.uc.crashsdk.b.F()) {
                        break label181;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label189;
                  }

                  var1 = false;
                  break label182;
               }

               var1 = true;
            }

            try {
               a(var1);
               if (com.uc.crashsdk.a.g.b(g)) {
                  com.uc.crashsdk.a.h.a(g);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var24 = false;
               break label189;
            }

            label172:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var25 = false;
               break label172;
            }
         }

         while (true) {
            Throwable var3 = var10000;

            try {
               // $VF: monitorexit
               throw var3;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               continue;
            }
         }
      }
   }

   private static boolean a(boolean param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 000: getstatic com/uc/crashsdk/a/d.d Z
      // 003: ifeq 008
      // 006: bipush 0
      // 007: ireturn
      // 008: iload 0
      // 009: bipush 1
      // 00a: ixor
      // 00b: putstatic com/uc/crashsdk/a/d.d Z
      // 00e: getstatic com/uc/crashsdk/a.b Ljava/lang/String;
      // 011: ldc "2.0"
      // 013: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 016: ifeq 023
      // 019: ldc 536870912
      // 01b: invokestatic com/uc/crashsdk/b.c (I)Z
      // 01e: ifeq 023
      // 021: bipush 0
      // 022: ireturn
      // 023: invokestatic com/uc/crashsdk/b.A ()Z
      // 026: ifne 02b
      // 029: bipush 0
      // 02a: ireturn
      // 02b: invokestatic com/uc/crashsdk/b.n ()Ljava/lang/String;
      // 02e: astore 7
      // 030: aload 7
      // 032: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;)Ljava/lang/String;
      // 035: astore 8
      // 037: aconst_null
      // 038: astore 6
      // 03a: lconst_0
      // 03b: lstore 4
      // 03d: aload 8
      // 03f: invokestatic com/uc/crashsdk/a/g.b (Ljava/lang/String;)Z
      // 042: ifeq 073
      // 045: aload 8
      // 047: ldc " "
      // 049: bipush 4
      // 04a: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 04d: astore 8
      // 04f: aload 8
      // 051: arraylength
      // 052: bipush 3
      // 053: if_icmpne 073
      // 056: aload 8
      // 058: bipush 0
      // 059: aaload
      // 05a: astore 6
      // 05c: aload 8
      // 05e: bipush 1
      // 05f: aaload
      // 060: bipush 0
      // 061: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/String;Z)J
      // 064: lstore 4
      // 066: aload 8
      // 068: bipush 2
      // 069: aaload
      // 06a: bipush 0
      // 06b: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/String;Z)J
      // 06e: l2i
      // 06f: istore 1
      // 070: goto 075
      // 073: bipush 0
      // 074: istore 1
      // 075: bipush 1
      // 076: putstatic com/uc/crashsdk/a/d.b Z
      // 079: invokestatic java/lang/System.currentTimeMillis ()J
      // 07c: lload 4
      // 07e: lsub
      // 07f: ldc2_w 259200000
      // 082: lcmp
      // 083: ifge 0b4
      // 086: ldc "o"
      // 088: aload 6
      // 08a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 08d: ifeq 095
      // 090: bipush 0
      // 091: istore 2
      // 092: goto 0b6
      // 095: ldc "2"
      // 097: aload 6
      // 099: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 09c: ifeq 0a6
      // 09f: bipush 0
      // 0a0: putstatic com/uc/crashsdk/a/d.b Z
      // 0a3: goto 090
      // 0a6: ldc "1"
      // 0a8: aload 6
      // 0aa: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ad: ifeq 0b4
      // 0b0: bipush 0
      // 0b1: putstatic com/uc/crashsdk/a/d.b Z
      // 0b4: bipush 1
      // 0b5: istore 2
      // 0b6: iload 2
      // 0b7: ifeq 24f
      // 0ba: iload 0
      // 0bb: ifeq 0c1
      // 0be: goto 24f
      // 0c1: iload 1
      // 0c2: invokestatic android/os/Process.myPid ()I
      // 0c5: if_icmpne 0ca
      // 0c8: bipush 0
      // 0c9: ireturn
      // 0ca: ldc "per"
      // 0cc: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 0cf: invokestatic com/uc/crashsdk/a/d.g ()Ljava/lang/String;
      // 0d2: astore 8
      // 0d4: aload 8
      // 0d6: ifnull 23b
      // 0d9: aload 8
      // 0db: ldc "retcode="
      // 0dd: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0e0: ifeq 23b
      // 0e3: aload 8
      // 0e5: ldc "retcode=0"
      // 0e7: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0ea: ifeq 0fd
      // 0ed: bipush 1
      // 0ee: putstatic com/uc/crashsdk/a/d.b Z
      // 0f1: ldc "o"
      // 0f3: astore 6
      // 0f5: ldc "aus"
      // 0f7: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 0fa: goto 120
      // 0fd: bipush 0
      // 0fe: putstatic com/uc/crashsdk/a/d.b Z
      // 101: ldc "1"
      // 103: aload 6
      // 105: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 108: ifeq 117
      // 10b: ldc "2"
      // 10d: astore 6
      // 10f: ldc "auf2"
      // 111: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 114: goto 120
      // 117: ldc "1"
      // 119: astore 6
      // 11b: ldc "auf1"
      // 11d: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 120: aload 7
      // 122: getstatic java/util/Locale.US Ljava/util/Locale;
      // 125: ldc "%s %d %d"
      // 127: bipush 3
      // 128: anewarray 4
      // 12b: dup
      // 12c: bipush 0
      // 12d: aload 6
      // 12f: aastore
      // 130: dup
      // 131: bipush 1
      // 132: invokestatic java/lang/System.currentTimeMillis ()J
      // 135: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 138: aastore
      // 139: dup
      // 13a: bipush 2
      // 13b: invokestatic android/os/Process.myPid ()I
      // 13e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 141: aastore
      // 142: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 145: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;Ljava/lang/String;)Z
      // 148: pop
      // 149: aload 8
      // 14b: invokestatic com/uc/crashsdk/a/g.b (Ljava/lang/String;)Z
      // 14e: ifeq 239
      // 151: aload 8
      // 153: ldc "`"
      // 155: bipush 30
      // 157: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 15a: astore 6
      // 15c: aload 6
      // 15e: arraylength
      // 15f: istore 3
      // 160: bipush 0
      // 161: istore 1
      // 162: iload 1
      // 163: iload 3
      // 164: if_icmpge 239
      // 167: aload 6
      // 169: iload 1
      // 16a: aaload
      // 16b: ldc "="
      // 16d: bipush 2
      // 16e: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 171: astore 8
      // 173: aload 8
      // 175: arraylength
      // 176: bipush 2
      // 177: if_icmpne 233
      // 17a: aload 8
      // 17c: bipush 0
      // 17d: aaload
      // 17e: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 181: astore 7
      // 183: aload 8
      // 185: bipush 1
      // 186: aaload
      // 187: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 18a: astore 8
      // 18c: aload 8
      // 18e: invokestatic com/uc/crashsdk/a/g.b (Ljava/lang/String;)Z
      // 191: ifeq 1a3
      // 194: aload 8
      // 196: ldc "http"
      // 198: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 19b: ifeq 1a3
      // 19e: bipush 1
      // 19f: istore 2
      // 1a0: goto 1a5
      // 1a3: bipush 0
      // 1a4: istore 2
      // 1a5: ldc "logurl"
      // 1a7: aload 7
      // 1a9: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1ac: ifeq 1bb
      // 1af: iload 2
      // 1b0: ifeq 233
      // 1b3: aload 8
      // 1b5: invokestatic com/uc/crashsdk/e.b (Ljava/lang/String;)V
      // 1b8: goto 233
      // 1bb: ldc "staturl"
      // 1bd: aload 7
      // 1bf: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1c2: ifeq 1d1
      // 1c5: iload 2
      // 1c6: ifeq 233
      // 1c9: aload 8
      // 1cb: invokestatic com/uc/crashsdk/a/h.b (Ljava/lang/String;)V
      // 1ce: goto 233
      // 1d1: ldc "policyurl"
      // 1d3: aload 7
      // 1d5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1d8: ifeq 224
      // 1db: iload 2
      // 1dc: ifeq 233
      // 1df: getstatic com/uc/crashsdk/a/d.h Ljava/lang/Object;
      // 1e2: astore 7
      // 1e4: aload 7
      // 1e6: monitorenter
      // 1e7: aload 8
      // 1e9: putstatic com/uc/crashsdk/a/d.i Ljava/lang/String;
      // 1ec: invokestatic com/uc/crashsdk/b.j ()Ljava/lang/String;
      // 1ef: astore 10
      // 1f1: new java/lang/StringBuilder
      // 1f4: astore 9
      // 1f6: aload 9
      // 1f8: invokespecial java/lang/StringBuilder.<init> ()V
      // 1fb: aload 9
      // 1fd: aload 8
      // 1ff: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 202: pop
      // 203: aload 9
      // 205: ldc "\n"
      // 207: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20a: pop
      // 20b: aload 10
      // 20d: aload 9
      // 20f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 212: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;Ljava/lang/String;)Z
      // 215: pop
      // 216: aload 7
      // 218: monitorexit
      // 219: goto 233
      // 21c: astore 6
      // 21e: aload 7
      // 220: monitorexit
      // 221: aload 6
      // 223: athrow
      // 224: ldc "logpolicy"
      // 226: aload 7
      // 228: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 22b: ifeq 233
      // 22e: aload 8
      // 230: invokestatic com/uc/crashsdk/e.c (Ljava/lang/String;)V
      // 233: iinc 1 1
      // 236: goto 162
      // 239: bipush 1
      // 23a: ireturn
      // 23b: aload 8
      // 23d: ifnonnull 248
      // 240: ldc "ner"
      // 242: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 245: goto 24d
      // 248: ldc "ser"
      // 24a: putstatic com/uc/crashsdk/a/d.g Ljava/lang/String;
      // 24d: bipush 0
      // 24e: ireturn
      // 24f: bipush 1
      // 250: ireturn
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String b() {
      try {
         StringBuilder var0 = new StringBuilder();
         var0.append("inv");
         var0.append(f);
         var0.append("cras");
         var0.append(e);
         return var0.toString();
      } catch (Throwable var2) {
         com.uc.crashsdk.a.g.b(var2);
         return "";
      }
   }

   public static void c() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/a/d.h Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/uc/crashsdk/a/d.i Ljava/lang/String;
      // 0a: aload 0
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 0
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   static byte[] d() {
      return new byte[]{6, 0, 23, 8};
   }

   public static boolean e() {
      try {
         if (com.uc.crashsdk.e.F() || com.uc.crashsdk.b.L()) {
            return true;
         }

         a(true);
      } finally {
         return b;
      }

      return b;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String f() {
      String var1 = i;
      if (com.uc.crashsdk.a.g.a(var1)) {
         Object var18 = h;
         synchronized (var18){} // $VF: monitorenter 
         String var15 = "https://errlog.umeng.com";

         Throwable var10000;
         label109: {
            label108: {
               try {
                  if (!com.uc.crashsdk.g.P()) {
                     break label108;
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label109;
               }

               var15 = "https://errlogos.umeng.com";
            }

            label103:
            try {
               StringBuilder var2 = new StringBuilder();
               var2.append(var15);
               var2.append("/api/crashsdk/validate");
               var15 = var2.toString();
               var15 = com.uc.crashsdk.a.g.a(com.uc.crashsdk.b.j(), var15, true);
               i = var15;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var20 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String g() {
      StringBuilder var1 = new StringBuilder();
      a(var1, "platform", com.uc.crashsdk.g.e());
      a(var1, "pkgname", com.uc.crashsdk.a.a);
      a(var1, "process", com.uc.crashsdk.e.h());
      a(var1, "version", com.uc.crashsdk.a.a());
      a(var1, "cver", "3.3.1.1");
      a(var1, "ctag", "release");
      String var0;
      if (com.uc.crashsdk.g.P()) {
         var0 = "true";
      } else {
         var0 = "false";
      }

      a(var1, "inter", var0);
      a(var1, "os", "android");
      var0 = var1.toString();
      byte[] var13 = new byte[16];
      com.uc.crashsdk.a.c.a(var13, 0, com.uc.crashsdk.a.h.j());
      com.uc.crashsdk.a.c.a(var13, 4, com.uc.crashsdk.a.c.a());
      com.uc.crashsdk.a.c.a(var13, 8, d());
      com.uc.crashsdk.a.c.a(var13, 12, com.uc.crashsdk.a.f());

      label82:
      try {
         var10 = com.uc.crashsdk.a.c.a(var0.getBytes(), var13, true);
      } catch (Throwable var8) {
         com.uc.crashsdk.a.g.a(var8);
         var10 = null;
         break label82;
      }

      if (var10 == null) {
         return null;
      } else {
         String var2 = f();
         if (var2 == null) {
            return null;
         } else {
            byte[] var11 = com.uc.crashsdk.a.c.a(var2, var10, false);
            if (var11 == null) {
               return null;
            } else {
               try {
                  var14 = com.uc.crashsdk.a.c.a(var11, var13, false);
               } catch (Throwable var7) {
                  com.uc.crashsdk.a.g.a(var7);
                  var0 = null;
                  return var0 != null ? new String((byte[])var0) : null;
               }

               return var14 != null ? new String(var14) : null;
            }
         }
      }
   }
}

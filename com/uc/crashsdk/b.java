package com.uc.crashsdk;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;

public class b {
   private static boolean A;
   private static boolean B;
   private static boolean C;
   private static boolean D;
   private static boolean E;
   private static boolean F;
   private static final Object G = new Object();
   private static String H;
   private static int I;
   private static boolean J;
   private static boolean K;
   private static boolean L;
   private static RandomAccessFile M;
   private static boolean N;
   private static final Object O = new Object();
   private static String P;
   private static boolean Q;
   private static volatile Object[] R;
   private static Runnable S = new com.uc.crashsdk.a.e(101);
   private static boolean T = false;
   private static long U = 0L;
   private static final Object V = new Object();
   private static long W = 0L;
   private static boolean X = false;
   private static boolean Y = false;
   private static boolean Z = false;
   public static boolean a;
   private static long aa = 0L;
   private static final WeakHashMap<Activity, Integer> ab = new WeakHashMap<>();
   private static boolean ac = false;
   private static String ad = null;
   private static boolean ae = false;
   private static boolean af = false;
   private static boolean ag = false;
   private static boolean ah = false;
   private static boolean ai = false;
   private static final Object aj = new Object();
   private static PendingIntent ak = null;
   public static boolean b;
   public static boolean c;
   public static boolean d;
   public static final Object e = new Object();
   public static boolean f;
   public static boolean g;
   public static boolean h;
   static final boolean i = true;
   private static String j;
   private static String k;
   private static String l;
   private static String m;
   private static String n;
   private static String o;
   private static String p;
   private static String q;
   private static String r;
   private static String s;
   private static String t;
   private static String u;
   private static String v;
   private static String w;
   private static boolean x;
   private static boolean y;
   private static volatile boolean z;

   public static boolean A() {
      return Y || !ad();
   }

   static boolean B() {
      return Y && !x;
   }

   static void C() {
      com.uc.crashsdk.a.f.a(2, new com.uc.crashsdk.a.e(100));
   }

   static void D() {
      if (d) {
         String var0 = ad;
         if (var0 != null) {
            JNIBridge.set(129, var0);
         }
      }
   }

   static String E() {
      String var1 = ad;
      String var0 = var1;
      if (var1 == null) {
         var0 = "";
      }

      return var0;
   }

   public static boolean F() {
      if (!ae) {
         boolean var0;
         if (!com.uc.crashsdk.a.g.a(com.uc.crashsdk.a.a) && com.uc.crashsdk.a.a.equals(com.uc.crashsdk.e.h())) {
            var0 = true;
         } else {
            var0 = false;
         }

         if (var0) {
            af = true;
            if (d) {
               JNIBridge.set(2, true);
            }
         }

         ae = true;
      }

      return af;
   }

   static void G() {
      ag = true;
      if (d) {
         JNIBridge.set(34, true);
      }
   }

   public static boolean H() {
      return ag;
   }

   public static int I() {
      boolean var0 = U();
      if (t()) {
         return var0 ? 3 : 6;
      } else if (s()) {
         return var0 ? 2 : 5;
      } else {
         return var0 ? 4 : 1;
      }
   }

   public static int J() {
      boolean var0 = V();
      boolean var2 = W();
      boolean var1 = X();
      if (t()) {
         if (var0) {
            return 12;
         } else if (var2) {
            return 14;
         } else {
            return var1 ? 16 : 98;
         }
      } else if (s()) {
         if (var0) {
            return 11;
         } else if (var2) {
            return 13;
         } else {
            return var1 ? 15 : 97;
         }
      } else {
         return 1;
      }
   }

   static void K() {
      if (d) {
         JNIBridge.nativeSet(27, (long)I, "12", null);
         JNIBridge.set(30, L);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean L() {
      if (!ai) {
         Object var1 = aj;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label108: {
            try {
               if (!ai) {
                  ah = ae();
                  ai = true;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label108;
            }

            label105:
            try {
               // $VF: monitorexit
               return ah;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var14 = false;
               break label105;
            }
         }

         while (true) {
            Throwable var0 = var10000;

            try {
               // $VF: monitorexit
               throw var0;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var15 = false;
               continue;
            }
         }
      } else {
         return ah;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void M() {
      if (!com.uc.crashsdk.e.F() && !L()) {
         if (ak == null) {
            if (com.uc.crashsdk.g.h() >= 0) {
               try {
                  Context var1 = com.uc.crashsdk.a.g.a();
                  Intent var0 = var1.getPackageManager().getLaunchIntentForPackage(var1.getPackageName());
                  var0.addFlags(335544320);
                  ak = PendingIntent.getActivity(var1, 0, var0, 0);
               } catch (Throwable var3) {
                  com.uc.crashsdk.a.g.a(var3);
                  return;
               }
            }
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static boolean N() {
      if (ak == null) {
         com.uc.crashsdk.a.a.b("Restart intent is null!");
         return false;
      } else {
         try {
            com.uc.crashsdk.a.a.a("crashsdk", "restarting ...");
            ((AlarmManager)com.uc.crashsdk.a.g.a().getSystemService("alarm")).set(1, System.currentTimeMillis() + 200L, ak);
            return true;
         } catch (Throwable var2) {
            com.uc.crashsdk.a.g.a(var2);
            return false;
         }
      }
   }

   private static String Q() {
      if (j == null) {
         j = d("ss");
      }

      return j;
   }

   private static String R() {
      if (l == null) {
         l = d("ctn");
      }

      return l;
   }

   private static String S() {
      if (m == null) {
         m = d("cta");
      }

      return m;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void T() {
      if (!z && !y) {
         Object var1 = G;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label566: {
            try {
               if (z) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var94) {
               var10000 = var94;
               boolean var10001 = false;
               break label566;
            }

            boolean var95;
            label555: {
               label554: {
                  try {
                     f(com.uc.crashsdk.g.U());
                     String var3 = p();
                     File var2 = new File(b());
                     File var4 = new File(R());
                     A = "f".equals(var3);
                     B = "b".equals(var3);
                     D = var2.exists();
                     var95 = var4.exists();
                     E = var95;
                     if (D) {
                        break label554;
                     }
                  } catch (Throwable var93) {
                     var10000 = var93;
                     boolean var99 = false;
                     break label566;
                  }

                  if (!var95) {
                     var95 = false;
                     break label555;
                  }
               }

               var95 = true;
            }

            try {
               C = var95;
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var100 = false;
               break label566;
            }

            label543:
            if (!var95) {
               try {
                  if (!A && !B) {
                     break label543;
                  }
               } catch (Throwable var91) {
                  var10000 = var91;
                  boolean var101 = false;
                  break label566;
               }

               try {
                  var95 = r();
                  F = var95;
                  C = var95;
               } catch (Throwable var90) {
                  var10000 = var90;
                  boolean var102 = false;
                  break label566;
               }
            }

            try {
               if (z()) {
                  Z();
               }
            } catch (Throwable var89) {
               Throwable var97 = var89;

               label529:
               try {
                  com.uc.crashsdk.a.g.a(var97);
                  break label529;
               } catch (Throwable var88) {
                  var10000 = var88;
                  boolean var103 = false;
                  break label566;
               }
            }

            label527:
            try {
               z = true;
               // $VF: monitorexit
               return;
            } catch (Throwable var87) {
               var10000 = var87;
               boolean var104 = false;
               break label527;
            }
         }

         while (true) {
            Throwable var98 = var10000;

            try {
               // $VF: monitorexit
               throw var98;
            } catch (Throwable var86) {
               var10000 = var86;
               boolean var105 = false;
               continue;
            }
         }
      }
   }

   private static boolean U() {
      T();
      return C;
   }

   private static boolean V() {
      T();
      return D;
   }

   private static boolean W() {
      T();
      return E;
   }

   private static boolean X() {
      T();
      return F;
   }

   private static void Y() {
      if (d) {
         JNIBridge.set(26, x);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void Z() {
      if (!T) {
         T = true;

         label98:
         try {
            File var0 = new File(b());
            var0.delete();
         } catch (Throwable var12) {
            com.uc.crashsdk.a.g.a(var12);
            break label98;
         }

         label95:
         try {
            File var13 = new File(R());
            var13.delete();
         } catch (Throwable var11) {
            com.uc.crashsdk.a.g.a(var11);
            break label95;
         }

         label93:
         try {
            if (d) {
               JNIBridge.cmd(16);
            } else {
               File var14 = new File(S());
               var14.delete();
            }
         } catch (Throwable var10) {
            com.uc.crashsdk.a.g.a(var10);
            break label93;
         }
      }

      Object[] var15 = ab();
      if (!var15[0].equals(P) && R == null) {
         a(var15);
      } else {
         Q = true;
         aa();
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Object a(Object var0, Class<?> var1, String var2) {
      if (var0 == null) {
         return null;
      } else {
         Class var3 = var1;
         if (var1 == null) {
            var3 = var0.getClass();
         }

         try {
            Field var6 = var3.getDeclaredField(var2);
            var6.setAccessible(true);
            return var6.get(var0);
         } catch (Throwable var5) {
            com.uc.crashsdk.a.g.a(var5);
            return null;
         }
      }
   }

   static String a() {
      String var3 = H;
      if (var3 != null) {
         return var3;
      } else {
         String var4 = com.uc.crashsdk.e.h();
         if (com.uc.crashsdk.a.g.a(var4)) {
            H = "LLUN";
         } else {
            int var1 = var4.length();
            int var0 = 0;
            var3 = var4;
            if (var1 > 48) {
               var0 = var4.length();
               var3 = var4.substring(0, 48);
               var0 -= 48;
            }

            StringBuilder var9 = new StringBuilder();
            byte[] var8 = var3.getBytes();

            for (int var6 = var8.length - 1; var6 >= 0; var6--) {
               byte var2 = var8[var6];
               if (var2 == 46) {
                  var9.append('0');
               } else if (var2 == 58) {
                  var9.append('1');
               } else if (var2 >= 97 && var2 <= 122) {
                  var9.append((char)(var2 + 65 - 97));
               } else if (var2 >= 65 && var2 <= 90) {
                  var9.append((char)var2);
               } else if (var2 >= 48 && var2 <= 57) {
                  var9.append((char)var2);
               } else {
                  var9.append('2');
               }
            }

            if (var0 > 0) {
               var9.append(String.valueOf(var0));
            }

            H = var9.toString();
         }

         return H;
      }
   }

   static String a(String var0) {
      if (var0 == null || var0.length() <= 0) {
         return null;
      } else if (!var0.endsWith(".st")) {
         return null;
      } else {
         int var1 = var0.lastIndexOf(".st");
         if (!i && var1 < 0) {
            throw new AssertionError();
         } else {
            var0 = var0.substring(0, var1);
            if (var0.length() <= 0) {
               return null;
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append(var0);
               var2.append(".stcb");
               return var2.toString();
            }
         }
      }
   }

   public static void a(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 1
      // 002: bipush 1
      // 003: istore 2
      // 004: iload 0
      // 005: tableswitch 35 100 104 164 105 90 62 44
      // 028: getstatic com/uc/crashsdk/b.i Z
      // 02b: ifeq 181
      // 02e: goto 180
      // 031: invokestatic com/uc/crashsdk/a/h.d ()V
      // 034: bipush 102
      // 036: invokestatic com/uc/crashsdk/f.a (I)V
      // 039: invokestatic com/uc/crashsdk/b.F ()Z
      // 03c: ifeq 180
      // 03f: invokestatic com/uc/crashsdk/e.C ()V
      // 042: return
      // 043: new java/io/File
      // 046: astore 5
      // 048: aload 5
      // 04a: invokestatic com/uc/crashsdk/b.S ()Ljava/lang/String;
      // 04d: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 050: aload 5
      // 052: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/File;)Z
      // 055: pop
      // 056: return
      // 057: astore 5
      // 059: aload 5
      // 05b: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 05e: return
      // 05f: bipush 1
      // 060: new com/uc/crashsdk/a/e
      // 063: dup
      // 064: bipush 103
      // 066: invokespecial com/uc/crashsdk/a/e.<init> (I)V
      // 069: invokestatic com/uc/crashsdk/a/f.a (ILjava/lang/Runnable;)Z
      // 06c: pop
      // 06d: return
      // 06e: new java/io/File
      // 071: astore 5
      // 073: aload 5
      // 075: invokestatic com/uc/crashsdk/b.Q ()Ljava/lang/String;
      // 078: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 07b: aload 5
      // 07d: invokevirtual java/io/File.exists ()Z
      // 080: ifne 086
      // 083: goto 088
      // 086: bipush 0
      // 087: istore 2
      // 088: iload 2
      // 089: putstatic com/uc/crashsdk/b.N Z
      // 08c: iload 2
      // 08d: ifne 096
      // 090: getstatic com/uc/crashsdk/b.Q Z
      // 093: ifeq 0a0
      // 096: invokestatic com/uc/crashsdk/b.ab ()[Ljava/lang/Object;
      // 099: invokestatic com/uc/crashsdk/b.a ([Ljava/lang/Object;)V
      // 09c: bipush 0
      // 09d: putstatic com/uc/crashsdk/b.Q Z
      // 0a0: return
      // 0a1: astore 5
      // 0a3: aload 5
      // 0a5: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0a8: return
      // 0a9: invokestatic com/uc/crashsdk/b.ac ()Ljava/lang/Object;
      // 0ac: astore 5
      // 0ae: aload 5
      // 0b0: ifnull 180
      // 0b3: aload 5
      // 0b5: aconst_null
      // 0b6: ldc_w "mActivities"
      // 0b9: invokestatic com/uc/crashsdk/b.a (Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
      // 0bc: astore 5
      // 0be: aload 5
      // 0c0: ifnull 180
      // 0c3: aload 5
      // 0c5: checkcast java/util/Map
      // 0c8: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 0cd: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 0d2: astore 5
      // 0d4: bipush 0
      // 0d5: istore 2
      // 0d6: iload 1
      // 0d7: istore 0
      // 0d8: aload 5
      // 0da: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0df: ifeq 170
      // 0e2: aload 5
      // 0e4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e9: checkcast java/util/Map$Entry
      // 0ec: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0f1: astore 6
      // 0f3: iload 2
      // 0f4: istore 3
      // 0f5: aload 6
      // 0f7: ifnull 169
      // 0fa: aload 6
      // 0fc: aconst_null
      // 0fd: ldc_w "activity"
      // 100: invokestatic com/uc/crashsdk/b.a (Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
      // 103: checkcast android/app/Activity
      // 106: astore 7
      // 108: iload 2
      // 109: istore 3
      // 10a: aload 7
      // 10c: ifnull 169
      // 10f: aload 6
      // 111: aconst_null
      // 112: ldc_w "paused"
      // 115: invokestatic com/uc/crashsdk/b.a (Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
      // 118: checkcast java/lang/Boolean
      // 11b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11e: istore 4
      // 120: aload 6
      // 122: aconst_null
      // 123: ldc_w "stopped"
      // 126: invokestatic com/uc/crashsdk/b.a (Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;
      // 129: checkcast java/lang/Boolean
      // 12c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12f: istore 3
      // 130: getstatic com/uc/crashsdk/b.ab Ljava/util/WeakHashMap;
      // 133: astore 6
      // 135: aload 6
      // 137: monitorenter
      // 138: iload 4
      // 13a: ifne 14b
      // 13d: iload 3
      // 13e: ifeq 144
      // 141: goto 14b
      // 144: bipush 1
      // 145: istore 0
      // 146: bipush 1
      // 147: istore 2
      // 148: goto 14d
      // 14b: bipush 2
      // 14c: istore 0
      // 14d: aload 6
      // 14f: aload 7
      // 151: iload 0
      // 152: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 155: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 158: pop
      // 159: aload 6
      // 15b: monitorexit
      // 15c: iload 2
      // 15d: istore 3
      // 15e: goto 169
      // 161: astore 5
      // 163: aload 6
      // 165: monitorexit
      // 166: aload 5
      // 168: athrow
      // 169: bipush 1
      // 16a: istore 0
      // 16b: iload 3
      // 16c: istore 2
      // 16d: goto 0d8
      // 170: iload 0
      // 171: ifeq 178
      // 174: iload 2
      // 175: invokestatic com/uc/crashsdk/b.b (Z)V
      // 178: return
      // 179: astore 5
      // 17b: aload 5
      // 17d: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 180: return
      // 181: new java/lang/AssertionError
      // 184: dup
      // 185: invokespecial java/lang/AssertionError.<init> ()V
      // 188: athrow
   }

   public static void a(boolean var0) {
      L = var0;
      if (d) {
         JNIBridge.set(30, var0);
      }
   }

   private static void a(Object[] param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: putstatic com/uc/crashsdk/b.R [Ljava/lang/Object;
      // 004: getstatic com/uc/crashsdk/b.O Ljava/lang/Object;
      // 007: astore 4
      // 009: aload 4
      // 00b: monitorenter
      // 00c: aload 0
      // 00d: bipush 0
      // 00e: aaload
      // 00f: checkcast java/lang/String
      // 012: astore 5
      // 014: aload 0
      // 015: bipush 1
      // 016: aaload
      // 017: checkcast java/lang/Long
      // 01a: invokevirtual java/lang/Long.longValue ()J
      // 01d: lstore 2
      // 01e: lload 2
      // 01f: getstatic com/uc/crashsdk/b.U J
      // 022: lcmp
      // 023: ifge 04d
      // 026: ldc_w "crashsdk"
      // 029: getstatic java/util/Locale.US Ljava/util/Locale;
      // 02c: ldc_w "Update state generation %d, last is: %d"
      // 02f: bipush 2
      // 030: anewarray 4
      // 033: dup
      // 034: bipush 0
      // 035: lload 2
      // 036: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 039: aastore
      // 03a: dup
      // 03b: bipush 1
      // 03c: getstatic com/uc/crashsdk/b.U J
      // 03f: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 042: aastore
      // 043: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 046: invokestatic com/uc/crashsdk/a/a.c (Ljava/lang/String;Ljava/lang/String;)V
      // 049: aload 4
      // 04b: monitorexit
      // 04c: return
      // 04d: lload 2
      // 04e: putstatic com/uc/crashsdk/b.U J
      // 051: invokestatic com/uc/crashsdk/b.Q ()Ljava/lang/String;
      // 054: astore 0
      // 055: getstatic com/uc/crashsdk/b.d Z
      // 058: ifeq 09c
      // 05b: getstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 05e: astore 6
      // 060: aload 6
      // 062: ifnull 06e
      // 065: aload 6
      // 067: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 06a: aconst_null
      // 06b: putstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 06e: aload 0
      // 06f: aload 5
      // 071: getstatic com/uc/crashsdk/b.N Z
      // 074: invokestatic com/uc/crashsdk/JNIBridge.nativeChangeState (Ljava/lang/String;Ljava/lang/String;Z)Z
      // 077: istore 1
      // 078: bipush 0
      // 079: putstatic com/uc/crashsdk/b.N Z
      // 07c: iload 1
      // 07d: ifne 0f9
      // 080: new java/lang/StringBuilder
      // 083: astore 0
      // 084: aload 0
      // 085: ldc_w "write state failed: "
      // 088: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 08b: aload 0
      // 08c: aload 5
      // 08e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 091: pop
      // 092: aload 0
      // 093: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 096: invokestatic com/uc/crashsdk/a/a.b (Ljava/lang/String;)V
      // 099: goto 0f9
      // 09c: getstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 09f: astore 6
      // 0a1: aload 6
      // 0a3: ifnull 0ac
      // 0a6: getstatic com/uc/crashsdk/b.N Z
      // 0a9: ifeq 0df
      // 0ac: aload 6
      // 0ae: ifnull 0ba
      // 0b1: aload 6
      // 0b3: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 0b6: aconst_null
      // 0b7: putstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 0ba: new java/io/RandomAccessFile
      // 0bd: astore 6
      // 0bf: aload 6
      // 0c1: aload 0
      // 0c2: ldc_w "rw"
      // 0c5: invokespecial java/io/RandomAccessFile.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 0c8: aload 6
      // 0ca: putstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 0cd: aload 6
      // 0cf: lconst_0
      // 0d0: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 0d3: bipush 0
      // 0d4: putstatic com/uc/crashsdk/b.N Z
      // 0d7: goto 0df
      // 0da: astore 0
      // 0db: aload 0
      // 0dc: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0df: getstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 0e2: aload 5
      // 0e4: invokevirtual java/lang/String.getBytes ()[B
      // 0e7: invokevirtual java/io/RandomAccessFile.write ([B)V
      // 0ea: getstatic com/uc/crashsdk/b.M Ljava/io/RandomAccessFile;
      // 0ed: lconst_0
      // 0ee: invokevirtual java/io/RandomAccessFile.seek (J)V
      // 0f1: goto 0f9
      // 0f4: astore 0
      // 0f5: aload 0
      // 0f6: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0f9: aload 5
      // 0fb: putstatic com/uc/crashsdk/b.P Ljava/lang/String;
      // 0fe: aload 4
      // 100: monitorexit
      // 101: aconst_null
      // 102: putstatic com/uc/crashsdk/b.R [Ljava/lang/Object;
      // 105: return
      // 106: astore 0
      // 107: aload 4
      // 109: monitorexit
      // 10a: aload 0
      // 10b: athrow
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(Context var0) {
      Application var1 = (Application)var0;

      try {
         c var4 = new c();
         var1.registerActivityLifecycleCallbacks(var4);
      } catch (Throwable var3) {
         com.uc.crashsdk.a.g.a(var3);
         return false;
      }

      if (com.uc.crashsdk.g.J()) {
         C();
      }

      return true;
   }

   public static boolean a(Object param0, String param1, com.uc.crashsdk.a.e param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: getstatic com/uc/crashsdk/b.d Z
      // 005: istore 5
      // 007: aconst_null
      // 008: astore 8
      // 00a: aconst_null
      // 00b: astore 9
      // 00d: aconst_null
      // 00e: astore 7
      // 010: bipush 0
      // 011: istore 4
      // 013: bipush 0
      // 014: istore 6
      // 016: iload 5
      // 018: ifeq 078
      // 01b: aload 1
      // 01c: invokestatic com/uc/crashsdk/JNIBridge.nativeOpenFile (Ljava/lang/String;)I
      // 01f: istore 3
      // 020: iload 3
      // 021: ifge 044
      // 024: new java/lang/StringBuilder
      // 027: astore 2
      // 028: aload 2
      // 029: ldc_w "Can not open file: "
      // 02c: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 02f: aload 2
      // 030: aload 1
      // 031: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 034: pop
      // 035: ldc_w "crashsdk"
      // 038: aload 2
      // 039: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03c: aconst_null
      // 03d: invokestatic com/uc/crashsdk/a/a.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 040: aload 0
      // 041: monitorexit
      // 042: bipush 0
      // 043: ireturn
      // 044: iload 3
      // 045: bipush 1
      // 046: invokestatic com/uc/crashsdk/JNIBridge.nativeLockFile (IZ)Z
      // 049: istore 5
      // 04b: aload 2
      // 04c: invokevirtual com/uc/crashsdk/a/e.a ()Z
      // 04f: istore 4
      // 051: iload 5
      // 053: ifeq 05c
      // 056: iload 3
      // 057: bipush 0
      // 058: invokestatic com/uc/crashsdk/JNIBridge.nativeLockFile (IZ)Z
      // 05b: pop
      // 05c: iload 3
      // 05d: invokestatic com/uc/crashsdk/JNIBridge.nativeCloseFile (I)V
      // 060: goto 156
      // 063: astore 1
      // 064: iload 5
      // 066: ifeq 06f
      // 069: iload 3
      // 06a: bipush 0
      // 06b: invokestatic com/uc/crashsdk/JNIBridge.nativeLockFile (IZ)Z
      // 06e: pop
      // 06f: aload 1
      // 070: athrow
      // 071: astore 1
      // 072: iload 3
      // 073: invokestatic com/uc/crashsdk/JNIBridge.nativeCloseFile (I)V
      // 076: aload 1
      // 077: athrow
      // 078: new java/io/File
      // 07b: astore 10
      // 07d: aload 10
      // 07f: aload 1
      // 080: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 083: aload 10
      // 085: invokevirtual java/io/File.exists ()Z
      // 088: istore 5
      // 08a: iload 5
      // 08c: ifne 09d
      // 08f: aload 10
      // 091: invokevirtual java/io/File.createNewFile ()Z
      // 094: pop
      // 095: goto 09d
      // 098: astore 1
      // 099: aload 1
      // 09a: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 09d: aload 7
      // 09f: astore 1
      // 0a0: new java/io/RandomAccessFile
      // 0a3: astore 11
      // 0a5: aload 7
      // 0a7: astore 1
      // 0a8: aload 11
      // 0aa: aload 10
      // 0ac: ldc_w "rw"
      // 0af: invokespecial java/io/RandomAccessFile.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 0b2: aload 7
      // 0b4: astore 1
      // 0b5: aload 11
      // 0b7: invokevirtual java/io/RandomAccessFile.getChannel ()Ljava/nio/channels/FileChannel;
      // 0ba: astore 10
      // 0bc: aload 10
      // 0be: astore 1
      // 0bf: goto 0d2
      // 0c2: astore 2
      // 0c3: goto 15b
      // 0c6: astore 10
      // 0c8: aload 7
      // 0ca: astore 1
      // 0cb: aload 10
      // 0cd: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0d0: aconst_null
      // 0d1: astore 1
      // 0d2: aload 8
      // 0d4: astore 7
      // 0d6: aload 1
      // 0d7: ifnull 100
      // 0da: aload 1
      // 0db: invokevirtual java/nio/channels/FileChannel.lock ()Ljava/nio/channels/FileLock;
      // 0de: astore 7
      // 0e0: goto 100
      // 0e3: astore 2
      // 0e4: goto 15b
      // 0e7: astore 7
      // 0e9: iload 6
      // 0eb: istore 4
      // 0ed: aload 7
      // 0ef: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 0f2: aload 8
      // 0f4: astore 7
      // 0f6: goto 100
      // 0f9: astore 7
      // 0fb: aload 1
      // 0fc: astore 2
      // 0fd: goto 14b
      // 100: aload 2
      // 101: invokevirtual com/uc/crashsdk/a/e.a ()Z
      // 104: istore 5
      // 106: aload 7
      // 108: ifnull 11c
      // 10b: aload 7
      // 10d: invokevirtual java/nio/channels/FileLock.release ()V
      // 110: goto 11c
      // 113: astore 2
      // 114: iload 5
      // 116: istore 4
      // 118: aload 2
      // 119: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 11c: aload 1
      // 11d: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 120: iload 5
      // 122: istore 4
      // 124: goto 156
      // 127: astore 2
      // 128: aload 7
      // 12a: ifnull 140
      // 12d: aload 7
      // 12f: invokevirtual java/nio/channels/FileLock.release ()V
      // 132: goto 140
      // 135: astore 7
      // 137: iload 6
      // 139: istore 4
      // 13b: aload 7
      // 13d: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 140: iload 6
      // 142: istore 4
      // 144: aload 2
      // 145: athrow
      // 146: astore 7
      // 148: aload 9
      // 14a: astore 2
      // 14b: aload 2
      // 14c: astore 1
      // 14d: aload 7
      // 14f: invokestatic com/uc/crashsdk/a/g.a (Ljava/lang/Throwable;)V
      // 152: aload 2
      // 153: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 156: aload 0
      // 157: monitorexit
      // 158: iload 4
      // 15a: ireturn
      // 15b: aload 1
      // 15c: invokestatic com/uc/crashsdk/a/g.a (Ljava/io/Closeable;)V
      // 15f: aload 2
      // 160: athrow
      // 161: astore 1
      // 162: aload 0
      // 163: monitorexit
      // 164: aload 1
      // 165: athrow
   }

   private static void aa() {
      if (!com.uc.crashsdk.a.f.b(S)) {
         com.uc.crashsdk.a.f.a(1, S);
      } else {
         Object[] var0 = R;
         if (var0 == null || !ab()[0].equals(var0[0])) {
            com.uc.crashsdk.a.f.a(S);
            com.uc.crashsdk.a.f.a(1, S);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Object[] ab() {
      Object var2 = V;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label143: {
         try {
            long var0 = W + 1L;
            W = var0;
            if (x) {
               // $VF: monitorexit
               return new Object[]{"e", var0};
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label143;
         }

         try {
            if (B()) {
               long var25 = W;
               // $VF: monitorexit
               return new Object[]{"f", var25};
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var26 = false;
            break label143;
         }

         label130:
         try {
            long var24 = W;
            // $VF: monitorexit
            return new Object[]{"b", var24};
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var27 = false;
            break label130;
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static Object ac() {
      Class var0 = (Class)a((Application)com.uc.crashsdk.a.g.a(), Application.class, "mLoadedApk");
      if (var0 != null) {
         var0 = a(var0, null, "mActivityThread");
         if (var0 != null) {
            return var0;
         }
      }

      Throwable var10000;
      label114: {
         try {
            var0 = Class.forName("android.app.ActivityThread");
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var10001 = false;
            break label114;
         }

         if (var0 == null) {
            return null;
         }

         try {
            var15 = var0.getDeclaredMethod("currentActivityThread");
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var17 = false;
            break label114;
         }

         if (var15 == null) {
            return null;
         }

         label97:
         try {
            var15.setAccessible(true);
            return var15.invoke(null);
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var18 = false;
            break label97;
         }
      }

      Throwable var16 = var10000;
      com.uc.crashsdk.a.g.a(var16);
      return null;
   }

   private static boolean ad() {
      String var0 = com.uc.crashsdk.a.g.a(new File("/proc/self/cgroup"), 512, false);
      return com.uc.crashsdk.a.g.a(var0) ? false : var0.contains("/bg_non_interactive") || var0.contains("/background");
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean ae() {
      label112: {
         Throwable var10000;
         label115: {
            Method var2;
            try {
               var2 = Process.class.getDeclaredMethod("isIsolated");
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label115;
            }

            if (var2 == null) {
               break label112;
            }

            try {
               var2.setAccessible(true);
               var15 = var2.invoke(null);
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label115;
            }

            if (var15 == null) {
               break label112;
            }

            label103:
            try {
               if (var15 instanceof Boolean) {
                  return (Boolean)var15;
               }
               break label112;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               break label103;
            }
         }

         Throwable var16 = var10000;
         com.uc.crashsdk.a.g.a(var16);
      }

      int var0 = Process.myUid() % 100000;
      return var0 >= 99000 && var0 <= 99999;
   }

   static String b() {
      if (k == null) {
         k = d("ctj");
      }

      return k;
   }

   public static String b(String var0) {
      StringBuilder var1 = new StringBuilder("debug.crs.");
      var1.append(var0);
      return var1.toString();
   }

   public static void b(int var0) {
      I = var0;
      K();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void b(Context var0) {
      com.uc.crashsdk.a.a.a("Restart APP");
      if (var0 != null) {
         if (p == null) {
            p = d("rt");
         }

         File var7 = new File(p);
         long var1 = -1L;

         label87: {
            long var3;
            try {
               var3 = Long.parseLong(com.uc.crashsdk.a.g.d(var7));
            } catch (Throwable var13) {
               com.uc.crashsdk.a.g.a(var13);
               break label87;
            }

            var1 = var3;
         }

         boolean var5;
         long var15;
         boolean var6 = false;
         var15 = System.currentTimeMillis() / 1000L;
         var5 = var6;
         label83:
         if (com.uc.crashsdk.g.h() >= 0) {
            if (var1 > 0L) {
               var5 = var6;
               if (var15 - var1 <= (long)com.uc.crashsdk.g.h()) {
                  break label83;
               }
            }

            f(com.uc.crashsdk.g.U());
            com.uc.crashsdk.a.g.a(var7, String.valueOf(var15));
            var5 = true;
         }

         StringBuilder var14 = new StringBuilder("lastTime: ");
         var14.append(var1);
         var14.append(", currentTime: ");
         var14.append(var15);
         var14.append(", needRestart: ");
         var14.append(var5);
         com.uc.crashsdk.a.a.a(var14.toString());
         if (var5) {
            label75:
            try {
               com.uc.crashsdk.d.a(true);
            } catch (Throwable var12) {
               com.uc.crashsdk.a.g.a(var12);
               break label75;
            }

            N();
         }
      }
   }

   public static void b(boolean var0) {
      if (!com.uc.crashsdk.e.u()) {
         if (var0 && x) {
            if (com.uc.crashsdk.g.M()) {
               Log.v("crashsdk", "setForeground, reset sExited to false!!!");
            }

            x = false;
            Y();
         }

         boolean var1;
         if (!com.uc.crashsdk.e.F() && !L()) {
            var1 = false;
         } else {
            var1 = true;
         }

         long var2 = System.currentTimeMillis();
         if (X && !Y && var0) {
            long var4 = aa;
            if (var4 != 0L && !var1 && var2 - var4 > 1800000L) {
               com.uc.crashsdk.a.f.a(1, new com.uc.crashsdk.a.e(104), 1000L);
            }
         }

         aa = var2;
         Y = var0;
         if (var0) {
            X = true;
         }

         if (d) {
            JNIBridge.nativeSetForeground(var0);
         }

         if (!x) {
            if (!var1) {
               T();
               Z();
               if (var0) {
                  com.uc.crashsdk.a.a(false);
                  if (!Z) {
                     com.uc.crashsdk.e.B();
                     Z = true;
                  }
               }

               if (!N) {
                  aa();
               }

               com.uc.crashsdk.e.c(var0);
            }
         }
      }
   }

   static String c() {
      if (n == null) {
         n = d("st");
      }

      return n;
   }

   public static boolean c(int var0) {
      return (var0 & I) != 0;
   }

   private static String d(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(com.uc.crashsdk.g.U());
      var1.append(a());
      var1.append(".");
      var1.append(var0);
      return var1.toString();
   }

   static File[] d() {
      return e(".st");
   }

   static String e() {
      if (o == null) {
         o = d("stcb");
      }

      return o;
   }

   private static File[] e(String var0) {
      if (!i && var0.length() <= 0) {
         throw new AssertionError();
      } else {
         File[] var4 = new File(com.uc.crashsdk.g.U()).listFiles();
         if (var4 != null) {
            ArrayList var5 = new ArrayList();

            for (File var3 : var4) {
               if (var3.getPath().endsWith(var0)) {
                  var5.add(var3);
               }
            }

            return var5.toArray(new File[var5.size()]);
         } else {
            return null;
         }
      }
   }

   private static boolean f(String var0) {
      File var1 = new File(var0);
      if (!var1.exists()) {
         var1.mkdirs();
      }

      if (var1.isDirectory()) {
         return true;
      } else {
         com.uc.crashsdk.a.a.a("crashsdk", "Crash log directory was placed by a file!", null);
         if (var1.delete()) {
            var1.mkdirs();
            return true;
         } else {
            return false;
         }
      }
   }

   static File[] f() {
      return e(".stcb");
   }

   static String g() {
      if (v == null) {
         v = d("bati");
      }

      return v;
   }

   static String h() {
      if (w == null) {
         w = d("hdr");
      }

      return w;
   }

   static String i() {
      if (q == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.g.U());
         var0.append("up");
         q = var0.toString();
      }

      return q;
   }

   public static String j() {
      if (r == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.g.U());
         var0.append("authu");
         r = var0.toString();
      }

      return r;
   }

   public static String k() {
      if (s == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.g.U());
         var0.append("statu");
         s = var0.toString();
      }

      return s;
   }

   static String l() {
      if (t == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.g.U());
         var0.append("poli");
         t = var0.toString();
      }

      return t;
   }

   static String m() {
      if (u == null) {
         StringBuilder var0 = new StringBuilder();
         var0.append(com.uc.crashsdk.g.U());
         var0.append("ver");
         u = var0.toString();
      }

      return u;
   }

   public static String n() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.U());
      var0.append("bvu");
      return var0.toString();
   }

   static String o() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.U());
      var0.append("fds");
      return var0.toString();
   }

   static String p() {
      return com.uc.crashsdk.a.g.a(new File(Q()), 8, false);
   }

   static boolean q() {
      return y;
   }

   static boolean r() {
      if (!J) {
         if (d) {
            boolean var0;
            if (JNIBridge.cmd(15) == 1L) {
               var0 = true;
            } else {
               var0 = false;
            }

            K = var0;
         } else {
            K = new File(S()).exists();
         }

         J = true;
      }

      return K;
   }

   static boolean s() {
      T();
      return A;
   }

   static boolean t() {
      T();
      return B;
   }

   static boolean u() {
      return x;
   }

   public static void v() {
      f(com.uc.crashsdk.g.U());
      y = true;
      A = false;
      B = false;
      C = false;
      D = false;
      E = false;
      F = false;
      File[] var6 = new File(com.uc.crashsdk.g.U()).listFiles();
      if (var6 != null) {
         for (File var5 : var6) {
            String var7 = var5.getName();
            int var0 = 0;

            while (true) {
               if (var0 >= 7) {
                  var8 = false;
                  break;
               }

               if (var7.endsWith(new String[]{".st", ".wa", ".callback", ".ctn", ".ctj", ".cta", ".signal"}[var0])) {
                  var8 = true;
                  break;
               }

               var0++;
            }

            boolean var3 = var8;
            if (!var8) {
               int var2 = 0;

               while (true) {
                  var3 = var8;
                  if (var2 >= 4) {
                     break;
                  }

                  if (var7.equals(new String[]{"up", "authu", "statu", "poli"}[var2])) {
                     var3 = true;
                     break;
                  }

                  var2++;
               }
            }

            if (var3) {
               StringBuilder var9 = new StringBuilder("delete file: ");
               var9.append(var5.getPath());
               com.uc.crashsdk.a.a.a("crashsdk", var9.toString());
               com.uc.crashsdk.a.g.a(var5);
            }
         }
      }

      Z();
   }

   public static void w() {
      if (!x) {
         x = true;
         if (!L()) {
            if (!com.uc.crashsdk.e.u()) {
               f(com.uc.crashsdk.g.U());
               Y();
               Z();
            }
         }
      }
   }

   static boolean x() {
      return f(com.uc.crashsdk.g.U());
   }

   static boolean y() {
      return f(com.uc.crashsdk.g.V());
   }

   static boolean z() {
      return X || !ad();
   }
}

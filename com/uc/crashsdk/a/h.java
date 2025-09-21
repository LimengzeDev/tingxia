package com.uc.crashsdk.a;

import android.os.Build;
import android.os.Process;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.SparseArray;
import com.uc.crashsdk.JNIBridge;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

public class h {
   static final boolean a = true;
   private static final Object b = new Object();
   private static final Map<String, String> c = new HashMap<>();
   private static int d = 0;
   private static final Map<String, h.a> e = new HashMap<>();
   private static final Object f = new Object();
   private static final Object g = new Object();
   private static final SparseArray<String> h = new SparseArray();
   private static boolean i = false;
   private static boolean j = false;
   private static final Object k = new Object();
   private static String l = null;

   private static StringBuilder a(Iterable<h.a> var0, boolean var1, boolean var2) {
      StringBuilder var4 = new StringBuilder();
      Iterator var6 = var0.iterator();
      boolean var3 = true;

      while (var6.hasNext()) {
         h.a var5 = (h.a)var6.next();
         if (var3) {
            var4.append(var5.a(var1, var1, var2));
            var3 = false;
         } else {
            var4.append(var5.a(false, var1, var2));
         }
      }

      return var4;
   }

   private static ArrayList<h.a> a(File var0, String var1, int var2) {
      ArrayList var3 = com.uc.crashsdk.a.g.a(var0, var2);
      ArrayList var6 = new ArrayList();

      for (String var4 : var3) {
         h.a var7 = new h.a(var1, false, false);
         if (var7.c(var4)) {
            var6.add(var7);
         }
      }

      return var6;
   }

   public static void a() {
      long var0;
      if (com.uc.crashsdk.b.H()) {
         var0 = 700000L;
      } else {
         var0 = 70000L;
      }

      a(0, var0);
   }

   private static void a(int var0, long var1) {
      if (com.uc.crashsdk.b.F()) {
         com.uc.crashsdk.a.f.a(0, new e(302, new Object[]{var0}), var1);
      }
   }

   private static void a(int var0, String var1) {
      h.put(var0, var1);
   }

   private static void a(int var0, boolean var1) {
      if (!a(var1, "crash rate")) {
         StringBuilder var2 = new StringBuilder();
         var2.append(com.uc.crashsdk.g.U());
         var2.append("cr.wa");
         String var3 = var2.toString();
         com.uc.crashsdk.b.a(b, var3, new e(351, new Object[]{var3, var0}));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(int var0, Object[] var1) {
      switch (var0) {
         case 301:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            a((Integer)((Object[])var1)[0], false);
            return;
         case 302:
            if (!a && var1 == null) {
               throw new AssertionError();
            } else {
               Object var8 = b;
               synchronized (var8){} // $VF: monitorenter 

               Throwable var10000;
               label1699: {
                  int var2;
                  try {
                     var2 = (Integer)((Object[])var1)[0];
                  } catch (Throwable var283) {
                     var10000 = var283;
                     boolean var10001 = false;
                     break label1699;
                  }

                  label1705: {
                     if (var2 == 0) {
                        try {
                           if (i) {
                              break label1705;
                           }

                           i = true;
                        } catch (Throwable var282) {
                           var10000 = var282;
                           boolean var294 = false;
                           break label1699;
                        }
                     }

                     try {
                        if (com.uc.crashsdk.a.b.equals("2.0") && com.uc.crashsdk.b.c(268435456)) {
                           com.uc.crashsdk.a.a.a("wa", "pv stat is disabled");
                           break label1705;
                        }
                     } catch (Throwable var281) {
                        var10000 = var281;
                        boolean var295 = false;
                        break label1699;
                     }

                     File var9;
                     h.a var10;
                     try {
                        var9 = new File(m());
                        String var11 = com.uc.crashsdk.a.g.c(var9);
                        var10 = new h.a("pv", true, true);
                        StringBuilder var285 = new StringBuilder("addPvStatImpl, read data: ");
                        var285.append(var11);
                        com.uc.crashsdk.a.a.a("wa", var285.toString());
                        if (!com.uc.crashsdk.a.g.a(var11)) {
                           var10.c(var11);
                        }
                     } catch (Throwable var279) {
                        var10000 = var279;
                        boolean var296 = false;
                        break label1699;
                     }

                     if (var2 == 0) {
                        label1669: {
                           label1668: {
                              try {
                                 com.uc.crashsdk.a.a.a("wa", String.format(Locale.US, "Last upload pid is %d", var10.b));
                                 if (var10.b == Process.myPid()) {
                                    break label1668;
                                 }
                              } catch (Throwable var280) {
                                 var10000 = var280;
                                 boolean var297 = false;
                                 break label1699;
                              }

                              var284 = false;
                              break label1669;
                           }

                           var284 = true;
                        }

                        if (var284) {
                           break label1705;
                        }
                     }

                     label1702: {
                        String var286;
                        if (var2 == 0) {
                           try {
                              var10.a("pv", 1L);
                           } catch (Throwable var278) {
                              var10000 = var278;
                              boolean var298 = false;
                              break label1699;
                           }

                           var286 = "fjv";
                        } else if (var2 == 1) {
                           var286 = "hpv";
                        } else {
                           if (var2 != 2) {
                              break label1702;
                           }

                           try {
                              var10.a("pv", 1L);
                           } catch (Throwable var277) {
                              var10000 = var277;
                              boolean var299 = false;
                              break label1699;
                           }

                           var286 = "npv";
                        }

                        try {
                           var10.a(var286, 1L);
                        } catch (Throwable var276) {
                           var10000 = var276;
                           boolean var300 = false;
                           break label1699;
                        }
                     }

                     long var4;
                     String var293;
                     try {
                        var293 = com.uc.crashsdk.e.q();
                        var4 = var10.a;
                     } catch (Throwable var275) {
                        var10000 = var275;
                        boolean var301 = false;
                        break label1699;
                     }

                     boolean var3;
                     label1652: {
                        if (var4 != 0L) {
                           long var6;
                           try {
                              var6 = System.currentTimeMillis();
                              var1 = Locale.US;
                           } catch (Throwable var274) {
                              var10000 = var274;
                              boolean var302 = false;
                              break label1699;
                           }

                           var4 = var6 - var4;

                           try {
                              com.uc.crashsdk.a.a.a("wa", String.format(var1, "Upload delta %d s, min interval: %d s", var4 / 1000L, 28800L));
                           } catch (Throwable var273) {
                              var10000 = var273;
                              boolean var303 = false;
                              break label1699;
                           }

                           if (var4 < 28800000L) {
                              var3 = false;
                              break label1652;
                           }
                        }

                        try {
                           var3 = c(var293, var10.a(true, true, false));
                        } catch (Throwable var272) {
                           var10000 = var272;
                           boolean var304 = false;
                           break label1699;
                        }
                     }

                     if (var3) {
                        try {
                           HashMap var288 = new HashMap();
                           var10.c = var288;
                           var10.a = System.currentTimeMillis();
                           var10.b = Process.myPid();
                        } catch (Throwable var271) {
                           var10000 = var271;
                           boolean var305 = false;
                           break label1699;
                        }
                     }

                     try {
                        String var289 = var10.a(false, false, true);
                        StringBuilder var292 = new StringBuilder("addPvStatImpl, save data: ");
                        var292.append(var289);
                        com.uc.crashsdk.a.a.a("wa", var292.toString());
                        com.uc.crashsdk.a.g.a(var9, var289);
                     } catch (Throwable var270) {
                        var10000 = var270;
                        boolean var306 = false;
                        break label1699;
                     }
                  }

                  label1629:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var269) {
                     var10000 = var269;
                     boolean var307 = false;
                     break label1629;
                  }
               }

               while (true) {
                  Throwable var290 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var290;
                  } catch (Throwable var268) {
                     var10000 = var268;
                     boolean var308 = false;
                     continue;
                  }
               }
            }
         case 303:
            b(false);
            return;
         default:
            if (!a) {
               throw new AssertionError();
            }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void a(h.a var0) {
      Map var1 = c;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var3;
         try {
            var3 = var1.keySet().iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var3.hasNext()) {
                  String var2 = (String)var3.next();
                  var0.a(var2, c.get(var2));
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(String var0) {
      Object var1 = b;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         File var2;
         h.a var5;
         try {
            var2 = new File(m());
            var5 = new h.a("pv", true, true);
            String var3 = com.uc.crashsdk.a.g.c(var2);
            StringBuilder var4 = new StringBuilder("addAuthStat, read data: ");
            var4.append(var3);
            com.uc.crashsdk.a.a.a("wa", var4.toString());
            if (!com.uc.crashsdk.a.g.a(var3)) {
               var5.c(var3);
            }
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            var5.a(var0, 1L);
            var5.a("aujv", 1L);
            var0 = var5.a(false, false, false);
            StringBuilder var20 = new StringBuilder("addAuthStat, save data: ");
            var20.append(var0);
            com.uc.crashsdk.a.a.a("wa", var20.toString());
            com.uc.crashsdk.a.g.a(var2, var0);
            // $VF: monitorexit
            return;
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var21 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var18 = var10000;

         try {
            // $VF: monitorexit
            throw var18;
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var22 = false;
            continue;
         }
      }
   }

   public static void a(String param0, int param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic com/uc/crashsdk/g.O ()Z
      // 003: ifne 007
      // 006: return
      // 007: getstatic com/uc/crashsdk/a/h.f Ljava/lang/Object;
      // 00a: astore 5
      // 00c: aload 5
      // 00e: monitorenter
      // 00f: getstatic com/uc/crashsdk/a/h.e Ljava/util/Map;
      // 012: astore 6
      // 014: aload 6
      // 016: aload 0
      // 017: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 01c: checkcast com/uc/crashsdk/a/h$a
      // 01f: astore 4
      // 021: aload 4
      // 023: astore 3
      // 024: aload 4
      // 026: ifnonnull 044
      // 029: new com/uc/crashsdk/a/h$a
      // 02c: astore 3
      // 02d: aload 3
      // 02e: ldc_w "cst"
      // 031: bipush 0
      // 032: bipush 1
      // 033: invokespecial com/uc/crashsdk/a/h$a.<init> (Ljava/lang/String;ZZ)V
      // 036: aload 6
      // 038: aload 0
      // 039: aload 3
      // 03a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 03f: pop
      // 040: aload 3
      // 041: invokestatic com/uc/crashsdk/a/h.a (Lcom/uc/crashsdk/a/h$a;)V
      // 044: getstatic com/uc/crashsdk/a/h.h Landroid/util/SparseArray;
      // 047: astore 4
      // 049: aload 4
      // 04b: monitorenter
      // 04c: aload 4
      // 04e: invokevirtual android/util/SparseArray.size ()I
      // 051: ifeq 05a
      // 054: aload 4
      // 056: monitorexit
      // 057: goto 192
      // 05a: bipush 100
      // 05c: ldc "pv"
      // 05e: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 061: bipush 102
      // 063: ldc_w "hpv"
      // 066: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 069: bipush 1
      // 06a: ldc_w "all"
      // 06d: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 070: bipush 2
      // 071: ldc_w "afg"
      // 074: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 077: bipush 101
      // 079: ldc_w "abg"
      // 07c: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 07f: bipush 3
      // 080: ldc_w "jfg"
      // 083: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 086: bipush 4
      // 087: ldc_w "jbg"
      // 08a: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 08d: bipush 7
      // 08f: ldc_w "nfg"
      // 092: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 095: bipush 8
      // 097: ldc_w "nbg"
      // 09a: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 09d: bipush 27
      // 09f: ldc_w "nafg"
      // 0a2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0a5: bipush 28
      // 0a7: ldc_w "nabg"
      // 0aa: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0ad: bipush 9
      // 0af: ldc_w "nho"
      // 0b2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0b5: bipush 10
      // 0b7: ldc_w "uar"
      // 0ba: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0bd: bipush 29
      // 0bf: ldc_w "ulm"
      // 0c2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0c5: bipush 30
      // 0c7: ldc_w "ukt"
      // 0ca: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0cd: bipush 31
      // 0cf: ldc_w "uet"
      // 0d2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0d5: bipush 32
      // 0d7: ldc_w "urs"
      // 0da: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0dd: bipush 11
      // 0df: ldc_w "ufg"
      // 0e2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0e5: bipush 12
      // 0e7: ldc_w "ubg"
      // 0ea: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0ed: bipush 40
      // 0ef: ldc_w "anf"
      // 0f2: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0f5: bipush 41
      // 0f7: ldc_w "anb"
      // 0fa: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 0fd: bipush 42
      // 0ff: ldc_w "ancf"
      // 102: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 105: bipush 43
      // 107: ldc_w "ancb"
      // 10a: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 10d: bipush 13
      // 10f: ldc_w "lup"
      // 112: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 115: bipush 14
      // 117: ldc_w "luf"
      // 11a: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 11d: bipush 15
      // 11f: ldc_w "lef"
      // 122: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 125: sipush 200
      // 128: ldc_w "ltf"
      // 12b: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 12e: bipush 16
      // 130: ldc_w "laf"
      // 133: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 136: bipush 22
      // 138: ldc_w "lac"
      // 13b: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 13e: bipush 23
      // 140: ldc_w "lau"
      // 143: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 146: bipush 17
      // 148: ldc_w "llf"
      // 14b: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 14e: bipush 18
      // 150: ldc_w "lul"
      // 153: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 156: bipush 19
      // 158: ldc_w "lub"
      // 15b: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 15e: bipush 20
      // 160: ldc_w "luc"
      // 163: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 166: bipush 21
      // 168: ldc_w "luu"
      // 16b: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 16e: bipush 24
      // 170: ldc_w "lzc"
      // 173: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 176: sipush 201
      // 179: ldc_w "lec"
      // 17c: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 17f: bipush 25
      // 181: ldc_w "lrc"
      // 184: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 187: bipush 26
      // 189: ldc_w "lss"
      // 18c: invokestatic com/uc/crashsdk/a/h.a (ILjava/lang/String;)V
      // 18f: goto 054
      // 192: aload 4
      // 194: iload 1
      // 195: invokevirtual android/util/SparseArray.get (I)Ljava/lang/Object;
      // 198: checkcast java/lang/String
      // 19b: astore 6
      // 19d: aload 6
      // 19f: ifnonnull 1c2
      // 1a2: new java/lang/StringBuilder
      // 1a5: astore 4
      // 1a7: aload 4
      // 1a9: ldc_w "map key is not set with: "
      // 1ac: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 1af: aload 4
      // 1b1: iload 1
      // 1b2: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 1b5: pop
      // 1b6: ldc_w "crashsdk"
      // 1b9: aload 4
      // 1bb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1be: aconst_null
      // 1bf: invokestatic com/uc/crashsdk/a/a.a (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1c2: aload 3
      // 1c3: ldc_w "prc"
      // 1c6: aload 0
      // 1c7: invokevirtual com/uc/crashsdk/a/h$a.a (Ljava/lang/String;Ljava/lang/String;)V
      // 1ca: aload 6
      // 1cc: ifnull 1d9
      // 1cf: aload 3
      // 1d0: aload 6
      // 1d2: iload 2
      // 1d3: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 1d6: invokevirtual com/uc/crashsdk/a/h$a.a (Ljava/lang/String;Ljava/lang/String;)V
      // 1d9: aload 5
      // 1db: monitorexit
      // 1dc: return
      // 1dd: astore 0
      // 1de: aload 4
      // 1e0: monitorexit
      // 1e1: aload 0
      // 1e2: athrow
      // 1e3: astore 0
      // 1e4: aload 5
      // 1e6: monitorexit
      // 1e7: aload 0
      // 1e8: athrow
   }

   public static void a(boolean var0) {
      a(1, var0);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(String var0, String var1) {
      String var80;
      label406: {
         label405: {
            Throwable var10000;
            label404: {
               try {
                  StringBuilder var3 = new StringBuilder("c_");
                  var3.append(var0.replaceAll("[^0-9a-zA-Z-_]", "-"));
                  var80 = var3.toString();
                  if (com.uc.crashsdk.a.g.a(var1)) {
                     break label405;
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var10001 = false;
                  break label404;
               }

               label399:
               try {
                  var0 = var1.replaceAll("[`=]", "-");
                  break label406;
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var82 = false;
                  break label399;
               }
            }

            Throwable var76 = var10000;
            com.uc.crashsdk.a.g.a(var76);
            return false;
         }

         var0 = "";
      }

      Map var79 = c;
      synchronized (var79){} // $VF: monitorenter 

      Throwable var81;
      label409: {
         label410: {
            int var2;
            try {
               if (var79.get(var80) != null) {
                  break label410;
               }

               var2 = d;
            } catch (Throwable var73) {
               var81 = var73;
               boolean var83 = false;
               break label409;
            }

            if (var2 >= 20) {
               try {
                  // $VF: monitorexit
                  return false;
               } catch (Throwable var69) {
                  var81 = var69;
                  boolean var85 = false;
                  break label409;
               }
            }

            try {
               d = var2 + 1;
            } catch (Throwable var72) {
               var81 = var72;
               boolean var84 = false;
               break label409;
            }
         }

         try {
            var79.put(var80, var0);
            // $VF: monitorexit
         } catch (Throwable var71) {
            var81 = var71;
            boolean var86 = false;
            break label409;
         }

         label381:
         try {
            return true;
         } catch (Throwable var70) {
            var81 = var70;
            boolean var87 = false;
            break label381;
         }
      }

      while (true) {
         Throwable var78 = var81;

         try {
            // $VF: monitorexit
            throw var78;
         } catch (Throwable var68) {
            var81 = var68;
            boolean var88 = false;
            continue;
         }
      }
   }

   public static boolean a(String var0, String var1, boolean var2, boolean var3) {
      if (!com.uc.crashsdk.g.O()) {
         return false;
      } else {
         String var4 = n();
         return com.uc.crashsdk.b.a(g, var4, new e(353, new Object[]{var0, var1, var2, var3}));
      }
   }

   public static boolean a(boolean var0, String var1) {
      if (com.uc.crashsdk.b.d && !var0 && JNIBridge.nativeIsCrashing()) {
         StringBuilder var2 = new StringBuilder("Native is crashing, skip stat for ");
         var2.append(var1);
         com.uc.crashsdk.a.a.b("crashsdk", var2.toString());
         return true;
      } else {
         return false;
      }
   }

   public static void b() {
      a(2, 0L);
   }

   private static void b(int var0, long var1) {
      if (com.uc.crashsdk.g.O()) {
         com.uc.crashsdk.a.f.a(1, new e(301, new Object[]{var0}), var1);
      }
   }

   static void b(String param0) {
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
      // 00: getstatic com/uc/crashsdk/a/h.k Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aload 0
      // 07: putstatic com/uc/crashsdk/a/h.l Ljava/lang/String;
      // 0a: invokestatic com/uc/crashsdk/b.k ()Ljava/lang/String;
      // 0d: astore 2
      // 0e: new java/lang/StringBuilder
      // 11: astore 3
      // 12: aload 3
      // 13: invokespecial java/lang/StringBuilder.<init> ()V
      // 16: aload 3
      // 17: aload 0
      // 18: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b: pop
      // 1c: aload 3
      // 1d: ldc_w "\n"
      // 20: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 23: pop
      // 24: aload 2
      // 25: aload 3
      // 26: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 29: invokestatic com/uc/crashsdk/a/b.a (Ljava/lang/String;Ljava/lang/String;)Z
      // 2c: pop
      // 2d: aload 1
      // 2e: monitorexit
      // 2f: return
      // 30: astore 0
      // 31: aload 1
      // 32: monitorexit
      // 33: aload 0
      // 34: athrow
   }

   private static void b(StringBuilder var0, String var1, String var2) {
      var0.append(var1);
      var0.append("=");
      var0.append(var2);
      var0.append("`");
   }

   public static void b(boolean var0) {
      if (!a(var0, "crash detail upload")) {
         StringBuilder var1 = new StringBuilder();
         var1.append(com.uc.crashsdk.g.U());
         var1.append("dt.wa");
         String var2 = var1.toString();
         com.uc.crashsdk.b.a(f, var2, new e(352, new Object[]{var2}));
         String var3 = n();
         com.uc.crashsdk.b.a(g, var3, new e(354, new Object[]{var3}));
      }
   }

   static boolean b(int var0, Object[] var1) {
      switch (var0) {
         case 351:
            if (!a && var1 == null) {
               throw new AssertionError();
            } else {
               String var11 = (String)var1[0];
               var0 = (Integer)var1[1];
               if (var0 == 1) {
                  if (j) {
                     return false;
                  }

                  j = true;
               }

               if (!com.uc.crashsdk.g.X()) {
                  com.uc.crashsdk.a.a.a("wa", "disable crp stat log");
                  return false;
               }

               File var12 = new File(var11);
               ArrayList var4 = a(var12, "crp", 100);
               if (var0 != 4) {
                  h.a var5 = new h.a("crp", false, false);
                  String var8 = "1";
                  if (var0 == 1) {
                     var5.a("et", String.valueOf(com.uc.crashsdk.b.I()));
                     var5.a("ete", String.valueOf(com.uc.crashsdk.b.J()));
                  } else if (var0 == 3) {
                     var5.a("et", "1");
                     var5.a("ete", "1");
                  } else if (var0 == 2) {
                     var5.a("hpv", "1");
                  }

                  var5.a("prc", com.uc.crashsdk.e.h());
                  if (!com.uc.crashsdk.b.F()) {
                     var8 = "0";
                  }

                  var5.a("imp", var8);
                  a(var5);
                  var4.add(0, var5);
               }

               if (!var4.isEmpty()) {
                  StringBuilder var9 = a(var4, true, false);
                  boolean var10 = c(com.uc.crashsdk.e.q(), var9.toString());
                  com.uc.crashsdk.a.g.b(var12);
                  if (!var10) {
                     com.uc.crashsdk.a.g.a(var12, a(var4, false, true).toString());
                  }
               }

               return true;
            }
         case 352:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            return d((String)var1[0]);
         case 353:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            return b((String)var1[0], (String)var1[1], (Boolean)var1[2], (Boolean)var1[3]);
         case 354:
            if (!a && var1 == null) {
               throw new AssertionError();
            }

            File var7 = new File((String)var1[0]);
            StringBuilder var3 = a(a(var7, "cst", 30), true, false);
            boolean var2 = c(com.uc.crashsdk.e.q(), var3.toString());
            if (var2) {
               com.uc.crashsdk.a.g.b(var7);
            }

            return var2;
         default:
            return false;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean b(String var0, String var1) {
      if (com.uc.crashsdk.a.g.a(var1)) {
         return true;
      } else {
         StringBuilder var5 = new StringBuilder("Reporting datas: ");
         var5.append(var1);
         com.uc.crashsdk.a.a.a("wa", var5.toString());
         byte[] var13 = var1.getBytes();
         long var3 = System.currentTimeMillis();
         var5 = new StringBuilder();
         var5.append(com.uc.crashsdk.g.e());
         var5.append(var0);
         var5.append(var3);
         var5.append("AppChk#2014");
         String var6 = com.uc.crashsdk.a.g.c(var5.toString());

         boolean var2;
         label65: {
            label64: {
               try {
                  var16 = com.uc.crashsdk.a.c.a(var13, var6.substring(var6.length() - 16, var6.length()).getBytes());
               } catch (Throwable var9) {
                  com.uc.crashsdk.a.g.a(var9);
                  break label64;
               }

               if (var16 != null) {
                  var13 = var16;
                  var2 = true;
                  break label65;
               }
            }

            var2 = false;
         }

         String var7 = var6.substring(var6.length() - 8, var6.length());
         StringBuilder var19 = new StringBuilder();
         String var17;
         if (com.uc.crashsdk.g.P()) {
            var17 = "https://px-intl.ucweb.com";
         } else {
            var17 = "https://px.ucweb.com";
         }

         var19.append(var17);
         var19.append("/api/v1/crashtrack/upload?chk=");
         var19.append(var7);
         var19.append("&vno=");
         var19.append(var3);
         var19.append("&uuid=");
         var19.append(var0);
         var19.append("&app=");
         var19.append(com.uc.crashsdk.g.e());
         if (var2) {
            var19.append("&enc=aes");
         }

         var0 = var19.toString();
         var5 = new StringBuilder("url: ");
         var5.append(var0);
         com.uc.crashsdk.a.a.a("wa", var5.toString());
         if (var0 == null) {
            return false;
         } else {
            byte[] var11 = com.uc.crashsdk.a.c.a(var0, var13, true);
            if (var11 == null) {
               com.uc.crashsdk.a.a.a("wa", "px response is empty!");
               return false;
            } else {
               var0 = new String(var11);
               StringBuilder var14 = new StringBuilder("px response: ");
               var14.append(var0);
               com.uc.crashsdk.a.a.a("wa", var14.toString());
               return var0.contains("retcode=0");
            }
         }
      }
   }

   private static boolean b(String var0, String var1, boolean var2, boolean var3) {
      File var6 = new File(n());
      ArrayList var7 = a(var6, "cst", 30);
      StringBuilder var4 = new StringBuilder();
      var4.append(var0);
      var4.append(var1);
      String var11 = var4.toString();
      Iterator var9 = var7.iterator();

      StringBuilder var10;
      do {
         if (!var9.hasNext()) {
            var12 = null;
            break;
         }

         var12 = (h.a)var9.next();
         String var8 = var12.b("prc");
         String var5 = var12.b("typ");
         var10 = new StringBuilder();
         var10.append(var8);
         var10.append(var5);
      } while (!var11.equals(var10.toString()));

      h.a var13 = var12;
      if (var12 == null) {
         var13 = new h.a("cst", false, true);
         var13.a("prc", var0);
         var13.a("typ", var1);
         a(var13);
         var7.add(var13);
      }

      var13.a("cnt", 1L);
      if (var2) {
         var13.a("lim", 1L);
      }

      if (var3) {
         var13.a("syu", 1L);
      }

      return com.uc.crashsdk.a.g.a(var6, a(var7, false, false).toString());
   }

   public static void c() {
      a(3, 0L);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean c(String var0, String var1) {
      if (com.uc.crashsdk.a.g.a(var1)) {
         return true;
      } else {
         StringBuilder var3 = new StringBuilder("Reporting datas: ");
         var3.append(var1);
         com.uc.crashsdk.a.a.a("wa", var3.toString());
         byte[] var13 = var1.getBytes();

         boolean var2;
         label78: {
            label77: {
               try {
                  byte[] var15 = new byte[16];
                  com.uc.crashsdk.a.c.a(var15, 0, com.uc.crashsdk.a.c.a());
                  com.uc.crashsdk.a.c.a(var15, 4, j());
                  com.uc.crashsdk.a.c.a(var15, 8, com.uc.crashsdk.a.f());
                  com.uc.crashsdk.a.c.a(var15, 12, com.uc.crashsdk.a.d.d());
                  var16 = com.uc.crashsdk.a.c.a(var13, var15);
               } catch (Throwable var8) {
                  com.uc.crashsdk.a.g.a(var8);
                  break label77;
               }

               if (var16 != null) {
                  var13 = var16;
                  var2 = true;
                  break label78;
               }
            }

            var2 = false;
         }

         String var17 = var0;
         if (var0 == null) {
            var17 = "unknown";
         }

         if (com.uc.crashsdk.g.P()) {
            var0 = "4ea4e41a3993";
         } else {
            var0 = "28ef1713347d";
         }

         String var4 = String.valueOf(System.currentTimeMillis());
         StringBuilder var5 = new StringBuilder();
         var5.append(var0);
         var5.append(var17);
         var5.append(var4);
         var5.append("AppChk#2014");
         String var19 = com.uc.crashsdk.a.g.c(var5.toString());
         if (var19 == null) {
            var0 = null;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append(p());
            var6.append("?chk=");
            var6.append(var19.substring(var19.length() - 8, var19.length()));
            var6.append("&vno=");
            var6.append(var4);
            var6.append("&uuid=");
            var6.append(var17);
            var6.append("&app=");
            var6.append(var0);
            if (var2) {
               var6.append("&enc=aes");
            }

            var0 = var6.toString();
         }

         var3 = new StringBuilder("url: ");
         var3.append(var0);
         com.uc.crashsdk.a.a.a("wa", var3.toString());
         if (var0 == null) {
            return false;
         } else {
            byte[] var11 = com.uc.crashsdk.a.c.a(var0, var13, true);
            if (var11 == null) {
               return false;
            } else {
               var1 = new String(var11);
               StringBuilder var12 = new StringBuilder("wa response: ");
               var12.append(var1);
               com.uc.crashsdk.a.a.a("wa", var12.toString());
               return var1.contains("retcode=0");
            }
         }
      }
   }

   public static void d() {
      b(2, 2000L);
      a(1, 70000L);
   }

   private static boolean d(String var0) {
      File var7 = new File(var0);

      for (h.a var6 : a(var7, "cst", 30)) {
         String var5 = var6.a("prc");
         if (!com.uc.crashsdk.a.g.a(var5)) {
            Map var3 = e;
            h.a var4 = (h.a)var3.get(var5);
            if (var4 != null) {
               var4.a(var6);
            } else {
               var3.put(var5, var6);
            }
         }
      }

      Map var9 = e;
      StringBuilder var8 = a(var9.values(), true, false);
      boolean var1;
      if (com.uc.crashsdk.g.Y()) {
         var1 = b(com.uc.crashsdk.e.q(), var8.toString());
      } else {
         var1 = c(com.uc.crashsdk.e.q(), var8.toString());
      }

      com.uc.crashsdk.a.g.b(var7);
      if (var1 || com.uc.crashsdk.a.g.a(var7, a(var9.values(), false, true).toString())) {
         var9.clear();
      }

      return true;
   }

   public static boolean e() {
      return j;
   }

   public static void f() {
      b(1, 2000L);
   }

   public static void g() {
      b(3, 0L);
   }

   public static void h() {
      b(4, 0L);
   }

   public static void i() {
      if (com.uc.crashsdk.g.O()) {
         com.uc.crashsdk.a.f.a(1, new e(303));
      }
   }

   static byte[] j() {
      return new byte[]{127, 100, 110, 31};
   }

   public static void k() {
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
      // 00: getstatic com/uc/crashsdk/a/h.k Ljava/lang/Object;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/uc/crashsdk/a/h.l Ljava/lang/String;
      // 0a: aload 0
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 1
      // 0e: aload 0
      // 0f: monitorexit
      // 10: aload 1
      // 11: athrow
   }

   private static String m() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.U());
      var0.append("pv.wa");
      return var0.toString();
   }

   private static String n() {
      StringBuilder var0 = new StringBuilder();
      var0.append(com.uc.crashsdk.g.U());
      var0.append("cdt.wa");
      return var0.toString();
   }

   private static long o() {
      Iterator var2 = com.uc.crashsdk.a.g.a(new File("/proc/meminfo"), 2).iterator();

      long var0;
      while (true) {
         if (var2.hasNext()) {
            String var3 = (String)var2.next();
            if (!var3.contains("MemTotal:")) {
               continue;
            }

            try {
               var0 = Long.parseLong(var3.replaceAll("\\D+", ""));
               break;
            } catch (NumberFormatException var4) {
               com.uc.crashsdk.a.g.a(var4);
            }
         }

         var0 = 0L;
         break;
      }

      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String p() {
      String var1 = l;
      if (com.uc.crashsdk.a.g.a(var1)) {
         Object var16 = k;
         synchronized (var16){} // $VF: monitorenter 
         String var14 = "https://errlog.umeng.com/api/crashsdk/logcollect";

         Throwable var10000;
         label109: {
            label108: {
               try {
                  if (!com.uc.crashsdk.g.P()) {
                     break label108;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label109;
               }

               var14 = "https://errlogos.umeng.com/api/crashsdk/logcollect";
            }

            label103:
            try {
               var14 = com.uc.crashsdk.a.g.a(com.uc.crashsdk.b.k(), var14, true);
               l = var14;
               // $VF: monitorexit
               return var14;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label103;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var18 = false;
               continue;
            }
         }
      } else {
         return var1;
      }
   }

   private static final class a {
      long a = 0L;
      int b = 0;
      Map<String, String> c;
      private String d;
      private boolean e = false;
      private boolean f = false;

      a(String var1, boolean var2, boolean var3) {
         this.c = new HashMap<>();
         this.d = var1;
         this.e = var2;
         this.f = var3;
      }

      private long d(String var1) {
         return com.uc.crashsdk.a.g.a(this.a(var1), true);
      }

      final String a(String var1) {
         return this.c.get(var1);
      }

      final String a(boolean var1, boolean var2, boolean var3) {
         if (this.d == null) {
            return null;
         } else {
            StringBuilder var8 = new StringBuilder();
            if (var1) {
               com.uc.crashsdk.a.h.b(var8, "lt", "uc");
               com.uc.crashsdk.a.h.b(var8, "pre", com.uc.crashsdk.g.e());
               com.uc.crashsdk.a.h.b(var8, "pkg", com.uc.crashsdk.a.a);
               com.uc.crashsdk.a.h.b(var8, "rom", VERSION.RELEASE);
               com.uc.crashsdk.a.h.b(var8, "brd", Build.BRAND);
               com.uc.crashsdk.a.h.b(var8, "model", Build.MODEL);
               com.uc.crashsdk.a.h.a(var8, "sdk", (long)VERSION.SDK_INT);
               com.uc.crashsdk.a.h.b(var8, "cpu", com.uc.crashsdk.e.e());
               com.uc.crashsdk.a.h.b(var8, "hdw", com.uc.crashsdk.e.f());
               long var4 = com.uc.crashsdk.a.h.o();
               com.uc.crashsdk.a.h.a(var8, "ram", var4);
               com.uc.crashsdk.a.h.b(var8, "aram", com.uc.crashsdk.a.h.a(var4));
               com.uc.crashsdk.a.h.b(var8, "cver", "3.3.1.1");
               com.uc.crashsdk.a.h.b(var8, "cseq", "210916105822");
               com.uc.crashsdk.a.h.b(var8, "ctag", "release");
               com.uc.crashsdk.a.h.b(var8, "aver", com.uc.crashsdk.a.a());
               com.uc.crashsdk.a.h.b(var8, "ver", com.uc.crashsdk.g.R());
               com.uc.crashsdk.a.h.b(var8, "sver", com.uc.crashsdk.g.S());
               com.uc.crashsdk.a.h.b(var8, "seq", com.uc.crashsdk.g.T());
               String var6;
               if (com.uc.crashsdk.b.A()) {
                  var6 = "fg";
               } else {
                  var6 = "bg";
               }

               com.uc.crashsdk.a.h.b(var8, "grd", var6);
               com.uc.crashsdk.a.h.b(var8, "os", "android");
               com.uc.crashsdk.a.h.b(var8, "dn", com.uc.crashsdk.e.q());
               String var7 = com.uc.crashsdk.g.Z();
               var6 = var7;
               if (TextUtils.isEmpty(var7)) {
                  var6 = com.uc.crashsdk.e.q();
               }

               com.uc.crashsdk.a.h.b(var8, "k_uid", var6);
               var6 = com.uc.crashsdk.g.aa();
               if (!TextUtils.isEmpty(var6)) {
                  com.uc.crashsdk.a.h.b(var8, "k_channel", var6);
               }

               var8.append("\n");
            }

            com.uc.crashsdk.a.h.b(var8, "lt", this.d);
            com.uc.crashsdk.a.h.a(var8, this.c);
            if (this.e && !var2) {
               long var9 = this.a;
               if (var9 != 0L) {
                  com.uc.crashsdk.a.h.b(var8, "up", String.valueOf(var9));
               }

               if (var3) {
                  com.uc.crashsdk.a.h.b(var8, "pid", String.format(Locale.US, "%d", Process.myPid()));
               } else if (this.b != 0) {
                  com.uc.crashsdk.a.h.b(var8, "pid", String.format(Locale.US, "%d", this.b));
               }
            }

            var8.append("\n");
            return var8.toString();
         }
      }

      final void a(String var1, long var2) {
         long var4 = this.d(var1) + var2;
         if (var4 <= 100L) {
            if (var4 < 0L) {
               var2 = 0L;
            } else {
               var2 = var4;
            }
         }

         this.a(var1, String.valueOf(var2));
      }

      final void a(String var1, String var2) {
         this.c.put(var1, var2);
      }

      final boolean a(h.a var1) {
         if (!this.f) {
            com.uc.crashsdk.a.a.a("crashsdk", String.format(Locale.US, "WaItem '%s' is not mergable!", this.d), null);
            return false;
         } else {
            for (String var5 : var1.c.keySet()) {
               if (var5.startsWith("c_")) {
                  this.a(var5, var1.a(var5));
               } else {
                  long var2 = var1.d(var5);
                  if (var2 != 0L) {
                     if (var2 < 100L) {
                        this.a(var5, var2);
                     }
                  } else {
                     this.a(var5, var1.a(var5));
                  }
               }
            }

            return true;
         }
      }

      final String b(String var1) {
         String var2 = this.a(var1);
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         return var1;
      }

      final boolean c(String var1) {
         if (com.uc.crashsdk.a.g.a(var1)) {
            return false;
         } else {
            Object var5 = null;
            long var3 = 0L;
            HashMap var6 = new HashMap();
            Map var7 = com.uc.crashsdk.a.h.c(var1);
            Iterator var8 = var7.keySet().iterator();
            int var2 = 0;
            var1 = (String)var5;

            while (var8.hasNext()) {
               String var9 = (String)var8.next();
               var5 = (String)var7.get(var9);
               if (var9.equals("lt")) {
                  var1 = (String)var5;
               } else if (this.e && var9.equals("up")) {
                  var3 = com.uc.crashsdk.a.g.a((String)var5, true);
               } else if (this.e && var9.equals("pid")) {
                  var2 = (int)com.uc.crashsdk.a.g.a((String)var5, true);
               } else {
                  var6.put(var9, var5);
               }
            }

            var5 = this.d;
            if (var5 != null && !var5.equals(var1)) {
               return false;
            } else {
               this.a = var3;
               this.b = var2;
               this.d = var1;
               this.c = var6;
               return true;
            }
         }
      }
   }
}

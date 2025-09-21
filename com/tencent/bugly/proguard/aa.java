package com.tencent.bugly.proguard;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Process;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;

public final class aa {
   private static final Map<String, String> W = new HashMap<>();
   private static aa aq = null;
   public long A;
   public long B;
   public long C;
   public boolean D;
   public String E;
   public String F;
   public String G;
   public String H;
   public boolean I;
   public boolean J;
   public HashMap<String, String> K;
   public List<String> L;
   public boolean M;
   public q N;
   public final SharedPreferences O;
   public final SharedPreferences P;
   public boolean Q;
   public boolean R;
   public boolean S;
   public final Object T;
   public final Object U;
   public final Object V;
   private final Context X;
   private String Y;
   private String Z;
   public final long a;
   private String aa;
   private String ab;
   private String ac;
   private String ad;
   private long ae;
   private long af;
   private long ag;
   private String ah;
   private String ai;
   private String aj;
   private Map<String, PlugInBean> ak;
   private String al;
   private Boolean am;
   private String an;
   private Map<String, PlugInBean> ao;
   private Map<String, PlugInBean> ap;
   private final Map<String, String> ar;
   private final Map<String, String> as;
   private final Map<String, String> at;
   private final Object au;
   private final Object av;
   private final Object aw;
   private final Object ax;
   private final List<Integer> ay;
   public final byte b;
   public String c;
   public final String d;
   public String e;
   public boolean f = true;
   public final String g = "com.tencent.bugly";
   public String h = "4.1.9.3";
   public final String i = "";
   @Deprecated
   public final String j = "";
   public final String k;
   public String l = "unknown";
   public long m;
   public boolean n;
   public String o;
   public int p;
   public String q;
   public String r;
   public String s;
   public String t;
   public String u;
   public List<String> v;
   public int w;
   public int x;
   public String y;
   public long z;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private aa(Context var1) {
      this.ab = "unknown";
      this.ac = "";
      this.m = 0L;
      this.ad = null;
      this.ae = -1L;
      this.af = -1L;
      this.ag = -1L;
      this.ah = null;
      this.ai = null;
      this.aj = null;
      this.ak = null;
      this.n = false;
      this.al = null;
      this.o = null;
      this.q = null;
      this.r = null;
      this.s = null;
      this.am = null;
      this.an = null;
      this.t = null;
      this.u = null;
      this.ao = null;
      this.ap = null;
      this.v = null;
      this.w = -1;
      this.x = -1;
      this.ar = new HashMap<>();
      this.as = new HashMap<>();
      this.at = new HashMap<>();
      this.y = "unknown";
      this.z = 0L;
      this.A = 0L;
      this.B = 0L;
      this.C = 0L;
      this.D = false;
      this.E = null;
      this.F = null;
      this.G = null;
      this.H = "";
      this.I = false;
      this.J = false;
      this.K = new HashMap<>();
      this.L = new ArrayList<>();
      this.M = false;
      this.N = null;
      this.Q = true;
      this.R = true;
      this.S = false;
      this.au = new Object();
      this.T = new Object();
      this.av = new Object();
      this.aw = new Object();
      this.U = new Object();
      this.V = new Object();
      this.ax = new Object();
      this.ay = new ArrayList<>();
      this.a = System.currentTimeMillis();
      this.X = com.tencent.bugly.proguard.ap.a(var1);
      this.b = 1;
      PackageInfo var2 = com.tencent.bugly.proguard.z.b(var1);
      if (var2 != null) {
         label1212:
         try {
            String var3 = var2.versionName;
            this.o = var3;
            this.E = var3;
            this.F = Integer.toString(var2.versionCode);
         } catch (Throwable var243) {
            if (!com.tencent.bugly.proguard.al.a(var243)) {
               var243.printStackTrace();
            }
            break label1212;
         }
      }

      this.c = com.tencent.bugly.proguard.z.a(var1);
      this.d = com.tencent.bugly.proguard.z.a(Process.myPid());
      this.q = com.tencent.bugly.proguard.z.c(var1);
      StringBuilder var244 = new StringBuilder("Android ");
      var244.append(com.tencent.bugly.proguard.ab.b());
      var244.append(",level ");
      var244.append(com.tencent.bugly.proguard.ab.c());
      this.k = var244.toString();
      Map var245 = com.tencent.bugly.proguard.z.d(var1);
      label1206:
      if (var245 != null) {
         Throwable var10000;
         label1216: {
            String var248;
            try {
               this.v = com.tencent.bugly.proguard.z.a(var245);
               var248 = (String)var245.get("BUGLY_APPID");
            } catch (Throwable var242) {
               var10000 = var242;
               boolean var10001 = false;
               break label1216;
            }

            if (var248 != null) {
               try {
                  this.r = var248;
                  this.b("APP_ID", var248);
               } catch (Throwable var241) {
                  var10000 = var241;
                  boolean var254 = false;
                  break label1216;
               }
            }

            try {
               var248 = (String)var245.get("BUGLY_APP_VERSION");
            } catch (Throwable var240) {
               var10000 = var240;
               boolean var255 = false;
               break label1216;
            }

            if (var248 != null) {
               try {
                  this.o = var248;
               } catch (Throwable var239) {
                  var10000 = var239;
                  boolean var256 = false;
                  break label1216;
               }
            }

            try {
               var248 = (String)var245.get("BUGLY_APP_CHANNEL");
            } catch (Throwable var238) {
               var10000 = var238;
               boolean var257 = false;
               break label1216;
            }

            if (var248 != null) {
               try {
                  this.s = var248;
               } catch (Throwable var237) {
                  var10000 = var237;
                  boolean var258 = false;
                  break label1216;
               }
            }

            try {
               var248 = (String)var245.get("BUGLY_ENABLE_DEBUG");
            } catch (Throwable var236) {
               var10000 = var236;
               boolean var259 = false;
               break label1216;
            }

            if (var248 != null) {
               try {
                  this.D = var248.equalsIgnoreCase("true");
               } catch (Throwable var235) {
                  var10000 = var235;
                  boolean var260 = false;
                  break label1216;
               }
            }

            try {
               var248 = (String)var245.get("com.tencent.rdm.uuid");
            } catch (Throwable var234) {
               var10000 = var234;
               boolean var261 = false;
               break label1216;
            }

            if (var248 != null) {
               try {
                  this.G = var248;
               } catch (Throwable var233) {
                  var10000 = var233;
                  boolean var262 = false;
                  break label1216;
               }
            }

            try {
               var248 = (String)var245.get("BUGLY_APP_BUILD_NO");
               if (!TextUtils.isEmpty(var248)) {
                  this.p = Integer.parseInt(var248);
               }
            } catch (Throwable var232) {
               var10000 = var232;
               boolean var263 = false;
               break label1216;
            }

            try {
               var246 = (String)var245.get("BUGLY_AREA");
            } catch (Throwable var231) {
               var10000 = var231;
               boolean var264 = false;
               break label1216;
            }

            if (var246 == null) {
               break label1206;
            }

            label1162:
            try {
               this.H = var246;
               break label1206;
            } catch (Throwable var230) {
               var10000 = var230;
               boolean var265 = false;
               break label1162;
            }
         }

         Throwable var247 = var10000;
         if (!com.tencent.bugly.proguard.al.a(var247)) {
            var247.printStackTrace();
         }
      }

      label1154:
      try {
         if (!var1.getDatabasePath("bugly_db_").exists()) {
            this.J = true;
            com.tencent.bugly.proguard.al.c("App is first time to be installed on the device.");
         }
      } catch (Throwable var229) {
         if (com.tencent.bugly.proguard.p.c) {
            var229.printStackTrace();
         }
         break label1154;
      }

      this.O = com.tencent.bugly.proguard.ap.a("BUGLY_COMMON_VALUES", var1);
      this.P = com.tencent.bugly.proguard.ap.a("BUGLY_RESERVED_VALUES", var1);
      this.aj = com.tencent.bugly.proguard.ab.a(var1);
      this.E();
      com.tencent.bugly.proguard.al.c("com info create end");
   }

   public static int B() {
      return com.tencent.bugly.proguard.ab.c();
   }

   @Deprecated
   public static boolean C() {
      com.tencent.bugly.proguard.al.a("Detect if the emulator is unavailable");
      return false;
   }

   @Deprecated
   public static boolean D() {
      com.tencent.bugly.proguard.al.a("Detect if the device hook is unavailable");
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void E() {
      Throwable var10000;
      label194: {
         Iterator var1;
         try {
            var1 = this.P.getAll().entrySet().iterator();
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var10001 = false;
            break label194;
         }

         label193:
         while (true) {
            try {
               if (var1.hasNext()) {
                  Entry var35 = (Entry)var1.next();
                  com.tencent.bugly.proguard.al.c("put reserved request data from sp, key:%s value:%s", var35.getKey(), var35.getValue());
                  this.a((String)var35.getKey(), var35.getValue().toString(), false);
                  continue;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var36 = false;
               break;
            }

            try {
               var1 = W.entrySet().iterator();
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               break;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break;
                  }

                  Entry var2 = (Entry)var1.next();
                  com.tencent.bugly.proguard.al.c("put reserved request data from cache, key:%s value:%s", var2.getKey(), var2.getValue());
                  this.a((String)var2.getKey(), (String)var2.getValue(), true);
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var38 = false;
                  break label193;
               }
            }

            try {
               W.clear();
               return;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var39 = false;
               break;
            }
         }
      }

      Throwable var34 = var10000;
      com.tencent.bugly.proguard.al.b(var34);
   }

   private String F() {
      if (TextUtils.isEmpty(this.ad)) {
         this.ad = com.tencent.bugly.proguard.ap.d("androidid", null);
      }

      return this.ad;
   }

   private static String G() {
      String var1 = UUID.randomUUID().toString();
      String var0 = var1;
      if (!com.tencent.bugly.proguard.ap.b(var1)) {
         var0 = var1.replaceAll("-", "");
      }

      return var0;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static aa a(Context var0) {
      Class<aa> var1 = aa.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (aq == null) {
            aa var2 = new aa(var0);
            aq = var2;
         }

         var5 = aq;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(String var1, String var2, boolean var3) {
      if (com.tencent.bugly.proguard.ap.b(var1)) {
         com.tencent.bugly.proguard.al.d("key should not be empty %s", var1);
      } else {
         com.tencent.bugly.proguard.al.c("putExtraRequestData key:%s value:%s save:%s", var1, var2, var3);
         Object var4 = this.ax;
         synchronized (var4){} // $VF: monitorenter 

         Throwable var10000;
         label212: {
            label211: {
               try {
                  if (TextUtils.isEmpty(var2)) {
                     this.as.remove(var1);
                     this.P.edit().remove(var1).apply();
                     break label211;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label212;
               }

               try {
                  this.as.put(var1, var2);
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var36 = false;
                  break label212;
               }

               if (var3) {
                  try {
                     this.P.edit().putString(var1, var2).apply();
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var37 = false;
                     break label212;
                  }
               }
            }

            label191:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var38 = false;
               break label191;
            }
         }

         while (true) {
            Throwable var35 = var10000;

            try {
               // $VF: monitorexit
               throw var35;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var39 = false;
               continue;
            }
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static aa b() {
      Class<aa> var0 = aa.class;
      synchronized (var0){} // $VF: monitorenter 

      aa var1;
      try {
         var1 = aq;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   @Deprecated
   public static String n() {
      return "";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, PlugInBean> A() {
      synchronized (this){} // $VF: monitorenter 

      Map var1;
      label55: {
         Throwable var10000;
         label59: {
            Map var2;
            try {
               var1 = this.ao;
               var2 = this.ap;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label59;
            }

            if (var2 == null) {
               break label55;
            }

            label50:
            try {
               var1.putAll(var2);
               break label55;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10 = false;
               break label50;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
      return var1;
   }

   public final void a(int var1, boolean var2) {
      boolean var3 = false;
      com.tencent.bugly.proguard.al.c("setActivityForeState, hash:%s isFore:%s", var1, var2);
      if (var2) {
         this.ay.add(var1);
      } else {
         this.ay.remove(Integer.valueOf(var1));
         this.ay.remove(Integer.valueOf(0));
      }

      q var4 = this.N;
      if (var4 != null) {
         var2 = var3;
         if (this.ay.size() > 0) {
            var2 = true;
         }

         var4.setNativeIsAppForeground(var2);
      }
   }

   public final void a(String param1) {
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
      // 00: aload 0
      // 01: aload 1
      // 02: putfield com/tencent/bugly/proguard/aa.aa Ljava/lang/String;
      // 05: aload 1
      // 06: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 09: ifne 13
      // 0c: ldc_w "deviceId"
      // 0f: aload 1
      // 10: invokestatic com/tencent/bugly/proguard/ap.c (Ljava/lang/String;Ljava/lang/String;)V
      // 13: aload 0
      // 14: getfield com/tencent/bugly/proguard/aa.ax Ljava/lang/Object;
      // 17: astore 2
      // 18: aload 2
      // 19: monitorenter
      // 1a: aload 0
      // 1b: getfield com/tencent/bugly/proguard/aa.as Ljava/util/Map;
      // 1e: ldc_w "E8"
      // 21: aload 1
      // 22: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 27: pop
      // 28: aload 2
      // 29: monitorexit
      // 2a: return
      // 2b: astore 1
      // 2c: aload 2
      // 2d: monitorexit
      // 2e: aload 1
      // 2f: athrow
   }

   public final void a(String param1, String param2) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 04: ifne 2c
      // 07: aload 2
      // 08: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 0b: ifeq 11
      // 0e: goto 2c
      // 11: aload 0
      // 12: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 15: astore 3
      // 16: aload 3
      // 17: monitorenter
      // 18: aload 0
      // 19: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 1c: aload 1
      // 1d: aload 2
      // 1e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 23: pop
      // 24: aload 3
      // 25: monitorexit
      // 26: return
      // 27: astore 1
      // 28: aload 3
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
      // 2c: ldc_w "key&value should not be empty %s %s"
      // 2f: bipush 2
      // 30: anewarray 4
      // 33: dup
      // 34: bipush 0
      // 35: aload 1
      // 36: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 39: aastore
      // 3a: dup
      // 3b: bipush 1
      // 3c: aload 2
      // 3d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 40: aastore
      // 41: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 44: pop
      // 45: return
   }

   public final boolean a() {
      boolean var1;
      if (this.ay.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      com.tencent.bugly.proguard.al.c("isAppForeground:%s", var1);
      return var1;
   }

   public final void b(String var1) {
      com.tencent.bugly.proguard.al.a("change deviceModel，old:%s new:%s", this.Z, var1);
      this.Z = var1;
      if (!TextUtils.isEmpty(var1)) {
         com.tencent.bugly.proguard.ap.c("deviceModel", var1);
      }
   }

   public final void b(String param1, String param2) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 04: ifne 2c
      // 07: aload 2
      // 08: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 0b: ifeq 11
      // 0e: goto 2c
      // 11: aload 0
      // 12: getfield com/tencent/bugly/proguard/aa.aw Ljava/lang/Object;
      // 15: astore 3
      // 16: aload 3
      // 17: monitorenter
      // 18: aload 0
      // 19: getfield com/tencent/bugly/proguard/aa.at Ljava/util/Map;
      // 1c: aload 1
      // 1d: aload 2
      // 1e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 23: pop
      // 24: aload 3
      // 25: monitorexit
      // 26: return
      // 27: astore 1
      // 28: aload 3
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
      // 2c: ldc_w "server key&value should not be empty %s %s"
      // 2f: bipush 2
      // 30: anewarray 4
      // 33: dup
      // 34: bipush 0
      // 35: aload 1
      // 36: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 39: aastore
      // 3a: dup
      // 3b: bipush 1
      // 3c: aload 2
      // 3d: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 40: aastore
      // 41: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 44: pop
      // 45: return
   }

   public final void c() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.au Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: invokestatic java/util/UUID.randomUUID ()Ljava/util/UUID;
      // 0b: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 0e: putfield com/tencent/bugly/proguard/aa.Y Ljava/lang/String;
      // 11: aload 2
      // 12: monitorexit
      // 13: return
      // 14: astore 1
      // 15: aload 2
      // 16: monitorexit
      // 17: aload 1
      // 18: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void c(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.ab = String.valueOf(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final String d() {
      Object var1 = this.au;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (this.Y == null) {
               this.c();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            String var15 = this.Y;
            // $VF: monitorexit
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void d(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.ac = String.valueOf(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   public final String e() {
      return !com.tencent.bugly.proguard.ap.b(this.e) ? this.e : this.r;
   }

   public final void e(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.ai = var1.trim();
      }
   }

   public final String f() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.V Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/aa.l Ljava/lang/String;
      // 0b: astore 2
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: aload 2
      // 0f: areturn
      // 10: astore 2
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }

   public final String f(String param1) {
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
      // 00: aload 1
      // 01: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 04: ifeq 1b
      // 07: ldc_w "key should not be empty %s"
      // 0a: bipush 1
      // 0b: anewarray 4
      // 0e: dup
      // 0f: bipush 0
      // 10: aload 1
      // 11: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 14: aastore
      // 15: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 18: pop
      // 19: aconst_null
      // 1a: areturn
      // 1b: aload 0
      // 1c: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 1f: astore 2
      // 20: aload 2
      // 21: monitorenter
      // 22: aload 0
      // 23: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 26: aload 1
      // 27: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2c: checkcast java/lang/String
      // 2f: astore 1
      // 30: aload 2
      // 31: monitorexit
      // 32: aload 1
      // 33: areturn
      // 34: astore 1
      // 35: aload 2
      // 36: monitorexit
      // 37: aload 1
      // 38: athrow
   }

   public final String g() {
      String var1 = this.aa;
      if (var1 != null) {
         return var1;
      } else {
         var1 = com.tencent.bugly.proguard.ap.d("deviceId", null);
         this.aa = var1;
         if (var1 != null) {
            return var1;
         } else {
            var1 = this.F();
            this.aa = var1;
            if (TextUtils.isEmpty(var1)) {
               this.aa = G();
            }

            var1 = this.aa;
            if (var1 != null) {
               com.tencent.bugly.proguard.ap.c("deviceId", var1);
               return this.aa;
            } else {
               return "";
            }
         }
      }
   }

   public final String g(String param1) {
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
      // 00: aload 1
      // 01: invokestatic com/tencent/bugly/proguard/ap.b (Ljava/lang/String;)Z
      // 04: ifeq 1b
      // 07: ldc_w "key should not be empty %s"
      // 0a: bipush 1
      // 0b: anewarray 4
      // 0e: dup
      // 0f: bipush 0
      // 10: aload 1
      // 11: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 14: aastore
      // 15: invokestatic com/tencent/bugly/proguard/al.d (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 18: pop
      // 19: aconst_null
      // 1a: areturn
      // 1b: aload 0
      // 1c: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 1f: astore 2
      // 20: aload 2
      // 21: monitorenter
      // 22: aload 0
      // 23: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 26: aload 1
      // 27: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 2c: checkcast java/lang/String
      // 2f: astore 1
      // 30: aload 2
      // 31: monitorexit
      // 32: aload 1
      // 33: areturn
      // 34: astore 1
      // 35: aload 2
      // 36: monitorexit
      // 37: aload 1
      // 38: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final String h() {
      synchronized (this){} // $VF: monitorenter 

      label218: {
         Throwable var10000;
         label223: {
            String var1;
            try {
               var1 = this.Z;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var10001 = false;
               break label223;
            }

            if (var1 != null) {
               // $VF: monitorexit
               return var1;
            }

            try {
               var1 = com.tencent.bugly.proguard.ap.d("deviceModel", null);
               this.Z = var1;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               break label223;
            }

            label205:
            if (var1 != null) {
               try {
                  com.tencent.bugly.proguard.al.c("collect device model from sp:%s", var1);
                  var1 = this.Z;
               } catch (Throwable var27) {
                  var10000 = var27;
                  boolean var40 = false;
                  break label205;
               }

               // $VF: monitorexit
               return var1;
            } else {
               label224: {
                  try {
                     if (!this.n) {
                        com.tencent.bugly.proguard.al.c("not allow collect device model");
                        break label218;
                     }
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var38 = false;
                     break label224;
                  }

                  try {
                     var1 = com.tencent.bugly.proguard.ab.a();
                     this.Z = var1;
                     com.tencent.bugly.proguard.al.c("collect device model:%s", var1);
                     com.tencent.bugly.proguard.ap.c("deviceModel", this.Z);
                     var1 = this.Z;
                  } catch (Throwable var28) {
                     var10000 = var28;
                     boolean var39 = false;
                     break label224;
                  }

                  // $VF: monitorexit
                  return var1;
               }
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
      return "fail";
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final String i() {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         var1 = this.ac;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public final long j() {
      if (this.ae <= 0L) {
         this.ae = com.tencent.bugly.proguard.ab.e();
      }

      return this.ae;
   }

   public final long k() {
      if (this.af <= 0L) {
         this.af = com.tencent.bugly.proguard.ab.i();
      }

      return this.af;
   }

   public final long l() {
      if (this.ag <= 0L) {
         this.ag = com.tencent.bugly.proguard.ab.k();
      }

      return this.ag;
   }

   public final String m() {
      if (!TextUtils.isEmpty(this.ai)) {
         com.tencent.bugly.proguard.al.c("get cpu type from so:%s", this.ai);
         return this.ai;
      } else if (!TextUtils.isEmpty(this.aj)) {
         com.tencent.bugly.proguard.al.c("get cpu type from lib dir:%s", this.aj);
         return this.aj;
      } else {
         return "unknown";
      }
   }

   public final String o() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/tencent/bugly/proguard/aa.X Landroid/content/Context;
      // 004: ldc_w "BuglySdkInfos"
      // 007: bipush 0
      // 008: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 00b: invokeinterface android/content/SharedPreferences.getAll ()Ljava/util/Map; 1
      // 010: astore 2
      // 011: aload 2
      // 012: invokeinterface java/util/Map.isEmpty ()Z 1
      // 017: ifne 073
      // 01a: aload 0
      // 01b: getfield com/tencent/bugly/proguard/aa.T Ljava/lang/Object;
      // 01e: astore 1
      // 01f: aload 1
      // 020: monitorenter
      // 021: aload 2
      // 022: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 027: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 02c: astore 2
      // 02d: aload 2
      // 02e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 033: ifeq 063
      // 036: aload 2
      // 037: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 03c: checkcast java/util/Map$Entry
      // 03f: astore 3
      // 040: aload 0
      // 041: getfield com/tencent/bugly/proguard/aa.K Ljava/util/HashMap;
      // 044: aload 3
      // 045: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 04a: aload 3
      // 04b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 050: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 053: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 056: pop
      // 057: goto 02d
      // 05a: astore 3
      // 05b: aload 3
      // 05c: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 05f: pop
      // 060: goto 02d
      // 063: aload 1
      // 064: monitorexit
      // 065: goto 073
      // 068: astore 2
      // 069: aload 1
      // 06a: monitorexit
      // 06b: aload 2
      // 06c: athrow
      // 06d: astore 1
      // 06e: aload 1
      // 06f: invokestatic com/tencent/bugly/proguard/al.a (Ljava/lang/Throwable;)Z
      // 072: pop
      // 073: aload 0
      // 074: getfield com/tencent/bugly/proguard/aa.K Ljava/util/HashMap;
      // 077: invokevirtual java/util/HashMap.isEmpty ()Z
      // 07a: ifne 0fe
      // 07d: new java/lang/StringBuilder
      // 080: dup
      // 081: invokespecial java/lang/StringBuilder.<init> ()V
      // 084: astore 2
      // 085: aload 0
      // 086: getfield com/tencent/bugly/proguard/aa.K Ljava/util/HashMap;
      // 089: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 08c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 091: astore 3
      // 092: aload 3
      // 093: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 098: ifeq 0dc
      // 09b: aload 3
      // 09c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a1: checkcast java/util/Map$Entry
      // 0a4: astore 1
      // 0a5: aload 2
      // 0a6: ldc_w "["
      // 0a9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ac: pop
      // 0ad: aload 2
      // 0ae: aload 1
      // 0af: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0b4: checkcast java/lang/String
      // 0b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ba: pop
      // 0bb: aload 2
      // 0bc: ldc_w ","
      // 0bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c2: pop
      // 0c3: aload 2
      // 0c4: aload 1
      // 0c5: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 0ca: checkcast java/lang/String
      // 0cd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d0: pop
      // 0d1: aload 2
      // 0d2: ldc_w "] "
      // 0d5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d8: pop
      // 0d9: goto 092
      // 0dc: ldc_w "SDK_INFO = %s"
      // 0df: bipush 1
      // 0e0: anewarray 4
      // 0e3: dup
      // 0e4: bipush 0
      // 0e5: aload 2
      // 0e6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e9: aastore
      // 0ea: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 0ed: pop
      // 0ee: aload 0
      // 0ef: ldc_w "SDK_INFO"
      // 0f2: aload 2
      // 0f3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0f6: invokevirtual com/tencent/bugly/proguard/aa.b (Ljava/lang/String;Ljava/lang/String;)V
      // 0f9: aload 2
      // 0fa: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0fd: areturn
      // 0fe: ldc_w "SDK_INFO is empty"
      // 101: bipush 0
      // 102: anewarray 4
      // 105: invokestatic com/tencent/bugly/proguard/al.c (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 108: pop
      // 109: aconst_null
      // 10a: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, PlugInBean> p() {
      synchronized (this){} // $VF: monitorenter 

      label100: {
         Throwable var10000;
         label104: {
            Map var1;
            try {
               var1 = this.ak;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label104;
            }

            if (var1 == null) {
               break label100;
            }

            try {
               if (var1.size() <= 0) {
                  break label100;
               }
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var16 = false;
               break label104;
            }

            try {
               var1 = new HashMap(this.ak.size());
               var1.putAll(this.ak);
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var17 = false;
               break label104;
            }

            // $VF: monitorexit
            return var1;
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
      return null;
   }

   public final String q() {
      if (this.al == null) {
         this.al = com.tencent.bugly.proguard.ab.m();
      }

      return this.al;
   }

   public final Boolean r() {
      if (this.am == null) {
         this.am = com.tencent.bugly.proguard.ab.q();
      }

      return this.am;
   }

   public final String s() {
      if (this.an == null) {
         StringBuilder var1 = new StringBuilder();
         var1.append(com.tencent.bugly.proguard.ab.n());
         String var2 = var1.toString();
         this.an = var2;
         com.tencent.bugly.proguard.al.a("ROM ID: %s", var2);
      }

      return this.an;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, String> t() {
      Object var1 = this.av;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         HashMap var2;
         try {
            if (this.ar.size() <= 0) {
               // $VF: monitorexit
               return null;
            }

            var2 = new HashMap<>(this.ar);
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   public final void u() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 0b: invokeinterface java/util/Map.clear ()V 1
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 1
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 1
      // 17: athrow
   }

   public final int v() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 0b: invokeinterface java/util/Map.size ()I 1
      // 10: istore 1
      // 11: aload 2
      // 12: monitorexit
      // 13: iload 1
      // 14: ireturn
      // 15: astore 3
      // 16: aload 2
      // 17: monitorexit
      // 18: aload 3
      // 19: athrow
   }

   public final Set<String> w() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.av Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/aa.ar Ljava/util/Map;
      // 0b: invokeinterface java/util/Map.keySet ()Ljava/util/Set; 1
      // 10: astore 2
      // 11: aload 1
      // 12: monitorexit
      // 13: aload 2
      // 14: areturn
      // 15: astore 2
      // 16: aload 1
      // 17: monitorexit
      // 18: aload 2
      // 19: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, String> x() {
      Object var1 = this.ax;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (this.as.size() <= 0) {
               // $VF: monitorexit
               return null;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            HashMap var15 = new HashMap<>(this.as);
            // $VF: monitorexit
            return var15;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label91;
         }
      }

      while (true) {
         Throwable var2 = var10000;

         try {
            // $VF: monitorexit
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, String> y() {
      Object var1 = this.aw;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         HashMap var2;
         try {
            if (this.at.size() <= 0) {
               // $VF: monitorexit
               return null;
            }

            var2 = new HashMap<>(this.at);
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label90:
         try {
            return var2;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label90;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   public final int z() {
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
      // 00: aload 0
      // 01: getfield com/tencent/bugly/proguard/aa.U Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/tencent/bugly/proguard/aa.w I
      // 0b: istore 1
      // 0c: aload 3
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 2
      // 11: aload 3
      // 12: monitorexit
      // 13: aload 2
      // 14: athrow
   }
}

package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.io.File;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class e {
   public static final long a = 86400000L;
   public static e b;
   private static final String c = "umeng_it.cache";
   private static Object j = new Object();
   private File d;
   private com.umeng.commonsdk.statistics.proto.c e = null;
   private long f;
   private long g;
   private Set<com.umeng.commonsdk.statistics.idtracking.a> h = new HashSet<>();
   private e.a i = null;

   e(Context var1) {
      this.d = new File(var1.getFilesDir(), "umeng_it.cache");
      this.g = 86400000L;
      e.a var2 = new e.a(var1);
      this.i = var2;
      var2.b();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static e a(Context var0) {
      Class<e> var1 = e.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (b == null) {
            e var2 = new e(var0);
            b = var2;
            f var3 = new f(var0);
            var2.a(var3);
            var2 = b;
            b var14 = new b(var0);
            var2.a(var14);
            e var15 = b;
            j var8 = new j(var0);
            var15.a(var8);
            var2 = b;
            d var16 = new d(var0);
            var2.a(var16);
            e var17 = b;
            c var10 = new c(var0);
            var17.a(var10);
            e var18 = b;
            g var11 = new g(var0);
            var18.a(var11);
            e var19 = b;
            i var12 = new i();
            var19.a(var12);
            if (FieldManager.allow("header_device_oaid")) {
               e var20 = b;
               h var13 = new h(var0);
               var20.a(var13);
            }

            b.f();
         }

         var6 = b;
      } finally {
         // $VF: monitorexit
      }

      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a() {
      Class<e> var0 = e.class;
      synchronized (var0){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            e var1;
            try {
               var1 = b;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var1 == null) {
               break label55;
            }

            label50:
            try {
               var1.e();
               b = null;
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label50;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   private void a(com.umeng.commonsdk.statistics.proto.c var1) {
      if (var1 != null && var1.a != null) {
         if (var1.a.containsKey("mac") && !FieldManager.allow("header_device_id_mac")) {
            var1.a.remove("mac");
         }

         if (var1.a.containsKey("imei") && !FieldManager.allow("header_device_id_imei")) {
            var1.a.remove("imei");
         }

         if (var1.a.containsKey("android_id") && !FieldManager.allow("header_device_id_android_id")) {
            var1.a.remove("android_id");
         }

         if (var1.a.containsKey("serial") && !FieldManager.allow("header_device_id_serialNo")) {
            var1.a.remove("serial");
         }

         if (var1.a.containsKey("idfa") && !FieldManager.allow("header_tracking_idfa")) {
            var1.a.remove("idfa");
         }

         if (var1.a.containsKey("oaid") && !FieldManager.allow("header_device_oaid")) {
            var1.a.remove("oaid");
         }
      }
   }

   private boolean a(com.umeng.commonsdk.statistics.idtracking.a var1) {
      if (this.i.a(var1.b())) {
         return this.h.add(var1);
      } else {
         if (AnalyticsConstants.UM_DEBUG) {
            StringBuilder var2 = new StringBuilder();
            var2.append("invalid domain: ");
            var2.append(var1.b());
            MLog.w(var2.toString());
         }

         return false;
      }
   }

   private void b(com.umeng.commonsdk.statistics.proto.c param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/statistics/idtracking/e.j Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 1
      // 07: ifnull 3a
      // 0a: aload 0
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: aload 1
      // 0e: invokespecial com/umeng/commonsdk/statistics/idtracking/e.a (Lcom/umeng/commonsdk/statistics/proto/c;)V
      // 11: new com/umeng/analytics/pro/bc
      // 14: astore 3
      // 15: aload 3
      // 16: invokespecial com/umeng/analytics/pro/bc.<init> ()V
      // 19: aload 3
      // 1a: aload 1
      // 1b: invokevirtual com/umeng/analytics/pro/bc.a (Lcom/umeng/analytics/pro/at;)[B
      // 1e: astore 1
      // 1f: aload 0
      // 20: monitorexit
      // 21: aload 1
      // 22: ifnull 3a
      // 25: aload 0
      // 26: getfield com/umeng/commonsdk/statistics/idtracking/e.d Ljava/io/File;
      // 29: aload 1
      // 2a: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.writeFile (Ljava/io/File;[B)V
      // 2d: goto 3a
      // 30: astore 1
      // 31: aload 0
      // 32: monitorexit
      // 33: aload 1
      // 34: athrow
      // 35: astore 1
      // 36: aload 1
      // 37: invokevirtual java/lang/Exception.printStackTrace ()V
      // 3a: aload 2
      // 3b: monitorexit
      // 3c: return
      // 3d: astore 1
      // 3e: aload 2
      // 3f: monitorexit
      // 40: aload 1
      // 41: athrow
   }

   private void h() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: new com/umeng/commonsdk/statistics/proto/c
      // 05: astore 2
      // 06: aload 2
      // 07: invokespecial com/umeng/commonsdk/statistics/proto/c.<init> ()V
      // 0a: new java/util/HashMap
      // 0d: astore 4
      // 0f: aload 4
      // 11: invokespecial java/util/HashMap.<init> ()V
      // 14: new java/util/ArrayList
      // 17: astore 1
      // 18: aload 1
      // 19: invokespecial java/util/ArrayList.<init> ()V
      // 1c: aload 0
      // 1d: getfield com/umeng/commonsdk/statistics/idtracking/e.h Ljava/util/Set;
      // 20: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 25: astore 3
      // 26: aload 3
      // 27: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2c: ifeq 83
      // 2f: aload 3
      // 30: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 35: checkcast com/umeng/commonsdk/statistics/idtracking/a
      // 38: astore 5
      // 3a: aload 5
      // 3c: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.c ()Z
      // 3f: ifne 45
      // 42: goto 26
      // 45: aload 5
      // 47: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.d ()Lcom/umeng/commonsdk/statistics/proto/b;
      // 4a: ifnull 5f
      // 4d: aload 4
      // 4f: aload 5
      // 51: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.b ()Ljava/lang/String;
      // 54: aload 5
      // 56: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.d ()Lcom/umeng/commonsdk/statistics/proto/b;
      // 59: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5e: pop
      // 5f: aload 5
      // 61: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.e ()Ljava/util/List;
      // 64: ifnull 26
      // 67: aload 5
      // 69: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.e ()Ljava/util/List;
      // 6c: invokeinterface java/util/List.isEmpty ()Z 1
      // 71: ifne 26
      // 74: aload 1
      // 75: aload 5
      // 77: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.e ()Ljava/util/List;
      // 7a: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 7f: pop
      // 80: goto 26
      // 83: aload 2
      // 84: aload 1
      // 85: invokevirtual com/umeng/commonsdk/statistics/proto/c.a (Ljava/util/List;)Lcom/umeng/commonsdk/statistics/proto/c;
      // 88: pop
      // 89: aload 2
      // 8a: aload 4
      // 8c: invokevirtual com/umeng/commonsdk/statistics/proto/c.a (Ljava/util/Map;)Lcom/umeng/commonsdk/statistics/proto/c;
      // 8f: pop
      // 90: aload 0
      // 91: monitorenter
      // 92: aload 0
      // 93: aload 2
      // 94: putfield com/umeng/commonsdk/statistics/idtracking/e.e Lcom/umeng/commonsdk/statistics/proto/c;
      // 97: aload 0
      // 98: monitorexit
      // 99: aload 0
      // 9a: monitorexit
      // 9b: return
      // 9c: astore 1
      // 9d: aload 0
      // 9e: monitorexit
      // 9f: aload 1
      // a0: athrow
      // a1: astore 1
      // a2: aload 0
      // a3: monitorexit
      // a4: aload 1
      // a5: athrow
   }

   private com.umeng.commonsdk.statistics.proto.c i() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/statistics/idtracking/e.j Ljava/lang/Object;
      // 03: astore 4
      // 05: aload 4
      // 07: monitorenter
      // 08: aload 0
      // 09: getfield com/umeng/commonsdk/statistics/idtracking/e.d Ljava/io/File;
      // 0c: invokevirtual java/io/File.exists ()Z
      // 0f: ifne 17
      // 12: aload 4
      // 14: monitorexit
      // 15: aconst_null
      // 16: areturn
      // 17: new java/io/FileInputStream
      // 1a: astore 2
      // 1b: aload 2
      // 1c: aload 0
      // 1d: getfield com/umeng/commonsdk/statistics/idtracking/e.d Ljava/io/File;
      // 20: invokespecial java/io/FileInputStream.<init> (Ljava/io/File;)V
      // 23: aload 2
      // 24: astore 1
      // 25: aload 2
      // 26: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.readStreamToByteArray (Ljava/io/InputStream;)[B
      // 29: astore 5
      // 2b: aload 2
      // 2c: astore 1
      // 2d: new com/umeng/commonsdk/statistics/proto/c
      // 30: astore 3
      // 31: aload 2
      // 32: astore 1
      // 33: aload 3
      // 34: invokespecial com/umeng/commonsdk/statistics/proto/c.<init> ()V
      // 37: aload 2
      // 38: astore 1
      // 39: new com/umeng/analytics/pro/aw
      // 3c: astore 6
      // 3e: aload 2
      // 3f: astore 1
      // 40: aload 6
      // 42: invokespecial com/umeng/analytics/pro/aw.<init> ()V
      // 45: aload 2
      // 46: astore 1
      // 47: aload 6
      // 49: aload 3
      // 4a: aload 5
      // 4c: invokevirtual com/umeng/analytics/pro/aw.a (Lcom/umeng/analytics/pro/at;[B)V
      // 4f: aload 2
      // 50: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 53: aload 4
      // 55: monitorexit
      // 56: aload 3
      // 57: areturn
      // 58: astore 3
      // 59: goto 65
      // 5c: astore 2
      // 5d: aconst_null
      // 5e: astore 1
      // 5f: goto 75
      // 62: astore 3
      // 63: aconst_null
      // 64: astore 2
      // 65: aload 2
      // 66: astore 1
      // 67: aload 3
      // 68: invokevirtual java/lang/Exception.printStackTrace ()V
      // 6b: aload 2
      // 6c: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 6f: aload 4
      // 71: monitorexit
      // 72: aconst_null
      // 73: areturn
      // 74: astore 2
      // 75: aload 1
      // 76: invokestatic com/umeng/commonsdk/statistics/common/HelperUtils.safeClose (Ljava/io/InputStream;)V
      // 79: aload 2
      // 7a: athrow
      // 7b: astore 1
      // 7c: aload 4
      // 7e: monitorexit
      // 7f: aload 1
      // 80: athrow
   }

   public void a(long var1) {
      this.g = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      synchronized (this){} // $VF: monitorenter 

      label371: {
         Throwable var10000;
         label375: {
            long var3;
            try {
               var3 = System.currentTimeMillis();
               if (var3 - this.f < this.g) {
                  break label371;
               }
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var10001 = false;
               break label375;
            }

            boolean var1 = false;

            Iterator var6;
            try {
               var6 = this.h.iterator();
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var64 = false;
               break label375;
            }

            while (true) {
               com.umeng.commonsdk.statistics.idtracking.a var5;
               try {
                  if (!var6.hasNext()) {
                     break;
                  }

                  var5 = (com.umeng.commonsdk.statistics.idtracking.a)var6.next();
                  if (!var5.c()) {
                     continue;
                  }
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var65 = false;
                  break label375;
               }

               try {
                  if (!var5.a()) {
                     continue;
                  }
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var66 = false;
                  break label375;
               }

               boolean var2 = true;
               var1 = var2;

               try {
                  if (var5.c()) {
                     continue;
                  }

                  this.i.b(var5.b());
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var67 = false;
                  break label375;
               }

               var1 = var2;
            }

            if (var1) {
               try {
                  this.h();
                  this.i.a();
                  this.g();
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var68 = false;
                  break label375;
               }
            }

            label340:
            try {
               this.f = var3;
               break label371;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var69 = false;
               break label340;
            }
         }

         Throwable var63 = var10000;
         // $VF: monitorexit
         throw var63;
      }

      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public com.umeng.commonsdk.statistics.proto.c c() {
      synchronized (this){} // $VF: monitorenter 

      com.umeng.commonsdk.statistics.proto.c var1;
      try {
         var1 = this.e;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public String d() {
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void e() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label272: {
         e var2;
         try {
            var2 = b;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label272;
         }

         if (var2 == null) {
            // $VF: monitorexit
            return;
         }

         Iterator var3;
         try {
            var3 = this.h.iterator();
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var36 = false;
            break label272;
         }

         boolean var1 = false;

         while (true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               var34 = (com.umeng.commonsdk.statistics.idtracking.a)var3.next();
               if (!var34.c()) {
                  continue;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var37 = false;
               break label272;
            }

            try {
               if (var34.e() == null || var34.e().isEmpty()) {
                  continue;
               }

               var34.a(null);
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var38 = false;
               break label272;
            }

            var1 = true;
         }

         if (var1) {
            try {
               this.e.b(false);
               this.g();
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var39 = false;
               break label272;
            }
         }

         // $VF: monitorexit
         return;
      }

      Throwable var35 = var10000;
      // $VF: monitorexit
      throw var35;
   }

   public void f() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokespecial com/umeng/commonsdk/statistics/idtracking/e.i ()Lcom/umeng/commonsdk/statistics/proto/c;
      // 06: astore 2
      // 07: aload 2
      // 08: ifnonnull 0e
      // 0b: aload 0
      // 0c: monitorexit
      // 0d: return
      // 0e: aload 0
      // 0f: aload 2
      // 10: invokespecial com/umeng/commonsdk/statistics/idtracking/e.a (Lcom/umeng/commonsdk/statistics/proto/c;)V
      // 13: new java/util/ArrayList
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: getfield com/umeng/commonsdk/statistics/idtracking/e.h Ljava/util/Set;
      // 1c: invokeinterface java/util/Set.size ()I 1
      // 21: invokespecial java/util/ArrayList.<init> (I)V
      // 24: aload 0
      // 25: monitorenter
      // 26: aload 0
      // 27: aload 2
      // 28: putfield com/umeng/commonsdk/statistics/idtracking/e.e Lcom/umeng/commonsdk/statistics/proto/c;
      // 2b: aload 0
      // 2c: getfield com/umeng/commonsdk/statistics/idtracking/e.h Ljava/util/Set;
      // 2f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 34: astore 3
      // 35: aload 3
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq 62
      // 3e: aload 3
      // 3f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 44: checkcast com/umeng/commonsdk/statistics/idtracking/a
      // 47: astore 2
      // 48: aload 2
      // 49: aload 0
      // 4a: getfield com/umeng/commonsdk/statistics/idtracking/e.e Lcom/umeng/commonsdk/statistics/proto/c;
      // 4d: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.a (Lcom/umeng/commonsdk/statistics/proto/c;)V
      // 50: aload 2
      // 51: invokevirtual com/umeng/commonsdk/statistics/idtracking/a.c ()Z
      // 54: ifne 35
      // 57: aload 1
      // 58: aload 2
      // 59: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 5e: pop
      // 5f: goto 35
      // 62: aload 1
      // 63: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 68: astore 2
      // 69: aload 2
      // 6a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6f: ifeq 8a
      // 72: aload 2
      // 73: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 78: checkcast com/umeng/commonsdk/statistics/idtracking/a
      // 7b: astore 1
      // 7c: aload 0
      // 7d: getfield com/umeng/commonsdk/statistics/idtracking/e.h Ljava/util/Set;
      // 80: aload 1
      // 81: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 86: pop
      // 87: goto 69
      // 8a: aload 0
      // 8b: monitorexit
      // 8c: aload 0
      // 8d: invokespecial com/umeng/commonsdk/statistics/idtracking/e.h ()V
      // 90: aload 0
      // 91: monitorexit
      // 92: return
      // 93: astore 1
      // 94: aload 0
      // 95: monitorexit
      // 96: aload 1
      // 97: athrow
      // 98: astore 1
      // 99: aload 0
      // 9a: monitorexit
      // 9b: aload 1
      // 9c: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void g() {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            com.umeng.commonsdk.statistics.proto.c var1;
            try {
               var1 = this.e;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var1 == null) {
               break label55;
            }

            label50:
            try {
               this.b(var1);
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label50;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   public static class a {
      private Context a;
      private Set<String> b = new HashSet<>();

      public a(Context var1) {
         this.a = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void a() {
         synchronized (this){} // $VF: monitorenter 

         label109: {
            Throwable var10000;
            label108: {
               StringBuilder var1;
               Iterator var2;
               try {
                  if (this.b.isEmpty()) {
                     break label109;
                  }

                  var1 = new StringBuilder();
                  var2 = this.b.iterator();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label108;
               }

               while (true) {
                  try {
                     if (var2.hasNext()) {
                        var1.append((String)var2.next());
                        var1.append(',');
                        continue;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var16 = false;
                     break;
                  }

                  try {
                     var1.deleteCharAt(var1.length() - 1);
                     PreferenceWrapper.getDefault(this.a).edit().putString("invld_id", var1.toString()).commit();
                     break label109;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var17 = false;
                     break;
                  }
               }
            }

            Throwable var15 = var10000;
            // $VF: monitorexit
            throw var15;
         }

         // $VF: monitorexit
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public boolean a(String var1) {
         synchronized (this){} // $VF: monitorenter 

         boolean var2;
         try {
            var2 = this.b.contains(var1);
         } finally {
            // $VF: monitorexit
         }

         return var2 ^ true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void b() {
         synchronized (this){} // $VF: monitorenter 

         label139: {
            Throwable var10000;
            label143: {
               String[] var17;
               try {
                  String var3 = PreferenceWrapper.getDefault(this.a).getString("invld_id", null);
                  if (TextUtils.isEmpty(var3)) {
                     break label139;
                  }

                  var17 = var3.split(",");
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label143;
               }

               if (var17 == null) {
                  break label139;
               }

               int var2;
               try {
                  var2 = var17.length;
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var19 = false;
                  break label143;
               }

               int var1 = 0;

               while (true) {
                  if (var1 >= var2) {
                     break label139;
                  }

                  String var4 = var17[var1];

                  try {
                     if (!TextUtils.isEmpty(var4)) {
                        this.b.add(var4);
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var20 = false;
                     break;
                  }

                  var1++;
               }
            }

            Throwable var18 = var10000;
            // $VF: monitorexit
            throw var18;
         }

         // $VF: monitorexit
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void b(String var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.b.add(var1);
         } finally {
            // $VF: monitorexit
         }
      }

      public void c(String var1) {
         this.b.remove(var1);
      }
   }
}

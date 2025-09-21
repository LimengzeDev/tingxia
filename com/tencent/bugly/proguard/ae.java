package com.tencent.bugly.proguard;

import android.content.Context;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public final class ae {
   public static bq a(Context param0, int param1, byte[] param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic com/tencent/bugly/proguard/aa.b ()Lcom/tencent/bugly/proguard/aa;
      // 003: astore 5
      // 005: invokestatic com/tencent/bugly/proguard/ac.a ()Lcom/tencent/bugly/proguard/ac;
      // 008: invokevirtual com/tencent/bugly/proguard/ac.c ()Lcom/tencent/bugly/crashreport/common/strategy/StrategyBean;
      // 00b: astore 6
      // 00d: aload 5
      // 00f: ifnull 2d0
      // 012: aload 6
      // 014: ifnonnull 01a
      // 017: goto 2d0
      // 01a: new com/tencent/bugly/proguard/bq
      // 01d: astore 4
      // 01f: aload 4
      // 021: invokespecial com/tencent/bugly/proguard/bq.<init> ()V
      // 024: aload 5
      // 026: monitorenter
      // 027: aload 4
      // 029: aload 5
      // 02b: getfield com/tencent/bugly/proguard/aa.b B
      // 02e: putfield com/tencent/bugly/proguard/bq.a I
      // 031: aload 4
      // 033: aload 5
      // 035: invokevirtual com/tencent/bugly/proguard/aa.e ()Ljava/lang/String;
      // 038: putfield com/tencent/bugly/proguard/bq.b Ljava/lang/String;
      // 03b: aload 4
      // 03d: aload 5
      // 03f: getfield com/tencent/bugly/proguard/aa.c Ljava/lang/String;
      // 042: putfield com/tencent/bugly/proguard/bq.c Ljava/lang/String;
      // 045: aload 4
      // 047: aload 5
      // 049: getfield com/tencent/bugly/proguard/aa.o Ljava/lang/String;
      // 04c: putfield com/tencent/bugly/proguard/bq.d Ljava/lang/String;
      // 04f: aload 4
      // 051: aload 5
      // 053: getfield com/tencent/bugly/proguard/aa.s Ljava/lang/String;
      // 056: putfield com/tencent/bugly/proguard/bq.e Ljava/lang/String;
      // 059: aload 4
      // 05b: aload 5
      // 05d: getfield com/tencent/bugly/proguard/aa.h Ljava/lang/String;
      // 060: putfield com/tencent/bugly/proguard/bq.f Ljava/lang/String;
      // 063: aload 4
      // 065: iload 1
      // 066: putfield com/tencent/bugly/proguard/bq.g I
      // 069: aload 2
      // 06a: astore 3
      // 06b: aload 2
      // 06c: ifnonnull 075
      // 06f: ldc ""
      // 071: invokevirtual java/lang/String.getBytes ()[B
      // 074: astore 3
      // 075: aload 4
      // 077: aload 3
      // 078: putfield com/tencent/bugly/proguard/bq.h [B
      // 07b: aload 4
      // 07d: aload 5
      // 07f: invokevirtual com/tencent/bugly/proguard/aa.h ()Ljava/lang/String;
      // 082: putfield com/tencent/bugly/proguard/bq.i Ljava/lang/String;
      // 085: aload 4
      // 087: aload 5
      // 089: getfield com/tencent/bugly/proguard/aa.k Ljava/lang/String;
      // 08c: putfield com/tencent/bugly/proguard/bq.j Ljava/lang/String;
      // 08f: new java/util/HashMap
      // 092: astore 2
      // 093: aload 2
      // 094: invokespecial java/util/HashMap.<init> ()V
      // 097: aload 4
      // 099: aload 2
      // 09a: putfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 09d: aload 4
      // 09f: aload 5
      // 0a1: invokevirtual com/tencent/bugly/proguard/aa.d ()Ljava/lang/String;
      // 0a4: putfield com/tencent/bugly/proguard/bq.l Ljava/lang/String;
      // 0a7: aload 4
      // 0a9: aload 6
      // 0ab: getfield com/tencent/bugly/crashreport/common/strategy/StrategyBean.o J
      // 0ae: putfield com/tencent/bugly/proguard/bq.m J
      // 0b1: aload 4
      // 0b3: aload 5
      // 0b5: invokevirtual com/tencent/bugly/proguard/aa.g ()Ljava/lang/String;
      // 0b8: putfield com/tencent/bugly/proguard/bq.o Ljava/lang/String;
      // 0bb: aload 4
      // 0bd: aload 0
      // 0be: invokestatic com/tencent/bugly/proguard/ab.c (Landroid/content/Context;)Ljava/lang/String;
      // 0c1: putfield com/tencent/bugly/proguard/bq.p Ljava/lang/String;
      // 0c4: aload 4
      // 0c6: invokestatic java/lang/System.currentTimeMillis ()J
      // 0c9: putfield com/tencent/bugly/proguard/bq.q J
      // 0cc: aload 4
      // 0ce: aload 5
      // 0d0: invokevirtual com/tencent/bugly/proguard/aa.i ()Ljava/lang/String;
      // 0d3: putfield com/tencent/bugly/proguard/bq.s Ljava/lang/String;
      // 0d6: new java/lang/StringBuilder
      // 0d9: astore 0
      // 0da: aload 0
      // 0db: invokespecial java/lang/StringBuilder.<init> ()V
      // 0de: aload 0
      // 0df: aload 5
      // 0e1: invokevirtual com/tencent/bugly/proguard/aa.g ()Ljava/lang/String;
      // 0e4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e7: pop
      // 0e8: aload 4
      // 0ea: aload 0
      // 0eb: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ee: putfield com/tencent/bugly/proguard/bq.v Ljava/lang/String;
      // 0f1: aload 4
      // 0f3: aload 4
      // 0f5: getfield com/tencent/bugly/proguard/bq.p Ljava/lang/String;
      // 0f8: putfield com/tencent/bugly/proguard/bq.w Ljava/lang/String;
      // 0fb: aload 5
      // 0fd: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 100: pop
      // 101: aload 4
      // 103: ldc "com.tencent.bugly"
      // 105: putfield com/tencent/bugly/proguard/bq.n Ljava/lang/String;
      // 108: aload 4
      // 10a: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 10d: astore 0
      // 10e: new java/lang/StringBuilder
      // 111: astore 2
      // 112: aload 2
      // 113: invokespecial java/lang/StringBuilder.<init> ()V
      // 116: aload 2
      // 117: aload 5
      // 119: invokevirtual com/tencent/bugly/proguard/aa.s ()Ljava/lang/String;
      // 11c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11f: pop
      // 120: aload 0
      // 121: ldc "A26"
      // 123: aload 2
      // 124: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 127: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 12c: pop
      // 12d: aload 4
      // 12f: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 132: astore 0
      // 133: new java/lang/StringBuilder
      // 136: astore 2
      // 137: aload 2
      // 138: invokespecial java/lang/StringBuilder.<init> ()V
      // 13b: aload 2
      // 13c: invokestatic com/tencent/bugly/proguard/aa.C ()Z
      // 13f: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 142: pop
      // 143: aload 0
      // 144: ldc "A62"
      // 146: aload 2
      // 147: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 14a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 14f: pop
      // 150: aload 4
      // 152: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 155: astore 2
      // 156: new java/lang/StringBuilder
      // 159: astore 0
      // 15a: aload 0
      // 15b: invokespecial java/lang/StringBuilder.<init> ()V
      // 15e: aload 0
      // 15f: invokestatic com/tencent/bugly/proguard/aa.D ()Z
      // 162: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 165: pop
      // 166: aload 2
      // 167: ldc "A63"
      // 169: aload 0
      // 16a: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 16d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 172: pop
      // 173: aload 4
      // 175: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 178: astore 0
      // 179: new java/lang/StringBuilder
      // 17c: astore 2
      // 17d: aload 2
      // 17e: invokespecial java/lang/StringBuilder.<init> ()V
      // 181: aload 2
      // 182: aload 5
      // 184: getfield com/tencent/bugly/proguard/aa.J Z
      // 187: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 18a: pop
      // 18b: aload 0
      // 18c: ldc "F11"
      // 18e: aload 2
      // 18f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 192: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 197: pop
      // 198: aload 4
      // 19a: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 19d: astore 2
      // 19e: new java/lang/StringBuilder
      // 1a1: astore 0
      // 1a2: aload 0
      // 1a3: invokespecial java/lang/StringBuilder.<init> ()V
      // 1a6: aload 0
      // 1a7: aload 5
      // 1a9: getfield com/tencent/bugly/proguard/aa.I Z
      // 1ac: invokevirtual java/lang/StringBuilder.append (Z)Ljava/lang/StringBuilder;
      // 1af: pop
      // 1b0: aload 2
      // 1b1: ldc "F12"
      // 1b3: aload 0
      // 1b4: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1b7: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1bc: pop
      // 1bd: aload 4
      // 1bf: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 1c2: astore 2
      // 1c3: new java/lang/StringBuilder
      // 1c6: astore 0
      // 1c7: aload 0
      // 1c8: invokespecial java/lang/StringBuilder.<init> ()V
      // 1cb: aload 0
      // 1cc: aload 5
      // 1ce: getfield com/tencent/bugly/proguard/aa.q Ljava/lang/String;
      // 1d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d4: pop
      // 1d5: aload 2
      // 1d6: ldc "D3"
      // 1d8: aload 0
      // 1d9: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1dc: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 1e1: pop
      // 1e2: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 1e5: ifnull 228
      // 1e8: getstatic com/tencent/bugly/proguard/p.b Ljava/util/List;
      // 1eb: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1f0: astore 2
      // 1f1: aload 2
      // 1f2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f7: ifeq 228
      // 1fa: aload 2
      // 1fb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 200: checkcast com/tencent/bugly/proguard/o
      // 203: astore 0
      // 204: aload 0
      // 205: getfield com/tencent/bugly/proguard/o.versionKey Ljava/lang/String;
      // 208: ifnull 1f1
      // 20b: aload 0
      // 20c: getfield com/tencent/bugly/proguard/o.version Ljava/lang/String;
      // 20f: ifnull 1f1
      // 212: aload 4
      // 214: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 217: aload 0
      // 218: getfield com/tencent/bugly/proguard/o.versionKey Ljava/lang/String;
      // 21b: aload 0
      // 21c: getfield com/tencent/bugly/proguard/o.version Ljava/lang/String;
      // 21f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 224: pop
      // 225: goto 1f1
      // 228: aload 4
      // 22a: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 22d: ldc "G15"
      // 22f: ldc "G15"
      // 231: ldc ""
      // 233: invokestatic com/tencent/bugly/proguard/ap.d (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 236: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 23b: pop
      // 23c: aload 4
      // 23e: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 241: ldc "G10"
      // 243: ldc "G10"
      // 245: ldc ""
      // 247: invokestatic com/tencent/bugly/proguard/ap.d (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 24a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 24f: pop
      // 250: aload 4
      // 252: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 255: ldc "D4"
      // 257: ldc "D4"
      // 259: ldc "0"
      // 25b: invokestatic com/tencent/bugly/proguard/ap.d (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 25e: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 263: pop
      // 264: aload 5
      // 266: monitorexit
      // 267: aload 5
      // 269: invokevirtual com/tencent/bugly/proguard/aa.x ()Ljava/util/Map;
      // 26c: astore 0
      // 26d: aload 0
      // 26e: ifnull 2b9
      // 271: aload 0
      // 272: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 277: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 27c: astore 2
      // 27d: aload 2
      // 27e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 283: ifeq 2b9
      // 286: aload 2
      // 287: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 28c: checkcast java/util/Map$Entry
      // 28f: astore 0
      // 290: aload 0
      // 291: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 296: checkcast java/lang/CharSequence
      // 299: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 29c: ifne 27d
      // 29f: aload 4
      // 2a1: getfield com/tencent/bugly/proguard/bq.k Ljava/util/Map;
      // 2a4: aload 0
      // 2a5: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2aa: aload 0
      // 2ab: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 2b0: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 2b5: pop
      // 2b6: goto 27d
      // 2b9: aload 4
      // 2bb: areturn
      // 2bc: astore 0
      // 2bd: aload 5
      // 2bf: monitorexit
      // 2c0: aload 0
      // 2c1: athrow
      // 2c2: astore 0
      // 2c3: aload 0
      // 2c4: invokestatic com/tencent/bugly/proguard/al.b (Ljava/lang/Throwable;)Z
      // 2c7: ifne 2ce
      // 2ca: aload 0
      // 2cb: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 2ce: aconst_null
      // 2cf: areturn
      // 2d0: ldc_w "Can not create request pkg for parameters is invalid."
      // 2d3: bipush 0
      // 2d4: anewarray 4
      // 2d7: invokestatic com/tencent/bugly/proguard/al.e (Ljava/lang/String;[Ljava/lang/Object;)Z
      // 2da: pop
      // 2db: aconst_null
      // 2dc: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static br a(byte[] var0) {
      Object var1 = null;
      if (var0 != null) {
         Throwable var10000;
         label65: {
            e var12;
            try {
               var12 = new e();
               var12.b();
               var12.a("utf-8");
               var12.a(var0);
               br var9 = new br();
               var12 = var12.b("detail", var9);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label65;
            }

            br var10 = (br)var1;

            label56:
            try {
               if (br.class.isInstance(var12)) {
                  var10 = br.class.cast(var12);
               }

               return var10;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var13 = false;
               break label56;
            }
         }

         Throwable var11 = var10000;
         if (!al.b(var11)) {
            var11.printStackTrace();
         }
      }

      return null;
   }

   public static bu a(UserInfoBean var0) {
      if (var0 == null) {
         return null;
      } else {
         bu var3 = new bu();
         var3.a = var0.e;
         var3.e = var0.j;
         var3.d = var0.c;
         var3.c = var0.d;
         boolean var2;
         if (var0.o == 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3.h = var2;
         int var1 = var0.b;
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 8) {
                        if (var0.b < 10 || var0.b >= 20) {
                           al.e("unknown uinfo type %d ", var0.b);
                           return null;
                        }

                        var3.b = (byte)var0.b;
                     } else {
                        var3.b = 8;
                     }
                  } else {
                     var3.b = 3;
                  }
               } else {
                  var3.b = 2;
               }
            } else {
               var3.b = 4;
            }
         } else {
            var3.b = 1;
         }

         var3.f = new HashMap<>();
         if (var0.p >= 0) {
            Map var4 = var3.f;
            StringBuilder var5 = new StringBuilder();
            var5.append(var0.p);
            var4.put("C01", var5.toString());
         }

         if (var0.q >= 0) {
            Map var18 = var3.f;
            StringBuilder var8 = new StringBuilder();
            var8.append(var0.q);
            var18.put("C02", var8.toString());
         }

         if (var0.r != null && var0.r.size() > 0) {
            for (Entry var6 : var0.r.entrySet()) {
               Map var7 = var3.f;
               StringBuilder var9 = new StringBuilder("C03_");
               var9.append((String)var6.getKey());
               var7.put(var9.toString(), var6.getValue());
            }
         }

         if (var0.s != null && var0.s.size() > 0) {
            for (Entry var28 : var0.s.entrySet()) {
               Map var20 = var3.f;
               StringBuilder var10 = new StringBuilder("C04_");
               var10.append((String)var28.getKey());
               var20.put(var10.toString(), var28.getValue());
            }
         }

         Map var11 = var3.f;
         StringBuilder var21 = new StringBuilder();
         var21.append(var0.l ^ true);
         var11.put("A36", var21.toString());
         var11 = var3.f;
         var21 = new StringBuilder();
         var21.append(var0.g);
         var11.put("F02", var21.toString());
         var11 = var3.f;
         var21 = new StringBuilder();
         var21.append(var0.h);
         var11.put("F03", var21.toString());
         var11 = var3.f;
         var21 = new StringBuilder();
         var21.append(var0.j);
         var11.put("F04", var21.toString());
         var11 = var3.f;
         var21 = new StringBuilder();
         var21.append(var0.i);
         var11.put("F05", var21.toString());
         Map var26 = var3.f;
         StringBuilder var16 = new StringBuilder();
         var16.append(var0.m);
         var26.put("F06", var16.toString());
         Map var27 = var3.f;
         StringBuilder var17 = new StringBuilder();
         var17.append(var0.k);
         var27.put("F10", var17.toString());
         al.c("summary type %d vm:%d", var3.b, var3.f.size());
         return var3;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T extends m> T a(byte[] var0, Class<T> var1) {
      if (var0 != null && var0.length > 0) {
         label29:
         try {
            m var5 = (m)var1.newInstance();
            k var2 = new k(var0);
            var2.a("utf-8");
            var5.a(var2);
            return (T)var5;
         } catch (Throwable var4) {
            if (!al.b(var4)) {
               var4.printStackTrace();
            }
            break label29;
         }
      }

      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(m var0) {
      try {
         l var1 = new l();
         var1.a("utf-8");
         var0.a(var1);
         byte[] var4 = new byte[var1.a.position()];
         System.arraycopy(var1.a.array(), 0, var4, 0, var1.a.position());
         return var4;
      } catch (Throwable var3) {
         if (!al.b(var3)) {
            var3.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(Object var0) {
      try {
         e var1 = new e();
         var1.b();
         var1.a("utf-8");
         var1.c();
         var1.b("RqdServer");
         var1.c("sync");
         var1.a("detail", var0);
         return var1.a();
      } catch (Throwable var3) {
         if (!al.b(var3)) {
            var3.printStackTrace();
         }

         return null;
      }
   }
}

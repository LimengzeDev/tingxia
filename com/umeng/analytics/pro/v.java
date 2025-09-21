package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.analytics.vshelper.PageNameMonitor;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.Map.Entry;
import org.json.JSONArray;

public class v {
   private static final int c = 5;
   private static JSONArray d = new JSONArray();
   private static Object e = new Object();
   Stack<String> a;
   com.umeng.analytics.vshelper.a b;
   private final Map<String, Long> f = new HashMap<>();

   public v() {
      this.a = new Stack<>();
      this.b = PageNameMonitor.getInstance();
   }

   public static void a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ifnull 63
      // 04: new org/json/JSONObject
      // 07: astore 2
      // 08: aload 2
      // 09: invokespecial org/json/JSONObject.<init> ()V
      // 0c: getstatic com/umeng/analytics/pro/v.e Ljava/lang/Object;
      // 0f: astore 3
      // 10: aload 3
      // 11: monitorenter
      // 12: getstatic com/umeng/analytics/pro/v.d Lorg/json/JSONArray;
      // 15: invokevirtual org/json/JSONArray.toString ()Ljava/lang/String;
      // 18: astore 1
      // 19: new org/json/JSONArray
      // 1c: astore 4
      // 1e: aload 4
      // 20: invokespecial org/json/JSONArray.<init> ()V
      // 23: aload 4
      // 25: putstatic com/umeng/analytics/pro/v.d Lorg/json/JSONArray;
      // 28: aload 3
      // 29: monitorexit
      // 2a: aload 1
      // 2b: invokevirtual java/lang/String.length ()I
      // 2e: ifle 63
      // 31: new org/json/JSONArray
      // 34: astore 3
      // 35: aload 3
      // 36: aload 1
      // 37: invokespecial org/json/JSONArray.<init> (Ljava/lang/String;)V
      // 3a: aload 2
      // 3b: ldc "__a"
      // 3d: aload 3
      // 3e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 41: pop
      // 42: aload 2
      // 43: invokevirtual org/json/JSONObject.length ()I
      // 46: ifle 63
      // 49: aload 0
      // 4a: invokestatic com/umeng/analytics/pro/i.a (Landroid/content/Context;)Lcom/umeng/analytics/pro/i;
      // 4d: invokestatic com/umeng/analytics/pro/u.a ()Lcom/umeng/analytics/pro/u;
      // 50: invokevirtual com/umeng/analytics/pro/u.c ()Ljava/lang/String;
      // 53: aload 2
      // 54: getstatic com/umeng/analytics/pro/i$a.b Lcom/umeng/analytics/pro/i$a;
      // 57: invokevirtual com/umeng/analytics/pro/i.a (Ljava/lang/String;Lorg/json/JSONObject;Lcom/umeng/analytics/pro/i$a;)Z
      // 5a: pop
      // 5b: goto 63
      // 5e: astore 0
      // 5f: aload 3
      // 60: monitorexit
      // 61: aload 0
      // 62: athrow
      // 63: return
      // 64: astore 0
      // 65: goto 63
   }

   protected int a() {
      return 2;
   }

   public void a(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifne 79
      // 07: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 0a: ifeq 3e
      // 0d: aload 0
      // 0e: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 11: invokevirtual java/util/Stack.size ()I
      // 14: ifeq 3e
      // 17: aload 0
      // 18: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 1b: invokevirtual java/util/Stack.peek ()Ljava/lang/Object;
      // 1e: checkcast java/lang/String
      // 21: astore 2
      // 22: getstatic com/umeng/analytics/pro/j.F Ljava/lang/String;
      // 25: bipush 0
      // 26: ldc "\\|"
      // 28: bipush 1
      // 29: anewarray 60
      // 2c: dup
      // 2d: bipush 0
      // 2e: ldc "@"
      // 30: aastore
      // 31: bipush 1
      // 32: anewarray 60
      // 35: dup
      // 36: bipush 0
      // 37: aload 2
      // 38: aastore
      // 39: aconst_null
      // 3a: aconst_null
      // 3b: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
      // 3e: aload 0
      // 3f: getfield com/umeng/analytics/pro/v.b Lcom/umeng/analytics/vshelper/a;
      // 42: aload 1
      // 43: invokeinterface com/umeng/analytics/vshelper/a.customPageBegin (Ljava/lang/String;)V 2
      // 48: aload 0
      // 49: getfield com/umeng/analytics/pro/v.f Ljava/util/Map;
      // 4c: astore 2
      // 4d: aload 2
      // 4e: monitorenter
      // 4f: aload 0
      // 50: getfield com/umeng/analytics/pro/v.f Ljava/util/Map;
      // 53: aload 1
      // 54: invokestatic java/lang/System.currentTimeMillis ()J
      // 57: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5f: pop
      // 60: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 63: ifeq 6f
      // 66: aload 0
      // 67: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 6a: aload 1
      // 6b: invokevirtual java/util/Stack.push (Ljava/lang/Object;)Ljava/lang/Object;
      // 6e: pop
      // 6f: aload 2
      // 70: monitorexit
      // 71: goto 79
      // 74: astore 1
      // 75: aload 2
      // 76: monitorexit
      // 77: aload 1
      // 78: athrow
      // 79: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      Map var4 = this.f;
      synchronized (var4){} // $VF: monitorenter 

      String var3;
      label201: {
         Throwable var10000;
         label202: {
            Iterator var5;
            try {
               var5 = this.f.entrySet().iterator();
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label202;
            }

            var3 = null;
            long var1 = 0L;

            while (true) {
               try {
                  if (!var5.hasNext()) {
                     break;
                  }

                  Entry var6 = (Entry)var5.next();
                  if ((Long)var6.getValue() > var1) {
                     var1 = (Long)var6.getValue();
                     var3 = (String)var6.getKey();
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var28 = false;
                  break label202;
               }
            }

            label180:
            try {
               // $VF: monitorexit
               break label201;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var29 = false;
               break label180;
            }
         }

         while (true) {
            Throwable var27 = var10000;

            try {
               // $VF: monitorexit
               throw var27;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var30 = false;
               continue;
            }
         }
      }

      if (var3 != null) {
         this.b(var3);
      }
   }

   public void b(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 004: ifne 139
      // 007: aload 0
      // 008: getfield com/umeng/analytics/pro/v.f Ljava/util/Map;
      // 00b: aload 1
      // 00c: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 011: ifeq 10d
      // 014: aload 0
      // 015: getfield com/umeng/analytics/pro/v.f Ljava/util/Map;
      // 018: astore 6
      // 01a: aload 6
      // 01c: monitorenter
      // 01d: aload 0
      // 01e: getfield com/umeng/analytics/pro/v.f Ljava/util/Map;
      // 021: aload 1
      // 022: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 027: checkcast java/lang/Long
      // 02a: astore 7
      // 02c: aload 6
      // 02e: monitorexit
      // 02f: aload 7
      // 031: ifnonnull 035
      // 034: return
      // 035: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 038: ifeq 05b
      // 03b: aload 0
      // 03c: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 03f: invokevirtual java/util/Stack.size ()I
      // 042: ifle 05b
      // 045: aload 1
      // 046: aload 0
      // 047: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 04a: invokevirtual java/util/Stack.peek ()Ljava/lang/Object;
      // 04d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 050: ifeq 05b
      // 053: aload 0
      // 054: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 057: invokevirtual java/util/Stack.pop ()Ljava/lang/Object;
      // 05a: pop
      // 05b: invokestatic java/lang/System.currentTimeMillis ()J
      // 05e: lstore 2
      // 05f: aload 7
      // 061: invokevirtual java/lang/Long.longValue ()J
      // 064: lstore 4
      // 066: getstatic com/umeng/analytics/pro/v.e Ljava/lang/Object;
      // 069: astore 6
      // 06b: aload 6
      // 06d: monitorenter
      // 06e: new org/json/JSONObject
      // 071: astore 8
      // 073: aload 8
      // 075: invokespecial org/json/JSONObject.<init> ()V
      // 078: aload 8
      // 07a: ldc "page_name"
      // 07c: aload 1
      // 07d: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 080: pop
      // 081: aload 8
      // 083: ldc "duration"
      // 085: lload 2
      // 086: lload 4
      // 088: lsub
      // 089: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 08c: pop
      // 08d: aload 8
      // 08f: ldc "page_start"
      // 091: aload 7
      // 093: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 096: pop
      // 097: aload 8
      // 099: ldc "type"
      // 09b: aload 0
      // 09c: invokevirtual com/umeng/analytics/pro/v.a ()I
      // 09f: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 0a2: pop
      // 0a3: getstatic com/umeng/analytics/pro/v.d Lorg/json/JSONArray;
      // 0a6: aload 8
      // 0a8: invokevirtual org/json/JSONArray.put (Ljava/lang/Object;)Lorg/json/JSONArray;
      // 0ab: pop
      // 0ac: getstatic com/umeng/analytics/pro/v.d Lorg/json/JSONArray;
      // 0af: invokevirtual org/json/JSONArray.length ()I
      // 0b2: bipush 5
      // 0b3: if_icmplt 0cf
      // 0b6: aconst_null
      // 0b7: invokestatic com/umeng/commonsdk/service/UMGlobalContext.getAppContext (Landroid/content/Context;)Landroid/content/Context;
      // 0ba: astore 7
      // 0bc: aload 7
      // 0be: ifnull 0cf
      // 0c1: aload 7
      // 0c3: sipush 4099
      // 0c6: aload 7
      // 0c8: invokestatic com/umeng/analytics/CoreProtocol.getInstance (Landroid/content/Context;)Lcom/umeng/analytics/CoreProtocol;
      // 0cb: aconst_null
      // 0cc: invokestatic com/umeng/commonsdk/framework/UMWorkDispatch.sendEvent (Landroid/content/Context;ILcom/umeng/commonsdk/framework/UMLogDataProtocol;Ljava/lang/Object;)V
      // 0cf: aload 6
      // 0d1: monitorexit
      // 0d2: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 0d5: ifeq 139
      // 0d8: aload 0
      // 0d9: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 0dc: invokevirtual java/util/Stack.size ()I
      // 0df: ifeq 139
      // 0e2: getstatic com/umeng/analytics/pro/j.E Ljava/lang/String;
      // 0e5: bipush 0
      // 0e6: ldc "\\|"
      // 0e8: bipush 1
      // 0e9: anewarray 60
      // 0ec: dup
      // 0ed: bipush 0
      // 0ee: ldc "@"
      // 0f0: aastore
      // 0f1: bipush 1
      // 0f2: anewarray 60
      // 0f5: dup
      // 0f6: bipush 0
      // 0f7: aload 1
      // 0f8: aastore
      // 0f9: aconst_null
      // 0fa: aconst_null
      // 0fb: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
      // 0fe: goto 139
      // 101: astore 1
      // 102: aload 6
      // 104: monitorexit
      // 105: aload 1
      // 106: athrow
      // 107: astore 1
      // 108: aload 6
      // 10a: monitorexit
      // 10b: aload 1
      // 10c: athrow
      // 10d: invokestatic com/umeng/commonsdk/UMConfigure.isDebugLog ()Z
      // 110: ifeq 139
      // 113: aload 0
      // 114: getfield com/umeng/analytics/pro/v.a Ljava/util/Stack;
      // 117: invokevirtual java/util/Stack.size ()I
      // 11a: ifne 139
      // 11d: getstatic com/umeng/analytics/pro/j.G Ljava/lang/String;
      // 120: bipush 0
      // 121: ldc "\\|"
      // 123: bipush 1
      // 124: anewarray 60
      // 127: dup
      // 128: bipush 0
      // 129: ldc "@"
      // 12b: aastore
      // 12c: bipush 1
      // 12d: anewarray 60
      // 130: dup
      // 131: bipush 0
      // 132: aload 1
      // 133: aastore
      // 134: aconst_null
      // 135: aconst_null
      // 136: invokestatic com/umeng/commonsdk/debug/UMLog.aq (Ljava/lang/String;ILjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V
      // 139: return
      // 13a: astore 7
      // 13c: goto 0cf
   }
}

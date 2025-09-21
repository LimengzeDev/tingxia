package com.umeng.commonsdk.statistics;

import java.util.HashMap;
import java.util.Map;

public class TagHelper {
   private static Object lock = new Object();
   private static Map<String, String> moduleTags = new HashMap<>();

   public static void deleteModuleTag(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/statistics/TagHelper.lock Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 09: aload 0
      // 0a: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0f: ifeq 1c
      // 12: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 15: aload 0
      // 16: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1b: pop
      // 1c: aload 1
      // 1d: monitorexit
      // 1e: return
      // 1f: astore 0
      // 20: aload 1
      // 21: monitorexit
      // 22: aload 0
      // 23: athrow
      // 24: astore 0
      // 25: goto 1c
   }

   public static Map<String, String> getModuleTags() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/HashMap
      // 03: dup
      // 04: invokespecial java/util/HashMap.<init> ()V
      // 07: astore 1
      // 08: getstatic com/umeng/commonsdk/statistics/TagHelper.lock Ljava/lang/Object;
      // 0b: astore 0
      // 0c: aload 0
      // 0d: monitorenter
      // 0e: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 11: invokeinterface java/util/Map.size ()I 1
      // 16: ifle 56
      // 19: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 1c: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 21: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 26: astore 3
      // 27: aload 3
      // 28: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d: ifeq 56
      // 30: aload 3
      // 31: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 36: checkcast java/util/Map$Entry
      // 39: astore 2
      // 3a: aload 1
      // 3b: aload 2
      // 3c: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 41: checkcast java/lang/String
      // 44: aload 2
      // 45: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 4a: checkcast java/lang/String
      // 4d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 52: pop
      // 53: goto 27
      // 56: aload 0
      // 57: monitorexit
      // 58: aload 1
      // 59: areturn
      // 5a: astore 1
      // 5b: aload 0
      // 5c: monitorexit
      // 5d: aload 1
      // 5e: athrow
      // 5f: astore 2
      // 60: goto 56
   }

   public static void setModuleTag(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/statistics/TagHelper.lock Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 09: invokeinterface java/util/Map.size ()I 1
      // 0e: bipush 30
      // 10: if_icmplt 1e
      // 13: ldc "UMLog"
      // 15: ldc "传入key-value键值对个数已达30个，setModuleTag调用无效。"
      // 17: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;)I
      // 1a: pop
      // 1b: aload 2
      // 1c: monitorexit
      // 1d: return
      // 1e: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 21: aload 0
      // 22: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 27: ifne 35
      // 2a: getstatic com/umeng/commonsdk/statistics/TagHelper.moduleTags Ljava/util/Map;
      // 2d: aload 0
      // 2e: aload 1
      // 2f: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 34: pop
      // 35: aload 2
      // 36: monitorexit
      // 37: return
      // 38: astore 0
      // 39: aload 2
      // 3a: monitorexit
      // 3b: aload 0
      // 3c: athrow
      // 3d: astore 0
      // 3e: goto 35
   }
}

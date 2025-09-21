package io.objectbox.internal;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nonnull;

public class ReflectionCache {
   private static final ReflectionCache instance = new ReflectionCache();
   private final Map<Class<?>, Map<String, Field>> fields = new HashMap<>();

   public static ReflectionCache getInstance() {
      return instance;
   }

   @Nonnull
   public Field getField(Class<?> param1, String param2) {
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
      // 03: getfield io/objectbox/internal/ReflectionCache.fields Ljava/util/Map;
      // 06: aload 1
      // 07: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0c: checkcast java/util/Map
      // 0f: astore 4
      // 11: aload 4
      // 13: astore 3
      // 14: aload 4
      // 16: ifnonnull 2d
      // 19: new java/util/HashMap
      // 1c: astore 3
      // 1d: aload 3
      // 1e: invokespecial java/util/HashMap.<init> ()V
      // 21: aload 0
      // 22: getfield io/objectbox/internal/ReflectionCache.fields Ljava/util/Map;
      // 25: aload 1
      // 26: aload 3
      // 27: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 2c: pop
      // 2d: aload 3
      // 2e: aload 2
      // 2f: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 34: checkcast java/lang/reflect/Field
      // 37: astore 5
      // 39: aload 5
      // 3b: astore 4
      // 3d: aload 5
      // 3f: ifnonnull 68
      // 42: aload 1
      // 43: aload 2
      // 44: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 47: astore 4
      // 49: aload 4
      // 4b: bipush 1
      // 4c: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 4f: aload 3
      // 50: aload 2
      // 51: aload 4
      // 53: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 58: pop
      // 59: goto 68
      // 5c: astore 1
      // 5d: new java/lang/IllegalStateException
      // 60: astore 2
      // 61: aload 2
      // 62: aload 1
      // 63: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/Throwable;)V
      // 66: aload 2
      // 67: athrow
      // 68: aload 0
      // 69: monitorexit
      // 6a: aload 4
      // 6c: areturn
      // 6d: astore 1
      // 6e: aload 0
      // 6f: monitorexit
      // 70: aload 1
      // 71: athrow
   }
}

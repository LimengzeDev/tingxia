package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.util.FieldInfo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Map;

public abstract class FieldDeserializer {
   protected BeanContext beanContext;
   protected final Class<?> clazz;
   public final FieldInfo fieldInfo;

   public FieldDeserializer(Class<?> var1, FieldInfo var2) {
      this.clazz = var1;
      this.fieldInfo = var2;
   }

   private static boolean degradeValueAssignment(Field var0, Method var1, Object var2, Object var3) throws InvocationTargetException, IllegalAccessException {
      if (setFieldValue(var0, var2, var3)) {
         return true;
      } else {
         try {
            Class var4 = var2.getClass();
            StringBuilder var6 = new StringBuilder();
            var6.append("set");
            var6.append(var1.getName().substring(3));
            var4.getDeclaredMethod(var6.toString(), var1.getReturnType()).invoke(var2, var3);
            return true;
         } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException var5) {
            return false;
         }
      }
   }

   private static boolean setFieldValue(Field var0, Object var1, Object var2) throws IllegalAccessException {
      if (var0 != null && !Modifier.isFinal(var0.getModifiers())) {
         var0.set(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public int getFastMatchToken() {
      return 0;
   }

   public Class<?> getOwnerClass() {
      return this.clazz;
   }

   public abstract void parseField(DefaultJSONParser var1, Object var2, Type var3, Map<String, Object> var4);

   public void setValue(Object var1, int var2) {
      this.setValue(var1, Integer.valueOf(var2));
   }

   public void setValue(Object var1, long var2) {
      this.setValue(var1, Long.valueOf(var2));
   }

   public void setValue(Object param1, Object param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ifnonnull 012
      // 004: aload 0
      // 005: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 008: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 00b: invokevirtual java/lang/Class.isPrimitive ()Z
      // 00e: ifeq 012
      // 011: return
      // 012: aload 2
      // 013: astore 4
      // 015: aload 0
      // 016: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 019: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 01c: ldc java/lang/String
      // 01e: if_acmpne 049
      // 021: aload 2
      // 022: astore 4
      // 024: aload 0
      // 025: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 028: getfield com/alibaba/fastjson/util/FieldInfo.format Ljava/lang/String;
      // 02b: ifnull 049
      // 02e: aload 2
      // 02f: astore 4
      // 031: aload 0
      // 032: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 035: getfield com/alibaba/fastjson/util/FieldInfo.format Ljava/lang/String;
      // 038: ldc "trim"
      // 03a: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 03d: ifeq 049
      // 040: aload 2
      // 041: checkcast java/lang/String
      // 044: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 047: astore 4
      // 049: aload 0
      // 04a: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 04d: getfield com/alibaba/fastjson/util/FieldInfo.method Ljava/lang/reflect/Method;
      // 050: astore 2
      // 051: aload 2
      // 052: ifnull 2ce
      // 055: aload 0
      // 056: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 059: getfield com/alibaba/fastjson/util/FieldInfo.getOnly Z
      // 05c: ifeq 2bc
      // 05f: aload 0
      // 060: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 063: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 066: ldc java/util/concurrent/atomic/AtomicInteger
      // 068: if_acmpne 0a0
      // 06b: aload 2
      // 06c: aload 1
      // 06d: bipush 0
      // 06e: anewarray 4
      // 071: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 074: checkcast java/util/concurrent/atomic/AtomicInteger
      // 077: astore 5
      // 079: aload 5
      // 07b: ifnull 08e
      // 07e: aload 5
      // 080: aload 4
      // 082: checkcast java/util/concurrent/atomic/AtomicInteger
      // 085: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 088: invokevirtual java/util/concurrent/atomic/AtomicInteger.set (I)V
      // 08b: goto 3ef
      // 08e: aload 0
      // 08f: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 092: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 095: aload 2
      // 096: aload 1
      // 097: aload 4
      // 099: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 09c: pop
      // 09d: goto 3ef
      // 0a0: aload 0
      // 0a1: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 0a4: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 0a7: ldc java/util/concurrent/atomic/AtomicLong
      // 0a9: if_acmpne 0e1
      // 0ac: aload 2
      // 0ad: aload 1
      // 0ae: bipush 0
      // 0af: anewarray 4
      // 0b2: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0b5: checkcast java/util/concurrent/atomic/AtomicLong
      // 0b8: astore 5
      // 0ba: aload 5
      // 0bc: ifnull 0cf
      // 0bf: aload 5
      // 0c1: aload 4
      // 0c3: checkcast java/util/concurrent/atomic/AtomicLong
      // 0c6: invokevirtual java/util/concurrent/atomic/AtomicLong.get ()J
      // 0c9: invokevirtual java/util/concurrent/atomic/AtomicLong.set (J)V
      // 0cc: goto 3ef
      // 0cf: aload 0
      // 0d0: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 0d3: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 0d6: aload 2
      // 0d7: aload 1
      // 0d8: aload 4
      // 0da: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0dd: pop
      // 0de: goto 3ef
      // 0e1: aload 0
      // 0e2: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 0e5: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 0e8: ldc java/util/concurrent/atomic/AtomicBoolean
      // 0ea: if_acmpne 122
      // 0ed: aload 2
      // 0ee: aload 1
      // 0ef: bipush 0
      // 0f0: anewarray 4
      // 0f3: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0f6: checkcast java/util/concurrent/atomic/AtomicBoolean
      // 0f9: astore 5
      // 0fb: aload 5
      // 0fd: ifnull 110
      // 100: aload 5
      // 102: aload 4
      // 104: checkcast java/util/concurrent/atomic/AtomicBoolean
      // 107: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 10a: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 10d: goto 3ef
      // 110: aload 0
      // 111: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 114: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 117: aload 2
      // 118: aload 1
      // 119: aload 4
      // 11b: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 11e: pop
      // 11f: goto 3ef
      // 122: ldc java/util/Map
      // 124: aload 2
      // 125: invokevirtual java/lang/reflect/Method.getReturnType ()Ljava/lang/Class;
      // 128: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 12b: istore 3
      // 12c: iload 3
      // 12d: ifeq 1e8
      // 130: aload 2
      // 131: aload 1
      // 132: bipush 0
      // 133: anewarray 4
      // 136: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 139: checkcast java/util/Map
      // 13c: astore 6
      // 13e: aload 6
      // 140: ifnull 1bf
      // 143: aload 6
      // 145: invokestatic java/util/Collections.emptyMap ()Ljava/util/Map;
      // 148: if_acmpne 14c
      // 14b: return
      // 14c: aload 6
      // 14e: invokeinterface java/util/Map.isEmpty ()Z 1
      // 153: ifeq 164
      // 156: aload 4
      // 158: checkcast java/util/Map
      // 15b: invokeinterface java/util/Map.isEmpty ()Z 1
      // 160: ifeq 164
      // 163: return
      // 164: aload 6
      // 166: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 169: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 16c: astore 5
      // 16e: aload 5
      // 170: ldc "java.util.ImmutableCollections$Map1"
      // 172: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 175: ifne 1be
      // 178: aload 5
      // 17a: ldc "java.util.ImmutableCollections$MapN"
      // 17c: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 17f: ifne 1be
      // 182: aload 5
      // 184: ldc "java.util.Collections$Unmodifiable"
      // 186: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 189: ifeq 18f
      // 18c: goto 1be
      // 18f: aload 6
      // 191: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 194: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 197: ldc "kotlin.collections.EmptyMap"
      // 199: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 19c: ifeq 1af
      // 19f: aload 0
      // 1a0: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 1a3: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 1a6: aload 2
      // 1a7: aload 1
      // 1a8: aload 4
      // 1aa: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1ad: pop
      // 1ae: return
      // 1af: aload 6
      // 1b1: aload 4
      // 1b3: checkcast java/util/Map
      // 1b6: invokeinterface java/util/Map.putAll (Ljava/util/Map;)V 2
      // 1bb: goto 3ef
      // 1be: return
      // 1bf: aload 4
      // 1c1: ifnull 3ef
      // 1c4: aload 0
      // 1c5: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 1c8: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 1cb: aload 2
      // 1cc: aload 1
      // 1cd: aload 4
      // 1cf: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1d2: pop
      // 1d3: goto 3ef
      // 1d6: astore 5
      // 1d8: aload 0
      // 1d9: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 1dc: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 1df: aload 2
      // 1e0: aload 1
      // 1e1: aload 4
      // 1e3: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1e6: pop
      // 1e7: return
      // 1e8: aload 2
      // 1e9: aload 1
      // 1ea: bipush 0
      // 1eb: anewarray 4
      // 1ee: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1f1: checkcast java/util/Collection
      // 1f4: astore 5
      // 1f6: aload 5
      // 1f8: ifnull 28e
      // 1fb: aload 4
      // 1fd: ifnull 28e
      // 200: aload 5
      // 202: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 205: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 208: astore 6
      // 20a: aload 5
      // 20c: invokestatic java/util/Collections.emptySet ()Ljava/util/Set;
      // 20f: if_acmpeq 28d
      // 212: aload 5
      // 214: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 217: if_acmpeq 28d
      // 21a: aload 6
      // 21c: ldc "java.util.ImmutableCollections$ListN"
      // 21e: if_acmpeq 28d
      // 221: aload 6
      // 223: ldc "java.util.ImmutableCollections$List12"
      // 225: if_acmpeq 28d
      // 228: aload 6
      // 22a: ldc "java.util.Collections$Unmodifiable"
      // 22c: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 22f: ifeq 235
      // 232: goto 28d
      // 235: aload 5
      // 237: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 23c: ifne 249
      // 23f: aload 5
      // 241: invokeinterface java/util/Collection.clear ()V 1
      // 246: goto 257
      // 249: aload 4
      // 24b: checkcast java/util/Collection
      // 24e: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 253: ifeq 257
      // 256: return
      // 257: aload 6
      // 259: ldc "kotlin.collections.EmptyList"
      // 25b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 25e: ifne 27e
      // 261: aload 6
      // 263: ldc "kotlin.collections.EmptySet"
      // 265: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 268: ifeq 26e
      // 26b: goto 27e
      // 26e: aload 5
      // 270: aload 4
      // 272: checkcast java/util/Collection
      // 275: invokeinterface java/util/Collection.addAll (Ljava/util/Collection;)Z 2
      // 27a: pop
      // 27b: goto 3ef
      // 27e: aload 0
      // 27f: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 282: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 285: aload 2
      // 286: aload 1
      // 287: aload 4
      // 289: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 28c: pop
      // 28d: return
      // 28e: aload 5
      // 290: ifnonnull 3ef
      // 293: aload 4
      // 295: ifnull 3ef
      // 298: aload 0
      // 299: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 29c: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 29f: aload 2
      // 2a0: aload 1
      // 2a1: aload 4
      // 2a3: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 2a6: pop
      // 2a7: goto 3ef
      // 2aa: astore 5
      // 2ac: aload 0
      // 2ad: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 2b0: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 2b3: aload 2
      // 2b4: aload 1
      // 2b5: aload 4
      // 2b7: invokestatic com/alibaba/fastjson/parser/deserializer/FieldDeserializer.degradeValueAssignment (Ljava/lang/reflect/Field;Ljava/lang/reflect/Method;Ljava/lang/Object;Ljava/lang/Object;)Z
      // 2ba: pop
      // 2bb: return
      // 2bc: aload 2
      // 2bd: aload 1
      // 2be: bipush 1
      // 2bf: anewarray 4
      // 2c2: dup
      // 2c3: bipush 0
      // 2c4: aload 4
      // 2c6: aastore
      // 2c7: invokevirtual java/lang/reflect/Method.invoke (Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2ca: pop
      // 2cb: goto 3ef
      // 2ce: aload 0
      // 2cf: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 2d2: getfield com/alibaba/fastjson/util/FieldInfo.field Ljava/lang/reflect/Field;
      // 2d5: astore 2
      // 2d6: aload 0
      // 2d7: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 2da: getfield com/alibaba/fastjson/util/FieldInfo.getOnly Z
      // 2dd: ifeq 3e4
      // 2e0: aload 0
      // 2e1: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 2e4: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 2e7: ldc java/util/concurrent/atomic/AtomicInteger
      // 2e9: if_acmpne 308
      // 2ec: aload 2
      // 2ed: aload 1
      // 2ee: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 2f1: checkcast java/util/concurrent/atomic/AtomicInteger
      // 2f4: astore 1
      // 2f5: aload 1
      // 2f6: ifnull 3ef
      // 2f9: aload 1
      // 2fa: aload 4
      // 2fc: checkcast java/util/concurrent/atomic/AtomicInteger
      // 2ff: invokevirtual java/util/concurrent/atomic/AtomicInteger.get ()I
      // 302: invokevirtual java/util/concurrent/atomic/AtomicInteger.set (I)V
      // 305: goto 3ef
      // 308: aload 0
      // 309: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 30c: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 30f: ldc java/util/concurrent/atomic/AtomicLong
      // 311: if_acmpne 330
      // 314: aload 2
      // 315: aload 1
      // 316: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 319: checkcast java/util/concurrent/atomic/AtomicLong
      // 31c: astore 1
      // 31d: aload 1
      // 31e: ifnull 3ef
      // 321: aload 1
      // 322: aload 4
      // 324: checkcast java/util/concurrent/atomic/AtomicLong
      // 327: invokevirtual java/util/concurrent/atomic/AtomicLong.get ()J
      // 32a: invokevirtual java/util/concurrent/atomic/AtomicLong.set (J)V
      // 32d: goto 3ef
      // 330: aload 0
      // 331: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 334: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 337: ldc java/util/concurrent/atomic/AtomicBoolean
      // 339: if_acmpne 358
      // 33c: aload 2
      // 33d: aload 1
      // 33e: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 341: checkcast java/util/concurrent/atomic/AtomicBoolean
      // 344: astore 1
      // 345: aload 1
      // 346: ifnull 3ef
      // 349: aload 1
      // 34a: aload 4
      // 34c: checkcast java/util/concurrent/atomic/AtomicBoolean
      // 34f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 352: invokevirtual java/util/concurrent/atomic/AtomicBoolean.set (Z)V
      // 355: goto 3ef
      // 358: ldc java/util/Map
      // 35a: aload 0
      // 35b: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 35e: getfield com/alibaba/fastjson/util/FieldInfo.fieldClass Ljava/lang/Class;
      // 361: invokevirtual java/lang/Class.isAssignableFrom (Ljava/lang/Class;)Z
      // 364: ifeq 39c
      // 367: aload 2
      // 368: aload 1
      // 369: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 36c: checkcast java/util/Map
      // 36f: astore 1
      // 370: aload 1
      // 371: ifnull 3ef
      // 374: aload 1
      // 375: invokestatic java/util/Collections.emptyMap ()Ljava/util/Map;
      // 378: if_acmpeq 39b
      // 37b: aload 1
      // 37c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 37f: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 382: ldc "java.util.Collections$Unmodifiable"
      // 384: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 387: ifeq 38d
      // 38a: goto 39b
      // 38d: aload 1
      // 38e: aload 4
      // 390: checkcast java/util/Map
      // 393: invokeinterface java/util/Map.putAll (Ljava/util/Map;)V 2
      // 398: goto 3ef
      // 39b: return
      // 39c: aload 2
      // 39d: aload 1
      // 39e: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3a1: checkcast java/util/Collection
      // 3a4: astore 1
      // 3a5: aload 1
      // 3a6: ifnull 3ef
      // 3a9: aload 4
      // 3ab: ifnull 3ef
      // 3ae: aload 1
      // 3af: invokestatic java/util/Collections.emptySet ()Ljava/util/Set;
      // 3b2: if_acmpeq 3e3
      // 3b5: aload 1
      // 3b6: invokestatic java/util/Collections.emptyList ()Ljava/util/List;
      // 3b9: if_acmpeq 3e3
      // 3bc: aload 1
      // 3bd: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 3c0: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 3c3: ldc "java.util.Collections$Unmodifiable"
      // 3c5: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 3c8: ifeq 3ce
      // 3cb: goto 3e3
      // 3ce: aload 1
      // 3cf: invokeinterface java/util/Collection.clear ()V 1
      // 3d4: aload 1
      // 3d5: aload 4
      // 3d7: checkcast java/util/Collection
      // 3da: invokeinterface java/util/Collection.addAll (Ljava/util/Collection;)Z 2
      // 3df: pop
      // 3e0: goto 3ef
      // 3e3: return
      // 3e4: aload 2
      // 3e5: ifnull 3ef
      // 3e8: aload 2
      // 3e9: aload 1
      // 3ea: aload 4
      // 3ec: invokevirtual java/lang/reflect/Field.set (Ljava/lang/Object;Ljava/lang/Object;)V
      // 3ef: return
      // 3f0: astore 2
      // 3f1: new java/lang/StringBuilder
      // 3f4: dup
      // 3f5: invokespecial java/lang/StringBuilder.<init> ()V
      // 3f8: astore 1
      // 3f9: aload 1
      // 3fa: ldc "set property error, "
      // 3fc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3ff: pop
      // 400: aload 1
      // 401: aload 0
      // 402: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.clazz Ljava/lang/Class;
      // 405: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 408: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 40b: pop
      // 40c: aload 1
      // 40d: ldc "#"
      // 40f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 412: pop
      // 413: aload 1
      // 414: aload 0
      // 415: getfield com/alibaba/fastjson/parser/deserializer/FieldDeserializer.fieldInfo Lcom/alibaba/fastjson/util/FieldInfo;
      // 418: getfield com/alibaba/fastjson/util/FieldInfo.name Ljava/lang/String;
      // 41b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 41e: pop
      // 41f: new com/alibaba/fastjson/JSONException
      // 422: dup
      // 423: aload 1
      // 424: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 427: aload 2
      // 428: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 42b: athrow
   }

   public void setValue(Object var1, String var2) {
      this.setValue(var1, (Object)var2);
   }

   public void setValue(Object var1, boolean var2) {
      this.setValue(var1, Boolean.valueOf(var2));
   }

   public void setWrappedValue(String var1, Object var2) {
      throw new JSONException("TODO");
   }
}

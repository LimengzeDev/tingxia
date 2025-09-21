package com.alibaba.fastjson.util;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public class ASMUtils {
   public static final boolean IS_ANDROID;
   public static final String JAVA_VM_NAME;

   static {
      String var0 = System.getProperty("java.vm.name");
      JAVA_VM_NAME = var0;
      IS_ANDROID = isAndroid(var0);
   }

   public static boolean checkName(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         char var2 = var0.charAt(var1);
         if (var2 < 1 || var2 > 127 || var2 == '.') {
            return false;
         }
      }

      return true;
   }

   public static String desc(Class<?> var0) {
      if (var0.isPrimitive()) {
         return getPrimitiveLetter(var0);
      } else if (var0.isArray()) {
         StringBuilder var2 = new StringBuilder();
         var2.append("[");
         var2.append(desc(var0.getComponentType()));
         return var2.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("L");
         var1.append(type(var0));
         var1.append(";");
         return var1.toString();
      }
   }

   public static String desc(Method var0) {
      Class[] var3 = var0.getParameterTypes();
      StringBuilder var2 = new StringBuilder(var3.length + 1 << 4);
      var2.append('(');

      for (int var1 = 0; var1 < var3.length; var1++) {
         var2.append(desc(var3[var1]));
      }

      var2.append(')');
      var2.append(desc(var0.getReturnType()));
      return var2.toString();
   }

   public static Type getMethodType(Class<?> var0, String var1) {
      try {
         return var0.getMethod(var1).getGenericReturnType();
      } catch (Exception var2) {
         return null;
      }
   }

   public static String getPrimitiveLetter(Class<?> var0) {
      if (int.class == var0) {
         return "I";
      } else if (void.class == var0) {
         return "V";
      } else if (boolean.class == var0) {
         return "Z";
      } else if (char.class == var0) {
         return "C";
      } else if (byte.class == var0) {
         return "B";
      } else if (short.class == var0) {
         return "S";
      } else if (float.class == var0) {
         return "F";
      } else if (long.class == var0) {
         return "J";
      } else if (double.class == var0) {
         return "D";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Type: ");
         var1.append(var0.getCanonicalName());
         var1.append(" is not a primitive type");
         throw new IllegalStateException(var1.toString());
      }
   }

   public static boolean isAndroid(String var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         var0 = var0.toLowerCase();
         if (var0.contains("dalvik") || var0.contains("lemur")) {
            var1 = true;
         }

         return var1;
      }
   }

   public static String[] lookupParameterNames(AccessibleObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/alibaba/fastjson/util/ASMUtils.IS_ANDROID Z
      // 003: ifeq 00b
      // 006: bipush 0
      // 007: anewarray 33
      // 00a: areturn
      // 00b: aload 0
      // 00c: instanceof java/lang/reflect/Method
      // 00f: ifeq 030
      // 012: aload 0
      // 013: checkcast java/lang/reflect/Method
      // 016: astore 0
      // 017: aload 0
      // 018: invokevirtual java/lang/reflect/Method.getParameterTypes ()[Ljava/lang/Class;
      // 01b: astore 3
      // 01c: aload 0
      // 01d: invokevirtual java/lang/reflect/Method.getName ()Ljava/lang/String;
      // 020: astore 4
      // 022: aload 0
      // 023: invokevirtual java/lang/reflect/Method.getDeclaringClass ()Ljava/lang/Class;
      // 026: astore 5
      // 028: aload 0
      // 029: invokestatic com/alibaba/fastjson/util/TypeUtils.getParameterAnnotations (Ljava/lang/reflect/Method;)[[Ljava/lang/annotation/Annotation;
      // 02c: astore 0
      // 02d: goto 049
      // 030: aload 0
      // 031: checkcast java/lang/reflect/Constructor
      // 034: astore 0
      // 035: aload 0
      // 036: invokevirtual java/lang/reflect/Constructor.getParameterTypes ()[Ljava/lang/Class;
      // 039: astore 3
      // 03a: aload 0
      // 03b: invokevirtual java/lang/reflect/Constructor.getDeclaringClass ()Ljava/lang/Class;
      // 03e: astore 5
      // 040: aload 0
      // 041: invokestatic com/alibaba/fastjson/util/TypeUtils.getParameterAnnotations (Ljava/lang/reflect/Constructor;)[[Ljava/lang/annotation/Annotation;
      // 044: astore 0
      // 045: ldc "<init>"
      // 047: astore 4
      // 049: aload 3
      // 04a: arraylength
      // 04b: ifne 053
      // 04e: bipush 0
      // 04f: anewarray 33
      // 052: areturn
      // 053: aload 5
      // 055: invokevirtual java/lang/Class.getClassLoader ()Ljava/lang/ClassLoader;
      // 058: astore 7
      // 05a: aload 7
      // 05c: astore 6
      // 05e: aload 7
      // 060: ifnonnull 068
      // 063: invokestatic java/lang/ClassLoader.getSystemClassLoader ()Ljava/lang/ClassLoader;
      // 066: astore 6
      // 068: aload 5
      // 06a: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 06d: astore 7
      // 06f: new java/lang/StringBuilder
      // 072: dup
      // 073: invokespecial java/lang/StringBuilder.<init> ()V
      // 076: astore 5
      // 078: aload 5
      // 07a: aload 7
      // 07c: bipush 46
      // 07e: bipush 47
      // 080: invokevirtual java/lang/String.replace (CC)Ljava/lang/String;
      // 083: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 086: pop
      // 087: aload 5
      // 089: ldc ".class"
      // 08b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08e: pop
      // 08f: aload 6
      // 091: aload 5
      // 093: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 096: invokevirtual java/lang/ClassLoader.getResourceAsStream (Ljava/lang/String;)Ljava/io/InputStream;
      // 099: astore 5
      // 09b: aload 5
      // 09d: ifnonnull 0a5
      // 0a0: bipush 0
      // 0a1: anewarray 33
      // 0a4: areturn
      // 0a5: new com/alibaba/fastjson/asm/ClassReader
      // 0a8: astore 7
      // 0aa: aload 7
      // 0ac: aload 5
      // 0ae: bipush 0
      // 0af: invokespecial com/alibaba/fastjson/asm/ClassReader.<init> (Ljava/io/InputStream;Z)V
      // 0b2: new com/alibaba/fastjson/asm/TypeCollector
      // 0b5: astore 6
      // 0b7: aload 6
      // 0b9: aload 4
      // 0bb: aload 3
      // 0bc: invokespecial com/alibaba/fastjson/asm/TypeCollector.<init> (Ljava/lang/String;[Ljava/lang/Class;)V
      // 0bf: aload 7
      // 0c1: aload 6
      // 0c3: invokevirtual com/alibaba/fastjson/asm/ClassReader.accept (Lcom/alibaba/fastjson/asm/TypeCollector;)V
      // 0c6: aload 6
      // 0c8: invokevirtual com/alibaba/fastjson/asm/TypeCollector.getParameterNamesForMethod ()[Ljava/lang/String;
      // 0cb: astore 4
      // 0cd: bipush 0
      // 0ce: istore 1
      // 0cf: iload 1
      // 0d0: aload 4
      // 0d2: arraylength
      // 0d3: if_icmpge 11b
      // 0d6: aload 0
      // 0d7: iload 1
      // 0d8: aaload
      // 0d9: astore 3
      // 0da: aload 3
      // 0db: ifnull 115
      // 0de: bipush 0
      // 0df: istore 2
      // 0e0: iload 2
      // 0e1: aload 3
      // 0e2: arraylength
      // 0e3: if_icmpge 115
      // 0e6: aload 3
      // 0e7: iload 2
      // 0e8: aaload
      // 0e9: instanceof com/alibaba/fastjson/annotation/JSONField
      // 0ec: ifeq 10f
      // 0ef: aload 3
      // 0f0: iload 2
      // 0f1: aaload
      // 0f2: checkcast com/alibaba/fastjson/annotation/JSONField
      // 0f5: invokeinterface com/alibaba/fastjson/annotation/JSONField.name ()Ljava/lang/String; 1
      // 0fa: astore 6
      // 0fc: aload 6
      // 0fe: ifnull 10f
      // 101: aload 6
      // 103: invokevirtual java/lang/String.length ()I
      // 106: ifle 10f
      // 109: aload 4
      // 10b: iload 1
      // 10c: aload 6
      // 10e: aastore
      // 10f: iinc 2 1
      // 112: goto 0e0
      // 115: iinc 1 1
      // 118: goto 0cf
      // 11b: aload 5
      // 11d: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 120: aload 4
      // 122: areturn
      // 123: astore 0
      // 124: goto 132
      // 127: astore 0
      // 128: aload 5
      // 12a: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 12d: bipush 0
      // 12e: anewarray 33
      // 131: areturn
      // 132: aload 5
      // 134: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 137: aload 0
      // 138: athrow
   }

   public static String type(Class<?> var0) {
      if (var0.isArray()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("[");
         var1.append(desc(var0.getComponentType()));
         return var1.toString();
      } else {
         return !var0.isPrimitive() ? var0.getName().replace('.', '/') : getPrimitiveLetter(var0);
      }
   }
}

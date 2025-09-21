package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class ClobSerializer implements ObjectSerializer {
   public static final ClobSerializer instance = new ClobSerializer();

   @Override
   public void write(JSONSerializer param1, Object param2, Object param3, Type param4, int param5) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 2
      // 01: ifnonnull 09
      // 04: aload 1
      // 05: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.writeNull ()V
      // 08: return
      // 09: aload 2
      // 0a: checkcast java/sql/Clob
      // 0d: invokeinterface java/sql/Clob.getCharacterStream ()Ljava/io/Reader; 1
      // 12: astore 2
      // 13: new java/lang/StringBuilder
      // 16: astore 4
      // 18: aload 4
      // 1a: invokespecial java/lang/StringBuilder.<init> ()V
      // 1d: sipush 2048
      // 20: newarray 5
      // 22: astore 3
      // 23: aload 2
      // 24: aload 3
      // 25: bipush 0
      // 26: sipush 2048
      // 29: invokevirtual java/io/Reader.read ([CII)I
      // 2c: istore 5
      // 2e: iload 5
      // 30: ifge 43
      // 33: aload 4
      // 35: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 38: astore 3
      // 39: aload 2
      // 3a: invokevirtual java/io/Reader.close ()V
      // 3d: aload 1
      // 3e: aload 3
      // 3f: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.write (Ljava/lang/String;)V
      // 42: return
      // 43: aload 4
      // 45: aload 3
      // 46: bipush 0
      // 47: iload 5
      // 49: invokevirtual java/lang/StringBuilder.append ([CII)Ljava/lang/StringBuilder;
      // 4c: pop
      // 4d: goto 23
      // 50: astore 2
      // 51: new com/alibaba/fastjson/JSONException
      // 54: astore 1
      // 55: aload 1
      // 56: ldc "read string from reader error"
      // 58: aload 2
      // 59: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 5c: aload 1
      // 5d: athrow
      // 5e: astore 1
      // 5f: new java/io/IOException
      // 62: dup
      // 63: ldc "write clob error"
      // 65: aload 1
      // 66: invokespecial java/io/IOException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 69: athrow
   }
}

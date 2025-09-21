package com.google.gson.internal.sql;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

final class SqlTimeTypeAdapter extends TypeAdapter<Time> {
   static final TypeAdapterFactory FACTORY = new TypeAdapterFactory() {
      @Override
      public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
         Class var4 = var2.getRawType();
         SqlTimeTypeAdapter var3 = null;
         if (var4 == Time.class) {
            var3 = new SqlTimeTypeAdapter();
         }

         return var3;
      }
   };
   private final DateFormat format = new SimpleDateFormat("hh:mm:ss a");

   private SqlTimeTypeAdapter() {
   }

   public Time read(JsonReader param1) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual com/google/gson/stream/JsonReader.peek ()Lcom/google/gson/stream/JsonToken;
      // 04: getstatic com/google/gson/stream/JsonToken.NULL Lcom/google/gson/stream/JsonToken;
      // 07: if_acmpne 10
      // 0a: aload 1
      // 0b: invokevirtual com/google/gson/stream/JsonReader.nextNull ()V
      // 0e: aconst_null
      // 0f: areturn
      // 10: aload 1
      // 11: invokevirtual com/google/gson/stream/JsonReader.nextString ()Ljava/lang/String;
      // 14: astore 2
      // 15: aload 0
      // 16: monitorenter
      // 17: aload 0
      // 18: getfield com/google/gson/internal/sql/SqlTimeTypeAdapter.format Ljava/text/DateFormat;
      // 1b: aload 2
      // 1c: invokevirtual java/text/DateFormat.parse (Ljava/lang/String;)Ljava/util/Date;
      // 1f: astore 3
      // 20: new java/sql/Time
      // 23: astore 4
      // 25: aload 4
      // 27: aload 3
      // 28: invokevirtual java/util/Date.getTime ()J
      // 2b: invokespecial java/sql/Time.<init> (J)V
      // 2e: aload 0
      // 2f: monitorexit
      // 30: aload 4
      // 32: areturn
      // 33: astore 3
      // 34: aload 0
      // 35: monitorexit
      // 36: aload 3
      // 37: athrow
      // 38: astore 4
      // 3a: new java/lang/StringBuilder
      // 3d: dup
      // 3e: invokespecial java/lang/StringBuilder.<init> ()V
      // 41: astore 3
      // 42: aload 3
      // 43: ldc "Failed parsing '"
      // 45: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 48: pop
      // 49: aload 3
      // 4a: aload 2
      // 4b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4e: pop
      // 4f: aload 3
      // 50: ldc "' as SQL Time; at path "
      // 52: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 55: pop
      // 56: aload 3
      // 57: aload 1
      // 58: invokevirtual com/google/gson/stream/JsonReader.getPreviousPath ()Ljava/lang/String;
      // 5b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e: pop
      // 5f: new com/google/gson/JsonSyntaxException
      // 62: dup
      // 63: aload 3
      // 64: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 67: aload 4
      // 69: invokespecial com/google/gson/JsonSyntaxException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 6c: athrow
   }

   public void write(JsonWriter param1, Time param2) throws IOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 2
      // 01: ifnonnull 0a
      // 04: aload 1
      // 05: invokevirtual com/google/gson/stream/JsonWriter.nullValue ()Lcom/google/gson/stream/JsonWriter;
      // 08: pop
      // 09: return
      // 0a: aload 0
      // 0b: monitorenter
      // 0c: aload 0
      // 0d: getfield com/google/gson/internal/sql/SqlTimeTypeAdapter.format Ljava/text/DateFormat;
      // 10: aload 2
      // 11: invokevirtual java/text/DateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 14: astore 2
      // 15: aload 0
      // 16: monitorexit
      // 17: aload 1
      // 18: aload 2
      // 19: invokevirtual com/google/gson/stream/JsonWriter.value (Ljava/lang/String;)Lcom/google/gson/stream/JsonWriter;
      // 1c: pop
      // 1d: return
      // 1e: astore 1
      // 1f: aload 0
      // 20: monitorexit
      // 21: aload 1
      // 22: athrow
   }
}

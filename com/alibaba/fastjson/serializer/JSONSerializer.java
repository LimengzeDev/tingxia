package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Type;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.TimeZone;

public class JSONSerializer extends SerializeFilterable {
   protected final SerializeConfig config;
   protected SerialContext context;
   private DateFormat dateFormat;
   private String dateFormatPattern;
   private String fastJsonConfigDateFormatPattern;
   private String indent;
   private int indentCount = 0;
   protected Locale locale;
   public final SerializeWriter out;
   protected IdentityHashMap<Object, SerialContext> references;
   protected TimeZone timeZone;

   public JSONSerializer() {
      this(new SerializeWriter(), SerializeConfig.getGlobalInstance());
   }

   public JSONSerializer(SerializeConfig var1) {
      this(new SerializeWriter(), var1);
   }

   public JSONSerializer(SerializeWriter var1) {
      this(var1, SerializeConfig.getGlobalInstance());
   }

   public JSONSerializer(SerializeWriter var1, SerializeConfig var2) {
      this.indent = "\t";
      this.references = null;
      this.timeZone = JSON.defaultTimeZone;
      this.locale = JSON.defaultLocale;
      this.out = var1;
      this.config = var2;
   }

   private DateFormat generateDateFormat(String var1) {
      SimpleDateFormat var2 = new SimpleDateFormat(var1, this.locale);
      var2.setTimeZone(this.timeZone);
      return var2;
   }

   public static void write(SerializeWriter var0, Object var1) {
      new JSONSerializer(var0).write(var1);
   }

   public static void write(Writer var0, Object var1) {
      SerializeWriter var2 = new SerializeWriter();

      try {
         JSONSerializer var3 = new JSONSerializer(var2);
         var3.write(var1);
         var2.writeTo(var0);
      } catch (IOException var6) {
         JSONException var8 = new JSONException(var6.getMessage(), var6);
         throw var8;
      } finally {
         var2.close();
      }
   }

   public boolean checkValue(SerializeFilterable var1) {
      boolean var2;
      if ((this.valueFilters == null || this.valueFilters.size() <= 0)
         && (this.contextValueFilters == null || this.contextValueFilters.size() <= 0)
         && (var1.valueFilters == null || var1.valueFilters.size() <= 0)
         && (var1.contextValueFilters == null || var1.contextValueFilters.size() <= 0)
         && !this.out.writeNonStringValueAsString) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void close() {
      this.out.close();
   }

   public void config(SerializerFeature var1, boolean var2) {
      this.out.config(var1, var2);
   }

   public boolean containsReference(Object var1) {
      IdentityHashMap var3 = this.references;
      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         SerialContext var5 = (SerialContext)var3.get(var1);
         if (var5 == null) {
            return false;
         } else if (var1 == Collections.emptyMap()) {
            return false;
         } else {
            var1 = var5.fieldName;
            if (var1 == null || var1 instanceof Integer || var1 instanceof String) {
               var2 = true;
            }

            return var2;
         }
      }
   }

   public void decrementIdent() {
      this.indentCount--;
   }

   public SerialContext getContext() {
      return this.context;
   }

   public DateFormat getDateFormat() {
      if (this.dateFormat == null) {
         String var1 = this.dateFormatPattern;
         if (var1 != null) {
            this.dateFormat = this.generateDateFormat(var1);
         }
      }

      return this.dateFormat;
   }

   public String getDateFormatPattern() {
      DateFormat var1 = this.dateFormat;
      return var1 instanceof SimpleDateFormat ? ((SimpleDateFormat)var1).toPattern() : this.dateFormatPattern;
   }

   public String getFastJsonConfigDateFormatPattern() {
      return this.fastJsonConfigDateFormatPattern;
   }

   public int getIndentCount() {
      return this.indentCount;
   }

   public SerializeConfig getMapping() {
      return this.config;
   }

   public ObjectSerializer getObjectWriter(Class<?> var1) {
      return this.config.getObjectWriter(var1);
   }

   public SerializeWriter getWriter() {
      return this.out;
   }

   public boolean hasNameFilters(SerializeFilterable var1) {
      boolean var2;
      if ((this.nameFilters == null || this.nameFilters.size() <= 0) && (var1.nameFilters == null || var1.nameFilters.size() <= 0)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean hasPropertyFilters(SerializeFilterable var1) {
      boolean var2;
      if ((this.propertyFilters == null || this.propertyFilters.size() <= 0) && (var1.propertyFilters == null || var1.propertyFilters.size() <= 0)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void incrementIndent() {
      this.indentCount++;
   }

   public boolean isEnabled(SerializerFeature var1) {
      return this.out.isEnabled(var1);
   }

   public final boolean isWriteClassName(Type var1, Object var2) {
      if (this.out.isEnabled(SerializerFeature.WriteClassName)) {
         if (var1 != null || !this.out.isEnabled(SerializerFeature.NotWriteRootClassName)) {
            return true;
         }

         SerialContext var4 = this.context;
         if (var4 != null && var4.parent != null) {
            return true;
         }
      }

      return false;
   }

   public void popContext() {
      SerialContext var1 = this.context;
      if (var1 != null) {
         this.context = var1.parent;
      }
   }

   public void println() {
      this.out.write(10);

      for (int var1 = 0; var1 < this.indentCount; var1++) {
         this.out.write(this.indent);
      }
   }

   public void setContext(SerialContext var1) {
      this.context = var1;
   }

   public void setContext(SerialContext var1, Object var2, Object var3, int var4) {
      this.setContext(var1, var2, var3, var4, 0);
   }

   public void setContext(SerialContext var1, Object var2, Object var3, int var4, int var5) {
      if (!this.out.disableCircularReferenceDetect) {
         this.context = new SerialContext(var1, var2, var3, var4, var5);
         if (this.references == null) {
            this.references = new IdentityHashMap<>();
         }

         this.references.put(var2, this.context);
      }
   }

   public void setContext(Object var1, Object var2) {
      this.setContext(this.context, var1, var2, 0);
   }

   public void setDateFormat(String var1) {
      this.dateFormatPattern = var1;
      if (this.dateFormat != null) {
         this.dateFormat = null;
      }
   }

   public void setDateFormat(DateFormat var1) {
      this.dateFormat = var1;
      if (this.dateFormatPattern != null) {
         this.dateFormatPattern = null;
      }
   }

   public void setFastJsonConfigDateFormatPattern(String var1) {
      this.fastJsonConfigDateFormatPattern = var1;
   }

   @Override
   public String toString() {
      return this.out.toString();
   }

   public final void write(Object var1) {
      if (var1 == null) {
         this.out.writeNull();
      } else {
         ObjectSerializer var2 = this.getObjectWriter(var1.getClass());

         try {
            var2.write(this, var1, null, null, 0);
         } catch (IOException var3) {
            throw new JSONException(var3.getMessage(), var3);
         }
      }
   }

   public final void write(String var1) {
      StringCodec.instance.write(this, var1);
   }

   public final void writeAs(Object var1, Class var2) {
      if (var1 == null) {
         this.out.writeNull();
      } else {
         ObjectSerializer var4 = this.getObjectWriter(var2);

         try {
            var4.write(this, var1, null, null, 0);
         } catch (IOException var3) {
            throw new JSONException(var3.getMessage(), var3);
         }
      }
   }

   protected final void writeKeyValue(char var1, String var2, Object var3) {
      if (var1 != 0) {
         this.out.write(var1);
      }

      this.out.writeFieldName(var2);
      this.write(var3);
   }

   public void writeNull() {
      this.out.writeNull();
   }

   public void writeReference(Object var1) {
      SerialContext var3 = this.context;
      if (var1 == var3.object) {
         this.out.write("{\"$ref\":\"@\"}");
      } else {
         SerialContext var4 = var3.parent;
         SerialContext var2 = var3;
         if (var4 != null) {
            var2 = var3;
            if (var1 == var4.object) {
               this.out.write("{\"$ref\":\"..\"}");
               return;
            }
         }

         while (var2.parent != null) {
            var2 = var2.parent;
         }

         if (var1 == var2.object) {
            this.out.write("{\"$ref\":\"$\"}");
         } else {
            this.out.write("{\"$ref\":\"");
            var1 = this.references.get(var1).toString();
            this.out.write(var1);
            this.out.write("\"}");
         }
      }
   }

   public final void writeWithFieldName(Object var1, Object var2) {
      this.writeWithFieldName(var1, var2, null, 0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public final void writeWithFieldName(Object var1, Object var2, Type var3, int var4) {
      IOException var10000;
      if (var1 == null) {
         try {
            this.out.writeNull();
            return;
         } catch (IOException var5) {
            var10000 = var5;
            boolean var10001 = false;
         }
      } else {
         try {
            this.getObjectWriter(var1.getClass()).write(this, var1, var2, var3, var4);
            return;
         } catch (IOException var6) {
            var10000 = var6;
            boolean var8 = false;
         }
      }

      var1 = var10000;
      throw new JSONException(var1.getMessage(), var1);
   }

   public final void writeWithFormat(Object param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 1
      // 001: instanceof java/util/Date
      // 004: ifeq 0a3
      // 007: ldc_w "unixtime"
      // 00a: aload 2
      // 00b: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 00e: ifeq 029
      // 011: aload 1
      // 012: checkcast java/util/Date
      // 015: invokevirtual java/util/Date.getTime ()J
      // 018: ldc2_w 1000
      // 01b: ldiv
      // 01c: lstore 4
      // 01e: aload 0
      // 01f: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 022: lload 4
      // 024: l2i
      // 025: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeInt (I)V
      // 028: return
      // 029: ldc_w "millis"
      // 02c: aload 2
      // 02d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 030: ifeq 042
      // 033: aload 0
      // 034: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 037: aload 1
      // 038: checkcast java/util/Date
      // 03b: invokevirtual java/util/Date.getTime ()J
      // 03e: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeLong (J)V
      // 041: return
      // 042: aload 0
      // 043: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.getDateFormat ()Ljava/text/DateFormat;
      // 046: astore 7
      // 048: aload 7
      // 04a: astore 6
      // 04c: aload 7
      // 04e: ifnonnull 090
      // 051: aload 2
      // 052: ifnull 074
      // 055: aload 0
      // 056: aload 2
      // 057: invokespecial com/alibaba/fastjson/serializer/JSONSerializer.generateDateFormat (Ljava/lang/String;)Ljava/text/DateFormat;
      // 05a: astore 6
      // 05c: goto 090
      // 05f: astore 6
      // 061: aload 0
      // 062: aload 2
      // 063: ldc_w "T"
      // 066: ldc_w "'T'"
      // 069: invokevirtual java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 06c: invokespecial com/alibaba/fastjson/serializer/JSONSerializer.generateDateFormat (Ljava/lang/String;)Ljava/text/DateFormat;
      // 06f: astore 6
      // 071: goto 090
      // 074: aload 0
      // 075: getfield com/alibaba/fastjson/serializer/JSONSerializer.fastJsonConfigDateFormatPattern Ljava/lang/String;
      // 078: astore 2
      // 079: aload 2
      // 07a: ifnull 087
      // 07d: aload 0
      // 07e: aload 2
      // 07f: invokespecial com/alibaba/fastjson/serializer/JSONSerializer.generateDateFormat (Ljava/lang/String;)Ljava/text/DateFormat;
      // 082: astore 6
      // 084: goto 090
      // 087: aload 0
      // 088: getstatic com/alibaba/fastjson/JSON.DEFFAULT_DATE_FORMAT Ljava/lang/String;
      // 08b: invokespecial com/alibaba/fastjson/serializer/JSONSerializer.generateDateFormat (Ljava/lang/String;)Ljava/text/DateFormat;
      // 08e: astore 6
      // 090: aload 6
      // 092: aload 1
      // 093: checkcast java/util/Date
      // 096: invokevirtual java/text/DateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 099: astore 1
      // 09a: aload 0
      // 09b: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 09e: aload 1
      // 09f: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeString (Ljava/lang/String;)V
      // 0a2: return
      // 0a3: aload 1
      // 0a4: instanceof [B
      // 0a7: ifeq 197
      // 0aa: aload 1
      // 0ab: checkcast [B
      // 0ae: astore 9
      // 0b0: ldc_w "gzip"
      // 0b3: aload 2
      // 0b4: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0b7: ifne 0e9
      // 0ba: ldc_w "gzip,base64"
      // 0bd: aload 2
      // 0be: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c1: ifeq 0c7
      // 0c4: goto 0e9
      // 0c7: ldc_w "hex"
      // 0ca: aload 2
      // 0cb: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0ce: ifeq 0dd
      // 0d1: aload 0
      // 0d2: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 0d5: aload 9
      // 0d7: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeHex ([B)V
      // 0da: goto 172
      // 0dd: aload 0
      // 0de: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 0e1: aload 9
      // 0e3: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeByteArray ([B)V
      // 0e6: goto 172
      // 0e9: aconst_null
      // 0ea: astore 7
      // 0ec: aconst_null
      // 0ed: astore 8
      // 0ef: aload 8
      // 0f1: astore 1
      // 0f2: aload 7
      // 0f4: astore 2
      // 0f5: new java/io/ByteArrayOutputStream
      // 0f8: astore 10
      // 0fa: aload 8
      // 0fc: astore 1
      // 0fd: aload 7
      // 0ff: astore 2
      // 100: aload 10
      // 102: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 105: aload 8
      // 107: astore 1
      // 108: aload 7
      // 10a: astore 2
      // 10b: aload 9
      // 10d: arraylength
      // 10e: sipush 512
      // 111: if_icmpge 132
      // 114: aload 8
      // 116: astore 1
      // 117: aload 7
      // 119: astore 2
      // 11a: new java/util/zip/GZIPOutputStream
      // 11d: astore 6
      // 11f: aload 8
      // 121: astore 1
      // 122: aload 7
      // 124: astore 2
      // 125: aload 6
      // 127: aload 10
      // 129: aload 9
      // 12b: arraylength
      // 12c: invokespecial java/util/zip/GZIPOutputStream.<init> (Ljava/io/OutputStream;I)V
      // 12f: goto 143
      // 132: aload 8
      // 134: astore 1
      // 135: aload 7
      // 137: astore 2
      // 138: new java/util/zip/GZIPOutputStream
      // 13b: dup
      // 13c: aload 10
      // 13e: invokespecial java/util/zip/GZIPOutputStream.<init> (Ljava/io/OutputStream;)V
      // 141: astore 6
      // 143: aload 6
      // 145: astore 1
      // 146: aload 6
      // 148: astore 2
      // 149: aload 6
      // 14b: aload 9
      // 14d: invokevirtual java/util/zip/GZIPOutputStream.write ([B)V
      // 150: aload 6
      // 152: astore 1
      // 153: aload 6
      // 155: astore 2
      // 156: aload 6
      // 158: invokevirtual java/util/zip/GZIPOutputStream.finish ()V
      // 15b: aload 6
      // 15d: astore 1
      // 15e: aload 6
      // 160: astore 2
      // 161: aload 0
      // 162: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 165: aload 10
      // 167: invokevirtual java/io/ByteArrayOutputStream.toByteArray ()[B
      // 16a: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.writeByteArray ([B)V
      // 16d: aload 6
      // 16f: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 172: return
      // 173: astore 2
      // 174: goto 191
      // 177: astore 7
      // 179: aload 2
      // 17a: astore 1
      // 17b: new com/alibaba/fastjson/JSONException
      // 17e: astore 6
      // 180: aload 2
      // 181: astore 1
      // 182: aload 6
      // 184: ldc_w "write gzipBytes error"
      // 187: aload 7
      // 189: invokespecial com/alibaba/fastjson/JSONException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 18c: aload 2
      // 18d: astore 1
      // 18e: aload 6
      // 190: athrow
      // 191: aload 1
      // 192: invokestatic com/alibaba/fastjson/util/IOUtils.close (Ljava/io/Closeable;)V
      // 195: aload 2
      // 196: athrow
      // 197: aload 1
      // 198: instanceof java/util/Collection
      // 19b: ifeq 1ee
      // 19e: aload 1
      // 19f: checkcast java/util/Collection
      // 1a2: astore 7
      // 1a4: aload 7
      // 1a6: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 1ab: astore 6
      // 1ad: aload 0
      // 1ae: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 1b1: bipush 91
      // 1b3: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.write (I)V
      // 1b6: bipush 0
      // 1b7: istore 3
      // 1b8: iload 3
      // 1b9: aload 7
      // 1bb: invokeinterface java/util/Collection.size ()I 1
      // 1c0: if_icmpge 1e4
      // 1c3: aload 6
      // 1c5: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ca: astore 1
      // 1cb: iload 3
      // 1cc: ifeq 1d8
      // 1cf: aload 0
      // 1d0: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 1d3: bipush 44
      // 1d5: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.write (I)V
      // 1d8: aload 0
      // 1d9: aload 1
      // 1da: aload 2
      // 1db: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.writeWithFormat (Ljava/lang/Object;Ljava/lang/String;)V
      // 1de: iinc 3 1
      // 1e1: goto 1b8
      // 1e4: aload 0
      // 1e5: getfield com/alibaba/fastjson/serializer/JSONSerializer.out Lcom/alibaba/fastjson/serializer/SerializeWriter;
      // 1e8: bipush 93
      // 1ea: invokevirtual com/alibaba/fastjson/serializer/SerializeWriter.write (I)V
      // 1ed: return
      // 1ee: aload 0
      // 1ef: aload 1
      // 1f0: invokevirtual com/alibaba/fastjson/serializer/JSONSerializer.write (Ljava/lang/Object;)V
      // 1f3: return
   }
}

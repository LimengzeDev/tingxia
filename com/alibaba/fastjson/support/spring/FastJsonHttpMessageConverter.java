package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.charset.Charset;
import org.springframework.core.ResolvableType;
import org.springframework.http.HttpInputMessage;
import org.springframework.http.HttpOutputMessage;
import org.springframework.http.MediaType;
import org.springframework.http.converter.AbstractHttpMessageConverter;
import org.springframework.http.converter.GenericHttpMessageConverter;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.HttpMessageNotWritableException;

public class FastJsonHttpMessageConverter extends AbstractHttpMessageConverter<Object> implements GenericHttpMessageConverter<Object> {
   public static final MediaType APPLICATION_JAVASCRIPT = new MediaType("application", "javascript");
   @Deprecated
   protected String dateFormat;
   private FastJsonConfig fastJsonConfig;
   @Deprecated
   protected SerializerFeature[] features = new SerializerFeature[0];
   @Deprecated
   protected SerializeFilter[] filters = new SerializeFilter[0];
   private boolean setLengthError = false;

   public FastJsonHttpMessageConverter() {
      super(MediaType.ALL);
      this.fastJsonConfig = new FastJsonConfig();
   }

   private Object readType(Type var1, HttpInputMessage var2) {
      try {
         return JSON.parseObject(
            var2.getBody(),
            this.fastJsonConfig.getCharset(),
            var1,
            this.fastJsonConfig.getParserConfig(),
            this.fastJsonConfig.getParseProcess(),
            JSON.DEFAULT_PARSER_FEATURE,
            this.fastJsonConfig.getFeatures()
         );
      } catch (JSONException var3) {
         StringBuilder var5 = new StringBuilder();
         var5.append("JSON parse error: ");
         var5.append(var3.getMessage());
         throw new HttpMessageNotReadableException(var5.toString(), var3);
      } catch (IOException var4) {
         throw new HttpMessageNotReadableException("I/O error while reading input message", var4);
      }
   }

   private Object strangeCodeForJackson(Object var1) {
      Object var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if ("com.fasterxml.jackson.databind.node.ObjectNode".equals(var1.getClass().getName())) {
            var2 = var1.toString();
         }
      }

      return var2;
   }

   @Deprecated
   public void addSerializeFilter(SerializeFilter var1) {
      if (var1 != null) {
         int var2 = this.fastJsonConfig.getSerializeFilters().length;
         int var3 = var2 + 1;
         SerializeFilter[] var4 = new SerializeFilter[var3];
         System.arraycopy(this.fastJsonConfig.getSerializeFilters(), 0, var4, 0, var2);
         var4[var3 - 1] = var1;
         this.fastJsonConfig.setSerializeFilters(var4);
      }
   }

   public boolean canRead(Type var1, Class<?> var2, MediaType var3) {
      return super.canRead(var2, var3);
   }

   public boolean canWrite(Type var1, Class<?> var2, MediaType var3) {
      return super.canWrite(var2, var3);
   }

   @Deprecated
   public Charset getCharset() {
      return this.fastJsonConfig.getCharset();
   }

   @Deprecated
   public String getDateFormat() {
      return this.fastJsonConfig.getDateFormat();
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   @Deprecated
   public SerializerFeature[] getFeatures() {
      return this.fastJsonConfig.getSerializerFeatures();
   }

   @Deprecated
   public SerializeFilter[] getFilters() {
      return this.fastJsonConfig.getSerializeFilters();
   }

   protected Type getType(Type var1, Class<?> var2) {
      Type var3 = var1;
      if (FastJsonHttpMessageConverter.Spring4TypeResolvableHelper.isSupport()) {
         var3 = FastJsonHttpMessageConverter.Spring4TypeResolvableHelper.getType(var1, var2);
      }

      return var3;
   }

   public Object read(Type var1, Class<?> var2, HttpInputMessage var3) throws IOException, HttpMessageNotReadableException {
      return this.readType(this.getType(var1, var2), var3);
   }

   protected Object readInternal(Class<?> var1, HttpInputMessage var2) throws IOException, HttpMessageNotReadableException {
      return this.readType(this.getType(var1, null), var2);
   }

   @Deprecated
   public void setCharset(Charset var1) {
      this.fastJsonConfig.setCharset(var1);
   }

   @Deprecated
   public void setDateFormat(String var1) {
      this.fastJsonConfig.setDateFormat(var1);
   }

   public void setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
   }

   @Deprecated
   public void setFeatures(SerializerFeature... var1) {
      this.fastJsonConfig.setSerializerFeatures(var1);
   }

   @Deprecated
   public void setFilters(SerializeFilter... var1) {
      this.fastJsonConfig.setSerializeFilters(var1);
   }

   protected boolean supports(Class<?> var1) {
      return true;
   }

   public void write(Object var1, Type var2, MediaType var3, HttpOutputMessage var4) throws IOException, HttpMessageNotWritableException {
      super.write(var1, var3, var4);
   }

   protected void writeInternal(Object param1, HttpOutputMessage param2) throws IOException, HttpMessageNotWritableException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/ByteArrayOutputStream
      // 003: dup
      // 004: invokespecial java/io/ByteArrayOutputStream.<init> ()V
      // 007: astore 9
      // 009: aload 2
      // 00a: invokeinterface org/springframework/http/HttpOutputMessage.getHeaders ()Lorg/springframework/http/HttpHeaders; 1
      // 00f: astore 11
      // 011: aload 0
      // 012: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 015: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.getSerializeFilters ()[Lcom/alibaba/fastjson/serializer/SerializeFilter;
      // 018: astore 8
      // 01a: new java/util/ArrayList
      // 01d: astore 10
      // 01f: aload 10
      // 021: aload 8
      // 023: invokestatic java/util/Arrays.asList ([Ljava/lang/Object;)Ljava/util/List;
      // 026: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 029: aload 0
      // 02a: aload 1
      // 02b: invokespecial com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.strangeCodeForJackson (Ljava/lang/Object;)Ljava/lang/Object;
      // 02e: astore 8
      // 030: aload 8
      // 032: astore 1
      // 033: aload 8
      // 035: instanceof com/alibaba/fastjson/support/spring/FastJsonContainer
      // 038: ifeq 055
      // 03b: aload 8
      // 03d: checkcast com/alibaba/fastjson/support/spring/FastJsonContainer
      // 040: astore 1
      // 041: aload 10
      // 043: aload 1
      // 044: invokevirtual com/alibaba/fastjson/support/spring/FastJsonContainer.getFilters ()Lcom/alibaba/fastjson/support/spring/PropertyPreFilters;
      // 047: invokevirtual com/alibaba/fastjson/support/spring/PropertyPreFilters.getFilters ()Ljava/util/List;
      // 04a: invokeinterface java/util/List.addAll (Ljava/util/Collection;)Z 2
      // 04f: pop
      // 050: aload 1
      // 051: invokevirtual com/alibaba/fastjson/support/spring/FastJsonContainer.getValue ()Ljava/lang/Object;
      // 054: astore 1
      // 055: aload 1
      // 056: instanceof com/alibaba/fastjson/support/spring/MappingFastJsonValue
      // 059: ifeq 06c
      // 05c: aload 1
      // 05d: checkcast com/alibaba/fastjson/support/spring/MappingFastJsonValue
      // 060: invokevirtual com/alibaba/fastjson/support/spring/MappingFastJsonValue.getJsonpFunction ()Ljava/lang/String;
      // 063: invokestatic org/springframework/util/StringUtils.isEmpty (Ljava/lang/Object;)Z
      // 066: ifne 078
      // 069: goto 073
      // 06c: aload 1
      // 06d: instanceof com/alibaba/fastjson/JSONPObject
      // 070: ifeq 078
      // 073: bipush 1
      // 074: istore 3
      // 075: goto 07a
      // 078: bipush 0
      // 079: istore 3
      // 07a: aload 9
      // 07c: aload 0
      // 07d: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 080: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.getCharset ()Ljava/nio/charset/Charset;
      // 083: aload 1
      // 084: aload 0
      // 085: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 088: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.getSerializeConfig ()Lcom/alibaba/fastjson/serializer/SerializeConfig;
      // 08b: aload 10
      // 08d: aload 10
      // 08f: invokeinterface java/util/List.size ()I 1
      // 094: anewarray 50
      // 097: invokeinterface java/util/List.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
      // 09c: checkcast [Lcom/alibaba/fastjson/serializer/SerializeFilter;
      // 09f: aload 0
      // 0a0: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 0a3: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.getDateFormat ()Ljava/lang/String;
      // 0a6: getstatic com/alibaba/fastjson/JSON.DEFAULT_GENERATE_FEATURE I
      // 0a9: aload 0
      // 0aa: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 0ad: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.getSerializerFeatures ()[Lcom/alibaba/fastjson/serializer/SerializerFeature;
      // 0b0: invokestatic com/alibaba/fastjson/JSON.writeJSONStringWithFastJsonConfig (Ljava/io/OutputStream;Ljava/nio/charset/Charset;Ljava/lang/Object;Lcom/alibaba/fastjson/serializer/SerializeConfig;[Lcom/alibaba/fastjson/serializer/SerializeFilter;Ljava/lang/String;I[Lcom/alibaba/fastjson/serializer/SerializerFeature;)I
      // 0b3: istore 4
      // 0b5: iload 3
      // 0b6: ifeq 0c1
      // 0b9: aload 11
      // 0bb: getstatic com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.APPLICATION_JAVASCRIPT Lorg/springframework/http/MediaType;
      // 0be: invokevirtual org/springframework/http/HttpHeaders.setContentType (Lorg/springframework/http/MediaType;)V
      // 0c1: aload 0
      // 0c2: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.fastJsonConfig Lcom/alibaba/fastjson/support/config/FastJsonConfig;
      // 0c5: invokevirtual com/alibaba/fastjson/support/config/FastJsonConfig.isWriteContentLength ()Z
      // 0c8: ifeq 0eb
      // 0cb: aload 0
      // 0cc: getfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.setLengthError Z
      // 0cf: istore 5
      // 0d1: iload 5
      // 0d3: ifne 0eb
      // 0d6: iload 4
      // 0d8: i2l
      // 0d9: lstore 6
      // 0db: aload 11
      // 0dd: lload 6
      // 0df: invokevirtual org/springframework/http/HttpHeaders.setContentLength (J)V
      // 0e2: goto 0eb
      // 0e5: astore 1
      // 0e6: aload 0
      // 0e7: bipush 1
      // 0e8: putfield com/alibaba/fastjson/support/spring/FastJsonHttpMessageConverter.setLengthError Z
      // 0eb: aload 9
      // 0ed: aload 2
      // 0ee: invokeinterface org/springframework/http/HttpOutputMessage.getBody ()Ljava/io/OutputStream; 1
      // 0f3: invokevirtual java/io/ByteArrayOutputStream.writeTo (Ljava/io/OutputStream;)V
      // 0f6: aload 9
      // 0f8: invokevirtual java/io/ByteArrayOutputStream.close ()V
      // 0fb: return
      // 0fc: astore 1
      // 0fd: goto 12e
      // 100: astore 1
      // 101: new org/springframework/http/converter/HttpMessageNotWritableException
      // 104: astore 2
      // 105: new java/lang/StringBuilder
      // 108: astore 8
      // 10a: aload 8
      // 10c: invokespecial java/lang/StringBuilder.<init> ()V
      // 10f: aload 8
      // 111: ldc_w "Could not write JSON: "
      // 114: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 117: pop
      // 118: aload 8
      // 11a: aload 1
      // 11b: invokevirtual com/alibaba/fastjson/JSONException.getMessage ()Ljava/lang/String;
      // 11e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 121: pop
      // 122: aload 2
      // 123: aload 8
      // 125: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 128: aload 1
      // 129: invokespecial org/springframework/http/converter/HttpMessageNotWritableException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12c: aload 2
      // 12d: athrow
      // 12e: aload 9
      // 130: invokevirtual java/io/ByteArrayOutputStream.close ()V
      // 133: aload 1
      // 134: athrow
   }

   private static class Spring4TypeResolvableHelper {
      private static boolean hasClazzResolvableType;

      static {
         try {
            Class.forName("org.springframework.core.ResolvableType");
            hasClazzResolvableType = true;
         } catch (ClassNotFoundException var1) {
            hasClazzResolvableType = false;
         }
      }

      private static Type getType(Type var0, Class<?> var1) {
         Type var3 = var0;
         if (var1 != null) {
            ResolvableType var4 = ResolvableType.forType(var0);
            if (var0 instanceof TypeVariable) {
               ResolvableType var8 = resolveVariable((TypeVariable<?>)var0, ResolvableType.forClass(var1));
               var3 = var0;
               if (var8 != ResolvableType.NONE) {
                  return var8.resolve();
               }
            } else {
               var3 = var0;
               if (var0 instanceof ParameterizedType) {
                  var3 = var0;
                  if (var4.hasUnresolvableGenerics()) {
                     ParameterizedType var9 = (ParameterizedType)var0;
                     Class[] var7 = new Class[var9.getActualTypeArguments().length];
                     Type[] var10 = var9.getActualTypeArguments();

                     for (int var2 = 0; var2 < var10.length; var2++) {
                        Type var5 = var10[var2];
                        if (var5 instanceof TypeVariable) {
                           ResolvableType var6 = resolveVariable((TypeVariable<?>)var5, ResolvableType.forClass(var1));
                           if (var6 != ResolvableType.NONE) {
                              var7[var2] = var6.resolve();
                           } else {
                              var7[var2] = ResolvableType.forType(var5).resolve();
                           }
                        } else {
                           var7[var2] = ResolvableType.forType(var5).resolve();
                        }
                     }

                     var3 = ResolvableType.forClassWithGenerics(var4.getRawClass(), var7).getType();
                  }
               }
            }
         }

         return var3;
      }

      private static boolean isSupport() {
         return hasClazzResolvableType;
      }

      private static ResolvableType resolveVariable(TypeVariable<?> var0, ResolvableType var1) {
         if (var1.hasGenerics()) {
            ResolvableType var4 = ResolvableType.forType(var0, var1);
            if (var4.resolve() != null) {
               return var4;
            }
         }

         ResolvableType var6 = var1.getSuperType();
         if (var6 != ResolvableType.NONE) {
            var6 = resolveVariable(var0, var6);
            if (var6.resolve() != null) {
               return var6;
            }
         }

         ResolvableType[] var5 = var1.getInterfaces();
         int var3 = var5.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var6 = resolveVariable(var0, var5[var2]);
            if (var6.resolve() != null) {
               return var6;
            }
         }

         return ResolvableType.NONE;
      }
   }
}

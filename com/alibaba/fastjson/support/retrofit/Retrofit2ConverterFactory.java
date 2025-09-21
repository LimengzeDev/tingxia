package com.alibaba.fastjson.support.retrofit;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.Converter.Factory;

public class Retrofit2ConverterFactory extends Factory {
   @Deprecated
   private static final Feature[] EMPTY_SERIALIZER_FEATURES = new Feature[0];
   private static final MediaType MEDIA_TYPE = MediaType.parse("application/json; charset=UTF-8");
   private FastJsonConfig fastJsonConfig;
   @Deprecated
   private int featureValues;
   @Deprecated
   private Feature[] features;
   @Deprecated
   private ParserConfig parserConfig = ParserConfig.getGlobalInstance();
   @Deprecated
   private SerializeConfig serializeConfig;
   @Deprecated
   private SerializerFeature[] serializerFeatures;

   public Retrofit2ConverterFactory() {
      this.featureValues = JSON.DEFAULT_PARSER_FEATURE;
      this.fastJsonConfig = new FastJsonConfig();
   }

   public Retrofit2ConverterFactory(FastJsonConfig var1) {
      this.featureValues = JSON.DEFAULT_PARSER_FEATURE;
      this.fastJsonConfig = var1;
   }

   public static Retrofit2ConverterFactory create() {
      return create(new FastJsonConfig());
   }

   public static Retrofit2ConverterFactory create(FastJsonConfig var0) {
      Objects.requireNonNull(var0, "fastJsonConfig == null");
      return new Retrofit2ConverterFactory(var0);
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   @Deprecated
   public ParserConfig getParserConfig() {
      return this.fastJsonConfig.getParserConfig();
   }

   @Deprecated
   public int getParserFeatureValues() {
      return JSON.DEFAULT_PARSER_FEATURE;
   }

   @Deprecated
   public Feature[] getParserFeatures() {
      return this.fastJsonConfig.getFeatures();
   }

   @Deprecated
   public SerializeConfig getSerializeConfig() {
      return this.fastJsonConfig.getSerializeConfig();
   }

   @Deprecated
   public SerializerFeature[] getSerializerFeatures() {
      return this.fastJsonConfig.getSerializerFeatures();
   }

   public Converter<Object, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3, Retrofit var4) {
      return new Retrofit2ConverterFactory.RequestBodyConverter(this);
   }

   public Converter<ResponseBody, Object> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      return new Retrofit2ConverterFactory.ResponseBodyConverter(this, var1);
   }

   public Retrofit2ConverterFactory setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
      return this;
   }

   @Deprecated
   public Retrofit2ConverterFactory setParserConfig(ParserConfig var1) {
      this.fastJsonConfig.setParserConfig(var1);
      return this;
   }

   @Deprecated
   public Retrofit2ConverterFactory setParserFeatureValues(int var1) {
      return this;
   }

   @Deprecated
   public Retrofit2ConverterFactory setParserFeatures(Feature[] var1) {
      this.fastJsonConfig.setFeatures(var1);
      return this;
   }

   @Deprecated
   public Retrofit2ConverterFactory setSerializeConfig(SerializeConfig var1) {
      this.fastJsonConfig.setSerializeConfig(var1);
      return this;
   }

   @Deprecated
   public Retrofit2ConverterFactory setSerializerFeatures(SerializerFeature[] var1) {
      this.fastJsonConfig.setSerializerFeatures(var1);
      return this;
   }

   final class RequestBodyConverter<T> implements Converter<T, RequestBody> {
      final Retrofit2ConverterFactory this$0;

      RequestBodyConverter(Retrofit2ConverterFactory var1) {
         this.this$0 = var1;
      }

      public RequestBody convert(T var1) throws IOException {
         try {
            var1 = JSON.toJSONBytesWithFastJsonConfig(
               this.this$0.fastJsonConfig.getCharset(),
               var1,
               this.this$0.fastJsonConfig.getSerializeConfig(),
               this.this$0.fastJsonConfig.getSerializeFilters(),
               this.this$0.fastJsonConfig.getDateFormat(),
               JSON.DEFAULT_GENERATE_FEATURE,
               this.this$0.fastJsonConfig.getSerializerFeatures()
            );
            return RequestBody.create(Retrofit2ConverterFactory.MEDIA_TYPE, var1);
         } catch (Exception var3) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Could not write JSON: ");
            var2.append(var3.getMessage());
            throw new IOException(var2.toString(), var3);
         }
      }
   }

   final class ResponseBodyConverter<T> implements Converter<ResponseBody, T> {
      final Retrofit2ConverterFactory this$0;
      private Type type;

      ResponseBodyConverter(Retrofit2ConverterFactory var1, Type var2) {
         this.this$0 = var1;
         this.type = var2;
      }

      public T convert(ResponseBody var1) throws IOException {
         StringBuilder var9;
         try {
            var9 = JSON.parseObject(
               var1.bytes(),
               this.this$0.fastJsonConfig.getCharset(),
               this.type,
               this.this$0.fastJsonConfig.getParserConfig(),
               this.this$0.fastJsonConfig.getParseProcess(),
               JSON.DEFAULT_PARSER_FEATURE,
               this.this$0.fastJsonConfig.getFeatures()
            );
         } catch (Exception var7) {
            var9 = new StringBuilder();
            var9.append("JSON parse error: ");
            var9.append(var7.getMessage());
            IOException var4 = new IOException(var9.toString(), var7);
            throw var4;
         } finally {
            var1.close();
         }

         return (T)var9;
      }
   }
}

package com.alibaba.fastjson.support.config;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.IOUtils;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.Map.Entry;

public class FastJsonConfig {
   private Charset charset = IOUtils.UTF8;
   private Map<Class<?>, SerializeFilter> classSerializeFilters;
   private String dateFormat;
   private Feature[] features;
   private ParseProcess parseProcess;
   private ParserConfig parserConfig;
   private SerializeConfig serializeConfig = SerializeConfig.getGlobalInstance();
   private SerializeFilter[] serializeFilters;
   private SerializerFeature[] serializerFeatures;
   private boolean writeContentLength;

   public FastJsonConfig() {
      this.parserConfig = ParserConfig.getGlobalInstance();
      this.serializerFeatures = new SerializerFeature[]{SerializerFeature.BrowserSecure};
      this.serializeFilters = new SerializeFilter[0];
      this.features = new Feature[0];
      this.writeContentLength = true;
   }

   public Charset getCharset() {
      return this.charset;
   }

   public Map<Class<?>, SerializeFilter> getClassSerializeFilters() {
      return this.classSerializeFilters;
   }

   public String getDateFormat() {
      return this.dateFormat;
   }

   public Feature[] getFeatures() {
      return this.features;
   }

   public ParseProcess getParseProcess() {
      return this.parseProcess;
   }

   public ParserConfig getParserConfig() {
      return this.parserConfig;
   }

   public SerializeConfig getSerializeConfig() {
      return this.serializeConfig;
   }

   public SerializeFilter[] getSerializeFilters() {
      return this.serializeFilters;
   }

   public SerializerFeature[] getSerializerFeatures() {
      return this.serializerFeatures;
   }

   public boolean isWriteContentLength() {
      return this.writeContentLength;
   }

   public void setCharset(Charset var1) {
      this.charset = var1;
   }

   public void setClassSerializeFilters(Map<Class<?>, SerializeFilter> var1) {
      if (var1 != null) {
         for (Entry var3 : var1.entrySet()) {
            this.serializeConfig.addFilter((Class<?>)var3.getKey(), (SerializeFilter)var3.getValue());
         }

         this.classSerializeFilters = var1;
      }
   }

   public void setDateFormat(String var1) {
      this.dateFormat = var1;
   }

   public void setFeatures(Feature... var1) {
      this.features = var1;
   }

   public void setParseProcess(ParseProcess var1) {
      this.parseProcess = var1;
   }

   public void setParserConfig(ParserConfig var1) {
      this.parserConfig = var1;
   }

   public void setSerializeConfig(SerializeConfig var1) {
      this.serializeConfig = var1;
   }

   public void setSerializeFilters(SerializeFilter... var1) {
      this.serializeFilters = var1;
   }

   public void setSerializerFeatures(SerializerFeature... var1) {
      this.serializerFeatures = var1;
   }

   public void setWriteContentLength(boolean var1) {
      this.writeContentLength = var1;
   }
}

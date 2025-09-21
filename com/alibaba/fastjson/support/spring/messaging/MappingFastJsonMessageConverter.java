package com.alibaba.fastjson.support.spring.messaging;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import java.nio.charset.Charset;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.converter.AbstractMessageConverter;
import org.springframework.util.MimeType;

public class MappingFastJsonMessageConverter extends AbstractMessageConverter {
   private FastJsonConfig fastJsonConfig = new FastJsonConfig();

   public MappingFastJsonMessageConverter() {
      super(new MimeType("application", "json", Charset.forName("UTF-8")));
   }

   protected boolean canConvertFrom(Message<?> var1, Class<?> var2) {
      return this.supports(var2);
   }

   protected boolean canConvertTo(Object var1, MessageHeaders var2) {
      return this.supports(var1.getClass());
   }

   protected Object convertFromInternal(Message<?> var1, Class<?> var2, Object var3) {
      Object var4 = var1.getPayload();
      if (var4 instanceof byte[]) {
         var4 = JSON.parseObject(
            (byte[])var4,
            this.fastJsonConfig.getCharset(),
            var2,
            this.fastJsonConfig.getParserConfig(),
            this.fastJsonConfig.getParseProcess(),
            JSON.DEFAULT_PARSER_FEATURE,
            this.fastJsonConfig.getFeatures()
         );
      } else if (var4 instanceof String) {
         var4 = JSON.parseObject(
            (String)var4,
            var2,
            this.fastJsonConfig.getParserConfig(),
            this.fastJsonConfig.getParseProcess(),
            JSON.DEFAULT_PARSER_FEATURE,
            this.fastJsonConfig.getFeatures()
         );
      } else {
         var4 = null;
      }

      return var4;
   }

   protected Object convertToInternal(Object var1, MessageHeaders var2, Object var3) {
      if (byte[].class == this.getSerializedPayloadClass()) {
         if (var1 instanceof String) {
            String var4 = (String)var1;
            if (JSON.isValid(var4)) {
               var1 = var4.getBytes(this.fastJsonConfig.getCharset());
               return var1;
            }
         }

         var1 = JSON.toJSONBytesWithFastJsonConfig(
            this.fastJsonConfig.getCharset(),
            var1,
            this.fastJsonConfig.getSerializeConfig(),
            this.fastJsonConfig.getSerializeFilters(),
            this.fastJsonConfig.getDateFormat(),
            JSON.DEFAULT_GENERATE_FEATURE,
            this.fastJsonConfig.getSerializerFeatures()
         );
      } else if (!(var1 instanceof String) || !JSON.isValid((String)var1)) {
         var1 = (byte[])JSON.toJSONString(
            var1,
            this.fastJsonConfig.getSerializeConfig(),
            this.fastJsonConfig.getSerializeFilters(),
            this.fastJsonConfig.getDateFormat(),
            JSON.DEFAULT_GENERATE_FEATURE,
            this.fastJsonConfig.getSerializerFeatures()
         );
      }

      return var1;
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   public void setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
   }

   protected boolean supports(Class<?> var1) {
      return true;
   }
}

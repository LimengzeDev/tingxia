package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.support.config.FastJsonConfig;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

public class FastJsonRedisSerializer<T> implements RedisSerializer<T> {
   private FastJsonConfig fastJsonConfig = new FastJsonConfig();
   private Class<T> type;

   public FastJsonRedisSerializer(Class<T> var1) {
      this.type = var1;
   }

   public T deserialize(byte[] var1) throws SerializationException {
      if (var1 != null && var1.length != 0) {
         try {
            return JSON.parseObject(
               var1,
               this.fastJsonConfig.getCharset(),
               this.type,
               this.fastJsonConfig.getParserConfig(),
               this.fastJsonConfig.getParseProcess(),
               JSON.DEFAULT_PARSER_FEATURE,
               this.fastJsonConfig.getFeatures()
            );
         } catch (Exception var3) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not deserialize: ");
            var4.append(var3.getMessage());
            throw new SerializationException(var4.toString(), var3);
         }
      } else {
         return null;
      }
   }

   public FastJsonConfig getFastJsonConfig() {
      return this.fastJsonConfig;
   }

   public byte[] serialize(T var1) throws SerializationException {
      if (var1 == null) {
         return new byte[0];
      } else {
         try {
            return JSON.toJSONBytesWithFastJsonConfig(
               this.fastJsonConfig.getCharset(),
               var1,
               this.fastJsonConfig.getSerializeConfig(),
               this.fastJsonConfig.getSerializeFilters(),
               this.fastJsonConfig.getDateFormat(),
               JSON.DEFAULT_GENERATE_FEATURE,
               this.fastJsonConfig.getSerializerFeatures()
            );
         } catch (Exception var3) {
            var1 = new StringBuilder();
            var1.append("Could not serialize: ");
            var1.append(var3.getMessage());
            throw new SerializationException(var1.toString(), var3);
         }
      }
   }

   public void setFastJsonConfig(FastJsonConfig var1) {
      this.fastJsonConfig = var1;
   }
}

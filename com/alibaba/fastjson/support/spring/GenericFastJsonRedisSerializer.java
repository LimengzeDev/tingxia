package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.IOUtils;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.SerializationException;

public class GenericFastJsonRedisSerializer implements RedisSerializer<Object> {
   private static final ParserConfig defaultRedisConfig;

   static {
      ParserConfig var0 = new ParserConfig();
      defaultRedisConfig = var0;
      var0.setAutoTypeSupport(true);
   }

   public Object deserialize(byte[] var1) throws SerializationException {
      if (var1 != null && var1.length != 0) {
         try {
            String var2 = new String(var1, IOUtils.UTF8);
            return JSON.parseObject(var2, Object.class, defaultRedisConfig);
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

   public byte[] serialize(Object var1) throws SerializationException {
      if (var1 == null) {
         return new byte[0];
      } else {
         try {
            return JSON.toJSONBytes(var1, SerializerFeature.WriteClassName);
         } catch (Exception var3) {
            var1 = new StringBuilder();
            var1.append("Could not serialize: ");
            var1.append(var3.getMessage());
            throw new SerializationException(var1.toString(), var3);
         }
      }
   }
}

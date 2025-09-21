package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map.Entry;

public class GuavaCodec implements ObjectSerializer, ObjectDeserializer {
   public static GuavaCodec instance = new GuavaCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      var3 = var2;
      if (var2 instanceof ParameterizedType) {
         var3 = ((ParameterizedType)var2).getRawType();
      }

      if (var3 == ArrayListMultimap.class) {
         ArrayListMultimap var6 = ArrayListMultimap.create();

         for (Entry var8 : var1.parseObject().entrySet()) {
            Object var5 = var8.getValue();
            if (var5 instanceof Collection) {
               var6.putAll(var8.getKey(), (List)var5);
            } else {
               var6.put(var8.getKey(), var5);
            }
         }

         return (T)var6;
      } else {
         return null;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 0;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = var1.out;
      if (var2 instanceof Multimap) {
         var1.write(((Multimap)var2).asMap());
      }
   }
}

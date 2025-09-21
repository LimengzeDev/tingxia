package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.Type;

public class PropertyProcessableDeserializer implements ObjectDeserializer {
   public final Class<PropertyProcessable> type;

   public PropertyProcessableDeserializer(Class<PropertyProcessable> var1) {
      this.type = var1;
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      try {
         var5 = this.type.newInstance();
      } catch (Exception var4) {
         throw new JSONException("craete instance error");
      }

      return (T)var1.parse(var5, var3);
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }
}

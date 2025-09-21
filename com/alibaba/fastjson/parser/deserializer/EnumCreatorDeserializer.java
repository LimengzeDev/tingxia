package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public class EnumCreatorDeserializer implements ObjectDeserializer {
   private final Method creator;
   private final Class paramType;

   public EnumCreatorDeserializer(Method var1) {
      this.creator = var1;
      this.paramType = var1.getParameterTypes()[0];
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      Object var6 = var1.parseObject(this.paramType);

      try {
         return (T)this.creator.invoke(null, var6);
      } catch (IllegalAccessException var4) {
         throw new JSONException("parse enum error", var4);
      } catch (InvocationTargetException var5) {
         throw new JSONException("parse enum error", var5);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 0;
   }
}

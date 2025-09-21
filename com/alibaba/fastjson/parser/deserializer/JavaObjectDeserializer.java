package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

public class JavaObjectDeserializer implements ObjectDeserializer {
   public static final JavaObjectDeserializer instance = new JavaObjectDeserializer();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var2 instanceof GenericArrayType) {
         var3 = ((GenericArrayType)var2).getGenericComponentType();
         var2 = var3;
         if (var3 instanceof TypeVariable) {
            var2 = ((TypeVariable)var3).getBounds()[0];
         }

         ArrayList var7 = new ArrayList();
         var1.parseArray(var2, var7);
         Object[] var4 = (Object[])Array.newInstance(TypeUtils.getRawClass(var2), var7.size());
         var7.toArray(var4);
         return (T)var4;
      } else {
         return (T)(var2 instanceof Class
               && var2 != Object.class
               && var2 != Serializable.class
               && var2 != Cloneable.class
               && var2 != Closeable.class
               && var2 != Comparable.class
            ? var1.parseObject(var2)
            : var1.parse(var3));
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }
}

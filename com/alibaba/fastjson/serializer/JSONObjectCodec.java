package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

public class JSONObjectCodec implements ObjectSerializer {
   public static final JSONObjectCodec instance = new JSONObjectCodec();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      MapSerializer var8 = MapSerializer.instance;

      try {
         Field var7 = var2.getClass().getDeclaredField("map");
         if (Modifier.isPrivate(var7.getModifiers())) {
            var7.setAccessible(true);
         }

         var8.write(var1, var7.get(var2), var3, var4, var5);
      } catch (Exception var9) {
         var6.writeNull();
      }
   }
}

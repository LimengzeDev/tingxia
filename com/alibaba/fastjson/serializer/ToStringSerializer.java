package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class ToStringSerializer implements ObjectSerializer {
   public static final ToStringSerializer instance = new ToStringSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      if (var2 == null) {
         var6.writeNull();
      } else {
         var6.writeString(var2.toString());
      }
   }
}

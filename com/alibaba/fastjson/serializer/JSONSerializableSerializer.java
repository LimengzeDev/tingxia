package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class JSONSerializableSerializer implements ObjectSerializer {
   public static JSONSerializableSerializer instance = new JSONSerializableSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var2 = var2;
      if (var2 == null) {
         var1.writeNull();
      } else {
         var2.write(var1, var3, var4, var5);
      }
   }
}

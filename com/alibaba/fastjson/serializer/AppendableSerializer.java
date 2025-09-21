package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;

public class AppendableSerializer implements ObjectSerializer {
   public static final AppendableSerializer instance = new AppendableSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      if (var2 == null) {
         var1.out.writeNull(SerializerFeature.WriteNullStringAsEmpty);
      } else {
         var1.write(var2.toString());
      }
   }
}

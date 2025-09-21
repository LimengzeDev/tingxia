package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONAware;
import java.io.IOException;
import java.lang.reflect.Type;

public class JSONAwareSerializer implements ObjectSerializer {
   public static JSONAwareSerializer instance = new JSONAwareSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      if (var2 == null) {
         var6.writeNull();
      } else {
         var6.write(((JSONAware)var2).toJSONString());
      }
   }
}

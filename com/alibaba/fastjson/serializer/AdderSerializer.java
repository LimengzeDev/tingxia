package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

public class AdderSerializer implements ObjectSerializer {
   public static final AdderSerializer instance = new AdderSerializer();

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      if (var2 instanceof LongAdder) {
         var6.writeFieldValue('{', "value", ((LongAdder)var2).longValue());
         var6.write(125);
      } else if (var2 instanceof DoubleAdder) {
         var6.writeFieldValue('{', "value", ((DoubleAdder)var2).doubleValue());
         var6.write(125);
      }
   }
}

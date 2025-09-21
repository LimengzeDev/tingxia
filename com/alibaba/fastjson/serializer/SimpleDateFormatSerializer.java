package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;

public class SimpleDateFormatSerializer implements ObjectSerializer {
   private final String pattern;

   public SimpleDateFormatSerializer(String var1) {
      this.pattern = var1;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      if (var2 == null) {
         var1.out.writeNull();
      } else {
         var2 = var2;
         var3 = new SimpleDateFormat(this.pattern, var1.locale);
         var3.setTimeZone(var1.timeZone);
         var1.write(var3.format(var2));
      }
   }
}

package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONObject;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Date;

public class JSONLibDataFormatSerializer implements ObjectSerializer {
   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      if (var2 == null) {
         var1.out.writeNull();
      } else {
         var3 = (Date)var2;
         var2 = new JSONObject();
         var2.put("date", var3.getDate());
         var2.put("day", var3.getDay());
         var2.put("hours", var3.getHours());
         var2.put("minutes", var3.getMinutes());
         var2.put("month", var3.getMonth());
         var2.put("seconds", var3.getSeconds());
         var2.put("time", var3.getTime());
         var2.put("timezoneOffset", var3.getTimezoneOffset());
         var2.put("year", var3.getYear());
         var1.write(var2);
      }
   }
}

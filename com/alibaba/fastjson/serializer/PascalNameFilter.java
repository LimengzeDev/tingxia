package com.alibaba.fastjson.serializer;

public class PascalNameFilter implements NameFilter {
   @Override
   public String process(Object var1, String var2, Object var3) {
      var1 = var2;
      if (var2 != null) {
         if (var2.length() == 0) {
            var1 = var2;
         } else {
            char[] var5 = var2.toCharArray();
            var5[0] = Character.toUpperCase(var5[0]);
            var1 = new String(var5);
         }
      }

      return var1;
   }
}

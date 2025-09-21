package com.alibaba.fastjson.serializer;

import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;

public class DoubleSerializer implements ObjectSerializer {
   public static final DoubleSerializer instance = new DoubleSerializer();
   private DecimalFormat decimalFormat = null;

   public DoubleSerializer() {
   }

   public DoubleSerializer(String var1) {
      this(new DecimalFormat(var1));
   }

   public DoubleSerializer(DecimalFormat var1) {
      this.decimalFormat = var1;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var8 = var1.out;
      if (var2 == null) {
         var8.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         double var6 = (Double)var2;
         if (!Double.isNaN(var6) && !Double.isInfinite(var6)) {
            var2 = this.decimalFormat;
            if (var2 == null) {
               var8.writeDouble(var6, true);
            } else {
               var8.write(var2.format(var6));
            }
         } else {
            var8.writeNull();
         }
      }
   }
}

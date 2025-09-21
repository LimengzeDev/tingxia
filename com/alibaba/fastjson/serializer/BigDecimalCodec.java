package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;

public class BigDecimalCodec implements ObjectSerializer, ObjectDeserializer {
   static final BigDecimal HIGH = BigDecimal.valueOf(9007199254740991L);
   static final BigDecimal LOW = BigDecimal.valueOf(-9007199254740991L);
   public static final BigDecimalCodec instance = new BigDecimalCodec();

   public static <T> T deserialze(DefaultJSONParser var0) {
      JSONLexer var1 = var0.lexer;
      if (var1.token() == 2) {
         BigDecimal var5 = var1.decimalValue();
         var1.nextToken(16);
         return (T)var5;
      } else if (var1.token() == 3) {
         BigDecimal var4 = var1.decimalValue();
         var1.nextToken(16);
         return (T)var4;
      } else {
         Object var2 = var0.parse();
         if (var2 == null) {
            var2 = null;
         } else {
            var2 = TypeUtils.castToBigDecimal(var2);
         }

         return (T)var2;
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      try {
         return deserialze(var1);
      } catch (Exception var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append("parseDecimal error, field : ");
         var5.append(var3);
         throw new JSONException(var5.toString(), var4);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = var1.out;
      if (var2 == null) {
         var3.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         var2 = var2;
         int var6 = var2.scale();
         String var7;
         if (SerializerFeature.isEnabled(var5, var3.features, SerializerFeature.WriteBigDecimalAsPlain) && var6 >= -100 && var6 < 100) {
            var7 = var2.toPlainString();
         } else {
            var7 = var2.toString();
         }

         if (var6 == 0
            && var7.length() >= 16
            && SerializerFeature.isEnabled(var5, var3.features, SerializerFeature.BrowserCompatible)
            && (var2.compareTo(LOW) < 0 || var2.compareTo(HIGH) > 0)) {
            var3.writeString(var7);
            return;
         }

         var3.write(var7);
         if (var3.isEnabled(SerializerFeature.WriteClassName) && var4 != BigDecimal.class && var2.scale() == 0) {
            var3.write(46);
         }
      }
   }
}

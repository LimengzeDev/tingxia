package com.alibaba.fastjson.support.moneta;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import javax.money.Monetary;
import org.javamoney.moneta.Money;

public class MonetaCodec implements ObjectSerializer, ObjectDeserializer {
   public static final MonetaCodec instance = new MonetaCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONObject var6 = var1.parseObject();
      Object var4 = var6.get("currency");
      if (var4 instanceof JSONObject) {
         var4 = ((JSONObject)var4).getString("currencyCode");
      } else if (var4 instanceof String) {
         var4 = (String)var4;
      } else {
         var4 = null;
      }

      Object var7 = var6.get("numberStripped");
      if (!(var7 instanceof BigDecimal) && !(var7 instanceof Integer) && !(var7 instanceof BigInteger)) {
         throw new UnsupportedOperationException();
      } else {
         return (T)Money.of((Number)var7, Monetary.getCurrency((String)var4, new String[0]));
      }
   }

   @Override
   public int getFastMatchToken() {
      return 0;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var2 = var2;
      if (var2 == null) {
         var1.writeNull();
      } else {
         SerializeWriter var6 = var1.out;
         var6.writeFieldValue('{', "numberStripped", var2.getNumberStripped());
         var6.writeFieldValue(',', "currency", var2.getCurrency().getCurrencyCode());
         var6.write(125);
      }
   }
}

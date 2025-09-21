package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigInteger;

public class BigIntegerCodec implements ObjectSerializer, ObjectDeserializer {
   private static final BigInteger HIGH = BigInteger.valueOf(9007199254740991L);
   private static final BigInteger LOW = BigInteger.valueOf(-9007199254740991L);
   public static final BigIntegerCodec instance = new BigIntegerCodec();

   public static <T> T deserialze(DefaultJSONParser var0) {
      JSONLexer var1 = var0.lexer;
      if (var1.token() == 2) {
         String var4 = var1.numberString();
         var1.nextToken(16);
         if (var4.length() <= 65535) {
            return (T)(new BigInteger(var4));
         } else {
            throw new JSONException("decimal overflow");
         }
      } else {
         Object var2 = var0.parse();
         if (var2 == null) {
            var2 = null;
         } else {
            var2 = TypeUtils.castToBigInteger(var2);
         }

         return (T)var2;
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return deserialze(var1);
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      if (var2 == null) {
         var6.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         var2 = var2;
         var3 = var2.toString();
         if (var3.length() < 16
            || !SerializerFeature.isEnabled(var5, var6.features, SerializerFeature.BrowserCompatible)
            || var2.compareTo(LOW) >= 0 && var2.compareTo(HIGH) <= 0) {
            var6.write(var3);
         } else {
            var6.writeString(var3);
         }
      }
   }
}

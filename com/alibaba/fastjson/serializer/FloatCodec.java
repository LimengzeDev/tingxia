package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.text.NumberFormat;

public class FloatCodec implements ObjectSerializer, ObjectDeserializer {
   public static FloatCodec instance = new FloatCodec();
   private NumberFormat decimalFormat;

   public FloatCodec() {
   }

   public FloatCodec(String var1) {
      this(new DecimalFormat(var1));
   }

   public FloatCodec(DecimalFormat var1) {
      this.decimalFormat = var1;
   }

   public static <T> T deserialze(DefaultJSONParser var0) {
      JSONLexer var2 = var0.lexer;
      if (var2.token() == 2) {
         String var4 = var2.numberString();
         var2.nextToken(16);
         return (T)Float.parseFloat(var4);
      } else if (var2.token() == 3) {
         float var1 = var2.floatValue();
         var2.nextToken(16);
         return (T)var1;
      } else {
         Object var3 = var0.parse();
         return (T)(var3 == null ? null : TypeUtils.castToFloat(var3));
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      try {
         return deserialze(var1);
      } catch (Exception var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append("parseLong error, field : ");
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
      SerializeWriter var7 = var1.out;
      if (var2 == null) {
         var7.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         float var6 = (Float)var2;
         var2 = this.decimalFormat;
         if (var2 != null) {
            var7.write(var2.format((double)var6));
         } else {
            var7.writeFloat(var6, true);
         }
      }
   }
}

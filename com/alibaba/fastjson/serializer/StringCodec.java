package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;

public class StringCodec implements ObjectSerializer, ObjectDeserializer {
   public static StringCodec instance = new StringCodec();

   public static <T> T deserialze(DefaultJSONParser var0) {
      JSONLexer var1 = var0.getLexer();
      if (var1.token() == 4) {
         String var4 = var1.stringVal();
         var1.nextToken(16);
         return (T)var4;
      } else if (var1.token() == 2) {
         String var3 = var1.numberString();
         var1.nextToken(16);
         return (T)var3;
      } else {
         Object var2 = var0.parse();
         return (T)(var2 == null ? null : var2.toString());
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var2 == StringBuffer.class) {
         JSONLexer var9 = var1.lexer;
         if (var9.token() == 4) {
            String var7 = var9.stringVal();
            var9.nextToken(16);
            return (T)(new StringBuffer(var7));
         } else {
            Object var6 = var1.parse();
            return (T)(var6 == null ? null : new StringBuffer(var6.toString()));
         }
      } else if (var2 == StringBuilder.class) {
         JSONLexer var8 = var1.lexer;
         if (var8.token() == 4) {
            String var5 = var8.stringVal();
            var8.nextToken(16);
            return (T)(new StringBuilder(var5));
         } else {
            Object var4 = var1.parse();
            return (T)(var4 == null ? null : new StringBuilder(var4.toString()));
         }
      } else {
         return deserialze(var1);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 4;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      this.write(var1, (String)var2);
   }

   public void write(JSONSerializer var1, String var2) {
      SerializeWriter var3 = var1.out;
      if (var2 == null) {
         var3.writeNull(SerializerFeature.WriteNullStringAsEmpty);
      } else {
         var3.writeString(var2);
      }
   }
}

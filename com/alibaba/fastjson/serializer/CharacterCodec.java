package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;

public class CharacterCodec implements ObjectSerializer, ObjectDeserializer {
   public static final CharacterCodec instance = new CharacterCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      Object var4 = var1.parse();
      if (var4 == null) {
         var4 = null;
      } else {
         var4 = TypeUtils.castToChar(var4);
      }

      return (T)var4;
   }

   @Override
   public int getFastMatchToken() {
      return 4;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      var2 = var2;
      if (var2 == null) {
         var6.writeString("");
      } else {
         if (var2 == 0) {
            var6.writeString("\u0000");
         } else {
            var6.writeString(var2.toString());
         }
      }
   }
}

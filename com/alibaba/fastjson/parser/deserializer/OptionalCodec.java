package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;

public class OptionalCodec implements ObjectSerializer, ObjectDeserializer {
   public static OptionalCodec instance = new OptionalCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var2 == OptionalInt.class) {
         Integer var7 = TypeUtils.castToInt(var1.parseObject(Integer.class));
         return (T)(var7 == null ? OptionalInt.empty() : OptionalInt.of(var7));
      } else if (var2 == OptionalLong.class) {
         Long var6 = TypeUtils.castToLong(var1.parseObject(Long.class));
         return (T)(var6 == null ? OptionalLong.empty() : OptionalLong.of(var6));
      } else if (var2 == OptionalDouble.class) {
         Double var5 = TypeUtils.castToDouble(var1.parseObject(Double.class));
         return (T)(var5 == null ? OptionalDouble.empty() : OptionalDouble.of(var5));
      } else {
         Object var4 = var1.parseObject(TypeUtils.unwrapOptional(var2));
         return (T)(var4 == null ? Optional.empty() : Optional.<Object>of(var4));
      }
   }

   @Override
   public int getFastMatchToken() {
      return 12;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      if (var2 == null) {
         var1.writeNull();
      } else if (var2 instanceof Optional) {
         var2 = (Optional)var2;
         if (var2.isPresent()) {
            var2 = var2.get();
         } else {
            var2 = null;
         }

         var1.write(var2);
      } else if (var2 instanceof OptionalDouble) {
         var2 = var2;
         if (var2.isPresent()) {
            var1.write(var2.getAsDouble());
         } else {
            var1.writeNull();
         }
      } else if (var2 instanceof OptionalInt) {
         OptionalInt var10 = (OptionalInt)var2;
         if (var10.isPresent()) {
            var5 = var10.getAsInt();
            var1.out.writeInt(var5);
         } else {
            var1.writeNull();
         }
      } else if (var2 instanceof OptionalLong) {
         OptionalLong var9 = (OptionalLong)var2;
         if (var9.isPresent()) {
            long var6 = var9.getAsLong();
            var1.out.writeLong(var6);
         } else {
            var1.writeNull();
         }
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("not support optional : ");
         var8.append(var2.getClass());
         throw new JSONException(var8.toString());
      }
   }
}

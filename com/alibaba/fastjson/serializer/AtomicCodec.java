package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public class AtomicCodec implements ObjectSerializer, ObjectDeserializer {
   public static final AtomicCodec instance = new AtomicCodec();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      if (var1.lexer.token() == 8) {
         var1.lexer.nextToken(16);
         return null;
      } else {
         var3 = new JSONArray();
         var1.parseArray(var3);
         int var4 = 0;
         byte var5 = 0;
         if (var2 == AtomicIntegerArray.class) {
            AtomicIntegerArray var7 = new AtomicIntegerArray(var3.size());

            for (int var9 = var5; var9 < var3.size(); var9++) {
               var7.set(var9, var3.getInteger(var9));
            }

            return (T)var7;
         } else {
            for (var6 = new AtomicLongArray(var3.size()); var4 < var3.size(); var4++) {
               var6.set(var4, var3.getLong(var4));
            }

            return (T)var6;
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 14;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = var1.out;
      if (var2 instanceof AtomicInteger) {
         var3.writeInt(((AtomicInteger)var2).get());
      } else if (var2 instanceof AtomicLong) {
         var3.writeLong(((AtomicLong)var2).get());
      } else if (var2 instanceof AtomicBoolean) {
         String var13;
         if (((AtomicBoolean)var2).get()) {
            var13 = "true";
         } else {
            var13 = "false";
         }

         var3.append(var13);
      } else if (var2 == null) {
         var3.writeNull(SerializerFeature.WriteNullListAsEmpty);
      } else {
         boolean var10 = var2 instanceof AtomicIntegerArray;
         int var6 = 0;
         var5 = 0;
         if (var10) {
            AtomicIntegerArray var12 = (AtomicIntegerArray)var2;
            var6 = var12.length();
            var3.write(91);

            while (var5 < var6) {
               int var18 = var12.get(var5);
               if (var5 != 0) {
                  var3.write(44);
               }

               var3.writeInt(var18);
               var5++;
            }

            var3.write(93);
         } else {
            AtomicLongArray var11 = (AtomicLongArray)var2;
            int var7 = var11.length();
            var3.write(91);

            for (int var16 = var6; var16 < var7; var16++) {
               long var8 = var11.get(var16);
               if (var16 != 0) {
                  var3.write(44);
               }

               var3.writeLong(var8);
            }

            var3.write(93);
         }
      }
   }
}

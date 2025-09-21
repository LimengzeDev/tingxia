package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class IntegerCodec implements ObjectSerializer, ObjectDeserializer {
   public static IntegerCodec instance = new IntegerCodec();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;
      int var4 = var5.token();
      if (var4 == 8) {
         var5.nextToken(16);
         return null;
      } else {
         Exception var10000;
         if (var4 == 2) {
            try {
               var4 = var5.intValue();
               var5.nextToken(16);
               Integer var10 = var4;
               return (T)(var2 == AtomicInteger.class ? new AtomicInteger(var10) : var10);
            } catch (Exception var6) {
               var10000 = var6;
               boolean var10001 = false;
            }
         } else if (var4 == 3) {
            try {
               Integer var19 = TypeUtils.intValue(var5.decimalValue());
               var5.nextToken(16);
               return (T)(var2 == AtomicInteger.class ? new AtomicInteger(var19) : var19);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var16 = false;
            }
         } else if (var4 == 12) {
            try {
               JSONObject var15 = new JSONObject(true);
               var1.parseObject((Map)var15);
               Integer var20 = TypeUtils.castToInt(var15);
               return (T)(var2 == AtomicInteger.class ? new AtomicInteger(var20) : var20);
            } catch (Exception var8) {
               var10000 = var8;
               boolean var17 = false;
            }
         } else {
            try {
               Integer var21 = TypeUtils.castToInt(var1.parse());
               return (T)(var2 == AtomicInteger.class ? new AtomicInteger(var21) : var21);
            } catch (Exception var9) {
               var10000 = var9;
               boolean var18 = false;
            }
         }

         Exception var13 = var10000;
         String var11 = "parseInt error";
         if (var3 != null) {
            StringBuilder var12 = new StringBuilder();
            var12.append("parseInt error");
            var12.append(", field : ");
            var12.append(var3);
            var11 = var12.toString();
         }

         throw new JSONException(var11, var13);
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      var3 = (Number)var2;
      if (var3 == null) {
         var6.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         if (var2 instanceof Long) {
            var6.writeLong(var3.longValue());
         } else {
            var6.writeInt(var3.intValue());
         }

         if (var6.isEnabled(SerializerFeature.WriteClassName)) {
            var2 = var3.getClass();
            if (var2 == Byte.class) {
               var6.write(66);
            } else if (var2 == Short.class) {
               var6.write(83);
            }
         }
      }
   }
}

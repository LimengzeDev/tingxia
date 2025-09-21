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
import java.util.concurrent.atomic.AtomicLong;

public class LongCodec implements ObjectSerializer, ObjectDeserializer {
   public static LongCodec instance = new LongCodec();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var7 = var1.lexer;

      label54: {
         Exception var10000;
         label53: {
            int var4;
            try {
               var4 = var7.token();
            } catch (Exception var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label53;
            }

            if (var4 == 2) {
               try {
                  long var5 = var7.longValue();
                  var7.nextToken(16);
                  var13 = var5;
                  break label54;
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var21 = false;
               }
            } else if (var4 == 3) {
               try {
                  var13 = TypeUtils.longValue(var7.decimalValue());
                  var7.nextToken(16);
                  break label54;
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var22 = false;
               }
            } else {
               label48: {
                  if (var4 == 12) {
                     try {
                        JSONObject var20 = new JSONObject(true);
                        var1.parseObject((Map)var20);
                        var14 = TypeUtils.castToLong(var20);
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var23 = false;
                        break label48;
                     }

                     var3 = var14;
                  } else {
                     try {
                        var16 = TypeUtils.castToLong(var1.parse());
                     } catch (Exception var10) {
                        var10000 = var10;
                        boolean var24 = false;
                        break label48;
                     }

                     var3 = var16;
                  }

                  var13 = var3;
                  if (var3 == null) {
                     return null;
                  }
                  break label54;
               }
            }
         }

         Exception var15 = var10000;
         StringBuilder var17 = new StringBuilder();
         var17.append("parseLong error, field : ");
         var17.append(var3);
         throw new JSONException(var17.toString(), var15);
      }

      var3 = var13;
      if (var2 == AtomicLong.class) {
         var3 = new AtomicLong(var13);
      }

      return (T)var3;
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var8 = var1.out;
      if (var2 == null) {
         var8.writeNull(SerializerFeature.WriteNullNumberAsZero);
      } else {
         long var6 = (Long)var2;
         var8.writeLong(var6);
         if (var8.isEnabled(SerializerFeature.WriteClassName) && var6 <= 2147483647L && var6 >= -2147483648L && var4 != Long.class && var4 != long.class) {
            var8.write(76);
         }
      }
   }
}

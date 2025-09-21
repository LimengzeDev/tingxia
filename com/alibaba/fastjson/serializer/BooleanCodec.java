package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

public class BooleanCodec implements ObjectSerializer, ObjectDeserializer {
   public static final BooleanCodec instance = new BooleanCodec();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var5 = var1.lexer;

      Exception var10000;
      label82: {
         try {
            if (var5.token() == 6) {
               var5.nextToken(16);
               Boolean var26 = Boolean.TRUE;
               return (T)(var2 == AtomicBoolean.class ? new AtomicBoolean(var26) : var26);
            }
         } catch (Exception var12) {
            var10000 = var12;
            boolean var10001 = false;
            break label82;
         }

         try {
            if (var5.token() == 7) {
               var5.nextToken(16);
               Boolean var25 = Boolean.FALSE;
               return (T)(var2 == AtomicBoolean.class ? new AtomicBoolean(var25) : var25);
            }
         } catch (Exception var11) {
            var10000 = var11;
            boolean var17 = false;
            break label82;
         }

         int var4;
         label83: {
            try {
               if (var5.token() == 2) {
                  var4 = var5.intValue();
                  var5.nextToken(16);
                  break label83;
               }
            } catch (Exception var10) {
               var10000 = var10;
               boolean var18 = false;
               break label82;
            }

            try {
               var13 = var1.parse();
            } catch (Exception var9) {
               var10000 = var9;
               boolean var19 = false;
               break label82;
            }

            if (var13 == null) {
               return null;
            }

            try {
               Boolean var14 = TypeUtils.castToBoolean(var13);
               return (T)(var2 == AtomicBoolean.class ? new AtomicBoolean(var14) : var14);
            } catch (Exception var8) {
               var10000 = var8;
               boolean var20 = false;
               break label82;
            }
         }

         if (var4 == 1) {
            try {
               Boolean var23 = Boolean.TRUE;
               return (T)(var2 == AtomicBoolean.class ? new AtomicBoolean(var23) : var23);
            } catch (Exception var6) {
               var10000 = var6;
               boolean var21 = false;
            }
         } else {
            try {
               Boolean var24 = Boolean.FALSE;
               return (T)(var2 == AtomicBoolean.class ? new AtomicBoolean(var24) : var24);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var22 = false;
            }
         }
      }

      Exception var15 = var10000;
      StringBuilder var16 = new StringBuilder();
      var16.append("parseBoolean error, field : ");
      var16.append(var3);
      throw new JSONException(var16.toString(), var15);
   }

   @Override
   public int getFastMatchToken() {
      return 6;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var6 = var1.out;
      var2 = var2;
      if (var2 == null) {
         var6.writeNull(SerializerFeature.WriteNullBooleanAsFalse);
      } else {
         if (var2) {
            var6.write("true");
         } else {
            var6.write("false");
         }
      }
   }
}

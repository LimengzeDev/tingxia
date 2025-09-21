package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

public class CharArrayCodec implements ObjectDeserializer {
   public static <T> T deserialze(DefaultJSONParser var0) {
      JSONLexer var3 = var0.lexer;
      if (var3.token() == 4) {
         String var10 = var3.stringVal();
         var3.nextToken(16);
         return (T)var10.toCharArray();
      } else if (var3.token() == 2) {
         Number var9 = var3.integerValue();
         var3.nextToken(16);
         return (T)var9.toString().toCharArray();
      } else {
         Collection var5 = (Collection)var0.parse();
         if (var5 instanceof String) {
            return (T)((String)var5).toCharArray();
         } else if (!(var5 instanceof Collection)) {
            if (var5 == null) {
               var5 = null;
            } else {
               var5 = JSON.toJSONString(var5).toCharArray();
            }

            return (T)var5;
         } else {
            var5 = var5;
            Iterator var12 = var5.iterator();

            boolean var1;
            while (true) {
               boolean var2 = var12.hasNext();
               var1 = true;
               if (!var2) {
                  break;
               }

               Object var4 = var12.next();
               if (var4 instanceof String && ((String)var4).length() != 1) {
                  var1 = false;
                  break;
               }
            }

            if (!var1) {
               throw new JSONException("can not cast to char[]");
            } else {
               char[] var13 = new char[var5.size()];
               Iterator var7 = var5.iterator();

               for (int var11 = 0; var7.hasNext(); var11++) {
                  var13[var11] = ((String)var7.next()).charAt(0);
               }

               return (T)var13;
            }
         }
      }
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return deserialze(var1);
   }

   @Override
   public int getFastMatchToken() {
      return 4;
   }
}

package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONPObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexerBase;
import java.lang.reflect.Type;

public class JSONPDeserializer implements ObjectDeserializer {
   public static final JSONPDeserializer instance = new JSONPDeserializer();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexerBase var6 = (JSONLexerBase)var1.getLexer();
      var3 = var6.scanSymbolUnQuoted(var1.getSymbolTable());
      var6.nextToken();
      int var5 = var6.token();
      int var4 = var5;
      String var10 = var3;
      if (var5 == 25) {
         String var11 = var6.scanSymbolUnQuoted(var1.getSymbolTable());
         StringBuilder var7 = new StringBuilder();
         var7.append(var3);
         var7.append(".");
         var3 = var7.toString();
         var7 = new StringBuilder();
         var7.append(var3);
         var7.append(var11);
         var10 = var7.toString();
         var6.nextToken();
         var4 = var6.token();
      }

      JSONPObject var12 = new JSONPObject(var10);
      if (var4 != 10) {
         StringBuilder var9 = new StringBuilder();
         var9.append("illegal jsonp : ");
         var9.append(var6.info());
         throw new JSONException(var9.toString());
      } else {
         var6.nextToken();

         while (true) {
            var12.addParameter(var1.parse());
            var4 = var6.token();
            if (var4 != 16) {
               if (var4 == 11) {
                  var6.nextToken();
                  if (var6.token() == 24) {
                     var6.nextToken();
                  }

                  return (T)var12;
               } else {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("illegal jsonp : ");
                  var8.append(var6.info());
                  throw new JSONException(var8.toString());
               }
            }

            var6.nextToken();
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 0;
   }
}

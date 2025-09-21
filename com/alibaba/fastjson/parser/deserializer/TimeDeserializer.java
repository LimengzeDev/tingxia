package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;

public class TimeDeserializer implements ObjectDeserializer {
   public static final TimeDeserializer instance = new TimeDeserializer();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var12 = var1.lexer;
      if (var12.token() == 16) {
         var12.nextToken(4);
         if (var12.token() == 4) {
            var12.nextTokenWithColon(2);
            if (var12.token() == 2) {
               long var14 = var12.longValue();
               var12.nextToken(13);
               if (var12.token() == 13) {
                  var12.nextToken(16);
                  return (T)(new Time(var14));
               } else {
                  throw new JSONException("syntax error");
               }
            } else {
               throw new JSONException("syntax error");
            }
         } else {
            throw new JSONException("syntax error");
         }
      } else {
         JSONScanner var10 = (JSONScanner)var1.parse();
         if (var10 == null) {
            return null;
         } else if (var10 instanceof Time) {
            return (T)var10;
         } else if (var10 instanceof BigDecimal) {
            return (T)(new Time(TypeUtils.longValue((BigDecimal)var10)));
         } else if (var10 instanceof Number) {
            return (T)(new Time(((Number)var10).longValue()));
         } else if (var10 instanceof String) {
            String var13 = (String)var10;
            if (var13.length() == 0) {
               return null;
            } else {
               var10 = new JSONScanner(var13);
               long var8;
               if (var10.scanISO8601DateIfMatch()) {
                  var8 = var10.getCalendar().getTimeInMillis();
               } else {
                  boolean var6 = false;
                  int var5 = 0;

                  boolean var4;
                  while (true) {
                     if (var5 >= var13.length()) {
                        var4 = true;
                        break;
                     }

                     char var7 = var13.charAt(var5);
                     var4 = var6;
                     if (var7 < '0') {
                        break;
                     }

                     if (var7 > '9') {
                        var4 = var6;
                        break;
                     }

                     var5++;
                  }

                  if (!var4) {
                     var10.close();
                     return (T)Time.valueOf(var13);
                  }

                  var8 = Long.parseLong(var13);
               }

               var10.close();
               return (T)(new Time(var8));
            }
         } else {
            throw new JSONException("parse error");
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }
}

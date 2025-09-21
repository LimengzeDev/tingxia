package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public abstract class AbstractDateDeserializer extends ContextObjectDeserializer implements ObjectDeserializer {
   protected abstract <T> T cast(DefaultJSONParser var1, Type var2, Object var3, Object var4);

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return this.deserialze(var1, var2, var3, null, 0);
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, String var4, int var5) {
      JSONLexer var15 = var1.lexer;
      var5 = var15.token();
      SimpleDateFormat var10 = null;
      Object var14 = null;
      Object var11;
      Object var24;
      if (var5 == 2) {
         long var8 = var15.longValue();
         var15.nextToken(16);
         long var6 = var8;
         if ("unixtime".equals(var4)) {
            var6 = var8 * 1000L;
         }

         var24 = var6;
         var11 = var2;
      } else if (var15.token() == 4) {
         String var13 = var15.stringVal();
         var10 = var14;
         if (var4 != null) {
            if ("yyyy-MM-dd HH:mm:ss.SSSSSSSSS".equals(var4) && var2 instanceof Class && ((Class)var2).getName().equals("java.sql.Timestamp")) {
               return (T)TypeUtils.castToTimestamp(var13);
            }

            try {
               var10 = new SimpleDateFormat(var4, var1.lexer.getLocale());
            } catch (IllegalArgumentException var22) {
               if (var4.contains("T")) {
                  String var33 = var4.replaceAll("T", "'T'");

                  try {
                     var10 = new SimpleDateFormat(var33, var1.lexer.getLocale());
                  } catch (IllegalArgumentException var20) {
                     throw var22;
                  }
               } else {
                  var10 = null;
               }
            }

            if (JSON.defaultTimeZone != null) {
               var10.setTimeZone(var1.lexer.getTimeZone());
            }

            Date var12;
            try {
               var12 = var10.parse(var13);
            } catch (ParseException var19) {
               var12 = null;
            }

            var11 = var12;
            if (var12 == null) {
               var11 = var12;
               if (JSON.defaultLocale == Locale.CHINA) {
                  label122: {
                     try {
                        var11 = new SimpleDateFormat(var4, Locale.US);
                     } catch (IllegalArgumentException var21) {
                        if (!var4.contains("T")) {
                           break label122;
                        }

                        String var34 = var4.replaceAll("T", "'T'");

                        try {
                           var10 = new SimpleDateFormat(var34, var1.lexer.getLocale());
                           break label122;
                        } catch (IllegalArgumentException var18) {
                           throw var21;
                        }
                     }

                     var10 = (SimpleDateFormat)var11;
                  }

                  var10.setTimeZone(var1.lexer.getTimeZone());

                  try {
                     var11 = var10.parse(var13);
                  } catch (ParseException var17) {
                     var11 = null;
                  }
               }
            }

            if (var11 == null) {
               var10 = var14;
               if (var4.equals("yyyy-MM-dd'T'HH:mm:ss.SSS")) {
                  var10 = var14;
                  if (var13.length() == 19) {
                     try {
                        var24 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", JSON.defaultLocale);
                        var24.setTimeZone(JSON.defaultTimeZone);
                        var10 = var24.parse(var13);
                     } catch (ParseException var16) {
                        var10 = var14;
                     }
                  }
               }
            } else {
               var10 = var11;
            }
         }

         var24 = (SimpleDateFormat)var10;
         var11 = var2;
         if (var10 == null) {
            var15.nextToken(16);
            var24 = var13;
            if (var15.isEnabled(Feature.AllowISO8601DateFormat)) {
               JSONScanner var35 = new JSONScanner(var13);
               var24 = var13;
               if (var35.scanISO8601DateIfMatch()) {
                  var24 = var35.getCalendar().getTime();
               }

               var35.close();
            }

            var11 = var2;
         }
      } else if (var15.token() == 8) {
         var15.nextToken();
         var24 = var10;
         var11 = var2;
      } else if (var15.token() == 12) {
         var15.nextToken();
         if (var15.token() != 4) {
            throw new JSONException("syntax error");
         }

         String var26 = var15.stringVal();
         var10 = (SimpleDateFormat)var2;
         if (JSON.DEFAULT_TYPE_KEY.equals(var26)) {
            var15.nextToken();
            var1.accept(17);
            String var27 = var15.stringVal();
            Class var28 = var1.getConfig().checkAutoType(var27, null, var15.getFeatures());
            if (var28 != null) {
               var2 = var28;
            }

            var1.accept(4);
            var1.accept(16);
            var10 = (SimpleDateFormat)var2;
         }

         var15.nextTokenWithColon(2);
         if (var15.token() != 2) {
            StringBuilder var23 = new StringBuilder();
            var23.append("syntax error : ");
            var23.append(var15.tokenName());
            throw new JSONException(var23.toString());
         }

         long var30 = var15.longValue();
         var15.nextToken();
         var24 = var30;
         var1.accept(13);
         var11 = var10;
      } else if (var1.getResolveStatus() == 2) {
         var1.setResolveStatus(0);
         var1.accept(16);
         if (var15.token() != 4) {
            throw new JSONException("syntax error");
         }

         if (!"val".equals(var15.stringVal())) {
            throw new JSONException("syntax error");
         }

         var15.nextToken();
         var1.accept(17);
         var24 = (SimpleDateFormat)var1.parse();
         var1.accept(13);
         var11 = var2;
      } else {
         var24 = (SimpleDateFormat)var1.parse();
         var11 = var2;
      }

      return this.cast(var1, (Type)var11, var3, var24);
   }
}

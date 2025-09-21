package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;

public class SqlDateDeserializer extends AbstractDateDeserializer implements ObjectDeserializer {
   public static final SqlDateDeserializer instance = new SqlDateDeserializer();
   public static final SqlDateDeserializer instance_timestamp = new SqlDateDeserializer(true);
   private boolean timestamp = false;

   public SqlDateDeserializer() {
   }

   public SqlDateDeserializer(boolean var1) {
      this.timestamp = true;
   }

   @Override
   protected <T> T cast(DefaultJSONParser var1, Type var2, Object var3, Object var4) {
      if (this.timestamp) {
         return this.castTimestamp(var1, var2, var3, var4);
      } else if (var4 == null) {
         return null;
      } else {
         Date var11;
         if (var4 instanceof java.util.Date) {
            var11 = new Date(((java.util.Date)var4).getTime());
         } else if (var4 instanceof BigDecimal) {
            var11 = new Date(TypeUtils.longValue((BigDecimal)var4));
         } else {
            if (!(var4 instanceof Number)) {
               if (!(var4 instanceof String)) {
                  StringBuilder var14 = new StringBuilder();
                  var14.append("parse error : ");
                  var14.append(var4);
                  throw new JSONException(var14.toString());
               }

               var3 = (String)var4;
               if (var3.length() == 0) {
                  return null;
               }

               JSONScanner var15 = new JSONScanner(var3);

               try {
                  if (var15.scanISO8601DateIfMatch()) {
                     long var17 = var15.getCalendar().getTimeInMillis();
                     return (T)(new Date(var17));
                  }

                  DateFormat var12 = var1.getDateFormat();

                  try {
                     var13 = new Date(var12.parse(var3).getTime());
                  } catch (ParseException var9) {
                     long var5 = Long.parseLong(var3);
                     return (T)(new Date(var5));
                  }
               } finally {
                  var15.close();
               }

               return (T)var13;
            }

            var11 = new Date(((Number)var4).longValue());
         }

         return (T)var11;
      }
   }

   protected <T> T castTimestamp(DefaultJSONParser var1, Type var2, Object var3, Object var4) {
      if (var4 == null) {
         return null;
      } else if (var4 instanceof java.util.Date) {
         return (T)(new Timestamp(((java.util.Date)var4).getTime()));
      } else if (var4 instanceof BigDecimal) {
         return (T)(new Timestamp(TypeUtils.longValue((BigDecimal)var4)));
      } else if (var4 instanceof Number) {
         return (T)(new Timestamp(((Number)var4).longValue()));
      } else if (!(var4 instanceof String)) {
         throw new JSONException("parse error");
      } else {
         var3 = var4;
         if (var3.length() == 0) {
            return null;
         } else {
            JSONScanner var14 = new JSONScanner(var3);

            try {
               if (var3.length() > 19
                  && var3.charAt(4) == '-'
                  && var3.charAt(7) == '-'
                  && var3.charAt(10) == ' '
                  && var3.charAt(13) == ':'
                  && var3.charAt(16) == ':'
                  && var3.charAt(19) == '.') {
                  var4 = var1.getDateFomartPattern();
                  if (var4.length() != var3.length() && var4 == JSON.DEFFAULT_DATE_FORMAT) {
                     return (T)Timestamp.valueOf(var3);
                  }
               }

               if (var14.scanISO8601DateIfMatch(false)) {
                  long var17 = var14.getCalendar().getTimeInMillis();
                  return (T)(new Timestamp(var17));
               } else {
                  DateFormat var11 = var1.getDateFormat();

                  try {
                     return (T)(new Timestamp(var11.parse(var3).getTime()));
                  } catch (ParseException var9) {
                     long var5 = Long.parseLong(var3);
                     return (T)(new Timestamp(var5));
                  }
               }
            } finally {
               var14.close();
            }
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }
}

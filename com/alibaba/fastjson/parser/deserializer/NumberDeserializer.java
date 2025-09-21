package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;

public class NumberDeserializer implements ObjectDeserializer {
   public static final NumberDeserializer instance = new NumberDeserializer();

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      JSONLexer var8 = var1.lexer;
      if (var8.token() == 2) {
         if (var2 != double.class && var2 != Double.class) {
            long var5 = var8.longValue();
            var8.nextToken(16);
            if (var2 != short.class && var2 != Short.class) {
               if (var2 != byte.class && var2 != Byte.class) {
                  return (T)(var5 >= -2147483648L && var5 <= 2147483647L ? (int)var5 : var5);
               } else if (var5 <= 127L && var5 >= -128L) {
                  return (T)(byte)((int)var5);
               } else {
                  StringBuilder var20 = new StringBuilder();
                  var20.append("short overflow : ");
                  var20.append(var5);
                  throw new JSONException(var20.toString());
               }
            } else if (var5 <= 32767L && var5 >= -32768L) {
               return (T)(short)((int)var5);
            } else {
               StringBuilder var19 = new StringBuilder();
               var19.append("short overflow : ");
               var19.append(var5);
               throw new JSONException(var19.toString());
            }
         } else {
            String var18 = var8.numberString();
            var8.nextToken(16);
            return (T)Double.parseDouble(var18);
         }
      } else if (var8.token() == 3) {
         if (var2 == double.class || var2 == Double.class) {
            String var17 = var8.numberString();
            var8.nextToken(16);
            return (T)Double.parseDouble(var17);
         } else if (var2 == short.class || var2 == Short.class) {
            BigDecimal var16 = var8.decimalValue();
            var8.nextToken(16);
            return (T)TypeUtils.shortValue(var16);
         } else if (var2 != byte.class && var2 != Byte.class) {
            BigDecimal var15 = var8.decimalValue();
            var8.nextToken(16);
            return (T)(var8.isEnabled(Feature.UseBigDecimal) ? var15 : var15.doubleValue());
         } else {
            BigDecimal var14 = var8.decimalValue();
            var8.nextToken(16);
            return (T)TypeUtils.byteValue(var14);
         }
      } else {
         int var4 = var8.token();
         Object var7 = null;
         if (var4 == 18 && "NaN".equals(var8.stringVal())) {
            var8.nextToken();
            Object var13;
            if (var2 == Double.class) {
               var13 = Double.NaN;
            } else {
               var13 = var7;
               if (var2 == Float.class) {
                  var13 = Float.NaN;
               }
            }

            return (T)var13;
         } else {
            Object var12 = var1.parse();
            if (var12 == null) {
               return null;
            } else if (var2 == double.class || var2 == Double.class) {
               try {
                  return (T)TypeUtils.castToDouble(var12);
               } catch (Exception var11) {
                  StringBuilder var23 = new StringBuilder();
                  var23.append("parseDouble error, field : ");
                  var23.append(var3);
                  throw new JSONException(var23.toString(), var11);
               }
            } else if (var2 == short.class || var2 == Short.class) {
               try {
                  return (T)TypeUtils.castToShort(var12);
               } catch (Exception var10) {
                  StringBuilder var22 = new StringBuilder();
                  var22.append("parseShort error, field : ");
                  var22.append(var3);
                  throw new JSONException(var22.toString(), var10);
               }
            } else if (var2 != byte.class && var2 != Byte.class) {
               return (T)TypeUtils.castToBigDecimal(var12);
            } else {
               try {
                  return (T)TypeUtils.castToByte(var12);
               } catch (Exception var9) {
                  StringBuilder var21 = new StringBuilder();
                  var21.append("parseByte error, field : ");
                  var21.append(var3);
                  throw new JSONException(var21.toString(), var9);
               }
            }
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }
}

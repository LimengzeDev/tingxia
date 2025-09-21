package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.parser.deserializer.AbstractDateDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

public class DateCodec extends AbstractDateDeserializer implements ObjectSerializer, ObjectDeserializer {
   public static final DateCodec instance = new DateCodec();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T cast(DefaultJSONParser var1, Type var2, Object var3, Object var4) {
      Object var6 = null;
      if (var4 == null) {
         return null;
      } else if (var4 instanceof Date) {
         return (T)var4;
      } else if (var4 instanceof BigDecimal) {
         return (T)(new Date(TypeUtils.longValue((BigDecimal)var4)));
      } else if (var4 instanceof Number) {
         return (T)(new Date(((Number)var4).longValue()));
      } else if (var4 instanceof String) {
         var4 = var4;
         if (var4.length() == 0) {
            return null;
         } else {
            var3 = var4;
            if (var4.length() == 23) {
               var3 = var4;
               if (var4.endsWith(" 000")) {
                  var3 = var4.substring(0, 19);
               }
            }

            JSONScanner var44 = new JSONScanner(var3);

            Throwable var10000;
            label569: {
               label548: {
                  try {
                     if (!var44.scanISO8601DateIfMatch(false)) {
                        break label548;
                     }

                     var32 = var44.getCalendar();
                  } catch (Throwable var31) {
                     var10000 = var31;
                     boolean var10001 = false;
                     break label569;
                  }

                  if (var2 == Calendar.class) {
                     var44.close();
                     return (T)var32;
                  }

                  try {
                     var34 = var32.getTime();
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var49 = false;
                     break label569;
                  }

                  var44.close();
                  return (T)var34;
               }

               var44.close();
               var4 = var1.getDateFomartPattern();
               boolean var5;
               if (var3.length() == var4.length()
                  || var3.length() == 22 && var4.equals("yyyyMMddHHmmssSSSZ")
                  || var3.indexOf(84) != -1 && var4.contains("'T'") && var3.length() + 2 == var4.length()) {
                  var5 = 1;
               } else {
                  var5 = 0;
               }

               if (var5) {
                  DateFormat var35 = var1.getDateFormat();

                  try {
                     return (T)var35.parse(var3);
                  } catch (ParseException var29) {
                  }
               }

               String var36 = var3;
               if (var3.startsWith("/Date(")) {
                  var36 = var3;
                  if (var3.endsWith(")/")) {
                     var36 = var3.substring(6, var3.length() - 2);
                  }
               }

               Date var41 = (Date)var6;
               if (!"0000-00-00".equals(var36)) {
                  var41 = (Date)var6;
                  if (!"0000-00-00T00:00:00".equalsIgnoreCase(var36)) {
                     if ("0001-01-01T00:00:00+08:00".equalsIgnoreCase(var36)) {
                        var41 = (Date)var6;
                     } else {
                        var5 = var36.lastIndexOf(124);
                        if (var5 > 20) {
                           TimeZone var46 = TimeZone.getTimeZone(var36.substring(var5 + 1));
                           if (!"GMT".equals(var46.getID())) {
                              JSONScanner var42 = new JSONScanner(var36.substring(0, var5));

                              label490: {
                                 label552: {
                                    try {
                                       if (!var42.scanISO8601DateIfMatch(false)) {
                                          break label490;
                                       }

                                       var37 = var42.getCalendar();
                                       var37.setTimeZone(var46);
                                    } catch (Throwable var28) {
                                       var10000 = var28;
                                       boolean var50 = false;
                                       break label552;
                                    }

                                    if (var2 == Calendar.class) {
                                       var42.close();
                                       return (T)var37;
                                    }

                                    try {
                                       var39 = var37.getTime();
                                    } catch (Throwable var27) {
                                       var10000 = var27;
                                       boolean var51 = false;
                                       break label552;
                                    }

                                    var42.close();
                                    return (T)var39;
                                 }

                                 Throwable var38 = var10000;
                                 var42.close();
                                 throw var38;
                              }

                              var42.close();
                           }
                        }

                        var41 = new Date(Long.parseLong(var36));
                     }
                  }
               }

               return (T)var41;
            }

            Throwable var33 = var10000;
            var44.close();
            throw var33;
         }
      } else {
         throw new JSONException("parse error");
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var17 = var1.out;
      if (var2 == null) {
         var17.writeNull();
      } else {
         Class var18 = var2.getClass();
         if (var18 == java.sql.Date.class && !var17.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
            long var15 = ((java.sql.Date)var2).getTime();
            if ((var15 + (long)var1.timeZone.getOffset(var15)) % 86400000L == 0L
               && !SerializerFeature.isEnabled(var17.features, var5, SerializerFeature.WriteClassName)) {
               var17.writeString(var2.toString());
               return;
            }
         }

         if (var18 == Time.class) {
            long var29 = ((Time)var2).getTime();
            if ("unixtime".equals(var1.getDateFormatPattern())) {
               var17.writeLong(var29 / 1000L);
               return;
            }

            if ("millis".equals(var1.getDateFormatPattern())) {
               var17.writeLong(var29);
               return;
            }

            if (var29 < 86400000L) {
               var17.writeString(var2.toString());
               return;
            }
         }

         int var7;
         if (var18 == Timestamp.class) {
            var7 = ((Timestamp)var2).getNanos();
         } else {
            var7 = 0;
         }

         if (var2 instanceof Date) {
            var3 = (Date)var2;
         } else {
            var3 = TypeUtils.castToDate(var2);
         }

         if ("unixtime".equals(var1.getDateFormatPattern())) {
            var17.writeLong(var3.getTime() / 1000L);
         } else if ("millis".equals(var1.getDateFormatPattern())) {
            var17.writeLong(var3.getTime());
         } else if (var17.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
            DateFormat var24 = var1.getDateFormat();
            var2 = var24;
            if (var24 == null) {
               String var25 = var1.getFastJsonConfigDateFormatPattern();
               var2 = var25;
               if (var25 == null) {
                  var2 = JSON.DEFFAULT_DATE_FORMAT;
               }

               var2 = new SimpleDateFormat(var2, var1.locale);
               var2.setTimeZone(var1.timeZone);
            }

            var17.writeString(var2.format(var3));
         } else if (var17.isEnabled(SerializerFeature.WriteClassName) && var18 != var4) {
            if (var18 == Date.class) {
               var17.write("new Date(");
               var17.writeLong(((Date)var2).getTime());
               var17.write(41);
            } else {
               var17.write(123);
               var17.writeFieldName(JSON.DEFAULT_TYPE_KEY);
               var1.write(var18.getName());
               var17.writeFieldValue(',', "val", ((Date)var2).getTime());
               var17.write(125);
            }
         } else {
            long var30 = var3.getTime();
            if (var17.isEnabled(SerializerFeature.UseISO8601DateFormat)) {
               byte var26;
               if (var17.isEnabled(SerializerFeature.UseSingleQuotes)) {
                  var26 = 39;
               } else {
                  var26 = 34;
               }

               var17.write(var26);
               Calendar var20 = Calendar.getInstance(var1.timeZone, var1.locale);
               var20.setTimeInMillis(var30);
               int var10 = var20.get(1);
               int var9 = var20.get(2) + 1;
               int var13 = var20.get(5);
               int var12 = var20.get(11);
               int var14 = var20.get(12);
               int var11 = var20.get(13);
               int var8 = var20.get(14);
               char[] var19;
               if (var7 > 0) {
                  var19 = "0000-00-00 00:00:00.000000000".toCharArray();
                  IOUtils.getChars(var7, 29, var19);
                  IOUtils.getChars(var11, 19, var19);
                  IOUtils.getChars(var14, 16, var19);
                  IOUtils.getChars(var12, 13, var19);
                  IOUtils.getChars(var13, 10, var19);
                  IOUtils.getChars(var9, 7, var19);
                  IOUtils.getChars(var10, 4, var19);
               } else if (var8 != 0) {
                  var19 = "0000-00-00T00:00:00.000".toCharArray();
                  IOUtils.getChars(var8, 23, var19);
                  IOUtils.getChars(var11, 19, var19);
                  IOUtils.getChars(var14, 16, var19);
                  IOUtils.getChars(var12, 13, var19);
                  IOUtils.getChars(var13, 10, var19);
                  IOUtils.getChars(var9, 7, var19);
                  IOUtils.getChars(var10, 4, var19);
               } else if (var11 == 0 && var14 == 0 && var12 == 0) {
                  var19 = "0000-00-00".toCharArray();
                  IOUtils.getChars(var13, 10, var19);
                  IOUtils.getChars(var9, 7, var19);
                  IOUtils.getChars(var10, 4, var19);
               } else {
                  var19 = "0000-00-00T00:00:00".toCharArray();
                  IOUtils.getChars(var11, 19, var19);
                  IOUtils.getChars(var14, 16, var19);
                  IOUtils.getChars(var12, 13, var19);
                  IOUtils.getChars(var13, 10, var19);
                  IOUtils.getChars(var9, 7, var19);
                  IOUtils.getChars(var10, 4, var19);
               }

               if (var7 > 0) {
                  var7 = 0;

                  while (var7 < 9 && var19[var19.length - var7 - 1] == '0') {
                     var7++;
                  }

                  var17.write(var19, 0, var19.length - var7);
                  var17.write(var26);
                  return;
               }

               var17.write(var19);
               float var6 = (float)var20.getTimeZone().getOffset(var20.getTimeInMillis()) / 3600000.0F;
               var7 = (int)var6;
               if ((double)var7 == 0.0) {
                  var17.write(90);
               } else {
                  if (var7 > 9) {
                     var17.write(43);
                     var17.writeInt(var7);
                  } else if (var7 > 0) {
                     var17.write(43);
                     var17.write(48);
                     var17.writeInt(var7);
                  } else if (var7 < -9) {
                     var17.write(45);
                     var17.writeInt(-var7);
                  } else if (var7 < 0) {
                     var17.write(45);
                     var17.write(48);
                     var17.writeInt(-var7);
                  }

                  var17.write(58);
                  var17.append(String.format("%02d", (int)(Math.abs(var6 - (float)var7) * 60.0F)));
               }

               var17.write(var26);
            } else {
               var17.writeLong(var30);
            }
         }
      }
   }
}

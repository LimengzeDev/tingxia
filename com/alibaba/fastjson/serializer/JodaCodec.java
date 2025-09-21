package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.TimeZone;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Duration;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;
import org.joda.time.Period;
import org.joda.time.ReadablePartial;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

public class JodaCodec implements ObjectSerializer, ContextObjectSerializer, ObjectDeserializer {
   private static final DateTimeFormatter ISO_FIXED_FORMAT = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss").withZone(DateTimeZone.getDefault());
   private static final DateTimeFormatter defaultFormatter = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss");
   private static final DateTimeFormatter defaultFormatter_23 = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss.SSS");
   private static final String defaultPatttern = "yyyy-MM-dd HH:mm:ss";
   private static final DateTimeFormatter formatter_d10_cn = DateTimeFormat.forPattern("yyyy年M月d日");
   private static final DateTimeFormatter formatter_d10_de = DateTimeFormat.forPattern("dd.MM.yyyy");
   private static final DateTimeFormatter formatter_d10_eur = DateTimeFormat.forPattern("dd/MM/yyyy");
   private static final DateTimeFormatter formatter_d10_in = DateTimeFormat.forPattern("dd-MM-yyyy");
   private static final DateTimeFormatter formatter_d10_kr = DateTimeFormat.forPattern("yyyy년M월d일");
   private static final DateTimeFormatter formatter_d10_tw = DateTimeFormat.forPattern("yyyy/MM/dd");
   private static final DateTimeFormatter formatter_d10_us = DateTimeFormat.forPattern("MM/dd/yyyy");
   private static final DateTimeFormatter formatter_d8 = DateTimeFormat.forPattern("yyyyMMdd");
   private static final DateTimeFormatter formatter_dt19_cn = DateTimeFormat.forPattern("yyyy年M月d日 HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_cn_1 = DateTimeFormat.forPattern("yyyy年M月d日 H时m分s秒");
   private static final DateTimeFormatter formatter_dt19_de = DateTimeFormat.forPattern("dd.MM.yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_eur = DateTimeFormat.forPattern("dd/MM/yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_in = DateTimeFormat.forPattern("dd-MM-yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_kr = DateTimeFormat.forPattern("yyyy년M월d일 HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_tw = DateTimeFormat.forPattern("yyyy/MM/dd HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_us = DateTimeFormat.forPattern("MM/dd/yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_iso8601 = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss");
   private static final String formatter_iso8601_pattern = "yyyy-MM-dd'T'HH:mm:ss";
   private static final String formatter_iso8601_pattern_23 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
   private static final String formatter_iso8601_pattern_29 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
   public static final JodaCodec instance = new JodaCodec();

   private void write(SerializeWriter var1, ReadablePartial var2, String var3) {
      DateTimeFormatter var4;
      if (var3.equals("yyyy-MM-dd'T'HH:mm:ss")) {
         var4 = formatter_iso8601;
      } else {
         var4 = DateTimeFormat.forPattern(var3);
      }

      var1.writeString(var4.print(var2));
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return this.deserialze(var1, var2, var3, null, 0);
   }

   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, String var4, int var5) {
      JSONLexer var11 = var1.lexer;
      if (var11.token() == 8) {
         var11.nextToken();
         return null;
      } else {
         if (var11.token() == 4) {
            var3 = var11.stringVal();
            var11.nextToken();
            DateTimeFormatter var12;
            if (var4 != null) {
               if ("yyyy-MM-dd HH:mm:ss".equals(var4)) {
                  var12 = defaultFormatter;
               } else {
                  var12 = DateTimeFormat.forPattern(var4);
               }
            } else {
               var12 = null;
            }

            if ("".equals(var3)) {
               return null;
            }

            if (var2 == LocalDateTime.class) {
               LocalDateTime var15;
               if (var3.length() != 10 && var3.length() != 8) {
                  var15 = this.parseDateTime(var3, var12);
               } else {
                  var15 = this.parseLocalDate(var3, var4, var12).toLocalDateTime(LocalTime.MIDNIGHT);
               }

               return (T)var15;
            }

            if (var2 == LocalDate.class) {
               LocalDate var14;
               if (var3.length() == 23) {
                  var14 = LocalDateTime.parse(var3).toLocalDate();
               } else {
                  var14 = this.parseLocalDate(var3, var4, var12);
               }

               return (T)var14;
            }

            if (var2 == LocalTime.class) {
               LocalTime var13;
               if (var3.length() == 23) {
                  var13 = LocalDateTime.parse(var3).toLocalTime();
               } else {
                  var13 = LocalTime.parse(var3);
               }

               return (T)var13;
            }

            if (var2 == DateTime.class) {
               DateTimeFormatter var20 = var12;
               if (var12 == defaultFormatter) {
                  var20 = ISO_FIXED_FORMAT;
               }

               return (T)this.parseZonedDateTime(var3, var20);
            }

            if (var2 == DateTimeZone.class) {
               return (T)DateTimeZone.forID(var3);
            }

            if (var2 == Period.class) {
               return (T)Period.parse(var3);
            }

            if (var2 == Duration.class) {
               return (T)Duration.parse(var3);
            }

            if (var2 == Instant.class) {
               boolean var7 = false;
               int var6 = 0;

               while (true) {
                  if (var6 >= var3.length()) {
                     var24 = true;
                     break;
                  }

                  char var8 = var3.charAt(var6);
                  var24 = var7;
                  if (var8 < '0') {
                     break;
                  }

                  if (var8 > '9') {
                     var24 = var7;
                     break;
                  }

                  var6++;
               }

               if (var24 && var3.length() > 8 && var3.length() < 19) {
                  return (T)(new Instant(Long.parseLong(var3)));
               }

               return (T)Instant.parse(var3);
            }

            if (var2 == DateTimeFormatter.class) {
               return (T)DateTimeFormat.forPattern(var3);
            }
         } else {
            if (var11.token() == 2) {
               long var9 = var11.longValue();
               var11.nextToken();
               TimeZone var23 = JSON.defaultTimeZone;
               TimeZone var18 = var23;
               if (var23 == null) {
                  var18 = TimeZone.getDefault();
               }

               if (var2 == DateTime.class) {
                  return (T)(new DateTime(var9, DateTimeZone.forTimeZone(var18)));
               }

               LocalDateTime var19 = new LocalDateTime(var9, DateTimeZone.forTimeZone(var18));
               if (var2 == LocalDateTime.class) {
                  return (T)var19;
               }

               if (var2 == LocalDate.class) {
                  return (T)var19.toLocalDate();
               }

               if (var2 == LocalTime.class) {
                  return (T)var19.toLocalTime();
               }

               if (var2 == Instant.class) {
                  return (T)(new Instant(var9));
               }

               throw new UnsupportedOperationException();
            }

            if (var11.token() != 12) {
               throw new UnsupportedOperationException();
            }

            JSONObject var16 = var1.parseObject();
            if (var2 == Instant.class) {
               Object var21 = var16.get("epochSecond");
               if (var21 instanceof Number) {
                  return (T)Instant.ofEpochSecond(TypeUtils.longExtractValue((Number)var21));
               }

               Object var17 = var16.get("millis");
               if (var17 instanceof Number) {
                  return (T)Instant.ofEpochMilli(TypeUtils.longExtractValue((Number)var17));
               }
            }
         }

         return null;
      }
   }

   @Override
   public int getFastMatchToken() {
      return 4;
   }

   protected LocalDateTime parseDateTime(String var1, DateTimeFormatter var2) {
      if (var2 == null) {
         int var3 = var1.length();
         boolean var5 = false;
         if (var3 == 19) {
            char var13 = var1.charAt(4);
            char var24 = var1.charAt(7);
            char var16 = var1.charAt(10);
            char var22 = var1.charAt(13);
            char var19 = var1.charAt(16);
            if (var22 == ':' && var19 == ':') {
               if (var13 == '-' && var24 == '-') {
                  if (var16 == 'T') {
                     var2 = formatter_iso8601;
                  } else if (var16 == ' ') {
                     var2 = defaultFormatter;
                  }
               } else if (var13 == '/' && var24 == '/') {
                  var2 = formatter_dt19_tw;
               } else {
                  var22 = var1.charAt(0);
                  var16 = var1.charAt(1);
                  char var26 = var1.charAt(2);
                  var19 = var1.charAt(3);
                  var24 = var1.charAt(5);
                  if (var26 == '/' && var24 == '/') {
                     if ((var22 - '0') * 10 + (var16 - '0') > 12) {
                        var2 = formatter_dt19_eur;
                     } else if ((var19 - '0') * 10 + (var13 - '0') > 12) {
                        var2 = formatter_dt19_us;
                     } else {
                        String var10 = Locale.getDefault().getCountry();
                        if (var10.equals("US")) {
                           var2 = formatter_dt19_us;
                        } else if (var10.equals("BR") || var10.equals("AU")) {
                           var2 = formatter_dt19_eur;
                        }
                     }
                  } else if (var26 == '.' && var24 == '.') {
                     var2 = formatter_dt19_de;
                  } else if (var26 == '-' && var24 == '-') {
                     var2 = formatter_dt19_in;
                  }
               }
            }
         } else if (var1.length() == 23) {
            char var12 = var1.charAt(4);
            char var4 = var1.charAt(7);
            char var8 = var1.charAt(10);
            char var6 = var1.charAt(13);
            char var7 = var1.charAt(16);
            char var9 = var1.charAt(19);
            if (var6 == ':' && var7 == ':' && var12 == '-' && var4 == '-' && var8 == ' ' && var9 == '.') {
               var2 = defaultFormatter_23;
            }
         }

         DateTimeFormatter var27 = var2;
         if (var1.length() >= 17) {
            char var14 = var1.charAt(4);
            if (var14 == 24180) {
               if (var1.charAt(var1.length() - 1) == 31186) {
                  var27 = formatter_dt19_cn_1;
               } else {
                  var27 = formatter_dt19_cn;
               }
            } else {
               var27 = var2;
               if (var14 == '년') {
                  var27 = formatter_dt19_kr;
               }
            }
         }

         var3 = 0;

         boolean var18;
         while (true) {
            if (var3 >= var1.length()) {
               var18 = true;
               break;
            }

            char var21 = var1.charAt(var3);
            var18 = var5;
            if (var21 < '0') {
               break;
            }

            if (var21 > '9') {
               var18 = var5;
               break;
            }

            var3++;
         }

         var2 = var27;
         if (var18) {
            var2 = var27;
            if (var1.length() > 8) {
               var2 = var27;
               if (var1.length() < 19) {
                  return new LocalDateTime(Long.parseLong(var1), DateTimeZone.forTimeZone(JSON.defaultTimeZone));
               }
            }
         }
      }

      LocalDateTime var11;
      if (var2 == null) {
         var11 = LocalDateTime.parse(var1);
      } else {
         var11 = LocalDateTime.parse(var1, var2);
      }

      return var11;
   }

   protected LocalDate parseLocalDate(String var1, String var2, DateTimeFormatter var3) {
      DateTimeFormatter var13 = var3;
      if (var3 == null) {
         if (var1.length() == 8) {
            var3 = formatter_d8;
         }

         int var4 = var1.length();
         boolean var6 = false;
         DateTimeFormatter var14 = var3;
         if (var4 == 10) {
            char var18 = var1.charAt(4);
            char var5 = var1.charAt(7);
            DateTimeFormatter var11 = var3;
            if (var18 == '/') {
               var11 = var3;
               if (var5 == '/') {
                  var11 = formatter_d10_tw;
               }
            }

            char var7 = var1.charAt(0);
            var5 = var1.charAt(1);
            char var10 = var1.charAt(2);
            char var8 = var1.charAt(3);
            char var9 = var1.charAt(5);
            if (var10 == '/' && var9 == '/') {
               if ((var7 - '0') * 10 + (var5 - '0') > 12) {
                  var14 = formatter_d10_eur;
               } else if ((var8 - '0') * 10 + (var18 - '0') > 12) {
                  var14 = formatter_d10_us;
               } else {
                  String var16 = Locale.getDefault().getCountry();
                  if (var16.equals("US")) {
                     var14 = formatter_d10_us;
                  } else {
                     label113: {
                        if (!var16.equals("BR")) {
                           var14 = var11;
                           if (!var16.equals("AU")) {
                              break label113;
                           }
                        }

                        var14 = formatter_d10_eur;
                     }
                  }
               }
            } else if (var10 == '.' && var9 == '.') {
               var14 = formatter_d10_de;
            } else {
               var14 = var11;
               if (var10 == '-') {
                  var14 = var11;
                  if (var9 == '-') {
                     var14 = formatter_d10_in;
                  }
               }
            }
         }

         var3 = var14;
         label75:
         if (var1.length() >= 9) {
            char var19 = var1.charAt(4);
            DateTimeFormatter var15;
            if (var19 == 24180) {
               var15 = formatter_d10_cn;
            } else {
               var3 = var14;
               if (var19 != '년') {
                  break label75;
               }

               var15 = formatter_d10_kr;
            }

            var3 = var15;
         }

         int var22 = 0;

         while (true) {
            if (var22 >= var1.length()) {
               var20 = true;
               break;
            }

            char var23 = var1.charAt(var22);
            var20 = var6;
            if (var23 < '0') {
               break;
            }

            if (var23 > '9') {
               var20 = var6;
               break;
            }

            var22++;
         }

         var13 = var3;
         if (var20) {
            var13 = var3;
            if (var1.length() > 8) {
               var13 = var3;
               if (var1.length() < 19) {
                  return new LocalDateTime(Long.parseLong(var1), DateTimeZone.forTimeZone(JSON.defaultTimeZone)).toLocalDate();
               }
            }
         }
      }

      LocalDate var12;
      if (var13 == null) {
         var12 = LocalDate.parse(var1);
      } else {
         var12 = LocalDate.parse(var1, var13);
      }

      return var12;
   }

   protected DateTime parseZonedDateTime(String var1, DateTimeFormatter var2) {
      DateTimeFormatter var10 = var2;
      if (var2 == null) {
         DateTimeFormatter var9 = var2;
         if (var1.length() == 19) {
            char var3 = var1.charAt(4);
            char var4 = var1.charAt(7);
            char var7 = var1.charAt(10);
            char var5 = var1.charAt(13);
            char var6 = var1.charAt(16);
            var9 = var2;
            if (var5 == ':') {
               var9 = var2;
               if (var6 == ':') {
                  if (var3 == '-' && var4 == '-') {
                     if (var7 == 'T') {
                        var9 = formatter_iso8601;
                     } else {
                        var9 = var2;
                        if (var7 == ' ') {
                           var9 = defaultFormatter;
                        }
                     }
                  } else if (var3 == '/' && var4 == '/') {
                     var9 = formatter_dt19_tw;
                  } else {
                     char var8 = var1.charAt(0);
                     var6 = var1.charAt(1);
                     var5 = var1.charAt(2);
                     var7 = var1.charAt(3);
                     var4 = var1.charAt(5);
                     if (var5 == '/' && var4 == '/') {
                        if ((var8 - '0') * 10 + (var6 - '0') > 12) {
                           var9 = formatter_dt19_eur;
                        } else if ((var7 - '0') * 10 + (var3 - '0') > 12) {
                           var9 = formatter_dt19_us;
                        } else {
                           String var17 = Locale.getDefault().getCountry();
                           if (var17.equals("US")) {
                              var9 = formatter_dt19_us;
                           } else {
                              label98: {
                                 if (!var17.equals("BR")) {
                                    var9 = var2;
                                    if (!var17.equals("AU")) {
                                       break label98;
                                    }
                                 }

                                 var9 = formatter_dt19_eur;
                              }
                           }
                        }
                     } else if (var5 == '.' && var4 == '.') {
                        var9 = formatter_dt19_de;
                     } else {
                        var9 = var2;
                        if (var5 == '-') {
                           var9 = var2;
                           if (var4 == '-') {
                              var9 = formatter_dt19_in;
                           }
                        }
                     }
                  }
               }
            }
         }

         var10 = var9;
         if (var1.length() >= 17) {
            char var12 = var1.charAt(4);
            if (var12 == 24180) {
               if (var1.charAt(var1.length() - 1) == 31186) {
                  var10 = formatter_dt19_cn_1;
               } else {
                  var10 = formatter_dt19_cn;
               }
            } else {
               var10 = var9;
               if (var12 == '년') {
                  var10 = formatter_dt19_kr;
               }
            }
         }
      }

      DateTime var11;
      if (var10 == null) {
         var11 = DateTime.parse(var1);
      } else {
         var11 = DateTime.parse(var1, var10);
      }

      return var11;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, BeanContext var3) throws IOException {
      SerializeWriter var4 = var1.out;
      String var5 = var3.getFormat();
      this.write(var4, (ReadablePartial)var2, var5);
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      SerializeWriter var7 = var1.out;
      if (var2 == null) {
         var7.writeNull();
      } else {
         var3 = var4;
         if (var4 == null) {
            var3 = var2.getClass();
         }

         if (var3 == LocalDateTime.class) {
            int var6 = SerializerFeature.UseISO8601DateFormat.getMask();
            LocalDateTime var11 = (LocalDateTime)var2;
            var3 = var1.getDateFormatPattern();
            var2 = var3;
            if (var3 == null) {
               if ((var6 & var5) != 0 || var1.isEnabled(SerializerFeature.UseISO8601DateFormat)) {
                  var2 = "yyyy-MM-dd'T'HH:mm:ss";
               } else if (var1.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
                  var2 = JSON.DEFFAULT_DATE_FORMAT;
               } else if (var11.getMillisOfSecond() == 0) {
                  var2 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
               } else {
                  var2 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
               }
            }

            if (var2 != null) {
               this.write(var7, var11, var2);
            } else {
               var7.writeLong(var11.toDateTime(DateTimeZone.forTimeZone(JSON.defaultTimeZone)).toInstant().getMillis());
            }
         } else {
            var7.writeString(var2.toString());
         }
      }
   }
}

package com.alibaba.fastjson.parser.deserializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONScanner;
import com.alibaba.fastjson.serializer.BeanContext;
import com.alibaba.fastjson.serializer.ContextObjectSerializer;
import com.alibaba.fastjson.serializer.JSONSerializer;
import com.alibaba.fastjson.serializer.ObjectSerializer;
import com.alibaba.fastjson.serializer.SerializeWriter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.TimeZone;

public class Jdk8DateCodec extends ContextObjectDeserializer implements ObjectSerializer, ContextObjectSerializer, ObjectDeserializer {
   private static final DateTimeFormatter ISO_FIXED_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());
   private static final DateTimeFormatter defaultFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
   private static final DateTimeFormatter defaultFormatter_23 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
   private static final String defaultPatttern = "yyyy-MM-dd HH:mm:ss";
   private static final DateTimeFormatter formatter_d10_cn = DateTimeFormatter.ofPattern("yyyy年M月d日");
   private static final DateTimeFormatter formatter_d10_de = DateTimeFormatter.ofPattern("dd.MM.yyyy");
   private static final DateTimeFormatter formatter_d10_eur = DateTimeFormatter.ofPattern("dd/MM/yyyy");
   private static final DateTimeFormatter formatter_d10_in = DateTimeFormatter.ofPattern("dd-MM-yyyy");
   private static final DateTimeFormatter formatter_d10_kr = DateTimeFormatter.ofPattern("yyyy년M월d일");
   private static final DateTimeFormatter formatter_d10_tw = DateTimeFormatter.ofPattern("yyyy/MM/dd");
   private static final DateTimeFormatter formatter_d10_us = DateTimeFormatter.ofPattern("MM/dd/yyyy");
   private static final DateTimeFormatter formatter_d8 = DateTimeFormatter.ofPattern("yyyyMMdd");
   private static final DateTimeFormatter formatter_dt19_cn = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_cn_1 = DateTimeFormatter.ofPattern("yyyy年M月d日 H时m分s秒");
   private static final DateTimeFormatter formatter_dt19_de = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_eur = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_in = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_kr = DateTimeFormatter.ofPattern("yyyy년M월d일 HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_tw = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
   private static final DateTimeFormatter formatter_dt19_us = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");
   private static final DateTimeFormatter formatter_iso8601 = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
   private static final String formatter_iso8601_pattern = "yyyy-MM-dd'T'HH:mm:ss";
   private static final String formatter_iso8601_pattern_23 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
   private static final String formatter_iso8601_pattern_29 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
   public static final Jdk8DateCodec instance = new Jdk8DateCodec();

   public static Object castToLocalDateTime(Object var0, String var1) {
      if (var0 == null) {
         return null;
      } else {
         String var2 = var1;
         if (var1 == null) {
            var2 = "yyyy-MM-dd HH:mm:ss";
         }

         DateTimeFormatter var3 = DateTimeFormatter.ofPattern(var2);
         return LocalDateTime.parse(var0.toString(), var3);
      }
   }

   private void write(SerializeWriter var1, TemporalAccessor var2, String var3) {
      if ("unixtime".equals(var3)) {
         if (var2 instanceof ChronoZonedDateTime) {
            var1.writeInt((int)((ChronoZonedDateTime)var2).toEpochSecond());
            return;
         }

         if (var2 instanceof LocalDateTime) {
            var1.writeInt((int)((LocalDateTime)var2).atZone(JSON.defaultTimeZone.toZoneId()).toEpochSecond());
            return;
         }
      }

      if ("millis".equals(var3)) {
         Instant var4 = null;
         if (var2 instanceof ChronoZonedDateTime) {
            var4 = ((ChronoZonedDateTime)var2).toInstant();
         } else if (var2 instanceof LocalDateTime) {
            var4 = ((LocalDateTime)var2).atZone(JSON.defaultTimeZone.toZoneId()).toInstant();
         }

         if (var4 != null) {
            var1.writeLong(var4.toEpochMilli());
            return;
         }
      }

      DateTimeFormatter var5;
      if (var3 == "yyyy-MM-dd'T'HH:mm:ss") {
         var5 = formatter_iso8601;
      } else {
         var5 = DateTimeFormatter.ofPattern(var3);
      }

      var1.writeString(var5.format(var2));
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, String var4, int var5) {
      var3 = var1.lexer;
      if (var3.token() == 8) {
         var3.nextToken();
         return null;
      } else {
         if (var3.token() == 4) {
            String var16 = var3.stringVal();
            var3.nextToken();
            DateTimeFormatter var27;
            if (var4 != null) {
               if ("yyyy-MM-dd HH:mm:ss".equals(var4)) {
                  var27 = defaultFormatter;
               } else {
                  var27 = DateTimeFormatter.ofPattern(var4);
               }
            } else {
               var27 = null;
            }

            if ("".equals(var16)) {
               return null;
            }

            if (var2 == LocalDateTime.class) {
               LocalDateTime var22;
               if (var16.length() != 10 && var16.length() != 8) {
                  var22 = this.parseDateTime(var16, var27);
               } else {
                  var22 = LocalDateTime.of(this.parseLocalDate(var16, var4, var27), LocalTime.MIN);
               }

               return (T)var22;
            }

            if (var2 == LocalDate.class) {
               LocalDate var21;
               if (var16.length() == 23) {
                  LocalDateTime var20 = LocalDateTime.parse(var16);
                  var21 = LocalDate.of(var20.getYear(), var20.getMonthValue(), var20.getDayOfMonth());
               } else {
                  var21 = this.parseLocalDate(var16, var4, var27);
               }

               return (T)var21;
            }

            boolean var8 = true;
            boolean var7 = true;
            if (var2 == LocalTime.class) {
               LocalTime var19;
               if (var16.length() == 23) {
                  LocalDateTime var18 = LocalDateTime.parse(var16);
                  var19 = LocalTime.of(var18.getHour(), var18.getMinute(), var18.getSecond(), var18.getNano());
               } else {
                  var5 = 0;

                  char var34;
                  while (true) {
                     var34 = var7;
                     if (var5 >= var16.length()) {
                        break;
                     }

                     var34 = var16.charAt(var5);
                     if (var34 < '0' || var34 > '9') {
                        var34 = '\u0000';
                        break;
                     }

                     var5++;
                  }

                  if (var34 && var16.length() > 8 && var16.length() < 19) {
                     var19 = LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(var16)), JSON.defaultTimeZone.toZoneId()).toLocalTime();
                  } else {
                     var19 = LocalTime.parse(var16);
                  }
               }

               return (T)var19;
            }

            if (var2 == ZonedDateTime.class) {
               DateTimeFormatter var24 = var27;
               if (var27 == defaultFormatter) {
                  var24 = ISO_FIXED_FORMAT;
               }

               if (var24 == null && var16.length() <= 19) {
                  JSONScanner var28 = new JSONScanner(var16);
                  TimeZone var17 = var1.lexer.getTimeZone();
                  var28.setTimeZone(var17);
                  if (var28.scanISO8601DateIfMatch(false)) {
                     return (T)ZonedDateTime.ofInstant(var28.getCalendar().getTime().toInstant(), var17.toZoneId());
                  }
               }

               return (T)this.parseZonedDateTime(var16, var24);
            }

            if (var2 == OffsetDateTime.class) {
               return (T)OffsetDateTime.parse(var16);
            }

            if (var2 == OffsetTime.class) {
               return (T)OffsetTime.parse(var16);
            }

            if (var2 == ZoneId.class) {
               return (T)ZoneId.of(var16);
            }

            if (var2 == Period.class) {
               return (T)Period.parse(var16);
            }

            if (var2 == Duration.class) {
               return (T)Duration.parse(var16);
            }

            if (var2 == Instant.class) {
               var5 = 0;

               char var6;
               while (true) {
                  var6 = var8;
                  if (var5 >= var16.length()) {
                     break;
                  }

                  var6 = var16.charAt(var5);
                  if (var6 < '0' || var6 > '9') {
                     var6 = '\u0000';
                     break;
                  }

                  var5++;
               }

               if (var6 && var16.length() > 8 && var16.length() < 19) {
                  return (T)Instant.ofEpochMilli(Long.parseLong(var16));
               }

               return (T)Instant.parse(var16);
            }
         } else {
            if (var3.token() == 2) {
               long var14 = var3.longValue();
               var3.nextToken();
               long var12;
               if ("unixtime".equals(var4)) {
                  var12 = var14 * 1000L;
               } else {
                  var12 = var14;
                  if ("yyyyMMddHHmmss".equals(var4)) {
                     var5 = (int)(var14 / 10000000000L);
                     int var9 = (int)(var14 / 100000000L % 100L);
                     int var10 = (int)(var14 / 1000000L % 100L);
                     int var38 = (int)(var14 / 10000L % 100L);
                     int var37 = (int)(var14 / 100L % 100L);
                     int var36 = (int)(var14 % 100L);
                     var12 = var14;
                     if (var2 == LocalDateTime.class) {
                        return (T)LocalDateTime.of(var5, var9, var10, var38, var37, var36);
                     }
                  }
               }

               if (var2 == LocalDateTime.class) {
                  return (T)LocalDateTime.ofInstant(Instant.ofEpochMilli(var12), JSON.defaultTimeZone.toZoneId());
               }

               if (var2 == LocalDate.class) {
                  return (T)LocalDateTime.ofInstant(Instant.ofEpochMilli(var12), JSON.defaultTimeZone.toZoneId()).toLocalDate();
               }

               if (var2 == LocalTime.class) {
                  return (T)LocalDateTime.ofInstant(Instant.ofEpochMilli(var12), JSON.defaultTimeZone.toZoneId()).toLocalTime();
               }

               if (var2 == ZonedDateTime.class) {
                  return (T)ZonedDateTime.ofInstant(Instant.ofEpochMilli(var12), JSON.defaultTimeZone.toZoneId());
               }

               if (var2 == Instant.class) {
                  return (T)Instant.ofEpochMilli(var12);
               }

               throw new UnsupportedOperationException();
            }

            if (var3.token() != 12) {
               throw new UnsupportedOperationException();
            }

            JSONObject var29 = var1.parseObject();
            if (var2 == Instant.class) {
               Object var23 = var29.get("epochSecond");
               Object var25 = var29.get("nano");
               boolean var11 = var23 instanceof Number;
               if (var11 && var25 instanceof Number) {
                  return (T)Instant.ofEpochSecond(TypeUtils.longExtractValue((Number)var23), TypeUtils.longExtractValue((Number)var25));
               }

               if (var11) {
                  return (T)Instant.ofEpochSecond(TypeUtils.longExtractValue((Number)var23));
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
      boolean var5 = true;
      DateTimeFormatter var27;
      if (var2 == null) {
         if (var1.length() == 19) {
            char var13 = var1.charAt(4);
            char var22 = var1.charAt(7);
            char var24 = var1.charAt(10);
            char var20 = var1.charAt(13);
            char var16 = var1.charAt(16);
            if (var20 == ':' && var16 == ':') {
               if (var13 == '-' && var22 == '-') {
                  if (var24 == 'T') {
                     var2 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                  } else if (var24 == ' ') {
                     var2 = defaultFormatter;
                  }
               } else if (var13 == '/' && var22 == '/') {
                  var2 = formatter_dt19_tw;
               } else {
                  var20 = var1.charAt(0);
                  var24 = var1.charAt(1);
                  char var26 = var1.charAt(2);
                  var22 = var1.charAt(3);
                  var16 = var1.charAt(5);
                  if (var26 == '/' && var16 == '/') {
                     if ((var20 - '0') * 10 + (var24 - '0') > 12) {
                        var2 = formatter_dt19_eur;
                     } else if ((var22 - '0') * 10 + (var13 - '0') > 12) {
                        var2 = formatter_dt19_us;
                     } else {
                        String var10 = Locale.getDefault().getCountry();
                        if (var10.equals("US")) {
                           var2 = formatter_dt19_us;
                        } else if (var10.equals("BR") || var10.equals("AU")) {
                           var2 = formatter_dt19_eur;
                        }
                     }
                  } else if (var26 == '.' && var16 == '.') {
                     var2 = formatter_dt19_de;
                  } else if (var26 == '-' && var16 == '-') {
                     var2 = formatter_dt19_in;
                  }
               }
            }
         } else if (var1.length() == 23) {
            char var6 = var1.charAt(4);
            char var7 = var1.charAt(7);
            char var9 = var1.charAt(10);
            char var4 = var1.charAt(13);
            char var3 = var1.charAt(16);
            char var8 = var1.charAt(19);
            if (var4 == ':' && var3 == ':' && var6 == '-' && var7 == '-' && var9 == ' ' && var8 == '.') {
               var2 = defaultFormatter_23;
            }
         }

         var27 = var2;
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
      } else {
         var27 = var2;
      }

      if (var27 == null) {
         JSONScanner var12 = new JSONScanner(var1);
         if (var12.scanISO8601DateIfMatch(false)) {
            return LocalDateTime.ofInstant(var12.getCalendar().toInstant(), ZoneId.systemDefault());
         }

         int var15 = 0;

         char var18;
         while (true) {
            var18 = var5;
            if (var15 >= var1.length()) {
               break;
            }

            var18 = var1.charAt(var15);
            if (var18 < '0' || var18 > '9') {
               var18 = '\u0000';
               break;
            }

            var15++;
         }

         if (var18 && var1.length() > 8 && var1.length() < 19) {
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(var1)), JSON.defaultTimeZone.toZoneId());
         }
      }

      LocalDateTime var11;
      if (var27 == null) {
         var11 = LocalDateTime.parse(var1);
      } else {
         var11 = LocalDateTime.parse(var1, var27);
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

            char var8 = var1.charAt(0);
            char var7 = var1.charAt(1);
            var5 = var1.charAt(2);
            char var9 = var1.charAt(3);
            char var10 = var1.charAt(5);
            if (var5 == '/' && var10 == '/') {
               if ((var8 - '0') * 10 + (var7 - '0') > 12) {
                  var14 = formatter_d10_eur;
               } else if ((var9 - '0') * 10 + (var18 - '0') > 12) {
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
            } else if (var5 == '.' && var10 == '.') {
               var14 = formatter_d10_de;
            } else {
               var14 = var11;
               if (var5 == '-') {
                  var14 = var11;
                  if (var10 == '-') {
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
                  return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(var1)), JSON.defaultTimeZone.toZoneId()).toLocalDate();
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

   protected ZonedDateTime parseZonedDateTime(String var1, DateTimeFormatter var2) {
      if (var2 == null) {
         int var3 = var1.length();
         boolean var5 = false;
         if (var3 == 19) {
            char var12 = var1.charAt(4);
            char var4 = var1.charAt(7);
            char var7 = var1.charAt(10);
            char var6 = var1.charAt(13);
            char var8 = var1.charAt(16);
            if (var6 == ':' && var8 == ':') {
               if (var12 == '-' && var4 == '-') {
                  if (var7 == 'T') {
                     var2 = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                  } else if (var7 == ' ') {
                     var2 = defaultFormatter;
                  }
               } else if (var12 == '/' && var4 == '/') {
                  var2 = formatter_dt19_tw;
               } else {
                  var4 = var1.charAt(0);
                  var8 = var1.charAt(1);
                  var6 = var1.charAt(2);
                  var7 = var1.charAt(3);
                  char var9 = var1.charAt(5);
                  if (var6 == '/' && var9 == '/') {
                     if ((var4 - '0') * 10 + (var8 - '0') > 12) {
                        var2 = formatter_dt19_eur;
                     } else if ((var7 - '0') * 10 + (var12 - '0') > 12) {
                        var2 = formatter_dt19_us;
                     } else {
                        String var10 = Locale.getDefault().getCountry();
                        if (var10.equals("US")) {
                           var2 = formatter_dt19_us;
                        } else if (var10.equals("BR") || var10.equals("AU")) {
                           var2 = formatter_dt19_eur;
                        }
                     }
                  } else if (var6 == '.' && var9 == '.') {
                     var2 = formatter_dt19_de;
                  } else if (var6 == '-' && var9 == '-') {
                     var2 = formatter_dt19_in;
                  }
               }
            }
         }

         DateTimeFormatter var21 = var2;
         if (var1.length() >= 17) {
            char var13 = var1.charAt(4);
            if (var13 == 24180) {
               if (var1.charAt(var1.length() - 1) == 31186) {
                  var21 = formatter_dt19_cn_1;
               } else {
                  var21 = formatter_dt19_cn;
               }
            } else {
               var21 = var2;
               if (var13 == '년') {
                  var21 = formatter_dt19_kr;
               }
            }
         }

         var3 = 0;

         boolean var16;
         while (true) {
            if (var3 >= var1.length()) {
               var16 = true;
               break;
            }

            char var18 = var1.charAt(var3);
            var16 = var5;
            if (var18 < '0') {
               break;
            }

            if (var18 > '9') {
               var16 = var5;
               break;
            }

            var3++;
         }

         var2 = var21;
         if (var16) {
            var2 = var21;
            if (var1.length() > 8) {
               var2 = var21;
               if (var1.length() < 19) {
                  return ZonedDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(var1)), JSON.defaultTimeZone.toZoneId());
               }
            }
         }
      }

      ZonedDateTime var11;
      if (var2 == null) {
         var11 = ZonedDateTime.parse(var1);
      } else {
         var11 = ZonedDateTime.parse(var1, var2);
      }

      return var11;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, BeanContext var3) throws IOException {
      SerializeWriter var4 = var1.out;
      String var5 = var3.getFormat();
      this.write(var4, (TemporalAccessor)var2, var5);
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
            var11 = (LocalDateTime)var2;
            var3 = var1.getDateFormatPattern();
            var2 = var3;
            label42:
            if (var3 == null) {
               if ((var6 & var5) == 0 && !var1.isEnabled(SerializerFeature.UseISO8601DateFormat)) {
                  if (var1.isEnabled(SerializerFeature.WriteDateUseDateFormat)) {
                     if (var1.getFastJsonConfigDateFormatPattern() != null && var1.getFastJsonConfigDateFormatPattern().length() > 0) {
                        var2 = var1.getFastJsonConfigDateFormatPattern();
                        break label42;
                     }

                     var2 = JSON.DEFFAULT_DATE_FORMAT;
                     break label42;
                  }

                  var5 = var11.getNano();
                  if (var5 != 0) {
                     if (var5 % 1000000 == 0) {
                        var2 = "yyyy-MM-dd'T'HH:mm:ss.SSS";
                     } else {
                        var2 = "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
                     }
                     break label42;
                  }
               }

               var2 = "yyyy-MM-dd'T'HH:mm:ss";
            }

            if (var2 != null) {
               this.write(var7, var11, var2);
            } else {
               var7.writeLong(var11.atZone(JSON.defaultTimeZone.toZoneId()).toInstant().toEpochMilli());
            }
         } else {
            var7.writeString(var2.toString());
         }
      }
   }
}

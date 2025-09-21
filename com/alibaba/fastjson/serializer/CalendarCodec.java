package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.deserializer.ContextObjectDeserializer;
import com.alibaba.fastjson.parser.deserializer.ObjectDeserializer;
import com.alibaba.fastjson.util.IOUtils;
import java.io.IOException;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class CalendarCodec extends ContextObjectDeserializer implements ObjectSerializer, ObjectDeserializer, ContextObjectSerializer {
   public static final CalendarCodec instance = new CalendarCodec();
   private DatatypeFactory dateFactory;

   public XMLGregorianCalendar createXMLGregorianCalendar(Calendar var1) {
      if (this.dateFactory == null) {
         try {
            this.dateFactory = DatatypeFactory.newInstance();
         } catch (DatatypeConfigurationException var2) {
            throw new IllegalStateException("Could not obtain an instance of DatatypeFactory.", var2);
         }
      }

      return this.dateFactory.newXMLGregorianCalendar((GregorianCalendar)var1);
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3) {
      return this.deserialze(var1, var2, var3, null, 0);
   }

   @Override
   public <T> T deserialze(DefaultJSONParser var1, Type var2, Object var3, String var4, int var5) {
      var3 = DateCodec.instance.deserialze(var1, var2, var3, var4, var5);
      if (var3 instanceof Calendar) {
         return (T)var3;
      } else {
         Date var10 = (Date)var3;
         if (var10 == null) {
            return null;
         } else {
            JSONLexer var6 = var1.lexer;
            var3 = Calendar.getInstance(var6.getTimeZone(), var6.getLocale());
            var3.setTime(var10);
            Object var7 = var3;
            if (var2 == XMLGregorianCalendar.class) {
               var7 = this.createXMLGregorianCalendar((GregorianCalendar)var3);
            }

            return (T)var7;
         }
      }
   }

   @Override
   public int getFastMatchToken() {
      return 2;
   }

   @Override
   public void write(JSONSerializer var1, Object var2, BeanContext var3) throws IOException {
      SerializeWriter var4 = var1.out;
      String var6 = var3.getFormat();
      var2 = var2;
      if (var6.equals("unixtime")) {
         var4.writeInt((int)(var2.getTimeInMillis() / 1000L));
      } else {
         SimpleDateFormat var7 = new SimpleDateFormat(var6);
         var7.setTimeZone(var1.timeZone);
         var4.writeString(var7.format(var2.getTime()));
      }
   }

   @Override
   public void write(JSONSerializer var1, Object var2, Object var3, Type var4, int var5) throws IOException {
      var3 = var1.out;
      if (var2 == null) {
         var3.writeNull();
      } else {
         if (var2 instanceof XMLGregorianCalendar) {
            var2 = ((XMLGregorianCalendar)var2).toGregorianCalendar();
         } else {
            var2 = (Calendar)var2;
         }

         if (var3.isEnabled(SerializerFeature.UseISO8601DateFormat)) {
            char var6;
            if (var3.isEnabled(SerializerFeature.UseSingleQuotes)) {
               var6 = '\'';
            } else {
               var6 = '"';
            }

            var3.append(var6);
            int var10 = var2.get(1);
            var5 = var2.get(2) + 1;
            int var12 = var2.get(5);
            int var9 = var2.get(11);
            int var13 = var2.get(12);
            int var8 = var2.get(13);
            int var11 = var2.get(14);
            char[] var14;
            if (var11 != 0) {
               var14 = "0000-00-00T00:00:00.000".toCharArray();
               IOUtils.getChars(var11, 23, var14);
               IOUtils.getChars(var8, 19, var14);
               IOUtils.getChars(var13, 16, var14);
               IOUtils.getChars(var9, 13, var14);
               IOUtils.getChars(var12, 10, var14);
               IOUtils.getChars(var5, 7, var14);
               IOUtils.getChars(var10, 4, var14);
            } else if (var8 == 0 && var13 == 0 && var9 == 0) {
               var14 = "0000-00-00".toCharArray();
               IOUtils.getChars(var12, 10, var14);
               IOUtils.getChars(var5, 7, var14);
               IOUtils.getChars(var10, 4, var14);
            } else {
               var14 = "0000-00-00T00:00:00".toCharArray();
               IOUtils.getChars(var8, 19, var14);
               IOUtils.getChars(var13, 16, var14);
               IOUtils.getChars(var9, 13, var14);
               IOUtils.getChars(var12, 10, var14);
               IOUtils.getChars(var5, 7, var14);
               IOUtils.getChars(var10, 4, var14);
            }

            var3.write(var14);
            float var7 = (float)var2.getTimeZone().getOffset(var2.getTimeInMillis()) / 3600000.0F;
            var5 = (int)var7;
            if ((double)var5 == 0.0) {
               var3.write(90);
            } else {
               if (var5 > 9) {
                  var3.write(43);
                  var3.writeInt(var5);
               } else if (var5 > 0) {
                  var3.write(43);
                  var3.write(48);
                  var3.writeInt(var5);
               } else if (var5 < -9) {
                  var3.write(45);
                  var3.writeInt(var5);
               } else if (var5 < 0) {
                  var3.write(45);
                  var3.write(48);
                  var3.writeInt(-var5);
               }

               var3.write(58);
               var3.append(String.format("%02d", (int)((var7 - (float)var5) * 60.0F)));
            }

            var3.append(var6);
         } else {
            var1.write(var2.getTime());
         }
      }
   }
}

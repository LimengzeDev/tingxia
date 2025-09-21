package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.logging.Logger;
import org.jaudiotagger.tag.InvalidTagException;

public class FrameBodyTDRC extends AbstractFrameBodyTextInfo implements ID3v24FrameBody {
   private static final int PRECISION_DAY = 3;
   private static final int PRECISION_HOUR = 2;
   private static final int PRECISION_MINUTE = 1;
   private static final int PRECISION_MONTH = 4;
   private static final int PRECISION_SECOND = 0;
   private static final int PRECISION_YEAR = 5;
   private static SimpleDateFormat formatDateIn = new SimpleDateFormat("ddMM", Locale.UK);
   private static SimpleDateFormat formatDateOut = new SimpleDateFormat("-MM-dd", Locale.UK);
   private static SimpleDateFormat formatHoursOut = new SimpleDateFormat("'T'HH", Locale.UK);
   private static SimpleDateFormat formatMonthOut = new SimpleDateFormat("-MM", Locale.UK);
   private static SimpleDateFormat formatTimeIn = new SimpleDateFormat("HHmm", Locale.UK);
   private static SimpleDateFormat formatTimeOut = new SimpleDateFormat("'T'HH:mm", Locale.UK);
   private static SimpleDateFormat formatYearIn = new SimpleDateFormat("yyyy", Locale.UK);
   private static SimpleDateFormat formatYearOut = new SimpleDateFormat("yyyy", Locale.UK);
   private static final List<SimpleDateFormat> formatters;
   private String date;
   private boolean hoursOnly;
   private boolean monthOnly;
   private String originalID;
   private String time;
   private String year = "";

   static {
      ArrayList var0 = new ArrayList();
      formatters = var0;
      var0.add(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.UK));
      var0.add(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm", Locale.UK));
      var0.add(new SimpleDateFormat("yyyy-MM-dd'T'HH", Locale.UK));
      var0.add(new SimpleDateFormat("yyyy-MM-dd", Locale.UK));
      var0.add(new SimpleDateFormat("yyyy-MM", Locale.UK));
      var0.add(new SimpleDateFormat("yyyy", Locale.UK));
   }

   public FrameBodyTDRC() {
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
   }

   public FrameBodyTDRC(byte var1, String var2) {
      super(var1, var2);
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.findMatchingMaskAndExtractV3Values();
   }

   public FrameBodyTDRC(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.findMatchingMaskAndExtractV3Values();
   }

   public FrameBodyTDRC(FrameBodyTDAT var1) {
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.originalID = "TDAT";
      this.date = var1.getText();
      this.setMonthOnly(var1.isMonthOnly());
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", this.getFormattedText());
   }

   public FrameBodyTDRC(FrameBodyTDRC var1) {
      super(var1);
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
   }

   public FrameBodyTDRC(FrameBodyTIME var1) {
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.originalID = "TIME";
      this.time = var1.getText();
      this.setHoursOnly(var1.isHoursOnly());
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", this.getFormattedText());
   }

   public FrameBodyTDRC(FrameBodyTRDA var1) {
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.originalID = "TRDA";
      this.date = var1.getText();
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", this.getFormattedText());
   }

   public FrameBodyTDRC(FrameBodyTYER var1) {
      this.time = "";
      this.date = "";
      this.monthOnly = false;
      this.hoursOnly = false;
      this.originalID = "TYER";
      this.year = var1.getText();
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", this.getFormattedText());
   }

   private void extractID3v23Formats(Date var1, int var2) {
      Logger var3 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Precision is:");
      var4.append(var2);
      var4.append("for date:");
      var4.append(var1.toString());
      var3.fine(var4.toString());
      if (var2 == 5) {
         this.setYear(formatDateAsYear(var1));
      } else if (var2 == 4) {
         this.setYear(formatDateAsYear(var1));
         this.setDate(formatDateAsDate(var1));
         this.monthOnly = true;
      } else if (var2 == 3) {
         this.setYear(formatDateAsYear(var1));
         this.setDate(formatDateAsDate(var1));
      } else if (var2 == 2) {
         this.setYear(formatDateAsYear(var1));
         this.setDate(formatDateAsDate(var1));
         this.setTime(formatDateAsTime(var1));
         this.hoursOnly = true;
      } else if (var2 == 1) {
         this.setYear(formatDateAsYear(var1));
         this.setDate(formatDateAsDate(var1));
         this.setTime(formatDateAsTime(var1));
      } else if (var2 == 0) {
         this.setYear(formatDateAsYear(var1));
         this.setDate(formatDateAsDate(var1));
         this.setTime(formatDateAsTime(var1));
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String formatAndParse(SimpleDateFormat var0, SimpleDateFormat var1, String var2) {
      Class<FrameBodyTDRC> var3 = FrameBodyTDRC.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         return var0.format(var1.parse(var2));
      } catch (ParseException var6) {
         Logger var8 = logger;
         StringBuilder var10 = new StringBuilder();
         var10.append("Unable to parse:");
         var10.append(var2);
         var8.warning(var10.toString());
      } finally {
         // $VF: monitorexit
      }

      return "";
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String formatDateAsDate(Date var0) {
      Class<FrameBodyTDRC> var1 = FrameBodyTDRC.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         var4 = formatDateIn.format(var0);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String formatDateAsTime(Date var0) {
      Class<FrameBodyTDRC> var1 = FrameBodyTDRC.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         var4 = formatTimeIn.format(var0);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String formatDateAsYear(Date var0) {
      Class<FrameBodyTDRC> var1 = FrameBodyTDRC.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         var4 = formatYearIn.format(var0);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public void findMatchingMaskAndExtractV3Values() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 1
      // 02: getstatic org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.formatters Ljava/util/List;
      // 05: astore 3
      // 06: iload 1
      // 07: aload 3
      // 08: invokeinterface java/util/List.size ()I 1
      // 0d: if_icmpge ac
      // 10: aload 3
      // 11: iload 1
      // 12: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 17: checkcast java/text/SimpleDateFormat
      // 1a: astore 2
      // 1b: aload 2
      // 1c: monitorenter
      // 1d: aload 3
      // 1e: iload 1
      // 1f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 24: checkcast java/text/SimpleDateFormat
      // 27: aload 0
      // 28: invokevirtual org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.getText ()Ljava/lang/String;
      // 2b: invokevirtual java/text/SimpleDateFormat.parse (Ljava/lang/String;)Ljava/util/Date;
      // 2e: astore 3
      // 2f: aload 2
      // 30: monitorexit
      // 31: aload 3
      // 32: ifnull a6
      // 35: aload 0
      // 36: aload 3
      // 37: iload 1
      // 38: invokespecial org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.extractID3v23Formats (Ljava/util/Date;I)V
      // 3b: goto ac
      // 3e: astore 3
      // 3f: aload 2
      // 40: monitorexit
      // 41: aload 3
      // 42: athrow
      // 43: astore 3
      // 44: getstatic org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.logger Ljava/util/logging/Logger;
      // 47: astore 2
      // 48: getstatic java/util/logging/Level.WARNING Ljava/util/logging/Level;
      // 4b: astore 5
      // 4d: new java/lang/StringBuilder
      // 50: dup
      // 51: invokespecial java/lang/StringBuilder.<init> ()V
      // 54: astore 4
      // 56: aload 4
      // 58: ldc_w "Date Formatter:"
      // 5b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5e: pop
      // 5f: aload 4
      // 61: getstatic org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.formatters Ljava/util/List;
      // 64: iload 1
      // 65: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 6a: checkcast java/text/SimpleDateFormat
      // 6d: invokevirtual java/text/SimpleDateFormat.toPattern ()Ljava/lang/String;
      // 70: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 73: pop
      // 74: aload 4
      // 76: ldc_w "failed to parse:"
      // 79: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7c: pop
      // 7d: aload 4
      // 7f: aload 0
      // 80: invokevirtual org/jaudiotagger/tag/id3/framebody/FrameBodyTDRC.getText ()Ljava/lang/String;
      // 83: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 86: pop
      // 87: aload 4
      // 89: ldc_w "with "
      // 8c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 8f: pop
      // 90: aload 4
      // 92: aload 3
      // 93: invokevirtual java/lang/NumberFormatException.getMessage ()Ljava/lang/String;
      // 96: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 99: pop
      // 9a: aload 2
      // 9b: aload 5
      // 9d: aload 4
      // 9f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // a2: aload 3
      // a3: invokevirtual java/util/logging/Logger.log (Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
      // a6: iinc 1 1
      // a9: goto 02
      // ac: return
      // ad: astore 2
      // ae: goto a6
   }

   public String getDate() {
      return this.date;
   }

   public String getFormattedText() {
      StringBuffer var2 = new StringBuffer();
      if (this.originalID == null) {
         return this.getText();
      } else {
         String var1 = this.year;
         if (var1 != null && !var1.equals("")) {
            var2.append(formatAndParse(formatYearOut, formatYearIn, this.year));
         }

         if (!this.date.equals("")) {
            if (this.isMonthOnly()) {
               var2.append(formatAndParse(formatMonthOut, formatDateIn, this.date));
            } else {
               var2.append(formatAndParse(formatDateOut, formatDateIn, this.date));
            }
         }

         if (!this.time.equals("")) {
            if (this.isHoursOnly()) {
               var2.append(formatAndParse(formatHoursOut, formatTimeIn, this.time));
            } else {
               var2.append(formatAndParse(formatTimeOut, formatTimeIn, this.time));
            }
         }

         return var2.toString();
      }
   }

   @Override
   public String getIdentifier() {
      return "TDRC";
   }

   public String getOriginalID() {
      return this.originalID;
   }

   public String getTime() {
      return this.time;
   }

   public String getYear() {
      return this.year;
   }

   public boolean isHoursOnly() {
      return this.hoursOnly;
   }

   public boolean isMonthOnly() {
      return this.monthOnly;
   }

   public void setDate(String var1) {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Setting date to:");
      var2.append(var1);
      var3.finest(var2.toString());
      this.date = var1;
   }

   public void setHoursOnly(boolean var1) {
      this.hoursOnly = var1;
   }

   public void setMonthOnly(boolean var1) {
      this.monthOnly = var1;
   }

   public void setTime(String var1) {
      Logger var2 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Setting time to:");
      var3.append(var1);
      var2.finest(var3.toString());
      this.time = var1;
   }

   public void setYear(String var1) {
      Logger var3 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("Setting year to");
      var2.append(var1);
      var3.finest(var2.toString());
      this.year = var1;
   }
}

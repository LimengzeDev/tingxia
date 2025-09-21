package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class AiffUtil {
   private static final Charset LATIN1 = Charset.availableCharsets().get("ISO-8859-1");
   private static final SimpleDateFormat dateFmt = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ");

   public static String bytesToPascalString(byte[] var0) {
      return new String(var0, 0, var0[0], LATIN1);
   }

   public static String formatDate(Date var0) {
      return dateFmt.format(var0);
   }

   public static String read4Chars(RandomAccessFile var0) throws IOException {
      StringBuffer var2 = new StringBuffer(4);

      for (int var1 = 0; var1 < 4; var1++) {
         var2.append((char)var0.read());
      }

      return var2.toString();
   }

   public static double read80BitDouble(RandomAccessFile var0) throws IOException {
      byte[] var1 = new byte[10];
      var0.readFully(var1);
      return new ExtDouble(var1).toDouble();
   }

   public static String readPascalString(RandomAccessFile var0) throws IOException {
      int var1 = var0.read();
      byte[] var2 = new byte[var1 + 1];
      var0.read(var2, 1, var1);
      var2[0] = (byte)var1;
      return bytesToPascalString(var2);
   }

   public static long readUINT32(RandomAccessFile var0) throws IOException {
      long var2 = 0L;

      for (int var1 = 0; var1 < 4; var1++) {
         var2 = var2 << 8 | (long)var0.read();
      }

      return var2;
   }

   public static Date timestampToDate(long var0) {
      Calendar var4 = Calendar.getInstance();
      var4.set(1904, 0, 1, 0, 0, 0);
      int var2 = (int)(var0 / 3600L);
      int var3 = (int)(var0 - (long)var2 * 3600L);
      var4.add(11, var2);
      var4.add(13, var3);
      return var4.getTime();
   }
}

package org.jaudiotagger.audio.asf.util;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.GregorianCalendar;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.logging.ErrorMessage;

public class Utils {
   static final boolean $assertionsDisabled = false;
   public static final long DIFF_BETWEEN_ASF_DATE_AND_JAVA_DATE = 11644470000000L;
   public static final String LINE_SEPARATOR = System.getProperty("line.separator");
   private static final int MAXIMUM_STRING_LENGTH_ALLOWED = 32766;

   public static void checkStringLengthNullSafe(String var0) throws IllegalArgumentException {
      if (var0 != null && var0.length() > 32766) {
         throw new IllegalArgumentException(ErrorMessage.WMA_LENGTH_OF_STRING_IS_TOO_LARGE.getMsg(var0.length() * 2));
      }
   }

   public static void copy(InputStream var0, OutputStream var1, long var2) throws IOException {
      byte[] var9 = new byte[8192];
      long var5 = 0L;

      while (var5 < var2) {
         long var7 = var2 - var5;
         int var4;
         if (var7 < 8192L) {
            var4 = (int)var7;
         } else {
            var4 = 8192;
         }

         var4 = var0.read(var9, 0, var4);
         if (var4 == -1) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Inputstream has to continue for another ");
            var10.append(var7);
            var10.append(" bytes.");
            throw new IOException(var10.toString());
         }

         var1.write(var9, 0, var4);
         var5 += (long)var4;
      }
   }

   public static void flush(InputStream var0, OutputStream var1) throws IOException {
      byte[] var3 = new byte[8192];

      while (true) {
         int var2 = var0.read(var3);
         if (var2 == -1) {
            return;
         }

         var1.write(var3, 0, var2);
      }
   }

   public static byte[] getBytes(long var0, int var2) {
      byte[] var4 = new byte[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         var4[var3] = (byte)((int)(var0 >>> var3 * 8 & 255L));
      }

      return var4;
   }

   public static byte[] getBytes(String var0, Charset var1) {
      ByteBuffer var2 = var1.encode(var0);
      byte[] var3 = new byte[var2.limit()];
      ((Buffer)var2).rewind();
      var2.get(var3);
      return var3;
   }

   public static GregorianCalendar getDateOf(BigInteger var0) {
      GregorianCalendar var1 = new GregorianCalendar();
      var1.setTime(new Date(var0.divide(new BigInteger("10")).longValue() - 11644470000000L));
      return var1;
   }

   public static boolean isBlank(String var0) {
      if (var0 == null) {
         return true;
      } else {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            if (!Character.isWhitespace(var0.charAt(var1))) {
               return false;
            }
         }

         return true;
      }
   }

   public static boolean isStringLengthValidNullSafe(String var0) {
      return var0 == null || var0.length() <= 32766;
   }

   public static BigInteger readBig64(InputStream var0) throws IOException {
      byte[] var3 = new byte[8];
      byte[] var2 = new byte[8];
      if (var0.read(var3) != 8) {
         throw new EOFException();
      } else {
         for (int var1 = 0; var1 < 8; var1++) {
            var2[7 - var1] = var3[var1];
         }

         return new BigInteger(var2);
      }
   }

   public static byte[] readBinary(InputStream var0, long var1) throws IOException {
      byte[] var3 = new byte[(int)var1];
      var0.read(var3);
      return var3;
   }

   public static String readCharacterSizedString(InputStream var0) throws IOException {
      StringBuilder var4 = new StringBuilder();
      int var3 = readUINT16(var0);
      int var2 = var0.read() | var0.read() << 8;

      while (true) {
         int var1 = var2;
         if (var2 != 0) {
            var4.append((char)var2);
            var1 = var0.read() | var0.read() << 8;
         }

         var2 = var1;
         if (var1 == 0) {
            var2 = var1;
            if (var4.length() + 1 <= var3) {
               if (var3 == var4.length() + 1) {
                  return var4.toString();
               }

               throw new IllegalStateException("Invalid Data for current interpretation");
            }
         }
      }
   }

   public static String readFixedSizeUTF16Str(InputStream var0, int var1) throws IOException {
      byte[] var2 = new byte[var1];
      if (var0.read(var2) == var1) {
         byte[] var3 = var2;
         if (var1 >= 2) {
            var3 = var2;
            if (var2[var1 - 1] == 0) {
               var1 -= 2;
               var3 = var2;
               if (var2[var1] == 0) {
                  var3 = new byte[var1];
                  System.arraycopy(var2, 0, var3, 0, var1);
               }
            }
         }

         return new String(var3, "UTF-16LE");
      } else {
         throw new IllegalStateException("Couldn't read the necessary amount of bytes.");
      }
   }

   public static GUID readGUID(InputStream var0) throws IOException {
      if (var0 == null) {
         throw new IllegalArgumentException("Argument must not be null");
      } else {
         int[] var2 = new int[16];

         for (int var1 = 0; var1 < 16; var1++) {
            var2[var1] = var0.read();
         }

         return new GUID(var2);
      }
   }

   public static int readUINT16(InputStream var0) throws IOException {
      int var1 = var0.read();
      return var0.read() << 8 | var1;
   }

   public static long readUINT32(InputStream var0) throws IOException {
      long var2 = 0L;

      for (byte var1 = 0; var1 <= 24; var1 += 8) {
         var2 |= (long)var0.read() << var1;
      }

      return var2;
   }

   public static long readUINT64(InputStream var0) throws IOException {
      long var2 = 0L;

      for (byte var1 = 0; var1 <= 56; var1 += 8) {
         var2 |= (long)var0.read() << var1;
      }

      return var2;
   }

   public static String readUTF16LEStr(InputStream var0) throws IOException {
      int var2 = readUINT16(var0);
      byte[] var3 = new byte[var2];
      int var1 = var0.read(var3);
      if (var1 == var2 || var2 == 0 && var1 == -1) {
         byte[] var4 = var3;
         if (var2 >= 2) {
            var4 = var3;
            if (var3[var2 - 1] == 0) {
               var1 = var2 - 2;
               var4 = var3;
               if (var3[var1] == 0) {
                  var4 = new byte[var1];
                  System.arraycopy(var3, 0, var4, 0, var1);
               }
            }
         }

         return new String(var4, AsfHeader.ASF_CHARSET.name());
      } else {
         throw new IllegalStateException("Invalid Data for current interpretation");
      }
   }

   public static void writeUINT16(int var0, OutputStream var1) throws IOException {
      if (var0 < 0) {
         throw new IllegalArgumentException("positive value expected.");
      } else {
         byte[] var3 = new byte[2];

         for (byte var2 = 0; var2 <= 8; var2 += 8) {
            var3[var2 / 8] = (byte)(var0 >> var2 & 0xFF);
         }

         var1.write(var3);
      }
   }

   public static void writeUINT32(long var0, OutputStream var2) throws IOException {
      if (var0 < 0L) {
         throw new IllegalArgumentException("positive value expected.");
      } else {
         byte[] var4 = new byte[4];

         for (byte var3 = 0; var3 <= 24; var3 += 8) {
            var4[var3 / 8] = (byte)((int)(var0 >> var3 & 255L));
         }

         var2.write(var4);
      }
   }

   public static void writeUINT64(long var0, OutputStream var2) throws IOException {
      if (var0 < 0L) {
         throw new IllegalArgumentException("positive value expected.");
      } else {
         byte[] var4 = new byte[8];

         for (byte var3 = 0; var3 <= 56; var3 += 8) {
            var4[var3 / 8] = (byte)((int)(var0 >> var3 & 255L));
         }

         var2.write(var4);
      }
   }
}

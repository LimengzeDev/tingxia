package org.jaudiotagger.audio.generic;

import java.io.DataInput;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;

public class Utils {
   private static final int MAX_BASE_TEMP_FILENAME_LENGTH = 20;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.generic.utils");

   public static void copy(byte[] var0, byte[] var1, int var2) {
      System.arraycopy(var0, 0, var1, var2, var0.length);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean copy(File var0, File var1) {
      IOException var10000;
      label36: {
         byte[] var3;
         FileOutputStream var4;
         FileInputStream var5;
         try {
            var5 = new FileInputStream(var0);
            var4 = new FileOutputStream(var1);
            var3 = new byte[8192];
         } catch (IOException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label36;
         }

         while (true) {
            int var2;
            try {
               var2 = var5.read(var3);
            } catch (IOException var7) {
               var10000 = var7;
               boolean var11 = false;
               break;
            }

            if (var2 <= -1) {
               try {
                  var5.close();
                  var4.close();
                  if (var0.length() != var1.length()) {
                     var1.delete();
                     return false;
                  }

                  return true;
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var13 = false;
                  break;
               }
            }

            try {
               var4.write(var3, 0, var2);
            } catch (IOException var8) {
               var10000 = var8;
               boolean var12 = false;
               break;
            }
         }
      }

      IOException var10 = var10000;
      var10.printStackTrace();
      return false;
   }

   public static String getBaseFilenameForTempFile(File var0) {
      String var1 = getMinBaseFilenameAllowedForTempFile(var0);
      return var1.length() <= 20 ? var1 : var1.substring(0, 20);
   }

   public static byte[] getDefaultBytes(String var0, String var1) {
      try {
         return var0.getBytes(var1);
      } catch (UnsupportedEncodingException var2) {
         throw new RuntimeException(var2);
      }
   }

   public static String getExtension(File var0) {
      String var2 = var0.getName().toLowerCase();
      int var1 = var2.lastIndexOf(".");
      return var1 == -1 ? "" : var2.substring(var1 + 1);
   }

   public static int getIntBE(ByteBuffer var0, int var1, int var2) {
      return (int)getLongBE(var0, var1, var2);
   }

   public static int getIntBE(byte[] var0, int var1, int var2) {
      return (int)getLongBE(ByteBuffer.wrap(var0), var1, var2);
   }

   public static int getIntLE(byte[] var0) {
      return (int)getLongLE(ByteBuffer.wrap(var0), 0, var0.length - 1);
   }

   public static int getIntLE(byte[] var0, int var1, int var2) {
      return (int)getLongLE(ByteBuffer.wrap(var0), var1, var2);
   }

   public static long getLongBE(ByteBuffer var0, int var1, int var2) {
      long var4 = 0L;

      for (int var3 = 0; var3 < var2 - var1 + 1; var3++) {
         var4 += (long)(var0.get(var2 - var3) & 255) << var3 * 8;
      }

      return var4;
   }

   public static long getLongLE(ByteBuffer var0, int var1, int var2) {
      long var4 = 0L;

      for (int var3 = 0; var3 < var2 - var1 + 1; var3++) {
         var4 += (long)((var0.get(var1 + var3) & 255) << var3 * 8);
      }

      return var4;
   }

   public static String getMinBaseFilenameAllowedForTempFile(File var0) {
      String var1 = AudioFile.getBaseFilename(var0);
      if (var1.length() >= 3) {
         return var1;
      } else if (var1.length() == 1) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append("000");
         return var5.toString();
      } else if (var1.length() == 1) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("00");
         return var4.toString();
      } else {
         String var2 = var1;
         if (var1.length() == 2) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append("0");
            var2 = var3.toString();
         }

         return var2;
      }
   }

   public static short getShortBE(ByteBuffer var0, int var1, int var2) {
      return (short)getIntBE(var0, var1, var2);
   }

   public static byte[] getSizeBEInt16(short var0) {
      return new byte[]{(byte)(var0 >> 8 & 0xFF), (byte)(var0 & 255)};
   }

   public static byte[] getSizeBEInt32(int var0) {
      return new byte[]{(byte)(var0 >> 24 & 0xFF), (byte)(var0 >> 16 & 0xFF), (byte)(var0 >> 8 & 0xFF), (byte)(var0 & 0xFF)};
   }

   public static byte[] getSizeLEInt32(int var0) {
      return new byte[]{
         (byte)(var0 & 0xFF), (byte)((int)((long)(var0 >>> 8) & 255L)), (byte)((int)((long)(var0 >>> 16) & 255L)), (byte)((int)((long)(var0 >>> 24) & 255L))
      };
   }

   public static String getString(ByteBuffer var0, int var1, int var2, String var3) {
      byte[] var4 = new byte[var2];
      ((Buffer)var0).position(var0.position() + var1);
      var0.get(var4);

      try {
         return new String(var4, 0, var2, var3);
      } catch (UnsupportedEncodingException var5) {
         throw new RuntimeException(var5);
      }
   }

   public static String getString(byte[] var0, int var1, int var2, String var3) {
      try {
         return new String(var0, var1, var2, var3);
      } catch (UnsupportedEncodingException var4) {
         throw new RuntimeException(var4);
      }
   }

   public static byte[] getUTF8Bytes(String var0) throws UnsupportedEncodingException {
      return var0.getBytes("UTF-8");
   }

   public static int read(ByteBuffer var0) {
      return var0.get() & 0xFF;
   }

   public static int readInt16(DataInput var0) throws IOException {
      byte[] var1 = new byte[]{0, 0};
      var0.readFully(var1, 0, 2);
      return ByteBuffer.wrap(var1).getShort();
   }

   public static String readString(DataInput var0, int var1) throws IOException {
      byte[] var2 = new byte[var1];
      var0.readFully(var2);
      return new String(var2);
   }

   public static int readUBEInt16(ByteBuffer var0) {
      return (readUInt8(var0) << 8) + 0 + readUInt8(var0);
   }

   public static int readUBEInt24(ByteBuffer var0) {
      return (readUBEInt16(var0) << 16) + 0 + readUInt8(var0);
   }

   public static int readUBEInt32(ByteBuffer var0) {
      return (readUBEInt16(var0) << 16) + 0 + readUBEInt16(var0);
   }

   public static long readUInt64(ByteBuffer var0) {
      return (long)(readUBEInt32(var0) << 32) + 0L + (long)readUBEInt32(var0);
   }

   public static int readUInt8(ByteBuffer var0) {
      return read(var0);
   }

   public static int readUint16(DataInput var0) throws IOException {
      byte[] var1 = new byte[]{0, 0, 0, 0};
      var0.readFully(var1, 2, 2);
      return ByteBuffer.wrap(var1).getInt();
   }

   public static long readUint32(DataInput var0) throws IOException {
      byte[] var1 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0};
      var0.readFully(var1, 4, 4);
      return ByteBuffer.wrap(var1).getLong();
   }

   public static int readUint32AsInt(DataInput var0) throws IOException {
      long var1 = readUint32(var0);
      if (var1 <= 2147483647L) {
         return (int)var1;
      } else {
         throw new IOException("uint32 value read overflows int");
      }
   }

   public static boolean rename(File var0, File var1) {
      Logger var4 = logger;
      Level var2 = Level.CONFIG;
      StringBuilder var3 = new StringBuilder();
      var3.append("Renaming From:");
      var3.append(var0.getAbsolutePath());
      var3.append(" to ");
      var3.append(var1.getAbsolutePath());
      var4.log(var2, var3.toString());
      if (var1.exists()) {
         Logger var9 = logger;
         var2 = Level.SEVERE;
         StringBuilder var5 = new StringBuilder();
         var5.append("Destination File:");
         var5.append(var1);
         var5.append(" already exists");
         var9.log(var2, var5.toString());
         return false;
      } else if (!var0.renameTo(var1)) {
         if (copy(var0, var1)) {
            if (!var0.delete()) {
               Logger var8 = logger;
               var2 = Level.SEVERE;
               StringBuilder var10 = new StringBuilder();
               var10.append("Unable to delete File:");
               var10.append(var0);
               var8.log(var2, var10.toString());
               var1.delete();
               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         return true;
      }
   }
}

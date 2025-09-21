package org.jaudiotagger.tag.id3;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ID3Unsynchronization {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   public static boolean requiresUnsynchronization(byte[] var0) {
      for (int var1 = 0; var1 < var0.length - 1; var1++) {
         if ((var0[var1] & 255) == 255 && (var0[var1 + 1] & 224) == 224) {
            if (logger.isLoggable(Level.FINEST)) {
               Logger var2 = logger;
               StringBuilder var3 = new StringBuilder();
               var3.append("Unsynchronisation required found bit at:");
               var3.append(var1);
               var2.finest(var3.toString());
            }

            return true;
         }
      }

      return false;
   }

   public static ByteBuffer synchronize(ByteBuffer var0) {
      int var6 = var0.remaining();
      byte[] var7 = new byte[var6 + 1];
      var0.get(var7, 0, var6);
      int var3 = 0;
      int var5 = 0;
      boolean var2 = true;

      while (var3 < var6) {
         byte var1;
         int var4;
         label21: {
            var1 = var7[var3];
            if (!var2) {
               var4 = var5;
               if (var1 == 0) {
                  break label21;
               }
            }

            var7[var5] = var1;
            var4 = var5 + 1;
         }

         if ((var1 & 255) != 255) {
            var2 = true;
         } else {
            var2 = false;
         }

         var3++;
         var5 = var4;
      }

      return ByteBuffer.wrap(var7, 0, var5);
   }

   public static byte[] unsynchronize(byte[] var0) {
      ByteArrayInputStream var4 = new ByteArrayInputStream(var0);
      ByteArrayOutputStream var5 = new ByteArrayOutputStream(var0.length);
      int var1 = 0;

      while (var4.available() > 0) {
         int var3 = var4.read();
         int var2 = var1 + 1;
         var5.write(var3);
         var1 = var2;
         if ((var3 & 0xFF) == 255) {
            var1 = var2;
            if (var4.available() > 0) {
               var4.mark(1);
               var1 = var4.read();
               if ((var1 & 224) == 224) {
                  if (logger.isLoggable(Level.FINEST)) {
                     Logger var6 = logger;
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Writing unsynchronisation bit at:");
                     var7.append(var2);
                     var6.finest(var7.toString());
                  }

                  var5.write(0);
               } else if (var1 == 0) {
                  if (logger.isLoggable(Level.FINEST)) {
                     Logger var9 = logger;
                     StringBuilder var10 = new StringBuilder();
                     var10.append("Inserting zero unsynchronisation bit at:");
                     var10.append(var2);
                     var9.finest(var10.toString());
                  }

                  var5.write(0);
               }

               var4.reset();
               var1 = var2;
            }
         }
      }

      if ((var0[var0.length - 1] & 255) == 255) {
         logger.finest("Adding unsynchronisation bit at end of stream");
         var5.write(0);
      }

      return var5.toByteArray();
   }
}

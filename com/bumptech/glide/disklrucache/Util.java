package com.bumptech.glide.disklrucache;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

final class Util {
   static final Charset US_ASCII = Charset.forName("US-ASCII");
   static final Charset UTF_8 = Charset.forName("UTF-8");

   private Util() {
   }

   static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (RuntimeException var1) {
            throw var1;
         } catch (Exception var2) {
         }
      }
   }

   static void deleteContents(File var0) throws IOException {
      File[] var3 = var0.listFiles();
      if (var3 != null) {
         for (File var4 : var3) {
            if (var4.isDirectory()) {
               deleteContents(var4);
            }

            if (!var4.delete()) {
               StringBuilder var6 = new StringBuilder();
               var6.append("failed to delete file: ");
               var6.append(var4);
               throw new IOException(var6.toString());
            }
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("not a readable directory: ");
         var5.append(var0);
         throw new IOException(var5.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String readFully(Reader var0) throws IOException {
      String var25;
      label110: {
         Throwable var10000;
         label109: {
            StringWriter var3;
            try {
               var3 = new StringWriter();
               var2 = new char[1024];
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label109;
            }

            while (true) {
               int var1;
               try {
                  var1 = var0.read(var2);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break;
               }

               if (var1 == -1) {
                  try {
                     var25 = var3.toString();
                     break label110;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var28 = false;
                     break;
                  }
               }

               try {
                  var3.write(var2, 0, var1);
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var27 = false;
                  break;
               }
            }
         }

         Throwable var24 = var10000;
         var0.close();
         throw var24;
      }

      var0.close();
      return var25;
   }
}

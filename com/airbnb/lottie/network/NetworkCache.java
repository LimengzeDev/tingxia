package com.airbnb.lottie.network;

import android.util.Pair;
import com.airbnb.lottie.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class NetworkCache {
   private final LottieNetworkCacheProvider cacheProvider;

   public NetworkCache(LottieNetworkCacheProvider var1) {
      this.cacheProvider = var1;
   }

   private static String filenameForUrl(String var0, FileExtension var1, boolean var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("lottie_cache_");
      var3.append(var0.replaceAll("\\W+", ""));
      if (var2) {
         var0 = var1.tempExtension();
      } else {
         var0 = var1.extension;
      }

      var3.append(var0);
      return var3.toString();
   }

   private File getCachedFile(String var1) throws FileNotFoundException {
      File var2 = new File(this.parentDir(), filenameForUrl(var1, FileExtension.JSON, false));
      if (var2.exists()) {
         return var2;
      } else {
         File var3 = new File(this.parentDir(), filenameForUrl(var1, FileExtension.ZIP, false));
         return var3.exists() ? var3 : null;
      }
   }

   private File parentDir() {
      File var1 = this.cacheProvider.getCacheDir();
      if (var1.isFile()) {
         var1.delete();
      }

      if (!var1.exists()) {
         var1.mkdirs();
      }

      return var1;
   }

   public void clear() {
      File var3 = this.parentDir();
      if (var3.exists()) {
         File[] var4 = var3.listFiles();
         if (var4 != null && var4.length > 0) {
            var4 = var3.listFiles();
            int var2 = var4.length;

            for (int var1 = 0; var1 < var2; var1++) {
               var4[var1].delete();
            }
         }

         var3.delete();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   Pair<FileExtension, InputStream> fetch(String var1) {
      File var4;
      try {
         var4 = this.getCachedFile(var1);
      } catch (FileNotFoundException var7) {
         boolean var10001 = false;
         return null;
      }

      if (var4 == null) {
         return null;
      } else {
         FileInputStream var3;
         try {
            var3 = new FileInputStream(var4);
         } catch (FileNotFoundException var6) {
            boolean var8 = false;
            return null;
         }

         FileExtension var2;
         if (var4.getAbsolutePath().endsWith(".zip")) {
            var2 = FileExtension.ZIP;
         } else {
            var2 = FileExtension.JSON;
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("Cache hit for ");
         var5.append(var1);
         var5.append(" at ");
         var5.append(var4.getAbsolutePath());
         Logger.debug(var5.toString());
         return new Pair(var2, var3);
      }
   }

   void renameTempFile(String var1, FileExtension var2) {
      var1 = filenameForUrl(var1, var2, true);
      File var7 = new File(this.parentDir(), var1);
      File var6 = new File(var7.getAbsolutePath().replace(".temp", ""));
      boolean var3 = var7.renameTo(var6);
      StringBuilder var4 = new StringBuilder();
      var4.append("Copying temp file to real file (");
      var4.append(var6);
      var4.append(")");
      Logger.debug(var4.toString());
      if (!var3) {
         var4 = new StringBuilder();
         var4.append("Unable to rename cache file ");
         var4.append(var7.getAbsolutePath());
         var4.append(" to ");
         var4.append(var6.getAbsolutePath());
         var4.append(".");
         Logger.warning(var4.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   File writeTempCacheFile(String var1, InputStream var2, FileExtension var3) throws IOException {
      var1 = filenameForUrl(var1, var3, true);
      File var65 = new File(this.parentDir(), var1);

      label302: {
         Throwable var10000;
         label306: {
            try {
               var63 = new FileOutputStream(var65);
            } catch (Throwable var61) {
               var10000 = var61;
               boolean var10001 = false;
               break label306;
            }

            label307: {
               label296: {
                  byte[] var5;
                  try {
                     var5 = new byte[1024];
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var68 = false;
                     break label296;
                  }

                  while (true) {
                     int var4;
                     try {
                        var4 = var2.read(var5);
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var69 = false;
                        break;
                     }

                     if (var4 == -1) {
                        try {
                           var63.flush();
                           break label307;
                        } catch (Throwable var57) {
                           var10000 = var57;
                           boolean var71 = false;
                           break;
                        }
                     }

                     try {
                        var63.write(var5, 0, var4);
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var70 = false;
                        break;
                     }
                  }
               }

               Throwable var66 = var10000;

               try {
                  var63.close();
                  throw var66;
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var72 = false;
                  break label306;
               }
            }

            label282:
            try {
               var63.close();
               break label302;
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var73 = false;
               break label282;
            }
         }

         Throwable var64 = var10000;
         var2.close();
         throw var64;
      }

      var2.close();
      return var65;
   }
}

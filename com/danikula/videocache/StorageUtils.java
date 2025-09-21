package com.danikula.videocache;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class StorageUtils {
   private static final String INDIVIDUAL_DIR_NAME = "video-cache";
   private static final Logger LOG = LoggerFactory.getLogger("StorageUtils");

   private static File getCacheDirectory(Context var0, boolean var1) {
      String var2;
      try {
         var2 = Environment.getExternalStorageState();
      } catch (NullPointerException var4) {
         var2 = "";
      }

      File var3;
      if (var1 && "mounted".equals(var2)) {
         var3 = getExternalCacheDir(var0);
      } else {
         var3 = null;
      }

      File var6 = var3;
      if (var3 == null) {
         var6 = var0.getCacheDir();
      }

      var3 = var6;
      if (var6 == null) {
         StringBuilder var7 = new StringBuilder();
         var7.append("/data/data/");
         var7.append(var0.getPackageName());
         var7.append("/cache/");
         String var5 = var7.toString();
         Logger var10 = LOG;
         StringBuilder var8 = new StringBuilder();
         var8.append("Can't define system cache directory! '");
         var8.append(var5);
         var8.append("%s' will be used.");
         var10.warn(var8.toString());
         var3 = new File(var5);
      }

      return var3;
   }

   private static File getExternalCacheDir(Context var0) {
      File var1 = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), var0.getPackageName()), "cache");
      if (!var1.exists() && !var1.mkdirs()) {
         LOG.warn("Unable to create external cache directory");
         return null;
      } else {
         return var1;
      }
   }

   public static File getIndividualCacheDirectory(Context var0) {
      return new File(getCacheDirectory(var0, true), "video-cache");
   }
}

package com.luck.picture.lib.manager;

import android.content.Context;
import android.os.Environment;
import com.luck.picture.lib.basic.PictureMediaScannerConnection;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;

public class PictureCacheManager {
   public static void deleteAllCacheDirFile(Context var0) {
      deleteAllCacheDirFile(var0, false, null);
   }

   public static void deleteAllCacheDirFile(Context var0, OnCallbackListener<String> var1) {
      deleteAllCacheDirFile(var0, false, var1);
   }

   private static void deleteAllCacheDirFile(Context var0, boolean var1, OnCallbackListener<String> var2) {
      File var6 = var0.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
      byte var4 = 0;
      if (var6 != null) {
         File[] var7 = var6.listFiles();
         if (var7 != null) {
            for (File var12 : var7) {
               if (var12.isFile() && var12.delete()) {
                  if (var1) {
                     PictureThreadUtils.runOnUiThread(new Runnable(var0, var12) {
                        final Context val$context;
                        final File val$file;

                        {
                           this.val$context = var1;
                           this.val$file = var2;
                        }

                        @Override
                        public void run() {
                           new PictureMediaScannerConnection(this.val$context, this.val$file.getAbsolutePath());
                        }
                     });
                  } else if (var2 != null) {
                     var2.onCall(var12.getAbsolutePath());
                  }
               }
            }
         }
      }

      var6 = var0.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
      if (var6 != null) {
         File[] var14 = var6.listFiles();
         if (var14 != null) {
            for (File var17 : var14) {
               if (var17.isFile() && var17.delete()) {
                  if (var1) {
                     PictureThreadUtils.runOnUiThread(new Runnable(var0, var17) {
                        final Context val$context;
                        final File val$file;

                        {
                           this.val$context = var1;
                           this.val$file = var2;
                        }

                        @Override
                        public void run() {
                           new PictureMediaScannerConnection(this.val$context, this.val$file.getAbsolutePath());
                        }
                     });
                  } else if (var2 != null) {
                     var2.onCall(var17.getAbsolutePath());
                  }
               }
            }
         }
      }

      var6 = var0.getExternalFilesDir(Environment.DIRECTORY_MUSIC);
      if (var6 != null) {
         File[] var18 = var6.listFiles();
         if (var18 != null) {
            int var11 = var18.length;

            for (int var9 = var4; var9 < var11; var9++) {
               var6 = var18[var9];
               if (var6.isFile() && var6.delete()) {
                  if (var1) {
                     PictureThreadUtils.runOnUiThread(new Runnable(var0, var6) {
                        final Context val$context;
                        final File val$file;

                        {
                           this.val$context = var1;
                           this.val$file = var2;
                        }

                        @Override
                        public void run() {
                           new PictureMediaScannerConnection(this.val$context, this.val$file.getAbsolutePath());
                        }
                     });
                  } else if (var2 != null) {
                     var2.onCall(var6.getAbsolutePath());
                  }
               }
            }
         }
      }
   }

   public static void deleteAllCacheDirRefreshFile(Context var0) {
      deleteAllCacheDirFile(var0, true, null);
   }

   public static void deleteCacheDirFile(Context var0, int var1) {
      deleteCacheDirFile(var0, var1, false, null);
   }

   public static void deleteCacheDirFile(Context var0, int var1, OnCallbackListener<String> var2) {
      deleteCacheDirFile(var0, var1, false, var2);
   }

   private static void deleteCacheDirFile(Context var0, int var1, boolean var2, OnCallbackListener<String> var3) {
      String var5;
      if (var1 == SelectMimeType.ofImage()) {
         var5 = Environment.DIRECTORY_PICTURES;
      } else {
         var5 = Environment.DIRECTORY_MOVIES;
      }

      File var8 = var0.getExternalFilesDir(var5);
      if (var8 != null) {
         File[] var9 = var8.listFiles();
         if (var9 != null) {
            for (File var6 : var9) {
               if (var6.isFile() && var6.delete()) {
                  if (var2) {
                     PictureThreadUtils.runOnUiThread(new Runnable(var0, var6) {
                        final Context val$context;
                        final File val$file;

                        {
                           this.val$context = var1;
                           this.val$file = var2;
                        }

                        @Override
                        public void run() {
                           new PictureMediaScannerConnection(this.val$context, this.val$file.getAbsolutePath());
                        }
                     });
                  } else if (var3 != null) {
                     var3.onCall(var6.getAbsolutePath());
                  }
               }
            }
         }
      }
   }

   public static void deleteCacheDirFile(String var0) {
      deleteCacheDirFile(var0, null);
   }

   public static void deleteCacheDirFile(String var0, OnCallbackListener<String> var1) {
      File[] var4 = new File(var0).listFiles();
      if (var4 != null) {
         for (File var5 : var4) {
            if (var5.isFile() && var5.delete() && var1 != null) {
               var1.onCall(var5.getAbsolutePath());
            }
         }
      }
   }

   public static void deleteCacheRefreshDirFile(Context var0, int var1) {
      deleteCacheDirFile(var0, var1, true, null);
   }
}

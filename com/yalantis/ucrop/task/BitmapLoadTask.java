package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.BitmapFactory.Options;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.yalantis.ucrop.OkHttpClientStore;
import com.yalantis.ucrop.callback.BitmapLoadCallback;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Objects;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okio.BufferedSource;
import okio.Okio;
import okio.Sink;

public class BitmapLoadTask extends AsyncTask<Void, Void, BitmapLoadTask.BitmapWorkerResult> {
   private static final String TAG = "BitmapWorkerTask";
   private final BitmapLoadCallback mBitmapLoadCallback;
   private final WeakReference<Context> mContext;
   private Uri mInputUri;
   private Uri mOutputUri;
   private final int mRequiredHeight;
   private final int mRequiredWidth;

   public BitmapLoadTask(Context var1, Uri var2, Uri var3, int var4, int var5, BitmapLoadCallback var6) {
      this.mContext = new WeakReference<>(var1);
      this.mInputUri = var2;
      this.mOutputUri = var3;
      this.mRequiredWidth = var4;
      this.mRequiredHeight = var5;
      this.mBitmapLoadCallback = var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void downloadFile(Uri var1, Uri var2) throws NullPointerException, IOException {
      Log.d("BitmapWorkerTask", "downloadFile");
      Objects.requireNonNull(var2, "Output Uri is null - cannot download image");
      Context var8 = this.mContext.get();
      Objects.requireNonNull(var8, "Context is null");
      OkHttpClient var7 = OkHttpClientStore.INSTANCE.getClient();
      BufferedSource var5 = null;
      Object var4 = null;
      boolean var73 = false /* VF: Semaphore variable */;

      Throwable var89;
      label425: {
         try {
            var73 = true;
            Request.Builder var3 = new Request.Builder();
            var88 = var7.newCall(var3.url(var1.toString()).build()).execute();
            var73 = false;
         } finally {
            if (var73) {
               var84 = null;
               var82 = null;
               break label425;
            }
         }

         BufferedSource var6;
         try {
            var6 = var88.body().source();
         } catch (Throwable var80) {
            var82 = var88;
            var84 = null;
            var89 = var80;
            break label425;
         }

         Sink var83 = (Sink)var4;

         Throwable var10000;
         label426: {
            try {
               var85 = var8.getContentResolver().openOutputStream(var2);
            } catch (Throwable var79) {
               var10000 = var79;
               boolean var10001 = false;
               break label426;
            }

            label410:
            if (var85 != null) {
               var83 = (Sink)var4;

               try {
                  var87 = Okio.sink(var85);
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var96 = false;
                  break label410;
               }

               var83 = var87;

               try {
                  var6.readAll(var87);
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var97 = false;
                  break label410;
               }

               BitmapLoadUtils.close(var6);
               BitmapLoadUtils.close(var87);
               if (var88 != null) {
                  BitmapLoadUtils.close(var88.body());
               }

               var7.dispatcher().cancelAll();
               this.mInputUri = this.mOutputUri;
               return;
            } else {
               label428: {
                  var83 = (Sink)var4;

                  try {
                     var86 = new NullPointerException;
                  } catch (Throwable var78) {
                     var10000 = var78;
                     boolean var93 = false;
                     break label428;
                  }

                  var83 = (Sink)var4;

                  try {
                     var86./* $VF: Unable to resugar constructor */<init>("OutputStream for given output Uri is null");
                  } catch (Throwable var77) {
                     var10000 = var77;
                     boolean var94 = false;
                     break label428;
                  }

                  var83 = (Sink)var4;

                  label398:
                  try {
                     throw var86;
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var95 = false;
                     break label398;
                  }
               }
            }
         }

         var4 = var10000;
         var84 = var83;
         var5 = var6;
         var82 = var88;
         var89 = (Throwable)var4;
      }

      BitmapLoadUtils.close(var5);
      BitmapLoadUtils.close(var84);
      if (var82 != null) {
         BitmapLoadUtils.close(var82.body());
      }

      var7.dispatcher().cancelAll();
      this.mInputUri = this.mOutputUri;
      throw var89;
   }

   private void processInputUri() throws NullPointerException, IOException {
      String var1 = this.mInputUri.getScheme();
      StringBuilder var2 = new StringBuilder();
      var2.append("Uri scheme: ");
      var2.append(var1);
      Log.d("BitmapWorkerTask", var2.toString());
      if (!"http".equals(var1) && !"https".equals(var1)) {
         if (!"file".equals(var1) && !"content".equals(var1)) {
            var2 = new StringBuilder();
            var2.append("Invalid Uri scheme ");
            var2.append(var1);
            Log.e("BitmapWorkerTask", var2.toString());
            var2 = new StringBuilder();
            var2.append("Invalid Uri scheme");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      } else {
         try {
            this.downloadFile(this.mInputUri, this.mOutputUri);
            return;
         } catch (NullPointerException var3) {
            var1 = var3;
         } catch (IOException var4) {
            var1 = var4;
         }

         Log.e("BitmapWorkerTask", "Downloading failed", var1);
         throw var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected BitmapLoadTask.BitmapWorkerResult doInBackground(Void... var1) {
      Context var8 = this.mContext.get();
      if (var8 == null) {
         return new BitmapLoadTask.BitmapWorkerResult(new NullPointerException("context is null"));
      } else if (this.mInputUri == null) {
         return new BitmapLoadTask.BitmapWorkerResult(new NullPointerException("Input Uri cannot be null"));
      } else {
         label1601: {
            try {
               this.processInputUri();
               break label1601;
            } catch (NullPointerException var362) {
               var364 = var362;
            } catch (IOException var363) {
               var364 = var363;
            }

            return new BitmapLoadTask.BitmapWorkerResult((Exception)var364);
         }

         Options var9 = new Options();
         var9.inJustDecodeBounds = true;

         try {
            BitmapFactory.decodeStream(var8.getContentResolver().openInputStream(this.mInputUri), null, var9);
            var9.inSampleSize = BitmapLoadUtils.computeSize(var9.outWidth, var9.outHeight);
         } catch (Exception var337) {
            var337.printStackTrace();
         }

         int var2 = 0;
         var9.inJustDecodeBounds = false;
         Bitmap var365 = null;

         while (!var2) {
            Bitmap var6 = var365;

            OutOfMemoryError var376;
            label1592: {
               label1609: {
                  InputStream var10;
                  try {
                     var10 = var8.getContentResolver().openInputStream(this.mInputUri);
                  } catch (OutOfMemoryError var360) {
                     var376 = var360;
                     boolean var378 = false;
                     break label1592;
                  } catch (IOException var361) {
                     var10000 = var361;
                     boolean var10001 = false;
                     break label1609;
                  }

                  Bitmap var7;
                  BitmapLoadTask.BitmapWorkerResult var11;
                  label1610: {
                     label1611: {
                        try {
                           var7 = BitmapFactory.decodeStream(var10, null, var9);
                        } catch (Throwable var359) {
                           var376 = var359;
                           boolean var379 = false;
                           break label1611;
                        }

                        var365 = var7;

                        label1612: {
                           try {
                              if (var9.outWidth == -1) {
                                 break label1612;
                              }
                           } catch (Throwable var358) {
                              var376 = var358;
                              boolean var380 = false;
                              break label1611;
                           }

                           var365 = var7;

                           int var3;
                           try {
                              var3 = var9.outHeight;
                           } catch (Throwable var357) {
                              var376 = var357;
                              boolean var381 = false;
                              break label1611;
                           }

                           if (var3 != -1) {
                              var6 = var7;

                              try {
                                 BitmapLoadUtils.close(var10);
                              } catch (OutOfMemoryError var344) {
                                 var376 = var344;
                                 boolean var383 = false;
                                 break label1592;
                              } catch (IOException var345) {
                                 var10000 = var345;
                                 boolean var382 = false;
                                 break label1609;
                              }

                              var6 = var7;

                              boolean var5;
                              try {
                                 var5 = BitmapLoadUtils.checkSize(var7, var9);
                              } catch (OutOfMemoryError var342) {
                                 var376 = var342;
                                 boolean var385 = false;
                                 break label1592;
                              } catch (IOException var343) {
                                 var10000 = var343;
                                 boolean var384 = false;
                                 break label1609;
                              }

                              if (var5) {
                                 var365 = var7;
                              } else {
                                 var2 = 1;
                                 var365 = var7;
                              }
                              continue;
                           }
                        }

                        var365 = var7;

                        try {
                           var11 = new BitmapLoadTask.BitmapWorkerResult;
                        } catch (Throwable var356) {
                           var376 = var356;
                           boolean var386 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var371 = new IllegalArgumentException;
                        } catch (Throwable var355) {
                           var376 = var355;
                           boolean var387 = false;
                           break label1611;
                        }

                        var365 = var7;

                        StringBuilder var12;
                        try {
                           var12 = new StringBuilder;
                        } catch (Throwable var354) {
                           var376 = var354;
                           boolean var388 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var12./* $VF: Unable to resugar constructor */<init>();
                        } catch (Throwable var353) {
                           var376 = var353;
                           boolean var389 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var12.append("Bounds for bitmap could not be retrieved from the Uri: [");
                        } catch (Throwable var352) {
                           var376 = var352;
                           boolean var390 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var12.append(this.mInputUri);
                        } catch (Throwable var351) {
                           var376 = var351;
                           boolean var391 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var12.append("]");
                        } catch (Throwable var350) {
                           var376 = var350;
                           boolean var392 = false;
                           break label1611;
                        }

                        var365 = var7;

                        try {
                           var371./* $VF: Unable to resugar constructor */<init>(var12.toString());
                        } catch (Throwable var349) {
                           var376 = var349;
                           boolean var393 = false;
                           break label1611;
                        }

                        var365 = var7;

                        label1540:
                        try {
                           var11./* $VF: Unable to resugar constructor */<init>(var371);
                           break label1610;
                        } catch (Throwable var348) {
                           var376 = var348;
                           boolean var394 = false;
                           break label1540;
                        }
                     }

                     Throwable var374 = var376;
                     var6 = var365;

                     try {
                        BitmapLoadUtils.close(var10);
                     } catch (OutOfMemoryError var340) {
                        var376 = var340;
                        boolean var396 = false;
                        break label1592;
                     } catch (IOException var341) {
                        var10000 = var341;
                        boolean var395 = false;
                        break label1609;
                     }

                     var6 = var365;

                     try {
                        throw var374;
                     } catch (OutOfMemoryError var338) {
                        var376 = var338;
                        boolean var398 = false;
                        break label1592;
                     } catch (IOException var339) {
                        var10000 = var339;
                        boolean var397 = false;
                        break label1609;
                     }
                  }

                  var6 = var7;

                  try {
                     BitmapLoadUtils.close(var10);
                     return var11;
                  } catch (OutOfMemoryError var346) {
                     var376 = var346;
                     boolean var400 = false;
                     break label1592;
                  } catch (IOException var347) {
                     var10000 = var347;
                     boolean var399 = false;
                  }
               }

               IOException var372 = var10000;
               Log.e("BitmapWorkerTask", "doInBackground: ImageDecoder.createSource: ", var372);
               StringBuilder var366 = new StringBuilder();
               var366.append("Bitmap could not be decoded from the Uri: [");
               var366.append(this.mInputUri);
               var366.append("]");
               return new BitmapLoadTask.BitmapWorkerResult(new IllegalArgumentException(var366.toString(), var372));
            }

            OutOfMemoryError var367 = var376;
            Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", var367);
            var9.inSampleSize *= 2;
            var365 = var6;
         }

         if (var365 == null) {
            StringBuilder var368 = new StringBuilder();
            var368.append("Bitmap could not be decoded from the Uri: [");
            var368.append(this.mInputUri);
            var368.append("]");
            return new BitmapLoadTask.BitmapWorkerResult(new IllegalArgumentException(var368.toString()));
         } else {
            int var370 = BitmapLoadUtils.getExifOrientation(var8, this.mInputUri);
            int var4 = BitmapLoadUtils.exifToDegrees(var370);
            var2 = BitmapLoadUtils.exifToTranslation(var370);
            ExifInfo var375 = new ExifInfo(var370, var4, var2);
            Matrix var373 = new Matrix();
            if (var4 != 0) {
               var373.preRotate((float)var4);
            }

            if (var2 != 1) {
               var373.postScale((float)var2, 1.0F);
            }

            return !var373.isIdentity()
               ? new BitmapLoadTask.BitmapWorkerResult(BitmapLoadUtils.transformBitmap(var365, var373), var375)
               : new BitmapLoadTask.BitmapWorkerResult(var365, var375);
         }
      }
   }

   protected void onPostExecute(BitmapLoadTask.BitmapWorkerResult var1) {
      if (var1.mBitmapWorkerException == null) {
         this.mBitmapLoadCallback.onBitmapLoaded(var1.mBitmapResult, var1.mExifInfo, this.mInputUri, this.mOutputUri);
      } else {
         this.mBitmapLoadCallback.onFailure(var1.mBitmapWorkerException);
      }
   }

   public static class BitmapWorkerResult {
      Bitmap mBitmapResult;
      Exception mBitmapWorkerException;
      ExifInfo mExifInfo;

      public BitmapWorkerResult(Bitmap var1, ExifInfo var2) {
         this.mBitmapResult = var1;
         this.mExifInfo = var2;
      }

      public BitmapWorkerResult(Exception var1) {
         this.mBitmapWorkerException = var1;
      }
   }
}

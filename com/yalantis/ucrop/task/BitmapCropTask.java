package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.Bitmap.CompressFormat;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {
   private static final String CONTENT_SCHEME = "content";
   private static final int MIN_CROPPED_HEIGHT = 1;
   private static final String TAG = "BitmapCropTask";
   private int cropOffsetX;
   private int cropOffsetY;
   private final CompressFormat mCompressFormat;
   private final int mCompressQuality;
   private final WeakReference<Context> mContext;
   private final BitmapCropCallback mCropCallback;
   private final RectF mCropRect;
   private int mCroppedImageHeight;
   private int mCroppedImageWidth;
   private float mCurrentAngle;
   private final RectF mCurrentImageRect;
   private float mCurrentScale;
   private final ExifInfo mExifInfo;
   private final String mImageInputPath;
   private final Uri mImageInputUri;
   private final String mImageOutputPath;
   private final Uri mImageOutputUri;
   private final int mMaxResultImageSizeX;
   private final int mMaxResultImageSizeY;
   private Bitmap mViewBitmap;

   public BitmapCropTask(Context var1, Bitmap var2, ImageState var3, CropParameters var4, BitmapCropCallback var5) {
      this.mContext = new WeakReference<>(var1);
      this.mViewBitmap = var2;
      this.mCropRect = var3.getCropRect();
      this.mCurrentImageRect = var3.getCurrentImageRect();
      this.mCurrentScale = var3.getCurrentScale();
      this.mCurrentAngle = var3.getCurrentAngle();
      this.mMaxResultImageSizeX = var4.getMaxResultImageSizeX();
      this.mMaxResultImageSizeY = var4.getMaxResultImageSizeY();
      this.mCompressFormat = var4.getCompressFormat();
      this.mCompressQuality = var4.getCompressQuality();
      this.mImageInputPath = var4.getImageInputPath();
      this.mImageOutputPath = var4.getImageOutputPath();
      this.mImageInputUri = var4.getContentImageInputUri();
      this.mImageOutputUri = var4.getContentImageOutputUri();
      this.mExifInfo = var4.getExifInfo();
      this.mCropCallback = var5;
   }

   private void checkValidityCropBounds() {
      if (this.cropOffsetX < 0) {
         this.cropOffsetX = 0;
         this.mCroppedImageWidth = this.mViewBitmap.getWidth();
      }

      if (this.cropOffsetY < 0) {
         this.cropOffsetY = 0;
         this.mCroppedImageHeight = this.mViewBitmap.getHeight();
      }
   }

   private void copyExifForOutputFile(Context var1) throws IOException {
      boolean var2 = BitmapLoadUtils.hasContentScheme(this.mImageInputUri);
      boolean var3 = BitmapLoadUtils.hasContentScheme(this.mImageOutputUri);
      if (var2 && var3) {
         if (VERSION.SDK_INT >= 21) {
            ImageHeaderParser.copyExif(var1, this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageInputUri, this.mImageOutputUri);
         } else {
            Log.e("BitmapCropTask", "It is not possible to write exif info into file represented by \"content\" Uri if Android < LOLLIPOP");
         }
      } else if (var2) {
         ImageHeaderParser.copyExif(var1, this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageInputUri, this.mImageOutputPath);
      } else if (var3) {
         if (VERSION.SDK_INT >= 21) {
            ImageHeaderParser.copyExif(var1, new ExifInterface(this.mImageInputPath), this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageOutputUri);
         } else {
            Log.e("BitmapCropTask", "It is not possible to write exif info into file represented by \"content\" Uri if Android < LOLLIPOP");
         }
      } else {
         ImageHeaderParser.copyExif(new ExifInterface(this.mImageInputPath), this.mCroppedImageWidth, this.mCroppedImageHeight, this.mImageOutputPath);
      }
   }

   private boolean crop() throws IOException {
      Context var5 = this.mContext.get();
      if (var5 == null) {
         return false;
      } else {
         if (this.mMaxResultImageSizeX > 0 && this.mMaxResultImageSizeY > 0) {
            float var1 = this.mCropRect.width() / this.mCurrentScale;
            float var2 = this.mCropRect.height() / this.mCurrentScale;
            int var3 = this.mMaxResultImageSizeX;
            if (var1 > (float)var3 || var2 > (float)this.mMaxResultImageSizeY) {
               var1 = Math.min((float)var3 / var1, (float)this.mMaxResultImageSizeY / var2);
               Bitmap var6 = this.mViewBitmap;
               Bitmap var7 = Bitmap.createScaledBitmap(
                  var6, Math.round((float)var6.getWidth() * var1), Math.round((float)this.mViewBitmap.getHeight() * var1), false
               );
               var6 = this.mViewBitmap;
               if (var6 != var7) {
                  var6.recycle();
               }

               this.mViewBitmap = var7;
               this.mCurrentScale /= var1;
            }
         }

         if (this.mCurrentAngle != 0.0F) {
            Matrix var11 = new Matrix();
            var11.setRotate(this.mCurrentAngle, (float)(this.mViewBitmap.getWidth() / 2), (float)(this.mViewBitmap.getHeight() / 2));
            Bitmap var14 = this.mViewBitmap;
            var14 = Bitmap.createBitmap(var14, 0, 0, var14.getWidth(), this.mViewBitmap.getHeight(), var11, true);
            Bitmap var12 = this.mViewBitmap;
            if (var12 != var14) {
               var12.recycle();
            }

            this.mViewBitmap = var14;
         }

         this.cropOffsetX = Math.round((this.mCropRect.left - this.mCurrentImageRect.left) / this.mCurrentScale);
         this.cropOffsetY = Math.round((this.mCropRect.top - this.mCurrentImageRect.top) / this.mCurrentScale);
         this.mCroppedImageWidth = Math.round(this.mCropRect.width() / this.mCurrentScale);
         int var9 = Math.round(this.mCropRect.height() / this.mCurrentScale);
         this.mCroppedImageHeight = var9;
         boolean var4 = this.shouldCrop(this.mCroppedImageWidth, var9);
         StringBuilder var13 = new StringBuilder();
         var13.append("Should crop: ");
         var13.append(var4);
         Log.i("BitmapCropTask", var13.toString());
         if (var4) {
            this.checkValidityCropBounds();
            this.saveImage(Bitmap.createBitmap(this.mViewBitmap, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight));
            if (this.mCompressFormat.equals(CompressFormat.JPEG)) {
               this.copyExifForOutputFile(var5);
            }

            return true;
         } else {
            if (VERSION.SDK_INT >= 29 && FileUtils.isContent(this.mImageInputPath)) {
               FileUtils.writeFileFromIS(
                  var5.getContentResolver().openInputStream(Uri.parse(this.mImageInputPath)), new FileOutputStream(this.mImageOutputPath)
               );
            } else {
               FileUtils.copyFile(this.mImageInputPath, this.mImageOutputPath);
            }

            return false;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void saveImage(Bitmap var1) {
      Object var4 = this.mContext.get();
      if (var4 != null) {
         IOException var3 = null;
         Object var2 = null;
         boolean var33 = false /* VF: Semaphore variable */;

         label228: {
            label227: {
               label234: {
                  label235: {
                     label224: {
                        try {
                           var33 = true;
                           var4 = var4.getContentResolver().openOutputStream(this.mImageOutputUri);
                           var33 = false;
                           break label224;
                        } catch (IOException var39) {
                           var3 = var39;
                           var33 = false;
                        } finally {
                           if (var33) {
                              Object var41 = null;
                              var2 = var3;
                              var3 = (IOException)var41;
                              break label234;
                           }
                        }

                        var42 = null;
                        break label235;
                     }

                     label236: {
                        label217: {
                           try {
                              try {
                                 var2 = new ByteArrayOutputStream();
                                 break label217;
                              } catch (IOException var37) {
                                 var3 = var37;
                              }
                           } catch (Throwable var38) {
                              var3 = null;
                              var2 = var4;
                              var4 = var38;
                              break label234;
                           }

                           var42 = null;
                           break label236;
                        }

                        try {
                           var1.compress(this.mCompressFormat, this.mCompressQuality, (OutputStream)var2);
                           var4.write(var2.toByteArray());
                           var1.recycle();
                           break label227;
                        } catch (IOException var35) {
                           var3 = var35;
                        } finally {
                           ;
                        }

                        var42 = (ByteArrayOutputStream)var2;
                     }

                     var2 = var4;
                  }

                  try {
                     Log.e("BitmapCropTask", var3.getLocalizedMessage());
                  } finally {
                     ;
                  }

                  BitmapLoadUtils.close((Closeable)var2);
                  break label228;
               }

               BitmapLoadUtils.close((Closeable)var2);
               BitmapLoadUtils.close(var3);
               throw var4;
            }

            BitmapLoadUtils.close((Closeable)var4);
            var42 = (ByteArrayOutputStream)var2;
         }

         BitmapLoadUtils.close(var42);
      }
   }

   private boolean shouldCrop(int var1, int var2) {
      var1 = Math.round((float)Math.max(var1, var2) / 1000.0F);
      boolean var6 = true;
      if (this.mMaxResultImageSizeX > 0 && this.mMaxResultImageSizeY > 0) {
         return var6;
      } else {
         float var3 = Math.abs(this.mCropRect.left - this.mCurrentImageRect.left);
         float var4 = (float)(var1 + 1);
         boolean var5 = var6;
         if (!(var3 > var4)) {
            var5 = var6;
            if (!(Math.abs(this.mCropRect.top - this.mCurrentImageRect.top) > var4)) {
               var5 = var6;
               if (!(Math.abs(this.mCropRect.bottom - this.mCurrentImageRect.bottom) > var4)) {
                  var5 = var6;
                  if (!(Math.abs(this.mCropRect.right - this.mCurrentImageRect.right) > var4)) {
                     if (this.mCurrentAngle != 0.0F) {
                        var5 = var6;
                     } else {
                        var5 = false;
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected Throwable doInBackground(Void... var1) {
      Bitmap var4 = this.mViewBitmap;
      if (var4 == null) {
         return new NullPointerException("ViewBitmap is null");
      } else if (var4.isRecycled()) {
         return new NullPointerException("ViewBitmap is recycled");
      } else if (this.mCurrentImageRect.isEmpty()) {
         return new NullPointerException("CurrentImageRect is empty");
      } else if (this.mImageOutputUri == null) {
         return new NullPointerException("ImageOutputUri is null");
      } else {
         try {
            this.crop();
            this.mViewBitmap = null;
            return null;
         } catch (Throwable var3) {
            return var3;
         }
      }
   }

   protected void onPostExecute(Throwable var1) {
      BitmapCropCallback var2 = this.mCropCallback;
      if (var2 != null) {
         if (var1 == null) {
            Uri var3;
            if (BitmapLoadUtils.hasContentScheme(this.mImageOutputUri)) {
               var3 = this.mImageOutputUri;
            } else {
               var3 = Uri.fromFile(new File(this.mImageOutputPath));
            }

            this.mCropCallback.onBitmapCropped(var3, this.cropOffsetX, this.cropOffsetY, this.mCroppedImageWidth, this.mCroppedImageHeight);
         } else {
            var2.onCropFailure(var1);
         }
      }
   }
}

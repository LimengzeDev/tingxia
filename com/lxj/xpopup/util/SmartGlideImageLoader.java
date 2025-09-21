package com.lxj.xpopup.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ProgressBar;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.bitmap.Rotate;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.transition.Transition;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.DefaultOnStateChangedListener;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.lxj.xpopup.photoview.PhotoView;
import java.io.File;

public class SmartGlideImageLoader implements XPopupImageLoader {
   private int errImg;
   private boolean mBigImage;

   public SmartGlideImageLoader() {
   }

   public SmartGlideImageLoader(int var1) {
      this.errImg = var1;
   }

   public SmartGlideImageLoader(boolean var1, int var2) {
      this(var2);
      this.mBigImage = var1;
   }

   private SubsamplingScaleImageView buildBigImageView(ImageViewerPopupView var1, ProgressBar var2, int var3) {
      SubsamplingScaleImageView var4 = new SubsamplingScaleImageView(var1.getContext());
      var4.setOrientation(-1);
      var4.setOnStateChangedListener(new DefaultOnStateChangedListener(this) {
         final SmartGlideImageLoader this$0;

         {
            this.this$0 = var1;
         }

         public void onCenterChanged(PointF var1, int var2) {
            super.onCenterChanged(var1, var2);
         }
      });
      var4.setOnClickListener(new OnClickListener(this, var1) {
         final SmartGlideImageLoader this$0;
         final ImageViewerPopupView val$popupView;

         {
            this.this$0 = var1;
            this.val$popupView = var2;
         }

         public void onClick(View var1) {
            this.val$popupView.dismiss();
         }
      });
      if (var1.longPressListener != null) {
         var4.setOnLongClickListener(new OnLongClickListener(this, var1, var3) {
            final SmartGlideImageLoader this$0;
            final ImageViewerPopupView val$popupView;
            final int val$realPosition;

            {
               this.this$0 = var1;
               this.val$popupView = var2;
               this.val$realPosition = var3;
            }

            public boolean onLongClick(View var1) {
               this.val$popupView.longPressListener.onLongPressed(this.val$popupView, this.val$realPosition);
               return false;
            }
         });
      }

      return var4;
   }

   private PhotoView buildPhotoView(ImageViewerPopupView var1, PhotoView var2, int var3) {
      PhotoView var4 = new PhotoView(var1.getContext());
      var4.setZoomable(false);
      var4.setOnMatrixChangeListener(new OnMatrixChangedListener(this, var2, var4) {
         final SmartGlideImageLoader this$0;
         final PhotoView val$photoView;
         final PhotoView val$snapshotView;

         {
            this.this$0 = var1;
            this.val$snapshotView = var2;
            this.val$photoView = var3;
         }

         @Override
         public void onMatrixChanged(RectF var1) {
            if (this.val$snapshotView != null) {
               Matrix var2 = new Matrix();
               this.val$photoView.getSuppMatrix(var2);
               this.val$snapshotView.setSuppMatrix(var2);
            }
         }
      });
      var4.setOnClickListener(new OnClickListener(this, var1) {
         final SmartGlideImageLoader this$0;
         final ImageViewerPopupView val$popupView;

         {
            this.this$0 = var1;
            this.val$popupView = var2;
         }

         public void onClick(View var1) {
            this.val$popupView.dismiss();
         }
      });
      if (var1.longPressListener != null) {
         var4.setOnLongClickListener(new OnLongClickListener(this, var1, var3) {
            final SmartGlideImageLoader this$0;
            final ImageViewerPopupView val$popupView;
            final int val$realPosition;

            {
               this.this$0 = var1;
               this.val$popupView = var2;
               this.val$realPosition = var3;
            }

            public boolean onLongClick(View var1) {
               this.val$popupView.longPressListener.onLongPressed(this.val$popupView, this.val$realPosition);
               return false;
            }
         });
      }

      return var4;
   }

   @Override
   public File getImageFile(Context var1, Object var2) {
      try {
         return (File)Glide.with(var1).downloadOnly().load(var2).submit().get();
      } catch (Exception var3) {
         var3.printStackTrace();
         return null;
      }
   }

   @Override
   public View loadImage(int var1, Object var2, ImageViewerPopupView var3, PhotoView var4, ProgressBar var5) {
      var5.setVisibility(0);
      Object var8;
      if (this.mBigImage) {
         var8 = this.buildBigImageView(var3, var5, var1);
      } else {
         var8 = this.buildPhotoView(var3, var4, var1);
      }

      Context var6 = var8.getContext();
      if (var4.getDrawable() != null && (Integer)var4.getTag() == var1) {
         if (var8 instanceof PhotoView) {
            try {
               ((PhotoView)var8).setImageDrawable(var4.getDrawable().getConstantState().newDrawable());
            } catch (Exception var7) {
            }
         } else {
            ((SubsamplingScaleImageView)var8).setImage(ImageSource.bitmap(XPopupUtils.view2Bitmap(var4)));
         }
      }

      Glide.with((View)var8)
         .downloadOnly()
         .load(var2)
         .into(
            new ImageDownloadTarget(this, var5, (View)var8, var6) {
               final SmartGlideImageLoader this$0;
               final Context val$context;
               final View val$imageView;
               final ProgressBar val$progressBar;

               {
                  this.this$0 = var1;
                  this.val$progressBar = var2;
                  this.val$imageView = var3;
                  this.val$context = var4;
               }

               @Override
               public void onLoadFailed(Drawable var1) {
                  super.onLoadFailed(var1);
                  this.val$progressBar.setVisibility(8);
                  View var2 = this.val$imageView;
                  if (var2 instanceof PhotoView) {
                     ((PhotoView)var2).setImageResource(this.this$0.errImg);
                     ((PhotoView)this.val$imageView).setZoomable(false);
                  } else {
                     ((SubsamplingScaleImageView)var2).setImage(ImageSource.resource(this.this$0.errImg));
                  }
               }

               @Override
               public void onResourceReady(File var1, Transition<? super File> var2) {
                  super.onResourceReady(var1, var2);
                  int var5 = XPopupUtils.getWindowWidth(this.val$context) * 2;
                  int var3 = XPopupUtils.getScreenHeight(this.val$context) * 2;
                  int[] var9 = XPopupUtils.getImageSize(var1);
                  int var4 = XPopupUtils.getRotateDegree(var1.getAbsolutePath());
                  View var6 = this.val$imageView;
                  if (var6 instanceof PhotoView) {
                     this.val$progressBar.setVisibility(8);
                     ((PhotoView)this.val$imageView).setZoomable(true);
                     if (var9[0] <= var5 && var9[1] <= var3) {
                        ((RequestBuilder)Glide.with(this.val$imageView).load(var1).transform(new Rotate(var4)))
                           .apply(((RequestOptions)new RequestOptions().error(this.this$0.errImg)).override(var9[0], var9[1]))
                           .into((PhotoView)this.val$imageView);
                     } else {
                        Bitmap var8 = XPopupUtils.getBitmap(var1, var5, var3);
                        ((PhotoView)this.val$imageView).setImageBitmap(XPopupUtils.rotate(var8, var4, (float)var9[0] / 2.0F, (float)var9[1] / 2.0F));
                     }
                  } else {
                     SubsamplingScaleImageView var10 = (SubsamplingScaleImageView)var6;
                     if ((float)var9[1] * 1.0F / (float)var9[0]
                        > (float)XPopupUtils.getScreenHeight(this.val$context) * 1.0F / (float)XPopupUtils.getWindowWidth(this.val$context)) {
                        var10.setMinimumScaleType(4);
                     } else {
                        var10.setMinimumScaleType(1);
                     }

                     var10.setMaxScale(10.0F);
                     var10.setDoubleTapZoomScale(3.0F);
                     var10.setOnImageEventListener(new SSIVListener(var10, this.val$progressBar, this.this$0.errImg));
                     Bitmap var7 = XPopupUtils.getBitmap(var1, XPopupUtils.getWindowWidth(this.val$context), XPopupUtils.getScreenHeight(this.val$context));
                     var10.setImage(ImageSource.uri(Uri.fromFile(var1)).dimensions(var9[0], var9[1]), ImageSource.cachedBitmap(var7));
                     var10.setScaleAndCenter(0.0F, new PointF(0.0F, 0.0F));
                  }
               }
            }
         );
      return (View)var8;
   }

   @Override
   public void loadSnapshot(Object var1, PhotoView var2) {
      Glide.with(var2).downloadOnly().load(var1).into(new ImageDownloadTarget(this, var2) {
         final SmartGlideImageLoader this$0;
         final PhotoView val$snapshot;

         {
            this.this$0 = var1;
            this.val$snapshot = var2;
         }

         @Override
         public void onLoadFailed(Drawable var1) {
            super.onLoadFailed(var1);
         }

         @Override
         public void onResourceReady(File var1, Transition<? super File> var2) {
            super.onResourceReady(var1, var2);
            int var4 = XPopupUtils.getRotateDegree(var1.getAbsolutePath());
            int var5 = XPopupUtils.getWindowWidth(this.val$snapshot.getContext());
            int var3 = XPopupUtils.getScreenHeight(this.val$snapshot.getContext());
            int[] var7 = XPopupUtils.getImageSize(var1);
            if (var7[0] <= var5 && var7[1] <= var3) {
               Glide.with(this.val$snapshot).load(var1).apply(new RequestOptions().override(var7[0], var7[1])).into(this.val$snapshot);
            } else {
               Bitmap var6 = XPopupUtils.getBitmap(var1, var5, var3);
               this.val$snapshot.setImageBitmap(XPopupUtils.rotate(var6, var4, (float)var7[0] / 2.0F, (float)var7[1] / 2.0F));
            }
         }
      });
   }
}

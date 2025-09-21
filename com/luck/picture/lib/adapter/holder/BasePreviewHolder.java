package com.luck.picture.lib.adapter.holder;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnLongClickListener;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.photoview.OnViewTapListener;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.utils.BitmapUtils;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.MediaUtils;

public class BasePreviewHolder extends ViewHolder {
   public static final int ADAPTER_TYPE_AUDIO = 3;
   public static final int ADAPTER_TYPE_IMAGE = 1;
   public static final int ADAPTER_TYPE_VIDEO = 2;
   protected final PictureSelectionConfig config = PictureSelectionConfig.getInstance();
   public PhotoView coverImageView;
   protected BasePreviewHolder.OnPreviewEventListener mPreviewEventListener;
   protected LocalMedia media;
   protected final int screenAppInHeight;
   protected final int screenHeight;
   protected final int screenWidth;

   public BasePreviewHolder(View var1) {
      super(var1);
      this.screenWidth = DensityUtil.getRealScreenWidth(var1.getContext());
      this.screenHeight = DensityUtil.getScreenHeight(var1.getContext());
      this.screenAppInHeight = DensityUtil.getRealScreenHeight(var1.getContext());
      this.findViews(var1);
   }

   public static BasePreviewHolder generate(ViewGroup var0, int var1, int var2) {
      View var3 = LayoutInflater.from(var0.getContext()).inflate(var2, var0, false);
      if (var1 == 2) {
         return new PreviewVideoHolder(var3);
      } else {
         return (BasePreviewHolder)(var1 == 3 ? new PreviewAudioHolder(var3) : new PreviewImageHolder(var3));
      }
   }

   public void bindData(LocalMedia var1, int var2) {
      this.media = var1;
      int[] var3 = this.getSize(var1);
      var3 = BitmapUtils.getMaxImageSize(var3[0], var3[1]);
      this.loadImageBitmap(var1, var3[0], var3[1]);
      this.setScaleDisplaySize(var1);
      this.setOnClickEventListener();
      this.setOnLongClickEventListener();
   }

   protected void findViews(View var1) {
      this.coverImageView = (PhotoView)var1.findViewById(R.id.preview_image);
   }

   protected int[] getSize(LocalMedia var1) {
      return var1.isCut() && var1.getCropImageWidth() > 0 && var1.getCropImageHeight() > 0
         ? new int[]{var1.getCropImageWidth(), var1.getCropImageHeight()}
         : new int[]{var1.getWidth(), var1.getHeight()};
   }

   protected void loadBitmapCallback(LocalMedia var1, Bitmap var2) {
      String var6 = var1.getAvailablePath();
      if (var2 == null) {
         this.mPreviewEventListener.onLoadError();
      } else {
         if (!PictureMimeType.isHasWebp(var1.getMimeType())
            && !PictureMimeType.isUrlHasWebp(var6)
            && !PictureMimeType.isUrlHasGif(var6)
            && !PictureMimeType.isHasGif(var1.getMimeType())) {
            this.setImageViewBitmap(var2);
         } else if (PictureSelectionConfig.imageEngine != null) {
            this.coverImageView.setScaleType(ScaleType.FIT_CENTER);
            PictureSelectionConfig.imageEngine.loadImage(this.itemView.getContext(), var6, this.coverImageView);
         }

         if (var1.getWidth() <= 0) {
            var1.setWidth(var2.getWidth());
         }

         if (var1.getHeight() <= 0) {
            var1.setHeight(var2.getHeight());
         }

         ScaleType var8;
         int var9;
         int var11;
         if (MediaUtils.isLongImage(var2.getWidth(), var2.getHeight())) {
            var8 = ScaleType.CENTER_CROP;
            var11 = this.screenWidth;
            var9 = this.screenHeight;
         } else {
            ScaleType var12 = ScaleType.FIT_CENTER;
            int[] var7 = this.getSize(var1);
            boolean var4;
            if (var2.getWidth() > 0 && var2.getHeight() > 0) {
               var4 = 1;
            } else {
               var4 = 0;
            }

            if (var4) {
               var9 = var2.getWidth();
            } else {
               var9 = var7[0];
            }

            if (var4) {
               var4 = var2.getHeight();
            } else {
               var4 = var7[1];
            }

            var8 = var12;
            var11 = var9;
            var9 = var4;
         }

         this.mPreviewEventListener.onLoadComplete(var11, var9, new OnCallbackListener<Boolean>(this, var8) {
            final BasePreviewHolder this$0;
            final ScaleType val$scaleType;

            {
               this.this$0 = var1;
               this.val$scaleType = var2;
            }

            public void onCall(Boolean var1) {
               PhotoView var2 = this.this$0.coverImageView;
               ScaleType var3;
               if (var1) {
                  var3 = ScaleType.CENTER_CROP;
               } else {
                  var3 = this.val$scaleType;
               }

               var2.setScaleType(var3);
            }
         });
      }
   }

   protected void loadImageBitmap(LocalMedia var1, int var2, int var3) {
      if (PictureSelectionConfig.imageEngine != null) {
         PictureSelectionConfig.imageEngine
            .loadImageBitmap(this.itemView.getContext(), var1.getAvailablePath(), var2, var3, new OnCallbackListener<Bitmap>(this, var1) {
               final BasePreviewHolder this$0;
               final LocalMedia val$media;

               {
                  this.this$0 = var1;
                  this.val$media = var2;
               }

               public void onCall(Bitmap var1) {
                  this.this$0.loadBitmapCallback(this.val$media, var1);
               }
            });
      }
   }

   public void onViewAttachedToWindow() {
   }

   public void onViewDetachedFromWindow() {
   }

   protected void setImageViewBitmap(Bitmap var1) {
      this.coverImageView.setImageBitmap(var1);
   }

   protected void setOnClickEventListener() {
      this.coverImageView.setOnViewTapListener(new OnViewTapListener(this) {
         final BasePreviewHolder this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onViewTap(View var1, float var2, float var3) {
            if (this.this$0.mPreviewEventListener != null) {
               this.this$0.mPreviewEventListener.onBackPressed();
            }
         }
      });
   }

   protected void setOnLongClickEventListener() {
      this.coverImageView.setOnLongClickListener(new OnLongClickListener(this) {
         final BasePreviewHolder this$0;

         {
            this.this$0 = var1;
         }

         public boolean onLongClick(View var1) {
            if (this.this$0.mPreviewEventListener != null) {
               this.this$0.mPreviewEventListener.onLongPressDownload(this.this$0.media);
            }

            return false;
         }
      });
   }

   public void setOnPreviewEventListener(BasePreviewHolder.OnPreviewEventListener var1) {
      this.mPreviewEventListener = var1;
   }

   protected void setScaleDisplaySize(LocalMedia var1) {
      if (!this.config.isPreviewZoomEffect && this.screenWidth < this.screenHeight && var1.getWidth() > 0 && var1.getHeight() > 0) {
         float var2 = (float)var1.getWidth() / (float)var1.getHeight();
         int var5 = (int)((float)this.screenWidth / var2);
         LayoutParams var6 = (LayoutParams)this.coverImageView.getLayoutParams();
         var6.width = this.screenWidth;
         int var4 = this.screenHeight;
         int var3 = var4;
         if (var5 > var4) {
            var3 = this.screenAppInHeight;
         }

         var6.height = var3;
         var6.gravity = 17;
      }
   }

   public interface OnPreviewEventListener {
      void onBackPressed();

      void onLoadComplete(int var1, int var2, OnCallbackListener<Boolean> var3);

      void onLoadError();

      void onLongPressDownload(LocalMedia var1);

      void onPreviewVideoTitle(String var1);
   }
}

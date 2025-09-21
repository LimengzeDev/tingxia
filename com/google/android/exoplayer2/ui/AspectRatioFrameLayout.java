package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class AspectRatioFrameLayout extends FrameLayout {
   private static final float MAX_ASPECT_RATIO_DEFORMATION_FRACTION = 0.01F;
   public static final int RESIZE_MODE_FILL = 3;
   public static final int RESIZE_MODE_FIT = 0;
   public static final int RESIZE_MODE_FIXED_HEIGHT = 2;
   public static final int RESIZE_MODE_FIXED_WIDTH = 1;
   public static final int RESIZE_MODE_ZOOM = 4;
   private AspectRatioFrameLayout.AspectRatioListener aspectRatioListener;
   private final AspectRatioFrameLayout.AspectRatioUpdateDispatcher aspectRatioUpdateDispatcher;
   private int resizeMode = 0;
   private float videoAspectRatio;

   public AspectRatioFrameLayout(Context var1) {
      this(var1, null);
   }

   public AspectRatioFrameLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      if (var2 != null) {
         TypedArray var5 = var1.getTheme().obtainStyledAttributes(var2, R.styleable.AspectRatioFrameLayout, 0, 0);

         try {
            this.resizeMode = var5.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);
         } finally {
            var5.recycle();
         }
      }

      this.aspectRatioUpdateDispatcher = new AspectRatioFrameLayout.AspectRatioUpdateDispatcher(this);
   }

   public int getResizeMode() {
      return this.resizeMode;
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (!(this.videoAspectRatio <= 0.0F)) {
         var2 = this.getMeasuredWidth();
         var1 = this.getMeasuredHeight();
         float var5 = (float)var2;
         float var6 = (float)var1;
         float var4 = var5 / var6;
         float var3 = this.videoAspectRatio / var4 - 1.0F;
         if (Math.abs(var3) <= 0.01F) {
            this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, var4, false);
         } else {
            label38: {
               label37: {
                  int var7 = this.resizeMode;
                  if (var7 != 0) {
                     if (var7 != 1) {
                        if (var7 == 2) {
                           var3 = this.videoAspectRatio;
                           break label37;
                        }

                        if (var7 != 4) {
                           break label38;
                        }

                        if (var3 > 0.0F) {
                           var3 = this.videoAspectRatio;
                           break label37;
                        }

                        var3 = this.videoAspectRatio;
                     } else {
                        var3 = this.videoAspectRatio;
                     }
                  } else {
                     if (!(var3 > 0.0F)) {
                        var3 = this.videoAspectRatio;
                        break label37;
                     }

                     var3 = this.videoAspectRatio;
                  }

                  var1 = (int)(var5 / var3);
                  break label38;
               }

               var2 = (int)(var6 * var3);
            }

            this.aspectRatioUpdateDispatcher.scheduleUpdate(this.videoAspectRatio, var4, true);
            super.onMeasure(MeasureSpec.makeMeasureSpec(var2, 1073741824), MeasureSpec.makeMeasureSpec(var1, 1073741824));
         }
      }
   }

   public void setAspectRatio(float var1) {
      if (this.videoAspectRatio != var1) {
         this.videoAspectRatio = var1;
         this.requestLayout();
      }
   }

   public void setAspectRatioListener(AspectRatioFrameLayout.AspectRatioListener var1) {
      this.aspectRatioListener = var1;
   }

   public void setResizeMode(int var1) {
      if (this.resizeMode != var1) {
         this.resizeMode = var1;
         this.requestLayout();
      }
   }

   public interface AspectRatioListener {
      void onAspectRatioUpdated(float var1, float var2, boolean var3);
   }

   private final class AspectRatioUpdateDispatcher implements Runnable {
      private boolean aspectRatioMismatch;
      private boolean isScheduled;
      private float naturalAspectRatio;
      private float targetAspectRatio;
      final AspectRatioFrameLayout this$0;

      private AspectRatioUpdateDispatcher(AspectRatioFrameLayout var1) {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         this.isScheduled = false;
         if (this.this$0.aspectRatioListener != null) {
            this.this$0.aspectRatioListener.onAspectRatioUpdated(this.targetAspectRatio, this.naturalAspectRatio, this.aspectRatioMismatch);
         }
      }

      public void scheduleUpdate(float var1, float var2, boolean var3) {
         this.targetAspectRatio = var1;
         this.naturalAspectRatio = var2;
         this.aspectRatioMismatch = var3;
         if (!this.isScheduled) {
            this.isScheduled = true;
            this.this$0.post(this);
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface ResizeMode {
   }
}

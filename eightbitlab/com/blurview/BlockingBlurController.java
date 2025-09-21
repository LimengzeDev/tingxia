package eightbitlab.com.blurview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver.OnPreDrawListener;

final class BlockingBlurController implements BlurController {
   static final int TRANSPARENT = 0;
   private BlurAlgorithm blurAlgorithm;
   private boolean blurEnabled;
   private float blurRadius = 16.0F;
   final View blurView;
   private final int[] blurViewLocation;
   private final OnPreDrawListener drawListener;
   private Drawable frameClearDrawable;
   private boolean hasFixedTransformationMatrix;
   private boolean initialized;
   private Bitmap internalBitmap;
   private BlurViewCanvas internalCanvas;
   private int overlayColor;
   private final Paint paint;
   private final int[] rootLocation = new int[2];
   private final ViewGroup rootView;
   private float scaleFactor;
   private final SizeScaler sizeScaler;

   BlockingBlurController(View var1, ViewGroup var2, int var3) {
      this.blurViewLocation = new int[2];
      this.sizeScaler = new SizeScaler(8.0F);
      this.scaleFactor = 1.0F;
      this.drawListener = new OnPreDrawListener(this) {
         final BlockingBlurController this$0;

         {
            this.this$0 = var1;
         }

         public boolean onPreDraw() {
            this.this$0.updateBlur();
            return true;
         }
      };
      this.blurEnabled = true;
      this.paint = new Paint(2);
      this.rootView = var2;
      this.blurView = var1;
      this.overlayColor = var3;
      this.blurAlgorithm = new NoOpBlurAlgorithm();
      this.init(var1.getMeasuredWidth(), var1.getMeasuredHeight());
   }

   private void allocateBitmap(int var1, int var2) {
      SizeScaler.Size var3 = this.sizeScaler.scale(var1, var2);
      this.scaleFactor = var3.scaleFactor;
      this.internalBitmap = Bitmap.createBitmap(var3.width, var3.height, this.blurAlgorithm.getSupportedBitmapConfig());
   }

   private void blurAndSave() {
      this.internalBitmap = this.blurAlgorithm.blur(this.internalBitmap, this.blurRadius);
      if (!this.blurAlgorithm.canModifyBitmap()) {
         this.internalCanvas.setBitmap(this.internalBitmap);
      }
   }

   private void setupInternalCanvasMatrix() {
      this.rootView.getLocationOnScreen(this.rootLocation);
      this.blurView.getLocationOnScreen(this.blurViewLocation);
      int[] var7 = this.blurViewLocation;
      int var4 = var7[0];
      int[] var8 = this.rootLocation;
      int var6 = var8[0];
      int var5 = var7[1];
      int var3 = var8[1];
      float var2 = (float)(-(var4 - var6));
      float var1 = this.scaleFactor;
      var2 /= var1;
      var1 = (float)(-(var5 - var3)) / var1;
      this.internalCanvas.translate(var2, var1);
      BlurViewCanvas var12 = this.internalCanvas;
      var1 = this.scaleFactor;
      var12.scale(1.0F / var1, 1.0F / var1);
   }

   @Override
   public void destroy() {
      this.setBlurAutoUpdate(false);
      this.blurAlgorithm.destroy();
      this.initialized = false;
   }

   @Override
   public boolean draw(Canvas var1) {
      if (this.blurEnabled && this.initialized) {
         if (var1 instanceof BlurViewCanvas) {
            return false;
         }

         this.updateBlur();
         var1.save();
         float var2 = this.scaleFactor;
         var1.scale(var2, var2);
         var1.drawBitmap(this.internalBitmap, 0.0F, 0.0F, this.paint);
         var1.restore();
         int var3 = this.overlayColor;
         if (var3 != 0) {
            var1.drawColor(var3);
         }
      }

      return true;
   }

   void init(int var1, int var2) {
      if (this.sizeScaler.isZeroSized(var1, var2)) {
         this.blurView.setWillNotDraw(true);
      } else {
         this.blurView.setWillNotDraw(false);
         this.allocateBitmap(var1, var2);
         this.internalCanvas = new BlurViewCanvas(this.internalBitmap);
         this.initialized = true;
         if (this.hasFixedTransformationMatrix) {
            this.setupInternalCanvasMatrix();
         }
      }
   }

   @Override
   public BlurViewFacade setBlurAlgorithm(BlurAlgorithm var1) {
      this.blurAlgorithm = var1;
      return this;
   }

   @Override
   public BlurViewFacade setBlurAutoUpdate(boolean var1) {
      this.blurView.getViewTreeObserver().removeOnPreDrawListener(this.drawListener);
      if (var1) {
         this.blurView.getViewTreeObserver().addOnPreDrawListener(this.drawListener);
      }

      return this;
   }

   @Override
   public BlurViewFacade setBlurEnabled(boolean var1) {
      this.blurEnabled = var1;
      this.setBlurAutoUpdate(var1);
      this.blurView.invalidate();
      return this;
   }

   @Override
   public BlurViewFacade setBlurRadius(float var1) {
      this.blurRadius = var1;
      return this;
   }

   @Override
   public BlurViewFacade setFrameClearDrawable(Drawable var1) {
      this.frameClearDrawable = var1;
      return this;
   }

   @Override
   public BlurViewFacade setHasFixedTransformationMatrix(boolean var1) {
      this.hasFixedTransformationMatrix = var1;
      return this;
   }

   @Override
   public BlurViewFacade setOverlayColor(int var1) {
      if (this.overlayColor != var1) {
         this.overlayColor = var1;
         this.blurView.invalidate();
      }

      return this;
   }

   void updateBlur() {
      if (this.blurEnabled && this.initialized) {
         Drawable var1 = this.frameClearDrawable;
         if (var1 == null) {
            this.internalBitmap.eraseColor(0);
         } else {
            var1.draw(this.internalCanvas);
         }

         if (this.hasFixedTransformationMatrix) {
            this.rootView.draw(this.internalCanvas);
         } else {
            this.internalCanvas.save();
            this.setupInternalCanvasMatrix();
            this.rootView.draw(this.internalCanvas);
            this.internalCanvas.restore();
         }

         this.blurAndSave();
      }
   }

   @Override
   public void updateBlurViewSize() {
      this.init(this.blurView.getMeasuredWidth(), this.blurView.getMeasuredHeight());
   }
}

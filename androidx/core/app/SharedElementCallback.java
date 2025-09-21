package androidx.core.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import java.util.List;
import java.util.Map;

public abstract class SharedElementCallback {
   private static final String BUNDLE_SNAPSHOT_BITMAP = "sharedElement:snapshot:bitmap";
   private static final String BUNDLE_SNAPSHOT_IMAGE_MATRIX = "sharedElement:snapshot:imageMatrix";
   private static final String BUNDLE_SNAPSHOT_IMAGE_SCALETYPE = "sharedElement:snapshot:imageScaleType";
   private static final int MAX_IMAGE_SIZE = 1048576;
   private Matrix mTempMatrix;

   private static Bitmap createDrawableBitmap(Drawable var0) {
      int var2 = var0.getIntrinsicWidth();
      int var3 = var0.getIntrinsicHeight();
      if (var2 > 0 && var3 > 0) {
         float var1 = Math.min(1.0F, 1048576.0F / (float)(var2 * var3));
         if (var0 instanceof BitmapDrawable && var1 == 1.0F) {
            return ((BitmapDrawable)var0).getBitmap();
         } else {
            var2 = (int)((float)var2 * var1);
            int var6 = (int)((float)var3 * var1);
            Bitmap var10 = Bitmap.createBitmap(var2, var6, Config.ARGB_8888);
            Canvas var9 = new Canvas(var10);
            Rect var8 = var0.getBounds();
            var3 = var8.left;
            int var7 = var8.top;
            int var5 = var8.right;
            int var4 = var8.bottom;
            var0.setBounds(0, 0, var2, var6);
            var0.draw(var9);
            var0.setBounds(var3, var7, var5, var4);
            return var10;
         }
      } else {
         return null;
      }
   }

   public Parcelable onCaptureSharedElementSnapshot(View var1, Matrix var2, RectF var3) {
      if (var1 instanceof ImageView) {
         ImageView var7 = (ImageView)var1;
         Drawable var8 = var7.getDrawable();
         Drawable var9 = var7.getBackground();
         if (var8 != null && var9 == null) {
            Bitmap var17 = createDrawableBitmap(var8);
            if (var17 != null) {
               Bundle var10 = new Bundle();
               var10.putParcelable("sharedElement:snapshot:bitmap", var17);
               var10.putString("sharedElement:snapshot:imageScaleType", var7.getScaleType().toString());
               if (var7.getScaleType() == ScaleType.MATRIX) {
                  Matrix var13 = var7.getImageMatrix();
                  float[] var12 = new float[9];
                  var13.getValues(var12);
                  var10.putFloatArray("sharedElement:snapshot:imageMatrix", var12);
               }

               return var10;
            }
         }
      }

      int var5 = Math.round(var3.width());
      int var6 = Math.round(var3.height());
      Object var18 = null;
      Bitmap var16 = (Bitmap)var18;
      if (var5 > 0) {
         var16 = (Bitmap)var18;
         if (var6 > 0) {
            float var4 = Math.min(1.0F, 1048576.0F / (float)(var5 * var6));
            var5 = (int)((float)var5 * var4);
            var6 = (int)((float)var6 * var4);
            if (this.mTempMatrix == null) {
               this.mTempMatrix = new Matrix();
            }

            this.mTempMatrix.set(var2);
            this.mTempMatrix.postTranslate(-var3.left, -var3.top);
            this.mTempMatrix.postScale(var4, var4);
            var16 = Bitmap.createBitmap(var5, var6, Config.ARGB_8888);
            Canvas var11 = new Canvas(var16);
            var11.concat(this.mTempMatrix);
            var1.draw(var11);
         }
      }

      return var16;
   }

   public View onCreateSnapshotView(Context var1, Parcelable var2) {
      boolean var3 = var2 instanceof Bundle;
      ImageView var4 = null;
      if (var3) {
         Bundle var6 = (Bundle)var2;
         Bitmap var9 = (Bitmap)var6.getParcelable("sharedElement:snapshot:bitmap");
         if (var9 == null) {
            return null;
         }

         ImageView var5 = new ImageView(var1);
         var5.setImageBitmap(var9);
         var5.setScaleType(ScaleType.valueOf(var6.getString("sharedElement:snapshot:imageScaleType")));
         var4 = var5;
         if (var5.getScaleType() == ScaleType.MATRIX) {
            float[] var7 = var6.getFloatArray("sharedElement:snapshot:imageMatrix");
            Matrix var10 = new Matrix();
            var10.setValues(var7);
            var5.setImageMatrix(var10);
            var4 = var5;
         }
      } else if (var2 instanceof Bitmap) {
         Bitmap var8 = (Bitmap)var2;
         var4 = new ImageView(var1);
         var4.setImageBitmap(var8);
      }

      return var4;
   }

   public void onMapSharedElements(List<String> var1, Map<String, View> var2) {
   }

   public void onRejectSharedElements(List<View> var1) {
   }

   public void onSharedElementEnd(List<String> var1, List<View> var2, List<View> var3) {
   }

   public void onSharedElementStart(List<String> var1, List<View> var2, List<View> var3) {
   }

   public void onSharedElementsArrived(List<String> var1, List<View> var2, SharedElementCallback.OnSharedElementsReadyListener var3) {
      var3.onSharedElementsReady();
   }

   public interface OnSharedElementsReadyListener {
      void onSharedElementsReady();
   }
}

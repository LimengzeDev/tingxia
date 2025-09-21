package com.luck.picture.lib.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector.OnDoubleTapListener;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageView;

public class PhotoView extends AppCompatImageView {
   private PhotoViewAttacher attacher;
   private ScaleType pendingScaleType;

   public PhotoView(Context var1) {
      this(var1, null);
   }

   public PhotoView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public PhotoView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private void init() {
      this.attacher = new PhotoViewAttacher(this);
      super.setScaleType(ScaleType.MATRIX);
      ScaleType var1 = this.pendingScaleType;
      if (var1 != null) {
         this.setScaleType(var1);
         this.pendingScaleType = null;
      }
   }

   public PhotoViewAttacher getAttacher() {
      return this.attacher;
   }

   public void getDisplayMatrix(Matrix var1) {
      this.attacher.getDisplayMatrix(var1);
   }

   public RectF getDisplayRect() {
      return this.attacher.getDisplayRect();
   }

   public Matrix getImageMatrix() {
      return this.attacher.getImageMatrix();
   }

   public float getMaximumScale() {
      return this.attacher.getMaximumScale();
   }

   public float getMediumScale() {
      return this.attacher.getMediumScale();
   }

   public float getMinimumScale() {
      return this.attacher.getMinimumScale();
   }

   public float getScale() {
      return this.attacher.getScale();
   }

   public ScaleType getScaleType() {
      return this.attacher.getScaleType();
   }

   public void getSuppMatrix(Matrix var1) {
      this.attacher.getSuppMatrix(var1);
   }

   public boolean isZoomable() {
      return this.attacher.isZoomable();
   }

   public void setAllowParentInterceptOnEdge(boolean var1) {
      this.attacher.setAllowParentInterceptOnEdge(var1);
   }

   public boolean setDisplayMatrix(Matrix var1) {
      return this.attacher.setDisplayMatrix(var1);
   }

   protected boolean setFrame(int var1, int var2, int var3, int var4) {
      boolean var5 = super.setFrame(var1, var2, var3, var4);
      if (var5) {
         this.attacher.update();
      }

      return var5;
   }

   public void setImageDrawable(Drawable var1) {
      super.setImageDrawable(var1);
      PhotoViewAttacher var2 = this.attacher;
      if (var2 != null) {
         var2.update();
      }
   }

   public void setImageResource(int var1) {
      super.setImageResource(var1);
      PhotoViewAttacher var2 = this.attacher;
      if (var2 != null) {
         var2.update();
      }
   }

   public void setImageURI(Uri var1) {
      super.setImageURI(var1);
      PhotoViewAttacher var2 = this.attacher;
      if (var2 != null) {
         var2.update();
      }
   }

   public void setMaximumScale(float var1) {
      this.attacher.setMaximumScale(var1);
   }

   public void setMediumScale(float var1) {
      this.attacher.setMediumScale(var1);
   }

   public void setMinimumScale(float var1) {
      this.attacher.setMinimumScale(var1);
   }

   public void setOnClickListener(OnClickListener var1) {
      this.attacher.setOnClickListener(var1);
   }

   public void setOnDoubleTapListener(OnDoubleTapListener var1) {
      this.attacher.setOnDoubleTapListener(var1);
   }

   public void setOnLongClickListener(OnLongClickListener var1) {
      this.attacher.setOnLongClickListener(var1);
   }

   public void setOnMatrixChangeListener(OnMatrixChangedListener var1) {
      this.attacher.setOnMatrixChangeListener(var1);
   }

   public void setOnOutsidePhotoTapListener(OnOutsidePhotoTapListener var1) {
      this.attacher.setOnOutsidePhotoTapListener(var1);
   }

   public void setOnPhotoTapListener(OnPhotoTapListener var1) {
      this.attacher.setOnPhotoTapListener(var1);
   }

   public void setOnScaleChangeListener(OnScaleChangedListener var1) {
      this.attacher.setOnScaleChangeListener(var1);
   }

   public void setOnSingleFlingListener(OnSingleFlingListener var1) {
      this.attacher.setOnSingleFlingListener(var1);
   }

   public void setOnViewDragListener(OnViewDragListener var1) {
      this.attacher.setOnViewDragListener(var1);
   }

   public void setOnViewTapListener(OnViewTapListener var1) {
      this.attacher.setOnViewTapListener(var1);
   }

   public void setRotationBy(float var1) {
      this.attacher.setRotationBy(var1);
   }

   public void setRotationTo(float var1) {
      this.attacher.setRotationTo(var1);
   }

   public void setScale(float var1) {
      this.attacher.setScale(var1);
   }

   public void setScale(float var1, float var2, float var3, boolean var4) {
      this.attacher.setScale(var1, var2, var3, var4);
   }

   public void setScale(float var1, boolean var2) {
      this.attacher.setScale(var1, var2);
   }

   public void setScaleLevels(float var1, float var2, float var3) {
      this.attacher.setScaleLevels(var1, var2, var3);
   }

   public void setScaleType(ScaleType var1) {
      PhotoViewAttacher var2 = this.attacher;
      if (var2 == null) {
         this.pendingScaleType = var1;
      } else {
         var2.setScaleType(var1);
      }
   }

   public boolean setSuppMatrix(Matrix var1) {
      return this.attacher.setDisplayMatrix(var1);
   }

   public void setZoomTransitionDuration(int var1) {
      this.attacher.setZoomTransitionDuration(var1);
   }

   public void setZoomable(boolean var1) {
      this.attacher.setZoomable(var1);
   }
}

package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.yalantis.ucrop.R;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;

public class UCropView extends FrameLayout {
   private GestureCropImageView mGestureCropImageView;
   private final OverlayView mViewOverlay;

   public UCropView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public UCropView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      LayoutInflater.from(var1).inflate(R.layout.ucrop_view, this, true);
      this.mGestureCropImageView = (GestureCropImageView)this.findViewById(R.id.image_view_crop);
      OverlayView var4 = (OverlayView)this.findViewById(R.id.view_overlay);
      this.mViewOverlay = var4;
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.ucrop_UCropView);
      var4.processStyledAttributes(var5);
      this.mGestureCropImageView.processStyledAttributes(var5);
      var5.recycle();
      this.setListenersToViews();
   }

   private void setListenersToViews() {
      this.mGestureCropImageView.setCropBoundsChangeListener(new CropBoundsChangeListener(this) {
         final UCropView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onCropAspectRatioChanged(float var1) {
            this.this$0.mViewOverlay.setTargetAspectRatio(var1);
         }
      });
      this.mViewOverlay.setOverlayViewChangeListener(new OverlayViewChangeListener(this) {
         final UCropView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onCropRectUpdated(RectF var1) {
            this.this$0.mGestureCropImageView.setCropRect(var1);
         }

         @Override
         public void postTranslate(float var1, float var2) {
            this.this$0.mGestureCropImageView.postTranslate(var1, var2);
         }
      });
   }

   public GestureCropImageView getCropImageView() {
      return this.mGestureCropImageView;
   }

   public OverlayView getOverlayView() {
      return this.mViewOverlay;
   }

   public void resetCropImageView() {
      this.removeView(this.mGestureCropImageView);
      this.mGestureCropImageView = new GestureCropImageView(this.getContext());
      this.setListenersToViews();
      this.mGestureCropImageView.setCropRect(this.getOverlayView().getCropViewRect());
      this.addView(this.mGestureCropImageView, 0);
   }

   public boolean shouldDelayChildPressedState() {
      return false;
   }
}

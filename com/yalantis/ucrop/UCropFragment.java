package com.yalantis.ucrop;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.PorterDuff.Mode;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.SelectedStateListDrawable;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class UCropFragment extends Fragment {
   public static final int ALL = 3;
   private static final long CONTROLS_ANIMATION_DURATION = 50L;
   public static final CompressFormat DEFAULT_COMPRESS_FORMAT = CompressFormat.JPEG;
   public static final int DEFAULT_COMPRESS_QUALITY = 90;
   public static final int NONE = 0;
   public static final int ROTATE = 2;
   private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
   public static final int SCALE = 1;
   private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
   private static final int TABS_COUNT = 3;
   public static final String TAG = "UCropFragment";
   private UCropFragmentCallback callback;
   private boolean isUseCustomBitmap;
   private int mActiveControlsWidgetColor;
   private int[] mAllowedGestures;
   private View mBlockingView;
   private CompressFormat mCompressFormat;
   private int mCompressQuality;
   private Transition mControlsTransition;
   private final List<ViewGroup> mCropAspectRatioViews = new ArrayList<>();
   private GestureCropImageView mGestureCropImageView;
   private final TransformImageView.TransformImageListener mImageListener;
   private ViewGroup mLayoutAspectRatio;
   private ViewGroup mLayoutRotate;
   private ViewGroup mLayoutScale;
   private int mLogoColor;
   private OverlayView mOverlayView;
   private int mRootViewBackgroundColor;
   private boolean mShowBottomControls;
   private final OnClickListener mStateClickListener;
   private TextView mTextViewRotateAngle;
   private TextView mTextViewScalePercent;
   private UCropView mUCropView;
   private ViewGroup mWrapperStateAspectRatio;
   private ViewGroup mWrapperStateRotate;
   private ViewGroup mWrapperStateScale;

   static {
      AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
   }

   public UCropFragment() {
      this.mCompressFormat = DEFAULT_COMPRESS_FORMAT;
      this.mCompressQuality = 90;
      this.mAllowedGestures = new int[]{1, 2, 3};
      this.mImageListener = new TransformImageView.TransformImageListener(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onLoadComplete() {
            this.this$0.mUCropView.animate().alpha(1.0F).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.this$0.mBlockingView.setClickable(false);
            this.this$0.callback.loadingProgress(false);
            if (this.this$0.getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
               Uri var1 = (Uri)this.this$0.getArguments().getParcelable("com.yalantis.ucrop.InputUri");
               String var2 = FileUtils.getMimeTypeFromMediaContentUri(this.this$0.getContext(), var1);
               if (FileUtils.isGif(var2) || FileUtils.isWebp(var2)) {
                  this.this$0.mBlockingView.setClickable(true);
               }
            }
         }

         @Override
         public void onLoadFailure(Exception var1) {
            this.this$0.callback.onCropFinish(this.this$0.getError(var1));
         }

         @Override
         public void onRotate(float var1) {
            this.this$0.setAngleText(var1);
         }

         @Override
         public void onScale(float var1) {
            this.this$0.setScaleText(var1);
         }
      };
      this.mStateClickListener = new OnClickListener(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            if (!var1.isSelected()) {
               this.this$0.setWidgetState(var1.getId());
            }
         }
      };
   }

   private void addBlockingView(View var1) {
      if (this.mBlockingView == null) {
         this.mBlockingView = new View(this.getContext());
         LayoutParams var2 = new LayoutParams(-1, -1);
         this.mBlockingView.setLayoutParams(var2);
         this.mBlockingView.setClickable(true);
      }

      ((RelativeLayout)var1.findViewById(R.id.ucrop_photobox)).addView(this.mBlockingView);
   }

   private void changeSelectedTab(int var1) {
      if (this.getView() != null) {
         TransitionManager.beginDelayedTransition((ViewGroup)this.getView().findViewById(R.id.ucrop_photobox), this.mControlsTransition);
      }

      View var4 = this.mWrapperStateScale.findViewById(R.id.text_view_scale);
      int var2 = R.id.state_scale;
      byte var3 = 0;
      byte var6;
      if (var1 == var2) {
         var6 = 0;
      } else {
         var6 = 8;
      }

      var4.setVisibility(var6);
      var4 = this.mWrapperStateAspectRatio.findViewById(R.id.text_view_crop);
      if (var1 == R.id.state_aspect_ratio) {
         var6 = 0;
      } else {
         var6 = 8;
      }

      var4.setVisibility(var6);
      var4 = this.mWrapperStateRotate.findViewById(R.id.text_view_rotate);
      byte var5;
      if (var1 == R.id.state_rotate) {
         var5 = var3;
      } else {
         var5 = 8;
      }

      var4.setVisibility(var5);
   }

   private void initiateRootViews(View var1) {
      UCropView var2 = (UCropView)var1.findViewById(R.id.ucrop);
      this.mUCropView = var2;
      this.mGestureCropImageView = var2.getCropImageView();
      this.mOverlayView = this.mUCropView.getOverlayView();
      this.mGestureCropImageView.setTransformImageListener(this.mImageListener);
      ((ImageView)var1.findViewById(R.id.image_view_logo)).setColorFilter(this.mLogoColor, Mode.SRC_ATOP);
      var1.findViewById(R.id.ucrop_frame).setBackgroundColor(this.mRootViewBackgroundColor);
   }

   public static UCropFragment newInstance(Bundle var0) {
      UCropFragment var1 = new UCropFragment();
      var1.setArguments(var0);
      return var1;
   }

   private void processOptions(Bundle var1) {
      String var8 = var1.getString("com.yalantis.ucrop.CompressionFormatName");
      CompressFormat var13;
      if (!TextUtils.isEmpty(var8)) {
         var13 = CompressFormat.valueOf(var8);
      } else {
         var13 = null;
      }

      CompressFormat var9 = var13;
      if (var13 == null) {
         var9 = DEFAULT_COMPRESS_FORMAT;
      }

      this.mCompressFormat = var9;
      this.mCompressQuality = var1.getInt("com.yalantis.ucrop.CompressionQuality", 90);
      this.isUseCustomBitmap = var1.getBoolean("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
      int[] var14 = var1.getIntArray("com.yalantis.ucrop.AllowedGestures");
      if (var14 != null && var14.length == 3) {
         this.mAllowedGestures = var14;
      }

      this.mGestureCropImageView.setMaxBitmapSize(var1.getInt("com.yalantis.ucrop.MaxBitmapSize", 0));
      this.mGestureCropImageView.setMaxScaleMultiplier(var1.getFloat("com.yalantis.ucrop.MaxScaleMultiplier", 10.0F));
      this.mGestureCropImageView.setImageToWrapCropBoundsAnimDuration((long)var1.getInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
      this.mOverlayView.setFreestyleCropEnabled(var1.getBoolean("com.yalantis.ucrop.FreeStyleCrop", false));
      this.mOverlayView.setDragSmoothToCenter(var1.getBoolean("com.yalantis.ucrop.DragSmoothToCenter", false));
      this.mOverlayView.setDimmedColor(var1.getInt("com.yalantis.ucrop.DimmedLayerColor", this.getResources().getColor(R.color.ucrop_color_default_dimmed)));
      this.mOverlayView
         .setCircleStrokeColor(var1.getInt("com.yalantis.ucrop.CircleStrokeColor", this.getResources().getColor(R.color.ucrop_color_default_dimmed)));
      this.mOverlayView.setCircleDimmedLayer(var1.getBoolean("com.yalantis.ucrop.CircleDimmedLayer", false));
      this.mOverlayView.setShowCropFrame(var1.getBoolean("com.yalantis.ucrop.ShowCropFrame", true));
      this.mOverlayView
         .setCropFrameColor(var1.getInt("com.yalantis.ucrop.CropFrameColor", this.getResources().getColor(R.color.ucrop_color_default_crop_frame)));
      this.mOverlayView
         .setCropFrameStrokeWidth(
            var1.getInt("com.yalantis.ucrop.CropFrameStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width))
         );
      this.mOverlayView.setShowCropGrid(var1.getBoolean("com.yalantis.ucrop.ShowCropGrid", true));
      this.mOverlayView.setCropGridRowCount(var1.getInt("com.yalantis.ucrop.CropGridRowCount", 2));
      this.mOverlayView.setCropGridColumnCount(var1.getInt("com.yalantis.ucrop.CropGridColumnCount", 2));
      this.mOverlayView.setCropGridColor(var1.getInt("com.yalantis.ucrop.CropGridColor", this.getResources().getColor(R.color.ucrop_color_default_crop_grid)));
      this.mOverlayView
         .setCropGridStrokeWidth(
            var1.getInt("com.yalantis.ucrop.CropGridStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width))
         );
      this.mOverlayView
         .setDimmedStrokeWidth(
            var1.getInt("com.yalantis.ucrop.CircleStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width))
         );
      float var4 = var1.getFloat("com.yalantis.ucrop.AspectRatioX", -1.0F);
      float var5 = var1.getFloat("com.yalantis.ucrop.AspectRatioY", -1.0F);
      int var6 = var1.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
      ArrayList var15 = var1.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
      float var2 = 0.0F;
      float var3 = 0.0F;
      if (var4 >= 0.0F && var5 >= 0.0F) {
         ViewGroup var17 = this.mWrapperStateAspectRatio;
         if (var17 != null) {
            var17.setVisibility(8);
         }

         var2 = var4 / var5;
         GestureCropImageView var18 = this.mGestureCropImageView;
         if (Float.isNaN(var2)) {
            var2 = var3;
         }

         var18.setTargetAspectRatio(var2);
      } else if (var15 != null && var6 < var15.size()) {
         var3 = ((AspectRatio)var15.get(var6)).getAspectRatioX() / ((AspectRatio)var15.get(var6)).getAspectRatioY();
         GestureCropImageView var16 = this.mGestureCropImageView;
         if (!Float.isNaN(var3)) {
            var2 = var3;
         }

         var16.setTargetAspectRatio(var2);
      } else {
         this.mGestureCropImageView.setTargetAspectRatio(0.0F);
      }

      var6 = var1.getInt("com.yalantis.ucrop.MaxSizeX", 0);
      int var7 = var1.getInt("com.yalantis.ucrop.MaxSizeY", 0);
      if (var6 > 0 && var7 > 0) {
         this.mGestureCropImageView.setMaxResultImageSizeX(var6);
         this.mGestureCropImageView.setMaxResultImageSizeY(var7);
      }
   }

   private void resetRotation() {
      GestureCropImageView var1 = this.mGestureCropImageView;
      var1.postRotate(-var1.getCurrentAngle());
      this.mGestureCropImageView.setImageToWrapCropBounds();
   }

   private void rotateByAngle(int var1) {
      this.mGestureCropImageView.postRotate((float)var1);
      this.mGestureCropImageView.setImageToWrapCropBounds();
   }

   private void setAllowedGestures(int var1) {
      GestureCropImageView var5 = this.mGestureCropImageView;
      int[] var6 = this.mAllowedGestures;
      int var2 = var6[var1];
      boolean var4 = false;
      boolean var3;
      if (var2 != 3 && var6[var1] != 1) {
         var3 = false;
      } else {
         var3 = true;
      }

      label16: {
         var5.setScaleEnabled(var3);
         var5 = this.mGestureCropImageView;
         var6 = this.mAllowedGestures;
         if (var6[var1] != 3) {
            var3 = var4;
            if (var6[var1] != 2) {
               break label16;
            }
         }

         var3 = true;
      }

      var5.setRotateEnabled(var3);
      this.mGestureCropImageView.setGestureEnabled(this.getArguments().getBoolean("com.yalantis.ucrop.isDragImages", true));
   }

   private void setAngleText(float var1) {
      TextView var2 = this.mTextViewRotateAngle;
      if (var2 != null) {
         var2.setText(String.format(Locale.getDefault(), "%.1f°", var1));
      }
   }

   private void setAngleTextColor(int var1) {
      TextView var2 = this.mTextViewRotateAngle;
      if (var2 != null) {
         var2.setTextColor(var1);
      }
   }

   private void setImageData(Bundle var1) {
      Uri var3 = (Uri)var1.getParcelable("com.yalantis.ucrop.InputUri");
      Uri var4 = (Uri)var1.getParcelable("com.yalantis.ucrop.OutputUri");
      this.processOptions(var1);
      if (var3 != null && var4 != null) {
         try {
            boolean var2 = var1.getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false);
            Uri var6 = FileUtils.replaceOutputUri(this.getContext(), var2, var3, var4);
            this.mGestureCropImageView.setImageUri(var3, var6);
         } catch (Exception var5) {
            this.callback.onCropFinish(this.getError(var5));
         }
      } else {
         this.callback.onCropFinish(this.getError(new NullPointerException(this.getString(R.string.ucrop_error_input_data_is_absent))));
      }
   }

   private void setInitialState() {
      if (this.mShowBottomControls) {
         if (this.mWrapperStateAspectRatio.getVisibility() == 0) {
            this.setWidgetState(R.id.state_aspect_ratio);
         } else {
            this.setWidgetState(R.id.state_scale);
         }
      } else {
         this.setAllowedGestures(0);
      }
   }

   private void setScaleText(float var1) {
      TextView var2 = this.mTextViewScalePercent;
      if (var2 != null) {
         var2.setText(String.format(Locale.getDefault(), "%d%%", (int)(var1 * 100.0F)));
      }
   }

   private void setScaleTextColor(int var1) {
      TextView var2 = this.mTextViewScalePercent;
      if (var2 != null) {
         var2.setTextColor(var1);
      }
   }

   private void setWidgetState(int var1) {
      if (this.mShowBottomControls) {
         ViewGroup var5 = this.mWrapperStateAspectRatio;
         boolean var4;
         if (var1 == R.id.state_aspect_ratio) {
            var4 = true;
         } else {
            var4 = false;
         }

         var5.setSelected(var4);
         var5 = this.mWrapperStateRotate;
         if (var1 == R.id.state_rotate) {
            var4 = true;
         } else {
            var4 = false;
         }

         var5.setSelected(var4);
         var5 = this.mWrapperStateScale;
         if (var1 == R.id.state_scale) {
            var4 = true;
         } else {
            var4 = false;
         }

         var5.setSelected(var4);
         var5 = this.mLayoutAspectRatio;
         int var2 = R.id.state_aspect_ratio;
         byte var3 = 8;
         byte var6;
         if (var1 == var2) {
            var6 = 0;
         } else {
            var6 = 8;
         }

         var5.setVisibility(var6);
         var5 = this.mLayoutRotate;
         if (var1 == R.id.state_rotate) {
            var6 = 0;
         } else {
            var6 = 8;
         }

         var5.setVisibility(var6);
         var5 = this.mLayoutScale;
         var6 = var3;
         if (var1 == R.id.state_scale) {
            var6 = 0;
         }

         var5.setVisibility(var6);
         this.changeSelectedTab(var1);
         if (var1 == R.id.state_scale) {
            this.setAllowedGestures(0);
         } else if (var1 == R.id.state_rotate) {
            this.setAllowedGestures(1);
         } else {
            this.setAllowedGestures(2);
         }
      }
   }

   private void setupAspectRatioWidget(Bundle var1, View var2) {
      int var3;
      label29: {
         var3 = var1.getInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
         ArrayList var4 = var1.getParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions");
         if (var4 != null) {
            var8 = var4;
            if (!var4.isEmpty()) {
               break label29;
            }
         }

         var3 = 2;
         var8 = new ArrayList();
         var8.add(new AspectRatio(null, 1.0F, 1.0F));
         var8.add(new AspectRatio(null, 3.0F, 4.0F));
         var8.add(new AspectRatio(this.getString(R.string.ucrop_label_original).toUpperCase(), 0.0F, 0.0F));
         var8.add(new AspectRatio(null, 3.0F, 2.0F));
         var8.add(new AspectRatio(null, 16.0F, 9.0F));
      }

      LinearLayout var12 = (LinearLayout)var2.findViewById(R.id.layout_aspect_ratio);
      android.widget.LinearLayout.LayoutParams var11 = new android.widget.LinearLayout.LayoutParams(0, -1);
      var11.weight = 1.0F;

      for (AspectRatio var5 : var8) {
         FrameLayout var7 = (FrameLayout)this.getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, null);
         var7.setLayoutParams(var11);
         AspectRatioTextView var6 = (AspectRatioTextView)var7.getChildAt(0);
         var6.setActiveColor(this.mActiveControlsWidgetColor);
         var6.setAspectRatio(var5);
         var12.addView(var7);
         this.mCropAspectRatioViews.add(var7);
      }

      this.mCropAspectRatioViews.get(var3).setSelected(true);
      Iterator var10 = this.mCropAspectRatioViews.iterator();

      while (var10.hasNext()) {
         ((ViewGroup)var10.next()).setOnClickListener(new OnClickListener(this) {
            final UCropFragment this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               this.this$0.mGestureCropImageView.setTargetAspectRatio(((AspectRatioTextView)((ViewGroup)var1).getChildAt(0)).getAspectRatio(var1.isSelected()));
               this.this$0.mGestureCropImageView.setImageToWrapCropBounds();
               if (!var1.isSelected()) {
                  for (ViewGroup var4 : this.this$0.mCropAspectRatioViews) {
                     boolean var2;
                     if (var4 == var1) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     var4.setSelected(var2);
                  }
               }
            }
         });
      }
   }

   private void setupRotateWidget(View var1) {
      this.mTextViewRotateAngle = (TextView)var1.findViewById(R.id.text_view_rotate);
      ((HorizontalProgressWheelView)var1.findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.ScrollingListener(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onScroll(float var1, float var2) {
            this.this$0.mGestureCropImageView.postRotate(var1 / 42.0F);
         }

         @Override
         public void onScrollEnd() {
            this.this$0.mGestureCropImageView.setImageToWrapCropBounds();
         }

         @Override
         public void onScrollStart() {
            this.this$0.mGestureCropImageView.cancelAllAnimations();
         }
      });
      ((HorizontalProgressWheelView)var1.findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.mActiveControlsWidgetColor);
      var1.findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new OnClickListener(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.resetRotation();
         }
      });
      var1.findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new OnClickListener(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.rotateByAngle(90);
         }
      });
      this.setAngleTextColor(this.mActiveControlsWidgetColor);
   }

   private void setupScaleWidget(View var1) {
      this.mTextViewScalePercent = (TextView)var1.findViewById(R.id.text_view_scale);
      ((HorizontalProgressWheelView)var1.findViewById(R.id.scale_scroll_wheel))
         .setScrollingListener(
            new HorizontalProgressWheelView.ScrollingListener(this) {
               final UCropFragment this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void onScroll(float var1, float var2) {
                  if (var1 > 0.0F) {
                     this.this$0
                        .mGestureCropImageView
                        .zoomInImage(
                           this.this$0.mGestureCropImageView.getCurrentScale()
                              + var1 * ((this.this$0.mGestureCropImageView.getMaxScale() - this.this$0.mGestureCropImageView.getMinScale()) / 15000.0F)
                        );
                  } else {
                     this.this$0
                        .mGestureCropImageView
                        .zoomOutImage(
                           this.this$0.mGestureCropImageView.getCurrentScale()
                              + var1 * ((this.this$0.mGestureCropImageView.getMaxScale() - this.this$0.mGestureCropImageView.getMinScale()) / 15000.0F)
                        );
                  }
               }

               @Override
               public void onScrollEnd() {
                  this.this$0.mGestureCropImageView.setImageToWrapCropBounds();
               }

               @Override
               public void onScrollStart() {
                  this.this$0.mGestureCropImageView.cancelAllAnimations();
               }
            }
         );
      ((HorizontalProgressWheelView)var1.findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.mActiveControlsWidgetColor);
      this.setScaleTextColor(this.mActiveControlsWidgetColor);
   }

   private void setupStatesWrapper(View var1) {
      ImageView var2 = (ImageView)var1.findViewById(R.id.image_view_state_scale);
      ImageView var3 = (ImageView)var1.findViewById(R.id.image_view_state_rotate);
      ImageView var4 = (ImageView)var1.findViewById(R.id.image_view_state_aspect_ratio);
      var2.setImageDrawable(new SelectedStateListDrawable(var2.getDrawable(), this.mActiveControlsWidgetColor));
      var3.setImageDrawable(new SelectedStateListDrawable(var3.getDrawable(), this.mActiveControlsWidgetColor));
      var4.setImageDrawable(new SelectedStateListDrawable(var4.getDrawable(), this.mActiveControlsWidgetColor));
   }

   public void cropAndSaveImage() {
      this.mBlockingView.setClickable(true);
      this.callback.loadingProgress(true);
      this.mGestureCropImageView.cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new BitmapCropCallback(this) {
         final UCropFragment this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onBitmapCropped(Uri var1, int var2, int var3, int var4, int var5) {
            UCropFragmentCallback var7 = this.this$0.callback;
            UCropFragment var6 = this.this$0;
            var7.onCropFinish(var6.getResult(var1, var6.mGestureCropImageView.getTargetAspectRatio(), var2, var3, var4, var5));
            this.this$0.callback.loadingProgress(false);
         }

         @Override
         public void onCropFailure(Throwable var1) {
            this.this$0.callback.onCropFinish(this.this$0.getError(var1));
         }
      });
   }

   public void fragmentReVisible() {
      boolean var1;
      this.setImageData(this.getArguments());
      this.mUCropView.animate().alpha(1.0F).setDuration(300L).setInterpolator(new AccelerateInterpolator());
      UCropFragmentCallback var3 = this.callback;
      boolean var2 = false;
      var3.loadingProgress(false);
      var1 = var2;
      label13:
      if (this.getArguments().getBoolean("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
         Uri var4 = (Uri)this.getArguments().getParcelable("com.yalantis.ucrop.InputUri");
         String var5 = FileUtils.getMimeTypeFromMediaContentUri(this.getContext(), var4);
         if (!FileUtils.isGif(var5)) {
            var1 = var2;
            if (!FileUtils.isWebp(var5)) {
               break label13;
            }
         }

         var1 = true;
      }

      this.mBlockingView.setClickable(var1);
   }

   protected UCropFragment.UCropResult getError(Throwable var1) {
      return new UCropFragment.UCropResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", var1));
   }

   protected UCropFragment.UCropResult getResult(Uri var1, float var2, int var3, int var4, int var5, int var6) {
      Uri var7 = (Uri)this.getArguments().getParcelable("com.yalantis.ucrop.InputUri");
      return new UCropFragment.UCropResult(
         -1,
         new Intent()
            .putExtra("output", var1)
            .putExtra("com.yalantis.ucrop.CropAspectRatio", var2)
            .putExtra("com.yalantis.ucrop.ImageWidth", var5)
            .putExtra("com.yalantis.ucrop.ImageHeight", var6)
            .putExtra("com.yalantis.ucrop.OffsetX", var3)
            .putExtra("com.yalantis.ucrop.OffsetY", var4)
            .putExtra("com.yalantis.ucrop.CropInputOriginal", FileUtils.getInputPath(var7))
      );
   }

   public void onAttach(Context var1) {
      super.onAttach(var1);
      if (this.getParentFragment() instanceof UCropFragmentCallback) {
         this.callback = (UCropFragmentCallback)this.getParentFragment();
      } else {
         if (!(var1 instanceof UCropFragmentCallback)) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1.toString());
            var2.append(" must implement UCropFragmentCallback");
            throw new IllegalArgumentException(var2.toString());
         }

         this.callback = (UCropFragmentCallback)var1;
      }
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      View var5 = var1.inflate(R.layout.ucrop_fragment_photobox, var2, false);
      Bundle var4 = this.getArguments();
      this.setupViews(var5, var4);
      this.setImageData(var4);
      this.setInitialState();
      this.addBlockingView(var5);
      return var5;
   }

   public void setCallback(UCropFragmentCallback var1) {
      this.callback = var1;
   }

   public void setupViews(View var1, Bundle var2) {
      this.mActiveControlsWidgetColor = var2.getInt(
         "com.yalantis.ucrop.UcropColorControlsWidgetActive", ContextCompat.getColor(this.getContext(), R.color.ucrop_color_active_controls_color)
      );
      this.mLogoColor = var2.getInt("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(this.getContext(), R.color.ucrop_color_default_logo));
      this.mShowBottomControls = var2.getBoolean("com.yalantis.ucrop.HideBottomControls", false) ^ true;
      this.mRootViewBackgroundColor = var2.getInt(
         "com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(this.getContext(), R.color.ucrop_color_crop_background)
      );
      this.initiateRootViews(var1);
      this.callback.loadingProgress(true);
      if (this.mShowBottomControls) {
         ViewGroup var3 = (ViewGroup)var1.findViewById(R.id.controls_wrapper);
         var3.setVisibility(0);
         LayoutInflater.from(this.getContext()).inflate(R.layout.ucrop_controls, var3, true);
         AutoTransition var4 = new AutoTransition();
         this.mControlsTransition = var4;
         var4.setDuration(50L);
         var3 = (ViewGroup)var1.findViewById(R.id.state_aspect_ratio);
         this.mWrapperStateAspectRatio = var3;
         var3.setOnClickListener(this.mStateClickListener);
         var3 = (ViewGroup)var1.findViewById(R.id.state_rotate);
         this.mWrapperStateRotate = var3;
         var3.setOnClickListener(this.mStateClickListener);
         var3 = (ViewGroup)var1.findViewById(R.id.state_scale);
         this.mWrapperStateScale = var3;
         var3.setOnClickListener(this.mStateClickListener);
         this.mLayoutAspectRatio = (ViewGroup)var1.findViewById(R.id.layout_aspect_ratio);
         this.mLayoutRotate = (ViewGroup)var1.findViewById(R.id.layout_rotate_wheel);
         this.mLayoutScale = (ViewGroup)var1.findViewById(R.id.layout_scale_wheel);
         this.setupAspectRatioWidget(var2, var1);
         this.setupRotateWidget(var1);
         this.setupScaleWidget(var1);
         this.setupStatesWrapper(var1);
      } else {
         ((LayoutParams)var1.findViewById(R.id.ucrop_frame).getLayoutParams()).bottomMargin = 0;
         var1.findViewById(R.id.ucrop_frame).requestLayout();
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface GestureTypes {
   }

   public static class UCropResult {
      public int mResultCode;
      public Intent mResultData;

      public UCropResult(int var1, Intent var2) {
         this.mResultCode = var1;
         this.mResultData = var2;
      }
   }
}

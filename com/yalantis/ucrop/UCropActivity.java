package com.yalantis.ucrop;

import android.content.Intent;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.View.OnClickListener;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.statusbar.ImmersiveManager;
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

public class UCropActivity extends AppCompatActivity {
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
   private static final String TAG = "UCropActivity";
   private boolean isForbidCropGifWebp;
   private boolean isUseCustomBitmap;
   private int mActiveControlsWidgetColor;
   private int[] mAllowedGestures;
   private View mBlockingView;
   private CompressFormat mCompressFormat;
   private int mCompressQuality;
   private Transition mControlsTransition;
   private List<ViewGroup> mCropAspectRatioViews;
   private GestureCropImageView mGestureCropImageView;
   private TransformImageView.TransformImageListener mImageListener;
   private ViewGroup mLayoutAspectRatio;
   private ViewGroup mLayoutRotate;
   private ViewGroup mLayoutScale;
   private int mLogoColor;
   private OverlayView mOverlayView;
   private int mRootViewBackgroundColor;
   private boolean mShowBottomControls;
   private boolean mShowLoader = true;
   private final OnClickListener mStateClickListener;
   private int mStatusBarColor;
   private TextView mTextViewRotateAngle;
   private TextView mTextViewScalePercent;
   private int mToolbarCancelDrawable;
   private int mToolbarColor;
   private int mToolbarCropDrawable;
   private String mToolbarTitle;
   private int mToolbarTitleSize;
   private int mToolbarWidgetColor;
   private UCropView mUCropView;
   private ViewGroup mWrapperStateAspectRatio;
   private ViewGroup mWrapperStateRotate;
   private ViewGroup mWrapperStateScale;

   static {
      AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
   }

   public UCropActivity() {
      this.mCropAspectRatioViews = new ArrayList<>();
      this.mCompressFormat = DEFAULT_COMPRESS_FORMAT;
      this.mCompressQuality = 90;
      this.mAllowedGestures = new int[]{1, 2, 3};
      this.mImageListener = new TransformImageView.TransformImageListener(this) {
         final UCropActivity this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onLoadComplete() {
            this.this$0.mUCropView.animate().alpha(1.0F).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.this$0.mBlockingView.setClickable(false);
            if (this.this$0.getIntent().getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false)) {
               Uri var1 = (Uri)this.this$0.getIntent().getParcelableExtra("com.yalantis.ucrop.InputUri");
               String var2 = FileUtils.getMimeTypeFromMediaContentUri(this.this$0, var1);
               if (FileUtils.isGif(var2) || FileUtils.isWebp(var2)) {
                  this.this$0.mBlockingView.setClickable(true);
               }
            }

            this.this$0.mShowLoader = false;
            this.this$0.supportInvalidateOptionsMenu();
         }

         @Override
         public void onLoadFailure(Exception var1) {
            this.this$0.setResultError(var1);
            this.this$0.finish();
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
         final UCropActivity this$0;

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

   private void addBlockingView() {
      if (this.mBlockingView == null) {
         this.mBlockingView = new View(this);
         LayoutParams var1 = new LayoutParams(-1, -1);
         var1.addRule(3, R.id.toolbar);
         this.mBlockingView.setLayoutParams(var1);
         this.mBlockingView.setClickable(true);
      }

      ((RelativeLayout)this.findViewById(R.id.ucrop_photobox)).addView(this.mBlockingView);
   }

   private void changeSelectedTab(int var1) {
      TransitionManager.beginDelayedTransition((ViewGroup)this.findViewById(R.id.ucrop_photobox), this.mControlsTransition);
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

   private void immersive() {
      Intent var3 = this.getIntent();
      boolean var2 = var3.getBooleanExtra("com.yalantis.ucrop.isDarkStatusBarBlack", false);
      int var1 = var3.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
      this.mStatusBarColor = var1;
      ImmersiveManager.immersiveAboveAPI23(this, var1, var1, var2);
   }

   private void initiateRootViews() {
      UCropView var1 = (UCropView)this.findViewById(R.id.ucrop);
      this.mUCropView = var1;
      this.mGestureCropImageView = var1.getCropImageView();
      this.mOverlayView = this.mUCropView.getOverlayView();
      this.mGestureCropImageView.setTransformImageListener(this.mImageListener);
      ((ImageView)this.findViewById(R.id.image_view_logo)).setColorFilter(this.mLogoColor, Mode.SRC_ATOP);
      this.findViewById(R.id.ucrop_frame).setBackgroundColor(this.mRootViewBackgroundColor);
      if (!this.mShowBottomControls) {
         ((LayoutParams)this.findViewById(R.id.ucrop_frame).getLayoutParams()).bottomMargin = 0;
         this.findViewById(R.id.ucrop_frame).requestLayout();
      }
   }

   private void processOptions(Intent var1) {
      String var8 = var1.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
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
      this.mCompressQuality = var1.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
      int[] var14 = var1.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
      if (var14 != null && var14.length == 3) {
         this.mAllowedGestures = var14;
      }

      this.isUseCustomBitmap = var1.getBooleanExtra("com.yalantis.ucrop.CustomLoaderCropBitmap", false);
      this.mGestureCropImageView.setMaxBitmapSize(var1.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
      this.mGestureCropImageView.setMaxScaleMultiplier(var1.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0F));
      this.mGestureCropImageView.setImageToWrapCropBoundsAnimDuration((long)var1.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
      this.mOverlayView.setFreestyleCropEnabled(var1.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
      this.mOverlayView.setDragSmoothToCenter(var1.getBooleanExtra("com.yalantis.ucrop.DragSmoothToCenter", false));
      this.mOverlayView
         .setDimmedColor(var1.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", this.getResources().getColor(R.color.ucrop_color_default_dimmed)));
      this.mOverlayView
         .setCircleStrokeColor(var1.getIntExtra("com.yalantis.ucrop.CircleStrokeColor", this.getResources().getColor(R.color.ucrop_color_default_dimmed)));
      this.mOverlayView.setCircleDimmedLayer(var1.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
      this.mOverlayView.setShowCropFrame(var1.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
      this.mOverlayView
         .setCropFrameColor(var1.getIntExtra("com.yalantis.ucrop.CropFrameColor", this.getResources().getColor(R.color.ucrop_color_default_crop_frame)));
      this.mOverlayView
         .setCropFrameStrokeWidth(
            var1.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_frame_stoke_width))
         );
      this.mOverlayView.setShowCropGrid(var1.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
      this.mOverlayView.setCropGridRowCount(var1.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
      this.mOverlayView.setCropGridColumnCount(var1.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
      this.mOverlayView
         .setCropGridColor(var1.getIntExtra("com.yalantis.ucrop.CropGridColor", this.getResources().getColor(R.color.ucrop_color_default_crop_grid)));
      this.mOverlayView
         .setCropGridStrokeWidth(
            var1.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width))
         );
      this.mOverlayView
         .setDimmedStrokeWidth(
            var1.getIntExtra("com.yalantis.ucrop.CircleStrokeWidth", this.getResources().getDimensionPixelSize(R.dimen.ucrop_default_crop_grid_stoke_width))
         );
      float var5 = var1.getFloatExtra("com.yalantis.ucrop.AspectRatioX", -1.0F);
      float var4 = var1.getFloatExtra("com.yalantis.ucrop.AspectRatioY", -1.0F);
      int var6 = var1.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
      ArrayList var15 = var1.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
      float var3 = 0.0F;
      float var2 = 0.0F;
      if (var5 >= 0.0F && var4 >= 0.0F) {
         ViewGroup var17 = this.mWrapperStateAspectRatio;
         if (var17 != null) {
            var17.setVisibility(8);
         }

         var3 = var5 / var4;
         GestureCropImageView var18 = this.mGestureCropImageView;
         if (!Float.isNaN(var3)) {
            var2 = var3;
         }

         var18.setTargetAspectRatio(var2);
      } else if (var15 != null && var6 < var15.size()) {
         var2 = ((AspectRatio)var15.get(var6)).getAspectRatioX() / ((AspectRatio)var15.get(var6)).getAspectRatioY();
         GestureCropImageView var16 = this.mGestureCropImageView;
         if (Float.isNaN(var2)) {
            var2 = var3;
         }

         var16.setTargetAspectRatio(var2);
      } else {
         this.mGestureCropImageView.setTargetAspectRatio(0.0F);
      }

      int var7 = var1.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
      var6 = var1.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
      if (var7 > 0 && var6 > 0) {
         this.mGestureCropImageView.setMaxResultImageSizeX(var7);
         this.mGestureCropImageView.setMaxResultImageSizeY(var6);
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
      this.mGestureCropImageView.setGestureEnabled(this.getIntent().getBooleanExtra("com.yalantis.ucrop.isDragImages", true));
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

   private void setImageData(Intent var1) {
      Uri var2 = (Uri)var1.getParcelableExtra("com.yalantis.ucrop.InputUri");
      Uri var3 = (Uri)var1.getParcelableExtra("com.yalantis.ucrop.OutputUri");
      this.processOptions(var1);
      if (var2 != null && var3 != null) {
         try {
            Uri var5 = FileUtils.replaceOutputUri(this, this.isForbidCropGifWebp, var2, var3);
            this.mGestureCropImageView.setImageUri(var2, var5);
         } catch (Exception var4) {
            this.setResultError(var4);
            this.finish();
         }
      } else {
         this.setResultError(new NullPointerException(this.getString(R.string.ucrop_error_input_data_is_absent)));
         this.finish();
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

   private void setStatusBarColor(int var1) {
      if (VERSION.SDK_INT >= 21) {
         Window var2 = this.getWindow();
         if (var2 != null) {
            var2.addFlags(Integer.MIN_VALUE);
            var2.setStatusBarColor(var1);
         }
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

   private void setupAppBar() {
      this.setStatusBarColor(this.mStatusBarColor);
      Toolbar var1 = (Toolbar)this.findViewById(R.id.toolbar);
      var1.setBackgroundColor(this.mToolbarColor);
      var1.setTitleTextColor(this.mToolbarWidgetColor);
      TextView var2 = (TextView)var1.findViewById(R.id.toolbar_title);
      var2.setTextColor(this.mToolbarWidgetColor);
      var2.setText(this.mToolbarTitle);
      var2.setTextSize((float)this.mToolbarTitleSize);
      Drawable var4 = AppCompatResources.getDrawable(this, this.mToolbarCancelDrawable).mutate();
      var4.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
      var1.setNavigationIcon(var4);
      this.setSupportActionBar(var1);
      ActionBar var3 = this.getSupportActionBar();
      if (var3 != null) {
         var3.setDisplayShowTitleEnabled(false);
      }
   }

   private void setupAspectRatioWidget(Intent var1) {
      int var2;
      label29: {
         var2 = var1.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
         ArrayList var3 = var1.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
         if (var3 != null) {
            var8 = var3;
            if (!var3.isEmpty()) {
               break label29;
            }
         }

         var2 = 2;
         var8 = new ArrayList();
         var8.add(new AspectRatio(null, 1.0F, 1.0F));
         var8.add(new AspectRatio(null, 3.0F, 4.0F));
         var8.add(new AspectRatio(this.getString(R.string.ucrop_label_original).toUpperCase(), 0.0F, 0.0F));
         var8.add(new AspectRatio(null, 3.0F, 2.0F));
         var8.add(new AspectRatio(null, 16.0F, 9.0F));
      }

      LinearLayout var4 = (LinearLayout)this.findViewById(R.id.layout_aspect_ratio);
      android.widget.LinearLayout.LayoutParams var11 = new android.widget.LinearLayout.LayoutParams(0, -1);
      var11.weight = 1.0F;

      for (AspectRatio var6 : var8) {
         FrameLayout var5 = (FrameLayout)this.getLayoutInflater().inflate(R.layout.ucrop_aspect_ratio, null);
         var5.setLayoutParams(var11);
         AspectRatioTextView var9 = (AspectRatioTextView)var5.getChildAt(0);
         var9.setActiveColor(this.mActiveControlsWidgetColor);
         var9.setAspectRatio(var6);
         var4.addView(var5);
         this.mCropAspectRatioViews.add(var5);
      }

      this.mCropAspectRatioViews.get(var2).setSelected(true);
      Iterator var10 = this.mCropAspectRatioViews.iterator();

      while (var10.hasNext()) {
         ((ViewGroup)var10.next()).setOnClickListener(new OnClickListener(this) {
            final UCropActivity this$0;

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

   private void setupRotateWidget() {
      this.mTextViewRotateAngle = (TextView)this.findViewById(R.id.text_view_rotate);
      ((HorizontalProgressWheelView)this.findViewById(R.id.rotate_scroll_wheel)).setScrollingListener(new HorizontalProgressWheelView.ScrollingListener(this) {
         final UCropActivity this$0;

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
      ((HorizontalProgressWheelView)this.findViewById(R.id.rotate_scroll_wheel)).setMiddleLineColor(this.mActiveControlsWidgetColor);
      this.findViewById(R.id.wrapper_reset_rotate).setOnClickListener(new OnClickListener(this) {
         final UCropActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.resetRotation();
         }
      });
      this.findViewById(R.id.wrapper_rotate_by_angle).setOnClickListener(new OnClickListener(this) {
         final UCropActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.rotateByAngle(90);
         }
      });
      this.setAngleTextColor(this.mActiveControlsWidgetColor);
   }

   private void setupScaleWidget() {
      this.mTextViewScalePercent = (TextView)this.findViewById(R.id.text_view_scale);
      ((HorizontalProgressWheelView)this.findViewById(R.id.scale_scroll_wheel))
         .setScrollingListener(
            new HorizontalProgressWheelView.ScrollingListener(this) {
               final UCropActivity this$0;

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
      ((HorizontalProgressWheelView)this.findViewById(R.id.scale_scroll_wheel)).setMiddleLineColor(this.mActiveControlsWidgetColor);
      this.setScaleTextColor(this.mActiveControlsWidgetColor);
   }

   private void setupStatesWrapper() {
      ImageView var2 = (ImageView)this.findViewById(R.id.image_view_state_scale);
      ImageView var1 = (ImageView)this.findViewById(R.id.image_view_state_rotate);
      ImageView var3 = (ImageView)this.findViewById(R.id.image_view_state_aspect_ratio);
      var2.setImageDrawable(new SelectedStateListDrawable(var2.getDrawable(), this.mActiveControlsWidgetColor));
      var1.setImageDrawable(new SelectedStateListDrawable(var1.getDrawable(), this.mActiveControlsWidgetColor));
      var3.setImageDrawable(new SelectedStateListDrawable(var3.getDrawable(), this.mActiveControlsWidgetColor));
   }

   private void setupViews(Intent var1) {
      this.isForbidCropGifWebp = var1.getBooleanExtra("com.yalantis.ucrop.ForbidCropGifWebp", false);
      this.mStatusBarColor = var1.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, R.color.ucrop_color_statusbar));
      this.mToolbarColor = var1.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar));
      this.mActiveControlsWidgetColor = var1.getIntExtra(
         "com.yalantis.ucrop.UcropColorControlsWidgetActive", ContextCompat.getColor(this, R.color.ucrop_color_active_controls_color)
      );
      this.mToolbarWidgetColor = var1.getIntExtra(
         "com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, R.color.ucrop_color_toolbar_widget)
      );
      this.mToolbarCancelDrawable = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", R.drawable.ucrop_ic_cross);
      this.mToolbarCropDrawable = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", R.drawable.ucrop_ic_done);
      this.mToolbarTitle = var1.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
      this.mToolbarTitleSize = var1.getIntExtra("com.yalantis.ucrop.UcropToolbarTitleTextSize", 18);
      String var2 = this.mToolbarTitle;
      if (var2 == null) {
         var2 = this.getResources().getString(R.string.ucrop_label_edit_photo);
      }

      this.mToolbarTitle = var2;
      this.mLogoColor = var1.getIntExtra("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(this, R.color.ucrop_color_default_logo));
      this.mShowBottomControls = var1.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false) ^ true;
      this.mRootViewBackgroundColor = var1.getIntExtra(
         "com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(this, R.color.ucrop_color_crop_background)
      );
      this.setupAppBar();
      this.initiateRootViews();
      if (this.mShowBottomControls) {
         ViewGroup var3 = (ViewGroup)((ViewGroup)this.findViewById(R.id.ucrop_photobox)).findViewById(R.id.controls_wrapper);
         var3.setVisibility(0);
         LayoutInflater.from(this).inflate(R.layout.ucrop_controls, var3, true);
         AutoTransition var4 = new AutoTransition();
         this.mControlsTransition = var4;
         var4.setDuration(50L);
         ViewGroup var5 = (ViewGroup)this.findViewById(R.id.state_aspect_ratio);
         this.mWrapperStateAspectRatio = var5;
         var5.setOnClickListener(this.mStateClickListener);
         ViewGroup var6 = (ViewGroup)this.findViewById(R.id.state_rotate);
         this.mWrapperStateRotate = var6;
         var6.setOnClickListener(this.mStateClickListener);
         ViewGroup var7 = (ViewGroup)this.findViewById(R.id.state_scale);
         this.mWrapperStateScale = var7;
         var7.setOnClickListener(this.mStateClickListener);
         this.mLayoutAspectRatio = (ViewGroup)this.findViewById(R.id.layout_aspect_ratio);
         this.mLayoutRotate = (ViewGroup)this.findViewById(R.id.layout_rotate_wheel);
         this.mLayoutScale = (ViewGroup)this.findViewById(R.id.layout_scale_wheel);
         this.setupAspectRatioWidget(var1);
         this.setupRotateWidget();
         this.setupScaleWidget();
         this.setupStatesWrapper();
      }
   }

   protected void cropAndSaveImage() {
      this.mBlockingView.setClickable(true);
      this.mShowLoader = true;
      this.supportInvalidateOptionsMenu();
      this.mGestureCropImageView.cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new BitmapCropCallback(this) {
         final UCropActivity this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onBitmapCropped(Uri var1, int var2, int var3, int var4, int var5) {
            UCropActivity var6 = this.this$0;
            var6.setResultUri(var1, var6.mGestureCropImageView.getTargetAspectRatio(), var2, var3, var4, var5);
            this.this$0.finish();
         }

         @Override
         public void onCropFailure(Throwable var1) {
            this.this$0.setResultError(var1);
            this.this$0.finish();
         }
      });
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.immersive();
      this.setContentView(R.layout.ucrop_activity_photobox);
      Intent var2 = this.getIntent();
      this.setupViews(var2);
      this.setImageData(var2);
      this.setInitialState();
      this.addBlockingView();
   }

   public boolean onCreateOptionsMenu(Menu var1) {
      this.getMenuInflater().inflate(R.menu.ucrop_menu_activity, var1);
      MenuItem var2 = var1.findItem(R.id.menu_loader);
      Drawable var3 = var2.getIcon();
      if (var3 != null) {
         try {
            var3.mutate();
            var3.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
            var2.setIcon(var3);
         } catch (IllegalStateException var4) {
            Log.i("UCropActivity", String.format("%s - %s", var4.getMessage(), this.getString(R.string.ucrop_mutate_exception_hint)));
         }

         ((Animatable)var2.getIcon()).start();
      }

      MenuItem var5 = var1.findItem(R.id.menu_crop);
      Drawable var6 = ContextCompat.getDrawable(this, this.mToolbarCropDrawable);
      if (var6 != null) {
         var6.mutate();
         var6.setColorFilter(BlendModeColorFilterCompat.createBlendModeColorFilterCompat(this.mToolbarWidgetColor, BlendModeCompat.SRC_ATOP));
         var5.setIcon(var6);
      }

      return true;
   }

   protected void onDestroy() {
      UCropDevelopConfig.destroy();
      super.onDestroy();
   }

   public boolean onOptionsItemSelected(MenuItem var1) {
      if (var1.getItemId() == R.id.menu_crop) {
         this.cropAndSaveImage();
         return true;
      } else if (var1.getItemId() == 16908332) {
         this.onBackPressed();
         return true;
      } else {
         return super.onOptionsItemSelected(var1);
      }
   }

   public boolean onPrepareOptionsMenu(Menu var1) {
      var1.findItem(R.id.menu_crop).setVisible(this.mShowLoader ^ true);
      var1.findItem(R.id.menu_loader).setVisible(this.mShowLoader);
      return super.onPrepareOptionsMenu(var1);
   }

   protected void onStop() {
      super.onStop();
      GestureCropImageView var1 = this.mGestureCropImageView;
      if (var1 != null) {
         var1.cancelAllAnimations();
      }
   }

   protected void setResultError(Throwable var1) {
      this.setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", var1));
   }

   protected void setResultUri(Uri var1, float var2, int var3, int var4, int var5, int var6) {
      Uri var7 = (Uri)this.getIntent().getParcelableExtra("com.yalantis.ucrop.InputUri");
      this.setResult(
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

   @Retention(RetentionPolicy.SOURCE)
   public @interface GestureTypes {
   }
}

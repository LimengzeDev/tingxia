package com.makeramen.roundedimageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;

public class RoundedImageView extends ImageView {
   static final boolean $assertionsDisabled = false;
   public static final float DEFAULT_BORDER_WIDTH = 0.0F;
   public static final float DEFAULT_RADIUS = 0.0F;
   public static final TileMode DEFAULT_TILE_MODE = TileMode.CLAMP;
   private static final ScaleType[] SCALE_TYPES = new ScaleType[]{
      ScaleType.MATRIX,
      ScaleType.FIT_XY,
      ScaleType.FIT_START,
      ScaleType.FIT_CENTER,
      ScaleType.FIT_END,
      ScaleType.CENTER,
      ScaleType.CENTER_CROP,
      ScaleType.CENTER_INSIDE
   };
   public static final String TAG = "RoundedImageView";
   private static final int TILE_MODE_CLAMP = 0;
   private static final int TILE_MODE_MIRROR = 2;
   private static final int TILE_MODE_REPEAT = 1;
   private static final int TILE_MODE_UNDEFINED = -2;
   private Drawable mBackgroundDrawable;
   private int mBackgroundResource;
   private ColorStateList mBorderColor;
   private float mBorderWidth;
   private ColorFilter mColorFilter;
   private boolean mColorMod;
   private final float[] mCornerRadii;
   private Drawable mDrawable;
   private boolean mHasColorFilter;
   private boolean mIsOval;
   private boolean mMutateBackground;
   private int mResource;
   private ScaleType mScaleType;
   private TileMode mTileModeX;
   private TileMode mTileModeY;

   public RoundedImageView(Context var1) {
      super(var1);
      this.mCornerRadii = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      this.mBorderColor = ColorStateList.valueOf(-16777216);
      this.mBorderWidth = 0.0F;
      this.mColorFilter = null;
      this.mColorMod = false;
      this.mHasColorFilter = false;
      this.mIsOval = false;
      this.mMutateBackground = false;
      TileMode var2 = DEFAULT_TILE_MODE;
      this.mTileModeX = var2;
      this.mTileModeY = var2;
   }

   public RoundedImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RoundedImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      float[] var8 = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      this.mCornerRadii = var8;
      this.mBorderColor = ColorStateList.valueOf(-16777216);
      this.mBorderWidth = 0.0F;
      this.mColorFilter = null;
      this.mColorMod = false;
      this.mHasColorFilter = false;
      this.mIsOval = false;
      this.mMutateBackground = false;
      TileMode var9 = DEFAULT_TILE_MODE;
      this.mTileModeX = var9;
      this.mTileModeY = var9;
      TypedArray var10 = var1.obtainStyledAttributes(var2, R.styleable.RoundedImageView, var3, 0);
      var3 = var10.getInt(R.styleable.RoundedImageView_android_scaleType, -1);
      if (var3 >= 0) {
         this.setScaleType(SCALE_TYPES[var3]);
      } else {
         this.setScaleType(ScaleType.FIT_CENTER);
      }

      float var5 = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_corner_radius, -1);
      var8[0] = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_corner_radius_top_left, -1);
      var8[1] = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_corner_radius_top_right, -1);
      var8[2] = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_corner_radius_bottom_right, -1);
      var8[3] = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_corner_radius_bottom_left, -1);
      int var7 = var8.length;
      var3 = 0;

      boolean var6;
      for (var6 = 0; var3 < var7; var3++) {
         float[] var11 = this.mCornerRadii;
         if (var11[var3] < 0.0F) {
            var11[var3] = 0.0F;
         } else {
            var6 = 1;
         }
      }

      if (!var6) {
         float var4 = var5;
         if (var5 < 0.0F) {
            var4 = 0.0F;
         }

         var6 = this.mCornerRadii.length;

         for (int var15 = 0; var15 < var6; var15++) {
            this.mCornerRadii[var15] = var4;
         }
      }

      float var19 = (float)var10.getDimensionPixelSize(R.styleable.RoundedImageView_riv_border_width, -1);
      this.mBorderWidth = var19;
      if (var19 < 0.0F) {
         this.mBorderWidth = 0.0F;
      }

      ColorStateList var12 = var10.getColorStateList(R.styleable.RoundedImageView_riv_border_color);
      this.mBorderColor = var12;
      if (var12 == null) {
         this.mBorderColor = ColorStateList.valueOf(-16777216);
      }

      this.mMutateBackground = var10.getBoolean(R.styleable.RoundedImageView_riv_mutate_background, false);
      this.mIsOval = var10.getBoolean(R.styleable.RoundedImageView_riv_oval, false);
      var3 = var10.getInt(R.styleable.RoundedImageView_riv_tile_mode, -2);
      if (var3 != -2) {
         this.setTileModeX(parseTileMode(var3));
         this.setTileModeY(parseTileMode(var3));
      }

      var3 = var10.getInt(R.styleable.RoundedImageView_riv_tile_mode_x, -2);
      if (var3 != -2) {
         this.setTileModeX(parseTileMode(var3));
      }

      var3 = var10.getInt(R.styleable.RoundedImageView_riv_tile_mode_y, -2);
      if (var3 != -2) {
         this.setTileModeY(parseTileMode(var3));
      }

      this.updateDrawableAttrs();
      this.updateBackgroundDrawableAttrs(true);
      if (this.mMutateBackground) {
         super.setBackgroundDrawable(this.mBackgroundDrawable);
      }

      var10.recycle();
   }

   private void applyColorMod() {
      Drawable var1 = this.mDrawable;
      if (var1 != null && this.mColorMod) {
         var1 = var1.mutate();
         this.mDrawable = var1;
         if (this.mHasColorFilter) {
            var1.setColorFilter(this.mColorFilter);
         }
      }
   }

   private static TileMode parseTileMode(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            return var0 != 2 ? null : TileMode.MIRROR;
         } else {
            return TileMode.REPEAT;
         }
      } else {
         return TileMode.CLAMP;
      }
   }

   private Drawable resolveBackgroundResource() {
      Resources var4 = this.getResources();
      Object var3 = null;
      if (var4 == null) {
         return null;
      } else {
         int var1 = this.mBackgroundResource;
         Drawable var2 = (Drawable)var3;
         if (var1 != 0) {
            try {
               var2 = var4.getDrawable(var1);
            } catch (Exception var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unable to find resource: ");
               var6.append(this.mBackgroundResource);
               Log.w("RoundedImageView", var6.toString(), var5);
               this.mBackgroundResource = 0;
               var2 = (Drawable)var3;
            }
         }

         return RoundedDrawable.fromDrawable(var2);
      }
   }

   private Drawable resolveResource() {
      Resources var4 = this.getResources();
      Object var3 = null;
      if (var4 == null) {
         return null;
      } else {
         int var1 = this.mResource;
         Drawable var2 = (Drawable)var3;
         if (var1 != 0) {
            try {
               var2 = var4.getDrawable(var1);
            } catch (Exception var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unable to find resource: ");
               var6.append(this.mResource);
               Log.w("RoundedImageView", var6.toString(), var5);
               this.mResource = 0;
               var2 = (Drawable)var3;
            }
         }

         return RoundedDrawable.fromDrawable(var2);
      }
   }

   private void updateAttrs(Drawable var1, ScaleType var2) {
      if (var1 != null) {
         boolean var5 = var1 instanceof RoundedDrawable;
         int var3 = 0;
         if (var5) {
            RoundedDrawable var6 = (RoundedDrawable)var1;
            var6.setScaleType(var2)
               .setBorderWidth(this.mBorderWidth)
               .setBorderColor(this.mBorderColor)
               .setOval(this.mIsOval)
               .setTileModeX(this.mTileModeX)
               .setTileModeY(this.mTileModeY);
            float[] var8 = this.mCornerRadii;
            if (var8 != null) {
               var6.setCornerRadius(var8[0], var8[1], var8[2], var8[3]);
            }

            this.applyColorMod();
         } else if (var1 instanceof LayerDrawable) {
            LayerDrawable var7 = (LayerDrawable)var1;

            for (int var4 = var7.getNumberOfLayers(); var3 < var4; var3++) {
               this.updateAttrs(var7.getDrawable(var3), var2);
            }
         }
      }
   }

   private void updateBackgroundDrawableAttrs(boolean var1) {
      if (this.mMutateBackground) {
         if (var1) {
            this.mBackgroundDrawable = RoundedDrawable.fromDrawable(this.mBackgroundDrawable);
         }

         this.updateAttrs(this.mBackgroundDrawable, ScaleType.FIT_XY);
      }
   }

   private void updateDrawableAttrs() {
      this.updateAttrs(this.mDrawable, this.mScaleType);
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      this.invalidate();
   }

   public int getBorderColor() {
      return this.mBorderColor.getDefaultColor();
   }

   public ColorStateList getBorderColors() {
      return this.mBorderColor;
   }

   public float getBorderWidth() {
      return this.mBorderWidth;
   }

   public float getCornerRadius() {
      return this.getMaxCornerRadius();
   }

   public float getCornerRadius(int var1) {
      return this.mCornerRadii[var1];
   }

   public float getMaxCornerRadius() {
      float[] var4 = this.mCornerRadii;
      int var3 = var4.length;
      float var1 = 0.0F;

      for (int var2 = 0; var2 < var3; var2++) {
         var1 = Math.max(var4[var2], var1);
      }

      return var1;
   }

   public ScaleType getScaleType() {
      return this.mScaleType;
   }

   public TileMode getTileModeX() {
      return this.mTileModeX;
   }

   public TileMode getTileModeY() {
      return this.mTileModeY;
   }

   public boolean isOval() {
      return this.mIsOval;
   }

   public void mutateBackground(boolean var1) {
      if (this.mMutateBackground != var1) {
         this.mMutateBackground = var1;
         this.updateBackgroundDrawableAttrs(true);
         this.invalidate();
      }
   }

   public boolean mutatesBackground() {
      return this.mMutateBackground;
   }

   public void setBackground(Drawable var1) {
      this.setBackgroundDrawable(var1);
   }

   public void setBackgroundColor(int var1) {
      ColorDrawable var2 = new ColorDrawable(var1);
      this.mBackgroundDrawable = var2;
      this.setBackgroundDrawable(var2);
   }

   @Deprecated
   public void setBackgroundDrawable(Drawable var1) {
      this.mBackgroundDrawable = var1;
      this.updateBackgroundDrawableAttrs(true);
      super.setBackgroundDrawable(this.mBackgroundDrawable);
   }

   public void setBackgroundResource(int var1) {
      if (this.mBackgroundResource != var1) {
         this.mBackgroundResource = var1;
         Drawable var2 = this.resolveBackgroundResource();
         this.mBackgroundDrawable = var2;
         this.setBackgroundDrawable(var2);
      }
   }

   public void setBorderColor(int var1) {
      this.setBorderColor(ColorStateList.valueOf(var1));
   }

   public void setBorderColor(ColorStateList var1) {
      if (!this.mBorderColor.equals(var1)) {
         if (var1 == null) {
            var1 = ColorStateList.valueOf(-16777216);
         }

         this.mBorderColor = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         if (this.mBorderWidth > 0.0F) {
            this.invalidate();
         }
      }
   }

   public void setBorderWidth(float var1) {
      if (this.mBorderWidth != var1) {
         this.mBorderWidth = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public void setBorderWidth(int var1) {
      this.setBorderWidth(this.getResources().getDimension(var1));
   }

   public void setColorFilter(ColorFilter var1) {
      if (this.mColorFilter != var1) {
         this.mColorFilter = var1;
         this.mHasColorFilter = true;
         this.mColorMod = true;
         this.applyColorMod();
         this.invalidate();
      }
   }

   public void setCornerRadius(float var1) {
      this.setCornerRadius(var1, var1, var1, var1);
   }

   public void setCornerRadius(float var1, float var2, float var3, float var4) {
      float[] var5 = this.mCornerRadii;
      if (var5[0] != var1 || var5[1] != var2 || var5[2] != var4 || var5[3] != var3) {
         var5[0] = var1;
         var5[1] = var2;
         var5[3] = var3;
         var5[2] = var4;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public void setCornerRadius(int var1, float var2) {
      float[] var3 = this.mCornerRadii;
      if (var3[var1] != var2) {
         var3[var1] = var2;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public void setCornerRadiusDimen(int var1) {
      float var2 = this.getResources().getDimension(var1);
      this.setCornerRadius(var2, var2, var2, var2);
   }

   public void setCornerRadiusDimen(int var1, int var2) {
      this.setCornerRadius(var1, (float)this.getResources().getDimensionPixelSize(var2));
   }

   public void setImageBitmap(Bitmap var1) {
      this.mResource = 0;
      this.mDrawable = RoundedDrawable.fromBitmap(var1);
      this.updateDrawableAttrs();
      super.setImageDrawable(this.mDrawable);
   }

   public void setImageDrawable(Drawable var1) {
      this.mResource = 0;
      this.mDrawable = RoundedDrawable.fromDrawable(var1);
      this.updateDrawableAttrs();
      super.setImageDrawable(this.mDrawable);
   }

   public void setImageResource(int var1) {
      if (this.mResource != var1) {
         this.mResource = var1;
         this.mDrawable = this.resolveResource();
         this.updateDrawableAttrs();
         super.setImageDrawable(this.mDrawable);
      }
   }

   public void setImageURI(Uri var1) {
      super.setImageURI(var1);
      this.setImageDrawable(this.getDrawable());
   }

   public void setOval(boolean var1) {
      this.mIsOval = var1;
      this.updateDrawableAttrs();
      this.updateBackgroundDrawableAttrs(false);
      this.invalidate();
   }

   public void setScaleType(ScaleType var1) {
      if (this.mScaleType != var1) {
         this.mScaleType = var1;
         switch (<unrepresentable>.$SwitchMap$android$widget$ImageView$ScaleType[var1.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
               super.setScaleType(ScaleType.FIT_XY);
               break;
            default:
               super.setScaleType(var1);
         }

         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public void setTileModeX(TileMode var1) {
      if (this.mTileModeX != var1) {
         this.mTileModeX = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }

   public void setTileModeY(TileMode var1) {
      if (this.mTileModeY != var1) {
         this.mTileModeY = var1;
         this.updateDrawableAttrs();
         this.updateBackgroundDrawableAttrs(false);
         this.invalidate();
      }
   }
}

package androidx.appcompat.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.PorterDuff.Mode;
import android.graphics.Region.Op;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ActionMode.Callback;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.text.AllCapsTransformationMethod;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.emoji2.text.EmojiCompat;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

public class SwitchCompat extends CompoundButton implements EmojiCompatConfigurationView {
   private static final String ACCESSIBILITY_EVENT_CLASS_NAME = "android.widget.Switch";
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int MONOSPACE = 3;
   private static final int SANS = 1;
   private static final int SERIF = 2;
   private static final int THUMB_ANIMATION_DURATION = 250;
   private static final Property<SwitchCompat, Float> THUMB_POS = new Property<SwitchCompat, Float>(Float.class, "thumbPos") {
      public Float get(SwitchCompat var1) {
         return var1.mThumbPosition;
      }

      public void set(SwitchCompat var1, Float var2) {
         var1.setThumbPosition(var2);
      }
   };
   private static final int TOUCH_MODE_DOWN = 1;
   private static final int TOUCH_MODE_DRAGGING = 2;
   private static final int TOUCH_MODE_IDLE = 0;
   private AppCompatEmojiTextHelper mAppCompatEmojiTextHelper;
   private SwitchCompat.EmojiCompatInitCallback mEmojiCompatInitCallback;
   private boolean mHasThumbTint;
   private boolean mHasThumbTintMode;
   private boolean mHasTrackTint;
   private boolean mHasTrackTintMode;
   private int mMinFlingVelocity;
   private Layout mOffLayout;
   private Layout mOnLayout;
   ObjectAnimator mPositionAnimator;
   private boolean mShowText;
   private boolean mSplitTrack;
   private int mSwitchBottom;
   private int mSwitchHeight;
   private int mSwitchLeft;
   private int mSwitchMinWidth;
   private int mSwitchPadding;
   private int mSwitchRight;
   private int mSwitchTop;
   private TransformationMethod mSwitchTransformationMethod;
   private int mSwitchWidth;
   private final Rect mTempRect;
   private ColorStateList mTextColors;
   private final AppCompatTextHelper mTextHelper;
   private CharSequence mTextOff;
   private CharSequence mTextOffTransformed;
   private CharSequence mTextOn;
   private CharSequence mTextOnTransformed;
   private final TextPaint mTextPaint;
   private Drawable mThumbDrawable;
   float mThumbPosition;
   private int mThumbTextPadding;
   private ColorStateList mThumbTintList = null;
   private Mode mThumbTintMode = null;
   private int mThumbWidth;
   private int mTouchMode;
   private int mTouchSlop;
   private float mTouchX;
   private float mTouchY;
   private Drawable mTrackDrawable;
   private ColorStateList mTrackTintList;
   private Mode mTrackTintMode;
   private VelocityTracker mVelocityTracker;

   public SwitchCompat(Context var1) {
      this(var1, null);
   }

   public SwitchCompat(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.switchStyle);
   }

   public SwitchCompat(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mHasThumbTint = false;
      this.mHasThumbTintMode = false;
      this.mTrackTintList = null;
      this.mTrackTintMode = null;
      this.mHasTrackTint = false;
      this.mHasTrackTintMode = false;
      this.mVelocityTracker = VelocityTracker.obtain();
      this.mTempRect = new Rect();
      ThemeUtils.checkAppCompatTheme(this, this.getContext());
      TextPaint var5 = new TextPaint(1);
      this.mTextPaint = var5;
      var5.density = this.getResources().getDisplayMetrics().density;
      TintTypedArray var8 = TintTypedArray.obtainStyledAttributes(var1, var2, R.styleable.SwitchCompat, var3, 0);
      ViewCompat.saveAttributeDataForStyleable(this, var1, R.styleable.SwitchCompat, var2, var8.getWrappedTypeArray(), var3, 0);
      Drawable var6 = var8.getDrawable(R.styleable.SwitchCompat_android_thumb);
      this.mThumbDrawable = var6;
      if (var6 != null) {
         var6.setCallback(this);
      }

      var6 = var8.getDrawable(R.styleable.SwitchCompat_track);
      this.mTrackDrawable = var6;
      if (var6 != null) {
         var6.setCallback(this);
      }

      this.setTextOnInternal(var8.getText(R.styleable.SwitchCompat_android_textOn));
      this.setTextOffInternal(var8.getText(R.styleable.SwitchCompat_android_textOff));
      this.mShowText = var8.getBoolean(R.styleable.SwitchCompat_showText, true);
      this.mThumbTextPadding = var8.getDimensionPixelSize(R.styleable.SwitchCompat_thumbTextPadding, 0);
      this.mSwitchMinWidth = var8.getDimensionPixelSize(R.styleable.SwitchCompat_switchMinWidth, 0);
      this.mSwitchPadding = var8.getDimensionPixelSize(R.styleable.SwitchCompat_switchPadding, 0);
      this.mSplitTrack = var8.getBoolean(R.styleable.SwitchCompat_splitTrack, false);
      ColorStateList var10 = var8.getColorStateList(R.styleable.SwitchCompat_thumbTint);
      if (var10 != null) {
         this.mThumbTintList = var10;
         this.mHasThumbTint = true;
      }

      Mode var11 = DrawableUtils.parseTintMode(var8.getInt(R.styleable.SwitchCompat_thumbTintMode, -1), null);
      if (this.mThumbTintMode != var11) {
         this.mThumbTintMode = var11;
         this.mHasThumbTintMode = true;
      }

      if (this.mHasThumbTint || this.mHasThumbTintMode) {
         this.applyThumbTint();
      }

      ColorStateList var12 = var8.getColorStateList(R.styleable.SwitchCompat_trackTint);
      if (var12 != null) {
         this.mTrackTintList = var12;
         this.mHasTrackTint = true;
      }

      Mode var13 = DrawableUtils.parseTintMode(var8.getInt(R.styleable.SwitchCompat_trackTintMode, -1), null);
      if (this.mTrackTintMode != var13) {
         this.mTrackTintMode = var13;
         this.mHasTrackTintMode = true;
      }

      if (this.mHasTrackTint || this.mHasTrackTintMode) {
         this.applyTrackTint();
      }

      int var4 = var8.getResourceId(R.styleable.SwitchCompat_switchTextAppearance, 0);
      if (var4 != 0) {
         this.setSwitchTextAppearance(var1, var4);
      }

      AppCompatTextHelper var14 = new AppCompatTextHelper(this);
      this.mTextHelper = var14;
      var14.loadFromAttributes(var2, var3);
      var8.recycle();
      ViewConfiguration var7 = ViewConfiguration.get(var1);
      this.mTouchSlop = var7.getScaledTouchSlop();
      this.mMinFlingVelocity = var7.getScaledMinimumFlingVelocity();
      this.getEmojiTextViewHelper().loadFromAttributes(var2, var3);
      this.refreshDrawableState();
      this.setChecked(this.isChecked());
   }

   private void animateThumbToCheckedState(boolean var1) {
      float var2;
      if (var1) {
         var2 = 1.0F;
      } else {
         var2 = 0.0F;
      }

      ObjectAnimator var3 = ObjectAnimator.ofFloat(this, THUMB_POS, new float[]{var2});
      this.mPositionAnimator = var3;
      var3.setDuration(250L);
      if (VERSION.SDK_INT >= 18) {
         this.mPositionAnimator.setAutoCancel(true);
      }

      this.mPositionAnimator.start();
   }

   private void applyThumbTint() {
      Drawable var1 = this.mThumbDrawable;
      if (var1 != null && (this.mHasThumbTint || this.mHasThumbTintMode)) {
         var1 = DrawableCompat.wrap(var1).mutate();
         this.mThumbDrawable = var1;
         if (this.mHasThumbTint) {
            DrawableCompat.setTintList(var1, this.mThumbTintList);
         }

         if (this.mHasThumbTintMode) {
            DrawableCompat.setTintMode(this.mThumbDrawable, this.mThumbTintMode);
         }

         if (this.mThumbDrawable.isStateful()) {
            this.mThumbDrawable.setState(this.getDrawableState());
         }
      }
   }

   private void applyTrackTint() {
      Drawable var1 = this.mTrackDrawable;
      if (var1 != null && (this.mHasTrackTint || this.mHasTrackTintMode)) {
         var1 = DrawableCompat.wrap(var1).mutate();
         this.mTrackDrawable = var1;
         if (this.mHasTrackTint) {
            DrawableCompat.setTintList(var1, this.mTrackTintList);
         }

         if (this.mHasTrackTintMode) {
            DrawableCompat.setTintMode(this.mTrackDrawable, this.mTrackTintMode);
         }

         if (this.mTrackDrawable.isStateful()) {
            this.mTrackDrawable.setState(this.getDrawableState());
         }
      }
   }

   private void cancelPositionAnimator() {
      ObjectAnimator var1 = this.mPositionAnimator;
      if (var1 != null) {
         var1.cancel();
      }
   }

   private void cancelSuperTouch(MotionEvent var1) {
      var1 = MotionEvent.obtain(var1);
      var1.setAction(3);
      super.onTouchEvent(var1);
      var1.recycle();
   }

   private static float constrain(float var0, float var1, float var2) {
      if (!(var0 < var1)) {
         var1 = var0;
         if (var0 > var2) {
            var1 = var2;
         }
      }

      return var1;
   }

   private CharSequence doTransformForOnOffText(CharSequence var1) {
      TransformationMethod var3 = this.getEmojiTextViewHelper().wrapTransformationMethod(this.mSwitchTransformationMethod);
      CharSequence var2 = var1;
      if (var3 != null) {
         var2 = var3.getTransformation(var1, this);
      }

      return var2;
   }

   private AppCompatEmojiTextHelper getEmojiTextViewHelper() {
      if (this.mAppCompatEmojiTextHelper == null) {
         this.mAppCompatEmojiTextHelper = new AppCompatEmojiTextHelper(this);
      }

      return this.mAppCompatEmojiTextHelper;
   }

   private boolean getTargetCheckedState() {
      boolean var1;
      if (this.mThumbPosition > 0.5F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private int getThumbOffset() {
      float var1;
      if (ViewUtils.isLayoutRtl(this)) {
         var1 = 1.0F - this.mThumbPosition;
      } else {
         var1 = this.mThumbPosition;
      }

      return (int)(var1 * (float)this.getThumbScrollRange() + 0.5F);
   }

   private int getThumbScrollRange() {
      Drawable var1 = this.mTrackDrawable;
      if (var1 != null) {
         Rect var2 = this.mTempRect;
         var1.getPadding(var2);
         var1 = this.mThumbDrawable;
         Rect var4;
         if (var1 != null) {
            var4 = DrawableUtils.getOpticalBounds(var1);
         } else {
            var4 = DrawableUtils.INSETS_NONE;
         }

         return this.mSwitchWidth - this.mThumbWidth - var2.left - var2.right - var4.left - var4.right;
      } else {
         return 0;
      }
   }

   private boolean hitThumb(float var1, float var2) {
      Drawable var13 = this.mThumbDrawable;
      boolean var12 = false;
      if (var13 == null) {
         return false;
      } else {
         int var5 = this.getThumbOffset();
         this.mThumbDrawable.getPadding(this.mTempRect);
         int var4 = this.mSwitchTop;
         int var3 = this.mTouchSlop;
         var5 = this.mSwitchLeft + var5 - var3;
         int var7 = this.mThumbWidth;
         int var8 = this.mTempRect.left;
         int var9 = this.mTempRect.right;
         int var6 = this.mTouchSlop;
         int var10 = this.mSwitchBottom;
         boolean var11 = var12;
         if (var1 > (float)var5) {
            var11 = var12;
            if (var1 < (float)(var7 + var5 + var8 + var9 + var6)) {
               var11 = var12;
               if (var2 > (float)(var4 - var3)) {
                  var11 = var12;
                  if (var2 < (float)(var10 + var6)) {
                     var11 = true;
                  }
               }
            }
         }

         return var11;
      }
   }

   private Layout makeLayout(CharSequence var1) {
      TextPaint var3 = this.mTextPaint;
      int var2;
      if (var1 != null) {
         var2 = (int)Math.ceil((double)Layout.getDesiredWidth(var1, var3));
      } else {
         var2 = 0;
      }

      return new StaticLayout(var1, var3, var2, Alignment.ALIGN_NORMAL, 1.0F, 0.0F, true);
   }

   private void setOffStateDescriptionOnRAndAbove() {
      if (VERSION.SDK_INT >= 30) {
         CharSequence var2 = this.mTextOff;
         Object var1 = var2;
         if (var2 == null) {
            var1 = this.getResources().getString(R.string.abc_capital_off);
         }

         ViewCompat.setStateDescription(this, (CharSequence)var1);
      }
   }

   private void setOnStateDescriptionOnRAndAbove() {
      if (VERSION.SDK_INT >= 30) {
         CharSequence var2 = this.mTextOn;
         Object var1 = var2;
         if (var2 == null) {
            var1 = this.getResources().getString(R.string.abc_capital_on);
         }

         ViewCompat.setStateDescription(this, (CharSequence)var1);
      }
   }

   private void setSwitchTypefaceByIndex(int var1, int var2) {
      Typeface var3;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               var3 = null;
            } else {
               var3 = Typeface.MONOSPACE;
            }
         } else {
            var3 = Typeface.SERIF;
         }
      } else {
         var3 = Typeface.SANS_SERIF;
      }

      this.setSwitchTypeface(var3, var2);
   }

   private void setTextOffInternal(CharSequence var1) {
      this.mTextOff = var1;
      this.mTextOffTransformed = this.doTransformForOnOffText(var1);
      this.mOffLayout = null;
      if (this.mShowText) {
         this.setupEmojiCompatLoadCallback();
      }
   }

   private void setTextOnInternal(CharSequence var1) {
      this.mTextOn = var1;
      this.mTextOnTransformed = this.doTransformForOnOffText(var1);
      this.mOnLayout = null;
      if (this.mShowText) {
         this.setupEmojiCompatLoadCallback();
      }
   }

   private void setupEmojiCompatLoadCallback() {
      if (this.mEmojiCompatInitCallback == null && this.mAppCompatEmojiTextHelper.isEnabled() && EmojiCompat.isConfigured()) {
         EmojiCompat var3 = EmojiCompat.get();
         int var1 = var3.getLoadState();
         if (var1 == 3 || var1 == 0) {
            SwitchCompat.EmojiCompatInitCallback var2 = new SwitchCompat.EmojiCompatInitCallback(this);
            this.mEmojiCompatInitCallback = var2;
            var3.registerInitCallback(var2);
         }
      }
   }

   private void stopDrag(MotionEvent var1) {
      this.mTouchMode = 0;
      int var3 = var1.getAction();
      boolean var4 = true;
      boolean var6;
      if (var3 == 1 && this.isEnabled()) {
         var6 = true;
      } else {
         var6 = false;
      }

      boolean var5 = this.isChecked();
      if (var6) {
         this.mVelocityTracker.computeCurrentVelocity(1000);
         float var2 = this.mVelocityTracker.getXVelocity();
         if (Math.abs(var2) > (float)this.mMinFlingVelocity) {
            if (ViewUtils.isLayoutRtl(this) ? !(var2 < 0.0F) : !(var2 > 0.0F)) {
               var4 = false;
            }
         } else {
            var4 = this.getTargetCheckedState();
         }
      } else {
         var4 = var5;
      }

      if (var4 != var5) {
         this.playSoundEffect(0);
      }

      this.setChecked(var4);
      this.cancelSuperTouch(var1);
   }

   public void draw(Canvas var1) {
      Rect var12 = this.mTempRect;
      int var6 = this.mSwitchLeft;
      int var8 = this.mSwitchTop;
      int var5 = this.mSwitchRight;
      int var9 = this.mSwitchBottom;
      int var3 = this.getThumbOffset() + var6;
      Drawable var11 = this.mThumbDrawable;
      Rect var19;
      if (var11 != null) {
         var19 = DrawableUtils.getOpticalBounds(var11);
      } else {
         var19 = DrawableUtils.INSETS_NONE;
      }

      Drawable var13 = this.mTrackDrawable;
      int var2 = var3;
      if (var13 != null) {
         int var4;
         int var10;
         int var18;
         label38: {
            var13.getPadding(var12);
            var10 = var3 + var12.left;
            if (var19 != null) {
               var3 = var6;
               if (var19.left > var12.left) {
                  var3 = var6 + (var19.left - var12.left);
               }

               if (var19.top > var12.top) {
                  var2 = var19.top - var12.top + var8;
               } else {
                  var2 = var8;
               }

               var4 = var5;
               if (var19.right > var12.right) {
                  var4 = var5 - (var19.right - var12.right);
               }

               var6 = var3;
               var5 = var4;
               var18 = var2;
               if (var19.bottom > var12.bottom) {
                  var18 = var9 - (var19.bottom - var12.bottom);
                  break label38;
               }
            } else {
               var18 = var8;
            }

            var2 = var18;
            var18 = var9;
            var4 = var5;
            var3 = var6;
         }

         this.mTrackDrawable.setBounds(var3, var2, var4, var18);
         var2 = var10;
      }

      var11 = this.mThumbDrawable;
      if (var11 != null) {
         var11.getPadding(var12);
         var3 = var2 - var12.left;
         var2 = var2 + this.mThumbWidth + var12.right;
         this.mThumbDrawable.setBounds(var3, var8, var2, var9);
         var11 = this.getBackground();
         if (var11 != null) {
            DrawableCompat.setHotspotBounds(var11, var3, var8, var2, var9);
         }
      }

      super.draw(var1);
   }

   public void drawableHotspotChanged(float var1, float var2) {
      if (VERSION.SDK_INT >= 21) {
         super.drawableHotspotChanged(var1, var2);
      }

      Drawable var3 = this.mThumbDrawable;
      if (var3 != null) {
         DrawableCompat.setHotspot(var3, var1, var2);
      }

      var3 = this.mTrackDrawable;
      if (var3 != null) {
         DrawableCompat.setHotspot(var3, var1, var2);
      }
   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      int[] var3 = this.getDrawableState();
      Drawable var4 = this.mThumbDrawable;
      boolean var2 = false;
      boolean var1 = var2;
      if (var4 != null) {
         var1 = var2;
         if (var4.isStateful()) {
            var1 = false | var4.setState(var3);
         }
      }

      var4 = this.mTrackDrawable;
      var2 = var1;
      if (var4 != null) {
         var2 = var1;
         if (var4.isStateful()) {
            var2 = var1 | var4.setState(var3);
         }
      }

      if (var2) {
         this.invalidate();
      }
   }

   public int getCompoundPaddingLeft() {
      if (!ViewUtils.isLayoutRtl(this)) {
         return super.getCompoundPaddingLeft();
      } else {
         int var2 = super.getCompoundPaddingLeft() + this.mSwitchWidth;
         int var1 = var2;
         if (!TextUtils.isEmpty(this.getText())) {
            var1 = var2 + this.mSwitchPadding;
         }

         return var1;
      }
   }

   public int getCompoundPaddingRight() {
      if (ViewUtils.isLayoutRtl(this)) {
         return super.getCompoundPaddingRight();
      } else {
         int var2 = super.getCompoundPaddingRight() + this.mSwitchWidth;
         int var1 = var2;
         if (!TextUtils.isEmpty(this.getText())) {
            var1 = var2 + this.mSwitchPadding;
         }

         return var1;
      }
   }

   public Callback getCustomSelectionActionModeCallback() {
      return TextViewCompat.unwrapCustomSelectionActionModeCallback(super.getCustomSelectionActionModeCallback());
   }

   public boolean getShowText() {
      return this.mShowText;
   }

   public boolean getSplitTrack() {
      return this.mSplitTrack;
   }

   public int getSwitchMinWidth() {
      return this.mSwitchMinWidth;
   }

   public int getSwitchPadding() {
      return this.mSwitchPadding;
   }

   public CharSequence getTextOff() {
      return this.mTextOff;
   }

   public CharSequence getTextOn() {
      return this.mTextOn;
   }

   public Drawable getThumbDrawable() {
      return this.mThumbDrawable;
   }

   public int getThumbTextPadding() {
      return this.mThumbTextPadding;
   }

   public ColorStateList getThumbTintList() {
      return this.mThumbTintList;
   }

   public Mode getThumbTintMode() {
      return this.mThumbTintMode;
   }

   public Drawable getTrackDrawable() {
      return this.mTrackDrawable;
   }

   public ColorStateList getTrackTintList() {
      return this.mTrackTintList;
   }

   public Mode getTrackTintMode() {
      return this.mTrackTintMode;
   }

   @Override
   public boolean isEmojiCompatEnabled() {
      return this.getEmojiTextViewHelper().isEnabled();
   }

   public void jumpDrawablesToCurrentState() {
      super.jumpDrawablesToCurrentState();
      Drawable var1 = this.mThumbDrawable;
      if (var1 != null) {
         var1.jumpToCurrentState();
      }

      var1 = this.mTrackDrawable;
      if (var1 != null) {
         var1.jumpToCurrentState();
      }

      ObjectAnimator var3 = this.mPositionAnimator;
      if (var3 != null && var3.isStarted()) {
         this.mPositionAnimator.end();
         this.mPositionAnimator = null;
      }
   }

   protected int[] onCreateDrawableState(int var1) {
      int[] var2 = super.onCreateDrawableState(var1 + 1);
      if (this.isChecked()) {
         mergeDrawableStates(var2, CHECKED_STATE_SET);
      }

      return var2;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      Rect var12 = this.mTempRect;
      Drawable var11 = this.mTrackDrawable;
      if (var11 != null) {
         var11.getPadding(var12);
      } else {
         var12.setEmpty();
      }

      int var5 = this.mSwitchTop;
      int var7 = this.mSwitchBottom;
      int var6 = var12.top;
      int var4 = var12.bottom;
      Drawable var10 = this.mThumbDrawable;
      if (var11 != null) {
         if (this.mSplitTrack && var10 != null) {
            Rect var9 = DrawableUtils.getOpticalBounds(var10);
            var10.copyBounds(var12);
            var12.left = var12.left + var9.left;
            var12.right = var12.right - var9.right;
            int var2 = var1.save();
            var1.clipRect(var12, Op.DIFFERENCE);
            var11.draw(var1);
            var1.restoreToCount(var2);
         } else {
            var11.draw(var1);
         }
      }

      int var3 = var1.save();
      if (var10 != null) {
         var10.draw(var1);
      }

      Layout var17;
      if (this.getTargetCheckedState()) {
         var17 = this.mOnLayout;
      } else {
         var17 = this.mOffLayout;
      }

      if (var17 != null) {
         int[] var20 = this.getDrawableState();
         ColorStateList var19 = this.mTextColors;
         if (var19 != null) {
            this.mTextPaint.setColor(var19.getColorForState(var20, 0));
         }

         this.mTextPaint.drawableState = var20;
         int var13;
         if (var10 != null) {
            Rect var18 = var10.getBounds();
            var13 = var18.left + var18.right;
         } else {
            var13 = this.getWidth();
         }

         int var8 = var13 / 2;
         var13 = var17.getWidth() / 2;
         var4 = (var5 + var6 + (var7 - var4)) / 2;
         var5 = var17.getHeight() / 2;
         var1.translate((float)(var8 - var13), (float)(var4 - var5));
         var17.draw(var1);
      }

      var1.restoreToCount(var3);
   }

   void onEmojiCompatInitializedForSwitchText() {
      this.setTextOnInternal(this.mTextOn);
      this.setTextOffInternal(this.mTextOff);
      this.requestLayout();
   }

   public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
      super.onInitializeAccessibilityEvent(var1);
      var1.setClassName("android.widget.Switch");
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      var1.setClassName("android.widget.Switch");
      if (VERSION.SDK_INT < 30) {
         CharSequence var2;
         if (this.isChecked()) {
            var2 = this.mTextOn;
         } else {
            var2 = this.mTextOff;
         }

         if (!TextUtils.isEmpty(var2)) {
            CharSequence var3 = var1.getText();
            if (TextUtils.isEmpty(var3)) {
               var1.setText(var2);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append(var3);
               var4.append(' ');
               var4.append(var2);
               var1.setText(var4);
            }
         }
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      Drawable var6 = this.mThumbDrawable;
      var3 = 0;
      if (var6 != null) {
         Rect var19 = this.mTempRect;
         Drawable var7 = this.mTrackDrawable;
         if (var7 != null) {
            var7.getPadding(var19);
         } else {
            var19.setEmpty();
         }

         Rect var20 = DrawableUtils.getOpticalBounds(this.mThumbDrawable);
         var2 = Math.max(0, var20.left - var19.left);
         var3 = Math.max(0, var20.right - var19.right);
      } else {
         var2 = 0;
      }

      if (ViewUtils.isLayoutRtl(this)) {
         var4 = this.getPaddingLeft() + var2;
         var2 = this.mSwitchWidth + var4 - var2 - var3;
         var3 = var4;
         var4 = var2;
      } else {
         var4 = this.getWidth() - this.getPaddingRight() - var3;
         var3 = var4 - this.mSwitchWidth + var2 + var3;
      }

      label29: {
         var2 = this.getGravity() & 112;
         if (var2 != 16) {
            if (var2 == 80) {
               var5 = this.getHeight() - this.getPaddingBottom();
               var2 = var5 - this.mSwitchHeight;
               break label29;
            }

            var2 = this.getPaddingTop();
            var5 = this.mSwitchHeight;
         } else {
            var2 = (this.getPaddingTop() + this.getHeight() - this.getPaddingBottom()) / 2;
            var5 = this.mSwitchHeight;
            var2 -= var5 / 2;
         }

         var5 += var2;
      }

      this.mSwitchLeft = var3;
      this.mSwitchTop = var2;
      this.mSwitchBottom = var5;
      this.mSwitchRight = var4;
   }

   public void onMeasure(int var1, int var2) {
      if (this.mShowText) {
         if (this.mOnLayout == null) {
            this.mOnLayout = this.makeLayout(this.mTextOnTransformed);
         }

         if (this.mOffLayout == null) {
            this.mOffLayout = this.makeLayout(this.mTextOffTransformed);
         }
      }

      Rect var9 = this.mTempRect;
      Drawable var10 = this.mThumbDrawable;
      int var6 = 0;
      int var3;
      int var4;
      if (var10 != null) {
         var10.getPadding(var9);
         var4 = this.mThumbDrawable.getIntrinsicWidth() - var9.left - var9.right;
         var3 = this.mThumbDrawable.getIntrinsicHeight();
      } else {
         var4 = 0;
         var3 = 0;
      }

      int var5;
      if (this.mShowText) {
         var5 = Math.max(this.mOnLayout.getWidth(), this.mOffLayout.getWidth()) + this.mThumbTextPadding * 2;
      } else {
         var5 = 0;
      }

      this.mThumbWidth = Math.max(var5, var4);
      var10 = this.mTrackDrawable;
      if (var10 != null) {
         var10.getPadding(var9);
         var4 = this.mTrackDrawable.getIntrinsicHeight();
      } else {
         var9.setEmpty();
         var4 = var6;
      }

      int var8 = var9.left;
      int var7 = var9.right;
      Drawable var16 = this.mThumbDrawable;
      var6 = var7;
      var5 = var8;
      if (var16 != null) {
         var9 = DrawableUtils.getOpticalBounds(var16);
         var5 = Math.max(var8, var9.left);
         var6 = Math.max(var7, var9.right);
      }

      var5 = Math.max(this.mSwitchMinWidth, this.mThumbWidth * 2 + var5 + var6);
      var3 = Math.max(var4, var3);
      this.mSwitchWidth = var5;
      this.mSwitchHeight = var3;
      super.onMeasure(var1, var2);
      if (this.getMeasuredHeight() < var3) {
         this.setMeasuredDimension(this.getMeasuredWidthAndState(), var3);
      }
   }

   public void onPopulateAccessibilityEvent(AccessibilityEvent var1) {
      super.onPopulateAccessibilityEvent(var1);
      CharSequence var2;
      if (this.isChecked()) {
         var2 = this.mTextOn;
      } else {
         var2 = this.mTextOff;
      }

      if (var2 != null) {
         var1.getText().add(var2);
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      this.mVelocityTracker.addMovement(var1);
      int var5 = var1.getActionMasked();
      if (var5 != 0) {
         if (var5 != 1) {
            if (var5 == 2) {
               var5 = this.mTouchMode;
               if (var5 != 1) {
                  if (var5 == 2) {
                     float var4 = var1.getX();
                     var5 = this.getThumbScrollRange();
                     float var6 = var4 - this.mTouchX;
                     if (var5 != 0) {
                        var6 /= (float)var5;
                     } else if (var6 > 0.0F) {
                        var6 = 1.0F;
                     } else {
                        var6 = -1.0F;
                     }

                     float var10 = var6;
                     if (ViewUtils.isLayoutRtl(this)) {
                        var10 = -var6;
                     }

                     var6 = constrain(this.mThumbPosition + var10, 0.0F, 1.0F);
                     if (var6 != this.mThumbPosition) {
                        this.mTouchX = var4;
                        this.setThumbPosition(var6);
                     }

                     return true;
                  }
               } else {
                  float var9 = var1.getX();
                  float var11 = var1.getY();
                  if (Math.abs(var9 - this.mTouchX) > (float)this.mTouchSlop || Math.abs(var11 - this.mTouchY) > (float)this.mTouchSlop) {
                     this.mTouchMode = 2;
                     this.getParent().requestDisallowInterceptTouchEvent(true);
                     this.mTouchX = var9;
                     this.mTouchY = var11;
                     return true;
                  }
               }

               return super.onTouchEvent(var1);
            }

            if (var5 != 3) {
               return super.onTouchEvent(var1);
            }
         }

         if (this.mTouchMode == 2) {
            this.stopDrag(var1);
            super.onTouchEvent(var1);
            return true;
         }

         this.mTouchMode = 0;
         this.mVelocityTracker.clear();
      } else {
         float var3 = var1.getX();
         float var2 = var1.getY();
         if (this.isEnabled() && this.hitThumb(var3, var2)) {
            this.mTouchMode = 1;
            this.mTouchX = var3;
            this.mTouchY = var2;
         }
      }

      return super.onTouchEvent(var1);
   }

   public void setAllCaps(boolean var1) {
      super.setAllCaps(var1);
      this.getEmojiTextViewHelper().setAllCaps(var1);
   }

   public void setChecked(boolean var1) {
      super.setChecked(var1);
      var1 = this.isChecked();
      if (var1) {
         this.setOnStateDescriptionOnRAndAbove();
      } else {
         this.setOffStateDescriptionOnRAndAbove();
      }

      if (this.getWindowToken() != null && ViewCompat.isLaidOut(this)) {
         this.animateThumbToCheckedState(var1);
      } else {
         this.cancelPositionAnimator();
         float var2;
         if (var1) {
            var2 = 1.0F;
         } else {
            var2 = 0.0F;
         }

         this.setThumbPosition(var2);
      }
   }

   public void setCustomSelectionActionModeCallback(Callback var1) {
      super.setCustomSelectionActionModeCallback(TextViewCompat.wrapCustomSelectionActionModeCallback(this, var1));
   }

   @Override
   public void setEmojiCompatEnabled(boolean var1) {
      this.getEmojiTextViewHelper().setEnabled(var1);
      this.setTextOnInternal(this.mTextOn);
      this.setTextOffInternal(this.mTextOff);
      this.requestLayout();
   }

   public void setFilters(InputFilter[] var1) {
      super.setFilters(this.getEmojiTextViewHelper().getFilters(var1));
   }

   public void setShowText(boolean var1) {
      if (this.mShowText != var1) {
         this.mShowText = var1;
         this.requestLayout();
         if (var1) {
            this.setupEmojiCompatLoadCallback();
         }
      }
   }

   public void setSplitTrack(boolean var1) {
      this.mSplitTrack = var1;
      this.invalidate();
   }

   public void setSwitchMinWidth(int var1) {
      this.mSwitchMinWidth = var1;
      this.requestLayout();
   }

   public void setSwitchPadding(int var1) {
      this.mSwitchPadding = var1;
      this.requestLayout();
   }

   public void setSwitchTextAppearance(Context var1, int var2) {
      TintTypedArray var5 = TintTypedArray.obtainStyledAttributes(var1, var2, R.styleable.TextAppearance);
      ColorStateList var4 = var5.getColorStateList(R.styleable.TextAppearance_android_textColor);
      if (var4 != null) {
         this.mTextColors = var4;
      } else {
         this.mTextColors = this.getTextColors();
      }

      var2 = var5.getDimensionPixelSize(R.styleable.TextAppearance_android_textSize, 0);
      if (var2 != 0) {
         float var3 = (float)var2;
         if (var3 != this.mTextPaint.getTextSize()) {
            this.mTextPaint.setTextSize(var3);
            this.requestLayout();
         }
      }

      this.setSwitchTypefaceByIndex(var5.getInt(R.styleable.TextAppearance_android_typeface, -1), var5.getInt(R.styleable.TextAppearance_android_textStyle, -1));
      if (var5.getBoolean(R.styleable.TextAppearance_textAllCaps, false)) {
         this.mSwitchTransformationMethod = new AllCapsTransformationMethod(this.getContext());
      } else {
         this.mSwitchTransformationMethod = null;
      }

      this.setTextOnInternal(this.mTextOn);
      this.setTextOffInternal(this.mTextOff);
      var5.recycle();
   }

   public void setSwitchTypeface(Typeface var1) {
      if (this.mTextPaint.getTypeface() != null && !this.mTextPaint.getTypeface().equals(var1) || this.mTextPaint.getTypeface() == null && var1 != null) {
         this.mTextPaint.setTypeface(var1);
         this.requestLayout();
         this.invalidate();
      }
   }

   public void setSwitchTypeface(Typeface var1, int var2) {
      float var3 = 0.0F;
      boolean var5 = false;
      if (var2 > 0) {
         if (var1 == null) {
            var1 = Typeface.defaultFromStyle(var2);
         } else {
            var1 = Typeface.create(var1, var2);
         }

         this.setSwitchTypeface(var1);
         int var4;
         if (var1 != null) {
            var4 = var1.getStyle();
         } else {
            var4 = 0;
         }

         var2 = ~var4 & var2;
         TextPaint var7 = this.mTextPaint;
         if ((var2 & 1) != 0) {
            var5 = true;
         }

         var7.setFakeBoldText(var5);
         TextPaint var8 = this.mTextPaint;
         if ((var2 & 2) != 0) {
            var3 = -0.25F;
         }

         var8.setTextSkewX(var3);
      } else {
         this.mTextPaint.setFakeBoldText(false);
         this.mTextPaint.setTextSkewX(0.0F);
         this.setSwitchTypeface(var1);
      }
   }

   public void setTextOff(CharSequence var1) {
      this.setTextOffInternal(var1);
      this.requestLayout();
      if (!this.isChecked()) {
         this.setOffStateDescriptionOnRAndAbove();
      }
   }

   public void setTextOn(CharSequence var1) {
      this.setTextOnInternal(var1);
      this.requestLayout();
      if (this.isChecked()) {
         this.setOnStateDescriptionOnRAndAbove();
      }
   }

   public void setThumbDrawable(Drawable var1) {
      Drawable var2 = this.mThumbDrawable;
      if (var2 != null) {
         var2.setCallback(null);
      }

      this.mThumbDrawable = var1;
      if (var1 != null) {
         var1.setCallback(this);
      }

      this.requestLayout();
   }

   void setThumbPosition(float var1) {
      this.mThumbPosition = var1;
      this.invalidate();
   }

   public void setThumbResource(int var1) {
      this.setThumbDrawable(AppCompatResources.getDrawable(this.getContext(), var1));
   }

   public void setThumbTextPadding(int var1) {
      this.mThumbTextPadding = var1;
      this.requestLayout();
   }

   public void setThumbTintList(ColorStateList var1) {
      this.mThumbTintList = var1;
      this.mHasThumbTint = true;
      this.applyThumbTint();
   }

   public void setThumbTintMode(Mode var1) {
      this.mThumbTintMode = var1;
      this.mHasThumbTintMode = true;
      this.applyThumbTint();
   }

   public void setTrackDrawable(Drawable var1) {
      Drawable var2 = this.mTrackDrawable;
      if (var2 != null) {
         var2.setCallback(null);
      }

      this.mTrackDrawable = var1;
      if (var1 != null) {
         var1.setCallback(this);
      }

      this.requestLayout();
   }

   public void setTrackResource(int var1) {
      this.setTrackDrawable(AppCompatResources.getDrawable(this.getContext(), var1));
   }

   public void setTrackTintList(ColorStateList var1) {
      this.mTrackTintList = var1;
      this.mHasTrackTint = true;
      this.applyTrackTint();
   }

   public void setTrackTintMode(Mode var1) {
      this.mTrackTintMode = var1;
      this.mHasTrackTintMode = true;
      this.applyTrackTint();
   }

   public void toggle() {
      this.setChecked(this.isChecked() ^ true);
   }

   protected boolean verifyDrawable(Drawable var1) {
      boolean var2;
      if (!super.verifyDrawable(var1) && var1 != this.mThumbDrawable && var1 != this.mTrackDrawable) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   static class EmojiCompatInitCallback extends EmojiCompat.InitCallback {
      private final Reference<SwitchCompat> mOuterWeakRef;

      EmojiCompatInitCallback(SwitchCompat var1) {
         this.mOuterWeakRef = new WeakReference<>(var1);
      }

      @Override
      public void onFailed(Throwable var1) {
         SwitchCompat var2 = this.mOuterWeakRef.get();
         if (var2 != null) {
            var2.onEmojiCompatInitializedForSwitchText();
         }
      }

      @Override
      public void onInitialized() {
         SwitchCompat var1 = this.mOuterWeakRef.get();
         if (var1 != null) {
            var1.onEmojiCompatInitializedForSwitchText();
         }
      }
   }
}

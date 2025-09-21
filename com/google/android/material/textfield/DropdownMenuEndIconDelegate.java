package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.view.View.OnTouchListener;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.AutoCompleteTextView.OnDismissListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextWatcherAdapter;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

class DropdownMenuEndIconDelegate extends EndIconDelegate {
   private static final int ANIMATION_FADE_IN_DURATION = 67;
   private static final int ANIMATION_FADE_OUT_DURATION = 50;
   private static final boolean IS_LOLLIPOP;
   private final TextInputLayout.AccessibilityDelegate accessibilityDelegate;
   private AccessibilityManager accessibilityManager;
   private final TextInputLayout.OnEditTextAttachedListener dropdownMenuOnEditTextAttachedListener;
   private long dropdownPopupActivatedAt;
   private boolean dropdownPopupDirty;
   private final TextInputLayout.OnEndIconChangedListener endIconChangedListener;
   private final TextWatcher exposedDropdownEndIconTextWatcher = new TextWatcherAdapter(this) {
      final DropdownMenuEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      @Override
      public void afterTextChanged(Editable var1) {
         AutoCompleteTextView var2 = DropdownMenuEndIconDelegate.castAutoCompleteTextViewOrThrow(this.this$0.textInputLayout.getEditText());
         if (this.this$0.accessibilityManager.isTouchExplorationEnabled()
            && DropdownMenuEndIconDelegate.isEditable(var2)
            && !this.this$0.endIconView.hasFocus()) {
            var2.dismissDropDown();
         }

         var2.post(new Runnable(this, var2) {
            final <unrepresentable> this$1;
            final AutoCompleteTextView val$editText;

            {
               this.this$1 = var1;
               this.val$editText = var2;
            }

            @Override
            public void run() {
               boolean var1 = this.val$editText.isPopupShowing();
               this.this$1.this$0.setEndIconChecked(var1);
               this.this$1.this$0.dropdownPopupDirty = var1;
            }
         });
      }
   };
   private ValueAnimator fadeInAnim;
   private ValueAnimator fadeOutAnim;
   private StateListDrawable filledPopupBackground;
   private boolean isEndIconChecked;
   private final OnFocusChangeListener onFocusChangeListener = new OnFocusChangeListener(this) {
      final DropdownMenuEndIconDelegate this$0;

      {
         this.this$0 = var1;
      }

      public void onFocusChange(View var1, boolean var2) {
         this.this$0.textInputLayout.setEndIconActivated(var2);
         if (!var2) {
            this.this$0.setEndIconChecked(false);
            this.this$0.dropdownPopupDirty = false;
         }
      }
   };
   private MaterialShapeDrawable outlinedPopupBackground;

   static {
      boolean var0;
      if (VERSION.SDK_INT >= 21) {
         var0 = true;
      } else {
         var0 = false;
      }

      IS_LOLLIPOP = var0;
   }

   DropdownMenuEndIconDelegate(TextInputLayout var1, int var2) {
      super(var1, var2);
      this.accessibilityDelegate = new TextInputLayout.AccessibilityDelegate(this, this.textInputLayout) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
            super.onInitializeAccessibilityNodeInfo(var1, var2);
            if (!DropdownMenuEndIconDelegate.isEditable(this.this$0.textInputLayout.getEditText())) {
               var2.setClassName(Spinner.class.getName());
            }

            if (var2.isShowingHintText()) {
               var2.setHintText(null);
            }
         }

         public void onPopulateAccessibilityEvent(View var1, AccessibilityEvent var2) {
            super.onPopulateAccessibilityEvent(var1, var2);
            AutoCompleteTextView var3 = DropdownMenuEndIconDelegate.castAutoCompleteTextViewOrThrow(this.this$0.textInputLayout.getEditText());
            if (var2.getEventType() == 1
               && this.this$0.accessibilityManager.isTouchExplorationEnabled()
               && !DropdownMenuEndIconDelegate.isEditable(this.this$0.textInputLayout.getEditText())) {
               this.this$0.showHideDropdown(var3);
            }
         }
      };
      this.dropdownMenuOnEditTextAttachedListener = new TextInputLayout.OnEditTextAttachedListener(this) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onEditTextAttached(TextInputLayout var1) {
            AutoCompleteTextView var2 = DropdownMenuEndIconDelegate.castAutoCompleteTextViewOrThrow(var1.getEditText());
            this.this$0.setPopupBackground(var2);
            this.this$0.addRippleEffect(var2);
            this.this$0.setUpDropdownShowHideBehavior(var2);
            var2.setThreshold(0);
            var2.removeTextChangedListener(this.this$0.exposedDropdownEndIconTextWatcher);
            var2.addTextChangedListener(this.this$0.exposedDropdownEndIconTextWatcher);
            var1.setEndIconCheckable(true);
            var1.setErrorIconDrawable(null);
            if (!DropdownMenuEndIconDelegate.isEditable(var2)) {
               ViewCompat.setImportantForAccessibility(this.this$0.endIconView, 2);
            }

            var1.setTextInputAccessibilityDelegate(this.this$0.accessibilityDelegate);
            var1.setEndIconVisible(true);
         }
      };
      this.endIconChangedListener = new TextInputLayout.OnEndIconChangedListener(this) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onEndIconChanged(TextInputLayout var1, int var2) {
            AutoCompleteTextView var3 = (AutoCompleteTextView)var1.getEditText();
            if (var3 != null && var2 == 3) {
               var3.post(new Runnable(this, var3) {
                  final <unrepresentable> this$1;
                  final AutoCompleteTextView val$editText;

                  {
                     this.this$1 = var1;
                     this.val$editText = var2;
                  }

                  @Override
                  public void run() {
                     this.val$editText.removeTextChangedListener(this.this$1.this$0.exposedDropdownEndIconTextWatcher);
                  }
               });
               if (var3.getOnFocusChangeListener() == this.this$0.onFocusChangeListener) {
                  var3.setOnFocusChangeListener(null);
               }

               var3.setOnTouchListener(null);
               if (DropdownMenuEndIconDelegate.IS_LOLLIPOP) {
                  var3.setOnDismissListener(null);
               }
            }
         }
      };
      this.dropdownPopupDirty = false;
      this.isEndIconChecked = false;
      this.dropdownPopupActivatedAt = Long.MAX_VALUE;
   }

   private void addRippleEffect(AutoCompleteTextView var1) {
      if (!isEditable(var1)) {
         int var3 = this.textInputLayout.getBoxBackgroundMode();
         MaterialShapeDrawable var4 = this.textInputLayout.getBoxBackground();
         int var2 = MaterialColors.getColor(var1, R.attr.colorControlHighlight);
         int[][] var5 = new int[][]{{16842919}, new int[0]};
         if (var3 == 2) {
            this.addRippleEffectOnOutlinedLayout(var1, var2, var5, var4);
         } else if (var3 == 1) {
            this.addRippleEffectOnFilledLayout(var1, var2, var5, var4);
         }
      }
   }

   private void addRippleEffectOnFilledLayout(AutoCompleteTextView var1, int var2, int[][] var3, MaterialShapeDrawable var4) {
      int var5 = this.textInputLayout.getBoxBackgroundColor();
      var2 = MaterialColors.layer(var2, var5, 0.1F);
      int[] var9 = new int[]{var2, var5};
      if (IS_LOLLIPOP) {
         ViewCompat.setBackground(var1, new RippleDrawable(new ColorStateList(var3, var9), var4, var4));
      } else {
         MaterialShapeDrawable var8 = new MaterialShapeDrawable(var4.getShapeAppearanceModel());
         var8.setFillColor(new ColorStateList(var3, var9));
         LayerDrawable var12 = new LayerDrawable(new Drawable[]{var4, var8});
         int var6 = ViewCompat.getPaddingStart(var1);
         var2 = var1.getPaddingTop();
         var5 = ViewCompat.getPaddingEnd(var1);
         int var7 = var1.getPaddingBottom();
         ViewCompat.setBackground(var1, var12);
         ViewCompat.setPaddingRelative(var1, var6, var2, var5, var7);
      }
   }

   private void addRippleEffectOnOutlinedLayout(AutoCompleteTextView var1, int var2, int[][] var3, MaterialShapeDrawable var4) {
      int var5 = MaterialColors.getColor(var1, R.attr.colorSurface);
      MaterialShapeDrawable var6 = new MaterialShapeDrawable(var4.getShapeAppearanceModel());
      var2 = MaterialColors.layer(var2, var5, 0.1F);
      var6.setFillColor(new ColorStateList(var3, new int[]{var2, 0}));
      LayerDrawable var10;
      if (IS_LOLLIPOP) {
         var6.setTint(var5);
         ColorStateList var7 = new ColorStateList(var3, new int[]{var2, var5});
         MaterialShapeDrawable var9 = new MaterialShapeDrawable(var4.getShapeAppearanceModel());
         var9.setTint(-1);
         var10 = new LayerDrawable(new Drawable[]{new RippleDrawable(var7, var6, var9), var4});
      } else {
         var10 = new LayerDrawable(new Drawable[]{var6, var4});
      }

      ViewCompat.setBackground(var1, var10);
   }

   private static AutoCompleteTextView castAutoCompleteTextViewOrThrow(EditText var0) {
      if (var0 instanceof AutoCompleteTextView) {
         return (AutoCompleteTextView)var0;
      } else {
         throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
      }
   }

   private ValueAnimator getAlphaAnimator(int var1, float... var2) {
      ValueAnimator var3 = ValueAnimator.ofFloat(var2);
      var3.setInterpolator(AnimationUtils.LINEAR_INTERPOLATOR);
      var3.setDuration((long)var1);
      var3.addUpdateListener(new AnimatorUpdateListener(this) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            float var2 = (Float)var1.getAnimatedValue();
            this.this$0.endIconView.setAlpha(var2);
         }
      });
      return var3;
   }

   private MaterialShapeDrawable getPopUpMaterialShapeDrawable(float var1, float var2, float var3, int var4) {
      ShapeAppearanceModel var6 = ShapeAppearanceModel.builder()
         .setTopLeftCornerSize(var1)
         .setTopRightCornerSize(var1)
         .setBottomLeftCornerSize(var2)
         .setBottomRightCornerSize(var2)
         .build();
      MaterialShapeDrawable var5 = MaterialShapeDrawable.createWithElevationOverlay(this.context, var3);
      var5.setShapeAppearanceModel(var6);
      var5.setPadding(0, var4, 0, var4);
      return var5;
   }

   private void initAnimators() {
      this.fadeInAnim = this.getAlphaAnimator(67, 0.0F, 1.0F);
      ValueAnimator var1 = this.getAlphaAnimator(50, 1.0F, 0.0F);
      this.fadeOutAnim = var1;
      var1.addListener(new AnimatorListenerAdapter(this) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationEnd(Animator var1) {
            this.this$0.endIconView.setChecked(this.this$0.isEndIconChecked);
            this.this$0.fadeInAnim.start();
         }
      });
   }

   private boolean isDropdownPopupActive() {
      long var2 = System.currentTimeMillis() - this.dropdownPopupActivatedAt;
      boolean var1;
      if (var2 >= 0L && var2 <= 300L) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isEditable(EditText var0) {
      boolean var1;
      if (var0.getKeyListener() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void setEndIconChecked(boolean var1) {
      if (this.isEndIconChecked != var1) {
         this.isEndIconChecked = var1;
         this.fadeInAnim.cancel();
         this.fadeOutAnim.start();
      }
   }

   private void setPopupBackground(AutoCompleteTextView var1) {
      if (IS_LOLLIPOP) {
         int var2 = this.textInputLayout.getBoxBackgroundMode();
         if (var2 == 2) {
            var1.setDropDownBackgroundDrawable(this.outlinedPopupBackground);
         } else if (var2 == 1) {
            var1.setDropDownBackgroundDrawable(this.filledPopupBackground);
         }
      }
   }

   private void setUpDropdownShowHideBehavior(AutoCompleteTextView var1) {
      var1.setOnTouchListener(new OnTouchListener(this, var1) {
         final DropdownMenuEndIconDelegate this$0;
         final AutoCompleteTextView val$editText;

         {
            this.this$0 = var1;
            this.val$editText = var2;
         }

         public boolean onTouch(View var1, MotionEvent var2) {
            if (var2.getAction() == 1) {
               if (this.this$0.isDropdownPopupActive()) {
                  this.this$0.dropdownPopupDirty = false;
               }

               this.this$0.showHideDropdown(this.val$editText);
            }

            return false;
         }
      });
      var1.setOnFocusChangeListener(this.onFocusChangeListener);
      if (IS_LOLLIPOP) {
         var1.setOnDismissListener(new OnDismissListener(this) {
            final DropdownMenuEndIconDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onDismiss() {
               this.this$0.dropdownPopupDirty = true;
               this.this$0.dropdownPopupActivatedAt = System.currentTimeMillis();
               this.this$0.setEndIconChecked(false);
            }
         });
      }
   }

   private void showHideDropdown(AutoCompleteTextView var1) {
      if (var1 != null) {
         if (this.isDropdownPopupActive()) {
            this.dropdownPopupDirty = false;
         }

         if (!this.dropdownPopupDirty) {
            if (IS_LOLLIPOP) {
               this.setEndIconChecked(this.isEndIconChecked ^ true);
            } else {
               this.isEndIconChecked ^= true;
               this.endIconView.toggle();
            }

            if (this.isEndIconChecked) {
               var1.requestFocus();
               var1.showDropDown();
            } else {
               var1.dismissDropDown();
            }
         } else {
            this.dropdownPopupDirty = false;
         }
      }
   }

   @Override
   void initialize() {
      float var2 = (float)this.context.getResources().getDimensionPixelOffset(R.dimen.mtrl_shape_corner_size_small_component);
      float var1 = (float)this.context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_elevation);
      int var3 = this.context.getResources().getDimensionPixelOffset(R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
      MaterialShapeDrawable var5 = this.getPopUpMaterialShapeDrawable(var2, var2, var1, var3);
      MaterialShapeDrawable var4 = this.getPopUpMaterialShapeDrawable(0.0F, var2, var1, var3);
      this.outlinedPopupBackground = var5;
      StateListDrawable var6 = new StateListDrawable();
      this.filledPopupBackground = var6;
      var6.addState(new int[]{16842922}, var5);
      this.filledPopupBackground.addState(new int[0], var4);
      if (this.customEndIcon == 0) {
         if (IS_LOLLIPOP) {
            var3 = R.drawable.mtrl_dropdown_arrow;
         } else {
            var3 = R.drawable.mtrl_ic_arrow_drop_down;
         }
      } else {
         var3 = this.customEndIcon;
      }

      this.textInputLayout.setEndIconDrawable(var3);
      this.textInputLayout.setEndIconContentDescription(this.textInputLayout.getResources().getText(R.string.exposed_dropdown_menu_content_description));
      this.textInputLayout.setEndIconOnClickListener(new OnClickListener(this) {
         final DropdownMenuEndIconDelegate this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            AutoCompleteTextView var2 = (AutoCompleteTextView)this.this$0.textInputLayout.getEditText();
            this.this$0.showHideDropdown(var2);
         }
      });
      this.textInputLayout.addOnEditTextAttachedListener(this.dropdownMenuOnEditTextAttachedListener);
      this.textInputLayout.addOnEndIconChangedListener(this.endIconChangedListener);
      this.initAnimators();
      this.accessibilityManager = (AccessibilityManager)this.context.getSystemService("accessibility");
   }

   @Override
   boolean isBoxBackgroundModeSupported(int var1) {
      boolean var2;
      if (var1 != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   boolean shouldTintIconOnError() {
      return true;
   }
}

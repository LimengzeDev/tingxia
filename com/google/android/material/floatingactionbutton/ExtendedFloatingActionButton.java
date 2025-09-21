package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.animation.Animator.AnimatorListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior;
import androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.util.Iterator;
import java.util.List;

public class ExtendedFloatingActionButton extends MaterialButton implements AttachedBehavior {
   private static final int ANIM_STATE_HIDING = 1;
   private static final int ANIM_STATE_NONE = 0;
   private static final int ANIM_STATE_SHOWING = 2;
   private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
   static final Property<View, Float> HEIGHT = new Property<View, Float>(Float.class, "height") {
      public Float get(View var1) {
         return (float)var1.getLayoutParams().height;
      }

      public void set(View var1, Float var2) {
         var1.getLayoutParams().height = var2.intValue();
         var1.requestLayout();
      }
   };
   static final Property<View, Float> PADDING_END = new Property<View, Float>(Float.class, "paddingEnd") {
      public Float get(View var1) {
         return (float)ViewCompat.getPaddingEnd(var1);
      }

      public void set(View var1, Float var2) {
         ViewCompat.setPaddingRelative(var1, ViewCompat.getPaddingStart(var1), var1.getPaddingTop(), var2.intValue(), var1.getPaddingBottom());
      }
   };
   static final Property<View, Float> PADDING_START = new Property<View, Float>(Float.class, "paddingStart") {
      public Float get(View var1) {
         return (float)ViewCompat.getPaddingStart(var1);
      }

      public void set(View var1, Float var2) {
         ViewCompat.setPaddingRelative(var1, var2.intValue(), var1.getPaddingTop(), ViewCompat.getPaddingEnd(var1), var1.getPaddingBottom());
      }
   };
   static final Property<View, Float> WIDTH = new Property<View, Float>(Float.class, "width") {
      public Float get(View var1) {
         return (float)var1.getLayoutParams().width;
      }

      public void set(View var1, Float var2) {
         var1.getLayoutParams().width = var2.intValue();
         var1.requestLayout();
      }
   };
   private int animState;
   private boolean animateShowBeforeLayout;
   private final Behavior<ExtendedFloatingActionButton> behavior;
   private final AnimatorTracker changeVisibilityTracker;
   private final int collapsedSize;
   private final MotionStrategy extendStrategy;
   private int extendedPaddingEnd;
   private int extendedPaddingStart;
   private final MotionStrategy hideStrategy;
   private boolean isExtended;
   private boolean isTransforming;
   protected ColorStateList originalTextCsl;
   private final MotionStrategy showStrategy;
   private final MotionStrategy shrinkStrategy;

   public ExtendedFloatingActionButton(Context var1) {
      this(var1, null);
   }

   public ExtendedFloatingActionButton(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.extendedFloatingActionButtonStyle);
   }

   public ExtendedFloatingActionButton(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      this.animState = 0;
      AnimatorTracker var5 = new AnimatorTracker();
      this.changeVisibilityTracker = var5;
      ExtendedFloatingActionButton.ShowStrategy var14 = new ExtendedFloatingActionButton.ShowStrategy(this, var5);
      this.showStrategy = var14;
      ExtendedFloatingActionButton.HideStrategy var10 = new ExtendedFloatingActionButton.HideStrategy(this, var5);
      this.hideStrategy = var10;
      this.isExtended = true;
      this.isTransforming = false;
      this.animateShowBeforeLayout = false;
      Context var8 = this.getContext();
      this.behavior = new ExtendedFloatingActionButton.ExtendedFloatingActionButtonBehavior<>(var8, var2);
      TypedArray var11 = ThemeEnforcement.obtainStyledAttributes(var8, var2, R.styleable.ExtendedFloatingActionButton, var3, var4);
      MotionSpec var15 = MotionSpec.createFromAttribute(var8, var11, R.styleable.ExtendedFloatingActionButton_showMotionSpec);
      MotionSpec var9 = MotionSpec.createFromAttribute(var8, var11, R.styleable.ExtendedFloatingActionButton_hideMotionSpec);
      MotionSpec var6 = MotionSpec.createFromAttribute(var8, var11, R.styleable.ExtendedFloatingActionButton_extendMotionSpec);
      MotionSpec var12 = MotionSpec.createFromAttribute(var8, var11, R.styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
      this.collapsedSize = var11.getDimensionPixelSize(R.styleable.ExtendedFloatingActionButton_collapsedSize, -1);
      this.extendedPaddingStart = ViewCompat.getPaddingStart(this);
      this.extendedPaddingEnd = ViewCompat.getPaddingEnd(this);
      AnimatorTracker var13 = new AnimatorTracker();
      ExtendedFloatingActionButton.ChangeSizeStrategy var7 = new ExtendedFloatingActionButton.ChangeSizeStrategy(
         this, var13, new ExtendedFloatingActionButton.Size(this) {
            final ExtendedFloatingActionButton this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public int getHeight() {
               return this.this$0.getMeasuredHeight();
            }

            @Override
            public LayoutParams getLayoutParams() {
               return new LayoutParams(-2, -2);
            }

            @Override
            public int getPaddingEnd() {
               return this.this$0.extendedPaddingEnd;
            }

            @Override
            public int getPaddingStart() {
               return this.this$0.extendedPaddingStart;
            }

            @Override
            public int getWidth() {
               return this.this$0.getMeasuredWidth()
                  - this.this$0.getCollapsedPadding() * 2
                  + this.this$0.extendedPaddingStart
                  + this.this$0.extendedPaddingEnd;
            }
         }, true
      );
      this.extendStrategy = var7;
      ExtendedFloatingActionButton.ChangeSizeStrategy var16 = new ExtendedFloatingActionButton.ChangeSizeStrategy(
         this, var13, new ExtendedFloatingActionButton.Size(this) {
            final ExtendedFloatingActionButton this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public int getHeight() {
               return this.this$0.getCollapsedSize();
            }

            @Override
            public LayoutParams getLayoutParams() {
               return new LayoutParams(this.getWidth(), this.getHeight());
            }

            @Override
            public int getPaddingEnd() {
               return this.this$0.getCollapsedPadding();
            }

            @Override
            public int getPaddingStart() {
               return this.this$0.getCollapsedPadding();
            }

            @Override
            public int getWidth() {
               return this.this$0.getCollapsedSize();
            }
         }, false
      );
      this.shrinkStrategy = var16;
      var14.setMotionSpec(var15);
      var10.setMotionSpec(var9);
      var7.setMotionSpec(var6);
      var16.setMotionSpec(var12);
      var11.recycle();
      this.setShapeAppearanceModel(ShapeAppearanceModel.builder(var8, var2, var3, var4, ShapeAppearanceModel.PILL).build());
      this.saveOriginalTextCsl();
   }

   private boolean isOrWillBeHidden() {
      int var1 = this.getVisibility();
      boolean var3 = false;
      boolean var2 = false;
      if (var1 == 0) {
         if (this.animState == 1) {
            var2 = true;
         }

         return var2;
      } else {
         var2 = var3;
         if (this.animState != 2) {
            var2 = true;
         }

         return var2;
      }
   }

   private boolean isOrWillBeShown() {
      int var1 = this.getVisibility();
      boolean var2 = false;
      boolean var3 = false;
      if (var1 != 0) {
         var2 = var3;
         if (this.animState == 2) {
            var2 = true;
         }

         return var2;
      } else {
         if (this.animState != 1) {
            var2 = true;
         }

         return var2;
      }
   }

   private void performMotion(MotionStrategy var1, ExtendedFloatingActionButton.OnChangedCallback var2) {
      if (!var1.shouldCancel()) {
         if (!this.shouldAnimateVisibilityChange()) {
            var1.performNow();
            var1.onChange(var2);
         } else {
            this.measure(0, 0);
            AnimatorSet var3 = var1.createAnimator();
            var3.addListener(new AnimatorListenerAdapter(this, var1, var2) {
               private boolean cancelled;
               final ExtendedFloatingActionButton this$0;
               final ExtendedFloatingActionButton.OnChangedCallback val$callback;
               final MotionStrategy val$strategy;

               {
                  this.this$0 = var1;
                  this.val$strategy = var2;
                  this.val$callback = var3;
               }

               public void onAnimationCancel(Animator var1) {
                  this.cancelled = true;
                  this.val$strategy.onAnimationCancel();
               }

               public void onAnimationEnd(Animator var1) {
                  this.val$strategy.onAnimationEnd();
                  if (!this.cancelled) {
                     this.val$strategy.onChange(this.val$callback);
                  }
               }

               public void onAnimationStart(Animator var1) {
                  this.val$strategy.onAnimationStart(var1);
                  this.cancelled = false;
               }
            });
            Iterator var4 = var1.getListeners().iterator();

            while (var4.hasNext()) {
               var3.addListener((AnimatorListener)var4.next());
            }

            var3.start();
         }
      }
   }

   private void saveOriginalTextCsl() {
      this.originalTextCsl = this.getTextColors();
   }

   private boolean shouldAnimateVisibilityChange() {
      boolean var1;
      if ((ViewCompat.isLaidOut(this) || !this.isOrWillBeShown() && this.animateShowBeforeLayout) && !this.isInEditMode()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void addOnExtendAnimationListener(AnimatorListener var1) {
      this.extendStrategy.addAnimationListener(var1);
   }

   public void addOnHideAnimationListener(AnimatorListener var1) {
      this.hideStrategy.addAnimationListener(var1);
   }

   public void addOnShowAnimationListener(AnimatorListener var1) {
      this.showStrategy.addAnimationListener(var1);
   }

   public void addOnShrinkAnimationListener(AnimatorListener var1) {
      this.shrinkStrategy.addAnimationListener(var1);
   }

   public void extend() {
      this.performMotion(this.extendStrategy, null);
   }

   public void extend(ExtendedFloatingActionButton.OnChangedCallback var1) {
      this.performMotion(this.extendStrategy, var1);
   }

   public Behavior<ExtendedFloatingActionButton> getBehavior() {
      return this.behavior;
   }

   int getCollapsedPadding() {
      return (this.getCollapsedSize() - this.getIconSize()) / 2;
   }

   int getCollapsedSize() {
      int var2 = this.collapsedSize;
      int var1 = var2;
      if (var2 < 0) {
         var1 = Math.min(ViewCompat.getPaddingStart(this), ViewCompat.getPaddingEnd(this)) * 2 + this.getIconSize();
      }

      return var1;
   }

   public MotionSpec getExtendMotionSpec() {
      return this.extendStrategy.getMotionSpec();
   }

   public MotionSpec getHideMotionSpec() {
      return this.hideStrategy.getMotionSpec();
   }

   public MotionSpec getShowMotionSpec() {
      return this.showStrategy.getMotionSpec();
   }

   public MotionSpec getShrinkMotionSpec() {
      return this.shrinkStrategy.getMotionSpec();
   }

   public void hide() {
      this.performMotion(this.hideStrategy, null);
   }

   public void hide(ExtendedFloatingActionButton.OnChangedCallback var1) {
      this.performMotion(this.hideStrategy, var1);
   }

   public final boolean isExtended() {
      return this.isExtended;
   }

   @Override
   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.isExtended && TextUtils.isEmpty(this.getText()) && this.getIcon() != null) {
         this.isExtended = false;
         this.shrinkStrategy.performNow();
      }
   }

   public void removeOnExtendAnimationListener(AnimatorListener var1) {
      this.extendStrategy.removeAnimationListener(var1);
   }

   public void removeOnHideAnimationListener(AnimatorListener var1) {
      this.hideStrategy.removeAnimationListener(var1);
   }

   public void removeOnShowAnimationListener(AnimatorListener var1) {
      this.showStrategy.removeAnimationListener(var1);
   }

   public void removeOnShrinkAnimationListener(AnimatorListener var1) {
      this.shrinkStrategy.removeAnimationListener(var1);
   }

   public void setAnimateShowBeforeLayout(boolean var1) {
      this.animateShowBeforeLayout = var1;
   }

   public void setExtendMotionSpec(MotionSpec var1) {
      this.extendStrategy.setMotionSpec(var1);
   }

   public void setExtendMotionSpecResource(int var1) {
      this.setExtendMotionSpec(MotionSpec.createFromResource(this.getContext(), var1));
   }

   public void setExtended(boolean var1) {
      if (this.isExtended != var1) {
         MotionStrategy var2;
         if (var1) {
            var2 = this.extendStrategy;
         } else {
            var2 = this.shrinkStrategy;
         }

         if (!var2.shouldCancel()) {
            var2.performNow();
         }
      }
   }

   public void setHideMotionSpec(MotionSpec var1) {
      this.hideStrategy.setMotionSpec(var1);
   }

   public void setHideMotionSpecResource(int var1) {
      this.setHideMotionSpec(MotionSpec.createFromResource(this.getContext(), var1));
   }

   public void setPadding(int var1, int var2, int var3, int var4) {
      super.setPadding(var1, var2, var3, var4);
      if (this.isExtended && !this.isTransforming) {
         this.extendedPaddingStart = ViewCompat.getPaddingStart(this);
         this.extendedPaddingEnd = ViewCompat.getPaddingEnd(this);
      }
   }

   public void setPaddingRelative(int var1, int var2, int var3, int var4) {
      super.setPaddingRelative(var1, var2, var3, var4);
      if (this.isExtended && !this.isTransforming) {
         this.extendedPaddingStart = var1;
         this.extendedPaddingEnd = var3;
      }
   }

   public void setShowMotionSpec(MotionSpec var1) {
      this.showStrategy.setMotionSpec(var1);
   }

   public void setShowMotionSpecResource(int var1) {
      this.setShowMotionSpec(MotionSpec.createFromResource(this.getContext(), var1));
   }

   public void setShrinkMotionSpec(MotionSpec var1) {
      this.shrinkStrategy.setMotionSpec(var1);
   }

   public void setShrinkMotionSpecResource(int var1) {
      this.setShrinkMotionSpec(MotionSpec.createFromResource(this.getContext(), var1));
   }

   public void setTextColor(int var1) {
      super.setTextColor(var1);
      this.saveOriginalTextCsl();
   }

   public void setTextColor(ColorStateList var1) {
      super.setTextColor(var1);
      this.saveOriginalTextCsl();
   }

   public void show() {
      this.performMotion(this.showStrategy, null);
   }

   public void show(ExtendedFloatingActionButton.OnChangedCallback var1) {
      this.performMotion(this.showStrategy, var1);
   }

   public void shrink() {
      this.performMotion(this.shrinkStrategy, null);
   }

   public void shrink(ExtendedFloatingActionButton.OnChangedCallback var1) {
      this.performMotion(this.shrinkStrategy, var1);
   }

   protected void silentlyUpdateTextColor(ColorStateList var1) {
      super.setTextColor(var1);
   }

   class ChangeSizeStrategy extends BaseMotionStrategy {
      private final boolean extending;
      private final ExtendedFloatingActionButton.Size size;
      final ExtendedFloatingActionButton this$0;

      ChangeSizeStrategy(ExtendedFloatingActionButton var1, AnimatorTracker var2, ExtendedFloatingActionButton.Size var3, boolean var4) {
         super(var1, var2);
         this.this$0 = var1;
         this.size = var3;
         this.extending = var4;
      }

      @Override
      public AnimatorSet createAnimator() {
         MotionSpec var4 = this.getCurrentMotionSpec();
         if (var4.hasPropertyValues("width")) {
            PropertyValuesHolder[] var5 = var4.getPropertyValues("width");
            var5[0].setFloatValues(new float[]{(float)this.this$0.getWidth(), (float)this.size.getWidth()});
            var4.setPropertyValues("width", var5);
         }

         if (var4.hasPropertyValues("height")) {
            PropertyValuesHolder[] var6 = var4.getPropertyValues("height");
            var6[0].setFloatValues(new float[]{(float)this.this$0.getHeight(), (float)this.size.getHeight()});
            var4.setPropertyValues("height", var6);
         }

         if (var4.hasPropertyValues("paddingStart")) {
            PropertyValuesHolder[] var7 = var4.getPropertyValues("paddingStart");
            var7[0].setFloatValues(new float[]{(float)ViewCompat.getPaddingStart(this.this$0), (float)this.size.getPaddingStart()});
            var4.setPropertyValues("paddingStart", var7);
         }

         if (var4.hasPropertyValues("paddingEnd")) {
            PropertyValuesHolder[] var8 = var4.getPropertyValues("paddingEnd");
            var8[0].setFloatValues(new float[]{(float)ViewCompat.getPaddingEnd(this.this$0), (float)this.size.getPaddingEnd()});
            var4.setPropertyValues("paddingEnd", var8);
         }

         if (var4.hasPropertyValues("labelOpacity")) {
            PropertyValuesHolder[] var9 = var4.getPropertyValues("labelOpacity");
            boolean var3 = this.extending;
            float var2 = 0.0F;
            float var1;
            if (var3) {
               var1 = 0.0F;
            } else {
               var1 = 1.0F;
            }

            if (var3) {
               var2 = 1.0F;
            }

            var9[0].setFloatValues(new float[]{var1, var2});
            var4.setPropertyValues("labelOpacity", var9);
         }

         return super.createAnimator(var4);
      }

      @Override
      public int getDefaultMotionSpecResource() {
         int var1;
         if (this.extending) {
            var1 = R.animator.mtrl_extended_fab_change_size_expand_motion_spec;
         } else {
            var1 = R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
         }

         return var1;
      }

      @Override
      public void onAnimationEnd() {
         super.onAnimationEnd();
         this.this$0.isTransforming = false;
         this.this$0.setHorizontallyScrolling(false);
         LayoutParams var1 = this.this$0.getLayoutParams();
         if (var1 != null) {
            var1.width = this.size.getLayoutParams().width;
            var1.height = this.size.getLayoutParams().height;
         }
      }

      @Override
      public void onAnimationStart(Animator var1) {
         super.onAnimationStart(var1);
         this.this$0.isExtended = this.extending;
         this.this$0.isTransforming = true;
         this.this$0.setHorizontallyScrolling(true);
      }

      @Override
      public void onChange(ExtendedFloatingActionButton.OnChangedCallback var1) {
         if (var1 != null) {
            if (this.extending) {
               var1.onExtended(this.this$0);
            } else {
               var1.onShrunken(this.this$0);
            }
         }
      }

      @Override
      public void performNow() {
         this.this$0.isExtended = this.extending;
         LayoutParams var1 = this.this$0.getLayoutParams();
         if (var1 != null) {
            var1.width = this.size.getLayoutParams().width;
            var1.height = this.size.getLayoutParams().height;
            ViewCompat.setPaddingRelative(
               this.this$0, this.size.getPaddingStart(), this.this$0.getPaddingTop(), this.size.getPaddingEnd(), this.this$0.getPaddingBottom()
            );
            this.this$0.requestLayout();
         }
      }

      @Override
      public boolean shouldCancel() {
         boolean var1;
         if (this.extending != this.this$0.isExtended && this.this$0.getIcon() != null && !TextUtils.isEmpty(this.this$0.getText())) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }
   }

   protected static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends Behavior<T> {
      private static final boolean AUTO_HIDE_DEFAULT = false;
      private static final boolean AUTO_SHRINK_DEFAULT = true;
      private boolean autoHideEnabled;
      private boolean autoShrinkEnabled;
      private ExtendedFloatingActionButton.OnChangedCallback internalAutoHideCallback;
      private ExtendedFloatingActionButton.OnChangedCallback internalAutoShrinkCallback;
      private Rect tmpRect;

      public ExtendedFloatingActionButtonBehavior() {
         this.autoHideEnabled = false;
         this.autoShrinkEnabled = true;
      }

      public ExtendedFloatingActionButtonBehavior(Context var1, AttributeSet var2) {
         super(var1, var2);
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.ExtendedFloatingActionButton_Behavior_Layout);
         this.autoHideEnabled = var3.getBoolean(R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
         this.autoShrinkEnabled = var3.getBoolean(R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
         var3.recycle();
      }

      private static boolean isBottomSheet(View var0) {
         LayoutParams var1 = var0.getLayoutParams();
         return var1 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams
            ? ((androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams)var1).getBehavior() instanceof BottomSheetBehavior
            : false;
      }

      private boolean shouldUpdateVisibility(View var1, ExtendedFloatingActionButton var2) {
         androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams var3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams)var2.getLayoutParams();
         return !this.autoHideEnabled && !this.autoShrinkEnabled ? false : var3.getAnchorId() == var1.getId();
      }

      private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout var1, AppBarLayout var2, ExtendedFloatingActionButton var3) {
         if (!this.shouldUpdateVisibility(var2, var3)) {
            return false;
         } else {
            if (this.tmpRect == null) {
               this.tmpRect = new Rect();
            }

            Rect var4 = this.tmpRect;
            DescendantOffsetUtils.getDescendantRect(var1, var2, var4);
            if (var4.bottom <= var2.getMinimumHeightForVisibleOverlappingContent()) {
               this.shrinkOrHide(var3);
            } else {
               this.extendOrShow(var3);
            }

            return true;
         }
      }

      private boolean updateFabVisibilityForBottomSheet(View var1, ExtendedFloatingActionButton var2) {
         if (!this.shouldUpdateVisibility(var1, var2)) {
            return false;
         } else {
            androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams var3 = (androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams)var2.getLayoutParams();
            if (var1.getTop() < var2.getHeight() / 2 + var3.topMargin) {
               this.shrinkOrHide(var2);
            } else {
               this.extendOrShow(var2);
            }

            return true;
         }
      }

      protected void extendOrShow(ExtendedFloatingActionButton var1) {
         boolean var2 = this.autoShrinkEnabled;
         ExtendedFloatingActionButton.OnChangedCallback var3;
         if (var2) {
            var3 = this.internalAutoShrinkCallback;
         } else {
            var3 = this.internalAutoHideCallback;
         }

         MotionStrategy var4;
         if (var2) {
            var4 = var1.extendStrategy;
         } else {
            var4 = var1.showStrategy;
         }

         var1.performMotion(var4, var3);
      }

      public boolean getInsetDodgeRect(CoordinatorLayout var1, ExtendedFloatingActionButton var2, Rect var3) {
         return super.getInsetDodgeRect(var1, var2, var3);
      }

      public boolean isAutoHideEnabled() {
         return this.autoHideEnabled;
      }

      public boolean isAutoShrinkEnabled() {
         return this.autoShrinkEnabled;
      }

      public void onAttachedToLayoutParams(androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams var1) {
         if (var1.dodgeInsetEdges == 0) {
            var1.dodgeInsetEdges = 80;
         }
      }

      public boolean onDependentViewChanged(CoordinatorLayout var1, ExtendedFloatingActionButton var2, View var3) {
         if (var3 instanceof AppBarLayout) {
            this.updateFabVisibilityForAppBarLayout(var1, (AppBarLayout)var3, var2);
         } else if (isBottomSheet(var3)) {
            this.updateFabVisibilityForBottomSheet(var3, var2);
         }

         return false;
      }

      public boolean onLayoutChild(CoordinatorLayout var1, ExtendedFloatingActionButton var2, int var3) {
         List var6 = var1.getDependencies(var2);
         int var5 = var6.size();

         for (int var4 = 0; var4 < var5; var4++) {
            View var7 = (View)var6.get(var4);
            if (var7 instanceof AppBarLayout
               ? this.updateFabVisibilityForAppBarLayout(var1, (AppBarLayout)var7, var2)
               : isBottomSheet(var7) && this.updateFabVisibilityForBottomSheet(var7, var2)) {
               break;
            }
         }

         var1.onLayoutChild(var2, var3);
         return true;
      }

      public void setAutoHideEnabled(boolean var1) {
         this.autoHideEnabled = var1;
      }

      public void setAutoShrinkEnabled(boolean var1) {
         this.autoShrinkEnabled = var1;
      }

      void setInternalAutoHideCallback(ExtendedFloatingActionButton.OnChangedCallback var1) {
         this.internalAutoHideCallback = var1;
      }

      void setInternalAutoShrinkCallback(ExtendedFloatingActionButton.OnChangedCallback var1) {
         this.internalAutoShrinkCallback = var1;
      }

      protected void shrinkOrHide(ExtendedFloatingActionButton var1) {
         boolean var2 = this.autoShrinkEnabled;
         ExtendedFloatingActionButton.OnChangedCallback var3;
         if (var2) {
            var3 = this.internalAutoShrinkCallback;
         } else {
            var3 = this.internalAutoHideCallback;
         }

         MotionStrategy var4;
         if (var2) {
            var4 = var1.shrinkStrategy;
         } else {
            var4 = var1.hideStrategy;
         }

         var1.performMotion(var4, var3);
      }
   }

   class HideStrategy extends BaseMotionStrategy {
      private boolean isCancelled;
      final ExtendedFloatingActionButton this$0;

      public HideStrategy(ExtendedFloatingActionButton var1, AnimatorTracker var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @Override
      public int getDefaultMotionSpecResource() {
         return R.animator.mtrl_extended_fab_hide_motion_spec;
      }

      @Override
      public void onAnimationCancel() {
         super.onAnimationCancel();
         this.isCancelled = true;
      }

      @Override
      public void onAnimationEnd() {
         super.onAnimationEnd();
         this.this$0.animState = 0;
         if (!this.isCancelled) {
            this.this$0.setVisibility(8);
         }
      }

      @Override
      public void onAnimationStart(Animator var1) {
         super.onAnimationStart(var1);
         this.isCancelled = false;
         this.this$0.setVisibility(0);
         this.this$0.animState = 1;
      }

      @Override
      public void onChange(ExtendedFloatingActionButton.OnChangedCallback var1) {
         if (var1 != null) {
            var1.onHidden(this.this$0);
         }
      }

      @Override
      public void performNow() {
         this.this$0.setVisibility(8);
      }

      @Override
      public boolean shouldCancel() {
         return this.this$0.isOrWillBeHidden();
      }
   }

   public abstract static class OnChangedCallback {
      public void onExtended(ExtendedFloatingActionButton var1) {
      }

      public void onHidden(ExtendedFloatingActionButton var1) {
      }

      public void onShown(ExtendedFloatingActionButton var1) {
      }

      public void onShrunken(ExtendedFloatingActionButton var1) {
      }
   }

   class ShowStrategy extends BaseMotionStrategy {
      final ExtendedFloatingActionButton this$0;

      public ShowStrategy(ExtendedFloatingActionButton var1, AnimatorTracker var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @Override
      public int getDefaultMotionSpecResource() {
         return R.animator.mtrl_extended_fab_show_motion_spec;
      }

      @Override
      public void onAnimationEnd() {
         super.onAnimationEnd();
         this.this$0.animState = 0;
      }

      @Override
      public void onAnimationStart(Animator var1) {
         super.onAnimationStart(var1);
         this.this$0.setVisibility(0);
         this.this$0.animState = 2;
      }

      @Override
      public void onChange(ExtendedFloatingActionButton.OnChangedCallback var1) {
         if (var1 != null) {
            var1.onShown(this.this$0);
         }
      }

      @Override
      public void performNow() {
         this.this$0.setVisibility(0);
         this.this$0.setAlpha(1.0F);
         this.this$0.setScaleY(1.0F);
         this.this$0.setScaleX(1.0F);
      }

      @Override
      public boolean shouldCancel() {
         return this.this$0.isOrWillBeShown();
      }
   }

   interface Size {
      int getHeight();

      LayoutParams getLayoutParams();

      int getPaddingEnd();

      int getPaddingStart();

      int getWidth();
   }
}

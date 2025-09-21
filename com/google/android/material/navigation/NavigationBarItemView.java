package com.google.android.material.navigation;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnLayoutChangeListener;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView.ItemView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionItemInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.motion.MotionUtils;

public abstract class NavigationBarItemView extends FrameLayout implements ItemView {
   private static final NavigationBarItemView.ActiveIndicatorTransform ACTIVE_INDICATOR_LABELED_TRANSFORM = new NavigationBarItemView.ActiveIndicatorTransform();
   private static final NavigationBarItemView.ActiveIndicatorTransform ACTIVE_INDICATOR_UNLABELED_TRANSFORM = new NavigationBarItemView.ActiveIndicatorUnlabeledTransform(
      
   );
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int INVALID_ITEM_POSITION = -1;
   private ValueAnimator activeIndicatorAnimator;
   private int activeIndicatorDesiredHeight;
   private int activeIndicatorDesiredWidth;
   private boolean activeIndicatorEnabled;
   private int activeIndicatorMarginHorizontal;
   private float activeIndicatorProgress;
   private boolean activeIndicatorResizeable;
   private NavigationBarItemView.ActiveIndicatorTransform activeIndicatorTransform;
   private final View activeIndicatorView;
   private BadgeDrawable badgeDrawable;
   private final ImageView icon;
   private final FrameLayout iconContainer;
   private ColorStateList iconTint;
   private boolean initialized = false;
   private boolean isShifting;
   private MenuItemImpl itemData;
   private int itemPaddingBottom;
   private int itemPaddingTop;
   private int itemPosition = -1;
   private final ViewGroup labelGroup;
   private int labelVisibilityMode;
   private final TextView largeLabel;
   private Drawable originalIconDrawable;
   private float scaleDownFactor;
   private float scaleUpFactor;
   private float shiftAmount;
   private final TextView smallLabel;
   private Drawable wrappedIconDrawable;

   public NavigationBarItemView(Context var1) {
      super(var1);
      this.activeIndicatorTransform = ACTIVE_INDICATOR_LABELED_TRANSFORM;
      this.activeIndicatorProgress = 0.0F;
      this.activeIndicatorEnabled = false;
      this.activeIndicatorDesiredWidth = 0;
      this.activeIndicatorDesiredHeight = 0;
      this.activeIndicatorResizeable = false;
      this.activeIndicatorMarginHorizontal = 0;
      LayoutInflater.from(var1).inflate(this.getItemLayoutResId(), this, true);
      this.iconContainer = (FrameLayout)this.findViewById(R.id.navigation_bar_item_icon_container);
      this.activeIndicatorView = this.findViewById(R.id.navigation_bar_item_active_indicator_view);
      ImageView var3 = (ImageView)this.findViewById(R.id.navigation_bar_item_icon_view);
      this.icon = var3;
      ViewGroup var5 = (ViewGroup)this.findViewById(R.id.navigation_bar_item_labels_group);
      this.labelGroup = var5;
      TextView var4 = (TextView)this.findViewById(R.id.navigation_bar_item_small_label_view);
      this.smallLabel = var4;
      TextView var2 = (TextView)this.findViewById(R.id.navigation_bar_item_large_label_view);
      this.largeLabel = var2;
      this.setBackgroundResource(this.getItemBackgroundResId());
      this.itemPaddingTop = this.getResources().getDimensionPixelSize(this.getItemDefaultMarginResId());
      this.itemPaddingBottom = var5.getPaddingBottom();
      ViewCompat.setImportantForAccessibility(var4, 2);
      ViewCompat.setImportantForAccessibility(var2, 2);
      this.setFocusable(true);
      this.calculateTextScaleFactors(var4.getTextSize(), var2.getTextSize());
      if (var3 != null) {
         var3.addOnLayoutChangeListener(new OnLayoutChangeListener(this) {
            final NavigationBarItemView this$0;

            {
               this.this$0 = var1;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               if (this.this$0.icon.getVisibility() == 0) {
                  NavigationBarItemView var10 = this.this$0;
                  var10.tryUpdateBadgeBounds(var10.icon);
               }
            }
         });
      }
   }

   private void calculateTextScaleFactors(float var1, float var2) {
      this.shiftAmount = var1 - var2;
      this.scaleUpFactor = var2 * 1.0F / var1;
      this.scaleDownFactor = var1 * 1.0F / var2;
   }

   private FrameLayout getCustomParentForBadge(View var1) {
      ImageView var4 = this.icon;
      Object var3 = null;
      FrameLayout var2 = (FrameLayout)var3;
      if (var1 == var4) {
         var2 = (FrameLayout)var3;
         if (BadgeUtils.USE_COMPAT_PARENT) {
            var2 = (FrameLayout)this.icon.getParent();
         }
      }

      return var2;
   }

   private View getIconOrContainer() {
      Object var1 = this.iconContainer;
      if (var1 == null) {
         var1 = this.icon;
      }

      return (View)var1;
   }

   private int getItemVisiblePosition() {
      ViewGroup var6 = (ViewGroup)this.getParent();
      int var4 = var6.indexOfChild(this);
      int var1 = 0;
      int var2 = 0;

      while (var1 < var4) {
         View var5 = var6.getChildAt(var1);
         int var3 = var2;
         if (var5 instanceof NavigationBarItemView) {
            var3 = var2;
            if (var5.getVisibility() == 0) {
               var3 = var2 + 1;
            }
         }

         var1++;
         var2 = var3;
      }

      return var2;
   }

   private int getSuggestedIconHeight() {
      BadgeDrawable var2 = this.badgeDrawable;
      int var1;
      if (var2 != null) {
         var1 = var2.getMinimumHeight() / 2;
      } else {
         var1 = 0;
      }

      return Math.max(var1, ((LayoutParams)this.getIconOrContainer().getLayoutParams()).topMargin) + this.icon.getMeasuredWidth() + var1;
   }

   private int getSuggestedIconWidth() {
      BadgeDrawable var2 = this.badgeDrawable;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.getMinimumWidth() - this.badgeDrawable.getHorizontalOffset();
      }

      LayoutParams var3 = (LayoutParams)this.getIconOrContainer().getLayoutParams();
      return Math.max(var1, var3.leftMargin) + this.icon.getMeasuredWidth() + Math.max(var1, var3.rightMargin);
   }

   private boolean hasBadge() {
      boolean var1;
      if (this.badgeDrawable != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isActiveIndicatorResizeableAndUnlabeled() {
      boolean var1;
      if (this.activeIndicatorResizeable && this.labelVisibilityMode == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void maybeAnimateActiveIndicatorToProgress(float var1) {
      if (this.activeIndicatorEnabled && this.initialized && ViewCompat.isAttachedToWindow(this)) {
         ValueAnimator var2 = this.activeIndicatorAnimator;
         if (var2 != null) {
            var2.cancel();
            this.activeIndicatorAnimator = null;
         }

         var2 = ValueAnimator.ofFloat(new float[]{this.activeIndicatorProgress, var1});
         this.activeIndicatorAnimator = var2;
         var2.addUpdateListener(new AnimatorUpdateListener(this, var1) {
            final NavigationBarItemView this$0;
            final float val$newProgress;

            {
               this.this$0 = var1;
               this.val$newProgress = var2;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var2 = (Float)var1.getAnimatedValue();
               this.this$0.setActiveIndicatorProgress(var2, this.val$newProgress);
            }
         });
         this.activeIndicatorAnimator
            .setInterpolator(MotionUtils.resolveThemeInterpolator(this.getContext(), R.attr.motionEasingStandard, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
         this.activeIndicatorAnimator
            .setDuration(
               (long)MotionUtils.resolveThemeDuration(
                  this.getContext(), R.attr.motionDurationLong1, this.getResources().getInteger(R.integer.material_motion_duration_long_1)
               )
            );
         this.activeIndicatorAnimator.start();
      } else {
         this.setActiveIndicatorProgress(var1, var1);
      }
   }

   private void refreshChecked() {
      MenuItemImpl var1 = this.itemData;
      if (var1 != null) {
         this.setChecked(var1.isChecked());
      }
   }

   private void setActiveIndicatorProgress(float var1, float var2) {
      View var3 = this.activeIndicatorView;
      if (var3 != null) {
         this.activeIndicatorTransform.updateForProgress(var1, var2, var3);
      }

      this.activeIndicatorProgress = var1;
   }

   private static void setViewScaleValues(View var0, float var1, float var2, int var3) {
      var0.setScaleX(var1);
      var0.setScaleY(var2);
      var0.setVisibility(var3);
   }

   private static void setViewTopMarginAndGravity(View var0, int var1, int var2) {
      LayoutParams var3 = (LayoutParams)var0.getLayoutParams();
      var3.topMargin = var1;
      var3.bottomMargin = var1;
      var3.gravity = var2;
      var0.setLayoutParams(var3);
   }

   private void tryAttachBadgeToAnchor(View var1) {
      if (this.hasBadge()) {
         if (var1 != null) {
            this.setClipChildren(false);
            this.setClipToPadding(false);
            BadgeUtils.attachBadgeDrawable(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
         }
      }
   }

   private void tryRemoveBadgeFromAnchor(View var1) {
      if (this.hasBadge()) {
         if (var1 != null) {
            this.setClipChildren(true);
            this.setClipToPadding(true);
            BadgeUtils.detachBadgeDrawable(this.badgeDrawable, var1);
         }

         this.badgeDrawable = null;
      }
   }

   private void tryUpdateBadgeBounds(View var1) {
      if (this.hasBadge()) {
         BadgeUtils.setBadgeDrawableBounds(this.badgeDrawable, var1, this.getCustomParentForBadge(var1));
      }
   }

   private void updateActiveIndicatorLayoutParams(int var1) {
      if (this.activeIndicatorView != null) {
         int var2 = Math.min(this.activeIndicatorDesiredWidth, var1 - this.activeIndicatorMarginHorizontal * 2);
         LayoutParams var3 = (LayoutParams)this.activeIndicatorView.getLayoutParams();
         if (this.isActiveIndicatorResizeableAndUnlabeled()) {
            var1 = var2;
         } else {
            var1 = this.activeIndicatorDesiredHeight;
         }

         var3.height = var1;
         var3.width = var2;
         this.activeIndicatorView.setLayoutParams(var3);
      }
   }

   private void updateActiveIndicatorTransform() {
      if (this.isActiveIndicatorResizeableAndUnlabeled()) {
         this.activeIndicatorTransform = ACTIVE_INDICATOR_UNLABELED_TRANSFORM;
      } else {
         this.activeIndicatorTransform = ACTIVE_INDICATOR_LABELED_TRANSFORM;
      }
   }

   private static void updateViewPaddingBottom(View var0, int var1) {
      var0.setPadding(var0.getPaddingLeft(), var0.getPaddingTop(), var0.getPaddingRight(), var1);
   }

   void clear() {
      this.removeBadge();
      this.itemData = null;
      this.activeIndicatorProgress = 0.0F;
      this.initialized = false;
   }

   public Drawable getActiveIndicatorDrawable() {
      View var1 = this.activeIndicatorView;
      return var1 == null ? null : var1.getBackground();
   }

   public BadgeDrawable getBadge() {
      return this.badgeDrawable;
   }

   protected int getItemBackgroundResId() {
      return R.drawable.mtrl_navigation_bar_item_background;
   }

   public MenuItemImpl getItemData() {
      return this.itemData;
   }

   protected int getItemDefaultMarginResId() {
      return R.dimen.mtrl_navigation_bar_item_default_margin;
   }

   protected abstract int getItemLayoutResId();

   public int getItemPosition() {
      return this.itemPosition;
   }

   protected int getSuggestedMinimumHeight() {
      LayoutParams var1 = (LayoutParams)this.labelGroup.getLayoutParams();
      return this.getSuggestedIconHeight() + var1.topMargin + this.labelGroup.getMeasuredHeight() + var1.bottomMargin;
   }

   protected int getSuggestedMinimumWidth() {
      LayoutParams var4 = (LayoutParams)this.labelGroup.getLayoutParams();
      int var3 = var4.leftMargin;
      int var2 = this.labelGroup.getMeasuredWidth();
      int var1 = var4.rightMargin;
      return Math.max(this.getSuggestedIconWidth(), var3 + var2 + var1);
   }

   public void initialize(MenuItemImpl var1, int var2) {
      this.itemData = var1;
      this.setCheckable(var1.isCheckable());
      this.setChecked(var1.isChecked());
      this.setEnabled(var1.isEnabled());
      this.setIcon(var1.getIcon());
      this.setTitle(var1.getTitle());
      this.setId(var1.getItemId());
      if (!TextUtils.isEmpty(var1.getContentDescription())) {
         this.setContentDescription(var1.getContentDescription());
      }

      CharSequence var3;
      if (!TextUtils.isEmpty(var1.getTooltipText())) {
         var3 = var1.getTooltipText();
      } else {
         var3 = var1.getTitle();
      }

      if (VERSION.SDK_INT < 21 || VERSION.SDK_INT > 23) {
         TooltipCompat.setTooltipText(this, var3);
      }

      byte var4;
      if (var1.isVisible()) {
         var4 = 0;
      } else {
         var4 = 8;
      }

      this.setVisibility(var4);
      this.initialized = true;
   }

   public int[] onCreateDrawableState(int var1) {
      int[] var3 = super.onCreateDrawableState(var1 + 1);
      MenuItemImpl var2 = this.itemData;
      if (var2 != null && var2.isCheckable() && this.itemData.isChecked()) {
         mergeDrawableStates(var3, CHECKED_STATE_SET);
      }

      return var3;
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      BadgeDrawable var2 = this.badgeDrawable;
      if (var2 != null && var2.isVisible()) {
         CharSequence var5 = this.itemData.getTitle();
         if (!TextUtils.isEmpty(this.itemData.getContentDescription())) {
            var5 = this.itemData.getContentDescription();
         }

         StringBuilder var3 = new StringBuilder();
         var3.append((Object)var5);
         var3.append(", ");
         var3.append(this.badgeDrawable.getContentDescription());
         var1.setContentDescription(var3.toString());
      }

      AccessibilityNodeInfoCompat var4 = AccessibilityNodeInfoCompat.wrap(var1);
      var4.setCollectionItemInfo(CollectionItemInfoCompat.obtain(0, 1, this.getItemVisiblePosition(), 1, false, this.isSelected()));
      if (this.isSelected()) {
         var4.setClickable(false);
         var4.removeAction(AccessibilityActionCompat.ACTION_CLICK);
      }

      var4.setRoleDescription(this.getResources().getString(R.string.item_view_role_description));
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.post(new Runnable(this, var1) {
         final NavigationBarItemView this$0;
         final int val$width;

         {
            this.this$0 = var1;
            this.val$width = var2;
         }

         @Override
         public void run() {
            this.this$0.updateActiveIndicatorLayoutParams(this.val$width);
         }
      });
   }

   public boolean prefersCondensedTitle() {
      return false;
   }

   void removeBadge() {
      this.tryRemoveBadgeFromAnchor(this.icon);
   }

   public void setActiveIndicatorDrawable(Drawable var1) {
      View var2 = this.activeIndicatorView;
      if (var2 != null) {
         var2.setBackgroundDrawable(var1);
      }
   }

   public void setActiveIndicatorEnabled(boolean var1) {
      this.activeIndicatorEnabled = var1;
      View var3 = this.activeIndicatorView;
      if (var3 != null) {
         byte var2;
         if (var1) {
            var2 = 0;
         } else {
            var2 = 8;
         }

         var3.setVisibility(var2);
         this.requestLayout();
      }
   }

   public void setActiveIndicatorHeight(int var1) {
      this.activeIndicatorDesiredHeight = var1;
      this.updateActiveIndicatorLayoutParams(this.getWidth());
   }

   public void setActiveIndicatorMarginHorizontal(int var1) {
      this.activeIndicatorMarginHorizontal = var1;
      this.updateActiveIndicatorLayoutParams(this.getWidth());
   }

   public void setActiveIndicatorResizeable(boolean var1) {
      this.activeIndicatorResizeable = var1;
   }

   public void setActiveIndicatorWidth(int var1) {
      this.activeIndicatorDesiredWidth = var1;
      this.updateActiveIndicatorLayoutParams(this.getWidth());
   }

   void setBadge(BadgeDrawable var1) {
      this.badgeDrawable = var1;
      ImageView var2 = this.icon;
      if (var2 != null) {
         this.tryAttachBadgeToAnchor(var2);
      }
   }

   public void setCheckable(boolean var1) {
      this.refreshDrawableState();
   }

   public void setChecked(boolean var1) {
      TextView var4 = this.largeLabel;
      var4.setPivotX((float)(var4.getWidth() / 2));
      var4 = this.largeLabel;
      var4.setPivotY((float)var4.getBaseline());
      var4 = this.smallLabel;
      var4.setPivotX((float)(var4.getWidth() / 2));
      var4 = this.smallLabel;
      var4.setPivotY((float)var4.getBaseline());
      float var2;
      if (var1) {
         var2 = 1.0F;
      } else {
         var2 = 0.0F;
      }

      this.maybeAnimateActiveIndicatorToProgress(var2);
      int var3 = this.labelVisibilityMode;
      if (var3 != -1) {
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 17);
                  this.largeLabel.setVisibility(8);
                  this.smallLabel.setVisibility(8);
               }
            } else {
               updateViewPaddingBottom(this.labelGroup, this.itemPaddingBottom);
               if (var1) {
                  setViewTopMarginAndGravity(this.getIconOrContainer(), (int)((float)this.itemPaddingTop + this.shiftAmount), 49);
                  setViewScaleValues(this.largeLabel, 1.0F, 1.0F, 0);
                  var4 = this.smallLabel;
                  var2 = this.scaleUpFactor;
                  setViewScaleValues(var4, var2, var2, 4);
               } else {
                  setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 49);
                  var4 = this.largeLabel;
                  var2 = this.scaleDownFactor;
                  setViewScaleValues(var4, var2, var2, 4);
                  setViewScaleValues(this.smallLabel, 1.0F, 1.0F, 0);
               }
            }
         } else {
            if (var1) {
               setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 49);
               updateViewPaddingBottom(this.labelGroup, this.itemPaddingBottom);
               this.largeLabel.setVisibility(0);
            } else {
               setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 17);
               updateViewPaddingBottom(this.labelGroup, 0);
               this.largeLabel.setVisibility(4);
            }

            this.smallLabel.setVisibility(4);
         }
      } else if (this.isShifting) {
         if (var1) {
            setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 49);
            updateViewPaddingBottom(this.labelGroup, this.itemPaddingBottom);
            this.largeLabel.setVisibility(0);
         } else {
            setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 17);
            updateViewPaddingBottom(this.labelGroup, 0);
            this.largeLabel.setVisibility(4);
         }

         this.smallLabel.setVisibility(4);
      } else {
         updateViewPaddingBottom(this.labelGroup, this.itemPaddingBottom);
         if (var1) {
            setViewTopMarginAndGravity(this.getIconOrContainer(), (int)((float)this.itemPaddingTop + this.shiftAmount), 49);
            setViewScaleValues(this.largeLabel, 1.0F, 1.0F, 0);
            var4 = this.smallLabel;
            var2 = this.scaleUpFactor;
            setViewScaleValues(var4, var2, var2, 4);
         } else {
            setViewTopMarginAndGravity(this.getIconOrContainer(), this.itemPaddingTop, 49);
            var4 = this.largeLabel;
            var2 = this.scaleDownFactor;
            setViewScaleValues(var4, var2, var2, 4);
            setViewScaleValues(this.smallLabel, 1.0F, 1.0F, 0);
         }
      }

      this.refreshDrawableState();
      this.setSelected(var1);
   }

   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.smallLabel.setEnabled(var1);
      this.largeLabel.setEnabled(var1);
      this.icon.setEnabled(var1);
      if (var1) {
         ViewCompat.setPointerIcon(this, PointerIconCompat.getSystemIcon(this.getContext(), 1002));
      } else {
         ViewCompat.setPointerIcon(this, null);
      }
   }

   public void setIcon(Drawable var1) {
      if (var1 != this.originalIconDrawable) {
         this.originalIconDrawable = var1;
         Drawable var2 = var1;
         if (var1 != null) {
            ConstantState var5 = var1.getConstantState();
            if (var5 != null) {
               var1 = var5.newDrawable();
            }

            var1 = DrawableCompat.wrap(var1).mutate();
            this.wrappedIconDrawable = var1;
            ColorStateList var3 = this.iconTint;
            var2 = var1;
            if (var3 != null) {
               DrawableCompat.setTintList(var1, var3);
               var2 = var1;
            }
         }

         this.icon.setImageDrawable(var2);
      }
   }

   public void setIconSize(int var1) {
      LayoutParams var2 = (LayoutParams)this.icon.getLayoutParams();
      var2.width = var1;
      var2.height = var1;
      this.icon.setLayoutParams(var2);
   }

   public void setIconTintList(ColorStateList var1) {
      this.iconTint = var1;
      if (this.itemData != null) {
         Drawable var2 = this.wrappedIconDrawable;
         if (var2 != null) {
            DrawableCompat.setTintList(var2, var1);
            this.wrappedIconDrawable.invalidateSelf();
         }
      }
   }

   public void setItemBackground(int var1) {
      Drawable var2;
      if (var1 == 0) {
         var2 = null;
      } else {
         var2 = ContextCompat.getDrawable(this.getContext(), var1);
      }

      this.setItemBackground(var2);
   }

   public void setItemBackground(Drawable var1) {
      Drawable var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if (var1.getConstantState() != null) {
            var2 = var1.getConstantState().newDrawable().mutate();
         }
      }

      ViewCompat.setBackground(this, var2);
   }

   public void setItemPaddingBottom(int var1) {
      if (this.itemPaddingBottom != var1) {
         this.itemPaddingBottom = var1;
         this.refreshChecked();
      }
   }

   public void setItemPaddingTop(int var1) {
      if (this.itemPaddingTop != var1) {
         this.itemPaddingTop = var1;
         this.refreshChecked();
      }
   }

   public void setItemPosition(int var1) {
      this.itemPosition = var1;
   }

   public void setLabelVisibilityMode(int var1) {
      if (this.labelVisibilityMode != var1) {
         this.labelVisibilityMode = var1;
         this.updateActiveIndicatorTransform();
         this.updateActiveIndicatorLayoutParams(this.getWidth());
         this.refreshChecked();
      }
   }

   public void setShifting(boolean var1) {
      if (this.isShifting != var1) {
         this.isShifting = var1;
         this.refreshChecked();
      }
   }

   public void setShortcut(boolean var1, char var2) {
   }

   public void setTextAppearanceActive(int var1) {
      TextViewCompat.setTextAppearance(this.largeLabel, var1);
      this.calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
   }

   public void setTextAppearanceInactive(int var1) {
      TextViewCompat.setTextAppearance(this.smallLabel, var1);
      this.calculateTextScaleFactors(this.smallLabel.getTextSize(), this.largeLabel.getTextSize());
   }

   public void setTextColor(ColorStateList var1) {
      if (var1 != null) {
         this.smallLabel.setTextColor(var1);
         this.largeLabel.setTextColor(var1);
      }
   }

   public void setTitle(CharSequence var1) {
      this.smallLabel.setText(var1);
      this.largeLabel.setText(var1);
      MenuItemImpl var2 = this.itemData;
      if (var2 == null || TextUtils.isEmpty(var2.getContentDescription())) {
         this.setContentDescription(var1);
      }

      MenuItemImpl var3 = this.itemData;
      CharSequence var4 = var1;
      if (var3 != null) {
         if (TextUtils.isEmpty(var3.getTooltipText())) {
            var4 = var1;
         } else {
            var4 = this.itemData.getTooltipText();
         }
      }

      if (VERSION.SDK_INT < 21 || VERSION.SDK_INT > 23) {
         TooltipCompat.setTooltipText(this, var4);
      }
   }

   public boolean showsIcon() {
      return true;
   }

   private static class ActiveIndicatorTransform {
      private static final float ALPHA_FRACTION = 0.2F;
      private static final float SCALE_X_HIDDEN = 0.4F;
      private static final float SCALE_X_SHOWN = 1.0F;

      private ActiveIndicatorTransform() {
      }

      protected float calculateAlpha(float var1, float var2) {
         float var6;
         int var4 = (var6 = var2 - 0.0F) == 0.0F ? 0 : (var6 < 0.0F ? -1 : 1);
         if (!var4) {
            var2 = 0.8F;
         } else {
            var2 = 0.0F;
         }

         float var3;
         if (!var4) {
            var3 = 1.0F;
         } else {
            var3 = 0.2F;
         }

         return AnimationUtils.lerp(0.0F, 1.0F, var2, var3, var1);
      }

      protected float calculateScaleX(float var1, float var2) {
         return AnimationUtils.lerp(0.4F, 1.0F, var1);
      }

      protected float calculateScaleY(float var1, float var2) {
         return 1.0F;
      }

      public void updateForProgress(float var1, float var2, View var3) {
         var3.setScaleX(this.calculateScaleX(var1, var2));
         var3.setScaleY(this.calculateScaleY(var1, var2));
         var3.setAlpha(this.calculateAlpha(var1, var2));
      }
   }

   private static class ActiveIndicatorUnlabeledTransform extends NavigationBarItemView.ActiveIndicatorTransform {
      private ActiveIndicatorUnlabeledTransform() {
      }

      @Override
      protected float calculateScaleY(float var1, float var2) {
         return this.calculateScaleX(var1, var2);
      }
   }
}

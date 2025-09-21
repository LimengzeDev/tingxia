package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.R.attr;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.util.Pools.Pool;
import androidx.core.util.Pools.SynchronizedPool;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.TextScale;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;
import java.util.HashSet;

public abstract class NavigationBarMenuView extends ViewGroup implements MenuView {
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int[] DISABLED_STATE_SET = new int[]{-16842910};
   private static final int ITEM_POOL_SIZE = 5;
   private static final int NO_PADDING = -1;
   private SparseArray<BadgeDrawable> badgeDrawables;
   private NavigationBarItemView[] buttons;
   private ColorStateList itemActiveIndicatorColor;
   private boolean itemActiveIndicatorEnabled;
   private int itemActiveIndicatorHeight;
   private int itemActiveIndicatorMarginHorizontal;
   private boolean itemActiveIndicatorResizeable;
   private ShapeAppearanceModel itemActiveIndicatorShapeAppearance;
   private int itemActiveIndicatorWidth;
   private Drawable itemBackground;
   private int itemBackgroundRes;
   private int itemIconSize;
   private ColorStateList itemIconTint;
   private int itemPaddingBottom;
   private int itemPaddingTop;
   private final Pool<NavigationBarItemView> itemPool = new SynchronizedPool(5);
   private int itemTextAppearanceActive;
   private int itemTextAppearanceInactive;
   private final ColorStateList itemTextColorDefault;
   private ColorStateList itemTextColorFromUser;
   private int labelVisibilityMode;
   private MenuBuilder menu;
   private final OnClickListener onClickListener;
   private final SparseArray<OnTouchListener> onTouchListeners = new SparseArray(5);
   private NavigationBarPresenter presenter;
   private int selectedItemId = 0;
   private int selectedItemPosition = 0;
   private final TransitionSet set;

   public NavigationBarMenuView(Context var1) {
      super(var1);
      this.badgeDrawables = new SparseArray(5);
      this.itemPaddingTop = -1;
      this.itemPaddingBottom = -1;
      this.itemActiveIndicatorResizeable = false;
      this.itemTextColorDefault = this.createDefaultColorStateList(16842808);
      AutoTransition var2 = new AutoTransition();
      this.set = var2;
      var2.setOrdering(0);
      var2.setDuration(
         (long)MotionUtils.resolveThemeDuration(
            this.getContext(), R.attr.motionDurationLong1, this.getResources().getInteger(R.integer.material_motion_duration_long_1)
         )
      );
      var2.setInterpolator(MotionUtils.resolveThemeInterpolator(this.getContext(), R.attr.motionEasingStandard, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
      var2.addTransition(new TextScale());
      this.onClickListener = new OnClickListener(this) {
         final NavigationBarMenuView this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            MenuItemImpl var2 = ((NavigationBarItemView)var1).getItemData();
            if (!this.this$0.menu.performItemAction(var2, this.this$0.presenter, 0)) {
               var2.setChecked(true);
            }
         }
      };
      ViewCompat.setImportantForAccessibility(this, 1);
   }

   private Drawable createItemActiveIndicatorDrawable() {
      if (this.itemActiveIndicatorShapeAppearance != null && this.itemActiveIndicatorColor != null) {
         MaterialShapeDrawable var1 = new MaterialShapeDrawable(this.itemActiveIndicatorShapeAppearance);
         var1.setFillColor(this.itemActiveIndicatorColor);
         return var1;
      } else {
         return null;
      }
   }

   private NavigationBarItemView getNewItem() {
      NavigationBarItemView var2 = (NavigationBarItemView)this.itemPool.acquire();
      NavigationBarItemView var1 = var2;
      if (var2 == null) {
         var1 = this.createNavigationBarItemView(this.getContext());
      }

      return var1;
   }

   private boolean isValidId(int var1) {
      boolean var2;
      if (var1 != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void removeUnusedBadges() {
      HashSet var4 = new HashSet();
      byte var3 = 0;
      int var2 = 0;

      while (true) {
         int var1 = var3;
         if (var2 >= this.menu.size()) {
            for (; var1 < this.badgeDrawables.size(); var1++) {
               var2 = this.badgeDrawables.keyAt(var1);
               if (!var4.contains(var2)) {
                  this.badgeDrawables.delete(var2);
               }
            }

            return;
         }

         var4.add(this.menu.getItem(var2).getItemId());
         var2++;
      }
   }

   private void setBadgeIfNeeded(NavigationBarItemView var1) {
      int var2 = var1.getId();
      if (this.isValidId(var2)) {
         BadgeDrawable var3 = (BadgeDrawable)this.badgeDrawables.get(var2);
         if (var3 != null) {
            var1.setBadge(var3);
         }
      }
   }

   private void validateMenuItemId(int var1) {
      if (!this.isValidId(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" is not a valid view id");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void buildMenuView() {
      this.removeAllViews();
      NavigationBarItemView[] var5 = this.buttons;
      if (var5 != null) {
         for (NavigationBarItemView var6 : var5) {
            if (var6 != null) {
               this.itemPool.release(var6);
               var6.clear();
            }
         }
      }

      if (this.menu.size() == 0) {
         this.selectedItemId = 0;
         this.selectedItemPosition = 0;
         this.buttons = null;
      } else {
         this.removeUnusedBadges();
         this.buttons = new NavigationBarItemView[this.menu.size()];
         boolean var4 = this.isShifting(this.labelVisibilityMode, this.menu.getVisibleItems().size());

         for (int var7 = 0; var7 < this.menu.size(); var7++) {
            this.presenter.setUpdateSuspended(true);
            this.menu.getItem(var7).setCheckable(true);
            this.presenter.setUpdateSuspended(false);
            NavigationBarItemView var12 = this.getNewItem();
            this.buttons[var7] = var12;
            var12.setIconTintList(this.itemIconTint);
            var12.setIconSize(this.itemIconSize);
            var12.setTextColor(this.itemTextColorDefault);
            var12.setTextAppearanceInactive(this.itemTextAppearanceInactive);
            var12.setTextAppearanceActive(this.itemTextAppearanceActive);
            var12.setTextColor(this.itemTextColorFromUser);
            int var9 = this.itemPaddingTop;
            if (var9 != -1) {
               var12.setItemPaddingTop(var9);
            }

            var9 = this.itemPaddingBottom;
            if (var9 != -1) {
               var12.setItemPaddingBottom(var9);
            }

            var12.setActiveIndicatorWidth(this.itemActiveIndicatorWidth);
            var12.setActiveIndicatorHeight(this.itemActiveIndicatorHeight);
            var12.setActiveIndicatorMarginHorizontal(this.itemActiveIndicatorMarginHorizontal);
            var12.setActiveIndicatorDrawable(this.createItemActiveIndicatorDrawable());
            var12.setActiveIndicatorResizeable(this.itemActiveIndicatorResizeable);
            var12.setActiveIndicatorEnabled(this.itemActiveIndicatorEnabled);
            Drawable var13 = this.itemBackground;
            if (var13 != null) {
               var12.setItemBackground(var13);
            } else {
               var12.setItemBackground(this.itemBackgroundRes);
            }

            var12.setShifting(var4);
            var12.setLabelVisibilityMode(this.labelVisibilityMode);
            MenuItemImpl var14 = (MenuItemImpl)this.menu.getItem(var7);
            var12.initialize(var14, 0);
            var12.setItemPosition(var7);
            var9 = var14.getItemId();
            var12.setOnTouchListener((OnTouchListener)this.onTouchListeners.get(var9));
            var12.setOnClickListener(this.onClickListener);
            int var3 = this.selectedItemId;
            if (var3 != 0 && var9 == var3) {
               this.selectedItemPosition = var7;
            }

            this.setBadgeIfNeeded(var12);
            this.addView(var12);
         }

         int var8 = Math.min(this.menu.size() - 1, this.selectedItemPosition);
         this.selectedItemPosition = var8;
         this.menu.getItem(var8).setChecked(true);
      }
   }

   public ColorStateList createDefaultColorStateList(int var1) {
      TypedValue var5 = new TypedValue();
      if (!this.getContext().getTheme().resolveAttribute(var1, var5, true)) {
         return null;
      } else {
         ColorStateList var4 = AppCompatResources.getColorStateList(this.getContext(), var5.resourceId);
         if (!this.getContext().getTheme().resolveAttribute(attr.colorPrimary, var5, true)) {
            return null;
         } else {
            int var2 = var5.data;
            var1 = var4.getDefaultColor();
            int[] var7 = DISABLED_STATE_SET;
            int[] var6 = CHECKED_STATE_SET;
            int[] var9 = EMPTY_STATE_SET;
            int var3 = var4.getColorForState(var7, var1);
            return new ColorStateList(new int[][]{var7, var6, var9}, new int[]{var3, var2, var1});
         }
      }
   }

   protected abstract NavigationBarItemView createNavigationBarItemView(Context var1);

   public NavigationBarItemView findItemView(int var1) {
      this.validateMenuItemId(var1);
      NavigationBarItemView[] var5 = this.buttons;
      if (var5 != null) {
         for (NavigationBarItemView var4 : var5) {
            if (var4.getId() == var1) {
               return var4;
            }
         }
      }

      return null;
   }

   public BadgeDrawable getBadge(int var1) {
      return (BadgeDrawable)this.badgeDrawables.get(var1);
   }

   SparseArray<BadgeDrawable> getBadgeDrawables() {
      return this.badgeDrawables;
   }

   public ColorStateList getIconTintList() {
      return this.itemIconTint;
   }

   public ColorStateList getItemActiveIndicatorColor() {
      return this.itemActiveIndicatorColor;
   }

   public boolean getItemActiveIndicatorEnabled() {
      return this.itemActiveIndicatorEnabled;
   }

   public int getItemActiveIndicatorHeight() {
      return this.itemActiveIndicatorHeight;
   }

   public int getItemActiveIndicatorMarginHorizontal() {
      return this.itemActiveIndicatorMarginHorizontal;
   }

   public ShapeAppearanceModel getItemActiveIndicatorShapeAppearance() {
      return this.itemActiveIndicatorShapeAppearance;
   }

   public int getItemActiveIndicatorWidth() {
      return this.itemActiveIndicatorWidth;
   }

   public Drawable getItemBackground() {
      NavigationBarItemView[] var1 = this.buttons;
      return var1 != null && var1.length > 0 ? var1[0].getBackground() : this.itemBackground;
   }

   @Deprecated
   public int getItemBackgroundRes() {
      return this.itemBackgroundRes;
   }

   public int getItemIconSize() {
      return this.itemIconSize;
   }

   public int getItemPaddingBottom() {
      return this.itemPaddingBottom;
   }

   public int getItemPaddingTop() {
      return this.itemPaddingTop;
   }

   public int getItemTextAppearanceActive() {
      return this.itemTextAppearanceActive;
   }

   public int getItemTextAppearanceInactive() {
      return this.itemTextAppearanceInactive;
   }

   public ColorStateList getItemTextColor() {
      return this.itemTextColorFromUser;
   }

   public int getLabelVisibilityMode() {
      return this.labelVisibilityMode;
   }

   protected MenuBuilder getMenu() {
      return this.menu;
   }

   BadgeDrawable getOrCreateBadge(int var1) {
      this.validateMenuItemId(var1);
      BadgeDrawable var3 = (BadgeDrawable)this.badgeDrawables.get(var1);
      BadgeDrawable var2 = var3;
      if (var3 == null) {
         var2 = BadgeDrawable.create(this.getContext());
         this.badgeDrawables.put(var1, var2);
      }

      NavigationBarItemView var4 = this.findItemView(var1);
      if (var4 != null) {
         var4.setBadge(var2);
      }

      return var2;
   }

   public int getSelectedItemId() {
      return this.selectedItemId;
   }

   protected int getSelectedItemPosition() {
      return this.selectedItemPosition;
   }

   public int getWindowAnimations() {
      return 0;
   }

   public void initialize(MenuBuilder var1) {
      this.menu = var1;
   }

   protected boolean isItemActiveIndicatorResizeable() {
      return this.itemActiveIndicatorResizeable;
   }

   protected boolean isShifting(int var1, int var2) {
      boolean var3 = true;
      if (var1 == -1 ? var2 <= 3 : var1 != 0) {
         var3 = false;
      }

      return var3;
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      AccessibilityNodeInfoCompat.wrap(var1).setCollectionInfo(CollectionInfoCompat.obtain(1, this.menu.getVisibleItems().size(), false, 1));
   }

   void removeBadge(int var1) {
      this.validateMenuItemId(var1);
      BadgeDrawable var2 = (BadgeDrawable)this.badgeDrawables.get(var1);
      NavigationBarItemView var3 = this.findItemView(var1);
      if (var3 != null) {
         var3.removeBadge();
      }

      if (var2 != null) {
         this.badgeDrawables.remove(var1);
      }
   }

   void setBadgeDrawables(SparseArray<BadgeDrawable> var1) {
      this.badgeDrawables = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         for (NavigationBarItemView var5 : var4) {
            var5.setBadge((BadgeDrawable)var1.get(var5.getId()));
         }
      }
   }

   public void setIconTintList(ColorStateList var1) {
      this.itemIconTint = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setIconTintList(var1);
         }
      }
   }

   public void setItemActiveIndicatorColor(ColorStateList var1) {
      this.itemActiveIndicatorColor = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorDrawable(this.createItemActiveIndicatorDrawable());
         }
      }
   }

   public void setItemActiveIndicatorEnabled(boolean var1) {
      this.itemActiveIndicatorEnabled = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorEnabled(var1);
         }
      }
   }

   public void setItemActiveIndicatorHeight(int var1) {
      this.itemActiveIndicatorHeight = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorHeight(var1);
         }
      }
   }

   public void setItemActiveIndicatorMarginHorizontal(int var1) {
      this.itemActiveIndicatorMarginHorizontal = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorMarginHorizontal(var1);
         }
      }
   }

   protected void setItemActiveIndicatorResizeable(boolean var1) {
      this.itemActiveIndicatorResizeable = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorResizeable(var1);
         }
      }
   }

   public void setItemActiveIndicatorShapeAppearance(ShapeAppearanceModel var1) {
      this.itemActiveIndicatorShapeAppearance = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorDrawable(this.createItemActiveIndicatorDrawable());
         }
      }
   }

   public void setItemActiveIndicatorWidth(int var1) {
      this.itemActiveIndicatorWidth = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setActiveIndicatorWidth(var1);
         }
      }
   }

   public void setItemBackground(Drawable var1) {
      this.itemBackground = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setItemBackground(var1);
         }
      }
   }

   public void setItemBackgroundRes(int var1) {
      this.itemBackgroundRes = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setItemBackground(var1);
         }
      }
   }

   public void setItemIconSize(int var1) {
      this.itemIconSize = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setIconSize(var1);
         }
      }
   }

   public void setItemOnTouchListener(int var1, OnTouchListener var2) {
      if (var2 == null) {
         this.onTouchListeners.remove(var1);
      } else {
         this.onTouchListeners.put(var1, var2);
      }

      NavigationBarItemView[] var6 = this.buttons;
      if (var6 != null) {
         for (NavigationBarItemView var5 : var6) {
            if (var5.getItemData().getItemId() == var1) {
               var5.setOnTouchListener(var2);
            }
         }
      }
   }

   public void setItemPaddingBottom(int var1) {
      this.itemPaddingBottom = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setItemPaddingBottom(var1);
         }
      }
   }

   public void setItemPaddingTop(int var1) {
      this.itemPaddingTop = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setItemPaddingTop(var1);
         }
      }
   }

   public void setItemTextAppearanceActive(int var1) {
      this.itemTextAppearanceActive = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         for (NavigationBarItemView var5 : var4) {
            var5.setTextAppearanceActive(var1);
            ColorStateList var6 = this.itemTextColorFromUser;
            if (var6 != null) {
               var5.setTextColor(var6);
            }
         }
      }
   }

   public void setItemTextAppearanceInactive(int var1) {
      this.itemTextAppearanceInactive = var1;
      NavigationBarItemView[] var6 = this.buttons;
      if (var6 != null) {
         for (NavigationBarItemView var4 : var6) {
            var4.setTextAppearanceInactive(var1);
            ColorStateList var5 = this.itemTextColorFromUser;
            if (var5 != null) {
               var4.setTextColor(var5);
            }
         }
      }
   }

   public void setItemTextColor(ColorStateList var1) {
      this.itemTextColorFromUser = var1;
      NavigationBarItemView[] var4 = this.buttons;
      if (var4 != null) {
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var4[var2].setTextColor(var1);
         }
      }
   }

   public void setLabelVisibilityMode(int var1) {
      this.labelVisibilityMode = var1;
   }

   public void setPresenter(NavigationBarPresenter var1) {
      this.presenter = var1;
   }

   void tryRestoreSelectedItemId(int var1) {
      int var3 = this.menu.size();

      for (int var2 = 0; var2 < var3; var2++) {
         MenuItem var4 = this.menu.getItem(var2);
         if (var1 == var4.getItemId()) {
            this.selectedItemId = var1;
            this.selectedItemPosition = var2;
            var4.setChecked(true);
            break;
         }
      }
   }

   public void updateMenuView() {
      MenuBuilder var5 = this.menu;
      if (var5 != null && this.buttons != null) {
         int var2 = var5.size();
         if (var2 != this.buttons.length) {
            this.buildMenuView();
            return;
         }

         int var3 = this.selectedItemId;

         for (int var1 = 0; var1 < var2; var1++) {
            MenuItem var7 = this.menu.getItem(var1);
            if (var7.isChecked()) {
               this.selectedItemId = var7.getItemId();
               this.selectedItemPosition = var1;
            }
         }

         if (var3 != this.selectedItemId) {
            TransitionManager.beginDelayedTransition(this, this.set);
         }

         boolean var4 = this.isShifting(this.labelVisibilityMode, this.menu.getVisibleItems().size());

         for (int var6 = 0; var6 < var2; var6++) {
            this.presenter.setUpdateSuspended(true);
            this.buttons[var6].setLabelVisibilityMode(this.labelVisibilityMode);
            this.buttons[var6].setShifting(var4);
            this.buttons[var6].initialize((MenuItemImpl)this.menu.getItem(var6), 0);
            this.presenter.setUpdateSuspended(false);
         }
      }
   }
}

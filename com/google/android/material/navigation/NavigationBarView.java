package com.google.android.material.navigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View.OnTouchListener;
import android.widget.FrameLayout;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public abstract class NavigationBarView extends FrameLayout {
   public static final int LABEL_VISIBILITY_AUTO = -1;
   public static final int LABEL_VISIBILITY_LABELED = 1;
   public static final int LABEL_VISIBILITY_SELECTED = 0;
   public static final int LABEL_VISIBILITY_UNLABELED = 2;
   private static final int MENU_PRESENTER_ID = 1;
   private ColorStateList itemRippleColor;
   private final NavigationBarMenu menu;
   private MenuInflater menuInflater;
   private final NavigationBarMenuView menuView;
   private final NavigationBarPresenter presenter;
   private NavigationBarView.OnItemReselectedListener reselectedListener;
   private NavigationBarView.OnItemSelectedListener selectedListener;

   public NavigationBarView(Context var1, AttributeSet var2, int var3, int var4) {
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      NavigationBarPresenter var7 = new NavigationBarPresenter();
      this.presenter = var7;
      var1 = this.getContext();
      TintTypedArray var9 = ThemeEnforcement.obtainTintedStyledAttributes(
         var1,
         var2,
         R.styleable.NavigationBarView,
         var3,
         var4,
         R.styleable.NavigationBarView_itemTextAppearanceInactive,
         R.styleable.NavigationBarView_itemTextAppearanceActive
      );
      NavigationBarMenu var5 = new NavigationBarMenu(var1, this.getClass(), this.getMaxItemCount());
      this.menu = var5;
      NavigationBarMenuView var6 = this.createNavigationBarMenuView(var1);
      this.menuView = var6;
      var7.setMenuView(var6);
      var7.setId(1);
      var6.setPresenter(var7);
      var5.addMenuPresenter(var7);
      var7.initForMenu(this.getContext(), var5);
      if (var9.hasValue(R.styleable.NavigationBarView_itemIconTint)) {
         var6.setIconTintList(var9.getColorStateList(R.styleable.NavigationBarView_itemIconTint));
      } else {
         var6.setIconTintList(var6.createDefaultColorStateList(16842808));
      }

      this.setItemIconSize(
         var9.getDimensionPixelSize(
            R.styleable.NavigationBarView_itemIconSize, this.getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_bar_item_default_icon_size)
         )
      );
      if (var9.hasValue(R.styleable.NavigationBarView_itemTextAppearanceInactive)) {
         this.setItemTextAppearanceInactive(var9.getResourceId(R.styleable.NavigationBarView_itemTextAppearanceInactive, 0));
      }

      if (var9.hasValue(R.styleable.NavigationBarView_itemTextAppearanceActive)) {
         this.setItemTextAppearanceActive(var9.getResourceId(R.styleable.NavigationBarView_itemTextAppearanceActive, 0));
      }

      if (var9.hasValue(R.styleable.NavigationBarView_itemTextColor)) {
         this.setItemTextColor(var9.getColorStateList(R.styleable.NavigationBarView_itemTextColor));
      }

      if (this.getBackground() == null || this.getBackground() instanceof ColorDrawable) {
         ViewCompat.setBackground(this, this.createMaterialShapeDrawableBackground(var1));
      }

      if (var9.hasValue(R.styleable.NavigationBarView_itemPaddingTop)) {
         this.setItemPaddingTop(var9.getDimensionPixelSize(R.styleable.NavigationBarView_itemPaddingTop, 0));
      }

      if (var9.hasValue(R.styleable.NavigationBarView_itemPaddingBottom)) {
         this.setItemPaddingBottom(var9.getDimensionPixelSize(R.styleable.NavigationBarView_itemPaddingBottom, 0));
      }

      if (var9.hasValue(R.styleable.NavigationBarView_elevation)) {
         this.setElevation((float)var9.getDimensionPixelSize(R.styleable.NavigationBarView_elevation, 0));
      }

      ColorStateList var12 = MaterialResources.getColorStateList(var1, var9, R.styleable.NavigationBarView_backgroundTint);
      DrawableCompat.setTintList(this.getBackground().mutate(), var12);
      this.setLabelVisibilityMode(var9.getInteger(R.styleable.NavigationBarView_labelVisibilityMode, -1));
      var3 = var9.getResourceId(R.styleable.NavigationBarView_itemBackground, 0);
      if (var3 != 0) {
         var6.setItemBackgroundRes(var3);
      } else {
         this.setItemRippleColor(MaterialResources.getColorStateList(var1, var9, R.styleable.NavigationBarView_itemRippleColor));
      }

      var3 = var9.getResourceId(R.styleable.NavigationBarView_itemActiveIndicatorStyle, 0);
      if (var3 != 0) {
         this.setItemActiveIndicatorEnabled(true);
         TypedArray var13 = var1.obtainStyledAttributes(var3, R.styleable.NavigationBarActiveIndicator);
         this.setItemActiveIndicatorWidth(var13.getDimensionPixelSize(R.styleable.NavigationBarActiveIndicator_android_width, 0));
         this.setItemActiveIndicatorHeight(var13.getDimensionPixelSize(R.styleable.NavigationBarActiveIndicator_android_height, 0));
         this.setItemActiveIndicatorMarginHorizontal(var13.getDimensionPixelOffset(R.styleable.NavigationBarActiveIndicator_marginHorizontal, 0));
         this.setItemActiveIndicatorColor(MaterialResources.getColorStateList(var1, var13, R.styleable.NavigationBarActiveIndicator_android_color));
         this.setItemActiveIndicatorShapeAppearance(
            ShapeAppearanceModel.builder(var1, var13.getResourceId(R.styleable.NavigationBarActiveIndicator_shapeAppearance, 0), 0).build()
         );
         var13.recycle();
      }

      if (var9.hasValue(R.styleable.NavigationBarView_menu)) {
         this.inflateMenu(var9.getResourceId(R.styleable.NavigationBarView_menu, 0));
      }

      var9.recycle();
      this.addView(var6);
      var5.setCallback(new Callback(this) {
         final NavigationBarView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
            NavigationBarView.OnItemReselectedListener var4 = this.this$0.reselectedListener;
            boolean var3 = true;
            if (var4 != null && var2.getItemId() == this.this$0.getSelectedItemId()) {
               this.this$0.reselectedListener.onNavigationItemReselected(var2);
               return true;
            } else {
               if (this.this$0.selectedListener == null || this.this$0.selectedListener.onNavigationItemSelected(var2)) {
                  var3 = false;
               }

               return var3;
            }
         }

         public void onMenuModeChange(MenuBuilder var1) {
         }
      });
   }

   private MaterialShapeDrawable createMaterialShapeDrawableBackground(Context var1) {
      MaterialShapeDrawable var3 = new MaterialShapeDrawable();
      Drawable var2 = this.getBackground();
      if (var2 instanceof ColorDrawable) {
         var3.setFillColor(ColorStateList.valueOf(((ColorDrawable)var2).getColor()));
      }

      var3.initializeElevationOverlay(var1);
      return var3;
   }

   private MenuInflater getMenuInflater() {
      if (this.menuInflater == null) {
         this.menuInflater = new SupportMenuInflater(this.getContext());
      }

      return this.menuInflater;
   }

   protected abstract NavigationBarMenuView createNavigationBarMenuView(Context var1);

   public BadgeDrawable getBadge(int var1) {
      return this.menuView.getBadge(var1);
   }

   public ColorStateList getItemActiveIndicatorColor() {
      return this.menuView.getItemActiveIndicatorColor();
   }

   public int getItemActiveIndicatorHeight() {
      return this.menuView.getItemActiveIndicatorHeight();
   }

   public int getItemActiveIndicatorMarginHorizontal() {
      return this.menuView.getItemActiveIndicatorMarginHorizontal();
   }

   public ShapeAppearanceModel getItemActiveIndicatorShapeAppearance() {
      return this.menuView.getItemActiveIndicatorShapeAppearance();
   }

   public int getItemActiveIndicatorWidth() {
      return this.menuView.getItemActiveIndicatorWidth();
   }

   public Drawable getItemBackground() {
      return this.menuView.getItemBackground();
   }

   @Deprecated
   public int getItemBackgroundResource() {
      return this.menuView.getItemBackgroundRes();
   }

   public int getItemIconSize() {
      return this.menuView.getItemIconSize();
   }

   public ColorStateList getItemIconTintList() {
      return this.menuView.getIconTintList();
   }

   public int getItemPaddingBottom() {
      return this.menuView.getItemPaddingBottom();
   }

   public int getItemPaddingTop() {
      return this.menuView.getItemPaddingTop();
   }

   public ColorStateList getItemRippleColor() {
      return this.itemRippleColor;
   }

   public int getItemTextAppearanceActive() {
      return this.menuView.getItemTextAppearanceActive();
   }

   public int getItemTextAppearanceInactive() {
      return this.menuView.getItemTextAppearanceInactive();
   }

   public ColorStateList getItemTextColor() {
      return this.menuView.getItemTextColor();
   }

   public int getLabelVisibilityMode() {
      return this.menuView.getLabelVisibilityMode();
   }

   public abstract int getMaxItemCount();

   public Menu getMenu() {
      return this.menu;
   }

   public MenuView getMenuView() {
      return this.menuView;
   }

   public BadgeDrawable getOrCreateBadge(int var1) {
      return this.menuView.getOrCreateBadge(var1);
   }

   public NavigationBarPresenter getPresenter() {
      return this.presenter;
   }

   public int getSelectedItemId() {
      return this.menuView.getSelectedItemId();
   }

   public void inflateMenu(int var1) {
      this.presenter.setUpdateSuspended(true);
      this.getMenuInflater().inflate(var1, this.menu);
      this.presenter.setUpdateSuspended(false);
      this.presenter.updateMenuView(true);
   }

   public boolean isItemActiveIndicatorEnabled() {
      return this.menuView.getItemActiveIndicatorEnabled();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof NavigationBarView.SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         NavigationBarView.SavedState var2 = (NavigationBarView.SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.menu.restorePresenterStates(var2.menuPresenterState);
      }
   }

   protected Parcelable onSaveInstanceState() {
      NavigationBarView.SavedState var1 = new NavigationBarView.SavedState(super.onSaveInstanceState());
      var1.menuPresenterState = new Bundle();
      this.menu.savePresenterStates(var1.menuPresenterState);
      return var1;
   }

   public void removeBadge(int var1) {
      this.menuView.removeBadge(var1);
   }

   public void setElevation(float var1) {
      if (VERSION.SDK_INT >= 21) {
         super.setElevation(var1);
      }

      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setItemActiveIndicatorColor(ColorStateList var1) {
      this.menuView.setItemActiveIndicatorColor(var1);
   }

   public void setItemActiveIndicatorEnabled(boolean var1) {
      this.menuView.setItemActiveIndicatorEnabled(var1);
   }

   public void setItemActiveIndicatorHeight(int var1) {
      this.menuView.setItemActiveIndicatorHeight(var1);
   }

   public void setItemActiveIndicatorMarginHorizontal(int var1) {
      this.menuView.setItemActiveIndicatorMarginHorizontal(var1);
   }

   public void setItemActiveIndicatorShapeAppearance(ShapeAppearanceModel var1) {
      this.menuView.setItemActiveIndicatorShapeAppearance(var1);
   }

   public void setItemActiveIndicatorWidth(int var1) {
      this.menuView.setItemActiveIndicatorWidth(var1);
   }

   public void setItemBackground(Drawable var1) {
      this.menuView.setItemBackground(var1);
      this.itemRippleColor = null;
   }

   public void setItemBackgroundResource(int var1) {
      this.menuView.setItemBackgroundRes(var1);
      this.itemRippleColor = null;
   }

   public void setItemIconSize(int var1) {
      this.menuView.setItemIconSize(var1);
   }

   public void setItemIconSizeRes(int var1) {
      this.setItemIconSize(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconTintList(ColorStateList var1) {
      this.menuView.setIconTintList(var1);
   }

   public void setItemOnTouchListener(int var1, OnTouchListener var2) {
      this.menuView.setItemOnTouchListener(var1, var2);
   }

   public void setItemPaddingBottom(int var1) {
      this.menuView.setItemPaddingBottom(var1);
   }

   public void setItemPaddingTop(int var1) {
      this.menuView.setItemPaddingTop(var1);
   }

   public void setItemRippleColor(ColorStateList var1) {
      if (this.itemRippleColor == var1) {
         if (var1 == null && this.menuView.getItemBackground() != null) {
            this.menuView.setItemBackground(null);
         }
      } else {
         this.itemRippleColor = var1;
         if (var1 == null) {
            this.menuView.setItemBackground(null);
         } else {
            var1 = RippleUtils.convertToRippleDrawableColor(var1);
            if (VERSION.SDK_INT >= 21) {
               this.menuView.setItemBackground(new RippleDrawable(var1, null, null));
            } else {
               GradientDrawable var2 = new GradientDrawable();
               var2.setCornerRadius(1.0E-5F);
               Drawable var4 = DrawableCompat.wrap(var2);
               DrawableCompat.setTintList(var4, var1);
               this.menuView.setItemBackground(var4);
            }
         }
      }
   }

   public void setItemTextAppearanceActive(int var1) {
      this.menuView.setItemTextAppearanceActive(var1);
   }

   public void setItemTextAppearanceInactive(int var1) {
      this.menuView.setItemTextAppearanceInactive(var1);
   }

   public void setItemTextColor(ColorStateList var1) {
      this.menuView.setItemTextColor(var1);
   }

   public void setLabelVisibilityMode(int var1) {
      if (this.menuView.getLabelVisibilityMode() != var1) {
         this.menuView.setLabelVisibilityMode(var1);
         this.presenter.updateMenuView(false);
      }
   }

   public void setOnItemReselectedListener(NavigationBarView.OnItemReselectedListener var1) {
      this.reselectedListener = var1;
   }

   public void setOnItemSelectedListener(NavigationBarView.OnItemSelectedListener var1) {
      this.selectedListener = var1;
   }

   public void setSelectedItemId(int var1) {
      MenuItem var2 = this.menu.findItem(var1);
      if (var2 != null && !this.menu.performItemAction(var2, this.presenter, 0)) {
         var2.setChecked(true);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface LabelVisibility {
   }

   public interface OnItemReselectedListener {
      void onNavigationItemReselected(MenuItem var1);
   }

   public interface OnItemSelectedListener {
      boolean onNavigationItemSelected(MenuItem var1);
   }

   static class SavedState extends AbsSavedState {
      public static final Creator<NavigationBarView.SavedState> CREATOR = new ClassLoaderCreator<NavigationBarView.SavedState>() {
         public NavigationBarView.SavedState createFromParcel(Parcel var1) {
            return new NavigationBarView.SavedState(var1, null);
         }

         public NavigationBarView.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new NavigationBarView.SavedState(var1, var2);
         }

         public NavigationBarView.SavedState[] newArray(int var1) {
            return new NavigationBarView.SavedState[var1];
         }
      };
      Bundle menuPresenterState;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         ClassLoader var3 = var2;
         if (var2 == null) {
            var3 = this.getClass().getClassLoader();
         }

         this.readFromParcel(var1, var3);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      private void readFromParcel(Parcel var1, ClassLoader var2) {
         this.menuPresenterState = var1.readBundle(var2);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeBundle(this.menuPresenterState);
      }
   }
}

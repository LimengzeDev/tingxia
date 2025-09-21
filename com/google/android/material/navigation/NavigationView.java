package com.google.android.material.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import androidx.appcompat.R.attr;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.R;
import com.google.android.material.internal.ContextUtils;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.shape.ShapeAppearancePathProvider;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class NavigationView extends ScrimInsetsFrameLayout {
   private static final int[] CHECKED_STATE_SET = new int[]{16842912};
   private static final int DEF_STYLE_RES = R.style.Widget_Design_NavigationView;
   private static final int[] DISABLED_STATE_SET = new int[]{-16842910};
   private static final int PRESENTER_NAVIGATION_VIEW_ID = 1;
   private boolean bottomInsetScrimEnabled;
   private int drawerLayoutCornerSize;
   private int layoutGravity;
   NavigationView.OnNavigationItemSelectedListener listener;
   private final int maxWidth;
   private final NavigationMenu menu;
   private MenuInflater menuInflater;
   private OnGlobalLayoutListener onGlobalLayoutListener;
   private final NavigationMenuPresenter presenter;
   private final RectF shapeClipBounds;
   private Path shapeClipPath;
   private final int[] tmpLocation;
   private boolean topInsetScrimEnabled;

   public NavigationView(Context var1) {
      this(var1, null);
   }

   public NavigationView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.navigationViewStyle);
   }

   public NavigationView(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      NavigationMenuPresenter var13 = new NavigationMenuPresenter();
      this.presenter = var13;
      this.tmpLocation = new int[2];
      this.topInsetScrimEnabled = true;
      this.bottomInsetScrimEnabled = true;
      this.layoutGravity = 0;
      this.drawerLayoutCornerSize = 0;
      this.shapeClipBounds = new RectF();
      Context var12 = this.getContext();
      NavigationMenu var10 = new NavigationMenu(var12);
      this.menu = var10;
      TintTypedArray var11 = ThemeEnforcement.obtainTintedStyledAttributes(var12, var2, R.styleable.NavigationView, var3, var4);
      if (var11.hasValue(R.styleable.NavigationView_android_background)) {
         ViewCompat.setBackground(this, var11.getDrawable(R.styleable.NavigationView_android_background));
      }

      this.drawerLayoutCornerSize = var11.getDimensionPixelSize(R.styleable.NavigationView_drawerLayoutCornerSize, 0);
      this.layoutGravity = var11.getInt(R.styleable.NavigationView_android_layout_gravity, 0);
      if (this.getBackground() == null || this.getBackground() instanceof ColorDrawable) {
         ShapeAppearanceModel var18 = ShapeAppearanceModel.builder(var12, var2, var3, var4).build();
         Drawable var14 = this.getBackground();
         MaterialShapeDrawable var19 = new MaterialShapeDrawable(var18);
         if (var14 instanceof ColorDrawable) {
            var19.setFillColor(ColorStateList.valueOf(((ColorDrawable)var14).getColor()));
         }

         var19.initializeElevationOverlay(var12);
         ViewCompat.setBackground(this, var19);
      }

      if (var11.hasValue(R.styleable.NavigationView_elevation)) {
         this.setElevation((float)var11.getDimensionPixelSize(R.styleable.NavigationView_elevation, 0));
      }

      this.setFitsSystemWindows(var11.getBoolean(R.styleable.NavigationView_android_fitsSystemWindows, false));
      this.maxWidth = var11.getDimensionPixelSize(R.styleable.NavigationView_android_maxWidth, 0);
      boolean var6 = var11.hasValue(R.styleable.NavigationView_subheaderColor);
      Object var8 = null;
      ColorStateList var15;
      if (var6) {
         var15 = var11.getColorStateList(R.styleable.NavigationView_subheaderColor);
      } else {
         var15 = null;
      }

      if (var11.hasValue(R.styleable.NavigationView_subheaderTextAppearance)) {
         var3 = var11.getResourceId(R.styleable.NavigationView_subheaderTextAppearance, 0);
      } else {
         var3 = 0;
      }

      ColorStateList var20 = var15;
      if (var3 == 0) {
         var20 = var15;
         if (var15 == null) {
            var20 = this.createDefaultColorStateList(16842808);
         }
      }

      ColorStateList var7;
      if (var11.hasValue(R.styleable.NavigationView_itemIconTint)) {
         var7 = var11.getColorStateList(R.styleable.NavigationView_itemIconTint);
      } else {
         var7 = this.createDefaultColorStateList(16842808);
      }

      if (var11.hasValue(R.styleable.NavigationView_itemTextAppearance)) {
         var4 = var11.getResourceId(R.styleable.NavigationView_itemTextAppearance, 0);
      } else {
         var4 = 0;
      }

      if (var11.hasValue(R.styleable.NavigationView_itemIconSize)) {
         this.setItemIconSize(var11.getDimensionPixelSize(R.styleable.NavigationView_itemIconSize, 0));
      }

      ColorStateList var16 = (ColorStateList)var8;
      if (var11.hasValue(R.styleable.NavigationView_itemTextColor)) {
         var16 = var11.getColorStateList(R.styleable.NavigationView_itemTextColor);
      }

      var8 = var16;
      if (var4 == 0) {
         var8 = var16;
         if (var16 == null) {
            var8 = this.createDefaultColorStateList(16842806);
         }
      }

      Drawable var9 = var11.getDrawable(R.styleable.NavigationView_itemBackground);
      Drawable var17 = var9;
      if (var9 == null) {
         var17 = var9;
         if (this.hasShapeAppearance(var11)) {
            var17 = this.createDefaultItemBackground(var11);
         }
      }

      if (var11.hasValue(R.styleable.NavigationView_itemHorizontalPadding)) {
         this.setItemHorizontalPadding(var11.getDimensionPixelSize(R.styleable.NavigationView_itemHorizontalPadding, 0));
      }

      if (var11.hasValue(R.styleable.NavigationView_itemVerticalPadding)) {
         this.setItemVerticalPadding(var11.getDimensionPixelSize(R.styleable.NavigationView_itemVerticalPadding, 0));
      }

      this.setDividerInsetStart(var11.getDimensionPixelSize(R.styleable.NavigationView_dividerInsetStart, 0));
      this.setDividerInsetEnd(var11.getDimensionPixelSize(R.styleable.NavigationView_dividerInsetEnd, 0));
      this.setSubheaderInsetStart(var11.getDimensionPixelSize(R.styleable.NavigationView_subheaderInsetStart, 0));
      this.setSubheaderInsetEnd(var11.getDimensionPixelSize(R.styleable.NavigationView_subheaderInsetEnd, 0));
      this.setTopInsetScrimEnabled(var11.getBoolean(R.styleable.NavigationView_topInsetScrimEnabled, this.topInsetScrimEnabled));
      this.setBottomInsetScrimEnabled(var11.getBoolean(R.styleable.NavigationView_bottomInsetScrimEnabled, this.bottomInsetScrimEnabled));
      int var5 = var11.getDimensionPixelSize(R.styleable.NavigationView_itemIconPadding, 0);
      this.setItemMaxLines(var11.getInt(R.styleable.NavigationView_itemMaxLines, 1));
      var10.setCallback(new Callback(this) {
         final NavigationView this$0;

         {
            this.this$0 = var1;
         }

         public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
            boolean var3;
            if (this.this$0.listener != null && this.this$0.listener.onNavigationItemSelected(var2)) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }

         public void onMenuModeChange(MenuBuilder var1) {
         }
      });
      var13.setId(1);
      var13.initForMenu(var12, var10);
      if (var3 != 0) {
         var13.setSubheaderTextAppearance(var3);
      }

      var13.setSubheaderColor(var20);
      var13.setItemIconTintList(var7);
      var13.setOverScrollMode(this.getOverScrollMode());
      if (var4 != 0) {
         var13.setItemTextAppearance(var4);
      }

      var13.setItemTextColor((ColorStateList)var8);
      var13.setItemBackground(var17);
      var13.setItemIconPadding(var5);
      var10.addMenuPresenter(var13);
      this.addView((View)var13.getMenuView(this));
      if (var11.hasValue(R.styleable.NavigationView_menu)) {
         this.inflateMenu(var11.getResourceId(R.styleable.NavigationView_menu, 0));
      }

      if (var11.hasValue(R.styleable.NavigationView_headerLayout)) {
         this.inflateHeaderView(var11.getResourceId(R.styleable.NavigationView_headerLayout, 0));
      }

      var11.recycle();
      this.setupInsetScrimsListener();
   }

   private ColorStateList createDefaultColorStateList(int var1) {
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
            int[] var9 = DISABLED_STATE_SET;
            int[] var7 = CHECKED_STATE_SET;
            int[] var6 = EMPTY_STATE_SET;
            int var3 = var4.getColorForState(var9, var1);
            return new ColorStateList(new int[][]{var9, var7, var6}, new int[]{var3, var2, var1});
         }
      }
   }

   private final Drawable createDefaultItemBackground(TintTypedArray var1) {
      int var2 = var1.getResourceId(R.styleable.NavigationView_itemShapeAppearance, 0);
      int var3 = var1.getResourceId(R.styleable.NavigationView_itemShapeAppearanceOverlay, 0);
      MaterialShapeDrawable var4 = new MaterialShapeDrawable(ShapeAppearanceModel.builder(this.getContext(), var2, var3).build());
      var4.setFillColor(MaterialResources.getColorStateList(this.getContext(), var1, R.styleable.NavigationView_itemShapeFillColor));
      return new InsetDrawable(
         var4,
         var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetStart, 0),
         var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetTop, 0),
         var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetEnd, 0),
         var1.getDimensionPixelSize(R.styleable.NavigationView_itemShapeInsetBottom, 0)
      );
   }

   private MenuInflater getMenuInflater() {
      if (this.menuInflater == null) {
         this.menuInflater = new SupportMenuInflater(this.getContext());
      }

      return this.menuInflater;
   }

   private boolean hasShapeAppearance(TintTypedArray var1) {
      boolean var2;
      if (!var1.hasValue(R.styleable.NavigationView_itemShapeAppearance) && !var1.hasValue(R.styleable.NavigationView_itemShapeAppearanceOverlay)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void maybeUpdateCornerSizeForDrawerLayout(int var1, int var2) {
      if (this.getParent() instanceof DrawerLayout && this.drawerLayoutCornerSize > 0 && this.getBackground() instanceof MaterialShapeDrawable) {
         MaterialShapeDrawable var4 = (MaterialShapeDrawable)this.getBackground();
         ShapeAppearanceModel.Builder var3 = var4.getShapeAppearanceModel().toBuilder();
         if (GravityCompat.getAbsoluteGravity(this.layoutGravity, ViewCompat.getLayoutDirection(this)) == 3) {
            var3.setTopRightCornerSize((float)this.drawerLayoutCornerSize);
            var3.setBottomRightCornerSize((float)this.drawerLayoutCornerSize);
         } else {
            var3.setTopLeftCornerSize((float)this.drawerLayoutCornerSize);
            var3.setBottomLeftCornerSize((float)this.drawerLayoutCornerSize);
         }

         var4.setShapeAppearanceModel(var3.build());
         if (this.shapeClipPath == null) {
            this.shapeClipPath = new Path();
         }

         this.shapeClipPath.reset();
         this.shapeClipBounds.set(0.0F, 0.0F, (float)var1, (float)var2);
         ShapeAppearancePathProvider.getInstance()
            .calculatePath(var4.getShapeAppearanceModel(), var4.getInterpolation(), this.shapeClipBounds, this.shapeClipPath);
         this.invalidate();
      } else {
         this.shapeClipPath = null;
         this.shapeClipBounds.setEmpty();
      }
   }

   private void setupInsetScrimsListener() {
      this.onGlobalLayoutListener = new OnGlobalLayoutListener(this) {
         final NavigationView this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            NavigationView var5 = this.this$0;
            var5.getLocationOnScreen(var5.tmpLocation);
            int[] var8 = this.this$0.tmpLocation;
            boolean var4 = true;
            boolean var3;
            if (var8[1] == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.this$0.presenter.setBehindStatusBar(var3);
            var5 = this.this$0;
            if (var3 && var5.isTopInsetScrimEnabled()) {
               var3 = true;
            } else {
               var3 = false;
            }

            var5.setDrawTopInsetForeground(var3);
            Activity var10 = ContextUtils.getActivity(this.this$0.getContext());
            if (var10 != null && VERSION.SDK_INT >= 21) {
               boolean var1;
               if (var10.findViewById(16908290).getHeight() == this.this$0.getHeight()) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               boolean var2;
               if (Color.alpha(var10.getWindow().getNavigationBarColor()) != 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var5 = this.this$0;
               if (var1 && var2 && var5.isBottomInsetScrimEnabled()) {
                  var3 = var4;
               } else {
                  var3 = false;
               }

               var5.setDrawBottomInsetForeground(var3);
            }
         }
      };
      this.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
   }

   public void addHeaderView(View var1) {
      this.presenter.addHeaderView(var1);
   }

   protected void dispatchDraw(Canvas var1) {
      if (this.shapeClipPath == null) {
         super.dispatchDraw(var1);
      } else {
         int var2 = var1.save();
         var1.clipPath(this.shapeClipPath);
         super.dispatchDraw(var1);
         var1.restoreToCount(var2);
      }
   }

   public MenuItem getCheckedItem() {
      return this.presenter.getCheckedItem();
   }

   public int getDividerInsetEnd() {
      return this.presenter.getDividerInsetEnd();
   }

   public int getDividerInsetStart() {
      return this.presenter.getDividerInsetStart();
   }

   public int getHeaderCount() {
      return this.presenter.getHeaderCount();
   }

   public View getHeaderView(int var1) {
      return this.presenter.getHeaderView(var1);
   }

   public Drawable getItemBackground() {
      return this.presenter.getItemBackground();
   }

   public int getItemHorizontalPadding() {
      return this.presenter.getItemHorizontalPadding();
   }

   public int getItemIconPadding() {
      return this.presenter.getItemIconPadding();
   }

   public ColorStateList getItemIconTintList() {
      return this.presenter.getItemTintList();
   }

   public int getItemMaxLines() {
      return this.presenter.getItemMaxLines();
   }

   public ColorStateList getItemTextColor() {
      return this.presenter.getItemTextColor();
   }

   public int getItemVerticalPadding() {
      return this.presenter.getItemVerticalPadding();
   }

   public Menu getMenu() {
      return this.menu;
   }

   public int getSubheaderInsetEnd() {
      return this.presenter.getSubheaderInsetEnd();
   }

   public int getSubheaderInsetStart() {
      return this.presenter.getSubheaderInsetStart();
   }

   public View inflateHeaderView(int var1) {
      return this.presenter.inflateHeaderView(var1);
   }

   public void inflateMenu(int var1) {
      this.presenter.setUpdateSuspended(true);
      this.getMenuInflater().inflate(var1, this.menu);
      this.presenter.setUpdateSuspended(false);
      this.presenter.updateMenuView(false);
   }

   public boolean isBottomInsetScrimEnabled() {
      return this.bottomInsetScrimEnabled;
   }

   public boolean isTopInsetScrimEnabled() {
      return this.topInsetScrimEnabled;
   }

   @Override
   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   @Override
   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      if (VERSION.SDK_INT < 16) {
         this.getViewTreeObserver().removeGlobalOnLayoutListener(this.onGlobalLayoutListener);
      } else {
         this.getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
      }
   }

   @Override
   protected void onInsetsChanged(WindowInsetsCompat var1) {
      this.presenter.dispatchApplyWindowInsets(var1);
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      if (var3 != Integer.MIN_VALUE) {
         if (var3 == 0) {
            var1 = MeasureSpec.makeMeasureSpec(this.maxWidth, 1073741824);
         }
      } else {
         var1 = MeasureSpec.makeMeasureSpec(Math.min(MeasureSpec.getSize(var1), this.maxWidth), 1073741824);
      }

      super.onMeasure(var1, var2);
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof NavigationView.SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         NavigationView.SavedState var2 = (NavigationView.SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         this.menu.restorePresenterStates(var2.menuState);
      }
   }

   protected Parcelable onSaveInstanceState() {
      NavigationView.SavedState var1 = new NavigationView.SavedState(super.onSaveInstanceState());
      var1.menuState = new Bundle();
      this.menu.savePresenterStates(var1.menuState);
      return var1;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.maybeUpdateCornerSizeForDrawerLayout(var1, var2);
   }

   public void removeHeaderView(View var1) {
      this.presenter.removeHeaderView(var1);
   }

   public void setBottomInsetScrimEnabled(boolean var1) {
      this.bottomInsetScrimEnabled = var1;
   }

   public void setCheckedItem(int var1) {
      MenuItem var2 = this.menu.findItem(var1);
      if (var2 != null) {
         this.presenter.setCheckedItem((MenuItemImpl)var2);
      }
   }

   public void setCheckedItem(MenuItem var1) {
      var1 = this.menu.findItem(var1.getItemId());
      if (var1 != null) {
         this.presenter.setCheckedItem((MenuItemImpl)var1);
      } else {
         throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
      }
   }

   public void setDividerInsetEnd(int var1) {
      this.presenter.setDividerInsetEnd(var1);
   }

   public void setDividerInsetStart(int var1) {
      this.presenter.setDividerInsetStart(var1);
   }

   public void setElevation(float var1) {
      if (VERSION.SDK_INT >= 21) {
         super.setElevation(var1);
      }

      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setItemBackground(Drawable var1) {
      this.presenter.setItemBackground(var1);
   }

   public void setItemBackgroundResource(int var1) {
      this.setItemBackground(ContextCompat.getDrawable(this.getContext(), var1));
   }

   public void setItemHorizontalPadding(int var1) {
      this.presenter.setItemHorizontalPadding(var1);
   }

   public void setItemHorizontalPaddingResource(int var1) {
      this.presenter.setItemHorizontalPadding(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconPadding(int var1) {
      this.presenter.setItemIconPadding(var1);
   }

   public void setItemIconPaddingResource(int var1) {
      this.presenter.setItemIconPadding(this.getResources().getDimensionPixelSize(var1));
   }

   public void setItemIconSize(int var1) {
      this.presenter.setItemIconSize(var1);
   }

   public void setItemIconTintList(ColorStateList var1) {
      this.presenter.setItemIconTintList(var1);
   }

   public void setItemMaxLines(int var1) {
      this.presenter.setItemMaxLines(var1);
   }

   public void setItemTextAppearance(int var1) {
      this.presenter.setItemTextAppearance(var1);
   }

   public void setItemTextColor(ColorStateList var1) {
      this.presenter.setItemTextColor(var1);
   }

   public void setItemVerticalPadding(int var1) {
      this.presenter.setItemVerticalPadding(var1);
   }

   public void setItemVerticalPaddingResource(int var1) {
      this.presenter.setItemVerticalPadding(this.getResources().getDimensionPixelSize(var1));
   }

   public void setNavigationItemSelectedListener(NavigationView.OnNavigationItemSelectedListener var1) {
      this.listener = var1;
   }

   public void setOverScrollMode(int var1) {
      super.setOverScrollMode(var1);
      NavigationMenuPresenter var2 = this.presenter;
      if (var2 != null) {
         var2.setOverScrollMode(var1);
      }
   }

   public void setSubheaderInsetEnd(int var1) {
      this.presenter.setSubheaderInsetStart(var1);
   }

   public void setSubheaderInsetStart(int var1) {
      this.presenter.setSubheaderInsetStart(var1);
   }

   public void setTopInsetScrimEnabled(boolean var1) {
      this.topInsetScrimEnabled = var1;
   }

   public interface OnNavigationItemSelectedListener {
      boolean onNavigationItemSelected(MenuItem var1);
   }

   public static class SavedState extends AbsSavedState {
      public static final Creator<NavigationView.SavedState> CREATOR = new ClassLoaderCreator<NavigationView.SavedState>() {
         public NavigationView.SavedState createFromParcel(Parcel var1) {
            return new NavigationView.SavedState(var1, null);
         }

         public NavigationView.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new NavigationView.SavedState(var1, var2);
         }

         public NavigationView.SavedState[] newArray(int var1) {
            return new NavigationView.SavedState[var1];
         }
      };
      public Bundle menuState;

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.menuState = var1.readBundle(var2);
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeBundle(this.menuState);
      }
   }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.CollapsibleActionView;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.GravityCompat;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.MenuHost;
import androidx.core.view.MenuHostHelper;
import androidx.core.view.MenuProvider;
import androidx.core.view.ViewCompat;
import androidx.customview.view.AbsSavedState;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.List;

public class Toolbar extends ViewGroup implements MenuHost {
   private static final String TAG = "Toolbar";
   private MenuPresenter.Callback mActionMenuPresenterCallback;
   int mButtonGravity;
   ImageButton mCollapseButtonView;
   private CharSequence mCollapseDescription;
   private Drawable mCollapseIcon;
   private boolean mCollapsible;
   private int mContentInsetEndWithActions;
   private int mContentInsetStartWithNavigation;
   private RtlSpacingHelper mContentInsets;
   private boolean mEatingHover;
   private boolean mEatingTouch;
   View mExpandedActionView;
   private Toolbar.ExpandedActionViewMenuPresenter mExpandedMenuPresenter;
   private int mGravity = 8388627;
   private final ArrayList<View> mHiddenViews;
   private ImageView mLogoView;
   private int mMaxButtonHeight;
   private MenuBuilder.Callback mMenuBuilderCallback;
   final MenuHostHelper mMenuHostHelper;
   private ActionMenuView mMenuView;
   private final ActionMenuView.OnMenuItemClickListener mMenuViewItemClickListener;
   private ImageButton mNavButtonView;
   Toolbar.OnMenuItemClickListener mOnMenuItemClickListener;
   private ActionMenuPresenter mOuterActionMenuPresenter;
   private Context mPopupContext;
   private int mPopupTheme;
   private ArrayList<MenuItem> mProvidedMenuItems;
   private final Runnable mShowOverflowMenuRunnable;
   private CharSequence mSubtitleText;
   private int mSubtitleTextAppearance;
   private ColorStateList mSubtitleTextColor;
   private TextView mSubtitleTextView;
   private final int[] mTempMargins;
   private final ArrayList<View> mTempViews = new ArrayList<>();
   private int mTitleMarginBottom;
   private int mTitleMarginEnd;
   private int mTitleMarginStart;
   private int mTitleMarginTop;
   private CharSequence mTitleText;
   private int mTitleTextAppearance;
   private ColorStateList mTitleTextColor;
   private TextView mTitleTextView;
   private ToolbarWidgetWrapper mWrapper;

   public Toolbar(Context var1) {
      this(var1, null);
   }

   public Toolbar(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.toolbarStyle);
   }

   public Toolbar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mHiddenViews = new ArrayList<>();
      this.mTempMargins = new int[2];
      this.mMenuHostHelper = new MenuHostHelper(new Toolbar$$ExternalSyntheticLambda0(this));
      this.mProvidedMenuItems = new ArrayList<>();
      this.mMenuViewItemClickListener = new ActionMenuView.OnMenuItemClickListener(this) {
         final Toolbar this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean onMenuItemClick(MenuItem var1) {
            if (this.this$0.mMenuHostHelper.onMenuItemSelected(var1)) {
               return true;
            } else {
               return this.this$0.mOnMenuItemClickListener != null ? this.this$0.mOnMenuItemClickListener.onMenuItemClick(var1) : false;
            }
         }
      };
      this.mShowOverflowMenuRunnable = new Runnable(this) {
         final Toolbar this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.showOverflowMenu();
         }
      };
      TintTypedArray var7 = TintTypedArray.obtainStyledAttributes(this.getContext(), var2, R.styleable.Toolbar, var3, 0);
      ViewCompat.saveAttributeDataForStyleable(this, var1, R.styleable.Toolbar, var2, var7.getWrappedTypeArray(), var3, 0);
      this.mTitleTextAppearance = var7.getResourceId(R.styleable.Toolbar_titleTextAppearance, 0);
      this.mSubtitleTextAppearance = var7.getResourceId(R.styleable.Toolbar_subtitleTextAppearance, 0);
      this.mGravity = var7.getInteger(R.styleable.Toolbar_android_gravity, this.mGravity);
      this.mButtonGravity = var7.getInteger(R.styleable.Toolbar_buttonGravity, 48);
      int var4 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMargin, 0);
      var3 = var4;
      if (var7.hasValue(R.styleable.Toolbar_titleMargins)) {
         var3 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMargins, var4);
      }

      this.mTitleMarginBottom = var3;
      this.mTitleMarginTop = var3;
      this.mTitleMarginEnd = var3;
      this.mTitleMarginStart = var3;
      var3 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginStart, -1);
      if (var3 >= 0) {
         this.mTitleMarginStart = var3;
      }

      var3 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginEnd, -1);
      if (var3 >= 0) {
         this.mTitleMarginEnd = var3;
      }

      var3 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginTop, -1);
      if (var3 >= 0) {
         this.mTitleMarginTop = var3;
      }

      var3 = var7.getDimensionPixelOffset(R.styleable.Toolbar_titleMarginBottom, -1);
      if (var3 >= 0) {
         this.mTitleMarginBottom = var3;
      }

      this.mMaxButtonHeight = var7.getDimensionPixelSize(R.styleable.Toolbar_maxButtonHeight, -1);
      int var5 = var7.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
      var4 = var7.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
      int var6 = var7.getDimensionPixelSize(R.styleable.Toolbar_contentInsetLeft, 0);
      var3 = var7.getDimensionPixelSize(R.styleable.Toolbar_contentInsetRight, 0);
      this.ensureContentInsets();
      this.mContentInsets.setAbsolute(var6, var3);
      if (var5 != Integer.MIN_VALUE || var4 != Integer.MIN_VALUE) {
         this.mContentInsets.setRelative(var5, var4);
      }

      this.mContentInsetStartWithNavigation = var7.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
      this.mContentInsetEndWithActions = var7.getDimensionPixelOffset(R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
      this.mCollapseIcon = var7.getDrawable(R.styleable.Toolbar_collapseIcon);
      this.mCollapseDescription = var7.getText(R.styleable.Toolbar_collapseContentDescription);
      CharSequence var8 = var7.getText(R.styleable.Toolbar_title);
      if (!TextUtils.isEmpty(var8)) {
         this.setTitle(var8);
      }

      CharSequence var9 = var7.getText(R.styleable.Toolbar_subtitle);
      if (!TextUtils.isEmpty(var9)) {
         this.setSubtitle(var9);
      }

      this.mPopupContext = this.getContext();
      this.setPopupTheme(var7.getResourceId(R.styleable.Toolbar_popupTheme, 0));
      Drawable var10 = var7.getDrawable(R.styleable.Toolbar_navigationIcon);
      if (var10 != null) {
         this.setNavigationIcon(var10);
      }

      CharSequence var11 = var7.getText(R.styleable.Toolbar_navigationContentDescription);
      if (!TextUtils.isEmpty(var11)) {
         this.setNavigationContentDescription(var11);
      }

      Drawable var12 = var7.getDrawable(R.styleable.Toolbar_logo);
      if (var12 != null) {
         this.setLogo(var12);
      }

      CharSequence var13 = var7.getText(R.styleable.Toolbar_logoDescription);
      if (!TextUtils.isEmpty(var13)) {
         this.setLogoDescription(var13);
      }

      if (var7.hasValue(R.styleable.Toolbar_titleTextColor)) {
         this.setTitleTextColor(var7.getColorStateList(R.styleable.Toolbar_titleTextColor));
      }

      if (var7.hasValue(R.styleable.Toolbar_subtitleTextColor)) {
         this.setSubtitleTextColor(var7.getColorStateList(R.styleable.Toolbar_subtitleTextColor));
      }

      if (var7.hasValue(R.styleable.Toolbar_menu)) {
         this.inflateMenu(var7.getResourceId(R.styleable.Toolbar_menu, 0));
      }

      var7.recycle();
   }

   private void addCustomViewsWithGravity(List<View> var1, int var2) {
      int var3 = ViewCompat.getLayoutDirection(this);
      byte var4 = 0;
      boolean var11;
      if (var3 == 1) {
         var11 = true;
      } else {
         var11 = false;
      }

      int var6 = this.getChildCount();
      int var5 = GravityCompat.getAbsoluteGravity(var2, ViewCompat.getLayoutDirection(this));
      var1.clear();
      var2 = var4;
      if (var11) {
         for (int var10 = var6 - 1; var10 >= 0; var10--) {
            View var12 = this.getChildAt(var10);
            Toolbar.LayoutParams var13 = (Toolbar.LayoutParams)var12.getLayoutParams();
            if (var13.mViewType == 0 && this.shouldLayout(var12) && this.getChildHorizontalGravity(var13.gravity) == var5) {
               var1.add(var12);
            }
         }
      } else {
         for (; var2 < var6; var2++) {
            View var8 = this.getChildAt(var2);
            Toolbar.LayoutParams var7 = (Toolbar.LayoutParams)var8.getLayoutParams();
            if (var7.mViewType == 0 && this.shouldLayout(var8) && this.getChildHorizontalGravity(var7.gravity) == var5) {
               var1.add(var8);
            }
         }
      }
   }

   private void addSystemView(View var1, boolean var2) {
      android.view.ViewGroup.LayoutParams var3 = var1.getLayoutParams();
      Toolbar.LayoutParams var4;
      if (var3 == null) {
         var4 = this.generateDefaultLayoutParams();
      } else if (!this.checkLayoutParams(var3)) {
         var4 = this.generateLayoutParams(var3);
      } else {
         var4 = (Toolbar.LayoutParams)var3;
      }

      var4.mViewType = 1;
      if (var2 && this.mExpandedActionView != null) {
         var1.setLayoutParams(var4);
         this.mHiddenViews.add(var1);
      } else {
         this.addView(var1, var4);
      }
   }

   private void ensureContentInsets() {
      if (this.mContentInsets == null) {
         this.mContentInsets = new RtlSpacingHelper();
      }
   }

   private void ensureLogoView() {
      if (this.mLogoView == null) {
         this.mLogoView = new AppCompatImageView(this.getContext());
      }
   }

   private void ensureMenu() {
      this.ensureMenuView();
      if (this.mMenuView.peekMenu() == null) {
         MenuBuilder var1 = (MenuBuilder)this.mMenuView.getMenu();
         if (this.mExpandedMenuPresenter == null) {
            this.mExpandedMenuPresenter = new Toolbar.ExpandedActionViewMenuPresenter(this);
         }

         this.mMenuView.setExpandedActionViewsExclusive(true);
         var1.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
      }
   }

   private void ensureMenuView() {
      if (this.mMenuView == null) {
         ActionMenuView var1 = new ActionMenuView(this.getContext());
         this.mMenuView = var1;
         var1.setPopupTheme(this.mPopupTheme);
         this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
         this.mMenuView.setMenuCallbacks(this.mActionMenuPresenterCallback, this.mMenuBuilderCallback);
         Toolbar.LayoutParams var2 = this.generateDefaultLayoutParams();
         var2.gravity = 8388613 | this.mButtonGravity & 112;
         this.mMenuView.setLayoutParams(var2);
         this.addSystemView(this.mMenuView, false);
      }
   }

   private void ensureNavButtonView() {
      if (this.mNavButtonView == null) {
         this.mNavButtonView = new AppCompatImageButton(this.getContext(), null, R.attr.toolbarNavigationButtonStyle);
         Toolbar.LayoutParams var1 = this.generateDefaultLayoutParams();
         var1.gravity = 8388611 | this.mButtonGravity & 112;
         this.mNavButtonView.setLayoutParams(var1);
      }
   }

   private int getChildHorizontalGravity(int var1) {
      int var2 = ViewCompat.getLayoutDirection(this);
      int var3 = GravityCompat.getAbsoluteGravity(var1, var2) & 7;
      if (var3 != 1) {
         byte var4 = 3;
         if (var3 != 3 && var3 != 5) {
            if (var2 == 1) {
               var4 = 5;
            }

            return var4;
         }
      }

      return var3;
   }

   private int getChildTop(View var1, int var2) {
      Toolbar.LayoutParams var7 = (Toolbar.LayoutParams)var1.getLayoutParams();
      int var4 = var1.getMeasuredHeight();
      if (var2 > 0) {
         var2 = (var4 - var2) / 2;
      } else {
         var2 = 0;
      }

      int var3 = this.getChildVerticalGravity(var7.gravity);
      if (var3 != 48) {
         if (var3 != 80) {
            int var5 = this.getPaddingTop();
            var2 = this.getPaddingBottom();
            int var6 = this.getHeight();
            var3 = (var6 - var5 - var2 - var4) / 2;
            if (var3 < var7.topMargin) {
               var2 = var7.topMargin;
            } else {
               var4 = var6 - var2 - var4 - var3 - var5;
               var2 = var3;
               if (var4 < var7.bottomMargin) {
                  var2 = Math.max(0, var3 - (var7.bottomMargin - var4));
               }
            }

            return var5 + var2;
         } else {
            return this.getHeight() - this.getPaddingBottom() - var4 - var7.bottomMargin - var2;
         }
      } else {
         return this.getPaddingTop() - var2;
      }
   }

   private int getChildVerticalGravity(int var1) {
      int var2 = var1 & 112;
      var1 = var2;
      if (var2 != 16) {
         var1 = var2;
         if (var2 != 48) {
            var1 = var2;
            if (var2 != 80) {
               var1 = this.mGravity & 112;
            }
         }
      }

      return var1;
   }

   private ArrayList<MenuItem> getCurrentMenuItems() {
      ArrayList var3 = new ArrayList();
      Menu var2 = this.getMenu();

      for (int var1 = 0; var1 < var2.size(); var1++) {
         var3.add(var2.getItem(var1));
      }

      return var3;
   }

   private int getHorizontalMargins(View var1) {
      MarginLayoutParams var2 = (MarginLayoutParams)var1.getLayoutParams();
      return MarginLayoutParamsCompat.getMarginStart(var2) + MarginLayoutParamsCompat.getMarginEnd(var2);
   }

   private MenuInflater getMenuInflater() {
      return new SupportMenuInflater(this.getContext());
   }

   private int getVerticalMargins(View var1) {
      MarginLayoutParams var2 = (MarginLayoutParams)var1.getLayoutParams();
      return var2.topMargin + var2.bottomMargin;
   }

   private int getViewListMeasuredWidth(List<View> var1, int[] var2) {
      int var6 = var2[0];
      int var5 = var2[1];
      int var7 = var1.size();
      int var4 = 0;

      int var3;
      for (var3 = 0; var4 < var7; var4++) {
         View var11 = (View)var1.get(var4);
         Toolbar.LayoutParams var10 = (Toolbar.LayoutParams)var11.getLayoutParams();
         var6 = var10.leftMargin - var6;
         var5 = var10.rightMargin - var5;
         int var8 = Math.max(0, var6);
         int var9 = Math.max(0, var5);
         var6 = Math.max(0, -var6);
         var5 = Math.max(0, -var5);
         var3 += var8 + var11.getMeasuredWidth() + var9;
      }

      return var3;
   }

   private boolean isChildOrHidden(View var1) {
      boolean var2;
      if (var1.getParent() != this && !this.mHiddenViews.contains(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private int layoutChildLeft(View var1, int var2, int[] var3, int var4) {
      Toolbar.LayoutParams var6 = (Toolbar.LayoutParams)var1.getLayoutParams();
      int var5 = var6.leftMargin - var3[0];
      var2 += Math.max(0, var5);
      var3[0] = Math.max(0, -var5);
      var4 = this.getChildTop(var1, var4);
      var5 = var1.getMeasuredWidth();
      var1.layout(var2, var4, var2 + var5, var1.getMeasuredHeight() + var4);
      return var2 + var5 + var6.rightMargin;
   }

   private int layoutChildRight(View var1, int var2, int[] var3, int var4) {
      Toolbar.LayoutParams var6 = (Toolbar.LayoutParams)var1.getLayoutParams();
      int var5 = var6.rightMargin - var3[1];
      var2 -= Math.max(0, var5);
      var3[1] = Math.max(0, -var5);
      var5 = this.getChildTop(var1, var4);
      var4 = var1.getMeasuredWidth();
      var1.layout(var2 - var4, var5, var2, var1.getMeasuredHeight() + var5);
      return var2 - (var4 + var6.leftMargin);
   }

   private int measureChildCollapseMargins(View var1, int var2, int var3, int var4, int var5, int[] var6) {
      MarginLayoutParams var10 = (MarginLayoutParams)var1.getLayoutParams();
      int var7 = var10.leftMargin - var6[0];
      int var8 = var10.rightMargin - var6[1];
      int var9 = Math.max(0, var7) + Math.max(0, var8);
      var6[0] = Math.max(0, -var7);
      var6[1] = Math.max(0, -var8);
      var1.measure(
         getChildMeasureSpec(var2, this.getPaddingLeft() + this.getPaddingRight() + var9 + var3, var10.width),
         getChildMeasureSpec(var4, this.getPaddingTop() + this.getPaddingBottom() + var10.topMargin + var10.bottomMargin + var5, var10.height)
      );
      return var1.getMeasuredWidth() + var9;
   }

   private void measureChildConstrained(View var1, int var2, int var3, int var4, int var5, int var6) {
      MarginLayoutParams var8 = (MarginLayoutParams)var1.getLayoutParams();
      int var7 = getChildMeasureSpec(var2, this.getPaddingLeft() + this.getPaddingRight() + var8.leftMargin + var8.rightMargin + var3, var8.width);
      var3 = getChildMeasureSpec(var4, this.getPaddingTop() + this.getPaddingBottom() + var8.topMargin + var8.bottomMargin + var5, var8.height);
      var4 = MeasureSpec.getMode(var3);
      var2 = var3;
      if (var4 != 1073741824) {
         var2 = var3;
         if (var6 >= 0) {
            var2 = var6;
            if (var4 != 0) {
               var2 = Math.min(MeasureSpec.getSize(var3), var6);
            }

            var2 = MeasureSpec.makeMeasureSpec(var2, 1073741824);
         }
      }

      var1.measure(var7, var2);
   }

   private void onCreateMenu() {
      ArrayList var2 = this.getCurrentMenuItems();
      this.mMenuHostHelper.onCreateMenu(this.getMenu(), this.getMenuInflater());
      ArrayList var1 = this.getCurrentMenuItems();
      var1.removeAll(var2);
      this.mProvidedMenuItems = var1;
   }

   private void postShowOverflowMenu() {
      this.removeCallbacks(this.mShowOverflowMenuRunnable);
      this.post(this.mShowOverflowMenuRunnable);
   }

   private boolean shouldCollapse() {
      if (!this.mCollapsible) {
         return false;
      } else {
         int var2 = this.getChildCount();

         for (int var1 = 0; var1 < var2; var1++) {
            View var3 = this.getChildAt(var1);
            if (this.shouldLayout(var3) && var3.getMeasuredWidth() > 0 && var3.getMeasuredHeight() > 0) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean shouldLayout(View var1) {
      boolean var2;
      if (var1 != null && var1.getParent() == this && var1.getVisibility() != 8) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   void addChildrenForExpandedActionView() {
      for (int var1 = this.mHiddenViews.size() - 1; var1 >= 0; var1--) {
         this.addView(this.mHiddenViews.get(var1));
      }

      this.mHiddenViews.clear();
   }

   @Override
   public void addMenuProvider(MenuProvider var1) {
      this.mMenuHostHelper.addMenuProvider(var1);
   }

   @Override
   public void addMenuProvider(MenuProvider var1, LifecycleOwner var2) {
      this.mMenuHostHelper.addMenuProvider(var1, var2);
   }

   @Override
   public void addMenuProvider(MenuProvider var1, LifecycleOwner var2, Lifecycle.State var3) {
      this.mMenuHostHelper.addMenuProvider(var1, var2, var3);
   }

   public boolean canShowOverflowMenu() {
      if (this.getVisibility() == 0) {
         ActionMenuView var2 = this.mMenuView;
         if (var2 != null && var2.isOverflowReserved()) {
            return true;
         }
      }

      return false;
   }

   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      boolean var2;
      if (super.checkLayoutParams(var1) && var1 instanceof Toolbar.LayoutParams) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void collapseActionView() {
      Toolbar.ExpandedActionViewMenuPresenter var1 = this.mExpandedMenuPresenter;
      MenuItemImpl var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.mCurrentExpandedItem;
      }

      if (var2 != null) {
         var2.collapseActionView();
      }
   }

   public void dismissPopupMenus() {
      ActionMenuView var1 = this.mMenuView;
      if (var1 != null) {
         var1.dismissPopupMenus();
      }
   }

   void ensureCollapseButtonView() {
      if (this.mCollapseButtonView == null) {
         AppCompatImageButton var1 = new AppCompatImageButton(this.getContext(), null, R.attr.toolbarNavigationButtonStyle);
         this.mCollapseButtonView = var1;
         var1.setImageDrawable(this.mCollapseIcon);
         this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
         Toolbar.LayoutParams var2 = this.generateDefaultLayoutParams();
         var2.gravity = 8388611 | this.mButtonGravity & 112;
         var2.mViewType = 2;
         this.mCollapseButtonView.setLayoutParams(var2);
         this.mCollapseButtonView.setOnClickListener(new OnClickListener(this) {
            final Toolbar this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               this.this$0.collapseActionView();
            }
         });
      }
   }

   protected Toolbar.LayoutParams generateDefaultLayoutParams() {
      return new Toolbar.LayoutParams(-2, -2);
   }

   public Toolbar.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new Toolbar.LayoutParams(this.getContext(), var1);
   }

   protected Toolbar.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      if (var1 instanceof Toolbar.LayoutParams) {
         return new Toolbar.LayoutParams((Toolbar.LayoutParams)var1);
      } else if (var1 instanceof ActionBar.LayoutParams) {
         return new Toolbar.LayoutParams((ActionBar.LayoutParams)var1);
      } else {
         return var1 instanceof MarginLayoutParams ? new Toolbar.LayoutParams((MarginLayoutParams)var1) : new Toolbar.LayoutParams(var1);
      }
   }

   public CharSequence getCollapseContentDescription() {
      ImageButton var1 = this.mCollapseButtonView;
      CharSequence var2;
      if (var1 != null) {
         var2 = var1.getContentDescription();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Drawable getCollapseIcon() {
      ImageButton var1 = this.mCollapseButtonView;
      Drawable var2;
      if (var1 != null) {
         var2 = var1.getDrawable();
      } else {
         var2 = null;
      }

      return var2;
   }

   public int getContentInsetEnd() {
      RtlSpacingHelper var2 = this.mContentInsets;
      int var1;
      if (var2 != null) {
         var1 = var2.getEnd();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getContentInsetEndWithActions() {
      int var1 = this.mContentInsetEndWithActions;
      if (var1 == Integer.MIN_VALUE) {
         var1 = this.getContentInsetEnd();
      }

      return var1;
   }

   public int getContentInsetLeft() {
      RtlSpacingHelper var2 = this.mContentInsets;
      int var1;
      if (var2 != null) {
         var1 = var2.getLeft();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getContentInsetRight() {
      RtlSpacingHelper var2 = this.mContentInsets;
      int var1;
      if (var2 != null) {
         var1 = var2.getRight();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getContentInsetStart() {
      RtlSpacingHelper var2 = this.mContentInsets;
      int var1;
      if (var2 != null) {
         var1 = var2.getStart();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getContentInsetStartWithNavigation() {
      int var1 = this.mContentInsetStartWithNavigation;
      if (var1 == Integer.MIN_VALUE) {
         var1 = this.getContentInsetStart();
      }

      return var1;
   }

   public int getCurrentContentInsetEnd() {
      boolean var1;
      label19: {
         ActionMenuView var2 = this.mMenuView;
         if (var2 != null) {
            MenuBuilder var4 = var2.peekMenu();
            if (var4 != null && var4.hasVisibleItems()) {
               var1 = 1;
               break label19;
            }
         }

         var1 = 0;
      }

      if (var1) {
         var1 = Math.max(this.getContentInsetEnd(), Math.max(this.mContentInsetEndWithActions, 0));
      } else {
         var1 = this.getContentInsetEnd();
      }

      return var1;
   }

   public int getCurrentContentInsetLeft() {
      int var1;
      if (ViewCompat.getLayoutDirection(this) == 1) {
         var1 = this.getCurrentContentInsetEnd();
      } else {
         var1 = this.getCurrentContentInsetStart();
      }

      return var1;
   }

   public int getCurrentContentInsetRight() {
      int var1;
      if (ViewCompat.getLayoutDirection(this) == 1) {
         var1 = this.getCurrentContentInsetStart();
      } else {
         var1 = this.getCurrentContentInsetEnd();
      }

      return var1;
   }

   public int getCurrentContentInsetStart() {
      int var1;
      if (this.getNavigationIcon() != null) {
         var1 = Math.max(this.getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0));
      } else {
         var1 = this.getContentInsetStart();
      }

      return var1;
   }

   public Drawable getLogo() {
      ImageView var1 = this.mLogoView;
      Drawable var2;
      if (var1 != null) {
         var2 = var1.getDrawable();
      } else {
         var2 = null;
      }

      return var2;
   }

   public CharSequence getLogoDescription() {
      ImageView var1 = this.mLogoView;
      CharSequence var2;
      if (var1 != null) {
         var2 = var1.getContentDescription();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Menu getMenu() {
      this.ensureMenu();
      return this.mMenuView.getMenu();
   }

   View getNavButtonView() {
      return this.mNavButtonView;
   }

   public CharSequence getNavigationContentDescription() {
      ImageButton var1 = this.mNavButtonView;
      CharSequence var2;
      if (var1 != null) {
         var2 = var1.getContentDescription();
      } else {
         var2 = null;
      }

      return var2;
   }

   public Drawable getNavigationIcon() {
      ImageButton var1 = this.mNavButtonView;
      Drawable var2;
      if (var1 != null) {
         var2 = var1.getDrawable();
      } else {
         var2 = null;
      }

      return var2;
   }

   ActionMenuPresenter getOuterActionMenuPresenter() {
      return this.mOuterActionMenuPresenter;
   }

   public Drawable getOverflowIcon() {
      this.ensureMenu();
      return this.mMenuView.getOverflowIcon();
   }

   Context getPopupContext() {
      return this.mPopupContext;
   }

   public int getPopupTheme() {
      return this.mPopupTheme;
   }

   public CharSequence getSubtitle() {
      return this.mSubtitleText;
   }

   final TextView getSubtitleTextView() {
      return this.mSubtitleTextView;
   }

   public CharSequence getTitle() {
      return this.mTitleText;
   }

   public int getTitleMarginBottom() {
      return this.mTitleMarginBottom;
   }

   public int getTitleMarginEnd() {
      return this.mTitleMarginEnd;
   }

   public int getTitleMarginStart() {
      return this.mTitleMarginStart;
   }

   public int getTitleMarginTop() {
      return this.mTitleMarginTop;
   }

   final TextView getTitleTextView() {
      return this.mTitleTextView;
   }

   public DecorToolbar getWrapper() {
      if (this.mWrapper == null) {
         this.mWrapper = new ToolbarWidgetWrapper(this, true);
      }

      return this.mWrapper;
   }

   public boolean hasExpandedActionView() {
      Toolbar.ExpandedActionViewMenuPresenter var2 = this.mExpandedMenuPresenter;
      boolean var1;
      if (var2 != null && var2.mCurrentExpandedItem != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hideOverflowMenu() {
      ActionMenuView var2 = this.mMenuView;
      boolean var1;
      if (var2 != null && var2.hideOverflowMenu()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void inflateMenu(int var1) {
      this.getMenuInflater().inflate(var1, this.getMenu());
   }

   @Override
   public void invalidateMenu() {
      for (MenuItem var2 : this.mProvidedMenuItems) {
         this.getMenu().removeItem(var2.getItemId());
      }

      this.onCreateMenu();
   }

   public boolean isOverflowMenuShowPending() {
      ActionMenuView var2 = this.mMenuView;
      boolean var1;
      if (var2 != null && var2.isOverflowMenuShowPending()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOverflowMenuShowing() {
      ActionMenuView var2 = this.mMenuView;
      boolean var1;
      if (var2 != null && var2.isOverflowMenuShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isTitleTruncated() {
      TextView var3 = this.mTitleTextView;
      if (var3 == null) {
         return false;
      } else {
         Layout var4 = var3.getLayout();
         if (var4 == null) {
            return false;
         } else {
            int var2 = var4.getLineCount();

            for (int var1 = 0; var1 < var2; var1++) {
               if (var4.getEllipsisCount(var1) > 0) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.removeCallbacks(this.mShowOverflowMenuRunnable);
   }

   public boolean onHoverEvent(MotionEvent var1) {
      int var2 = var1.getActionMasked();
      if (var2 == 9) {
         this.mEatingHover = false;
      }

      if (!this.mEatingHover) {
         boolean var3 = super.onHoverEvent(var1);
         if (var2 == 9 && !var3) {
            this.mEatingHover = true;
         }
      }

      if (var2 == 10 || var2 == 3) {
         this.mEatingHover = false;
      }

      return true;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      boolean var8;
      if (ViewCompat.getLayoutDirection(this) == 1) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      int var10 = this.getWidth();
      int var14 = this.getHeight();
      int var7 = this.getPaddingLeft();
      int var11 = this.getPaddingRight();
      int var12 = this.getPaddingTop();
      int var13 = this.getPaddingBottom();
      int var9 = var10 - var11;
      int[] var18 = this.mTempMargins;
      var18[1] = 0;
      var18[0] = 0;
      var2 = ViewCompat.getMinimumHeight(this);
      int var6;
      if (var2 >= 0) {
         var6 = Math.min(var2, var5 - var3);
      } else {
         var6 = 0;
      }

      label187: {
         if (this.shouldLayout(this.mNavButtonView)) {
            if (var8) {
               var5 = this.layoutChildRight(this.mNavButtonView, var9, var18, var6);
               var4 = var7;
               break label187;
            }

            var4 = this.layoutChildLeft(this.mNavButtonView, var7, var18, var6);
         } else {
            var4 = var7;
         }

         var5 = var9;
      }

      var2 = var4;
      var3 = var5;
      if (this.shouldLayout(this.mCollapseButtonView)) {
         if (var8) {
            var3 = this.layoutChildRight(this.mCollapseButtonView, var5, var18, var6);
            var2 = var4;
         } else {
            var2 = this.layoutChildLeft(this.mCollapseButtonView, var4, var18, var6);
            var3 = var5;
         }
      }

      var5 = var2;
      var4 = var3;
      if (this.shouldLayout(this.mMenuView)) {
         if (var8) {
            var5 = this.layoutChildLeft(this.mMenuView, var2, var18, var6);
            var4 = var3;
         } else {
            var4 = this.layoutChildRight(this.mMenuView, var3, var18, var6);
            var5 = var2;
         }
      }

      var3 = this.getCurrentContentInsetLeft();
      var2 = this.getCurrentContentInsetRight();
      var18[0] = Math.max(0, var3 - var5);
      var18[1] = Math.max(0, var2 - (var9 - var4));
      var3 = Math.max(var5, var3);
      var4 = Math.min(var4, var9 - var2);
      var2 = var3;
      var5 = var4;
      if (this.shouldLayout(this.mExpandedActionView)) {
         if (var8) {
            var5 = this.layoutChildRight(this.mExpandedActionView, var4, var18, var6);
            var2 = var3;
         } else {
            var2 = this.layoutChildLeft(this.mExpandedActionView, var3, var18, var6);
            var5 = var4;
         }
      }

      var4 = var2;
      var3 = var5;
      if (this.shouldLayout(this.mLogoView)) {
         if (var8) {
            var3 = this.layoutChildRight(this.mLogoView, var5, var18, var6);
            var4 = var2;
         } else {
            var4 = this.layoutChildLeft(this.mLogoView, var2, var18, var6);
            var3 = var5;
         }
      }

      var1 = this.shouldLayout(this.mTitleTextView);
      boolean var15 = this.shouldLayout(this.mSubtitleTextView);
      if (var1) {
         Toolbar.LayoutParams var16 = (Toolbar.LayoutParams)this.mTitleTextView.getLayoutParams();
         var2 = var16.topMargin + this.mTitleTextView.getMeasuredHeight() + var16.bottomMargin + 0;
      } else {
         var2 = 0;
      }

      if (var15) {
         Toolbar.LayoutParams var77 = (Toolbar.LayoutParams)this.mSubtitleTextView.getLayoutParams();
         var2 += var77.topMargin + this.mSubtitleTextView.getMeasuredHeight() + var77.bottomMargin;
      }

      label196: {
         if (var1 || var15) {
            TextView var78;
            if (var1) {
               var78 = this.mTitleTextView;
            } else {
               var78 = this.mSubtitleTextView;
            }

            TextView var17;
            if (var15) {
               var17 = this.mSubtitleTextView;
            } else {
               var17 = this.mTitleTextView;
            }

            Toolbar.LayoutParams var79 = (Toolbar.LayoutParams)var78.getLayoutParams();
            Toolbar.LayoutParams var84 = (Toolbar.LayoutParams)var17.getLayoutParams();
            boolean var50;
            if ((!var1 || this.mTitleTextView.getMeasuredWidth() <= 0) && (!var15 || this.mSubtitleTextView.getMeasuredWidth() <= 0)) {
               var50 = false;
            } else {
               var50 = true;
            }

            var9 = this.mGravity & 112;
            if (var9 != 48) {
               if (var9 != 80) {
                  var9 = (var14 - var12 - var13 - var2) / 2;
                  if (var9 < var79.topMargin + this.mTitleMarginTop) {
                     var2 = var79.topMargin + this.mTitleMarginTop;
                  } else {
                     var13 = var14 - var13 - var2 - var9 - var12;
                     var2 = var9;
                     if (var13 < var79.bottomMargin + this.mTitleMarginBottom) {
                        var2 = Math.max(0, var9 - (var84.bottomMargin + this.mTitleMarginBottom - var13));
                     }
                  }

                  var2 = var12 + var2;
               } else {
                  var2 = var14 - var13 - var84.bottomMargin - this.mTitleMarginBottom - var2;
               }
            } else {
               var2 = this.getPaddingTop() + var79.topMargin + this.mTitleMarginTop;
            }

            if (!var8) {
               if (var50) {
                  var8 = this.mTitleMarginStart;
               } else {
                  var8 = 0;
               }

               var8 -= var18[0];
               var4 += Math.max(0, var8);
               var18[0] = Math.max(0, -var8);
               if (var1) {
                  Toolbar.LayoutParams var82 = (Toolbar.LayoutParams)this.mTitleTextView.getLayoutParams();
                  var8 = this.mTitleTextView.getMeasuredWidth() + var4;
                  var9 = this.mTitleTextView.getMeasuredHeight() + var2;
                  this.mTitleTextView.layout(var4, var2, var8, var9);
                  var8 += this.mTitleMarginEnd;
                  var2 = var9 + var82.bottomMargin;
               } else {
                  var8 = var4;
               }

               if (var15) {
                  Toolbar.LayoutParams var83 = (Toolbar.LayoutParams)this.mSubtitleTextView.getLayoutParams();
                  var2 += var83.topMargin;
                  var12 = this.mSubtitleTextView.getMeasuredWidth() + var4;
                  var9 = this.mSubtitleTextView.getMeasuredHeight();
                  this.mSubtitleTextView.layout(var4, var2, var12, var9 + var2);
                  var9 = var12 + this.mTitleMarginEnd;
                  var2 = var83.bottomMargin;
               } else {
                  var9 = var4;
               }

               var2 = var4;
               var4 = var3;
               if (var50) {
                  var2 = Math.max(var8, var9);
                  var4 = var3;
               }
               break label196;
            }

            if (var50) {
               var8 = this.mTitleMarginStart;
            } else {
               var8 = 0;
            }

            var8 -= var18[1];
            var3 -= Math.max(0, var8);
            var18[1] = Math.max(0, -var8);
            if (var1) {
               Toolbar.LayoutParams var80 = (Toolbar.LayoutParams)this.mTitleTextView.getLayoutParams();
               var9 = var3 - this.mTitleTextView.getMeasuredWidth();
               var8 = this.mTitleTextView.getMeasuredHeight() + var2;
               this.mTitleTextView.layout(var9, var2, var3, var8);
               var2 = var9 - this.mTitleMarginEnd;
               var8 += var80.bottomMargin;
            } else {
               var8 = var2;
               var2 = var3;
            }

            if (var15) {
               Toolbar.LayoutParams var81 = (Toolbar.LayoutParams)this.mSubtitleTextView.getLayoutParams();
               var9 = var8 + var81.topMargin;
               var8 = this.mSubtitleTextView.getMeasuredWidth();
               var12 = this.mSubtitleTextView.getMeasuredHeight();
               this.mSubtitleTextView.layout(var3 - var8, var9, var3, var12 + var9);
               var8 = var3 - this.mTitleMarginEnd;
               var9 = var81.bottomMargin;
            } else {
               var8 = var3;
            }

            if (var50) {
               var3 = Math.min(var2, var8);
            }
         }

         var2 = var4;
         var4 = var3;
      }

      byte var51 = 0;
      this.addCustomViewsWithGravity(this.mTempViews, 3);
      var8 = this.mTempViews.size();

      for (int var36 = 0; var36 < var8; var36++) {
         var2 = this.layoutChildLeft(this.mTempViews.get(var36), var2, var18, var6);
      }

      this.addCustomViewsWithGravity(this.mTempViews, 5);
      var8 = this.mTempViews.size();

      for (int var37 = 0; var37 < var8; var37++) {
         var4 = this.layoutChildRight(this.mTempViews.get(var37), var4, var18, var6);
      }

      this.addCustomViewsWithGravity(this.mTempViews, 1);
      var8 = this.getViewListMeasuredWidth(this.mTempViews, var18);
      var3 = var7 + (var10 - var7 - var11) / 2 - var8 / 2;
      var7 = var8 + var3;
      if (var3 >= var2) {
         if (var7 > var4) {
            var2 = var3 - (var7 - var4);
         } else {
            var2 = var3;
         }
      }

      var4 = this.mTempViews.size();
      var3 = var2;

      for (int var31 = var51; var31 < var4; var31++) {
         var3 = this.layoutChildLeft(this.mTempViews.get(var31), var3, var18, var6);
      }

      this.mTempViews.clear();
   }

   protected void onMeasure(int var1, int var2) {
      int[] var13 = this.mTempMargins;
      int var9 = ViewUtils.isLayoutRtl(this);
      byte var10 = 0;
      int var3;
      int var5;
      int var6;
      if (this.shouldLayout(this.mNavButtonView)) {
         this.measureChildConstrained(this.mNavButtonView, var1, 0, var2, 0, this.mMaxButtonHeight);
         var3 = this.mNavButtonView.getMeasuredWidth() + this.getHorizontalMargins(this.mNavButtonView);
         var6 = Math.max(0, this.mNavButtonView.getMeasuredHeight() + this.getVerticalMargins(this.mNavButtonView));
         var5 = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
      } else {
         var3 = 0;
         var6 = 0;
         var5 = 0;
      }

      int var7 = var3;
      int var4 = var6;
      var3 = var5;
      if (this.shouldLayout(this.mCollapseButtonView)) {
         this.measureChildConstrained(this.mCollapseButtonView, var1, 0, var2, 0, this.mMaxButtonHeight);
         var7 = this.mCollapseButtonView.getMeasuredWidth() + this.getHorizontalMargins(this.mCollapseButtonView);
         var4 = Math.max(var6, this.mCollapseButtonView.getMeasuredHeight() + this.getVerticalMargins(this.mCollapseButtonView));
         var3 = View.combineMeasuredStates(var5, this.mCollapseButtonView.getMeasuredState());
      }

      var5 = this.getCurrentContentInsetStart();
      var6 = 0 + Math.max(var5, var7);
      var13[var9] = Math.max(0, var5 - var7);
      if (this.shouldLayout(this.mMenuView)) {
         this.measureChildConstrained(this.mMenuView, var1, var6, var2, 0, this.mMaxButtonHeight);
         var5 = this.mMenuView.getMeasuredWidth() + this.getHorizontalMargins(this.mMenuView);
         var4 = Math.max(var4, this.mMenuView.getMeasuredHeight() + this.getVerticalMargins(this.mMenuView));
         var3 = View.combineMeasuredStates(var3, this.mMenuView.getMeasuredState());
      } else {
         var5 = 0;
      }

      var7 = this.getCurrentContentInsetEnd();
      int var8 = var6 + Math.max(var7, var5);
      var13[var9 ^ 1] = Math.max(0, var7 - var5);
      var7 = var4;
      var5 = var3;
      var6 = var8;
      if (this.shouldLayout(this.mExpandedActionView)) {
         var6 = var8 + this.measureChildCollapseMargins(this.mExpandedActionView, var1, var8, var2, 0, var13);
         var7 = Math.max(var4, this.mExpandedActionView.getMeasuredHeight() + this.getVerticalMargins(this.mExpandedActionView));
         var5 = View.combineMeasuredStates(var3, this.mExpandedActionView.getMeasuredState());
      }

      var4 = var7;
      var3 = var5;
      var8 = var6;
      if (this.shouldLayout(this.mLogoView)) {
         var8 = var6 + this.measureChildCollapseMargins(this.mLogoView, var1, var6, var2, 0, var13);
         var4 = Math.max(var7, this.mLogoView.getMeasuredHeight() + this.getVerticalMargins(this.mLogoView));
         var3 = View.combineMeasuredStates(var5, this.mLogoView.getMeasuredState());
      }

      int var11 = this.getChildCount();
      int var26 = 0;
      var6 = var4;
      var4 = var26;

      while (var4 < var11) {
         View var14 = this.getChildAt(var4);
         var9 = var6;
         var7 = var3;
         var26 = var8;
         if (((Toolbar.LayoutParams)var14.getLayoutParams()).mViewType == 0) {
            if (!this.shouldLayout(var14)) {
               var9 = var6;
               var7 = var3;
               var26 = var8;
            } else {
               var26 = var8 + this.measureChildCollapseMargins(var14, var1, var8, var2, 0, var13);
               var9 = Math.max(var6, var14.getMeasuredHeight() + this.getVerticalMargins(var14));
               var7 = View.combineMeasuredStates(var3, var14.getMeasuredState());
            }
         }

         var4++;
         var6 = var9;
         var3 = var7;
         var8 = var26;
      }

      var7 = this.mTitleMarginTop + this.mTitleMarginBottom;
      var9 = this.mTitleMarginStart + this.mTitleMarginEnd;
      if (this.shouldLayout(this.mTitleTextView)) {
         this.measureChildCollapseMargins(this.mTitleTextView, var1, var8 + var9, var2, var7, var13);
         var4 = this.mTitleTextView.getMeasuredWidth();
         var11 = this.getHorizontalMargins(this.mTitleTextView);
         int var12 = this.mTitleTextView.getMeasuredHeight();
         var26 = this.getVerticalMargins(this.mTitleTextView);
         var3 = View.combineMeasuredStates(var3, this.mTitleTextView.getMeasuredState());
         var26 = var12 + var26;
         var4 += var11;
      } else {
         var4 = 0;
         var26 = 0;
      }

      if (this.shouldLayout(this.mSubtitleTextView)) {
         var4 = Math.max(var4, this.measureChildCollapseMargins(this.mSubtitleTextView, var1, var8 + var9, var2, var26 + var7, var13));
         var26 += this.mSubtitleTextView.getMeasuredHeight() + this.getVerticalMargins(this.mSubtitleTextView);
         var3 = View.combineMeasuredStates(var3, this.mSubtitleTextView.getMeasuredState());
      }

      var26 = Math.max(var6, var26);
      var9 = this.getPaddingLeft();
      var11 = this.getPaddingRight();
      var7 = this.getPaddingTop();
      var6 = this.getPaddingBottom();
      var4 = View.resolveSizeAndState(Math.max(var8 + var4 + var9 + var11, this.getSuggestedMinimumWidth()), var1, 0xFF000000 & var3);
      var1 = View.resolveSizeAndState(Math.max(var26 + var7 + var6, this.getSuggestedMinimumHeight()), var2, var3 << 16);
      if (this.shouldCollapse()) {
         var1 = var10;
      }

      this.setMeasuredDimension(var4, var1);
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      if (!(var1 instanceof Toolbar.SavedState)) {
         super.onRestoreInstanceState(var1);
      } else {
         Toolbar.SavedState var2 = (Toolbar.SavedState)var1;
         super.onRestoreInstanceState(var2.getSuperState());
         ActionMenuView var3 = this.mMenuView;
         MenuBuilder var4;
         if (var3 != null) {
            var4 = var3.peekMenu();
         } else {
            var4 = null;
         }

         if (var2.expandedMenuItemId != 0 && this.mExpandedMenuPresenter != null && var4 != null) {
            MenuItem var5 = var4.findItem(var2.expandedMenuItemId);
            if (var5 != null) {
               var5.expandActionView();
            }
         }

         if (var2.isOverflowOpen) {
            this.postShowOverflowMenu();
         }
      }
   }

   public void onRtlPropertiesChanged(int var1) {
      if (VERSION.SDK_INT >= 17) {
         super.onRtlPropertiesChanged(var1);
      }

      this.ensureContentInsets();
      RtlSpacingHelper var3 = this.mContentInsets;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      var3.setDirection(var2);
   }

   protected Parcelable onSaveInstanceState() {
      Toolbar.SavedState var1 = new Toolbar.SavedState(super.onSaveInstanceState());
      Toolbar.ExpandedActionViewMenuPresenter var2 = this.mExpandedMenuPresenter;
      if (var2 != null && var2.mCurrentExpandedItem != null) {
         var1.expandedMenuItemId = this.mExpandedMenuPresenter.mCurrentExpandedItem.getItemId();
      }

      var1.isOverflowOpen = this.isOverflowMenuShowing();
      return var1;
   }

   public boolean onTouchEvent(MotionEvent var1) {
      int var2 = var1.getActionMasked();
      if (var2 == 0) {
         this.mEatingTouch = false;
      }

      if (!this.mEatingTouch) {
         boolean var3 = super.onTouchEvent(var1);
         if (var2 == 0 && !var3) {
            this.mEatingTouch = true;
         }
      }

      if (var2 == 1 || var2 == 3) {
         this.mEatingTouch = false;
      }

      return true;
   }

   void removeChildrenForExpandedActionView() {
      for (int var1 = this.getChildCount() - 1; var1 >= 0; var1--) {
         View var2 = this.getChildAt(var1);
         if (((Toolbar.LayoutParams)var2.getLayoutParams()).mViewType != 2 && var2 != this.mMenuView) {
            this.removeViewAt(var1);
            this.mHiddenViews.add(var2);
         }
      }
   }

   @Override
   public void removeMenuProvider(MenuProvider var1) {
      this.mMenuHostHelper.removeMenuProvider(var1);
   }

   public void setCollapseContentDescription(int var1) {
      CharSequence var2;
      if (var1 != 0) {
         var2 = this.getContext().getText(var1);
      } else {
         var2 = null;
      }

      this.setCollapseContentDescription(var2);
   }

   public void setCollapseContentDescription(CharSequence var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.ensureCollapseButtonView();
      }

      ImageButton var2 = this.mCollapseButtonView;
      if (var2 != null) {
         var2.setContentDescription(var1);
      }
   }

   public void setCollapseIcon(int var1) {
      this.setCollapseIcon(AppCompatResources.getDrawable(this.getContext(), var1));
   }

   public void setCollapseIcon(Drawable var1) {
      if (var1 != null) {
         this.ensureCollapseButtonView();
         this.mCollapseButtonView.setImageDrawable(var1);
      } else {
         ImageButton var2 = this.mCollapseButtonView;
         if (var2 != null) {
            var2.setImageDrawable(this.mCollapseIcon);
         }
      }
   }

   public void setCollapsible(boolean var1) {
      this.mCollapsible = var1;
      this.requestLayout();
   }

   public void setContentInsetEndWithActions(int var1) {
      int var2 = var1;
      if (var1 < 0) {
         var2 = Integer.MIN_VALUE;
      }

      if (var2 != this.mContentInsetEndWithActions) {
         this.mContentInsetEndWithActions = var2;
         if (this.getNavigationIcon() != null) {
            this.requestLayout();
         }
      }
   }

   public void setContentInsetStartWithNavigation(int var1) {
      int var2 = var1;
      if (var1 < 0) {
         var2 = Integer.MIN_VALUE;
      }

      if (var2 != this.mContentInsetStartWithNavigation) {
         this.mContentInsetStartWithNavigation = var2;
         if (this.getNavigationIcon() != null) {
            this.requestLayout();
         }
      }
   }

   public void setContentInsetsAbsolute(int var1, int var2) {
      this.ensureContentInsets();
      this.mContentInsets.setAbsolute(var1, var2);
   }

   public void setContentInsetsRelative(int var1, int var2) {
      this.ensureContentInsets();
      this.mContentInsets.setRelative(var1, var2);
   }

   public void setLogo(int var1) {
      this.setLogo(AppCompatResources.getDrawable(this.getContext(), var1));
   }

   public void setLogo(Drawable var1) {
      if (var1 != null) {
         this.ensureLogoView();
         if (!this.isChildOrHidden(this.mLogoView)) {
            this.addSystemView(this.mLogoView, true);
         }
      } else {
         ImageView var2 = this.mLogoView;
         if (var2 != null && this.isChildOrHidden(var2)) {
            this.removeView(this.mLogoView);
            this.mHiddenViews.remove(this.mLogoView);
         }
      }

      ImageView var3 = this.mLogoView;
      if (var3 != null) {
         var3.setImageDrawable(var1);
      }
   }

   public void setLogoDescription(int var1) {
      this.setLogoDescription(this.getContext().getText(var1));
   }

   public void setLogoDescription(CharSequence var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.ensureLogoView();
      }

      ImageView var2 = this.mLogoView;
      if (var2 != null) {
         var2.setContentDescription(var1);
      }
   }

   public void setMenu(MenuBuilder var1, ActionMenuPresenter var2) {
      if (var1 != null || this.mMenuView != null) {
         this.ensureMenuView();
         MenuBuilder var3 = this.mMenuView.peekMenu();
         if (var3 != var1) {
            if (var3 != null) {
               var3.removeMenuPresenter(this.mOuterActionMenuPresenter);
               var3.removeMenuPresenter(this.mExpandedMenuPresenter);
            }

            if (this.mExpandedMenuPresenter == null) {
               this.mExpandedMenuPresenter = new Toolbar.ExpandedActionViewMenuPresenter(this);
            }

            var2.setExpandedActionViewsExclusive(true);
            if (var1 != null) {
               var1.addMenuPresenter(var2, this.mPopupContext);
               var1.addMenuPresenter(this.mExpandedMenuPresenter, this.mPopupContext);
            } else {
               var2.initForMenu(this.mPopupContext, null);
               this.mExpandedMenuPresenter.initForMenu(this.mPopupContext, null);
               var2.updateMenuView(true);
               this.mExpandedMenuPresenter.updateMenuView(true);
            }

            this.mMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setPresenter(var2);
            this.mOuterActionMenuPresenter = var2;
         }
      }
   }

   public void setMenuCallbacks(MenuPresenter.Callback var1, MenuBuilder.Callback var2) {
      this.mActionMenuPresenterCallback = var1;
      this.mMenuBuilderCallback = var2;
      ActionMenuView var3 = this.mMenuView;
      if (var3 != null) {
         var3.setMenuCallbacks(var1, var2);
      }
   }

   public void setNavigationContentDescription(int var1) {
      CharSequence var2;
      if (var1 != 0) {
         var2 = this.getContext().getText(var1);
      } else {
         var2 = null;
      }

      this.setNavigationContentDescription(var2);
   }

   public void setNavigationContentDescription(CharSequence var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.ensureNavButtonView();
      }

      ImageButton var2 = this.mNavButtonView;
      if (var2 != null) {
         var2.setContentDescription(var1);
         TooltipCompat.setTooltipText(this.mNavButtonView, var1);
      }
   }

   public void setNavigationIcon(int var1) {
      this.setNavigationIcon(AppCompatResources.getDrawable(this.getContext(), var1));
   }

   public void setNavigationIcon(Drawable var1) {
      if (var1 != null) {
         this.ensureNavButtonView();
         if (!this.isChildOrHidden(this.mNavButtonView)) {
            this.addSystemView(this.mNavButtonView, true);
         }
      } else {
         ImageButton var2 = this.mNavButtonView;
         if (var2 != null && this.isChildOrHidden(var2)) {
            this.removeView(this.mNavButtonView);
            this.mHiddenViews.remove(this.mNavButtonView);
         }
      }

      ImageButton var3 = this.mNavButtonView;
      if (var3 != null) {
         var3.setImageDrawable(var1);
      }
   }

   public void setNavigationOnClickListener(OnClickListener var1) {
      this.ensureNavButtonView();
      this.mNavButtonView.setOnClickListener(var1);
   }

   public void setOnMenuItemClickListener(Toolbar.OnMenuItemClickListener var1) {
      this.mOnMenuItemClickListener = var1;
   }

   public void setOverflowIcon(Drawable var1) {
      this.ensureMenu();
      this.mMenuView.setOverflowIcon(var1);
   }

   public void setPopupTheme(int var1) {
      if (this.mPopupTheme != var1) {
         this.mPopupTheme = var1;
         if (var1 == 0) {
            this.mPopupContext = this.getContext();
         } else {
            this.mPopupContext = new ContextThemeWrapper(this.getContext(), var1);
         }
      }
   }

   public void setSubtitle(int var1) {
      this.setSubtitle(this.getContext().getText(var1));
   }

   public void setSubtitle(CharSequence var1) {
      if (!TextUtils.isEmpty(var1)) {
         if (this.mSubtitleTextView == null) {
            Context var4 = this.getContext();
            AppCompatTextView var3 = new AppCompatTextView(var4);
            this.mSubtitleTextView = var3;
            var3.setSingleLine();
            this.mSubtitleTextView.setEllipsize(TruncateAt.END);
            int var2 = this.mSubtitleTextAppearance;
            if (var2 != 0) {
               this.mSubtitleTextView.setTextAppearance(var4, var2);
            }

            ColorStateList var5 = this.mSubtitleTextColor;
            if (var5 != null) {
               this.mSubtitleTextView.setTextColor(var5);
            }
         }

         if (!this.isChildOrHidden(this.mSubtitleTextView)) {
            this.addSystemView(this.mSubtitleTextView, true);
         }
      } else {
         TextView var6 = this.mSubtitleTextView;
         if (var6 != null && this.isChildOrHidden(var6)) {
            this.removeView(this.mSubtitleTextView);
            this.mHiddenViews.remove(this.mSubtitleTextView);
         }
      }

      TextView var7 = this.mSubtitleTextView;
      if (var7 != null) {
         var7.setText(var1);
      }

      this.mSubtitleText = var1;
   }

   public void setSubtitleTextAppearance(Context var1, int var2) {
      this.mSubtitleTextAppearance = var2;
      TextView var3 = this.mSubtitleTextView;
      if (var3 != null) {
         var3.setTextAppearance(var1, var2);
      }
   }

   public void setSubtitleTextColor(int var1) {
      this.setSubtitleTextColor(ColorStateList.valueOf(var1));
   }

   public void setSubtitleTextColor(ColorStateList var1) {
      this.mSubtitleTextColor = var1;
      TextView var2 = this.mSubtitleTextView;
      if (var2 != null) {
         var2.setTextColor(var1);
      }
   }

   public void setTitle(int var1) {
      this.setTitle(this.getContext().getText(var1));
   }

   public void setTitle(CharSequence var1) {
      if (!TextUtils.isEmpty(var1)) {
         if (this.mTitleTextView == null) {
            Context var4 = this.getContext();
            AppCompatTextView var3 = new AppCompatTextView(var4);
            this.mTitleTextView = var3;
            var3.setSingleLine();
            this.mTitleTextView.setEllipsize(TruncateAt.END);
            int var2 = this.mTitleTextAppearance;
            if (var2 != 0) {
               this.mTitleTextView.setTextAppearance(var4, var2);
            }

            ColorStateList var5 = this.mTitleTextColor;
            if (var5 != null) {
               this.mTitleTextView.setTextColor(var5);
            }
         }

         if (!this.isChildOrHidden(this.mTitleTextView)) {
            this.addSystemView(this.mTitleTextView, true);
         }
      } else {
         TextView var6 = this.mTitleTextView;
         if (var6 != null && this.isChildOrHidden(var6)) {
            this.removeView(this.mTitleTextView);
            this.mHiddenViews.remove(this.mTitleTextView);
         }
      }

      TextView var7 = this.mTitleTextView;
      if (var7 != null) {
         var7.setText(var1);
      }

      this.mTitleText = var1;
   }

   public void setTitleMargin(int var1, int var2, int var3, int var4) {
      this.mTitleMarginStart = var1;
      this.mTitleMarginTop = var2;
      this.mTitleMarginEnd = var3;
      this.mTitleMarginBottom = var4;
      this.requestLayout();
   }

   public void setTitleMarginBottom(int var1) {
      this.mTitleMarginBottom = var1;
      this.requestLayout();
   }

   public void setTitleMarginEnd(int var1) {
      this.mTitleMarginEnd = var1;
      this.requestLayout();
   }

   public void setTitleMarginStart(int var1) {
      this.mTitleMarginStart = var1;
      this.requestLayout();
   }

   public void setTitleMarginTop(int var1) {
      this.mTitleMarginTop = var1;
      this.requestLayout();
   }

   public void setTitleTextAppearance(Context var1, int var2) {
      this.mTitleTextAppearance = var2;
      TextView var3 = this.mTitleTextView;
      if (var3 != null) {
         var3.setTextAppearance(var1, var2);
      }
   }

   public void setTitleTextColor(int var1) {
      this.setTitleTextColor(ColorStateList.valueOf(var1));
   }

   public void setTitleTextColor(ColorStateList var1) {
      this.mTitleTextColor = var1;
      TextView var2 = this.mTitleTextView;
      if (var2 != null) {
         var2.setTextColor(var1);
      }
   }

   public boolean showOverflowMenu() {
      ActionMenuView var2 = this.mMenuView;
      boolean var1;
      if (var2 != null && var2.showOverflowMenu()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private class ExpandedActionViewMenuPresenter implements MenuPresenter {
      MenuItemImpl mCurrentExpandedItem;
      MenuBuilder mMenu;
      final Toolbar this$0;

      ExpandedActionViewMenuPresenter(Toolbar var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean collapseItemActionView(MenuBuilder var1, MenuItemImpl var2) {
         if (this.this$0.mExpandedActionView instanceof CollapsibleActionView) {
            ((CollapsibleActionView)this.this$0.mExpandedActionView).onActionViewCollapsed();
         }

         Toolbar var3 = this.this$0;
         var3.removeView(var3.mExpandedActionView);
         Toolbar var4 = this.this$0;
         var4.removeView(var4.mCollapseButtonView);
         this.this$0.mExpandedActionView = null;
         this.this$0.addChildrenForExpandedActionView();
         this.mCurrentExpandedItem = null;
         this.this$0.requestLayout();
         var2.setActionViewExpanded(false);
         return true;
      }

      @Override
      public boolean expandItemActionView(MenuBuilder var1, MenuItemImpl var2) {
         this.this$0.ensureCollapseButtonView();
         ViewParent var4 = this.this$0.mCollapseButtonView.getParent();
         Toolbar var3 = this.this$0;
         if (var4 != var3) {
            if (var4 instanceof ViewGroup) {
               ((ViewGroup)var4).removeView(var3.mCollapseButtonView);
            }

            Toolbar var5 = this.this$0;
            var5.addView(var5.mCollapseButtonView);
         }

         this.this$0.mExpandedActionView = var2.getActionView();
         this.mCurrentExpandedItem = var2;
         ViewParent var9 = this.this$0.mExpandedActionView.getParent();
         Toolbar var6 = this.this$0;
         if (var9 != var6) {
            if (var9 instanceof ViewGroup) {
               ((ViewGroup)var9).removeView(var6.mExpandedActionView);
            }

            Toolbar.LayoutParams var7 = this.this$0.generateDefaultLayoutParams();
            var7.gravity = 8388611 | this.this$0.mButtonGravity & 112;
            var7.mViewType = 2;
            this.this$0.mExpandedActionView.setLayoutParams(var7);
            Toolbar var8 = this.this$0;
            var8.addView(var8.mExpandedActionView);
         }

         this.this$0.removeChildrenForExpandedActionView();
         this.this$0.requestLayout();
         var2.setActionViewExpanded(true);
         if (this.this$0.mExpandedActionView instanceof CollapsibleActionView) {
            ((CollapsibleActionView)this.this$0.mExpandedActionView).onActionViewExpanded();
         }

         return true;
      }

      @Override
      public boolean flagActionItems() {
         return false;
      }

      @Override
      public int getId() {
         return 0;
      }

      @Override
      public MenuView getMenuView(ViewGroup var1) {
         return null;
      }

      @Override
      public void initForMenu(Context var1, MenuBuilder var2) {
         MenuBuilder var4 = this.mMenu;
         if (var4 != null) {
            MenuItemImpl var3 = this.mCurrentExpandedItem;
            if (var3 != null) {
               var4.collapseItemActionView(var3);
            }
         }

         this.mMenu = var2;
      }

      @Override
      public void onCloseMenu(MenuBuilder var1, boolean var2) {
      }

      @Override
      public void onRestoreInstanceState(Parcelable var1) {
      }

      @Override
      public Parcelable onSaveInstanceState() {
         return null;
      }

      @Override
      public boolean onSubMenuSelected(SubMenuBuilder var1) {
         return false;
      }

      @Override
      public void setCallback(MenuPresenter.Callback var1) {
      }

      @Override
      public void updateMenuView(boolean var1) {
         if (this.mCurrentExpandedItem != null) {
            MenuBuilder var6 = this.mMenu;
            boolean var4 = false;
            boolean var2 = var4;
            if (var6 != null) {
               int var5 = var6.size();
               int var3 = 0;

               while (true) {
                  var2 = var4;
                  if (var3 >= var5) {
                     break;
                  }

                  if (this.mMenu.getItem(var3) == this.mCurrentExpandedItem) {
                     var2 = true;
                     break;
                  }

                  var3++;
               }
            }

            if (!var2) {
               this.collapseItemActionView(this.mMenu, this.mCurrentExpandedItem);
            }
         }
      }
   }

   public static class LayoutParams extends ActionBar.LayoutParams {
      static final int CUSTOM = 0;
      static final int EXPANDED = 2;
      static final int SYSTEM = 1;
      int mViewType = 0;

      public LayoutParams(int var1) {
         this(-2, -1, var1);
      }

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
         this.gravity = 8388627;
      }

      public LayoutParams(int var1, int var2, int var3) {
         super(var1, var2);
         this.gravity = var3;
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(MarginLayoutParams var1) {
         super(var1);
         this.copyMarginsFromCompat(var1);
      }

      public LayoutParams(ActionBar.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(Toolbar.LayoutParams var1) {
         super(var1);
         this.mViewType = var1.mViewType;
      }

      void copyMarginsFromCompat(MarginLayoutParams var1) {
         this.leftMargin = var1.leftMargin;
         this.topMargin = var1.topMargin;
         this.rightMargin = var1.rightMargin;
         this.bottomMargin = var1.bottomMargin;
      }
   }

   public interface OnMenuItemClickListener {
      boolean onMenuItemClick(MenuItem var1);
   }

   public static class SavedState extends AbsSavedState {
      public static final Creator<Toolbar.SavedState> CREATOR = new ClassLoaderCreator<Toolbar.SavedState>() {
         public Toolbar.SavedState createFromParcel(Parcel var1) {
            return new Toolbar.SavedState(var1, null);
         }

         public Toolbar.SavedState createFromParcel(Parcel var1, ClassLoader var2) {
            return new Toolbar.SavedState(var1, var2);
         }

         public Toolbar.SavedState[] newArray(int var1) {
            return new Toolbar.SavedState[var1];
         }
      };
      int expandedMenuItemId;
      boolean isOverflowOpen;

      public SavedState(Parcel var1) {
         this(var1, null);
      }

      public SavedState(Parcel var1, ClassLoader var2) {
         super(var1, var2);
         this.expandedMenuItemId = var1.readInt();
         boolean var3;
         if (var1.readInt() != 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.isOverflowOpen = var3;
      }

      public SavedState(Parcelable var1) {
         super(var1);
      }

      @Override
      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         var1.writeInt(this.expandedMenuItemId);
         var1.writeInt(this.isOverflowOpen);
      }
   }
}

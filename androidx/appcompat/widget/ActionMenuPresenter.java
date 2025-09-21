package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import androidx.appcompat.R;
import androidx.appcompat.view.ActionBarPolicy;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopup;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ActionProvider;
import java.util.ArrayList;

class ActionMenuPresenter extends BaseMenuPresenter implements ActionProvider.SubUiVisibilityListener {
   private static final String TAG = "ActionMenuPresenter";
   private final SparseBooleanArray mActionButtonGroups = new SparseBooleanArray();
   ActionMenuPresenter.ActionButtonSubmenu mActionButtonPopup;
   private int mActionItemWidthLimit;
   private boolean mExpandedActionViewsExclusive;
   private int mMaxItems;
   private boolean mMaxItemsSet;
   private int mMinCellSize;
   int mOpenSubMenuId;
   ActionMenuPresenter.OverflowMenuButton mOverflowButton;
   ActionMenuPresenter.OverflowPopup mOverflowPopup;
   private Drawable mPendingOverflowIcon;
   private boolean mPendingOverflowIconSet;
   private ActionMenuPresenter.ActionMenuPopupCallback mPopupCallback;
   final ActionMenuPresenter.PopupPresenterCallback mPopupPresenterCallback = new ActionMenuPresenter.PopupPresenterCallback(this);
   ActionMenuPresenter.OpenOverflowRunnable mPostedOpenRunnable;
   private boolean mReserveOverflow;
   private boolean mReserveOverflowSet;
   private boolean mStrictWidthLimit;
   private int mWidthLimit;
   private boolean mWidthLimitSet;

   public ActionMenuPresenter(Context var1) {
      super(var1, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
   }

   private View findViewForItem(MenuItem var1) {
      ViewGroup var4 = (ViewGroup)this.mMenuView;
      if (var4 == null) {
         return null;
      } else {
         int var3 = var4.getChildCount();

         for (int var2 = 0; var2 < var3; var2++) {
            View var5 = var4.getChildAt(var2);
            if (var5 instanceof MenuView.ItemView && ((MenuView.ItemView)var5).getItemData() == var1) {
               return var5;
            }
         }

         return null;
      }
   }

   @Override
   public void bindItemView(MenuItemImpl var1, MenuView.ItemView var2) {
      var2.initialize(var1, 0);
      ActionMenuView var3 = (ActionMenuView)this.mMenuView;
      ActionMenuItemView var4 = (ActionMenuItemView)var2;
      var4.setItemInvoker(var3);
      if (this.mPopupCallback == null) {
         this.mPopupCallback = new ActionMenuPresenter.ActionMenuPopupCallback(this);
      }

      var4.setPopupCallback(this.mPopupCallback);
   }

   public boolean dismissPopupMenus() {
      return this.hideOverflowMenu() | this.hideSubMenus();
   }

   @Override
   public boolean filterLeftoverView(ViewGroup var1, int var2) {
      return var1.getChildAt(var2) == this.mOverflowButton ? false : super.filterLeftoverView(var1, var2);
   }

   @Override
   public boolean flagActionItems() {
      int var4;
      ArrayList var17;
      if (this.mMenu != null) {
         var17 = this.mMenu.getVisibleItems();
         var4 = var17.size();
      } else {
         var17 = null;
         var4 = 0;
      }

      int var1 = this.mMaxItems;
      int var10 = this.mActionItemWidthLimit;
      int var11 = MeasureSpec.makeMeasureSpec(0, 0);
      ViewGroup var18 = (ViewGroup)this.mMenuView;
      int var2 = 0;
      int var6 = 0;
      int var3 = 0;
      int var5 = 0;

      while (var2 < var4) {
         MenuItemImpl var19 = (MenuItemImpl)var17.get(var2);
         if (var19.requiresActionButton()) {
            var3++;
         } else if (var19.requestsActionButton()) {
            var5++;
         } else {
            var6 = 1;
         }

         int var7 = var1;
         if (this.mExpandedActionViewsExclusive) {
            var7 = var1;
            if (var19.isActionViewExpanded()) {
               var7 = 0;
            }
         }

         var2++;
         var1 = var7;
      }

      var2 = var1;
      label153:
      if (this.mReserveOverflow) {
         if (!var6) {
            var2 = var1;
            if (var5 + var3 <= var1) {
               break label153;
            }
         }

         var2 = var1 - 1;
      }

      var1 = var2 - var3;
      SparseBooleanArray var41 = this.mActionButtonGroups;
      var41.clear();
      int var8;
      if (this.mStrictWidthLimit) {
         var2 = this.mMinCellSize;
         var3 = var10 / var2;
         var8 = var2 + var10 % var2 / var3;
      } else {
         var8 = 0;
         var3 = 0;
      }

      int var9 = 0;
      var2 = 0;
      var6 = var10;

      for (int var40 = var4; var9 < var40; var9++) {
         MenuItemImpl var20 = (MenuItemImpl)var17.get(var9);
         int var39;
         if (var20.requiresActionButton()) {
            View var21 = this.getItemView(var20, null, var18);
            if (this.mStrictWidthLimit) {
               var3 -= ActionMenuView.measureChildForCells(var21, var8, var3, var11, 0);
            } else {
               var21.measure(var11, var11);
            }

            var5 = var21.getMeasuredWidth();
            var39 = var6 - var5;
            var4 = var2;
            if (var2 == 0) {
               var4 = var5;
            }

            var2 = var20.getGroupId();
            if (var2 != 0) {
               var41.put(var2, true);
            }

            var20.setIsActionButton(true);
         } else {
            if (!var20.requestsActionButton()) {
               var20.setIsActionButton(false);
               continue;
            }

            int var12 = var20.getGroupId();
            boolean var16 = var41.get(var12);
            boolean var13;
            if (var1 <= 0 && !var16 || var6 <= 0 || this.mStrictWidthLimit && var3 <= 0) {
               var13 = false;
            } else {
               var13 = true;
            }

            boolean var15 = var13;
            boolean var14 = var13;
            var39 = var6;
            var5 = var3;
            var4 = var2;
            if (var13) {
               View var42 = this.getItemView(var20, null, var18);
               if (this.mStrictWidthLimit) {
                  var5 = ActionMenuView.measureChildForCells(var42, var8, var3, var11, 0);
                  var4 = var3 - var5;
                  var3 = var4;
                  if (var5 == 0) {
                     var15 = false;
                     var3 = var4;
                  }
               } else {
                  var42.measure(var11, var11);
               }

               var5 = var42.getMeasuredWidth();
               var39 = var6 - var5;
               var4 = var2;
               if (var2 == 0) {
                  var4 = var5;
               }

               boolean var27;
               if (this.mStrictWidthLimit ? var39 < 0 : var39 + var4 <= 0) {
                  var27 = false;
               } else {
                  var27 = true;
               }

               var14 = var15 & var27;
               var5 = var3;
            }

            if (var14 && var12 != 0) {
               var41.put(var12, true);
               var2 = var1;
            } else {
               var2 = var1;
               if (var16) {
                  var41.put(var12, false);
                  var3 = 0;

                  while (true) {
                     var2 = var1;
                     if (var3 >= var9) {
                        break;
                     }

                     MenuItemImpl var43 = (MenuItemImpl)var17.get(var3);
                     var2 = var1;
                     if (var43.getGroupId() == var12) {
                        var2 = var1;
                        if (var43.isActionButton()) {
                           var2 = var1 + 1;
                        }

                        var43.setIsActionButton(false);
                     }

                     var3++;
                     var1 = var2;
                  }
               }
            }

            var1 = var2;
            if (var14) {
               var1 = var2 - 1;
            }

            var20.setIsActionButton(var14);
            var3 = var5;
         }

         var6 = var39;
         var2 = var4;
      }

      return true;
   }

   @Override
   public View getItemView(MenuItemImpl var1, View var2, ViewGroup var3) {
      View var5 = var1.getActionView();
      if (var5 == null || var1.hasCollapsibleActionView()) {
         var5 = super.getItemView(var1, var2, var3);
      }

      byte var4;
      if (var1.isActionViewExpanded()) {
         var4 = 8;
      } else {
         var4 = 0;
      }

      var5.setVisibility(var4);
      ActionMenuView var7 = (ActionMenuView)var3;
      LayoutParams var6 = var5.getLayoutParams();
      if (!var7.checkLayoutParams(var6)) {
         var5.setLayoutParams(var7.generateLayoutParams(var6));
      }

      return var5;
   }

   @Override
   public MenuView getMenuView(ViewGroup var1) {
      MenuView var2 = this.mMenuView;
      MenuView var3 = super.getMenuView(var1);
      if (var2 != var3) {
         ((ActionMenuView)var3).setPresenter(this);
      }

      return var3;
   }

   public Drawable getOverflowIcon() {
      ActionMenuPresenter.OverflowMenuButton var1 = this.mOverflowButton;
      if (var1 != null) {
         return var1.getDrawable();
      } else {
         return this.mPendingOverflowIconSet ? this.mPendingOverflowIcon : null;
      }
   }

   public boolean hideOverflowMenu() {
      if (this.mPostedOpenRunnable != null && this.mMenuView != null) {
         ((View)this.mMenuView).removeCallbacks(this.mPostedOpenRunnable);
         this.mPostedOpenRunnable = null;
         return true;
      } else {
         ActionMenuPresenter.OverflowPopup var1 = this.mOverflowPopup;
         if (var1 != null) {
            var1.dismiss();
            return true;
         } else {
            return false;
         }
      }
   }

   public boolean hideSubMenus() {
      ActionMenuPresenter.ActionButtonSubmenu var1 = this.mActionButtonPopup;
      if (var1 != null) {
         var1.dismiss();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void initForMenu(Context var1, MenuBuilder var2) {
      super.initForMenu(var1, var2);
      Resources var7 = var1.getResources();
      ActionBarPolicy var5 = ActionBarPolicy.get(var1);
      if (!this.mReserveOverflowSet) {
         this.mReserveOverflow = var5.showsOverflowMenuButton();
      }

      if (!this.mWidthLimitSet) {
         this.mWidthLimit = var5.getEmbeddedMenuWidthLimit();
      }

      if (!this.mMaxItemsSet) {
         this.mMaxItems = var5.getMaxActionButtons();
      }

      int var3 = this.mWidthLimit;
      if (this.mReserveOverflow) {
         if (this.mOverflowButton == null) {
            ActionMenuPresenter.OverflowMenuButton var6 = new ActionMenuPresenter.OverflowMenuButton(this, this.mSystemContext);
            this.mOverflowButton = var6;
            if (this.mPendingOverflowIconSet) {
               var6.setImageDrawable(this.mPendingOverflowIcon);
               this.mPendingOverflowIcon = null;
               this.mPendingOverflowIconSet = false;
            }

            int var4 = MeasureSpec.makeMeasureSpec(0, 0);
            this.mOverflowButton.measure(var4, var4);
         }

         var3 -= this.mOverflowButton.getMeasuredWidth();
      } else {
         this.mOverflowButton = null;
      }

      this.mActionItemWidthLimit = var3;
      this.mMinCellSize = (int)(var7.getDisplayMetrics().density * 56.0F);
   }

   public boolean isOverflowMenuShowPending() {
      boolean var1;
      if (this.mPostedOpenRunnable == null && !this.isOverflowMenuShowing()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isOverflowMenuShowing() {
      ActionMenuPresenter.OverflowPopup var2 = this.mOverflowPopup;
      boolean var1;
      if (var2 != null && var2.isShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOverflowReserved() {
      return this.mReserveOverflow;
   }

   @Override
   public void onCloseMenu(MenuBuilder var1, boolean var2) {
      this.dismissPopupMenus();
      super.onCloseMenu(var1, var2);
   }

   public void onConfigurationChanged(Configuration var1) {
      if (!this.mMaxItemsSet) {
         this.mMaxItems = ActionBarPolicy.get(this.mContext).getMaxActionButtons();
      }

      if (this.mMenu != null) {
         this.mMenu.onItemsChanged(true);
      }
   }

   @Override
   public void onRestoreInstanceState(Parcelable var1) {
      if (var1 instanceof ActionMenuPresenter.SavedState) {
         ActionMenuPresenter.SavedState var2 = (ActionMenuPresenter.SavedState)var1;
         if (var2.openSubMenuId > 0) {
            MenuItem var3 = this.mMenu.findItem(var2.openSubMenuId);
            if (var3 != null) {
               this.onSubMenuSelected((SubMenuBuilder)var3.getSubMenu());
            }
         }
      }
   }

   @Override
   public Parcelable onSaveInstanceState() {
      ActionMenuPresenter.SavedState var1 = new ActionMenuPresenter.SavedState();
      var1.openSubMenuId = this.mOpenSubMenuId;
      return var1;
   }

   @Override
   public boolean onSubMenuSelected(SubMenuBuilder var1) {
      boolean var4 = var1.hasVisibleItems();
      boolean var5 = false;
      if (!var4) {
         return false;
      } else {
         SubMenuBuilder var6 = var1;

         while (var6.getParentMenu() != this.mMenu) {
            var6 = (SubMenuBuilder)var6.getParentMenu();
         }

         View var7 = this.findViewForItem(var6.getItem());
         if (var7 == null) {
            return false;
         } else {
            this.mOpenSubMenuId = var1.getItem().getItemId();
            int var3 = var1.size();
            int var2 = 0;

            while (true) {
               var4 = var5;
               if (var2 >= var3) {
                  break;
               }

               MenuItem var9 = var1.getItem(var2);
               if (var9.isVisible() && var9.getIcon() != null) {
                  var4 = true;
                  break;
               }

               var2++;
            }

            ActionMenuPresenter.ActionButtonSubmenu var10 = new ActionMenuPresenter.ActionButtonSubmenu(this, this.mContext, var1, var7);
            this.mActionButtonPopup = var10;
            var10.setForceShowIcon(var4);
            this.mActionButtonPopup.show();
            super.onSubMenuSelected(var1);
            return true;
         }
      }
   }

   @Override
   public void onSubUiVisibilityChanged(boolean var1) {
      if (var1) {
         super.onSubMenuSelected(null);
      } else if (this.mMenu != null) {
         this.mMenu.close(false);
      }
   }

   public void setExpandedActionViewsExclusive(boolean var1) {
      this.mExpandedActionViewsExclusive = var1;
   }

   public void setItemLimit(int var1) {
      this.mMaxItems = var1;
      this.mMaxItemsSet = true;
   }

   public void setMenuView(ActionMenuView var1) {
      this.mMenuView = var1;
      var1.initialize(this.mMenu);
   }

   public void setOverflowIcon(Drawable var1) {
      ActionMenuPresenter.OverflowMenuButton var2 = this.mOverflowButton;
      if (var2 != null) {
         var2.setImageDrawable(var1);
      } else {
         this.mPendingOverflowIconSet = true;
         this.mPendingOverflowIcon = var1;
      }
   }

   public void setReserveOverflow(boolean var1) {
      this.mReserveOverflow = var1;
      this.mReserveOverflowSet = true;
   }

   public void setWidthLimit(int var1, boolean var2) {
      this.mWidthLimit = var1;
      this.mStrictWidthLimit = var2;
      this.mWidthLimitSet = true;
   }

   @Override
   public boolean shouldIncludeItem(int var1, MenuItemImpl var2) {
      return var2.isActionButton();
   }

   public boolean showOverflowMenu() {
      if (this.mReserveOverflow
         && !this.isOverflowMenuShowing()
         && this.mMenu != null
         && this.mMenuView != null
         && this.mPostedOpenRunnable == null
         && !this.mMenu.getNonActionItems().isEmpty()) {
         this.mPostedOpenRunnable = new ActionMenuPresenter.OpenOverflowRunnable(
            this, new ActionMenuPresenter.OverflowPopup(this, this.mContext, this.mMenu, this.mOverflowButton, true)
         );
         ((View)this.mMenuView).post(this.mPostedOpenRunnable);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void updateMenuView(boolean var1) {
      super.updateMenuView(var1);
      ((View)this.mMenuView).requestLayout();
      MenuBuilder var5 = this.mMenu;
      boolean var3 = false;
      if (var5 != null) {
         ArrayList var6 = this.mMenu.getActionItems();
         int var4 = var6.size();

         for (int var2 = 0; var2 < var4; var2++) {
            ActionProvider var9 = ((MenuItemImpl)var6.get(var2)).getSupportActionProvider();
            if (var9 != null) {
               var9.setSubUiVisibilityListener(this);
            }
         }
      }

      ArrayList var10;
      if (this.mMenu != null) {
         var10 = this.mMenu.getNonActionItems();
      } else {
         var10 = null;
      }

      boolean var7 = var3;
      if (this.mReserveOverflow) {
         var7 = var3;
         if (var10 != null) {
            int var8 = var10.size();
            if (var8 == 1) {
               var7 = ((MenuItemImpl)var10.get(0)).isActionViewExpanded() ^ true;
            } else {
               var7 = var3;
               if (var8 > 0) {
                  var7 = true;
               }
            }
         }
      }

      if (var7) {
         if (this.mOverflowButton == null) {
            this.mOverflowButton = new ActionMenuPresenter.OverflowMenuButton(this, this.mSystemContext);
         }

         ViewGroup var11 = (ViewGroup)this.mOverflowButton.getParent();
         if (var11 != this.mMenuView) {
            if (var11 != null) {
               var11.removeView(this.mOverflowButton);
            }

            ActionMenuView var12 = (ActionMenuView)this.mMenuView;
            var12.addView(this.mOverflowButton, var12.generateOverflowButtonLayoutParams());
         }
      } else {
         ActionMenuPresenter.OverflowMenuButton var13 = this.mOverflowButton;
         if (var13 != null && var13.getParent() == this.mMenuView) {
            ((ViewGroup)this.mMenuView).removeView(this.mOverflowButton);
         }
      }

      ((ActionMenuView)this.mMenuView).setOverflowReserved(this.mReserveOverflow);
   }

   private class ActionButtonSubmenu extends MenuPopupHelper {
      final ActionMenuPresenter this$0;

      public ActionButtonSubmenu(ActionMenuPresenter var1, Context var2, SubMenuBuilder var3, View var4) {
         super(var2, var3, var4, false, R.attr.actionOverflowMenuStyle);
         this.this$0 = var1;
         if (!((MenuItemImpl)var3.getItem()).isActionButton()) {
            Object var5;
            if (var1.mOverflowButton == null) {
               var5 = (View)var1.mMenuView;
            } else {
               var5 = var1.mOverflowButton;
            }

            this.setAnchorView((View)var5);
         }

         this.setPresenterCallback(var1.mPopupPresenterCallback);
      }

      @Override
      protected void onDismiss() {
         this.this$0.mActionButtonPopup = null;
         this.this$0.mOpenSubMenuId = 0;
         super.onDismiss();
      }
   }

   private class ActionMenuPopupCallback extends ActionMenuItemView.PopupCallback {
      final ActionMenuPresenter this$0;

      ActionMenuPopupCallback(ActionMenuPresenter var1) {
         this.this$0 = var1;
      }

      @Override
      public ShowableListMenu getPopup() {
         MenuPopup var1;
         if (this.this$0.mActionButtonPopup != null) {
            var1 = this.this$0.mActionButtonPopup.getPopup();
         } else {
            var1 = null;
         }

         return var1;
      }
   }

   private class OpenOverflowRunnable implements Runnable {
      private ActionMenuPresenter.OverflowPopup mPopup;
      final ActionMenuPresenter this$0;

      public OpenOverflowRunnable(ActionMenuPresenter var1, ActionMenuPresenter.OverflowPopup var2) {
         this.this$0 = var1;
         this.mPopup = var2;
      }

      @Override
      public void run() {
         if (this.this$0.mMenu != null) {
            this.this$0.mMenu.changeMenuMode();
         }

         View var1 = (View)this.this$0.mMenuView;
         if (var1 != null && var1.getWindowToken() != null && this.mPopup.tryShow()) {
            this.this$0.mOverflowPopup = this.mPopup;
         }

         this.this$0.mPostedOpenRunnable = null;
      }
   }

   private class OverflowMenuButton extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {
      final ActionMenuPresenter this$0;

      public OverflowMenuButton(ActionMenuPresenter var1, Context var2) {
         super(var2, null, R.attr.actionOverflowButtonStyle);
         this.this$0 = var1;
         this.setClickable(true);
         this.setFocusable(true);
         this.setVisibility(0);
         this.setEnabled(true);
         TooltipCompat.setTooltipText(this, this.getContentDescription());
         this.setOnTouchListener(new ForwardingListener(this, this, var1) {
            final ActionMenuPresenter.OverflowMenuButton this$1;
            final ActionMenuPresenter val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var3;
            }

            @Override
            public ShowableListMenu getPopup() {
               return this.this$1.this$0.mOverflowPopup == null ? null : this.this$1.this$0.mOverflowPopup.getPopup();
            }

            @Override
            public boolean onForwardingStarted() {
               this.this$1.this$0.showOverflowMenu();
               return true;
            }

            @Override
            public boolean onForwardingStopped() {
               if (this.this$1.this$0.mPostedOpenRunnable != null) {
                  return false;
               } else {
                  this.this$1.this$0.hideOverflowMenu();
                  return true;
               }
            }
         });
      }

      @Override
      public boolean needsDividerAfter() {
         return false;
      }

      @Override
      public boolean needsDividerBefore() {
         return false;
      }

      public boolean performClick() {
         if (super.performClick()) {
            return true;
         } else {
            this.playSoundEffect(0);
            this.this$0.showOverflowMenu();
            return true;
         }
      }

      protected boolean setFrame(int var1, int var2, int var3, int var4) {
         boolean var8 = super.setFrame(var1, var2, var3, var4);
         Drawable var10 = this.getDrawable();
         Drawable var9 = this.getBackground();
         if (var10 != null && var9 != null) {
            int var6 = this.getWidth();
            var3 = this.getHeight();
            var1 = Math.max(var6, var3) / 2;
            int var5 = this.getPaddingLeft();
            int var7 = this.getPaddingRight();
            var4 = this.getPaddingTop();
            var2 = this.getPaddingBottom();
            var5 = (var6 + (var5 - var7)) / 2;
            var2 = (var3 + (var4 - var2)) / 2;
            DrawableCompat.setHotspotBounds(var9, var5 - var1, var2 - var1, var5 + var1, var2 + var1);
         }

         return var8;
      }
   }

   private class OverflowPopup extends MenuPopupHelper {
      final ActionMenuPresenter this$0;

      public OverflowPopup(ActionMenuPresenter var1, Context var2, MenuBuilder var3, View var4, boolean var5) {
         super(var2, var3, var4, var5, R.attr.actionOverflowMenuStyle);
         this.this$0 = var1;
         this.setGravity(8388613);
         this.setPresenterCallback(var1.mPopupPresenterCallback);
      }

      @Override
      protected void onDismiss() {
         if (this.this$0.mMenu != null) {
            this.this$0.mMenu.close();
         }

         this.this$0.mOverflowPopup = null;
         super.onDismiss();
      }
   }

   private class PopupPresenterCallback implements MenuPresenter.Callback {
      final ActionMenuPresenter this$0;

      PopupPresenterCallback(ActionMenuPresenter var1) {
         this.this$0 = var1;
      }

      @Override
      public void onCloseMenu(MenuBuilder var1, boolean var2) {
         if (var1 instanceof SubMenuBuilder) {
            var1.getRootMenu().close(false);
         }

         MenuPresenter.Callback var3 = this.this$0.getCallback();
         if (var3 != null) {
            var3.onCloseMenu(var1, var2);
         }
      }

      @Override
      public boolean onOpenSubMenu(MenuBuilder var1) {
         MenuBuilder var3 = this.this$0.mMenu;
         boolean var2 = false;
         if (var1 == var3) {
            return false;
         } else {
            this.this$0.mOpenSubMenuId = ((SubMenuBuilder)var1).getItem().getItemId();
            MenuPresenter.Callback var4 = this.this$0.getCallback();
            if (var4 != null) {
               var2 = var4.onOpenSubMenu(var1);
            }

            return var2;
         }
      }
   }

   private static class SavedState implements Parcelable {
      public static final Creator<ActionMenuPresenter.SavedState> CREATOR = new Creator<ActionMenuPresenter.SavedState>() {
         public ActionMenuPresenter.SavedState createFromParcel(Parcel var1) {
            return new ActionMenuPresenter.SavedState(var1);
         }

         public ActionMenuPresenter.SavedState[] newArray(int var1) {
            return new ActionMenuPresenter.SavedState[var1];
         }
      };
      public int openSubMenuId;

      SavedState() {
      }

      SavedState(Parcel var1) {
         this.openSubMenuId = var1.readInt();
      }

      public int describeContents() {
         return 0;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeInt(this.openSubMenuId);
      }
   }
}

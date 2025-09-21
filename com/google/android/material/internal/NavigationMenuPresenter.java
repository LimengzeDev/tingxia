package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat.CollectionInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.google.android.material.R;
import java.util.ArrayList;

public class NavigationMenuPresenter implements MenuPresenter {
   public static final int NO_TEXT_APPEARANCE_SET = 0;
   private static final String STATE_ADAPTER = "android:menu:adapter";
   private static final String STATE_HEADER = "android:menu:header";
   private static final String STATE_HIERARCHY = "android:menu:list";
   NavigationMenuPresenter.NavigationMenuAdapter adapter;
   private Callback callback;
   int dividerInsetEnd;
   int dividerInsetStart;
   boolean hasCustomItemIconSize;
   LinearLayout headerLayout;
   ColorStateList iconTintList;
   private int id;
   boolean isBehindStatusBar;
   Drawable itemBackground;
   int itemHorizontalPadding;
   int itemIconPadding;
   int itemIconSize;
   private int itemMaxLines;
   int itemVerticalPadding;
   LayoutInflater layoutInflater;
   MenuBuilder menu;
   private NavigationMenuView menuView;
   final OnClickListener onClickListener;
   private int overScrollMode;
   int paddingSeparator;
   private int paddingTopDefault;
   ColorStateList subheaderColor;
   int subheaderInsetEnd;
   int subheaderInsetStart;
   int subheaderTextAppearance = 0;
   int textAppearance = 0;
   ColorStateList textColor;

   public NavigationMenuPresenter() {
      this.isBehindStatusBar = true;
      this.overScrollMode = -1;
      this.onClickListener = new OnClickListener(this) {
         final NavigationMenuPresenter this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            NavigationMenuItemView var4 = (NavigationMenuItemView)var1;
            NavigationMenuPresenter var5 = this.this$0;
            boolean var2 = true;
            var5.setUpdateSuspended(true);
            MenuItemImpl var6 = var4.getItemData();
            boolean var3 = this.this$0.menu.performItemAction(var6, this.this$0, 0);
            if (var6 != null && var6.isCheckable() && var3) {
               this.this$0.adapter.setCheckedItem(var6);
            } else {
               var2 = false;
            }

            this.this$0.setUpdateSuspended(false);
            if (var2) {
               this.this$0.updateMenuView(false);
            }
         }
      };
   }

   private void updateTopPadding() {
      int var1;
      if (this.headerLayout.getChildCount() == 0 && this.isBehindStatusBar) {
         var1 = this.paddingTopDefault;
      } else {
         var1 = 0;
      }

      NavigationMenuView var2 = this.menuView;
      var2.setPadding(0, var1, 0, var2.getPaddingBottom());
   }

   public void addHeaderView(View var1) {
      this.headerLayout.addView(var1);
      NavigationMenuView var2 = this.menuView;
      var2.setPadding(0, 0, 0, var2.getPaddingBottom());
   }

   public boolean collapseItemActionView(MenuBuilder var1, MenuItemImpl var2) {
      return false;
   }

   public void dispatchApplyWindowInsets(WindowInsetsCompat var1) {
      int var2 = var1.getSystemWindowInsetTop();
      if (this.paddingTopDefault != var2) {
         this.paddingTopDefault = var2;
         this.updateTopPadding();
      }

      NavigationMenuView var3 = this.menuView;
      var3.setPadding(0, var3.getPaddingTop(), 0, var1.getSystemWindowInsetBottom());
      ViewCompat.dispatchApplyWindowInsets(this.headerLayout, var1);
   }

   public boolean expandItemActionView(MenuBuilder var1, MenuItemImpl var2) {
      return false;
   }

   public boolean flagActionItems() {
      return false;
   }

   public MenuItemImpl getCheckedItem() {
      return this.adapter.getCheckedItem();
   }

   public int getDividerInsetEnd() {
      return this.dividerInsetEnd;
   }

   public int getDividerInsetStart() {
      return this.dividerInsetStart;
   }

   public int getHeaderCount() {
      return this.headerLayout.getChildCount();
   }

   public View getHeaderView(int var1) {
      return this.headerLayout.getChildAt(var1);
   }

   public int getId() {
      return this.id;
   }

   public Drawable getItemBackground() {
      return this.itemBackground;
   }

   public int getItemHorizontalPadding() {
      return this.itemHorizontalPadding;
   }

   public int getItemIconPadding() {
      return this.itemIconPadding;
   }

   public int getItemMaxLines() {
      return this.itemMaxLines;
   }

   public ColorStateList getItemTextColor() {
      return this.textColor;
   }

   public ColorStateList getItemTintList() {
      return this.iconTintList;
   }

   public int getItemVerticalPadding() {
      return this.itemVerticalPadding;
   }

   public MenuView getMenuView(ViewGroup var1) {
      if (this.menuView == null) {
         NavigationMenuView var3 = (NavigationMenuView)this.layoutInflater.inflate(R.layout.design_navigation_menu, var1, false);
         this.menuView = var3;
         var3.setAccessibilityDelegateCompat(new NavigationMenuPresenter.NavigationMenuViewAccessibilityDelegate(this, this.menuView));
         if (this.adapter == null) {
            this.adapter = new NavigationMenuPresenter.NavigationMenuAdapter(this);
         }

         int var2 = this.overScrollMode;
         if (var2 != -1) {
            this.menuView.setOverScrollMode(var2);
         }

         this.headerLayout = (LinearLayout)this.layoutInflater.inflate(R.layout.design_navigation_item_header, this.menuView, false);
         this.menuView.setAdapter(this.adapter);
      }

      return this.menuView;
   }

   public int getSubheaderInsetEnd() {
      return this.subheaderInsetEnd;
   }

   public int getSubheaderInsetStart() {
      return this.subheaderInsetStart;
   }

   public View inflateHeaderView(int var1) {
      View var2 = this.layoutInflater.inflate(var1, this.headerLayout, false);
      this.addHeaderView(var2);
      return var2;
   }

   public void initForMenu(Context var1, MenuBuilder var2) {
      this.layoutInflater = LayoutInflater.from(var1);
      this.menu = var2;
      this.paddingSeparator = var1.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
   }

   public boolean isBehindStatusBar() {
      return this.isBehindStatusBar;
   }

   public void onCloseMenu(MenuBuilder var1, boolean var2) {
      Callback var3 = this.callback;
      if (var3 != null) {
         var3.onCloseMenu(var1, var2);
      }
   }

   public void onRestoreInstanceState(Parcelable var1) {
      if (var1 instanceof Bundle) {
         Bundle var3 = (Bundle)var1;
         SparseArray var2 = var3.getSparseParcelableArray("android:menu:list");
         if (var2 != null) {
            this.menuView.restoreHierarchyState(var2);
         }

         Bundle var5 = var3.getBundle("android:menu:adapter");
         if (var5 != null) {
            this.adapter.restoreInstanceState(var5);
         }

         SparseArray var4 = var3.getSparseParcelableArray("android:menu:header");
         if (var4 != null) {
            this.headerLayout.restoreHierarchyState(var4);
         }
      }
   }

   public Parcelable onSaveInstanceState() {
      Bundle var1 = new Bundle();
      if (this.menuView != null) {
         SparseArray var2 = new SparseArray();
         this.menuView.saveHierarchyState(var2);
         var1.putSparseParcelableArray("android:menu:list", var2);
      }

      NavigationMenuPresenter.NavigationMenuAdapter var3 = this.adapter;
      if (var3 != null) {
         var1.putBundle("android:menu:adapter", var3.createInstanceState());
      }

      if (this.headerLayout != null) {
         SparseArray var4 = new SparseArray();
         this.headerLayout.saveHierarchyState(var4);
         var1.putSparseParcelableArray("android:menu:header", var4);
      }

      return var1;
   }

   public boolean onSubMenuSelected(SubMenuBuilder var1) {
      return false;
   }

   public void removeHeaderView(View var1) {
      this.headerLayout.removeView(var1);
      if (this.headerLayout.getChildCount() == 0) {
         NavigationMenuView var2 = this.menuView;
         var2.setPadding(0, this.paddingTopDefault, 0, var2.getPaddingBottom());
      }
   }

   public void setBehindStatusBar(boolean var1) {
      if (this.isBehindStatusBar != var1) {
         this.isBehindStatusBar = var1;
         this.updateTopPadding();
      }
   }

   public void setCallback(Callback var1) {
      this.callback = var1;
   }

   public void setCheckedItem(MenuItemImpl var1) {
      this.adapter.setCheckedItem(var1);
   }

   public void setDividerInsetEnd(int var1) {
      this.dividerInsetEnd = var1;
      this.updateMenuView(false);
   }

   public void setDividerInsetStart(int var1) {
      this.dividerInsetStart = var1;
      this.updateMenuView(false);
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setItemBackground(Drawable var1) {
      this.itemBackground = var1;
      this.updateMenuView(false);
   }

   public void setItemHorizontalPadding(int var1) {
      this.itemHorizontalPadding = var1;
      this.updateMenuView(false);
   }

   public void setItemIconPadding(int var1) {
      this.itemIconPadding = var1;
      this.updateMenuView(false);
   }

   public void setItemIconSize(int var1) {
      if (this.itemIconSize != var1) {
         this.itemIconSize = var1;
         this.hasCustomItemIconSize = true;
         this.updateMenuView(false);
      }
   }

   public void setItemIconTintList(ColorStateList var1) {
      this.iconTintList = var1;
      this.updateMenuView(false);
   }

   public void setItemMaxLines(int var1) {
      this.itemMaxLines = var1;
      this.updateMenuView(false);
   }

   public void setItemTextAppearance(int var1) {
      this.textAppearance = var1;
      this.updateMenuView(false);
   }

   public void setItemTextColor(ColorStateList var1) {
      this.textColor = var1;
      this.updateMenuView(false);
   }

   public void setItemVerticalPadding(int var1) {
      this.itemVerticalPadding = var1;
      this.updateMenuView(false);
   }

   public void setOverScrollMode(int var1) {
      this.overScrollMode = var1;
      NavigationMenuView var2 = this.menuView;
      if (var2 != null) {
         var2.setOverScrollMode(var1);
      }
   }

   public void setSubheaderColor(ColorStateList var1) {
      this.subheaderColor = var1;
      this.updateMenuView(false);
   }

   public void setSubheaderInsetEnd(int var1) {
      this.subheaderInsetEnd = var1;
      this.updateMenuView(false);
   }

   public void setSubheaderInsetStart(int var1) {
      this.subheaderInsetStart = var1;
      this.updateMenuView(false);
   }

   public void setSubheaderTextAppearance(int var1) {
      this.subheaderTextAppearance = var1;
      this.updateMenuView(false);
   }

   public void setUpdateSuspended(boolean var1) {
      NavigationMenuPresenter.NavigationMenuAdapter var2 = this.adapter;
      if (var2 != null) {
         var2.setUpdateSuspended(var1);
      }
   }

   public void updateMenuView(boolean var1) {
      NavigationMenuPresenter.NavigationMenuAdapter var2 = this.adapter;
      if (var2 != null) {
         var2.update();
      }
   }

   private static class HeaderViewHolder extends NavigationMenuPresenter.ViewHolder {
      public HeaderViewHolder(View var1) {
         super(var1);
      }
   }

   private class NavigationMenuAdapter extends Adapter<NavigationMenuPresenter.ViewHolder> {
      private static final String STATE_ACTION_VIEWS = "android:menu:action_views";
      private static final String STATE_CHECKED_ITEM = "android:menu:checked";
      private static final int VIEW_TYPE_HEADER = 3;
      private static final int VIEW_TYPE_NORMAL = 0;
      private static final int VIEW_TYPE_SEPARATOR = 2;
      private static final int VIEW_TYPE_SUBHEADER = 1;
      private MenuItemImpl checkedItem;
      private final ArrayList<NavigationMenuPresenter.NavigationMenuItem> items;
      final NavigationMenuPresenter this$0;
      private boolean updateSuspended;

      NavigationMenuAdapter(NavigationMenuPresenter var1) {
         this.this$0 = var1;
         this.items = new ArrayList<>();
         this.prepareMenuItems();
      }

      private void appendTransparentIconIfMissing(int var1, int var2) {
         while (var1 < var2) {
            ((NavigationMenuPresenter.NavigationMenuTextItem)this.items.get(var1)).needsEmptyIcon = true;
            var1++;
         }
      }

      private void prepareMenuItems() {
         if (!this.updateSuspended) {
            this.updateSuspended = true;
            this.items.clear();
            this.items.add(new NavigationMenuPresenter.NavigationMenuHeaderItem());
            int var5 = -1;
            int var7 = this.this$0.menu.getVisibleItems().size();
            int var4 = 0;
            boolean var11 = false;
            int var2 = 0;

            while (var4 < var7) {
               MenuItemImpl var13 = (MenuItemImpl)this.this$0.menu.getVisibleItems().get(var4);
               if (var13.isChecked()) {
                  this.setCheckedItem(var13);
               }

               if (var13.isCheckable()) {
                  var13.setExclusiveCheckable(false);
               }

               int var3;
               int var6;
               boolean var10;
               if (!var13.hasSubMenu()) {
                  var6 = var13.getGroupId();
                  int var15;
                  if (var6 != var5) {
                     var2 = this.items.size();
                     if (var13.getIcon() != null) {
                        var11 = true;
                     } else {
                        var11 = false;
                     }

                     var10 = var11;
                     var15 = var2;
                     if (var4 != 0) {
                        var15 = var2 + 1;
                        this.items.add(new NavigationMenuPresenter.NavigationMenuSeparatorItem(this.this$0.paddingSeparator, this.this$0.paddingSeparator));
                        var10 = var11;
                     }
                  } else {
                     var10 = var11;
                     var15 = var2;
                     if (!var11) {
                        var10 = var11;
                        var15 = var2;
                        if (var13.getIcon() != null) {
                           this.appendTransparentIconIfMissing(var2, this.items.size());
                           var10 = true;
                           var15 = var2;
                        }
                     }
                  }

                  NavigationMenuPresenter.NavigationMenuTextItem var20 = new NavigationMenuPresenter.NavigationMenuTextItem(var13);
                  var20.needsEmptyIcon = var10;
                  this.items.add(var20);
                  var3 = var15;
               } else {
                  SubMenu var14 = var13.getSubMenu();
                  var6 = var5;
                  var10 = var11;
                  var3 = var2;
                  if (var14.hasVisibleItems()) {
                     if (var4 != 0) {
                        this.items.add(new NavigationMenuPresenter.NavigationMenuSeparatorItem(this.this$0.paddingSeparator, 0));
                     }

                     this.items.add(new NavigationMenuPresenter.NavigationMenuTextItem(var13));
                     int var8 = this.items.size();
                     int var9 = var14.size();
                     var6 = 0;
                     boolean var1 = false;

                     while (var6 < var9) {
                        MenuItemImpl var12 = (MenuItemImpl)var14.getItem(var6);
                        boolean var17 = var1;
                        if (var12.isVisible()) {
                           var17 = var1;
                           if (!var1) {
                              var17 = var1;
                              if (var12.getIcon() != null) {
                                 var17 = true;
                              }
                           }

                           if (var12.isCheckable()) {
                              var12.setExclusiveCheckable(false);
                           }

                           if (var13.isChecked()) {
                              this.setCheckedItem(var13);
                           }

                           this.items.add(new NavigationMenuPresenter.NavigationMenuTextItem(var12));
                        }

                        var6++;
                        var1 = var17;
                     }

                     var6 = var5;
                     var10 = var11;
                     var3 = var2;
                     if (var1) {
                        this.appendTransparentIconIfMissing(var8, this.items.size());
                        var6 = var5;
                        var10 = var11;
                        var3 = var2;
                     }
                  }
               }

               var4++;
               var5 = var6;
               var11 = var10;
               var2 = var3;
            }

            this.updateSuspended = false;
         }
      }

      public Bundle createInstanceState() {
         Bundle var4 = new Bundle();
         MenuItemImpl var3 = this.checkedItem;
         if (var3 != null) {
            var4.putInt("android:menu:checked", var3.getItemId());
         }

         SparseArray var5 = new SparseArray();
         int var1 = 0;

         for (int var2 = this.items.size(); var1 < var2; var1++) {
            NavigationMenuPresenter.NavigationMenuItem var8 = this.items.get(var1);
            if (var8 instanceof NavigationMenuPresenter.NavigationMenuTextItem) {
               MenuItemImpl var6 = ((NavigationMenuPresenter.NavigationMenuTextItem)var8).getMenuItem();
               View var9;
               if (var6 != null) {
                  var9 = var6.getActionView();
               } else {
                  var9 = null;
               }

               if (var9 != null) {
                  ParcelableSparseArray var7 = new ParcelableSparseArray();
                  var9.saveHierarchyState(var7);
                  var5.put(var6.getItemId(), var7);
               }
            }
         }

         var4.putSparseParcelableArray("android:menu:action_views", var5);
         return var4;
      }

      public MenuItemImpl getCheckedItem() {
         return this.checkedItem;
      }

      public int getItemCount() {
         return this.items.size();
      }

      public long getItemId(int var1) {
         return (long)var1;
      }

      public int getItemViewType(int var1) {
         NavigationMenuPresenter.NavigationMenuItem var2 = this.items.get(var1);
         if (var2 instanceof NavigationMenuPresenter.NavigationMenuSeparatorItem) {
            return 2;
         } else if (var2 instanceof NavigationMenuPresenter.NavigationMenuHeaderItem) {
            return 3;
         } else if (var2 instanceof NavigationMenuPresenter.NavigationMenuTextItem) {
            return ((NavigationMenuPresenter.NavigationMenuTextItem)var2).getMenuItem().hasSubMenu() ? 1 : 0;
         } else {
            throw new RuntimeException("Unknown item type.");
         }
      }

      int getRowCount() {
         int var1 = this.this$0.headerLayout.getChildCount();
         int var2 = 0;
         if (var1 == 0) {
            var1 = 0;
         } else {
            var1 = 1;
         }

         while (var2 < this.this$0.adapter.getItemCount()) {
            int var3 = var1;
            if (this.this$0.adapter.getItemViewType(var2) == 0) {
               var3 = var1 + 1;
            }

            var2++;
            var1 = var3;
         }

         return var1;
      }

      public void onBindViewHolder(NavigationMenuPresenter.ViewHolder var1, int var2) {
         int var3 = this.getItemViewType(var2);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 == 2) {
                  NavigationMenuPresenter.NavigationMenuSeparatorItem var4 = (NavigationMenuPresenter.NavigationMenuSeparatorItem)this.items.get(var2);
                  var1.itemView.setPadding(this.this$0.dividerInsetStart, var4.getPaddingTop(), this.this$0.dividerInsetEnd, var4.getPaddingBottom());
               }
            } else {
               TextView var5 = (TextView)var1.itemView;
               var5.setText(((NavigationMenuPresenter.NavigationMenuTextItem)this.items.get(var2)).getMenuItem().getTitle());
               if (this.this$0.subheaderTextAppearance != 0) {
                  TextViewCompat.setTextAppearance(var5, this.this$0.subheaderTextAppearance);
               }

               var5.setPadding(this.this$0.subheaderInsetStart, var5.getPaddingTop(), this.this$0.subheaderInsetEnd, var5.getPaddingBottom());
               if (this.this$0.subheaderColor != null) {
                  var5.setTextColor(this.this$0.subheaderColor);
               }
            }
         } else {
            NavigationMenuItemView var8 = (NavigationMenuItemView)var1.itemView;
            var8.setIconTintList(this.this$0.iconTintList);
            if (this.this$0.textAppearance != 0) {
               var8.setTextAppearance(this.this$0.textAppearance);
            }

            if (this.this$0.textColor != null) {
               var8.setTextColor(this.this$0.textColor);
            }

            Drawable var6;
            if (this.this$0.itemBackground != null) {
               var6 = this.this$0.itemBackground.getConstantState().newDrawable();
            } else {
               var6 = null;
            }

            ViewCompat.setBackground(var8, var6);
            NavigationMenuPresenter.NavigationMenuTextItem var7 = (NavigationMenuPresenter.NavigationMenuTextItem)this.items.get(var2);
            var8.setNeedsEmptyIcon(var7.needsEmptyIcon);
            var8.setPadding(
               this.this$0.itemHorizontalPadding, this.this$0.itemVerticalPadding, this.this$0.itemHorizontalPadding, this.this$0.itemVerticalPadding
            );
            var8.setIconPadding(this.this$0.itemIconPadding);
            if (this.this$0.hasCustomItemIconSize) {
               var8.setIconSize(this.this$0.itemIconSize);
            }

            var8.setMaxLines(this.this$0.itemMaxLines);
            var8.initialize(var7.getMenuItem(), 0);
         }
      }

      public NavigationMenuPresenter.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  return var2 != 3 ? null : new NavigationMenuPresenter.HeaderViewHolder(this.this$0.headerLayout);
               } else {
                  return new NavigationMenuPresenter.SeparatorViewHolder(this.this$0.layoutInflater, var1);
               }
            } else {
               return new NavigationMenuPresenter.SubheaderViewHolder(this.this$0.layoutInflater, var1);
            }
         } else {
            return new NavigationMenuPresenter.NormalViewHolder(this.this$0.layoutInflater, var1, this.this$0.onClickListener);
         }
      }

      public void onViewRecycled(NavigationMenuPresenter.ViewHolder var1) {
         if (var1 instanceof NavigationMenuPresenter.NormalViewHolder) {
            ((NavigationMenuItemView)var1.itemView).recycle();
         }
      }

      public void restoreInstanceState(Bundle var1) {
         byte var3 = 0;
         int var5 = var1.getInt("android:menu:checked", 0);
         if (var5 != 0) {
            this.updateSuspended = true;
            int var4 = this.items.size();

            for (int var2 = 0; var2 < var4; var2++) {
               NavigationMenuPresenter.NavigationMenuItem var6 = this.items.get(var2);
               if (var6 instanceof NavigationMenuPresenter.NavigationMenuTextItem) {
                  MenuItemImpl var11 = ((NavigationMenuPresenter.NavigationMenuTextItem)var6).getMenuItem();
                  if (var11 != null && var11.getItemId() == var5) {
                     this.setCheckedItem(var11);
                     break;
                  }
               }
            }

            this.updateSuspended = false;
            this.prepareMenuItems();
         }

         SparseArray var8 = var1.getSparseParcelableArray("android:menu:action_views");
         if (var8 != null) {
            int var10 = this.items.size();

            for (int var9 = var3; var9 < var10; var9++) {
               NavigationMenuPresenter.NavigationMenuItem var12 = this.items.get(var9);
               if (var12 instanceof NavigationMenuPresenter.NavigationMenuTextItem) {
                  MenuItemImpl var7 = ((NavigationMenuPresenter.NavigationMenuTextItem)var12).getMenuItem();
                  if (var7 != null) {
                     View var13 = var7.getActionView();
                     if (var13 != null) {
                        ParcelableSparseArray var14 = (ParcelableSparseArray)var8.get(var7.getItemId());
                        if (var14 != null) {
                           var13.restoreHierarchyState(var14);
                        }
                     }
                  }
               }
            }
         }
      }

      public void setCheckedItem(MenuItemImpl var1) {
         if (this.checkedItem != var1 && var1.isCheckable()) {
            MenuItemImpl var2 = this.checkedItem;
            if (var2 != null) {
               var2.setChecked(false);
            }

            this.checkedItem = var1;
            var1.setChecked(true);
         }
      }

      public void setUpdateSuspended(boolean var1) {
         this.updateSuspended = var1;
      }

      public void update() {
         this.prepareMenuItems();
         this.notifyDataSetChanged();
      }
   }

   private static class NavigationMenuHeaderItem implements NavigationMenuPresenter.NavigationMenuItem {
      NavigationMenuHeaderItem() {
      }
   }

   private interface NavigationMenuItem {
   }

   private static class NavigationMenuSeparatorItem implements NavigationMenuPresenter.NavigationMenuItem {
      private final int paddingBottom;
      private final int paddingTop;

      public NavigationMenuSeparatorItem(int var1, int var2) {
         this.paddingTop = var1;
         this.paddingBottom = var2;
      }

      public int getPaddingBottom() {
         return this.paddingBottom;
      }

      public int getPaddingTop() {
         return this.paddingTop;
      }
   }

   private static class NavigationMenuTextItem implements NavigationMenuPresenter.NavigationMenuItem {
      private final MenuItemImpl menuItem;
      boolean needsEmptyIcon;

      NavigationMenuTextItem(MenuItemImpl var1) {
         this.menuItem = var1;
      }

      public MenuItemImpl getMenuItem() {
         return this.menuItem;
      }
   }

   private class NavigationMenuViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
      final NavigationMenuPresenter this$0;

      NavigationMenuViewAccessibilityDelegate(NavigationMenuPresenter var1, RecyclerView var2) {
         super(var2);
         this.this$0 = var1;
      }

      public void onInitializeAccessibilityNodeInfo(View var1, AccessibilityNodeInfoCompat var2) {
         super.onInitializeAccessibilityNodeInfo(var1, var2);
         var2.setCollectionInfo(CollectionInfoCompat.obtain(this.this$0.adapter.getRowCount(), 0, false));
      }
   }

   private static class NormalViewHolder extends NavigationMenuPresenter.ViewHolder {
      public NormalViewHolder(LayoutInflater var1, ViewGroup var2, OnClickListener var3) {
         super(var1.inflate(R.layout.design_navigation_item, var2, false));
         this.itemView.setOnClickListener(var3);
      }
   }

   private static class SeparatorViewHolder extends NavigationMenuPresenter.ViewHolder {
      public SeparatorViewHolder(LayoutInflater var1, ViewGroup var2) {
         super(var1.inflate(R.layout.design_navigation_item_separator, var2, false));
      }
   }

   private static class SubheaderViewHolder extends NavigationMenuPresenter.ViewHolder {
      public SubheaderViewHolder(LayoutInflater var1, ViewGroup var2) {
         super(var1.inflate(R.layout.design_navigation_item_subheader, var2, false));
      }
   }

   private abstract static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
      public ViewHolder(View var1) {
         super(var1);
      }
   }
}

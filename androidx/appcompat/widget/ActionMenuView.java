package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewDebug.ExportedProperty;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;

public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {
   static final int GENERATED_ITEM_PADDING = 4;
   static final int MIN_CELL_SIZE = 56;
   private static final String TAG = "ActionMenuView";
   private MenuPresenter.Callback mActionMenuPresenterCallback;
   private boolean mFormatItems;
   private int mFormatItemsWidth;
   private int mGeneratedItemPadding;
   private MenuBuilder mMenu;
   MenuBuilder.Callback mMenuBuilderCallback;
   private int mMinCellSize;
   ActionMenuView.OnMenuItemClickListener mOnMenuItemClickListener;
   private Context mPopupContext;
   private int mPopupTheme;
   private ActionMenuPresenter mPresenter;
   private boolean mReserveOverflow;

   public ActionMenuView(Context var1) {
      this(var1, null);
   }

   public ActionMenuView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setBaselineAligned(false);
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.mMinCellSize = (int)(56.0F * var3);
      this.mGeneratedItemPadding = (int)(var3 * 4.0F);
      this.mPopupContext = var1;
      this.mPopupTheme = 0;
   }

   static int measureChildForCells(View var0, int var1, int var2, int var3, int var4) {
      ActionMenuView.LayoutParams var10 = (ActionMenuView.LayoutParams)var0.getLayoutParams();
      int var6 = MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(var3) - var4, MeasureSpec.getMode(var3));
      ActionMenuItemView var9;
      if (var0 instanceof ActionMenuItemView) {
         var9 = (ActionMenuItemView)var0;
      } else {
         var9 = null;
      }

      boolean var8 = true;
      boolean var12;
      if (var9 != null && var9.hasText()) {
         var12 = true;
      } else {
         var12 = false;
      }

      byte var13 = 2;
      if (var2 > 0 && (!var12 || var2 >= 2)) {
         var0.measure(MeasureSpec.makeMeasureSpec(var2 * var1, Integer.MIN_VALUE), var6);
         int var7 = var0.getMeasuredWidth();
         int var5 = var7 / var1;
         var2 = var5;
         if (var7 % var1 != 0) {
            var2 = var5 + 1;
         }

         if (var12 && var2 < 2) {
            var2 = var13;
         }
      } else {
         var2 = 0;
      }

      if (var10.isOverflowButton || !var12) {
         var8 = false;
      }

      var10.expandable = var8;
      var10.cellsUsed = var2;
      var0.measure(MeasureSpec.makeMeasureSpec(var1 * var2, 1073741824), var6);
      return var2;
   }

   private void onMeasureExactFormat(int var1, int var2) {
      int var12 = MeasureSpec.getMode(var2);
      var1 = MeasureSpec.getSize(var1);
      int var6 = MeasureSpec.getSize(var2);
      int var5 = this.getPaddingLeft();
      int var7 = this.getPaddingRight();
      int var13 = this.getPaddingTop() + this.getPaddingBottom();
      int var19 = getChildMeasureSpec(var2, var13, -2);
      int var14 = var1 - (var5 + var7);
      var2 = this.mMinCellSize;
      var1 = var14 / var2;
      if (var1 == 0) {
         this.setMeasuredDimension(var14, 0);
      } else {
         int var20 = var2 + var14 % var2 / var1;
         int var21 = this.getChildCount();
         var5 = 0;
         int var9 = 0;
         int var50 = 0;
         int var11 = 0;
         int var10 = 0;
         int var8 = 0;
         long var22 = 0L;

         while (var9 < var21) {
            View var31 = this.getChildAt(var9);
            if (var31.getVisibility() == 8) {
               var2 = var8;
            } else {
               boolean var30 = var31 instanceof ActionMenuItemView;
               var11++;
               if (var30) {
                  var2 = this.mGeneratedItemPadding;
                  var31.setPadding(var2, 0, var2, 0);
               }

               ActionMenuView.LayoutParams var32 = (ActionMenuView.LayoutParams)var31.getLayoutParams();
               var32.expanded = false;
               var32.extraPixels = 0;
               var32.cellsUsed = 0;
               var32.expandable = false;
               var32.leftMargin = 0;
               var32.rightMargin = 0;
               if (var30 && ((ActionMenuItemView)var31).hasText()) {
                  var30 = true;
               } else {
                  var30 = false;
               }

               var32.preventEdgeOffset = var30;
               if (var32.isOverflowButton) {
                  var2 = 1;
               } else {
                  var2 = var1;
               }

               int var15 = measureChildForCells(var31, var20, var2, var19, var13);
               var10 = Math.max(var10, var15);
               var2 = var8;
               if (var32.expandable) {
                  var2 = var8 + 1;
               }

               if (var32.isOverflowButton) {
                  var50 = 1;
               }

               var1 -= var15;
               var5 = Math.max(var5, var31.getMeasuredHeight());
               if (var15 == 1) {
                  var22 |= (long)(1 << var9);
               }
            }

            var9++;
            var8 = var2;
         }

         boolean var54;
         if (var50 && var11 == 2) {
            var54 = true;
         } else {
            var54 = false;
         }

         int var43 = 0;
         var13 = var1;
         boolean var58 = var54;

         while (true) {
            if (var8 <= 0 || var13 <= 0) {
               var35 = (boolean)var43;
               var43 = var5;
               break;
            }

            int var17 = 0;
            int var16 = 0;
            var14 = Integer.MAX_VALUE;
            long var26 = 0L;

            while (var16 < var21) {
               ActionMenuView.LayoutParams var61 = (ActionMenuView.LayoutParams)this.getChildAt(var16).getLayoutParams();
               int var18;
               long var24;
               if (!var61.expandable) {
                  var1 = var17;
                  var18 = var14;
                  var24 = var26;
               } else if (var61.cellsUsed < var14) {
                  var18 = var61.cellsUsed;
                  var24 = 1L << var16;
                  var1 = 1;
               } else {
                  var1 = var17;
                  var18 = var14;
                  var24 = var26;
                  if (var61.cellsUsed == var14) {
                     var1 = var17 + 1;
                     var24 = var26 | 1L << var16;
                     var18 = var14;
                  }
               }

               var16++;
               var17 = var1;
               var14 = var18;
               var26 = var24;
            }

            var35 = (boolean)var43;
            var43 = var5;
            var22 |= var26;
            if (var17 > var13) {
               break;
            }

            for (int var37 = 0; var37 < var21; var37++) {
               View var65 = this.getChildAt(var37);
               ActionMenuView.LayoutParams var62 = (ActionMenuView.LayoutParams)var65.getLayoutParams();
               long var28 = (long)(1 << var37);
               if ((var26 & var28) == 0L) {
                  long var59 = var22;
                  if (var62.cellsUsed == var14 + 1) {
                     var59 = var22 | var28;
                  }

                  var22 = var59;
               } else {
                  if (var58 && var62.preventEdgeOffset && var13 == 1) {
                     var5 = this.mGeneratedItemPadding;
                     var65.setPadding(var5 + var20, 0, var5, 0);
                  }

                  var62.cellsUsed++;
                  var62.expanded = true;
                  var13--;
               }
            }

            var5 = var5;
            var43 = 1;
         }

         boolean var47;
         if (!var50 && var11 == 1) {
            var47 = 1;
         } else {
            var47 = 0;
         }

         boolean var52;
         if (var13 > 0 && var22 != 0L && (var13 < var11 - 1 || var47 || var10 > 1)) {
            float var4 = (float)Long.bitCount(var22);
            if (!var47) {
               float var3 = var4;
               if ((var22 & 1L) != 0L) {
                  var3 = var4;
                  if (!((ActionMenuView.LayoutParams)this.getChildAt(0).getLayoutParams()).preventEdgeOffset) {
                     var3 = var4 - 0.5F;
                  }
               }

               var47 = var21 - 1;
               var4 = var3;
               if ((var22 & (long)(1 << var47)) != 0L) {
                  var4 = var3;
                  if (!((ActionMenuView.LayoutParams)this.getChildAt(var47).getLayoutParams()).preventEdgeOffset) {
                     var4 = var3 - 0.5F;
                  }
               }
            }

            if (var4 > 0.0F) {
               var47 = (int)((float)(var13 * var20) / var4);
            } else {
               var47 = 0;
            }

            var50 = 0;

            while (true) {
               var52 = var35;
               if (var50 >= var21) {
                  break;
               }

               if ((var22 & (long)(1 << var50)) == 0L) {
                  var52 = var35;
               } else {
                  label160: {
                     View var63 = this.getChildAt(var50);
                     ActionMenuView.LayoutParams var66 = (ActionMenuView.LayoutParams)var63.getLayoutParams();
                     if (var63 instanceof ActionMenuItemView) {
                        var66.extraPixels = var47;
                        var66.expanded = true;
                        if (var50 == 0 && !var66.preventEdgeOffset) {
                           var66.leftMargin = -var47 / 2;
                        }
                     } else {
                        if (!var66.isOverflowButton) {
                           if (var50 != 0) {
                              var66.leftMargin = var47 / 2;
                           }

                           var52 = var35;
                           if (var50 != var21 - 1) {
                              var66.rightMargin = var47 / 2;
                              var52 = var35;
                           }
                           break label160;
                        }

                        var66.extraPixels = var47;
                        var66.expanded = true;
                        var66.rightMargin = -var47 / 2;
                     }

                     var52 = true;
                  }
               }

               var50++;
               var35 = var52;
            }
         } else {
            var52 = var35;
         }

         if (var52) {
            for (int var38 = 0; var38 < var21; var38++) {
               View var67 = this.getChildAt(var38);
               ActionMenuView.LayoutParams var64 = (ActionMenuView.LayoutParams)var67.getLayoutParams();
               if (var64.expanded) {
                  var67.measure(MeasureSpec.makeMeasureSpec(var64.cellsUsed * var20 + var64.extraPixels, 1073741824), var19);
               }
            }
         }

         if (var12 == 1073741824) {
            var43 = var6;
         }

         this.setMeasuredDimension(var14, var43);
      }
   }

   @Override
   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return var1 instanceof ActionMenuView.LayoutParams;
   }

   public void dismissPopupMenus() {
      ActionMenuPresenter var1 = this.mPresenter;
      if (var1 != null) {
         var1.dismissPopupMenus();
      }
   }

   public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent var1) {
      return false;
   }

   protected ActionMenuView.LayoutParams generateDefaultLayoutParams() {
      ActionMenuView.LayoutParams var1 = new ActionMenuView.LayoutParams(-2, -2);
      var1.gravity = 16;
      return var1;
   }

   public ActionMenuView.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new ActionMenuView.LayoutParams(this.getContext(), var1);
   }

   protected ActionMenuView.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      if (var1 != null) {
         ActionMenuView.LayoutParams var2;
         if (var1 instanceof ActionMenuView.LayoutParams) {
            var2 = new ActionMenuView.LayoutParams((ActionMenuView.LayoutParams)var1);
         } else {
            var2 = new ActionMenuView.LayoutParams(var1);
         }

         if (var2.gravity <= 0) {
            var2.gravity = 16;
         }

         return var2;
      } else {
         return this.generateDefaultLayoutParams();
      }
   }

   public ActionMenuView.LayoutParams generateOverflowButtonLayoutParams() {
      ActionMenuView.LayoutParams var1 = this.generateDefaultLayoutParams();
      var1.isOverflowButton = true;
      return var1;
   }

   public Menu getMenu() {
      if (this.mMenu == null) {
         Context var2 = this.getContext();
         MenuBuilder var1 = new MenuBuilder(var2);
         this.mMenu = var1;
         var1.setCallback(new ActionMenuView.MenuBuilderCallback(this));
         ActionMenuPresenter var3 = new ActionMenuPresenter(var2);
         this.mPresenter = var3;
         var3.setReserveOverflow(true);
         ActionMenuPresenter var5 = this.mPresenter;
         Object var4 = this.mActionMenuPresenterCallback;
         if (var4 == null) {
            var4 = new ActionMenuView.ActionMenuPresenterCallback();
         }

         var5.setCallback((MenuPresenter.Callback)var4);
         this.mMenu.addMenuPresenter(this.mPresenter, this.mPopupContext);
         this.mPresenter.setMenuView(this);
      }

      return this.mMenu;
   }

   public Drawable getOverflowIcon() {
      this.getMenu();
      return this.mPresenter.getOverflowIcon();
   }

   public int getPopupTheme() {
      return this.mPopupTheme;
   }

   @Override
   public int getWindowAnimations() {
      return 0;
   }

   protected boolean hasSupportDividerBeforeChildAt(int var1) {
      boolean var3 = false;
      if (var1 == 0) {
         return false;
      } else {
         View var4 = this.getChildAt(var1 - 1);
         View var5 = this.getChildAt(var1);
         boolean var2 = var3;
         if (var1 < this.getChildCount()) {
            var2 = var3;
            if (var4 instanceof ActionMenuView.ActionMenuChildView) {
               var2 = false | ((ActionMenuView.ActionMenuChildView)var4).needsDividerAfter();
            }
         }

         var3 = var2;
         if (var1 > 0) {
            var3 = var2;
            if (var5 instanceof ActionMenuView.ActionMenuChildView) {
               var3 = var2 | ((ActionMenuView.ActionMenuChildView)var5).needsDividerBefore();
            }
         }

         return var3;
      }
   }

   public boolean hideOverflowMenu() {
      ActionMenuPresenter var2 = this.mPresenter;
      boolean var1;
      if (var2 != null && var2.hideOverflowMenu()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void initialize(MenuBuilder var1) {
      this.mMenu = var1;
   }

   @Override
   public boolean invokeItem(MenuItemImpl var1) {
      return this.mMenu.performItemAction(var1, 0);
   }

   public boolean isOverflowMenuShowPending() {
      ActionMenuPresenter var2 = this.mPresenter;
      boolean var1;
      if (var2 != null && var2.isOverflowMenuShowPending()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOverflowMenuShowing() {
      ActionMenuPresenter var2 = this.mPresenter;
      boolean var1;
      if (var2 != null && var2.isOverflowMenuShowing()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOverflowReserved() {
      return this.mReserveOverflow;
   }

   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      ActionMenuPresenter var2 = this.mPresenter;
      if (var2 != null) {
         var2.updateMenuView(false);
         if (this.mPresenter.isOverflowMenuShowing()) {
            this.mPresenter.hideOverflowMenu();
            this.mPresenter.showOverflowMenu();
         }
      }
   }

   public void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.dismissPopupMenus();
   }

   @Override
   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (!this.mFormatItems) {
         super.onLayout(var1, var2, var3, var4, var5);
      } else {
         int var9 = this.getChildCount();
         int var8 = (var5 - var3) / 2;
         int var10 = this.getDividerWidth();
         int var11 = var4 - var2;
         var2 = var11 - this.getPaddingRight() - this.getPaddingLeft();
         var1 = ViewUtils.isLayoutRtl(this);
         var4 = 0;
         int var35 = 0;

         for (var3 = 0; var4 < var9; var4++) {
            View var14 = this.getChildAt(var4);
            if (var14.getVisibility() != 8) {
               ActionMenuView.LayoutParams var15 = (ActionMenuView.LayoutParams)var14.getLayoutParams();
               if (var15.isOverflowButton) {
                  int var6 = var14.getMeasuredWidth();
                  var35 = var6;
                  if (this.hasSupportDividerBeforeChildAt(var4)) {
                     var35 = var6 + var10;
                  }

                  int var12 = var14.getMeasuredHeight();
                  int var7;
                  if (var1) {
                     var7 = this.getPaddingLeft() + var15.leftMargin;
                     var6 = var7 + var35;
                  } else {
                     var6 = this.getWidth() - this.getPaddingRight() - var15.rightMargin;
                     var7 = var6 - var35;
                  }

                  int var13 = var8 - var12 / 2;
                  var14.layout(var7, var13, var6, var12 + var13);
                  var2 -= var35;
                  var35 = 1;
               } else {
                  var2 -= var14.getMeasuredWidth() + var15.leftMargin + var15.rightMargin;
                  this.hasSupportDividerBeforeChildAt(var4);
                  var3++;
               }
            }
         }

         if (var9 == 1 && var35 == 0) {
            View var46 = this.getChildAt(0);
            var3 = var46.getMeasuredWidth();
            var2 = var46.getMeasuredHeight();
            var4 = var11 / 2 - var3 / 2;
            var35 = var8 - var2 / 2;
            var46.layout(var4, var35, var3 + var4, var2 + var35);
         } else {
            var3 -= var35 ^ 1;
            if (var3 > 0) {
               var2 /= var3;
            } else {
               var2 = 0;
            }

            var35 = Math.max(0, var2);
            if (var1) {
               var3 = this.getWidth() - this.getPaddingRight();
               var2 = 0;

               while (var2 < var9) {
                  View var47 = this.getChildAt(var2);
                  ActionMenuView.LayoutParams var44 = (ActionMenuView.LayoutParams)var47.getLayoutParams();
                  var4 = var3;
                  if (var47.getVisibility() != 8) {
                     if (var44.isOverflowButton) {
                        var4 = var3;
                     } else {
                        int var40 = var3 - var44.rightMargin;
                        var4 = var47.getMeasuredWidth();
                        var3 = var47.getMeasuredHeight();
                        int var42 = var8 - var3 / 2;
                        var47.layout(var40 - var4, var42, var40, var3 + var42);
                        var4 = var40 - (var4 + var44.leftMargin + var35);
                     }
                  }

                  var2++;
                  var3 = var4;
               }
            } else {
               var4 = this.getPaddingLeft();
               var2 = 0;

               while (var2 < var9) {
                  View var45 = this.getChildAt(var2);
                  ActionMenuView.LayoutParams var48 = (ActionMenuView.LayoutParams)var45.getLayoutParams();
                  var3 = var4;
                  if (var45.getVisibility() != 8) {
                     if (var48.isOverflowButton) {
                        var3 = var4;
                     } else {
                        int var41 = var4 + var48.leftMargin;
                        int var43 = var45.getMeasuredWidth();
                        var3 = var45.getMeasuredHeight();
                        var4 = var8 - var3 / 2;
                        var45.layout(var41, var4, var41 + var43, var3 + var4);
                        var3 = var41 + var43 + var48.rightMargin + var35;
                     }
                  }

                  var2++;
                  var4 = var3;
               }
            }
         }
      }
   }

   @Override
   protected void onMeasure(int var1, int var2) {
      boolean var6 = this.mFormatItems;
      boolean var5;
      if (MeasureSpec.getMode(var1) == 1073741824) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.mFormatItems = var5;
      if (var6 != var5) {
         this.mFormatItemsWidth = 0;
      }

      int var3 = MeasureSpec.getSize(var1);
      if (this.mFormatItems) {
         MenuBuilder var7 = this.mMenu;
         if (var7 != null && var3 != this.mFormatItemsWidth) {
            this.mFormatItemsWidth = var3;
            var7.onItemsChanged(true);
         }
      }

      int var4 = this.getChildCount();
      if (this.mFormatItems && var4 > 0) {
         this.onMeasureExactFormat(var1, var2);
      } else {
         for (int var8 = 0; var8 < var4; var8++) {
            ActionMenuView.LayoutParams var9 = (ActionMenuView.LayoutParams)this.getChildAt(var8).getLayoutParams();
            var9.rightMargin = 0;
            var9.leftMargin = 0;
         }

         super.onMeasure(var1, var2);
      }
   }

   public MenuBuilder peekMenu() {
      return this.mMenu;
   }

   public void setExpandedActionViewsExclusive(boolean var1) {
      this.mPresenter.setExpandedActionViewsExclusive(var1);
   }

   public void setMenuCallbacks(MenuPresenter.Callback var1, MenuBuilder.Callback var2) {
      this.mActionMenuPresenterCallback = var1;
      this.mMenuBuilderCallback = var2;
   }

   public void setOnMenuItemClickListener(ActionMenuView.OnMenuItemClickListener var1) {
      this.mOnMenuItemClickListener = var1;
   }

   public void setOverflowIcon(Drawable var1) {
      this.getMenu();
      this.mPresenter.setOverflowIcon(var1);
   }

   public void setOverflowReserved(boolean var1) {
      this.mReserveOverflow = var1;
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

   public void setPresenter(ActionMenuPresenter var1) {
      this.mPresenter = var1;
      var1.setMenuView(this);
   }

   public boolean showOverflowMenu() {
      ActionMenuPresenter var2 = this.mPresenter;
      boolean var1;
      if (var2 != null && var2.showOverflowMenu()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public interface ActionMenuChildView {
      boolean needsDividerAfter();

      boolean needsDividerBefore();
   }

   private static class ActionMenuPresenterCallback implements MenuPresenter.Callback {
      ActionMenuPresenterCallback() {
      }

      @Override
      public void onCloseMenu(MenuBuilder var1, boolean var2) {
      }

      @Override
      public boolean onOpenSubMenu(MenuBuilder var1) {
         return false;
      }
   }

   public static class LayoutParams extends LinearLayoutCompat.LayoutParams {
      @ExportedProperty
      public int cellsUsed;
      @ExportedProperty
      public boolean expandable;
      boolean expanded;
      @ExportedProperty
      public int extraPixels;
      @ExportedProperty
      public boolean isOverflowButton;
      @ExportedProperty
      public boolean preventEdgeOffset;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
         this.isOverflowButton = false;
      }

      LayoutParams(int var1, int var2, boolean var3) {
         super(var1, var2);
         this.isOverflowButton = var3;
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(ActionMenuView.LayoutParams var1) {
         super(var1);
         this.isOverflowButton = var1.isOverflowButton;
      }
   }

   private class MenuBuilderCallback implements MenuBuilder.Callback {
      final ActionMenuView this$0;

      MenuBuilderCallback(ActionMenuView var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean onMenuItemSelected(MenuBuilder var1, MenuItem var2) {
         boolean var3;
         if (this.this$0.mOnMenuItemClickListener != null && this.this$0.mOnMenuItemClickListener.onMenuItemClick(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      @Override
      public void onMenuModeChange(MenuBuilder var1) {
         if (this.this$0.mMenuBuilderCallback != null) {
            this.this$0.mMenuBuilderCallback.onMenuModeChange(var1);
         }
      }
   }

   public interface OnMenuItemClickListener {
      boolean onMenuItemClick(MenuItem var1);
   }
}

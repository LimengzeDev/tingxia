package com.google.android.material.navigation;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

public final class NavigationBarMenu extends MenuBuilder {
   private final int maxItemCount;
   private final Class<?> viewClass;

   public NavigationBarMenu(Context var1, Class<?> var2, int var3) {
      super(var1);
      this.viewClass = var2;
      this.maxItemCount = var3;
   }

   protected MenuItem addInternal(int var1, int var2, int var3, CharSequence var4) {
      if (this.size() + 1 <= this.maxItemCount) {
         this.stopDispatchingItemsChanged();
         MenuItem var7 = super.addInternal(var1, var2, var3, var4);
         if (var7 instanceof MenuItemImpl) {
            ((MenuItemImpl)var7).setExclusiveCheckable(true);
         }

         this.startDispatchingItemsChanged();
         return var7;
      } else {
         String var5 = this.viewClass.getSimpleName();
         StringBuilder var6 = new StringBuilder();
         var6.append("Maximum number of items supported by ");
         var6.append(var5);
         var6.append(" is ");
         var6.append(this.maxItemCount);
         var6.append(". Limit can be checked with ");
         var6.append(var5);
         var6.append("#getMaxItemCount()");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public SubMenu addSubMenu(int var1, int var2, int var3, CharSequence var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(this.viewClass.getSimpleName());
      var5.append(" does not support submenus");
      throw new UnsupportedOperationException(var5.toString());
   }

   public int getMaxItemCount() {
      return this.maxItemCount;
   }
}

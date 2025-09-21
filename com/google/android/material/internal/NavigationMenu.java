package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;

public class NavigationMenu extends MenuBuilder {
   public NavigationMenu(Context var1) {
      super(var1);
   }

   public SubMenu addSubMenu(int var1, int var2, int var3, CharSequence var4) {
      MenuItemImpl var5 = (MenuItemImpl)this.addInternal(var1, var2, var3, var4);
      NavigationSubMenu var6 = new NavigationSubMenu(this.getContext(), this, var5);
      var5.setSubMenu(var6);
      return var6;
   }
}

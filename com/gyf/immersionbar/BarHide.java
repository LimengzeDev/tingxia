package com.gyf.immersionbar;

public enum BarHide {
   FLAG_HIDE_BAR,
   FLAG_HIDE_NAVIGATION_BAR,
   FLAG_HIDE_STATUS_BAR,
   FLAG_SHOW_BAR;
   private static final BarHide[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      BarHide var2 = new BarHide();
      FLAG_HIDE_STATUS_BAR = var2;
      BarHide var0 = new BarHide();
      FLAG_HIDE_NAVIGATION_BAR = var0;
      BarHide var1 = new BarHide();
      FLAG_HIDE_BAR = var1;
      BarHide var3 = new BarHide();
      FLAG_SHOW_BAR = var3;
      $VALUES = new BarHide[]{var2, var0, var1, var3};
   }
}

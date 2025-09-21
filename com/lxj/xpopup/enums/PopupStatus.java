package com.lxj.xpopup.enums;

public enum PopupStatus {
   Dismiss,
   Dismissing,
   Show,
   Showing;
   private static final PopupStatus[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      PopupStatus var0 = new PopupStatus();
      Show = var0;
      PopupStatus var1 = new PopupStatus();
      Showing = var1;
      PopupStatus var3 = new PopupStatus();
      Dismiss = var3;
      PopupStatus var2 = new PopupStatus();
      Dismissing = var2;
      $VALUES = new PopupStatus[]{var0, var1, var3, var2};
   }
}

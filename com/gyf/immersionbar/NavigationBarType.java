package com.gyf.immersionbar;

public enum NavigationBarType {
   CLASSIC,
   DOUBLE,
   GESTURES,
   GESTURES_THREE_STAGE,
   UNKNOWN;

   private static final NavigationBarType[] $VALUES;
   private final int type;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      NavigationBarType var2 = new NavigationBarType(0);
      CLASSIC = var2;
      NavigationBarType var3 = new NavigationBarType(1);
      GESTURES = var3;
      NavigationBarType var4 = new NavigationBarType(2);
      GESTURES_THREE_STAGE = var4;
      NavigationBarType var0 = new NavigationBarType(3);
      DOUBLE = var0;
      NavigationBarType var1 = new NavigationBarType(-1);
      UNKNOWN = var1;
      $VALUES = new NavigationBarType[]{var2, var3, var4, var0, var1};
   }

   private NavigationBarType(int var3) {
      this.type = var3;
   }

   public int getType() {
      return this.type;
   }
}

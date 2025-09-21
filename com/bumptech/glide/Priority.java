package com.bumptech.glide;

public enum Priority {
   HIGH,
   IMMEDIATE,
   LOW,
   NORMAL;
   private static final Priority[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Priority var0 = new Priority();
      IMMEDIATE = var0;
      Priority var1 = new Priority();
      HIGH = var1;
      Priority var3 = new Priority();
      NORMAL = var3;
      Priority var2 = new Priority();
      LOW = var2;
      $VALUES = new Priority[]{var0, var1, var3, var2};
   }
}

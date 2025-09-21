package com.bumptech.glide;

public enum MemoryCategory {
   HIGH,
   LOW,
   NORMAL;

   private static final MemoryCategory[] $VALUES;
   private final float multiplier;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      MemoryCategory var2 = new MemoryCategory(0.5F);
      LOW = var2;
      MemoryCategory var1 = new MemoryCategory(1.0F);
      NORMAL = var1;
      MemoryCategory var0 = new MemoryCategory(1.5F);
      HIGH = var0;
      $VALUES = new MemoryCategory[]{var2, var1, var0};
   }

   private MemoryCategory(float var3) {
      this.multiplier = var3;
   }

   public float getMultiplier() {
      return this.multiplier;
   }
}

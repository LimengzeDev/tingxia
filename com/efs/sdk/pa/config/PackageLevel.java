package com.efs.sdk.pa.config;

public enum PackageLevel {
   DAILY_DEVELOP,
   INTERNAL_TEST,
   RELEASE,
   TRIAL;

   private static final PackageLevel[] $VALUES;
   private int mLevel;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      PackageLevel var3 = new PackageLevel(1);
      DAILY_DEVELOP = var3;
      PackageLevel var2 = new PackageLevel(2);
      INTERNAL_TEST = var2;
      PackageLevel var0 = new PackageLevel(3);
      TRIAL = var0;
      PackageLevel var1 = new PackageLevel(4);
      RELEASE = var1;
      $VALUES = new PackageLevel[]{var3, var2, var0, var1};
   }

   private PackageLevel(int var3) {
      this.mLevel = var3;
   }

   public final int getLevel() {
      return this.mLevel;
   }
}

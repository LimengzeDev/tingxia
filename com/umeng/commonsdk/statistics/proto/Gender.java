package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.ax;

public enum Gender implements ax {
   FEMALE,
   MALE,
   UNKNOWN;

   private static final Gender[] $VALUES;
   private final int value;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Gender var1 = new Gender(0);
      MALE = var1;
      Gender var0 = new Gender(1);
      FEMALE = var0;
      Gender var2 = new Gender(2);
      UNKNOWN = var2;
      $VALUES = new Gender[]{var1, var0, var2};
   }

   private Gender(int var3) {
      this.value = var3;
   }

   public static Gender findByValue(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            return var0 != 2 ? null : UNKNOWN;
         } else {
            return FEMALE;
         }
      } else {
         return MALE;
      }
   }

   @Override
   public int getValue() {
      return this.value;
   }
}

package com.umeng.analytics;

import java.util.Locale;

public enum Gender {
   Female,
   Male,
   Unknown;

   private static final Gender[] a;
   public int value;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Gender var1 = new Gender(1) {
         @Override
         public String toString() {
            return String.format(Locale.US, "Male:%d", this.value);
         }
      };
      Male = var1;
      Gender var2 = new Gender(2) {
         @Override
         public String toString() {
            return String.format(Locale.US, "Female:%d", this.value);
         }
      };
      Female = var2;
      Gender var0 = new Gender(0) {
         @Override
         public String toString() {
            return String.format(Locale.US, "Unknown:%d", this.value);
         }
      };
      Unknown = var0;
      a = new Gender[]{var1, var2, var0};
   }

   private Gender(int var3) {
      this.value = var3;
   }

   public static Gender getGender(int var0) {
      Gender var1;
      if (var0 != 1) {
         if (var0 != 2) {
            var1 = Unknown;
         } else {
            var1 = Female;
         }
      } else {
         var1 = Male;
      }

      return var1;
   }

   public static com.umeng.commonsdk.statistics.proto.Gender transGender(Gender var0) {
      int var1 = <unrepresentable>.a[var0.ordinal()];
      if (var1 != 1) {
         return var1 != 2 ? com.umeng.commonsdk.statistics.proto.Gender.UNKNOWN : com.umeng.commonsdk.statistics.proto.Gender.FEMALE;
      } else {
         return com.umeng.commonsdk.statistics.proto.Gender.MALE;
      }
   }

   public int value() {
      return this.value;
   }
}

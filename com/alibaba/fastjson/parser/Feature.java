package com.alibaba.fastjson.parser;

public enum Feature {
   AllowArbitraryCommas,
   AllowComment,
   AllowISO8601DateFormat,
   AllowSingleQuotes,
   AllowUnQuotedFieldNames,
   AutoCloseSource,
   CustomMapDeserializer,
   DisableASM,
   DisableCircularReferenceDetect,
   DisableFieldSmartMatch,
   DisableSpecialKeyDetect,
   ErrorOnEnumNotMatch,
   IgnoreAutoType,
   IgnoreNotMatch,
   InitStringFieldAsEmpty,
   InternFieldNames,
   NonStringKeyAsString,
   OrderedField,
   SafeMode,
   SortFeidFastMatch,
   SupportArrayToBean,
   SupportAutoType,
   SupportNonPublicField,
   TrimStringFieldValue,
   UseBigDecimal,
   UseNativeJavaObject,
   UseObjectArray;

   private static final Feature[] $VALUES;
   public final int mask = 1 << this.ordinal();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Feature var25 = new Feature();
      AutoCloseSource = var25;
      Feature var7 = new Feature();
      AllowComment = var7;
      Feature var10 = new Feature();
      AllowUnQuotedFieldNames = var10;
      Feature var6 = new Feature();
      AllowSingleQuotes = var6;
      Feature var0 = new Feature();
      InternFieldNames = var0;
      Feature var22 = new Feature();
      AllowISO8601DateFormat = var22;
      Feature var15 = new Feature();
      AllowArbitraryCommas = var15;
      Feature var21 = new Feature();
      UseBigDecimal = var21;
      Feature var16 = new Feature();
      IgnoreNotMatch = var16;
      Feature var13 = new Feature();
      SortFeidFastMatch = var13;
      Feature var14 = new Feature();
      DisableASM = var14;
      Feature var26 = new Feature();
      DisableCircularReferenceDetect = var26;
      Feature var9 = new Feature();
      InitStringFieldAsEmpty = var9;
      Feature var24 = new Feature();
      SupportArrayToBean = var24;
      Feature var3 = new Feature();
      OrderedField = var3;
      Feature var5 = new Feature();
      DisableSpecialKeyDetect = var5;
      Feature var12 = new Feature();
      UseObjectArray = var12;
      Feature var8 = new Feature();
      SupportNonPublicField = var8;
      Feature var4 = new Feature();
      IgnoreAutoType = var4;
      Feature var18 = new Feature();
      DisableFieldSmartMatch = var18;
      Feature var2 = new Feature();
      SupportAutoType = var2;
      Feature var1 = new Feature();
      NonStringKeyAsString = var1;
      Feature var11 = new Feature();
      CustomMapDeserializer = var11;
      Feature var20 = new Feature();
      ErrorOnEnumNotMatch = var20;
      Feature var17 = new Feature();
      SafeMode = var17;
      Feature var19 = new Feature();
      TrimStringFieldValue = var19;
      Feature var23 = new Feature();
      UseNativeJavaObject = var23;
      $VALUES = new Feature[]{
         var25,
         var7,
         var10,
         var6,
         var0,
         var22,
         var15,
         var21,
         var16,
         var13,
         var14,
         var26,
         var9,
         var24,
         var3,
         var5,
         var12,
         var8,
         var4,
         var18,
         var2,
         var1,
         var11,
         var20,
         var17,
         var19,
         var23
      };
   }

   public static int config(int var0, Feature var1, boolean var2) {
      if (var2) {
         var0 |= var1.mask;
      } else {
         var0 &= ~var1.mask;
      }

      return var0;
   }

   public static boolean isEnabled(int var0, Feature var1) {
      boolean var2;
      if ((var0 & var1.mask) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static int of(Feature[] var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0;
      } else {
         int var3 = var0.length;

         int var2;
         for (var2 = 0; var1 < var3; var1++) {
            var2 |= var0[var1].mask;
         }

         return var2;
      }
   }

   public final int getMask() {
      return this.mask;
   }
}

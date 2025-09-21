package com.alibaba.fastjson.serializer;

public enum SerializerFeature {
   BeanToArray,
   BrowserCompatible,
   BrowserSecure,
   DisableCheckSpecialChar,
   DisableCircularReferenceDetect,
   IgnoreErrorGetter,
   IgnoreNonFieldGetter,
   MapSortField,
   NotWriteDefaultValue,
   NotWriteRootClassName,
   PrettyFormat,
   QuoteFieldNames,
   SkipTransientField,
   SortField,
   UseISO8601DateFormat,
   UseSingleQuotes,
   WriteBigDecimalAsPlain,
   WriteClassName,
   WriteDateUseDateFormat,
   WriteEnumUsingName,
   WriteEnumUsingToString,
   WriteMapNullValue,
   WriteNonStringKeyAsString,
   WriteNonStringValueAsString,
   WriteNullBooleanAsFalse,
   WriteNullListAsEmpty,
   WriteNullNumberAsZero,
   WriteNullStringAsEmpty,
   WriteSlashAsSpecial,
   @Deprecated
   WriteTabAsSpecial;

   private static final SerializerFeature[] $VALUES;
   public static final SerializerFeature[] EMPTY = new SerializerFeature[0];
   public static final int WRITE_MAP_NULL_FEATURES;
   public final int mask = 1 << this.ordinal();

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      SerializerFeature var17 = new SerializerFeature();
      QuoteFieldNames = var17;
      SerializerFeature var18 = new SerializerFeature();
      UseSingleQuotes = var18;
      SerializerFeature var1 = new SerializerFeature();
      WriteMapNullValue = var1;
      SerializerFeature var25 = new SerializerFeature();
      WriteEnumUsingToString = var25;
      SerializerFeature var0 = new SerializerFeature();
      WriteEnumUsingName = var0;
      SerializerFeature var28 = new SerializerFeature();
      UseISO8601DateFormat = var28;
      SerializerFeature var26 = new SerializerFeature();
      WriteNullListAsEmpty = var26;
      SerializerFeature var3 = new SerializerFeature();
      WriteNullStringAsEmpty = var3;
      SerializerFeature var27 = new SerializerFeature();
      WriteNullNumberAsZero = var27;
      SerializerFeature var5 = new SerializerFeature();
      WriteNullBooleanAsFalse = var5;
      SerializerFeature var19 = new SerializerFeature();
      SkipTransientField = var19;
      SerializerFeature var29 = new SerializerFeature();
      SortField = var29;
      SerializerFeature var4 = new SerializerFeature();
      WriteTabAsSpecial = var4;
      SerializerFeature var8 = new SerializerFeature();
      PrettyFormat = var8;
      SerializerFeature var9 = new SerializerFeature();
      WriteClassName = var9;
      SerializerFeature var13 = new SerializerFeature();
      DisableCircularReferenceDetect = var13;
      SerializerFeature var21 = new SerializerFeature();
      WriteSlashAsSpecial = var21;
      SerializerFeature var10 = new SerializerFeature();
      BrowserCompatible = var10;
      SerializerFeature var22 = new SerializerFeature();
      WriteDateUseDateFormat = var22;
      SerializerFeature var7 = new SerializerFeature();
      NotWriteRootClassName = var7;
      SerializerFeature var20 = new SerializerFeature();
      DisableCheckSpecialChar = var20;
      SerializerFeature var14 = new SerializerFeature();
      BeanToArray = var14;
      SerializerFeature var2 = new SerializerFeature();
      WriteNonStringKeyAsString = var2;
      SerializerFeature var12 = new SerializerFeature();
      NotWriteDefaultValue = var12;
      SerializerFeature var16 = new SerializerFeature();
      BrowserSecure = var16;
      SerializerFeature var15 = new SerializerFeature();
      IgnoreNonFieldGetter = var15;
      SerializerFeature var23 = new SerializerFeature();
      WriteNonStringValueAsString = var23;
      SerializerFeature var6 = new SerializerFeature();
      IgnoreErrorGetter = var6;
      SerializerFeature var24 = new SerializerFeature();
      WriteBigDecimalAsPlain = var24;
      SerializerFeature var11 = new SerializerFeature();
      MapSortField = var11;
      $VALUES = new SerializerFeature[]{
         var17,
         var18,
         var1,
         var25,
         var0,
         var28,
         var26,
         var3,
         var27,
         var5,
         var19,
         var29,
         var4,
         var8,
         var9,
         var13,
         var21,
         var10,
         var22,
         var7,
         var20,
         var14,
         var2,
         var12,
         var16,
         var15,
         var23,
         var6,
         var24,
         var11
      };
      WRITE_MAP_NULL_FEATURES = var1.getMask() | var5.getMask() | var26.getMask() | var27.getMask() | var3.getMask();
   }

   public static int config(int var0, SerializerFeature var1, boolean var2) {
      if (var2) {
         var0 |= var1.mask;
      } else {
         var0 &= ~var1.mask;
      }

      return var0;
   }

   public static boolean isEnabled(int var0, int var1, SerializerFeature var2) {
      int var3 = var2.mask;
      boolean var4;
      if ((var0 & var3) == 0 && (var1 & var3) == 0) {
         var4 = false;
      } else {
         var4 = true;
      }

      return var4;
   }

   public static boolean isEnabled(int var0, SerializerFeature var1) {
      boolean var2;
      if ((var0 & var1.mask) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static int of(SerializerFeature[] var0) {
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

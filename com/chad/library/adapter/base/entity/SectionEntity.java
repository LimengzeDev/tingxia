package com.chad.library.adapter.base.entity

interface SectionEntity : MultiItemEntity {
   @JvmStatic
   SectionEntity.Companion Companion = SectionEntity.Companion.$$INSTANCE;
   @JvmStatic
   int HEADER_TYPE = -99;
   @JvmStatic
   int NORMAL_TYPE = -100;

   public val isHeader: Boolean
   public open val itemType: Int
      public open get() {
      }


   companion object Companion private constructor() {
      @JvmStatic
      SectionEntity.Companion $$INSTANCE = new SectionEntity.Companion();

      public const val HEADER_TYPE: Int = -99
      public const val NORMAL_TYPE: Int = -100

   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun getItemType(var0: SectionEntity): Int {
         var var1: Byte;
         if (var0.isHeader()) {
            var1 = -99;
         } else {
            var1 = -100;
         }

         return var1;
      }
   }
}

package com.google.gson;

import com.google.gson.internal.ReflectionAccessFilterHelper;

public interface ReflectionAccessFilter {
   ReflectionAccessFilter BLOCK_ALL_ANDROID = new ReflectionAccessFilter() {
      @Override
      public ReflectionAccessFilter.FilterResult check(Class<?> var1) {
         ReflectionAccessFilter.FilterResult var2;
         if (ReflectionAccessFilterHelper.isAndroidType(var1)) {
            var2 = ReflectionAccessFilter.FilterResult.BLOCK_ALL;
         } else {
            var2 = ReflectionAccessFilter.FilterResult.INDECISIVE;
         }

         return var2;
      }
   };
   ReflectionAccessFilter BLOCK_ALL_JAVA = new ReflectionAccessFilter() {
      @Override
      public ReflectionAccessFilter.FilterResult check(Class<?> var1) {
         ReflectionAccessFilter.FilterResult var2;
         if (ReflectionAccessFilterHelper.isJavaType(var1)) {
            var2 = ReflectionAccessFilter.FilterResult.BLOCK_ALL;
         } else {
            var2 = ReflectionAccessFilter.FilterResult.INDECISIVE;
         }

         return var2;
      }
   };
   ReflectionAccessFilter BLOCK_ALL_PLATFORM = new ReflectionAccessFilter() {
      @Override
      public ReflectionAccessFilter.FilterResult check(Class<?> var1) {
         ReflectionAccessFilter.FilterResult var2;
         if (ReflectionAccessFilterHelper.isAnyPlatformType(var1)) {
            var2 = ReflectionAccessFilter.FilterResult.BLOCK_ALL;
         } else {
            var2 = ReflectionAccessFilter.FilterResult.INDECISIVE;
         }

         return var2;
      }
   };
   ReflectionAccessFilter BLOCK_INACCESSIBLE_JAVA = new ReflectionAccessFilter() {
      @Override
      public ReflectionAccessFilter.FilterResult check(Class<?> var1) {
         ReflectionAccessFilter.FilterResult var2;
         if (ReflectionAccessFilterHelper.isJavaType(var1)) {
            var2 = ReflectionAccessFilter.FilterResult.BLOCK_INACCESSIBLE;
         } else {
            var2 = ReflectionAccessFilter.FilterResult.INDECISIVE;
         }

         return var2;
      }
   };

   ReflectionAccessFilter.FilterResult check(Class<?> var1);

   public static enum FilterResult {
      ALLOW,
      BLOCK_ALL,
      BLOCK_INACCESSIBLE,
      INDECISIVE;
      private static final ReflectionAccessFilter.FilterResult[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ReflectionAccessFilter.FilterResult var0 = new ReflectionAccessFilter.FilterResult();
         ALLOW = var0;
         ReflectionAccessFilter.FilterResult var2 = new ReflectionAccessFilter.FilterResult();
         INDECISIVE = var2;
         ReflectionAccessFilter.FilterResult var3 = new ReflectionAccessFilter.FilterResult();
         BLOCK_INACCESSIBLE = var3;
         ReflectionAccessFilter.FilterResult var1 = new ReflectionAccessFilter.FilterResult();
         BLOCK_ALL = var1;
         $VALUES = new ReflectionAccessFilter.FilterResult[]{var0, var2, var3, var1};
      }
   }
}

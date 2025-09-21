package com.alibaba.fastjson.serializer;

import java.util.Arrays;

public class Labels {
   public static LabelFilter excludes(String... var0) {
      return new Labels.DefaultLabelFilter(null, var0);
   }

   public static LabelFilter includes(String... var0) {
      return new Labels.DefaultLabelFilter(var0, null);
   }

   private static class DefaultLabelFilter implements LabelFilter {
      private String[] excludes;
      private String[] includes;

      public DefaultLabelFilter(String[] var1, String[] var2) {
         if (var1 != null) {
            String[] var3 = new String[var1.length];
            this.includes = var3;
            System.arraycopy(var1, 0, var3, 0, var1.length);
            Arrays.sort((Object[])this.includes);
         }

         if (var2 != null) {
            var1 = new String[var2.length];
            this.excludes = var1;
            System.arraycopy(var2, 0, var1, 0, var2.length);
            Arrays.sort((Object[])this.excludes);
         }
      }

      @Override
      public boolean apply(String var1) {
         String[] var4 = this.excludes;
         boolean var2 = true;
         boolean var3 = true;
         if (var4 != null) {
            if (Arrays.binarySearch(var4, var1) < 0) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         } else {
            var4 = this.includes;
            if (var4 == null || Arrays.binarySearch(var4, var1) < 0) {
               var2 = false;
            }

            return var2;
         }
      }
   }
}

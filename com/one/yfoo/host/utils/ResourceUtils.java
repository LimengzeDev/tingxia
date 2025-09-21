package com.one.yfoo.host.utils;

import android.content.Context;

public class ResourceUtils {
   private static Context sContext;

   public static int getAnimId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "anim", sContext.getPackageName());
   }

   public static int getColorId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "color", sContext.getPackageName());
   }

   public static int getDimenId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "dimen", sContext.getPackageName());
   }

   public static int getDrawableId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "drawable", sContext.getPackageName());
   }

   public static int getId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "id", sContext.getPackageName());
   }

   public static int getLayoutId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "layout", sContext.getPackageName());
   }

   public static int getStringId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "string", sContext.getPackageName());
   }

   public static int getStyleId(String var0) {
      Context var1 = sContext;
      return var1 == null ? 0 : var1.getResources().getIdentifier(var0, "style", sContext.getPackageName());
   }

   public static final int[] getStyleableIntArray(String var0) {
      try {
         if (sContext == null) {
            return null;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append(sContext.getPackageName());
            var1.append(".R$styleable");
            return (int[])Class.forName(var1.toString()).getDeclaredField(var0).get(null);
         }
      } finally {
         ;
      }
   }

   public static final int getStyleableIntArrayIndex(String var0) {
      try {
         if (sContext == null) {
            return 0;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(sContext.getPackageName());
            var2.append(".R$styleable");
            return (Integer)Class.forName(var2.toString()).getDeclaredField(var0).get(null);
         }
      } finally {
         ;
      }
   }

   public static void init(Context var0) {
      if (var0 != null) {
         sContext = var0;
      }
   }
}

package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class CapitalizeDecapitalizeKt {
   public static final String capitalizeAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = var0.length();
      boolean var3 = false;
      boolean var7;
      if (var2 == 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var7) {
         return var0;
      } else {
         char var1 = var0.charAt(0);
         var7 = var3;
         if ('a' <= var1) {
            var7 = var3;
            if (var1 <= 'z') {
               var7 = true;
            }
         }

         String var4 = var0;
         if (var7) {
            var1 = Character.toUpperCase(var1);
            var4 = var0.substring(1);
            Intrinsics.checkNotNullExpressionValue(var4, "(this as java.lang.String).substring(startIndex)");
            StringBuilder var5 = new StringBuilder();
            var5.append(String.valueOf(var1));
            var5.append(var4);
            var4 = var5.toString();
         }

         return var4;
      }
   }

   public static final String decapitalizeAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = var0.length();
      boolean var3 = false;
      boolean var7;
      if (var2 == 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      if (var7) {
         return var0;
      } else {
         char var1 = var0.charAt(0);
         var7 = var3;
         if ('A' <= var1) {
            var7 = var3;
            if (var1 <= 'Z') {
               var7 = true;
            }
         }

         String var4 = var0;
         if (var7) {
            var1 = Character.toLowerCase(var1);
            var0 = var0.substring(1);
            Intrinsics.checkNotNullExpressionValue(var0, "(this as java.lang.String).substring(startIndex)");
            StringBuilder var9 = new StringBuilder();
            var9.append(String.valueOf(var1));
            var9.append(var0);
            var4 = var9.toString();
         }

         return var4;
      }
   }

   public static final String decapitalizeSmartForCompiler(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var4 = var0;
      boolean var2;
      if (var4.length() == 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      String var3 = var0;
      if (!var2) {
         if (!isUpperCaseCharAt(var0, 0, var1)) {
            var3 = var0;
         } else {
            if (var0.length() != 1 && isUpperCaseCharAt(var0, 1, var1)) {
               Iterator var11 = StringsKt.getIndices(var4).iterator();

               do {
                  if (!var11.hasNext()) {
                     var7 = null;
                     break;
                  }

                  var7 = var11.next();
               } while (!(isUpperCaseCharAt(var0, ((Number)var7).intValue(), var1) ^ true));

               Integer var8 = (Integer)var7;
               if (var8 == null) {
                  return toLowerCase(var0, var1);
               }

               var2 = var8 - 1;
               var3 = var0.substring(0, var2);
               Intrinsics.checkNotNullExpressionValue(var3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
               var3 = toLowerCase(var3, var1);
               var0 = var0.substring(var2);
               Intrinsics.checkNotNullExpressionValue(var0, "(this as java.lang.String).substring(startIndex)");
               return Intrinsics.stringPlus(var3, var0);
            }

            if (var1) {
               var3 = decapitalizeAsciiOnly(var0);
            } else {
               var3 = StringsKt.decapitalize(var0);
            }
         }
      }

      return var3;
   }

   private static final boolean isUpperCaseCharAt(String var0, int var1, boolean var2) {
      char var3 = var0.charAt(var1);
      boolean var4 = false;
      if (var2) {
         var2 = var4;
         if ('A' <= var3) {
            var2 = var4;
            if (var3 <= 'Z') {
               var2 = true;
            }
         }
      } else {
         var2 = Character.isUpperCase(var3);
      }

      return var2;
   }

   private static final String toLowerCase(String var0, boolean var1) {
      if (var1) {
         var0 = toLowerCaseAsciiOnly(var0);
      } else {
         Objects.requireNonNull(var0, "null cannot be cast to non-null type java.lang.String");
         var0 = var0.toLowerCase();
         Intrinsics.checkNotNullExpressionValue(var0, "(this as java.lang.String).toLowerCase()");
      }

      return var0;
   }

   public static final String toLowerCaseAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      StringBuilder var6 = new StringBuilder(var0.length());
      int var5 = var0.length();
      int var3 = 0;

      while (var3 < var5) {
         char var2 = var0.charAt(var3);
         int var4 = var3 + 1;
         boolean var8;
         if ('A' <= var2 && var2 <= 'Z') {
            var8 = true;
         } else {
            var8 = false;
         }

         char var1 = var2;
         if (var8) {
            var1 = Character.toLowerCase(var2);
         }

         var6.append(var1);
         var3 = var4;
      }

      var0 = var6.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "builder.toString()");
      return var0;
   }
}

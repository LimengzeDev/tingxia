package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class FqNamesUtilKt {
   private static final boolean isSubpackageOf(String var0, String var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (StringsKt.startsWith$default(var0, var1, false, 2, null)) {
         var2 = var3;
         if (var0.charAt(var1.length()) == '.') {
            var2 = true;
         }
      }

      return var2;
   }

   public static final boolean isSubpackageOf(FqName var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "packageName");
      boolean var3 = Intrinsics.areEqual(var0, var1);
      boolean var2 = true;
      if (!var3 && !var1.isRoot()) {
         String var4 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var4, "this.asString()");
         String var5 = var1.asString();
         Intrinsics.checkNotNullExpressionValue(var5, "packageName.asString()");
         var2 = isSubpackageOf(var4, var5);
      }

      return var2;
   }

   public static final boolean isValidJavaFqName(String var0) {
      boolean var4 = false;
      if (var0 == null) {
         return false;
      } else {
         State var5 = State.BEGINNING;
         int var2 = 0;

         while (var2 < var0.length()) {
            char var1 = var0.charAt(var2);
            var2++;
            int var3 = FqNamesUtilKt.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
            if (var3 != 1 && var3 != 2) {
               if (var3 == 3) {
                  if (var1 == '.') {
                     var5 = State.AFTER_DOT;
                  } else if (!Character.isJavaIdentifierPart(var1)) {
                     return false;
                  }
               }
            } else {
               if (!Character.isJavaIdentifierPart(var1)) {
                  return false;
               }

               var5 = State.MIDDLE;
            }
         }

         if (var5 != State.AFTER_DOT) {
            var4 = true;
         }

         return var4;
      }
   }

   public static final FqName tail(FqName var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "prefix");
      FqName var2 = var0;
      if (isSubpackageOf(var0, var1)) {
         if (var1.isRoot()) {
            var2 = var0;
         } else if (Intrinsics.areEqual(var0, var1)) {
            var2 = FqName.ROOT;
            Intrinsics.checkNotNullExpressionValue(var2, "ROOT");
         } else {
            String var3 = var0.asString();
            Intrinsics.checkNotNullExpressionValue(var3, "asString()");
            String var4 = var3.substring(var1.asString().length() + 1);
            Intrinsics.checkNotNullExpressionValue(var4, "(this as java.lang.String).substring(startIndex)");
            var2 = new FqName(var4);
         }
      }

      return var2;
   }
}

package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class RenderingUtilsKt {
   public static final String render(FqNameUnsafe var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var1 = var0.pathSegments();
      Intrinsics.checkNotNullExpressionValue(var1, "pathSegments()");
      return renderFqName(var1);
   }

   public static final String render(Name var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var3;
      if (shouldBeEscaped(var0)) {
         String var1 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var1, "asString()");
         StringBuilder var2 = new StringBuilder();
         var2.append(String.valueOf('`'));
         var2.append(var1);
         var3 = Intrinsics.stringPlus(var2.toString(), "`");
      } else {
         var3 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var3, "asString()");
      }

      return var3;
   }

   public static final String renderFqName(List<Name> var0) {
      Intrinsics.checkNotNullParameter(var0, "pathSegments");
      StringBuilder var1 = new StringBuilder();

      for (Name var3 : var0) {
         if (var1.length() > 0) {
            var1.append(".");
         }

         var1.append(render(var3));
      }

      String var4 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      return var4;
   }

   private static final boolean shouldBeEscaped(Name var0) {
      boolean var5 = var0.isSpecial();
      boolean var4 = false;
      if (var5) {
         return false;
      } else {
         String var6 = var0.asString();
         Intrinsics.checkNotNullExpressionValue(var6, "asString()");
         if (!KeywordStringsGenerated.KEYWORDS.contains(var6)) {
            CharSequence var7 = var6;
            int var2 = 0;

            while (true) {
               if (var2 >= var7.length()) {
                  var8 = false;
                  break;
               }

               char var1 = var7.charAt(var2);
               boolean var3;
               if (!Character.isLetterOrDigit(var1) && var1 != '_') {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var8 = true;
                  break;
               }

               var2++;
            }

            if (!var8) {
               return var4;
            }
         }

         return true;
      }
   }
}

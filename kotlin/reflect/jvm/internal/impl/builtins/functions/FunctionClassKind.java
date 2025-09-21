package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.text.StringsKt;

public enum FunctionClassKind {
   Function(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, "Function"),
   KFunction(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KFunction"),
   KSuspendFunction(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KSuspendFunction"),
   SuspendFunction(StandardNames.COROUTINES_PACKAGE_FQ_NAME_RELEASE, "SuspendFunction");

   private static final FunctionClassKind[] $VALUES = $values();
   public static final FunctionClassKind.Companion Companion = new FunctionClassKind.Companion(null);
   private final String classNamePrefix;
   private final FqName packageFqName;

   private FunctionClassKind(FqName var3, String var4) {
      this.packageFqName = var3;
      this.classNamePrefix = var4;
   }

   public final String getClassNamePrefix() {
      return this.classNamePrefix;
   }

   public final FqName getPackageFqName() {
      return this.packageFqName;
   }

   public final Name numberedClassName(int var1) {
      Name var2 = Name.identifier(Intrinsics.stringPlus(this.classNamePrefix, var1));
      Intrinsics.checkNotNullExpressionValue(var2, "identifier(\"$classNamePrefix$arity\")");
      return var2;
   }

   public static final class Companion {
      private Companion() {
      }

      private final Integer toInt(String var1) {
         boolean var2;
         if (var1.length() == 0) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (var2) {
            return null;
         } else {
            int var5 = var1.length();
            int var3 = 0;
            var2 = 0;

            while (var3 < var5) {
               int var6 = var1.charAt(var3);
               int var4 = var3 + 1;
               var6 -= 48;
               boolean var8;
               if (var6 >= 0 && var6 <= 9) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (!var8) {
                  return null;
               }

               var2 = var2 * 10 + var6;
               var3 = var4;
            }

            return var2;
         }
      }

      public final FunctionClassKind byClassNamePrefix(FqName var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "packageFqName");
         Intrinsics.checkNotNullParameter(var2, "className");
         FunctionClassKind[] var7 = FunctionClassKind.values();
         int var5 = var7.length;
         int var3 = 0;

         FunctionClassKind var6;
         while (true) {
            var6 = null;
            if (var3 >= var5) {
               break;
            }

            var6 = var7[var3];
            boolean var4;
            if (Intrinsics.areEqual(var6.getPackageFqName(), var1) && StringsKt.startsWith$default(var2, var6.getClassNamePrefix(), false, 2, null)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               break;
            }

            var3++;
         }

         return var6;
      }

      @JvmStatic
      public final FunctionClassKind getFunctionalClassKind(String var1, FqName var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "packageFqName");
         FunctionClassKind.Companion.KindWithArity var3 = this.parseClassName(var1, var2);
         FunctionClassKind var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var4 = var3.getKind();
         }

         return var4;
      }

      public final FunctionClassKind.Companion.KindWithArity parseClassName(String var1, FqName var2) {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var2, "packageFqName");
         FunctionClassKind var5 = this.byClassNamePrefix(var2, var1);
         if (var5 == null) {
            return null;
         } else {
            var1 = var1.substring(var5.getClassNamePrefix().length());
            Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.String).substring(startIndex)");
            Integer var4 = this.toInt(var1);
            return var4 == null ? null : new FunctionClassKind.Companion.KindWithArity(var5, var4);
         }
      }

      public static final class KindWithArity {
         private final int arity;
         private final FunctionClassKind kind;

         public KindWithArity(FunctionClassKind var1, int var2) {
            Intrinsics.checkNotNullParameter(var1, "kind");
            super();
            this.kind = var1;
            this.arity = var2;
         }

         public final FunctionClassKind component1() {
            return this.kind;
         }

         public final int component2() {
            return this.arity;
         }

         @Override
         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof FunctionClassKind.Companion.KindWithArity)) {
               return false;
            } else {
               var1 = var1;
               return this.kind != var1.kind ? false : this.arity == var1.arity;
            }
         }

         public final FunctionClassKind getKind() {
            return this.kind;
         }

         @Override
         public int hashCode() {
            return this.kind.hashCode() * 31 + this.arity;
         }

         @Override
         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("KindWithArity(kind=");
            var1.append(this.kind);
            var1.append(", arity=");
            var1.append(this.arity);
            var1.append(')');
            return var1.toString();
         }
      }
   }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public final class AbstractStrictEqualityTypeChecker {
   public static final AbstractStrictEqualityTypeChecker INSTANCE = new AbstractStrictEqualityTypeChecker();

   private AbstractStrictEqualityTypeChecker() {
   }

   private final boolean strictEqualSimpleTypes(TypeSystemContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      KotlinTypeMarker var8 = var2;
      int var4 = var1.argumentsCount(var8);
      KotlinTypeMarker var7 = var3;
      if (var4 == var1.argumentsCount(var7) && var1.isMarkedNullable(var2) == var1.isMarkedNullable(var3)) {
         boolean var11;
         if (var1.asDefinitelyNotNullType(var2) == null) {
            var11 = 1;
         } else {
            var11 = 0;
         }

         boolean var5;
         if (var1.asDefinitelyNotNullType(var3) == null) {
            var5 = 1;
         } else {
            var5 = 0;
         }

         if (var11 == var5 && var1.areEqualTypeConstructors(var1.typeConstructor(var2), var1.typeConstructor(var3))) {
            if (var1.identicalArguments(var2, var3)) {
               return true;
            }

            int var6 = var1.argumentsCount(var8);
            if (var6 > 0) {
               var11 = 0;

               while (true) {
                  var5 = var11 + 1;
                  TypeArgumentMarker var10 = var1.getArgument(var8, var11);
                  TypeArgumentMarker var9 = var1.getArgument(var7, var11);
                  if (var1.isStarProjection(var10) != var1.isStarProjection(var9)) {
                     return false;
                  }

                  if (!var1.isStarProjection(var10)) {
                     if (var1.getVariance(var10) != var1.getVariance(var9)) {
                        return false;
                     }

                     if (!this.strictEqualTypesInternal(var1, var1.getType(var10), var1.getType(var9))) {
                        return false;
                     }
                  }

                  if (var5 >= var6) {
                     break;
                  }

                  var11 = var5;
               }
            }

            return true;
         }
      }

      return false;
   }

   private final boolean strictEqualTypesInternal(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      boolean var4 = true;
      if (var2 == var3) {
         return true;
      } else {
         SimpleTypeMarker var5 = var1.asSimpleType(var2);
         SimpleTypeMarker var6 = var1.asSimpleType(var3);
         if (var5 != null && var6 != null) {
            return this.strictEqualSimpleTypes(var1, var5, var6);
         } else {
            FlexibleTypeMarker var7 = var1.asFlexibleType(var2);
            FlexibleTypeMarker var8 = var1.asFlexibleType(var3);
            if (var7 != null && var8 != null) {
               if (!this.strictEqualSimpleTypes(var1, var1.lowerBound(var7), var1.lowerBound(var8))
                  || !this.strictEqualSimpleTypes(var1, var1.upperBound(var7), var1.upperBound(var8))) {
                  var4 = false;
               }

               return var4;
            } else {
               return false;
            }
         }
      }
   }

   public final boolean strictEqualTypes(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      return this.strictEqualTypesInternal(var1, var2, var3);
   }
}

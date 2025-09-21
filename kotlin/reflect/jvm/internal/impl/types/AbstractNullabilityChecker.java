package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

public final class AbstractNullabilityChecker {
   public static final AbstractNullabilityChecker INSTANCE = new AbstractNullabilityChecker();

   private AbstractNullabilityChecker() {
   }

   private final boolean isApplicableAsEndNode(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      if (var1.isNothing(var2)) {
         return true;
      } else if (var1.isMarkedNullable(var2)) {
         return false;
      } else {
         return var1.isStubTypeEqualsToAnything() && var1.isStubType(var2) ? true : var1.areEqualTypeConstructors(var1.typeConstructor(var2), var3);
      }
   }

   private final boolean runIsPossibleSubtype(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
         if (!var1.isSingleClassifierType(var2) && !var1.isIntersection(var1.typeConstructor(var2))) {
            var1.isAllowedTypeVariable(var2);
         }

         if (!var1.isSingleClassifierType(var3)) {
            var1.isAllowedTypeVariable(var3);
         }
      }

      if (var1.isMarkedNullable(var3)) {
         return true;
      } else if (var1.isDefinitelyNotNullType(var2)) {
         return true;
      } else if (var2 instanceof CapturedTypeMarker && var1.isProjectionNotNull((CapturedTypeMarker)var2)) {
         return true;
      } else if (this.hasNotNullSupertype(var1, var2, AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE)) {
         return true;
      } else if (var1.isDefinitelyNotNullType(var3)) {
         return false;
      } else if (this.hasNotNullSupertype(var1, var3, AbstractTypeCheckerContext.SupertypesPolicy.UpperIfFlexible.INSTANCE)) {
         return false;
      } else {
         return var1.isClassType(var2) ? false : this.hasPathByNotMarkedNullableNodes(var1, var2, var1.typeConstructor(var3));
      }
   }

   public final boolean hasNotNullSupertype(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, AbstractTypeCheckerContext.SupertypesPolicy var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "supertypesPolicy");
      boolean var6 = var1.isClassType(var2);
      boolean var5 = false;
      boolean var4;
      if ((!var6 || var1.isMarkedNullable(var2)) && !var1.isDefinitelyNotNullType(var2)) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (!var4) {
         var1.initialize();
         ArrayDeque var9 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var9);
         Set var8 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var8);
         var9.push(var2);

         while (var9.isEmpty() ^ true) {
            if (var8.size() > 1000) {
               StringBuilder var12 = new StringBuilder();
               var12.append("Too many supertypes for type: ");
               var12.append(var2);
               var12.append(". Supertypes = ");
               var12.append(CollectionsKt.joinToString$default(var8, null, null, null, 0, null, null, 63, null));
               throw (Throwable)(new IllegalStateException(var12.toString().toString()));
            }

            SimpleTypeMarker var10 = (SimpleTypeMarker)var9.pop();
            Intrinsics.checkNotNullExpressionValue(var10, "current");
            if (var8.add(var10)) {
               AbstractTypeCheckerContext.SupertypesPolicy var7;
               if (var1.isMarkedNullable(var10)) {
                  var7 = AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
               } else {
                  var7 = var3;
               }

               if (!(Intrinsics.areEqual(var7, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var7 = null;
               }

               if (var7 != null) {
                  Iterator var14 = var1.supertypes(var1.typeConstructor(var10)).iterator();

                  while (var14.hasNext()) {
                     SimpleTypeMarker var11 = var7.transformType(var1, (KotlinTypeMarker)var14.next());
                     if ((!var1.isClassType(var11) || var1.isMarkedNullable(var11)) && !var1.isDefinitelyNotNullType(var11)) {
                        var4 = false;
                     } else {
                        var4 = true;
                     }

                     if (var4) {
                        var1.clear();
                        return true;
                     }

                     var9.add(var11);
                  }
               }
            }
         }

         var1.clear();
         return var5;
      } else {
         return true;
      }
   }

   public final boolean hasPathByNotMarkedNullableNodes(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "start");
      Intrinsics.checkNotNullParameter(var3, "end");
      boolean var5 = INSTANCE.isApplicableAsEndNode(var1, var2, var3);
      boolean var4 = true;
      if (!var5) {
         var1.initialize();
         ArrayDeque var8 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var8);
         Set var7 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var7);
         var8.push(var2);

         while (var8.isEmpty() ^ true) {
            if (var7.size() > 1000) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Too many supertypes for type: ");
               var11.append(var2);
               var11.append(". Supertypes = ");
               var11.append(CollectionsKt.joinToString$default(var7, null, null, null, 0, null, null, 63, null));
               throw (Throwable)(new IllegalStateException(var11.toString().toString()));
            }

            SimpleTypeMarker var9 = (SimpleTypeMarker)var8.pop();
            Intrinsics.checkNotNullExpressionValue(var9, "current");
            if (var7.add(var9)) {
               Object var6;
               if (var1.isMarkedNullable(var9)) {
                  var6 = AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
               } else {
                  var6 = AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               }

               var6 = var6;
               if (!(Intrinsics.areEqual(var6, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var6 = null;
               }

               if (var6 != null) {
                  Iterator var10 = var1.supertypes(var1.typeConstructor(var9)).iterator();

                  while (var10.hasNext()) {
                     var9 = var6.transformType(var1, (KotlinTypeMarker)var10.next());
                     if (INSTANCE.isApplicableAsEndNode(var1, var9, var3)) {
                        var1.clear();
                        return var4;
                     }

                     var8.add(var9);
                  }
               }
            }
         }

         var1.clear();
         var4 = false;
      }

      return var4;
   }

   public final boolean isPossibleSubtype(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      return this.runIsPossibleSubtype(var1, var2, var3);
   }
}

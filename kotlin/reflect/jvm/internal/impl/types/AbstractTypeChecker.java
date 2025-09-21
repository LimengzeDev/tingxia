package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class AbstractTypeChecker {
   public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
   public static boolean RUN_SLOW_ASSERTIONS;

   private AbstractTypeChecker() {
   }

   private final Boolean checkSubtypeForIntegerLiteralType(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      if (!var1.isIntegerLiteralType(var2) && !var1.isIntegerLiteralType(var3)) {
         return null;
      } else if (var1.isIntegerLiteralType(var2) && var1.isIntegerLiteralType(var3)) {
         return true;
      } else {
         if (var1.isIntegerLiteralType(var2)) {
            if (checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(var1, var2, var3, false)) {
               return true;
            }
         } else if (var1.isIntegerLiteralType(var3)
            && (
               checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(var1, var2)
                  || checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(var1, var3, var2, true)
            )) {
            return true;
         }

         return null;
      }
   }

   private static final boolean checkSubtypeForIntegerLiteralType$isIntegerLiteralTypeInIntersectionComponents(
      AbstractTypeCheckerContext var0, SimpleTypeMarker var1
   ) {
      TypeConstructorMarker var6 = var0.typeConstructor(var1);
      boolean var4 = var6 instanceof IntersectionTypeConstructorMarker;
      boolean var3 = true;
      if (var4) {
         boolean var2;
         label42: {
            Iterable var7 = var0.supertypes(var6);
            if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
               Iterator var5 = var7.iterator();

               while (var5.hasNext()) {
                  var1 = var0.asSimpleType((KotlinTypeMarker)var5.next());
                  Boolean var9;
                  if (var1 == null) {
                     var9 = null;
                  } else {
                     var9 = var0.isIntegerLiteralType(var1);
                  }

                  if (Intrinsics.areEqual(var9, true)) {
                     var2 = true;
                     break label42;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            return var3;
         }
      }

      return false;
   }

   private static final boolean checkSubtypeForIntegerLiteralType$isTypeInIntegerLiteralType(
      AbstractTypeCheckerContext var0, SimpleTypeMarker var1, SimpleTypeMarker var2, boolean var3
   ) {
      Iterable var8 = var0.possibleIntegerTypes(var1);
      boolean var6 = var8 instanceof Collection;
      boolean var5 = true;
      if (!var6 || !((Collection)var8).isEmpty()) {
         for (KotlinTypeMarker var7 : var8) {
            boolean var4;
            if (Intrinsics.areEqual(var0.typeConstructor(var7), var0.typeConstructor(var2))
               || var3 && isSubtypeOf$default(INSTANCE, var0, var2, var7, false, 8, null)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               return var5;
            }
         }
      }

      return false;
   }

   private final Boolean checkSubtypeForSpecialCases(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      KotlinTypeMarker var9 = var2;
      boolean var6 = var1.isError(var9);
      boolean var5 = false;
      Boolean var10 = true;
      if (!var6) {
         KotlinTypeMarker var11 = var3;
         if (!var1.isError(var11)) {
            if (!var1.isStubType(var2) && !var1.isStubType(var3)) {
               DefinitelyNotNullTypeMarker var7 = var1.asDefinitelyNotNullType(var3);
               SimpleTypeMarker var17;
               if (var7 == null) {
                  var17 = var3;
               } else {
                  var17 = var1.original(var7);
               }

               CapturedTypeMarker var12 = var1.asCapturedType(var17);
               KotlinTypeMarker var8;
               if (var12 == null) {
                  var8 = null;
               } else {
                  var8 = var1.lowerType(var12);
               }

               if (var12 != null && var8 != null) {
                  KotlinTypeMarker var18;
                  if (var1.isMarkedNullable(var3)) {
                     var18 = var1.withNullability(var8, true);
                  } else {
                     var18 = var8;
                     if (var1.isDefinitelyNotNullType(var11)) {
                        var18 = var1.makeDefinitelyNotNullOrNotNull(var8);
                     }
                  }

                  AbstractTypeCheckerContext.LowerCapturedTypePolicy var20 = var1.getLowerCapturedTypePolicy(var2, var12);
                  int var4 = AbstractTypeChecker.WhenMappings.$EnumSwitchMapping$1[var20.ordinal()];
                  if (var4 == 1) {
                     return isSubtypeOf$default(this, var1, var9, var18, false, 8, null);
                  }

                  if (var4 == 2 && isSubtypeOf$default(this, var1, var9, var18, false, 8, null)) {
                     return var10;
                  }
               }

               TypeConstructorMarker var19 = var1.typeConstructor(var3);
               if (!var1.isIntersection(var19)) {
                  if (var2 instanceof CapturedTypeMarker) {
                     TypeParameterMarker var15 = this.getTypeParameterForArgumentInBaseIfItEqualToTarget(var1, var11, var9);
                     if (var15 != null && var1.doesFormSelfType(var15, var1.typeConstructor(var3))) {
                        return var10;
                     }
                  }

                  return null;
               }

               var1.isMarkedNullable(var3);
               Iterable var13 = var1.supertypes(var19);
               if (!(var13 instanceof Collection) || !((Collection)var13).isEmpty()) {
                  for (KotlinTypeMarker var14 : var13) {
                     if (!isSubtypeOf$default(INSTANCE, var1, var9, var14, false, 8, null)) {
                        return var5;
                     }
                  }
               }

               var5 = true;
               return var5;
            }

            return var1.isStubTypeEqualsToAnything();
         }
      }

      if (var1.isErrorTypeEqualsToAnything()) {
         return var10;
      } else {
         return var1.isMarkedNullable(var2) && !var1.isMarkedNullable(var3)
            ? false
            : AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes(var1, var1.withNullability(var2, false), var1.withNullability(var3, false));
      }
   }

   private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(
      AbstractTypeCheckerContext var1, SimpleTypeMarker var2, TypeConstructorMarker var3
   ) {
      List var5 = var1.fastCorrespondingSupertypes(var2, var3);
      List var4 = var5;
      if (var5 == null) {
         if (!var1.isClassTypeConstructor(var3) && var1.isClassType(var2)) {
            return CollectionsKt.emptyList();
         }

         if (var1.isCommonFinalClassConstructor(var3)) {
            List var12;
            if (var1.areEqualTypeConstructors(var1.typeConstructor(var2), var3)) {
               SimpleTypeMarker var11 = var1.captureFromArguments(var2, CaptureStatus.FOR_SUBTYPING);
               if (var11 != null) {
                  var2 = var11;
               }

               var12 = CollectionsKt.listOf(var2);
            } else {
               var12 = CollectionsKt.emptyList();
            }

            return var12;
         }

         var5 = new SmartList();
         var1.initialize();
         ArrayDeque var9 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var9);
         Set var8 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var8);
         var9.push(var2);

         while (var9.isEmpty() ^ true) {
            if (var8.size() > 1000) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Too many supertypes for type: ");
               var10.append(var2);
               var10.append(". Supertypes = ");
               var10.append(CollectionsKt.joinToString$default(var8, null, null, null, 0, null, null, 63, null));
               throw (Throwable)(new IllegalStateException(var10.toString().toString()));
            }

            SimpleTypeMarker var6 = (SimpleTypeMarker)var9.pop();
            Intrinsics.checkNotNullExpressionValue(var6, "current");
            if (var8.add(var6)) {
               SimpleTypeMarker var7 = var1.captureFromArguments(var6, CaptureStatus.FOR_SUBTYPING);
               SimpleTypeMarker var13 = var7;
               if (var7 == null) {
                  var13 = var6;
               }

               AbstractTypeCheckerContext.SupertypesPolicy var14;
               if (var1.areEqualTypeConstructors(var1.typeConstructor(var13), var3)) {
                  var5.add(var13);
                  var14 = AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
               } else if (var1.argumentsCount(var13) == 0) {
                  var14 = AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               } else {
                  var14 = var1.substitutionSupertypePolicy(var13);
               }

               if (!(Intrinsics.areEqual(var14, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var14 = null;
               }

               if (var14 != null) {
                  Iterator var16 = var1.supertypes(var1.typeConstructor(var6)).iterator();

                  while (var16.hasNext()) {
                     var9.add(var14.transformType(var1, (KotlinTypeMarker)var16.next()));
                  }
               }
            }
         }

         var1.clear();
         var4 = var5;
      }

      return var4;
   }

   private final List<SimpleTypeMarker> collectAndFilter(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      return this.selectOnlyPureKotlinSupertypes(var1, this.collectAllSupertypesWithGivenTypeConstructor(var1, var2, var3));
   }

   private final boolean completeIsSubTypeOf(AbstractTypeCheckerContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3, boolean var4) {
      Boolean var6 = this.checkSubtypeForSpecialCases(var1, var1.lowerBoundIfFlexible(var2), var1.upperBoundIfFlexible(var3));
      if (var6 == null) {
         var6 = var1.addSubtypeConstraint(var2, var3, var4);
         return var6 == null ? this.isSubtypeOfForSingleClassifierType(var1, var1.lowerBoundIfFlexible(var2), var1.upperBoundIfFlexible(var3)) : var6;
      } else {
         boolean var5 = var6;
         var1.addSubtypeConstraint(var2, var3, var4);
         return var5;
      }
   }

   private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      int var6 = var1.argumentsCount(var2);
      if (var6 > 0) {
         int var4 = 0;

         while (true) {
            int var5 = var4 + 1;
            TypeArgumentMarker var7 = var1.getArgument(var2, var4);
            if (!(var1.isStarProjection(var7) ^ true)) {
               var7 = null;
            }

            if (var7 != null) {
               if (Intrinsics.areEqual(var1.getType(var7), var3)) {
                  return var1.getParameter(var1.typeConstructor(var2), var4);
               }

               TypeParameterMarker var8 = this.getTypeParameterForArgumentInBaseIfItEqualToTarget(var1, var1.getType(var7), var3);
               if (var8 != null) {
                  return var8;
               }
            }

            if (var5 >= var6) {
               break;
            }

            var4 = var5;
         }
      }

      return null;
   }

   private final boolean hasNothingSupertype(AbstractTypeCheckerContext var1, SimpleTypeMarker var2) {
      TypeConstructorMarker var5 = var1.typeConstructor(var2);
      if (var1.isClassTypeConstructor(var5)) {
         return var1.isNothingConstructor(var5);
      } else {
         boolean var4 = var1.isNothingConstructor(var1.typeConstructor(var2));
         boolean var3 = true;
         if (!var4) {
            var1.initialize();
            ArrayDeque var7 = var1.getSupertypesDeque();
            Intrinsics.checkNotNull(var7);
            Set var6 = var1.getSupertypesSet();
            Intrinsics.checkNotNull(var6);
            var7.push(var2);

            while (var7.isEmpty() ^ true) {
               if (var6.size() > 1000) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Too many supertypes for type: ");
                  var10.append(var2);
                  var10.append(". Supertypes = ");
                  var10.append(CollectionsKt.joinToString$default(var6, null, null, null, 0, null, null, 63, null));
                  throw (Throwable)(new IllegalStateException(var10.toString().toString()));
               }

               SimpleTypeMarker var8 = (SimpleTypeMarker)var7.pop();
               Intrinsics.checkNotNullExpressionValue(var8, "current");
               if (var6.add(var8)) {
                  AbstractTypeCheckerContext.SupertypesPolicy var11;
                  if (var1.isClassType(var8)) {
                     var11 = AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
                  } else {
                     var11 = AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                  }

                  if (!(Intrinsics.areEqual(var11, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true)) {
                     var11 = null;
                  }

                  if (var11 != null) {
                     Iterator var9 = var1.supertypes(var1.typeConstructor(var8)).iterator();

                     while (var9.hasNext()) {
                        var8 = var11.transformType(var1, (KotlinTypeMarker)var9.next());
                        if (var1.isNothingConstructor(var1.typeConstructor(var8))) {
                           var1.clear();
                           return var3;
                        }

                        var7.add(var8);
                     }
                  }
               }
            }

            var1.clear();
            var3 = false;
         }

         return var3;
      }
   }

   private final boolean isCommonDenotableType(AbstractTypeCheckerContext var1, KotlinTypeMarker var2) {
      boolean var3;
      if (var1.isDenotable(var1.typeConstructor(var2))
         && !var1.isDynamic(var2)
         && !var1.isDefinitelyNotNullType(var2)
         && Intrinsics.areEqual(var1.typeConstructor(var1.lowerBoundIfFlexible(var2)), var1.typeConstructor(var1.upperBoundIfFlexible(var2)))) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private final boolean isSubtypeOfForSingleClassifierType(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      if (RUN_SLOW_ASSERTIONS) {
         if (!var1.isSingleClassifierType(var2) && !var1.isIntersection(var1.typeConstructor(var2))) {
            var1.isAllowedTypeVariable(var2);
         }

         if (!var1.isSingleClassifierType(var3)) {
            var1.isAllowedTypeVariable(var3);
         }
      }

      if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(var1, var2, var3)) {
         return false;
      } else {
         KotlinTypeMarker var10 = var2;
         SimpleTypeMarker var12 = var1.lowerBoundIfFlexible(var10);
         KotlinTypeMarker var11 = var3;
         Boolean var26 = this.checkSubtypeForIntegerLiteralType(var1, var12, var1.upperBoundIfFlexible(var11));
         if (var26 != null) {
            boolean var21 = var26;
            AbstractTypeCheckerContext.addSubtypeConstraint$default(var1, var10, var11, false, 4, null);
            return var21;
         } else {
            TypeConstructorMarker var22 = var1.typeConstructor(var3);
            if (var1.areEqualTypeConstructors(var1.typeConstructor(var2), var22) && var1.parametersCount(var22) == 0) {
               return true;
            } else if (var1.isAnyConstructor(var1.typeConstructor(var3))) {
               return true;
            } else {
               List var13 = this.findCorrespondingSupertypes(var1, var2, var22);
               int var4 = var13.size();
               if (var4 != 0) {
                  if (var4 == 1) {
                     return this.isSubtypeForSameConstructor(var1, var1.asArgumentList(CollectionsKt.first(var13)), var3);
                  } else {
                     ArgumentList var27 = new ArgumentList(var1.parametersCount(var22));
                     int var8 = var1.parametersCount(var22);
                     boolean var20;
                     if (var8 > 0) {
                        int var5 = 0;
                        var20 = false;

                        while (true) {
                           int var7 = var5 + 1;
                           if (!var20 && var1.getVariance(var1.getParameter(var22, var5)) == TypeVariance.OUT) {
                              var20 = false;
                           } else {
                              var20 = true;
                           }

                           if (!var20) {
                              Iterable var24 = var13;
                              Collection var14 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var24, 10));

                              for (SimpleTypeMarker var16 : var24) {
                                 label104: {
                                    var25 = var1.getArgumentOrNull(var16, var5);
                                    if (var25 != null) {
                                       boolean var6;
                                       if (var1.getVariance(var25) == TypeVariance.INV) {
                                          var6 = true;
                                       } else {
                                          var6 = false;
                                       }

                                       if (var6) {
                                          break label104;
                                       }
                                    }

                                    var25 = null;
                                 }

                                 if (var25 == null) {
                                    StringBuilder var17 = new StringBuilder();
                                    var17.append("Incorrect type: ");
                                    var17.append(var16);
                                    var17.append(", subType: ");
                                    var17.append(var2);
                                    var17.append(", superType: ");
                                    var17.append(var3);
                                    throw (Throwable)(new IllegalStateException(var17.toString().toString()));
                                 }

                                 var14.add(var1.getType(var25));
                              }

                              var27.add(var1.asTypeArgument(var1.intersectTypes((List<? extends KotlinTypeMarker>)var14)));
                           }

                           if (var7 >= var8) {
                              break;
                           }

                           var5 = var7;
                        }
                     } else {
                        var20 = false;
                     }

                     if (!var20 && this.isSubtypeForSameConstructor(var1, var27, var3)) {
                        return true;
                     } else {
                        Iterable var18 = var13;
                        if (!(var18 instanceof Collection) || !((Collection)var18).isEmpty()) {
                           for (SimpleTypeMarker var19 : var18) {
                              if (INSTANCE.isSubtypeForSameConstructor(var1, var1.asArgumentList(var19), var3)) {
                                 return true;
                              }
                           }
                        }

                        return false;
                     }
                  }
               } else {
                  return this.hasNothingSupertype(var1, var2);
               }
            }
         }
      }
   }

   private final boolean isTypeVariableAgainstStarProjectionForSelfType(
      TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3, TypeConstructorMarker var4
   ) {
      SimpleTypeMarker var7 = var1.asSimpleType(var2);
      if (var7 instanceof CapturedTypeMarker) {
         CapturedTypeMarker var8 = (CapturedTypeMarker)var7;
         if (var1.isStarProjection(var1.projection(var1.typeConstructor(var8)))) {
            if (var1.captureStatus(var8) != CaptureStatus.FOR_SUBTYPING) {
               return false;
            }

            TypeConstructorMarker var9 = var1.typeConstructor(var3);
            boolean var5 = var9 instanceof TypeVariableTypeConstructorMarker;
            Object var12 = null;
            TypeVariableTypeConstructorMarker var10;
            if (var5) {
               var10 = (TypeVariableTypeConstructorMarker)var9;
            } else {
               var10 = null;
            }

            if (var10 == null) {
               return false;
            }

            TypeParameterMarker var11 = var1.getTypeParameter(var10);
            Boolean var6;
            if (var11 == null) {
               var6 = (Boolean)var12;
            } else {
               var6 = var1.doesFormSelfType(var11, var4);
            }

            return Intrinsics.areEqual(var6, true);
         }
      }

      return false;
   }

   private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(AbstractTypeCheckerContext var1, List<? extends SimpleTypeMarker> var2) {
      if (var2.size() < 2) {
         return var2;
      } else {
         Iterable var9 = var2;
         Collection var8 = new ArrayList();
         Iterator var12 = var9.iterator();

         while (true) {
            boolean var7 = var12.hasNext();
            boolean var5 = true;
            if (!var7) {
               List var13 = (List)var8;
               if (var13.isEmpty() ^ true) {
                  var2 = var13;
               }

               return var2;
            }

            Object var15 = var12.next();
            TypeArgumentListMarker var10 = var1.asArgumentList((SimpleTypeMarker)var15);
            TypeSystemContext var11 = var1;
            int var6 = var11.size(var10);
            int var3 = 0;

            boolean var4;
            while (true) {
               var4 = var5;
               if (var3 >= var6) {
                  break;
               }

               if (var1.asFlexibleType(var1.getType(var11.get(var10, var3))) == null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  var4 = false;
                  break;
               }

               var3++;
            }

            if (var4) {
               var8.add(var15);
            }
         }
      }
   }

   public final TypeVariance effectiveVariance(TypeVariance var1, TypeVariance var2) {
      Intrinsics.checkNotNullParameter(var1, "declared");
      Intrinsics.checkNotNullParameter(var2, "useSite");
      if (var1 == TypeVariance.INV) {
         return var2;
      } else if (var2 == TypeVariance.INV) {
         return var1;
      } else {
         return var1 == var2 ? var1 : null;
      }
   }

   public final boolean equalTypes(AbstractTypeCheckerContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      boolean var4 = true;
      boolean var5 = true;
      if (var2 == var3) {
         return true;
      } else {
         AbstractTypeChecker var8 = INSTANCE;
         if (var8.isCommonDenotableType(var1, var2) && var8.isCommonDenotableType(var1, var3)) {
            KotlinTypeMarker var6 = var1.refineType(var2);
            KotlinTypeMarker var9 = var1.refineType(var3);
            SimpleTypeMarker var7 = var1.lowerBoundIfFlexible(var6);
            if (!var1.areEqualTypeConstructors(var1.typeConstructor(var6), var1.typeConstructor(var9))) {
               return false;
            }

            if (var1.argumentsCount(var7) == 0) {
               var4 = var5;
               if (!var1.hasFlexibleNullability(var6)) {
                  if (var1.hasFlexibleNullability(var9)) {
                     var4 = var5;
                  } else if (var1.isMarkedNullable(var7) == var1.isMarkedNullable(var1.lowerBoundIfFlexible(var9))) {
                     var4 = var5;
                  } else {
                     var4 = false;
                  }
               }

               return var4;
            }
         }

         if (!isSubtypeOf$default(var8, var1, var2, var3, false, 8, null) || !isSubtypeOf$default(var8, var1, var3, var2, false, 8, null)) {
            var4 = false;
         }

         return var4;
      }
   }

   public final List<SimpleTypeMarker> findCorrespondingSupertypes(AbstractTypeCheckerContext var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superConstructor");
      if (var1.isClassType(var2)) {
         return this.collectAndFilter(var1, var2, var3);
      } else if (!var1.isClassTypeConstructor(var3) && !var1.isIntegerLiteralTypeConstructor(var3)) {
         return this.collectAllSupertypesWithGivenTypeConstructor(var1, var2, var3);
      } else {
         SmartList var6 = new SmartList();
         var1.initialize();
         ArrayDeque var7 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var7);
         Set var5 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var5);
         var7.push(var2);

         while (var7.isEmpty() ^ true) {
            if (var5.size() > 1000) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Too many supertypes for type: ");
               var9.append(var2);
               var9.append(". Supertypes = ");
               var9.append(CollectionsKt.joinToString$default(var5, null, null, null, 0, null, null, 63, null));
               throw (Throwable)(new IllegalStateException(var9.toString().toString()));
            }

            SimpleTypeMarker var8 = (SimpleTypeMarker)var7.pop();
            Intrinsics.checkNotNullExpressionValue(var8, "current");
            if (var5.add(var8)) {
               AbstractTypeCheckerContext.SupertypesPolicy var4;
               if (var1.isClassType(var8)) {
                  var6.add(var8);
                  var4 = AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE;
               } else {
                  var4 = AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               }

               if (!(Intrinsics.areEqual(var4, AbstractTypeCheckerContext.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var4 = null;
               }

               if (var4 != null) {
                  Iterator var15 = var1.supertypes(var1.typeConstructor(var8)).iterator();

                  while (var15.hasNext()) {
                     var7.add(var4.transformType(var1, (KotlinTypeMarker)var15.next()));
                  }
               }
            }
         }

         var1.clear();
         Iterable var11 = var6;
         Collection var10 = new ArrayList();

         for (SimpleTypeMarker var13 : var11) {
            AbstractTypeChecker var12 = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var13, "it");
            CollectionsKt.addAll(var10, var12.collectAndFilter(var1, var13, var3));
         }

         return (List<SimpleTypeMarker>)var10;
      }
   }

   public final boolean isSubtypeForSameConstructor(AbstractTypeCheckerContext var1, TypeArgumentListMarker var2, SimpleTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "capturedSubArguments");
      Intrinsics.checkNotNullParameter(var3, "superType");
      TypeConstructorMarker var8 = var1.typeConstructor(var3);
      int var6 = var1.parametersCount(var8);
      if (var6 > 0) {
         int var4 = 0;

         while (true) {
            int var5 = var4 + 1;
            TypeArgumentMarker var11 = var1.getArgument(var3, var4);
            if (!var1.isStarProjection(var11)) {
               KotlinTypeMarker var9 = var1.getType(var11);
               TypeArgumentMarker var10 = var1.get(var2, var4);
               var1.getVariance(var10);
               TypeVariance var12 = TypeVariance.INV;
               KotlinTypeMarker var15 = var1.getType(var10);
               TypeVariance var16 = this.effectiveVariance(var1.getVariance(var1.getParameter(var8, var4)), var1.getVariance(var11));
               if (var16 == null) {
                  return var1.isErrorTypeEqualsToAnything();
               }

               label54: {
                  if (var16 == TypeVariance.INV) {
                     TypeSystemContext var17 = var1;
                     if (this.isTypeVariableAgainstStarProjectionForSelfType(var17, var15, var9, var8)
                        || this.isTypeVariableAgainstStarProjectionForSelfType(var17, var9, var15, var8)) {
                        var13 = true;
                        break label54;
                     }
                  }

                  var13 = false;
               }

               if (!var13) {
                  if (AbstractTypeCheckerContext.access$getArgumentsDepth(var1) > 100) {
                     throw (Throwable)(
                        new IllegalStateException(Intrinsics.stringPlus("Arguments depth is too high. Some related argument: ", var15).toString())
                     );
                  }

                  AbstractTypeCheckerContext.access$setArgumentsDepth(var1, AbstractTypeCheckerContext.access$getArgumentsDepth(var1) + 1);
                  var4 = AbstractTypeChecker.WhenMappings.$EnumSwitchMapping$0[var16.ordinal()];
                  boolean var7;
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3) {
                           throw new NoWhenBranchMatchedException();
                        }

                        var7 = isSubtypeOf$default(INSTANCE, var1, var9, var15, false, 8, null);
                     } else {
                        var7 = isSubtypeOf$default(INSTANCE, var1, var15, var9, false, 8, null);
                     }
                  } else {
                     var7 = INSTANCE.equalTypes(var1, var15, var9);
                  }

                  AbstractTypeCheckerContext.access$setArgumentsDepth(var1, AbstractTypeCheckerContext.access$getArgumentsDepth(var1) - 1);
                  if (!var7) {
                     return false;
                  }
               }
            }

            if (var5 >= var6) {
               break;
            }

            var4 = var5;
         }
      }

      return true;
   }

   public final boolean isSubtypeOf(AbstractTypeCheckerContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      if (var2 == var3) {
         return true;
      } else {
         return !var1.customIsSubtypeOf(var2, var3)
            ? false
            : INSTANCE.completeIsSubTypeOf(var1, var1.prepareType(var1.refineType(var2)), var1.prepareType(var1.refineType(var3)), var4);
      }
   }
}

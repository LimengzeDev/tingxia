package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class TypeIntersector {
   public static final TypeIntersector INSTANCE = new TypeIntersector();

   private TypeIntersector() {
   }

   private final Collection<SimpleType> filterTypes(Collection<? extends SimpleType> var1, Function2<? super SimpleType, ? super SimpleType, Boolean> var2) {
      ArrayList var7 = new ArrayList(var1);
      Iterator var10 = var7.iterator();
      Intrinsics.checkNotNullExpressionValue(var10, "filteredTypes.iterator()");

      while (var10.hasNext()) {
         boolean var11;
         label48: {
            SimpleType var6 = (SimpleType)var10.next();
            Iterable var8 = var7;
            boolean var5 = var8 instanceof Collection;
            boolean var4 = true;
            if (!var5 || !((Collection)var8).isEmpty()) {
               for (SimpleType var12 : var8) {
                  label28: {
                     if (var12 != var6) {
                        Intrinsics.checkNotNullExpressionValue(var12, "lower");
                        Intrinsics.checkNotNullExpressionValue(var6, "upper");
                        if ((Boolean)var2.invoke(var12, var6)) {
                           var11 = true;
                           break label28;
                        }
                     }

                     var11 = false;
                  }

                  if (var11) {
                     var11 = var4;
                     break label48;
                  }
               }
            }

            var11 = false;
         }

         if (var11) {
            var10.remove();
         }
      }

      return var7;
   }

   private final SimpleType intersectTypesWithoutIntersectionType(Set<? extends SimpleType> var1) {
      if (var1.size() == 1) {
         return CollectionsKt.single(var1);
      } else {
         Function0 var2 = (Function0)(
            new Function0<String>(var1) {
               final Set<SimpleType> $inputTypes;

               {
                  this.$inputTypes = var1;
               }

               public final String invoke() {
                  return Intrinsics.stringPlus(
                     "This collections cannot be empty! input types: ",
                     CollectionsKt.joinToString$default(this.$inputTypes, null, null, null, 0, null, null, 63, null)
                  );
               }
            }
         );
         Collection var4 = var1;
         Collection var3 = this.filterTypes(
            var4, (Function2<? super SimpleType, ? super SimpleType, Boolean>)(new Function2<KotlinType, KotlinType, Boolean>(this) {
               @Override
               public final String getName() {
                  return "isStrictSupertype";
               }

               @Override
               public final KDeclarationContainer getOwner() {
                  return Reflection.getOrCreateKotlinClass(TypeIntersector.class);
               }

               @Override
               public final String getSignature() {
                  return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
               }

               public final boolean invoke(KotlinType var1, KotlinType var2) {
                  Intrinsics.checkNotNullParameter(var1, "p0");
                  Intrinsics.checkNotNullParameter(var2, "p1");
                  return ((TypeIntersector)this.receiver).isStrictSupertype(var1, var2);
               }
            })
         );
         var3.isEmpty();
         SimpleType var5 = IntegerLiteralTypeConstructor.Companion.findIntersectionType(var3);
         if (var5 == null) {
            Collection var6 = this.filterTypes(
               var3,
               (Function2<? super SimpleType, ? super SimpleType, Boolean>)(
                  new Function2<KotlinType, KotlinType, Boolean>(NewKotlinTypeChecker.Companion.getDefault()) {
                     @Override
                     public final String getName() {
                        return "equalTypes";
                     }

                     @Override
                     public final KDeclarationContainer getOwner() {
                        return Reflection.getOrCreateKotlinClass(NewKotlinTypeCheckerImpl.class);
                     }

                     @Override
                     public final String getSignature() {
                        return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
                     }

                     public final boolean invoke(KotlinType var1, KotlinType var2) {
                        Intrinsics.checkNotNullParameter(var1, "p0");
                        Intrinsics.checkNotNullParameter(var2, "p1");
                        return ((NewKotlinTypeCheckerImpl)this.receiver).equalTypes(var1, var2);
                     }
                  }
               )
            );
            var6.isEmpty();
            return var6.size() < 2 ? CollectionsKt.single(var6) : new IntersectionTypeConstructor(var4).createType();
         } else {
            return var5;
         }
      }
   }

   private final boolean isStrictSupertype(KotlinType var1, KotlinType var2) {
      NewKotlinTypeCheckerImpl var4 = NewKotlinTypeChecker.Companion.getDefault();
      boolean var3;
      if (var4.isSubtypeOf(var1, var2) && !var4.isSubtypeOf(var2, var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final SimpleType intersectTypes$descriptors(List<? extends SimpleType> var1) {
      Intrinsics.checkNotNullParameter(var1, "types");
      var1.size();
      ArrayList var3 = new ArrayList();

      for (SimpleType var5 : var1) {
         if (var5.getConstructor() instanceof IntersectionTypeConstructor) {
            Collection var8 = var5.getConstructor().getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var8, "type.constructor.supertypes");
            Iterable var9 = var8;
            Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));

            for (KotlinType var10 : var9) {
               Intrinsics.checkNotNullExpressionValue(var10, "it");
               SimpleType var2 = FlexibleTypesKt.upperIfFlexible(var10);
               SimpleType var11 = var2;
               if (var5.isMarkedNullable()) {
                  var11 = var2.makeNullableAsSpecified(true);
               }

               var6.add(var11);
            }

            var3.addAll((List)var6);
         } else {
            var3.add(var5);
         }
      }

      Iterable var13 = var3;
      TypeIntersector.ResultNullability var12 = TypeIntersector.ResultNullability.START;
      Iterator var15 = var13.iterator();

      while (var15.hasNext()) {
         var12 = var12.combine((UnwrappedType)var15.next());
      }

      Collection var18 = new LinkedHashSet();

      for (SimpleType var14 : var13) {
         SimpleType var16 = var14;
         if (var12 == TypeIntersector.ResultNullability.NOT_NULL) {
            SimpleType var17 = var14;
            if (var14 instanceof NewCapturedType) {
               var17 = SpecialTypesKt.withNotNullProjection((NewCapturedType)var14);
            }

            var16 = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull$default(var17, false, 1, null);
         }

         var18.add(var16);
      }

      return this.intersectTypesWithoutIntersectionType((LinkedHashSet)var18);
   }

   private static enum ResultNullability {
      ACCEPT_NULL,
      NOT_NULL,
      START,
      UNKNOWN;
      private static final TypeIntersector.ResultNullability[] $VALUES = $values();

      private ResultNullability() {
      }

      public abstract TypeIntersector.ResultNullability combine(UnwrappedType var1);

      protected final TypeIntersector.ResultNullability getResultNullability(UnwrappedType var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         TypeIntersector.ResultNullability var2;
         if (var1.isMarkedNullable()) {
            var2 = ACCEPT_NULL;
         } else if (NullabilityChecker.INSTANCE.isSubtypeOfAny(var1)) {
            var2 = NOT_NULL;
         } else {
            var2 = UNKNOWN;
         }

         return var2;
      }

      static final class ACCEPT_NULL extends TypeIntersector.ResultNullability {
         ACCEPT_NULL(String var1, int var2) {
            super(null);
         }

         @Override
         public TypeIntersector.ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this.getResultNullability(var1);
         }
      }

      static final class NOT_NULL extends TypeIntersector.ResultNullability {
         NOT_NULL(String var1, int var2) {
            super(null);
         }

         public TypeIntersector.ResultNullability.NOT_NULL combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this;
         }
      }

      static final class START extends TypeIntersector.ResultNullability {
         START(String var1, int var2) {
            super(null);
         }

         @Override
         public TypeIntersector.ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this.getResultNullability(var1);
         }
      }

      static final class UNKNOWN extends TypeIntersector.ResultNullability {
         UNKNOWN(String var1, int var2) {
            super(null);
         }

         @Override
         public TypeIntersector.ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            TypeIntersector.ResultNullability var2 = this.getResultNullability(var1);
            TypeIntersector.ResultNullability var3 = var2;
            if (var2 == TypeIntersector.ResultNullability.ACCEPT_NULL) {
               var3 = this;
            }

            return var3;
         }
      }
   }
}

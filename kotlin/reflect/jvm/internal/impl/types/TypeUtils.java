package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class TypeUtils {
   static final boolean $assertionsDisabled = false;
   public static final SimpleType CANT_INFER_FUNCTION_PARAM_TYPE = ErrorUtils.createErrorType("Cannot be inferred");
   public static final SimpleType DONT_CARE = ErrorUtils.createErrorTypeWithCustomDebugName("DONT_CARE");
   public static final SimpleType NO_EXPECTED_TYPE = new TypeUtils.SpecialType("NO_EXPECTED_TYPE");
   public static final SimpleType UNIT_EXPECTED_TYPE = new TypeUtils.SpecialType("UNIT_EXPECTED_TYPE");

   public static boolean acceptsNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      return var0.isMarkedNullable() ? true : FlexibleTypesKt.isFlexible(var0) && acceptsNullable(FlexibleTypesKt.asFlexibleType(var0).getUpperBound());
   }

   public static boolean contains(KotlinType var0, Function1<UnwrappedType, Boolean> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(43);
      }

      return contains(var0, var1, null);
   }

   private static boolean contains(KotlinType var0, Function1<UnwrappedType, Boolean> var1, SmartSet<KotlinType> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(44);
      }

      if (var0 == null) {
         return false;
      } else {
         UnwrappedType var5 = var0.unwrap();
         if (noExpectedType(var0)) {
            return (Boolean)var1.invoke(var5);
         } else if (var2 != null && var2.contains(var0)) {
            return false;
         } else if ((Boolean)var1.invoke(var5)) {
            return true;
         } else {
            SmartSet var4 = var2;
            if (var2 == null) {
               var4 = SmartSet.create();
            }

            var4.add(var0);
            FlexibleType var10;
            if (var5 instanceof FlexibleType) {
               var10 = (FlexibleType)var5;
            } else {
               var10 = null;
            }

            if (var10 == null || !contains(var10.getLowerBound(), var1, var4) && !contains(var10.getUpperBound(), var1, var4)) {
               if (var5 instanceof DefinitelyNotNullType && contains(((DefinitelyNotNullType)var5).getOriginal(), var1, var4)) {
                  return true;
               } else {
                  TypeConstructor var11 = var0.getConstructor();
                  if (var11 instanceof IntersectionTypeConstructor) {
                     Iterator var9 = ((IntersectionTypeConstructor)var11).getSupertypes().iterator();

                     while (var9.hasNext()) {
                        if (contains((KotlinType)var9.next(), var1, var4)) {
                           return true;
                        }
                     }

                     return false;
                  } else {
                     for (TypeProjection var12 : var0.getArguments()) {
                        if (!var12.isStarProjection()) {
                           KotlinType var13 = var12.getType();

                           boolean var3;
                           try {
                              var3 = contains(var13, var1, var4);
                           } finally {
                              ;
                           }

                           if (var3) {
                              return true;
                           }
                        }
                     }

                     return false;
                  }
               }
            } else {
               return true;
            }
         }
      }
   }

   public static KotlinType createSubstitutedSupertype(KotlinType var0, KotlinType var1, TypeSubstitutor var2) {
      if (var0 == null) {
         $$$reportNull$$$0(20);
      }

      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      if (var2 == null) {
         $$$reportNull$$$0(22);
      }

      var1 = var2.substitute(var1, Variance.INVARIANT);
      return var1 != null ? makeNullableIfNeeded(var1, var0.isMarkedNullable()) : null;
   }

   public static ClassDescriptor getClassDescriptor(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(30);
      }

      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      return var1 instanceof ClassDescriptor ? (ClassDescriptor)var1 : null;
   }

   public static List<TypeProjection> getDefaultTypeProjections(List<TypeParameterDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(16);
      }

      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(new TypeProjectionImpl(((TypeParameterDescriptor)var2.next()).getDefaultType()));
      }

      var0 = CollectionsKt.toList(var1);
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      return var0;
   }

   public static List<KotlinType> getImmediateSupertypes(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(18);
      }

      TypeSubstitutor var1 = TypeSubstitutor.create(var0);
      Collection var3 = var0.getConstructor().getSupertypes();
      ArrayList var2 = new ArrayList(var3.size());
      Iterator var4 = var3.iterator();

      while (var4.hasNext()) {
         KotlinType var5 = createSubstitutedSupertype(var0, (KotlinType)var4.next(), var1);
         if (var5 != null) {
            var2.add(var5);
         }
      }

      return var2;
   }

   public static TypeParameterDescriptor getTypeParameterDescriptorOrNull(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(62);
      }

      return var0.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor
         ? (TypeParameterDescriptor)var0.getConstructor().getDeclarationDescriptor()
         : null;
   }

   public static boolean hasNullableSuperType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(29);
      }

      if (var0.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
         return false;
      } else {
         Iterator var1 = getImmediateSupertypes(var0).iterator();

         while (var1.hasNext()) {
            if (isNullableType((KotlinType)var1.next())) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean isDontCarePlaceholder(KotlinType var0) {
      boolean var1;
      if (var0 != null && var0.getConstructor() == DONT_CARE.getConstructor()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isNullableType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(27);
      }

      if (var0.isMarkedNullable()) {
         return true;
      } else if (FlexibleTypesKt.isFlexible(var0) && isNullableType(FlexibleTypesKt.asFlexibleType(var0).getUpperBound())) {
         return true;
      } else if (SpecialTypesKt.isDefinitelyNotNullType(var0)) {
         return false;
      } else if (isTypeParameter(var0)) {
         return hasNullableSuperType(var0);
      } else {
         TypeConstructor var1 = var0.getConstructor();
         if (var1 instanceof IntersectionTypeConstructor) {
            Iterator var2 = var1.getSupertypes().iterator();

            while (var2.hasNext()) {
               if (isNullableType((KotlinType)var2.next())) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static boolean isTypeParameter(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(59);
      }

      boolean var1;
      if (getTypeParameterDescriptorOrNull(var0) == null && !(var0.getConstructor() instanceof NewTypeVariableConstructor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static KotlinType makeNotNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return makeNullableAsSpecified(var0, false);
   }

   public static KotlinType makeNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      return makeNullableAsSpecified(var0, true);
   }

   public static KotlinType makeNullableAsSpecified(KotlinType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      UnwrappedType var2 = var0.unwrap().makeNullableAsSpecified(var1);
      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var2;
   }

   public static KotlinType makeNullableIfNeeded(KotlinType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(8);
      }

      if (var1) {
         return makeNullable(var0);
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(9);
         }

         return var0;
      }
   }

   public static SimpleType makeNullableIfNeeded(SimpleType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1) {
         var0 = var0.makeNullableAsSpecified(true);
         if (var0 == null) {
            $$$reportNull$$$0(6);
         }

         return var0;
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(7);
         }

         return var0;
      }
   }

   public static TypeProjection makeStarProjection(TypeParameterDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(45);
      }

      return new StarProjectionImpl(var0);
   }

   public static SimpleType makeUnsubstitutedType(ClassifierDescriptor var0, MemberScope var1, Function1<KotlinTypeRefiner, SimpleType> var2) {
      if (ErrorUtils.isError(var0)) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Unsubstituted type for ");
         var4.append(var0);
         SimpleType var3 = ErrorUtils.createErrorType(var4.toString());
         if (var3 == null) {
            $$$reportNull$$$0(11);
         }

         return var3;
      } else {
         return makeUnsubstitutedType(var0.getTypeConstructor(), var1, var2);
      }
   }

   public static SimpleType makeUnsubstitutedType(TypeConstructor var0, MemberScope var1, Function1<KotlinTypeRefiner, SimpleType> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      List var3 = getDefaultTypeProjections(var0.getParameters());
      SimpleType var4 = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(Annotations.Companion.getEMPTY(), var0, var3, false, var1, var2);
      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      return var4;
   }

   public static boolean noExpectedType(KotlinType var0) {
      boolean var1 = false;
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var0 == NO_EXPECTED_TYPE || var0 == UNIT_EXPECTED_TYPE) {
         var1 = true;
      }

      return var1;
   }

   public static class SpecialType extends DelegatingSimpleType {
      private final String name;

      public SpecialType(String var1) {
         this.name = var1;
      }

      @Override
      protected SimpleType getDelegate() {
         throw new IllegalStateException(this.name);
      }

      @Override
      public SimpleType makeNullableAsSpecified(boolean var1) {
         throw new IllegalStateException(this.name);
      }

      public TypeUtils.SpecialType refine(KotlinTypeRefiner var1) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return this;
      }

      @Override
      public SimpleType replaceAnnotations(Annotations var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         throw new IllegalStateException(this.name);
      }

      @Override
      public DelegatingSimpleType replaceDelegate(SimpleType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         throw new IllegalStateException(this.name);
      }

      @Override
      public String toString() {
         String var1 = this.name;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }
   }
}

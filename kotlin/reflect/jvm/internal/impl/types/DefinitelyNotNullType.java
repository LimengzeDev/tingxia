package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeVariable, DefinitelyNotNullTypeMarker {
   public static final DefinitelyNotNullType.Companion Companion = new DefinitelyNotNullType.Companion(null);
   private final SimpleType original;
   private final boolean useCorrectedNullabilityForTypeParameters;

   private DefinitelyNotNullType(SimpleType var1, boolean var2) {
      this.original = var1;
      this.useCorrectedNullabilityForTypeParameters = var2;
   }

   @Override
   protected SimpleType getDelegate() {
      return this.original;
   }

   public final SimpleType getOriginal() {
      return this.original;
   }

   @Override
   public boolean isMarkedNullable() {
      return false;
   }

   @Override
   public boolean isTypeVariable() {
      boolean var1;
      if (!(this.getDelegate().getConstructor() instanceof NewTypeVariableConstructor)
         && !(this.getDelegate().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1) {
         var2 = this.getDelegate().makeNullableAsSpecified(var1);
      } else {
         var2 = this;
      }

      return var2;
   }

   public DefinitelyNotNullType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new DefinitelyNotNullType(this.getDelegate().replaceAnnotations(var1), this.useCorrectedNullabilityForTypeParameters);
   }

   public DefinitelyNotNullType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new DefinitelyNotNullType(var1, this.useCorrectedNullabilityForTypeParameters);
   }

   @Override
   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      return SpecialTypesKt.makeDefinitelyNotNullOrNotNull(var1.unwrap(), this.useCorrectedNullabilityForTypeParameters);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getDelegate());
      var1.append("!!");
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      private final boolean canHaveUndefinedNullability(UnwrappedType var1) {
         boolean var2;
         if (!(var1.getConstructor() instanceof NewTypeVariableConstructor)
            && !(var1.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor)
            && !(var1 instanceof NewCapturedType)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      private final boolean makesSenseToBeDefinitelyNotNull(UnwrappedType var1, boolean var2) {
         if (!this.canHaveUndefinedNullability(var1)) {
            return false;
         } else {
            return var2 && var1.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor
               ? TypeUtils.isNullableType(var1)
               : NullabilityChecker.INSTANCE.isSubtypeOfAny(var1) ^ true;
         }
      }

      public final DefinitelyNotNullType makeDefinitelyNotNull$descriptors(UnwrappedType var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "type");
         boolean var3 = var1 instanceof DefinitelyNotNullType;
         DefinitelyNotNullType var4 = null;
         if (var3) {
            var4 = (DefinitelyNotNullType)var1;
         } else if (this.makesSenseToBeDefinitelyNotNull(var1, var2)) {
            if (var1 instanceof FlexibleType) {
               FlexibleType var5 = (FlexibleType)var1;
               Intrinsics.areEqual(var5.getLowerBound().getConstructor(), var5.getUpperBound().getConstructor());
            }

            var4 = new DefinitelyNotNullType(FlexibleTypesKt.lowerIfFlexible(var1), var2, null);
         }

         return var4;
      }
   }
}

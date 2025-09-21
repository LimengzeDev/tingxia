package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class FlexibleTypeImpl extends FlexibleType implements CustomTypeVariable {
   public static final FlexibleTypeImpl.Companion Companion = new FlexibleTypeImpl.Companion(null);
   public static boolean RUN_SLOW_ASSERTIONS;
   private boolean assertionsDone;

   public FlexibleTypeImpl(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      super(var1, var2);
   }

   private final void runAssertions() {
      if (RUN_SLOW_ASSERTIONS && !this.assertionsDone) {
         this.assertionsDone = true;
         FlexibleTypesKt.isFlexible(this.getLowerBound());
         FlexibleTypesKt.isFlexible(this.getUpperBound());
         Intrinsics.areEqual(this.getLowerBound(), this.getUpperBound());
         KotlinTypeChecker.DEFAULT.isSubtypeOf(this.getLowerBound(), this.getUpperBound());
      }
   }

   @Override
   public SimpleType getDelegate() {
      this.runAssertions();
      return this.getLowerBound();
   }

   @Override
   public boolean isTypeVariable() {
      boolean var1;
      if (this.getLowerBound().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor
         && Intrinsics.areEqual(this.getLowerBound().getConstructor(), this.getUpperBound().getConstructor())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public UnwrappedType makeNullableAsSpecified(boolean var1) {
      KotlinTypeFactory var2 = KotlinTypeFactory.INSTANCE;
      return KotlinTypeFactory.flexibleType(this.getLowerBound().makeNullableAsSpecified(var1), this.getUpperBound().makeNullableAsSpecified(var1));
   }

   public FlexibleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new FlexibleTypeImpl((SimpleType)var1.refineType(this.getLowerBound()), (SimpleType)var1.refineType(this.getUpperBound()));
   }

   @Override
   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      if (var2.getDebugMode()) {
         StringBuilder var3 = new StringBuilder();
         var3.append('(');
         var3.append(var1.renderType(this.getLowerBound()));
         var3.append("..");
         var3.append(var1.renderType(this.getUpperBound()));
         var3.append(')');
         return var3.toString();
      } else {
         return var1.renderFlexibleType(var1.renderType(this.getLowerBound()), var1.renderType(this.getUpperBound()), TypeUtilsKt.getBuiltIns(this));
      }
   }

   @Override
   public UnwrappedType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      KotlinTypeFactory var2 = KotlinTypeFactory.INSTANCE;
      return KotlinTypeFactory.flexibleType(this.getLowerBound().replaceAnnotations(var1), this.getUpperBound().replaceAnnotations(var1));
   }

   @Override
   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      UnwrappedType var2 = var1.unwrap();
      UnwrappedType var3;
      if (var2 instanceof FlexibleType) {
         var3 = var2;
      } else {
         if (!(var2 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         KotlinTypeFactory var4 = KotlinTypeFactory.INSTANCE;
         SimpleType var5 = (SimpleType)var2;
         var3 = KotlinTypeFactory.flexibleType(var5, var5.makeNullableAsSpecified(true));
      }

      return TypeWithEnhancementKt.inheritEnhancement(var3, var2);
   }

   public static final class Companion {
      private Companion() {
      }
   }
}

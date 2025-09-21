package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public class DelegatedTypeSubstitution extends TypeSubstitution {
   private final TypeSubstitution substitution;

   public DelegatedTypeSubstitution(TypeSubstitution var1) {
      Intrinsics.checkNotNullParameter(var1, "substitution");
      super();
      this.substitution = var1;
   }

   @Override
   public boolean approximateCapturedTypes() {
      return this.substitution.approximateCapturedTypes();
   }

   @Override
   public boolean approximateContravariantCapturedTypes() {
      return this.substitution.approximateContravariantCapturedTypes();
   }

   @Override
   public Annotations filterAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      return this.substitution.filterAnnotations(var1);
   }

   @Override
   public TypeProjection get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return this.substitution.get(var1);
   }

   @Override
   public boolean isEmpty() {
      return this.substitution.isEmpty();
   }

   @Override
   public KotlinType prepareTopLevelType(KotlinType var1, Variance var2) {
      Intrinsics.checkNotNullParameter(var1, "topLevelType");
      Intrinsics.checkNotNullParameter(var2, "position");
      return this.substitution.prepareTopLevelType(var1, var2);
   }
}

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class TypeProjectionImpl extends TypeProjectionBase {
   private final Variance projection;
   private final KotlinType type;

   public TypeProjectionImpl(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      this(Variance.INVARIANT, var1);
   }

   public TypeProjectionImpl(Variance var1, KotlinType var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super();
      this.projection = var1;
      this.type = var2;
   }

   @Override
   public Variance getProjectionKind() {
      Variance var1 = this.projection;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public KotlinType getType() {
      KotlinType var1 = this.type;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public boolean isStarProjection() {
      return false;
   }

   @Override
   public TypeProjection refine(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return new TypeProjectionImpl(this.projection, var1.refineType(this.type));
   }
}

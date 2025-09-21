package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class AbbreviatedType extends DelegatingSimpleType {
   private final SimpleType abbreviation;
   private final SimpleType delegate;

   public AbbreviatedType(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      Intrinsics.checkNotNullParameter(var2, "abbreviation");
      super();
      this.delegate = var1;
      this.abbreviation = var2;
   }

   public final SimpleType getAbbreviation() {
      return this.abbreviation;
   }

   @Override
   protected SimpleType getDelegate() {
      return this.delegate;
   }

   public final SimpleType getExpandedType() {
      return this.getDelegate();
   }

   public AbbreviatedType makeNullableAsSpecified(boolean var1) {
      return new AbbreviatedType(this.getDelegate().makeNullableAsSpecified(var1), this.abbreviation.makeNullableAsSpecified(var1));
   }

   public AbbreviatedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return new AbbreviatedType((SimpleType)var1.refineType(this.getDelegate()), (SimpleType)var1.refineType(this.abbreviation));
   }

   public AbbreviatedType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new AbbreviatedType(this.getDelegate().replaceAnnotations(var1), this.abbreviation);
   }

   public AbbreviatedType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new AbbreviatedType(var1, this.abbreviation);
   }
}

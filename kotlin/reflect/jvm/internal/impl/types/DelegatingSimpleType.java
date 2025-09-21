package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class DelegatingSimpleType extends SimpleType {
   @Override
   public Annotations getAnnotations() {
      return this.getDelegate().getAnnotations();
   }

   @Override
   public List<TypeProjection> getArguments() {
      return this.getDelegate().getArguments();
   }

   @Override
   public TypeConstructor getConstructor() {
      return this.getDelegate().getConstructor();
   }

   protected abstract SimpleType getDelegate();

   @Override
   public MemberScope getMemberScope() {
      return this.getDelegate().getMemberScope();
   }

   @Override
   public boolean isMarkedNullable() {
      return this.getDelegate().isMarkedNullable();
   }

   public SimpleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this.replaceDelegate((SimpleType)var1.refineType(this.getDelegate()));
   }

   public abstract DelegatingSimpleType replaceDelegate(SimpleType var1);
}

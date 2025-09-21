package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class AbstractStubType extends SimpleType {
   private final TypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final MemberScope memberScope;
   private final TypeConstructor originalTypeVariable;

   public AbstractStubType(TypeConstructor var1, boolean var2, TypeConstructor var3, MemberScope var4) {
      Intrinsics.checkNotNullParameter(var1, "originalTypeVariable");
      Intrinsics.checkNotNullParameter(var3, "constructor");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      super();
      this.originalTypeVariable = var1;
      this.isMarkedNullable = var2;
      this.constructor = var3;
      this.memberScope = var4;
   }

   @Override
   public Annotations getAnnotations() {
      return Annotations.Companion.getEMPTY();
   }

   @Override
   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   @Override
   public TypeConstructor getConstructor() {
      return this.constructor;
   }

   @Override
   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   protected final TypeConstructor getOriginalTypeVariable() {
      return this.originalTypeVariable;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1 == this.isMarkedNullable()) {
         var2 = this;
      } else {
         var2 = this.materialize(var1);
      }

      return var2;
   }

   public abstract AbstractStubType materialize(boolean var1);

   public AbstractStubType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   @Override
   public SimpleType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return this;
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("NonFixed: ", this.originalTypeVariable);
   }
}

package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

public final class CapturedType extends SimpleType implements CapturedTypeMarker {
   private final Annotations annotations;
   private final CapturedTypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final TypeProjection typeProjection;

   public CapturedType(TypeProjection var1, CapturedTypeConstructor var2, boolean var3, Annotations var4) {
      Intrinsics.checkNotNullParameter(var1, "typeProjection");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var4, "annotations");
      super();
      this.typeProjection = var1;
      this.constructor = var2;
      this.isMarkedNullable = var3;
      this.annotations = var4;
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   @Override
   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   public CapturedTypeConstructor getConstructor() {
      return this.constructor;
   }

   @Override
   public MemberScope getMemberScope() {
      MemberScope var1 = ErrorUtils.createErrorScope(
         "No member resolution should be done on captured type, it used only during constraint system resolution", true
      );
      Intrinsics.checkNotNullExpressionValue(
         var1,
         "createErrorScope(\n            \"No member resolution should be done on captured type, it used only during constraint system resolution\", true\n        )"
      );
      return var1;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public CapturedType makeNullableAsSpecified(boolean var1) {
      return var1 == this.isMarkedNullable() ? this : new CapturedType(this.typeProjection, this.getConstructor(), var1, this.getAnnotations());
   }

   public CapturedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      TypeProjection var2 = this.typeProjection.refine(var1);
      Intrinsics.checkNotNullExpressionValue(var2, "typeProjection.refine(kotlinTypeRefiner)");
      return new CapturedType(var2, this.getConstructor(), this.isMarkedNullable(), this.getAnnotations());
   }

   public CapturedType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new CapturedType(this.typeProjection, this.getConstructor(), this.isMarkedNullable(), var1);
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("Captured(");
      var2.append(this.typeProjection);
      var2.append(')');
      String var1;
      if (this.isMarkedNullable()) {
         var1 = "?";
      } else {
         var1 = "";
      }

      var2.append(var1);
      return var2.toString();
   }
}

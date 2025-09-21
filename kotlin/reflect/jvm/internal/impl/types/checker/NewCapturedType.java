package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;

public final class NewCapturedType extends SimpleType implements CapturedTypeMarker {
   private final Annotations annotations;
   private final CaptureStatus captureStatus;
   private final NewCapturedTypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final boolean isProjectionNotNull;
   private final UnwrappedType lowerType;

   public NewCapturedType(CaptureStatus var1, UnwrappedType var2, TypeProjection var3, TypeParameterDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "captureStatus");
      Intrinsics.checkNotNullParameter(var3, "projection");
      Intrinsics.checkNotNullParameter(var4, "typeParameter");
      this(var1, new NewCapturedTypeConstructor(var3, null, null, var4, 6, null), var2, null, false, false, 56, null);
   }

   public NewCapturedType(CaptureStatus var1, NewCapturedTypeConstructor var2, UnwrappedType var3, Annotations var4, boolean var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "captureStatus");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var4, "annotations");
      super();
      this.captureStatus = var1;
      this.constructor = var2;
      this.lowerType = var3;
      this.annotations = var4;
      this.isMarkedNullable = var5;
      this.isProjectionNotNull = var6;
   }

   @Override
   public Annotations getAnnotations() {
      return this.annotations;
   }

   @Override
   public List<TypeProjection> getArguments() {
      return CollectionsKt.emptyList();
   }

   public final CaptureStatus getCaptureStatus() {
      return this.captureStatus;
   }

   public NewCapturedTypeConstructor getConstructor() {
      return this.constructor;
   }

   public final UnwrappedType getLowerType() {
      return this.lowerType;
   }

   @Override
   public MemberScope getMemberScope() {
      MemberScope var1 = ErrorUtils.createErrorScope("No member resolution should be done on captured type!", true);
      Intrinsics.checkNotNullExpressionValue(var1, "createErrorScope(\"No member resolution should be done on captured type!\", true)");
      return var1;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   public final boolean isProjectionNotNull() {
      return this.isProjectionNotNull;
   }

   public NewCapturedType makeNullableAsSpecified(boolean var1) {
      return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, this.getAnnotations(), var1, false, 32, null);
   }

   public NewCapturedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      CaptureStatus var3 = this.captureStatus;
      NewCapturedTypeConstructor var2 = this.getConstructor().refine(var1);
      UnwrappedType var4 = this.lowerType;
      UnwrappedType var5;
      if (var4 == null) {
         var5 = null;
      } else {
         var5 = var1.refineType(var4).unwrap();
      }

      return new NewCapturedType(var3, var2, var5, this.getAnnotations(), this.isMarkedNullable(), false, 32, null);
   }

   public NewCapturedType replaceAnnotations(Annotations var1) {
      Intrinsics.checkNotNullParameter(var1, "newAnnotations");
      return new NewCapturedType(this.captureStatus, this.getConstructor(), this.lowerType, var1, this.isMarkedNullable(), false, 32, null);
   }
}

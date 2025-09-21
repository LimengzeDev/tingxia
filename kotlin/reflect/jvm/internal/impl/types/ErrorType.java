package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class ErrorType extends SimpleType {
   private final List<TypeProjection> arguments;
   private final TypeConstructor constructor;
   private final boolean isMarkedNullable;
   private final MemberScope memberScope;
   private final String presentableName;

   public ErrorType(TypeConstructor var1, MemberScope var2) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "memberScope");
      this(var1, var2, null, false, null, 28, null);
   }

   public ErrorType(TypeConstructor var1, MemberScope var2, List<? extends TypeProjection> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "memberScope");
      Intrinsics.checkNotNullParameter(var3, "arguments");
      this(var1, var2, var3, var4, null, 16, null);
   }

   public ErrorType(TypeConstructor var1, MemberScope var2, List<? extends TypeProjection> var3, boolean var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "memberScope");
      Intrinsics.checkNotNullParameter(var3, "arguments");
      Intrinsics.checkNotNullParameter(var5, "presentableName");
      super();
      this.constructor = var1;
      this.memberScope = var2;
      this.arguments = var3;
      this.isMarkedNullable = var4;
      this.presentableName = var5;
   }

   @Override
   public Annotations getAnnotations() {
      return Annotations.Companion.getEMPTY();
   }

   @Override
   public List<TypeProjection> getArguments() {
      return this.arguments;
   }

   @Override
   public TypeConstructor getConstructor() {
      return this.constructor;
   }

   @Override
   public MemberScope getMemberScope() {
      return this.memberScope;
   }

   public String getPresentableName() {
      return this.presentableName;
   }

   @Override
   public boolean isMarkedNullable() {
      return this.isMarkedNullable;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      return new ErrorType(this.getConstructor(), this.getMemberScope(), this.getArguments(), var1, null, 16, null);
   }

   public ErrorType refine(KotlinTypeRefiner var1) {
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
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getConstructor());
      String var1;
      if (this.getArguments().isEmpty()) {
         var1 = "";
      } else {
         var1 = CollectionsKt.joinToString(this.getArguments(), ", ", "<", ">", -1, "...", null);
      }

      var2.append(var1);
      return var2.toString();
   }
}

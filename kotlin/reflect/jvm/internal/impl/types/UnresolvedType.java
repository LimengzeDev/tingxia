package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class UnresolvedType extends ErrorType {
   private final String presentableName;

   public UnresolvedType(String var1, TypeConstructor var2, MemberScope var3, List<? extends TypeProjection> var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "presentableName");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var3, "memberScope");
      Intrinsics.checkNotNullParameter(var4, "arguments");
      super(var2, var3, var4, var5, null, 16, null);
      this.presentableName = var1;
   }

   @Override
   public String getPresentableName() {
      return this.presentableName;
   }

   @Override
   public SimpleType makeNullableAsSpecified(boolean var1) {
      return new UnresolvedType(this.getPresentableName(), this.getConstructor(), this.getMemberScope(), this.getArguments(), var1);
   }

   public UnresolvedType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }
}

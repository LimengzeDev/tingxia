package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.model.StubTypeMarker;

public final class StubType extends AbstractStubType implements StubTypeMarker {
   public StubType(TypeConstructor var1, boolean var2, TypeConstructor var3, MemberScope var4) {
      Intrinsics.checkNotNullParameter(var1, "originalTypeVariable");
      Intrinsics.checkNotNullParameter(var3, "constructor");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      super(var1, var2, var3, var4);
   }

   @Override
   public AbstractStubType materialize(boolean var1) {
      return new StubType(this.getOriginalTypeVariable(), var1, this.getConstructor(), this.getMemberScope());
   }
}

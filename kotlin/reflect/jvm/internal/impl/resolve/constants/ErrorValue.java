package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public abstract class ErrorValue extends ConstantValue<Unit> {
   public static final ErrorValue.Companion Companion = new ErrorValue.Companion(null);

   public ErrorValue() {
      super(Unit.INSTANCE);
   }

   public Unit getValue() {
      throw new UnsupportedOperationException();
   }

   public static final class Companion {
      private Companion() {
      }

      public final ErrorValue create(String var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         return new ErrorValue.ErrorValueWithMessage(var1);
      }
   }

   public static final class ErrorValueWithMessage extends ErrorValue {
      private final String message;

      public ErrorValueWithMessage(String var1) {
         Intrinsics.checkNotNullParameter(var1, "message");
         super();
         this.message = var1;
      }

      public SimpleType getType(ModuleDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "module");
         SimpleType var2 = ErrorUtils.createErrorType(this.message);
         Intrinsics.checkNotNullExpressionValue(var2, "createErrorType(message)");
         return var2;
      }

      @Override
      public String toString() {
         return this.message;
      }
   }
}

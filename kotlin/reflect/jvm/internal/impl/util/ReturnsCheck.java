package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class ReturnsCheck implements Check {
   private final String description;
   private final String name;
   private final Function1<KotlinBuiltIns, KotlinType> type;

   private ReturnsCheck(String var1, Function1<? super KotlinBuiltIns, ? extends KotlinType> var2) {
      this.name = var1;
      this.type = var2;
      this.description = Intrinsics.stringPlus("must return ", var1);
   }

   @Override
   public boolean check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      return Intrinsics.areEqual(var1.getReturnType(), this.type.invoke(DescriptorUtilsKt.getBuiltIns(var1)));
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   @Override
   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }

   public static final class ReturnsBoolean extends ReturnsCheck {
      public static final ReturnsCheck.ReturnsBoolean INSTANCE = new ReturnsCheck.ReturnsBoolean();

      private ReturnsBoolean() {
         super("Boolean", <unrepresentable>.INSTANCE, null);
      }
   }

   public static final class ReturnsInt extends ReturnsCheck {
      public static final ReturnsCheck.ReturnsInt INSTANCE = new ReturnsCheck.ReturnsInt();

      private ReturnsInt() {
         super("Int", <unrepresentable>.INSTANCE, null);
      }
   }

   public static final class ReturnsUnit extends ReturnsCheck {
      public static final ReturnsCheck.ReturnsUnit INSTANCE = new ReturnsCheck.ReturnsUnit();

      private ReturnsUnit() {
         super("Unit", <unrepresentable>.INSTANCE, null);
      }
   }
}

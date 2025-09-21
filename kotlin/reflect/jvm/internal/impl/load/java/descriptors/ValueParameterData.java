package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class ValueParameterData {
   private final boolean hasDefaultValue;
   private final KotlinType type;

   public ValueParameterData(KotlinType var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      super();
      this.type = var1;
      this.hasDefaultValue = var2;
   }

   public final boolean getHasDefaultValue() {
      return this.hasDefaultValue;
   }

   public final KotlinType getType() {
      return this.type;
   }
}

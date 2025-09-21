package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class PredefinedFunctionEnhancementInfo {
   private final List<TypeEnhancementInfo> parametersInfo;
   private final TypeEnhancementInfo returnTypeInfo;

   public PredefinedFunctionEnhancementInfo() {
      this(null, null, 3, null);
   }

   public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo var1, List<TypeEnhancementInfo> var2) {
      Intrinsics.checkNotNullParameter(var2, "parametersInfo");
      super();
      this.returnTypeInfo = var1;
      this.parametersInfo = var2;
   }

   public final List<TypeEnhancementInfo> getParametersInfo() {
      return this.parametersInfo;
   }

   public final TypeEnhancementInfo getReturnTypeInfo() {
      return this.returnTypeInfo;
   }
}

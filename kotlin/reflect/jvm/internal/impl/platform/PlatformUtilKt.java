package kotlin.reflect.jvm.internal.impl.platform;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class PlatformUtilKt {
   public static final String getPresentableDescription(TargetPlatform var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return CollectionsKt.joinToString$default(var0.getComponentPlatforms(), "/", null, null, 0, null, null, 62, null);
   }
}

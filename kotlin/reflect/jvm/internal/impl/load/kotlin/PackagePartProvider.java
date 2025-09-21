package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public interface PackagePartProvider {
   List<String> findPackageParts(String var1);

   public static final class Empty implements PackagePartProvider {
      public static final PackagePartProvider.Empty INSTANCE = new PackagePartProvider.Empty();

      private Empty() {
      }

      @Override
      public List<String> findPackageParts(String var1) {
         Intrinsics.checkNotNullParameter(var1, "packageFqName");
         return CollectionsKt.emptyList();
      }
   }
}

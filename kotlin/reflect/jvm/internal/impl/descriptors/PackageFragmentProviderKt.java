package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class PackageFragmentProviderKt {
   public static final void collectPackageFragmentsOptimizedIfPossible(PackageFragmentProvider var0, FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      if (var0 instanceof PackageFragmentProviderOptimized) {
         ((PackageFragmentProviderOptimized)var0).collectPackageFragments(var1, var2);
      } else {
         var2.addAll(var0.getPackageFragments(var1));
      }
   }

   public static final List<PackageFragmentDescriptor> packageFragments(PackageFragmentProvider var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      List var2 = new ArrayList();
      collectPackageFragmentsOptimizedIfPossible(var0, var1, var2);
      return var2;
   }
}

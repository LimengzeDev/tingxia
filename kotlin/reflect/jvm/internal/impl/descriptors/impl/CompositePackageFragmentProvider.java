package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class CompositePackageFragmentProvider implements PackageFragmentProviderOptimized {
   private final List<PackageFragmentProvider> providers;

   public CompositePackageFragmentProvider(List<? extends PackageFragmentProvider> var1) {
      Intrinsics.checkNotNullParameter(var1, "providers");
      super();
      this.providers = var1;
      var1.size();
      CollectionsKt.toSet(var1).size();
   }

   @Override
   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      Iterator var3 = this.providers.iterator();

      while (var3.hasNext()) {
         PackageFragmentProviderKt.collectPackageFragmentsOptimizedIfPossible((PackageFragmentProvider)var3.next(), var1, var2);
      }
   }

   @Override
   public List<PackageFragmentDescriptor> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      ArrayList var3 = new ArrayList();
      Iterator var2 = this.providers.iterator();

      while (var2.hasNext()) {
         PackageFragmentProviderKt.collectPackageFragmentsOptimizedIfPossible((PackageFragmentProvider)var2.next(), var1, var3);
      }

      return CollectionsKt.toList(var3);
   }

   @Override
   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      HashSet var3 = new HashSet();
      Iterator var4 = this.providers.iterator();

      while (var4.hasNext()) {
         var3.addAll(((PackageFragmentProvider)var4.next()).getSubPackagesOf(var1, var2));
      }

      return var3;
   }
}

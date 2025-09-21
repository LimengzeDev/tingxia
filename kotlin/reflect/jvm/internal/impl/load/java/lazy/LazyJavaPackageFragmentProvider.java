package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Collection;
import java.util.List;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized {
   private final LazyJavaResolverContext c;
   private final CacheWithNotNullValues<FqName, LazyJavaPackageFragment> packageFragments;

   public LazyJavaPackageFragmentProvider(JavaResolverComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      super();
      LazyJavaResolverContext var2 = new LazyJavaResolverContext(var1, TypeParameterResolver.EMPTY.INSTANCE, LazyKt.lazyOf(null));
      this.c = var2;
      this.packageFragments = var2.getStorageManager().createCacheWithNotNullValues();
   }

   private final LazyJavaPackageFragment getPackageFragment(FqName var1) {
      JavaPackage var2 = this.c.getComponents().getFinder().findPackage(var1);
      return var2 == null
         ? null
         : this.packageFragments.computeIfAbsent(var1, (Function0<? extends LazyJavaPackageFragment>)(new Function0<LazyJavaPackageFragment>(this, var2) {
            final JavaPackage $jPackage;
            final LazyJavaPackageFragmentProvider this$0;

            {
               this.this$0 = var1;
               this.$jPackage = var2;
            }

            public final LazyJavaPackageFragment invoke() {
               return new LazyJavaPackageFragment(this.this$0.c, this.$jPackage);
            }
         }));
   }

   @Override
   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      CollectionsKt.addIfNotNull(var2, this.getPackageFragment(var1));
   }

   @Override
   public List<LazyJavaPackageFragment> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return kotlin.collections.CollectionsKt.listOfNotNull(this.getPackageFragment(var1));
   }

   public List<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      LazyJavaPackageFragment var3 = this.getPackageFragment(var1);
      List var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.getSubPackageFqNames$descriptors_jvm();
      }

      if (var4 == null) {
         var4 = kotlin.collections.CollectionsKt.emptyList();
      }

      return var4;
   }
}

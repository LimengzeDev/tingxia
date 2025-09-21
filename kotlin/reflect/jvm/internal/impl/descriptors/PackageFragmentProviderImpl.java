package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;

public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized {
   private final Collection<PackageFragmentDescriptor> packageFragments;

   public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFragments");
      super();
      this.packageFragments = var1;
   }

   @Override
   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");

      for (Object var3 : this.packageFragments) {
         if (Intrinsics.areEqual(((PackageFragmentDescriptor)var3).getFqName(), var1)) {
            var2.add(var3);
         }
      }
   }

   @Override
   public List<PackageFragmentDescriptor> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Iterable var3 = this.packageFragments;
      Collection var2 = new ArrayList();

      for (Object var4 : var3) {
         if (Intrinsics.areEqual(((PackageFragmentDescriptor)var4).getFqName(), var1)) {
            var2.add(var4);
         }
      }

      return (List<PackageFragmentDescriptor>)var2;
   }

   @Override
   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return SequencesKt.toList(
         SequencesKt.filter(
            SequencesKt.map(CollectionsKt.asSequence(this.packageFragments), <unrepresentable>.INSTANCE),
            (Function1<? super FqName, Boolean>)(new Function1<FqName, Boolean>(var1) {
               final FqName $fqName;

               {
                  this.$fqName = var1;
               }

               public final boolean invoke(FqName var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  boolean var2;
                  if (!var1.isRoot() && Intrinsics.areEqual(var1.parent(), this.$fqName)) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }
            })
         )
      );
   }
}

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;

public class SubpackagesScope extends MemberScopeImpl {
   private final FqName fqName;
   private final ModuleDescriptor moduleDescriptor;

   public SubpackagesScope(ModuleDescriptor var1, FqName var2) {
      Intrinsics.checkNotNullParameter(var1, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      super();
      this.moduleDescriptor = var1;
      this.fqName = var2;
   }

   @Override
   public Set<Name> getClassifierNames() {
      return SetsKt.emptySet();
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      if (!var1.acceptsKinds(DescriptorKindFilter.Companion.getPACKAGES_MASK())) {
         return CollectionsKt.emptyList();
      } else if (this.fqName.isRoot() && var1.getExcludes().contains(DescriptorKindExclude.TopLevelPackages.INSTANCE)) {
         return CollectionsKt.emptyList();
      } else {
         Collection var3 = this.moduleDescriptor.getSubPackagesOf(this.fqName, var2);
         ArrayList var5 = new ArrayList(var3.size());
         Iterator var4 = var3.iterator();

         while (var4.hasNext()) {
            Name var6 = ((FqName)var4.next()).shortName();
            Intrinsics.checkNotNullExpressionValue(var6, "subFqName.shortName()");
            if ((Boolean)var2.invoke(var6)) {
               kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var5, this.getPackage(var6));
            }
         }

         return var5;
      }
   }

   protected final PackageViewDescriptor getPackage(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      if (var1.isSpecial()) {
         return null;
      } else {
         ModuleDescriptor var2 = this.moduleDescriptor;
         FqName var3 = this.fqName.child(var1);
         Intrinsics.checkNotNullExpressionValue(var3, "fqName.child(name)");
         PackageViewDescriptor var4 = var2.getPackage(var3);
         return var4.isEmpty() ? null : var4;
      }
   }
}

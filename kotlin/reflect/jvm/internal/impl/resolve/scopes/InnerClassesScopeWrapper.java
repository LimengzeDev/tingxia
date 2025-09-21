package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class InnerClassesScopeWrapper extends MemberScopeImpl {
   private final MemberScope workerScope;

   public InnerClassesScopeWrapper(MemberScope var1) {
      Intrinsics.checkNotNullParameter(var1, "workerScope");
      super();
      this.workerScope = var1;
   }

   @Override
   public Set<Name> getClassifierNames() {
      return this.workerScope.getClassifierNames();
   }

   @Override
   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      ClassifierDescriptor var3 = this.workerScope.getContributedClassifier(var1, var2);
      ClassifierDescriptorWithTypeParameters var4 = null;
      Object var7 = null;
      if (var3 != null) {
         ClassDescriptor var5;
         if (var3 instanceof ClassDescriptor) {
            var5 = (ClassDescriptor)var3;
         } else {
            var5 = null;
         }

         if (var5 == null) {
            TypeAliasDescriptor var6 = (TypeAliasDescriptor)var7;
            if (var3 instanceof TypeAliasDescriptor) {
               var6 = (TypeAliasDescriptor)var3;
            }

            var4 = var6;
         } else {
            var4 = var5;
         }
      }

      return var4;
   }

   public List<ClassifierDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      var1 = var1.restrictedToKindsOrNull(DescriptorKindFilter.Companion.getCLASSIFIERS_MASK());
      if (var1 == null) {
         return CollectionsKt.emptyList();
      } else {
         Iterable var6 = this.workerScope.getContributedDescriptors(var1, var2);
         Collection var5 = new ArrayList();

         for (Object var3 : var6) {
            if (var3 instanceof ClassifierDescriptorWithTypeParameters) {
               var5.add(var3);
            }
         }

         return (List<ClassifierDescriptor>)var5;
      }
   }

   @Override
   public Set<Name> getFunctionNames() {
      return this.workerScope.getFunctionNames();
   }

   @Override
   public Set<Name> getVariableNames() {
      return this.workerScope.getVariableNames();
   }

   @Override
   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.workerScope.recordLookup(var1, var2);
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("Classes from ", this.workerScope);
   }
}

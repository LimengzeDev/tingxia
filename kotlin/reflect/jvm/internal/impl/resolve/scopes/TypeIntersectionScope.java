package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class TypeIntersectionScope extends AbstractScopeAdapter {
   public static final TypeIntersectionScope.Companion Companion = new TypeIntersectionScope.Companion(null);
   private final String debugName;
   private final MemberScope workerScope;

   private TypeIntersectionScope(String var1, MemberScope var2) {
      this.debugName = var1;
      this.workerScope = var2;
   }

   @JvmStatic
   public static final MemberScope create(String var0, Collection<? extends KotlinType> var1) {
      return Companion.create(var0, var1);
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      Iterable var3 = super.getContributedDescriptors(var1, var2);
      ArrayList var7 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (Object var4 : var3) {
         if ((DeclarationDescriptor)var4 instanceof CallableDescriptor) {
            var7.add(var4);
         } else {
            var5.add(var4);
         }
      }

      Pair var8 = new Pair<>(var7, var5);
      List var6 = (List)var8.component1();
      List var9 = (List)var8.component2();
      return CollectionsKt.plus(OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(var6, <unrepresentable>.INSTANCE), var9);
   }

   @Override
   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedFunctions(var1, var2), <unrepresentable>.INSTANCE);
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return OverridingUtilsKt.selectMostSpecificInEachOverridableGroup(super.getContributedVariables(var1, var2), <unrepresentable>.INSTANCE);
   }

   @Override
   protected MemberScope getWorkerScope() {
      return this.workerScope;
   }

   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final MemberScope create(String var1, Collection<? extends KotlinType> var2) {
         Intrinsics.checkNotNullParameter(var1, "message");
         Intrinsics.checkNotNullParameter(var2, "types");
         Iterable var3 = var2;
         var2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
         Iterator var6 = var3.iterator();

         while (var6.hasNext()) {
            var2.add(((KotlinType)var6.next()).getMemberScope());
         }

         SmartList var5 = ScopeUtilsKt.listOfNonEmptyScopes(var2);
         MemberScope var7 = ChainedMemberScope.Companion.createOrSingle$descriptors(var1, var5);
         return var5.size() <= 1 ? var7 : new TypeIntersectionScope(var1, var7, null);
      }
   }
}

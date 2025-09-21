package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class ChainedMemberScope implements MemberScope {
   public static final ChainedMemberScope.Companion Companion = new ChainedMemberScope.Companion(null);
   private final String debugName;
   private final MemberScope[] scopes;

   private ChainedMemberScope(String var1, MemberScope[] var2) {
      this.debugName = var1;
      this.scopes = var2;
   }

   @Override
   public Set<Name> getClassifierNames() {
      return MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt.asIterable(this.scopes));
   }

   @Override
   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var8 = this.scopes;
      int var5 = var8.length;
      ClassifierDescriptor var6 = null;
      int var3 = 0;

      ClassifierDescriptor var7;
      while (true) {
         var7 = var6;
         if (var3 >= var5) {
            break;
         }

         MemberScope var9 = var8[var3];
         int var4 = var3 + 1;
         var7 = var9.getContributedClassifier(var1, var2);
         var3 = var4;
         if (var7 != null) {
            if (!(var7 instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters)var7).isExpect()) {
               break;
            }

            var3 = var4;
            if (var6 == null) {
               var6 = var7;
               var3 = var4;
            }
         }
      }

      return var7;
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var8;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;
            var4 = var6.length;

            while (var3 < var4) {
               MemberScope var7 = var6[var3];
               var3++;
               var5 = ScopeUtilsKt.concat(var5, var7.getContributedDescriptors(var1, var2));
            }

            var8 = var5;
            if (var5 == null) {
               var8 = SetsKt.emptySet();
            }
         } else {
            var8 = var6[0].getContributedDescriptors(var1, var2);
         }
      } else {
         var8 = CollectionsKt.emptyList();
      }

      return var8;
   }

   @Override
   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var8;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;
            var4 = var6.length;

            while (var3 < var4) {
               MemberScope var7 = var6[var3];
               var3++;
               var5 = ScopeUtilsKt.concat(var5, var7.getContributedFunctions(var1, var2));
            }

            var8 = var5;
            if (var5 == null) {
               var8 = SetsKt.emptySet();
            }
         } else {
            var8 = var6[0].getContributedFunctions(var1, var2);
         }
      } else {
         var8 = CollectionsKt.emptyList();
      }

      return var8;
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var6 = this.scopes;
      int var4 = var6.length;
      Collection var8;
      if (var4 != 0) {
         int var3 = 0;
         if (var4 != 1) {
            Collection var5 = null;
            var4 = var6.length;

            while (var3 < var4) {
               MemberScope var7 = var6[var3];
               var3++;
               var5 = ScopeUtilsKt.concat(var5, var7.getContributedVariables(var1, var2));
            }

            var8 = var5;
            if (var5 == null) {
               var8 = SetsKt.emptySet();
            }
         } else {
            var8 = var6[0].getContributedVariables(var1, var2);
         }
      } else {
         var8 = CollectionsKt.emptyList();
      }

      return var8;
   }

   @Override
   public Set<Name> getFunctionNames() {
      MemberScope[] var3 = this.scopes;
      Collection var4 = new LinkedHashSet();
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         CollectionsKt.addAll(var4, var3[var1].getFunctionNames());
      }

      return (Set<Name>)var4;
   }

   @Override
   public Set<Name> getVariableNames() {
      MemberScope[] var3 = this.scopes;
      Collection var4 = new LinkedHashSet();
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         CollectionsKt.addAll(var4, var3[var1].getVariableNames());
      }

      return (Set<Name>)var4;
   }

   @Override
   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      MemberScope[] var5 = this.scopes;
      int var4 = var5.length;

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3].recordLookup(var1, var2);
      }
   }

   @Override
   public String toString() {
      return this.debugName;
   }

   public static final class Companion {
      private Companion() {
      }

      public final MemberScope create(String var1, Iterable<? extends MemberScope> var2) {
         Intrinsics.checkNotNullParameter(var1, "debugName");
         Intrinsics.checkNotNullParameter(var2, "scopes");
         SmartList var3 = new SmartList();

         for (MemberScope var4 : var2) {
            if (var4 != MemberScope.Empty.INSTANCE) {
               if (var4 instanceof ChainedMemberScope) {
                  CollectionsKt.addAll(var3, ((ChainedMemberScope)var4).scopes);
               } else {
                  var3.add(var4);
               }
            }
         }

         return this.createOrSingle$descriptors(var1, var3);
      }

      public final MemberScope createOrSingle$descriptors(String var1, List<? extends MemberScope> var2) {
         Intrinsics.checkNotNullParameter(var1, "debugName");
         Intrinsics.checkNotNullParameter(var2, "scopes");
         int var3 = var2.size();
         MemberScope var4;
         if (var3 != 0) {
            if (var3 != 1) {
               Object[] var5 = var2.toArray(new MemberScope[0]);
               Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T>");
               var4 = new ChainedMemberScope(var1, (MemberScope[])var5, null);
            } else {
               var4 = (MemberScope)var2.get(0);
            }
         } else {
            var4 = MemberScope.Empty.INSTANCE;
         }

         return var4;
      }
   }
}

package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeKt;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;

public final class JvmPackageScope implements MemberScope {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(JvmPackageScope.class), "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"
         )
      )
   };
   private final LazyJavaResolverContext c;
   private final LazyJavaPackageScope javaScope;
   private final NotNullLazyValue kotlinScopes$delegate;
   private final LazyJavaPackageFragment packageFragment;

   public JvmPackageScope(LazyJavaResolverContext var1, JavaPackage var2, LazyJavaPackageFragment var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jPackage");
      Intrinsics.checkNotNullParameter(var3, "packageFragment");
      super();
      this.c = var1;
      this.packageFragment = var3;
      this.javaScope = new LazyJavaPackageScope(var1, var2, var3);
      this.kotlinScopes$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<MemberScope[]>(this) {
         final JvmPackageScope this$0;

         {
            this.this$0 = var1;
         }

         public final MemberScope[] invoke() {
            Iterable var3 = this.this$0.packageFragment.getBinaryClasses$descriptors_jvm().values();
            JvmPackageScope var1 = this.this$0;
            Collection var2 = new ArrayList();

            for (KotlinJvmBinaryClass var4 : var3) {
               MemberScope var7 = var1.c.getComponents().getDeserializedDescriptorResolver().createKotlinPackagePartScope(var1.packageFragment, var4);
               if (var7 != null) {
                  var2.add(var7);
               }
            }

            Object[] var5 = ScopeUtilsKt.listOfNonEmptyScopes(var2).toArray(new MemberScope[0]);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.Array<T>");
            return (MemberScope[])var5;
         }
      }));
   }

   private final MemberScope[] getKotlinScopes() {
      return StorageKt.getValue(this.kotlinScopes$delegate, this, $$delegatedProperties[0]);
   }

   @Override
   public Set<Name> getClassifierNames() {
      Set var1 = MemberScopeKt.flatMapClassifierNamesOrNull(ArraysKt.asIterable(this.getKotlinScopes()));
      if (var1 == null) {
         var1 = null;
      } else {
         var1.addAll(this.getJavaScope$descriptors_jvm().getClassifierNames());
      }

      return var1;
   }

   @Override
   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      ClassDescriptor var6 = this.javaScope.getContributedClassifier(var1, var2);
      if (var6 != null) {
         return var6;
      } else {
         MemberScope[] var8 = this.getKotlinScopes();
         ClassifierDescriptor var9 = null;
         int var3 = 0;
         int var5 = var8.length;

         ClassifierDescriptor var7;
         while (true) {
            var7 = var9;
            if (var3 >= var5) {
               break;
            }

            MemberScope var10 = var8[var3];
            int var4 = var3 + 1;
            var7 = var10.getContributedClassifier(var1, var2);
            var3 = var4;
            if (var7 != null) {
               if (!(var7 instanceof ClassifierDescriptorWithTypeParameters) || !((ClassifierDescriptorWithTypeParameters)var7).isExpect()) {
                  break;
               }

               var3 = var4;
               if (var9 == null) {
                  var9 = var7;
                  var3 = var4;
               }
            }
         }

         return var7;
      }
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var9 = var5.getContributedDescriptors(var1, var2);
      int var4 = var6.length;
      int var3 = 0;

      while (var3 < var4) {
         MemberScope var7 = var6[var3];
         var3++;
         var9 = ScopeUtilsKt.concat(var9, var7.getContributedDescriptors(var1, var2));
      }

      Collection var8 = var9;
      if (var9 == null) {
         var8 = SetsKt.emptySet();
      }

      return var8;
   }

   @Override
   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var9 = var5.getContributedFunctions(var1, var2);
      int var4 = var6.length;
      int var3 = 0;

      while (var3 < var4) {
         MemberScope var7 = var6[var3];
         var3++;
         var9 = ScopeUtilsKt.concat(var9, var7.getContributedFunctions(var1, var2));
      }

      Collection var8 = var9;
      if (var9 == null) {
         var8 = SetsKt.emptySet();
      }

      return var8;
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      this.recordLookup(var1, var2);
      LazyJavaPackageScope var5 = this.javaScope;
      MemberScope[] var6 = this.getKotlinScopes();
      Collection var9 = var5.getContributedVariables(var1, var2);
      int var4 = var6.length;
      int var3 = 0;

      while (var3 < var4) {
         MemberScope var7 = var6[var3];
         var3++;
         var9 = ScopeUtilsKt.concat(var9, var7.getContributedVariables(var1, var2));
      }

      Collection var8 = var9;
      if (var9 == null) {
         var8 = SetsKt.emptySet();
      }

      return var8;
   }

   @Override
   public Set<Name> getFunctionNames() {
      MemberScope[] var4 = this.getKotlinScopes();
      Collection var3 = new LinkedHashSet();
      int var2 = var4.length;

      for (int var1 = 0; var1 < var2; var1++) {
         CollectionsKt.addAll(var3, var4[var1].getFunctionNames());
      }

      Set var5 = (Set)var3;
      var5.addAll(this.getJavaScope$descriptors_jvm().getFunctionNames());
      return var5;
   }

   public final LazyJavaPackageScope getJavaScope$descriptors_jvm() {
      return this.javaScope;
   }

   @Override
   public Set<Name> getVariableNames() {
      MemberScope[] var3 = this.getKotlinScopes();
      Collection var4 = new LinkedHashSet();
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         CollectionsKt.addAll(var4, var3[var1].getVariableNames());
      }

      Set var5 = (Set)var4;
      var5.addAll(this.getJavaScope$descriptors_jvm().getVariableNames());
      return var5;
   }

   @Override
   public void recordLookup(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      UtilsKt.record(this.c.getComponents().getLookupTracker(), var2, this.packageFragment, var1);
   }
}

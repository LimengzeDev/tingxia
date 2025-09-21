package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {
   private final JavaClass jClass;
   private final LazyJavaClassDescriptor ownerDescriptor;

   public LazyJavaStaticClassScope(LazyJavaResolverContext var1, JavaClass var2, LazyJavaClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "jClass");
      Intrinsics.checkNotNullParameter(var3, "ownerDescriptor");
      super(var1);
      this.jClass = var2;
      this.ownerDescriptor = var3;
   }

   private final <R> Set<R> flatMapJavaStaticSupertypesScopes(
      ClassDescriptor var1, Set<R> var2, Function1<? super MemberScope, ? extends Collection<? extends R>> var3
   ) {
      DFS.dfs(CollectionsKt.listOf(var1), <unrepresentable>.INSTANCE, new DFS.AbstractNodeHandler<ClassDescriptor, Unit>(var1, var2, var3) {
         final Function1<MemberScope, Collection<R>> $onJavaStaticScope;
         final Set<R> $result;
         final ClassDescriptor $root;

         {
            this.$root = var1;
            this.$result = var2;
            this.$onJavaStaticScope = var3;
         }

         public boolean beforeChildren(ClassDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "current");
            if (var1 == this.$root) {
               return true;
            } else {
               MemberScope var2 = var1.getStaticScope();
               Intrinsics.checkNotNullExpressionValue(var2, "current.staticScope");
               if (var2 instanceof LazyJavaStaticScope) {
                  this.$result.addAll(this.$onJavaStaticScope.invoke(var2));
                  return false;
               } else {
                  return true;
               }
            }
         }

         public void result() {
         }
      });
      return var2;
   }

   private final PropertyDescriptor getRealOriginal(PropertyDescriptor var1) {
      if (var1.getKind().isReal()) {
         return var1;
      } else {
         Collection var4 = var1.getOverriddenDescriptors();
         Intrinsics.checkNotNullExpressionValue(var4, "this.overriddenDescriptors");
         Iterable var2 = var4;
         Collection var5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

         for (PropertyDescriptor var3 : var2) {
            Intrinsics.checkNotNullExpressionValue(var3, "it");
            var5.add(this.getRealOriginal(var3));
         }

         return CollectionsKt.single(CollectionsKt.distinct(var5));
      }
   }

   private final Set<SimpleFunctionDescriptor> getStaticFunctionsFromJavaSuperClasses(Name var1, ClassDescriptor var2) {
      LazyJavaStaticClassScope var3 = UtilKt.getParentJavaStaticClassScope(var2);
      return var3 == null ? SetsKt.emptySet() : CollectionsKt.toSet(var3.getContributedFunctions(var1, NoLookupLocation.WHEN_GET_SUPER_MEMBERS));
   }

   @Override
   protected Set<Name> computeClassNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      return SetsKt.emptySet();
   }

   @Override
   protected Set<Name> computeFunctionNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Set var5 = CollectionsKt.toMutableSet(this.getDeclaredMemberIndex().invoke().getMethodNames());
      LazyJavaStaticClassScope var3 = UtilKt.getParentJavaStaticClassScope(this.getOwnerDescriptor());
      Set var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.getFunctionNames();
      }

      if (var4 == null) {
         var4 = SetsKt.emptySet();
      }

      var5.addAll(var4);
      if (this.jClass.isEnum()) {
         var5.addAll(CollectionsKt.listOf(new Name[]{StandardNames.ENUM_VALUE_OF, StandardNames.ENUM_VALUES}));
      }

      return var5;
   }

   protected ClassDeclaredMemberIndex computeMemberIndex() {
      return new ClassDeclaredMemberIndex(this.jClass, <unrepresentable>.INSTANCE);
   }

   @Override
   protected void computeNonDeclaredFunctions(Collection<SimpleFunctionDescriptor> var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "result");
      Intrinsics.checkNotNullParameter(var2, "name");
      Collection var3 = DescriptorResolverUtils.resolveOverridesForStaticMembers(
         var2,
         this.getStaticFunctionsFromJavaSuperClasses(var2, this.getOwnerDescriptor()),
         var1,
         this.getOwnerDescriptor(),
         this.getC().getComponents().getErrorReporter(),
         this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
      );
      Intrinsics.checkNotNullExpressionValue(
         var3,
         "resolveOverridesForStaticMembers(\n            name,\n            functionsFromSupertypes,\n            result,\n            ownerDescriptor,\n            c.components.errorReporter,\n            c.components.kotlinTypeChecker.overridingUtil\n        )"
      );
      var1.addAll(var3);
      if (this.jClass.isEnum()) {
         if (Intrinsics.areEqual(var2, StandardNames.ENUM_VALUE_OF)) {
            SimpleFunctionDescriptor var4 = DescriptorFactory.createEnumValueOfMethod(this.getOwnerDescriptor());
            Intrinsics.checkNotNullExpressionValue(var4, "createEnumValueOfMethod(ownerDescriptor)");
            var1.add(var4);
         } else if (Intrinsics.areEqual(var2, StandardNames.ENUM_VALUES)) {
            SimpleFunctionDescriptor var5 = DescriptorFactory.createEnumValuesMethod(this.getOwnerDescriptor());
            Intrinsics.checkNotNullExpressionValue(var5, "createEnumValuesMethod(ownerDescriptor)");
            var1.add(var5);
         }
      }
   }

   @Override
   protected void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "result");
      Set var3 = this.flatMapJavaStaticSupertypesScopes(
         this.getOwnerDescriptor(), new LinkedHashSet(), (Function1)(new Function1<MemberScope, Collection<? extends PropertyDescriptor>>(var1) {
            final Name $name;

            {
               this.$name = var1;
            }

            public final Collection<? extends PropertyDescriptor> invoke(MemberScope var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               return var1.getContributedVariables(this.$name, NoLookupLocation.WHEN_GET_SUPER_MEMBERS);
            }
         })
      );
      if (var2.isEmpty() ^ true) {
         Collection var9 = DescriptorResolverUtils.resolveOverridesForStaticMembers(
            var1,
            var3,
            var2,
            this.getOwnerDescriptor(),
            this.getC().getComponents().getErrorReporter(),
            this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
         );
         Intrinsics.checkNotNullExpressionValue(
            var9,
            "resolveOverridesForStaticMembers(\n                    name,\n                    propertiesFromSupertypes,\n                    result,\n                    ownerDescriptor,\n                    c.components.errorReporter,\n                    c.components.kotlinTypeChecker.overridingUtil\n                )"
         );
         var2.addAll(var9);
      } else {
         Iterable var10 = var3;
         Map var5 = new LinkedHashMap();

         for (Object var7 : var10) {
            PropertyDescriptor var8 = this.getRealOriginal((PropertyDescriptor)var7);
            Object var4 = var5.get(var8);
            var3 = (Set)var4;
            if (var4 == null) {
               var3 = new ArrayList();
               var5.put(var8, var3);
            }

            ((List)var3).add(var7);
         }

         Collection var12 = new ArrayList();
         Iterator var14 = var5.entrySet().iterator();

         while (var14.hasNext()) {
            Collection var13 = DescriptorResolverUtils.resolveOverridesForStaticMembers(
               var1,
               (Collection)((Entry)var14.next()).getValue(),
               var2,
               this.getOwnerDescriptor(),
               this.getC().getComponents().getErrorReporter(),
               this.getC().getComponents().getKotlinTypeChecker().getOverridingUtil()
            );
            Intrinsics.checkNotNullExpressionValue(
               var13,
               "resolveOverridesForStaticMembers(\n                    name, it.value, result, ownerDescriptor, c.components.errorReporter,\n                    c.components.kotlinTypeChecker.overridingUtil\n                )"
            );
            CollectionsKt.addAll(var12, var13);
         }

         var2.addAll((List)var12);
      }
   }

   @Override
   protected Set<Name> computePropertyNames(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Set var3 = CollectionsKt.toMutableSet(this.getDeclaredMemberIndex().invoke().getFieldNames());
      this.flatMapJavaStaticSupertypesScopes(this.getOwnerDescriptor(), var3, <unrepresentable>.INSTANCE);
      return var3;
   }

   @Override
   public ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      return null;
   }

   protected LazyJavaClassDescriptor getOwnerDescriptor() {
      return this.ownerDescriptor;
   }
}

package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;")
      )
   };
   private final NotNullLazyValue allDescriptors$delegate;
   private final ClassDescriptor containingClass;

   public GivenFunctionsMemberScope(StorageManager var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super();
      this.containingClass = var2;
      this.allDescriptors$delegate = var1.createLazyValue((Function0)(new Function0<List<? extends DeclarationDescriptor>>(this) {
         final GivenFunctionsMemberScope this$0;

         {
            this.this$0 = var1;
         }

         public final List<DeclarationDescriptor> invoke() {
            List var1 = this.this$0.computeDeclaredFunctions();
            return CollectionsKt.plus(var1, this.this$0.createFakeOverrides(var1));
         }
      }));
   }

   private final List<DeclarationDescriptor> createFakeOverrides(List<? extends FunctionDescriptor> var1) {
      ArrayList var5 = new ArrayList(3);
      Collection var3 = this.containingClass.getTypeConstructor().getSupertypes();
      Intrinsics.checkNotNullExpressionValue(var3, "containingClass.typeConstructor.supertypes");
      Iterable var4 = var3;
      var3 = new ArrayList();
      Iterator var23 = var4.iterator();

      while (var23.hasNext()) {
         CollectionsKt.addAll(
            var3, ResolutionScope.DefaultImpls.getContributedDescriptors$default(((KotlinType)var23.next()).getMemberScope(), null, null, 3, null)
         );
      }

      var4 = (List)var3;
      var3 = new ArrayList();

      for (Object var25 : var4) {
         if (var25 instanceof CallableMemberDescriptor) {
            var3.add(var25);
         }
      }

      Iterable var14 = (List)var3;
      Map var29 = new LinkedHashMap();

      for (Object var7 : var14) {
         Name var9 = ((CallableMemberDescriptor)var7).getName();
         Object var26 = var29.get(var9);
         var3 = (Collection)var26;
         if (var26 == null) {
            var3 = new ArrayList();
            var29.put(var9, var3);
         }

         ((List)var3).add(var7);
      }

      for (Entry var16 : var29.entrySet()) {
         Name var30 = (Name)var16.getKey();
         Iterable var17 = (List)var16.getValue();
         Map var32 = new LinkedHashMap();

         for (Object var11 : var17) {
            Boolean var10 = (CallableMemberDescriptor)var11 instanceof FunctionDescriptor;
            Object var27 = var32.get(var10);
            var3 = (Collection)var27;
            if (var27 == null) {
               var3 = new ArrayList();
               var32.put(var10, var3);
            }

            ((List)var3).add(var11);
         }

         for (Entry var19 : var32.entrySet()) {
            boolean var2 = (Boolean)var19.getKey();
            List var20 = (List)var19.getValue();
            OverridingUtil var33 = OverridingUtil.DEFAULT;
            Collection var35 = var20;
            List var22;
            if (!var2) {
               var22 = CollectionsKt.emptyList();
            } else {
               Iterable var36 = var1;
               var3 = new ArrayList();

               for (Object var38 : var36) {
                  if (Intrinsics.areEqual(((FunctionDescriptor)var38).getName(), var30)) {
                     var3.add(var38);
                  }
               }

               var22 = (List)var3;
            }

            var33.generateOverridesInFunctionGroup(var30, var35, var22, this.containingClass, new NonReportingOverrideStrategy(var5, this) {
               final ArrayList<DeclarationDescriptor> $result;
               final GivenFunctionsMemberScope this$0;

               {
                  this.$result = var1;
                  this.this$0 = var2;
               }

               @Override
               public void addFakeOverride(CallableMemberDescriptor var1) {
                  Intrinsics.checkNotNullParameter(var1, "fakeOverride");
                  OverridingUtil.resolveUnknownVisibilityForMember(var1, null);
                  this.$result.add(var1);
               }

               @Override
               protected void conflict(CallableMemberDescriptor var1, CallableMemberDescriptor var2) {
                  Intrinsics.checkNotNullParameter(var1, "fromSuper");
                  Intrinsics.checkNotNullParameter(var2, "fromCurrent");
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Conflict in scope of ");
                  var3.append(this.this$0.getContainingClass());
                  var3.append(": ");
                  var3.append(var1);
                  var3.append(" vs ");
                  var3.append(var2);
                  throw (Throwable)(new IllegalStateException(var3.toString().toString()));
               }
            });
         }
      }

      return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.compact(var5);
   }

   private final List<DeclarationDescriptor> getAllDescriptors() {
      return StorageKt.getValue(this.allDescriptors$delegate, this, $$delegatedProperties[0]);
   }

   protected abstract List<FunctionDescriptor> computeDeclaredFunctions();

   protected final ClassDescriptor getContainingClass() {
      return this.containingClass;
   }

   @Override
   public Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "kindFilter");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return !var1.acceptsKinds(DescriptorKindFilter.CALLABLES.getKindMask()) ? CollectionsKt.emptyList() : this.getAllDescriptors();
   }

   @Override
   public Collection<SimpleFunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      Iterable var3 = this.getAllDescriptors();
      Collection var5 = new SmartList();

      for (var3 : var3) {
         if (var3 instanceof SimpleFunctionDescriptor && Intrinsics.areEqual(((SimpleFunctionDescriptor)var3).getName(), var1)) {
            var5.add(var3);
         }
      }

      return var5;
   }

   @Override
   public Collection<PropertyDescriptor> getContributedVariables(Name var1, LookupLocation var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "location");
      Iterable var3 = this.getAllDescriptors();
      Collection var5 = new SmartList();

      for (var3 : var3) {
         if (var3 instanceof PropertyDescriptor && Intrinsics.areEqual(((PropertyDescriptor)var3).getName(), var1)) {
            var5.add(var3);
         }
      }

      return var5;
   }
}

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.checker.Ref;

public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor {
   private final KotlinBuiltIns builtIns;
   private final Map<ModuleCapability<?>, Object> capabilities;
   private ModuleDependencies dependencies;
   private boolean isValid;
   private PackageFragmentProvider packageFragmentProviderForModuleContent;
   private final Lazy packageFragmentProviderForWholeModuleWithDependencies$delegate;
   private final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> packages;
   private final TargetPlatform platform;
   private final Name stableName;
   private final StorageManager storageManager;

   public ModuleDescriptorImpl(Name var1, StorageManager var2, KotlinBuiltIns var3, TargetPlatform var4) {
      Intrinsics.checkNotNullParameter(var1, "moduleName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      this(var1, var2, var3, var4, null, null, 48, null);
   }

   public ModuleDescriptorImpl(
      Name var1, StorageManager var2, KotlinBuiltIns var3, TargetPlatform var4, Map<ModuleCapability<?>, ? extends Object> var5, Name var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "moduleName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "builtIns");
      Intrinsics.checkNotNullParameter(var5, "capabilities");
      super(Annotations.Companion.getEMPTY(), var1);
      this.storageManager = var2;
      this.builtIns = var3;
      this.platform = var4;
      this.stableName = var6;
      if (var1.isSpecial()) {
         Map var7 = MapsKt.toMutableMap(var5);
         this.capabilities = var7;
         var7.put(KotlinTypeRefinerKt.getREFINER_CAPABILITY(), new Ref(null));
         this.isValid = true;
         this.packages = var2.createMemoizedFunction(
            (Function1<? super FqName, ? extends PackageViewDescriptor>)(new Function1<FqName, PackageViewDescriptor>(this) {
               final ModuleDescriptorImpl this$0;

               {
                  this.this$0 = var1;
               }

               public final PackageViewDescriptor invoke(FqName var1) {
                  Intrinsics.checkNotNullParameter(var1, "fqName");
                  ModuleDescriptorImpl var2 = this.this$0;
                  return new LazyPackageViewDescriptorImpl(var2, var1, var2.storageManager);
               }
            })
         );
         this.packageFragmentProviderForWholeModuleWithDependencies$delegate = LazyKt.lazy((Function0)(new Function0<CompositePackageFragmentProvider>(this) {
            final ModuleDescriptorImpl this$0;

            {
               this.this$0 = var1;
            }

            public final CompositePackageFragmentProvider invoke() {
               ModuleDependencies var2 = this.this$0.dependencies;
               ModuleDescriptorImpl var1 = this.this$0;
               if (var2 == null) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("Dependencies of module ");
                  var9.append(var1.getId());
                  var9.append(" were not set before querying module content");
                  throw new AssertionError(var9.toString());
               } else {
                  List var4 = var2.getAllDependencies();
                  var4.contains(this.this$0);
                  Iterable var7 = var4;
                  Iterator var5 = var7.iterator();

                  while (var5.hasNext()) {
                     ((ModuleDescriptorImpl)var5.next()).isInitialized();
                  }

                  Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));
                  Iterator var3 = var7.iterator();

                  while (var3.hasNext()) {
                     PackageFragmentProvider var8 = ((ModuleDescriptorImpl)var3.next()).packageFragmentProviderForModuleContent;
                     Intrinsics.checkNotNull(var8);
                     var6.add(var8);
                  }

                  return new CompositePackageFragmentProvider((List<? extends PackageFragmentProvider>)var6);
               }
            }
         }));
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Module name must be special: ", var1));
      }
   }

   private final String getId() {
      String var1 = this.getName().toString();
      Intrinsics.checkNotNullExpressionValue(var1, "name.toString()");
      return var1;
   }

   private final CompositePackageFragmentProvider getPackageFragmentProviderForWholeModuleWithDependencies() {
      return (CompositePackageFragmentProvider)this.packageFragmentProviderForWholeModuleWithDependencies$delegate.getValue();
   }

   private final boolean isInitialized() {
      boolean var1;
      if (this.packageFragmentProviderForModuleContent != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return ModuleDescriptor.DefaultImpls.accept(this, var1, var2);
   }

   public void assertValid() {
      if (!this.isValid()) {
         throw new InvalidModuleException(Intrinsics.stringPlus("Accessing invalid module descriptor ", this));
      }
   }

   @Override
   public KotlinBuiltIns getBuiltIns() {
      return this.builtIns;
   }

   @Override
   public <T> T getCapability(ModuleCapability<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "capability");
      return (T)this.capabilities.get(var1);
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      return ModuleDescriptor.DefaultImpls.getContainingDeclaration(this);
   }

   @Override
   public List<ModuleDescriptor> getExpectedByModules() {
      ModuleDependencies var1 = this.dependencies;
      if (var1 != null) {
         return var1.getDirectExpectedByDependencies();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Dependencies of module ");
         var2.append(this.getId());
         var2.append(" were not set");
         throw new AssertionError(var2.toString());
      }
   }

   @Override
   public PackageViewDescriptor getPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      this.assertValid();
      return this.packages.invoke(var1);
   }

   public final PackageFragmentProvider getPackageFragmentProvider() {
      this.assertValid();
      return this.getPackageFragmentProviderForWholeModuleWithDependencies();
   }

   @Override
   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      this.assertValid();
      return this.getPackageFragmentProvider().getSubPackagesOf(var1, var2);
   }

   public final void initialize(PackageFragmentProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "providerForModuleContent");
      this.isInitialized();
      this.packageFragmentProviderForModuleContent = var1;
   }

   public boolean isValid() {
      return this.isValid;
   }

   public final void setDependencies(List<ModuleDescriptorImpl> var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      this.setDependencies(var1, SetsKt.emptySet());
   }

   public final void setDependencies(List<ModuleDescriptorImpl> var1, Set<ModuleDescriptorImpl> var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      Intrinsics.checkNotNullParameter(var2, "friends");
      this.setDependencies(new ModuleDependenciesImpl(var1, var2, CollectionsKt.emptyList(), SetsKt.emptySet()));
   }

   public final void setDependencies(ModuleDependencies var1) {
      Intrinsics.checkNotNullParameter(var1, "dependencies");
      this.dependencies = var1;
   }

   public final void setDependencies(ModuleDescriptorImpl... var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptors");
      this.setDependencies(ArraysKt.toList(var1));
   }

   @Override
   public boolean shouldSeeInternalsOf(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "targetModule");
      if (Intrinsics.areEqual(this, var1)) {
         return true;
      } else {
         ModuleDependencies var2 = this.dependencies;
         Intrinsics.checkNotNull(var2);
         if (CollectionsKt.contains(var2.getModulesWhoseInternalsAreVisible(), var1)) {
            return true;
         } else {
            return this.getExpectedByModules().contains(var1) ? true : var1.getExpectedByModules().contains(this);
         }
      }
   }
}

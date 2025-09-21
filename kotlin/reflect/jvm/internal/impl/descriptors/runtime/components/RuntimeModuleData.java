package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.CompositePackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.SingleModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class RuntimeModuleData {
   public static final RuntimeModuleData.Companion Companion = new RuntimeModuleData.Companion(null);
   private final DeserializationComponents deserialization;
   private final PackagePartScopeCache packagePartScopeCache;

   private RuntimeModuleData(DeserializationComponents var1, PackagePartScopeCache var2) {
      this.deserialization = var1;
      this.packagePartScopeCache = var2;
   }

   public final DeserializationComponents getDeserialization() {
      return this.deserialization;
   }

   public final ModuleDescriptor getModule() {
      return this.deserialization.getModuleDescriptor();
   }

   public final PackagePartScopeCache getPackagePartScopeCache() {
      return this.packagePartScopeCache;
   }

   public static final class Companion {
      private Companion() {
      }

      public final RuntimeModuleData create(ClassLoader var1) {
         Intrinsics.checkNotNullParameter(var1, "classLoader");
         StorageManager var2 = new LockBasedStorageManager("RuntimeModuleData");
         JvmBuiltIns var3 = new JvmBuiltIns(var2, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
         StringBuilder var4 = new StringBuilder();
         var4.append("<runtime module for ");
         var4.append(var1);
         var4.append('>');
         Name var14 = Name.special(var4.toString());
         Intrinsics.checkNotNullExpressionValue(var14, "special(\"<runtime module for $classLoader>\")");
         ModuleDescriptorImpl var5 = new ModuleDescriptorImpl(var14, var2, var3, null, null, null, 56, null);
         var3.setBuiltInsModule(var5);
         ModuleDescriptor var7 = var5;
         var3.initialize(var7, true);
         ReflectKotlinClassFinder var15 = new ReflectKotlinClassFinder(var1);
         DeserializedDescriptorResolver var6 = new DeserializedDescriptorResolver();
         SingleModuleClassResolver var9 = new SingleModuleClassResolver();
         NotFoundClasses var8 = new NotFoundClasses(var2, var7);
         KotlinClassFinder var11 = var15;
         LazyJavaPackageFragmentProvider var10 = RuntimeModuleDataKt.makeLazyJavaPackageFragmentFromClassLoaderProvider$default(
            var1, var7, var2, var8, var11, var6, var9, null, 128, null
         );
         DeserializationComponentsForJava var12 = RuntimeModuleDataKt.makeDeserializationComponentsForJava(var7, var2, var8, var10, var11, var6);
         var6.setComponents(var12);
         JavaResolverCache var18 = JavaResolverCache.EMPTY;
         Intrinsics.checkNotNullExpressionValue(var18, "EMPTY");
         JavaDescriptorResolver var17 = new JavaDescriptorResolver(var10, var18);
         var9.setResolver(var17);
         ClassLoader var16 = Unit.class.getClassLoader();
         Intrinsics.checkNotNullExpressionValue(var16, "stdlibClassLoader");
         JvmBuiltInsPackageFragmentProvider var13 = new JvmBuiltInsPackageFragmentProvider(
            var2,
            new ReflectKotlinClassFinder(var16),
            var7,
            var8,
            var3.getCustomizer(),
            var3.getCustomizer(),
            DeserializationConfiguration.Default.INSTANCE,
            NewKotlinTypeChecker.Companion.getDefault(),
            new SamConversionResolverImpl(var2, CollectionsKt.emptyList())
         );
         var5.setDependencies(var5);
         var5.initialize(
            new CompositePackageFragmentProvider(CollectionsKt.listOf(new PackageFragmentProviderOptimized[]{var17.getPackageFragmentProvider(), var13}))
         );
         return new RuntimeModuleData(var12.getComponents(), new PackagePartScopeCache(var6, var15), null);
      }
   }
}

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public interface BuiltInsLoader {
   BuiltInsLoader.Companion Companion = BuiltInsLoader.Companion.$$INSTANCE;

   PackageFragmentProvider createPackageFragmentProvider(
      StorageManager var1,
      ModuleDescriptor var2,
      Iterable<? extends ClassDescriptorFactory> var3,
      PlatformDependentDeclarationFilter var4,
      AdditionalClassPartsProvider var5,
      boolean var6
   );

   public static final class Companion {
      static final BuiltInsLoader.Companion $$INSTANCE = new BuiltInsLoader.Companion();
      static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(
               Reflection.getOrCreateKotlinClass(BuiltInsLoader.Companion.class), "Instance", "getInstance()Lorg/jetbrains/kotlin/builtins/BuiltInsLoader;"
            )
         )
      };
      private static final Lazy<BuiltInsLoader> Instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, <unrepresentable>.INSTANCE);

      private Companion() {
      }

      public final BuiltInsLoader getInstance() {
         return Instance$delegate.getValue();
      }
   }
}

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class DeserializationComponentsForJava {
   private final DeserializationComponents components;

   public DeserializationComponentsForJava(
      StorageManager var1,
      ModuleDescriptor var2,
      DeserializationConfiguration var3,
      JavaClassDataFinder var4,
      BinaryClassAnnotationAndConstantLoaderImpl var5,
      LazyJavaPackageFragmentProvider var6,
      NotFoundClasses var7,
      ErrorReporter var8,
      LookupTracker var9,
      ContractDeserializer var10,
      NewKotlinTypeChecker var11
   ) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var3, "configuration");
      Intrinsics.checkNotNullParameter(var4, "classDataFinder");
      Intrinsics.checkNotNullParameter(var5, "annotationAndConstantLoader");
      Intrinsics.checkNotNullParameter(var6, "packageFragmentProvider");
      Intrinsics.checkNotNullParameter(var7, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var8, "errorReporter");
      Intrinsics.checkNotNullParameter(var9, "lookupTracker");
      Intrinsics.checkNotNullParameter(var10, "contractDeserializer");
      Intrinsics.checkNotNullParameter(var11, "kotlinTypeChecker");
      super();
      KotlinBuiltIns var13 = var2.getBuiltIns();
      boolean var12 = var13 instanceof JvmBuiltIns;
      Object var14 = null;
      JvmBuiltIns var26;
      if (var12) {
         var26 = (JvmBuiltIns)var13;
      } else {
         var26 = null;
      }

      ClassDataFinder var15 = var4;
      AnnotationAndConstantLoader var16 = var5;
      PackageFragmentProvider var18 = var6;
      LocalClassifierTypeSettings var25 = LocalClassifierTypeSettings.Default.INSTANCE;
      FlexibleTypeDeserializer var17 = JavaFlexibleTypeDeserializer.INSTANCE;
      Iterable var19 = CollectionsKt.emptyList();
      JvmBuiltInsCustomizer var20;
      if (var26 == null) {
         var20 = null;
      } else {
         var20 = var26.getCustomizer();
      }

      Object var23 = var20;
      if (var20 == null) {
         var23 = AdditionalClassPartsProvider.None.INSTANCE;
      }

      var23 = (AdditionalClassPartsProvider)var23;
      JvmBuiltInsCustomizer var21;
      if (var26 == null) {
         var21 = (JvmBuiltInsCustomizer)var14;
      } else {
         var21 = var26.getCustomizer();
      }

      PlatformDependentDeclarationFilter var22;
      if (var21 == null) {
         var22 = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
      } else {
         var22 = var21;
      }

      this.components = new DeserializationComponents(
         var1,
         var2,
         var3,
         var15,
         var16,
         var18,
         var25,
         var8,
         var9,
         var17,
         var19,
         var7,
         var10,
         (AdditionalClassPartsProvider)var23,
         var22,
         JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY(),
         var11,
         new SamConversionResolverImpl(var1, CollectionsKt.emptyList()),
         null,
         262144,
         null
      );
   }

   public final DeserializationComponents getComponents() {
      return this.components;
   }
}

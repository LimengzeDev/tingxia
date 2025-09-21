package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JavaClassDataFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.utils.JavaTypeEnhancementState;

public final class RuntimeModuleDataKt {
   public static final DeserializationComponentsForJava makeDeserializationComponentsForJava(
      ModuleDescriptor var0,
      StorageManager var1,
      NotFoundClasses var2,
      LazyJavaPackageFragmentProvider var3,
      KotlinClassFinder var4,
      DeserializedDescriptorResolver var5
   ) {
      Intrinsics.checkNotNullParameter(var0, "module");
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "lazyJavaPackageFragmentProvider");
      Intrinsics.checkNotNullParameter(var4, "reflectKotlinClassFinder");
      Intrinsics.checkNotNullParameter(var5, "deserializedDescriptorResolver");
      JavaClassDataFinder var7 = new JavaClassDataFinder(var4, var5);
      BinaryClassAnnotationAndConstantLoaderImpl var6 = new BinaryClassAnnotationAndConstantLoaderImpl(var0, var2, var1, var4);
      return new DeserializationComponentsForJava(
         var1,
         var0,
         DeserializationConfiguration.Default.INSTANCE,
         var7,
         var6,
         var3,
         var2,
         RuntimeErrorReporter.INSTANCE,
         LookupTracker.DO_NOTHING.INSTANCE,
         ContractDeserializer.Companion.getDEFAULT(),
         NewKotlinTypeChecker.Companion.getDefault()
      );
   }

   public static final LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentFromClassLoaderProvider(
      ClassLoader var0,
      ModuleDescriptor var1,
      StorageManager var2,
      NotFoundClasses var3,
      KotlinClassFinder var4,
      DeserializedDescriptorResolver var5,
      ModuleClassResolver var6,
      PackagePartProvider var7
   ) {
      Intrinsics.checkNotNullParameter(var0, "classLoader");
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var4, "reflectKotlinClassFinder");
      Intrinsics.checkNotNullParameter(var5, "deserializedDescriptorResolver");
      Intrinsics.checkNotNullParameter(var6, "singleModuleClassResolver");
      Intrinsics.checkNotNullParameter(var7, "packagePartProvider");
      AnnotationTypeQualifierResolver var9 = new AnnotationTypeQualifierResolver(var2, JavaTypeEnhancementState.DISABLED_JSR_305);
      JavaTypeEnhancementState var8 = JavaTypeEnhancementState.DISABLED_JSR_305;
      JavaClassFinder var13 = new ReflectJavaClassFinder(var0);
      SignaturePropagator var11 = SignaturePropagator.DO_NOTHING;
      Intrinsics.checkNotNullExpressionValue(var11, "DO_NOTHING");
      ErrorReporter var10 = RuntimeErrorReporter.INSTANCE;
      JavaResolverCache var12 = JavaResolverCache.EMPTY;
      Intrinsics.checkNotNullExpressionValue(var12, "EMPTY");
      return new LazyJavaPackageFragmentProvider(
         new JavaResolverComponents(
            var2,
            var13,
            var4,
            var5,
            var11,
            var10,
            var12,
            JavaPropertyInitializerEvaluator.DoNothing.INSTANCE,
            new SamConversionResolverImpl(var2, CollectionsKt.emptyList()),
            RuntimeSourceElementFactory.INSTANCE,
            var6,
            var7,
            SupertypeLoopChecker.EMPTY.INSTANCE,
            LookupTracker.DO_NOTHING.INSTANCE,
            var1,
            new ReflectionTypes(var1, var3),
            var9,
            new SignatureEnhancement(var9, JavaTypeEnhancementState.DISABLED_JSR_305, new JavaTypeEnhancement(JavaResolverSettings.Default.INSTANCE)),
            JavaClassesTracker.Default.INSTANCE,
            JavaResolverSettings.Default.INSTANCE,
            NewKotlinTypeChecker.Companion.getDefault(),
            var8
         )
      );
   }
}

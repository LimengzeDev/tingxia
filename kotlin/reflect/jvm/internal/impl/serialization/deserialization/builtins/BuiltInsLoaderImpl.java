package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class BuiltInsLoaderImpl implements BuiltInsLoader {
   private final BuiltInsResourceLoader resourceLoader = new BuiltInsResourceLoader();

   public final PackageFragmentProvider createBuiltInPackageFragmentProvider(
      StorageManager var1,
      ModuleDescriptor var2,
      Set<FqName> var3,
      Iterable<? extends ClassDescriptorFactory> var4,
      PlatformDependentDeclarationFilter var5,
      AdditionalClassPartsProvider var6,
      boolean var7,
      Function1<? super String, ? extends InputStream> var8
   ) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      Intrinsics.checkNotNullParameter(var3, "packageFqNames");
      Intrinsics.checkNotNullParameter(var4, "classDescriptorFactories");
      Intrinsics.checkNotNullParameter(var5, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var6, "additionalClassPartsProvider");
      Intrinsics.checkNotNullParameter(var8, "loadResource");
      Iterable var9 = var3;
      Collection var17 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));

      for (FqName var10 : var9) {
         String var21 = BuiltInSerializerProtocol.INSTANCE.getBuiltInsFilePath(var10);
         InputStream var12 = (InputStream)var8.invoke(var21);
         if (var12 == null) {
            throw new IllegalStateException(Intrinsics.stringPlus("Resource not found in classpath: ", var21));
         }

         var17.add(BuiltInsPackageFragmentImpl.Companion.create(var10, var1, var2, var12, var7));
      }

      List var20 = (List)var17;
      PackageFragmentProviderImpl var18 = new PackageFragmentProviderImpl(var20);
      NotFoundClasses var22 = new NotFoundClasses(var1, var2);
      DeserializationConfiguration var23 = DeserializationConfiguration.Default.INSTANCE;
      PackageFragmentProvider var19 = var18;
      ClassDataFinder var13 = new DeserializedClassDataFinder(var19);
      AnnotationAndConstantLoader var24 = new AnnotationAndConstantLoaderImpl(var2, var22, BuiltInSerializerProtocol.INSTANCE);
      LocalClassifierTypeSettings var25 = LocalClassifierTypeSettings.Default.INSTANCE;
      ErrorReporter var14 = ErrorReporter.DO_NOTHING;
      Intrinsics.checkNotNullExpressionValue(var14, "DO_NOTHING");
      DeserializationComponents var15 = new DeserializationComponents(
         var1,
         var2,
         var23,
         var13,
         var24,
         var19,
         var25,
         var14,
         LookupTracker.DO_NOTHING.INSTANCE,
         FlexibleTypeDeserializer.ThrowException.INSTANCE,
         var4,
         var22,
         ContractDeserializer.Companion.getDEFAULT(),
         var6,
         var5,
         BuiltInSerializerProtocol.INSTANCE.getExtensionRegistry(),
         null,
         new SamConversionResolverImpl(var1, CollectionsKt.emptyList()),
         null,
         327680,
         null
      );
      Iterator var16 = var20.iterator();

      while (var16.hasNext()) {
         ((BuiltInsPackageFragmentImpl)var16.next()).initialize(var15);
      }

      return var19;
   }

   @Override
   public PackageFragmentProvider createPackageFragmentProvider(
      StorageManager var1,
      ModuleDescriptor var2,
      Iterable<? extends ClassDescriptorFactory> var3,
      PlatformDependentDeclarationFilter var4,
      AdditionalClassPartsProvider var5,
      boolean var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "builtInsModule");
      Intrinsics.checkNotNullParameter(var3, "classDescriptorFactories");
      Intrinsics.checkNotNullParameter(var4, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var5, "additionalClassPartsProvider");
      return this.createBuiltInPackageFragmentProvider(
         var1,
         var2,
         StandardNames.BUILT_INS_PACKAGE_FQ_NAMES,
         var3,
         var4,
         var5,
         var6,
         (Function1<? super String, ? extends InputStream>)(new Function1<String, InputStream>(this.resourceLoader) {
            @Override
            public final String getName() {
               return "loadResource";
            }

            @Override
            public final KDeclarationContainer getOwner() {
               return Reflection.getOrCreateKotlinClass(BuiltInsResourceLoader.class);
            }

            @Override
            public final String getSignature() {
               return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
            }

            public final InputStream invoke(String var1) {
               Intrinsics.checkNotNullParameter(var1, "p0");
               return ((BuiltInsResourceLoader)this.receiver).loadResource(var1);
            }
         })
      );
   }
}

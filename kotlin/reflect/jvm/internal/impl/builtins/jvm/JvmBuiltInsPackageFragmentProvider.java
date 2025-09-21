package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.InputStream;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInSerializerProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class JvmBuiltInsPackageFragmentProvider extends AbstractDeserializedPackageFragmentProvider {
   public static final JvmBuiltInsPackageFragmentProvider.Companion Companion = new JvmBuiltInsPackageFragmentProvider.Companion(null);

   public JvmBuiltInsPackageFragmentProvider(
      StorageManager var1,
      KotlinClassFinder var2,
      ModuleDescriptor var3,
      NotFoundClasses var4,
      AdditionalClassPartsProvider var5,
      PlatformDependentDeclarationFilter var6,
      DeserializationConfiguration var7,
      NewKotlinTypeChecker var8,
      SamConversionResolver var9
   ) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "finder");
      Intrinsics.checkNotNullParameter(var3, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var4, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var5, "additionalClassPartsProvider");
      Intrinsics.checkNotNullParameter(var6, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var7, "deserializationConfiguration");
      Intrinsics.checkNotNullParameter(var8, "kotlinTypeChecker");
      Intrinsics.checkNotNullParameter(var9, "samConversionResolver");
      super(var1, var2, var3);
      PackageFragmentProvider var10 = this;
      ClassDataFinder var11 = new DeserializedClassDataFinder(var10);
      AnnotationAndConstantLoader var14 = new AnnotationAndConstantLoaderImpl(var3, var4, BuiltInSerializerProtocol.INSTANCE);
      LocalClassifierTypeSettings var13 = LocalClassifierTypeSettings.Default.INSTANCE;
      ErrorReporter var12 = ErrorReporter.DO_NOTHING;
      Intrinsics.checkNotNullExpressionValue(var12, "DO_NOTHING");
      this.setComponents(
         new DeserializationComponents(
            var1,
            var3,
            var7,
            var11,
            var14,
            var10,
            var13,
            var12,
            LookupTracker.DO_NOTHING.INSTANCE,
            FlexibleTypeDeserializer.ThrowException.INSTANCE,
            CollectionsKt.listOf(
               new ClassDescriptorFactory[]{
                  new BuiltInFictitiousFunctionClassFactory(var1, var3), new JvmBuiltInClassDescriptorFactory(var1, var3, null, 4, null)
               }
            ),
            var4,
            ContractDeserializer.Companion.getDEFAULT(),
            var5,
            var6,
            BuiltInSerializerProtocol.INSTANCE.getExtensionRegistry(),
            var8,
            var9,
            null,
            262144,
            null
         )
      );
   }

   @Override
   protected DeserializedPackageFragment findPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      InputStream var2 = this.getFinder().findBuiltInsData(var1);
      BuiltInsPackageFragmentImpl var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = BuiltInsPackageFragmentImpl.Companion.create(var1, this.getStorageManager(), this.getModuleDescriptor(), var2, false);
      }

      return var3;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}

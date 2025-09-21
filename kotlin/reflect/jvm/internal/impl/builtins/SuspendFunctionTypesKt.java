package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class SuspendFunctionTypesKt {
   private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL;
   private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE;

   static {
      ModuleDescriptor var0 = ErrorUtils.getErrorModule();
      Intrinsics.checkNotNullExpressionValue(var0, "getErrorModule()");
      MutableClassDescriptor var1 = new MutableClassDescriptor(
         new EmptyPackageFragmentDescriptor(var0, StandardNames.COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL),
         ClassKind.INTERFACE,
         false,
         false,
         StandardNames.CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL.shortName(),
         SourceElement.NO_SOURCE,
         LockBasedStorageManager.NO_LOCKS
      );
      var1.setModality(Modality.ABSTRACT);
      var1.setVisibility(DescriptorVisibilities.PUBLIC);
      var1.setTypeParameterDescriptors(
         CollectionsKt.listOf(
            TypeParameterDescriptorImpl.createWithDefaultBound(
               var1, Annotations.Companion.getEMPTY(), false, Variance.IN_VARIANCE, Name.identifier("T"), 0, LockBasedStorageManager.NO_LOCKS
            )
         )
      );
      var1.createTypeConstructor();
      FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL = var1;
      var0 = ErrorUtils.getErrorModule();
      Intrinsics.checkNotNullExpressionValue(var0, "getErrorModule()");
      MutableClassDescriptor var3 = new MutableClassDescriptor(
         new EmptyPackageFragmentDescriptor(var0, StandardNames.COROUTINES_PACKAGE_FQ_NAME_RELEASE),
         ClassKind.INTERFACE,
         false,
         false,
         StandardNames.CONTINUATION_INTERFACE_FQ_NAME_RELEASE.shortName(),
         SourceElement.NO_SOURCE,
         LockBasedStorageManager.NO_LOCKS
      );
      var3.setModality(Modality.ABSTRACT);
      var3.setVisibility(DescriptorVisibilities.PUBLIC);
      var3.setTypeParameterDescriptors(
         CollectionsKt.listOf(
            TypeParameterDescriptorImpl.createWithDefaultBound(
               var3, Annotations.Companion.getEMPTY(), false, Variance.IN_VARIANCE, Name.identifier("T"), 0, LockBasedStorageManager.NO_LOCKS
            )
         )
      );
      var3.createTypeConstructor();
      FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE = var3;
   }

   public static final boolean isContinuation(FqName var0, boolean var1) {
      if (var1) {
         var1 = Intrinsics.areEqual(var0, StandardNames.CONTINUATION_INTERFACE_FQ_NAME_RELEASE);
      } else {
         var1 = Intrinsics.areEqual(var0, StandardNames.CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL);
      }

      return var1;
   }

   public static final SimpleType transformSuspendFunctionToRuntimeFunctionType(KotlinType var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "suspendFunType");
      FunctionTypesKt.isSuspendFunctionType(var0);
      KotlinBuiltIns var5 = TypeUtilsKt.getBuiltIns(var0);
      Annotations var3 = var0.getAnnotations();
      KotlinType var4 = FunctionTypesKt.getReceiverTypeFromFunctionType(var0);
      Iterable var6 = FunctionTypesKt.getValueParameterTypesFromFunctionType(var0);
      Collection var2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10));
      Iterator var11 = var6.iterator();

      while (var11.hasNext()) {
         var2.add(((TypeProjection)var11.next()).getType());
      }

      Collection var12 = (List)var2;
      KotlinTypeFactory var8 = KotlinTypeFactory.INSTANCE;
      Annotations var7 = Annotations.Companion.getEMPTY();
      TypeConstructor var9;
      if (var1) {
         var9 = FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE.getTypeConstructor();
      } else {
         var9 = FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL.getTypeConstructor();
      }

      Intrinsics.checkNotNullExpressionValue(
         var9,
         "if (isReleaseCoroutines) FAKE_CONTINUATION_CLASS_DESCRIPTOR_RELEASE.typeConstructor\n                    else FAKE_CONTINUATION_CLASS_DESCRIPTOR_EXPERIMENTAL.typeConstructor"
      );
      List var13 = CollectionsKt.plus(
         var12,
         KotlinTypeFactory.simpleType$default(
            var7, var9, CollectionsKt.listOf(TypeUtilsKt.asTypeProjection(FunctionTypesKt.getReturnTypeFromFunctionType(var0))), false, null, 16, null
         )
      );
      SimpleType var10 = TypeUtilsKt.getBuiltIns(var0).getNullableAnyType();
      Intrinsics.checkNotNullExpressionValue(var10, "suspendFunType.builtIns.nullableAnyType");
      return FunctionTypesKt.createFunctionType$default(var5, var3, var4, var13, null, var10, false, 64, null).makeNullableAsSpecified(var0.isMarkedNullable());
   }
}

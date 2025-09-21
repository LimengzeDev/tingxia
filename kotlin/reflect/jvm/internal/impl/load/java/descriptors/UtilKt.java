package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class UtilKt {
   public static final List<ValueParameterDescriptor> copyValueParameters(
      Collection<ValueParameterData> var0, Collection<? extends ValueParameterDescriptor> var1, CallableDescriptor var2
   ) {
      Intrinsics.checkNotNullParameter(var0, "newValueParametersTypes");
      Intrinsics.checkNotNullParameter(var1, "oldValueParameters");
      Intrinsics.checkNotNullParameter(var2, "newOwner");
      var0.size();
      var1.size();
      Iterable var12 = CollectionsKt.zip(var0, var1);
      var1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10));

      for (Pair var8 : var12) {
         ValueParameterData var13 = (ValueParameterData)var8.component1();
         ValueParameterDescriptor var11 = (ValueParameterDescriptor)var8.component2();
         int var3 = var11.getIndex();
         Annotations var9 = var11.getAnnotations();
         Name var10 = var11.getName();
         Intrinsics.checkNotNullExpressionValue(var10, "oldParameter.name");
         KotlinType var16 = var13.getType();
         boolean var5 = var13.getHasDefaultValue();
         boolean var4 = var11.isCrossinline();
         boolean var6 = var11.isNoinline();
         KotlinType var14;
         if (var11.getVarargElementType() != null) {
            var14 = DescriptorUtilsKt.getModule(var2).getBuiltIns().getArrayElementType(var13.getType());
         } else {
            var14 = null;
         }

         SourceElement var17 = var11.getSource();
         Intrinsics.checkNotNullExpressionValue(var17, "oldParameter.source");
         var1.add(new ValueParameterDescriptorImpl(var2, null, var3, var9, var10, var16, var5, var4, var6, var14, var17));
      }

      return (List<ValueParameterDescriptor>)var1;
   }

   public static final LazyJavaStaticClassScope getParentJavaStaticClassScope(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassDescriptor var2 = DescriptorUtilsKt.getSuperClassNotAny(var0);
      LazyJavaStaticClassScope var3 = null;
      if (var2 == null) {
         return null;
      } else {
         MemberScope var1 = var2.getStaticScope();
         if (var1 instanceof LazyJavaStaticClassScope) {
            var3 = (LazyJavaStaticClassScope)var1;
         }

         LazyJavaStaticClassScope var4 = var3;
         if (var3 == null) {
            var4 = getParentJavaStaticClassScope(var2);
         }

         return var4;
      }
   }
}

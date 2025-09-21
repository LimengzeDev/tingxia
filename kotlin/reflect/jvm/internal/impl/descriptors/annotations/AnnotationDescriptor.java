package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface AnnotationDescriptor {
   Map<Name, ConstantValue<?>> getAllValueArguments();

   FqName getFqName();

   SourceElement getSource();

   KotlinType getType();

   public static final class DefaultImpls {
      public static FqName getFqName(AnnotationDescriptor var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         ClassDescriptor var2 = DescriptorUtilsKt.getAnnotationClass(var0);
         Object var1 = null;
         FqName var3;
         if (var2 == null) {
            var3 = (FqName)var1;
         } else {
            if (ErrorUtils.isError(var2)) {
               var2 = null;
            }

            if (var2 == null) {
               var3 = (FqName)var1;
            } else {
               var3 = DescriptorUtilsKt.fqNameOrNull(var2);
            }
         }

         return var3;
      }
   }
}

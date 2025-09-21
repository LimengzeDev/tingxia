package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class InlineClassesUtilsKt {
   private static final FqName JVM_INLINE_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmInline");

   public static final boolean isGetterOfUnderlyingPropertyOfInlineClass(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof PropertyGetterDescriptor) {
         PropertyDescriptor var2 = ((PropertyGetterDescriptor)var0).getCorrespondingProperty();
         Intrinsics.checkNotNullExpressionValue(var2, "correspondingProperty");
         if (isUnderlyingPropertyOfInlineClass(var2)) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isInlineClass(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof ClassDescriptor) {
         ClassDescriptor var2 = (ClassDescriptor)var0;
         if (var2.isInline() || var2.isValue()) {
            return true;
         }
      }

      return false;
   }

   public static final boolean isInlineClassType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 == null) {
         var1 = false;
      } else {
         var1 = isInlineClass(var2);
      }

      return var1;
   }

   public static final boolean isUnderlyingPropertyOfInlineClass(VariableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.getExtensionReceiverParameter() != null) {
         return false;
      } else {
         DeclarationDescriptor var1 = var0.getContainingDeclaration();
         Intrinsics.checkNotNullExpressionValue(var1, "this.containingDeclaration");
         if (!isInlineClass(var1)) {
            return false;
         } else {
            ValueParameterDescriptor var2 = underlyingRepresentation((ClassDescriptor)var1);
            Name var3;
            if (var2 == null) {
               var3 = null;
            } else {
               var3 = var2.getName();
            }

            return Intrinsics.areEqual(var3, var0.getName());
         }
      }
   }

   public static final KotlinType substitutedUnderlyingType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ValueParameterDescriptor var1 = unsubstitutedUnderlyingParameter(var0);
      return var1 == null ? null : TypeSubstitutor.create(var0).substitute(var1.getType(), Variance.INVARIANT);
   }

   public static final ValueParameterDescriptor underlyingRepresentation(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1 = isInlineClass(var0);
      Object var2 = null;
      if (!var1) {
         return null;
      } else {
         ClassConstructorDescriptor var3 = var0.getUnsubstitutedPrimaryConstructor();
         ValueParameterDescriptor var4;
         if (var3 == null) {
            var4 = (ValueParameterDescriptor)var2;
         } else {
            List var5 = var3.getValueParameters();
            if (var5 == null) {
               var4 = (ValueParameterDescriptor)var2;
            } else {
               var4 = CollectionsKt.singleOrNull(var5);
            }
         }

         return var4;
      }
   }

   public static final ValueParameterDescriptor unsubstitutedUnderlyingParameter(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var3 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1 = var3 instanceof ClassDescriptor;
      Object var2 = null;
      if (!var1) {
         var3 = null;
      }

      ClassDescriptor var4 = (ClassDescriptor)var3;
      ValueParameterDescriptor var5;
      if (var4 == null) {
         var5 = (ValueParameterDescriptor)var2;
      } else {
         var5 = underlyingRepresentation(var4);
      }

      return var5;
   }
}

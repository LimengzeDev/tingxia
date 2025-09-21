package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public final class JavaToKotlinClassMapper {
   public static final JavaToKotlinClassMapper INSTANCE = new JavaToKotlinClassMapper();

   private JavaToKotlinClassMapper() {
   }

   public final ClassDescriptor convertMutableToReadOnly(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "mutable");
      DeclarationDescriptor var2 = var1;
      FqNameUnsafe var3 = DescriptorUtils.getFqName(var2);
      FqName var6 = JavaToKotlinClassMap.INSTANCE.mutableToReadOnly(var3);
      if (var6 != null) {
         var1 = DescriptorUtilsKt.getBuiltIns(var2).getBuiltInClassByFqName(var6);
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.builtIns.getBuiltInClassByFqName(oppositeClassFqName)");
         return var1;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Given class ");
         var5.append(var1);
         var5.append(" is not a ");
         var5.append("mutable");
         var5.append(" collection");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public final ClassDescriptor convertReadOnlyToMutable(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "readOnly");
      DeclarationDescriptor var2 = var1;
      FqNameUnsafe var3 = DescriptorUtils.getFqName(var2);
      FqName var6 = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(var3);
      if (var6 != null) {
         var1 = DescriptorUtilsKt.getBuiltIns(var2).getBuiltInClassByFqName(var6);
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.builtIns.getBuiltInClassByFqName(oppositeClassFqName)");
         return var1;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Given class ");
         var5.append(var1);
         var5.append(" is not a ");
         var5.append("read-only");
         var5.append(" collection");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public final boolean isMutable(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "mutable");
      return JavaToKotlinClassMap.INSTANCE.isMutable(DescriptorUtils.getFqName(var1));
   }

   public final boolean isMutable(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      ClassDescriptor var3 = TypeUtils.getClassDescriptor(var1);
      boolean var2;
      if (var3 != null && this.isMutable(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isReadOnly(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "readOnly");
      return JavaToKotlinClassMap.INSTANCE.isReadOnly(DescriptorUtils.getFqName(var1));
   }

   public final boolean isReadOnly(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      ClassDescriptor var3 = TypeUtils.getClassDescriptor(var1);
      boolean var2;
      if (var3 != null && this.isReadOnly(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final ClassDescriptor mapJavaToKotlin(FqName var1, KotlinBuiltIns var2, Integer var3) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "builtIns");
      ClassId var4;
      if (var3 != null && Intrinsics.areEqual(var1, JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME())) {
         StandardNames var5 = StandardNames.INSTANCE;
         var4 = StandardNames.getFunctionClassId(var3);
      } else {
         var4 = JavaToKotlinClassMap.INSTANCE.mapJavaToKotlin(var1);
      }

      ClassDescriptor var6;
      if (var4 != null) {
         var6 = var2.getBuiltInClassByFqName(var4.asSingleFqName());
      } else {
         var6 = null;
      }

      return var6;
   }

   public final Collection<ClassDescriptor> mapPlatformClass(FqName var1, KotlinBuiltIns var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "builtIns");
      ClassDescriptor var4 = mapJavaToKotlin$default(this, var1, var2, null, 4, null);
      if (var4 == null) {
         return SetsKt.emptySet();
      } else {
         FqName var3 = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(DescriptorUtilsKt.getFqNameUnsafe(var4));
         if (var3 == null) {
            return SetsKt.setOf(var4);
         } else {
            ClassDescriptor var5 = var2.getBuiltInClassByFqName(var3);
            Intrinsics.checkNotNullExpressionValue(var5, "builtIns.getBuiltInClassByFqName(kotlinMutableAnalogFqName)");
            return CollectionsKt.listOf(new ClassDescriptor[]{var4, var5});
         }
      }
   }
}

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>> {
   private final ClassId enumClassId;
   private final Name enumEntryName;

   public EnumValue(ClassId var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "enumClassId");
      Intrinsics.checkNotNullParameter(var2, "enumEntryName");
      super(TuplesKt.to(var1, var2));
      this.enumClassId = var1;
      this.enumEntryName = var2;
   }

   public final Name getEnumEntryName() {
      return this.enumEntryName;
   }

   @Override
   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      ClassDescriptor var3 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, this.enumClassId);
      Object var2 = null;
      SimpleType var4;
      if (var3 == null) {
         var4 = (SimpleType)var2;
      } else {
         if (!DescriptorUtils.isEnumClass(var3)) {
            var3 = null;
         }

         if (var3 == null) {
            var4 = (SimpleType)var2;
         } else {
            var4 = var3.getDefaultType();
         }
      }

      KotlinType var7;
      if (var4 == null) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Containing class for error-class based enum entry ");
         var5.append(this.enumClassId);
         var5.append('.');
         var5.append(this.enumEntryName);
         SimpleType var6 = ErrorUtils.createErrorType(var5.toString());
         Intrinsics.checkNotNullExpressionValue(var6, "createErrorType(\"Containing class for error-class based enum entry $enumClassId.$enumEntryName\")");
         var7 = var6;
      } else {
         var7 = var4;
      }

      return var7;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.enumClassId.getShortClassName());
      var1.append('.');
      var1.append(this.enumEntryName);
      return var1.toString();
   }
}

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class KClassValue extends ConstantValue<KClassValue.Value> {
   public static final KClassValue.Companion Companion = new KClassValue.Companion(null);

   public KClassValue(ClassId var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      this(new ClassLiteralValue(var1, var2));
   }

   public KClassValue(ClassLiteralValue var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      this(new KClassValue.Value.NormalClass(var1));
   }

   public KClassValue(KClassValue.Value var1) {
      Intrinsics.checkNotNullParameter(var1, "value");
      super(var1);
   }

   public final KotlinType getArgumentType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      KClassValue.Value var4 = this.getValue();
      if (var4 instanceof KClassValue.Value.LocalClass) {
         return ((KClassValue.Value.LocalClass)this.getValue()).getType();
      } else if (!(var4 instanceof KClassValue.Value.NormalClass)) {
         throw new NoWhenBranchMatchedException();
      } else {
         ClassLiteralValue var5 = ((KClassValue.Value.NormalClass)this.getValue()).getValue();
         ClassId var8 = var5.component1();
         int var3 = var5.component2();
         ClassDescriptor var11 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, var8);
         if (var11 == null) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Unresolved type: ");
            var6.append(var8);
            var6.append(" (arrayDimensions=");
            var6.append(var3);
            var6.append(')');
            SimpleType var7 = ErrorUtils.createErrorType(var6.toString());
            Intrinsics.checkNotNullExpressionValue(var7, "createErrorType(\"Unresolved type: $classId (arrayDimensions=$arrayDimensions)\")");
            return var7;
         } else {
            SimpleType var9 = var11.getDefaultType();
            Intrinsics.checkNotNullExpressionValue(var9, "descriptor.defaultType");
            var4 = TypeUtilsKt.replaceArgumentsWithStarProjections(var9);

            for (int var2 = 0; var2 < var3; var2++) {
               var4 = var1.getBuiltIns().getArrayType(Variance.INVARIANT, (KotlinType)var4);
               Intrinsics.checkNotNullExpressionValue(var4, "module.builtIns.getArrayType(Variance.INVARIANT, type)");
            }

            return (KotlinType)var4;
         }
      }
   }

   @Override
   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      KotlinTypeFactory var2 = KotlinTypeFactory.INSTANCE;
      Annotations var4 = Annotations.Companion.getEMPTY();
      ClassDescriptor var3 = var1.getBuiltIns().getKClass();
      Intrinsics.checkNotNullExpressionValue(var3, "module.builtIns.kClass");
      return KotlinTypeFactory.simpleNotNullType(var4, var3, CollectionsKt.listOf(new TypeProjectionImpl(this.getArgumentType(var1))));
   }

   public static final class Companion {
      private Companion() {
      }

      public final ConstantValue<?> create(KotlinType var1) {
         Intrinsics.checkNotNullParameter(var1, "argumentType");
         boolean var3 = KotlinTypeKt.isError(var1);
         Object var5 = null;
         if (var3) {
            return null;
         } else {
            KotlinType var4 = var1;

            int var2;
            for (var2 = 0; KotlinBuiltIns.isArray(var4); var2++) {
               var4 = CollectionsKt.single(var4.getArguments()).getType();
               Intrinsics.checkNotNullExpressionValue(var4, "type.arguments.single().type");
            }

            ClassifierDescriptor var8 = var4.getConstructor().getDeclarationDescriptor();
            ConstantValue var6;
            if (var8 instanceof ClassDescriptor) {
               ClassId var9 = DescriptorUtilsKt.getClassId(var8);
               if (var9 == null) {
                  return new KClassValue(new KClassValue.Value.LocalClass(var1));
               }

               var6 = new KClassValue(var9, var2);
            } else {
               var6 = (ConstantValue)var5;
               if (var8 instanceof TypeParameterDescriptor) {
                  ClassId var7 = ClassId.topLevel(StandardNames.FqNames.any.toSafe());
                  Intrinsics.checkNotNullExpressionValue(var7, "topLevel(StandardNames.FqNames.any.toSafe())");
                  var6 = new KClassValue(var7, 0);
               }
            }

            return var6;
         }
      }
   }

   public abstract static class Value {
      private Value() {
      }

      public static final class LocalClass extends KClassValue.Value {
         private final KotlinType type;

         public LocalClass(KotlinType var1) {
            Intrinsics.checkNotNullParameter(var1, "type");
            super(null);
            this.type = var1;
         }

         @Override
         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof KClassValue.Value.LocalClass)) {
               return false;
            } else {
               var1 = var1;
               return Intrinsics.areEqual(this.type, var1.type);
            }
         }

         public final KotlinType getType() {
            return this.type;
         }

         @Override
         public int hashCode() {
            return this.type.hashCode();
         }

         @Override
         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("LocalClass(type=");
            var1.append(this.type);
            var1.append(')');
            return var1.toString();
         }
      }

      public static final class NormalClass extends KClassValue.Value {
         private final ClassLiteralValue value;

         public NormalClass(ClassLiteralValue var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            super(null);
            this.value = var1;
         }

         @Override
         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof KClassValue.Value.NormalClass)) {
               return false;
            } else {
               var1 = var1;
               return Intrinsics.areEqual(this.value, var1.value);
            }
         }

         public final int getArrayDimensions() {
            return this.value.getArrayNestedness();
         }

         public final ClassId getClassId() {
            return this.value.getClassId();
         }

         public final ClassLiteralValue getValue() {
            return this.value;
         }

         @Override
         public int hashCode() {
            return this.value.hashCode();
         }

         @Override
         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("NormalClass(value=");
            var1.append(this.value);
            var1.append(')');
            return var1.toString();
         }
      }
   }
}

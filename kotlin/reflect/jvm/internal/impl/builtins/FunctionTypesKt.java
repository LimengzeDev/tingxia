package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.BuiltInAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class FunctionTypesKt {
   public static final SimpleType createFunctionType(
      KotlinBuiltIns var0, Annotations var1, KotlinType var2, List<? extends KotlinType> var3, List<Name> var4, KotlinType var5, boolean var6
   ) {
      Intrinsics.checkNotNullParameter(var0, "builtIns");
      Intrinsics.checkNotNullParameter(var1, "annotations");
      Intrinsics.checkNotNullParameter(var3, "parameterTypes");
      Intrinsics.checkNotNullParameter(var5, "returnType");
      var4 = getFunctionTypeArgumentProjections(var2, var3, var4, var5, var0);
      int var7 = var3.size();
      if (var2 != null) {
         var7++;
      }

      ClassDescriptor var11 = getFunctionDescriptor(var0, var7, var6);
      Annotations var9 = var1;
      if (var2 != null) {
         var9 = withExtensionFunctionAnnotation(var1, var0);
      }

      KotlinTypeFactory var8 = KotlinTypeFactory.INSTANCE;
      return KotlinTypeFactory.simpleNotNullType(var9, var11, var4);
   }

   public static final Name extractParameterNameFromFunctionTypeArgument(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AnnotationDescriptor var1 = var0.getAnnotations().findAnnotation(StandardNames.FqNames.parameterName);
      if (var1 == null) {
         return null;
      } else {
         StringValue var2 = CollectionsKt.singleOrNull(var1.getAllValueArguments().values());
         if (var2 instanceof StringValue) {
            var2 = var2;
         } else {
            var2 = null;
         }

         if (var2 != null) {
            String var4 = var2.getValue();
            if (var4 != null && Name.isValidIdentifier(var4)) {
               return var4 == null ? null : Name.identifier(var4);
            }
         }

         var2 = null;
         return var2 == null ? null : Name.identifier(var2);
      }
   }

   public static final ClassDescriptor getFunctionDescriptor(KotlinBuiltIns var0, int var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "builtIns");
      ClassDescriptor var3;
      if (var2) {
         var3 = var0.getSuspendFunction(var1);
      } else {
         var3 = var0.getFunction(var1);
      }

      Intrinsics.checkNotNullExpressionValue(
         var3, "if (isSuspendFunction) builtIns.getSuspendFunction(parameterCount) else builtIns.getFunction(parameterCount)"
      );
      return var3;
   }

   public static final List<TypeProjection> getFunctionTypeArgumentProjections(
      KotlinType var0, List<? extends KotlinType> var1, List<Name> var2, KotlinType var3, KotlinBuiltIns var4
   ) {
      Intrinsics.checkNotNullParameter(var1, "parameterTypes");
      Intrinsics.checkNotNullParameter(var3, "returnType");
      Intrinsics.checkNotNullParameter(var4, "builtIns");
      int var7 = var1.size();
      byte var6 = 0;
      byte var5;
      if (var0 != null) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      ArrayList var9 = new ArrayList(var7 + var5 + 1);
      Collection var10 = var9;
      TypeProjection var13;
      if (var0 == null) {
         var13 = null;
      } else {
         var13 = TypeUtilsKt.asTypeProjection(var0);
      }

      kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.addIfNotNull(var10, var13);
      Iterator var11 = var1.iterator();

      for (int var20 = var6; var11.hasNext(); var20++) {
         Name var14 = (Name)var11.next();
         if (var20 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         KotlinType var8;
         label37: {
            var8 = (KotlinType)var14;
            if (var2 != null) {
               var14 = (Name)var2.get(var20);
               if (var14 != null && !var14.isSpecial()) {
                  break label37;
               }
            }

            var14 = null;
         }

         KotlinType var18 = var8;
         if (var14 != null) {
            FqName var12 = StandardNames.FqNames.parameterName;
            Name var19 = Name.identifier("name");
            String var16 = var14.asString();
            Intrinsics.checkNotNullExpressionValue(var16, "name.asString()");
            BuiltInAnnotationDescriptor var17 = new BuiltInAnnotationDescriptor(var4, var12, MapsKt.mapOf(TuplesKt.to(var19, new StringValue(var16))));
            var18 = TypeUtilsKt.replaceAnnotations(var8, Annotations.Companion.create(CollectionsKt.plus(var8.getAnnotations(), var17)));
         }

         var10.add(TypeUtilsKt.asTypeProjection(var18));
      }

      var9.add(TypeUtilsKt.asTypeProjection(var3));
      return var9;
   }

   public static final FunctionClassKind getFunctionalClassKind(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(var0 instanceof ClassDescriptor)) {
         return null;
      } else {
         return !KotlinBuiltIns.isUnderKotlinPackage(var0) ? null : getFunctionalClassKind(DescriptorUtilsKt.getFqNameUnsafe(var0));
      }
   }

   private static final FunctionClassKind getFunctionalClassKind(FqNameUnsafe var0) {
      if (var0.isSafe() && !var0.isRoot()) {
         FunctionClassKind.Companion var1 = FunctionClassKind.Companion;
         String var2 = var0.shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var2, "shortName().asString()");
         FqName var3 = var0.toSafe().parent();
         Intrinsics.checkNotNullExpressionValue(var3, "toSafe().parent()");
         return var1.getFunctionalClassKind(var2, var3);
      } else {
         return null;
      }
   }

   public static final KotlinType getReceiverTypeFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      if (isTypeAnnotatedWithExtensionFunctionType(var0)) {
         var0 = CollectionsKt.first(var0.getArguments()).getType();
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final KotlinType getReturnTypeFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      var0 = CollectionsKt.last(var0.getArguments()).getType();
      Intrinsics.checkNotNullExpressionValue(var0, "arguments.last().type");
      return var0;
   }

   public static final List<TypeProjection> getValueParameterTypesFromFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      isBuiltinFunctionalType(var0);
      List var1 = var0.getArguments();
      return var1.subList(isBuiltinExtensionFunctionalType(var0), var1.size() - 1);
   }

   public static final boolean isBuiltinExtensionFunctionalType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (isBuiltinFunctionalType(var0) && isTypeAnnotatedWithExtensionFunctionType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isBuiltinFunctionalClassDescriptor(DeclarationDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      FunctionClassKind var2 = getFunctionalClassKind(var0);
      boolean var1;
      if (var2 != FunctionClassKind.Function && var2 != FunctionClassKind.SuspendFunction) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final boolean isBuiltinFunctionalType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      Boolean var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = isBuiltinFunctionalClassDescriptor(var1);
      }

      return Intrinsics.areEqual(var2, true);
   }

   public static final boolean isFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      FunctionClassKind var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = getFunctionalClassKind(var2);
      }

      boolean var1;
      if (var3 == FunctionClassKind.Function) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean isSuspendFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      FunctionClassKind var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = getFunctionalClassKind(var2);
      }

      boolean var1;
      if (var3 == FunctionClassKind.SuspendFunction) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static final boolean isTypeAnnotatedWithExtensionFunctionType(KotlinType var0) {
      boolean var1;
      if (var0.getAnnotations().findAnnotation(StandardNames.FqNames.extensionFunctionType) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final Annotations withExtensionFunctionAnnotation(Annotations var0, KotlinBuiltIns var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "builtIns");
      if (!var0.hasAnnotation(StandardNames.FqNames.extensionFunctionType)) {
         var0 = Annotations.Companion
            .create(CollectionsKt.plus(var0, new BuiltInAnnotationDescriptor(var1, StandardNames.FqNames.extensionFunctionType, MapsKt.emptyMap())));
      }

      return var0;
   }
}

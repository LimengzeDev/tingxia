package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModalityUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedType;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractStubType;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.DynamicType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DynamicTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContextKt;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemInferenceExtensionContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public interface ClassicTypeSystemContext extends TypeSystemCommonBackendContext, TypeSystemInferenceExtensionContext {
   @Override
   SimpleTypeMarker asSimpleType(KotlinTypeMarker var1);

   KotlinTypeMarker createFlexibleType(SimpleTypeMarker var1, SimpleTypeMarker var2);

   @Override
   SimpleTypeMarker lowerBound(FlexibleTypeMarker var1);

   @Override
   TypeConstructorMarker typeConstructor(SimpleTypeMarker var1);

   @Override
   SimpleTypeMarker upperBound(FlexibleTypeMarker var1);

   @Override
   SimpleTypeMarker withNullability(SimpleTypeMarker var1, boolean var2);

   public static final class DefaultImpls {
      public static boolean areEqualTypeConstructors(ClassicTypeSystemContext var0, TypeConstructorMarker var1, TypeConstructorMarker var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "c1");
         Intrinsics.checkNotNullParameter(var2, "c2");
         if (var1 instanceof TypeConstructor) {
            if (var2 instanceof TypeConstructor) {
               return Intrinsics.areEqual(var1, var2);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("ClassicTypeSystemContext couldn't handle: ");
               var4.append(var2);
               var4.append(", ");
               var4.append(Reflection.getOrCreateKotlinClass(var2.getClass()));
               throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
            }
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static int argumentsCount(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return ((KotlinType)var1).getArguments().size();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeArgumentListMarker asArgumentList(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            return (TypeArgumentListMarker)var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static CapturedTypeMarker asCapturedType(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            NewCapturedType var3;
            if (var1 instanceof NewCapturedType) {
               var3 = (NewCapturedType)var1;
            } else {
               var3 = null;
            }

            return var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static DefinitelyNotNullTypeMarker asDefinitelyNotNullType(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            DefinitelyNotNullType var3;
            if (var1 instanceof DefinitelyNotNullType) {
               var3 = (DefinitelyNotNullType)var1;
            } else {
               var3 = null;
            }

            return var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static DynamicTypeMarker asDynamicType(ClassicTypeSystemContext var0, FlexibleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof FlexibleType) {
            DynamicType var3;
            if (var1 instanceof DynamicType) {
               var3 = (DynamicType)var1;
            } else {
               var3 = null;
            }

            return var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static FlexibleTypeMarker asFlexibleType(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            UnwrappedType var3 = ((KotlinType)var1).unwrap();
            FlexibleType var4;
            if (var3 instanceof FlexibleType) {
               var4 = (FlexibleType)var3;
            } else {
               var4 = null;
            }

            return var4;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker asSimpleType(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            UnwrappedType var3 = ((KotlinType)var1).unwrap();
            SimpleType var4;
            if (var3 instanceof SimpleType) {
               var4 = (SimpleType)var3;
            } else {
               var4 = null;
            }

            return var4;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeArgumentMarker asTypeArgument(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return TypeUtilsKt.asTypeProjection((KotlinType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker captureFromArguments(ClassicTypeSystemContext var0, SimpleTypeMarker var1, CaptureStatus var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var2, "status");
         if (var1 instanceof SimpleType) {
            return NewCapturedTypeKt.captureFromArguments((SimpleType)var1, var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static CaptureStatus captureStatus(ClassicTypeSystemContext var0, CapturedTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewCapturedType) {
            return ((NewCapturedType)var1).getCaptureStatus();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker createFlexibleType(ClassicTypeSystemContext var0, SimpleTypeMarker var1, SimpleTypeMarker var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "lowerBound");
         Intrinsics.checkNotNullParameter(var2, "upperBound");
         if (var1 instanceof SimpleType) {
            if (var2 instanceof SimpleType) {
               KotlinTypeFactory var3 = KotlinTypeFactory.INSTANCE;
               return KotlinTypeFactory.flexibleType((SimpleType)var1, (SimpleType)var2);
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("ClassicTypeSystemContext couldn't handle: ");
               var5.append(var0);
               var5.append(", ");
               var5.append(Reflection.getOrCreateKotlinClass(var0.getClass()));
               throw (Throwable)(new IllegalArgumentException(var5.toString().toString()));
            }
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("ClassicTypeSystemContext couldn't handle: ");
            var4.append(var0);
            var4.append(", ");
            var4.append(Reflection.getOrCreateKotlinClass(var0.getClass()));
            throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
         }
      }

      public static boolean doesFormSelfType(ClassicTypeSystemContext var0, TypeParameterMarker var1, TypeConstructorMarker var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         Intrinsics.checkNotNullParameter(var2, "selfConstructor");
         if (var1 instanceof TypeParameterDescriptor) {
            if (var2 instanceof TypeConstructor) {
               return UtilsKt.doesTypeParameterFormSelfType((TypeParameterDescriptor)var1, (TypeConstructor)var2);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("ClassicTypeSystemContext couldn't handle: ");
               var4.append(var1);
               var4.append(", ");
               var4.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
               throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
            }
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static TypeArgumentMarker get(ClassicTypeSystemContext var0, TypeArgumentListMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.get(var0, var1, var2);
      }

      public static TypeArgumentMarker getArgument(ClassicTypeSystemContext var0, KotlinTypeMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return ((KotlinType)var1).getArguments().get(var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static FqNameUnsafe getClassFqNameUnsafe(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var3 = ((TypeConstructor)var1).getDeclarationDescriptor();
            Objects.requireNonNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return DescriptorUtilsKt.getFqNameUnsafe((ClassDescriptor)var3);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeParameterMarker getParameter(ClassicTypeSystemContext var0, TypeConstructorMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            Object var4 = ((TypeConstructor)var1).getParameters().get(var2);
            Intrinsics.checkNotNullExpressionValue(var4, "this.parameters[index]");
            return (TypeParameterMarker)var4;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static PrimitiveType getPrimitiveArrayType(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var3 = ((TypeConstructor)var1).getDeclarationDescriptor();
            Objects.requireNonNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveArrayType((ClassDescriptor)var3);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static PrimitiveType getPrimitiveType(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var3 = ((TypeConstructor)var1).getDeclarationDescriptor();
            Objects.requireNonNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return KotlinBuiltIns.getPrimitiveType((ClassDescriptor)var3);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker getRepresentativeUpperBound(ClassicTypeSystemContext var0, TypeParameterMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeParameterDescriptor) {
            return TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker getSubstitutedUnderlyingType(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return InlineClassesUtilsKt.substitutedUnderlyingType((KotlinType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker getType(ClassicTypeSystemContext var0, TypeArgumentMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeProjection) {
            return ((TypeProjection)var1).getType().unwrap();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeParameterMarker getTypeParameter(ClassicTypeSystemContext var0, TypeVariableTypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewTypeVariableConstructor) {
            return ((NewTypeVariableConstructor)var1).getOriginalTypeParameter();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeParameterMarker getTypeParameterClassifier(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var3 = ((TypeConstructor)var1).getDeclarationDescriptor();
            TypeParameterDescriptor var4;
            if (var3 instanceof TypeParameterDescriptor) {
               var4 = (TypeParameterDescriptor)var3;
            } else {
               var4 = null;
            }

            return var4;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeVariance getVariance(ClassicTypeSystemContext var0, TypeArgumentMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeProjection) {
            Variance var3 = ((TypeProjection)var1).getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var3, "this.projectionKind");
            return TypeSystemContextKt.convertVariance(var3);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeVariance getVariance(ClassicTypeSystemContext var0, TypeParameterMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeParameterDescriptor) {
            Variance var3 = ((TypeParameterDescriptor)var1).getVariance();
            Intrinsics.checkNotNullExpressionValue(var3, "this.variance");
            return TypeSystemContextKt.convertVariance(var3);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean hasAnnotation(ClassicTypeSystemContext var0, KotlinTypeMarker var1, FqName var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         Intrinsics.checkNotNullParameter(var2, "fqName");
         if (var1 instanceof KotlinType) {
            return ((KotlinType)var1).getAnnotations().hasAnnotation(var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static boolean identicalArguments(ClassicTypeSystemContext var0, SimpleTypeMarker var1, SimpleTypeMarker var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "a");
         Intrinsics.checkNotNullParameter(var2, "b");
         if (var1 instanceof SimpleType) {
            if (var2 instanceof SimpleType) {
               boolean var3;
               if (((SimpleType)var1).getArguments() == ((SimpleType)var2).getArguments()) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               return var3;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("ClassicTypeSystemContext couldn't handle: ");
               var5.append(var2);
               var5.append(", ");
               var5.append(Reflection.getOrCreateKotlinClass(var2.getClass()));
               throw (Throwable)(new IllegalArgumentException(var5.toString().toString()));
            }
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("ClassicTypeSystemContext couldn't handle: ");
            var4.append(var1);
            var4.append(", ");
            var4.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
         }
      }

      public static KotlinTypeMarker intersectTypes(ClassicTypeSystemContext var0, List<? extends KotlinTypeMarker> var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "types");
         return IntersectionTypeKt.intersectTypes(var1);
      }

      public static boolean isAnyConstructor(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)var1, StandardNames.FqNames.any);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isClassTypeConstructor(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return ((TypeConstructor)var1).getDeclarationDescriptor() instanceof ClassDescriptor;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isCommonFinalClassConstructor(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var5 = ((TypeConstructor)var1).getDeclarationDescriptor();
            ClassDescriptor var6;
            if (var5 instanceof ClassDescriptor) {
               var6 = (ClassDescriptor)var5;
            } else {
               var6 = null;
            }

            boolean var3 = false;
            if (var6 == null) {
               return false;
            } else {
               boolean var2 = var3;
               if (ModalityUtilsKt.isFinalClass(var6)) {
                  var2 = var3;
                  if (var6.getKind() != ClassKind.ENUM_ENTRY) {
                     var2 = var3;
                     if (var6.getKind() != ClassKind.ANNOTATION_CLASS) {
                        var2 = true;
                     }
                  }
               }

               return var2;
            }
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("ClassicTypeSystemContext couldn't handle: ");
            var4.append(var1);
            var4.append(", ");
            var4.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
         }
      }

      public static boolean isDenotable(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return ((TypeConstructor)var1).isDenotable();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isError(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return KotlinTypeKt.isError((KotlinType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isInlineClass(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var4 = ((TypeConstructor)var1).getDeclarationDescriptor();
            boolean var2 = var4 instanceof ClassDescriptor;
            Object var7 = null;
            ClassDescriptor var5;
            if (var2) {
               var5 = (ClassDescriptor)var4;
            } else {
               var5 = null;
            }

            Boolean var6;
            if (var5 == null) {
               var6 = (Boolean)var7;
            } else {
               var6 = InlineClassesUtilsKt.isInlineClass(var5);
            }

            return Intrinsics.areEqual(var6, true);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static boolean isIntegerLiteralTypeConstructor(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return var1 instanceof IntegerLiteralTypeConstructor;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isIntersection(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return var1 instanceof IntersectionTypeConstructor;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isMarkedNullable(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.isMarkedNullable(var0, var1);
      }

      public static boolean isMarkedNullable(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            return ((SimpleType)var1).isMarkedNullable();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isNothingConstructor(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return KotlinBuiltIns.isTypeConstructorForGivenClass((TypeConstructor)var1, StandardNames.FqNames.nothing);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isNullableType(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return TypeUtils.isNullableType((KotlinType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isPrimitiveType(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof KotlinType) {
            return KotlinBuiltIns.isPrimitiveType((KotlinType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isProjectionNotNull(ClassicTypeSystemContext var0, CapturedTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewCapturedType) {
            return ((NewCapturedType)var1).isProjectionNotNull();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isSingleClassifierType(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (!(var1 instanceof SimpleType)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("ClassicTypeSystemContext couldn't handle: ");
            var4.append(var1);
            var4.append(", ");
            var4.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
         } else {
            if (!KotlinTypeKt.isError((KotlinType)var1)) {
               SimpleType var3 = (SimpleType)var1;
               if (!(var3.getConstructor().getDeclarationDescriptor() instanceof TypeAliasDescriptor)
                  && (
                     var3.getConstructor().getDeclarationDescriptor() != null
                        || var1 instanceof CapturedType
                        || var1 instanceof NewCapturedType
                        || var1 instanceof DefinitelyNotNullType
                        || var3.getConstructor() instanceof IntegerLiteralTypeConstructor
                  )) {
                  return true;
               }
            }

            return false;
         }
      }

      public static boolean isStarProjection(ClassicTypeSystemContext var0, TypeArgumentMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeProjection) {
            return ((TypeProjection)var1).isStarProjection();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isStubType(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            return var1 instanceof AbstractStubType;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static boolean isUnderKotlinPackage(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            ClassifierDescriptor var3 = ((TypeConstructor)var1).getDeclarationDescriptor();
            Boolean var4;
            if (var3 == null) {
               var4 = null;
            } else {
               var4 = KotlinBuiltIns.isUnderKotlinPackage(var3);
            }

            return Intrinsics.areEqual(var4, true);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker lowerBound(ClassicTypeSystemContext var0, FlexibleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof FlexibleType) {
            return ((FlexibleType)var1).getLowerBound();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker lowerBoundIfFlexible(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.lowerBoundIfFlexible(var0, var1);
      }

      public static KotlinTypeMarker lowerType(ClassicTypeSystemContext var0, CapturedTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewCapturedType) {
            return ((NewCapturedType)var1).getLowerType();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker makeDefinitelyNotNullOrNotNull(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof UnwrappedType) {
            return ClassicTypeSystemContextKt.access$makeDefinitelyNotNullOrNotNullInternal((UnwrappedType)var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static KotlinTypeMarker makeNullable(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemCommonBackendContext.DefaultImpls.makeNullable(var0, var1);
      }

      public static AbstractTypeCheckerContext newBaseTypeCheckerContext(ClassicTypeSystemContext var0, boolean var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return new ClassicTypeCheckerContext(var1, var2, false, null, 12, null);
      }

      public static SimpleTypeMarker original(ClassicTypeSystemContext var0, DefinitelyNotNullTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof DefinitelyNotNullType) {
            return ((DefinitelyNotNullType)var1).getOriginal();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static int parametersCount(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            return ((TypeConstructor)var1).getParameters().size();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static Collection<KotlinTypeMarker> possibleIntegerTypes(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         TypeConstructorMarker var2 = var0.typeConstructor(var1);
         if (var2 instanceof IntegerLiteralTypeConstructor) {
            return ((IntegerLiteralTypeConstructor)var2).getPossibleTypes();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }

      public static TypeArgumentMarker projection(ClassicTypeSystemContext var0, CapturedTypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewCapturedTypeConstructor) {
            return ((NewCapturedTypeConstructor)var1).getProjection();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static int size(ClassicTypeSystemContext var0, TypeArgumentListMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.size(var0, var1);
      }

      public static Collection<KotlinTypeMarker> supertypes(ClassicTypeSystemContext var0, TypeConstructorMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof TypeConstructor) {
            Collection var3 = ((TypeConstructor)var1).getSupertypes();
            Intrinsics.checkNotNullExpressionValue(var3, "this.supertypes");
            return var3;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static CapturedTypeConstructorMarker typeConstructor(ClassicTypeSystemContext var0, CapturedTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof NewCapturedType) {
            return ((NewCapturedType)var1).getConstructor();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static TypeConstructorMarker typeConstructor(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.typeConstructor(var0, var1);
      }

      public static TypeConstructorMarker typeConstructor(ClassicTypeSystemContext var0, SimpleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            return ((SimpleType)var1).getConstructor();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker upperBound(ClassicTypeSystemContext var0, FlexibleTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof FlexibleType) {
            return ((FlexibleType)var1).getUpperBound();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("ClassicTypeSystemContext couldn't handle: ");
            var2.append(var1);
            var2.append(", ");
            var2.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var2.toString().toString()));
         }
      }

      public static SimpleTypeMarker upperBoundIfFlexible(ClassicTypeSystemContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemInferenceExtensionContext.DefaultImpls.upperBoundIfFlexible(var0, var1);
      }

      public static KotlinTypeMarker withNullability(ClassicTypeSystemContext var0, KotlinTypeMarker var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         KotlinTypeMarker var3;
         if (var1 instanceof SimpleTypeMarker) {
            var3 = var0.withNullability((SimpleTypeMarker)var1, var2);
         } else {
            if (!(var1 instanceof FlexibleTypeMarker)) {
               throw (Throwable)(new IllegalStateException("sealed".toString()));
            }

            FlexibleTypeMarker var4 = (FlexibleTypeMarker)var1;
            var3 = var0.createFlexibleType(var0.withNullability(var0.lowerBound(var4), var2), var0.withNullability(var0.upperBound(var4), var2));
         }

         return var3;
      }

      public static SimpleTypeMarker withNullability(ClassicTypeSystemContext var0, SimpleTypeMarker var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         if (var1 instanceof SimpleType) {
            return ((SimpleType)var1).makeNullableAsSpecified(var2);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("ClassicTypeSystemContext couldn't handle: ");
            var3.append(var1);
            var3.append(", ");
            var3.append(Reflection.getOrCreateKotlinClass(var1.getClass()));
            throw (Throwable)(new IllegalArgumentException(var3.toString().toString()));
         }
      }
   }
}

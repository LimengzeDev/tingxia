package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.SuspendFunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.ExpandedTypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.FunctionsKt;
import kotlin.text.StringsKt;

public final class DescriptorBasedTypeSignatureMappingKt {
   public static final String computeInternalName(ClassDescriptor var0, TypeMappingConfiguration<?> var1) {
      Intrinsics.checkNotNullParameter(var0, "klass");
      Intrinsics.checkNotNullParameter(var1, "typeMappingConfiguration");
      String var2 = var1.getPredefinedFullInternalNameForClass(var0);
      if (var2 == null) {
         DeclarationDescriptor var4 = var0.getContainingDeclaration();
         Intrinsics.checkNotNullExpressionValue(var4, "klass.containingDeclaration");
         String var3 = SpecialNames.safeIdentifier(var0.getName()).getIdentifier();
         Intrinsics.checkNotNullExpressionValue(var3, "safeIdentifier(klass.name).identifier");
         if (var4 instanceof PackageFragmentDescriptor) {
            FqName var10 = ((PackageFragmentDescriptor)var4).getFqName();
            String var6;
            if (var10.isRoot()) {
               var6 = var3;
            } else {
               StringBuilder var7 = new StringBuilder();
               String var11 = var10.asString();
               Intrinsics.checkNotNullExpressionValue(var11, "fqName.asString()");
               var7.append(StringsKt.replace$default(var11, '.', '/', false, 4, null));
               var7.append('/');
               var7.append(var3);
               var6 = var7.toString();
            }

            return var6;
         } else {
            ClassDescriptor var12;
            if (var4 instanceof ClassDescriptor) {
               var12 = (ClassDescriptor)var4;
            } else {
               var12 = null;
            }

            if (var12 != null) {
               String var13 = var1.getPredefinedInternalNameForClass(var12);
               String var5 = var13;
               if (var13 == null) {
                  var5 = computeInternalName(var12, var1);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append(var5);
               var9.append('$');
               var9.append(var3);
               return var9.toString();
            } else {
               StringBuilder var8 = new StringBuilder();
               var8.append("Unexpected container: ");
               var8.append(var4);
               var8.append(" for ");
               var8.append(var0);
               throw new IllegalArgumentException(var8.toString());
            }
         }
      } else {
         return var2;
      }
   }

   public static final boolean hasVoidReturnType(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "descriptor");
      boolean var2 = var0 instanceof ConstructorDescriptor;
      boolean var1 = true;
      if (var2) {
         return true;
      } else {
         KotlinType var3 = var0.getReturnType();
         Intrinsics.checkNotNull(var3);
         if (KotlinBuiltIns.isUnit(var3)) {
            var3 = var0.getReturnType();
            Intrinsics.checkNotNull(var3);
            if (!TypeUtils.isNullableType(var3) && !(var0 instanceof PropertyGetterDescriptor)) {
               return var1;
            }
         }

         return false;
      }
   }

   public static final <T> T mapType(
      KotlinType var0,
      JvmTypeFactory<T> var1,
      TypeMappingMode var2,
      TypeMappingConfiguration<? extends T> var3,
      JvmDescriptorTypeWriter<T> var4,
      Function3<? super KotlinType, ? super T, ? super TypeMappingMode, Unit> var5
   ) {
      Intrinsics.checkNotNullParameter(var0, "kotlinType");
      Intrinsics.checkNotNullParameter(var1, "factory");
      Intrinsics.checkNotNullParameter(var2, "mode");
      Intrinsics.checkNotNullParameter(var3, "typeMappingConfiguration");
      Intrinsics.checkNotNullParameter(var5, "writeGenericType");
      KotlinType var7 = var3.preprocessType(var0);
      if (var7 != null) {
         try {
            return mapType(var7, var1, var2, var3, var4, var5);
         } finally {
            ;
         }
      } else if (FunctionTypesKt.isSuspendFunctionType(var0)) {
         return mapType(SuspendFunctionTypesKt.transformSuspendFunctionToRuntimeFunctionType(var0, var3.releaseCoroutines()), var1, var2, var3, var4, var5);
      } else {
         TypeSystemCommonBackendContext var24 = SimpleClassicTypeSystemContext.INSTANCE;
         KotlinTypeMarker var8 = var0;
         var7 = TypeSignatureMappingKt.mapBuiltInType(var24, var8, var1, var2);
         if (var7 != null) {
            Object var19 = TypeSignatureMappingKt.boxTypeIfNeeded(var1, var7, var2.getNeedPrimitiveBoxing());
            var5.invoke(var0, var19, var2);
            return (T)var19;
         } else {
            TypeConstructor var26 = var0.getConstructor();
            if (var26 instanceof IntersectionTypeConstructor) {
               IntersectionTypeConstructor var33 = (IntersectionTypeConstructor)var26;
               var7 = var33.getAlternativeType();
               var0 = var7;
               if (var7 == null) {
                  var0 = var3.commonSupertype(var33.getSupertypes());
               }

               return mapType(TypeUtilsKt.replaceArgumentsWithStarProjections(var0), var1, var2, var3, var4, var5);
            } else {
               ClassifierDescriptor var27 = var26.getDeclarationDescriptor();
               if (var27 == null) {
                  throw new UnsupportedOperationException(Intrinsics.stringPlus("no descriptor for type constructor of ", var0));
               } else {
                  DeclarationDescriptor var9 = var27;
                  if (ErrorUtils.isError(var9)) {
                     Object var18 = var1.createObjectType("error/NonExistentClass");
                     var3.processErrorType(var0, (ClassDescriptor)var27);
                     if (var4 != null) {
                        var4.writeClass(var18);
                     }

                     return (T)var18;
                  } else {
                     boolean var6 = var27 instanceof ClassDescriptor;
                     if (var6 && KotlinBuiltIns.isArray(var0)) {
                        if (var0.getArguments().size() == 1) {
                           TypeProjection var29 = var0.getArguments().get(0);
                           var0 = var29.getType();
                           Intrinsics.checkNotNullExpressionValue(var0, "memberProjection.type");
                           Object var14;
                           if (var29.getProjectionKind() == Variance.IN_VARIANCE) {
                              var14 = var1.createObjectType("java/lang/Object");
                              if (var4 != null) {
                                 var4.writeArrayType();
                                 var4.writeClass(var14);
                                 var4.writeArrayEnd();
                              }
                           } else {
                              if (var4 != null) {
                                 var4.writeArrayType();
                              }

                              Variance var30 = var29.getProjectionKind();
                              Intrinsics.checkNotNullExpressionValue(var30, "memberProjection.projectionKind");
                              var14 = mapType(var0, var1, var2.toGenericArgumentMode(var30, true), var3, var4, var5);
                              if (var4 != null) {
                                 var4.writeArrayEnd();
                              }
                           }

                           return (T)var1.createFromString(Intrinsics.stringPlus("[", var1.toString(var14)));
                        } else {
                           throw new UnsupportedOperationException("arrays must have one type argument");
                        }
                     } else if (var6) {
                        if (InlineClassesUtilsKt.isInlineClass(var9) && !var2.getNeedInlineClassWrapping()) {
                           KotlinType var32 = (KotlinType)ExpandedTypeUtilsKt.computeExpandedTypeForInlineClass(SimpleClassicTypeSystemContext.INSTANCE, var8);
                           if (var32 != null) {
                              return mapType(var32, var1, var2.wrapInlineClassesMode(), var3, var4, var5);
                           }
                        }

                        Object var17;
                        if (var2.isForAnnotationParameter() && KotlinBuiltIns.isKClass((ClassDescriptor)var27)) {
                           var17 = var1.getJavaLangClassType();
                        } else {
                           ClassDescriptor var28 = (ClassDescriptor)var27;
                           ClassDescriptor var20 = var28.getOriginal();
                           Intrinsics.checkNotNullExpressionValue(var20, "descriptor.original");
                           ClassDescriptor var21 = (ClassDescriptor)var3.getPredefinedTypeForClass(var20);
                           if (var21 == null) {
                              var21 = var28;
                              if (var28.getKind() == ClassKind.ENUM_ENTRY) {
                                 var21 = (ClassDescriptor)var28.getContainingDeclaration();
                              }

                              var21 = var21.getOriginal();
                              Intrinsics.checkNotNullExpressionValue(var21, "enumClassIfEnumEntry.original");
                              var17 = var1.createObjectType(computeInternalName(var21, var3));
                           } else {
                              var17 = var21;
                           }
                        }

                        var5.invoke(var0, var17, var2);
                        return (T)var17;
                     } else if (var27 instanceof TypeParameterDescriptor) {
                        Object var12 = mapType(
                           TypeUtilsKt.getRepresentativeUpperBound((TypeParameterDescriptor)var27), var1, var2, var3, null, FunctionsKt.getDO_NOTHING_3()
                        );
                        if (var4 != null) {
                           Name var16 = var27.getName();
                           Intrinsics.checkNotNullExpressionValue(var16, "descriptor.getName()");
                           var4.writeTypeVariable(var16, var12);
                        }

                        return (T)var12;
                     } else if (var27 instanceof TypeAliasDescriptor && var2.getMapTypeAliases()) {
                        return mapType(((TypeAliasDescriptor)var27).getExpandedType(), var1, var2, var3, var4, var5);
                     } else {
                        throw new UnsupportedOperationException(Intrinsics.stringPlus("Unknown type ", var0));
                     }
                  }
               }
            }
         }
      }
   }
}

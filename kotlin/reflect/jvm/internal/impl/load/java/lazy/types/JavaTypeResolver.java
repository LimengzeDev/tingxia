package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.TypeParameterResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaTypeResolver {
   private final LazyJavaResolverContext c;
   private final TypeParameterResolver typeParameterResolver;

   public JavaTypeResolver(LazyJavaResolverContext var1, TypeParameterResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "typeParameterResolver");
      super();
      this.c = var1;
      this.typeParameterResolver = var2;
   }

   private final boolean argumentsMakeSenseOnlyForMutableContainer(JavaClassifierType var1, ClassDescriptor var2) {
      boolean var4 = argumentsMakeSenseOnlyForMutableContainer$isSuperWildcard(CollectionsKt.lastOrNull(var1.getTypeArguments()));
      boolean var3 = false;
      if (!var4) {
         return false;
      } else {
         List var5 = JavaToKotlinClassMapper.INSTANCE.convertReadOnlyToMutable(var2).getTypeConstructor().getParameters();
         Intrinsics.checkNotNullExpressionValue(
            var5, "JavaToKotlinClassMapper.convertReadOnlyToMutable(readOnlyContainer)\n            .typeConstructor.parameters"
         );
         TypeParameterDescriptor var6 = CollectionsKt.lastOrNull(var5);
         Variance var7;
         if (var6 == null) {
            var7 = null;
         } else {
            var7 = var6.getVariance();
         }

         if (var7 == null) {
            return false;
         } else {
            if (var7 != Variance.OUT_VARIANCE) {
               var3 = true;
            }

            return var3;
         }
      }
   }

   private static final boolean argumentsMakeSenseOnlyForMutableContainer$isSuperWildcard(JavaType var0) {
      JavaWildcardType var3;
      if (var0 instanceof JavaWildcardType) {
         var3 = (JavaWildcardType)var0;
      } else {
         var3 = null;
      }

      boolean var2 = false;
      boolean var1;
      if (var3 == null) {
         var1 = var2;
      } else {
         var1 = var2;
         if (var3.getBound() != null) {
            var1 = var2;
            if (!var3.isExtends()) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   private final List<TypeProjection> computeArguments(JavaClassifierType var1, JavaTypeAttributes var2, TypeConstructor var3) {
      boolean var4;
      boolean var6;
      var6 = var1.isRaw();
      boolean var5 = true;
      var4 = var5;
      label52:
      if (!var6) {
         if (var1.getTypeArguments().isEmpty()) {
            List var7 = var3.getParameters();
            Intrinsics.checkNotNullExpressionValue(var7, "constructor.parameters");
            if (var7.isEmpty() ^ true) {
               var4 = var5;
               break label52;
            }
         }

         var4 = 0;
      }

      List var23 = var3.getParameters();
      Intrinsics.checkNotNullExpressionValue(var23, "constructor.parameters");
      if (var4) {
         Iterable var14 = var23;
         Collection var24 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var14, 10));

         for (TypeParameterDescriptor var10 : var14) {
            LazyWrappedType var11 = new LazyWrappedType(
               this.c.getStorageManager(),
               (Function0<? extends KotlinType>)(
                  new Function0<KotlinType>(var10, var2, var3) {
                     final JavaTypeAttributes $attr;
                     final TypeConstructor $constructor;
                     final TypeParameterDescriptor $parameter;

                     {
                        this.$parameter = var1;
                        this.$attr = var2;
                        this.$constructor = var3;
                     }

                     public final KotlinType invoke() {
                        TypeParameterDescriptor var1 = this.$parameter;
                        Intrinsics.checkNotNullExpressionValue(var1, "parameter");
                        return JavaTypeResolverKt.getErasedUpperBound(
                           var1, this.$attr.getUpperBoundOfTypeParameter(), (Function0<? extends KotlinType>)(new Function0<KotlinType>(this.$constructor) {
                              final TypeConstructor $constructor;

                              {
                                 this.$constructor = var1;
                              }

                              public final KotlinType invoke() {
                                 ClassifierDescriptor var1 = this.$constructor.getDeclarationDescriptor();
                                 Intrinsics.checkNotNull(var1);
                                 SimpleType var2 = var1.getDefaultType();
                                 Intrinsics.checkNotNullExpressionValue(var2, "constructor.declarationDescriptor!!.defaultType");
                                 return TypeUtilsKt.replaceArgumentsWithStarProjections(var2);
                              }
                           })
                        );
                     }
                  }
               )
            );
            RawSubstitution var26 = RawSubstitution.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var10, "parameter");
            JavaTypeAttributes var15;
            if (var6) {
               var15 = var2;
            } else {
               var15 = var2.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
            }

            var24.add(var26.computeProjection(var10, var15, var11));
         }

         return CollectionsKt.toList(var24);
      } else if (var23.size() != var1.getTypeArguments().size()) {
         Iterable var18 = var23;
         Collection var13 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var18, 10));
         Iterator var19 = var18.iterator();

         while (var19.hasNext()) {
            var13.add(new TypeProjectionImpl(ErrorUtils.createErrorType(((TypeParameterDescriptor)var19.next()).getName().asString())));
         }

         return CollectionsKt.toList(var13);
      } else {
         Iterable var16 = CollectionsKt.withIndex(var1.getTypeArguments());
         Collection var12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10));

         for (IndexedValue var20 : var16) {
            var4 = var20.component1();
            JavaType var9 = (JavaType)var20.component2();
            var23.size();
            TypeParameterDescriptor var8 = (TypeParameterDescriptor)var23.get(var4);
            JavaTypeAttributes var21 = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null);
            Intrinsics.checkNotNullExpressionValue(var8, "parameter");
            var12.add(this.transformToTypeProjection(var9, var21, var8));
         }

         return CollectionsKt.toList(var12);
      }
   }

   private final SimpleType computeSimpleJavaClassifierType(JavaClassifierType var1, JavaTypeAttributes var2, SimpleType var3) {
      Object var7 = null;
      Annotations var5;
      if (var3 == null) {
         var5 = null;
      } else {
         var5 = var3.getAnnotations();
      }

      Annotations var6 = var5;
      if (var5 == null) {
         var6 = new LazyJavaAnnotations(this.c, var1, false, 4, null);
      }

      TypeConstructor var8 = this.computeTypeConstructor(var1, var2);
      if (var8 == null) {
         return null;
      } else {
         boolean var4 = this.isNullable(var2);
         TypeConstructor var11;
         if (var3 == null) {
            var11 = (TypeConstructor)var7;
         } else {
            var11 = var3.getConstructor();
         }

         if (Intrinsics.areEqual(var11, var8) && !var1.isRaw() && var4) {
            return var3.makeNullableAsSpecified(true);
         } else {
            List var9 = this.computeArguments(var1, var2, var8);
            KotlinTypeFactory var10 = KotlinTypeFactory.INSTANCE;
            return KotlinTypeFactory.simpleType$default(var6, var8, var9, var4, null, 16, null);
         }
      }
   }

   private final TypeConstructor computeTypeConstructor(JavaClassifierType var1, JavaTypeAttributes var2) {
      JavaClassifier var7 = var1.getClassifier();
      if (var7 == null) {
         return this.createNotFoundClass(var1);
      } else {
         boolean var3 = var7 instanceof JavaClass;
         Object var5 = null;
         TypeConstructor var4 = null;
         TypeConstructor var10;
         if (var3) {
            JavaClass var6 = (JavaClass)var7;
            var5 = var6.getFqName();
            if (var5 == null) {
               throw new AssertionError(Intrinsics.stringPlus("Class type should have a FQ name: ", var7));
            }

            var5 = this.mapKotlinClass(var1, var2, (FqName)var5);
            ClassDescriptor var9 = (ClassDescriptor)var5;
            if (var5 == null) {
               var9 = this.c.getComponents().getModuleClassResolver().resolveClass(var6);
            }

            if (var9 != null) {
               var4 = var9.getTypeConstructor();
            }

            var10 = var4;
            if (var4 == null) {
               var10 = this.createNotFoundClass(var1);
            }
         } else {
            if (!(var7 instanceof JavaTypeParameter)) {
               throw new IllegalStateException(Intrinsics.stringPlus("Unknown classifier kind: ", var7));
            }

            TypeParameterDescriptor var8 = this.typeParameterResolver.resolveTypeParameter((JavaTypeParameter)var7);
            if (var8 == null) {
               var10 = (TypeConstructor)var5;
            } else {
               var10 = var8.getTypeConstructor();
            }
         }

         return var10;
      }
   }

   private final TypeConstructor createNotFoundClass(JavaClassifierType var1) {
      ClassId var2 = ClassId.topLevel(new FqName(var1.getClassifierQualifiedName()));
      Intrinsics.checkNotNullExpressionValue(var2, "topLevel(FqName(javaType.classifierQualifiedName))");
      TypeConstructor var3 = this.c
         .getComponents()
         .getDeserializedDescriptorResolver()
         .getComponents()
         .getNotFoundClasses()
         .getClass(var2, CollectionsKt.listOf(Integer.valueOf(0)))
         .getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(
         var3, "c.components.deserializedDescriptorResolver.components.notFoundClasses.getClass(classId, listOf(0)).typeConstructor"
      );
      return var3;
   }

   private final boolean isConflictingArgumentFor(Variance var1, TypeParameterDescriptor var2) {
      Variance var5 = var2.getVariance();
      Variance var4 = Variance.INVARIANT;
      boolean var3 = false;
      if (var5 == var4) {
         return false;
      } else {
         if (var1 != var2.getVariance()) {
            var3 = true;
         }

         return var3;
      }
   }

   private final boolean isNullable(JavaTypeAttributes var1) {
      JavaTypeFlexibility var4 = var1.getFlexibility();
      JavaTypeFlexibility var5 = JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND;
      boolean var3 = false;
      if (var4 == var5) {
         return false;
      } else {
         boolean var2 = var3;
         if (!var1.isForAnnotationParameter()) {
            var2 = var3;
            if (var1.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   private final ClassDescriptor mapKotlinClass(JavaClassifierType var1, JavaTypeAttributes var2, FqName var3) {
      if (var2.isForAnnotationParameter() && Intrinsics.areEqual(var3, JavaTypeResolverKt.access$getJAVA_LANG_CLASS_FQ_NAME$p())) {
         return this.c.getComponents().getReflectionTypes().getKClass();
      } else {
         JavaToKotlinClassMapper var4 = JavaToKotlinClassMapper.INSTANCE;
         ClassDescriptor var5 = JavaToKotlinClassMapper.mapJavaToKotlin$default(var4, var3, this.c.getModule().getBuiltIns(), null, 4, null);
         if (var5 == null) {
            return null;
         } else {
            return !var4.isReadOnly(var5)
                  || var2.getFlexibility() != JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND
                     && var2.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE
                     && !this.argumentsMakeSenseOnlyForMutableContainer(var1, var5)
               ? var5
               : var4.convertReadOnlyToMutable(var5);
         }
      }
   }

   private final KotlinType transformJavaClassifierType(JavaClassifierType var1, JavaTypeAttributes var2) {
      boolean var3;
      if (!var2.isForAnnotationParameter() && var2.getHowThisTypeIsUsed() != TypeUsage.SUPERTYPE) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4 = var1.isRaw();
      if (!var4 && !var3) {
         SimpleType var10 = this.computeSimpleJavaClassifierType(var1, var2, null);
         KotlinType var8;
         if (var10 == null) {
            var8 = transformJavaClassifierType$errorType(var1);
         } else {
            var8 = var10;
         }

         return var8;
      } else {
         SimpleType var5 = this.computeSimpleJavaClassifierType(var1, var2.withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND), null);
         if (var5 == null) {
            return transformJavaClassifierType$errorType(var1);
         } else {
            SimpleType var9 = this.computeSimpleJavaClassifierType(var1, var2.withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND), var5);
            if (var9 == null) {
               return transformJavaClassifierType$errorType(var1);
            } else {
               KotlinType var6;
               if (var4) {
                  var6 = new RawTypeImpl(var5, var9);
               } else {
                  KotlinTypeFactory var7 = KotlinTypeFactory.INSTANCE;
                  var6 = KotlinTypeFactory.flexibleType(var5, var9);
               }

               return var6;
            }
         }
      }
   }

   private static final SimpleType transformJavaClassifierType$errorType(JavaClassifierType var0) {
      SimpleType var1 = ErrorUtils.createErrorType(Intrinsics.stringPlus("Unresolved java class ", var0.getPresentableText()));
      Intrinsics.checkNotNullExpressionValue(var1, "createErrorType(\"Unresolved java class ${javaType.presentableText}\")");
      return var1;
   }

   private final TypeProjection transformToTypeProjection(JavaType var1, JavaTypeAttributes var2, TypeParameterDescriptor var3) {
      TypeProjection var7;
      if (var1 instanceof JavaWildcardType) {
         JavaWildcardType var5 = (JavaWildcardType)var1;
         JavaType var4 = var5.getBound();
         Variance var6;
         if (var5.isExtends()) {
            var6 = Variance.OUT_VARIANCE;
         } else {
            var6 = Variance.IN_VARIANCE;
         }

         if (var4 != null && !this.isConflictingArgumentFor(var6, var3)) {
            var7 = TypeUtilsKt.createProjection(
               this.transformJavaType(var4, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)), var6, var3
            );
         } else {
            var7 = JavaTypeResolverKt.makeStarProjection(var3, var2);
         }
      } else {
         var7 = new TypeProjectionImpl(Variance.INVARIANT, this.transformJavaType(var1, var2));
      }

      return var7;
   }

   public final KotlinType transformArrayType(JavaArrayType var1, JavaTypeAttributes var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "arrayType");
      Intrinsics.checkNotNullParameter(var2, "attr");
      JavaType var6 = var1.getComponentType();
      JavaPrimitiveType var4;
      if (var6 instanceof JavaPrimitiveType) {
         var4 = (JavaPrimitiveType)var6;
      } else {
         var4 = null;
      }

      PrimitiveType var16;
      if (var4 == null) {
         var16 = null;
      } else {
         var16 = var4.getType();
      }

      LazyJavaAnnotations var5 = new LazyJavaAnnotations(this.c, var1, true);
      if (var16 != null) {
         SimpleType var11 = this.c.getModule().getBuiltIns().getPrimitiveArrayKotlinType(var16);
         Intrinsics.checkNotNullExpressionValue(var11, "c.module.builtIns.getPrimitiveArrayKotlinType(primitiveType)");
         var11.replaceAnnotations(Annotations.Companion.create(CollectionsKt.plus(var5, var11.getAnnotations())));
         KotlinType var12;
         if (var2.isForAnnotationParameter()) {
            var12 = var11;
         } else {
            KotlinTypeFactory var15 = KotlinTypeFactory.INSTANCE;
            var12 = KotlinTypeFactory.flexibleType(var11, var11.makeNullableAsSpecified(true));
         }

         return var12;
      } else {
         KotlinType var17 = this.transformJavaType(
            var6, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, var2.isForAnnotationParameter(), null, 2, null)
         );
         if (var2.isForAnnotationParameter()) {
            Variance var9;
            if (var3) {
               var9 = Variance.OUT_VARIANCE;
            } else {
               var9 = Variance.INVARIANT;
            }

            SimpleType var10 = this.c.getModule().getBuiltIns().getArrayType(var9, var17, var5);
            Intrinsics.checkNotNullExpressionValue(var10, "c.module.builtIns.getArrayType(projectionKind, componentType, annotations)");
            return var10;
         } else {
            KotlinTypeFactory var7 = KotlinTypeFactory.INSTANCE;
            KotlinBuiltIns var13 = this.c.getModule().getBuiltIns();
            Variance var18 = Variance.INVARIANT;
            Annotations var8 = var5;
            SimpleType var14 = var13.getArrayType(var18, var17, var8);
            Intrinsics.checkNotNullExpressionValue(var14, "c.module.builtIns.getArrayType(INVARIANT, componentType, annotations)");
            return KotlinTypeFactory.flexibleType(
               var14, this.c.getModule().getBuiltIns().getArrayType(Variance.OUT_VARIANCE, var17, var8).makeNullableAsSpecified(true)
            );
         }
      }
   }

   public final KotlinType transformJavaType(JavaType var1, JavaTypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var2, "attr");
      KotlinType var5;
      if (var1 instanceof JavaPrimitiveType) {
         PrimitiveType var3 = ((JavaPrimitiveType)var1).getType();
         SimpleType var4;
         if (var3 != null) {
            var4 = this.c.getModule().getBuiltIns().getPrimitiveKotlinType(var3);
         } else {
            var4 = this.c.getModule().getBuiltIns().getUnitType();
         }

         Intrinsics.checkNotNullExpressionValue(
            var4,
            "{\n                val primitiveType = javaType.type\n                if (primitiveType != null) c.module.builtIns.getPrimitiveKotlinType(primitiveType)\n                else c.module.builtIns.unitType\n            }"
         );
         var5 = var4;
      } else if (var1 instanceof JavaClassifierType) {
         var5 = this.transformJavaClassifierType((JavaClassifierType)var1, var2);
      } else if (var1 instanceof JavaArrayType) {
         var5 = transformArrayType$default(this, (JavaArrayType)var1, var2, false, 4, null);
      } else if (var1 instanceof JavaWildcardType) {
         var1 = ((JavaWildcardType)var1).getBound();
         KotlinType var9;
         if (var1 == null) {
            var9 = null;
         } else {
            var9 = this.transformJavaType(var1, var2);
         }

         var5 = var9;
         if (var9 == null) {
            SimpleType var7 = this.c.getModule().getBuiltIns().getDefaultBound();
            Intrinsics.checkNotNullExpressionValue(var7, "c.module.builtIns.defaultBound");
            var5 = var7;
         }
      } else {
         if (var1 != null) {
            throw new UnsupportedOperationException(Intrinsics.stringPlus("Unsupported type: ", var1));
         }

         SimpleType var8 = this.c.getModule().getBuiltIns().getDefaultBound();
         Intrinsics.checkNotNullExpressionValue(var8, "c.module.builtIns.defaultBound");
         var5 = var8;
      }

      return var5;
   }
}

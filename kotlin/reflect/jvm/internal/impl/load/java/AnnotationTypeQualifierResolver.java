package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaAnnotationTargetMapper;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;

public final class AnnotationTypeQualifierResolver {
   private final JavaTypeEnhancementState javaTypeEnhancementState;
   private final MemoizedFunctionToNullable<ClassDescriptor, AnnotationDescriptor> resolvedNicknames;

   public AnnotationTypeQualifierResolver(StorageManager var1, JavaTypeEnhancementState var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "javaTypeEnhancementState");
      super();
      this.javaTypeEnhancementState = var2;
      this.resolvedNicknames = var1.createMemoizedFunctionWithNullableValues(
         (Function1<? super ClassDescriptor, ? extends AnnotationDescriptor>)(
            new Function1<ClassDescriptor, AnnotationDescriptor>(this) {
               @Override
               public final String getName() {
                  return "computeTypeQualifierNickname";
               }

               @Override
               public final KDeclarationContainer getOwner() {
                  return Reflection.getOrCreateKotlinClass(AnnotationTypeQualifierResolver.class);
               }

               @Override
               public final String getSignature() {
                  return "computeTypeQualifierNickname(Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;)Lorg/jetbrains/kotlin/descriptors/annotations/AnnotationDescriptor;";
               }

               public final AnnotationDescriptor invoke(ClassDescriptor var1) {
                  Intrinsics.checkNotNullParameter(var1, "p0");
                  return ((AnnotationTypeQualifierResolver)this.receiver).computeTypeQualifierNickname(var1);
               }
            }
         )
      );
   }

   private final AnnotationDescriptor computeTypeQualifierNickname(ClassDescriptor var1) {
      boolean var2 = var1.getAnnotations().hasAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_NICKNAME_FQNAME());
      Object var3 = null;
      if (!var2) {
         return null;
      } else {
         Iterator var4 = var1.getAnnotations().iterator();

         do {
            var5 = (AnnotationDescriptor)var3;
            if (!var4.hasNext()) {
               break;
            }

            var5 = this.resolveTypeQualifierAnnotation((AnnotationDescriptor)var4.next());
         } while (var5 == null);

         return var5;
      }
   }

   private final List<AnnotationQualifierApplicabilityType> mapConstantToQualifierApplicabilityTypes(
      ConstantValue<?> var1, Function2<? super EnumValue, ? super AnnotationQualifierApplicabilityType, Boolean> var2
   ) {
      List var8;
      if (var1 instanceof ArrayValue) {
         Iterable var5 = ((ArrayValue)var1).getValue();
         Collection var7 = new ArrayList();
         Iterator var10 = var5.iterator();

         while (var10.hasNext()) {
            CollectionsKt.addAll(var7, this.mapConstantToQualifierApplicabilityTypes((ConstantValue<?>)var10.next(), var2));
         }

         var8 = (List)var7;
      } else if (var1 instanceof EnumValue) {
         AnnotationQualifierApplicabilityType[] var6 = AnnotationQualifierApplicabilityType.values();
         int var4 = var6.length;
         int var3 = 0;

         while (true) {
            if (var3 >= var4) {
               var9 = null;
               break;
            }

            AnnotationQualifierApplicabilityType var11 = var6[var3];
            if ((Boolean)var2.invoke(var1, var11)) {
               var9 = var11;
               break;
            }

            var3++;
         }

         var8 = CollectionsKt.listOfNotNull(var9);
      } else {
         var8 = CollectionsKt.emptyList();
      }

      return var8;
   }

   private final List<AnnotationQualifierApplicabilityType> mapJavaConstantToQualifierApplicabilityTypes(ConstantValue<?> var1) {
      return this.mapConstantToQualifierApplicabilityTypes(var1, <unrepresentable>.INSTANCE);
   }

   private final List<AnnotationQualifierApplicabilityType> mapKotlinConstantToQualifierApplicabilityTypes(ConstantValue<?> var1) {
      return this.mapConstantToQualifierApplicabilityTypes(
         var1,
         (Function2<? super EnumValue, ? super AnnotationQualifierApplicabilityType, Boolean>)(
            new Function2<EnumValue, AnnotationQualifierApplicabilityType, Boolean>(this) {
               final AnnotationTypeQualifierResolver this$0;

               {
                  this.this$0 = var1;
               }

               public final boolean invoke(EnumValue var1, AnnotationQualifierApplicabilityType var2) {
                  Intrinsics.checkNotNullParameter(var1, "$this$mapConstantToQualifierApplicabilityTypes");
                  Intrinsics.checkNotNullParameter(var2, "it");
                  return this.this$0.toKotlinTargetNames(var2.getJavaTarget()).contains(var1.getEnumEntryName().getIdentifier());
               }
            }
         )
      );
   }

   private final ReportLevel migrationAnnotationStatus(ClassDescriptor var1) {
      AnnotationDescriptor var5 = var1.getAnnotations().findAnnotation(AnnotationQualifiersFqNamesKt.getMIGRATION_ANNOTATION_FQNAME());
      Object var3 = null;
      ConstantValue var6;
      if (var5 == null) {
         var6 = null;
      } else {
         var6 = DescriptorUtilsKt.firstArgument(var5);
      }

      EnumValue var7;
      if (var6 instanceof EnumValue) {
         var7 = (EnumValue)var6;
      } else {
         var7 = null;
      }

      if (var7 == null) {
         return null;
      } else {
         ReportLevel var4 = this.javaTypeEnhancementState.getMigrationLevelForJsr305();
         if (var4 == null) {
            String var8 = var7.getEnumEntryName().asString();
            int var2 = var8.hashCode();
            ReportLevel var9;
            if (var2 != -2137067054) {
               if (var2 != -1838656823) {
                  if (var2 != 2656902) {
                     var9 = (ReportLevel)var3;
                  } else if (!var8.equals("WARN")) {
                     var9 = (ReportLevel)var3;
                  } else {
                     var9 = ReportLevel.WARN;
                  }
               } else if (!var8.equals("STRICT")) {
                  var9 = (ReportLevel)var3;
               } else {
                  var9 = ReportLevel.STRICT;
               }
            } else if (!var8.equals("IGNORE")) {
               var9 = (ReportLevel)var3;
            } else {
               var9 = ReportLevel.IGNORE;
            }

            return var9;
         } else {
            return var4;
         }
      }
   }

   private final ReportLevel resolveDefaultAnnotationState(AnnotationDescriptor var1) {
      return AnnotationQualifiersFqNamesKt.getJSPECIFY_DEFAULT_ANNOTATIONS().containsKey(var1.getFqName())
         ? this.javaTypeEnhancementState.getJspecifyReportLevel()
         : this.resolveJsr305AnnotationState(var1);
   }

   private final AnnotationDescriptor resolveTypeQualifierNickname(ClassDescriptor var1) {
      return var1.getKind() != ClassKind.ANNOTATION_CLASS ? null : this.resolvedNicknames.invoke(var1);
   }

   private final List<String> toKotlinTargetNames(String var1) {
      Iterable var2 = JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArgumentByName(var1);
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var3.add(((KotlinTarget)var4.next()).name());
      }

      return (List<String>)var3;
   }

   public final AnnotationTypeQualifierResolver.TypeQualifierWithApplicability resolveAnnotation(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      ClassDescriptor var3 = DescriptorUtilsKt.getAnnotationClass(var1);
      if (var3 == null) {
         return null;
      } else {
         Annotations var4 = var3.getAnnotations();
         FqName var5 = JvmAnnotationNames.TARGET_ANNOTATION;
         Intrinsics.checkNotNullExpressionValue(var5, "TARGET_ANNOTATION");
         AnnotationDescriptor var6 = var4.findAnnotation(var5);
         if (var6 == null) {
            return null;
         } else {
            Map var10 = var6.getAllValueArguments();
            Collection var7 = new ArrayList();
            Iterator var11 = var10.entrySet().iterator();

            while (var11.hasNext()) {
               CollectionsKt.addAll(var7, this.mapKotlinConstantToQualifierApplicabilityTypes((ConstantValue<?>)((Entry)var11.next()).getValue()));
            }

            Iterable var8 = (List)var7;
            int var2 = 0;
            Iterator var9 = var8.iterator();

            while (var9.hasNext()) {
               var2 |= 1 << ((AnnotationQualifierApplicabilityType)var9.next()).ordinal();
            }

            return new AnnotationTypeQualifierResolver.TypeQualifierWithApplicability(var1, var2);
         }
      }
   }

   public final ReportLevel resolveJsr305AnnotationState(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      ReportLevel var2 = this.resolveJsr305CustomState(var1);
      ReportLevel var3 = var2;
      if (var2 == null) {
         var3 = this.javaTypeEnhancementState.getGlobalJsr305Level();
      }

      return var3;
   }

   public final ReportLevel resolveJsr305CustomState(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      Map var4 = this.javaTypeEnhancementState.getUserDefinedLevelForSpecificJsr305Annotation();
      FqName var2 = var1.getFqName();
      Object var3 = null;
      String var7;
      if (var2 == null) {
         var7 = null;
      } else {
         var7 = var2.asString();
      }

      ReportLevel var8 = (ReportLevel)var4.get(var7);
      if (var8 == null) {
         ClassDescriptor var5 = DescriptorUtilsKt.getAnnotationClass(var1);
         ReportLevel var6;
         if (var5 == null) {
            var6 = (ReportLevel)var3;
         } else {
            var6 = this.migrationAnnotationStatus(var5);
         }

         return var6;
      } else {
         return var8;
      }
   }

   public final JavaDefaultQualifiers resolveQualifierBuiltInDefaultAnnotation(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      boolean var3 = this.javaTypeEnhancementState.getDisabledDefaultAnnotations();
      Object var4 = null;
      if (var3) {
         return null;
      } else {
         JavaDefaultQualifiers var5 = AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(var1.getFqName());
         JavaDefaultQualifiers var6;
         if (var5 == null) {
            var6 = (JavaDefaultQualifiers)var4;
         } else {
            ReportLevel var7 = this.resolveDefaultAnnotationState(var1);
            boolean var2;
            if (var7 != ReportLevel.IGNORE) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               var7 = null;
            }

            if (var7 == null) {
               return null;
            }

            var6 = JavaDefaultQualifiers.copy$default(
               var5,
               NullabilityQualifierWithMigrationStatus.copy$default(var5.getNullabilityQualifier(), null, var7.isWarning(), 1, null),
               null,
               false,
               6,
               null
            );
         }

         return var6;
      }
   }

   public final AnnotationDescriptor resolveTypeQualifierAnnotation(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      if (this.javaTypeEnhancementState.getDisabledJsr305()) {
         return null;
      } else {
         ClassDescriptor var2 = DescriptorUtilsKt.getAnnotationClass(var1);
         if (var2 == null) {
            return null;
         } else {
            return AnnotationTypeQualifierResolverKt.access$isAnnotatedWithTypeQualifier(var2) ? var1 : this.resolveTypeQualifierNickname(var2);
         }
      }
   }

   public final AnnotationTypeQualifierResolver.TypeQualifierWithApplicability resolveTypeQualifierDefaultAnnotation(AnnotationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "annotationDescriptor");
      if (this.javaTypeEnhancementState.getDisabledJsr305()) {
         return null;
      } else {
         ClassDescriptor var4 = DescriptorUtilsKt.getAnnotationClass(var1);
         if (var4 == null || !var4.getAnnotations().hasAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME())) {
            var4 = null;
         }

         if (var4 == null) {
            return null;
         } else {
            ClassDescriptor var8 = DescriptorUtilsKt.getAnnotationClass(var1);
            Intrinsics.checkNotNull(var8);
            var1 = var8.getAnnotations().findAnnotation(AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME());
            Intrinsics.checkNotNull(var1);
            Map var10 = var1.getAllValueArguments();
            Collection var5 = new ArrayList();

            for (Entry var7 : var10.entrySet()) {
               Name var11 = (Name)var7.getKey();
               ConstantValue var17 = (ConstantValue)var7.getValue();
               List var12;
               if (Intrinsics.areEqual(var11, JvmAnnotationNames.DEFAULT_ANNOTATION_MEMBER_NAME)) {
                  var12 = this.mapJavaConstantToQualifierApplicabilityTypes(var17);
               } else {
                  var12 = CollectionsKt.emptyList();
               }

               CollectionsKt.addAll(var5, var12);
            }

            Iterator var13 = ((List)var5).iterator();
            int var2 = 0;

            while (var13.hasNext()) {
               var2 |= 1 << ((AnnotationQualifierApplicabilityType)var13.next()).ordinal();
            }

            Iterator var16 = var4.getAnnotations().iterator();

            boolean var3;
            do {
               if (!var16.hasNext()) {
                  var14 = null;
                  break;
               }

               var14 = var16.next();
               if (this.resolveTypeQualifierAnnotation((AnnotationDescriptor)var14) != null) {
                  var3 = true;
               } else {
                  var3 = false;
               }
            } while (!var3);

            var1 = (AnnotationDescriptor)var14;
            return var1 == null ? null : new AnnotationTypeQualifierResolver.TypeQualifierWithApplicability(var1, var2);
         }
      }
   }

   public static final class TypeQualifierWithApplicability {
      private final int applicability;
      private final AnnotationDescriptor typeQualifier;

      public TypeQualifierWithApplicability(AnnotationDescriptor var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "typeQualifier");
         super();
         this.typeQualifier = var1;
         this.applicability = var2;
      }

      private final boolean isApplicableConsideringMask(AnnotationQualifierApplicabilityType var1) {
         int var2 = this.applicability;
         int var3 = var1.ordinal();
         boolean var4 = true;
         if ((1 << var3 & var2) == 0) {
            var4 = false;
         }

         return var4;
      }

      private final boolean isApplicableTo(AnnotationQualifierApplicabilityType var1) {
         boolean var3 = this.isApplicableConsideringMask(var1);
         boolean var2 = true;
         if (var3) {
            return true;
         } else {
            if (!this.isApplicableConsideringMask(AnnotationQualifierApplicabilityType.TYPE_USE)
               || var1 == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
               var2 = false;
            }

            return var2;
         }
      }

      public final AnnotationDescriptor component1() {
         return this.typeQualifier;
      }

      public final List<AnnotationQualifierApplicabilityType> component2() {
         AnnotationQualifierApplicabilityType[] var4 = AnnotationQualifierApplicabilityType.values();
         Collection var3 = new ArrayList();

         for (AnnotationQualifierApplicabilityType var5 : var4) {
            if (this.isApplicableTo(var5)) {
               var3.add(var5);
            }
         }

         return (List<AnnotationQualifierApplicabilityType>)var3;
      }
   }
}

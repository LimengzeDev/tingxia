package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassOrPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.utils.ReportLevel;

public final class ContextKt {
   private static final LazyJavaResolverContext child(
      LazyJavaResolverContext var0, DeclarationDescriptor var1, JavaTypeParameterListOwner var2, int var3, Lazy<JavaTypeQualifiersByElementType> var4
   ) {
      JavaResolverComponents var5 = var0.getComponents();
      LazyJavaTypeParameterResolver var7;
      if (var2 == null) {
         var7 = null;
      } else {
         var7 = new LazyJavaTypeParameterResolver(var0, var1, var2, var3);
      }

      TypeParameterResolver var6;
      if (var7 == null) {
         var6 = var0.getTypeParameterResolver();
      } else {
         var6 = var7;
      }

      return new LazyJavaResolverContext(var5, var6, var4);
   }

   public static final LazyJavaResolverContext child(LazyJavaResolverContext var0, TypeParameterResolver var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "typeParameterResolver");
      return new LazyJavaResolverContext(var0.getComponents(), var1, var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }

   public static final LazyJavaResolverContext childForClassOrPackage(
      LazyJavaResolverContext var0, ClassOrPackageFragmentDescriptor var1, JavaTypeParameterListOwner var2, int var3
   ) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      return child(
         var0,
         var1,
         var2,
         var3,
         LazyKt.lazy(
            LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)(new Function0<JavaTypeQualifiersByElementType>(var0, var1) {
               final ClassOrPackageFragmentDescriptor $containingDeclaration;
               final LazyJavaResolverContext $this_childForClassOrPackage;

               {
                  this.$this_childForClassOrPackage = var1;
                  this.$containingDeclaration = var2;
               }

               public final JavaTypeQualifiersByElementType invoke() {
                  return ContextKt.computeNewDefaultTypeQualifiers(this.$this_childForClassOrPackage, this.$containingDeclaration.getAnnotations());
               }
            })
         )
      );
   }

   public static final LazyJavaResolverContext childForMethod(
      LazyJavaResolverContext var0, DeclarationDescriptor var1, JavaTypeParameterListOwner var2, int var3
   ) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var2, "typeParameterOwner");
      return child(var0, var1, var2, var3, var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }

   public static final JavaTypeQualifiersByElementType computeNewDefaultTypeQualifiers(LazyJavaResolverContext var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "additionalAnnotations");
      if (var0.getComponents().getJavaTypeEnhancementState().getDisabledDefaultAnnotations()) {
         return var0.getDefaultTypeQualifiers();
      } else {
         Iterable var3 = var1;
         Collection var8 = new ArrayList();
         Iterator var11 = var3.iterator();

         while (var11.hasNext()) {
            JavaDefaultQualifiers var4 = extractDefaultNullabilityQualifier(var0, (AnnotationDescriptor)var11.next());
            if (var4 != null) {
               var8.add(var4);
            }
         }

         List var15 = (List)var8;
         if (var15.isEmpty()) {
            return var0.getDefaultTypeQualifiers();
         } else {
            JavaTypeQualifiersByElementType var12 = var0.getDefaultTypeQualifiers();
            EnumMap var9 = null;
            if (var12 != null) {
               EnumMap var13 = var12.getDefaultQualifiers();
               if (var13 != null) {
                  var9 = new EnumMap(var13);
               }
            }

            EnumMap var14 = var9;
            if (var9 == null) {
               var14 = new EnumMap<>(AnnotationQualifierApplicabilityType.class);
            }

            boolean var2 = false;

            for (JavaDefaultQualifiers var6 : var15) {
               for (AnnotationQualifierApplicabilityType var16 : var6.getQualifierApplicabilityTypes()) {
                  var14.put(var16, var6);
                  var2 = true;
               }
            }

            JavaTypeQualifiersByElementType var7;
            if (!var2) {
               var7 = var0.getDefaultTypeQualifiers();
            } else {
               var7 = new JavaTypeQualifiersByElementType(var14);
            }

            return var7;
         }
      }
   }

   public static final LazyJavaResolverContext copyWithNewDefaultTypeQualifiers(LazyJavaResolverContext var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "additionalAnnotations");
      if (!var1.isEmpty()) {
         var0 = new LazyJavaResolverContext(
            var0.getComponents(),
            var0.getTypeParameterResolver(),
            LazyKt.lazy(
               LazyThreadSafetyMode.NONE, (Function0<? extends JavaTypeQualifiersByElementType>)(new Function0<JavaTypeQualifiersByElementType>(var0, var1) {
                  final Annotations $additionalAnnotations;
                  final LazyJavaResolverContext $this_copyWithNewDefaultTypeQualifiers;

                  {
                     this.$this_copyWithNewDefaultTypeQualifiers = var1;
                     this.$additionalAnnotations = var2;
                  }

                  public final JavaTypeQualifiersByElementType invoke() {
                     return ContextKt.computeNewDefaultTypeQualifiers(this.$this_copyWithNewDefaultTypeQualifiers, this.$additionalAnnotations);
                  }
               })
            )
         );
      }

      return var0;
   }

   private static final JavaDefaultQualifiers extractDefaultNullabilityQualifier(LazyJavaResolverContext var0, AnnotationDescriptor var1) {
      AnnotationTypeQualifierResolver var5 = var0.getComponents().getAnnotationTypeQualifierResolver();
      JavaDefaultQualifiers var3 = var5.resolveQualifierBuiltInDefaultAnnotation(var1);
      if (var3 == null) {
         AnnotationTypeQualifierResolver.TypeQualifierWithApplicability var10 = var5.resolveTypeQualifierDefaultAnnotation(var1);
         if (var10 == null) {
            return null;
         } else {
            AnnotationDescriptor var6 = var10.component1();
            List var4 = var10.component2();
            ReportLevel var11 = var5.resolveJsr305CustomState(var1);
            ReportLevel var9 = var11;
            if (var11 == null) {
               var9 = var5.resolveJsr305AnnotationState(var6);
            }

            if (var9.isIgnore()) {
               return null;
            } else {
               boolean var2 = var0.getComponents().getSettings().getTypeEnhancementImprovementsInStrictMode();
               NullabilityQualifierWithMigrationStatus var7 = var0.getComponents().getSignatureEnhancement().extractNullability(var6, var2, false);
               NullabilityQualifierWithMigrationStatus var8;
               if (var7 == null) {
                  var8 = null;
               } else {
                  var8 = NullabilityQualifierWithMigrationStatus.copy$default(var7, null, var9.isWarning(), 1, null);
               }

               return var8 == null ? null : new JavaDefaultQualifiers(var8, var4, false, 4, null);
            }
         }
      } else {
         return var3;
      }
   }

   public static final LazyJavaResolverContext replaceComponents(LazyJavaResolverContext var0, JavaResolverComponents var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "components");
      return new LazyJavaResolverContext(var1, var0.getTypeParameterResolver(), var0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
   }
}

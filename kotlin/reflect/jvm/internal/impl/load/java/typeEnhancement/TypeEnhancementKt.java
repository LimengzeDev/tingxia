package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMapper;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.checker.SimpleClassicTypeSystemContext;

public final class TypeEnhancementKt {
   private static final EnhancedTypeAnnotations ENHANCED_MUTABILITY_ANNOTATIONS;
   private static final EnhancedTypeAnnotations ENHANCED_NULLABILITY_ANNOTATIONS;

   static {
      FqName var0 = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var0, "ENHANCED_NULLABILITY_ANNOTATION");
      ENHANCED_NULLABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(var0);
      var0 = JvmAnnotationNames.ENHANCED_MUTABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var0, "ENHANCED_MUTABILITY_ANNOTATION");
      ENHANCED_MUTABILITY_ANNOTATIONS = new EnhancedTypeAnnotations(var0);
   }

   private static final Annotations compositeAnnotationsOrSingle(List<? extends Annotations> var0) {
      int var1 = var0.size();
      if (var1 != 0) {
         Annotations var2;
         if (var1 != 1) {
            var2 = new CompositeAnnotations(CollectionsKt.toList(var0));
         } else {
            var2 = CollectionsKt.single(var0);
         }

         return var2;
      } else {
         throw (Throwable)(new IllegalStateException("At least one Annotations object expected".toString()));
      }
   }

   private static final EnhancementResult<ClassifierDescriptor> enhanceMutability(
      ClassifierDescriptor var0, JavaTypeQualifiers var1, TypeComponentPosition var2
   ) {
      if (!TypeComponentPositionKt.shouldEnhance(var2)) {
         return noChange(var0);
      } else if (!(var0 instanceof ClassDescriptor)) {
         return noChange(var0);
      } else {
         JavaToKotlinClassMapper var4 = JavaToKotlinClassMapper.INSTANCE;
         MutabilityQualifier var5 = var1.getMutability();
         int var3;
         if (var5 == null) {
            var3 = -1;
         } else {
            var3 = TypeEnhancementKt.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
         }

         if (var3 != 1) {
            if (var3 == 2 && var2 == TypeComponentPosition.FLEXIBLE_UPPER) {
               ClassDescriptor var6 = (ClassDescriptor)var0;
               if (var4.isReadOnly(var6)) {
                  return enhancedMutability(var4.convertReadOnlyToMutable(var6));
               }
            }
         } else if (var2 == TypeComponentPosition.FLEXIBLE_LOWER) {
            ClassDescriptor var7 = (ClassDescriptor)var0;
            if (var4.isMutable(var7)) {
               return enhancedMutability(var4.convertMutableToReadOnly(var7));
            }
         }

         return noChange(var0);
      }
   }

   private static final <T> EnhancementResult<T> enhancedMutability(T var0) {
      return new EnhancementResult<>((T)var0, ENHANCED_MUTABILITY_ANNOTATIONS);
   }

   private static final <T> EnhancementResult<T> enhancedNullability(T var0) {
      return new EnhancementResult<>((T)var0, ENHANCED_NULLABILITY_ANNOTATIONS);
   }

   private static final EnhancementResult<Boolean> getEnhancedNullability(KotlinType var0, JavaTypeQualifiers var1, TypeComponentPosition var2) {
      if (!TypeComponentPositionKt.shouldEnhance(var2)) {
         return noChange(var0.isMarkedNullable());
      } else {
         NullabilityQualifier var5 = var1.getNullability();
         int var3;
         if (var5 == null) {
            var3 = -1;
         } else {
            var3 = TypeEnhancementKt.WhenMappings.$EnumSwitchMapping$1[var5.ordinal()];
         }

         EnhancementResult var4;
         if (var3 != 1) {
            if (var3 != 2) {
               var4 = noChange(var0.isMarkedNullable());
            } else {
               var4 = enhancedNullability(false);
            }
         } else {
            var4 = enhancedNullability(true);
         }

         return var4;
      }
   }

   public static final boolean hasEnhancedNullability(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return TypeEnchancementUtilsKt.hasEnhancedNullability(SimpleClassicTypeSystemContext.INSTANCE, var0);
   }

   private static final <T> EnhancementResult<T> noChange(T var0) {
      return new EnhancementResult<>((T)var0, null);
   }
}

package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class JavaAnnotationMapper {
   private static final Name DEPRECATED_ANNOTATION_MESSAGE;
   public static final JavaAnnotationMapper INSTANCE = new JavaAnnotationMapper();
   private static final Name RETENTION_ANNOTATION_VALUE;
   private static final Name TARGET_ANNOTATION_ALLOWED_TARGETS;
   private static final Map<FqName, FqName> javaToKotlinNameMap = MapsKt.mapOf(
      new Pair[]{
         TuplesKt.to(JvmAnnotationNames.TARGET_ANNOTATION, StandardNames.FqNames.target),
         TuplesKt.to(JvmAnnotationNames.RETENTION_ANNOTATION, StandardNames.FqNames.retention),
         TuplesKt.to(JvmAnnotationNames.DEPRECATED_ANNOTATION, StandardNames.FqNames.deprecated),
         TuplesKt.to(JvmAnnotationNames.REPEATABLE_ANNOTATION, StandardNames.FqNames.repeatable),
         TuplesKt.to(JvmAnnotationNames.DOCUMENTED_ANNOTATION, StandardNames.FqNames.mustBeDocumented)
      }
   );
   private static final Map<FqName, FqName> kotlinToJavaNameMap = MapsKt.mapOf(
      new Pair[]{
         TuplesKt.to(StandardNames.FqNames.target, JvmAnnotationNames.TARGET_ANNOTATION),
         TuplesKt.to(StandardNames.FqNames.retention, JvmAnnotationNames.RETENTION_ANNOTATION),
         TuplesKt.to(StandardNames.FqNames.repeatable, JvmAnnotationNames.REPEATABLE_ANNOTATION),
         TuplesKt.to(StandardNames.FqNames.mustBeDocumented, JvmAnnotationNames.DOCUMENTED_ANNOTATION)
      }
   );

   static {
      Name var0 = Name.identifier("message");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"message\")");
      DEPRECATED_ANNOTATION_MESSAGE = var0;
      var0 = Name.identifier("allowedTargets");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"allowedTargets\")");
      TARGET_ANNOTATION_ALLOWED_TARGETS = var0;
      var0 = Name.identifier("value");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"value\")");
      RETENTION_ANNOTATION_VALUE = var0;
   }

   private JavaAnnotationMapper() {
   }

   public final AnnotationDescriptor findMappedJavaAnnotation(FqName var1, JavaAnnotationOwner var2, LazyJavaResolverContext var3) {
      Intrinsics.checkNotNullParameter(var1, "kotlinName");
      Intrinsics.checkNotNullParameter(var2, "annotationOwner");
      Intrinsics.checkNotNullParameter(var3, "c");
      if (Intrinsics.areEqual(var1, StandardNames.FqNames.deprecated)) {
         FqName var4 = JvmAnnotationNames.DEPRECATED_ANNOTATION;
         Intrinsics.checkNotNullExpressionValue(var4, "DEPRECATED_ANNOTATION");
         JavaAnnotation var7 = var2.findAnnotation(var4);
         if (var7 != null || var2.isDeprecatedInJavaDoc()) {
            return new JavaDeprecatedAnnotationDescriptor(var7, var3);
         }
      }

      FqName var8 = kotlinToJavaNameMap.get(var1);
      AnnotationDescriptor var5 = null;
      if (var8 != null) {
         JavaAnnotation var6 = var2.findAnnotation(var8);
         if (var6 != null) {
            var5 = mapOrResolveJavaAnnotation$default(INSTANCE, var6, var3, false, 4, null);
         }
      }

      return var5;
   }

   public final Name getDEPRECATED_ANNOTATION_MESSAGE$descriptors_jvm() {
      return DEPRECATED_ANNOTATION_MESSAGE;
   }

   public final Name getRETENTION_ANNOTATION_VALUE$descriptors_jvm() {
      return RETENTION_ANNOTATION_VALUE;
   }

   public final Name getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm() {
      return TARGET_ANNOTATION_ALLOWED_TARGETS;
   }

   public final AnnotationDescriptor mapOrResolveJavaAnnotation(JavaAnnotation var1, LazyJavaResolverContext var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      Intrinsics.checkNotNullParameter(var2, "c");
      ClassId var4 = var1.getClassId();
      AnnotationDescriptor var5;
      if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.TARGET_ANNOTATION))) {
         var5 = new JavaTargetAnnotationDescriptor(var1, var2);
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.RETENTION_ANNOTATION))) {
         var5 = new JavaRetentionAnnotationDescriptor(var1, var2);
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.REPEATABLE_ANNOTATION))) {
         var5 = new JavaAnnotationDescriptor(var2, var1, StandardNames.FqNames.repeatable);
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.DOCUMENTED_ANNOTATION))) {
         var5 = new JavaAnnotationDescriptor(var2, var1, StandardNames.FqNames.mustBeDocumented);
      } else if (Intrinsics.areEqual(var4, ClassId.topLevel(JvmAnnotationNames.DEPRECATED_ANNOTATION))) {
         var5 = null;
      } else {
         var5 = new LazyJavaAnnotationDescriptor(var2, var1, var3);
      }

      return var5;
   }
}

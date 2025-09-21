package kotlin.reflect.jvm.internal.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class SpecialJvmAnnotations {
   public static final SpecialJvmAnnotations INSTANCE = new SpecialJvmAnnotations();
   private static final Set<ClassId> SPECIAL_ANNOTATIONS;

   static {
      Iterable var1 = CollectionsKt.listOf(
         new FqName[]{
            JvmAnnotationNames.METADATA_FQ_NAME,
            JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION,
            JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION,
            JvmAnnotationNames.TARGET_ANNOTATION,
            JvmAnnotationNames.RETENTION_ANNOTATION,
            JvmAnnotationNames.DOCUMENTED_ANNOTATION
         }
      );
      Collection var0 = new LinkedHashSet();
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         var0.add(ClassId.topLevel((FqName)var2.next()));
      }

      SPECIAL_ANNOTATIONS = (Set<ClassId>)var0;
   }

   private SpecialJvmAnnotations() {
   }

   public final Set<ClassId> getSPECIAL_ANNOTATIONS() {
      return SPECIAL_ANNOTATIONS;
   }
}

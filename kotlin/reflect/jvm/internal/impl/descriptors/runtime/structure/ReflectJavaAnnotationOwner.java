package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface ReflectJavaAnnotationOwner extends JavaAnnotationOwner {
   AnnotatedElement getElement();

   public static final class DefaultImpls {
      public static ReflectJavaAnnotation findAnnotation(ReflectJavaAnnotationOwner var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "fqName");
         AnnotatedElement var2 = var0.getElement();
         ReflectJavaAnnotation var3 = null;
         if (var2 != null) {
            Annotation[] var4 = var2.getDeclaredAnnotations();
            if (var4 != null) {
               var3 = ReflectJavaAnnotationOwnerKt.findAnnotation(var4, var1);
            }
         }

         return var3;
      }

      public static List<ReflectJavaAnnotation> getAnnotations(ReflectJavaAnnotationOwner var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         AnnotatedElement var1 = var0.getElement();
         Annotation[] var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getDeclaredAnnotations();
         }

         List var3;
         if (var2 == null) {
            var3 = CollectionsKt.emptyList();
         } else {
            var3 = ReflectJavaAnnotationOwnerKt.getAnnotations(var2);
         }

         return var3;
      }

      public static boolean isDeprecatedInJavaDoc(ReflectJavaAnnotationOwner var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }
   }
}

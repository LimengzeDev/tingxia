package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class ReflectJavaAnnotationArgument implements JavaAnnotationArgument {
   public static final ReflectJavaAnnotationArgument.Factory Factory = new ReflectJavaAnnotationArgument.Factory(null);
   private final Name name;

   public ReflectJavaAnnotationArgument(Name var1) {
      this.name = var1;
   }

   @Override
   public Name getName() {
      return this.name;
   }

   public static final class Factory {
      private Factory() {
      }

      public final ReflectJavaAnnotationArgument create(Object var1, Name var2) {
         Intrinsics.checkNotNullParameter(var1, "value");
         if (ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(var1.getClass())) {
            var1 = new ReflectJavaEnumValueAnnotationArgument(var2, (Enum<?>)var1);
         } else if (var1 instanceof Annotation) {
            var1 = new ReflectJavaAnnotationAsAnnotationArgument(var2, (Annotation)var1);
         } else if (var1 instanceof Object[]) {
            var1 = new ReflectJavaArrayAnnotationArgument(var2, (Object[])var1);
         } else if (var1 instanceof Class) {
            var1 = new ReflectJavaClassObjectAnnotationArgument(var2, (Class<?>)var1);
         } else {
            var1 = new ReflectJavaLiteralAnnotationArgument(var2, var1);
         }

         return var1;
      }
   }
}

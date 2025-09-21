package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaAnnotation extends ReflectJavaElement implements JavaAnnotation {
   private final Annotation annotation;

   public ReflectJavaAnnotation(Annotation var1) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      super();
      this.annotation = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaAnnotation && Intrinsics.areEqual(this.annotation, ((ReflectJavaAnnotation)var1).annotation)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final Annotation getAnnotation() {
      return this.annotation;
   }

   @Override
   public Collection<JavaAnnotationArgument> getArguments() {
      Method[] var3 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)).getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var3, "annotation.annotationClass.java.declaredMethods");
      Object[] var8 = var3;
      Collection var5 = new ArrayList(var8.length);
      int var2 = var8.length;

      for (int var1 = 0; var1 < var2; var1++) {
         Method var6 = (Method)var8[var1];
         ReflectJavaAnnotationArgument.Factory var4 = ReflectJavaAnnotationArgument.Factory;
         Object var7 = var6.invoke(this.getAnnotation());
         Intrinsics.checkNotNullExpressionValue(var7, "method.invoke(annotation)");
         var5.add(var4.create(var7, Name.identifier(var6.getName())));
      }

      return var5;
   }

   @Override
   public ClassId getClassId() {
      return ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
   }

   @Override
   public int hashCode() {
      return this.annotation.hashCode();
   }

   @Override
   public boolean isFreshlySupportedTypeUseAnnotation() {
      return JavaAnnotation.DefaultImpls.isFreshlySupportedTypeUseAnnotation(this);
   }

   @Override
   public boolean isIdeExternalAnnotation() {
      return JavaAnnotation.DefaultImpls.isIdeExternalAnnotation(this);
   }

   public ReflectJavaClass resolve() {
      return new ReflectJavaClass(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.annotation);
      return var1.toString();
   }
}

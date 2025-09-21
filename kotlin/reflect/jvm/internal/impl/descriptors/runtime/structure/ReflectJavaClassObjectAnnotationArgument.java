package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaClassObjectAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaClassObjectAnnotationArgument {
   private final Class<?> klass;

   public ReflectJavaClassObjectAnnotationArgument(Name var1, Class<?> var2) {
      Intrinsics.checkNotNullParameter(var2, "klass");
      super(var1);
      this.klass = var2;
   }

   @Override
   public JavaType getReferencedType() {
      return ReflectJavaType.Factory.create(this.klass);
   }
}

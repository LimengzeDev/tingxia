package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaPackage extends ReflectJavaElement implements JavaPackage {
   private final FqName fqName;

   public ReflectJavaPackage(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      super();
      this.fqName = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaPackage && Intrinsics.areEqual(this.getFqName(), ((ReflectJavaPackage)var1).getFqName())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public JavaAnnotation findAnnotation(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return null;
   }

   public List<JavaAnnotation> getAnnotations() {
      return CollectionsKt.emptyList();
   }

   @Override
   public Collection<JavaClass> getClasses(Function1<? super Name, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var1, "nameFilter");
      return CollectionsKt.emptyList();
   }

   @Override
   public FqName getFqName() {
      return this.fqName;
   }

   @Override
   public Collection<JavaPackage> getSubPackages() {
      return CollectionsKt.emptyList();
   }

   @Override
   public int hashCode() {
      return this.getFqName().hashCode();
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.getFqName());
      return var1.toString();
   }
}

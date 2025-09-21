package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaTypeParameter extends ReflectJavaElement implements ReflectJavaAnnotationOwner, JavaTypeParameter {
   private final TypeVariable<?> typeVariable;

   public ReflectJavaTypeParameter(TypeVariable<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeVariable");
      super();
      this.typeVariable = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaTypeParameter && Intrinsics.areEqual(this.typeVariable, ((ReflectJavaTypeParameter)var1).typeVariable)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public ReflectJavaAnnotation findAnnotation(FqName var1) {
      return ReflectJavaAnnotationOwner.DefaultImpls.findAnnotation(this, var1);
   }

   public List<ReflectJavaAnnotation> getAnnotations() {
      return ReflectJavaAnnotationOwner.DefaultImpls.getAnnotations(this);
   }

   @Override
   public AnnotatedElement getElement() {
      TypeVariable var1 = this.typeVariable;
      AnnotatedElement var2;
      if (var1 instanceof AnnotatedElement) {
         var2 = var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public Name getName() {
      Name var1 = Name.identifier(this.typeVariable.getName());
      Intrinsics.checkNotNullExpressionValue(var1, "identifier(typeVariable.name)");
      return var1;
   }

   public List<ReflectJavaClassifierType> getUpperBounds() {
      Type[] var3 = this.typeVariable.getBounds();
      Intrinsics.checkNotNullExpressionValue(var3, "typeVariable.bounds");
      Object[] var5 = var3;
      Collection var4 = new ArrayList(var5.length);
      int var2 = var5.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var4.add(new ReflectJavaClassifierType((Type)var5[var1]));
      }

      List var8 = (List)var4;
      ReflectJavaClassifierType var6 = CollectionsKt.singleOrNull(var8);
      Type var7;
      if (var6 == null) {
         var7 = null;
      } else {
         var7 = var6.getReflectType();
      }

      return Intrinsics.areEqual(var7, Object.class) ? CollectionsKt.emptyList() : var8;
   }

   @Override
   public int hashCode() {
      return this.typeVariable.hashCode();
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.typeVariable);
      return var1.toString();
   }
}

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;

public abstract class ReflectJavaMember extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaMember {
   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaMember && Intrinsics.areEqual(this.getMember(), ((ReflectJavaMember)var1).getMember())) {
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

   public ReflectJavaClass getContainingClass() {
      Class var1 = this.getMember().getDeclaringClass();
      Intrinsics.checkNotNullExpressionValue(var1, "member.declaringClass");
      return new ReflectJavaClass(var1);
   }

   @Override
   public AnnotatedElement getElement() {
      return (AnnotatedElement)this.getMember();
   }

   public abstract Member getMember();

   @Override
   public int getModifiers() {
      return this.getMember().getModifiers();
   }

   @Override
   public Name getName() {
      String var1 = this.getMember().getName();
      Name var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = Name.identifier(var1);
      }

      Name var2 = var3;
      if (var3 == null) {
         var2 = SpecialNames.NO_NAME_PROVIDED;
         Intrinsics.checkNotNullExpressionValue(var2, "NO_NAME_PROVIDED");
      }

      return var2;
   }

   protected final List<JavaValueParameter> getValueParameters(Type[] var1, Annotation[][] var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "parameterTypes");
      Intrinsics.checkNotNullParameter(var2, "parameterAnnotations");
      ArrayList var11 = new ArrayList(var1.length);
      List var10 = Java8ParameterNamesLoader.INSTANCE.loadParameterNames(this.getMember());
      Integer var9;
      if (var10 == null) {
         var9 = null;
      } else {
         var9 = var10.size();
      }

      int var4;
      if (var9 == null) {
         var4 = 0;
      } else {
         var4 = var9 - var1.length;
      }

      int var7 = var1.length - 1;
      if (var7 >= 0) {
         int var5 = 0;

         while (true) {
            int var6 = var5 + 1;
            ReflectJavaType var12 = ReflectJavaType.Factory.create(var1[var5]);
            String var14;
            if (var10 == null) {
               var14 = null;
            } else {
               var14 = CollectionsKt.getOrNull(var10, var5 + var4);
               if (var14 == null) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append("No parameter with index ");
                  var13.append(var5);
                  var13.append('+');
                  var13.append(var4);
                  var13.append(" (name=");
                  var13.append(this.getName());
                  var13.append(" type=");
                  var13.append(var12);
                  var13.append(") in ");
                  var13.append(var10);
                  var13.append("@ReflectJavaMember");
                  throw (Throwable)(new IllegalStateException(var13.toString().toString()));
               }
            }

            boolean var8;
            if (var3 && var5 == ArraysKt.getLastIndex(var1)) {
               var8 = true;
            } else {
               var8 = false;
            }

            var11.add(new ReflectJavaValueParameter(var12, var2[var5], var14, var8));
            if (var6 > var7) {
               break;
            }

            var5 = var6;
         }
      }

      return var11;
   }

   @Override
   public Visibility getVisibility() {
      return ReflectJavaModifierListOwner.DefaultImpls.getVisibility(this);
   }

   @Override
   public int hashCode() {
      return this.getMember().hashCode();
   }

   @Override
   public boolean isAbstract() {
      return ReflectJavaModifierListOwner.DefaultImpls.isAbstract(this);
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return ReflectJavaAnnotationOwner.DefaultImpls.isDeprecatedInJavaDoc(this);
   }

   @Override
   public boolean isFinal() {
      return ReflectJavaModifierListOwner.DefaultImpls.isFinal(this);
   }

   @Override
   public boolean isStatic() {
      return ReflectJavaModifierListOwner.DefaultImpls.isStatic(this);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.getMember());
      return var1.toString();
   }
}

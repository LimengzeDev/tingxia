package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaValueParameter;

public final class ReflectJavaMethod extends ReflectJavaMember implements JavaMethod {
   private final Method member;

   public ReflectJavaMethod(Method var1) {
      Intrinsics.checkNotNullParameter(var1, "member");
      super();
      this.member = var1;
   }

   @Override
   public JavaAnnotationArgument getAnnotationParameterDefaultValue() {
      Object var2 = this.getMember().getDefaultValue();
      ReflectJavaAnnotationArgument var1 = null;
      if (var2 != null) {
         var1 = ReflectJavaAnnotationArgument.Factory.create(var2, null);
      }

      return var1;
   }

   @Override
   public boolean getHasAnnotationParameterDefaultValue() {
      return JavaMethod.DefaultImpls.getHasAnnotationParameterDefaultValue(this);
   }

   public Method getMember() {
      return this.member;
   }

   public ReflectJavaType getReturnType() {
      ReflectJavaType.Factory var2 = ReflectJavaType.Factory;
      Type var1 = this.getMember().getGenericReturnType();
      Intrinsics.checkNotNullExpressionValue(var1, "member.genericReturnType");
      return var2.create(var1);
   }

   @Override
   public List<ReflectJavaTypeParameter> getTypeParameters() {
      TypeVariable[] var3 = this.getMember().getTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var3, "member.typeParameters");
      Object[] var4 = var3;
      Collection var5 = new ArrayList(var4.length);
      int var2 = var4.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var5.add(new ReflectJavaTypeParameter((TypeVariable<?>)var4[var1]));
      }

      return (List<ReflectJavaTypeParameter>)var5;
   }

   @Override
   public List<JavaValueParameter> getValueParameters() {
      Type[] var1 = this.getMember().getGenericParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var1, "member.genericParameterTypes");
      Annotation[][] var2 = this.getMember().getParameterAnnotations();
      Intrinsics.checkNotNullExpressionValue(var2, "member.parameterAnnotations");
      return this.getValueParameters(var1, var2, this.getMember().isVarArgs());
   }
}

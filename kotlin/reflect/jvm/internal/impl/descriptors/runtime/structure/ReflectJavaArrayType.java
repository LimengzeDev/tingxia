package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayType;

public final class ReflectJavaArrayType extends ReflectJavaType implements JavaArrayType {
   private final Collection<JavaAnnotation> annotations;
   private final ReflectJavaType componentType;
   private final boolean isDeprecatedInJavaDoc;
   private final Type reflectType;

   public ReflectJavaArrayType(Type var1) {
      Intrinsics.checkNotNullParameter(var1, "reflectType");
      super();
      this.reflectType = var1;
      Type var2 = this.getReflectType();
      ReflectJavaType var5;
      if (var2 instanceof GenericArrayType) {
         ReflectJavaType.Factory var6 = ReflectJavaType.Factory;
         var2 = ((GenericArrayType)var2).getGenericComponentType();
         Intrinsics.checkNotNullExpressionValue(var2, "genericComponentType");
         var5 = var6.create(var2);
      } else {
         label19: {
            if (var2 instanceof Class) {
               Class var7 = (Class)var2;
               if (var7.isArray()) {
                  ReflectJavaType.Factory var4 = ReflectJavaType.Factory;
                  Class var8 = var7.getComponentType();
                  Intrinsics.checkNotNullExpressionValue(var8, "getComponentType()");
                  var5 = var4.create(var8);
                  break label19;
               }
            }

            StringBuilder var3 = new StringBuilder();
            var3.append("Not an array type (");
            var3.append(this.getReflectType().getClass());
            var3.append("): ");
            var3.append(this.getReflectType());
            throw new IllegalArgumentException(var3.toString());
         }
      }

      this.componentType = var5;
      this.annotations = CollectionsKt.emptyList();
   }

   @Override
   public Collection<JavaAnnotation> getAnnotations() {
      return this.annotations;
   }

   public ReflectJavaType getComponentType() {
      return this.componentType;
   }

   @Override
   protected Type getReflectType() {
      return this.reflectType;
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return this.isDeprecatedInJavaDoc;
   }
}

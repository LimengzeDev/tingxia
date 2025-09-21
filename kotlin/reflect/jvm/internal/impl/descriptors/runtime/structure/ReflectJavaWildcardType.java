package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaWildcardType;

public final class ReflectJavaWildcardType extends ReflectJavaType implements JavaWildcardType {
   private final Collection<JavaAnnotation> annotations;
   private final boolean isDeprecatedInJavaDoc;
   private final WildcardType reflectType;

   public ReflectJavaWildcardType(WildcardType var1) {
      Intrinsics.checkNotNullParameter(var1, "reflectType");
      super();
      this.reflectType = var1;
      this.annotations = CollectionsKt.emptyList();
   }

   @Override
   public Collection<JavaAnnotation> getAnnotations() {
      return this.annotations;
   }

   public ReflectJavaType getBound() {
      Type[] var4 = this.getReflectType().getUpperBounds();
      Type[] var2 = this.getReflectType().getLowerBounds();
      if (var4.length <= 1 && var2.length <= 1) {
         int var1 = var2.length;
         ReflectJavaType.Factory var3 = null;
         ReflectJavaType var6;
         if (var1 == 1) {
            var3 = ReflectJavaType.Factory;
            Intrinsics.checkNotNullExpressionValue(var2, "lowerBounds");
            var2 = ArraysKt.single(var2);
            Intrinsics.checkNotNullExpressionValue(var2, "lowerBounds.single()");
            var6 = var3.create((Type)var2);
         } else {
            var6 = var3;
            if (var4.length == 1) {
               Intrinsics.checkNotNullExpressionValue(var4, "upperBounds");
               Type var9 = ArraysKt.single(var4);
               var6 = var3;
               if (!Intrinsics.areEqual(var9, Object.class)) {
                  ReflectJavaType.Factory var7 = ReflectJavaType.Factory;
                  Intrinsics.checkNotNullExpressionValue(var9, "ub");
                  var6 = var7.create(var9);
               }
            }
         }

         return var6;
      } else {
         throw new UnsupportedOperationException(Intrinsics.stringPlus("Wildcard types with many bounds are not yet supported: ", this.getReflectType()));
      }
   }

   protected WildcardType getReflectType() {
      return this.reflectType;
   }

   @Override
   public boolean isDeprecatedInJavaDoc() {
      return this.isDeprecatedInJavaDoc;
   }

   @Override
   public boolean isExtends() {
      Type[] var1 = this.getReflectType().getUpperBounds();
      Intrinsics.checkNotNullExpressionValue(var1, "reflectType.upperBounds");
      return Intrinsics.areEqual(ArraysKt.firstOrNull(var1), Object.class) ^ true;
   }
}

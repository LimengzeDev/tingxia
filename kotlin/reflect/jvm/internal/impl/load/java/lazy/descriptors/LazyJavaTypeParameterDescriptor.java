package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {
   private final LazyJavaAnnotations annotations;
   private final LazyJavaResolverContext c;
   private final JavaTypeParameter javaTypeParameter;

   public LazyJavaTypeParameterDescriptor(LazyJavaResolverContext var1, JavaTypeParameter var2, int var3, DeclarationDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "javaTypeParameter");
      Intrinsics.checkNotNullParameter(var4, "containingDeclaration");
      super(
         var1.getStorageManager(),
         var4,
         var2.getName(),
         Variance.INVARIANT,
         false,
         var3,
         SourceElement.NO_SOURCE,
         var1.getComponents().getSupertypeLoopChecker()
      );
      this.c = var1;
      this.javaTypeParameter = var2;
      this.annotations = new LazyJavaAnnotations(var1, var2, false, 4, null);
   }

   private final List<KotlinType> computeNotEnhancedBounds() {
      Collection var1 = this.javaTypeParameter.getUpperBounds();
      if (var1.isEmpty()) {
         KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
         SimpleType var6 = this.c.getModule().getBuiltIns().getAnyType();
         Intrinsics.checkNotNullExpressionValue(var6, "c.module.builtIns.anyType");
         SimpleType var8 = this.c.getModule().getBuiltIns().getNullableAnyType();
         Intrinsics.checkNotNullExpressionValue(var8, "c.module.builtIns.nullableAnyType");
         return CollectionsKt.listOf(KotlinTypeFactory.flexibleType(var6, var8));
      } else {
         Iterable var2 = var1;
         var1 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

         for (JavaClassifierType var3 : var2) {
            var1.add(this.c.getTypeResolver().transformJavaType(var3, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, this, 1, null)));
         }

         return (List<KotlinType>)var1;
      }
   }

   public LazyJavaAnnotations getAnnotations() {
      return this.annotations;
   }

   @Override
   protected List<KotlinType> processBoundsWithoutCycles(List<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "bounds");
      return this.c.getComponents().getSignatureEnhancement().enhanceTypeParameterBounds(this, var1, this.c);
   }

   @Override
   protected void reportSupertypeLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   @Override
   protected List<KotlinType> resolveUpperBounds() {
      return this.computeNotEnhancedBounds();
   }
}

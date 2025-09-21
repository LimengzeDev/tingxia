package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.PossiblyExternalAnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public class JavaAnnotationDescriptor implements AnnotationDescriptor, PossiblyExternalAnnotationDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(JavaAnnotationDescriptor.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;"
         )
      )
   };
   private final JavaAnnotationArgument firstArgument;
   private final FqName fqName;
   private final boolean isIdeExternalAnnotation;
   private final SourceElement source;
   private final NotNullLazyValue type$delegate;

   public JavaAnnotationDescriptor(LazyJavaResolverContext var1, JavaAnnotation var2, FqName var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var3, "fqName");
      super();
      this.fqName = var3;
      Object var4 = null;
      JavaSourceElement var8;
      if (var2 == null) {
         var8 = null;
      } else {
         var8 = var1.getComponents().getSourceElementFactory().source(var2);
      }

      SourceElement var9;
      if (var8 == null) {
         var9 = SourceElement.NO_SOURCE;
         Intrinsics.checkNotNullExpressionValue(var9, "NO_SOURCE");
      } else {
         var9 = var8;
      }

      label27: {
         this.source = var9;
         this.type$delegate = var1.getStorageManager().createLazyValue((Function0)(new Function0<SimpleType>(var1, this) {
            final LazyJavaResolverContext $c;
            final JavaAnnotationDescriptor this$0;

            {
               this.$c = var1;
               this.this$0 = var2;
            }

            public final SimpleType invoke() {
               SimpleType var1 = this.$c.getModule().getBuiltIns().getBuiltInClassByFqName(this.this$0.getFqName()).getDefaultType();
               Intrinsics.checkNotNullExpressionValue(var1, "c.module.builtIns.getBuiltInClassByFqName(fqName).defaultType");
               return var1;
            }
         }));
         if (var2 != null) {
            Collection var5 = var2.getArguments();
            if (var5 != null) {
               var6 = CollectionsKt.firstOrNull(var5);
               break label27;
            }
         }

         var6 = null;
      }

      this.firstArgument = var6;
      Boolean var7;
      if (var2 == null) {
         var7 = (Boolean)var4;
      } else {
         var7 = var2.isIdeExternalAnnotation();
      }

      this.isIdeExternalAnnotation = Intrinsics.areEqual(var7, true);
   }

   @Override
   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      return MapsKt.emptyMap();
   }

   protected final JavaAnnotationArgument getFirstArgument() {
      return this.firstArgument;
   }

   @Override
   public FqName getFqName() {
      return this.fqName;
   }

   @Override
   public SourceElement getSource() {
      return this.source;
   }

   public SimpleType getType() {
      return StorageKt.getValue(this.type$delegate, this, $$delegatedProperties[0]);
   }

   @Override
   public boolean isIdeExternalAnnotation() {
      return this.isIdeExternalAnnotation;
   }
}

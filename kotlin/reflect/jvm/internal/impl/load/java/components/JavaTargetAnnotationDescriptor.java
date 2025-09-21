package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaArrayAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;

public final class JavaTargetAnnotationDescriptor extends JavaAnnotationDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(
         new PropertyReference1Impl(
            Reflection.getOrCreateKotlinClass(JavaTargetAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"
         )
      )
   };
   private final NotNullLazyValue allValueArguments$delegate;

   public JavaTargetAnnotationDescriptor(JavaAnnotation var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      Intrinsics.checkNotNullParameter(var2, "c");
      super(var2, var1, StandardNames.FqNames.target);
      this.allValueArguments$delegate = var2.getStorageManager()
         .createLazyValue(
            (Function0)(
               new Function0<Map<Name, ? extends ConstantValue<? extends Object>>>(this) {
                  final JavaTargetAnnotationDescriptor this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Map<Name, ConstantValue<Object>> invoke() {
                     JavaAnnotationArgument var2 = this.this$0.getFirstArgument();
                     boolean var1 = var2 instanceof JavaArrayAnnotationArgument;
                     Object var3 = null;
                     ConstantValue var4;
                     if (var1) {
                        var4 = JavaAnnotationTargetMapper.INSTANCE
                           .mapJavaTargetArguments$descriptors_jvm(((JavaArrayAnnotationArgument)this.this$0.getFirstArgument()).getElements());
                     } else if (var2 instanceof JavaEnumValueAnnotationArgument) {
                        var4 = JavaAnnotationTargetMapper.INSTANCE.mapJavaTargetArguments$descriptors_jvm(CollectionsKt.listOf(this.this$0.getFirstArgument()));
                     } else {
                        var4 = null;
                     }

                     Map var5;
                     if (var4 == null) {
                        var5 = (Map)var3;
                     } else {
                        var5 = MapsKt.mapOf(TuplesKt.to(JavaAnnotationMapper.INSTANCE.getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm(), var4));
                     }

                     if (var5 == null) {
                        var5 = MapsKt.emptyMap();
                     }

                     return var5;
                  }
               }
            )
         );
   }

   @Override
   public Map<Name, ConstantValue<Object>> getAllValueArguments() {
      return StorageKt.getValue(this.allValueArguments$delegate, this, $$delegatedProperties[0]);
   }
}

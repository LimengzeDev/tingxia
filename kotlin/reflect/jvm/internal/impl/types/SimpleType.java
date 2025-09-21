package kotlin.reflect.jvm.internal.impl.types;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt;

public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
   public SimpleType() {
      super(null);
   }

   public abstract SimpleType makeNullableAsSpecified(boolean var1);

   public abstract SimpleType replaceAnnotations(Annotations var1);

   @Override
   public String toString() {
      StringBuilder var3 = new StringBuilder();

      for (AnnotationDescriptor var2 : this.getAnnotations()) {
         StringsKt.append(var3, new String[]{"[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, var2, null, 2, null), "] "});
      }

      var3.append(this.getConstructor());
      if (this.getArguments().isEmpty() ^ true) {
         CollectionsKt.joinTo$default(this.getArguments(), var3, ", ", "<", ">", 0, null, null, 112, null);
      }

      if (this.isMarkedNullable()) {
         var3.append("?");
      }

      String var4 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      return var4;
   }
}

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class AnnotationDescriptorImpl implements AnnotationDescriptor {
   private final KotlinType annotationType;
   private final SourceElement source;
   private final Map<Name, ConstantValue<?>> valueArguments;

   public AnnotationDescriptorImpl(KotlinType var1, Map<Name, ConstantValue<?>> var2, SourceElement var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      super();
      this.annotationType = var1;
      this.valueArguments = var2;
      this.source = var3;
   }

   @Override
   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      Map var1 = this.valueArguments;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public FqName getFqName() {
      return AnnotationDescriptor.DefaultImpls.getFqName(this);
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = this.source;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public KotlinType getType() {
      KotlinType var1 = this.annotationType;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   @Override
   public String toString() {
      return DescriptorRenderer.FQ_NAMES_IN_TYPES.renderAnnotation(this, null);
   }
}

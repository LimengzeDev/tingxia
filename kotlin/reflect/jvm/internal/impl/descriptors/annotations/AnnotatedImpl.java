package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

public class AnnotatedImpl implements Annotated {
   private final Annotations annotations;

   public AnnotatedImpl(Annotations var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.annotations = var1;
   }

   @Override
   public Annotations getAnnotations() {
      Annotations var1 = this.annotations;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }
}

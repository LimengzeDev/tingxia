package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;

public abstract class DeclarationDescriptorImpl extends AnnotatedImpl implements DeclarationDescriptor {
   private final Name name;

   public DeclarationDescriptorImpl(Annotations var1, Name var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super(var1);
      this.name = var2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String toString(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      boolean var3 = false /* VF: Semaphore variable */;

      String var7;
      try {
         var3 = true;
         StringBuilder var6 = new StringBuilder();
         var6.append(DescriptorRenderer.DEBUG_TEXT.render(var0));
         var6.append("[");
         var6.append(var0.getClass().getSimpleName());
         var6.append("@");
         var6.append(Integer.toHexString(System.identityHashCode(var0)));
         var6.append("]");
         var7 = var6.toString();
         var3 = false;
      } finally {
         if (var3) {
            StringBuilder var1 = new StringBuilder();
            var1.append(var0.getClass().getSimpleName());
            var1.append(" ");
            var1.append(var0.getName());
            String var5 = var1.toString();
            if (var5 == null) {
               $$$reportNull$$$0(6);
            }

            return var5;
         }
      }

      if (var7 == null) {
         $$$reportNull$$$0(5);
      }

      return var7;
   }

   @Override
   public Name getName() {
      Name var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   @Override
   public DeclarationDescriptor getOriginal() {
      return this;
   }

   @Override
   public String toString() {
      return toString(this);
   }
}

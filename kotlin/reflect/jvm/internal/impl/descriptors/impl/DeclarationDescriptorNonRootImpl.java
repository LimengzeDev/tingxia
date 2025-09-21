package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class DeclarationDescriptorNonRootImpl extends DeclarationDescriptorImpl implements DeclarationDescriptorNonRoot {
   private final DeclarationDescriptor containingDeclaration;
   private final SourceElement source;

   protected DeclarationDescriptorNonRootImpl(DeclarationDescriptor var1, Annotations var2, Name var3, SourceElement var4) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      super(var2, var3);
      this.containingDeclaration = var1;
      this.source = var4;
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.containingDeclaration;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public DeclarationDescriptorWithSource getOriginal() {
      DeclarationDescriptorWithSource var1 = (DeclarationDescriptorWithSource)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = this.source;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }
}

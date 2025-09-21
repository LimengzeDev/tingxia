package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class ClassDescriptorBase extends AbstractClassDescriptor {
   private final DeclarationDescriptor containingDeclaration;
   private final boolean isExternal;
   private final SourceElement source;

   protected ClassDescriptorBase(StorageManager var1, DeclarationDescriptor var2, Name var3, SourceElement var4, boolean var5) {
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

      super(var1, var3);
      this.containingDeclaration = var2;
      this.source = var4;
      this.isExternal = var5;
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.containingDeclaration;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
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
   public boolean isExternal() {
      return this.isExternal;
   }
}

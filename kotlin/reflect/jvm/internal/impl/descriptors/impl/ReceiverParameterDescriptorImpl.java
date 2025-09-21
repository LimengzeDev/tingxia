package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class ReceiverParameterDescriptorImpl extends AbstractReceiverParameterDescriptor {
   static final boolean $assertionsDisabled = false;
   private final DeclarationDescriptor containingDeclaration;
   private ReceiverValue value;

   public ReceiverParameterDescriptorImpl(DeclarationDescriptor var1, ReceiverValue var2, Annotations var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      super(var3);
      this.containingDeclaration = var1;
      this.value = var2;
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
   public ReceiverValue getValue() {
      ReceiverValue var1 = this.value;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }
}

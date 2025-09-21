package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitClassReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class LazyClassReceiverParameterDescriptor extends AbstractReceiverParameterDescriptor {
   private final ClassDescriptor descriptor;
   private final ImplicitClassReceiver receiverValue;

   public LazyClassReceiverParameterDescriptor(ClassDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(Annotations.Companion.getEMPTY());
      this.descriptor = var1;
      this.receiverValue = new ImplicitClassReceiver(var1, null);
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      ClassDescriptor var1 = this.descriptor;
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   @Override
   public ReceiverValue getValue() {
      ImplicitClassReceiver var1 = this.receiverValue;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("class ");
      var1.append(this.descriptor.getName());
      var1.append("::this");
      return var1.toString();
   }
}

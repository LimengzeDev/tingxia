package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class ExtensionReceiver extends AbstractReceiverValue implements ImplicitReceiver {
   private final CallableDescriptor descriptor;

   public ExtensionReceiver(CallableDescriptor var1, KotlinType var2, ReceiverValue var3) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      super(var2, var3);
      this.descriptor = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getType());
      var1.append(": Ext {");
      var1.append(this.descriptor);
      var1.append("}");
      return var1.toString();
   }
}

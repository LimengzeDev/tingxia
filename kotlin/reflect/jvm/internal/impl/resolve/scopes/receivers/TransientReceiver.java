package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TransientReceiver extends AbstractReceiverValue {
   public TransientReceiver(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      this(var1, null);
   }

   private TransientReceiver(KotlinType var1, ReceiverValue var2) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      super(var1, var2);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{Transient} : ");
      var1.append(this.getType());
      return var1.toString();
   }
}

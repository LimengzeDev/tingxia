package kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class AbstractReceiverValue implements ReceiverValue {
   private final ReceiverValue original;
   protected final KotlinType receiverType;

   public AbstractReceiverValue(KotlinType var1, ReceiverValue var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.receiverType = var1;
      Object var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = this;
      }

      this.original = (ReceiverValue)var3;
   }

   @Override
   public KotlinType getType() {
      KotlinType var1 = this.receiverType;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }
}

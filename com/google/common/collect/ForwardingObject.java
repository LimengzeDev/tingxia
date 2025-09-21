package com.google.common.collect;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingObject {
   protected ForwardingObject() {
   }

   protected abstract Object delegate();

   @Override
   public String toString() {
      return this.delegate().toString();
   }
}

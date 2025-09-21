package com.google.common.util.concurrent;

@ElementTypesAreNonnullByDefault
public final class SettableFuture<V> extends AbstractFuture.TrustedFuture<V> {
   private SettableFuture() {
   }

   public static <V> SettableFuture<V> create() {
      return new SettableFuture<>();
   }

   @Override
   public boolean set(@ParametricNullness V var1) {
      return super.set((V)var1);
   }

   @Override
   public boolean setException(Throwable var1) {
      return super.setException(var1);
   }

   @Override
   public boolean setFuture(ListenableFuture<? extends V> var1) {
      return super.setFuture(var1);
   }
}

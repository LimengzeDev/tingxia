package com.google.common.cache;

import com.google.common.base.Preconditions;
import java.util.AbstractMap.SimpleImmutableEntry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class RemovalNotification<K, V> extends SimpleImmutableEntry<K, V> {
   private static final long serialVersionUID = 0L;
   private final RemovalCause cause;

   private RemovalNotification(@CheckForNull K var1, @CheckForNull V var2, RemovalCause var3) {
      super((K)var1, (V)var2);
      this.cause = Preconditions.checkNotNull(var3);
   }

   public static <K, V> RemovalNotification<K, V> create(@CheckForNull K var0, @CheckForNull V var1, RemovalCause var2) {
      return new RemovalNotification<>((K)var0, (V)var1, var2);
   }

   public RemovalCause getCause() {
      return this.cause;
   }

   public boolean wasEvicted() {
      return this.cause.wasEvicted();
   }
}

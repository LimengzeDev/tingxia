package com.google.common.base;

import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class Present<T> extends Optional<T> {
   private static final long serialVersionUID = 0L;
   private final T reference;

   Present(T var1) {
      this.reference = (T)var1;
   }

   @Override
   public Set<T> asSet() {
      return Collections.singleton(this.reference);
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      if (var1 instanceof Present) {
         var1 = var1;
         return this.reference.equals(var1.reference);
      } else {
         return false;
      }
   }

   @Override
   public T get() {
      return this.reference;
   }

   @Override
   public int hashCode() {
      return this.reference.hashCode() + 1502476572;
   }

   @Override
   public boolean isPresent() {
      return true;
   }

   @Override
   public Optional<T> or(Optional<? extends T> var1) {
      Preconditions.checkNotNull(var1);
      return this;
   }

   @Override
   public T or(Supplier<? extends T> var1) {
      Preconditions.checkNotNull(var1);
      return this.reference;
   }

   @Override
   public T or(T var1) {
      Preconditions.checkNotNull(var1, "use Optional.orNull() instead of Optional.or(null)");
      return this.reference;
   }

   @Override
   public T orNull() {
      return this.reference;
   }

   @Override
   public String toString() {
      String var2 = String.valueOf(this.reference);
      StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 13);
      var1.append("Optional.of(");
      var1.append(var2);
      var1.append(")");
      return var1.toString();
   }

   @Override
   public <V> Optional<V> transform(Function<? super T, V> var1) {
      return (Optional<V>)(new Present<>(
         Preconditions.checkNotNull(var1.apply(this.reference), "the Function passed to Optional.transform() must not return null.")
      ));
   }
}

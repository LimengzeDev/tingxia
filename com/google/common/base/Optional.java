package com.google.common.base;

import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use Optional.of(value) or Optional.absent()")
public abstract class Optional<T> implements Serializable {
   private static final long serialVersionUID = 0L;

   Optional() {
   }

   public static <T> Optional<T> absent() {
      return Absent.withType();
   }

   public static <T> Optional<T> fromNullable(@CheckForNull T var0) {
      if (var0 == null) {
         var0 = absent();
      } else {
         var0 = new Present<>(var0);
      }

      return (Optional<T>)var0;
   }

   public static <T> Optional<T> of(T var0) {
      return new Present<>(Preconditions.checkNotNull((T)var0));
   }

   public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> var0) {
      Preconditions.checkNotNull(var0);
      return new Iterable<T>(var0) {
         final Iterable val$optionals;

         {
            this.val$optionals = var1;
         }

         @Override
         public Iterator<T> iterator() {
            return new AbstractIterator<T>(this) {
               private final Iterator<? extends Optional<? extends T>> iterator;
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
                  this.iterator = Preconditions.checkNotNull(var1.val$optionals.iterator());
               }

               @CheckForNull
               @Override
               protected T computeNext() {
                  while (this.iterator.hasNext()) {
                     Optional var1 = this.iterator.next();
                     if (var1.isPresent()) {
                        return (T)var1.get();
                     }
                  }

                  return (T)this.endOfData();
               }
            };
         }
      };
   }

   public abstract Set<T> asSet();

   @Override
   public abstract boolean equals(@CheckForNull Object var1);

   public abstract T get();

   @Override
   public abstract int hashCode();

   public abstract boolean isPresent();

   public abstract Optional<T> or(Optional<? extends T> var1);

   public abstract T or(Supplier<? extends T> var1);

   public abstract T or(T var1);

   @CheckForNull
   public abstract T orNull();

   @Override
   public abstract String toString();

   public abstract <V> Optional<V> transform(Function<? super T, V> var1);
}

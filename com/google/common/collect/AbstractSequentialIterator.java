package com.google.common.collect;

import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractSequentialIterator<T> extends UnmodifiableIterator<T> {
   @CheckForNull
   private T nextOrNull;

   protected AbstractSequentialIterator(@CheckForNull T var1) {
      this.nextOrNull = (T)var1;
   }

   @CheckForNull
   protected abstract T computeNext(T var1);

   @Override
   public final boolean hasNext() {
      boolean var1;
      if (this.nextOrNull != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final T next() {
      Object var1 = this.nextOrNull;
      if (var1 != null) {
         this.nextOrNull = this.computeNext((T)var1);
         return (T)var1;
      } else {
         throw new NoSuchElementException();
      }
   }
}

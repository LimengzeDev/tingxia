package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DataBufferIterator<T> implements Iterator<T> {
   protected final DataBuffer<T> zaa;
   protected int zab;

   public DataBufferIterator(DataBuffer<T> var1) {
      this.zaa = Preconditions.checkNotNull(var1);
      this.zab = -1;
   }

   @Override
   public final boolean hasNext() {
      return this.zab < this.zaa.getCount() - 1;
   }

   @Override
   public T next() {
      if (this.hasNext()) {
         DataBuffer var4 = this.zaa;
         int var3 = this.zab + 1;
         this.zab = var3;
         return (T)var4.get(var3);
      } else {
         int var1 = this.zab;
         StringBuilder var2 = new StringBuilder(46);
         var2.append("Cannot advance the iterator beyond ");
         var2.append(var1);
         throw new NoSuchElementException(var2.toString());
      }
   }

   @Override
   public final void remove() {
      throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
   }
}

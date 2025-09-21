package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.NoSuchElementException;

public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
   private T zac;

   public SingleRefDataBufferIterator(DataBuffer<T> var1) {
      super(var1);
   }

   @Override
   public final T next() {
      if (this.hasNext()) {
         int var4 = this.zab + 1;
         this.zab = var4;
         if (var4 == 0) {
            StringBuilder var5 = Preconditions.checkNotNull(this.zaa.get(0));
            this.zac = (T)var5;
            if (!(var5 instanceof DataBufferRef)) {
               String var3 = String.valueOf(var5.getClass());
               var5 = new StringBuilder(String.valueOf(var3).length() + 44);
               var5.append("DataBuffer reference of type ");
               var5.append(var3);
               var5.append(" is not movable");
               throw new IllegalStateException(var5.toString());
            }
         } else {
            Preconditions.<DataBufferRef>checkNotNull(this.zac).zaa(this.zab);
         }

         return this.zac;
      } else {
         int var1 = this.zab;
         StringBuilder var2 = new StringBuilder(46);
         var2.append("Cannot advance the iterator beyond ");
         var2.append(var1);
         throw new NoSuchElementException(var2.toString());
      }
   }
}

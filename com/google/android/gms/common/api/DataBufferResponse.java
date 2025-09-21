package com.google.android.gms.common.api;

import android.os.Bundle;
import com.google.android.gms.common.data.AbstractDataBuffer;
import com.google.android.gms.common.data.DataBuffer;
import java.util.Iterator;

public class DataBufferResponse<T, R extends AbstractDataBuffer<T> & Result> extends Response<R> implements DataBuffer<T> {
   public DataBufferResponse() {
   }

   public DataBufferResponse(R var1) {
      super((R)var1);
   }

   @Override
   public final void close() {
      this.getResult().close();
   }

   @Override
   public final T get(int var1) {
      return this.getResult().get(var1);
   }

   @Override
   public final int getCount() {
      return this.getResult().getCount();
   }

   @Override
   public final Bundle getMetadata() {
      return this.getResult().getMetadata();
   }

   @Override
   public final boolean isClosed() {
      return this.getResult().isClosed();
   }

   @Override
   public final Iterator<T> iterator() {
      return this.getResult().iterator();
   }

   @Override
   public final void release() {
      this.getResult().release();
   }

   @Override
   public final Iterator<T> singleRefIterator() {
      return this.getResult().singleRefIterator();
   }
}

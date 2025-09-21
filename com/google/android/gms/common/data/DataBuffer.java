package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.api.Releasable;
import java.io.Closeable;
import java.util.Iterator;

public interface DataBuffer<T> extends Iterable<T>, Releasable, Closeable {
   @Override
   void close();

   T get(int var1);

   int getCount();

   Bundle getMetadata();

   @Deprecated
   boolean isClosed();

   @Override
   Iterator<T> iterator();

   @Override
   void release();

   Iterator<T> singleRefIterator();
}

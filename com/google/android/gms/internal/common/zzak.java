package com.google.android.gms.internal.common;

import java.util.ListIterator;

public abstract class zzak<E> extends zzaj<E> implements ListIterator<E> {
   protected zzak() {
   }

   @Deprecated
   @Override
   public final void add(E var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void set(E var1) {
      throw new UnsupportedOperationException();
   }
}

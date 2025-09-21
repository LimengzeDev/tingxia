package com.google.common.base;

import java.lang.ref.WeakReference;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class FinalizableWeakReference<T> extends WeakReference<T> implements FinalizableReference {
   protected FinalizableWeakReference(@CheckForNull T var1, FinalizableReferenceQueue var2) {
      super((T)var1, var2.queue);
      var2.cleanUp();
   }
}

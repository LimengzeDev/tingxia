package com.google.common.base;

import java.lang.ref.SoftReference;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class FinalizableSoftReference<T> extends SoftReference<T> implements FinalizableReference {
   protected FinalizableSoftReference(@CheckForNull T var1, FinalizableReferenceQueue var2) {
      super((T)var1, var2.queue);
      var2.cleanUp();
   }
}

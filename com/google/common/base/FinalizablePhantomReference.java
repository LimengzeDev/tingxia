package com.google.common.base;

import java.lang.ref.PhantomReference;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class FinalizablePhantomReference<T> extends PhantomReference<T> implements FinalizableReference {
   protected FinalizablePhantomReference(@CheckForNull T var1, FinalizableReferenceQueue var2) {
      super((T)var1, var2.queue);
      var2.cleanUp();
   }
}

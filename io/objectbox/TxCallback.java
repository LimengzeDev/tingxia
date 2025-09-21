package io.objectbox;

import javax.annotation.Nullable;

public interface TxCallback<T> {
   void txFinished(@Nullable T var1, @Nullable Throwable var2);
}

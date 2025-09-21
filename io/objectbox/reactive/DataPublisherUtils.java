package io.objectbox.reactive;

import java.util.Set;

public class DataPublisherUtils {
   public static <T> void removeObserverFromCopyOnWriteSet(Set<DataObserver<T>> var0, DataObserver<T> var1) {
      if (var0 != null) {
         for (DataObserver var3 : var0) {
            if (var3.equals(var1)) {
               var0.remove(var3);
            } else if (var3 instanceof DelegatingObserver) {
               DataObserver var2 = var3;

               while (var2 instanceof DelegatingObserver) {
                  var2 = ((DelegatingObserver)var2).getObserverDelegate();
               }

               if (var2 == null || var2.equals(var1)) {
                  var0.remove(var3);
               }
            }
         }
      }
   }
}

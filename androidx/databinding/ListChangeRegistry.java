package androidx.databinding;

import androidx.core.util.Pools;

public class ListChangeRegistry extends CallbackRegistry<ObservableList.OnListChangedCallback, ObservableList, ListChangeRegistry.ListChanges> {
   private static final int ALL = 0;
   private static final int CHANGED = 1;
   private static final int INSERTED = 2;
   private static final int MOVED = 3;
   private static final CallbackRegistry.NotifierCallback<ObservableList.OnListChangedCallback, ObservableList, ListChangeRegistry.ListChanges> NOTIFIER_CALLBACK = new CallbackRegistry.NotifierCallback<ObservableList.OnListChangedCallback, ObservableList, ListChangeRegistry.ListChanges>() {
      public void onNotifyCallback(ObservableList.OnListChangedCallback var1, ObservableList var2, int var3, ListChangeRegistry.ListChanges var4) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 4) {
                     var1.onChanged(var2);
                  } else {
                     var1.onItemRangeRemoved(var2, var4.start, var4.count);
                  }
               } else {
                  var1.onItemRangeMoved(var2, var4.start, var4.to, var4.count);
               }
            } else {
               var1.onItemRangeInserted(var2, var4.start, var4.count);
            }
         } else {
            var1.onItemRangeChanged(var2, var4.start, var4.count);
         }
      }
   };
   private static final int REMOVED = 4;
   private static final Pools.SynchronizedPool<ListChangeRegistry.ListChanges> sListChanges = new Pools.SynchronizedPool<>(10);

   public ListChangeRegistry() {
      super(NOTIFIER_CALLBACK);
   }

   private static ListChangeRegistry.ListChanges acquire(int var0, int var1, int var2) {
      ListChangeRegistry.ListChanges var4 = sListChanges.acquire();
      ListChangeRegistry.ListChanges var3 = var4;
      if (var4 == null) {
         var3 = new ListChangeRegistry.ListChanges();
      }

      var3.start = var0;
      var3.to = var1;
      var3.count = var2;
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void notifyCallbacks(ObservableList var1, int var2, ListChangeRegistry.ListChanges var3) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            try {
               super.notifyCallbacks(var1, var2, var3);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            if (var3 == null) {
               break label55;
            }

            label50:
            try {
               sListChanges.release(var3);
               break label55;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label50;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
   }

   public void notifyChanged(ObservableList var1) {
      this.notifyCallbacks(var1, 0, null);
   }

   public void notifyChanged(ObservableList var1, int var2, int var3) {
      this.notifyCallbacks(var1, 1, acquire(var2, 0, var3));
   }

   public void notifyInserted(ObservableList var1, int var2, int var3) {
      this.notifyCallbacks(var1, 2, acquire(var2, 0, var3));
   }

   public void notifyMoved(ObservableList var1, int var2, int var3, int var4) {
      this.notifyCallbacks(var1, 3, acquire(var2, var3, var4));
   }

   public void notifyRemoved(ObservableList var1, int var2, int var3) {
      this.notifyCallbacks(var1, 4, acquire(var2, 0, var3));
   }

   static class ListChanges {
      public int count;
      public int start;
      public int to;
   }
}

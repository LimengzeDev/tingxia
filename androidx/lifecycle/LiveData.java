package androidx.lifecycle;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.SafeIterableMap;
import java.util.Map.Entry;

public abstract class LiveData<T> {
   static final Object NOT_SET = new Object();
   static final int START_VERSION = -1;
   int mActiveCount;
   private boolean mChangingActiveState;
   private volatile Object mData;
   final Object mDataLock = new Object();
   private boolean mDispatchInvalidated;
   private boolean mDispatchingValue;
   private SafeIterableMap<Observer<? super T>, LiveData<T>.ObserverWrapper> mObservers = new SafeIterableMap<>();
   volatile Object mPendingData;
   private final Runnable mPostValueRunnable;
   private int mVersion;

   public LiveData() {
      this.mActiveCount = 0;
      Object var1 = NOT_SET;
      this.mPendingData = var1;
      this.mPostValueRunnable = new Runnable(this) {
         final LiveData this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 04: getfield androidx/lifecycle/LiveData.mDataLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 0e: getfield androidx/lifecycle/LiveData.mPendingData Ljava/lang/Object;
            // 11: astore 2
            // 12: aload 0
            // 13: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 16: getstatic androidx/lifecycle/LiveData.NOT_SET Ljava/lang/Object;
            // 19: putfield androidx/lifecycle/LiveData.mPendingData Ljava/lang/Object;
            // 1c: aload 1
            // 1d: monitorexit
            // 1e: aload 0
            // 1f: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 22: aload 2
            // 23: invokevirtual androidx/lifecycle/LiveData.setValue (Ljava/lang/Object;)V
            // 26: return
            // 27: astore 2
            // 28: aload 1
            // 29: monitorexit
            // 2a: aload 2
            // 2b: athrow
         }
      };
      this.mData = var1;
      this.mVersion = -1;
   }

   public LiveData(T var1) {
      this.mActiveCount = 0;
      this.mPendingData = NOT_SET;
      this.mPostValueRunnable = new Runnable(this) {
         final LiveData this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            //
            // Bytecode:
            // 00: aload 0
            // 01: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 04: getfield androidx/lifecycle/LiveData.mDataLock Ljava/lang/Object;
            // 07: astore 1
            // 08: aload 1
            // 09: monitorenter
            // 0a: aload 0
            // 0b: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 0e: getfield androidx/lifecycle/LiveData.mPendingData Ljava/lang/Object;
            // 11: astore 2
            // 12: aload 0
            // 13: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 16: getstatic androidx/lifecycle/LiveData.NOT_SET Ljava/lang/Object;
            // 19: putfield androidx/lifecycle/LiveData.mPendingData Ljava/lang/Object;
            // 1c: aload 1
            // 1d: monitorexit
            // 1e: aload 0
            // 1f: getfield androidx/lifecycle/LiveData$1.this$0 Landroidx/lifecycle/LiveData;
            // 22: aload 2
            // 23: invokevirtual androidx/lifecycle/LiveData.setValue (Ljava/lang/Object;)V
            // 26: return
            // 27: astore 2
            // 28: aload 1
            // 29: monitorexit
            // 2a: aload 2
            // 2b: athrow
         }
      };
      this.mData = var1;
      this.mVersion = 0;
   }

   static void assertMainThread(String var0) {
      if (!ArchTaskExecutor.getInstance().isMainThread()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot invoke ");
         var1.append(var0);
         var1.append(" on a background thread");
         throw new IllegalStateException(var1.toString());
      }
   }

   private void considerNotify(LiveData<T>.ObserverWrapper var1) {
      if (var1.mActive) {
         if (!var1.shouldBeActive()) {
            var1.activeStateChanged(false);
         } else {
            int var2 = var1.mLastVersion;
            int var3 = this.mVersion;
            if (var2 < var3) {
               var1.mLastVersion = var3;
               var1.mObserver.onChanged((T)this.mData);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void changeActiveCounter(int var1) {
      int var2 = this.mActiveCount;
      this.mActiveCount = var1 + var2;
      if (!this.mChangingActiveState) {
         this.mChangingActiveState = true;

         while (true) {
            int var3;
            label159: {
               Throwable var10000;
               label166: {
                  try {
                     var3 = this.mActiveCount;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label166;
                  }

                  if (var2 == var3) {
                     this.mChangingActiveState = false;
                     return;
                  }

                  boolean var17;
                  if (var2 == 0 && var3 > 0) {
                     var17 = true;
                  } else {
                     var17 = false;
                  }

                  boolean var18;
                  if (var2 > 0 && var3 == 0) {
                     var18 = true;
                  } else {
                     var18 = false;
                  }

                  if (var17) {
                     label150:
                     try {
                        this.onActive();
                     } catch (Throwable var14) {
                        var10000 = var14;
                        boolean var19 = false;
                        break label150;
                     }
                  } else {
                     if (!var18) {
                        break label159;
                     }

                     label152:
                     try {
                        this.onInactive();
                     } catch (Throwable var15) {
                        var10000 = var15;
                        boolean var20 = false;
                        break label152;
                     }
                  }
                  break label159;
               }

               Throwable var4 = var10000;
               this.mChangingActiveState = false;
               throw var4;
            }

            var2 = var3;
         }
      }
   }

   void dispatchingValue(LiveData<T>.ObserverWrapper var1) {
      if (this.mDispatchingValue) {
         this.mDispatchInvalidated = true;
      } else {
         this.mDispatchingValue = true;

         do {
            this.mDispatchInvalidated = false;
            LiveData.ObserverWrapper var2;
            if (var1 != null) {
               this.considerNotify(var1);
               var2 = null;
            } else {
               SafeIterableMap.IteratorWithAdditions var3 = this.mObservers.iteratorWithAdditions();

               while (true) {
                  var2 = var1;
                  if (!var3.hasNext()) {
                     break;
                  }

                  this.considerNotify((LiveData.ObserverWrapper)((Entry)var3.next()).getValue());
                  if (this.mDispatchInvalidated) {
                     var2 = var1;
                     break;
                  }
               }
            }

            var1 = var2;
         } while (this.mDispatchInvalidated);

         this.mDispatchingValue = false;
      }
   }

   public T getValue() {
      Object var1 = this.mData;
      return (T)(var1 != NOT_SET ? var1 : null);
   }

   int getVersion() {
      return this.mVersion;
   }

   public boolean hasActiveObservers() {
      boolean var1;
      if (this.mActiveCount > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasObservers() {
      boolean var1;
      if (this.mObservers.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void observe(LifecycleOwner var1, Observer<? super T> var2) {
      assertMainThread("observe");
      if (var1.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
         LiveData.LifecycleBoundObserver var3 = new LiveData.LifecycleBoundObserver(this, var1, var2);
         LiveData.ObserverWrapper var4 = this.mObservers.putIfAbsent(var2, var3);
         if (var4 != null && !var4.isAttachedTo(var1)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
         } else if (var4 == null) {
            var1.getLifecycle().addObserver(var3);
         }
      }
   }

   public void observeForever(Observer<? super T> var1) {
      assertMainThread("observeForever");
      LiveData.AlwaysActiveObserver var2 = new LiveData.AlwaysActiveObserver(this, var1);
      LiveData.ObserverWrapper var3 = this.mObservers.putIfAbsent(var1, var2);
      if (!(var3 instanceof LiveData.LifecycleBoundObserver)) {
         if (var3 == null) {
            var2.activeStateChanged(true);
         }
      } else {
         throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
      }
   }

   protected void onActive() {
   }

   protected void onInactive() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void postValue(T var1) {
      Object var3 = this.mDataLock;
      synchronized (var3){} // $VF: monitorenter 

      boolean var2;
      label122: {
         Throwable var10000;
         label117: {
            label116: {
               label115: {
                  try {
                     if (this.mPendingData == NOT_SET) {
                        break label115;
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var10001 = false;
                     break label117;
                  }

                  var2 = false;
                  break label116;
               }

               var2 = true;
            }

            label109:
            try {
               this.mPendingData = var1;
               // $VF: monitorexit
               break label122;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label109;
            }
         }

         while (true) {
            var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               continue;
            }
         }
      }

      if (var2) {
         ArchTaskExecutor.getInstance().postToMainThread(this.mPostValueRunnable);
      }
   }

   public void removeObserver(Observer<? super T> var1) {
      assertMainThread("removeObserver");
      LiveData.ObserverWrapper var2 = this.mObservers.remove(var1);
      if (var2 != null) {
         var2.detachObserver();
         var2.activeStateChanged(false);
      }
   }

   public void removeObservers(LifecycleOwner var1) {
      assertMainThread("removeObservers");

      for (Entry var2 : this.mObservers) {
         if (((LiveData.ObserverWrapper)var2.getValue()).isAttachedTo(var1)) {
            this.removeObserver((Observer<? super T>)var2.getKey());
         }
      }
   }

   protected void setValue(T var1) {
      assertMainThread("setValue");
      this.mVersion++;
      this.mData = var1;
      this.dispatchingValue(null);
   }

   private class AlwaysActiveObserver extends LiveData<T>.ObserverWrapper {
      final LiveData this$0;

      AlwaysActiveObserver(Observer<? super T> var1, Observer var2) {
         super(var1, var2);
         this.this$0 = var1;
      }

      @Override
      boolean shouldBeActive() {
         return true;
      }
   }

   class LifecycleBoundObserver extends LiveData<T>.ObserverWrapper implements LifecycleEventObserver {
      final LifecycleOwner mOwner;
      final LiveData this$0;

      LifecycleBoundObserver(LifecycleOwner var1, Observer<? super T> var2, Observer var3) {
         super(var1, var3);
         this.this$0 = var1;
         this.mOwner = var2;
      }

      @Override
      void detachObserver() {
         this.mOwner.getLifecycle().removeObserver(this);
      }

      @Override
      boolean isAttachedTo(LifecycleOwner var1) {
         boolean var2;
         if (this.mOwner == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
         Lifecycle.State var4 = this.mOwner.getLifecycle().getCurrentState();
         if (var4 == Lifecycle.State.DESTROYED) {
            this.this$0.removeObserver(this.mObserver);
         } else {
            Lifecycle.State var5 = null;

            while (var5 != var4) {
               this.activeStateChanged(this.shouldBeActive());
               Lifecycle.State var3 = this.mOwner.getLifecycle().getCurrentState();
               var5 = var4;
               var4 = var3;
            }
         }
      }

      @Override
      boolean shouldBeActive() {
         return this.mOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
      }
   }

   private abstract class ObserverWrapper {
      boolean mActive;
      int mLastVersion;
      final Observer<? super T> mObserver;
      final LiveData this$0;

      ObserverWrapper(Observer<? super T> var1, Observer var2) {
         this.this$0 = var1;
         this.mLastVersion = -1;
         this.mObserver = var2;
      }

      void activeStateChanged(boolean var1) {
         if (var1 != this.mActive) {
            this.mActive = var1;
            LiveData var3 = this.this$0;
            byte var2;
            if (var1) {
               var2 = 1;
            } else {
               var2 = -1;
            }

            var3.changeActiveCounter(var2);
            if (this.mActive) {
               this.this$0.dispatchingValue(this);
            }
         }
      }

      void detachObserver() {
      }

      boolean isAttachedTo(LifecycleOwner var1) {
         return false;
      }

      abstract boolean shouldBeActive();
   }
}

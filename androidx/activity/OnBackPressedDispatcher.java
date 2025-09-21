package androidx.activity;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayDeque;
import java.util.Iterator;

public final class OnBackPressedDispatcher {
   private final Runnable mFallbackOnBackPressed;
   final ArrayDeque<OnBackPressedCallback> mOnBackPressedCallbacks = new ArrayDeque<>();

   public OnBackPressedDispatcher() {
      this(null);
   }

   public OnBackPressedDispatcher(Runnable var1) {
      this.mFallbackOnBackPressed = var1;
   }

   public void addCallback(OnBackPressedCallback var1) {
      this.addCancellableCallback(var1);
   }

   public void addCallback(LifecycleOwner var1, OnBackPressedCallback var2) {
      Lifecycle var3 = var1.getLifecycle();
      if (var3.getCurrentState() != Lifecycle.State.DESTROYED) {
         var2.addCancellable(new OnBackPressedDispatcher.LifecycleOnBackPressedCancellable(this, var3, var2));
      }
   }

   Cancellable addCancellableCallback(OnBackPressedCallback var1) {
      this.mOnBackPressedCallbacks.add(var1);
      OnBackPressedDispatcher.OnBackPressedCancellable var2 = new OnBackPressedDispatcher.OnBackPressedCancellable(this, var1);
      var1.addCancellable(var2);
      return var2;
   }

   public boolean hasEnabledCallbacks() {
      Iterator var1 = this.mOnBackPressedCallbacks.descendingIterator();

      while (var1.hasNext()) {
         if (((OnBackPressedCallback)var1.next()).isEnabled()) {
            return true;
         }
      }

      return false;
   }

   public void onBackPressed() {
      Iterator var1 = this.mOnBackPressedCallbacks.descendingIterator();

      while (var1.hasNext()) {
         OnBackPressedCallback var2 = (OnBackPressedCallback)var1.next();
         if (var2.isEnabled()) {
            var2.handleOnBackPressed();
            return;
         }
      }

      Runnable var3 = this.mFallbackOnBackPressed;
      if (var3 != null) {
         var3.run();
      }
   }

   private class LifecycleOnBackPressedCancellable implements LifecycleEventObserver, Cancellable {
      private Cancellable mCurrentCancellable;
      private final Lifecycle mLifecycle;
      private final OnBackPressedCallback mOnBackPressedCallback;
      final OnBackPressedDispatcher this$0;

      LifecycleOnBackPressedCancellable(OnBackPressedDispatcher var1, Lifecycle var2, OnBackPressedCallback var3) {
         this.this$0 = var1;
         this.mLifecycle = var2;
         this.mOnBackPressedCallback = var3;
         var2.addObserver(this);
      }

      @Override
      public void cancel() {
         this.mLifecycle.removeObserver(this);
         this.mOnBackPressedCallback.removeCancellable(this);
         Cancellable var1 = this.mCurrentCancellable;
         if (var1 != null) {
            var1.cancel();
            this.mCurrentCancellable = null;
         }
      }

      @Override
      public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
         if (var2 == Lifecycle.Event.ON_START) {
            this.mCurrentCancellable = this.this$0.addCancellableCallback(this.mOnBackPressedCallback);
         } else if (var2 == Lifecycle.Event.ON_STOP) {
            Cancellable var3 = this.mCurrentCancellable;
            if (var3 != null) {
               var3.cancel();
            }
         } else if (var2 == Lifecycle.Event.ON_DESTROY) {
            this.cancel();
         }
      }
   }

   private class OnBackPressedCancellable implements Cancellable {
      private final OnBackPressedCallback mOnBackPressedCallback;
      final OnBackPressedDispatcher this$0;

      OnBackPressedCancellable(OnBackPressedDispatcher var1, OnBackPressedCallback var2) {
         this.this$0 = var1;
         this.mOnBackPressedCallback = var2;
      }

      @Override
      public void cancel() {
         this.this$0.mOnBackPressedCallbacks.remove(this.mOnBackPressedCallback);
         this.mOnBackPressedCallback.removeCancellable(this);
      }
   }
}

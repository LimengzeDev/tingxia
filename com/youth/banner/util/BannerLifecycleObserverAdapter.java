package com.youth.banner.util;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.Lifecycle.Event;

public class BannerLifecycleObserverAdapter implements LifecycleObserver {
   private final LifecycleOwner mLifecycleOwner;
   private final BannerLifecycleObserver mObserver;

   public BannerLifecycleObserverAdapter(LifecycleOwner var1, BannerLifecycleObserver var2) {
      this.mLifecycleOwner = var1;
      this.mObserver = var2;
   }

   @OnLifecycleEvent(Event.ON_DESTROY)
   public void onDestroy() {
      LogUtils.i("onDestroy");
      this.mObserver.onDestroy(this.mLifecycleOwner);
   }

   @OnLifecycleEvent(Event.ON_START)
   public void onStart() {
      LogUtils.i("onStart");
      this.mObserver.onStart(this.mLifecycleOwner);
   }

   @OnLifecycleEvent(Event.ON_STOP)
   public void onStop() {
      LogUtils.i("onStop");
      this.mObserver.onStop(this.mLifecycleOwner);
   }
}

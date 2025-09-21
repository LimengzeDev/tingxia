package com.youth.banner.util;

import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;

public interface BannerLifecycleObserver extends LifecycleObserver {
   void onDestroy(LifecycleOwner var1);

   void onStart(LifecycleOwner var1);

   void onStop(LifecycleOwner var1);
}

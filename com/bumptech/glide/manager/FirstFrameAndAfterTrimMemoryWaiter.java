package com.bumptech.glide.manager;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;

final class FirstFrameAndAfterTrimMemoryWaiter implements FrameWaiter, ComponentCallbacks2 {
   public void onConfigurationChanged(Configuration var1) {
   }

   public void onLowMemory() {
      this.onTrimMemory(20);
   }

   public void onTrimMemory(int var1) {
   }

   @Override
   public void registerSelf(Activity var1) {
   }
}

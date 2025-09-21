package com.bumptech.glide.manager;

class ApplicationLifecycle implements Lifecycle {
   @Override
   public void addListener(LifecycleListener var1) {
      var1.onStart();
   }

   @Override
   public void removeListener(LifecycleListener var1) {
   }
}

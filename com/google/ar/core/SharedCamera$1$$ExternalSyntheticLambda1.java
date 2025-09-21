package com.google.ar.core;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice.StateCallback;

// $VF: synthetic class
public final class SharedCamera$1$$ExternalSyntheticLambda1 implements Runnable {
   public StateCallback f$0;
   public CameraDevice f$1;

   @Override
   public final void run() {
      StateCallback var2 = this.f$0;
      CameraDevice var3 = this.f$1;
      int var1 = ah.d;
      var2.onDisconnected(var3);
   }
}

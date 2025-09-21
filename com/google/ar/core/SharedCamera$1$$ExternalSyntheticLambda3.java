package com.google.ar.core;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice.StateCallback;

// $VF: synthetic class
public final class SharedCamera$1$$ExternalSyntheticLambda3 implements Runnable {
   public StateCallback f$0;
   public CameraDevice f$1;
   public int f$2;

   @Override
   public final void run() {
      StateCallback var4 = this.f$0;
      CameraDevice var3 = this.f$1;
      int var2 = this.f$2;
      int var1 = ah.d;
      var4.onError(var3, var2);
   }
}

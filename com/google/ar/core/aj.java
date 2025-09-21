package com.google.ar.core;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.view.Surface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class aj {
   private CameraDevice a = null;
   private final Map b = new HashMap();
   private SurfaceTexture c = null;
   private Surface d = null;

   private aj() {
   }

   public final SurfaceTexture a() {
      return this.c;
   }

   public final CameraDevice b() {
      return this.a;
   }

   public final Surface c() {
      return this.d;
   }

   public final void d(CameraDevice var1) {
      this.a = var1;
   }

   public final void e(String var1, List var2) {
      this.b.put(var1, var2);
   }

   public final void f(Surface var1) {
      this.d = var1;
   }

   public final void g(SurfaceTexture var1) {
      this.c = var1;
   }
}

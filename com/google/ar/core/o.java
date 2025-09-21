package com.google.ar.core;

import java.util.concurrent.atomic.AtomicReference;

final class o implements h {
   final AtomicReference a;

   o(AtomicReference var1) {
      this.a = var1;
   }

   @Override
   public final void a(ArCoreApk.Availability var1) {
      this.a.set(var1);
   }
}

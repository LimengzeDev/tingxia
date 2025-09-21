package com.efs.sdk.net.a.a;

import java.io.ByteArrayOutputStream;

public final class h {
   public final f a;
   public ByteArrayOutputStream b;
   public a c;
   private final String d;

   public h(f var1, String var2) {
      this.a = var1;
      this.d = var2;
   }

   public final boolean a() {
      return this.b != null;
   }

   public final void b() {
      if (!this.a()) {
         throw new IllegalStateException("No body found; has createBodySink been called?");
      }
   }
}

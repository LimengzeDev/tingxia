package com.efs.sdk.net.a.a;

import java.io.FilterOutputStream;
import java.io.OutputStream;

public final class a extends FilterOutputStream {
   private long a;

   public a(OutputStream var1) {
      super(var1);
   }

   @Override
   public final void write(int var1) {
      this.out.write(var1);
      this.a++;
   }

   @Override
   public final void write(byte[] var1) {
      this.write(var1, 0, var1.length);
   }

   @Override
   public final void write(byte[] var1, int var2, int var3) {
      this.out.write(var1, var2, var3);
      this.a += (long)var3;
   }
}

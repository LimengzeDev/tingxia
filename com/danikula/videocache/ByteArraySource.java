package com.danikula.videocache;

import java.io.ByteArrayInputStream;

public class ByteArraySource implements Source {
   private ByteArrayInputStream arrayInputStream;
   private final byte[] data;

   public ByteArraySource(byte[] var1) {
      this.data = var1;
   }

   @Override
   public void close() throws ProxyCacheException {
   }

   @Override
   public long length() throws ProxyCacheException {
      return (long)this.data.length;
   }

   @Override
   public void open(long var1) throws ProxyCacheException {
      ByteArrayInputStream var3 = new ByteArrayInputStream(this.data);
      this.arrayInputStream = var3;
      var3.skip(var1);
   }

   @Override
   public int read(byte[] var1) throws ProxyCacheException {
      return this.arrayInputStream.read(var1, 0, var1.length);
   }
}

package com.danikula.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

public class ByteArrayCache implements Cache {
   private volatile boolean completed;
   private volatile byte[] data;

   public ByteArrayCache() {
      this(new byte[0]);
   }

   public ByteArrayCache(byte[] var1) {
      this.data = Preconditions.checkNotNull(var1);
   }

   @Override
   public void append(byte[] var1, int var2) throws ProxyCacheException {
      Preconditions.checkNotNull(this.data);
      boolean var3;
      if (var2 >= 0 && var2 <= var1.length) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      byte[] var4 = Arrays.copyOf(this.data, this.data.length + var2);
      System.arraycopy(var1, 0, var4, this.data.length, var2);
      this.data = var4;
   }

   @Override
   public long available() throws ProxyCacheException {
      return (long)this.data.length;
   }

   @Override
   public void close() throws ProxyCacheException {
   }

   @Override
   public void complete() {
      this.completed = true;
   }

   @Override
   public boolean isCompleted() {
      return this.completed;
   }

   @Override
   public int read(byte[] var1, long var2, int var4) throws ProxyCacheException {
      if (var2 >= (long)this.data.length) {
         return -1;
      } else if (var2 <= 2147483647L) {
         return new ByteArrayInputStream(this.data).read(var1, (int)var2, var4);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Too long offset for memory cache ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString());
      }
   }
}

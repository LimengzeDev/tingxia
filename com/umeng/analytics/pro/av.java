package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;

public class av extends ByteArrayOutputStream {
   public av() {
   }

   public av(int var1) {
      super(var1);
   }

   public byte[] a() {
      return this.buf;
   }

   public int b() {
      return this.count;
   }
}

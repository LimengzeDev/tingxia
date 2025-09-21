package com.xieqing.yfoo.nativesecurity;

import com.nmmedit.protect.NativeUtil;

public class SecurityRunnable implements Runnable {
   private long ptr;

   static {
      NativeUtil.classes2Init0(672);
   }

   public SecurityRunnable(long var1) {
      this.ptr = var1;
   }

   @Override
   public native void run();
}

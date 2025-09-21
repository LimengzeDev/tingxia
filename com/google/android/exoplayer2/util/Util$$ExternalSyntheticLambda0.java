package com.google.android.exoplayer2.util;

import java.util.concurrent.ThreadFactory;

// $VF: synthetic class
public final class Util$$ExternalSyntheticLambda0 implements ThreadFactory {
   public final String f$0;

   @Override
   public final Thread newThread(Runnable var1) {
      return Util.lambda$newSingleThreadExecutor$0(this.f$0, var1);
   }
}

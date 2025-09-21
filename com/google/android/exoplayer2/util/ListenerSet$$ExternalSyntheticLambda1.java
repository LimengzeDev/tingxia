package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ListenerSet.Event;
import java.util.concurrent.CopyOnWriteArraySet;

// $VF: synthetic class
public final class ListenerSet$$ExternalSyntheticLambda1 implements Runnable {
   public final CopyOnWriteArraySet f$0;
   public final int f$1;
   public final Event f$2;

   @Override
   public final void run() {
      ListenerSet.lambda$queueEvent$0(this.f$0, this.f$1, this.f$2);
   }
}

package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

// $VF: synthetic class
public final class MenuHostHelper$$ExternalSyntheticLambda1 implements LifecycleEventObserver {
   public final MenuHostHelper f$0;
   public final Lifecycle.State f$1;
   public final MenuProvider f$2;

   @Override
   public final void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
      this.f$0.lambda$addMenuProvider$1$MenuHostHelper(this.f$1, this.f$2, var1, var2);
   }
}

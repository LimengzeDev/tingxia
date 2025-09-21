package androidx.core.view;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

// $VF: synthetic class
public final class MenuHostHelper$$ExternalSyntheticLambda0 implements LifecycleEventObserver {
   public final MenuHostHelper f$0;
   public final MenuProvider f$1;

   @Override
   public final void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
      this.f$0.lambda$addMenuProvider$0$MenuHostHelper(this.f$1, var1, var2);
   }
}

package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;

public class ChainReference extends HelperReference {
   protected float mBias = 0.5F;
   protected State.Chain mStyle = State.Chain.SPREAD;

   public ChainReference(State var1, State.Helper var2) {
      super(var1, var2);
   }

   public ChainReference bias(float var1) {
      this.mBias = var1;
      return this;
   }

   public float getBias() {
      return this.mBias;
   }

   public State.Chain getStyle() {
      return State.Chain.SPREAD;
   }

   public ChainReference style(State.Chain var1) {
      this.mStyle = var1;
      return this;
   }
}

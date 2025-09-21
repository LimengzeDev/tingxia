package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.HelperWidget;

public class BarrierReference extends HelperReference {
   private Barrier mBarrierWidget;
   private State.Direction mDirection;
   private int mMargin;

   public BarrierReference(State var1) {
      super(var1, State.Helper.BARRIER);
   }

   @Override
   public void apply() {
      this.getHelperWidget();
      int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Direction[this.mDirection.ordinal()];
      byte var1 = 3;
      if (var2 == 3 || var2 == 4) {
         var1 = 1;
      } else if (var2 != 5) {
         if (var2 != 6) {
            var1 = 0;
         }
      } else {
         var1 = 2;
      }

      this.mBarrierWidget.setBarrierType(var1);
      this.mBarrierWidget.setMargin(this.mMargin);
   }

   @Override
   public HelperWidget getHelperWidget() {
      if (this.mBarrierWidget == null) {
         this.mBarrierWidget = new Barrier();
      }

      return this.mBarrierWidget;
   }

   @Override
   public ConstraintReference margin(int var1) {
      this.mMargin = var1;
      return this;
   }

   @Override
   public ConstraintReference margin(Object var1) {
      this.margin(this.mState.convertDimension(var1));
      return this;
   }

   public void setBarrierDirection(State.Direction var1) {
      this.mDirection = var1;
   }
}

package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;

public class AlignHorizontallyReference extends HelperReference {
   private float mBias = 0.5F;

   public AlignHorizontallyReference(State var1) {
      super(var1, State.Helper.ALIGN_VERTICALLY);
   }

   @Override
   public void apply() {
      for (ConstraintReference var3 : this.mReferences) {
         var3 = this.mState.constraints(var3);
         var3.clearHorizontal();
         if (this.mStartToStart != null) {
            var3.startToStart(this.mStartToStart);
         } else if (this.mStartToEnd != null) {
            var3.startToEnd(this.mStartToEnd);
         } else {
            var3.startToStart(State.PARENT);
         }

         if (this.mEndToStart != null) {
            var3.endToStart(this.mEndToStart);
         } else if (this.mEndToEnd != null) {
            var3.endToEnd(this.mEndToEnd);
         } else {
            var3.endToEnd(State.PARENT);
         }

         float var1 = this.mBias;
         if (var1 != 0.5F) {
            var3.horizontalBias(var1);
         }
      }
   }
}

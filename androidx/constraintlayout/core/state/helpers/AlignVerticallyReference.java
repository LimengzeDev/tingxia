package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;

public class AlignVerticallyReference extends HelperReference {
   private float mBias = 0.5F;

   public AlignVerticallyReference(State var1) {
      super(var1, State.Helper.ALIGN_VERTICALLY);
   }

   @Override
   public void apply() {
      for (ConstraintReference var3 : this.mReferences) {
         var3 = this.mState.constraints(var3);
         var3.clearVertical();
         if (this.mTopToTop != null) {
            var3.topToTop(this.mTopToTop);
         } else if (this.mTopToBottom != null) {
            var3.topToBottom(this.mTopToBottom);
         } else {
            var3.topToTop(State.PARENT);
         }

         if (this.mBottomToTop != null) {
            var3.bottomToTop(this.mBottomToTop);
         } else if (this.mBottomToBottom != null) {
            var3.bottomToBottom(this.mBottomToBottom);
         } else {
            var3.bottomToBottom(State.PARENT);
         }

         float var1 = this.mBias;
         if (var1 != 0.5F) {
            var3.verticalBias(var1);
         }
      }
   }
}

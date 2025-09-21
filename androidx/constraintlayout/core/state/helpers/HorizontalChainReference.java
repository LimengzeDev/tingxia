package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

public class HorizontalChainReference extends ChainReference {
   public HorizontalChainReference(State var1) {
      super(var1, State.Helper.HORIZONTAL_CHAIN);
   }

   @Override
   public void apply() {
      for (Object var2 : this.mReferences) {
         this.mState.constraints(var2).clearHorizontal();
      }

      Iterator var6 = this.mReferences.iterator();
      ConstraintReference var8 = null;
      ConstraintReference var7 = null;

      while (var6.hasNext()) {
         ConstraintReference var4 = (ConstraintReference)var6.next();
         var4 = this.mState.constraints(var4);
         ConstraintReference var5 = var7;
         if (var7 == null) {
            if (this.mStartToStart != null) {
               var4.startToStart(this.mStartToStart).margin(this.mMarginStart);
            } else if (this.mStartToEnd != null) {
               var4.startToEnd(this.mStartToEnd).margin(this.mMarginStart);
            } else if (this.mLeftToLeft != null) {
               var4.startToStart(this.mLeftToLeft).margin(this.mMarginLeft);
            } else if (this.mLeftToRight != null) {
               var4.startToEnd(this.mLeftToRight).margin(this.mMarginLeft);
            } else {
               var4.startToStart(State.PARENT);
            }

            var5 = var4;
         }

         if (var8 != null) {
            var8.endToStart(var4.getKey());
            var4.startToEnd(var8.getKey());
         }

         var8 = var4;
         var7 = var5;
      }

      if (var8 != null) {
         if (this.mEndToStart != null) {
            var8.endToStart(this.mEndToStart).margin(this.mMarginEnd);
         } else if (this.mEndToEnd != null) {
            var8.endToEnd(this.mEndToEnd).margin(this.mMarginEnd);
         } else if (this.mRightToLeft != null) {
            var8.endToStart(this.mRightToLeft).margin(this.mMarginRight);
         } else if (this.mRightToRight != null) {
            var8.endToEnd(this.mRightToRight).margin(this.mMarginRight);
         } else {
            var8.endToEnd(State.PARENT);
         }
      }

      if (var7 != null) {
         if (this.mBias != 0.5F) {
            var7.horizontalBias(this.mBias);
         }

         int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Chain[this.mStyle.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  var7.setHorizontalChainStyle(2);
               }
            } else {
               var7.setHorizontalChainStyle(1);
            }
         } else {
            var7.setHorizontalChainStyle(0);
         }
      }
   }
}

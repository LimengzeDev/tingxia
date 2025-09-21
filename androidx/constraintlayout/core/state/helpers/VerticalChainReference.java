package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.ConstraintReference;
import androidx.constraintlayout.core.state.State;
import java.util.Iterator;

public class VerticalChainReference extends ChainReference {
   public VerticalChainReference(State var1) {
      super(var1, State.Helper.VERTICAL_CHAIN);
   }

   @Override
   public void apply() {
      for (Object var2 : this.mReferences) {
         this.mState.constraints(var2).clearVertical();
      }

      Iterator var6 = this.mReferences.iterator();
      ConstraintReference var7 = null;
      ConstraintReference var8 = null;

      while (var6.hasNext()) {
         Object var4 = var6.next();
         ConstraintReference var5 = this.mState.constraints(var4);
         var4 = var8;
         if (var8 == null) {
            if (this.mTopToTop != null) {
               var5.topToTop(this.mTopToTop);
            } else if (this.mTopToBottom != null) {
               var5.topToBottom(this.mTopToBottom);
            } else {
               var5.topToTop(State.PARENT);
            }

            var4 = var5;
         }

         if (var7 != null) {
            var7.bottomToTop(var5.getKey());
            var5.topToBottom(var7.getKey());
         }

         var7 = var5;
         var8 = (ConstraintReference)var4;
      }

      if (var7 != null) {
         if (this.mBottomToTop != null) {
            var7.bottomToTop(this.mBottomToTop);
         } else if (this.mBottomToBottom != null) {
            var7.bottomToBottom(this.mBottomToBottom);
         } else {
            var7.bottomToBottom(State.PARENT);
         }
      }

      if (var8 != null) {
         if (this.mBias != 0.5F) {
            var8.verticalBias(this.mBias);
         }

         int var1 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Chain[this.mStyle.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 == 3) {
                  var8.setVerticalChainStyle(2);
               }
            } else {
               var8.setVerticalChainStyle(1);
            }
         } else {
            var8.setVerticalChainStyle(0);
         }
      }
   }
}

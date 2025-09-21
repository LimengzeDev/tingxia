package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;

public class Placeholder extends VirtualLayout {
   @Override
   public void addToSolver(LinearSystem var1, boolean var2) {
      super.addToSolver(var1, var2);
      if (this.mWidgetsCount > 0) {
         ConstraintWidget var3 = this.mWidgets[0];
         var3.resetAllConstraints();
         var3.connect(ConstraintAnchor.Type.LEFT, this, ConstraintAnchor.Type.LEFT);
         var3.connect(ConstraintAnchor.Type.RIGHT, this, ConstraintAnchor.Type.RIGHT);
         var3.connect(ConstraintAnchor.Type.TOP, this, ConstraintAnchor.Type.TOP);
         var3.connect(ConstraintAnchor.Type.BOTTOM, this, ConstraintAnchor.Type.BOTTOM);
      }
   }

   @Override
   public void measure(int var1, int var2, int var3, int var4) {
      int var8 = this.getPaddingLeft();
      int var7 = this.getPaddingRight();
      int var5 = this.getPaddingTop();
      int var6 = this.getPaddingBottom();
      boolean var9 = false;
      var7 = var8 + var7 + 0;
      var8 = var5 + var6 + 0;
      var6 = var7;
      var5 = var8;
      if (this.mWidgetsCount > 0) {
         var6 = var7 + this.mWidgets[0].getWidth();
         var5 = var8 + this.mWidgets[0].getHeight();
      }

      var6 = Math.max(this.getMinWidth(), var6);
      var5 = Math.max(this.getMinHeight(), var5);
      if (var1 != 1073741824) {
         if (var1 == Integer.MIN_VALUE) {
            var2 = Math.min(var6, var2);
         } else if (var1 == 0) {
            var2 = var6;
         } else {
            var2 = 0;
         }
      }

      if (var3 != 1073741824) {
         if (var3 == Integer.MIN_VALUE) {
            var4 = Math.min(var5, var4);
         } else if (var3 == 0) {
            var4 = var5;
         } else {
            var4 = 0;
         }
      }

      this.setMeasure(var2, var4);
      this.setWidth(var2);
      this.setHeight(var4);
      if (this.mWidgetsCount > 0) {
         var9 = true;
      }

      this.needsCallbackFromSolver(var9);
   }
}

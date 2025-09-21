package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.HashSet;

public class VirtualLayout extends HelperWidget {
   protected BasicMeasure.Measure mMeasure;
   private int mMeasuredHeight;
   private int mMeasuredWidth;
   BasicMeasure.Measurer mMeasurer;
   private boolean mNeedsCallFromSolver;
   private int mPaddingBottom;
   private int mPaddingEnd;
   private int mPaddingLeft;
   private int mPaddingRight;
   private int mPaddingStart;
   private int mPaddingTop = 0;
   private int mResolvedPaddingLeft;
   private int mResolvedPaddingRight;

   public VirtualLayout() {
      this.mPaddingBottom = 0;
      this.mPaddingLeft = 0;
      this.mPaddingRight = 0;
      this.mPaddingStart = 0;
      this.mPaddingEnd = 0;
      this.mResolvedPaddingLeft = 0;
      this.mResolvedPaddingRight = 0;
      this.mNeedsCallFromSolver = false;
      this.mMeasuredWidth = 0;
      this.mMeasuredHeight = 0;
      this.mMeasure = new BasicMeasure.Measure();
      this.mMeasurer = null;
   }

   public void applyRtl(boolean var1) {
      int var2 = this.mPaddingStart;
      if (var2 > 0 || this.mPaddingEnd > 0) {
         if (var1) {
            this.mResolvedPaddingLeft = this.mPaddingEnd;
            this.mResolvedPaddingRight = var2;
         } else {
            this.mResolvedPaddingLeft = var2;
            this.mResolvedPaddingRight = this.mPaddingEnd;
         }
      }
   }

   public void captureWidgets() {
      for (int var1 = 0; var1 < this.mWidgetsCount; var1++) {
         ConstraintWidget var2 = this.mWidgets[var1];
         if (var2 != null) {
            var2.setInVirtualLayout(true);
         }
      }
   }

   public boolean contains(HashSet<ConstraintWidget> var1) {
      for (int var2 = 0; var2 < this.mWidgetsCount; var2++) {
         if (var1.contains(this.mWidgets[var2])) {
            return true;
         }
      }

      return false;
   }

   public int getMeasuredHeight() {
      return this.mMeasuredHeight;
   }

   public int getMeasuredWidth() {
      return this.mMeasuredWidth;
   }

   public int getPaddingBottom() {
      return this.mPaddingBottom;
   }

   public int getPaddingLeft() {
      return this.mResolvedPaddingLeft;
   }

   public int getPaddingRight() {
      return this.mResolvedPaddingRight;
   }

   public int getPaddingTop() {
      return this.mPaddingTop;
   }

   public void measure(int var1, int var2, int var3, int var4) {
   }

   protected void measure(ConstraintWidget var1, ConstraintWidget.DimensionBehaviour var2, int var3, ConstraintWidget.DimensionBehaviour var4, int var5) {
      while (this.mMeasurer == null && this.getParent() != null) {
         this.mMeasurer = ((ConstraintWidgetContainer)this.getParent()).getMeasurer();
      }

      this.mMeasure.horizontalBehavior = var2;
      this.mMeasure.verticalBehavior = var4;
      this.mMeasure.horizontalDimension = var3;
      this.mMeasure.verticalDimension = var5;
      this.mMeasurer.measure(var1, this.mMeasure);
      var1.setWidth(this.mMeasure.measuredWidth);
      var1.setHeight(this.mMeasure.measuredHeight);
      var1.setHasBaseline(this.mMeasure.measuredHasBaseline);
      var1.setBaselineDistance(this.mMeasure.measuredBaseline);
   }

   protected boolean measureChildren() {
      BasicMeasure.Measurer var4;
      if (this.mParent != null) {
         var4 = ((ConstraintWidgetContainer)this.mParent).getMeasurer();
      } else {
         var4 = null;
      }

      if (var4 == null) {
         return false;
      } else {
         int var1 = 0;

         while (true) {
            int var3 = this.mWidgetsCount;
            boolean var2 = true;
            if (var1 >= var3) {
               return true;
            }

            ConstraintWidget var8 = this.mWidgets[var1];
            if (var8 != null && !(var8 instanceof Guideline)) {
               ConstraintWidget.DimensionBehaviour var6 = var8.getDimensionBehaviour(0);
               ConstraintWidget.DimensionBehaviour var7 = var8.getDimensionBehaviour(1);
               if (var6 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  || var8.mMatchConstraintDefaultWidth == 1
                  || var7 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  || var8.mMatchConstraintDefaultHeight == 1) {
                  var2 = false;
               }

               if (!var2) {
                  ConstraintWidget.DimensionBehaviour var5 = var6;
                  if (var6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var5 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  }

                  var6 = var7;
                  if (var7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  }

                  this.mMeasure.horizontalBehavior = var5;
                  this.mMeasure.verticalBehavior = var6;
                  this.mMeasure.horizontalDimension = var8.getWidth();
                  this.mMeasure.verticalDimension = var8.getHeight();
                  var4.measure(var8, this.mMeasure);
                  var8.setWidth(this.mMeasure.measuredWidth);
                  var8.setHeight(this.mMeasure.measuredHeight);
                  var8.setBaselineDistance(this.mMeasure.measuredBaseline);
               }
            }

            var1++;
         }
      }
   }

   public boolean needSolverPass() {
      return this.mNeedsCallFromSolver;
   }

   protected void needsCallbackFromSolver(boolean var1) {
      this.mNeedsCallFromSolver = var1;
   }

   public void setMeasure(int var1, int var2) {
      this.mMeasuredWidth = var1;
      this.mMeasuredHeight = var2;
   }

   public void setPadding(int var1) {
      this.mPaddingLeft = var1;
      this.mPaddingTop = var1;
      this.mPaddingRight = var1;
      this.mPaddingBottom = var1;
      this.mPaddingStart = var1;
      this.mPaddingEnd = var1;
   }

   public void setPaddingBottom(int var1) {
      this.mPaddingBottom = var1;
   }

   public void setPaddingEnd(int var1) {
      this.mPaddingEnd = var1;
   }

   public void setPaddingLeft(int var1) {
      this.mPaddingLeft = var1;
      this.mResolvedPaddingLeft = var1;
   }

   public void setPaddingRight(int var1) {
      this.mPaddingRight = var1;
      this.mResolvedPaddingRight = var1;
   }

   public void setPaddingStart(int var1) {
      this.mPaddingStart = var1;
      this.mResolvedPaddingLeft = var1;
      this.mResolvedPaddingRight = var1;
   }

   public void setPaddingTop(int var1) {
      this.mPaddingTop = var1;
   }

   @Override
   public void updateConstraints(ConstraintWidgetContainer var1) {
      this.captureWidgets();
   }
}

package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

public class Barrier extends HelperWidget {
   public static final int BOTTOM = 3;
   public static final int LEFT = 0;
   public static final int RIGHT = 1;
   public static final int TOP = 2;
   private static final boolean USE_RELAX_GONE = false;
   private static final boolean USE_RESOLUTION = true;
   private boolean mAllowsGoneWidget;
   private int mBarrierType = 0;
   private int mMargin;
   boolean resolved;

   public Barrier() {
      this.mAllowsGoneWidget = true;
      this.mMargin = 0;
      this.resolved = false;
   }

   public Barrier(String var1) {
      this.mAllowsGoneWidget = true;
      this.mMargin = 0;
      this.resolved = false;
      this.setDebugName(var1);
   }

   @Override
   public void addToSolver(LinearSystem var1, boolean var2) {
      this.mListAnchors[0] = this.mLeft;
      this.mListAnchors[2] = this.mTop;
      this.mListAnchors[1] = this.mRight;
      this.mListAnchors[3] = this.mBottom;

      for (int var3 = 0; var3 < this.mListAnchors.length; var3++) {
         this.mListAnchors[var3].mSolverVariable = var1.createObjectVariable(this.mListAnchors[var3]);
      }

      int var11 = this.mBarrierType;
      if (var11 >= 0 && var11 < 4) {
         ConstraintAnchor var7 = this.mListAnchors[this.mBarrierType];
         if (!this.resolved) {
            this.allSolved();
         }

         if (this.resolved) {
            this.resolved = false;
            var11 = this.mBarrierType;
            if (var11 == 0 || var11 == 1) {
               var1.addEquality(this.mLeft.mSolverVariable, this.mX);
               var1.addEquality(this.mRight.mSolverVariable, this.mX);
            } else if (var11 == 2 || var11 == 3) {
               var1.addEquality(this.mTop.mSolverVariable, this.mY);
               var1.addEquality(this.mBottom.mSolverVariable, this.mY);
            }

            return;
         }

         var11 = 0;

         label180: {
            while (true) {
               if (var11 >= this.mWidgetsCount) {
                  var2 = false;
                  break label180;
               }

               ConstraintWidget var8 = this.mWidgets[var11];
               if (this.mAllowsGoneWidget || var8.allowedInBarrier()) {
                  int var4 = this.mBarrierType;
                  if ((var4 == 0 || var4 == 1)
                     && var8.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var8.mLeft.mTarget != null
                     && var8.mRight.mTarget != null) {
                     break;
                  }

                  var4 = this.mBarrierType;
                  if ((var4 == 2 || var4 == 3)
                     && var8.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var8.mTop.mTarget != null
                     && var8.mBottom.mTarget != null) {
                     break;
                  }
               }

               var11++;
            }

            var2 = true;
         }

         boolean var13;
         if (!this.mLeft.hasCenteredDependents() && !this.mRight.hasCenteredDependents()) {
            var13 = 0;
         } else {
            var13 = 1;
         }

         boolean var18;
         if (!this.mTop.hasCenteredDependents() && !this.mBottom.hasCenteredDependents()) {
            var18 = false;
         } else {
            var18 = true;
         }

         label142: {
            if (!var2) {
               int var5 = this.mBarrierType;
               if (var5 == 0 && var13 || var5 == 2 && var18 || var5 == 1 && var13 || var5 == 3 && var18) {
                  var18 = true;
                  break label142;
               }
            }

            var18 = false;
         }

         var13 = (byte)5;
         if (!var18) {
            var13 = (byte)4;
         }

         for (int var20 = 0; var20 < this.mWidgetsCount; var20++) {
            ConstraintWidget var22 = this.mWidgets[var20];
            if (this.mAllowsGoneWidget || var22.allowedInBarrier()) {
               SolverVariable var9 = var1.createObjectVariable(var22.mListAnchors[this.mBarrierType]);
               var22.mListAnchors[this.mBarrierType].mSolverVariable = var9;
               int var21;
               if (var22.mListAnchors[this.mBarrierType].mTarget != null && var22.mListAnchors[this.mBarrierType].mTarget.mOwner == this) {
                  var21 = var22.mListAnchors[this.mBarrierType].mMargin + 0;
               } else {
                  var21 = 0;
               }

               int var6 = this.mBarrierType;
               if (var6 != 0 && var6 != 2) {
                  var1.addGreaterBarrier(var7.mSolverVariable, var9, this.mMargin + var21, var2);
               } else {
                  var1.addLowerBarrier(var7.mSolverVariable, var9, this.mMargin - var21, var2);
               }

               var1.addEquality(var7.mSolverVariable, var9, this.mMargin + var21, var13);
            }
         }

         var13 = this.mBarrierType;
         if (var13 == 0) {
            var1.addEquality(this.mRight.mSolverVariable, this.mLeft.mSolverVariable, 0, 8);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mRight.mSolverVariable, 0, 4);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mLeft.mSolverVariable, 0, 0);
         } else if (var13 == 1) {
            var1.addEquality(this.mLeft.mSolverVariable, this.mRight.mSolverVariable, 0, 8);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mLeft.mSolverVariable, 0, 4);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mRight.mSolverVariable, 0, 0);
         } else if (var13 == 2) {
            var1.addEquality(this.mBottom.mSolverVariable, this.mTop.mSolverVariable, 0, 8);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mBottom.mSolverVariable, 0, 4);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mTop.mSolverVariable, 0, 0);
         } else if (var13 == 3) {
            var1.addEquality(this.mTop.mSolverVariable, this.mBottom.mSolverVariable, 0, 8);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mTop.mSolverVariable, 0, 4);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mBottom.mSolverVariable, 0, 0);
         }
      }
   }

   public boolean allSolved() {
      int var5 = 0;
      int var2 = 0;
      int var1 = 1;

      while (var2 < this.mWidgetsCount) {
         ConstraintWidget var7 = this.mWidgets[var2];
         boolean var13;
         if (!this.mAllowsGoneWidget && !var7.allowedInBarrier()) {
            var13 = var1;
         } else {
            label115: {
               var13 = this.mBarrierType;
               if (var13 != 0 && var13 != 1 || var7.isResolvedHorizontally()) {
                  int var4 = this.mBarrierType;
                  if (var4 != 2) {
                     var13 = var1;
                     if (var4 != 3) {
                        break label115;
                     }
                  }

                  var13 = var1;
                  if (var7.isResolvedVertically()) {
                     break label115;
                  }
               }

               var13 = 0;
            }
         }

         var2++;
         var1 = var13;
      }

      if (var1 && this.mWidgetsCount > 0) {
         var1 = 0;

         for (boolean var15 = false; var5 < this.mWidgetsCount; var5++) {
            ConstraintWidget var16 = this.mWidgets[var5];
            if (this.mAllowsGoneWidget || var16.allowedInBarrier()) {
               int var14 = var1;
               int var10 = var15;
               if (!var15) {
                  var10 = this.mBarrierType;
                  if (var10 == 0) {
                     var1 = var16.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue();
                  } else if (var10 == 1) {
                     var1 = var16.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue();
                  } else if (var10 == 2) {
                     var1 = var16.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue();
                  } else if (var10 == 3) {
                     var1 = var16.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue();
                  }

                  var10 = 1;
                  var14 = var1;
               }

               int var6 = this.mBarrierType;
               if (var6 == 0) {
                  var1 = Math.min(var14, var16.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue());
                  var15 = (boolean)var10;
               } else if (var6 == 1) {
                  var1 = Math.max(var14, var16.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue());
                  var15 = (boolean)var10;
               } else if (var6 == 2) {
                  var1 = Math.min(var14, var16.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue());
                  var15 = (boolean)var10;
               } else {
                  var1 = var14;
                  var15 = (boolean)var10;
                  if (var6 == 3) {
                     var1 = Math.max(var14, var16.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue());
                     var15 = (boolean)var10;
                  }
               }
            }
         }

         var1 += this.mMargin;
         var2 = this.mBarrierType;
         if (var2 != 0 && var2 != 1) {
            this.setFinalVertical(var1, var1);
         } else {
            this.setFinalHorizontal(var1, var1);
         }

         this.resolved = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean allowedInBarrier() {
      return true;
   }

   @Deprecated
   public boolean allowsGoneWidget() {
      return this.mAllowsGoneWidget;
   }

   @Override
   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      Barrier var3 = (Barrier)var1;
      this.mBarrierType = var3.mBarrierType;
      this.mAllowsGoneWidget = var3.mAllowsGoneWidget;
      this.mMargin = var3.mMargin;
   }

   public boolean getAllowsGoneWidget() {
      return this.mAllowsGoneWidget;
   }

   public int getBarrierType() {
      return this.mBarrierType;
   }

   public int getMargin() {
      return this.mMargin;
   }

   public int getOrientation() {
      int var1 = this.mBarrierType;
      if (var1 == 0 || var1 == 1) {
         return 0;
      } else {
         return var1 != 2 && var1 != 3 ? -1 : 1;
      }
   }

   @Override
   public boolean isResolvedHorizontally() {
      return this.resolved;
   }

   @Override
   public boolean isResolvedVertically() {
      return this.resolved;
   }

   protected void markWidgets() {
      for (int var1 = 0; var1 < this.mWidgetsCount; var1++) {
         ConstraintWidget var3 = this.mWidgets[var1];
         if (this.mAllowsGoneWidget || var3.allowedInBarrier()) {
            int var2 = this.mBarrierType;
            if (var2 == 0 || var2 == 1) {
               var3.setInBarrier(0, true);
            } else if (var2 == 2 || var2 == 3) {
               var3.setInBarrier(1, true);
            }
         }
      }
   }

   public void setAllowsGoneWidget(boolean var1) {
      this.mAllowsGoneWidget = var1;
   }

   public void setBarrierType(int var1) {
      this.mBarrierType = var1;
   }

   public void setMargin(int var1) {
      this.mMargin = var1;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("[Barrier] ");
      var2.append(this.getDebugName());
      var2.append(" {");
      String var5 = var2.toString();

      for (int var1 = 0; var1 < this.mWidgetsCount; var1++) {
         ConstraintWidget var4 = this.mWidgets[var1];
         String var3 = var5;
         if (var1 > 0) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var5);
            var7.append(", ");
            var3 = var7.toString();
         }

         var2 = new StringBuilder();
         var2.append(var3);
         var2.append(var4.getDebugName());
         var5 = var2.toString();
      }

      StringBuilder var8 = new StringBuilder();
      var8.append(var5);
      var8.append("}");
      return var8.toString();
   }
}

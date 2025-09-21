package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

public class VerticalWidgetRun extends WidgetRun {
   public DependencyNode baseline = new DependencyNode(this);
   DimensionDependency baselineDimension = null;

   public VerticalWidgetRun(ConstraintWidget var1) {
      super(var1);
      this.start.type = DependencyNode.Type.TOP;
      this.end.type = DependencyNode.Type.BOTTOM;
      this.baseline.type = DependencyNode.Type.BASELINE;
      this.orientation = 1;
   }

   @Override
   void apply() {
      if (this.widget.measured) {
         this.dimension.resolve(this.widget.getHeight());
      }

      if (!this.dimension.resolved) {
         super.dimensionBehavior = this.widget.getVerticalDimensionBehaviour();
         if (this.widget.hasBaseline()) {
            this.baselineDimension = new BaselineDimensionDependency(this);
         }

         if (super.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
               ConstraintWidget var4 = this.widget.getParent();
               if (var4 != null && var4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
                  int var1 = var4.getHeight();
                  int var3 = this.widget.mTop.getMargin();
                  int var2 = this.widget.mBottom.getMargin();
                  this.addTarget(this.start, var4.verticalRun.start, this.widget.mTop.getMargin());
                  this.addTarget(this.end, var4.verticalRun.end, -this.widget.mBottom.getMargin());
                  this.dimension.resolve(var1 - var3 - var2);
                  return;
               }
            }

            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
               this.dimension.resolve(this.widget.getHeight());
            }
         }
      } else if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
         ConstraintWidget var7 = this.widget.getParent();
         if (var7 != null && var7.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED) {
            this.addTarget(this.start, var7.verticalRun.start, this.widget.mTop.getMargin());
            this.addTarget(this.end, var7.verticalRun.end, -this.widget.mBottom.getMargin());
            return;
         }
      }

      if (this.dimension.resolved && this.widget.measured) {
         if (this.widget.mListAnchors[2].mTarget != null && this.widget.mListAnchors[3].mTarget != null) {
            if (this.widget.isInVerticalChain()) {
               this.start.margin = this.widget.mListAnchors[2].getMargin();
               this.end.margin = -this.widget.mListAnchors[3].getMargin();
            } else {
               DependencyNode var20 = this.getTarget(this.widget.mListAnchors[2]);
               if (var20 != null) {
                  this.addTarget(this.start, var20, this.widget.mListAnchors[2].getMargin());
               }

               var20 = this.getTarget(this.widget.mListAnchors[3]);
               if (var20 != null) {
                  this.addTarget(this.end, var20, -this.widget.mListAnchors[3].getMargin());
               }

               this.start.delegateToWidgetRun = true;
               this.end.delegateToWidgetRun = true;
            }

            if (this.widget.hasBaseline()) {
               this.addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
            }
         } else if (this.widget.mListAnchors[2].mTarget != null) {
            DependencyNode var16 = this.getTarget(this.widget.mListAnchors[2]);
            if (var16 != null) {
               this.addTarget(this.start, var16, this.widget.mListAnchors[2].getMargin());
               this.addTarget(this.end, this.start, this.dimension.value);
               if (this.widget.hasBaseline()) {
                  this.addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
               }
            }
         } else if (this.widget.mListAnchors[3].mTarget != null) {
            DependencyNode var17 = this.getTarget(this.widget.mListAnchors[3]);
            if (var17 != null) {
               this.addTarget(this.end, var17, -this.widget.mListAnchors[3].getMargin());
               this.addTarget(this.start, this.end, -this.dimension.value);
            }

            if (this.widget.hasBaseline()) {
               this.addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
            }
         } else if (this.widget.mListAnchors[4].mTarget != null) {
            DependencyNode var18 = this.getTarget(this.widget.mListAnchors[4]);
            if (var18 != null) {
               this.addTarget(this.baseline, var18, 0);
               this.addTarget(this.start, this.baseline, -this.widget.getBaselineDistance());
               this.addTarget(this.end, this.start, this.dimension.value);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null && this.widget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget == null) {
            DependencyNode var19 = this.widget.getParent().verticalRun.start;
            this.addTarget(this.start, var19, this.widget.getY());
            this.addTarget(this.end, this.start, this.dimension.value);
            if (this.widget.hasBaseline()) {
               this.addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
            }
         }
      } else {
         if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int var6 = this.widget.mMatchConstraintDefaultHeight;
            if (var6 != 2) {
               if (var6 == 3 && !this.widget.isInVerticalChain() && this.widget.mMatchConstraintDefaultWidth != 3) {
                  DimensionDependency var8 = this.widget.horizontalRun.dimension;
                  this.dimension.targets.add(var8);
                  var8.dependencies.add(this.dimension);
                  this.dimension.delegateToWidgetRun = true;
                  this.dimension.dependencies.add(this.start);
                  this.dimension.dependencies.add(this.end);
               }
            } else {
               ConstraintWidget var9 = this.widget.getParent();
               if (var9 != null) {
                  DimensionDependency var10 = var9.verticalRun.dimension;
                  this.dimension.targets.add(var10);
                  var10.dependencies.add(this.dimension);
                  this.dimension.delegateToWidgetRun = true;
                  this.dimension.dependencies.add(this.start);
                  this.dimension.dependencies.add(this.end);
               }
            }
         } else {
            this.dimension.addDependency(this);
         }

         if (this.widget.mListAnchors[2].mTarget != null && this.widget.mListAnchors[3].mTarget != null) {
            if (this.widget.isInVerticalChain()) {
               this.start.margin = this.widget.mListAnchors[2].getMargin();
               this.end.margin = -this.widget.mListAnchors[3].getMargin();
            } else {
               DependencyNode var5 = this.getTarget(this.widget.mListAnchors[2]);
               DependencyNode var15 = this.getTarget(this.widget.mListAnchors[3]);
               if (var5 != null) {
                  var5.addDependency(this);
               }

               if (var15 != null) {
                  var15.addDependency(this);
               }

               this.mRunType = WidgetRun.RunType.CENTER;
            }

            if (this.widget.hasBaseline()) {
               this.addTarget(this.baseline, this.start, 1, this.baselineDimension);
            }
         } else if (this.widget.mListAnchors[2].mTarget != null) {
            DependencyNode var11 = this.getTarget(this.widget.mListAnchors[2]);
            if (var11 != null) {
               this.addTarget(this.start, var11, this.widget.mListAnchors[2].getMargin());
               this.addTarget(this.end, this.start, 1, this.dimension);
               if (this.widget.hasBaseline()) {
                  this.addTarget(this.baseline, this.start, 1, this.baselineDimension);
               }

               if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && this.widget.getDimensionRatio() > 0.0F
                  && this.widget.horizontalRun.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  this.widget.horizontalRun.dimension.dependencies.add(this.dimension);
                  this.dimension.targets.add(this.widget.horizontalRun.dimension);
                  this.dimension.updateDelegate = this;
               }
            }
         } else if (this.widget.mListAnchors[3].mTarget != null) {
            DependencyNode var12 = this.getTarget(this.widget.mListAnchors[3]);
            if (var12 != null) {
               this.addTarget(this.end, var12, -this.widget.mListAnchors[3].getMargin());
               this.addTarget(this.start, this.end, -1, this.dimension);
               if (this.widget.hasBaseline()) {
                  this.addTarget(this.baseline, this.start, 1, this.baselineDimension);
               }
            }
         } else if (this.widget.mListAnchors[4].mTarget != null) {
            DependencyNode var13 = this.getTarget(this.widget.mListAnchors[4]);
            if (var13 != null) {
               this.addTarget(this.baseline, var13, 0);
               this.addTarget(this.start, this.baseline, -1, this.baselineDimension);
               this.addTarget(this.end, this.start, 1, this.dimension);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null) {
            DependencyNode var14 = this.widget.getParent().verticalRun.start;
            this.addTarget(this.start, var14, this.widget.getY());
            this.addTarget(this.end, this.start, 1, this.dimension);
            if (this.widget.hasBaseline()) {
               this.addTarget(this.baseline, this.start, 1, this.baselineDimension);
            }

            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               && this.widget.getDimensionRatio() > 0.0F
               && this.widget.horizontalRun.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               this.widget.horizontalRun.dimension.dependencies.add(this.dimension);
               this.dimension.targets.add(this.widget.horizontalRun.dimension);
               this.dimension.updateDelegate = this;
            }
         }

         if (this.dimension.targets.size() == 0) {
            this.dimension.readyToSolve = true;
         }
      }
   }

   @Override
   public void applyToWidget() {
      if (this.start.resolved) {
         this.widget.setY(this.start.value);
      }
   }

   @Override
   void clear() {
      this.runGroup = null;
      this.start.clear();
      this.end.clear();
      this.baseline.clear();
      this.dimension.clear();
      this.resolved = false;
   }

   @Override
   void reset() {
      this.resolved = false;
      this.start.clear();
      this.start.resolved = false;
      this.end.clear();
      this.end.resolved = false;
      this.baseline.clear();
      this.baseline.resolved = false;
      this.dimension.resolved = false;
   }

   @Override
   boolean supportsWrapComputation() {
      return super.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? super.widget.mMatchConstraintDefaultHeight == 0 : true;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("VerticalRun ");
      var1.append(this.widget.getDebugName());
      return var1.toString();
   }

   @Override
   public void update(Dependency var1) {
      int var4 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 == 3) {
               this.updateRunCenter(var1, this.widget.mTop, this.widget.mBottom, 1);
               return;
            }
         } else {
            this.updateRunEnd(var1);
         }
      } else {
         this.updateRunStart(var1);
      }

      if (this.dimension.readyToSolve && !this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var4 = this.widget.mMatchConstraintDefaultHeight;
         if (var4 != 2) {
            if (var4 == 3 && this.widget.horizontalRun.dimension.resolved) {
               label97: {
                  float var12;
                  label96: {
                     var4 = this.widget.getDimensionRatioSide();
                     float var3;
                     if (var4 != -1) {
                        if (var4 == 0) {
                           var12 = (float)this.widget.horizontalRun.dimension.value * this.widget.getDimensionRatio();
                           break label96;
                        }

                        if (var4 != 1) {
                           var4 = 0;
                           break label97;
                        }

                        var3 = (float)this.widget.horizontalRun.dimension.value;
                        var12 = this.widget.getDimensionRatio();
                     } else {
                        var3 = (float)this.widget.horizontalRun.dimension.value;
                        var12 = this.widget.getDimensionRatio();
                     }

                     var12 = var3 / var12;
                  }

                  var4 = (int)(var12 + 0.5F);
               }

               this.dimension.resolve(var4);
            }
         } else {
            ConstraintWidget var8 = this.widget.getParent();
            if (var8 != null && var8.verticalRun.dimension.resolved) {
               float var13 = this.widget.mMatchConstraintPercentHeight;
               var4 = (int)((float)var8.verticalRun.dimension.value * var13 + 0.5F);
               this.dimension.resolve(var4);
            }
         }
      }

      if (this.start.readyToSolve && this.end.readyToSolve) {
         if (this.start.resolved && this.end.resolved && this.dimension.resolved) {
            return;
         }

         if (!this.dimension.resolved
            && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && this.widget.mMatchConstraintDefaultWidth == 0
            && !this.widget.isInVerticalChain()) {
            DependencyNode var26 = this.start.targets.get(0);
            DependencyNode var11 = this.end.targets.get(0);
            int var24 = var26.value + this.start.margin;
            var4 = var11.value + this.end.margin;
            this.start.resolve(var24);
            this.end.resolve(var4);
            this.dimension.resolve(var4 - var24);
            return;
         }

         if (!this.dimension.resolved
            && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && this.matchConstraintsType == 1
            && this.start.targets.size() > 0
            && this.end.targets.size() > 0) {
            DependencyNode var7 = this.start.targets.get(0);
            DependencyNode var9 = this.end.targets.get(0);
            int var5 = var7.value;
            var4 = this.start.margin;
            var4 = var9.value + this.end.margin - (var5 + var4);
            if (var4 < this.dimension.wrapValue) {
               this.dimension.resolve(var4);
            } else {
               this.dimension.resolve(this.dimension.wrapValue);
            }
         }

         if (!this.dimension.resolved) {
            return;
         }

         if (this.start.targets.size() > 0 && this.end.targets.size() > 0) {
            DependencyNode var25 = this.start.targets.get(0);
            DependencyNode var10 = this.end.targets.get(0);
            int var23 = var25.value + this.start.margin;
            var4 = var10.value + this.end.margin;
            float var14 = this.widget.getVerticalBiasPercent();
            if (var25 == var10) {
               var23 = var25.value;
               var4 = var10.value;
               var14 = 0.5F;
            }

            int var6 = this.dimension.value;
            this.start.resolve((int)((float)var23 + 0.5F + (float)(var4 - var23 - var6) * var14));
            this.end.resolve(this.start.value + this.dimension.value);
         }
      }
   }
}

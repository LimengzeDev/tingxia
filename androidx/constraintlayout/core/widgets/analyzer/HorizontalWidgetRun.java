package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.Helper;

public class HorizontalWidgetRun extends WidgetRun {
   private static int[] tempDimensions = new int[2];

   public HorizontalWidgetRun(ConstraintWidget var1) {
      super(var1);
      this.start.type = DependencyNode.Type.LEFT;
      this.end.type = DependencyNode.Type.RIGHT;
      this.orientation = 0;
   }

   private void computeInsetRatio(int[] var1, int var2, int var3, int var4, int var5, float var6, int var7) {
      var2 = var3 - var2;
      var3 = var5 - var4;
      if (var7 != -1) {
         if (var7 != 0) {
            if (var7 == 1) {
               var3 = (int)((float)var2 * var6 + 0.5F);
               var1[0] = var2;
               var1[1] = var3;
            }
         } else {
            var1[0] = (int)((float)var3 * var6 + 0.5F);
            var1[1] = var3;
         }
      } else {
         var5 = (int)((float)var3 * var6 + 0.5F);
         var4 = (int)((float)var2 / var6 + 0.5F);
         if (var5 <= var2) {
            var1[0] = var5;
            var1[1] = var3;
         } else if (var4 <= var3) {
            var1[0] = var2;
            var1[1] = var4;
         }
      }
   }

   @Override
   void apply() {
      if (this.widget.measured) {
         this.dimension.resolve(this.widget.getWidth());
      }

      if (!this.dimension.resolved) {
         super.dimensionBehavior = this.widget.getHorizontalDimensionBehaviour();
         if (super.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
               ConstraintWidget var4 = this.widget.getParent();
               if (var4 != null
                  && (
                     var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED
                        || var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT
                  )) {
                  int var2 = var4.getWidth();
                  int var3 = this.widget.mLeft.getMargin();
                  int var1 = this.widget.mRight.getMargin();
                  this.addTarget(this.start, var4.horizontalRun.start, this.widget.mLeft.getMargin());
                  this.addTarget(this.end, var4.horizontalRun.end, -this.widget.mRight.getMargin());
                  this.dimension.resolve(var2 - var3 - var1);
                  return;
               }
            }

            if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
               this.dimension.resolve(this.widget.getWidth());
            }
         }
      } else if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_PARENT) {
         ConstraintWidget var7 = this.widget.getParent();
         if (var7 != null
            && (
               var7.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.FIXED
                  || var7.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_PARENT
            )) {
            this.addTarget(this.start, var7.horizontalRun.start, this.widget.mLeft.getMargin());
            this.addTarget(this.end, var7.horizontalRun.end, -this.widget.mRight.getMargin());
            return;
         }
      }

      if (this.dimension.resolved && this.widget.measured) {
         if (this.widget.mListAnchors[0].mTarget != null && this.widget.mListAnchors[1].mTarget != null) {
            if (this.widget.isInHorizontalChain()) {
               this.start.margin = this.widget.mListAnchors[0].getMargin();
               this.end.margin = -this.widget.mListAnchors[1].getMargin();
            } else {
               DependencyNode var18 = this.getTarget(this.widget.mListAnchors[0]);
               if (var18 != null) {
                  this.addTarget(this.start, var18, this.widget.mListAnchors[0].getMargin());
               }

               var18 = this.getTarget(this.widget.mListAnchors[1]);
               if (var18 != null) {
                  this.addTarget(this.end, var18, -this.widget.mListAnchors[1].getMargin());
               }

               this.start.delegateToWidgetRun = true;
               this.end.delegateToWidgetRun = true;
            }
         } else if (this.widget.mListAnchors[0].mTarget != null) {
            DependencyNode var15 = this.getTarget(this.widget.mListAnchors[0]);
            if (var15 != null) {
               this.addTarget(this.start, var15, this.widget.mListAnchors[0].getMargin());
               this.addTarget(this.end, this.start, this.dimension.value);
            }
         } else if (this.widget.mListAnchors[1].mTarget != null) {
            DependencyNode var16 = this.getTarget(this.widget.mListAnchors[1]);
            if (var16 != null) {
               this.addTarget(this.end, var16, -this.widget.mListAnchors[1].getMargin());
               this.addTarget(this.start, this.end, -this.dimension.value);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null && this.widget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget == null) {
            DependencyNode var17 = this.widget.getParent().horizontalRun.start;
            this.addTarget(this.start, var17, this.widget.getX());
            this.addTarget(this.end, this.start, this.dimension.value);
         }
      } else {
         if (this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int var6 = this.widget.mMatchConstraintDefaultWidth;
            if (var6 != 2) {
               if (var6 == 3) {
                  if (this.widget.mMatchConstraintDefaultHeight == 3) {
                     this.start.updateDelegate = this;
                     this.end.updateDelegate = this;
                     this.widget.verticalRun.start.updateDelegate = this;
                     this.widget.verticalRun.end.updateDelegate = this;
                     this.dimension.updateDelegate = this;
                     if (this.widget.isInVerticalChain()) {
                        this.dimension.targets.add(this.widget.verticalRun.dimension);
                        this.widget.verticalRun.dimension.dependencies.add(this.dimension);
                        this.widget.verticalRun.dimension.updateDelegate = this;
                        this.dimension.targets.add(this.widget.verticalRun.start);
                        this.dimension.targets.add(this.widget.verticalRun.end);
                        this.widget.verticalRun.start.dependencies.add(this.dimension);
                        this.widget.verticalRun.end.dependencies.add(this.dimension);
                     } else if (this.widget.isInHorizontalChain()) {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                        this.dimension.dependencies.add(this.widget.verticalRun.dimension);
                     } else {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                     }
                  } else {
                     DimensionDependency var8 = this.widget.verticalRun.dimension;
                     this.dimension.targets.add(var8);
                     var8.dependencies.add(this.dimension);
                     this.widget.verticalRun.start.dependencies.add(this.dimension);
                     this.widget.verticalRun.end.dependencies.add(this.dimension);
                     this.dimension.delegateToWidgetRun = true;
                     this.dimension.dependencies.add(this.start);
                     this.dimension.dependencies.add(this.end);
                     this.start.targets.add(this.dimension);
                     this.end.targets.add(this.dimension);
                  }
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
         }

         if (this.widget.mListAnchors[0].mTarget != null && this.widget.mListAnchors[1].mTarget != null) {
            if (this.widget.isInHorizontalChain()) {
               this.start.margin = this.widget.mListAnchors[0].getMargin();
               this.end.margin = -this.widget.mListAnchors[1].getMargin();
            } else {
               DependencyNode var5 = this.getTarget(this.widget.mListAnchors[0]);
               DependencyNode var14 = this.getTarget(this.widget.mListAnchors[1]);
               if (var5 != null) {
                  var5.addDependency(this);
               }

               if (var14 != null) {
                  var14.addDependency(this);
               }

               this.mRunType = WidgetRun.RunType.CENTER;
            }
         } else if (this.widget.mListAnchors[0].mTarget != null) {
            DependencyNode var11 = this.getTarget(this.widget.mListAnchors[0]);
            if (var11 != null) {
               this.addTarget(this.start, var11, this.widget.mListAnchors[0].getMargin());
               this.addTarget(this.end, this.start, 1, this.dimension);
            }
         } else if (this.widget.mListAnchors[1].mTarget != null) {
            DependencyNode var12 = this.getTarget(this.widget.mListAnchors[1]);
            if (var12 != null) {
               this.addTarget(this.end, var12, -this.widget.mListAnchors[1].getMargin());
               this.addTarget(this.start, this.end, -1, this.dimension);
            }
         } else if (!(this.widget instanceof Helper) && this.widget.getParent() != null) {
            DependencyNode var13 = this.widget.getParent().horizontalRun.start;
            this.addTarget(this.start, var13, this.widget.getX());
            this.addTarget(this.end, this.start, 1, this.dimension);
         }
      }
   }

   @Override
   public void applyToWidget() {
      if (this.start.resolved) {
         this.widget.setX(this.start.value);
      }
   }

   @Override
   void clear() {
      this.runGroup = null;
      this.start.clear();
      this.end.clear();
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
      this.dimension.resolved = false;
   }

   @Override
   boolean supportsWrapComputation() {
      return super.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT ? super.widget.mMatchConstraintDefaultWidth == 0 : true;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HorizontalRun ");
      var1.append(this.widget.getDebugName());
      return var1.toString();
   }

   @Override
   public void update(Dependency var1) {
      int var4 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
      if (var4 != 1) {
         if (var4 != 2) {
            if (var4 == 3) {
               this.updateRunCenter(var1, this.widget.mLeft, this.widget.mRight, 0);
               return;
            }
         } else {
            this.updateRunEnd(var1);
         }
      } else {
         this.updateRunStart(var1);
      }

      if (!this.dimension.resolved && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var4 = this.widget.mMatchConstraintDefaultWidth;
         if (var4 != 2) {
            if (var4 == 3) {
               if (this.widget.mMatchConstraintDefaultHeight != 0 && this.widget.mMatchConstraintDefaultHeight != 3) {
                  label195: {
                     float var23;
                     label194: {
                        var4 = this.widget.getDimensionRatioSide();
                        float var3;
                        if (var4 != -1) {
                           if (var4 == 0) {
                              var23 = (float)this.widget.verticalRun.dimension.value / this.widget.getDimensionRatio();
                              break label194;
                           }

                           if (var4 != 1) {
                              var4 = 0;
                              break label195;
                           }

                           var3 = (float)this.widget.verticalRun.dimension.value;
                           var23 = this.widget.getDimensionRatio();
                        } else {
                           var3 = (float)this.widget.verticalRun.dimension.value;
                           var23 = this.widget.getDimensionRatio();
                        }

                        var23 = var3 * var23;
                     }

                     var4 = (int)(var23 + 0.5F);
                  }

                  this.dimension.resolve(var4);
               } else {
                  DependencyNode var15 = this.widget.verticalRun.start;
                  DependencyNode var13 = this.widget.verticalRun.end;
                  boolean var27;
                  if (this.widget.mLeft.mTarget != null) {
                     var27 = 1;
                  } else {
                     var27 = 0;
                  }

                  boolean var5;
                  if (this.widget.mTop.mTarget != null) {
                     var5 = 1;
                  } else {
                     var5 = 0;
                  }

                  boolean var6;
                  if (this.widget.mRight.mTarget != null) {
                     var6 = 1;
                  } else {
                     var6 = 0;
                  }

                  boolean var7;
                  if (this.widget.mBottom.mTarget != null) {
                     var7 = 1;
                  } else {
                     var7 = 0;
                  }

                  int var8 = this.widget.getDimensionRatioSide();
                  if (var27 && var5 && var6 && var7) {
                     float var21 = this.widget.getDimensionRatio();
                     if (var15.resolved && var13.resolved) {
                        if (this.start.readyToSolve && this.end.readyToSolve) {
                           var27 = this.start.targets.get(0).value;
                           int var70 = this.start.margin;
                           var7 = this.end.targets.get(0).value;
                           int var74 = this.end.margin;
                           int var76 = var15.value;
                           int var72 = var15.margin;
                           var6 = var13.value;
                           var5 = var13.margin;
                           this.computeInsetRatio(tempDimensions, var27 + var70, var7 - var74, var76 + var72, var6 - var5, var21, var8);
                           this.dimension.resolve(tempDimensions[0]);
                           this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                        }

                        return;
                     }

                     if (this.start.resolved && this.end.resolved) {
                        if (!var15.readyToSolve || !var13.readyToSolve) {
                           return;
                        }

                        int var12 = this.start.value;
                        int var10 = this.start.margin;
                        int var9 = this.end.value;
                        var27 = this.end.margin;
                        var7 = var15.targets.get(0).value;
                        int var11 = var15.margin;
                        var6 = var13.targets.get(0).value;
                        var5 = var13.margin;
                        this.computeInsetRatio(tempDimensions, var12 + var10, var9 - var27, var7 + var11, var6 - var5, var21, var8);
                        this.dimension.resolve(tempDimensions[0]);
                        this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                     }

                     if (!this.start.readyToSolve || !this.end.readyToSolve || !var15.readyToSolve || !var13.readyToSolve) {
                        return;
                     }

                     int var75 = this.start.targets.get(0).value;
                     var27 = this.start.margin;
                     var5 = this.end.targets.get(0).value;
                     int var69 = this.end.margin;
                     int var73 = var15.targets.get(0).value;
                     var6 = var15.margin;
                     var7 = var13.targets.get(0).value;
                     int var71 = var13.margin;
                     this.computeInsetRatio(tempDimensions, var75 + var27, var5 - var69, var73 + var6, var7 - var71, var21, var8);
                     this.dimension.resolve(tempDimensions[0]);
                     this.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                  } else if (var27 && var6) {
                     if (!this.start.readyToSolve || !this.end.readyToSolve) {
                        return;
                     }

                     float var20 = this.widget.getDimensionRatio();
                     var5 = this.start.targets.get(0).value + this.start.margin;
                     var27 = this.end.targets.get(0).value - this.end.margin;
                     if (var8 == -1 || var8 == 0) {
                        var27 = this.getLimitedDimension(var27 - var5, 0);
                        var6 = (int)((float)var27 * var20 + 0.5F);
                        var5 = this.getLimitedDimension(var6, 1);
                        if (var6 != var5) {
                           var27 = (int)((float)var5 / var20 + 0.5F);
                        }

                        this.dimension.resolve(var27);
                        this.widget.verticalRun.dimension.resolve(var5);
                     } else if (var8 == 1) {
                        var27 = this.getLimitedDimension(var27 - var5, 0);
                        var6 = (int)((float)var27 / var20 + 0.5F);
                        var5 = this.getLimitedDimension(var6, 1);
                        if (var6 != var5) {
                           var27 = (int)((float)var5 * var20 + 0.5F);
                        }

                        this.dimension.resolve(var27);
                        this.widget.verticalRun.dimension.resolve(var5);
                     }
                  } else {
                     label225:
                     if (var5 && var7) {
                        if (!var15.readyToSolve || !var13.readyToSolve) {
                           return;
                        }

                        float var19 = this.widget.getDimensionRatio();
                        var27 = var15.targets.get(0).value + var15.margin;
                        var5 = var13.targets.get(0).value - var13.margin;
                        if (var8 != -1) {
                           if (var8 == 0) {
                              var27 = this.getLimitedDimension(var5 - var27, 1);
                              var6 = (int)((float)var27 * var19 + 0.5F);
                              var5 = this.getLimitedDimension(var6, 0);
                              if (var6 != var5) {
                                 var27 = (int)((float)var5 / var19 + 0.5F);
                              }

                              this.dimension.resolve(var5);
                              this.widget.verticalRun.dimension.resolve(var27);
                              break label225;
                           }

                           if (var8 != 1) {
                              break label225;
                           }
                        }

                        var27 = this.getLimitedDimension(var5 - var27, 1);
                        var6 = (int)((float)var27 / var19 + 0.5F);
                        var5 = this.getLimitedDimension(var6, 0);
                        if (var6 != var5) {
                           var27 = (int)((float)var5 * var19 + 0.5F);
                        }

                        this.dimension.resolve(var5);
                        this.widget.verticalRun.dimension.resolve(var27);
                     }
                  }
               }
            }
         } else {
            ConstraintWidget var14 = this.widget.getParent();
            if (var14 != null && var14.horizontalRun.dimension.resolved) {
               float var2 = this.widget.mMatchConstraintPercentWidth;
               var4 = (int)((float)var14.horizontalRun.dimension.value * var2 + 0.5F);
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
            && !this.widget.isInHorizontalChain()) {
            DependencyNode var18 = this.start.targets.get(0);
            DependencyNode var79 = this.end.targets.get(0);
            int var56 = var18.value + this.start.margin;
            var4 = var79.value + this.end.margin;
            this.start.resolve(var56);
            this.end.resolve(var4);
            this.dimension.resolve(var4 - var56);
            return;
         }

         if (!this.dimension.resolved
            && this.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && this.matchConstraintsType == 1
            && this.start.targets.size() > 0
            && this.end.targets.size() > 0) {
            DependencyNode var16 = this.start.targets.get(0);
            DependencyNode var77 = this.end.targets.get(0);
            var4 = var16.value;
            int var53 = this.start.margin;
            var4 = Math.min(var77.value + this.end.margin - (var4 + var53), this.dimension.wrapValue);
            int var64 = this.widget.mMatchConstraintMaxWidth;
            var53 = Math.max(this.widget.mMatchConstraintMinWidth, var4);
            var4 = var53;
            if (var64 > 0) {
               var4 = Math.min(var64, var53);
            }

            this.dimension.resolve(var4);
         }

         if (!this.dimension.resolved) {
            return;
         }

         DependencyNode var17 = this.start.targets.get(0);
         DependencyNode var78 = this.end.targets.get(0);
         var4 = var17.value + this.start.margin;
         int var55 = var78.value + this.end.margin;
         float var24 = this.widget.getHorizontalBiasPercent();
         if (var17 == var78) {
            var4 = var17.value;
            var55 = var78.value;
            var24 = 0.5F;
         }

         int var65 = this.dimension.value;
         this.start.resolve((int)((float)var4 + 0.5F + (float)(var55 - var4 - var65) * var24));
         this.end.resolve(this.start.value + this.dimension.value);
      }
   }
}

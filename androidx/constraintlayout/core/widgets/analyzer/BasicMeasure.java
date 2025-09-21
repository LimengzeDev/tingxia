package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import java.util.ArrayList;

public class BasicMeasure {
   public static final int AT_MOST = Integer.MIN_VALUE;
   private static final boolean DEBUG = false;
   public static final int EXACTLY = 1073741824;
   public static final int FIXED = -3;
   public static final int MATCH_PARENT = -1;
   private static final int MODE_SHIFT = 30;
   public static final int UNSPECIFIED = 0;
   public static final int WRAP_CONTENT = -2;
   private ConstraintWidgetContainer constraintWidgetContainer;
   private BasicMeasure.Measure mMeasure;
   private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets = new ArrayList<>();

   public BasicMeasure(ConstraintWidgetContainer var1) {
      this.mMeasure = new BasicMeasure.Measure();
      this.constraintWidgetContainer = var1;
   }

   private boolean measure(BasicMeasure.Measurer var1, ConstraintWidget var2, int var3) {
      this.mMeasure.horizontalBehavior = var2.getHorizontalDimensionBehaviour();
      this.mMeasure.verticalBehavior = var2.getVerticalDimensionBehaviour();
      this.mMeasure.horizontalDimension = var2.getWidth();
      this.mMeasure.verticalDimension = var2.getHeight();
      this.mMeasure.measuredNeedsSolverPass = false;
      this.mMeasure.measureStrategy = var3;
      boolean var4;
      if (this.mMeasure.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5;
      if (this.mMeasure.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var4 && var2.mDimensionRatio > 0.0F) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var5 && var2.mDimensionRatio > 0.0F) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var4 && var2.mResolvedMatchConstraintDefault[0] == 4) {
         this.mMeasure.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      if (var5 && var2.mResolvedMatchConstraintDefault[1] == 4) {
         this.mMeasure.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      var1.measure(var2, this.mMeasure);
      var2.setWidth(this.mMeasure.measuredWidth);
      var2.setHeight(this.mMeasure.measuredHeight);
      var2.setHasBaseline(this.mMeasure.measuredHasBaseline);
      var2.setBaselineDistance(this.mMeasure.measuredBaseline);
      this.mMeasure.measureStrategy = BasicMeasure.Measure.SELF_DIMENSIONS;
      return this.mMeasure.measuredNeedsSolverPass;
   }

   private void measureChildren(ConstraintWidgetContainer var1) {
      int var6 = var1.mChildren.size();
      boolean var7 = var1.optimizeFor(64);
      BasicMeasure.Measurer var8 = var1.getMeasurer();

      for (int var4 = 0; var4 < var6; var4++) {
         ConstraintWidget var11 = var1.mChildren.get(var4);
         if (!(var11 instanceof Guideline)
            && !(var11 instanceof Barrier)
            && !var11.isInVirtualLayout()
            && (
               !var7
                  || var11.horizontalRun == null
                  || var11.verticalRun == null
                  || !var11.horizontalRun.dimension.resolved
                  || !var11.verticalRun.dimension.resolved
            )) {
            ConstraintWidget.DimensionBehaviour var10 = var11.getDimensionBehaviour(0);
            boolean var5 = true;
            ConstraintWidget.DimensionBehaviour var9 = var11.getDimensionBehaviour(1);
            boolean var2;
            if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               && var11.mMatchConstraintDefaultWidth != 1
               && var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               && var11.mMatchConstraintDefaultHeight != 1) {
               var2 = true;
            } else {
               var2 = false;
            }

            label71: {
               boolean var3 = var2;
               if (!var2) {
                  var3 = var2;
                  if (var1.optimizeFor(1)) {
                     var3 = var2;
                     label68:
                     if (!(var11 instanceof VirtualLayout)) {
                        var3 = var2;
                        if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                           var3 = var2;
                           if (var11.mMatchConstraintDefaultWidth == 0) {
                              var3 = var2;
                              if (var9 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                 var3 = var2;
                                 if (!var11.isInHorizontalChain()) {
                                    var3 = true;
                                 }
                              }
                           }
                        }

                        var2 = var3;
                        if (var9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                           var2 = var3;
                           if (var11.mMatchConstraintDefaultHeight == 0) {
                              var2 = var3;
                              if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                 var2 = var3;
                                 if (!var11.isInHorizontalChain()) {
                                    var2 = true;
                                 }
                              }
                           }
                        }

                        if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                           var3 = var2;
                           if (var9 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                              break label68;
                           }
                        }

                        var3 = var2;
                        if (var11.mDimensionRatio > 0.0F) {
                           var2 = var5;
                           break label71;
                        }
                     }
                  }
               }

               var2 = var3;
            }

            if (!var2) {
               this.measure(var8, var11, BasicMeasure.Measure.SELF_DIMENSIONS);
               if (var1.mMetrics != null) {
                  Metrics var15 = var1.mMetrics;
                  var15.measuredWidgets++;
               }
            }
         }
      }

      var8.didMeasures();
   }

   private void solveLinearSystem(ConstraintWidgetContainer var1, String var2, int var3, int var4, int var5) {
      int var7 = var1.getMinWidth();
      int var6 = var1.getMinHeight();
      var1.setMinWidth(0);
      var1.setMinHeight(0);
      var1.setWidth(var4);
      var1.setHeight(var5);
      var1.setMinWidth(var7);
      var1.setMinHeight(var6);
      this.constraintWidgetContainer.setPass(var3);
      this.constraintWidgetContainer.layout();
   }

   public long solverMeasure(ConstraintWidgetContainer var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      BasicMeasure.Measurer var23 = var1.getMeasurer();
      var10 = var1.mChildren.size();
      int var11 = var1.getWidth();
      int var12 = var1.getHeight();
      boolean var21 = Optimizer.enabled(var2, 128);
      boolean var26;
      if (!var21 && !Optimizer.enabled(var2, 64)) {
         var26 = 0;
      } else {
         var26 = 1;
      }

      int var37 = var26;
      if (var26) {
         var3 = 0;

         while (true) {
            var37 = var26;
            if (var3 >= var10) {
               break;
            }

            ConstraintWidget var24 = var1.mChildren.get(var3);
            if (var24.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var37 = (boolean)1;
            } else {
               var37 = (boolean)0;
            }

            boolean var55;
            if (var24.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var55 = true;
            } else {
               var55 = false;
            }

            if (var37 && var55 && var24.getDimensionRatio() > 0.0F) {
               var37 = (boolean)1;
            } else {
               var37 = (boolean)0;
            }

            if (var24.isInHorizontalChain() && var37
               || var24.isInVerticalChain() && var37
               || var24 instanceof VirtualLayout
               || var24.isInHorizontalChain()
               || var24.isInVerticalChain()) {
               var37 = 0;
               break;
            }

            var3++;
         }
      }

      if (var37 && LinearSystem.sMetrics != null) {
         Metrics var66 = LinearSystem.sMetrics;
         var66.measures++;
      }

      if ((var5 != 1073741824 || var7 != 1073741824) && !var21) {
         var26 = (boolean)0;
      } else {
         var26 = (boolean)1;
      }

      int var14 = var37 & var26;
      if (var14) {
         var26 = Math.min(var1.getMaxWidth(), var6);
         var3 = Math.min(var1.getMaxHeight(), var8);
         if (var5 == 1073741824 && var1.getWidth() != var26) {
            var1.setWidth(var26);
            var1.invalidateGraph();
         }

         if (var7 == 1073741824 && var1.getHeight() != var3) {
            var1.setHeight(var3);
            var1.invalidateGraph();
         }

         boolean var20;
         if (var5 == 1073741824 && var7 == 1073741824) {
            var20 = var1.directMeasure(var21);
            var26 = 2;
         } else {
            var20 = var1.directMeasureSetup(var21);
            if (var5 == 1073741824) {
               var20 &= var1.directMeasureWithOrientation(var21, 0);
               var26 = 1;
            } else {
               var26 = 0;
            }

            if (var7 == 1073741824) {
               var20 &= var1.directMeasureWithOrientation(var21, 1);
               var26++;
            }
         }

         var21 = var20;
         var3 = var26;
         if (var20) {
            if (var5 == 1073741824) {
               var21 = true;
            } else {
               var21 = false;
            }

            boolean var22;
            if (var7 == 1073741824) {
               var22 = true;
            } else {
               var22 = false;
            }

            var1.updateFromRuns(var21, var22);
            var21 = var20;
            var3 = var26;
         }
      } else {
         var21 = false;
         var3 = 0;
      }

      if (!var21 || var3 != 2) {
         var37 = var1.getOptimizationLevel();
         if (var10 > 0) {
            this.measureChildren(var1);
         }

         this.updateHierarchy(var1);
         var8 = this.mVariableDimensionsWidgets.size();
         if (var10 > 0) {
            this.solveLinearSystem(var1, "First pass", 0, var11, var12);
         }

         if (var8 <= 0) {
            var26 = var37;
         } else {
            boolean var56;
            if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var56 = true;
            } else {
               var56 = false;
            }

            boolean var58;
            if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var58 = true;
            } else {
               var58 = false;
            }

            var3 = Math.max(var1.getWidth(), this.constraintWidgetContainer.getMinWidth());
            var26 = Math.max(var1.getHeight(), this.constraintWidgetContainer.getMinHeight());
            var7 = 0;
            int var41 = 0;

            while (var7 < var8) {
               ConstraintWidget var25 = this.mVariableDimensionsWidgets.get(var7);
               boolean var46;
               if (!(var25 instanceof VirtualLayout)) {
                  var46 = (boolean)var41;
               } else {
                  int var16 = var25.getWidth();
                  int var13 = var25.getHeight();
                  var46 = (boolean)(this.measure(var23, var25, BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) | var41);
                  if (var1.mMetrics != null) {
                     Metrics var67 = var1.mMetrics;
                     var67.measuredMatchWidgets++;
                  }

                  var41 = var25.getWidth();
                  int var15 = var25.getHeight();
                  if (var41 != var16) {
                     var25.setWidth(var41);
                     var41 = var3;
                     if (var56) {
                        var41 = var3;
                        if (var25.getRight() > var3) {
                           var41 = Math.max(var3, var25.getRight() + var25.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin());
                        }
                     }

                     var46 = true;
                     var3 = var41;
                  }

                  var41 = var26;
                  if (var15 != var13) {
                     var25.setHeight(var15);
                     var41 = var26;
                     if (var58) {
                        var41 = var26;
                        if (var25.getBottom() > var26) {
                           var41 = Math.max(var26, var25.getBottom() + var25.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin());
                        }
                     }

                     var46 = true;
                  }

                  var46 |= ((VirtualLayout)var25).needSolverPass();
                  var26 = var41;
               }

               var7++;
               var41 = var46;
            }

            int var59 = 0;
            int var50 = var41;
            var41 = var8;

            for (boolean var48 = (boolean)var14; var59 < 2; var50 = 0) {
               var14 = 0;

               while (var14 < var41) {
                  ConstraintWidget var68 = this.mVariableDimensionsWidgets.get(var14);
                  boolean var53;
                  int var61;
                  if ((!(var68 instanceof Helper) || var68 instanceof VirtualLayout)
                     && !(var68 instanceof Guideline)
                     && var68.getVisibility() != 8
                     && (!var48 || !var68.horizontalRun.dimension.resolved || !var68.verticalRun.dimension.resolved)
                     && !(var68 instanceof VirtualLayout)) {
                     int var18 = var68.getWidth();
                     int var63 = var68.getHeight();
                     var61 = var68.getBaselineDistance();
                     var53 = BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS;
                     if (var59 == 1) {
                        var53 = BasicMeasure.Measure.USE_GIVEN_DIMENSIONS;
                     }

                     var53 = this.measure(var23, var68, var53) | var50;
                     if (var1.mMetrics != null) {
                        Metrics var69 = var1.mMetrics;
                        var69.measuredMatchWidgets++;
                     }

                     int var19 = var68.getWidth();
                     int var17 = var68.getHeight();
                     var50 = var3;
                     if (var19 != var18) {
                        var68.setWidth(var19);
                        var50 = var3;
                        if (var56) {
                           var50 = var3;
                           if (var68.getRight() > var3) {
                              var50 = Math.max(var3, var68.getRight() + var68.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin());
                           }
                        }

                        var53 = 1;
                     }

                     var3 = var26;
                     if (var17 != var63) {
                        var68.setHeight(var17);
                        var3 = var26;
                        if (var58) {
                           var3 = var26;
                           if (var68.getBottom() > var26) {
                              var3 = Math.max(var26, var68.getBottom() + var68.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin());
                           }
                        }

                        var53 = 1;
                     }

                     if (var68.hasBaseline() && var61 != var68.getBaselineDistance()) {
                        var53 = 1;
                        var61 = var50;
                        var26 = var3;
                     } else {
                        var26 = var3;
                        var61 = var50;
                     }
                  } else {
                     var61 = var3;
                     var53 = var50;
                  }

                  var14++;
                  var3 = var61;
                  var50 = var53;
               }

               if (!var50) {
                  break;
               }

               this.solveLinearSystem(var1, "intermediate pass", ++var59, var11, var12);
            }

            var26 = var37;
         }

         var1.setOptimizationLevel(var26);
      }

      return 0L;
   }

   public void updateHierarchy(ConstraintWidgetContainer var1) {
      this.mVariableDimensionsWidgets.clear();
      int var3 = var1.mChildren.size();

      for (int var2 = 0; var2 < var3; var2++) {
         ConstraintWidget var4 = var1.mChildren.get(var2);
         if (var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            || var4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mVariableDimensionsWidgets.add(var4);
         }
      }

      var1.invalidateGraph();
   }

   public static class Measure {
      public static int SELF_DIMENSIONS;
      public static int TRY_GIVEN_DIMENSIONS;
      public static int USE_GIVEN_DIMENSIONS;
      public ConstraintWidget.DimensionBehaviour horizontalBehavior;
      public int horizontalDimension;
      public int measureStrategy;
      public int measuredBaseline;
      public boolean measuredHasBaseline;
      public int measuredHeight;
      public boolean measuredNeedsSolverPass;
      public int measuredWidth;
      public ConstraintWidget.DimensionBehaviour verticalBehavior;
      public int verticalDimension;
   }

   public interface Measurer {
      void didMeasures();

      void measure(ConstraintWidget var1, BasicMeasure.Measure var2);
   }
}

package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ChainHead;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Guideline;
import java.util.ArrayList;

public class Direct {
   private static final boolean APPLY_MATCH_PARENT = false;
   private static final boolean DEBUG = false;
   private static final boolean EARLY_TERMINATION = true;
   private static int hcount = 0;
   private static BasicMeasure.Measure measure = new BasicMeasure.Measure();
   private static int vcount = 0;

   private static boolean canMeasure(int var0, ConstraintWidget var1) {
      ConstraintWidget.DimensionBehaviour var7 = var1.getHorizontalDimensionBehaviour();
      ConstraintWidget.DimensionBehaviour var6 = var1.getVerticalDimensionBehaviour();
      ConstraintWidgetContainer var5;
      if (var1.getParent() != null) {
         var5 = (ConstraintWidgetContainer)var1.getParent();
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var5.getHorizontalDimensionBehaviour();
         ConstraintWidget.DimensionBehaviour var8 = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      if (var5 != null) {
         var5.getVerticalDimensionBehaviour();
         ConstraintWidget.DimensionBehaviour var10 = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      ConstraintWidget.DimensionBehaviour var11 = ConstraintWidget.DimensionBehaviour.FIXED;
      boolean var4 = false;
      boolean var9;
      if (var7 == var11
         || var1.isResolvedHorizontally()
         || var7 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
         || var7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && var1.mMatchConstraintDefaultWidth == 0
            && var1.mDimensionRatio == 0.0F
            && var1.hasDanglingDimension(0)
         || var7 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && var1.mMatchConstraintDefaultWidth == 1
            && var1.hasResolvedTargets(0, var1.getWidth())) {
         var9 = true;
      } else {
         var9 = false;
      }

      boolean var2;
      if (var6 == ConstraintWidget.DimensionBehaviour.FIXED
         || var1.isResolvedVertically()
         || var6 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
         || var6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && var1.mMatchConstraintDefaultHeight == 0
            && var1.mDimensionRatio == 0.0F
            && var1.hasDanglingDimension(1)
         || var6 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            && var1.mMatchConstraintDefaultHeight == 1
            && var1.hasResolvedTargets(1, var1.getHeight())) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!(var1.mDimensionRatio > 0.0F) || !var9 && !var2) {
         boolean var3 = var4;
         if (var9) {
            var3 = var4;
            if (var2) {
               var3 = true;
            }
         }

         return var3;
      } else {
         return true;
      }
   }

   private static void horizontalSolvingPass(int var0, ConstraintWidget var1, BasicMeasure.Measurer var2, boolean var3) {
      if (!var1.isHorizontalSolvingPassDone()) {
         hcount++;
         if (!(var1 instanceof ConstraintWidgetContainer) && var1.isMeasureRequested()) {
            int var4 = var0 + 1;
            if (canMeasure(var4, var1)) {
               ConstraintWidgetContainer.measure(var4, var1, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
            }
         }

         ConstraintAnchor var10 = var1.getAnchor(ConstraintAnchor.Type.LEFT);
         ConstraintAnchor var9 = var1.getAnchor(ConstraintAnchor.Type.RIGHT);
         int var7 = var10.getFinalValue();
         int var5 = var9.getFinalValue();
         if (var10.getDependents() != null && var10.hasFinalValue()) {
            for (var10 : var10.getDependents()) {
               ConstraintWidget var11 = var10.mOwner;
               int var6 = var0 + 1;
               boolean var8 = canMeasure(var6, var11);
               if (var11.isMeasureRequested() && var8) {
                  ConstraintWidgetContainer.measure(var6, var11, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
               }

               boolean var13;
               if ((var10 != var11.mLeft || var11.mRight.mTarget == null || !var11.mRight.mTarget.hasFinalValue())
                  && (var10 != var11.mRight || var11.mLeft.mTarget == null || !var11.mLeft.mTarget.hasFinalValue())) {
                  var13 = 0;
               } else {
                  var13 = 1;
               }

               if (var11.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var8) {
                  if (var11.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var11.mMatchConstraintMaxWidth >= 0
                     && var11.mMatchConstraintMinWidth >= 0
                     && (var11.getVisibility() == 8 || var11.mMatchConstraintDefaultWidth == 0 && var11.getDimensionRatio() == 0.0F)
                     && !var11.isInHorizontalChain()
                     && !var11.isInVirtualLayout()
                     && var13
                     && !var11.isInHorizontalChain()) {
                     solveHorizontalMatchConstraint(var6, var1, var2, var11, var3);
                  }
               } else if (!var11.isMeasureRequested()) {
                  if (var10 == var11.mLeft && var11.mRight.mTarget == null) {
                     var13 = var11.mLeft.getMargin() + var7;
                     var11.setFinalHorizontal(var13, var11.getWidth() + var13);
                     horizontalSolvingPass(var6, var11, var2, var3);
                  } else if (var10 == var11.mRight && var11.mLeft.mTarget == null) {
                     var13 = var7 - var11.mRight.getMargin();
                     var11.setFinalHorizontal(var13 - var11.getWidth(), var13);
                     horizontalSolvingPass(var6, var11, var2, var3);
                  } else if (var13 && !var11.isInHorizontalChain()) {
                     solveHorizontalCenterConstraints(var6, var2, var11, var3);
                  }
               }
            }
         }

         if (!(var1 instanceof Guideline)) {
            if (var9.getDependents() != null && var9.hasFinalValue()) {
               for (ConstraintAnchor var23 : var9.getDependents()) {
                  ConstraintWidget var21 = var23.mOwner;
                  int var19 = var0 + 1;
                  boolean var20 = canMeasure(var19, var21);
                  if (var21.isMeasureRequested() && var20) {
                     ConstraintWidgetContainer.measure(var19, var21, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                  }

                  boolean var16;
                  if ((var23 != var21.mLeft || var21.mRight.mTarget == null || !var21.mRight.mTarget.hasFinalValue())
                     && (var23 != var21.mRight || var21.mLeft.mTarget == null || !var21.mLeft.mTarget.hasFinalValue())) {
                     var16 = 0;
                  } else {
                     var16 = 1;
                  }

                  if (var21.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var20) {
                     if (var21.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                        && var21.mMatchConstraintMaxWidth >= 0
                        && var21.mMatchConstraintMinWidth >= 0
                        && (var21.getVisibility() == 8 || var21.mMatchConstraintDefaultWidth == 0 && var21.getDimensionRatio() == 0.0F)
                        && !var21.isInHorizontalChain()
                        && !var21.isInVirtualLayout()
                        && var16
                        && !var21.isInHorizontalChain()) {
                        solveHorizontalMatchConstraint(var19, var1, var2, var21, var3);
                     }
                  } else if (!var21.isMeasureRequested()) {
                     if (var23 == var21.mLeft && var21.mRight.mTarget == null) {
                        var16 = var21.mLeft.getMargin() + var5;
                        var21.setFinalHorizontal(var16, var21.getWidth() + var16);
                        horizontalSolvingPass(var19, var21, var2, var3);
                     } else if (var23 == var21.mRight && var21.mLeft.mTarget == null) {
                        var16 = var5 - var21.mRight.getMargin();
                        var21.setFinalHorizontal(var16 - var21.getWidth(), var16);
                        horizontalSolvingPass(var19, var21, var2, var3);
                     } else if (var16 && !var21.isInHorizontalChain()) {
                        solveHorizontalCenterConstraints(var19, var2, var21, var3);
                     }
                  }
               }
            }

            var1.markHorizontalSolvingPassDone();
         }
      }
   }

   public static String ls(int var0) {
      StringBuilder var3 = new StringBuilder();

      for (int var1 = 0; var1 < var0; var1++) {
         var3.append("  ");
      }

      StringBuilder var2 = new StringBuilder();
      var2.append("+-(");
      var2.append(var0);
      var2.append(") ");
      var3.append(var2.toString());
      return var3.toString();
   }

   private static void solveBarrier(int var0, Barrier var1, BasicMeasure.Measurer var2, int var3, boolean var4) {
      if (var1.allSolved()) {
         if (var3 == 0) {
            horizontalSolvingPass(var0 + 1, var1, var2, var4);
         } else {
            verticalSolvingPass(var0 + 1, var1, var2);
         }
      }
   }

   public static boolean solveChain(
      ConstraintWidgetContainer var0, LinearSystem var1, int var2, int var3, ChainHead var4, boolean var5, boolean var6, boolean var7
   ) {
      if (var7) {
         return false;
      } else {
         if (var2 == 0) {
            if (!var0.isResolvedHorizontally()) {
               return false;
            }
         } else if (!var0.isResolvedVertically()) {
            return false;
         }

         var7 = var0.isRtl();
         ConstraintWidget var19 = var4.getFirst();
         ConstraintWidget var20 = var4.getLast();
         ConstraintWidget var24 = var4.getFirstVisibleWidget();
         ConstraintWidget var23 = var4.getLastVisibleWidget();
         ConstraintWidget var25 = var4.getHead();
         ConstraintAnchor var28 = var19.mListAnchors[var3];
         ConstraintAnchor[] var43 = var20.mListAnchors;
         int var14 = var3 + 1;
         ConstraintAnchor var44 = var43[var14];
         if (var28.mTarget != null && var44.mTarget != null && var28.mTarget.hasFinalValue() && var44.mTarget.hasFinalValue() && var24 != null && var23 != null
            )
          {
            int var15 = var28.mTarget.getFinalValue() + var24.mListAnchors[var3].getMargin();
            int var16 = var44.mTarget.getFinalValue() - var23.mListAnchors[var14].getMargin();
            int var17 = var16 - var15;
            if (var17 <= 0) {
               return false;
            } else {
               BasicMeasure.Measure var26 = new BasicMeasure.Measure();
               var20 = var19;
               int var9 = 0;
               int var10 = 0;
               int var12 = 0;
               int var11 = 0;

               while (true) {
                  Object var21 = null;
                  if (var9) {
                     if (var10 == 0) {
                        return false;
                     } else if (var10 != var12) {
                        return false;
                     } else if (var17 < var11) {
                        return false;
                     } else {
                        var11 = var17 - var11;
                        if (var5) {
                           var9 = var11 / (var10 + 1);
                        } else {
                           var9 = var11;
                           if (var6) {
                              var9 = var11;
                              if (var10 > 2) {
                                 var9 = var11 / var10 - 1;
                              }
                           }
                        }

                        if (var10 == 1) {
                           float var8;
                           if (var2 == 0) {
                              var8 = var25.getHorizontalBiasPercent();
                           } else {
                              var8 = var25.getVerticalBiasPercent();
                           }

                           var3 = (int)((float)var15 + 0.5F + (float)var9 * var8);
                           if (var2 == 0) {
                              var24.setFinalHorizontal(var3, var24.getWidth() + var3);
                           } else {
                              var24.setFinalVertical(var3, var24.getHeight() + var3);
                           }

                           horizontalSolvingPass(1, var24, var0.getMeasurer(), var7);
                           return true;
                        } else {
                           if (var5) {
                              var11 = var15 + var9;
                              boolean var34 = false;
                              var19 = var19;

                              while (!var34) {
                                 if (var19.getVisibility() == 8) {
                                    if (var2 == 0) {
                                       var19.setFinalHorizontal(var11, var11);
                                       horizontalSolvingPass(1, var19, var0.getMeasurer(), var7);
                                    } else {
                                       var19.setFinalVertical(var11, var11);
                                       verticalSolvingPass(1, var19, var0.getMeasurer());
                                    }
                                 } else {
                                    var12 = var11 + var19.mListAnchors[var3].getMargin();
                                    if (var2 == 0) {
                                       var19.setFinalHorizontal(var12, var19.getWidth() + var12);
                                       horizontalSolvingPass(1, var19, var0.getMeasurer(), var7);
                                       var11 = var19.getWidth();
                                    } else {
                                       var19.setFinalVertical(var12, var19.getHeight() + var12);
                                       verticalSolvingPass(1, var19, var0.getMeasurer());
                                       var11 = var19.getHeight();
                                    }

                                    var11 = var12 + var11 + var19.mListAnchors[var14].getMargin() + var9;
                                 }

                                 label140: {
                                    var19.addToSolver(var1, false);
                                    ConstraintAnchor var30 = var19.mListAnchors[var14].mTarget;
                                    if (var30 != null) {
                                       var20 = var30.mOwner;
                                       if (var20.mListAnchors[var3].mTarget != null) {
                                          var31 = var20;
                                          if (var20.mListAnchors[var3].mTarget.mOwner == var19) {
                                             break label140;
                                          }
                                       }
                                    }

                                    var31 = null;
                                 }

                                 if (var31 == null) {
                                    var34 = true;
                                    var31 = var19;
                                 }

                                 var19 = var31;
                              }
                           } else if (var6) {
                              if (var10 == 2) {
                                 if (var2 == 0) {
                                    var24.setFinalHorizontal(var15, var24.getWidth() + var15);
                                    var23.setFinalHorizontal(var16 - var23.getWidth(), var16);
                                    horizontalSolvingPass(1, var24, var0.getMeasurer(), var7);
                                    horizontalSolvingPass(1, var23, var0.getMeasurer(), var7);
                                 } else {
                                    var24.setFinalVertical(var15, var24.getHeight() + var15);
                                    var23.setFinalVertical(var16 - var23.getHeight(), var16);
                                    verticalSolvingPass(1, var24, var0.getMeasurer());
                                    verticalSolvingPass(1, var23, var0.getMeasurer());
                                 }

                                 return true;
                              }

                              return false;
                           }

                           return true;
                        }
                     }
                  }

                  if (!canMeasure(1, var20)) {
                     return false;
                  }

                  if (var20.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     return false;
                  }

                  if (var20.isMeasureRequested()) {
                     ConstraintWidgetContainer.measure(1, var20, var0.getMeasurer(), var26, BasicMeasure.Measure.SELF_DIMENSIONS);
                  }

                  int var18 = var20.mListAnchors[var3].getMargin();
                  int var13;
                  if (var2 == 0) {
                     var13 = var20.getWidth();
                  } else {
                     var13 = var20.getHeight();
                  }

                  var13 = var11 + var18 + var13 + var20.mListAnchors[var14].getMargin();
                  var12++;
                  var11 = var10;
                  if (var20.getVisibility() != 8) {
                     var11 = var10 + 1;
                  }

                  ConstraintAnchor var22 = var20.mListAnchors[var14].mTarget;
                  var19 = (ConstraintWidget)var21;
                  if (var22 != null) {
                     ConstraintWidget var47 = var22.mOwner;
                     var19 = (ConstraintWidget)var21;
                     if (var47.mListAnchors[var3].mTarget != null) {
                        if (var47.mListAnchors[var3].mTarget.mOwner != var20) {
                           var19 = (ConstraintWidget)var21;
                        } else {
                           var19 = var47;
                        }
                     }
                  }

                  if (var19 != null) {
                     var20 = var19;
                  } else {
                     var9 = 1;
                  }

                  var10 = var11;
                  var11 = var13;
               }
            }
         } else {
            return false;
         }
      }
   }

   private static void solveHorizontalCenterConstraints(int var0, BasicMeasure.Measurer var1, ConstraintWidget var2, boolean var3) {
      float var4 = var2.getHorizontalBiasPercent();
      int var5 = var2.mLeft.mTarget.getFinalValue();
      int var6 = var2.mRight.mTarget.getFinalValue();
      int var8 = var2.mLeft.getMargin();
      int var7 = var2.mRight.getMargin();
      if (var5 == var6) {
         var4 = 0.5F;
      } else {
         var5 += var8;
         var6 -= var7;
      }

      var8 = var2.getWidth();
      var7 = var6 - var5 - var8;
      if (var5 > var6) {
         var7 = var5 - var6 - var8;
      }

      if (var7 > 0) {
         var4 = var4 * (float)var7 + 0.5F;
      } else {
         var4 *= (float)var7;
      }

      int var9 = (int)var4 + var5;
      var7 = var9 + var8;
      if (var5 > var6) {
         var7 = var9 - var8;
      }

      var2.setFinalHorizontal(var9, var7);
      horizontalSolvingPass(var0 + 1, var2, var1, var3);
   }

   private static void solveHorizontalMatchConstraint(int var0, ConstraintWidget var1, BasicMeasure.Measurer var2, ConstraintWidget var3, boolean var4) {
      float var5 = var3.getHorizontalBiasPercent();
      int var9 = var3.mLeft.mTarget.getFinalValue() + var3.mLeft.getMargin();
      int var8 = var3.mRight.mTarget.getFinalValue() - var3.mRight.getMargin();
      if (var8 >= var9) {
         int var7 = var3.getWidth();
         int var6 = var7;
         if (var3.getVisibility() != 8) {
            if (var3.mMatchConstraintDefaultWidth == 2) {
               if (var1 instanceof ConstraintWidgetContainer) {
                  var6 = var1.getWidth();
               } else {
                  var6 = var1.getParent().getWidth();
               }

               var6 = (int)(var3.getHorizontalBiasPercent() * 0.5F * (float)var6);
            } else {
               var6 = var7;
               if (var3.mMatchConstraintDefaultWidth == 0) {
                  var6 = var8 - var9;
               }
            }

            var7 = Math.max(var3.mMatchConstraintMinWidth, var6);
            var6 = var7;
            if (var3.mMatchConstraintMaxWidth > 0) {
               var6 = Math.min(var3.mMatchConstraintMaxWidth, var7);
            }
         }

         var7 = var9 + (int)(var5 * (float)(var8 - var9 - var6) + 0.5F);
         var3.setFinalHorizontal(var7, var6 + var7);
         horizontalSolvingPass(var0 + 1, var3, var2, var4);
      }
   }

   private static void solveVerticalCenterConstraints(int var0, BasicMeasure.Measurer var1, ConstraintWidget var2) {
      float var3 = var2.getVerticalBiasPercent();
      int var4 = var2.mTop.mTarget.getFinalValue();
      int var5 = var2.mBottom.mTarget.getFinalValue();
      int var7 = var2.mTop.getMargin();
      int var6 = var2.mBottom.getMargin();
      if (var4 == var5) {
         var3 = 0.5F;
      } else {
         var4 += var7;
         var5 -= var6;
      }

      int var8 = var2.getHeight();
      var6 = var5 - var4 - var8;
      if (var4 > var5) {
         var6 = var4 - var5 - var8;
      }

      if (var6 > 0) {
         var3 = var3 * (float)var6 + 0.5F;
      } else {
         var3 *= (float)var6;
      }

      int var9 = (int)var3;
      var7 = var4 + var9;
      var6 = var7 + var8;
      if (var4 > var5) {
         var7 = var4 - var9;
         var6 = var7 - var8;
      }

      var2.setFinalVertical(var7, var6);
      verticalSolvingPass(var0 + 1, var2, var1);
   }

   private static void solveVerticalMatchConstraint(int var0, ConstraintWidget var1, BasicMeasure.Measurer var2, ConstraintWidget var3) {
      float var4 = var3.getVerticalBiasPercent();
      int var7 = var3.mTop.mTarget.getFinalValue() + var3.mTop.getMargin();
      int var8 = var3.mBottom.mTarget.getFinalValue() - var3.mBottom.getMargin();
      if (var8 >= var7) {
         int var6 = var3.getHeight();
         int var5 = var6;
         if (var3.getVisibility() != 8) {
            if (var3.mMatchConstraintDefaultHeight == 2) {
               if (var1 instanceof ConstraintWidgetContainer) {
                  var5 = var1.getHeight();
               } else {
                  var5 = var1.getParent().getHeight();
               }

               var5 = (int)(var4 * 0.5F * (float)var5);
            } else {
               var5 = var6;
               if (var3.mMatchConstraintDefaultHeight == 0) {
                  var5 = var8 - var7;
               }
            }

            var6 = Math.max(var3.mMatchConstraintMinHeight, var5);
            var5 = var6;
            if (var3.mMatchConstraintMaxHeight > 0) {
               var5 = Math.min(var3.mMatchConstraintMaxHeight, var6);
            }
         }

         var6 = var7 + (int)(var4 * (float)(var8 - var7 - var5) + 0.5F);
         var3.setFinalVertical(var6, var5 + var6);
         verticalSolvingPass(var0 + 1, var3, var2);
      }
   }

   public static void solvingPass(ConstraintWidgetContainer var0, BasicMeasure.Measurer var1) {
      ConstraintWidget.DimensionBehaviour var11 = var0.getHorizontalDimensionBehaviour();
      ConstraintWidget.DimensionBehaviour var10 = var0.getVerticalDimensionBehaviour();
      hcount = 0;
      vcount = 0;
      var0.resetFinalResolution();
      ArrayList var9 = var0.getChildren();
      int var7 = var9.size();

      for (int var2 = 0; var2 < var7; var2++) {
         ((ConstraintWidget)var9.get(var2)).resetFinalResolution();
      }

      boolean var8 = var0.isRtl();
      if (var11 == ConstraintWidget.DimensionBehaviour.FIXED) {
         var0.setFinalHorizontal(0, var0.getWidth());
      } else {
         var0.setFinalLeft(0);
      }

      int var3 = 0;
      boolean var4 = false;
      boolean var15 = false;

      while (var3 < var7) {
         ConstraintWidget var30 = (ConstraintWidget)var9.get(var3);
         boolean var5;
         boolean var6;
         if (var30 instanceof Guideline) {
            Guideline var31 = (Guideline)var30;
            var6 = var4;
            var5 = var15;
            if (var31.getOrientation() == 1) {
               if (var31.getRelativeBegin() != -1) {
                  var31.setFinalValue(var31.getRelativeBegin());
               } else if (var31.getRelativeEnd() != -1 && var0.isResolvedHorizontally()) {
                  var31.setFinalValue(var0.getWidth() - var31.getRelativeEnd());
               } else if (var0.isResolvedHorizontally()) {
                  var31.setFinalValue((int)(var31.getRelativePercent() * (float)var0.getWidth() + 0.5F));
               }

               var6 = true;
               var5 = var15;
            }
         } else {
            var6 = var4;
            var5 = var15;
            if (var30 instanceof Barrier) {
               var6 = var4;
               var5 = var15;
               if (((Barrier)var30).getOrientation() == 0) {
                  var5 = true;
                  var6 = var4;
               }
            }
         }

         var3++;
         var4 = var6;
         var15 = var5;
      }

      if (var4) {
         for (int var20 = 0; var20 < var7; var20++) {
            ConstraintWidget var32 = (ConstraintWidget)var9.get(var20);
            if (var32 instanceof Guideline) {
               Guideline var33 = (Guideline)var32;
               if (var33.getOrientation() == 1) {
                  horizontalSolvingPass(0, var33, var1, var8);
               }
            }
         }
      }

      horizontalSolvingPass(0, var0, var1, var8);
      if (var15) {
         for (int var16 = 0; var16 < var7; var16++) {
            ConstraintWidget var34 = (ConstraintWidget)var9.get(var16);
            if (var34 instanceof Barrier) {
               Barrier var35 = (Barrier)var34;
               if (var35.getOrientation() == 0) {
                  solveBarrier(0, var35, var1, 0, var8);
               }
            }
         }
      }

      if (var10 == ConstraintWidget.DimensionBehaviour.FIXED) {
         var0.setFinalVertical(0, var0.getHeight());
      } else {
         var0.setFinalTop(0);
      }

      var3 = 0;
      var4 = false;
      var15 = false;

      while (var3 < var7) {
         ConstraintWidget var26 = (ConstraintWidget)var9.get(var3);
         boolean var24;
         boolean var25;
         if (var26 instanceof Guideline) {
            Guideline var27 = (Guideline)var26;
            var25 = var4;
            var24 = var15;
            if (var27.getOrientation() == 0) {
               if (var27.getRelativeBegin() != -1) {
                  var27.setFinalValue(var27.getRelativeBegin());
               } else if (var27.getRelativeEnd() != -1 && var0.isResolvedVertically()) {
                  var27.setFinalValue(var0.getHeight() - var27.getRelativeEnd());
               } else if (var0.isResolvedVertically()) {
                  var27.setFinalValue((int)(var27.getRelativePercent() * (float)var0.getHeight() + 0.5F));
               }

               var25 = true;
               var24 = var15;
            }
         } else {
            var25 = var4;
            var24 = var15;
            if (var26 instanceof Barrier) {
               var25 = var4;
               var24 = var15;
               if (((Barrier)var26).getOrientation() == 1) {
                  var24 = true;
                  var25 = var4;
               }
            }
         }

         var3++;
         var4 = var25;
         var15 = var24;
      }

      if (var4) {
         for (int var22 = 0; var22 < var7; var22++) {
            ConstraintWidget var28 = (ConstraintWidget)var9.get(var22);
            if (var28 instanceof Guideline) {
               Guideline var29 = (Guideline)var28;
               if (var29.getOrientation() == 0) {
                  verticalSolvingPass(1, var29, var1);
               }
            }
         }
      }

      verticalSolvingPass(0, var0, var1);
      if (var15) {
         for (int var18 = 0; var18 < var7; var18++) {
            ConstraintWidget var12 = (ConstraintWidget)var9.get(var18);
            if (var12 instanceof Barrier) {
               Barrier var13 = (Barrier)var12;
               if (var13.getOrientation() == 1) {
                  solveBarrier(0, var13, var1, 1, var8);
               }
            }
         }
      }

      for (int var19 = 0; var19 < var7; var19++) {
         ConstraintWidget var14 = (ConstraintWidget)var9.get(var19);
         if (var14.isMeasureRequested() && canMeasure(0, var14)) {
            ConstraintWidgetContainer.measure(0, var14, var1, measure, BasicMeasure.Measure.SELF_DIMENSIONS);
            if (var14 instanceof Guideline) {
               if (((Guideline)var14).getOrientation() == 0) {
                  verticalSolvingPass(0, var14, var1);
               } else {
                  horizontalSolvingPass(0, var14, var1, var8);
               }
            } else {
               horizontalSolvingPass(0, var14, var1, var8);
               verticalSolvingPass(0, var14, var1);
            }
         }
      }
   }

   private static void verticalSolvingPass(int var0, ConstraintWidget var1, BasicMeasure.Measurer var2) {
      if (!var1.isVerticalSolvingPassDone()) {
         vcount++;
         if (!(var1 instanceof ConstraintWidgetContainer) && var1.isMeasureRequested()) {
            int var3 = var0 + 1;
            if (canMeasure(var3, var1)) {
               ConstraintWidgetContainer.measure(var3, var1, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
            }
         }

         ConstraintAnchor var9 = var1.getAnchor(ConstraintAnchor.Type.TOP);
         ConstraintAnchor var8 = var1.getAnchor(ConstraintAnchor.Type.BOTTOM);
         int var5 = var9.getFinalValue();
         int var4 = var8.getFinalValue();
         if (var9.getDependents() != null && var9.hasFinalValue()) {
            for (var9 : var9.getDependents()) {
               ConstraintWidget var10 = var9.mOwner;
               int var6 = var0 + 1;
               boolean var7 = canMeasure(var6, var10);
               if (var10.isMeasureRequested() && var7) {
                  ConstraintWidgetContainer.measure(var6, var10, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
               }

               boolean var14;
               if ((var9 != var10.mTop || var10.mBottom.mTarget == null || !var10.mBottom.mTarget.hasFinalValue())
                  && (var9 != var10.mBottom || var10.mTop.mTarget == null || !var10.mTop.mTarget.hasFinalValue())) {
                  var14 = 0;
               } else {
                  var14 = 1;
               }

               if (var10.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var7) {
                  if (var10.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var10.mMatchConstraintMaxHeight >= 0
                     && var10.mMatchConstraintMinHeight >= 0
                     && (var10.getVisibility() == 8 || var10.mMatchConstraintDefaultHeight == 0 && var10.getDimensionRatio() == 0.0F)
                     && !var10.isInVerticalChain()
                     && !var10.isInVirtualLayout()
                     && var14
                     && !var10.isInVerticalChain()) {
                     solveVerticalMatchConstraint(var6, var1, var2, var10);
                  }
               } else if (!var10.isMeasureRequested()) {
                  if (var9 == var10.mTop && var10.mBottom.mTarget == null) {
                     var14 = var10.mTop.getMargin() + var5;
                     var10.setFinalVertical(var14, var10.getHeight() + var14);
                     verticalSolvingPass(var6, var10, var2);
                  } else if (var9 == var10.mBottom && var10.mTop.mTarget == null) {
                     var14 = var5 - var10.mBottom.getMargin();
                     var10.setFinalVertical(var14 - var10.getHeight(), var14);
                     verticalSolvingPass(var6, var10, var2);
                  } else if (var14 && !var10.isInVerticalChain()) {
                     solveVerticalCenterConstraints(var6, var2, var10);
                  }
               }
            }
         }

         if (!(var1 instanceof Guideline)) {
            if (var8.getDependents() != null && var8.hasFinalValue()) {
               for (ConstraintAnchor var29 : var8.getDependents()) {
                  ConstraintWidget var25 = var29.mOwner;
                  var5 = var0 + 1;
                  boolean var23 = canMeasure(var5, var25);
                  if (var25.isMeasureRequested() && var23) {
                     ConstraintWidgetContainer.measure(var5, var25, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                  }

                  boolean var17;
                  if ((var29 != var25.mTop || var25.mBottom.mTarget == null || !var25.mBottom.mTarget.hasFinalValue())
                     && (var29 != var25.mBottom || var25.mTop.mTarget == null || !var25.mTop.mTarget.hasFinalValue())) {
                     var17 = 0;
                  } else {
                     var17 = 1;
                  }

                  if (var25.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var23) {
                     if (var25.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                        && var25.mMatchConstraintMaxHeight >= 0
                        && var25.mMatchConstraintMinHeight >= 0
                        && (var25.getVisibility() == 8 || var25.mMatchConstraintDefaultHeight == 0 && var25.getDimensionRatio() == 0.0F)
                        && !var25.isInVerticalChain()
                        && !var25.isInVirtualLayout()
                        && var17
                        && !var25.isInVerticalChain()) {
                        solveVerticalMatchConstraint(var5, var1, var2, var25);
                     }
                  } else if (!var25.isMeasureRequested()) {
                     if (var29 == var25.mTop && var25.mBottom.mTarget == null) {
                        var17 = var25.mTop.getMargin() + var4;
                        var25.setFinalVertical(var17, var25.getHeight() + var17);
                        verticalSolvingPass(var5, var25, var2);
                     } else if (var29 == var25.mBottom && var25.mTop.mTarget == null) {
                        var17 = var4 - var25.mBottom.getMargin();
                        var25.setFinalVertical(var17 - var25.getHeight(), var17);
                        verticalSolvingPass(var5, var25, var2);
                     } else if (var17 && !var25.isInVerticalChain()) {
                        solveVerticalCenterConstraints(var5, var2, var25);
                     }
                  }
               }
            }

            var8 = var1.getAnchor(ConstraintAnchor.Type.BASELINE);
            if (var8.getDependents() != null && var8.hasFinalValue()) {
               int var20 = var8.getFinalValue();

               for (var8 : var8.getDependents()) {
                  ConstraintWidget var32 = var8.mOwner;
                  var4 = var0 + 1;
                  boolean var24 = canMeasure(var4, var32);
                  if (var32.isMeasureRequested() && var24) {
                     ConstraintWidgetContainer.measure(var4, var32, var2, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                  }

                  if ((var32.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var24)
                     && !var32.isMeasureRequested()
                     && var8 == var32.mBaseline) {
                     var32.setFinalBaseline(var8.getMargin() + var20);

                     try {
                        verticalSolvingPass(var4, var32, var2);
                     } finally {
                        ;
                     }
                  }
               }
            }

            var1.markVerticalSolvingPassDone();
         }
      }
   }
}

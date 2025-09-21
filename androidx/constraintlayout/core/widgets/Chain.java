package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.ArrayList;

public class Chain {
   private static final boolean DEBUG = false;
   public static final boolean USE_CHAIN_OPTIMIZATION = false;

   static void applyChainConstraints(ConstraintWidgetContainer var0, LinearSystem var1, int var2, int var3, ChainHead var4) {
      ConstraintWidget var22 = var4.mFirst;
      ConstraintWidget var26 = var4.mLast;
      ConstraintWidget var17 = var4.mFirstVisibleWidget;
      ConstraintWidget var24 = var4.mLastVisibleWidget;
      ConstraintWidget var19 = var4.mHead;
      float var5 = var4.mTotalWeight;
      ConstraintWidget var18 = var4.mFirstMatchConstraintWidget;
      var18 = var4.mLastMatchConstraintWidget;
      boolean var13;
      if (var0.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var13 = 1;
      } else {
         var13 = 0;
      }

      boolean var10;
      boolean var11;
      boolean var14;
      label486: {
         boolean var8;
         boolean var9;
         label485: {
            if (var2 == 0) {
               if (var19.mHorizontalChainStyle == 0) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (var19.mHorizontalChainStyle == 1) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               var10 = var8;
               var11 = var9;
               if (var19.mHorizontalChainStyle == 2) {
                  break label485;
               }
            } else {
               if (var19.mVerticalChainStyle == 0) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (var19.mVerticalChainStyle == 1) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               var10 = var8;
               var11 = var9;
               if (var19.mVerticalChainStyle == 2) {
                  break label485;
               }
            }

            var14 = 0;
            break label486;
         }

         var14 = 1;
         var10 = var8;
         var11 = var9;
      }

      int var50 = 0;
      ConstraintWidget var20 = var22;

      while (true) {
         Object var25 = null;
         ConstraintAnchor var21 = null;
         if (var50) {
            if (var24 != null) {
               ConstraintAnchor[] var81 = var26.mListAnchors;
               int var61 = var3 + 1;
               if (var81[var61].mTarget != null) {
                  ConstraintAnchor var82 = var24.mListAnchors[var61];
                  if (var24.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var24.mResolvedMatchConstraintDefault[var2] == 0) {
                     var50 = (boolean)1;
                  } else {
                     var50 = (boolean)0;
                  }

                  if (var50 && !var14 && var82.mTarget.mOwner == var0) {
                     var1.addEquality(var82.mSolverVariable, var82.mTarget.mSolverVariable, -var82.getMargin(), 5);
                  } else if (var14 && var82.mTarget.mOwner == var0) {
                     var1.addEquality(var82.mSolverVariable, var82.mTarget.mSolverVariable, -var82.getMargin(), 4);
                  }

                  var1.addLowerThan(var82.mSolverVariable, var26.mListAnchors[var61].mTarget.mSolverVariable, -var82.getMargin(), 6);
               }
            }

            if (var13) {
               ConstraintAnchor[] var29 = var0.mListAnchors;
               var50 = var3 + 1;
               var1.addGreaterThan(var29[var50].mSolverVariable, var26.mListAnchors[var50].mSolverVariable, var26.mListAnchors[var50].getMargin(), 8);
            }

            ArrayList var30 = var4.mWeightedMatchConstraintsWidgets;
            if (var30 != null) {
               int var62 = var30.size();
               if (var62 > 1) {
                  float var6;
                  if (var4.mHasUndefinedWeights && !var4.mHasComplexMatchWeights) {
                     var6 = (float)var4.mWidgetsMatchCount;
                  } else {
                     var6 = var5;
                  }

                  var18 = null;
                  var50 = 0;

                  for (float var7 = 0.0F; var50 < var62; var50++) {
                     var20 = (ConstraintWidget)var30.get(var50);
                     var5 = var20.mWeight[var2];
                     if (var5 < 0.0F) {
                        if (var4.mHasComplexMatchWeights) {
                           var1.addEquality(var20.mListAnchors[var3 + 1].mSolverVariable, var20.mListAnchors[var3].mSolverVariable, 0, 4);
                           continue;
                        }

                        var5 = 1.0F;
                     }

                     if (var5 == 0.0F) {
                        var1.addEquality(var20.mListAnchors[var3 + 1].mSolverVariable, var20.mListAnchors[var3].mSolverVariable, 0, 8);
                     } else {
                        if (var18 != null) {
                           var21 = var18.mListAnchors[var3].mSolverVariable;
                           ConstraintAnchor[] var84 = var18.mListAnchors;
                           var10 = var3 + 1;
                           SolverVariable var28 = var84[var10].mSolverVariable;
                           SolverVariable var112 = var20.mListAnchors[var3].mSolverVariable;
                           SolverVariable var27 = var20.mListAnchors[var10].mSolverVariable;
                           ArrayRow var85 = var1.createRow();
                           var85.createRowEqualMatchDimensions(var7, var6, var5, (SolverVariable)var21, var28, var112, var27);
                           var1.addConstraint(var85);
                        }

                        var18 = var20;
                        var7 = var5;
                     }
                  }
               }
            }

            if (var17 == null || var17 != var24 && !var14) {
               if (var10 && var17 != null) {
                  boolean var64;
                  if (var4.mWidgetsMatchCount > 0 && var4.mWidgetsCount == var4.mWidgetsMatchCount) {
                     var64 = true;
                  } else {
                     var64 = false;
                  }

                  var18 = var17;
                  var19 = var17;

                  while (var19 != null) {
                     ConstraintWidget var35 = var19.mNextChainWidget[var2];

                     while (var35 != null && var35.getVisibility() == 8) {
                        var35 = var35.mNextChainWidget[var2];
                     }

                     if (var35 != null || var19 == var24) {
                        ConstraintAnchor var103 = var19.mListAnchors[var3];
                        SolverVariable var114 = var103.mSolverVariable;
                        SolverVariable var46;
                        if (var103.mTarget != null) {
                           var46 = var103.mTarget.mSolverVariable;
                        } else {
                           var46 = null;
                        }

                        if (var18 != var19) {
                           var46 = var18.mListAnchors[var3 + 1].mSolverVariable;
                        } else if (var19 == var17) {
                           if (var22.mListAnchors[var3].mTarget != null) {
                              var46 = var22.mListAnchors[var3].mTarget.mSolverVariable;
                           } else {
                              var46 = null;
                           }
                        }

                        var14 = var103.getMargin();
                        ConstraintAnchor[] var104 = var19.mListAnchors;
                        var13 = var3 + 1;
                        var10 = var104[var13].getMargin();
                        SolverVariable var105;
                        if (var35 != null) {
                           var21 = var35.mListAnchors[var3];
                           var105 = var21.mSolverVariable;
                        } else {
                           var21 = var26.mListAnchors[var13].mTarget;
                           if (var21 != null) {
                              var105 = var21.mSolverVariable;
                           } else {
                              var105 = null;
                           }
                        }

                        SolverVariable var116 = var19.mListAnchors[var13].mSolverVariable;
                        var50 = var10;
                        if (var21 != null) {
                           var50 = var10 + var21.getMargin();
                        }

                        var10 = var14 + var18.mListAnchors[var13].getMargin();
                        if (var114 != null && var46 != null && var105 != null && var116 != null) {
                           if (var19 == var17) {
                              var10 = var17.mListAnchors[var3].getMargin();
                           }

                           if (var19 == var24) {
                              var50 = var24.mListAnchors[var13].getMargin();
                           }

                           byte var74;
                           if (var64) {
                              var74 = 8;
                           } else {
                              var74 = 5;
                           }

                           var1.addCentering(var114, var46, var10, 0.5F, var105, var116, var50, var74);
                        }
                     }

                     if (var19.getVisibility() == 8) {
                        var19 = var18;
                     }

                     var18 = var19;
                     var19 = var35;
                  }
               } else if (var11 && var17 != null) {
                  boolean var56;
                  if (var4.mWidgetsMatchCount > 0 && var4.mWidgetsCount == var4.mWidgetsMatchCount) {
                     var56 = true;
                  } else {
                     var56 = false;
                  }

                  ConstraintWidget var44 = var17;
                  var18 = var17;

                  while (var18 != null) {
                     ConstraintWidget var33 = var18.mNextChainWidget[var2];

                     while (var33 != null && var33.getVisibility() == 8) {
                        var33 = var33.mNextChainWidget[var2];
                     }

                     if (var18 != var17 && var18 != var24 && var33 != null) {
                        if (var33 == var24) {
                           var33 = null;
                        }

                        ConstraintAnchor var92 = var18.mListAnchors[var3];
                        SolverVariable var115 = var92.mSolverVariable;
                        if (var92.mTarget != null) {
                           SolverVariable var100 = var92.mTarget.mSolverVariable;
                        }

                        ConstraintAnchor[] var101 = var44.mListAnchors;
                        var14 = var3 + 1;
                        SolverVariable var117 = var101[var14].mSolverVariable;
                        var13 = var92.getMargin();
                        var10 = var18.mListAnchors[var14].getMargin();
                        SolverVariable var102;
                        SolverVariable var113;
                        if (var33 != null) {
                           var21 = var33.mListAnchors[var3];
                           var102 = var21.mSolverVariable;
                           SolverVariable var93;
                           if (var21.mTarget != null) {
                              var93 = var21.mTarget.mSolverVariable;
                           } else {
                              var93 = null;
                           }

                           var113 = var93;
                        } else {
                           var21 = var24.mListAnchors[var3];
                           SolverVariable var94;
                           if (var21 != null) {
                              var94 = var21.mSolverVariable;
                           } else {
                              var94 = null;
                           }

                           var113 = var18.mListAnchors[var14].mSolverVariable;
                           var102 = var94;
                        }

                        int var63 = var10;
                        if (var21 != null) {
                           var63 = var10 + var21.getMargin();
                        }

                        var14 = var44.mListAnchors[var14].getMargin();
                        byte var69;
                        if (var56) {
                           var69 = 8;
                        } else {
                           var69 = 4;
                        }

                        if (var115 != null && var117 != null && var102 != null && var113 != null) {
                           var1.addCentering(var115, var117, var14 + var13, 0.5F, var102, var113, var63, var69);
                        }
                     }

                     if (var18.getVisibility() != 8) {
                        var44 = var18;
                     }

                     var18 = var33;
                  }

                  ConstraintAnchor var34 = var17.mListAnchors[var3];
                  ConstraintAnchor var45 = var22.mListAnchors[var3].mTarget;
                  ConstraintAnchor[] var88 = var24.mListAnchors;
                  var2 = var3 + 1;
                  ConstraintAnchor var95 = var88[var2];
                  ConstraintAnchor var89 = var26.mListAnchors[var2].mTarget;
                  if (var45 != null) {
                     if (var17 != var24) {
                        var1.addEquality(var34.mSolverVariable, var45.mSolverVariable, var34.getMargin(), 5);
                     } else if (var89 != null) {
                        var1.addCentering(
                           var34.mSolverVariable,
                           var45.mSolverVariable,
                           var34.getMargin(),
                           0.5F,
                           var95.mSolverVariable,
                           var89.mSolverVariable,
                           var95.getMargin(),
                           5
                        );
                     }
                  }

                  if (var89 != null && var17 != var24) {
                     var1.addEquality(var95.mSolverVariable, var89.mSolverVariable, -var95.getMargin(), 5);
                  }
               }
            } else {
               ConstraintAnchor var31 = var22.mListAnchors[var3];
               ConstraintAnchor[] var42 = var26.mListAnchors;
               var50 = var3 + 1;
               ConstraintAnchor var86 = var42[var50];
               SolverVariable var32;
               if (var31.mTarget != null) {
                  var32 = var31.mTarget.mSolverVariable;
               } else {
                  var32 = null;
               }

               SolverVariable var43;
               if (var86.mTarget != null) {
                  var43 = var86.mTarget.mSolverVariable;
               } else {
                  var43 = null;
               }

               ConstraintAnchor var99 = var17.mListAnchors[var3];
               if (var24 != null) {
                  var86 = var24.mListAnchors[var50];
               }

               if (var32 != null && var43 != null) {
                  if (var2 == 0) {
                     var5 = var19.mHorizontalBiasPercent;
                  } else {
                     var5 = var19.mVerticalBiasPercent;
                  }

                  var50 = var99.getMargin();
                  var2 = var86.getMargin();
                  var1.addCentering(var99.mSolverVariable, var32, var50, var5, var43, var86.mSolverVariable, var2, 7);
               }
            }

            if ((var10 || var11) && var17 != null && var17 != var24) {
               ConstraintAnchor var97 = var17.mListAnchors[var3];
               ConstraintWidget var47 = var24;
               if (var24 == null) {
                  var47 = var17;
               }

               ConstraintAnchor[] var36 = var47.mListAnchors;
               var50 = var3 + 1;
               ConstraintAnchor var106 = var36[var50];
               SolverVariable var91;
               if (var97.mTarget != null) {
                  var91 = var97.mTarget.mSolverVariable;
               } else {
                  var91 = null;
               }

               SolverVariable var37;
               if (var106.mTarget != null) {
                  var37 = var106.mTarget.mSolverVariable;
               } else {
                  var37 = null;
               }

               if (var26 != var47) {
                  var21 = var26.mListAnchors[var50];
                  var37 = (SolverVariable)var25;
                  if (var21.mTarget != null) {
                     var37 = var21.mTarget.mSolverVariable;
                  }
               }

               if (var17 == var47) {
                  var97 = var17.mListAnchors[var3];
                  var106 = var17.mListAnchors[var50];
               }

               if (var91 != null && var37 != null) {
                  var2 = var97.getMargin();
                  var3 = var47.mListAnchors[var50].getMargin();
                  var1.addCentering(var97.mSolverVariable, var91, var2, 0.5F, var37, var106.mSolverVariable, var3, 5);
               }
            }

            return;
         }

         ConstraintAnchor var79 = var20.mListAnchors[var3];
         byte var59;
         if (var14) {
            var59 = 1;
         } else {
            var59 = 4;
         }

         var10 = var79.getMargin();
         boolean var16;
         if (var20.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var20.mResolvedMatchConstraintDefault[var2] == 0) {
            var16 = true;
         } else {
            var16 = false;
         }

         int var15 = var10;
         if (var79.mTarget != null) {
            var15 = var10;
            if (var20 != var22) {
               var15 = var10 + var79.mTarget.getMargin();
            }
         }

         if (var14 && var20 != var22 && var20 != var17) {
            var59 = 8;
         }

         if (var79.mTarget != null) {
            if (var20 == var17) {
               var1.addGreaterThan(var79.mSolverVariable, var79.mTarget.mSolverVariable, var15, 6);
            } else {
               var1.addGreaterThan(var79.mSolverVariable, var79.mTarget.mSolverVariable, var15, 8);
            }

            byte var66 = var59;
            if (var16) {
               var66 = var59;
               if (!var14) {
                  var66 = 5;
               }
            }

            if (var20 == var17 && var14 && var20.isInBarrier(var2)) {
               var59 = 5;
            } else {
               var59 = var66;
            }

            var1.addEquality(var79.mSolverVariable, var79.mTarget.mSolverVariable, var15, var59);
         }

         if (var13) {
            if (var20.getVisibility() != 8 && var20.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var1.addGreaterThan(var20.mListAnchors[var3 + 1].mSolverVariable, var20.mListAnchors[var3].mSolverVariable, 0, 5);
            }

            var1.addGreaterThan(var20.mListAnchors[var3].mSolverVariable, var0.mListAnchors[var3].mSolverVariable, 0, 8);
         }

         ConstraintAnchor var23 = var20.mListAnchors[var3 + 1].mTarget;
         var18 = var21;
         if (var23 != null) {
            ConstraintWidget var111 = var23.mOwner;
            var18 = var21;
            if (var111.mListAnchors[var3].mTarget != null) {
               if (var111.mListAnchors[var3].mTarget.mOwner != var20) {
                  var18 = var21;
               } else {
                  var18 = var111;
               }
            }
         }

         if (var18 != null) {
            var20 = var18;
         } else {
            var50 = 1;
         }
      }
   }

   public static void applyChainConstraints(ConstraintWidgetContainer var0, LinearSystem var1, ArrayList<ConstraintWidget> var2, int var3) {
      int var6 = 0;
      byte var4;
      int var5;
      ChainHead[] var7;
      if (var3 == 0) {
         var5 = var0.mHorizontalChainsSize;
         var7 = var0.mHorizontalChainsArray;
         var4 = 0;
      } else {
         var5 = var0.mVerticalChainsSize;
         var7 = var0.mVerticalChainsArray;
         var4 = 2;
      }

      for (; var6 < var5; var6++) {
         ChainHead var8 = var7[var6];
         var8.define();
         if (var2 == null || var2 != null && var2.contains(var8.mFirst)) {
            applyChainConstraints(var0, var1, var3, var4, var8);
         }
      }
   }
}

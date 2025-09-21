package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Flow extends VirtualLayout {
   public static final int HORIZONTAL_ALIGN_CENTER = 2;
   public static final int HORIZONTAL_ALIGN_END = 1;
   public static final int HORIZONTAL_ALIGN_START = 0;
   public static final int VERTICAL_ALIGN_BASELINE = 3;
   public static final int VERTICAL_ALIGN_BOTTOM = 1;
   public static final int VERTICAL_ALIGN_CENTER = 2;
   public static final int VERTICAL_ALIGN_TOP = 0;
   public static final int WRAP_ALIGNED = 2;
   public static final int WRAP_CHAIN = 1;
   public static final int WRAP_CHAIN_NEW = 3;
   public static final int WRAP_NONE = 0;
   private ConstraintWidget[] mAlignedBiggestElementsInCols;
   private ConstraintWidget[] mAlignedBiggestElementsInRows;
   private int[] mAlignedDimensions;
   private ArrayList<Flow.WidgetsList> mChainList;
   private ConstraintWidget[] mDisplayedWidgets;
   private int mDisplayedWidgetsCount;
   private float mFirstHorizontalBias;
   private int mFirstHorizontalStyle;
   private float mFirstVerticalBias;
   private int mFirstVerticalStyle;
   private int mHorizontalAlign;
   private float mHorizontalBias;
   private int mHorizontalGap;
   private int mHorizontalStyle = -1;
   private float mLastHorizontalBias;
   private int mLastHorizontalStyle;
   private float mLastVerticalBias;
   private int mLastVerticalStyle;
   private int mMaxElementsWrap;
   private int mOrientation;
   private int mVerticalAlign;
   private float mVerticalBias;
   private int mVerticalGap;
   private int mVerticalStyle = -1;
   private int mWrapMode;

   public Flow() {
      this.mFirstHorizontalStyle = -1;
      this.mFirstVerticalStyle = -1;
      this.mLastHorizontalStyle = -1;
      this.mLastVerticalStyle = -1;
      this.mHorizontalBias = 0.5F;
      this.mVerticalBias = 0.5F;
      this.mFirstHorizontalBias = 0.5F;
      this.mFirstVerticalBias = 0.5F;
      this.mLastHorizontalBias = 0.5F;
      this.mLastVerticalBias = 0.5F;
      this.mHorizontalGap = 0;
      this.mVerticalGap = 0;
      this.mHorizontalAlign = 2;
      this.mVerticalAlign = 2;
      this.mWrapMode = 0;
      this.mMaxElementsWrap = -1;
      this.mOrientation = 0;
      this.mChainList = new ArrayList<>();
      this.mAlignedBiggestElementsInRows = null;
      this.mAlignedBiggestElementsInCols = null;
      this.mAlignedDimensions = null;
      this.mDisplayedWidgetsCount = 0;
   }

   private void createAlignedConstraints(boolean var1) {
      if (this.mAlignedDimensions != null && this.mAlignedBiggestElementsInCols != null && this.mAlignedBiggestElementsInRows != null) {
         for (int var3 = 0; var3 < this.mDisplayedWidgetsCount; var3++) {
            this.mDisplayedWidgets[var3].resetAnchors();
         }

         int[] var8 = this.mAlignedDimensions;
         int var6 = var8[0];
         int var7 = var8[1];
         ConstraintWidget var15 = null;
         float var2 = this.mHorizontalBias;
         int var11 = 0;

         while (var11 < var6) {
            int var4;
            if (var1) {
               var4 = var6 - var11 - 1;
               var2 = 1.0F - this.mHorizontalBias;
            } else {
               var4 = var11;
            }

            ConstraintWidget var10 = this.mAlignedBiggestElementsInCols[var4];
            ConstraintWidget var9 = var15;
            if (var10 != null) {
               if (var10.getVisibility() == 8) {
                  var9 = var15;
               } else {
                  if (var11 == 0) {
                     var10.connect(var10.mLeft, this.mLeft, this.getPaddingLeft());
                     var10.setHorizontalChainStyle(this.mHorizontalStyle);
                     var10.setHorizontalBiasPercent(var2);
                  }

                  if (var11 == var6 - 1) {
                     var10.connect(var10.mRight, this.mRight, this.getPaddingRight());
                  }

                  if (var11 > 0 && var15 != null) {
                     var10.connect(var10.mLeft, var15.mRight, this.mHorizontalGap);
                     var15.connect(var15.mRight, var10.mLeft, 0);
                  }

                  var9 = var10;
               }
            }

            var11++;
            var15 = var9;
         }

         var11 = 0;
         ConstraintWidget var19 = var15;

         while (var11 < var7) {
            ConstraintWidget var21 = this.mAlignedBiggestElementsInRows[var11];
            ConstraintWidget var16 = var19;
            if (var21 != null) {
               if (var21.getVisibility() == 8) {
                  var16 = var19;
               } else {
                  if (var11 == 0) {
                     var21.connect(var21.mTop, this.mTop, this.getPaddingTop());
                     var21.setVerticalChainStyle(this.mVerticalStyle);
                     var21.setVerticalBiasPercent(this.mVerticalBias);
                  }

                  if (var11 == var7 - 1) {
                     var21.connect(var21.mBottom, this.mBottom, this.getPaddingBottom());
                  }

                  if (var11 > 0 && var19 != null) {
                     var21.connect(var21.mTop, var19.mBottom, this.mVerticalGap);
                     var19.connect(var19.mBottom, var21.mTop, 0);
                  }

                  var16 = var21;
               }
            }

            var11++;
            var19 = var16;
         }

         for (int var13 = 0; var13 < var6; var13++) {
            for (int var14 = 0; var14 < var7; var14++) {
               int var5 = var14 * var6 + var13;
               if (this.mOrientation == 1) {
                  var5 = var13 * var7 + var14;
               }

               ConstraintWidget[] var17 = this.mDisplayedWidgets;
               if (var5 < var17.length) {
                  ConstraintWidget var22 = var17[var5];
                  if (var22 != null && var22.getVisibility() != 8) {
                     var19 = this.mAlignedBiggestElementsInCols[var13];
                     ConstraintWidget var18 = this.mAlignedBiggestElementsInRows[var14];
                     if (var22 != var19) {
                        var22.connect(var22.mLeft, var19.mLeft, 0);
                        var22.connect(var22.mRight, var19.mRight, 0);
                     }

                     if (var22 != var18) {
                        var22.connect(var22.mTop, var18.mTop, 0);
                        var22.connect(var22.mBottom, var18.mBottom, 0);
                     }
                  }
               }
            }
         }
      }
   }

   private final int getWidgetHeight(ConstraintWidget var1, int var2) {
      if (var1 == null) {
         return 0;
      } else {
         if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (var1.mMatchConstraintDefaultHeight == 0) {
               return 0;
            }

            if (var1.mMatchConstraintDefaultHeight == 2) {
               var2 = (int)(var1.mMatchConstraintPercentHeight * (float)var2);
               if (var2 != var1.getHeight()) {
                  var1.setMeasureRequested(true);
                  this.measure(var1, var1.getHorizontalDimensionBehaviour(), var1.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, var2);
               }

               return var2;
            }

            if (var1.mMatchConstraintDefaultHeight == 1) {
               return var1.getHeight();
            }

            if (var1.mMatchConstraintDefaultHeight == 3) {
               return (int)((float)var1.getWidth() * var1.mDimensionRatio + 0.5F);
            }
         }

         return var1.getHeight();
      }
   }

   private final int getWidgetWidth(ConstraintWidget var1, int var2) {
      if (var1 == null) {
         return 0;
      } else {
         if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (var1.mMatchConstraintDefaultWidth == 0) {
               return 0;
            }

            if (var1.mMatchConstraintDefaultWidth == 2) {
               var2 = (int)(var1.mMatchConstraintPercentWidth * (float)var2);
               if (var2 != var1.getWidth()) {
                  var1.setMeasureRequested(true);
                  this.measure(var1, ConstraintWidget.DimensionBehaviour.FIXED, var2, var1.getVerticalDimensionBehaviour(), var1.getHeight());
               }

               return var2;
            }

            if (var1.mMatchConstraintDefaultWidth == 1) {
               return var1.getWidth();
            }

            if (var1.mMatchConstraintDefaultWidth == 3) {
               return (int)((float)var1.getHeight() * var1.mDimensionRatio + 0.5F);
            }
         }

         return var1.getWidth();
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private void measureAligned(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      int var17;
      int var20;
      if (var3 == 0) {
         var17 = this.mMaxElementsWrap;
         int var8 = var17;
         if (var17 <= 0) {
            var17 = 0;
            int var9 = 0;
            var20 = 0;

            while (true) {
               var8 = var17;
               if (var9 >= var2) {
                  break;
               }

               var8 = var20;
               if (var9 > 0) {
                  var8 = var20 + this.mHorizontalGap;
               }

               ConstraintWidget var13 = var1[var9];
               if (var13 == null) {
                  var20 = var8;
               } else {
                  var20 = var8 + this.getWidgetWidth(var13, var4);
                  if (var20 > var4) {
                     var8 = var17;
                     break;
                  }

                  var17++;
               }

               var9++;
            }
         }

         var20 = var8;
         var17 = 0;
      } else {
         var17 = this.mMaxElementsWrap;
         int var23 = var17;
         if (var17 <= 0) {
            var17 = 0;
            int var27 = 0;
            var20 = 0;

            while (true) {
               var23 = var17;
               if (var27 >= var2) {
                  break;
               }

               var23 = var20;
               if (var27 > 0) {
                  var23 = var20 + this.mVerticalGap;
               }

               ConstraintWidget var39 = var1[var27];
               if (var39 == null) {
                  var20 = var23;
               } else {
                  var20 = var23 + this.getWidgetHeight(var39, var4);
                  if (var20 > var4) {
                     var23 = var17;
                     break;
                  }

                  var17++;
               }

               var27++;
            }
         }

         var20 = 0;
         var17 = var23;
      }

      if (this.mAlignedDimensions == null) {
         this.mAlignedDimensions = new int[2];
      }

      boolean var12;
      if (var17 == 0 && var3 == 1) {
         var12 = true;
         var17 = var17;
         var20 = var20;
      } else if (var20 == 0) {
         if (var3 == 0) {
            var12 = true;
            var17 = var17;
            var20 = var20;
         } else {
            var12 = false;
         }
      } else {
         var12 = false;
      }

      while (!var12) {
         if (var3 == 0) {
            var17 = (int)Math.ceil((double)((float)var2 / (float)var20));
         } else {
            var20 = (int)Math.ceil((double)((float)var2 / (float)var17));
         }

         ConstraintWidget[] var40 = this.mAlignedBiggestElementsInCols;
         if (var40 != null) {
            if (var40.length < var20) {
               this.mAlignedBiggestElementsInCols = new ConstraintWidget[var20];
            } else {
               Arrays.fill(var40, null);
            }
         } else {
            this.mAlignedBiggestElementsInCols = new ConstraintWidget[var20];
         }

         var40 = this.mAlignedBiggestElementsInRows;
         int var25;
         if (var40 != null) {
            if (var40.length < var17) {
               this.mAlignedBiggestElementsInRows = new ConstraintWidget[var17];
               var25 = 0;
            } else {
               Arrays.fill(var40, null);
               var25 = 0;
            }
         } else {
            this.mAlignedBiggestElementsInRows = new ConstraintWidget[var17];
            var25 = 0;
         }

         while (var25 < var20) {
            int var28 = 0;

            while (var28 < var17) {
               int var10 = var28 * var20 + var25;
               if (var3 == 1) {
                  var10 = var25 * var17 + var28;
               }

               if (var10 >= var1.length) {
                  var28++;
               } else {
                  ConstraintWidget var42 = var1[var10];
                  if (var42 == null) {
                     var28++;
                  } else {
                     var10 = this.getWidgetWidth(var42, var4);
                     ConstraintWidget[] var14 = this.mAlignedBiggestElementsInCols;
                     if (var14[var25] != null) {
                        if (var14[var25].getWidth() < var10) {
                           this.mAlignedBiggestElementsInCols[var25] = var42;
                        }
                     } else {
                        this.mAlignedBiggestElementsInCols[var25] = var42;
                     }

                     var10 = this.getWidgetHeight(var42, var4);
                     var14 = this.mAlignedBiggestElementsInRows;
                     if (var14[var28] != null) {
                        if (var14[var28].getHeight() < var10) {
                           this.mAlignedBiggestElementsInRows[var28] = var42;
                           var28++;
                        } else {
                           var28++;
                        }
                     } else {
                        this.mAlignedBiggestElementsInRows[var28] = var42;
                        var28++;
                     }
                  }
               }
            }

            var25++;
         }

         int var29 = 0;
         var25 = 0;

         while (var29 < var20) {
            ConstraintWidget var43 = this.mAlignedBiggestElementsInCols[var29];
            int var33 = var25;
            if (var43 != null) {
               var33 = var25;
               if (var29 > 0) {
                  var33 = var25 + this.mHorizontalGap;
               }

               var33 += this.getWidgetWidth(var43, var4);
            }

            var29++;
            var25 = var33;
         }

         int var35 = 0;
         var29 = 0;

         while (var35 < var17) {
            ConstraintWidget var44 = this.mAlignedBiggestElementsInRows[var35];
            int var11 = var29;
            if (var44 != null) {
               var11 = var29;
               if (var35 > 0) {
                  var11 = var29 + this.mVerticalGap;
               }

               var11 += this.getWidgetHeight(var44, var4);
            }

            var35++;
            var29 = var11;
         }

         var5[0] = var25;
         var5[1] = var29;
         int var38;
         if (var3 == 0) {
            var38 = var17;
            var35 = var20;
            if (var25 > var4) {
               var38 = var17;
               var35 = var20;
               if (var20 > 1) {
                  var20--;
                  continue;
               }
            }
         } else {
            var38 = var17;
            var35 = var20;
            if (var29 > var4) {
               var38 = var17;
               var35 = var20;
               if (var17 > 1) {
                  var17--;
                  continue;
               }
            }
         }

         var12 = true;
         var17 = var38;
         var20 = var35;
      }

      int[] var15 = this.mAlignedDimensions;
      var15[0] = var20;
      var15[1] = var17;
   }

   private void measureChainWrap(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      if (var2 != 0) {
         this.mChainList.clear();
         Flow.WidgetsList var14 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
         this.mChainList.add(var14);
         int var7;
         if (var3 == 0) {
            int var6 = 0;
            int var8 = 0;
            int var9 = 0;

            while (true) {
               var7 = var6;
               if (var9 >= var2) {
                  break;
               }

               ConstraintWidget var16 = var1[var9];
               int var11 = this.getWidgetWidth(var16, var4);
               var7 = var6;
               if (var16.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var6 + 1;
               }

               boolean var25;
               if ((var8 == var4 || this.mHorizontalGap + var8 + var11 > var4) && var14.biggest != null) {
                  var25 = true;
               } else {
                  var25 = false;
               }

               boolean var10 = var25;
               if (!var25) {
                  var10 = var25;
                  if (var9 > 0) {
                     int var12 = this.mMaxElementsWrap;
                     var10 = var25;
                     if (var12 > 0) {
                        var10 = var25;
                        if (var9 % var12 == 0) {
                           var10 = true;
                        }
                     }
                  }
               }

               label143: {
                  Flow.WidgetsList var15;
                  if (var10) {
                     var15 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                     var15.setStartIndex(var9);
                     this.mChainList.add(var15);
                  } else {
                     var15 = var14;
                     if (var9 > 0) {
                        var8 += this.mHorizontalGap + var11;
                        break label143;
                     }
                  }

                  var8 = var11;
                  var14 = var15;
               }

               var14.add(var16);
               var9++;
               var6 = var7;
            }
         } else {
            int var26 = 0;
            int var33 = 0;
            int var36 = 0;
            Flow.WidgetsList var51 = var14;

            while (true) {
               var7 = var26;
               if (var36 >= var2) {
                  break;
               }

               ConstraintWidget var53 = var1[var36];
               int var42 = this.getWidgetHeight(var53, var4);
               var7 = var26;
               if (var53.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var26 + 1;
               }

               boolean var27;
               if ((var33 == var4 || this.mVerticalGap + var33 + var42 > var4) && var51.biggest != null) {
                  var27 = true;
               } else {
                  var27 = false;
               }

               boolean var39 = var27;
               if (!var27) {
                  var39 = var27;
                  if (var36 > 0) {
                     int var45 = this.mMaxElementsWrap;
                     var39 = var27;
                     if (var45 > 0) {
                        var39 = var27;
                        if (var36 % var45 == 0) {
                           var39 = true;
                        }
                     }
                  }
               }

               label121: {
                  if (var39) {
                     var14 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                     var14.setStartIndex(var36);
                     this.mChainList.add(var14);
                  } else {
                     var14 = var51;
                     if (var36 > 0) {
                        var33 += this.mVerticalGap + var42;
                        var14 = var51;
                        break label121;
                     }
                  }

                  var33 = var42;
               }

               var14.add(var53);
               var36++;
               var26 = var7;
               var51 = var14;
            }
         }

         int var13 = this.mChainList.size();
         ConstraintAnchor var19 = this.mLeft;
         ConstraintAnchor var54 = this.mTop;
         ConstraintAnchor var50 = this.mRight;
         ConstraintAnchor var52 = this.mBottom;
         int var34 = this.getPaddingLeft();
         int var37 = this.getPaddingTop();
         int var43 = this.getPaddingRight();
         int var40 = this.getPaddingBottom();
         boolean var20;
         if (this.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            && this.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var20 = 0;
         } else {
            var20 = 1;
         }

         if (var7 > 0 && var20) {
            for (int var21 = 0; var21 < var13; var21++) {
               Flow.WidgetsList var17 = this.mChainList.get(var21);
               if (var3 == 0) {
                  var17.measureMatchConstraints(var4 - var17.getWidth());
               } else {
                  var17.measureMatchConstraints(var4 - var17.getHeight());
               }
            }
         }

         int var28 = 0;
         int var46 = 0;
         var7 = 0;

         while (var7 < var13) {
            Flow.WidgetsList var18 = this.mChainList.get(var7);
            if (var3 == 0) {
               if (var7 < var13 - 1) {
                  var52 = this.mChainList.get(var7 + 1).biggest.mTop;
                  var20 = 0;
               } else {
                  var52 = this.mBottom;
                  var20 = this.getPaddingBottom();
               }

               ConstraintAnchor var55 = var18.biggest.mBottom;
               var18.setup(var3, var19, var54, var50, var52, var34, var37, var43, var20, var4);
               var37 = Math.max(var46, var18.getWidth());
               var40 = var28 + var18.getHeight();
               var28 = var40;
               if (var7 > 0) {
                  var28 = var40 + this.mVerticalGap;
               }

               var54 = var55;
               byte var47 = 0;
               var40 = var20;
               var20 = var37;
               var37 = var47;
            } else {
               if (var7 < var13 - 1) {
                  var50 = this.mChainList.get(var7 + 1).biggest.mLeft;
                  var20 = 0;
               } else {
                  var50 = this.mRight;
                  var20 = this.getPaddingRight();
               }

               ConstraintAnchor var56 = var18.biggest.mRight;
               var18.setup(var3, var19, var54, var50, var52, var34, var37, var20, var40, var4);
               var43 = var46 + var18.getWidth();
               var34 = Math.max(var28, var18.getHeight());
               var28 = var43;
               if (var7 > 0) {
                  var28 = var43 + this.mHorizontalGap;
               }

               var43 = var20;
               var19 = var56;
               byte var48 = 0;
               var20 = var28;
               var28 = var34;
               var34 = var48;
            }

            var7++;
            var46 = var20;
         }

         var5[0] = var46;
         var5[1] = var28;
      }
   }

   private void measureChainWrap_new(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      if (var2 != 0) {
         this.mChainList.clear();
         Flow.WidgetsList var14 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
         this.mChainList.add(var14);
         int var7;
         if (var3 == 0) {
            int var10 = 0;
            int var6 = 0;
            int var8 = 0;
            int var9 = 0;

            while (true) {
               var7 = var6;
               if (var9 >= var2) {
                  break;
               }

               int var12 = var10 + 1;
               ConstraintWidget var15 = var1[var9];
               var10 = this.getWidgetWidth(var15, var4);
               var7 = var6;
               if (var15.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var6 + 1;
               }

               boolean var25;
               if ((var8 == var4 || this.mHorizontalGap + var8 + var10 > var4) && var14.biggest != null) {
                  var25 = 1;
               } else {
                  var25 = 0;
               }

               boolean var11 = (boolean)var25;
               if (!var25) {
                  var11 = (boolean)var25;
                  if (var9 > 0) {
                     int var13 = this.mMaxElementsWrap;
                     var11 = (boolean)var25;
                     if (var13 > 0) {
                        var11 = (boolean)var25;
                        if (var12 > var13) {
                           var11 = true;
                        }
                     }
                  }
               }

               if (var11) {
                  var14 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                  var14.setStartIndex(var9);
                  this.mChainList.add(var14);
                  var25 = var12;
                  var8 = var10;
               } else {
                  if (var9 > 0) {
                     var8 += this.mHorizontalGap + var10;
                  } else {
                     var8 = var10;
                  }

                  var25 = 0;
               }

               var14.add(var15);
               var9++;
               var10 = var25;
               var6 = var7;
            }
         } else {
            int var38 = 0;
            int var27 = 0;
            int var35 = 0;

            while (true) {
               var7 = var27;
               if (var35 >= var2) {
                  break;
               }

               ConstraintWidget var16 = var1[var35];
               int var45 = this.getWidgetHeight(var16, var4);
               var7 = var27;
               if (var16.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var27 + 1;
               }

               boolean var28;
               if ((var38 == var4 || this.mVerticalGap + var38 + var45 > var4) && var14.biggest != null) {
                  var28 = 1;
               } else {
                  var28 = 0;
               }

               boolean var42 = (boolean)var28;
               if (!var28) {
                  var42 = (boolean)var28;
                  if (var35 > 0) {
                     int var48 = this.mMaxElementsWrap;
                     var42 = (boolean)var28;
                     if (var48 > 0) {
                        var42 = (boolean)var28;
                        if (var48 < 0) {
                           var42 = true;
                        }
                     }
                  }
               }

               label127: {
                  Flow.WidgetsList var54;
                  if (var42) {
                     var54 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                     var54.setStartIndex(var35);
                     this.mChainList.add(var54);
                  } else {
                     var54 = var14;
                     if (var35 > 0) {
                        var28 = var38 + this.mVerticalGap + var45;
                        break label127;
                     }
                  }

                  var28 = var45;
                  var14 = var54;
               }

               var14.add(var16);
               var35++;
               var38 = var28;
               var27 = var7;
            }
         }

         int var52 = this.mChainList.size();
         ConstraintAnchor var19 = this.mLeft;
         ConstraintAnchor var56 = this.mTop;
         ConstraintAnchor var53 = this.mRight;
         ConstraintAnchor var55 = this.mBottom;
         int var36 = this.getPaddingLeft();
         int var39 = this.getPaddingTop();
         int var46 = this.getPaddingRight();
         int var43 = this.getPaddingBottom();
         boolean var20;
         if (this.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
            && this.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var20 = 0;
         } else {
            var20 = 1;
         }

         if (var7 > 0 && var20) {
            for (int var21 = 0; var21 < var52; var21++) {
               Flow.WidgetsList var17 = this.mChainList.get(var21);
               if (var3 == 0) {
                  var17.measureMatchConstraints(var4 - var17.getWidth());
               } else {
                  var17.measureMatchConstraints(var4 - var17.getHeight());
               }
            }
         }

         int var30 = 0;
         int var49 = 0;
         var7 = 0;

         while (var7 < var52) {
            Flow.WidgetsList var18 = this.mChainList.get(var7);
            if (var3 == 0) {
               if (var7 < var52 - 1) {
                  var55 = this.mChainList.get(var7 + 1).biggest.mTop;
                  var20 = 0;
               } else {
                  var55 = this.mBottom;
                  var20 = this.getPaddingBottom();
               }

               ConstraintAnchor var57 = var18.biggest.mBottom;
               var18.setup(var3, var19, var56, var53, var55, var36, var39, var46, var20, var4);
               var39 = Math.max(var49, var18.getWidth());
               var43 = var30 + var18.getHeight();
               var30 = var43;
               if (var7 > 0) {
                  var30 = var43 + this.mVerticalGap;
               }

               var56 = var57;
               byte var50 = 0;
               var43 = var20;
               var20 = var39;
               var39 = var50;
            } else {
               if (var7 < var52 - 1) {
                  var53 = this.mChainList.get(var7 + 1).biggest.mLeft;
                  var20 = 0;
               } else {
                  var53 = this.mRight;
                  var20 = this.getPaddingRight();
               }

               ConstraintAnchor var58 = var18.biggest.mRight;
               var18.setup(var3, var19, var56, var53, var55, var36, var39, var20, var43, var4);
               var46 = var49 + var18.getWidth();
               var36 = Math.max(var30, var18.getHeight());
               var30 = var46;
               if (var7 > 0) {
                  var30 = var46 + this.mHorizontalGap;
               }

               var46 = var20;
               var19 = var58;
               byte var51 = 0;
               var20 = var30;
               var30 = var36;
               var36 = var51;
            }

            var7++;
            var49 = var20;
         }

         var5[0] = var49;
         var5[1] = var30;
      }
   }

   private void measureNoWrap(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      if (var2 != 0) {
         Flow.WidgetsList var10;
         if (this.mChainList.size() == 0) {
            var10 = new Flow.WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
            this.mChainList.add(var10);
         } else {
            var10 = this.mChainList.get(0);
            var10.clear();
            ConstraintAnchor var12 = this.mLeft;
            ConstraintAnchor var11 = this.mTop;
            ConstraintAnchor var14 = this.mRight;
            ConstraintAnchor var13 = this.mBottom;
            int var9 = this.getPaddingLeft();
            int var8 = this.getPaddingTop();
            int var6 = this.getPaddingRight();
            int var7 = this.getPaddingBottom();
            var10.setup(var3, var12, var11, var14, var13, var9, var8, var6, var7, var4);
         }

         for (int var15 = 0; var15 < var2; var15++) {
            var10.add(var1[var15]);
         }

         var5[0] = var10.getWidth();
         var5[1] = var10.getHeight();
      }
   }

   @Override
   public void addToSolver(LinearSystem var1, boolean var2) {
      super.addToSolver(var1, var2);
      if (this.getParent() != null && ((ConstraintWidgetContainer)this.getParent()).isRtl()) {
         var2 = true;
      } else {
         var2 = false;
      }

      int var3 = this.mWrapMode;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 == 3) {
                  int var4 = this.mChainList.size();

                  for (int var9 = 0; var9 < var4; var9++) {
                     Flow.WidgetsList var6 = this.mChainList.get(var9);
                     boolean var5;
                     if (var9 == var4 - 1) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     var6.createConstraints(var2, var9, var5);
                  }
               }
            } else {
               this.createAlignedConstraints(var2);
            }
         } else {
            int var11 = this.mChainList.size();

            for (int var10 = 0; var10 < var11; var10++) {
               Flow.WidgetsList var7 = this.mChainList.get(var10);
               boolean var12;
               if (var10 == var11 - 1) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               var7.createConstraints(var2, var10, var12);
            }
         }
      } else if (this.mChainList.size() > 0) {
         this.mChainList.get(0).createConstraints(var2, 0, true);
      }

      this.needsCallbackFromSolver(false);
   }

   @Override
   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      Flow var3 = (Flow)var1;
      this.mHorizontalStyle = var3.mHorizontalStyle;
      this.mVerticalStyle = var3.mVerticalStyle;
      this.mFirstHorizontalStyle = var3.mFirstHorizontalStyle;
      this.mFirstVerticalStyle = var3.mFirstVerticalStyle;
      this.mLastHorizontalStyle = var3.mLastHorizontalStyle;
      this.mLastVerticalStyle = var3.mLastVerticalStyle;
      this.mHorizontalBias = var3.mHorizontalBias;
      this.mVerticalBias = var3.mVerticalBias;
      this.mFirstHorizontalBias = var3.mFirstHorizontalBias;
      this.mFirstVerticalBias = var3.mFirstVerticalBias;
      this.mLastHorizontalBias = var3.mLastHorizontalBias;
      this.mLastVerticalBias = var3.mLastVerticalBias;
      this.mHorizontalGap = var3.mHorizontalGap;
      this.mVerticalGap = var3.mVerticalGap;
      this.mHorizontalAlign = var3.mHorizontalAlign;
      this.mVerticalAlign = var3.mVerticalAlign;
      this.mWrapMode = var3.mWrapMode;
      this.mMaxElementsWrap = var3.mMaxElementsWrap;
      this.mOrientation = var3.mOrientation;
   }

   public float getMaxElementsWrap() {
      return (float)this.mMaxElementsWrap;
   }

   @Override
   public void measure(int var1, int var2, int var3, int var4) {
      if (this.mWidgetsCount > 0 && !this.measureChildren()) {
         this.setMeasure(0, 0);
         this.needsCallbackFromSolver(false);
      } else {
         int var11 = this.getPaddingLeft();
         int var12 = this.getPaddingRight();
         int var9 = this.getPaddingTop();
         int var10 = this.getPaddingBottom();
         int[] var15 = new int[2];
         int var6 = var2 - var11 - var12;
         int var5 = this.mOrientation;
         if (var5 == 1) {
            var6 = var4 - var9 - var10;
         }

         if (var5 == 0) {
            if (this.mHorizontalStyle == -1) {
               this.mHorizontalStyle = 0;
            }

            if (this.mVerticalStyle == -1) {
               this.mVerticalStyle = 0;
            }
         } else {
            if (this.mHorizontalStyle == -1) {
               this.mHorizontalStyle = 0;
            }

            if (this.mVerticalStyle == -1) {
               this.mVerticalStyle = 0;
            }
         }

         ConstraintWidget[] var14 = this.mWidgets;
         int var8 = 0;
         var5 = 0;

         while (var8 < this.mWidgetsCount) {
            int var7 = var5;
            if (this.mWidgets[var8].getVisibility() == 8) {
               var7 = var5 + 1;
            }

            var8++;
            var5 = var7;
         }

         int var24 = this.mWidgetsCount;
         if (var5 > 0) {
            var14 = new ConstraintWidget[this.mWidgetsCount - var5];
            var24 = 0;
            var5 = 0;

            while (var24 < this.mWidgetsCount) {
               ConstraintWidget var16 = this.mWidgets[var24];
               var8 = var5;
               if (var16.getVisibility() != 8) {
                  var14[var5] = var16;
                  var8 = var5 + 1;
               }

               var24++;
               var5 = var8;
            }

            var24 = var5;
         }

         this.mDisplayedWidgets = var14;
         this.mDisplayedWidgetsCount = var24;
         var5 = this.mWrapMode;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 == 3) {
                     this.measureChainWrap_new(var14, var24, this.mOrientation, var6, var15);
                  }
               } else {
                  this.measureAligned(var14, var24, this.mOrientation, var6, var15);
               }
            } else {
               this.measureChainWrap(var14, var24, this.mOrientation, var6, var15);
            }
         } else {
            this.measureNoWrap(var14, var24, this.mOrientation, var6, var15);
         }

         boolean var13 = true;
         var6 = var15[0] + var11 + var12;
         var5 = var15[1] + var9 + var10;
         if (var1 == 1073741824) {
            var1 = var2;
         } else if (var1 == Integer.MIN_VALUE) {
            var1 = Math.min(var6, var2);
         } else if (var1 == 0) {
            var1 = var6;
         } else {
            var1 = 0;
         }

         if (var3 == 1073741824) {
            var2 = var4;
         } else if (var3 == Integer.MIN_VALUE) {
            var2 = Math.min(var5, var4);
         } else if (var3 == 0) {
            var2 = var5;
         } else {
            var2 = 0;
         }

         this.setMeasure(var1, var2);
         this.setWidth(var1);
         this.setHeight(var2);
         if (this.mWidgetsCount <= 0) {
            var13 = false;
         }

         this.needsCallbackFromSolver(var13);
      }
   }

   public void setFirstHorizontalBias(float var1) {
      this.mFirstHorizontalBias = var1;
   }

   public void setFirstHorizontalStyle(int var1) {
      this.mFirstHorizontalStyle = var1;
   }

   public void setFirstVerticalBias(float var1) {
      this.mFirstVerticalBias = var1;
   }

   public void setFirstVerticalStyle(int var1) {
      this.mFirstVerticalStyle = var1;
   }

   public void setHorizontalAlign(int var1) {
      this.mHorizontalAlign = var1;
   }

   public void setHorizontalBias(float var1) {
      this.mHorizontalBias = var1;
   }

   public void setHorizontalGap(int var1) {
      this.mHorizontalGap = var1;
   }

   public void setHorizontalStyle(int var1) {
      this.mHorizontalStyle = var1;
   }

   public void setLastHorizontalBias(float var1) {
      this.mLastHorizontalBias = var1;
   }

   public void setLastHorizontalStyle(int var1) {
      this.mLastHorizontalStyle = var1;
   }

   public void setLastVerticalBias(float var1) {
      this.mLastVerticalBias = var1;
   }

   public void setLastVerticalStyle(int var1) {
      this.mLastVerticalStyle = var1;
   }

   public void setMaxElementsWrap(int var1) {
      this.mMaxElementsWrap = var1;
   }

   public void setOrientation(int var1) {
      this.mOrientation = var1;
   }

   public void setVerticalAlign(int var1) {
      this.mVerticalAlign = var1;
   }

   public void setVerticalBias(float var1) {
      this.mVerticalBias = var1;
   }

   public void setVerticalGap(int var1) {
      this.mVerticalGap = var1;
   }

   public void setVerticalStyle(int var1) {
      this.mVerticalStyle = var1;
   }

   public void setWrapMode(int var1) {
      this.mWrapMode = var1;
   }

   private class WidgetsList {
      private ConstraintWidget biggest;
      int biggestDimension;
      private ConstraintAnchor mBottom;
      private int mCount;
      private int mHeight;
      private ConstraintAnchor mLeft;
      private int mMax;
      private int mNbMatchConstraintsWidgets;
      private int mOrientation;
      private int mPaddingBottom;
      private int mPaddingLeft;
      private int mPaddingRight;
      private int mPaddingTop;
      private ConstraintAnchor mRight;
      private int mStartIndex;
      private ConstraintAnchor mTop;
      private int mWidth;
      final Flow this$0;

      public WidgetsList(Flow var1, int var2, ConstraintAnchor var3, ConstraintAnchor var4, ConstraintAnchor var5, ConstraintAnchor var6, int var7) {
         this.this$0 = var1;
         this.mOrientation = 0;
         this.biggest = null;
         this.biggestDimension = 0;
         this.mPaddingLeft = 0;
         this.mPaddingTop = 0;
         this.mPaddingRight = 0;
         this.mPaddingBottom = 0;
         this.mWidth = 0;
         this.mHeight = 0;
         this.mStartIndex = 0;
         this.mCount = 0;
         this.mNbMatchConstraintsWidgets = 0;
         this.mMax = 0;
         this.mOrientation = var2;
         this.mLeft = var3;
         this.mTop = var4;
         this.mRight = var5;
         this.mBottom = var6;
         this.mPaddingLeft = var1.getPaddingLeft();
         this.mPaddingTop = var1.getPaddingTop();
         this.mPaddingRight = var1.getPaddingRight();
         this.mPaddingBottom = var1.getPaddingBottom();
         this.mMax = var7;
      }

      private void recomputeDimensions() {
         this.mWidth = 0;
         this.mHeight = 0;
         this.biggest = null;
         this.biggestDimension = 0;
         int var3 = this.mCount;

         for (int var1 = 0; var1 < var3 && this.mStartIndex + var1 < this.this$0.mDisplayedWidgetsCount; var1++) {
            ConstraintWidget var6 = this.this$0.mDisplayedWidgets[this.mStartIndex + var1];
            if (this.mOrientation == 0) {
               int var4 = var6.getWidth();
               int var2 = this.this$0.mHorizontalGap;
               if (var6.getVisibility() == 8) {
                  var2 = 0;
               }

               this.mWidth += var4 + var2;
               var2 = this.this$0.getWidgetHeight(var6, this.mMax);
               if (this.biggest == null || this.biggestDimension < var2) {
                  this.biggest = var6;
                  this.biggestDimension = var2;
                  this.mHeight = var2;
               }
            } else {
               int var9 = this.this$0.getWidgetWidth(var6, this.mMax);
               int var5 = this.this$0.getWidgetHeight(var6, this.mMax);
               int var8 = this.this$0.mVerticalGap;
               if (var6.getVisibility() == 8) {
                  var8 = 0;
               }

               this.mHeight += var5 + var8;
               if (this.biggest == null || this.biggestDimension < var9) {
                  this.biggest = var6;
                  this.biggestDimension = var9;
                  this.mWidth = var9;
               }
            }
         }
      }

      public void add(ConstraintWidget var1) {
         int var2 = this.mOrientation;
         int var3 = 0;
         int var4 = 0;
         if (var2 == 0) {
            var2 = this.this$0.getWidgetWidth(var1, this.mMax);
            if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               this.mNbMatchConstraintsWidgets++;
               var2 = 0;
            }

            var3 = this.this$0.mHorizontalGap;
            if (var1.getVisibility() == 8) {
               var3 = var4;
            }

            this.mWidth += var2 + var3;
            var2 = this.this$0.getWidgetHeight(var1, this.mMax);
            if (this.biggest == null || this.biggestDimension < var2) {
               this.biggest = var1;
               this.biggestDimension = var2;
               this.mHeight = var2;
            }
         } else {
            int var5 = this.this$0.getWidgetWidth(var1, this.mMax);
            var2 = this.this$0.getWidgetHeight(var1, this.mMax);
            if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               this.mNbMatchConstraintsWidgets++;
               var2 = 0;
            }

            var4 = this.this$0.mVerticalGap;
            if (var1.getVisibility() != 8) {
               var3 = var4;
            }

            this.mHeight += var2 + var3;
            if (this.biggest == null || this.biggestDimension < var5) {
               this.biggest = var1;
               this.biggestDimension = var5;
               this.mWidth = var5;
            }
         }

         this.mCount++;
      }

      public void clear() {
         this.biggestDimension = 0;
         this.biggest = null;
         this.mWidth = 0;
         this.mHeight = 0;
         this.mStartIndex = 0;
         this.mCount = 0;
         this.mNbMatchConstraintsWidgets = 0;
      }

      public void createConstraints(boolean var1, int var2, boolean var3) {
         int var12 = this.mCount;

         for (int var6 = 0; var6 < var12 && this.mStartIndex + var6 < this.this$0.mDisplayedWidgetsCount; var6++) {
            ConstraintWidget var13 = this.this$0.mDisplayedWidgets[this.mStartIndex + var6];
            if (var13 != null) {
               var13.resetAnchors();
            }
         }

         if (var12 != 0 && this.biggest != null) {
            boolean var9;
            if (var3 && var2 == 0) {
               var9 = true;
            } else {
               var9 = false;
            }

            int var29 = 0;
            int var7 = -1;
            int var8 = -1;

            while (var29 < var12) {
               int var10;
               if (var1) {
                  var10 = var12 - 1 - var29;
               } else {
                  var10 = var29;
               }

               if (this.mStartIndex + var10 >= this.this$0.mDisplayedWidgetsCount) {
                  break;
               }

               ConstraintWidget var41 = this.this$0.mDisplayedWidgets[this.mStartIndex + var10];
               int var11 = var7;
               var10 = var8;
               if (var41 != null) {
                  var11 = var7;
                  var10 = var8;
                  if (var41.getVisibility() == 0) {
                     var8 = var7;
                     if (var7 == -1) {
                        var8 = var29;
                     }

                     var10 = var29;
                     var11 = var8;
                  }
               }

               var29++;
               var7 = var11;
               var8 = var10;
            }

            ConstraintWidget var14 = null;
            ConstraintWidget var42 = null;
            if (this.mOrientation == 0) {
               ConstraintWidget var16 = this.biggest;
               var16.setVerticalChainStyle(this.this$0.mVerticalStyle);
               int var37 = this.mPaddingTop;
               var29 = var37;
               if (var2 > 0) {
                  var29 = var37 + this.this$0.mVerticalGap;
               }

               var16.mTop.connect(this.mTop, var29);
               if (var3) {
                  var16.mBottom.connect(this.mBottom, this.mPaddingBottom);
               }

               if (var2 > 0) {
                  this.mTop.mOwner.mBottom.connect(var16.mTop, 0);
               }

               label278: {
                  if (this.this$0.mVerticalAlign == 3 && !var16.hasBaseline()) {
                     for (int var17 = 0; var17 < var12; var17++) {
                        if (var1) {
                           var29 = var12 - 1 - var17;
                        } else {
                           var29 = var17;
                        }

                        if (this.mStartIndex + var29 >= this.this$0.mDisplayedWidgetsCount) {
                           break;
                        }

                        var14 = this.this$0.mDisplayedWidgets[this.mStartIndex + var29];
                        if (((ConstraintWidget)var14).hasBaseline()) {
                           break label278;
                        }
                     }
                  }

                  var14 = var16;
               }

               for (int var32 = 0; var32 < var12; var32++) {
                  if (var1) {
                     var2 = var12 - 1 - var32;
                  } else {
                     var2 = var32;
                  }

                  if (this.mStartIndex + var2 >= this.this$0.mDisplayedWidgetsCount) {
                     break;
                  }

                  ConstraintWidget var15 = this.this$0.mDisplayedWidgets[this.mStartIndex + var2];
                  if (var15 != null) {
                     if (var32 == 0) {
                        var15.connect(var15.mLeft, this.mLeft, this.mPaddingLeft);
                     }

                     if (var2 == 0) {
                        var37 = this.this$0.mHorizontalStyle;
                        float var5 = this.this$0.mHorizontalBias;
                        float var4 = var5;
                        if (var1) {
                           var4 = 1.0F - var5;
                        }

                        label250: {
                           label330: {
                              if (this.mStartIndex == 0 && this.this$0.mFirstHorizontalStyle != -1) {
                                 var2 = this.this$0.mFirstHorizontalStyle;
                                 if (!var1) {
                                    var4 = this.this$0.mFirstHorizontalBias;
                                    break label330;
                                 }

                                 var4 = this.this$0.mFirstHorizontalBias;
                              } else {
                                 var2 = var37;
                                 var5 = var4;
                                 if (!var3) {
                                    break label250;
                                 }

                                 var2 = var37;
                                 var5 = var4;
                                 if (this.this$0.mLastHorizontalStyle == -1) {
                                    break label250;
                                 }

                                 var2 = this.this$0.mLastHorizontalStyle;
                                 if (!var1) {
                                    var4 = this.this$0.mLastHorizontalBias;
                                    break label330;
                                 }

                                 var4 = this.this$0.mLastHorizontalBias;
                              }

                              var4 = 1.0F - var4;
                           }

                           var5 = var4;
                        }

                        var15.setHorizontalChainStyle(var2);
                        var15.setHorizontalBiasPercent(var5);
                     }

                     if (var32 == var12 - 1) {
                        var15.connect(var15.mRight, this.mRight, this.mPaddingRight);
                     }

                     if (var42 != null) {
                        var15.mLeft.connect(var42.mRight, this.this$0.mHorizontalGap);
                        if (var32 == var7) {
                           var15.mLeft.setGoneMargin(this.mPaddingLeft);
                        }

                        var42.mRight.connect(var15.mLeft, 0);
                        if (var32 == var8 + 1) {
                           var42.mRight.setGoneMargin(this.mPaddingRight);
                        }
                     }

                     var42 = var15;
                     if (var15 != var16) {
                        if (this.this$0.mVerticalAlign == 3 && ((ConstraintWidget)var14).hasBaseline() && var15 != var14 && var15.hasBaseline()) {
                           var15.mBaseline.connect(((ConstraintWidget)var14).mBaseline, 0);
                           var42 = var15;
                        } else {
                           var2 = this.this$0.mVerticalAlign;
                           if (var2 != 0) {
                              if (var2 != 1) {
                                 if (var9) {
                                    var15.mTop.connect(this.mTop, this.mPaddingTop);
                                    var15.mBottom.connect(this.mBottom, this.mPaddingBottom);
                                    var42 = var15;
                                 } else {
                                    var15.mTop.connect(var16.mTop, 0);
                                    var15.mBottom.connect(var16.mBottom, 0);
                                    var42 = var15;
                                 }
                              } else {
                                 var15.mBottom.connect(var16.mBottom, 0);
                                 var42 = var15;
                              }
                           } else {
                              var15.mTop.connect(var16.mTop, 0);
                              var42 = var15;
                           }
                        }
                     }
                  }
               }
            } else {
               ConstraintWidget var46 = this.biggest;
               var46.setHorizontalChainStyle(this.this$0.mHorizontalStyle);
               int var39 = this.mPaddingLeft;
               var29 = var39;
               if (var2 > 0) {
                  var29 = var39 + this.this$0.mHorizontalGap;
               }

               if (var1) {
                  var46.mRight.connect(this.mRight, var29);
                  if (var3) {
                     var46.mLeft.connect(this.mLeft, this.mPaddingRight);
                  }

                  if (var2 > 0) {
                     this.mRight.mOwner.mLeft.connect(var46.mRight, 0);
                  }
               } else {
                  var46.mLeft.connect(this.mLeft, var29);
                  if (var3) {
                     var46.mRight.connect(this.mRight, this.mPaddingRight);
                  }

                  if (var2 > 0) {
                     this.mLeft.mOwner.mRight.connect(var46.mLeft, 0);
                  }
               }

               var29 = 0;

               for (ConstraintWidget var43 = var14; var29 < var12 && this.mStartIndex + var29 < this.this$0.mDisplayedWidgetsCount; var29++) {
                  var14 = this.this$0.mDisplayedWidgets[this.mStartIndex + var29];
                  if (var14 != null) {
                     if (var29 == 0) {
                        var14.connect(var14.mTop, this.mTop, this.mPaddingTop);
                        var39 = this.this$0.mVerticalStyle;
                        float var28 = this.this$0.mVerticalBias;
                        float var26;
                        if (this.mStartIndex == 0 && this.this$0.mFirstVerticalStyle != -1) {
                           var2 = this.this$0.mFirstVerticalStyle;
                           var26 = this.this$0.mFirstVerticalBias;
                        } else {
                           var2 = var39;
                           var26 = var28;
                           if (var3) {
                              var2 = var39;
                              var26 = var28;
                              if (this.this$0.mLastVerticalStyle != -1) {
                                 var2 = this.this$0.mLastVerticalStyle;
                                 var26 = this.this$0.mLastVerticalBias;
                              }
                           }
                        }

                        var14.setVerticalChainStyle(var2);
                        var14.setVerticalBiasPercent(var26);
                     }

                     if (var29 == var12 - 1) {
                        var14.connect(var14.mBottom, this.mBottom, this.mPaddingBottom);
                     }

                     if (var43 != null) {
                        var14.mTop.connect(var43.mBottom, this.this$0.mVerticalGap);
                        if (var29 == var7) {
                           var14.mTop.setGoneMargin(this.mPaddingTop);
                        }

                        var43.mBottom.connect(var14.mTop, 0);
                        if (var29 == var8 + 1) {
                           var43.mBottom.setGoneMargin(this.mPaddingBottom);
                        }
                     }

                     if (var14 != var46) {
                        if (var1) {
                           var2 = this.this$0.mHorizontalAlign;
                           if (var2 != 0) {
                              if (var2 != 1) {
                                 if (var2 == 2) {
                                    var14.mLeft.connect(var46.mLeft, 0);
                                    var14.mRight.connect(var46.mRight, 0);
                                 }
                              } else {
                                 var14.mLeft.connect(var46.mLeft, 0);
                              }
                           } else {
                              var14.mRight.connect(var46.mRight, 0);
                           }
                        } else {
                           var2 = this.this$0.mHorizontalAlign;
                           if (var2 != 0) {
                              if (var2 != 1) {
                                 if (var2 == 2) {
                                    if (var9) {
                                       var14.mLeft.connect(this.mLeft, this.mPaddingLeft);
                                       var14.mRight.connect(this.mRight, this.mPaddingRight);
                                    } else {
                                       var14.mLeft.connect(var46.mLeft, 0);
                                       var14.mRight.connect(var46.mRight, 0);
                                    }
                                 }
                              } else {
                                 var14.mRight.connect(var46.mRight, 0);
                              }
                           } else {
                              var14.mLeft.connect(var46.mLeft, 0);
                           }
                        }
                     }

                     var43 = var14;
                  }
               }
            }
         }
      }

      public int getHeight() {
         return this.mOrientation == 1 ? this.mHeight - this.this$0.mVerticalGap : this.mHeight;
      }

      public int getWidth() {
         return this.mOrientation == 0 ? this.mWidth - this.this$0.mHorizontalGap : this.mWidth;
      }

      public void measureMatchConstraints(int var1) {
         int var3 = this.mNbMatchConstraintsWidgets;
         if (var3 != 0) {
            int var2 = this.mCount;
            var3 = var1 / var3;

            for (int var5 = 0; var5 < var2 && this.mStartIndex + var5 < this.this$0.mDisplayedWidgetsCount; var5++) {
               ConstraintWidget var4 = this.this$0.mDisplayedWidgets[this.mStartIndex + var5];
               if (this.mOrientation == 0) {
                  if (var4 != null
                     && var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                     && var4.mMatchConstraintDefaultWidth == 0) {
                     this.this$0.measure(var4, ConstraintWidget.DimensionBehaviour.FIXED, var3, var4.getVerticalDimensionBehaviour(), var4.getHeight());
                  }
               } else if (var4 != null
                  && var4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && var4.mMatchConstraintDefaultHeight == 0) {
                  this.this$0.measure(var4, var4.getHorizontalDimensionBehaviour(), var4.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, var3);
               }
            }

            this.recomputeDimensions();
         }
      }

      public void setStartIndex(int var1) {
         this.mStartIndex = var1;
      }

      public void setup(
         int var1,
         ConstraintAnchor var2,
         ConstraintAnchor var3,
         ConstraintAnchor var4,
         ConstraintAnchor var5,
         int var6,
         int var7,
         int var8,
         int var9,
         int var10
      ) {
         this.mOrientation = var1;
         this.mLeft = var2;
         this.mTop = var3;
         this.mRight = var4;
         this.mBottom = var5;
         this.mPaddingLeft = var6;
         this.mPaddingTop = var7;
         this.mPaddingRight = var8;
         this.mPaddingBottom = var9;
         this.mMax = var10;
      }
   }
}

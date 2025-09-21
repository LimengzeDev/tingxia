package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.Resources.NotFoundException;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Optimizer;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintLayout extends ViewGroup {
   private static final boolean DEBUG = false;
   private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
   public static final int DESIGN_INFO_ID = 0;
   private static final boolean MEASURE = false;
   private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
   private static final String TAG = "ConstraintLayout";
   private static final boolean USE_CONSTRAINTS_HELPER = true;
   public static final String VERSION = "ConstraintLayout-2.1.3";
   private static SharedValues sSharedValues;
   SparseArray<View> mChildrenByIds = new SparseArray();
   private ArrayList<ConstraintHelper> mConstraintHelpers = new ArrayList<>(4);
   protected ConstraintLayoutStates mConstraintLayoutSpec;
   private ConstraintSet mConstraintSet;
   private int mConstraintSetId;
   private ConstraintsChangedListener mConstraintsChangedListener;
   private HashMap<String, Integer> mDesignIds;
   protected boolean mDirtyHierarchy;
   private int mLastMeasureHeight;
   int mLastMeasureHeightMode;
   int mLastMeasureHeightSize;
   private int mLastMeasureWidth;
   int mLastMeasureWidthMode;
   int mLastMeasureWidthSize;
   protected ConstraintWidgetContainer mLayoutWidget = new ConstraintWidgetContainer();
   private int mMaxHeight;
   private int mMaxWidth;
   ConstraintLayout.Measurer mMeasurer;
   private Metrics mMetrics;
   private int mMinHeight;
   private int mMinWidth = 0;
   private int mOnMeasureHeightMeasureSpec;
   private int mOnMeasureWidthMeasureSpec;
   private int mOptimizationLevel;
   private SparseArray<ConstraintWidget> mTempMapIdToWidget;

   public ConstraintLayout(Context var1) {
      super(var1);
      this.mMinHeight = 0;
      this.mMaxWidth = Integer.MAX_VALUE;
      this.mMaxHeight = Integer.MAX_VALUE;
      this.mDirtyHierarchy = true;
      this.mOptimizationLevel = 257;
      this.mConstraintSet = null;
      this.mConstraintLayoutSpec = null;
      this.mConstraintSetId = -1;
      this.mDesignIds = new HashMap<>();
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
      this.mTempMapIdToWidget = new SparseArray();
      this.mMeasurer = new ConstraintLayout.Measurer(this, this);
      this.mOnMeasureWidthMeasureSpec = 0;
      this.mOnMeasureHeightMeasureSpec = 0;
      this.init(null, 0, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mMinHeight = 0;
      this.mMaxWidth = Integer.MAX_VALUE;
      this.mMaxHeight = Integer.MAX_VALUE;
      this.mDirtyHierarchy = true;
      this.mOptimizationLevel = 257;
      this.mConstraintSet = null;
      this.mConstraintLayoutSpec = null;
      this.mConstraintSetId = -1;
      this.mDesignIds = new HashMap<>();
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
      this.mTempMapIdToWidget = new SparseArray();
      this.mMeasurer = new ConstraintLayout.Measurer(this, this);
      this.mOnMeasureWidthMeasureSpec = 0;
      this.mOnMeasureHeightMeasureSpec = 0;
      this.init(var2, 0, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mMinHeight = 0;
      this.mMaxWidth = Integer.MAX_VALUE;
      this.mMaxHeight = Integer.MAX_VALUE;
      this.mDirtyHierarchy = true;
      this.mOptimizationLevel = 257;
      this.mConstraintSet = null;
      this.mConstraintLayoutSpec = null;
      this.mConstraintSetId = -1;
      this.mDesignIds = new HashMap<>();
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
      this.mTempMapIdToWidget = new SparseArray();
      this.mMeasurer = new ConstraintLayout.Measurer(this, this);
      this.mOnMeasureWidthMeasureSpec = 0;
      this.mOnMeasureHeightMeasureSpec = 0;
      this.init(var2, var3, 0);
   }

   public ConstraintLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.mMinHeight = 0;
      this.mMaxWidth = Integer.MAX_VALUE;
      this.mMaxHeight = Integer.MAX_VALUE;
      this.mDirtyHierarchy = true;
      this.mOptimizationLevel = 257;
      this.mConstraintSet = null;
      this.mConstraintLayoutSpec = null;
      this.mConstraintSetId = -1;
      this.mDesignIds = new HashMap<>();
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
      this.mTempMapIdToWidget = new SparseArray();
      this.mMeasurer = new ConstraintLayout.Measurer(this, this);
      this.mOnMeasureWidthMeasureSpec = 0;
      this.mOnMeasureHeightMeasureSpec = 0;
      this.init(var2, var3, var4);
   }

   private int getPaddingWidth() {
      int var2 = this.getPaddingLeft();
      int var1 = 0;
      var2 = Math.max(0, var2) + Math.max(0, this.getPaddingRight());
      if (android.os.Build.VERSION.SDK_INT >= 17) {
         var1 = Math.max(0, this.getPaddingStart());
         var1 = Math.max(0, this.getPaddingEnd()) + var1;
      }

      if (var1 > 0) {
         var2 = var1;
      }

      return var2;
   }

   public static SharedValues getSharedValues() {
      if (sSharedValues == null) {
         sSharedValues = new SharedValues();
      }

      return sSharedValues;
   }

   private final ConstraintWidget getTargetWidget(int var1) {
      if (var1 == 0) {
         return this.mLayoutWidget;
      } else {
         View var3 = (View)this.mChildrenByIds.get(var1);
         View var2 = var3;
         if (var3 == null) {
            var3 = this.findViewById(var1);
            var2 = var3;
            if (var3 != null) {
               var2 = var3;
               if (var3 != this) {
                  var2 = var3;
                  if (var3.getParent() == this) {
                     this.onViewAdded(var3);
                     var2 = var3;
                  }
               }
            }
         }

         if (var2 == this) {
            return this.mLayoutWidget;
         } else {
            ConstraintWidget var4;
            if (var2 == null) {
               var4 = null;
            } else {
               var4 = ((ConstraintLayout.LayoutParams)var2.getLayoutParams()).widget;
            }

            return var4;
         }
      }
   }

   private void init(AttributeSet var1, int var2, int var3) {
      this.mLayoutWidget.setCompanionWidget(this);
      this.mLayoutWidget.setMeasurer(this.mMeasurer);
      this.mChildrenByIds.put(this.getId(), this);
      this.mConstraintSet = null;
      if (var1 != null) {
         TypedArray var8 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout, var2, var3);
         var3 = var8.getIndexCount();

         for (int var9 = 0; var9 < var3; var9++) {
            int var4 = var8.getIndex(var9);
            if (var4 == R.styleable.ConstraintLayout_Layout_android_minWidth) {
               this.mMinWidth = var8.getDimensionPixelOffset(var4, this.mMinWidth);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_minHeight) {
               this.mMinHeight = var8.getDimensionPixelOffset(var4, this.mMinHeight);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_maxWidth) {
               this.mMaxWidth = var8.getDimensionPixelOffset(var4, this.mMaxWidth);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_maxHeight) {
               this.mMaxHeight = var8.getDimensionPixelOffset(var4, this.mMaxHeight);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_layout_optimizationLevel) {
               this.mOptimizationLevel = var8.getInt(var4, this.mOptimizationLevel);
            } else if (var4 == R.styleable.ConstraintLayout_Layout_layoutDescription) {
               var4 = var8.getResourceId(var4, 0);
               if (var4 != 0) {
                  try {
                     this.parseLayoutDescription(var4);
                  } catch (NotFoundException var7) {
                     this.mConstraintLayoutSpec = null;
                  }
               }
            } else if (var4 == R.styleable.ConstraintLayout_Layout_constraintSet) {
               var4 = var8.getResourceId(var4, 0);

               try {
                  ConstraintSet var5 = new ConstraintSet();
                  this.mConstraintSet = var5;
                  var5.load(this.getContext(), var4);
               } catch (NotFoundException var6) {
                  this.mConstraintSet = null;
               }

               this.mConstraintSetId = var4;
            }
         }

         var8.recycle();
      }

      this.mLayoutWidget.setOptimizationLevel(this.mOptimizationLevel);
   }

   private void markHierarchyDirty() {
      this.mDirtyHierarchy = true;
      this.mLastMeasureWidth = -1;
      this.mLastMeasureHeight = -1;
      this.mLastMeasureWidthSize = -1;
      this.mLastMeasureHeightSize = -1;
      this.mLastMeasureWidthMode = 0;
      this.mLastMeasureHeightMode = 0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void setChildrenConstraints() {
      boolean var4 = this.isInEditMode();
      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         ConstraintWidget var5 = this.getViewWidget(this.getChildAt(var1));
         if (var5 != null) {
            var5.reset();
         }
      }

      if (var4) {
         for (int var11 = 0; var11 < var2; var11++) {
            View var7 = this.getChildAt(var11);

            int var3;
            String var6;
            try {
               var6 = this.getResources().getResourceName(var7.getId());
               this.setDesignInformation(0, var6, var7.getId());
               var3 = var6.indexOf(47);
            } catch (NotFoundException var10) {
               boolean var10001 = false;
               continue;
            }

            String var18 = var6;
            if (var3 != -1) {
               try {
                  var18 = var6.substring(var3 + 1);
               } catch (NotFoundException var9) {
                  boolean var27 = false;
                  continue;
               }
            }

            try {
               this.getTargetWidget(var7.getId()).setDebugName(var18);
            } catch (NotFoundException var8) {
               boolean var28 = false;
            }
         }
      }

      if (this.mConstraintSetId != -1) {
         for (int var12 = 0; var12 < var2; var12++) {
            View var19 = this.getChildAt(var12);
            if (var19.getId() == this.mConstraintSetId && var19 instanceof Constraints) {
               this.mConstraintSet = ((Constraints)var19).getConstraintSet();
            }
         }
      }

      ConstraintSet var20 = this.mConstraintSet;
      if (var20 != null) {
         var20.applyToInternal(this, true);
      }

      this.mLayoutWidget.removeAllChildren();
      int var17 = this.mConstraintHelpers.size();
      if (var17 > 0) {
         for (int var13 = 0; var13 < var17; var13++) {
            this.mConstraintHelpers.get(var13).updatePreLayout(this);
         }
      }

      for (int var14 = 0; var14 < var2; var14++) {
         View var21 = this.getChildAt(var14);
         if (var21 instanceof Placeholder) {
            ((Placeholder)var21).updatePreLayout(this);
         }
      }

      this.mTempMapIdToWidget.clear();
      this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
      this.mTempMapIdToWidget.put(this.getId(), this.mLayoutWidget);

      for (int var15 = 0; var15 < var2; var15++) {
         View var22 = this.getChildAt(var15);
         ConstraintWidget var24 = this.getViewWidget(var22);
         this.mTempMapIdToWidget.put(var22.getId(), var24);
      }

      for (int var16 = 0; var16 < var2; var16++) {
         View var26 = this.getChildAt(var16);
         ConstraintWidget var23 = this.getViewWidget(var26);
         if (var23 != null) {
            ConstraintLayout.LayoutParams var25 = (ConstraintLayout.LayoutParams)var26.getLayoutParams();
            this.mLayoutWidget.add(var23);
            this.applyConstraintsFromLayoutParams(var4, var26, var23, var25, this.mTempMapIdToWidget);
         }
      }
   }

   private void setWidgetBaseline(
      ConstraintWidget var1, ConstraintLayout.LayoutParams var2, SparseArray<ConstraintWidget> var3, int var4, ConstraintAnchor.Type var5
   ) {
      View var6 = (View)this.mChildrenByIds.get(var4);
      ConstraintWidget var7 = (ConstraintWidget)var3.get(var4);
      if (var7 != null && var6 != null && var6.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
         var2.needsBaseline = true;
         if (var5 == ConstraintAnchor.Type.BASELINE) {
            ConstraintLayout.LayoutParams var8 = (ConstraintLayout.LayoutParams)var6.getLayoutParams();
            var8.needsBaseline = true;
            var8.widget.setHasBaseline(true);
         }

         var1.getAnchor(ConstraintAnchor.Type.BASELINE).connect(var7.getAnchor(var5), var2.baselineMargin, var2.goneBaselineMargin, true);
         var1.setHasBaseline(true);
         var1.getAnchor(ConstraintAnchor.Type.TOP).reset();
         var1.getAnchor(ConstraintAnchor.Type.BOTTOM).reset();
      }
   }

   private boolean updateHierarchy() {
      int var2 = this.getChildCount();
      boolean var4 = false;
      int var1 = 0;

      boolean var3;
      while (true) {
         var3 = var4;
         if (var1 >= var2) {
            break;
         }

         if (this.getChildAt(var1).isLayoutRequested()) {
            var3 = true;
            break;
         }

         var1++;
      }

      if (var3) {
         this.setChildrenConstraints();
      }

      return var3;
   }

   protected void applyConstraintsFromLayoutParams(
      boolean var1, View var2, ConstraintWidget var3, ConstraintLayout.LayoutParams var4, SparseArray<ConstraintWidget> var5
   ) {
      var4.validate();
      var4.helped = false;
      var3.setVisibility(var2.getVisibility());
      if (var4.isInPlaceholder) {
         var3.setInPlaceholder(true);
         var3.setVisibility(8);
      }

      var3.setCompanionWidget(var2);
      if (var2 instanceof ConstraintHelper) {
         ((ConstraintHelper)var2).resolveRtl(var3, this.mLayoutWidget.isRtl());
      }

      if (var4.isGuideline) {
         androidx.constraintlayout.core.widgets.Guideline var15 = (androidx.constraintlayout.core.widgets.Guideline)var3;
         int var8 = var4.resolvedGuideBegin;
         int var7 = var4.resolvedGuideEnd;
         float var6 = var4.resolvedGuidePercent;
         if (android.os.Build.VERSION.SDK_INT < 17) {
            var8 = var4.guideBegin;
            var7 = var4.guideEnd;
            var6 = var4.guidePercent;
         }

         if (var6 != -1.0F) {
            var15.setGuidePercent(var6);
         } else if (var8 != -1) {
            var15.setGuideBegin(var8);
         } else if (var7 != -1) {
            var15.setGuideEnd(var7);
         }
      } else {
         int var9 = var4.resolvedLeftToLeft;
         int var12 = var4.resolvedLeftToRight;
         int var11 = var4.resolvedRightToLeft;
         int var28 = var4.resolvedRightToRight;
         int var26 = var4.resolveGoneLeftMargin;
         int var10 = var4.resolveGoneRightMargin;
         float var25 = var4.resolvedHorizontalBias;
         if (android.os.Build.VERSION.SDK_INT < 17) {
            var10 = var4.leftToLeft;
            var9 = var4.leftToRight;
            var11 = var4.rightToLeft;
            int var13 = var4.rightToRight;
            int var14 = var4.goneLeftMargin;
            var12 = var4.goneRightMargin;
            var25 = var4.horizontalBias;
            var26 = var10;
            var28 = var9;
            if (var10 == -1) {
               var26 = var10;
               var28 = var9;
               if (var9 == -1) {
                  if (var4.startToStart != -1) {
                     var26 = var4.startToStart;
                     var28 = var9;
                  } else {
                     var26 = var10;
                     var28 = var9;
                     if (var4.startToEnd != -1) {
                        var28 = var4.startToEnd;
                        var26 = var10;
                     }
                  }
               }
            }

            var10 = var11;
            var9 = var13;
            if (var11 == -1) {
               var10 = var11;
               var9 = var13;
               if (var13 == -1) {
                  if (var4.endToStart != -1) {
                     var10 = var4.endToStart;
                     var9 = var13;
                  } else {
                     var10 = var11;
                     var9 = var13;
                     if (var4.endToEnd != -1) {
                        var9 = var4.endToEnd;
                        var10 = var11;
                     }
                  }
               }
            }

            var11 = var10;
            var10 = var12;
            var9 = var26;
            var12 = var28;
            var26 = var14;
            var28 = var9;
         }

         if (var4.circleConstraint != -1) {
            ConstraintWidget var16 = (ConstraintWidget)var5.get(var4.circleConstraint);
            if (var16 != null) {
               var3.connectCircularConstraint(var16, var4.circleAngle, var4.circleRadius);
            }
         } else {
            if (var9 != -1) {
               ConstraintWidget var17 = (ConstraintWidget)var5.get(var9);
               if (var17 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.LEFT, var17, ConstraintAnchor.Type.LEFT, var4.leftMargin, var26);
               }
            } else if (var12 != -1) {
               ConstraintWidget var18 = (ConstraintWidget)var5.get(var12);
               if (var18 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.LEFT, var18, ConstraintAnchor.Type.RIGHT, var4.leftMargin, var26);
               }
            }

            if (var11 != -1) {
               ConstraintWidget var19 = (ConstraintWidget)var5.get(var11);
               if (var19 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.RIGHT, var19, ConstraintAnchor.Type.LEFT, var4.rightMargin, var10);
               }
            } else if (var28 != -1) {
               ConstraintWidget var20 = (ConstraintWidget)var5.get(var28);
               if (var20 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.RIGHT, var20, ConstraintAnchor.Type.RIGHT, var4.rightMargin, var10);
               }
            }

            if (var4.topToTop != -1) {
               ConstraintWidget var21 = (ConstraintWidget)var5.get(var4.topToTop);
               if (var21 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.TOP, var21, ConstraintAnchor.Type.TOP, var4.topMargin, var4.goneTopMargin);
               }
            } else if (var4.topToBottom != -1) {
               ConstraintWidget var22 = (ConstraintWidget)var5.get(var4.topToBottom);
               if (var22 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.TOP, var22, ConstraintAnchor.Type.BOTTOM, var4.topMargin, var4.goneTopMargin);
               }
            }

            if (var4.bottomToTop != -1) {
               ConstraintWidget var23 = (ConstraintWidget)var5.get(var4.bottomToTop);
               if (var23 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.BOTTOM, var23, ConstraintAnchor.Type.TOP, var4.bottomMargin, var4.goneBottomMargin);
               }
            } else if (var4.bottomToBottom != -1) {
               ConstraintWidget var24 = (ConstraintWidget)var5.get(var4.bottomToBottom);
               if (var24 != null) {
                  var3.immediateConnect(ConstraintAnchor.Type.BOTTOM, var24, ConstraintAnchor.Type.BOTTOM, var4.bottomMargin, var4.goneBottomMargin);
               }
            }

            if (var4.baselineToBaseline != -1) {
               this.setWidgetBaseline(var3, var4, var5, var4.baselineToBaseline, ConstraintAnchor.Type.BASELINE);
            } else if (var4.baselineToTop != -1) {
               this.setWidgetBaseline(var3, var4, var5, var4.baselineToTop, ConstraintAnchor.Type.TOP);
            } else if (var4.baselineToBottom != -1) {
               this.setWidgetBaseline(var3, var4, var5, var4.baselineToBottom, ConstraintAnchor.Type.BOTTOM);
            }

            if (var25 >= 0.0F) {
               var3.setHorizontalBiasPercent(var25);
            }

            if (var4.verticalBias >= 0.0F) {
               var3.setVerticalBiasPercent(var4.verticalBias);
            }
         }

         if (var1 && (var4.editorAbsoluteX != -1 || var4.editorAbsoluteY != -1)) {
            var3.setOrigin(var4.editorAbsoluteX, var4.editorAbsoluteY);
         }

         if (!var4.horizontalDimensionFixed) {
            if (var4.width == -1) {
               if (var4.constrainedWidth) {
                  var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               } else {
                  var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
               }

               var3.getAnchor(ConstraintAnchor.Type.LEFT).mMargin = var4.leftMargin;
               var3.getAnchor(ConstraintAnchor.Type.RIGHT).mMargin = var4.rightMargin;
            } else {
               var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               var3.setWidth(0);
            }
         } else {
            var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var3.setWidth(var4.width);
            if (var4.width == -2) {
               var3.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
         }

         if (!var4.verticalDimensionFixed) {
            if (var4.height == -1) {
               if (var4.constrainedHeight) {
                  var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               } else {
                  var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_PARENT);
               }

               var3.getAnchor(ConstraintAnchor.Type.TOP).mMargin = var4.topMargin;
               var3.getAnchor(ConstraintAnchor.Type.BOTTOM).mMargin = var4.bottomMargin;
            } else {
               var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
               var3.setHeight(0);
            }
         } else {
            var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
            var3.setHeight(var4.height);
            if (var4.height == -2) {
               var3.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
         }

         var3.setDimensionRatio(var4.dimensionRatio);
         var3.setHorizontalWeight(var4.horizontalWeight);
         var3.setVerticalWeight(var4.verticalWeight);
         var3.setHorizontalChainStyle(var4.horizontalChainStyle);
         var3.setVerticalChainStyle(var4.verticalChainStyle);
         var3.setWrapBehaviorInParent(var4.wrapBehaviorInParent);
         var3.setHorizontalMatchStyle(
            var4.matchConstraintDefaultWidth, var4.matchConstraintMinWidth, var4.matchConstraintMaxWidth, var4.matchConstraintPercentWidth
         );
         var3.setVerticalMatchStyle(
            var4.matchConstraintDefaultHeight, var4.matchConstraintMinHeight, var4.matchConstraintMaxHeight, var4.matchConstraintPercentHeight
         );
      }
   }

   protected boolean checkLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return var1 instanceof ConstraintLayout.LayoutParams;
   }

   protected void dispatchDraw(Canvas var1) {
      ArrayList var14 = this.mConstraintHelpers;
      if (var14 != null) {
         int var9 = var14.size();
         if (var9 > 0) {
            for (int var8 = 0; var8 < var9; var8++) {
               this.mConstraintHelpers.get(var8).updatePreDraw(this);
            }
         }
      }

      super.dispatchDraw(var1);
      if (this.isInEditMode()) {
         float var4 = (float)this.getWidth();
         float var7 = (float)this.getHeight();
         int var16 = this.getChildCount();

         for (int var15 = 0; var15 < var16; var15++) {
            View var21 = this.getChildAt(var15);
            if (var21.getVisibility() != 8) {
               Paint var22 = (Paint)var21.getTag();
               if (var22 != null && var22 instanceof String) {
                  var22 = ((String)var22).split(",");
                  if (((Object[])var22).length == 4) {
                     int var10 = Integer.parseInt((String)((Object[])var22)[0]);
                     int var13 = Integer.parseInt((String)((Object[])var22)[1]);
                     int var12 = Integer.parseInt((String)((Object[])var22)[2]);
                     int var11 = Integer.parseInt((String)((Object[])var22)[3]);
                     var10 = (int)((float)var10 / 1080.0F * var4);
                     var13 = (int)((float)var13 / 1920.0F * var7);
                     var12 = (int)((float)var12 / 1080.0F * var4);
                     var11 = (int)((float)var11 / 1920.0F * var7);
                     var22 = new Paint();
                     var22.setColor(-65536);
                     float var2 = (float)var10;
                     float var5 = (float)var13;
                     float var3 = (float)(var10 + var12);
                     var1.drawLine(var2, var5, var3, var5, var22);
                     float var6 = (float)(var13 + var11);
                     var1.drawLine(var3, var5, var3, var6, var22);
                     var1.drawLine(var3, var6, var2, var6, var22);
                     var1.drawLine(var2, var6, var2, var5, var22);
                     var22.setColor(-16711936);
                     var1.drawLine(var2, var5, var3, var6, var22);
                     var1.drawLine(var2, var6, var3, var5, var22);
                  }
               }
            }
         }
      }
   }

   public void fillMetrics(Metrics var1) {
      this.mMetrics = var1;
      this.mLayoutWidget.fillMetrics(var1);
   }

   public void forceLayout() {
      this.markHierarchyDirty();
      super.forceLayout();
   }

   protected ConstraintLayout.LayoutParams generateDefaultLayoutParams() {
      return new ConstraintLayout.LayoutParams(-2, -2);
   }

   protected android.view.ViewGroup.LayoutParams generateLayoutParams(android.view.ViewGroup.LayoutParams var1) {
      return new ConstraintLayout.LayoutParams(var1);
   }

   public ConstraintLayout.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new ConstraintLayout.LayoutParams(this.getContext(), var1);
   }

   public Object getDesignInformation(int var1, Object var2) {
      if (var1 == 0 && var2 instanceof String) {
         var2 = var2;
         HashMap var3 = this.mDesignIds;
         if (var3 != null && var3.containsKey(var2)) {
            return this.mDesignIds.get(var2);
         }
      }

      return null;
   }

   public int getMaxHeight() {
      return this.mMaxHeight;
   }

   public int getMaxWidth() {
      return this.mMaxWidth;
   }

   public int getMinHeight() {
      return this.mMinHeight;
   }

   public int getMinWidth() {
      return this.mMinWidth;
   }

   public int getOptimizationLevel() {
      return this.mLayoutWidget.getOptimizationLevel();
   }

   public String getSceneString() {
      StringBuilder var2 = new StringBuilder();
      if (this.mLayoutWidget.stringId == null) {
         int var1 = this.getId();
         if (var1 != -1) {
            String var3 = this.getContext().getResources().getResourceEntryName(var1);
            this.mLayoutWidget.stringId = var3;
         } else {
            this.mLayoutWidget.stringId = "parent";
         }
      }

      if (this.mLayoutWidget.getDebugName() == null) {
         ConstraintWidgetContainer var7 = this.mLayoutWidget;
         var7.setDebugName(var7.stringId);
         StringBuilder var8 = new StringBuilder();
         var8.append(" setDebugName ");
         var8.append(this.mLayoutWidget.getDebugName());
         Log.v("ConstraintLayout", var8.toString());
      }

      for (ConstraintWidget var9 : this.mLayoutWidget.getChildren()) {
         View var5 = (View)var9.getCompanionWidget();
         if (var5 != null) {
            if (var9.stringId == null) {
               int var6 = var5.getId();
               if (var6 != -1) {
                  var9.stringId = this.getContext().getResources().getResourceEntryName(var6);
               }
            }

            if (var9.getDebugName() == null) {
               var9.setDebugName(var9.stringId);
               StringBuilder var10 = new StringBuilder();
               var10.append(" setDebugName ");
               var10.append(var9.getDebugName());
               Log.v("ConstraintLayout", var10.toString());
            }
         }
      }

      this.mLayoutWidget.getSceneString(var2);
      return var2.toString();
   }

   public View getViewById(int var1) {
      return (View)this.mChildrenByIds.get(var1);
   }

   public final ConstraintWidget getViewWidget(View var1) {
      if (var1 == this) {
         return this.mLayoutWidget;
      } else {
         if (var1 != null) {
            if (var1.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
               return ((ConstraintLayout.LayoutParams)var1.getLayoutParams()).widget;
            }

            var1.setLayoutParams(this.generateLayoutParams(var1.getLayoutParams()));
            if (var1.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
               return ((ConstraintLayout.LayoutParams)var1.getLayoutParams()).widget;
            }
         }

         return null;
      }
   }

   protected boolean isRtl() {
      int var1 = android.os.Build.VERSION.SDK_INT;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 17) {
         boolean var4;
         if ((this.getContext().getApplicationInfo().flags & 4194304) != 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var2 = var3;
         if (var4) {
            var2 = var3;
            if (1 == this.getLayoutDirection()) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public void loadLayoutDescription(int var1) {
      if (var1 != 0) {
         try {
            ConstraintLayoutStates var2 = new ConstraintLayoutStates(this.getContext(), this, var1);
            this.mConstraintLayoutSpec = var2;
         } catch (NotFoundException var3) {
            this.mConstraintLayoutSpec = null;
         }
      } else {
         this.mConstraintLayoutSpec = null;
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      var4 = this.getChildCount();
      var1 = this.isInEditMode();
      byte var15 = 0;

      for (int var13 = 0; var13 < var4; var13++) {
         View var11 = this.getChildAt(var13);
         ConstraintLayout.LayoutParams var10 = (ConstraintLayout.LayoutParams)var11.getLayoutParams();
         ConstraintWidget var9 = var10.widget;
         if ((var11.getVisibility() != 8 || var10.isGuideline || var10.isHelper || var10.isVirtualGroup || var1) && !var10.isInPlaceholder) {
            int var6 = var9.getX();
            int var8 = var9.getY();
            var5 = var9.getWidth() + var6;
            int var7 = var9.getHeight() + var8;
            var11.layout(var6, var8, var5, var7);
            if (var11 instanceof Placeholder) {
               View var19 = ((Placeholder)var11).getContent();
               if (var19 != null) {
                  var19.setVisibility(0);
                  var19.layout(var6, var8, var5, var7);
               }
            }
         }
      }

      var4 = this.mConstraintHelpers.size();
      if (var4 > 0) {
         for (int var14 = var15; var14 < var4; var14++) {
            this.mConstraintHelpers.get(var14).updatePostLayout(this);
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (this.mOnMeasureWidthMeasureSpec == var1) {
         int var3 = this.mOnMeasureHeightMeasureSpec;
      }

      if (!this.mDirtyHierarchy) {
         int var4 = this.getChildCount();

         for (int var6 = 0; var6 < var4; var6++) {
            if (this.getChildAt(var6).isLayoutRequested()) {
               this.mDirtyHierarchy = true;
               break;
            }
         }
      }

      boolean var5 = this.mDirtyHierarchy;
      this.mOnMeasureWidthMeasureSpec = var1;
      this.mOnMeasureHeightMeasureSpec = var2;
      this.mLayoutWidget.setRtl(this.isRtl());
      if (this.mDirtyHierarchy) {
         this.mDirtyHierarchy = false;
         if (this.updateHierarchy()) {
            this.mLayoutWidget.updateHierarchy();
         }
      }

      this.resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, var1, var2);
      this.resolveMeasuredDimension(
         var1,
         var2,
         this.mLayoutWidget.getWidth(),
         this.mLayoutWidget.getHeight(),
         this.mLayoutWidget.isWidthMeasuredTooSmall(),
         this.mLayoutWidget.isHeightMeasuredTooSmall()
      );
   }

   public void onViewAdded(View var1) {
      super.onViewAdded(var1);
      ConstraintWidget var2 = this.getViewWidget(var1);
      if (var1 instanceof Guideline && !(var2 instanceof androidx.constraintlayout.core.widgets.Guideline)) {
         ConstraintLayout.LayoutParams var3 = (ConstraintLayout.LayoutParams)var1.getLayoutParams();
         var3.widget = new androidx.constraintlayout.core.widgets.Guideline();
         var3.isGuideline = true;
         ((androidx.constraintlayout.core.widgets.Guideline)var3.widget).setOrientation(var3.orientation);
      }

      if (var1 instanceof ConstraintHelper) {
         ConstraintHelper var4 = (ConstraintHelper)var1;
         var4.validateParams();
         ((ConstraintLayout.LayoutParams)var1.getLayoutParams()).isHelper = true;
         if (!this.mConstraintHelpers.contains(var4)) {
            this.mConstraintHelpers.add(var4);
         }
      }

      this.mChildrenByIds.put(var1.getId(), var1);
      this.mDirtyHierarchy = true;
   }

   public void onViewRemoved(View var1) {
      super.onViewRemoved(var1);
      this.mChildrenByIds.remove(var1.getId());
      ConstraintWidget var2 = this.getViewWidget(var1);
      this.mLayoutWidget.remove(var2);
      this.mConstraintHelpers.remove(var1);
      this.mDirtyHierarchy = true;
   }

   protected void parseLayoutDescription(int var1) {
      this.mConstraintLayoutSpec = new ConstraintLayoutStates(this.getContext(), this, var1);
   }

   public void requestLayout() {
      this.markHierarchyDirty();
      super.requestLayout();
   }

   protected void resolveMeasuredDimension(int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
      int var7 = this.mMeasurer.paddingHeight;
      var1 = resolveSizeAndState(var3 + this.mMeasurer.paddingWidth, var1, 0);
      var3 = resolveSizeAndState(var4 + var7, var2, 0);
      var2 = Math.min(this.mMaxWidth, var1 & 16777215);
      var3 = Math.min(this.mMaxHeight, var3 & 16777215);
      var1 = var2;
      if (var5) {
         var1 = var2 | 16777216;
      }

      var2 = var3;
      if (var6) {
         var2 = var3 | 16777216;
      }

      this.setMeasuredDimension(var1, var2);
      this.mLastMeasureWidth = var1;
      this.mLastMeasureHeight = var2;
   }

   protected void resolveSystem(ConstraintWidgetContainer var1, int var2, int var3, int var4) {
      int var6 = MeasureSpec.getMode(var3);
      int var10 = MeasureSpec.getSize(var3);
      int var7 = MeasureSpec.getMode(var4);
      int var9 = MeasureSpec.getSize(var4);
      int var5 = Math.max(0, this.getPaddingTop());
      int var12 = Math.max(0, this.getPaddingBottom());
      int var8 = var5 + var12;
      int var11 = this.getPaddingWidth();
      this.mMeasurer.captureLayoutInfo(var3, var4, var5, var12, var11, var8);
      if (android.os.Build.VERSION.SDK_INT >= 17) {
         var3 = Math.max(0, this.getPaddingStart());
         var4 = Math.max(0, this.getPaddingEnd());
         if (var3 <= 0 && var4 <= 0) {
            var3 = Math.max(0, this.getPaddingLeft());
         } else if (this.isRtl()) {
            var3 = var4;
         }
      } else {
         var3 = Math.max(0, this.getPaddingLeft());
      }

      var4 = var10 - var11;
      var8 = var9 - var8;
      this.setSelfDimensionBehaviour(var1, var6, var4, var7, var8);
      var1.measure(var2, var6, var4, var7, var8, this.mLastMeasureWidth, this.mLastMeasureHeight, var3, var5);
   }

   public void setConstraintSet(ConstraintSet var1) {
      this.mConstraintSet = var1;
   }

   public void setDesignInformation(int var1, Object var2, Object var3) {
      if (var1 == 0 && var2 instanceof String && var3 instanceof Integer) {
         if (this.mDesignIds == null) {
            this.mDesignIds = new HashMap<>();
         }

         String var4 = var2;
         var1 = var4.indexOf("/");
         var2 = var4;
         if (var1 != -1) {
            var2 = var4.substring(var1 + 1);
         }

         var1 = (Integer)var3;
         this.mDesignIds.put(var2, var1);
      }
   }

   public void setId(int var1) {
      this.mChildrenByIds.remove(this.getId());
      super.setId(var1);
      this.mChildrenByIds.put(this.getId(), this);
   }

   public void setMaxHeight(int var1) {
      if (var1 != this.mMaxHeight) {
         this.mMaxHeight = var1;
         this.requestLayout();
      }
   }

   public void setMaxWidth(int var1) {
      if (var1 != this.mMaxWidth) {
         this.mMaxWidth = var1;
         this.requestLayout();
      }
   }

   public void setMinHeight(int var1) {
      if (var1 != this.mMinHeight) {
         this.mMinHeight = var1;
         this.requestLayout();
      }
   }

   public void setMinWidth(int var1) {
      if (var1 != this.mMinWidth) {
         this.mMinWidth = var1;
         this.requestLayout();
      }
   }

   public void setOnConstraintsChanged(ConstraintsChangedListener var1) {
      this.mConstraintsChangedListener = var1;
      ConstraintLayoutStates var2 = this.mConstraintLayoutSpec;
      if (var2 != null) {
         var2.setOnConstraintsChanged(var1);
      }
   }

   public void setOptimizationLevel(int var1) {
      this.mOptimizationLevel = var1;
      this.mLayoutWidget.setOptimizationLevel(var1);
   }

   protected void setSelfDimensionBehaviour(ConstraintWidgetContainer var1, int var2, int var3, int var4, int var5) {
      int var6;
      int var7;
      int var8;
      ConstraintWidget.DimensionBehaviour var9;
      ConstraintWidget.DimensionBehaviour var10;
      var7 = this.mMeasurer.paddingHeight;
      var6 = this.mMeasurer.paddingWidth;
      var9 = ConstraintWidget.DimensionBehaviour.FIXED;
      var10 = ConstraintWidget.DimensionBehaviour.FIXED;
      var8 = this.getChildCount();
      label45:
      if (var2 != Integer.MIN_VALUE) {
         if (var2 != 0) {
            if (var2 == 1073741824) {
               var3 = Math.min(this.mMaxWidth - var6, var3);
               break label45;
            }
         } else {
            ConstraintWidget.DimensionBehaviour var11 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            var9 = var11;
            if (var8 == 0) {
               var3 = Math.max(0, this.mMinWidth);
               var9 = var11;
               break label45;
            }
         }

         var3 = 0;
      } else {
         ConstraintWidget.DimensionBehaviour var12 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
         var9 = var12;
         if (var8 == 0) {
            var3 = Math.max(0, this.mMinWidth);
            var9 = var12;
         }
      }

      label38:
      if (var4 != Integer.MIN_VALUE) {
         if (var4 != 0) {
            if (var4 == 1073741824) {
               var5 = Math.min(this.mMaxHeight - var7, var5);
               break label38;
            }
         } else {
            ConstraintWidget.DimensionBehaviour var13 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            var10 = var13;
            if (var8 == 0) {
               var5 = Math.max(0, this.mMinHeight);
               var10 = var13;
               break label38;
            }
         }

         var5 = 0;
      } else {
         ConstraintWidget.DimensionBehaviour var14 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
         var10 = var14;
         if (var8 == 0) {
            var5 = Math.max(0, this.mMinHeight);
            var10 = var14;
         }
      }

      if (var3 != var1.getWidth() || var5 != var1.getHeight()) {
         var1.invalidateMeasures();
      }

      var1.setX(0);
      var1.setY(0);
      var1.setMaxWidth(this.mMaxWidth - var6);
      var1.setMaxHeight(this.mMaxHeight - var7);
      var1.setMinWidth(0);
      var1.setMinHeight(0);
      var1.setHorizontalDimensionBehaviour(var9);
      var1.setWidth(var3);
      var1.setVerticalDimensionBehaviour(var10);
      var1.setHeight(var5);
      var1.setMinWidth(this.mMinWidth - var6);
      var1.setMinHeight(this.mMinHeight - var7);
   }

   public void setState(int var1, int var2, int var3) {
      ConstraintLayoutStates var4 = this.mConstraintLayoutSpec;
      if (var4 != null) {
         var4.updateConstraints(var1, (float)var2, (float)var3);
      }
   }

   public boolean shouldDelayChildPressedState() {
      return false;
   }

   public static class LayoutParams extends MarginLayoutParams {
      public static final int BASELINE = 5;
      public static final int BOTTOM = 4;
      public static final int CHAIN_PACKED = 2;
      public static final int CHAIN_SPREAD = 0;
      public static final int CHAIN_SPREAD_INSIDE = 1;
      public static final int CIRCLE = 8;
      public static final int END = 7;
      public static final int GONE_UNSET = Integer.MIN_VALUE;
      public static final int HORIZONTAL = 0;
      public static final int LEFT = 1;
      public static final int MATCH_CONSTRAINT = 0;
      public static final int MATCH_CONSTRAINT_PERCENT = 2;
      public static final int MATCH_CONSTRAINT_SPREAD = 0;
      public static final int MATCH_CONSTRAINT_WRAP = 1;
      public static final int PARENT_ID = 0;
      public static final int RIGHT = 2;
      public static final int START = 6;
      public static final int TOP = 3;
      public static final int UNSET = -1;
      public static final int VERTICAL = 1;
      public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
      public static final int WRAP_BEHAVIOR_INCLUDED = 0;
      public static final int WRAP_BEHAVIOR_SKIPPED = 3;
      public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
      public int baselineMargin;
      public int baselineToBaseline;
      public int baselineToBottom;
      public int baselineToTop;
      public int bottomToBottom;
      public int bottomToTop;
      public float circleAngle;
      public int circleConstraint;
      public int circleRadius;
      public boolean constrainedHeight;
      public boolean constrainedWidth;
      public String constraintTag;
      public String dimensionRatio;
      int dimensionRatioSide;
      float dimensionRatioValue;
      public int editorAbsoluteX;
      public int editorAbsoluteY;
      public int endToEnd;
      public int endToStart;
      public int goneBaselineMargin;
      public int goneBottomMargin;
      public int goneEndMargin;
      public int goneLeftMargin;
      public int goneRightMargin;
      public int goneStartMargin;
      public int goneTopMargin;
      public int guideBegin = -1;
      public int guideEnd = -1;
      public float guidePercent = -1.0F;
      public boolean guidelineUseRtl = true;
      boolean heightSet;
      public boolean helped;
      public float horizontalBias;
      public int horizontalChainStyle;
      boolean horizontalDimensionFixed;
      public float horizontalWeight;
      boolean isGuideline;
      boolean isHelper;
      boolean isInPlaceholder;
      boolean isVirtualGroup;
      public int leftToLeft = -1;
      public int leftToRight = -1;
      public int matchConstraintDefaultHeight;
      public int matchConstraintDefaultWidth;
      public int matchConstraintMaxHeight;
      public int matchConstraintMaxWidth;
      public int matchConstraintMinHeight;
      public int matchConstraintMinWidth;
      public float matchConstraintPercentHeight;
      public float matchConstraintPercentWidth;
      boolean needsBaseline;
      public int orientation;
      int resolveGoneLeftMargin;
      int resolveGoneRightMargin;
      int resolvedGuideBegin;
      int resolvedGuideEnd;
      float resolvedGuidePercent;
      float resolvedHorizontalBias;
      int resolvedLeftToLeft;
      int resolvedLeftToRight;
      int resolvedRightToLeft;
      int resolvedRightToRight;
      public int rightToLeft = -1;
      public int rightToRight = -1;
      public int startToEnd;
      public int startToStart;
      public int topToBottom;
      public int topToTop = -1;
      public float verticalBias;
      public int verticalChainStyle;
      boolean verticalDimensionFixed;
      public float verticalWeight;
      ConstraintWidget widget;
      boolean widthSet;
      public int wrapBehaviorInParent;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
         this.topToBottom = -1;
         this.bottomToTop = -1;
         this.bottomToBottom = -1;
         this.baselineToBaseline = -1;
         this.baselineToTop = -1;
         this.baselineToBottom = -1;
         this.circleConstraint = -1;
         this.circleRadius = 0;
         this.circleAngle = 0.0F;
         this.startToEnd = -1;
         this.startToStart = -1;
         this.endToStart = -1;
         this.endToEnd = -1;
         this.goneLeftMargin = Integer.MIN_VALUE;
         this.goneTopMargin = Integer.MIN_VALUE;
         this.goneRightMargin = Integer.MIN_VALUE;
         this.goneBottomMargin = Integer.MIN_VALUE;
         this.goneStartMargin = Integer.MIN_VALUE;
         this.goneEndMargin = Integer.MIN_VALUE;
         this.goneBaselineMargin = Integer.MIN_VALUE;
         this.baselineMargin = 0;
         this.widthSet = true;
         this.heightSet = true;
         this.horizontalBias = 0.5F;
         this.verticalBias = 0.5F;
         this.dimensionRatio = null;
         this.dimensionRatioValue = 0.0F;
         this.dimensionRatioSide = 1;
         this.horizontalWeight = -1.0F;
         this.verticalWeight = -1.0F;
         this.horizontalChainStyle = 0;
         this.verticalChainStyle = 0;
         this.matchConstraintDefaultWidth = 0;
         this.matchConstraintDefaultHeight = 0;
         this.matchConstraintMinWidth = 0;
         this.matchConstraintMinHeight = 0;
         this.matchConstraintMaxWidth = 0;
         this.matchConstraintMaxHeight = 0;
         this.matchConstraintPercentWidth = 1.0F;
         this.matchConstraintPercentHeight = 1.0F;
         this.editorAbsoluteX = -1;
         this.editorAbsoluteY = -1;
         this.orientation = -1;
         this.constrainedWidth = false;
         this.constrainedHeight = false;
         this.constraintTag = null;
         this.wrapBehaviorInParent = 0;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         this.needsBaseline = false;
         this.isGuideline = false;
         this.isHelper = false;
         this.isInPlaceholder = false;
         this.isVirtualGroup = false;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolveGoneLeftMargin = Integer.MIN_VALUE;
         this.resolveGoneRightMargin = Integer.MIN_VALUE;
         this.resolvedHorizontalBias = 0.5F;
         this.widget = new ConstraintWidget();
         this.helped = false;
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         this.topToBottom = -1;
         this.bottomToTop = -1;
         this.bottomToBottom = -1;
         this.baselineToBaseline = -1;
         this.baselineToTop = -1;
         this.baselineToBottom = -1;
         this.circleConstraint = -1;
         this.circleRadius = 0;
         this.circleAngle = 0.0F;
         this.startToEnd = -1;
         this.startToStart = -1;
         this.endToStart = -1;
         this.endToEnd = -1;
         this.goneLeftMargin = Integer.MIN_VALUE;
         this.goneTopMargin = Integer.MIN_VALUE;
         this.goneRightMargin = Integer.MIN_VALUE;
         this.goneBottomMargin = Integer.MIN_VALUE;
         this.goneStartMargin = Integer.MIN_VALUE;
         this.goneEndMargin = Integer.MIN_VALUE;
         this.goneBaselineMargin = Integer.MIN_VALUE;
         this.baselineMargin = 0;
         this.widthSet = true;
         this.heightSet = true;
         this.horizontalBias = 0.5F;
         this.verticalBias = 0.5F;
         this.dimensionRatio = null;
         this.dimensionRatioValue = 0.0F;
         this.dimensionRatioSide = 1;
         this.horizontalWeight = -1.0F;
         this.verticalWeight = -1.0F;
         this.horizontalChainStyle = 0;
         this.verticalChainStyle = 0;
         this.matchConstraintDefaultWidth = 0;
         this.matchConstraintDefaultHeight = 0;
         this.matchConstraintMinWidth = 0;
         this.matchConstraintMinHeight = 0;
         this.matchConstraintMaxWidth = 0;
         this.matchConstraintMaxHeight = 0;
         this.matchConstraintPercentWidth = 1.0F;
         this.matchConstraintPercentHeight = 1.0F;
         this.editorAbsoluteX = -1;
         this.editorAbsoluteY = -1;
         this.orientation = -1;
         this.constrainedWidth = false;
         this.constrainedHeight = false;
         this.constraintTag = null;
         this.wrapBehaviorInParent = 0;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         this.needsBaseline = false;
         this.isGuideline = false;
         this.isHelper = false;
         this.isInPlaceholder = false;
         this.isVirtualGroup = false;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolveGoneLeftMargin = Integer.MIN_VALUE;
         this.resolveGoneRightMargin = Integer.MIN_VALUE;
         this.resolvedHorizontalBias = 0.5F;
         this.widget = new ConstraintWidget();
         this.helped = false;
         TypedArray var12 = var1.obtainStyledAttributes(var2, R.styleable.ConstraintLayout_Layout);
         int var5 = var12.getIndexCount();

         for (int var4 = 0; var4 < var5; var4++) {
            int var6 = var12.getIndex(var4);
            int var7 = ConstraintLayout.LayoutParams.Table.map.get(var6);
            switch (var7) {
               case 1:
                  this.orientation = var12.getInt(var6, this.orientation);
                  break;
               case 2:
                  var7 = var12.getResourceId(var6, this.circleConstraint);
                  this.circleConstraint = var7;
                  if (var7 == -1) {
                     this.circleConstraint = var12.getInt(var6, -1);
                  }
                  break;
               case 3:
                  this.circleRadius = var12.getDimensionPixelSize(var6, this.circleRadius);
                  break;
               case 4:
                  float var3 = var12.getFloat(var6, this.circleAngle) % 360.0F;
                  this.circleAngle = var3;
                  if (var3 < 0.0F) {
                     this.circleAngle = (360.0F - var3) % 360.0F;
                  }
                  break;
               case 5:
                  this.guideBegin = var12.getDimensionPixelOffset(var6, this.guideBegin);
                  break;
               case 6:
                  this.guideEnd = var12.getDimensionPixelOffset(var6, this.guideEnd);
                  break;
               case 7:
                  this.guidePercent = var12.getFloat(var6, this.guidePercent);
                  break;
               case 8:
                  var7 = var12.getResourceId(var6, this.leftToLeft);
                  this.leftToLeft = var7;
                  if (var7 == -1) {
                     this.leftToLeft = var12.getInt(var6, -1);
                  }
                  break;
               case 9:
                  var7 = var12.getResourceId(var6, this.leftToRight);
                  this.leftToRight = var7;
                  if (var7 == -1) {
                     this.leftToRight = var12.getInt(var6, -1);
                  }
                  break;
               case 10:
                  var7 = var12.getResourceId(var6, this.rightToLeft);
                  this.rightToLeft = var7;
                  if (var7 == -1) {
                     this.rightToLeft = var12.getInt(var6, -1);
                  }
                  break;
               case 11:
                  var7 = var12.getResourceId(var6, this.rightToRight);
                  this.rightToRight = var7;
                  if (var7 == -1) {
                     this.rightToRight = var12.getInt(var6, -1);
                  }
                  break;
               case 12:
                  var7 = var12.getResourceId(var6, this.topToTop);
                  this.topToTop = var7;
                  if (var7 == -1) {
                     this.topToTop = var12.getInt(var6, -1);
                  }
                  break;
               case 13:
                  var7 = var12.getResourceId(var6, this.topToBottom);
                  this.topToBottom = var7;
                  if (var7 == -1) {
                     this.topToBottom = var12.getInt(var6, -1);
                  }
                  break;
               case 14:
                  var7 = var12.getResourceId(var6, this.bottomToTop);
                  this.bottomToTop = var7;
                  if (var7 == -1) {
                     this.bottomToTop = var12.getInt(var6, -1);
                  }
                  break;
               case 15:
                  var7 = var12.getResourceId(var6, this.bottomToBottom);
                  this.bottomToBottom = var7;
                  if (var7 == -1) {
                     this.bottomToBottom = var12.getInt(var6, -1);
                  }
                  break;
               case 16:
                  var7 = var12.getResourceId(var6, this.baselineToBaseline);
                  this.baselineToBaseline = var7;
                  if (var7 == -1) {
                     this.baselineToBaseline = var12.getInt(var6, -1);
                  }
                  break;
               case 17:
                  var7 = var12.getResourceId(var6, this.startToEnd);
                  this.startToEnd = var7;
                  if (var7 == -1) {
                     this.startToEnd = var12.getInt(var6, -1);
                  }
                  break;
               case 18:
                  var7 = var12.getResourceId(var6, this.startToStart);
                  this.startToStart = var7;
                  if (var7 == -1) {
                     this.startToStart = var12.getInt(var6, -1);
                  }
                  break;
               case 19:
                  var7 = var12.getResourceId(var6, this.endToStart);
                  this.endToStart = var7;
                  if (var7 == -1) {
                     this.endToStart = var12.getInt(var6, -1);
                  }
                  break;
               case 20:
                  var7 = var12.getResourceId(var6, this.endToEnd);
                  this.endToEnd = var7;
                  if (var7 == -1) {
                     this.endToEnd = var12.getInt(var6, -1);
                  }
                  break;
               case 21:
                  this.goneLeftMargin = var12.getDimensionPixelSize(var6, this.goneLeftMargin);
                  break;
               case 22:
                  this.goneTopMargin = var12.getDimensionPixelSize(var6, this.goneTopMargin);
                  break;
               case 23:
                  this.goneRightMargin = var12.getDimensionPixelSize(var6, this.goneRightMargin);
                  break;
               case 24:
                  this.goneBottomMargin = var12.getDimensionPixelSize(var6, this.goneBottomMargin);
                  break;
               case 25:
                  this.goneStartMargin = var12.getDimensionPixelSize(var6, this.goneStartMargin);
                  break;
               case 26:
                  this.goneEndMargin = var12.getDimensionPixelSize(var6, this.goneEndMargin);
                  break;
               case 27:
                  this.constrainedWidth = var12.getBoolean(var6, this.constrainedWidth);
                  break;
               case 28:
                  this.constrainedHeight = var12.getBoolean(var6, this.constrainedHeight);
                  break;
               case 29:
                  this.horizontalBias = var12.getFloat(var6, this.horizontalBias);
                  break;
               case 30:
                  this.verticalBias = var12.getFloat(var6, this.verticalBias);
                  break;
               case 31:
                  var6 = var12.getInt(var6, 0);
                  this.matchConstraintDefaultWidth = var6;
                  if (var6 == 1) {
                     Log.e(
                        "ConstraintLayout",
                        "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead."
                     );
                  }
                  break;
               case 32:
                  var6 = var12.getInt(var6, 0);
                  this.matchConstraintDefaultHeight = var6;
                  if (var6 == 1) {
                     Log.e(
                        "ConstraintLayout",
                        "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead."
                     );
                  }
                  break;
               case 33:
                  try {
                     this.matchConstraintMinWidth = var12.getDimensionPixelSize(var6, this.matchConstraintMinWidth);
                  } catch (Exception var11) {
                     if (var12.getInt(var6, this.matchConstraintMinWidth) == -2) {
                        this.matchConstraintMinWidth = -2;
                     }
                  }
                  break;
               case 34:
                  try {
                     this.matchConstraintMaxWidth = var12.getDimensionPixelSize(var6, this.matchConstraintMaxWidth);
                  } catch (Exception var10) {
                     if (var12.getInt(var6, this.matchConstraintMaxWidth) == -2) {
                        this.matchConstraintMaxWidth = -2;
                     }
                  }
                  break;
               case 35:
                  this.matchConstraintPercentWidth = Math.max(0.0F, var12.getFloat(var6, this.matchConstraintPercentWidth));
                  this.matchConstraintDefaultWidth = 2;
                  break;
               case 36:
                  try {
                     this.matchConstraintMinHeight = var12.getDimensionPixelSize(var6, this.matchConstraintMinHeight);
                  } catch (Exception var9) {
                     if (var12.getInt(var6, this.matchConstraintMinHeight) == -2) {
                        this.matchConstraintMinHeight = -2;
                     }
                  }
                  break;
               case 37:
                  try {
                     this.matchConstraintMaxHeight = var12.getDimensionPixelSize(var6, this.matchConstraintMaxHeight);
                  } catch (Exception var8) {
                     if (var12.getInt(var6, this.matchConstraintMaxHeight) == -2) {
                        this.matchConstraintMaxHeight = -2;
                     }
                  }
                  break;
               case 38:
                  this.matchConstraintPercentHeight = Math.max(0.0F, var12.getFloat(var6, this.matchConstraintPercentHeight));
                  this.matchConstraintDefaultHeight = 2;
                  break;
               default:
                  switch (var7) {
                     case 44:
                        ConstraintSet.parseDimensionRatioString(this, var12.getString(var6));
                        break;
                     case 45:
                        this.horizontalWeight = var12.getFloat(var6, this.horizontalWeight);
                        break;
                     case 46:
                        this.verticalWeight = var12.getFloat(var6, this.verticalWeight);
                        break;
                     case 47:
                        this.horizontalChainStyle = var12.getInt(var6, 0);
                        break;
                     case 48:
                        this.verticalChainStyle = var12.getInt(var6, 0);
                        break;
                     case 49:
                        this.editorAbsoluteX = var12.getDimensionPixelOffset(var6, this.editorAbsoluteX);
                        break;
                     case 50:
                        this.editorAbsoluteY = var12.getDimensionPixelOffset(var6, this.editorAbsoluteY);
                        break;
                     case 51:
                        this.constraintTag = var12.getString(var6);
                        break;
                     case 52:
                        var7 = var12.getResourceId(var6, this.baselineToTop);
                        this.baselineToTop = var7;
                        if (var7 == -1) {
                           this.baselineToTop = var12.getInt(var6, -1);
                        }
                        break;
                     case 53:
                        var7 = var12.getResourceId(var6, this.baselineToBottom);
                        this.baselineToBottom = var7;
                        if (var7 == -1) {
                           this.baselineToBottom = var12.getInt(var6, -1);
                        }
                        break;
                     case 54:
                        this.baselineMargin = var12.getDimensionPixelSize(var6, this.baselineMargin);
                        break;
                     case 55:
                        this.goneBaselineMargin = var12.getDimensionPixelSize(var6, this.goneBaselineMargin);
                        break;
                     default:
                        switch (var7) {
                           case 64:
                              ConstraintSet.parseDimensionConstraints(this, var12, var6, 0);
                              this.widthSet = true;
                              break;
                           case 65:
                              ConstraintSet.parseDimensionConstraints(this, var12, var6, 1);
                              this.heightSet = true;
                              break;
                           case 66:
                              this.wrapBehaviorInParent = var12.getInt(var6, this.wrapBehaviorInParent);
                              break;
                           case 67:
                              this.guidelineUseRtl = var12.getBoolean(var6, this.guidelineUseRtl);
                        }
                  }
            }
         }

         var12.recycle();
         this.validate();
      }

      public LayoutParams(android.view.ViewGroup.LayoutParams var1) {
         super(var1);
         this.topToBottom = -1;
         this.bottomToTop = -1;
         this.bottomToBottom = -1;
         this.baselineToBaseline = -1;
         this.baselineToTop = -1;
         this.baselineToBottom = -1;
         this.circleConstraint = -1;
         this.circleRadius = 0;
         this.circleAngle = 0.0F;
         this.startToEnd = -1;
         this.startToStart = -1;
         this.endToStart = -1;
         this.endToEnd = -1;
         this.goneLeftMargin = Integer.MIN_VALUE;
         this.goneTopMargin = Integer.MIN_VALUE;
         this.goneRightMargin = Integer.MIN_VALUE;
         this.goneBottomMargin = Integer.MIN_VALUE;
         this.goneStartMargin = Integer.MIN_VALUE;
         this.goneEndMargin = Integer.MIN_VALUE;
         this.goneBaselineMargin = Integer.MIN_VALUE;
         this.baselineMargin = 0;
         this.widthSet = true;
         this.heightSet = true;
         this.horizontalBias = 0.5F;
         this.verticalBias = 0.5F;
         this.dimensionRatio = null;
         this.dimensionRatioValue = 0.0F;
         this.dimensionRatioSide = 1;
         this.horizontalWeight = -1.0F;
         this.verticalWeight = -1.0F;
         this.horizontalChainStyle = 0;
         this.verticalChainStyle = 0;
         this.matchConstraintDefaultWidth = 0;
         this.matchConstraintDefaultHeight = 0;
         this.matchConstraintMinWidth = 0;
         this.matchConstraintMinHeight = 0;
         this.matchConstraintMaxWidth = 0;
         this.matchConstraintMaxHeight = 0;
         this.matchConstraintPercentWidth = 1.0F;
         this.matchConstraintPercentHeight = 1.0F;
         this.editorAbsoluteX = -1;
         this.editorAbsoluteY = -1;
         this.orientation = -1;
         this.constrainedWidth = false;
         this.constrainedHeight = false;
         this.constraintTag = null;
         this.wrapBehaviorInParent = 0;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         this.needsBaseline = false;
         this.isGuideline = false;
         this.isHelper = false;
         this.isInPlaceholder = false;
         this.isVirtualGroup = false;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolveGoneLeftMargin = Integer.MIN_VALUE;
         this.resolveGoneRightMargin = Integer.MIN_VALUE;
         this.resolvedHorizontalBias = 0.5F;
         this.widget = new ConstraintWidget();
         this.helped = false;
      }

      public LayoutParams(ConstraintLayout.LayoutParams var1) {
         super(var1);
         this.topToBottom = -1;
         this.bottomToTop = -1;
         this.bottomToBottom = -1;
         this.baselineToBaseline = -1;
         this.baselineToTop = -1;
         this.baselineToBottom = -1;
         this.circleConstraint = -1;
         this.circleRadius = 0;
         this.circleAngle = 0.0F;
         this.startToEnd = -1;
         this.startToStart = -1;
         this.endToStart = -1;
         this.endToEnd = -1;
         this.goneLeftMargin = Integer.MIN_VALUE;
         this.goneTopMargin = Integer.MIN_VALUE;
         this.goneRightMargin = Integer.MIN_VALUE;
         this.goneBottomMargin = Integer.MIN_VALUE;
         this.goneStartMargin = Integer.MIN_VALUE;
         this.goneEndMargin = Integer.MIN_VALUE;
         this.goneBaselineMargin = Integer.MIN_VALUE;
         this.baselineMargin = 0;
         this.widthSet = true;
         this.heightSet = true;
         this.horizontalBias = 0.5F;
         this.verticalBias = 0.5F;
         this.dimensionRatio = null;
         this.dimensionRatioValue = 0.0F;
         this.dimensionRatioSide = 1;
         this.horizontalWeight = -1.0F;
         this.verticalWeight = -1.0F;
         this.horizontalChainStyle = 0;
         this.verticalChainStyle = 0;
         this.matchConstraintDefaultWidth = 0;
         this.matchConstraintDefaultHeight = 0;
         this.matchConstraintMinWidth = 0;
         this.matchConstraintMinHeight = 0;
         this.matchConstraintMaxWidth = 0;
         this.matchConstraintMaxHeight = 0;
         this.matchConstraintPercentWidth = 1.0F;
         this.matchConstraintPercentHeight = 1.0F;
         this.editorAbsoluteX = -1;
         this.editorAbsoluteY = -1;
         this.orientation = -1;
         this.constrainedWidth = false;
         this.constrainedHeight = false;
         this.constraintTag = null;
         this.wrapBehaviorInParent = 0;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         this.needsBaseline = false;
         this.isGuideline = false;
         this.isHelper = false;
         this.isInPlaceholder = false;
         this.isVirtualGroup = false;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolveGoneLeftMargin = Integer.MIN_VALUE;
         this.resolveGoneRightMargin = Integer.MIN_VALUE;
         this.resolvedHorizontalBias = 0.5F;
         this.widget = new ConstraintWidget();
         this.helped = false;
         this.guideBegin = var1.guideBegin;
         this.guideEnd = var1.guideEnd;
         this.guidePercent = var1.guidePercent;
         this.guidelineUseRtl = var1.guidelineUseRtl;
         this.leftToLeft = var1.leftToLeft;
         this.leftToRight = var1.leftToRight;
         this.rightToLeft = var1.rightToLeft;
         this.rightToRight = var1.rightToRight;
         this.topToTop = var1.topToTop;
         this.topToBottom = var1.topToBottom;
         this.bottomToTop = var1.bottomToTop;
         this.bottomToBottom = var1.bottomToBottom;
         this.baselineToBaseline = var1.baselineToBaseline;
         this.baselineToTop = var1.baselineToTop;
         this.baselineToBottom = var1.baselineToBottom;
         this.circleConstraint = var1.circleConstraint;
         this.circleRadius = var1.circleRadius;
         this.circleAngle = var1.circleAngle;
         this.startToEnd = var1.startToEnd;
         this.startToStart = var1.startToStart;
         this.endToStart = var1.endToStart;
         this.endToEnd = var1.endToEnd;
         this.goneLeftMargin = var1.goneLeftMargin;
         this.goneTopMargin = var1.goneTopMargin;
         this.goneRightMargin = var1.goneRightMargin;
         this.goneBottomMargin = var1.goneBottomMargin;
         this.goneStartMargin = var1.goneStartMargin;
         this.goneEndMargin = var1.goneEndMargin;
         this.goneBaselineMargin = var1.goneBaselineMargin;
         this.baselineMargin = var1.baselineMargin;
         this.horizontalBias = var1.horizontalBias;
         this.verticalBias = var1.verticalBias;
         this.dimensionRatio = var1.dimensionRatio;
         this.dimensionRatioValue = var1.dimensionRatioValue;
         this.dimensionRatioSide = var1.dimensionRatioSide;
         this.horizontalWeight = var1.horizontalWeight;
         this.verticalWeight = var1.verticalWeight;
         this.horizontalChainStyle = var1.horizontalChainStyle;
         this.verticalChainStyle = var1.verticalChainStyle;
         this.constrainedWidth = var1.constrainedWidth;
         this.constrainedHeight = var1.constrainedHeight;
         this.matchConstraintDefaultWidth = var1.matchConstraintDefaultWidth;
         this.matchConstraintDefaultHeight = var1.matchConstraintDefaultHeight;
         this.matchConstraintMinWidth = var1.matchConstraintMinWidth;
         this.matchConstraintMaxWidth = var1.matchConstraintMaxWidth;
         this.matchConstraintMinHeight = var1.matchConstraintMinHeight;
         this.matchConstraintMaxHeight = var1.matchConstraintMaxHeight;
         this.matchConstraintPercentWidth = var1.matchConstraintPercentWidth;
         this.matchConstraintPercentHeight = var1.matchConstraintPercentHeight;
         this.editorAbsoluteX = var1.editorAbsoluteX;
         this.editorAbsoluteY = var1.editorAbsoluteY;
         this.orientation = var1.orientation;
         this.horizontalDimensionFixed = var1.horizontalDimensionFixed;
         this.verticalDimensionFixed = var1.verticalDimensionFixed;
         this.needsBaseline = var1.needsBaseline;
         this.isGuideline = var1.isGuideline;
         this.resolvedLeftToLeft = var1.resolvedLeftToLeft;
         this.resolvedLeftToRight = var1.resolvedLeftToRight;
         this.resolvedRightToLeft = var1.resolvedRightToLeft;
         this.resolvedRightToRight = var1.resolvedRightToRight;
         this.resolveGoneLeftMargin = var1.resolveGoneLeftMargin;
         this.resolveGoneRightMargin = var1.resolveGoneRightMargin;
         this.resolvedHorizontalBias = var1.resolvedHorizontalBias;
         this.constraintTag = var1.constraintTag;
         this.wrapBehaviorInParent = var1.wrapBehaviorInParent;
         this.widget = var1.widget;
         this.widthSet = var1.widthSet;
         this.heightSet = var1.heightSet;
      }

      public String getConstraintTag() {
         return this.constraintTag;
      }

      public ConstraintWidget getConstraintWidget() {
         return this.widget;
      }

      public void reset() {
         ConstraintWidget var1 = this.widget;
         if (var1 != null) {
            var1.reset();
         }
      }

      public void resolveLayoutDirection(int var1) {
         boolean var4;
         int var5;
         int var6;
         label122: {
            var5 = this.leftMargin;
            var6 = this.rightMargin;
            int var7 = android.os.Build.VERSION.SDK_INT;
            var4 = 0;
            if (var7 >= 17) {
               super.resolveLayoutDirection(var1);
               if (1 == this.getLayoutDirection()) {
                  var10 = true;
                  break label122;
               }
            }

            var10 = false;
         }

         this.resolvedRightToLeft = -1;
         this.resolvedRightToRight = -1;
         this.resolvedLeftToLeft = -1;
         this.resolvedLeftToRight = -1;
         this.resolveGoneLeftMargin = -1;
         this.resolveGoneRightMargin = -1;
         this.resolveGoneLeftMargin = this.goneLeftMargin;
         this.resolveGoneRightMargin = this.goneRightMargin;
         float var3 = this.horizontalBias;
         this.resolvedHorizontalBias = var3;
         int var8 = this.guideBegin;
         this.resolvedGuideBegin = var8;
         int var27 = this.guideEnd;
         this.resolvedGuideEnd = var27;
         float var2 = this.guidePercent;
         this.resolvedGuidePercent = var2;
         if (var10) {
            label115: {
               var1 = this.startToEnd;
               if (var1 != -1) {
                  this.resolvedRightToLeft = var1;
               } else {
                  int var9 = this.startToStart;
                  var12 = (boolean)var4;
                  if (var9 == -1) {
                     break label115;
                  }

                  this.resolvedRightToRight = var9;
               }

               var12 = true;
            }

            var4 = this.endToStart;
            if (var4 != -1) {
               this.resolvedLeftToRight = var4;
               var12 = true;
            }

            var4 = this.endToEnd;
            if (var4 != -1) {
               this.resolvedLeftToLeft = var4;
               var12 = true;
            }

            var4 = this.goneStartMargin;
            if (var4 != Integer.MIN_VALUE) {
               this.resolveGoneRightMargin = var4;
            }

            var4 = this.goneEndMargin;
            if (var4 != Integer.MIN_VALUE) {
               this.resolveGoneLeftMargin = var4;
            }

            if (var12) {
               this.resolvedHorizontalBias = 1.0F - var3;
            }

            if (this.isGuideline && this.orientation == 1 && this.guidelineUseRtl) {
               if (var2 != -1.0F) {
                  this.resolvedGuidePercent = 1.0F - var2;
                  this.resolvedGuideBegin = -1;
                  this.resolvedGuideEnd = -1;
               } else if (var8 != -1) {
                  this.resolvedGuideEnd = var8;
                  this.resolvedGuideBegin = -1;
                  this.resolvedGuidePercent = -1.0F;
               } else if (var27 != -1) {
                  this.resolvedGuideBegin = var27;
                  this.resolvedGuideEnd = -1;
                  this.resolvedGuidePercent = -1.0F;
               }
            }
         } else {
            var1 = this.startToEnd;
            if (var1 != -1) {
               this.resolvedLeftToRight = var1;
            }

            var1 = this.startToStart;
            if (var1 != -1) {
               this.resolvedLeftToLeft = var1;
            }

            var1 = this.endToStart;
            if (var1 != -1) {
               this.resolvedRightToLeft = var1;
            }

            var1 = this.endToEnd;
            if (var1 != -1) {
               this.resolvedRightToRight = var1;
            }

            var1 = this.goneStartMargin;
            if (var1 != Integer.MIN_VALUE) {
               this.resolveGoneLeftMargin = var1;
            }

            var1 = this.goneEndMargin;
            if (var1 != Integer.MIN_VALUE) {
               this.resolveGoneRightMargin = var1;
            }
         }

         if (this.endToStart == -1 && this.endToEnd == -1 && this.startToStart == -1 && this.startToEnd == -1) {
            var1 = this.rightToLeft;
            if (var1 != -1) {
               this.resolvedRightToLeft = var1;
               if (this.rightMargin <= 0 && var6 > 0) {
                  this.rightMargin = var6;
               }
            } else {
               var1 = this.rightToRight;
               if (var1 != -1) {
                  this.resolvedRightToRight = var1;
                  if (this.rightMargin <= 0 && var6 > 0) {
                     this.rightMargin = var6;
                  }
               }
            }

            var1 = this.leftToLeft;
            if (var1 != -1) {
               this.resolvedLeftToLeft = var1;
               if (this.leftMargin <= 0 && var5 > 0) {
                  this.leftMargin = var5;
               }
            } else {
               var1 = this.leftToRight;
               if (var1 != -1) {
                  this.resolvedLeftToRight = var1;
                  if (this.leftMargin <= 0 && var5 > 0) {
                     this.leftMargin = var5;
                  }
               }
            }
         }
      }

      public void setWidgetDebugName(String var1) {
         this.widget.setDebugName(var1);
      }

      public void validate() {
         this.isGuideline = false;
         this.horizontalDimensionFixed = true;
         this.verticalDimensionFixed = true;
         if (this.width == -2 && this.constrainedWidth) {
            this.horizontalDimensionFixed = false;
            if (this.matchConstraintDefaultWidth == 0) {
               this.matchConstraintDefaultWidth = 1;
            }
         }

         if (this.height == -2 && this.constrainedHeight) {
            this.verticalDimensionFixed = false;
            if (this.matchConstraintDefaultHeight == 0) {
               this.matchConstraintDefaultHeight = 1;
            }
         }

         if (this.width == 0 || this.width == -1) {
            this.horizontalDimensionFixed = false;
            if (this.width == 0 && this.matchConstraintDefaultWidth == 1) {
               this.width = -2;
               this.constrainedWidth = true;
            }
         }

         if (this.height == 0 || this.height == -1) {
            this.verticalDimensionFixed = false;
            if (this.height == 0 && this.matchConstraintDefaultHeight == 1) {
               this.height = -2;
               this.constrainedHeight = true;
            }
         }

         if (this.guidePercent != -1.0F || this.guideBegin != -1 || this.guideEnd != -1) {
            this.isGuideline = true;
            this.horizontalDimensionFixed = true;
            this.verticalDimensionFixed = true;
            if (!(this.widget instanceof androidx.constraintlayout.core.widgets.Guideline)) {
               this.widget = new androidx.constraintlayout.core.widgets.Guideline();
            }

            ((androidx.constraintlayout.core.widgets.Guideline)this.widget).setOrientation(this.orientation);
         }
      }

      private static class Table {
         public static final int ANDROID_ORIENTATION = 1;
         public static final int GUIDELINE_USE_RTL = 67;
         public static final int LAYOUT_CONSTRAINED_HEIGHT = 28;
         public static final int LAYOUT_CONSTRAINED_WIDTH = 27;
         public static final int LAYOUT_CONSTRAINT_BASELINE_CREATOR = 43;
         public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BASELINE_OF = 16;
         public static final int LAYOUT_CONSTRAINT_BASELINE_TO_BOTTOM_OF = 53;
         public static final int LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF = 52;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_CREATOR = 42;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_BOTTOM_OF = 15;
         public static final int LAYOUT_CONSTRAINT_BOTTOM_TO_TOP_OF = 14;
         public static final int LAYOUT_CONSTRAINT_CIRCLE = 2;
         public static final int LAYOUT_CONSTRAINT_CIRCLE_ANGLE = 4;
         public static final int LAYOUT_CONSTRAINT_CIRCLE_RADIUS = 3;
         public static final int LAYOUT_CONSTRAINT_DIMENSION_RATIO = 44;
         public static final int LAYOUT_CONSTRAINT_END_TO_END_OF = 20;
         public static final int LAYOUT_CONSTRAINT_END_TO_START_OF = 19;
         public static final int LAYOUT_CONSTRAINT_GUIDE_BEGIN = 5;
         public static final int LAYOUT_CONSTRAINT_GUIDE_END = 6;
         public static final int LAYOUT_CONSTRAINT_GUIDE_PERCENT = 7;
         public static final int LAYOUT_CONSTRAINT_HEIGHT = 65;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_DEFAULT = 32;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_MAX = 37;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_MIN = 36;
         public static final int LAYOUT_CONSTRAINT_HEIGHT_PERCENT = 38;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_BIAS = 29;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_CHAINSTYLE = 47;
         public static final int LAYOUT_CONSTRAINT_HORIZONTAL_WEIGHT = 45;
         public static final int LAYOUT_CONSTRAINT_LEFT_CREATOR = 39;
         public static final int LAYOUT_CONSTRAINT_LEFT_TO_LEFT_OF = 8;
         public static final int LAYOUT_CONSTRAINT_LEFT_TO_RIGHT_OF = 9;
         public static final int LAYOUT_CONSTRAINT_RIGHT_CREATOR = 41;
         public static final int LAYOUT_CONSTRAINT_RIGHT_TO_LEFT_OF = 10;
         public static final int LAYOUT_CONSTRAINT_RIGHT_TO_RIGHT_OF = 11;
         public static final int LAYOUT_CONSTRAINT_START_TO_END_OF = 17;
         public static final int LAYOUT_CONSTRAINT_START_TO_START_OF = 18;
         public static final int LAYOUT_CONSTRAINT_TAG = 51;
         public static final int LAYOUT_CONSTRAINT_TOP_CREATOR = 40;
         public static final int LAYOUT_CONSTRAINT_TOP_TO_BOTTOM_OF = 13;
         public static final int LAYOUT_CONSTRAINT_TOP_TO_TOP_OF = 12;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_BIAS = 30;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE = 48;
         public static final int LAYOUT_CONSTRAINT_VERTICAL_WEIGHT = 46;
         public static final int LAYOUT_CONSTRAINT_WIDTH = 64;
         public static final int LAYOUT_CONSTRAINT_WIDTH_DEFAULT = 31;
         public static final int LAYOUT_CONSTRAINT_WIDTH_MAX = 34;
         public static final int LAYOUT_CONSTRAINT_WIDTH_MIN = 33;
         public static final int LAYOUT_CONSTRAINT_WIDTH_PERCENT = 35;
         public static final int LAYOUT_EDITOR_ABSOLUTEX = 49;
         public static final int LAYOUT_EDITOR_ABSOLUTEY = 50;
         public static final int LAYOUT_GONE_MARGIN_BASELINE = 55;
         public static final int LAYOUT_GONE_MARGIN_BOTTOM = 24;
         public static final int LAYOUT_GONE_MARGIN_END = 26;
         public static final int LAYOUT_GONE_MARGIN_LEFT = 21;
         public static final int LAYOUT_GONE_MARGIN_RIGHT = 23;
         public static final int LAYOUT_GONE_MARGIN_START = 25;
         public static final int LAYOUT_GONE_MARGIN_TOP = 22;
         public static final int LAYOUT_MARGIN_BASELINE = 54;
         public static final int LAYOUT_WRAP_BEHAVIOR_IN_PARENT = 66;
         public static final int UNUSED = 0;
         public static final SparseIntArray map;

         static {
            SparseIntArray var0 = new SparseIntArray();
            map = var0;
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth, 64);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight, 65);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toLeftOf, 8);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_toRightOf, 9);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toLeftOf, 10);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_toRightOf, 11);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toTopOf, 12);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_toBottomOf, 13);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toTopOf, 14);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_toBottomOf, 15);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBaselineOf, 16);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toTopOf, 52);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_toBottomOf, 53);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircle, 2);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleRadius, 3);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintCircleAngle, 4);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteX, 49);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_editor_absoluteY, 50);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_begin, 5);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_end, 6);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintGuide_percent, 7);
            var0.append(R.styleable.ConstraintLayout_Layout_guidelineUseRtl, 67);
            var0.append(R.styleable.ConstraintLayout_Layout_android_orientation, 1);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toEndOf, 17);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintStart_toStartOf, 18);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toStartOf, 19);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintEnd_toEndOf, 20);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginLeft, 21);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginTop, 22);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginRight, 23);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBottom, 24);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginStart, 25);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginEnd, 26);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_goneMarginBaseline, 55);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_marginBaseline, 54);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_bias, 29);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_bias, 30);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintDimensionRatio, 44);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_weight, 45);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_weight, 46);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHorizontal_chainStyle, 47);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintVertical_chainStyle, 48);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedWidth, 27);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constrainedHeight, 28);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_default, 31);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_default, 32);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_min, 33);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_max, 34);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintWidth_percent, 35);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_min, 36);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_max, 37);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintHeight_percent, 38);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintLeft_creator, 39);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTop_creator, 40);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintRight_creator, 41);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBottom_creator, 42);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintBaseline_creator, 43);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_constraintTag, 51);
            var0.append(R.styleable.ConstraintLayout_Layout_layout_wrapBehaviorInParent, 66);
         }
      }
   }

   class Measurer implements BasicMeasure.Measurer {
      ConstraintLayout layout;
      int layoutHeightSpec;
      int layoutWidthSpec;
      int paddingBottom;
      int paddingHeight;
      int paddingTop;
      int paddingWidth;
      final ConstraintLayout this$0;

      public Measurer(ConstraintLayout var1, ConstraintLayout var2) {
         this.this$0 = var1;
         this.layout = var2;
      }

      private boolean isSimilarSpec(int var1, int var2, int var3) {
         if (var1 == var2) {
            return true;
         } else {
            int var4 = MeasureSpec.getMode(var1);
            MeasureSpec.getSize(var1);
            var1 = MeasureSpec.getMode(var2);
            var2 = MeasureSpec.getSize(var2);
            return var1 == 1073741824 && (var4 == Integer.MIN_VALUE || var4 == 0) && var3 == var2;
         }
      }

      public void captureLayoutInfo(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.paddingTop = var3;
         this.paddingBottom = var4;
         this.paddingWidth = var5;
         this.paddingHeight = var6;
         this.layoutWidthSpec = var1;
         this.layoutHeightSpec = var2;
      }

      @Override
      public final void didMeasures() {
         int var3 = this.layout.getChildCount();
         byte var2 = 0;

         for (int var1 = 0; var1 < var3; var1++) {
            View var4 = this.layout.getChildAt(var1);
            if (var4 instanceof Placeholder) {
               ((Placeholder)var4).updatePostMeasure(this.layout);
            }
         }

         var3 = this.layout.mConstraintHelpers.size();
         if (var3 > 0) {
            for (int var5 = var2; var5 < var3; var5++) {
               this.layout.mConstraintHelpers.get(var5).updatePostMeasure(this.layout);
            }
         }
      }

      @Override
      public final void measure(ConstraintWidget var1, BasicMeasure.Measure var2) {
         if (var1 != null) {
            if (var1.getVisibility() == 8 && !var1.isInPlaceholder()) {
               var2.measuredWidth = 0;
               var2.measuredHeight = 0;
               var2.measuredBaseline = 0;
            } else if (var1.getParent() != null) {
               ConstraintWidget.DimensionBehaviour var21 = var2.horizontalBehavior;
               ConstraintWidget.DimensionBehaviour var20 = var2.verticalBehavior;
               int var5 = var2.horizontalDimension;
               int var7 = var2.verticalDimension;
               int var8 = this.paddingTop + this.paddingBottom;
               int var4 = this.paddingWidth;
               View var19 = (View)var1.getCompanionWidget();
               int var6 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[var21.ordinal()];
               if (var6 != 1) {
                  if (var6 != 2) {
                     if (var6 != 3) {
                        if (var6 != 4) {
                           var4 = 0;
                        } else {
                           label322: {
                              var6 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4, -2);
                              boolean var26;
                              if (var1.mMatchConstraintDefaultWidth == 1) {
                                 var26 = true;
                              } else {
                                 var26 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) {
                                 var4 = var6;
                                 if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) {
                                    break label322;
                                 }
                              }

                              boolean var25;
                              if (var19.getMeasuredHeight() == var1.getHeight()) {
                                 var25 = true;
                              } else {
                                 var25 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS
                                 && var26
                                 && (!var26 || !var25)
                                 && !(var19 instanceof Placeholder)
                                 && !var1.isResolvedHorizontally()) {
                                 var26 = false;
                              } else {
                                 var26 = true;
                              }

                              var4 = var6;
                              if (var26) {
                                 var4 = MeasureSpec.makeMeasureSpec(var1.getWidth(), 1073741824);
                              }
                           }
                        }
                     } else {
                        var4 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4 + var1.getHorizontalMargin(), -1);
                     }
                  } else {
                     var4 = ViewGroup.getChildMeasureSpec(this.layoutWidthSpec, var4, -2);
                  }
               } else {
                  var4 = MeasureSpec.makeMeasureSpec(var5, 1073741824);
               }

               var5 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[var20.ordinal()];
               if (var5 != 1) {
                  if (var5 != 2) {
                     if (var5 != 3) {
                        if (var5 != 4) {
                           var5 = 0;
                        } else {
                           label323: {
                              var7 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var8, -2);
                              boolean var32;
                              if (var1.mMatchConstraintDefaultHeight == 1) {
                                 var32 = true;
                              } else {
                                 var32 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) {
                                 var5 = var7;
                                 if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS) {
                                    break label323;
                                 }
                              }

                              boolean var30;
                              if (var19.getMeasuredWidth() == var1.getWidth()) {
                                 var30 = true;
                              } else {
                                 var30 = false;
                              }

                              if (var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS
                                 && var32
                                 && (!var32 || !var30)
                                 && !(var19 instanceof Placeholder)
                                 && !var1.isResolvedVertically()) {
                                 var32 = false;
                              } else {
                                 var32 = true;
                              }

                              var5 = var7;
                              if (var32) {
                                 var5 = MeasureSpec.makeMeasureSpec(var1.getHeight(), 1073741824);
                              }
                           }
                        }
                     } else {
                        var5 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var8 + var1.getVerticalMargin(), -1);
                     }
                  } else {
                     var5 = ViewGroup.getChildMeasureSpec(this.layoutHeightSpec, var8, -2);
                  }
               } else {
                  var5 = MeasureSpec.makeMeasureSpec(var7, 1073741824);
               }

               ConstraintWidgetContainer var22 = (ConstraintWidgetContainer)var1.getParent();
               if (var22 != null
                  && Optimizer.enabled(this.this$0.mOptimizationLevel, 256)
                  && var19.getMeasuredWidth() == var1.getWidth()
                  && var19.getMeasuredWidth() < var22.getWidth()
                  && var19.getMeasuredHeight() == var1.getHeight()
                  && var19.getMeasuredHeight() < var22.getHeight()
                  && var19.getBaseline() == var1.getBaselineDistance()
                  && !var1.isMeasureRequested()) {
                  boolean var34;
                  if (this.isSimilarSpec(var1.getLastHorizontalMeasureSpec(), var4, var1.getWidth())
                     && this.isSimilarSpec(var1.getLastVerticalMeasureSpec(), var5, var1.getHeight())) {
                     var34 = true;
                  } else {
                     var34 = false;
                  }

                  if (var34) {
                     var2.measuredWidth = var1.getWidth();
                     var2.measuredHeight = var1.getHeight();
                     var2.measuredBaseline = var1.getBaselineDistance();
                     return;
                  }
               }

               boolean var35;
               if (var21 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var35 = 1;
               } else {
                  var35 = 0;
               }

               boolean var39;
               if (var20 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var39 = 1;
               } else {
                  var39 = 0;
               }

               boolean var10;
               if (var20 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var20 != ConstraintWidget.DimensionBehaviour.FIXED) {
                  var10 = 0;
               } else {
                  var10 = 1;
               }

               boolean var11;
               if (var21 != ConstraintWidget.DimensionBehaviour.MATCH_PARENT && var21 != ConstraintWidget.DimensionBehaviour.FIXED) {
                  var11 = false;
               } else {
                  var11 = true;
               }

               boolean var12;
               if (var35 && var1.mDimensionRatio > 0.0F) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               boolean var13;
               if (var39 && var1.mDimensionRatio > 0.0F) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               if (var19 != null) {
                  ConstraintLayout.LayoutParams var46 = (ConstraintLayout.LayoutParams)var19.getLayoutParams();
                  int var44;
                  if (var2.measureStrategy != BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS
                     && var2.measureStrategy != BasicMeasure.Measure.USE_GIVEN_DIMENSIONS
                     && var35
                     && var1.mMatchConstraintDefaultWidth == 0
                     && var39
                     && var1.mMatchConstraintDefaultHeight == 0) {
                     var35 = 0;
                     var44 = 0;
                     var10 = 0;
                  } else {
                     label321: {
                        if (var19 instanceof VirtualLayout && var1 instanceof androidx.constraintlayout.core.widgets.VirtualLayout) {
                           androidx.constraintlayout.core.widgets.VirtualLayout var47 = (androidx.constraintlayout.core.widgets.VirtualLayout)var1;
                           ((VirtualLayout)var19).onMeasure(var47, var4, var5);
                        } else {
                           var19.measure(var4, var5);
                        }

                        var1.setLastMeasureSpec(var4, var5);
                        int var15 = var19.getMeasuredWidth();
                        int var14 = var19.getMeasuredHeight();
                        int var16 = var19.getBaseline();
                        if (var1.mMatchConstraintMinWidth > 0) {
                           var39 = Math.max(var1.mMatchConstraintMinWidth, var15);
                        } else {
                           var39 = var15;
                        }

                        var35 = var39;
                        if (var1.mMatchConstraintMaxWidth > 0) {
                           var35 = Math.min(var1.mMatchConstraintMaxWidth, var39);
                        }

                        if (var1.mMatchConstraintMinHeight > 0) {
                           var39 = Math.max(var1.mMatchConstraintMinHeight, var14);
                        } else {
                           var39 = var14;
                        }

                        var44 = var39;
                        if (var1.mMatchConstraintMaxHeight > 0) {
                           var44 = Math.min(var1.mMatchConstraintMaxHeight, var39);
                        }

                        var8 = var35;
                        var39 = var44;
                        if (!Optimizer.enabled(this.this$0.mOptimizationLevel, 1)) {
                           if (var12 && var10) {
                              float var23 = var1.mDimensionRatio;
                              var8 = (int)((float)var44 * var23 + 0.5F);
                              var39 = var44;
                           } else {
                              var8 = var35;
                              var39 = var44;
                              if (var13) {
                                 var8 = var35;
                                 var39 = var44;
                                 if (var11) {
                                    float var3 = var1.mDimensionRatio;
                                    var39 = (int)((float)var35 / var3 + 0.5F);
                                    var8 = var35;
                                 }
                              }
                           }
                        }

                        if (var15 == var8) {
                           var35 = var16;
                           var44 = var8;
                           var10 = var39;
                           if (var14 == var39) {
                              break label321;
                           }
                        }

                        if (var15 != var8) {
                           var4 = MeasureSpec.makeMeasureSpec(var8, 1073741824);
                        }

                        if (var14 != var39) {
                           var5 = MeasureSpec.makeMeasureSpec(var39, 1073741824);
                        }

                        var19.measure(var4, var5);
                        var1.setLastMeasureSpec(var4, var5);
                        var44 = var19.getMeasuredWidth();
                        var10 = var19.getMeasuredHeight();
                        var35 = var19.getBaseline();
                     }
                  }

                  boolean var17;
                  if (var35 != -1) {
                     var17 = true;
                  } else {
                     var17 = false;
                  }

                  boolean var18;
                  if (var44 == var2.horizontalDimension && var10 == var2.verticalDimension) {
                     var18 = false;
                  } else {
                     var18 = true;
                  }

                  var2.measuredNeedsSolverPass = var18;
                  if (var46.needsBaseline) {
                     var17 = true;
                  }

                  if (var17 && var35 != -1 && var1.getBaselineDistance() != var35) {
                     var2.measuredNeedsSolverPass = true;
                  }

                  var2.measuredWidth = var44;
                  var2.measuredHeight = var10;
                  var2.measuredHasBaseline = var17;
                  var2.measuredBaseline = var35;
               }
            }
         }
      }
   }
}

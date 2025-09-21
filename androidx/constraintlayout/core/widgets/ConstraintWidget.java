package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidget {
   public static final int ANCHOR_BASELINE = 4;
   public static final int ANCHOR_BOTTOM = 3;
   public static final int ANCHOR_LEFT = 0;
   public static final int ANCHOR_RIGHT = 1;
   public static final int ANCHOR_TOP = 2;
   private static final boolean AUTOTAG_CENTER = false;
   public static final int BOTH = 2;
   public static final int CHAIN_PACKED = 2;
   public static final int CHAIN_SPREAD = 0;
   public static final int CHAIN_SPREAD_INSIDE = 1;
   public static float DEFAULT_BIAS;
   static final int DIMENSION_HORIZONTAL = 0;
   static final int DIMENSION_VERTICAL = 1;
   protected static final int DIRECT = 2;
   public static final int GONE = 8;
   public static final int HORIZONTAL = 0;
   public static final int INVISIBLE = 4;
   public static final int MATCH_CONSTRAINT_PERCENT = 2;
   public static final int MATCH_CONSTRAINT_RATIO = 3;
   public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
   public static final int MATCH_CONSTRAINT_SPREAD = 0;
   public static final int MATCH_CONSTRAINT_WRAP = 1;
   protected static final int SOLVER = 1;
   public static final int UNKNOWN = -1;
   private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
   public static final int VERTICAL = 1;
   public static final int VISIBLE = 0;
   private static final int WRAP = -2;
   public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
   public static final int WRAP_BEHAVIOR_INCLUDED = 0;
   public static final int WRAP_BEHAVIOR_SKIPPED = 3;
   public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
   private boolean OPTIMIZE_WRAP;
   private boolean OPTIMIZE_WRAP_ON_RESOLVED;
   public WidgetFrame frame;
   private boolean hasBaseline;
   public ChainRun horizontalChainRun;
   public int horizontalGroup;
   public HorizontalWidgetRun horizontalRun;
   private boolean horizontalSolvingPass;
   private boolean inPlaceholder;
   public boolean[] isTerminalWidget;
   protected ArrayList<ConstraintAnchor> mAnchors;
   public ConstraintAnchor mBaseline;
   int mBaselineDistance;
   public ConstraintAnchor mBottom;
   boolean mBottomHasCentered;
   public ConstraintAnchor mCenter;
   ConstraintAnchor mCenterX;
   ConstraintAnchor mCenterY;
   private float mCircleConstraintAngle;
   private Object mCompanionWidget;
   private int mContainerItemSkip;
   private String mDebugName;
   public float mDimensionRatio;
   protected int mDimensionRatioSide;
   int mDistToBottom;
   int mDistToLeft;
   int mDistToRight;
   int mDistToTop;
   boolean mGroupsToSolver;
   int mHeight;
   private int mHeightOverride;
   float mHorizontalBiasPercent;
   boolean mHorizontalChainFixedPosition;
   int mHorizontalChainStyle;
   ConstraintWidget mHorizontalNextWidget;
   public int mHorizontalResolution;
   boolean mHorizontalWrapVisited;
   private boolean mInVirtualLayout;
   public boolean mIsHeightWrapContent;
   private boolean[] mIsInBarrier;
   public boolean mIsWidthWrapContent;
   private int mLastHorizontalMeasureSpec;
   private int mLastVerticalMeasureSpec;
   public ConstraintAnchor mLeft;
   boolean mLeftHasCentered;
   public ConstraintAnchor[] mListAnchors;
   public ConstraintWidget.DimensionBehaviour[] mListDimensionBehaviors;
   protected ConstraintWidget[] mListNextMatchConstraintsWidget;
   public int mMatchConstraintDefaultHeight;
   public int mMatchConstraintDefaultWidth;
   public int mMatchConstraintMaxHeight;
   public int mMatchConstraintMaxWidth;
   public int mMatchConstraintMinHeight;
   public int mMatchConstraintMinWidth;
   public float mMatchConstraintPercentHeight;
   public float mMatchConstraintPercentWidth;
   private int[] mMaxDimension;
   private boolean mMeasureRequested;
   protected int mMinHeight;
   protected int mMinWidth;
   protected ConstraintWidget[] mNextChainWidget;
   protected int mOffsetX;
   protected int mOffsetY;
   public ConstraintWidget mParent;
   int mRelX;
   int mRelY;
   float mResolvedDimensionRatio;
   int mResolvedDimensionRatioSide;
   boolean mResolvedHasRatio;
   public int[] mResolvedMatchConstraintDefault;
   public ConstraintAnchor mRight;
   boolean mRightHasCentered;
   public ConstraintAnchor mTop;
   boolean mTopHasCentered;
   private String mType;
   float mVerticalBiasPercent;
   boolean mVerticalChainFixedPosition;
   int mVerticalChainStyle;
   ConstraintWidget mVerticalNextWidget;
   public int mVerticalResolution;
   boolean mVerticalWrapVisited;
   private int mVisibility;
   public float[] mWeight;
   int mWidth;
   private int mWidthOverride;
   private int mWrapBehaviorInParent;
   protected int mX;
   protected int mY;
   public boolean measured = false;
   private boolean resolvedHorizontal;
   private boolean resolvedVertical;
   public WidgetRun[] run = new WidgetRun[2];
   public String stringId;
   public ChainRun verticalChainRun;
   public int verticalGroup;
   public VerticalWidgetRun verticalRun;
   private boolean verticalSolvingPass;

   public ConstraintWidget() {
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{true, true};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.mWidthOverride = -1;
      this.mHeightOverride = -1;
      this.frame = new WidgetFrame(this);
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.horizontalSolvingPass = false;
      this.verticalSolvingPass = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mWrapBehaviorInParent = 0;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtualLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var2 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var2;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var2};
      this.mAnchors = new ArrayList<>();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{
         ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED
      };
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var1 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var1;
      this.mVerticalBiasPercent = var1;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.addAnchors();
   }

   public ConstraintWidget(int var1, int var2) {
      this(0, 0, var1, var2);
   }

   public ConstraintWidget(int var1, int var2, int var3, int var4) {
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{true, true};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.mWidthOverride = -1;
      this.mHeightOverride = -1;
      this.frame = new WidgetFrame(this);
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.horizontalSolvingPass = false;
      this.verticalSolvingPass = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mWrapBehaviorInParent = 0;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtualLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var6 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var6;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var6};
      this.mAnchors = new ArrayList<>();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{
         ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED
      };
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var5 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var5;
      this.mVerticalBiasPercent = var5;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.mX = var1;
      this.mY = var2;
      this.mWidth = var3;
      this.mHeight = var4;
      this.addAnchors();
   }

   public ConstraintWidget(String var1) {
      this.horizontalRun = null;
      this.verticalRun = null;
      this.isTerminalWidget = new boolean[]{true, true};
      this.mResolvedHasRatio = false;
      this.mMeasureRequested = true;
      this.OPTIMIZE_WRAP = false;
      this.OPTIMIZE_WRAP_ON_RESOLVED = true;
      this.mWidthOverride = -1;
      this.mHeightOverride = -1;
      this.frame = new WidgetFrame(this);
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.horizontalSolvingPass = false;
      this.verticalSolvingPass = false;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      this.mWrapBehaviorInParent = 0;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mResolvedMatchConstraintDefault = new int[2];
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMaxWidth = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintMinHeight = 0;
      this.mMatchConstraintMaxHeight = 0;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
      this.mCircleConstraintAngle = 0.0F;
      this.hasBaseline = false;
      this.mInVirtualLayout = false;
      this.mLastHorizontalMeasureSpec = 0;
      this.mLastVerticalMeasureSpec = 0;
      this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
      this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
      this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
      this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
      this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
      this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
      this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
      ConstraintAnchor var3 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
      this.mCenter = var3;
      this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, var3};
      this.mAnchors = new ArrayList<>();
      this.mIsInBarrier = new boolean[2];
      this.mListDimensionBehaviors = new ConstraintWidget.DimensionBehaviour[]{
         ConstraintWidget.DimensionBehaviour.FIXED, ConstraintWidget.DimensionBehaviour.FIXED
      };
      this.mParent = null;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mRelX = 0;
      this.mRelY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      float var2 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var2;
      this.mVerticalBiasPercent = var2;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mDebugName = null;
      this.mType = null;
      this.mGroupsToSolver = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mWeight = new float[]{-1.0F, -1.0F};
      this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
      this.mNextChainWidget = new ConstraintWidget[]{null, null};
      this.mHorizontalNextWidget = null;
      this.mVerticalNextWidget = null;
      this.horizontalGroup = -1;
      this.verticalGroup = -1;
      this.addAnchors();
      this.setDebugName(var1);
   }

   public ConstraintWidget(String var1, int var2, int var3) {
      this(var2, var3);
      this.setDebugName(var1);
   }

   public ConstraintWidget(String var1, int var2, int var3, int var4, int var5) {
      this(var2, var3, var4, var5);
      this.setDebugName(var1);
   }

   private void addAnchors() {
      this.mAnchors.add(this.mLeft);
      this.mAnchors.add(this.mTop);
      this.mAnchors.add(this.mRight);
      this.mAnchors.add(this.mBottom);
      this.mAnchors.add(this.mCenterX);
      this.mAnchors.add(this.mCenterY);
      this.mAnchors.add(this.mCenter);
      this.mAnchors.add(this.mBaseline);
   }

   private void applyConstraints(
      LinearSystem var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      SolverVariable var6,
      SolverVariable var7,
      ConstraintWidget.DimensionBehaviour var8,
      boolean var9,
      ConstraintAnchor var10,
      ConstraintAnchor var11,
      int var12,
      int var13,
      int var14,
      int var15,
      float var16,
      boolean var17,
      boolean var18,
      boolean var19,
      boolean var20,
      boolean var21,
      int var22,
      int var23,
      int var24,
      int var25,
      float var26,
      boolean var27
   ) {
      SolverVariable var39 = var1.createObjectVariable(var10);
      SolverVariable var36 = var1.createObjectVariable(var11);
      SolverVariable var40 = var1.createObjectVariable(var10.getTarget());
      SolverVariable var38 = var1.createObjectVariable(var11.getTarget());
      if (LinearSystem.getMetrics() != null) {
         Metrics var37 = LinearSystem.getMetrics();
         var37.nonresolvedWidgets++;
      }

      byte var32 = var10.isConnected();
      boolean var34 = var11.isConnected();
      boolean var35 = this.mCenter.isConnected();
      int var28;
      if (var34) {
         var28 = var32 + 1;
      } else {
         var28 = var32;
      }

      int var31 = var28;
      if (var35) {
         var31 = var28 + 1;
      }

      int var30;
      if (var17) {
         var30 = 3;
      } else {
         var30 = var22;
      }

      var22 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour[var8.ordinal()];
      boolean var87;
      if (var22 != 1 && var22 != 2 && var22 != 3 && var22 == 4 && var30 != 4) {
         var87 = 1;
      } else {
         var87 = 0;
      }

      var22 = this.mWidthOverride;
      if (var22 != -1 && var2) {
         this.mWidthOverride = -1;
         var87 = 0;
      } else {
         var22 = var13;
      }

      int var33 = this.mHeightOverride;
      int var29 = var22;
      int var63 = var87;
      if (var33 != -1) {
         var29 = var22;
         var63 = var87;
         if (!var2) {
            this.mHeightOverride = -1;
            var29 = var33;
            var63 = 0;
         }
      }

      var22 = var29;
      if (this.mVisibility == 8) {
         var22 = 0;
         var63 = 0;
      }

      if (var27) {
         if (var32 == 0 && !var34 && !var35) {
            var1.addEquality(var39, var12);
         } else if (var32 != 0 && !var34) {
            var1.addEquality(var39, var40, var10.getMargin(), 8);
         }
      }

      label636: {
         boolean var51;
         if (!var63) {
            if (var9) {
               var1.addEquality(var36, var39, 0, 3);
               if (var14 > 0) {
                  var1.addGreaterThan(var36, var39, var14, 8);
               }

               if (var15 < Integer.MAX_VALUE) {
                  var1.addLowerThan(var36, var39, var15, 8);
               }
            } else {
               var1.addEquality(var36, var39, var22, 8);
            }

            var51 = var63;
         } else {
            if (var31 == 2 || var17 || var30 != 1 && var30 != 0) {
               if (var24 == -2) {
                  var51 = var22;
               } else {
                  var51 = var24;
               }

               if (var25 == -2) {
                  var15 = var22;
               } else {
                  var15 = var25;
               }

               var24 = var22;
               if (var22 > 0) {
                  var24 = var22;
                  if (var30 != 1) {
                     var24 = 0;
                  }
               }

               var22 = var24;
               if (var51 > 0) {
                  var1.addGreaterThan(var36, var39, var51, 8);
                  var22 = Math.max(var24, var51);
               }

               if (var15 > 0) {
                  boolean var85;
                  if (var3 && var30 == 1) {
                     var85 = false;
                  } else {
                     var85 = true;
                  }

                  if (var85) {
                     var1.addLowerThan(var36, var39, var15, 8);
                  }

                  var22 = Math.min(var22, var15);
               }

               if (var30 == 1) {
                  if (var3) {
                     var1.addEquality(var36, var39, var22, 8);
                  } else if (var19) {
                     var1.addEquality(var36, var39, var22, 5);
                     var1.addLowerThan(var36, var39, var22, 8);
                  } else {
                     var1.addEquality(var36, var39, var22, 5);
                     var1.addLowerThan(var36, var39, var22, 8);
                  }

                  var24 = var51;
                  var86 = (boolean)var63;
               } else if (var30 == 2) {
                  SolverVariable var48;
                  SolverVariable var94;
                  if (var10.getType() != ConstraintAnchor.Type.TOP && var10.getType() != ConstraintAnchor.Type.BOTTOM) {
                     var48 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                     var94 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                  } else {
                     var48 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.TOP));
                     var94 = var1.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                  }

                  ArrayRow var41 = var1.createRow();
                  var1.addConstraint(var41.createRowDimensionRatio(var36, var39, var94, var48, var26));
                  if (var3) {
                     var63 = 0;
                  }

                  var24 = var51;
                  var86 = (boolean)var63;
               } else {
                  var5 = true;
                  var86 = (boolean)var63;
                  var24 = var51;
               }
               break label636;
            }

            var63 = Math.max(var24, var22);
            var51 = var63;
            if (var25 > 0) {
               var51 = Math.min(var25, var63);
            }

            var1.addEquality(var36, var39, var51, 8);
            var51 = 0;
         }

         var15 = var25;
         var86 = (boolean)var51;
      }

      if (var27 && !var19) {
         label644: {
            if (var32 != 0 || var34 || var35) {
               if (var32 != 0 && !var34) {
                  ConstraintWidget var46 = var10.mTarget.mOwner;
                  if (var3 && var46 instanceof Barrier) {
                     var62 = 8;
                  } else {
                     var62 = 5;
                  }
                  break label644;
               }

               if (var32 == 0 && var34) {
                  var1.addEquality(var36, var38, -var11.getMargin(), 8);
                  label510:
                  if (var3) {
                     if (this.OPTIMIZE_WRAP && var39.isFinalValue) {
                        ConstraintWidget var49 = this.mParent;
                        if (var49 != null) {
                           ConstraintWidgetContainer var45 = (ConstraintWidgetContainer)var49;
                           if (var2) {
                              var45.addHorizontalWrapMinVariable(var10);
                           } else {
                              var45.addVerticalWrapMinVariable(var10);
                           }
                           break label510;
                        }
                     }

                     var1.addGreaterThan(var39, var6, 0, 5);
                  }
               } else if (var32 != 0 && var34) {
                  ConstraintWidget var42;
                  ConstraintWidget var95;
                  ConstraintWidget var96;
                  label500: {
                     label499: {
                        label498: {
                           label497: {
                              label496: {
                                 var95 = var10.mTarget.mOwner;
                                 var96 = var11.mTarget.mOwner;
                                 var42 = this.getParent();
                                 if (var86) {
                                    if (var30 == 0) {
                                       boolean var66;
                                       boolean var72;
                                       byte var83;
                                       if (var15 == 0 && var24 == 0) {
                                          if (var40.isFinalValue && var38.isFinalValue) {
                                             var1.addEquality(var39, var40, var10.getMargin(), 8);
                                             var1.addEquality(var36, var38, -var11.getMargin(), 8);
                                             return;
                                          }

                                          var54 = 8;
                                          var83 = 8;
                                          var66 = false;
                                          var72 = true;
                                          var80 = false;
                                       } else {
                                          var54 = 5;
                                          var83 = 5;
                                          var66 = true;
                                          var72 = false;
                                          var80 = true;
                                       }

                                       if (!(var95 instanceof Barrier) && !(var96 instanceof Barrier)) {
                                          var82 = var72;
                                          var87 = var66;
                                          var65 = var83;
                                          break label499;
                                       }

                                       var82 = var72;
                                       var71 = 6;
                                       var87 = var66;
                                       var65 = 4;
                                       break label500;
                                    }

                                    if (var30 != 2) {
                                       if (var30 != 1) {
                                          if (var30 == 3) {
                                             label481: {
                                                byte var81;
                                                if (this.mResolvedDimensionRatioSide == -1) {
                                                   byte var55;
                                                   if (var20) {
                                                      if (var3) {
                                                         var55 = 5;
                                                      } else {
                                                         var55 = 4;
                                                      }
                                                   } else {
                                                      var55 = 8;
                                                   }

                                                   var81 = 8;
                                                   var71 = var55;
                                                } else {
                                                   if (var17) {
                                                      boolean var56;
                                                      if (var23 != 2 && var23 != 1) {
                                                         var56 = false;
                                                      } else {
                                                         var56 = true;
                                                      }

                                                      if (!var56) {
                                                         var54 = 8;
                                                         var65 = 5;
                                                      } else {
                                                         var54 = 5;
                                                         var65 = 4;
                                                      }

                                                      var87 = (boolean)1;
                                                      var80 = true;
                                                      var82 = true;
                                                      break label499;
                                                   }

                                                   if (var15 <= 0) {
                                                      if (var15 == 0 && var24 == 0) {
                                                         if (!var20) {
                                                            var71 = 6;
                                                            var54 = 5;
                                                            var65 = 8;
                                                            break label481;
                                                         }

                                                         if (var95 != var42 && var96 != var42) {
                                                            var54 = 4;
                                                         } else {
                                                            var54 = 5;
                                                         }
                                                      } else {
                                                         var54 = 5;
                                                      }

                                                      var71 = 6;
                                                      var65 = 4;
                                                      break label481;
                                                   }

                                                   var71 = 6;
                                                   var81 = 5;
                                                }

                                                var65 = 5;
                                                var54 = var81;
                                             }

                                             var87 = (boolean)1;
                                             var80 = true;
                                             var82 = true;
                                             break label500;
                                          }

                                          var54 = 5;
                                          var65 = 4;
                                          var87 = (boolean)0;
                                          var80 = false;
                                          break label498;
                                       }

                                       var54 = 8;
                                       break label496;
                                    }

                                    if (!(var95 instanceof Barrier) && !(var96 instanceof Barrier)) {
                                       var54 = 5;
                                       var65 = 5;
                                       break label497;
                                    }
                                 } else if (var40.isFinalValue && var38.isFinalValue) {
                                    var1.addCentering(var39, var40, var10.getMargin(), var16, var38, var36, var11.getMargin(), 8);
                                    if (var3 && var5) {
                                       if (var11.mTarget != null) {
                                          var12 = var11.getMargin();
                                       } else {
                                          var12 = 0;
                                       }

                                       if (var38 != var7) {
                                          var1.addGreaterThan(var7, var36, var12, 5);
                                       }
                                    }

                                    return;
                                 }

                                 var54 = 5;
                              }

                              var65 = 4;
                           }

                           var87 = (boolean)1;
                           var80 = true;
                        }

                        var71 = 6;
                        var82 = false;
                        break label500;
                     }

                     var71 = 6;
                  }

                  boolean var92;
                  if (var80 && var40 == var38 && var95 != var42) {
                     var80 = false;
                     var92 = false;
                  } else {
                     var92 = true;
                  }

                  if (var87) {
                     boolean var57;
                     byte var74;
                     if (!var86 && !var18 && !var20 && var40 == var6 && var38 == var7) {
                        var3 = false;
                        var74 = 8;
                        var87 = 8;
                        var57 = false;
                     } else {
                        var57 = var92;
                        var87 = var71;
                        var74 = var54;
                     }

                     var1.addCentering(var39, var40, var10.getMargin(), var16, var38, var36, var11.getMargin(), var87);
                     var92 = var57;
                     var54 = var74;
                  }

                  if (this.mVisibility == 8 && !var11.hasDependents()) {
                     return;
                  }

                  byte var75;
                  if (!var80) {
                     var75 = var54;
                  } else {
                     var75 = var54;
                     if (var3) {
                        var75 = var54;
                        if (var40 != var38) {
                           var75 = var54;
                           label422:
                           if (!var86) {
                              if (!(var95 instanceof Barrier)) {
                                 var75 = var54;
                                 if (!(var96 instanceof Barrier)) {
                                    break label422;
                                 }
                              }

                              var75 = 6;
                           }
                        }
                     }

                     var1.addGreaterThan(var39, var40, var10.getMargin(), var75);
                     var1.addLowerThan(var36, var38, -var11.getMargin(), var75);
                  }

                  byte var58;
                  if (var3 && var21 && !(var95 instanceof Barrier) && !(var96 instanceof Barrier) && var96 != var42) {
                     var75 = 6;
                     var58 = 6;
                     var92 = true;
                  } else {
                     var58 = var65;
                  }

                  if (var92) {
                     var63 = var58;
                     label404:
                     if (var82) {
                        if (var20) {
                           var63 = var58;
                           if (!var4) {
                              break label404;
                           }
                        }

                        byte var68;
                        if (var95 != var42 && var96 != var42) {
                           var68 = (byte)var58;
                        } else {
                           var68 = 6;
                        }

                        if (var95 instanceof Guideline || var96 instanceof Guideline) {
                           var68 = 5;
                        }

                        if (var95 instanceof Barrier || var96 instanceof Barrier) {
                           var68 = 5;
                        }

                        if (var20) {
                           var68 = 5;
                        }

                        var63 = Math.max(var68, var58);
                     }

                     var58 = var63;
                     if (var3) {
                        var58 = Math.min(var75, var63);
                        if (var17 && !var20 && (var95 == var42 || var96 == var42)) {
                           var58 = 4;
                        }
                     }

                     var1.addEquality(var39, var40, var10.getMargin(), var58);
                     var1.addEquality(var36, var38, -var11.getMargin(), var58);
                  }

                  if (var3) {
                     if (var6 == var40) {
                        var58 = var10.getMargin();
                     } else {
                        var58 = 0;
                     }

                     if (var40 != var6) {
                        var1.addGreaterThan(var39, var6, var58, 5);
                     }
                  }

                  if (var3 && var86 && var14 == 0 && var24 == 0) {
                     if (var86 && var30 == 3) {
                        var1.addGreaterThan(var36, var39, 0, 8);
                     } else {
                        var1.addGreaterThan(var36, var39, 0, 5);
                     }
                  }
               }
            }

            var62 = 5;
         }

         if (var3 && var5) {
            if (var11.mTarget != null) {
               var63 = var11.getMargin();
            } else {
               var63 = 0;
            }

            if (var38 != var7) {
               if (this.OPTIMIZE_WRAP && var36.isFinalValue) {
                  ConstraintWidget var47 = this.mParent;
                  if (var47 != null) {
                     ConstraintWidgetContainer var43 = (ConstraintWidgetContainer)var47;
                     if (var2) {
                        var43.addHorizontalWrapMaxVariable(var11);
                     } else {
                        var43.addVerticalWrapMaxVariable(var11);
                     }

                     return;
                  }
               }

               var1.addGreaterThan(var7, var36, var63, var62);
            }
         }
      } else {
         if (var31 < 2 && var3 && var5) {
            var1.addGreaterThan(var39, var6, 0, 8);
            boolean var53;
            if (!var2 && this.mBaseline.mTarget != null) {
               var53 = false;
            } else {
               var53 = true;
            }

            if (!var2 && this.mBaseline.mTarget != null) {
               ConstraintWidget var44 = this.mBaseline.mTarget.mOwner;
               if (var44.mDimensionRatio != 0.0F
                  && var44.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && var44.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var53 = true;
               } else {
                  var53 = false;
               }
            }

            if (var53) {
               var1.addGreaterThan(var7, var36, 0, 8);
            }
         }
      }
   }

   private void getSceneString(StringBuilder var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8, float var9, float var10) {
      var1.append(var2);
      var1.append(" :  {\n");
      this.serializeAttribute(var1, "      size", var3, 0);
      this.serializeAttribute(var1, "      min", var4, 0);
      this.serializeAttribute(var1, "      max", var5, Integer.MAX_VALUE);
      this.serializeAttribute(var1, "      matchMin", var7, 0);
      this.serializeAttribute(var1, "      matchDef", var8, 0);
      this.serializeAttribute(var1, "      matchPercent", var9, 1.0F);
      var1.append("    },\n");
   }

   private void getSceneString(StringBuilder var1, String var2, ConstraintAnchor var3) {
      if (var3.mTarget != null) {
         var1.append("    ");
         var1.append(var2);
         var1.append(" : [ '");
         var1.append(var3.mTarget);
         var1.append("'");
         if (var3.mGoneMargin != Integer.MIN_VALUE || var3.mMargin != 0) {
            var1.append(",");
            var1.append(var3.mMargin);
            if (var3.mGoneMargin != Integer.MIN_VALUE) {
               var1.append(",");
               var1.append(var3.mGoneMargin);
               var1.append(",");
            }
         }

         var1.append(" ] ,\n");
      }
   }

   private boolean isChainHead(int var1) {
      var1 *= 2;
      ConstraintAnchor var3 = this.mListAnchors[var1].mTarget;
      boolean var2 = true;
      if (var3 != null) {
         ConstraintAnchor var4 = this.mListAnchors[var1].mTarget.mTarget;
         ConstraintAnchor[] var7 = this.mListAnchors;
         if (var4 != var7[var1]) {
            var1++;
            if (var7[var1].mTarget != null && this.mListAnchors[var1].mTarget.mTarget == this.mListAnchors[var1]) {
               return var2;
            }
         }
      }

      return false;
   }

   private void serializeAnchor(StringBuilder var1, String var2, ConstraintAnchor var3) {
      if (var3.mTarget != null) {
         var1.append(var2);
         var1.append(" : [ '");
         var1.append(var3.mTarget);
         var1.append("',");
         var1.append(var3.mMargin);
         var1.append(",");
         var1.append(var3.mGoneMargin);
         var1.append(",");
         var1.append(" ] ,\n");
      }
   }

   private void serializeAttribute(StringBuilder var1, String var2, float var3, float var4) {
      if (var3 != var4) {
         var1.append(var2);
         var1.append(" :   ");
         var1.append(var3);
         var1.append(",\n");
      }
   }

   private void serializeAttribute(StringBuilder var1, String var2, int var3, int var4) {
      if (var3 != var4) {
         var1.append(var2);
         var1.append(" :   ");
         var1.append(var3);
         var1.append(",\n");
      }
   }

   private void serializeCircle(StringBuilder var1, ConstraintAnchor var2, float var3) {
      if (var2.mTarget != null) {
         var1.append("circle : [ '");
         var1.append(var2.mTarget);
         var1.append("',");
         var1.append(var2.mMargin);
         var1.append(",");
         var1.append(var3);
         var1.append(",");
         var1.append(" ] ,\n");
      }
   }

   private void serializeDimensionRatio(StringBuilder var1, String var2, float var3, int var4) {
      if (var3 != 0.0F) {
         var1.append(var2);
         var1.append(" :  [");
         var1.append(var3);
         var1.append(",");
         var1.append(var4);
         var1.append("");
         var1.append("],\n");
      }
   }

   private void serializeSize(StringBuilder var1, String var2, int var3, int var4, int var5, int var6, int var7, int var8, float var9, float var10) {
      var1.append(var2);
      var1.append(" :  {\n");
      this.serializeAttribute(var1, "size", var3, Integer.MIN_VALUE);
      this.serializeAttribute(var1, "min", var4, 0);
      this.serializeAttribute(var1, "max", var5, Integer.MAX_VALUE);
      this.serializeAttribute(var1, "matchMin", var7, 0);
      this.serializeAttribute(var1, "matchDef", var8, 0);
      this.serializeAttribute(var1, "matchPercent", var8, 1);
      var1.append("},\n");
   }

   public void addChildrenToSolverByDependency(ConstraintWidgetContainer var1, LinearSystem var2, HashSet<ConstraintWidget> var3, int var4, boolean var5) {
      if (var5) {
         if (!var3.contains(this)) {
            return;
         }

         Optimizer.checkMatchParent(var1, var2, this);
         var3.remove(this);
         this.addToSolver(var2, var1.optimizeFor(64));
      }

      if (var4 == 0) {
         HashSet var6 = this.mLeft.getDependents();
         if (var6 != null) {
            Iterator var10 = var6.iterator();

            while (var10.hasNext()) {
               ((ConstraintAnchor)var10.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var6 = this.mRight.getDependents();
         if (var6 != null) {
            Iterator var12 = var6.iterator();

            while (var12.hasNext()) {
               ((ConstraintAnchor)var12.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }
      } else {
         HashSet var13 = this.mTop.getDependents();
         if (var13 != null) {
            Iterator var14 = var13.iterator();

            while (var14.hasNext()) {
               ((ConstraintAnchor)var14.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var13 = this.mBottom.getDependents();
         if (var13 != null) {
            Iterator var16 = var13.iterator();

            while (var16.hasNext()) {
               ((ConstraintAnchor)var16.next()).mOwner.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
            }
         }

         var13 = this.mBaseline.getDependents();
         if (var13 != null) {
            Iterator var7 = var13.iterator();

            while (var7.hasNext()) {
               ConstraintWidget var18 = ((ConstraintAnchor)var7.next()).mOwner;

               try {
                  var18.addChildrenToSolverByDependency(var1, var2, var3, var4, true);
               } finally {
                  ;
               }
            }
         }
      }
   }

   boolean addFirst() {
      boolean var1;
      if (!(this instanceof VirtualLayout) && !(this instanceof Guideline)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void addToSolver(LinearSystem var1, boolean var2) {
      boolean var13;
      SolverVariable var26;
      SolverVariable var27;
      SolverVariable var28;
      SolverVariable var29;
      SolverVariable var30;
      boolean var67;
      label432: {
         label431: {
            var26 = var1.createObjectVariable(this.mLeft);
            var27 = var1.createObjectVariable(this.mRight);
            var28 = var1.createObjectVariable(this.mTop);
            var29 = var1.createObjectVariable(this.mBottom);
            var30 = var1.createObjectVariable(this.mBaseline);
            ConstraintWidget var24 = this.mParent;
            if (var24 != null) {
               boolean var11;
               if (var24 != null && var24.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var11 = true;
               } else {
                  var11 = false;
               }

               var24 = this.mParent;
               if (var24 != null && var24.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var67 = true;
               } else {
                  var67 = false;
               }

               int var4 = this.mWrapBehaviorInParent;
               if (var4 == 1) {
                  var67 = var11;
                  break label431;
               }

               if (var4 == 2) {
                  var13 = var67;
                  var67 = false;
                  break label432;
               }

               if (var4 != 3) {
                  var13 = var67;
                  var67 = var11;
                  break label432;
               }
            }

            var67 = false;
         }

         var13 = false;
      }

      if (this.mVisibility == 8 && !this.hasDependencies()) {
         boolean[] var73 = this.mIsInBarrier;
         if (!var73[0] && !var73[1]) {
            return;
         }
      }

      boolean var63 = this.resolvedHorizontal;
      if (var63 || this.resolvedVertical) {
         if (var63) {
            var1.addEquality(var26, this.mX);
            var1.addEquality(var27, this.mX + this.mWidth);
            if (var67) {
               ConstraintWidget var74 = this.mParent;
               if (var74 != null) {
                  if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                     ConstraintWidgetContainer var75 = (ConstraintWidgetContainer)var74;
                     var75.addHorizontalWrapMinVariable(this.mLeft);
                     var75.addHorizontalWrapMaxVariable(this.mRight);
                  } else {
                     var1.addGreaterThan(var1.createObjectVariable(var74.mRight), var27, 0, 5);
                  }
               }
            }
         }

         if (this.resolvedVertical) {
            var1.addEquality(var28, this.mY);
            var1.addEquality(var29, this.mY + this.mHeight);
            if (this.mBaseline.hasDependents()) {
               var1.addEquality(var30, this.mY + this.mBaselineDistance);
            }

            if (var13) {
               ConstraintWidget var76 = this.mParent;
               if (var76 != null) {
                  if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                     ConstraintWidgetContainer var77 = (ConstraintWidgetContainer)var76;
                     var77.addVerticalWrapMinVariable(this.mTop);
                     var77.addVerticalWrapMaxVariable(this.mBottom);
                  } else {
                     var1.addGreaterThan(var1.createObjectVariable(var76.mBottom), var29, 0, 5);
                  }
               }
            }
         }

         if (this.resolvedHorizontal && this.resolvedVertical) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
            return;
         }
      }

      if (LinearSystem.sMetrics != null) {
         Metrics var78 = LinearSystem.sMetrics;
         var78.widgets++;
      }

      if (var2) {
         HorizontalWidgetRun var79 = this.horizontalRun;
         if (var79 != null
            && this.verticalRun != null
            && var79.start.resolved
            && this.horizontalRun.end.resolved
            && this.verticalRun.start.resolved
            && this.verticalRun.end.resolved) {
            if (LinearSystem.sMetrics != null) {
               Metrics var91 = LinearSystem.sMetrics;
               var91.graphSolved++;
            }

            var1.addEquality(var26, this.horizontalRun.start.value);
            var1.addEquality(var27, this.horizontalRun.end.value);
            var1.addEquality(var28, this.verticalRun.start.value);
            var1.addEquality(var29, this.verticalRun.end.value);
            var1.addEquality(var30, this.verticalRun.baseline.value);
            if (this.mParent != null) {
               if (var67 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                  var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var27, 0, 8);
               }

               if (var13 && this.isTerminalWidget[1] && !this.isInVerticalChain()) {
                  var1.addGreaterThan(var1.createObjectVariable(this.mParent.mBottom), var29, 0, 8);
               }
            }

            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
            return;
         }
      }

      if (LinearSystem.sMetrics != null) {
         Metrics var80 = LinearSystem.sMetrics;
         var80.linearSolved++;
      }

      boolean var14;
      boolean var15;
      if (this.mParent != null) {
         if (this.isChainHead(0)) {
            ((ConstraintWidgetContainer)this.mParent).addChain(this, 0);
            var63 = true;
         } else {
            var63 = this.isInHorizontalChain();
         }

         if (this.isChainHead(1)) {
            ((ConstraintWidgetContainer)this.mParent).addChain(this, 1);
            var14 = true;
         } else {
            var14 = this.isInVerticalChain();
         }

         if (!var63 && var67 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
            var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var27, 0, 1);
         }

         if (!var14 && var13 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
            var1.addGreaterThan(var1.createObjectVariable(this.mParent.mBottom), var29, 0, 1);
         }

         var15 = var63;
      } else {
         var14 = false;
         var15 = false;
      }

      int var5 = this.mWidth;
      int var6 = this.mMinWidth;
      int var38 = var5;
      if (var5 < var6) {
         var38 = var6;
      }

      int var7 = this.mHeight;
      var6 = this.mMinHeight;
      var5 = var7;
      if (var7 < var6) {
         var5 = var6;
      }

      if (this.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var63 = true;
      } else {
         var63 = false;
      }

      boolean var16;
      if (this.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var16 = true;
      } else {
         var16 = false;
      }

      this.mResolvedDimensionRatioSide = this.mDimensionRatioSide;
      float var3 = this.mDimensionRatio;
      this.mResolvedDimensionRatio = var3;
      var7 = this.mMatchConstraintDefaultWidth;
      int var8 = this.mMatchConstraintDefaultHeight;
      label395:
      if (var3 > 0.0F && this.mVisibility != 8) {
         var6 = var7;
         if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var6 = var7;
            if (var7 == 0) {
               var6 = 3;
            }
         }

         var7 = var8;
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var7 = var8;
            if (var8 == 0) {
               var7 = 3;
            }
         }

         label451: {
            if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
               && var6 == 3
               && var7 == 3) {
               this.setupDimensionRatio(var67, var13, var63, var16);
               var8 = var5;
            } else {
               if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var6 == 3) {
                  this.mResolvedDimensionRatioSide = 0;
                  int var9 = (int)(this.mResolvedDimensionRatio * (float)this.mHeight);
                  ConstraintWidget.DimensionBehaviour var81 = this.mListDimensionBehaviors[1];
                  ConstraintWidget.DimensionBehaviour var25 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                  var38 = var5;
                  if (var81 != var25) {
                     var63 = false;
                     var7 = 4;
                     var5 = var9;
                     var6 = var7;
                     break label395;
                  }

                  var5 = var9;
                  break label451;
               }

               var8 = var5;
               if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var8 = var5;
                  if (var7 == 3) {
                     this.mResolvedDimensionRatioSide = 1;
                     if (this.mDimensionRatioSide == -1) {
                        this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
                     }

                     var5 = (int)(this.mResolvedDimensionRatio * (float)this.mWidth);
                     var8 = var5;
                     if (this.mListDimensionBehaviors[0] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        var7 = var6;
                        var63 = false;
                        var6 = 4;
                        var5 = var38;
                        var38 = var5;
                        break label395;
                     }
                  }
               }
            }

            var5 = var38;
            var38 = var8;
         }

         var6 = var7;
         var63 = true;
         var7 = var6;
      } else {
         var6 = var8;
         var63 = false;
         var38 = var5;
         var5 = var38;
      }

      boolean var17;
      label368: {
         int[] var82 = this.mResolvedMatchConstraintDefault;
         var82[0] = var7;
         var82[1] = var6;
         this.mResolvedHasRatio = var63;
         if (var63) {
            var8 = this.mResolvedDimensionRatioSide;
            if (var8 == 0 || var8 == -1) {
               var17 = true;
               break label368;
            }
         }

         var17 = false;
      }

      label359: {
         if (var63) {
            var8 = this.mResolvedDimensionRatioSide;
            if (var8 == 1 || var8 == -1) {
               var16 = true;
               break label359;
            }
         }

         var16 = false;
      }

      boolean var18;
      if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this instanceof ConstraintWidgetContainer) {
         var18 = true;
      } else {
         var18 = false;
      }

      if (var18) {
         var5 = 0;
      }

      boolean var20;
      boolean var21;
      var20 = this.mCenter.isConnected() ^ true;
      boolean[] var83 = this.mIsInBarrier;
      boolean var22 = var83[0];
      var21 = var83[1];
      label345:
      if (this.mHorizontalResolution != 2 && !this.resolvedHorizontal) {
         if (var2) {
            HorizontalWidgetRun var84 = this.horizontalRun;
            if (var84 != null && var84.start.resolved && this.horizontalRun.end.resolved) {
               if (var2) {
                  var1.addEquality(var26, this.horizontalRun.start.value);
                  var1.addEquality(var27, this.horizontalRun.end.value);
                  if (this.mParent != null && var67 && this.isTerminalWidget[0] && !this.isInHorizontalChain()) {
                     var1.addGreaterThan(var1.createObjectVariable(this.mParent.mRight), var27, 0, 8);
                  }
               }
               break label345;
            }
         }

         ConstraintWidget var85 = this.mParent;
         SolverVariable var86;
         if (var85 != null) {
            var86 = var1.createObjectVariable(var85.mRight);
         } else {
            var86 = null;
         }

         ConstraintWidget var92 = this.mParent;
         SolverVariable var93;
         if (var92 != null) {
            var93 = var1.createObjectVariable(var92.mLeft);
         } else {
            var93 = null;
         }

         boolean var23 = this.isTerminalWidget[0];
         ConstraintWidget.DimensionBehaviour[] var31 = this.mListDimensionBehaviors;
         ConstraintWidget.DimensionBehaviour var32 = var31[0];
         ConstraintAnchor var33 = this.mLeft;
         ConstraintAnchor var34 = this.mRight;
         int var10 = this.mX;
         int var61 = this.mMinWidth;
         var8 = this.mMaxDimension[0];
         var3 = this.mHorizontalBiasPercent;
         boolean var19;
         if (var31[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var19 = true;
         } else {
            var19 = false;
         }

         this.applyConstraints(
            var1,
            true,
            var67,
            var13,
            var23,
            var93,
            var86,
            var32,
            var18,
            var33,
            var34,
            var10,
            var5,
            var61,
            var8,
            var3,
            var17,
            var19,
            var15,
            var14,
            var22,
            var7,
            var6,
            this.mMatchConstraintMinWidth,
            this.mMatchConstraintMaxWidth,
            this.mMatchConstraintPercentWidth,
            var20
         );
      }

      label336: {
         if (var2) {
            VerticalWidgetRun var87 = this.verticalRun;
            if (var87 != null && var87.start.resolved && this.verticalRun.end.resolved) {
               var5 = this.verticalRun.start.value;
               var1.addEquality(var28, var5);
               var5 = this.verticalRun.end.value;
               var1.addEquality(var29, var5);
               var1.addEquality(var30, this.verticalRun.baseline.value);
               ConstraintWidget var88 = this.mParent;
               if (var88 != null && !var14 && var13 && this.isTerminalWidget[1]) {
                  var1.addGreaterThan(var1.createObjectVariable(var88.mBottom), var29, 0, 8);
               }

               var43 = false;
               break label336;
            }
         }

         var43 = true;
      }

      if (this.mVerticalResolution == 2) {
         var43 = false;
      }

      if (var43 && !this.resolvedVertical) {
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this instanceof ConstraintWidgetContainer) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var38 = 0;
         }

         ConstraintWidget var89 = this.mParent;
         SolverVariable var90;
         if (var89 != null) {
            var90 = var1.createObjectVariable(var89.mBottom);
         } else {
            var90 = null;
         }

         ConstraintWidget var94 = this.mParent;
         SolverVariable var95;
         if (var94 != null) {
            var95 = var1.createObjectVariable(var94.mTop);
         } else {
            var95 = null;
         }

         label448: {
            if (this.mBaselineDistance > 0 || this.mVisibility == 8) {
               if (this.mBaseline.mTarget != null) {
                  var1.addEquality(var30, var28, this.getBaselineDistance(), 8);
                  var1.addEquality(var30, var1.createObjectVariable(this.mBaseline.mTarget), this.mBaseline.getMargin(), 8);
                  if (var13) {
                     var1.addGreaterThan(var90, var1.createObjectVariable(this.mBottom), 0, 5);
                  }

                  var17 = false;
                  break label448;
               }

               if (this.mVisibility == 8) {
                  var1.addEquality(var30, var28, this.mBaseline.getMargin(), 8);
               } else {
                  var1.addEquality(var30, var28, this.getBaselineDistance(), 8);
               }
            }

            var17 = var20;
         }

         boolean var71 = this.isTerminalWidget[1];
         ConstraintWidget.DimensionBehaviour[] var98 = this.mListDimensionBehaviors;
         ConstraintWidget.DimensionBehaviour var96 = var98[1];
         ConstraintAnchor var97 = this.mTop;
         ConstraintAnchor var99 = this.mBottom;
         var5 = this.mY;
         var8 = this.mMinHeight;
         int var62 = this.mMaxDimension[1];
         var3 = this.mVerticalBiasPercent;
         if (var98[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var18 = true;
         } else {
            var18 = false;
         }

         this.applyConstraints(
            var1,
            false,
            var13,
            var67,
            var71,
            var95,
            var90,
            var96,
            var2,
            var97,
            var99,
            var5,
            var38,
            var8,
            var62,
            var3,
            var16,
            var18,
            var14,
            var15,
            var21,
            var6,
            var7,
            this.mMatchConstraintMinHeight,
            this.mMatchConstraintMaxHeight,
            this.mMatchConstraintPercentHeight,
            var17
         );
      }

      if (var63) {
         if (this.mResolvedDimensionRatioSide == 1) {
            var1.addRatio(var29, var28, var27, var26, this.mResolvedDimensionRatio, 8);
         } else {
            var1.addRatio(var27, var26, var29, var28, this.mResolvedDimensionRatio, 8);
         }
      }

      if (this.mCenter.isConnected()) {
         var1.addCenterPoint(
            this, this.mCenter.getTarget().getOwner(), (float)Math.toRadians((double)(this.mCircleConstraintAngle + 90.0F)), this.mCenter.getMargin()
         );
      }

      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
   }

   public boolean allowedInBarrier() {
      boolean var1;
      if (this.mVisibility != 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void connect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3) {
      this.connect(var1, var2, var3, 0);
   }

   public void connect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3, int var4) {
      if (var1 == ConstraintAnchor.Type.CENTER) {
         if (var3 == ConstraintAnchor.Type.CENTER) {
            ConstraintAnchor var19 = this.getAnchor(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor var6 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
            ConstraintAnchor var7 = this.getAnchor(ConstraintAnchor.Type.TOP);
            ConstraintAnchor var10 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
            boolean var5 = true;
            boolean var27;
            if ((var19 == null || !var19.isConnected()) && (var6 == null || !var6.isConnected())) {
               this.connect(ConstraintAnchor.Type.LEFT, var2, ConstraintAnchor.Type.LEFT, 0);
               this.connect(ConstraintAnchor.Type.RIGHT, var2, ConstraintAnchor.Type.RIGHT, 0);
               var27 = true;
            } else {
               var27 = false;
            }

            if ((var7 == null || !var7.isConnected()) && (var10 == null || !var10.isConnected())) {
               this.connect(ConstraintAnchor.Type.TOP, var2, ConstraintAnchor.Type.TOP, 0);
               this.connect(ConstraintAnchor.Type.BOTTOM, var2, ConstraintAnchor.Type.BOTTOM, 0);
            } else {
               var5 = false;
            }

            if (var27 && var5) {
               this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER), 0);
            } else if (var27) {
               this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER_X), 0);
            } else if (var5) {
               this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var2.getAnchor(ConstraintAnchor.Type.CENTER_Y), 0);
            }
         } else if (var3 == ConstraintAnchor.Type.LEFT || var3 == ConstraintAnchor.Type.RIGHT) {
            this.connect(ConstraintAnchor.Type.LEFT, var2, var3, 0);
            var1 = ConstraintAnchor.Type.RIGHT;

            try {
               this.connect(var1, var2, var3, 0);
            } finally {
               ;
            }

            this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(var3), 0);
         } else if (var3 == ConstraintAnchor.Type.TOP || var3 == ConstraintAnchor.Type.BOTTOM) {
            this.connect(ConstraintAnchor.Type.TOP, var2, var3, 0);
            this.connect(ConstraintAnchor.Type.BOTTOM, var2, var3, 0);
            this.getAnchor(ConstraintAnchor.Type.CENTER).connect(var2.getAnchor(var3), 0);
         }
      } else if (var1 != ConstraintAnchor.Type.CENTER_X || var3 != ConstraintAnchor.Type.LEFT && var3 != ConstraintAnchor.Type.RIGHT) {
         if (var1 != ConstraintAnchor.Type.CENTER_Y || var3 != ConstraintAnchor.Type.TOP && var3 != ConstraintAnchor.Type.BOTTOM) {
            if (var1 == ConstraintAnchor.Type.CENTER_X && var3 == ConstraintAnchor.Type.CENTER_X) {
               this.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), 0);
               this.getAnchor(ConstraintAnchor.Type.RIGHT).connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var2.getAnchor(var3), 0);
            } else if (var1 == ConstraintAnchor.Type.CENTER_Y && var3 == ConstraintAnchor.Type.CENTER_Y) {
               this.getAnchor(ConstraintAnchor.Type.TOP).connect(var2.getAnchor(ConstraintAnchor.Type.TOP), 0);
               this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(var2.getAnchor(ConstraintAnchor.Type.BOTTOM), 0);
               this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var2.getAnchor(var3), 0);
            } else {
               ConstraintAnchor var28 = this.getAnchor(var1);
               ConstraintAnchor var18 = var2.getAnchor(var3);
               if (var28.isValidConnection(var18)) {
                  if (var1 == ConstraintAnchor.Type.BASELINE) {
                     ConstraintAnchor var16 = this.getAnchor(ConstraintAnchor.Type.TOP);
                     ConstraintAnchor var26 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
                     if (var16 != null) {
                        var16.reset();
                     }

                     if (var26 != null) {
                        var26.reset();
                     }
                  } else if (var1 != ConstraintAnchor.Type.TOP && var1 != ConstraintAnchor.Type.BOTTOM) {
                     if (var1 == ConstraintAnchor.Type.LEFT || var1 == ConstraintAnchor.Type.RIGHT) {
                        ConstraintAnchor var24 = this.getAnchor(ConstraintAnchor.Type.CENTER);
                        if (var24.getTarget() != var18) {
                           var24.reset();
                        }

                        ConstraintAnchor var25 = this.getAnchor(var1).getOpposite();
                        ConstraintAnchor var15 = this.getAnchor(ConstraintAnchor.Type.CENTER_X);
                        if (var15.isConnected()) {
                           var25.reset();
                           var15.reset();
                        }
                     }
                  } else {
                     ConstraintAnchor var21 = this.getAnchor(ConstraintAnchor.Type.BASELINE);
                     if (var21 != null) {
                        var21.reset();
                     }

                     ConstraintAnchor var22 = this.getAnchor(ConstraintAnchor.Type.CENTER);
                     if (var22.getTarget() != var18) {
                        var22.reset();
                     }

                     ConstraintAnchor var23 = this.getAnchor(var1).getOpposite();
                     ConstraintAnchor var14 = this.getAnchor(ConstraintAnchor.Type.CENTER_Y);
                     if (var14.isConnected()) {
                        var23.reset();
                        var14.reset();
                     }
                  }

                  var28.connect(var18, var4);
               }
            }
         } else {
            ConstraintAnchor var13 = var2.getAnchor(var3);
            this.getAnchor(ConstraintAnchor.Type.TOP).connect(var13, 0);
            this.getAnchor(ConstraintAnchor.Type.BOTTOM).connect(var13, 0);
            this.getAnchor(ConstraintAnchor.Type.CENTER_Y).connect(var13, 0);
         }
      } else {
         ConstraintAnchor var12 = this.getAnchor(ConstraintAnchor.Type.LEFT);
         ConstraintAnchor var17 = var2.getAnchor(var3);
         ConstraintAnchor var20 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
         var12.connect(var17, 0);
         var20.connect(var17, 0);
         this.getAnchor(ConstraintAnchor.Type.CENTER_X).connect(var17, 0);
      }
   }

   public void connect(ConstraintAnchor var1, ConstraintAnchor var2, int var3) {
      if (var1.getOwner() == this) {
         this.connect(var1.getType(), var2.getOwner(), var2.getType(), var3);
      }
   }

   public void connectCircularConstraint(ConstraintWidget var1, float var2, int var3) {
      this.immediateConnect(ConstraintAnchor.Type.CENTER, var1, ConstraintAnchor.Type.CENTER, var3, 0);
      this.mCircleConstraintAngle = var2;
   }

   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      this.mHorizontalResolution = var1.mHorizontalResolution;
      this.mVerticalResolution = var1.mVerticalResolution;
      this.mMatchConstraintDefaultWidth = var1.mMatchConstraintDefaultWidth;
      this.mMatchConstraintDefaultHeight = var1.mMatchConstraintDefaultHeight;
      int[] var3 = this.mResolvedMatchConstraintDefault;
      int[] var4 = var1.mResolvedMatchConstraintDefault;
      var3[0] = var4[0];
      var3[1] = var4[1];
      this.mMatchConstraintMinWidth = var1.mMatchConstraintMinWidth;
      this.mMatchConstraintMaxWidth = var1.mMatchConstraintMaxWidth;
      this.mMatchConstraintMinHeight = var1.mMatchConstraintMinHeight;
      this.mMatchConstraintMaxHeight = var1.mMatchConstraintMaxHeight;
      this.mMatchConstraintPercentHeight = var1.mMatchConstraintPercentHeight;
      this.mIsWidthWrapContent = var1.mIsWidthWrapContent;
      this.mIsHeightWrapContent = var1.mIsHeightWrapContent;
      this.mResolvedDimensionRatioSide = var1.mResolvedDimensionRatioSide;
      this.mResolvedDimensionRatio = var1.mResolvedDimensionRatio;
      var3 = var1.mMaxDimension;
      this.mMaxDimension = Arrays.copyOf(var3, var3.length);
      this.mCircleConstraintAngle = var1.mCircleConstraintAngle;
      this.hasBaseline = var1.hasBaseline;
      this.inPlaceholder = var1.inPlaceholder;
      this.mLeft.reset();
      this.mTop.reset();
      this.mRight.reset();
      this.mBottom.reset();
      this.mBaseline.reset();
      this.mCenterX.reset();
      this.mCenterY.reset();
      this.mCenter.reset();
      this.mListDimensionBehaviors = Arrays.copyOf(this.mListDimensionBehaviors, 2);
      ConstraintWidget var9 = this.mParent;
      var4 = null;
      ConstraintWidget var10;
      if (var9 == null) {
         var10 = null;
      } else {
         var10 = (ConstraintWidget)var2.get(var1.mParent);
      }

      this.mParent = var10;
      this.mWidth = var1.mWidth;
      this.mHeight = var1.mHeight;
      this.mDimensionRatio = var1.mDimensionRatio;
      this.mDimensionRatioSide = var1.mDimensionRatioSide;
      this.mX = var1.mX;
      this.mY = var1.mY;
      this.mRelX = var1.mRelX;
      this.mRelY = var1.mRelY;
      this.mOffsetX = var1.mOffsetX;
      this.mOffsetY = var1.mOffsetY;
      this.mBaselineDistance = var1.mBaselineDistance;
      this.mMinWidth = var1.mMinWidth;
      this.mMinHeight = var1.mMinHeight;
      this.mHorizontalBiasPercent = var1.mHorizontalBiasPercent;
      this.mVerticalBiasPercent = var1.mVerticalBiasPercent;
      this.mCompanionWidget = var1.mCompanionWidget;
      this.mContainerItemSkip = var1.mContainerItemSkip;
      this.mVisibility = var1.mVisibility;
      this.mDebugName = var1.mDebugName;
      this.mType = var1.mType;
      this.mDistToTop = var1.mDistToTop;
      this.mDistToLeft = var1.mDistToLeft;
      this.mDistToRight = var1.mDistToRight;
      this.mDistToBottom = var1.mDistToBottom;
      this.mLeftHasCentered = var1.mLeftHasCentered;
      this.mRightHasCentered = var1.mRightHasCentered;
      this.mTopHasCentered = var1.mTopHasCentered;
      this.mBottomHasCentered = var1.mBottomHasCentered;
      this.mHorizontalWrapVisited = var1.mHorizontalWrapVisited;
      this.mVerticalWrapVisited = var1.mVerticalWrapVisited;
      this.mHorizontalChainStyle = var1.mHorizontalChainStyle;
      this.mVerticalChainStyle = var1.mVerticalChainStyle;
      this.mHorizontalChainFixedPosition = var1.mHorizontalChainFixedPosition;
      this.mVerticalChainFixedPosition = var1.mVerticalChainFixedPosition;
      float[] var11 = this.mWeight;
      float[] var5 = var1.mWeight;
      var11[0] = var5[0];
      var11[1] = var5[1];
      ConstraintWidget[] var12 = this.mListNextMatchConstraintsWidget;
      ConstraintWidget[] var17 = var1.mListNextMatchConstraintsWidget;
      var12[0] = var17[0];
      var12[1] = var17[1];
      ConstraintWidget[] var13 = this.mNextChainWidget;
      ConstraintWidget[] var18 = var1.mNextChainWidget;
      var13[0] = var18[0];
      var13[1] = var18[1];
      ConstraintWidget var14 = var1.mHorizontalNextWidget;
      ConstraintWidget var15;
      if (var14 == null) {
         var15 = null;
      } else {
         var15 = (ConstraintWidget)var2.get(var14);
      }

      this.mHorizontalNextWidget = var15;
      var1 = var1.mVerticalNextWidget;
      if (var1 == null) {
         var1 = var4;
      } else {
         var1 = (ConstraintWidget)var2.get(var1);
      }

      this.mVerticalNextWidget = var1;
   }

   public void createObjectVariables(LinearSystem var1) {
      var1.createObjectVariable(this.mLeft);
      var1.createObjectVariable(this.mTop);
      var1.createObjectVariable(this.mRight);
      var1.createObjectVariable(this.mBottom);
      if (this.mBaselineDistance > 0) {
         var1.createObjectVariable(this.mBaseline);
      }
   }

   public void ensureMeasureRequested() {
      this.mMeasureRequested = true;
   }

   public void ensureWidgetRuns() {
      if (this.horizontalRun == null) {
         this.horizontalRun = new HorizontalWidgetRun(this);
      }

      if (this.verticalRun == null) {
         this.verticalRun = new VerticalWidgetRun(this);
      }
   }

   public ConstraintAnchor getAnchor(ConstraintAnchor.Type var1) {
      switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[var1.ordinal()]) {
         case 1:
            return this.mLeft;
         case 2:
            return this.mTop;
         case 3:
            return this.mRight;
         case 4:
            return this.mBottom;
         case 5:
            return this.mBaseline;
         case 6:
            return this.mCenter;
         case 7:
            return this.mCenterX;
         case 8:
            return this.mCenterY;
         case 9:
            return null;
         default:
            throw new AssertionError(var1.name());
      }
   }

   public ArrayList<ConstraintAnchor> getAnchors() {
      return this.mAnchors;
   }

   public int getBaselineDistance() {
      return this.mBaselineDistance;
   }

   public float getBiasPercent(int var1) {
      if (var1 == 0) {
         return this.mHorizontalBiasPercent;
      } else {
         return var1 == 1 ? this.mVerticalBiasPercent : -1.0F;
      }
   }

   public int getBottom() {
      return this.getY() + this.mHeight;
   }

   public Object getCompanionWidget() {
      return this.mCompanionWidget;
   }

   public int getContainerItemSkip() {
      return this.mContainerItemSkip;
   }

   public String getDebugName() {
      return this.mDebugName;
   }

   public ConstraintWidget.DimensionBehaviour getDimensionBehaviour(int var1) {
      if (var1 == 0) {
         return this.getHorizontalDimensionBehaviour();
      } else {
         return var1 == 1 ? this.getVerticalDimensionBehaviour() : null;
      }
   }

   public float getDimensionRatio() {
      return this.mDimensionRatio;
   }

   public int getDimensionRatioSide() {
      return this.mDimensionRatioSide;
   }

   public boolean getHasBaseline() {
      return this.hasBaseline;
   }

   public int getHeight() {
      return this.mVisibility == 8 ? 0 : this.mHeight;
   }

   public float getHorizontalBiasPercent() {
      return this.mHorizontalBiasPercent;
   }

   public ConstraintWidget getHorizontalChainControlWidget() {
      boolean var1 = this.isInHorizontalChain();
      ConstraintWidget var2 = null;
      if (var1) {
         var2 = this;
         ConstraintWidget var3 = null;

         while (var3 == null && var2 != null) {
            ConstraintAnchor var4 = var2.getAnchor(ConstraintAnchor.Type.LEFT);
            if (var4 == null) {
               var4 = null;
            } else {
               var4 = var4.getTarget();
            }

            ConstraintWidget var7;
            if (var4 == null) {
               var7 = null;
            } else {
               var7 = var4.getOwner();
            }

            if (var7 == this.getParent()) {
               return var2;
            }

            ConstraintAnchor var5;
            if (var7 == null) {
               var5 = null;
            } else {
               var5 = var7.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            }

            if (var5 != null && var5.getOwner() != var2) {
               var3 = var2;
            } else {
               var2 = var7;
            }
         }

         var2 = var3;
      }

      return var2;
   }

   public int getHorizontalChainStyle() {
      return this.mHorizontalChainStyle;
   }

   public ConstraintWidget.DimensionBehaviour getHorizontalDimensionBehaviour() {
      return this.mListDimensionBehaviors[0];
   }

   public int getHorizontalMargin() {
      ConstraintAnchor var3 = this.mLeft;
      int var1 = 0;
      if (var3 != null) {
         var1 = 0 + var3.mMargin;
      }

      var3 = this.mRight;
      int var2 = var1;
      if (var3 != null) {
         var2 = var1 + var3.mMargin;
      }

      return var2;
   }

   public int getLastHorizontalMeasureSpec() {
      return this.mLastHorizontalMeasureSpec;
   }

   public int getLastVerticalMeasureSpec() {
      return this.mLastVerticalMeasureSpec;
   }

   public int getLeft() {
      return this.getX();
   }

   public int getLength(int var1) {
      if (var1 == 0) {
         return this.getWidth();
      } else {
         return var1 == 1 ? this.getHeight() : 0;
      }
   }

   public int getMaxHeight() {
      return this.mMaxDimension[1];
   }

   public int getMaxWidth() {
      return this.mMaxDimension[0];
   }

   public int getMinHeight() {
      return this.mMinHeight;
   }

   public int getMinWidth() {
      return this.mMinWidth;
   }

   public ConstraintWidget getNextChainMember(int var1) {
      if (var1 == 0) {
         if (this.mRight.mTarget != null) {
            ConstraintAnchor var3 = this.mRight.mTarget.mTarget;
            ConstraintAnchor var2 = this.mRight;
            if (var3 == var2) {
               return var2.mTarget.mOwner;
            }
         }
      } else if (var1 == 1 && this.mBottom.mTarget != null) {
         ConstraintAnchor var5 = this.mBottom.mTarget.mTarget;
         ConstraintAnchor var4 = this.mBottom;
         if (var5 == var4) {
            return var4.mTarget.mOwner;
         }
      }

      return null;
   }

   public int getOptimizerWrapHeight() {
      int var1 = this.mHeight;
      int var2 = var1;
      if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         if (this.mMatchConstraintDefaultHeight == 1) {
            var1 = Math.max(this.mMatchConstraintMinHeight, var1);
         } else {
            var1 = this.mMatchConstraintMinHeight;
            if (var1 > 0) {
               this.mHeight = var1;
            } else {
               var1 = 0;
            }
         }

         int var3 = this.mMatchConstraintMaxHeight;
         var2 = var1;
         if (var3 > 0) {
            var2 = var1;
            if (var3 < var1) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public int getOptimizerWrapWidth() {
      int var1 = this.mWidth;
      int var2 = var1;
      if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         if (this.mMatchConstraintDefaultWidth == 1) {
            var1 = Math.max(this.mMatchConstraintMinWidth, var1);
         } else {
            var1 = this.mMatchConstraintMinWidth;
            if (var1 > 0) {
               this.mWidth = var1;
            } else {
               var1 = 0;
            }
         }

         int var3 = this.mMatchConstraintMaxWidth;
         var2 = var1;
         if (var3 > 0) {
            var2 = var1;
            if (var3 < var1) {
               var2 = var3;
            }
         }
      }

      return var2;
   }

   public ConstraintWidget getParent() {
      return this.mParent;
   }

   public ConstraintWidget getPreviousChainMember(int var1) {
      if (var1 == 0) {
         if (this.mLeft.mTarget != null) {
            ConstraintAnchor var2 = this.mLeft.mTarget.mTarget;
            ConstraintAnchor var3 = this.mLeft;
            if (var2 == var3) {
               return var3.mTarget.mOwner;
            }
         }
      } else if (var1 == 1 && this.mTop.mTarget != null) {
         ConstraintAnchor var4 = this.mTop.mTarget.mTarget;
         ConstraintAnchor var5 = this.mTop;
         if (var4 == var5) {
            return var5.mTarget.mOwner;
         }
      }

      return null;
   }

   int getRelativePositioning(int var1) {
      if (var1 == 0) {
         return this.mRelX;
      } else {
         return var1 == 1 ? this.mRelY : 0;
      }
   }

   public int getRight() {
      return this.getX() + this.mWidth;
   }

   protected int getRootX() {
      return this.mX + this.mOffsetX;
   }

   protected int getRootY() {
      return this.mY + this.mOffsetY;
   }

   public WidgetRun getRun(int var1) {
      if (var1 == 0) {
         return this.horizontalRun;
      } else {
         return var1 == 1 ? this.verticalRun : null;
      }
   }

   public void getSceneString(StringBuilder var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("  ");
      var2.append(this.stringId);
      var2.append(":{\n");
      var1.append(var2.toString());
      var2 = new StringBuilder();
      var2.append("    actualWidth:");
      var2.append(this.mWidth);
      var1.append(var2.toString());
      var1.append("\n");
      var2 = new StringBuilder();
      var2.append("    actualHeight:");
      var2.append(this.mHeight);
      var1.append(var2.toString());
      var1.append("\n");
      var2 = new StringBuilder();
      var2.append("    actualLeft:");
      var2.append(this.mX);
      var1.append(var2.toString());
      var1.append("\n");
      var2 = new StringBuilder();
      var2.append("    actualTop:");
      var2.append(this.mY);
      var1.append(var2.toString());
      var1.append("\n");
      this.getSceneString(var1, "left", this.mLeft);
      this.getSceneString(var1, "top", this.mTop);
      this.getSceneString(var1, "right", this.mRight);
      this.getSceneString(var1, "bottom", this.mBottom);
      this.getSceneString(var1, "baseline", this.mBaseline);
      this.getSceneString(var1, "centerX", this.mCenterX);
      this.getSceneString(var1, "centerY", this.mCenterY);
      this.getSceneString(
         var1,
         "    width",
         this.mWidth,
         this.mMinWidth,
         this.mMaxDimension[0],
         this.mWidthOverride,
         this.mMatchConstraintMinWidth,
         this.mMatchConstraintDefaultWidth,
         this.mMatchConstraintPercentWidth,
         this.mWeight[0]
      );
      this.getSceneString(
         var1,
         "    height",
         this.mHeight,
         this.mMinHeight,
         this.mMaxDimension[1],
         this.mHeightOverride,
         this.mMatchConstraintMinHeight,
         this.mMatchConstraintDefaultHeight,
         this.mMatchConstraintPercentHeight,
         this.mWeight[1]
      );
      this.serializeDimensionRatio(var1, "    dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
      this.serializeAttribute(var1, "    horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
      this.serializeAttribute(var1, "    verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
      this.serializeAttribute(var1, "    horizontalChainStyle", this.mHorizontalChainStyle, 0);
      this.serializeAttribute(var1, "    verticalChainStyle", this.mVerticalChainStyle, 0);
      var1.append("  }");
   }

   public int getTop() {
      return this.getY();
   }

   public String getType() {
      return this.mType;
   }

   public float getVerticalBiasPercent() {
      return this.mVerticalBiasPercent;
   }

   public ConstraintWidget getVerticalChainControlWidget() {
      boolean var1 = this.isInVerticalChain();
      ConstraintWidget var2 = null;
      if (var1) {
         var2 = this;
         ConstraintWidget var3 = null;

         while (var3 == null && var2 != null) {
            ConstraintAnchor var4 = var2.getAnchor(ConstraintAnchor.Type.TOP);
            if (var4 == null) {
               var4 = null;
            } else {
               var4 = var4.getTarget();
            }

            ConstraintWidget var7;
            if (var4 == null) {
               var7 = null;
            } else {
               var7 = var4.getOwner();
            }

            if (var7 == this.getParent()) {
               return var2;
            }

            ConstraintAnchor var5;
            if (var7 == null) {
               var5 = null;
            } else {
               var5 = var7.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            }

            if (var5 != null && var5.getOwner() != var2) {
               var3 = var2;
            } else {
               var2 = var7;
            }
         }

         var2 = var3;
      }

      return var2;
   }

   public int getVerticalChainStyle() {
      return this.mVerticalChainStyle;
   }

   public ConstraintWidget.DimensionBehaviour getVerticalDimensionBehaviour() {
      return this.mListDimensionBehaviors[1];
   }

   public int getVerticalMargin() {
      ConstraintAnchor var3 = this.mLeft;
      int var1 = 0;
      if (var3 != null) {
         var1 = 0 + this.mTop.mMargin;
      }

      int var2 = var1;
      if (this.mRight != null) {
         var2 = var1 + this.mBottom.mMargin;
      }

      return var2;
   }

   public int getVisibility() {
      return this.mVisibility;
   }

   public int getWidth() {
      return this.mVisibility == 8 ? 0 : this.mWidth;
   }

   public int getWrapBehaviorInParent() {
      return this.mWrapBehaviorInParent;
   }

   public int getX() {
      ConstraintWidget var1 = this.mParent;
      return var1 != null && var1 instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer)var1).mPaddingLeft + this.mX : this.mX;
   }

   public int getY() {
      ConstraintWidget var1 = this.mParent;
      return var1 != null && var1 instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer)var1).mPaddingTop + this.mY : this.mY;
   }

   public boolean hasBaseline() {
      return this.hasBaseline;
   }

   public boolean hasDanglingDimension(int var1) {
      boolean var5 = true;
      boolean var4 = true;
      if (var1 == 0) {
         byte var7;
         if (this.mLeft.mTarget != null) {
            var7 = 1;
         } else {
            var7 = 0;
         }

         byte var8;
         if (this.mRight.mTarget != null) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         if (var7 + var8 >= 2) {
            var4 = false;
         }

         return var4;
      } else {
         byte var6;
         if (this.mTop.mTarget != null) {
            var6 = 1;
         } else {
            var6 = 0;
         }

         byte var2;
         if (this.mBottom.mTarget != null) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         byte var3;
         if (this.mBaseline.mTarget != null) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         if (var6 + var2 + var3 < 2) {
            var4 = var5;
         } else {
            var4 = false;
         }

         return var4;
      }
   }

   public boolean hasDependencies() {
      int var2 = this.mAnchors.size();

      for (int var1 = 0; var1 < var2; var1++) {
         if (this.mAnchors.get(var1).hasDependents()) {
            return true;
         }
      }

      return false;
   }

   public boolean hasDimensionOverride() {
      boolean var1;
      if (this.mWidthOverride == -1 && this.mHeightOverride == -1) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean hasResolvedTargets(int var1, int var2) {
      boolean var4 = true;
      boolean var3 = true;
      if (var1 == 0) {
         if (this.mLeft.mTarget != null && this.mLeft.mTarget.hasFinalValue() && this.mRight.mTarget != null && this.mRight.mTarget.hasFinalValue()) {
            if (this.mRight.mTarget.getFinalValue() - this.mRight.getMargin() - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin()) < var2) {
               var3 = false;
            }

            return var3;
         }
      } else if (this.mTop.mTarget != null && this.mTop.mTarget.hasFinalValue() && this.mBottom.mTarget != null && this.mBottom.mTarget.hasFinalValue()) {
         if (this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin() - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin()) >= var2) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }

      return false;
   }

   public void immediateConnect(ConstraintAnchor.Type var1, ConstraintWidget var2, ConstraintAnchor.Type var3, int var4, int var5) {
      this.getAnchor(var1).connect(var2.getAnchor(var3), var4, var5, true);
   }

   public boolean isHeightWrapContent() {
      return this.mIsHeightWrapContent;
   }

   public boolean isHorizontalSolvingPassDone() {
      return this.horizontalSolvingPass;
   }

   public boolean isInBarrier(int var1) {
      return this.mIsInBarrier[var1];
   }

   public boolean isInHorizontalChain() {
      return this.mLeft.mTarget != null && this.mLeft.mTarget.mTarget == this.mLeft
         || this.mRight.mTarget != null && this.mRight.mTarget.mTarget == this.mRight;
   }

   public boolean isInPlaceholder() {
      return this.inPlaceholder;
   }

   public boolean isInVerticalChain() {
      return this.mTop.mTarget != null && this.mTop.mTarget.mTarget == this.mTop
         || this.mBottom.mTarget != null && this.mBottom.mTarget.mTarget == this.mBottom;
   }

   public boolean isInVirtualLayout() {
      return this.mInVirtualLayout;
   }

   public boolean isMeasureRequested() {
      boolean var1;
      if (this.mMeasureRequested && this.mVisibility != 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolvedHorizontally() {
      boolean var1;
      if (this.resolvedHorizontal || this.mLeft.hasFinalValue() && this.mRight.hasFinalValue()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isResolvedVertically() {
      boolean var1;
      if (this.resolvedVertical || this.mTop.hasFinalValue() && this.mBottom.hasFinalValue()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isRoot() {
      boolean var1;
      if (this.mParent == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSpreadHeight() {
      int var1 = this.mMatchConstraintDefaultHeight;
      boolean var2 = true;
      if (var1 != 0
         || this.mDimensionRatio != 0.0F
         || this.mMatchConstraintMinHeight != 0
         || this.mMatchConstraintMaxHeight != 0
         || this.mListDimensionBehaviors[1] != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var2 = false;
      }

      return var2;
   }

   public boolean isSpreadWidth() {
      int var1 = this.mMatchConstraintDefaultWidth;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 == 0) {
         var2 = var3;
         if (this.mDimensionRatio == 0.0F) {
            var2 = var3;
            if (this.mMatchConstraintMinWidth == 0) {
               var2 = var3;
               if (this.mMatchConstraintMaxWidth == 0) {
                  var2 = var3;
                  if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                     var2 = true;
                  }
               }
            }
         }
      }

      return var2;
   }

   public boolean isVerticalSolvingPassDone() {
      return this.verticalSolvingPass;
   }

   public boolean isWidthWrapContent() {
      return this.mIsWidthWrapContent;
   }

   public void markHorizontalSolvingPassDone() {
      this.horizontalSolvingPass = true;
   }

   public void markVerticalSolvingPassDone() {
      this.verticalSolvingPass = true;
   }

   public boolean oppositeDimensionDependsOn(int var1) {
      boolean var3 = true;
      byte var2;
      if (var1 == 0) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      ConstraintWidget.DimensionBehaviour[] var5 = this.mListDimensionBehaviors;
      ConstraintWidget.DimensionBehaviour var4 = var5[var1];
      ConstraintWidget.DimensionBehaviour var6 = var5[var2];
      if (var4 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var6 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var3 = false;
      }

      return var3;
   }

   public boolean oppositeDimensionsTied() {
      ConstraintWidget.DimensionBehaviour[] var3 = this.mListDimensionBehaviors;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var1 = var2;
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var1 = true;
         }
      }

      return var1;
   }

   public void reset() {
      this.mLeft.reset();
      this.mTop.reset();
      this.mRight.reset();
      this.mBottom.reset();
      this.mBaseline.reset();
      this.mCenterX.reset();
      this.mCenterY.reset();
      this.mCenter.reset();
      this.mParent = null;
      this.mCircleConstraintAngle = 0.0F;
      this.mWidth = 0;
      this.mHeight = 0;
      this.mDimensionRatio = 0.0F;
      this.mDimensionRatioSide = -1;
      this.mX = 0;
      this.mY = 0;
      this.mOffsetX = 0;
      this.mOffsetY = 0;
      this.mBaselineDistance = 0;
      this.mMinWidth = 0;
      this.mMinHeight = 0;
      float var1 = DEFAULT_BIAS;
      this.mHorizontalBiasPercent = var1;
      this.mVerticalBiasPercent = var1;
      this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
      this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
      this.mCompanionWidget = null;
      this.mContainerItemSkip = 0;
      this.mVisibility = 0;
      this.mType = null;
      this.mHorizontalWrapVisited = false;
      this.mVerticalWrapVisited = false;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mHorizontalChainFixedPosition = false;
      this.mVerticalChainFixedPosition = false;
      float[] var2 = this.mWeight;
      var2[0] = -1.0F;
      var2[1] = -1.0F;
      this.mHorizontalResolution = -1;
      this.mVerticalResolution = -1;
      int[] var3 = this.mMaxDimension;
      var3[0] = Integer.MAX_VALUE;
      var3[1] = Integer.MAX_VALUE;
      this.mMatchConstraintDefaultWidth = 0;
      this.mMatchConstraintDefaultHeight = 0;
      this.mMatchConstraintPercentWidth = 1.0F;
      this.mMatchConstraintPercentHeight = 1.0F;
      this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
      this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
      this.mMatchConstraintMinWidth = 0;
      this.mMatchConstraintMinHeight = 0;
      this.mResolvedHasRatio = false;
      this.mResolvedDimensionRatioSide = -1;
      this.mResolvedDimensionRatio = 1.0F;
      this.mGroupsToSolver = false;
      boolean[] var4 = this.isTerminalWidget;
      var4[0] = true;
      var4[1] = true;
      this.mInVirtualLayout = false;
      boolean[] var5 = this.mIsInBarrier;
      var5[0] = false;
      var5[1] = false;
      this.mMeasureRequested = true;
      int[] var6 = this.mResolvedMatchConstraintDefault;
      var6[0] = 0;
      var6[1] = 0;
      this.mWidthOverride = -1;
      this.mHeightOverride = -1;
   }

   public void resetAllConstraints() {
      this.resetAnchors();
      this.setVerticalBiasPercent(DEFAULT_BIAS);
      this.setHorizontalBiasPercent(DEFAULT_BIAS);
   }

   public void resetAnchor(ConstraintAnchor var1) {
      if (this.getParent() == null
         || !(this.getParent() instanceof ConstraintWidgetContainer)
         || !((ConstraintWidgetContainer)this.getParent()).handlesInternalConstraints()) {
         ConstraintAnchor var3 = this.getAnchor(ConstraintAnchor.Type.LEFT);
         ConstraintAnchor var5 = this.getAnchor(ConstraintAnchor.Type.RIGHT);
         ConstraintAnchor var4 = this.getAnchor(ConstraintAnchor.Type.TOP);
         ConstraintAnchor var7 = this.getAnchor(ConstraintAnchor.Type.BOTTOM);
         ConstraintAnchor var6 = this.getAnchor(ConstraintAnchor.Type.CENTER);
         ConstraintAnchor var2 = this.getAnchor(ConstraintAnchor.Type.CENTER_X);
         ConstraintAnchor var8 = this.getAnchor(ConstraintAnchor.Type.CENTER_Y);
         if (var1 == var6) {
            if (var3.isConnected() && var5.isConnected() && var3.getTarget() == var5.getTarget()) {
               var3.reset();
               var5.reset();
            }

            if (var4.isConnected() && var7.isConnected() && var4.getTarget() == var7.getTarget()) {
               var4.reset();
               var7.reset();
            }

            this.mHorizontalBiasPercent = 0.5F;
            this.mVerticalBiasPercent = 0.5F;
         } else if (var1 == var2) {
            if (var3.isConnected() && var5.isConnected() && var3.getTarget().getOwner() == var5.getTarget().getOwner()) {
               var3.reset();
               var5.reset();
            }

            this.mHorizontalBiasPercent = 0.5F;
         } else if (var1 == var8) {
            if (var4.isConnected() && var7.isConnected() && var4.getTarget().getOwner() == var7.getTarget().getOwner()) {
               var4.reset();
               var7.reset();
            }

            this.mVerticalBiasPercent = 0.5F;
         } else if (var1 != var3 && var1 != var5) {
            if ((var1 == var4 || var1 == var7) && var4.isConnected() && var4.getTarget() == var7.getTarget()) {
               var6.reset();
            }
         } else if (var3.isConnected() && var3.getTarget() == var5.getTarget()) {
            var6.reset();
         }

         var1.reset();
      }
   }

   public void resetAnchors() {
      ConstraintWidget var3 = this.getParent();
      if (var3 == null || !(var3 instanceof ConstraintWidgetContainer) || !((ConstraintWidgetContainer)this.getParent()).handlesInternalConstraints()) {
         int var1 = 0;

         for (int var2 = this.mAnchors.size(); var1 < var2; var1++) {
            this.mAnchors.get(var1).reset();
         }
      }
   }

   public void resetFinalResolution() {
      int var1 = 0;
      this.resolvedHorizontal = false;
      this.resolvedVertical = false;
      this.horizontalSolvingPass = false;
      this.verticalSolvingPass = false;

      for (int var2 = this.mAnchors.size(); var1 < var2; var1++) {
         this.mAnchors.get(var1).resetFinalResolution();
      }
   }

   public void resetSolverVariables(Cache var1) {
      this.mLeft.resetSolverVariable(var1);
      this.mTop.resetSolverVariable(var1);
      this.mRight.resetSolverVariable(var1);
      this.mBottom.resetSolverVariable(var1);
      this.mBaseline.resetSolverVariable(var1);
      this.mCenter.resetSolverVariable(var1);
      this.mCenterX.resetSolverVariable(var1);
      this.mCenterY.resetSolverVariable(var1);
   }

   public void resetSolvingPassFlag() {
      this.horizontalSolvingPass = false;
      this.verticalSolvingPass = false;
   }

   public StringBuilder serialize(StringBuilder var1) {
      var1.append("{\n");
      this.serializeAnchor(var1, "left", this.mLeft);
      this.serializeAnchor(var1, "top", this.mTop);
      this.serializeAnchor(var1, "right", this.mRight);
      this.serializeAnchor(var1, "bottom", this.mBottom);
      this.serializeAnchor(var1, "baseline", this.mBaseline);
      this.serializeAnchor(var1, "centerX", this.mCenterX);
      this.serializeAnchor(var1, "centerY", this.mCenterY);
      this.serializeCircle(var1, this.mCenter, this.mCircleConstraintAngle);
      this.serializeSize(
         var1,
         "width",
         this.mWidth,
         this.mMinWidth,
         this.mMaxDimension[0],
         this.mWidthOverride,
         this.mMatchConstraintMinWidth,
         this.mMatchConstraintDefaultWidth,
         this.mMatchConstraintPercentWidth,
         this.mWeight[0]
      );
      this.serializeSize(
         var1,
         "height",
         this.mHeight,
         this.mMinHeight,
         this.mMaxDimension[1],
         this.mHeightOverride,
         this.mMatchConstraintMinHeight,
         this.mMatchConstraintDefaultHeight,
         this.mMatchConstraintPercentHeight,
         this.mWeight[1]
      );
      this.serializeDimensionRatio(var1, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
      this.serializeAttribute(var1, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
      this.serializeAttribute(var1, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
      var1.append("}\n");
      return var1;
   }

   public void setBaselineDistance(int var1) {
      this.mBaselineDistance = var1;
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.hasBaseline = var2;
   }

   public void setCompanionWidget(Object var1) {
      this.mCompanionWidget = var1;
   }

   public void setContainerItemSkip(int var1) {
      if (var1 >= 0) {
         this.mContainerItemSkip = var1;
      } else {
         this.mContainerItemSkip = 0;
      }
   }

   public void setDebugName(String var1) {
      this.mDebugName = var1;
   }

   public void setDebugSolverName(LinearSystem var1, String var2) {
      this.mDebugName = var2;
      SolverVariable var7 = var1.createObjectVariable(this.mLeft);
      SolverVariable var5 = var1.createObjectVariable(this.mTop);
      SolverVariable var4 = var1.createObjectVariable(this.mRight);
      SolverVariable var3 = var1.createObjectVariable(this.mBottom);
      StringBuilder var6 = new StringBuilder();
      var6.append(var2);
      var6.append(".left");
      var7.setName(var6.toString());
      var6 = new StringBuilder();
      var6.append(var2);
      var6.append(".top");
      var5.setName(var6.toString());
      StringBuilder var11 = new StringBuilder();
      var11.append(var2);
      var11.append(".right");
      var4.setName(var11.toString());
      StringBuilder var10 = new StringBuilder();
      var10.append(var2);
      var10.append(".bottom");
      var3.setName(var10.toString());
      SolverVariable var8 = var1.createObjectVariable(this.mBaseline);
      StringBuilder var9 = new StringBuilder();
      var9.append(var2);
      var9.append(".baseline");
      var8.setName(var9.toString());
   }

   public void setDimension(int var1, int var2) {
      this.mWidth = var1;
      int var3 = this.mMinWidth;
      if (var1 < var3) {
         this.mWidth = var3;
      }

      this.mHeight = var2;
      var1 = this.mMinHeight;
      if (var2 < var1) {
         this.mHeight = var1;
      }
   }

   public void setDimensionRatio(float var1, int var2) {
      this.mDimensionRatio = var1;
      this.mDimensionRatioSide = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void setDimensionRatio(String var1) {
      if (var1 != null && var1.length() != 0) {
         int var6 = -1;
         int var8 = var1.length();
         int var9 = var1.indexOf(44);
         byte var7 = 0;
         byte var4 = (byte)var6;
         int var5 = var7;
         if (var9 > 0) {
            var4 = (byte)var6;
            var5 = var7;
            if (var9 < var8 - 1) {
               String var10 = var1.substring(0, var9);
               if (var10.equalsIgnoreCase("W")) {
                  var4 = 0;
               } else {
                  var4 = (byte)var6;
                  if (var10.equalsIgnoreCase("H")) {
                     var4 = 1;
                  }
               }

               var5 = var9 + 1;
            }
         }

         float var2;
         label88: {
            var6 = var1.indexOf(58);
            if (var6 >= 0 && var6 < var8 - 1) {
               String var19 = var1.substring(var5, var6);
               var1 = var1.substring(var6 + 1);
               label66:
               if (var19.length() > 0 && var1.length() > 0) {
                  float var3;
                  try {
                     var3 = Float.parseFloat(var19);
                     var2 = Float.parseFloat(var1);
                  } catch (NumberFormatException var14) {
                     boolean var20 = false;
                     break label66;
                  }

                  if (var3 > 0.0F && var2 > 0.0F) {
                     if (var4 == 1) {
                        try {
                           var2 = Math.abs(var2 / var3);
                           break label88;
                        } catch (NumberFormatException var13) {
                           boolean var21 = false;
                        }
                     } else {
                        try {
                           var2 = Math.abs(var3 / var2);
                           break label88;
                        } catch (NumberFormatException var12) {
                           boolean var22 = false;
                        }
                     }
                  }
               }
            } else {
               var1 = var1.substring(var5);
               if (var1.length() > 0) {
                  try {
                     var2 = Float.parseFloat(var1);
                     break label88;
                  } catch (NumberFormatException var11) {
                     boolean var10001 = false;
                  }
               }
            }

            var2 = 0.0F;
         }

         if (var2 > 0.0F) {
            this.mDimensionRatio = var2;
            this.mDimensionRatioSide = var4;
         }
      } else {
         this.mDimensionRatio = 0.0F;
      }
   }

   public void setFinalBaseline(int var1) {
      if (this.hasBaseline) {
         int var3 = var1 - this.mBaselineDistance;
         int var2 = this.mHeight;
         this.mY = var3;
         this.mTop.setFinalValue(var3);
         this.mBottom.setFinalValue(var2 + var3);
         this.mBaseline.setFinalValue(var1);
         this.resolvedVertical = true;
      }
   }

   public void setFinalFrame(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.setFrame(var1, var2, var3, var4);
      this.setBaselineDistance(var5);
      if (var6 == 0) {
         this.resolvedHorizontal = true;
         this.resolvedVertical = false;
      } else if (var6 == 1) {
         this.resolvedHorizontal = false;
         this.resolvedVertical = true;
      } else if (var6 == 2) {
         this.resolvedHorizontal = true;
         this.resolvedVertical = true;
      } else {
         this.resolvedHorizontal = false;
         this.resolvedVertical = false;
      }
   }

   public void setFinalHorizontal(int var1, int var2) {
      if (!this.resolvedHorizontal) {
         this.mLeft.setFinalValue(var1);
         this.mRight.setFinalValue(var2);
         this.mX = var1;
         this.mWidth = var2 - var1;
         this.resolvedHorizontal = true;
      }
   }

   public void setFinalLeft(int var1) {
      this.mLeft.setFinalValue(var1);
      this.mX = var1;
   }

   public void setFinalTop(int var1) {
      this.mTop.setFinalValue(var1);
      this.mY = var1;
   }

   public void setFinalVertical(int var1, int var2) {
      if (!this.resolvedVertical) {
         this.mTop.setFinalValue(var1);
         this.mBottom.setFinalValue(var2);
         this.mY = var1;
         this.mHeight = var2 - var1;
         if (this.hasBaseline) {
            this.mBaseline.setFinalValue(var1 + this.mBaselineDistance);
         }

         this.resolvedVertical = true;
      }
   }

   public void setFrame(int var1, int var2, int var3) {
      if (var3 == 0) {
         this.setHorizontalDimension(var1, var2);
      } else if (var3 == 1) {
         this.setVerticalDimension(var1, var2);
      }
   }

   public void setFrame(int var1, int var2, int var3, int var4) {
      int var5 = var3 - var1;
      var3 = var4 - var2;
      this.mX = var1;
      this.mY = var2;
      if (this.mVisibility == 8) {
         this.mWidth = 0;
         this.mHeight = 0;
      } else {
         var1 = var5;
         if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) {
            var2 = this.mWidth;
            var1 = var5;
            if (var5 < var2) {
               var1 = var2;
            }
         }

         var2 = var3;
         if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            var4 = this.mHeight;
            var2 = var3;
            if (var3 < var4) {
               var2 = var4;
            }
         }

         this.mWidth = var1;
         this.mHeight = var2;
         var3 = this.mMinHeight;
         if (var2 < var3) {
            this.mHeight = var3;
         }

         var3 = this.mMinWidth;
         if (var1 < var3) {
            this.mWidth = var3;
         }

         if (this.mMatchConstraintMaxWidth > 0 && this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mWidth = Math.min(this.mWidth, this.mMatchConstraintMaxWidth);
         }

         if (this.mMatchConstraintMaxHeight > 0 && this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mHeight = Math.min(this.mHeight, this.mMatchConstraintMaxHeight);
         }

         var3 = this.mWidth;
         if (var1 != var3) {
            this.mWidthOverride = var3;
         }

         var1 = this.mHeight;
         if (var2 != var1) {
            this.mHeightOverride = var1;
         }
      }
   }

   public void setGoneMargin(ConstraintAnchor.Type var1, int var2) {
      int var3 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type[var1.ordinal()];
      if (var3 != 1) {
         if (var3 != 2) {
            if (var3 != 3) {
               if (var3 != 4) {
                  if (var3 == 5) {
                     this.mBaseline.mGoneMargin = var2;
                  }
               } else {
                  this.mBottom.mGoneMargin = var2;
               }
            } else {
               this.mRight.mGoneMargin = var2;
            }
         } else {
            this.mTop.mGoneMargin = var2;
         }
      } else {
         this.mLeft.mGoneMargin = var2;
      }
   }

   public void setHasBaseline(boolean var1) {
      this.hasBaseline = var1;
   }

   public void setHeight(int var1) {
      this.mHeight = var1;
      int var2 = this.mMinHeight;
      if (var1 < var2) {
         this.mHeight = var2;
      }
   }

   public void setHeightWrapContent(boolean var1) {
      this.mIsHeightWrapContent = var1;
   }

   public void setHorizontalBiasPercent(float var1) {
      this.mHorizontalBiasPercent = var1;
   }

   public void setHorizontalChainStyle(int var1) {
      this.mHorizontalChainStyle = var1;
   }

   public void setHorizontalDimension(int var1, int var2) {
      this.mX = var1;
      var1 = var2 - var1;
      this.mWidth = var1;
      var2 = this.mMinWidth;
      if (var1 < var2) {
         this.mWidth = var2;
      }
   }

   public void setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour var1) {
      this.mListDimensionBehaviors[0] = var1;
   }

   public void setHorizontalMatchStyle(int var1, int var2, int var3, float var4) {
      this.mMatchConstraintDefaultWidth = var1;
      this.mMatchConstraintMinWidth = var2;
      var2 = var3;
      if (var3 == Integer.MAX_VALUE) {
         var2 = 0;
      }

      this.mMatchConstraintMaxWidth = var2;
      this.mMatchConstraintPercentWidth = var4;
      if (var4 > 0.0F && var4 < 1.0F && var1 == 0) {
         this.mMatchConstraintDefaultWidth = 2;
      }
   }

   public void setHorizontalWeight(float var1) {
      this.mWeight[0] = var1;
   }

   protected void setInBarrier(int var1, boolean var2) {
      this.mIsInBarrier[var1] = var2;
   }

   public void setInPlaceholder(boolean var1) {
      this.inPlaceholder = var1;
   }

   public void setInVirtualLayout(boolean var1) {
      this.mInVirtualLayout = var1;
   }

   public void setLastMeasureSpec(int var1, int var2) {
      this.mLastHorizontalMeasureSpec = var1;
      this.mLastVerticalMeasureSpec = var2;
      this.setMeasureRequested(false);
   }

   public void setLength(int var1, int var2) {
      if (var2 == 0) {
         this.setWidth(var1);
      } else if (var2 == 1) {
         this.setHeight(var1);
      }
   }

   public void setMaxHeight(int var1) {
      this.mMaxDimension[1] = var1;
   }

   public void setMaxWidth(int var1) {
      this.mMaxDimension[0] = var1;
   }

   public void setMeasureRequested(boolean var1) {
      this.mMeasureRequested = var1;
   }

   public void setMinHeight(int var1) {
      if (var1 < 0) {
         this.mMinHeight = 0;
      } else {
         this.mMinHeight = var1;
      }
   }

   public void setMinWidth(int var1) {
      if (var1 < 0) {
         this.mMinWidth = 0;
      } else {
         this.mMinWidth = var1;
      }
   }

   public void setOffset(int var1, int var2) {
      this.mOffsetX = var1;
      this.mOffsetY = var2;
   }

   public void setOrigin(int var1, int var2) {
      this.mX = var1;
      this.mY = var2;
   }

   public void setParent(ConstraintWidget var1) {
      this.mParent = var1;
   }

   void setRelativePositioning(int var1, int var2) {
      if (var2 == 0) {
         this.mRelX = var1;
      } else if (var2 == 1) {
         this.mRelY = var1;
      }
   }

   public void setType(String var1) {
      this.mType = var1;
   }

   public void setVerticalBiasPercent(float var1) {
      this.mVerticalBiasPercent = var1;
   }

   public void setVerticalChainStyle(int var1) {
      this.mVerticalChainStyle = var1;
   }

   public void setVerticalDimension(int var1, int var2) {
      this.mY = var1;
      var2 -= var1;
      this.mHeight = var2;
      var1 = this.mMinHeight;
      if (var2 < var1) {
         this.mHeight = var1;
      }
   }

   public void setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour var1) {
      this.mListDimensionBehaviors[1] = var1;
   }

   public void setVerticalMatchStyle(int var1, int var2, int var3, float var4) {
      this.mMatchConstraintDefaultHeight = var1;
      this.mMatchConstraintMinHeight = var2;
      var2 = var3;
      if (var3 == Integer.MAX_VALUE) {
         var2 = 0;
      }

      this.mMatchConstraintMaxHeight = var2;
      this.mMatchConstraintPercentHeight = var4;
      if (var4 > 0.0F && var4 < 1.0F && var1 == 0) {
         this.mMatchConstraintDefaultHeight = 2;
      }
   }

   public void setVerticalWeight(float var1) {
      this.mWeight[1] = var1;
   }

   public void setVisibility(int var1) {
      this.mVisibility = var1;
   }

   public void setWidth(int var1) {
      this.mWidth = var1;
      int var2 = this.mMinWidth;
      if (var1 < var2) {
         this.mWidth = var2;
      }
   }

   public void setWidthWrapContent(boolean var1) {
      this.mIsWidthWrapContent = var1;
   }

   public void setWrapBehaviorInParent(int var1) {
      if (var1 >= 0 && var1 <= 3) {
         this.mWrapBehaviorInParent = var1;
      }
   }

   public void setX(int var1) {
      this.mX = var1;
   }

   public void setY(int var1) {
      this.mY = var1;
   }

   public void setupDimensionRatio(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (this.mResolvedDimensionRatioSide == -1) {
         if (var3 && !var4) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (!var3 && var4) {
            this.mResolvedDimensionRatioSide = 1;
            if (this.mDimensionRatioSide == -1) {
               this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            }
         }
      }

      if (this.mResolvedDimensionRatioSide != 0 || this.mTop.isConnected() && this.mBottom.isConnected()) {
         if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
         }
      } else {
         this.mResolvedDimensionRatioSide = 1;
      }

      if (this.mResolvedDimensionRatioSide == -1
         && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
         if (this.mTop.isConnected() && this.mBottom.isConnected()) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
            this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            this.mResolvedDimensionRatioSide = 1;
         }
      }

      if (this.mResolvedDimensionRatioSide == -1) {
         int var5 = this.mMatchConstraintMinWidth;
         if (var5 > 0 && this.mMatchConstraintMinHeight == 0) {
            this.mResolvedDimensionRatioSide = 0;
         } else if (var5 == 0 && this.mMatchConstraintMinHeight > 0) {
            this.mResolvedDimensionRatio = 1.0F / this.mResolvedDimensionRatio;
            this.mResolvedDimensionRatioSide = 1;
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder var3 = new StringBuilder();
      String var1 = this.mType;
      String var2 = "";
      if (var1 != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append("type: ");
         var4.append(this.mType);
         var4.append(" ");
         var1 = var4.toString();
      } else {
         var1 = "";
      }

      var3.append(var1);
      var1 = var2;
      if (this.mDebugName != null) {
         StringBuilder var7 = new StringBuilder();
         var7.append("id: ");
         var7.append(this.mDebugName);
         var7.append(" ");
         var1 = var7.toString();
      }

      var3.append(var1);
      var3.append("(");
      var3.append(this.mX);
      var3.append(", ");
      var3.append(this.mY);
      var3.append(") - (");
      var3.append(this.mWidth);
      var3.append(" x ");
      var3.append(this.mHeight);
      var3.append(")");
      return var3.toString();
   }

   public void updateFromRuns(boolean var1, boolean var2) {
      int var3;
      int var4;
      int var5;
      int var6;
      boolean var8;
      boolean var9;
      label63: {
         var9 = var1 & this.horizontalRun.isResolved();
         var8 = var2 & this.verticalRun.isResolved();
         var4 = this.horizontalRun.start.value;
         var3 = this.verticalRun.start.value;
         var6 = this.horizontalRun.end.value;
         int var7 = this.verticalRun.end.value;
         if (var6 - var4 >= 0
            && var7 - var3 >= 0
            && var4 != Integer.MIN_VALUE
            && var4 != Integer.MAX_VALUE
            && var3 != Integer.MIN_VALUE
            && var3 != Integer.MAX_VALUE
            && var6 != Integer.MIN_VALUE
            && var6 != Integer.MAX_VALUE
            && var7 != Integer.MIN_VALUE) {
            var5 = var7;
            if (var7 != Integer.MAX_VALUE) {
               break label63;
            }
         }

         var4 = 0;
         var3 = 0;
         var6 = 0;
         var5 = 0;
      }

      var6 -= var4;
      var5 -= var3;
      if (var9) {
         this.mX = var4;
      }

      if (var8) {
         this.mY = var3;
      }

      if (this.mVisibility == 8) {
         this.mWidth = 0;
         this.mHeight = 0;
      } else {
         if (var9) {
            var3 = var6;
            if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.FIXED) {
               var4 = this.mWidth;
               var3 = var6;
               if (var6 < var4) {
                  var3 = var4;
               }
            }

            this.mWidth = var3;
            var4 = this.mMinWidth;
            if (var3 < var4) {
               this.mWidth = var4;
            }
         }

         if (var8) {
            var3 = var5;
            if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
               var4 = this.mHeight;
               var3 = var5;
               if (var5 < var4) {
                  var3 = var4;
               }
            }

            this.mHeight = var3;
            var4 = this.mMinHeight;
            if (var3 < var4) {
               this.mHeight = var4;
            }
         }
      }
   }

   public void updateFromSolver(LinearSystem var1, boolean var2) {
      int var4 = var1.getObjectVariableValue(this.mLeft);
      int var8 = var1.getObjectVariableValue(this.mTop);
      int var6 = var1.getObjectVariableValue(this.mRight);
      int var7 = var1.getObjectVariableValue(this.mBottom);
      int var5 = var4;
      int var3 = var6;
      if (var2) {
         HorizontalWidgetRun var9 = this.horizontalRun;
         var5 = var4;
         var3 = var6;
         if (var9 != null) {
            var5 = var4;
            var3 = var6;
            if (var9.start.resolved) {
               var5 = var4;
               var3 = var6;
               if (this.horizontalRun.end.resolved) {
                  var5 = this.horizontalRun.start.value;
                  var3 = this.horizontalRun.end.value;
               }
            }
         }
      }

      var6 = var8;
      var4 = var7;
      if (var2) {
         VerticalWidgetRun var10 = this.verticalRun;
         var6 = var8;
         var4 = var7;
         if (var10 != null) {
            var6 = var8;
            var4 = var7;
            if (var10.start.resolved) {
               var6 = var8;
               var4 = var7;
               if (this.verticalRun.end.resolved) {
                  var6 = this.verticalRun.start.value;
                  var4 = this.verticalRun.end.value;
               }
            }
         }
      }

      label44: {
         if (var3 - var5 >= 0
            && var4 - var6 >= 0
            && var5 != Integer.MIN_VALUE
            && var5 != Integer.MAX_VALUE
            && var6 != Integer.MIN_VALUE
            && var6 != Integer.MAX_VALUE
            && var3 != Integer.MIN_VALUE
            && var3 != Integer.MAX_VALUE
            && var4 != Integer.MIN_VALUE) {
            var7 = var5;
            var5 = var3;
            var3 = var4;
            if (var4 != Integer.MAX_VALUE) {
               break label44;
            }
         }

         var3 = 0;
         var7 = 0;
         var6 = 0;
         var5 = 0;
      }

      this.setFrame(var7, var6, var5, var3);
   }

   public static enum DimensionBehaviour {
      FIXED,
      MATCH_CONSTRAINT,
      MATCH_PARENT,
      WRAP_CONTENT;
      private static final ConstraintWidget.DimensionBehaviour[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ConstraintWidget.DimensionBehaviour var1 = new ConstraintWidget.DimensionBehaviour();
         FIXED = var1;
         ConstraintWidget.DimensionBehaviour var0 = new ConstraintWidget.DimensionBehaviour();
         WRAP_CONTENT = var0;
         ConstraintWidget.DimensionBehaviour var3 = new ConstraintWidget.DimensionBehaviour();
         MATCH_CONSTRAINT = var3;
         ConstraintWidget.DimensionBehaviour var2 = new ConstraintWidget.DimensionBehaviour();
         MATCH_PARENT = var2;
         $VALUES = new ConstraintWidget.DimensionBehaviour[]{var1, var0, var3, var2};
      }
   }
}

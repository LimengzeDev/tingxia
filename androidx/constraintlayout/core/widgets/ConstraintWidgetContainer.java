package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.Direct;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import java.io.PrintStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

public class ConstraintWidgetContainer extends WidgetContainer {
   private static final boolean DEBUG = false;
   static final boolean DEBUG_GRAPH = false;
   private static final boolean DEBUG_LAYOUT = false;
   private static final int MAX_ITERATIONS = 8;
   static int myCounter;
   private WeakReference<ConstraintAnchor> horizontalWrapMax;
   private WeakReference<ConstraintAnchor> horizontalWrapMin;
   BasicMeasure mBasicMeasureSolver = new BasicMeasure(this);
   int mDebugSolverPassCount;
   public DependencyGraph mDependencyGraph = new DependencyGraph(this);
   public boolean mGroupsWrapOptimized;
   private boolean mHeightMeasuredTooSmall;
   ChainHead[] mHorizontalChainsArray;
   public int mHorizontalChainsSize;
   public boolean mHorizontalWrapOptimized;
   private boolean mIsRtl;
   public BasicMeasure.Measure mMeasure;
   protected BasicMeasure.Measurer mMeasurer = null;
   public Metrics mMetrics;
   private int mOptimizationLevel;
   int mPaddingBottom;
   int mPaddingLeft;
   int mPaddingRight;
   int mPaddingTop;
   public boolean mSkipSolver;
   protected LinearSystem mSystem;
   ChainHead[] mVerticalChainsArray;
   public int mVerticalChainsSize;
   public boolean mVerticalWrapOptimized;
   private boolean mWidthMeasuredTooSmall;
   public int mWrapFixedHeight;
   public int mWrapFixedWidth;
   private int pass;
   private WeakReference<ConstraintAnchor> verticalWrapMax;
   private WeakReference<ConstraintAnchor> verticalWrapMin;
   HashSet<ConstraintWidget> widgetsToAdd;

   public ConstraintWidgetContainer() {
      this.mIsRtl = false;
      this.mSystem = new LinearSystem();
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
      this.mVerticalChainsArray = new ChainHead[4];
      this.mHorizontalChainsArray = new ChainHead[4];
      this.mGroupsWrapOptimized = false;
      this.mHorizontalWrapOptimized = false;
      this.mVerticalWrapOptimized = false;
      this.mWrapFixedWidth = 0;
      this.mWrapFixedHeight = 0;
      this.mOptimizationLevel = 257;
      this.mSkipSolver = false;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      this.mDebugSolverPassCount = 0;
      this.verticalWrapMin = null;
      this.horizontalWrapMin = null;
      this.verticalWrapMax = null;
      this.horizontalWrapMax = null;
      this.widgetsToAdd = new HashSet<>();
      this.mMeasure = new BasicMeasure.Measure();
   }

   public ConstraintWidgetContainer(int var1, int var2) {
      super(var1, var2);
      this.mIsRtl = false;
      this.mSystem = new LinearSystem();
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
      this.mVerticalChainsArray = new ChainHead[4];
      this.mHorizontalChainsArray = new ChainHead[4];
      this.mGroupsWrapOptimized = false;
      this.mHorizontalWrapOptimized = false;
      this.mVerticalWrapOptimized = false;
      this.mWrapFixedWidth = 0;
      this.mWrapFixedHeight = 0;
      this.mOptimizationLevel = 257;
      this.mSkipSolver = false;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      this.mDebugSolverPassCount = 0;
      this.verticalWrapMin = null;
      this.horizontalWrapMin = null;
      this.verticalWrapMax = null;
      this.horizontalWrapMax = null;
      this.widgetsToAdd = new HashSet<>();
      this.mMeasure = new BasicMeasure.Measure();
   }

   public ConstraintWidgetContainer(int var1, int var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.mIsRtl = false;
      this.mSystem = new LinearSystem();
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
      this.mVerticalChainsArray = new ChainHead[4];
      this.mHorizontalChainsArray = new ChainHead[4];
      this.mGroupsWrapOptimized = false;
      this.mHorizontalWrapOptimized = false;
      this.mVerticalWrapOptimized = false;
      this.mWrapFixedWidth = 0;
      this.mWrapFixedHeight = 0;
      this.mOptimizationLevel = 257;
      this.mSkipSolver = false;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      this.mDebugSolverPassCount = 0;
      this.verticalWrapMin = null;
      this.horizontalWrapMin = null;
      this.verticalWrapMax = null;
      this.horizontalWrapMax = null;
      this.widgetsToAdd = new HashSet<>();
      this.mMeasure = new BasicMeasure.Measure();
   }

   public ConstraintWidgetContainer(String var1, int var2, int var3) {
      super(var2, var3);
      this.mIsRtl = false;
      this.mSystem = new LinearSystem();
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
      this.mVerticalChainsArray = new ChainHead[4];
      this.mHorizontalChainsArray = new ChainHead[4];
      this.mGroupsWrapOptimized = false;
      this.mHorizontalWrapOptimized = false;
      this.mVerticalWrapOptimized = false;
      this.mWrapFixedWidth = 0;
      this.mWrapFixedHeight = 0;
      this.mOptimizationLevel = 257;
      this.mSkipSolver = false;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      this.mDebugSolverPassCount = 0;
      this.verticalWrapMin = null;
      this.horizontalWrapMin = null;
      this.verticalWrapMax = null;
      this.horizontalWrapMax = null;
      this.widgetsToAdd = new HashSet<>();
      this.mMeasure = new BasicMeasure.Measure();
      this.setDebugName(var1);
   }

   private void addHorizontalChain(ConstraintWidget var1) {
      int var2 = this.mHorizontalChainsSize;
      ChainHead[] var3 = this.mHorizontalChainsArray;
      if (var2 + 1 >= var3.length) {
         this.mHorizontalChainsArray = Arrays.copyOf(var3, var3.length * 2);
      }

      this.mHorizontalChainsArray[this.mHorizontalChainsSize] = new ChainHead(var1, 0, this.isRtl());
      this.mHorizontalChainsSize++;
   }

   private void addMaxWrap(ConstraintAnchor var1, SolverVariable var2) {
      SolverVariable var3 = this.mSystem.createObjectVariable(var1);
      this.mSystem.addGreaterThan(var2, var3, 0, 5);
   }

   private void addMinWrap(ConstraintAnchor var1, SolverVariable var2) {
      SolverVariable var3 = this.mSystem.createObjectVariable(var1);
      this.mSystem.addGreaterThan(var3, var2, 0, 5);
   }

   private void addVerticalChain(ConstraintWidget var1) {
      int var2 = this.mVerticalChainsSize;
      ChainHead[] var3 = this.mVerticalChainsArray;
      if (var2 + 1 >= var3.length) {
         this.mVerticalChainsArray = Arrays.copyOf(var3, var3.length * 2);
      }

      this.mVerticalChainsArray[this.mVerticalChainsSize] = new ChainHead(var1, 1, this.isRtl());
      this.mVerticalChainsSize++;
   }

   public static boolean measure(int var0, ConstraintWidget var1, BasicMeasure.Measurer var2, BasicMeasure.Measure var3, int var4) {
      if (var2 == null) {
         return false;
      } else if (var1.getVisibility() != 8 && !(var1 instanceof Guideline) && !(var1 instanceof Barrier)) {
         var3.horizontalBehavior = var1.getHorizontalDimensionBehaviour();
         var3.verticalBehavior = var1.getVerticalDimensionBehaviour();
         var3.horizontalDimension = var1.getWidth();
         var3.verticalDimension = var1.getHeight();
         var3.measuredNeedsSolverPass = false;
         var3.measureStrategy = var4;
         boolean var8;
         if (var3.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         boolean var12;
         if (var3.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            var12 = true;
         } else {
            var12 = false;
         }

         boolean var7;
         if (var8 && var1.mDimensionRatio > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         boolean var6;
         if (var12 && var1.mDimensionRatio > 0.0F) {
            var6 = true;
         } else {
            var6 = false;
         }

         boolean var5 = (boolean)var8;
         if (var8) {
            var5 = (boolean)var8;
            if (var1.hasDanglingDimension(0)) {
               var5 = (boolean)var8;
               if (var1.mMatchConstraintDefaultWidth == 0) {
                  var5 = (boolean)var8;
                  if (!var7) {
                     var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                     if (var12 && var1.mMatchConstraintDefaultHeight == 0) {
                        var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                     }

                     var5 = false;
                  }
               }
            }
         }

         var8 = var12;
         if (var12) {
            var8 = var12;
            if (var1.hasDanglingDimension(1)) {
               var8 = var12;
               if (var1.mMatchConstraintDefaultHeight == 0) {
                  var8 = var12;
                  if (!var6) {
                     var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                     if (var5 && var1.mMatchConstraintDefaultWidth == 0) {
                        var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
                     }

                     var8 = (boolean)0;
                  }
               }
            }
         }

         if (var1.isResolvedHorizontally()) {
            var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            var5 = false;
         }

         if (var1.isResolvedVertically()) {
            var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            var8 = (boolean)0;
         }

         if (var7) {
            if (var1.mResolvedMatchConstraintDefault[0] == 4) {
               var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!var8) {
               if (var3.verticalBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                  var8 = var3.verticalDimension;
               } else {
                  var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var2.measure(var1, var3);
                  var8 = var3.measuredHeight;
               }

               var3.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
               var3.horizontalDimension = (int)(var1.getDimensionRatio() * (float)var8);
            }
         }

         if (var6) {
            if (var1.mResolvedMatchConstraintDefault[1] == 4) {
               var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!var5) {
               if (var3.horizontalBehavior == ConstraintWidget.DimensionBehaviour.FIXED) {
                  var8 = var3.horizontalDimension;
               } else {
                  var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var2.measure(var1, var3);
                  var8 = var3.measuredWidth;
               }

               var3.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
               if (var1.getDimensionRatioSide() == -1) {
                  var3.verticalDimension = (int)((float)var8 / var1.getDimensionRatio());
               } else {
                  var3.verticalDimension = (int)(var1.getDimensionRatio() * (float)var8);
               }
            }
         }

         var2.measure(var1, var3);
         var1.setWidth(var3.measuredWidth);
         var1.setHeight(var3.measuredHeight);
         var1.setHasBaseline(var3.measuredHasBaseline);
         var1.setBaselineDistance(var3.measuredBaseline);
         var3.measureStrategy = BasicMeasure.Measure.SELF_DIMENSIONS;
         return var3.measuredNeedsSolverPass;
      } else {
         var3.measuredWidth = 0;
         var3.measuredHeight = 0;
         return false;
      }
   }

   private void resetChains() {
      this.mHorizontalChainsSize = 0;
      this.mVerticalChainsSize = 0;
   }

   void addChain(ConstraintWidget var1, int var2) {
      if (var2 == 0) {
         this.addHorizontalChain(var1);
      } else if (var2 == 1) {
         this.addVerticalChain(var1);
      }
   }

   public boolean addChildrenToSolver(LinearSystem var1) {
      boolean var5 = this.optimizeFor(64);
      this.addToSolver(var1, var5);
      int var4 = this.mChildren.size();
      int var2 = 0;

      boolean var3;
      for (var3 = false; var2 < var4; var2++) {
         ConstraintWidget var6 = this.mChildren.get(var2);
         var6.setInBarrier(0, false);
         var6.setInBarrier(1, false);
         if (var6 instanceof Barrier) {
            var3 = true;
         }
      }

      if (var3) {
         for (int var9 = 0; var9 < var4; var9++) {
            ConstraintWidget var15 = this.mChildren.get(var9);
            if (var15 instanceof Barrier) {
               ((Barrier)var15).markWidgets();
            }
         }
      }

      this.widgetsToAdd.clear();

      for (int var10 = 0; var10 < var4; var10++) {
         ConstraintWidget var16 = this.mChildren.get(var10);
         if (var16.addFirst()) {
            if (var16 instanceof VirtualLayout) {
               this.widgetsToAdd.add(var16);
            } else {
               var16.addToSolver(var1, var5);
            }
         }
      }

      while (this.widgetsToAdd.size() > 0) {
         var2 = this.widgetsToAdd.size();

         for (VirtualLayout var7 : this.widgetsToAdd) {
            if (var7.contains(this.widgetsToAdd)) {
               var7.addToSolver(var1, var5);
               this.widgetsToAdd.remove(var7);
               break;
            }
         }

         if (var2 == this.widgetsToAdd.size()) {
            Iterator var18 = this.widgetsToAdd.iterator();

            while (var18.hasNext()) {
               ((ConstraintWidget)var18.next()).addToSolver(var1, var5);
            }

            this.widgetsToAdd.clear();
         }
      }

      if (LinearSystem.USE_DEPENDENCY_ORDERING) {
         HashSet var22 = new HashSet();

         for (int var12 = 0; var12 < var4; var12++) {
            ConstraintWidget var19 = this.mChildren.get(var12);
            if (!var19.addFirst()) {
               var22.add(var19);
            }
         }

         byte var13;
         if (this.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var13 = 0;
         } else {
            var13 = 1;
         }

         this.addChildrenToSolverByDependency(this, var1, var22, var13, false);

         for (ConstraintWidget var20 : var22) {
            Optimizer.checkMatchParent(this, var1, var20);
            var20.addToSolver(var1, var5);
         }
      } else {
         for (int var14 = 0; var14 < var4; var14++) {
            ConstraintWidget var8 = this.mChildren.get(var14);
            if (var8 instanceof ConstraintWidgetContainer) {
               ConstraintWidget.DimensionBehaviour var21 = var8.mListDimensionBehaviors[0];
               ConstraintWidget.DimensionBehaviour var24 = var8.mListDimensionBehaviors[1];
               if (var21 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               }

               if (var24 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.FIXED);
               }

               var8.addToSolver(var1, var5);
               if (var21 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setHorizontalDimensionBehaviour(var21);
               }

               if (var24 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var8.setVerticalDimensionBehaviour(var24);
               }
            } else {
               Optimizer.checkMatchParent(this, var1, var8);
               if (!var8.addFirst()) {
                  var8.addToSolver(var1, var5);
               }
            }
         }
      }

      if (this.mHorizontalChainsSize > 0) {
         Chain.applyChainConstraints(this, var1, null, 0);
      }

      if (this.mVerticalChainsSize > 0) {
         Chain.applyChainConstraints(this, var1, null, 1);
      }

      return true;
   }

   public void addHorizontalWrapMaxVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.horizontalWrapMax;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > this.horizontalWrapMax.get().getFinalValue()) {
         this.horizontalWrapMax = new WeakReference<>(var1);
      }
   }

   public void addHorizontalWrapMinVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.horizontalWrapMin;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > this.horizontalWrapMin.get().getFinalValue()) {
         this.horizontalWrapMin = new WeakReference<>(var1);
      }
   }

   void addVerticalWrapMaxVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.verticalWrapMax;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > this.verticalWrapMax.get().getFinalValue()) {
         this.verticalWrapMax = new WeakReference<>(var1);
      }
   }

   void addVerticalWrapMinVariable(ConstraintAnchor var1) {
      WeakReference var2 = this.verticalWrapMin;
      if (var2 == null || var2.get() == null || var1.getFinalValue() > this.verticalWrapMin.get().getFinalValue()) {
         this.verticalWrapMin = new WeakReference<>(var1);
      }
   }

   public void defineTerminalWidgets() {
      this.mDependencyGraph.defineTerminalWidgets(this.getHorizontalDimensionBehaviour(), this.getVerticalDimensionBehaviour());
   }

   public boolean directMeasure(boolean var1) {
      return this.mDependencyGraph.directMeasure(var1);
   }

   public boolean directMeasureSetup(boolean var1) {
      return this.mDependencyGraph.directMeasureSetup(var1);
   }

   public boolean directMeasureWithOrientation(boolean var1, int var2) {
      return this.mDependencyGraph.directMeasureWithOrientation(var1, var2);
   }

   public void fillMetrics(Metrics var1) {
      this.mMetrics = var1;
      this.mSystem.fillMetrics(var1);
   }

   public ArrayList<Guideline> getHorizontalGuidelines() {
      ArrayList var3 = new ArrayList();
      int var2 = this.mChildren.size();

      for (int var1 = 0; var1 < var2; var1++) {
         ConstraintWidget var4 = this.mChildren.get(var1);
         if (var4 instanceof Guideline) {
            Guideline var5 = (Guideline)var4;
            if (var5.getOrientation() == 0) {
               var3.add(var5);
            }
         }
      }

      return var3;
   }

   public BasicMeasure.Measurer getMeasurer() {
      return this.mMeasurer;
   }

   public int getOptimizationLevel() {
      return this.mOptimizationLevel;
   }

   @Override
   public void getSceneString(StringBuilder var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.stringId);
      var2.append(":{\n");
      var1.append(var2.toString());
      var2 = new StringBuilder();
      var2.append("  actualWidth:");
      var2.append(this.mWidth);
      var1.append(var2.toString());
      var1.append("\n");
      var2 = new StringBuilder();
      var2.append("  actualHeight:");
      var2.append(this.mHeight);
      var1.append(var2.toString());
      var1.append("\n");
      Iterator var5 = this.getChildren().iterator();

      while (var5.hasNext()) {
         ((ConstraintWidget)var5.next()).getSceneString(var1);
         var1.append(",\n");
      }

      var1.append("}");
   }

   public LinearSystem getSystem() {
      return this.mSystem;
   }

   @Override
   public String getType() {
      return "ConstraintLayout";
   }

   public ArrayList<Guideline> getVerticalGuidelines() {
      ArrayList var3 = new ArrayList();
      int var2 = this.mChildren.size();

      for (int var1 = 0; var1 < var2; var1++) {
         ConstraintWidget var4 = this.mChildren.get(var1);
         if (var4 instanceof Guideline) {
            Guideline var5 = (Guideline)var4;
            if (var5.getOrientation() == 1) {
               var3.add(var5);
            }
         }
      }

      return var3;
   }

   public boolean handlesInternalConstraints() {
      return false;
   }

   public void invalidateGraph() {
      this.mDependencyGraph.invalidateGraph();
   }

   public void invalidateMeasures() {
      this.mDependencyGraph.invalidateMeasures();
   }

   public boolean isHeightMeasuredTooSmall() {
      return this.mHeightMeasuredTooSmall;
   }

   public boolean isRtl() {
      return this.mIsRtl;
   }

   public boolean isWidthMeasuredTooSmall() {
      return this.mWidthMeasuredTooSmall;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void layout() {
      this.mX = 0;
      this.mY = 0;
      this.mWidthMeasuredTooSmall = false;
      this.mHeightMeasuredTooSmall = false;
      int var9 = this.mChildren.size();
      int var2 = Math.max(0, this.getWidth());
      int var3 = Math.max(0, this.getHeight());
      ConstraintWidget.DimensionBehaviour var15 = this.mListDimensionBehaviors[1];
      ConstraintWidget.DimensionBehaviour var14 = this.mListDimensionBehaviors[0];
      Metrics var16 = this.mMetrics;
      if (var16 != null) {
         var16.layouts++;
      }

      if (this.pass == 0 && Optimizer.enabled(this.mOptimizationLevel, 1)) {
         Direct.solvingPass(this, this.getMeasurer());

         for (int var1 = 0; var1 < var9; var1++) {
            ConstraintWidget var65 = this.mChildren.get(var1);
            if (var65.isMeasureRequested()
               && !(var65 instanceof Guideline)
               && !(var65 instanceof Barrier)
               && !(var65 instanceof VirtualLayout)
               && !var65.isInVirtualLayout()) {
               ConstraintWidget.DimensionBehaviour var18 = var65.getDimensionBehaviour(0);
               ConstraintWidget.DimensionBehaviour var17 = var65.getDimensionBehaviour(1);
               boolean var4;
               if (var18 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && var65.mMatchConstraintDefaultWidth != 1
                  && var17 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
                  && var65.mMatchConstraintDefaultHeight != 1) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  BasicMeasure.Measure var67 = new BasicMeasure.Measure();
                  measure(0, var65, this.mMeasurer, var67, BasicMeasure.Measure.SELF_DIMENSIONS);
               }
            }
         }
      }

      int var5;
      boolean var42;
      int var58;
      if (var9 > 2
         && (var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)
         && Optimizer.enabled(this.mOptimizationLevel, 1024)
         && Grouping.simpleSolvingPass(this, this.getMeasurer())) {
         var42 = var2;
         if (var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (var2 < this.getWidth() && var2 > 0) {
               this.setWidth(var2);
               this.mWidthMeasuredTooSmall = true;
               var42 = var2;
            } else {
               var42 = this.getWidth();
            }
         }

         var2 = var3;
         if (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            if (var3 < this.getHeight() && var3 > 0) {
               this.setHeight(var3);
               this.mHeightMeasuredTooSmall = true;
               var2 = var3;
            } else {
               var2 = this.getHeight();
            }
         }

         var58 = var42;
         var42 = 1;
         var5 = var2;
      } else {
         var42 = 0;
         var5 = var3;
         var58 = var2;
      }

      boolean var45;
      if (!this.optimizeFor(64) && !this.optimizeFor(128)) {
         var45 = 0;
      } else {
         var45 = 1;
      }

      this.mSystem.graphOptimizer = false;
      this.mSystem.newgraphOptimizer = false;
      if (this.mOptimizationLevel != 0 && var45) {
         this.mSystem.newgraphOptimizer = true;
      }

      ArrayList var66 = this.mChildren;
      boolean var6;
      if (this.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT
         && this.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var6 = false;
      } else {
         var6 = true;
      }

      this.resetChains();

      for (int var46 = 0; var46 < var9; var46++) {
         ConstraintWidget var68 = this.mChildren.get(var46);
         if (var68 instanceof WidgetContainer) {
            ((WidgetContainer)var68).layout();
         }
      }

      boolean var13 = this.optimizeFor(64);
      var45 = 0;
      boolean var11 = true;

      while (var11) {
         int var8 = var45 + 1;
         boolean var10 = var11;

         label351: {
            label350: {
               Exception var10000;
               label428: {
                  try {
                     this.mSystem.reset();
                  } catch (Exception var41) {
                     var10000 = var41;
                     boolean var10001 = false;
                     break label428;
                  }

                  var10 = var11;

                  try {
                     this.resetChains();
                  } catch (Exception var40) {
                     var10000 = var40;
                     boolean var76 = false;
                     break label428;
                  }

                  var10 = var11;

                  try {
                     this.createObjectVariables(this.mSystem);
                  } catch (Exception var39) {
                     var10000 = var39;
                     boolean var77 = false;
                     break label428;
                  }

                  for (int var48 = 0; var48 < var9; var48++) {
                     var10 = var11;

                     try {
                        this.mChildren.get(var48).createObjectVariables(this.mSystem);
                     } catch (Exception var38) {
                        var10000 = var38;
                        boolean var78 = false;
                        break label428;
                     }
                  }

                  var10 = var11;

                  try {
                     var11 = this.addChildrenToSolver(this.mSystem);
                  } catch (Exception var37) {
                     var10000 = var37;
                     boolean var79 = false;
                     break label428;
                  }

                  var10 = var11;

                  WeakReference var69;
                  try {
                     var69 = this.verticalWrapMin;
                  } catch (Exception var36) {
                     var10000 = var36;
                     boolean var80 = false;
                     break label428;
                  }

                  label319:
                  if (var69 != null) {
                     var10 = var11;

                     try {
                        if (var69.get() == null) {
                           break label319;
                        }
                     } catch (Exception var35) {
                        var10000 = var35;
                        boolean var81 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.addMinWrap(this.verticalWrapMin.get(), this.mSystem.createObjectVariable(this.mTop));
                     } catch (Exception var34) {
                        var10000 = var34;
                        boolean var82 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.verticalWrapMin = null;
                     } catch (Exception var33) {
                        var10000 = var33;
                        boolean var83 = false;
                        break label428;
                     }
                  }

                  var10 = var11;

                  try {
                     var69 = this.verticalWrapMax;
                  } catch (Exception var32) {
                     var10000 = var32;
                     boolean var84 = false;
                     break label428;
                  }

                  label302:
                  if (var69 != null) {
                     var10 = var11;

                     try {
                        if (var69.get() == null) {
                           break label302;
                        }
                     } catch (Exception var31) {
                        var10000 = var31;
                        boolean var85 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.addMaxWrap(this.verticalWrapMax.get(), this.mSystem.createObjectVariable(this.mBottom));
                     } catch (Exception var30) {
                        var10000 = var30;
                        boolean var86 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.verticalWrapMax = null;
                     } catch (Exception var29) {
                        var10000 = var29;
                        boolean var87 = false;
                        break label428;
                     }
                  }

                  var10 = var11;

                  try {
                     var69 = this.horizontalWrapMin;
                  } catch (Exception var28) {
                     var10000 = var28;
                     boolean var88 = false;
                     break label428;
                  }

                  label285:
                  if (var69 != null) {
                     var10 = var11;

                     try {
                        if (var69.get() == null) {
                           break label285;
                        }
                     } catch (Exception var27) {
                        var10000 = var27;
                        boolean var89 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.addMinWrap(this.horizontalWrapMin.get(), this.mSystem.createObjectVariable(this.mLeft));
                     } catch (Exception var26) {
                        var10000 = var26;
                        boolean var90 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.horizontalWrapMin = null;
                     } catch (Exception var25) {
                        var10000 = var25;
                        boolean var91 = false;
                        break label428;
                     }
                  }

                  var10 = var11;

                  try {
                     var69 = this.horizontalWrapMax;
                  } catch (Exception var24) {
                     var10000 = var24;
                     boolean var92 = false;
                     break label428;
                  }

                  label268:
                  if (var69 != null) {
                     var10 = var11;

                     try {
                        if (var69.get() == null) {
                           break label268;
                        }
                     } catch (Exception var23) {
                        var10000 = var23;
                        boolean var93 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.addMaxWrap(this.horizontalWrapMax.get(), this.mSystem.createObjectVariable(this.mRight));
                     } catch (Exception var22) {
                        var10000 = var22;
                        boolean var94 = false;
                        break label428;
                     }

                     var10 = var11;

                     try {
                        this.horizontalWrapMax = null;
                     } catch (Exception var21) {
                        var10000 = var21;
                        boolean var95 = false;
                        break label428;
                     }
                  }

                  var10 = var11;
                  if (!var11) {
                     break label351;
                  }

                  var10 = var11;

                  try {
                     this.mSystem.minimize();
                     break label350;
                  } catch (Exception var20) {
                     var10000 = var20;
                     boolean var96 = false;
                  }
               }

               Exception var73 = var10000;
               var73.printStackTrace();
               PrintStream var75 = System.out;
               StringBuilder var19 = new StringBuilder();
               var19.append("EXCEPTION : ");
               var19.append(var73);
               var75.println(var19.toString());
               break label351;
            }

            var10 = var11;
         }

         if (var10) {
            var10 = this.updateChildrenFromSolver(this.mSystem, Optimizer.flags);
         } else {
            this.updateFromSolver(this.mSystem, var13);

            for (int var49 = 0; var49 < var9; var49++) {
               this.mChildren.get(var49).updateFromSolver(this.mSystem, var13);
            }

            var10 = false;
         }

         if (var6 && var8 < 8 && Optimizer.flags[2]) {
            int var7 = 0;
            var45 = 0;

            for (var3 = 0; var7 < var9; var7++) {
               ConstraintWidget var74 = this.mChildren.get(var7);
               var3 = Math.max(var3, var74.mX + var74.getWidth());
               var45 = Math.max(var45, var74.mY + var74.getHeight());
            }

            var7 = Math.max(this.mMinWidth, var3);
            var3 = Math.max(this.mMinHeight, var45);
            boolean var51 = (boolean)var42;
            var11 = var10;
            if (var14 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var51 = (boolean)var42;
               var11 = var10;
               if (this.getWidth() < var7) {
                  this.setWidth(var7);
                  this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var51 = true;
                  var11 = true;
               }
            }

            var42 = var51;
            var10 = var11;
            if (var15 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var42 = var51;
               var10 = var11;
               if (this.getHeight() < var3) {
                  this.setHeight(var3);
                  this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                  var42 = 1;
                  var10 = true;
               }
            }
         }

         var45 = Math.max(this.mMinWidth, this.getWidth());
         if (var45 > this.getWidth()) {
            this.setWidth(var45);
            this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
            var42 = 1;
            var10 = true;
         }

         var45 = Math.max(this.mMinHeight, this.getHeight());
         if (var45 > this.getHeight()) {
            this.setHeight(var45);
            this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
            var42 = 1;
            var10 = true;
         }

         label227: {
            boolean var54 = (boolean)var42;
            var11 = var10;
            if (!var42) {
               boolean var57 = (boolean)var42;
               boolean var12 = var10;
               if (this.mListDimensionBehaviors[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var57 = (boolean)var42;
                  var12 = var10;
                  if (var58 > 0) {
                     var57 = (boolean)var42;
                     var12 = var10;
                     if (this.getWidth() > var58) {
                        this.mWidthMeasuredTooSmall = true;
                        this.mListDimensionBehaviors[0] = ConstraintWidget.DimensionBehaviour.FIXED;
                        this.setWidth(var58);
                        var57 = true;
                        var12 = true;
                     }
                  }
               }

               var54 = var57;
               var11 = var12;
               if (this.mListDimensionBehaviors[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
                  var54 = var57;
                  var11 = var12;
                  if (var5 > 0) {
                     var54 = var57;
                     var11 = var12;
                     if (this.getHeight() > var5) {
                        this.mHeightMeasuredTooSmall = true;
                        this.mListDimensionBehaviors[1] = ConstraintWidget.DimensionBehaviour.FIXED;
                        this.setHeight(var5);
                        var10 = true;
                        var42 = 1;
                        break label227;
                     }
                  }
               }
            }

            var10 = var11;
            var42 = var54;
         }

         if (var8 > 8) {
            var11 = false;
         } else {
            var11 = var10;
         }

         var45 = var8;
      }

      this.mChildren = var66;
      if (var42) {
         this.mListDimensionBehaviors[0] = var14;
         this.mListDimensionBehaviors[1] = var15;
      }

      this.resetSolverVariables(this.mSystem.getCache());
   }

   public long measure(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.mPaddingLeft = var8;
      this.mPaddingTop = var9;
      return this.mBasicMeasureSolver.solverMeasure(this, var1, var8, var9, var2, var3, var4, var5, var6, var7);
   }

   public boolean optimizeFor(int var1) {
      boolean var2;
      if ((this.mOptimizationLevel & var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void reset() {
      this.mSystem.reset();
      this.mPaddingLeft = 0;
      this.mPaddingRight = 0;
      this.mPaddingTop = 0;
      this.mPaddingBottom = 0;
      this.mSkipSolver = false;
      super.reset();
   }

   public void setMeasurer(BasicMeasure.Measurer var1) {
      this.mMeasurer = var1;
      this.mDependencyGraph.setMeasurer(var1);
   }

   public void setOptimizationLevel(int var1) {
      this.mOptimizationLevel = var1;
      LinearSystem.USE_DEPENDENCY_ORDERING = this.optimizeFor(512);
   }

   public void setPadding(int var1, int var2, int var3, int var4) {
      this.mPaddingLeft = var1;
      this.mPaddingTop = var2;
      this.mPaddingRight = var3;
      this.mPaddingBottom = var4;
   }

   public void setPass(int var1) {
      this.pass = var1;
   }

   public void setRtl(boolean var1) {
      this.mIsRtl = var1;
   }

   public boolean updateChildrenFromSolver(LinearSystem var1, boolean[] var2) {
      int var3 = 0;
      var2[2] = false;
      boolean var6 = this.optimizeFor(64);
      this.updateFromSolver(var1, var6);
      int var4 = this.mChildren.size();

      boolean var5;
      for (var5 = false; var3 < var4; var3++) {
         ConstraintWidget var7 = this.mChildren.get(var3);
         var7.updateFromSolver(var1, var6);
         if (var7.hasDimensionOverride()) {
            var5 = true;
         }
      }

      return var5;
   }

   @Override
   public void updateFromRuns(boolean var1, boolean var2) {
      super.updateFromRuns(var1, var2);
      int var4 = this.mChildren.size();

      for (int var3 = 0; var3 < var4; var3++) {
         this.mChildren.get(var3).updateFromRuns(var1, var2);
      }
   }

   public void updateHierarchy() {
      this.mBasicMeasureSolver.updateHierarchy(this);
   }
}

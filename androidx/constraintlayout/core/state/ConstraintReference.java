package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.state.helpers.Facade;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

public class ConstraintReference implements Reference {
   private Object key;
   float mAlpha;
   Object mBaselineToBaseline;
   Object mBaselineToBottom;
   Object mBaselineToTop;
   protected Object mBottomToBottom;
   protected Object mBottomToTop;
   private float mCircularAngle;
   Object mCircularConstraint;
   private float mCircularDistance;
   private ConstraintWidget mConstraintWidget;
   private HashMap<String, Integer> mCustomColors;
   private HashMap<String, Float> mCustomFloats;
   protected Object mEndToEnd;
   protected Object mEndToStart;
   Facade mFacade;
   float mHorizontalBias;
   int mHorizontalChainStyle;
   float mHorizontalChainWeight;
   Dimension mHorizontalDimension;
   State.Constraint mLast;
   protected Object mLeftToLeft;
   protected Object mLeftToRight;
   int mMarginBaseline;
   int mMarginBaselineGone;
   int mMarginBottom;
   int mMarginBottomGone;
   protected int mMarginEnd;
   int mMarginEndGone;
   protected int mMarginLeft;
   int mMarginLeftGone;
   protected int mMarginRight;
   int mMarginRightGone;
   protected int mMarginStart;
   int mMarginStartGone;
   int mMarginTop;
   int mMarginTopGone;
   float mPivotX;
   float mPivotY;
   protected Object mRightToLeft;
   protected Object mRightToRight;
   float mRotationX;
   float mRotationY;
   float mRotationZ;
   float mScaleX;
   float mScaleY;
   protected Object mStartToEnd;
   protected Object mStartToStart;
   final State mState;
   String mTag = null;
   protected Object mTopToBottom;
   protected Object mTopToTop;
   float mTranslationX;
   float mTranslationY;
   float mTranslationZ;
   float mVerticalBias;
   int mVerticalChainStyle;
   float mVerticalChainWeight;
   Dimension mVerticalDimension;
   private Object mView;
   int mVisibility;

   public ConstraintReference(State var1) {
      this.mFacade = null;
      this.mHorizontalChainStyle = 0;
      this.mVerticalChainStyle = 0;
      this.mHorizontalChainWeight = -1.0F;
      this.mVerticalChainWeight = -1.0F;
      this.mHorizontalBias = 0.5F;
      this.mVerticalBias = 0.5F;
      this.mMarginLeft = 0;
      this.mMarginRight = 0;
      this.mMarginStart = 0;
      this.mMarginEnd = 0;
      this.mMarginTop = 0;
      this.mMarginBottom = 0;
      this.mMarginLeftGone = 0;
      this.mMarginRightGone = 0;
      this.mMarginStartGone = 0;
      this.mMarginEndGone = 0;
      this.mMarginTopGone = 0;
      this.mMarginBottomGone = 0;
      this.mMarginBaseline = 0;
      this.mMarginBaselineGone = 0;
      this.mPivotX = Float.NaN;
      this.mPivotY = Float.NaN;
      this.mRotationX = Float.NaN;
      this.mRotationY = Float.NaN;
      this.mRotationZ = Float.NaN;
      this.mTranslationX = Float.NaN;
      this.mTranslationY = Float.NaN;
      this.mTranslationZ = Float.NaN;
      this.mAlpha = Float.NaN;
      this.mScaleX = Float.NaN;
      this.mScaleY = Float.NaN;
      this.mVisibility = 0;
      this.mLeftToLeft = null;
      this.mLeftToRight = null;
      this.mRightToLeft = null;
      this.mRightToRight = null;
      this.mStartToStart = null;
      this.mStartToEnd = null;
      this.mEndToStart = null;
      this.mEndToEnd = null;
      this.mTopToTop = null;
      this.mTopToBottom = null;
      this.mBottomToTop = null;
      this.mBottomToBottom = null;
      this.mBaselineToBaseline = null;
      this.mBaselineToTop = null;
      this.mBaselineToBottom = null;
      this.mCircularConstraint = null;
      this.mLast = null;
      this.mHorizontalDimension = Dimension.Fixed(Dimension.WRAP_DIMENSION);
      this.mVerticalDimension = Dimension.Fixed(Dimension.WRAP_DIMENSION);
      this.mCustomColors = new HashMap<>();
      this.mCustomFloats = new HashMap<>();
      this.mState = var1;
   }

   private void applyConnection(ConstraintWidget var1, Object var2, State.Constraint var3) {
      var2 = this.getTarget(var2);
      if (var2 != null) {
         int var4 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[var3.ordinal()];
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[var3.ordinal()]) {
            case 1:
               var1.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginLeft, this.mMarginLeftGone, false);
               break;
            case 2:
               var1.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginLeft, this.mMarginLeftGone, false);
               break;
            case 3:
               var1.getAnchor(ConstraintAnchor.Type.RIGHT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginRight, this.mMarginRightGone, false);
               break;
            case 4:
               var1.getAnchor(ConstraintAnchor.Type.RIGHT)
                  .connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginRight, this.mMarginRightGone, false);
               break;
            case 5:
               var1.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginStart, this.mMarginStartGone, false);
               break;
            case 6:
               var1.getAnchor(ConstraintAnchor.Type.LEFT).connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginStart, this.mMarginStartGone, false);
               break;
            case 7:
               var1.getAnchor(ConstraintAnchor.Type.RIGHT).connect(var2.getAnchor(ConstraintAnchor.Type.LEFT), this.mMarginEnd, this.mMarginEndGone, false);
               break;
            case 8:
               var1.getAnchor(ConstraintAnchor.Type.RIGHT).connect(var2.getAnchor(ConstraintAnchor.Type.RIGHT), this.mMarginEnd, this.mMarginEndGone, false);
               break;
            case 9:
               var1.getAnchor(ConstraintAnchor.Type.TOP).connect(var2.getAnchor(ConstraintAnchor.Type.TOP), this.mMarginTop, this.mMarginTopGone, false);
               break;
            case 10:
               var1.getAnchor(ConstraintAnchor.Type.TOP).connect(var2.getAnchor(ConstraintAnchor.Type.BOTTOM), this.mMarginTop, this.mMarginTopGone, false);
               break;
            case 11:
               var1.getAnchor(ConstraintAnchor.Type.BOTTOM)
                  .connect(var2.getAnchor(ConstraintAnchor.Type.TOP), this.mMarginBottom, this.mMarginBottomGone, false);
               break;
            case 12:
               var1.getAnchor(ConstraintAnchor.Type.BOTTOM)
                  .connect(var2.getAnchor(ConstraintAnchor.Type.BOTTOM), this.mMarginBottom, this.mMarginBottomGone, false);
               break;
            case 13:
               var1.immediateConnect(ConstraintAnchor.Type.BASELINE, var2, ConstraintAnchor.Type.BOTTOM, this.mMarginBaseline, this.mMarginBaselineGone);
               break;
            case 14:
               var1.immediateConnect(ConstraintAnchor.Type.BASELINE, var2, ConstraintAnchor.Type.TOP, this.mMarginBaseline, this.mMarginBaselineGone);
               break;
            case 15:
               var1.immediateConnect(ConstraintAnchor.Type.BASELINE, var2, ConstraintAnchor.Type.BASELINE, this.mMarginBaseline, this.mMarginBaselineGone);
               break;
            case 16:
               var1.connectCircularConstraint(var2, this.mCircularAngle, (int)this.mCircularDistance);
         }
      }
   }

   private void dereference() {
      this.mLeftToLeft = this.get(this.mLeftToLeft);
      this.mLeftToRight = this.get(this.mLeftToRight);
      this.mRightToLeft = this.get(this.mRightToLeft);
      this.mRightToRight = this.get(this.mRightToRight);
      this.mStartToStart = this.get(this.mStartToStart);
      this.mStartToEnd = this.get(this.mStartToEnd);
      this.mEndToStart = this.get(this.mEndToStart);
      this.mEndToEnd = this.get(this.mEndToEnd);
      this.mTopToTop = this.get(this.mTopToTop);
      this.mTopToBottom = this.get(this.mTopToBottom);
      this.mBottomToTop = this.get(this.mBottomToTop);
      this.mBottomToBottom = this.get(this.mBottomToBottom);
      this.mBaselineToBaseline = this.get(this.mBaselineToBaseline);
      this.mBaselineToTop = this.get(this.mBaselineToTop);
      this.mBaselineToBottom = this.get(this.mBaselineToBottom);
   }

   private Object get(Object var1) {
      if (var1 == null) {
         return null;
      } else {
         Object var2 = var1;
         if (!(var1 instanceof ConstraintReference)) {
            var2 = this.mState.reference(var1);
         }

         return var2;
      }
   }

   private ConstraintWidget getTarget(Object var1) {
      return var1 instanceof Reference ? ((Reference)var1).getConstraintWidget() : null;
   }

   public void addCustomColor(String var1, int var2) {
      this.mCustomColors.put(var1, var2);
   }

   public void addCustomFloat(String var1, float var2) {
      if (this.mCustomFloats == null) {
         this.mCustomFloats = new HashMap<>();
      }

      this.mCustomFloats.put(var1, var2);
   }

   public ConstraintReference alpha(float var1) {
      this.mAlpha = var1;
      return this;
   }

   @Override
   public void apply() {
      if (this.mConstraintWidget != null) {
         Facade var3 = this.mFacade;
         if (var3 != null) {
            var3.apply();
         }

         this.mHorizontalDimension.apply(this.mState, this.mConstraintWidget, 0);
         this.mVerticalDimension.apply(this.mState, this.mConstraintWidget, 1);
         this.dereference();
         this.applyConnection(this.mConstraintWidget, this.mLeftToLeft, State.Constraint.LEFT_TO_LEFT);
         this.applyConnection(this.mConstraintWidget, this.mLeftToRight, State.Constraint.LEFT_TO_RIGHT);
         this.applyConnection(this.mConstraintWidget, this.mRightToLeft, State.Constraint.RIGHT_TO_LEFT);
         this.applyConnection(this.mConstraintWidget, this.mRightToRight, State.Constraint.RIGHT_TO_RIGHT);
         this.applyConnection(this.mConstraintWidget, this.mStartToStart, State.Constraint.START_TO_START);
         this.applyConnection(this.mConstraintWidget, this.mStartToEnd, State.Constraint.START_TO_END);
         this.applyConnection(this.mConstraintWidget, this.mEndToStart, State.Constraint.END_TO_START);
         this.applyConnection(this.mConstraintWidget, this.mEndToEnd, State.Constraint.END_TO_END);
         this.applyConnection(this.mConstraintWidget, this.mTopToTop, State.Constraint.TOP_TO_TOP);
         this.applyConnection(this.mConstraintWidget, this.mTopToBottom, State.Constraint.TOP_TO_BOTTOM);
         this.applyConnection(this.mConstraintWidget, this.mBottomToTop, State.Constraint.BOTTOM_TO_TOP);
         this.applyConnection(this.mConstraintWidget, this.mBottomToBottom, State.Constraint.BOTTOM_TO_BOTTOM);
         this.applyConnection(this.mConstraintWidget, this.mBaselineToBaseline, State.Constraint.BASELINE_TO_BASELINE);
         this.applyConnection(this.mConstraintWidget, this.mBaselineToTop, State.Constraint.BASELINE_TO_TOP);
         this.applyConnection(this.mConstraintWidget, this.mBaselineToBottom, State.Constraint.BASELINE_TO_BOTTOM);
         this.applyConnection(this.mConstraintWidget, this.mCircularConstraint, State.Constraint.CIRCULAR_CONSTRAINT);
         int var2 = this.mHorizontalChainStyle;
         if (var2 != 0) {
            this.mConstraintWidget.setHorizontalChainStyle(var2);
         }

         var2 = this.mVerticalChainStyle;
         if (var2 != 0) {
            this.mConstraintWidget.setVerticalChainStyle(var2);
         }

         float var1 = this.mHorizontalChainWeight;
         if (var1 != -1.0F) {
            this.mConstraintWidget.setHorizontalWeight(var1);
         }

         var1 = this.mVerticalChainWeight;
         if (var1 != -1.0F) {
            this.mConstraintWidget.setVerticalWeight(var1);
         }

         this.mConstraintWidget.setHorizontalBiasPercent(this.mHorizontalBias);
         this.mConstraintWidget.setVerticalBiasPercent(this.mVerticalBias);
         this.mConstraintWidget.frame.pivotX = this.mPivotX;
         this.mConstraintWidget.frame.pivotY = this.mPivotY;
         this.mConstraintWidget.frame.rotationX = this.mRotationX;
         this.mConstraintWidget.frame.rotationY = this.mRotationY;
         this.mConstraintWidget.frame.rotationZ = this.mRotationZ;
         this.mConstraintWidget.frame.translationX = this.mTranslationX;
         this.mConstraintWidget.frame.translationY = this.mTranslationY;
         this.mConstraintWidget.frame.translationZ = this.mTranslationZ;
         this.mConstraintWidget.frame.scaleX = this.mScaleX;
         this.mConstraintWidget.frame.scaleY = this.mScaleY;
         this.mConstraintWidget.frame.alpha = this.mAlpha;
         this.mConstraintWidget.frame.visibility = this.mVisibility;
         this.mConstraintWidget.setVisibility(this.mVisibility);
         HashMap var9 = this.mCustomColors;
         if (var9 != null) {
            for (String var10 : var9.keySet()) {
               Integer var5 = this.mCustomColors.get(var10);
               this.mConstraintWidget.frame.setCustomAttribute(var10, 902, var5);
            }
         }

         HashMap var11 = this.mCustomFloats;
         if (var11 != null) {
            for (String var13 : var11.keySet()) {
               var1 = this.mCustomFloats.get(var13);
               this.mConstraintWidget.frame.setCustomAttribute(var13, 901, var1);
            }
         }
      }
   }

   public ConstraintReference baseline() {
      this.mLast = State.Constraint.BASELINE_TO_BASELINE;
      return this;
   }

   public ConstraintReference baselineToBaseline(Object var1) {
      this.mLast = State.Constraint.BASELINE_TO_BASELINE;
      this.mBaselineToBaseline = var1;
      return this;
   }

   public ConstraintReference baselineToBottom(Object var1) {
      this.mLast = State.Constraint.BASELINE_TO_BOTTOM;
      this.mBaselineToBottom = var1;
      return this;
   }

   public ConstraintReference baselineToTop(Object var1) {
      this.mLast = State.Constraint.BASELINE_TO_TOP;
      this.mBaselineToTop = var1;
      return this;
   }

   public ConstraintReference bias(float var1) {
      if (this.mLast == null) {
         return this;
      } else {
         label34: {
            int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[this.mLast.ordinal()];
            if (var2 != 17) {
               if (var2 == 18) {
                  break label34;
               }

               switch (var2) {
                  case 1:
                  case 2:
                  case 3:
                  case 4:
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                     break;
                  case 9:
                  case 10:
                  case 11:
                  case 12:
                     break label34;
                  default:
                     return this;
               }
            }

            this.mHorizontalBias = var1;
            return this;
         }

         this.mVerticalBias = var1;
         return this;
      }
   }

   public ConstraintReference bottom() {
      if (this.mBottomToTop != null) {
         this.mLast = State.Constraint.BOTTOM_TO_TOP;
      } else {
         this.mLast = State.Constraint.BOTTOM_TO_BOTTOM;
      }

      return this;
   }

   public ConstraintReference bottomToBottom(Object var1) {
      this.mLast = State.Constraint.BOTTOM_TO_BOTTOM;
      this.mBottomToBottom = var1;
      return this;
   }

   public ConstraintReference bottomToTop(Object var1) {
      this.mLast = State.Constraint.BOTTOM_TO_TOP;
      this.mBottomToTop = var1;
      return this;
   }

   public ConstraintReference centerHorizontally(Object var1) {
      var1 = this.get(var1);
      this.mStartToStart = var1;
      this.mEndToEnd = var1;
      this.mLast = State.Constraint.CENTER_HORIZONTALLY;
      this.mHorizontalBias = 0.5F;
      return this;
   }

   public ConstraintReference centerVertically(Object var1) {
      var1 = this.get(var1);
      this.mTopToTop = var1;
      this.mBottomToBottom = var1;
      this.mLast = State.Constraint.CENTER_VERTICALLY;
      this.mVerticalBias = 0.5F;
      return this;
   }

   public ConstraintReference circularConstraint(Object var1, float var2, float var3) {
      this.mCircularConstraint = this.get(var1);
      this.mCircularAngle = var2;
      this.mCircularDistance = var3;
      this.mLast = State.Constraint.CIRCULAR_CONSTRAINT;
      return this;
   }

   public ConstraintReference clear() {
      if (this.mLast != null) {
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[this.mLast.ordinal()]) {
            case 1:
            case 2:
               this.mLeftToLeft = null;
               this.mLeftToRight = null;
               this.mMarginLeft = 0;
               this.mMarginLeftGone = 0;
               break;
            case 3:
            case 4:
               this.mRightToLeft = null;
               this.mRightToRight = null;
               this.mMarginRight = 0;
               this.mMarginRightGone = 0;
               break;
            case 5:
            case 6:
               this.mStartToStart = null;
               this.mStartToEnd = null;
               this.mMarginStart = 0;
               this.mMarginStartGone = 0;
               break;
            case 7:
            case 8:
               this.mEndToStart = null;
               this.mEndToEnd = null;
               this.mMarginEnd = 0;
               this.mMarginEndGone = 0;
               break;
            case 9:
            case 10:
               this.mTopToTop = null;
               this.mTopToBottom = null;
               this.mMarginTop = 0;
               this.mMarginTopGone = 0;
               break;
            case 11:
            case 12:
               this.mBottomToTop = null;
               this.mBottomToBottom = null;
               this.mMarginBottom = 0;
               this.mMarginBottomGone = 0;
            case 13:
            case 14:
            default:
               break;
            case 15:
               this.mBaselineToBaseline = null;
               break;
            case 16:
               this.mCircularConstraint = null;
         }
      } else {
         this.mLeftToLeft = null;
         this.mLeftToRight = null;
         this.mMarginLeft = 0;
         this.mRightToLeft = null;
         this.mRightToRight = null;
         this.mMarginRight = 0;
         this.mStartToStart = null;
         this.mStartToEnd = null;
         this.mMarginStart = 0;
         this.mEndToStart = null;
         this.mEndToEnd = null;
         this.mMarginEnd = 0;
         this.mTopToTop = null;
         this.mTopToBottom = null;
         this.mMarginTop = 0;
         this.mBottomToTop = null;
         this.mBottomToBottom = null;
         this.mMarginBottom = 0;
         this.mBaselineToBaseline = null;
         this.mCircularConstraint = null;
         this.mHorizontalBias = 0.5F;
         this.mVerticalBias = 0.5F;
         this.mMarginLeftGone = 0;
         this.mMarginRightGone = 0;
         this.mMarginStartGone = 0;
         this.mMarginEndGone = 0;
         this.mMarginTopGone = 0;
         this.mMarginBottomGone = 0;
      }

      return this;
   }

   public ConstraintReference clearHorizontal() {
      this.start().clear();
      this.end().clear();
      this.left().clear();
      this.right().clear();
      return this;
   }

   public ConstraintReference clearVertical() {
      this.top().clear();
      this.baseline().clear();
      this.bottom().clear();
      return this;
   }

   public ConstraintWidget createConstraintWidget() {
      return new ConstraintWidget(this.getWidth().getValue(), this.getHeight().getValue());
   }

   public ConstraintReference end() {
      if (this.mEndToStart != null) {
         this.mLast = State.Constraint.END_TO_START;
      } else {
         this.mLast = State.Constraint.END_TO_END;
      }

      return this;
   }

   public ConstraintReference endToEnd(Object var1) {
      this.mLast = State.Constraint.END_TO_END;
      this.mEndToEnd = var1;
      return this;
   }

   public ConstraintReference endToStart(Object var1) {
      this.mLast = State.Constraint.END_TO_START;
      this.mEndToStart = var1;
      return this;
   }

   public float getAlpha() {
      return this.mAlpha;
   }

   @Override
   public ConstraintWidget getConstraintWidget() {
      if (this.mConstraintWidget == null) {
         ConstraintWidget var1 = this.createConstraintWidget();
         this.mConstraintWidget = var1;
         var1.setCompanionWidget(this.mView);
      }

      return this.mConstraintWidget;
   }

   @Override
   public Facade getFacade() {
      return this.mFacade;
   }

   public Dimension getHeight() {
      return this.mVerticalDimension;
   }

   public int getHorizontalChainStyle() {
      return this.mHorizontalChainStyle;
   }

   public float getHorizontalChainWeight() {
      return this.mHorizontalChainWeight;
   }

   @Override
   public Object getKey() {
      return this.key;
   }

   public float getPivotX() {
      return this.mPivotX;
   }

   public float getPivotY() {
      return this.mPivotY;
   }

   public float getRotationX() {
      return this.mRotationX;
   }

   public float getRotationY() {
      return this.mRotationY;
   }

   public float getRotationZ() {
      return this.mRotationZ;
   }

   public float getScaleX() {
      return this.mScaleX;
   }

   public float getScaleY() {
      return this.mScaleY;
   }

   public String getTag() {
      return this.mTag;
   }

   public float getTranslationX() {
      return this.mTranslationX;
   }

   public float getTranslationY() {
      return this.mTranslationY;
   }

   public float getTranslationZ() {
      return this.mTranslationZ;
   }

   public int getVerticalChainStyle(int var1) {
      return this.mVerticalChainStyle;
   }

   public float getVerticalChainWeight() {
      return this.mVerticalChainWeight;
   }

   public Object getView() {
      return this.mView;
   }

   public Dimension getWidth() {
      return this.mHorizontalDimension;
   }

   public ConstraintReference height(Dimension var1) {
      return this.setHeight(var1);
   }

   public ConstraintReference horizontalBias(float var1) {
      this.mHorizontalBias = var1;
      return this;
   }

   public ConstraintReference left() {
      if (this.mLeftToLeft != null) {
         this.mLast = State.Constraint.LEFT_TO_LEFT;
      } else {
         this.mLast = State.Constraint.LEFT_TO_RIGHT;
      }

      return this;
   }

   public ConstraintReference leftToLeft(Object var1) {
      this.mLast = State.Constraint.LEFT_TO_LEFT;
      this.mLeftToLeft = var1;
      return this;
   }

   public ConstraintReference leftToRight(Object var1) {
      this.mLast = State.Constraint.LEFT_TO_RIGHT;
      this.mLeftToRight = var1;
      return this;
   }

   public ConstraintReference margin(int var1) {
      if (this.mLast != null) {
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[this.mLast.ordinal()]) {
            case 1:
            case 2:
               this.mMarginLeft = var1;
               break;
            case 3:
            case 4:
               this.mMarginRight = var1;
               break;
            case 5:
            case 6:
               this.mMarginStart = var1;
               break;
            case 7:
            case 8:
               this.mMarginEnd = var1;
               break;
            case 9:
            case 10:
               this.mMarginTop = var1;
               break;
            case 11:
            case 12:
               this.mMarginBottom = var1;
               break;
            case 13:
            case 14:
            case 15:
               this.mMarginBaseline = var1;
            case 16:
               this.mCircularDistance = (float)var1;
         }
      } else {
         this.mMarginLeft = var1;
         this.mMarginRight = var1;
         this.mMarginStart = var1;
         this.mMarginEnd = var1;
         this.mMarginTop = var1;
         this.mMarginBottom = var1;
      }

      return this;
   }

   public ConstraintReference margin(Object var1) {
      return this.margin(this.mState.convertDimension(var1));
   }

   public ConstraintReference marginGone(int var1) {
      if (this.mLast != null) {
         switch (<unrepresentable>.$SwitchMap$androidx$constraintlayout$core$state$State$Constraint[this.mLast.ordinal()]) {
            case 1:
            case 2:
               this.mMarginLeftGone = var1;
               break;
            case 3:
            case 4:
               this.mMarginRightGone = var1;
               break;
            case 5:
            case 6:
               this.mMarginStartGone = var1;
               break;
            case 7:
            case 8:
               this.mMarginEndGone = var1;
               break;
            case 9:
            case 10:
               this.mMarginTopGone = var1;
               break;
            case 11:
            case 12:
               this.mMarginBottomGone = var1;
               break;
            case 13:
            case 14:
            case 15:
               this.mMarginBaselineGone = var1;
         }
      } else {
         this.mMarginLeftGone = var1;
         this.mMarginRightGone = var1;
         this.mMarginStartGone = var1;
         this.mMarginEndGone = var1;
         this.mMarginTopGone = var1;
         this.mMarginBottomGone = var1;
      }

      return this;
   }

   public ConstraintReference marginGone(Object var1) {
      return this.marginGone(this.mState.convertDimension(var1));
   }

   public ConstraintReference pivotX(float var1) {
      this.mPivotX = var1;
      return this;
   }

   public ConstraintReference pivotY(float var1) {
      this.mPivotY = var1;
      return this;
   }

   public ConstraintReference right() {
      if (this.mRightToLeft != null) {
         this.mLast = State.Constraint.RIGHT_TO_LEFT;
      } else {
         this.mLast = State.Constraint.RIGHT_TO_RIGHT;
      }

      return this;
   }

   public ConstraintReference rightToLeft(Object var1) {
      this.mLast = State.Constraint.RIGHT_TO_LEFT;
      this.mRightToLeft = var1;
      return this;
   }

   public ConstraintReference rightToRight(Object var1) {
      this.mLast = State.Constraint.RIGHT_TO_RIGHT;
      this.mRightToRight = var1;
      return this;
   }

   public ConstraintReference rotationX(float var1) {
      this.mRotationX = var1;
      return this;
   }

   public ConstraintReference rotationY(float var1) {
      this.mRotationY = var1;
      return this;
   }

   public ConstraintReference rotationZ(float var1) {
      this.mRotationZ = var1;
      return this;
   }

   public ConstraintReference scaleX(float var1) {
      this.mScaleX = var1;
      return this;
   }

   public ConstraintReference scaleY(float var1) {
      this.mScaleY = var1;
      return this;
   }

   @Override
   public void setConstraintWidget(ConstraintWidget var1) {
      if (var1 != null) {
         this.mConstraintWidget = var1;
         var1.setCompanionWidget(this.mView);
      }
   }

   public void setFacade(Facade var1) {
      this.mFacade = var1;
      if (var1 != null) {
         this.setConstraintWidget(var1.getConstraintWidget());
      }
   }

   public ConstraintReference setHeight(Dimension var1) {
      this.mVerticalDimension = var1;
      return this;
   }

   public void setHorizontalChainStyle(int var1) {
      this.mHorizontalChainStyle = var1;
   }

   public void setHorizontalChainWeight(float var1) {
      this.mHorizontalChainWeight = var1;
   }

   @Override
   public void setKey(Object var1) {
      this.key = var1;
   }

   public void setTag(String var1) {
      this.mTag = var1;
   }

   public void setVerticalChainStyle(int var1) {
      this.mVerticalChainStyle = var1;
   }

   public void setVerticalChainWeight(float var1) {
      this.mVerticalChainWeight = var1;
   }

   public void setView(Object var1) {
      this.mView = var1;
      ConstraintWidget var2 = this.mConstraintWidget;
      if (var2 != null) {
         var2.setCompanionWidget(var1);
      }
   }

   public ConstraintReference setWidth(Dimension var1) {
      this.mHorizontalDimension = var1;
      return this;
   }

   public ConstraintReference start() {
      if (this.mStartToStart != null) {
         this.mLast = State.Constraint.START_TO_START;
      } else {
         this.mLast = State.Constraint.START_TO_END;
      }

      return this;
   }

   public ConstraintReference startToEnd(Object var1) {
      this.mLast = State.Constraint.START_TO_END;
      this.mStartToEnd = var1;
      return this;
   }

   public ConstraintReference startToStart(Object var1) {
      this.mLast = State.Constraint.START_TO_START;
      this.mStartToStart = var1;
      return this;
   }

   public ConstraintReference top() {
      if (this.mTopToTop != null) {
         this.mLast = State.Constraint.TOP_TO_TOP;
      } else {
         this.mLast = State.Constraint.TOP_TO_BOTTOM;
      }

      return this;
   }

   public ConstraintReference topToBottom(Object var1) {
      this.mLast = State.Constraint.TOP_TO_BOTTOM;
      this.mTopToBottom = var1;
      return this;
   }

   public ConstraintReference topToTop(Object var1) {
      this.mLast = State.Constraint.TOP_TO_TOP;
      this.mTopToTop = var1;
      return this;
   }

   public ConstraintReference translationX(float var1) {
      this.mTranslationX = var1;
      return this;
   }

   public ConstraintReference translationY(float var1) {
      this.mTranslationY = var1;
      return this;
   }

   public ConstraintReference translationZ(float var1) {
      this.mTranslationZ = var1;
      return this;
   }

   public void validate() throws ConstraintReference.IncorrectConstraintException {
      ArrayList var1 = new ArrayList();
      if (this.mLeftToLeft != null && this.mLeftToRight != null) {
         var1.add("LeftToLeft and LeftToRight both defined");
      }

      if (this.mRightToLeft != null && this.mRightToRight != null) {
         var1.add("RightToLeft and RightToRight both defined");
      }

      if (this.mStartToStart != null && this.mStartToEnd != null) {
         var1.add("StartToStart and StartToEnd both defined");
      }

      if (this.mEndToStart != null && this.mEndToEnd != null) {
         var1.add("EndToStart and EndToEnd both defined");
      }

      if ((this.mLeftToLeft != null || this.mLeftToRight != null || this.mRightToLeft != null || this.mRightToRight != null)
         && (this.mStartToStart != null || this.mStartToEnd != null || this.mEndToStart != null || this.mEndToEnd != null)) {
         var1.add("Both left/right and start/end constraints defined");
      }

      if (var1.size() > 0) {
         throw new ConstraintReference.IncorrectConstraintException(var1);
      }
   }

   public ConstraintReference verticalBias(float var1) {
      this.mVerticalBias = var1;
      return this;
   }

   public ConstraintReference visibility(int var1) {
      this.mVisibility = var1;
      return this;
   }

   public ConstraintReference width(Dimension var1) {
      return this.setWidth(var1);
   }

   public interface ConstraintReferenceFactory {
      ConstraintReference create(State var1);
   }

   static class IncorrectConstraintException extends Exception {
      private final ArrayList<String> mErrors;

      public IncorrectConstraintException(ArrayList<String> var1) {
         this.mErrors = var1;
      }

      public ArrayList<String> getErrors() {
         return this.mErrors;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("IncorrectConstraintException: ");
         var1.append(this.mErrors.toString());
         return var1.toString();
      }
   }
}

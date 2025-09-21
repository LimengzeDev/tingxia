package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.core.widgets.Flow;
import androidx.constraintlayout.core.widgets.Guideline;
import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.Placeholder;
import androidx.constraintlayout.core.widgets.VirtualLayout;
import androidx.constraintlayout.motion.utils.StopLogic;
import androidx.constraintlayout.motion.utils.ViewState;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.R;
import androidx.core.view.NestedScrollingParent3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class MotionLayout extends ConstraintLayout implements NestedScrollingParent3 {
   private static final boolean DEBUG = false;
   public static final int DEBUG_SHOW_NONE = 0;
   public static final int DEBUG_SHOW_PATH = 2;
   public static final int DEBUG_SHOW_PROGRESS = 1;
   private static final float EPSILON = 1.0E-5F;
   public static boolean IS_IN_EDIT_MODE;
   static final int MAX_KEY_FRAMES = 50;
   static final String TAG = "MotionLayout";
   public static final int TOUCH_UP_COMPLETE = 0;
   public static final int TOUCH_UP_COMPLETE_TO_END = 2;
   public static final int TOUCH_UP_COMPLETE_TO_START = 1;
   public static final int TOUCH_UP_DECELERATE = 4;
   public static final int TOUCH_UP_DECELERATE_AND_COMPLETE = 5;
   public static final int TOUCH_UP_NEVER_TO_END = 7;
   public static final int TOUCH_UP_NEVER_TO_START = 6;
   public static final int TOUCH_UP_STOP = 3;
   public static final int VELOCITY_LAYOUT = 1;
   public static final int VELOCITY_POST_LAYOUT = 0;
   public static final int VELOCITY_STATIC_LAYOUT = 3;
   public static final int VELOCITY_STATIC_POST_LAYOUT = 2;
   boolean firstDown;
   private float lastPos;
   private float lastY;
   private long mAnimationStartTime;
   private int mBeginState;
   private RectF mBoundsCheck;
   int mCurrentState;
   int mDebugPath;
   private MotionLayout.DecelerateInterpolator mDecelerateLogic;
   private ArrayList<MotionHelper> mDecoratorsHelpers;
   private boolean mDelayedApply;
   private DesignTool mDesignTool;
   MotionLayout.DevModeDraw mDevModeDraw;
   private int mEndState;
   int mEndWrapHeight;
   int mEndWrapWidth;
   HashMap<View, MotionController> mFrameArrayList;
   private int mFrames;
   int mHeightMeasureMode;
   private boolean mInLayout;
   private boolean mInRotation;
   boolean mInTransition;
   boolean mIndirectTransition;
   private boolean mInteractionEnabled;
   Interpolator mInterpolator;
   private Matrix mInverseMatrix;
   boolean mIsAnimating;
   private boolean mKeepAnimating;
   private KeyCache mKeyCache;
   private long mLastDrawTime;
   private float mLastFps;
   private int mLastHeightMeasureSpec;
   int mLastLayoutHeight;
   int mLastLayoutWidth;
   float mLastVelocity;
   private int mLastWidthMeasureSpec;
   private float mListenerPosition;
   private int mListenerState;
   protected boolean mMeasureDuringTransition;
   MotionLayout.Model mModel;
   private boolean mNeedsFireTransitionCompleted;
   int mOldHeight;
   int mOldWidth;
   private Runnable mOnComplete;
   private ArrayList<MotionHelper> mOnHideHelpers;
   private ArrayList<MotionHelper> mOnShowHelpers;
   float mPostInterpolationPosition;
   HashMap<View, ViewState> mPreRotate;
   private int mPreRotateHeight;
   private int mPreRotateWidth;
   private int mPreviouseRotation;
   Interpolator mProgressInterpolator = null;
   private View mRegionView;
   int mRotatMode;
   MotionScene mScene;
   private int[] mScheduledTransitionTo;
   int mScheduledTransitions;
   float mScrollTargetDT;
   float mScrollTargetDX;
   float mScrollTargetDY;
   long mScrollTargetTime;
   int mStartWrapHeight;
   int mStartWrapWidth;
   private MotionLayout.StateCache mStateCache;
   private StopLogic mStopLogic;
   Rect mTempRect;
   private boolean mTemporalInterpolator;
   ArrayList<Integer> mTransitionCompleted;
   private float mTransitionDuration;
   float mTransitionGoalPosition;
   private boolean mTransitionInstantly;
   float mTransitionLastPosition;
   private long mTransitionLastTime;
   private MotionLayout.TransitionListener mTransitionListener;
   private CopyOnWriteArrayList<MotionLayout.TransitionListener> mTransitionListeners;
   float mTransitionPosition;
   MotionLayout.TransitionState mTransitionState;
   boolean mUndergoingMotion;
   int mWidthMeasureMode;

   public MotionLayout(Context var1) {
      super(var1);
      this.mLastVelocity = 0.0F;
      this.mBeginState = -1;
      this.mCurrentState = -1;
      this.mEndState = -1;
      this.mLastWidthMeasureSpec = 0;
      this.mLastHeightMeasureSpec = 0;
      this.mInteractionEnabled = true;
      this.mFrameArrayList = new HashMap<>();
      this.mAnimationStartTime = 0L;
      this.mTransitionDuration = 1.0F;
      this.mTransitionPosition = 0.0F;
      this.mTransitionLastPosition = 0.0F;
      this.mTransitionGoalPosition = 0.0F;
      this.mInTransition = false;
      this.mIndirectTransition = false;
      this.mDebugPath = 0;
      this.mTemporalInterpolator = false;
      this.mStopLogic = new StopLogic();
      this.mDecelerateLogic = new MotionLayout.DecelerateInterpolator(this);
      this.firstDown = true;
      this.mUndergoingMotion = false;
      this.mKeepAnimating = false;
      this.mOnShowHelpers = null;
      this.mOnHideHelpers = null;
      this.mDecoratorsHelpers = null;
      this.mTransitionListeners = null;
      this.mFrames = 0;
      this.mLastDrawTime = -1L;
      this.mLastFps = 0.0F;
      this.mListenerState = 0;
      this.mListenerPosition = 0.0F;
      this.mIsAnimating = false;
      this.mMeasureDuringTransition = false;
      this.mKeyCache = new KeyCache();
      this.mInLayout = false;
      this.mOnComplete = null;
      this.mScheduledTransitionTo = null;
      this.mScheduledTransitions = 0;
      this.mInRotation = false;
      this.mRotatMode = 0;
      this.mPreRotate = new HashMap<>();
      this.mTempRect = new Rect();
      this.mDelayedApply = false;
      this.mTransitionState = MotionLayout.TransitionState.UNDEFINED;
      this.mModel = new MotionLayout.Model(this);
      this.mNeedsFireTransitionCompleted = false;
      this.mBoundsCheck = new RectF();
      this.mRegionView = null;
      this.mInverseMatrix = null;
      this.mTransitionCompleted = new ArrayList<>();
      this.init(null);
   }

   public MotionLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mLastVelocity = 0.0F;
      this.mBeginState = -1;
      this.mCurrentState = -1;
      this.mEndState = -1;
      this.mLastWidthMeasureSpec = 0;
      this.mLastHeightMeasureSpec = 0;
      this.mInteractionEnabled = true;
      this.mFrameArrayList = new HashMap<>();
      this.mAnimationStartTime = 0L;
      this.mTransitionDuration = 1.0F;
      this.mTransitionPosition = 0.0F;
      this.mTransitionLastPosition = 0.0F;
      this.mTransitionGoalPosition = 0.0F;
      this.mInTransition = false;
      this.mIndirectTransition = false;
      this.mDebugPath = 0;
      this.mTemporalInterpolator = false;
      this.mStopLogic = new StopLogic();
      this.mDecelerateLogic = new MotionLayout.DecelerateInterpolator(this);
      this.firstDown = true;
      this.mUndergoingMotion = false;
      this.mKeepAnimating = false;
      this.mOnShowHelpers = null;
      this.mOnHideHelpers = null;
      this.mDecoratorsHelpers = null;
      this.mTransitionListeners = null;
      this.mFrames = 0;
      this.mLastDrawTime = -1L;
      this.mLastFps = 0.0F;
      this.mListenerState = 0;
      this.mListenerPosition = 0.0F;
      this.mIsAnimating = false;
      this.mMeasureDuringTransition = false;
      this.mKeyCache = new KeyCache();
      this.mInLayout = false;
      this.mOnComplete = null;
      this.mScheduledTransitionTo = null;
      this.mScheduledTransitions = 0;
      this.mInRotation = false;
      this.mRotatMode = 0;
      this.mPreRotate = new HashMap<>();
      this.mTempRect = new Rect();
      this.mDelayedApply = false;
      this.mTransitionState = MotionLayout.TransitionState.UNDEFINED;
      this.mModel = new MotionLayout.Model(this);
      this.mNeedsFireTransitionCompleted = false;
      this.mBoundsCheck = new RectF();
      this.mRegionView = null;
      this.mInverseMatrix = null;
      this.mTransitionCompleted = new ArrayList<>();
      this.init(var2);
   }

   public MotionLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mLastVelocity = 0.0F;
      this.mBeginState = -1;
      this.mCurrentState = -1;
      this.mEndState = -1;
      this.mLastWidthMeasureSpec = 0;
      this.mLastHeightMeasureSpec = 0;
      this.mInteractionEnabled = true;
      this.mFrameArrayList = new HashMap<>();
      this.mAnimationStartTime = 0L;
      this.mTransitionDuration = 1.0F;
      this.mTransitionPosition = 0.0F;
      this.mTransitionLastPosition = 0.0F;
      this.mTransitionGoalPosition = 0.0F;
      this.mInTransition = false;
      this.mIndirectTransition = false;
      this.mDebugPath = 0;
      this.mTemporalInterpolator = false;
      this.mStopLogic = new StopLogic();
      this.mDecelerateLogic = new MotionLayout.DecelerateInterpolator(this);
      this.firstDown = true;
      this.mUndergoingMotion = false;
      this.mKeepAnimating = false;
      this.mOnShowHelpers = null;
      this.mOnHideHelpers = null;
      this.mDecoratorsHelpers = null;
      this.mTransitionListeners = null;
      this.mFrames = 0;
      this.mLastDrawTime = -1L;
      this.mLastFps = 0.0F;
      this.mListenerState = 0;
      this.mListenerPosition = 0.0F;
      this.mIsAnimating = false;
      this.mMeasureDuringTransition = false;
      this.mKeyCache = new KeyCache();
      this.mInLayout = false;
      this.mOnComplete = null;
      this.mScheduledTransitionTo = null;
      this.mScheduledTransitions = 0;
      this.mInRotation = false;
      this.mRotatMode = 0;
      this.mPreRotate = new HashMap<>();
      this.mTempRect = new Rect();
      this.mDelayedApply = false;
      this.mTransitionState = MotionLayout.TransitionState.UNDEFINED;
      this.mModel = new MotionLayout.Model(this);
      this.mNeedsFireTransitionCompleted = false;
      this.mBoundsCheck = new RectF();
      this.mRegionView = null;
      this.mInverseMatrix = null;
      this.mTransitionCompleted = new ArrayList<>();
      this.init(var2);
   }

   private boolean callTransformedTouchEvent(View var1, MotionEvent var2, float var3, float var4) {
      Matrix var6 = var1.getMatrix();
      if (var6.isIdentity()) {
         var2.offsetLocation(var3, var4);
         boolean var8 = var1.onTouchEvent(var2);
         var2.offsetLocation(-var3, -var4);
         return var8;
      } else {
         var2 = MotionEvent.obtain(var2);
         var2.offsetLocation(var3, var4);
         if (this.mInverseMatrix == null) {
            this.mInverseMatrix = new Matrix();
         }

         var6.invert(this.mInverseMatrix);
         var2.transform(this.mInverseMatrix);
         boolean var5 = var1.onTouchEvent(var2);
         var2.recycle();
         return var5;
      }
   }

   private void checkStructure() {
      MotionScene var3 = this.mScene;
      if (var3 == null) {
         Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
      } else {
         int var1 = var3.getStartId();
         var3 = this.mScene;
         this.checkStructure(var1, var3.getConstraintSet(var3.getStartId()));
         SparseIntArray var11 = new SparseIntArray();
         SparseIntArray var5 = new SparseIntArray();

         for (MotionScene.Transition var6 : this.mScene.getDefinedTransitions()) {
            if (var6 == this.mScene.mCurrentTransition) {
               Log.v("MotionLayout", "CHECK: CURRENT");
            }

            this.checkStructure(var6);
            var1 = var6.getStartConstraintSetId();
            int var2 = var6.getEndConstraintSetId();
            String var12 = Debug.getName(this.getContext(), var1);
            String var7 = Debug.getName(this.getContext(), var2);
            if (var11.get(var1) == var2) {
               StringBuilder var8 = new StringBuilder();
               var8.append("CHECK: two transitions with the same start and end ");
               var8.append(var12);
               var8.append("->");
               var8.append(var7);
               Log.e("MotionLayout", var8.toString());
            }

            if (var5.get(var2) == var1) {
               StringBuilder var15 = new StringBuilder();
               var15.append("CHECK: you can't have reverse transitions");
               var15.append(var12);
               var15.append("->");
               var15.append(var7);
               Log.e("MotionLayout", var15.toString());
            }

            var11.put(var1, var2);
            var5.put(var2, var1);
            if (this.mScene.getConstraintSet(var1) == null) {
               StringBuilder var13 = new StringBuilder();
               var13.append(" no such constraintSetStart ");
               var13.append(var12);
               Log.e("MotionLayout", var13.toString());
            }

            if (this.mScene.getConstraintSet(var2) == null) {
               StringBuilder var14 = new StringBuilder();
               var14.append(" no such constraintSetEnd ");
               var14.append(var12);
               Log.e("MotionLayout", var14.toString());
            }
         }
      }
   }

   private void checkStructure(int var1, ConstraintSet var2) {
      String var6 = Debug.getName(this.getContext(), var1);
      int var4 = this.getChildCount();
      int var3 = 0;

      for (int var10 = 0; var10 < var4; var10++) {
         View var7 = this.getChildAt(var10);
         int var5 = var7.getId();
         if (var5 == -1) {
            StringBuilder var8 = new StringBuilder();
            var8.append("CHECK: ");
            var8.append(var6);
            var8.append(" ALL VIEWS SHOULD HAVE ID's ");
            var8.append(var7.getClass().getName());
            var8.append(" does not!");
            Log.w("MotionLayout", var8.toString());
         }

         if (var2.getConstraint(var5) == null) {
            StringBuilder var14 = new StringBuilder();
            var14.append("CHECK: ");
            var14.append(var6);
            var14.append(" NO CONSTRAINTS for ");
            var14.append(Debug.getName(var7));
            Log.w("MotionLayout", var14.toString());
         }
      }

      int[] var13 = var2.getKnownIds();

      for (int var11 = var3; var11 < var13.length; var11++) {
         var3 = var13[var11];
         String var15 = Debug.getName(this.getContext(), var3);
         if (this.findViewById(var13[var11]) == null) {
            StringBuilder var9 = new StringBuilder();
            var9.append("CHECK: ");
            var9.append(var6);
            var9.append(" NO View matches id ");
            var9.append(var15);
            Log.w("MotionLayout", var9.toString());
         }

         if (var2.getHeight(var3) == -1) {
            StringBuilder var16 = new StringBuilder();
            var16.append("CHECK: ");
            var16.append(var6);
            var16.append("(");
            var16.append(var15);
            var16.append(") no LAYOUT_HEIGHT");
            Log.w("MotionLayout", var16.toString());
         }

         if (var2.getWidth(var3) == -1) {
            StringBuilder var17 = new StringBuilder();
            var17.append("CHECK: ");
            var17.append(var6);
            var17.append("(");
            var17.append(var15);
            var17.append(") no LAYOUT_HEIGHT");
            Log.w("MotionLayout", var17.toString());
         }
      }
   }

   private void checkStructure(MotionScene.Transition var1) {
      if (var1.getStartConstraintSetId() == var1.getEndConstraintSetId()) {
         Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
      }
   }

   private void computeCurrentPositions() {
      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         View var4 = this.getChildAt(var1);
         MotionController var3 = this.mFrameArrayList.get(var4);
         if (var3 != null) {
            var3.setStartCurrentState(var4);
         }
      }
   }

   private void debugPos() {
      for (int var1 = 0; var1 < this.getChildCount(); var1++) {
         View var3 = this.getChildAt(var1);
         StringBuilder var2 = new StringBuilder();
         var2.append(" ");
         var2.append(Debug.getLocation());
         var2.append(" ");
         var2.append(Debug.getName(this));
         var2.append(" ");
         var2.append(Debug.getName(this.getContext(), this.mCurrentState));
         var2.append(" ");
         var2.append(Debug.getName(var3));
         var2.append(var3.getLeft());
         var2.append(" ");
         var2.append(var3.getTop());
         Log.v("MotionLayout", var2.toString());
      }
   }

   private void evaluateLayout() {
      float var3 = Math.signum(this.mTransitionGoalPosition - this.mTransitionLastPosition);
      long var7 = this.getNanoTime();
      Interpolator var9 = this.mInterpolator;
      float var1;
      if (!(var9 instanceof StopLogic)) {
         var1 = (float)(var7 - this.mTransitionLastTime) * var3 * 1.0E-9F / this.mTransitionDuration;
      } else {
         var1 = 0.0F;
      }

      float var2 = this.mTransitionLastPosition + var1;
      if (this.mTransitionInstantly) {
         var2 = this.mTransitionGoalPosition;
      }

      byte var5 = 0;
      float var18;
      int var6 = (var18 = var3 - 0.0F) == 0.0F ? 0 : (var18 < 0.0F ? -1 : 1);
      boolean var4;
      if ((var6 <= 0 || !(var2 >= this.mTransitionGoalPosition)) && (!(var3 <= 0.0F) || !(var2 <= this.mTransitionGoalPosition))) {
         var4 = 0;
      } else {
         var2 = this.mTransitionGoalPosition;
         var4 = 1;
      }

      var1 = var2;
      if (var9 != null) {
         var1 = var2;
         if (!var4) {
            if (this.mTemporalInterpolator) {
               var1 = var9.getInterpolation((float)(var7 - this.mAnimationStartTime) * 1.0E-9F);
            } else {
               var1 = var9.getInterpolation(var2);
            }
         }
      }

      label79: {
         if (var6 <= 0 || !(var1 >= this.mTransitionGoalPosition)) {
            var2 = var1;
            if (!(var3 <= 0.0F)) {
               break label79;
            }

            var2 = var1;
            if (!(var1 <= this.mTransitionGoalPosition)) {
               break label79;
            }
         }

         var2 = this.mTransitionGoalPosition;
      }

      this.mPostInterpolationPosition = var2;
      var6 = this.getChildCount();
      var7 = this.getNanoTime();
      var9 = this.mProgressInterpolator;
      if (var9 == null) {
         var4 = var5;
      } else {
         var2 = var9.getInterpolation(var2);
         var4 = var5;
      }

      for (; var4 < var6; var4++) {
         View var17 = this.getChildAt(var4);
         MotionController var10 = this.mFrameArrayList.get(var17);
         if (var10 != null) {
            var10.interpolate(var17, var2, var7, this.mKeyCache);
         }
      }

      if (this.mMeasureDuringTransition) {
         this.requestLayout();
      }
   }

   private void fireTransitionChange() {
      if (this.mTransitionListener == null) {
         CopyOnWriteArrayList var2 = this.mTransitionListeners;
         if (var2 == null || var2.isEmpty()) {
            return;
         }
      }

      if (this.mListenerPosition != this.mTransitionPosition) {
         if (this.mListenerState != -1) {
            MotionLayout.TransitionListener var3 = this.mTransitionListener;
            if (var3 != null) {
               var3.onTransitionStarted(this, this.mBeginState, this.mEndState);
            }

            CopyOnWriteArrayList var4 = this.mTransitionListeners;
            if (var4 != null) {
               Iterator var5 = var4.iterator();

               while (var5.hasNext()) {
                  ((MotionLayout.TransitionListener)var5.next()).onTransitionStarted(this, this.mBeginState, this.mEndState);
               }
            }

            this.mIsAnimating = true;
         }

         this.mListenerState = -1;
         float var1 = this.mTransitionPosition;
         this.mListenerPosition = var1;
         MotionLayout.TransitionListener var6 = this.mTransitionListener;
         if (var6 != null) {
            var6.onTransitionChange(this, this.mBeginState, this.mEndState, var1);
         }

         CopyOnWriteArrayList var7 = this.mTransitionListeners;
         if (var7 != null) {
            Iterator var8 = var7.iterator();

            while (var8.hasNext()) {
               ((MotionLayout.TransitionListener)var8.next()).onTransitionChange(this, this.mBeginState, this.mEndState, this.mTransitionPosition);
            }
         }

         this.mIsAnimating = true;
      }
   }

   private void fireTransitionStarted(MotionLayout var1, int var2, int var3) {
      MotionLayout.TransitionListener var4 = this.mTransitionListener;
      if (var4 != null) {
         var4.onTransitionStarted(this, var2, var3);
      }

      CopyOnWriteArrayList var5 = this.mTransitionListeners;
      if (var5 != null) {
         Iterator var6 = var5.iterator();

         while (var6.hasNext()) {
            ((MotionLayout.TransitionListener)var6.next()).onTransitionStarted(var1, var2, var3);
         }
      }
   }

   private boolean handlesTouchEvent(float var1, float var2, View var3, MotionEvent var4) {
      boolean var7;
      boolean var10;
      label33: {
         var10 = var3 instanceof ViewGroup;
         var7 = true;
         if (var10) {
            ViewGroup var9 = (ViewGroup)var3;

            for (int var5 = var9.getChildCount() - 1; var5 >= 0; var5--) {
               View var8 = var9.getChildAt(var5);
               if (this.handlesTouchEvent(
                  (float)var8.getLeft() + var1 - (float)var3.getScrollX(), (float)var8.getTop() + var2 - (float)var3.getScrollY(), var8, var4
               )) {
                  var10 = true;
                  break label33;
               }
            }
         }

         var10 = false;
      }

      if (!var10) {
         this.mBoundsCheck.set(var1, var2, (float)var3.getRight() + var1 - (float)var3.getLeft(), (float)var3.getBottom() + var2 - (float)var3.getTop());
         if ((var4.getAction() != 0 || this.mBoundsCheck.contains(var4.getX(), var4.getY())) && this.callTransformedTouchEvent(var3, var4, -var1, -var2)) {
            var10 = var7;
         }
      }

      return var10;
   }

   private void init(AttributeSet var1) {
      IS_IN_EDIT_MODE = this.isInEditMode();
      if (var1 != null) {
         TypedArray var7 = this.getContext().obtainStyledAttributes(var1, R.styleable.MotionLayout);
         int var4 = var7.getIndexCount();
         int var2 = 0;
         boolean var6 = true;

         while (var2 < var4) {
            int var3 = var7.getIndex(var2);
            boolean var5;
            if (var3 == R.styleable.MotionLayout_layoutDescription) {
               var3 = var7.getResourceId(var3, -1);
               this.mScene = new MotionScene(this.getContext(), this, var3);
               var5 = var6;
            } else if (var3 == R.styleable.MotionLayout_currentState) {
               this.mCurrentState = var7.getResourceId(var3, -1);
               var5 = var6;
            } else if (var3 == R.styleable.MotionLayout_motionProgress) {
               this.mTransitionGoalPosition = var7.getFloat(var3, 0.0F);
               this.mInTransition = true;
               var5 = var6;
            } else if (var3 == R.styleable.MotionLayout_applyMotionScene) {
               var5 = var7.getBoolean(var3, var6);
            } else if (var3 == R.styleable.MotionLayout_showPaths) {
               var5 = var6;
               if (this.mDebugPath == 0) {
                  byte var10;
                  if (var7.getBoolean(var3, false)) {
                     var10 = 2;
                  } else {
                     var10 = 0;
                  }

                  this.mDebugPath = var10;
                  var5 = var6;
               }
            } else {
               var5 = var6;
               if (var3 == R.styleable.MotionLayout_motionDebug) {
                  this.mDebugPath = var7.getInt(var3, 0);
                  var5 = var6;
               }
            }

            var2++;
            var6 = var5;
         }

         var7.recycle();
         if (this.mScene == null) {
            Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
         }

         if (!var6) {
            this.mScene = null;
         }
      }

      if (this.mDebugPath != 0) {
         this.checkStructure();
      }

      if (this.mCurrentState == -1) {
         MotionScene var8 = this.mScene;
         if (var8 != null) {
            this.mCurrentState = var8.getStartId();
            this.mBeginState = this.mScene.getStartId();
            this.mEndState = this.mScene.getEndId();
         }
      }
   }

   private void processTransitionCompleted() {
      if (this.mTransitionListener == null) {
         CopyOnWriteArrayList var1 = this.mTransitionListeners;
         if (var1 == null || var1.isEmpty()) {
            return;
         }
      }

      this.mIsAnimating = false;

      for (Integer var2 : this.mTransitionCompleted) {
         MotionLayout.TransitionListener var3 = this.mTransitionListener;
         if (var3 != null) {
            var3.onTransitionCompleted(this, var2);
         }

         CopyOnWriteArrayList var5 = this.mTransitionListeners;
         if (var5 != null) {
            Iterator var6 = var5.iterator();

            while (var6.hasNext()) {
               ((MotionLayout.TransitionListener)var6.next()).onTransitionCompleted(this, var2);
            }
         }
      }

      this.mTransitionCompleted.clear();
   }

   private void setupMotionViews() {
      int var14 = this.getChildCount();
      this.mModel.build();
      boolean var13 = true;
      this.mInTransition = true;
      SparseArray var17 = new SparseArray();
      byte var12 = 0;
      byte var11 = 0;

      for (int var8 = 0; var8 < var14; var8++) {
         View var18 = this.getChildAt(var8);
         var17.put(var18.getId(), this.mFrameArrayList.get(var18));
      }

      int var16 = this.getWidth();
      int var15 = this.getHeight();
      int var9 = this.mScene.gatPathMotionArc();
      if (var9 != -1) {
         for (int var29 = 0; var29 < var14; var29++) {
            MotionController var42 = this.mFrameArrayList.get(this.getChildAt(var29));
            if (var42 != null) {
               var42.setPathMotionArc(var9);
            }
         }
      }

      SparseBooleanArray var43 = new SparseBooleanArray();
      int[] var48 = new int[this.mFrameArrayList.size()];
      int var10 = 0;
      int var30 = 0;

      while (var10 < var14) {
         View var19 = this.getChildAt(var10);
         MotionController var50 = this.mFrameArrayList.get(var19);
         var9 = var30;
         if (var50.getAnimateRelativeTo() != -1) {
            var43.put(var50.getAnimateRelativeTo(), true);
            var48[var30] = var50.getAnimateRelativeTo();
            var9 = var30 + 1;
         }

         var10++;
         var30 = var9;
      }

      if (this.mDecoratorsHelpers != null) {
         for (int var34 = 0; var34 < var30; var34++) {
            MotionController var51 = this.mFrameArrayList.get(this.findViewById(var48[var34]));
            if (var51 != null) {
               this.mScene.getKeyFrames(var51);
            }
         }

         Iterator var52 = this.mDecoratorsHelpers.iterator();

         while (var52.hasNext()) {
            ((MotionHelper)var52.next()).onPreSetup(this, this.mFrameArrayList);
         }

         for (int var35 = 0; var35 < var30; var35++) {
            MotionController var53 = this.mFrameArrayList.get(this.findViewById(var48[var35]));
            if (var53 != null) {
               var53.setup(var16, var15, this.mTransitionDuration, this.getNanoTime());
            }
         }
      } else {
         for (int var36 = 0; var36 < var30; var36++) {
            MotionController var54 = this.mFrameArrayList.get(this.findViewById(var48[var36]));
            if (var54 != null) {
               this.mScene.getKeyFrames(var54);
               var54.setup(var16, var15, this.mTransitionDuration, this.getNanoTime());
            }
         }
      }

      for (int var31 = 0; var31 < var14; var31++) {
         View var55 = this.getChildAt(var31);
         MotionController var49 = this.mFrameArrayList.get(var55);
         if (!var43.get(var55.getId()) && var49 != null) {
            this.mScene.getKeyFrames(var49);
            var49.setup(var16, var15, this.mTransitionDuration, this.getNanoTime());
         }
      }

      float var1 = this.mScene.getStaggered();
      if (var1 != 0.0F) {
         boolean var32;
         if ((double)var1 < 0.0) {
            var32 = true;
         } else {
            var32 = false;
         }

         float var6 = Math.abs(var1);
         float var4 = -Float.MAX_VALUE;
         float var5 = Float.MAX_VALUE;
         var9 = 0;
         float var2 = Float.MAX_VALUE;
         var1 = -Float.MAX_VALUE;

         while (true) {
            if (var9 >= var14) {
               var38 = false;
               break;
            }

            MotionController var44 = this.mFrameArrayList.get(this.getChildAt(var9));
            if (!Float.isNaN(var44.mMotionStagger)) {
               var38 = var13;
               break;
            }

            float var3 = var44.getFinalX();
            float var7 = var44.getFinalY();
            if (var32) {
               var3 = var7 - var3;
            } else {
               var3 = var7 + var3;
            }

            var2 = Math.min(var2, var3);
            var1 = Math.max(var1, var3);
            var9++;
         }

         var10 = var12;
         if (var38) {
            var9 = 0;
            var2 = var5;
            float var26 = var4;

            while (true) {
               var10 = var11;
               if (var9 >= var14) {
                  for (; var10 < var14; var10++) {
                     MotionController var47 = this.mFrameArrayList.get(this.getChildAt(var10));
                     if (!Float.isNaN(var47.mMotionStagger)) {
                        var47.mStaggerScale = 1.0F / (1.0F - var6);
                        if (var32) {
                           var47.mStaggerOffset = var6 - (var26 - var47.mMotionStagger) / (var26 - var2) * var6;
                        } else {
                           var47.mStaggerOffset = var6 - (var47.mMotionStagger - var2) * var6 / (var26 - var2);
                        }
                     }
                  }
                  break;
               }

               MotionController var46 = this.mFrameArrayList.get(this.getChildAt(var9));
               var4 = var26;
               var1 = var2;
               if (!Float.isNaN(var46.mMotionStagger)) {
                  var1 = Math.min(var2, var46.mMotionStagger);
                  var4 = Math.max(var26, var46.mMotionStagger);
               }

               var9++;
               var26 = var4;
               var2 = var1;
            }
         } else {
            while (var10 < var14) {
               MotionController var45 = this.mFrameArrayList.get(this.getChildAt(var10));
               var4 = var45.getFinalX();
               float var24 = var45.getFinalY();
               if (var32) {
                  var24 -= var4;
               } else {
                  var24 += var4;
               }

               var45.mStaggerScale = 1.0F / (1.0F - var6);
               var45.mStaggerOffset = var6 - (var24 - var2) * var6 / (var1 - var2);
               var10++;
            }
         }
      }
   }

   private Rect toRect(ConstraintWidget var1) {
      this.mTempRect.top = var1.getY();
      this.mTempRect.left = var1.getX();
      this.mTempRect.right = var1.getWidth() + this.mTempRect.left;
      this.mTempRect.bottom = var1.getHeight() + this.mTempRect.top;
      return this.mTempRect;
   }

   private static boolean willJump(float var0, float var1, float var2) {
      boolean var4 = true;
      boolean var5 = true;
      if (var0 > 0.0F) {
         float var6 = var0 / var2;
         if (var1 + (var0 * var6 - var2 * var6 * var6 / 2.0F) > 1.0F) {
            var4 = var5;
         } else {
            var4 = false;
         }

         return var4;
      } else {
         float var3 = -var0 / var2;
         if (!(var1 + var0 * var3 + var2 * var3 * var3 / 2.0F < 0.0F)) {
            var4 = false;
         }

         return var4;
      }
   }

   public void addTransitionListener(MotionLayout.TransitionListener var1) {
      if (this.mTransitionListeners == null) {
         this.mTransitionListeners = new CopyOnWriteArrayList<>();
      }

      this.mTransitionListeners.add(var1);
   }

   void animateTo(float var1) {
      MotionScene var4 = this.mScene;
      if (var4 != null) {
         float var3 = this.mTransitionLastPosition;
         float var2 = this.mTransitionPosition;
         if (var3 != var2 && this.mTransitionInstantly) {
            this.mTransitionLastPosition = var2;
         }

         var2 = this.mTransitionLastPosition;
         if (var2 != var1) {
            this.mTemporalInterpolator = false;
            this.mTransitionGoalPosition = var1;
            this.mTransitionDuration = (float)var4.getDuration() / 1000.0F;
            this.setProgress(this.mTransitionGoalPosition);
            this.mInterpolator = null;
            this.mProgressInterpolator = this.mScene.getInterpolator();
            this.mTransitionInstantly = false;
            this.mAnimationStartTime = this.getNanoTime();
            this.mInTransition = true;
            this.mTransitionPosition = var2;
            this.mTransitionLastPosition = var2;
            this.invalidate();
         }
      }
   }

   public boolean applyViewTransition(int var1, MotionController var2) {
      MotionScene var3 = this.mScene;
      return var3 != null ? var3.applyViewTransition(var1, var2) : false;
   }

   public ConstraintSet cloneConstraintSet(int var1) {
      MotionScene var2 = this.mScene;
      if (var2 == null) {
         return null;
      } else {
         ConstraintSet var3 = var2.getConstraintSet(var1);
         ConstraintSet var4 = new ConstraintSet();
         var4.clone(var3);
         return var4;
      }
   }

   void disableAutoTransition(boolean var1) {
      MotionScene var2 = this.mScene;
      if (var2 != null) {
         var2.disableAutoTransition(var1);
      }
   }

   @Override
   protected void dispatchDraw(Canvas var1) {
      ArrayList var8 = this.mDecoratorsHelpers;
      if (var8 != null) {
         Iterator var12 = var8.iterator();

         while (var12.hasNext()) {
            ((MotionHelper)var12.next()).onPreDraw(var1);
         }
      }

      this.evaluate(false);
      MotionScene var13 = this.mScene;
      if (var13 != null && var13.mViewTransitionController != null) {
         this.mScene.mViewTransitionController.animate();
      }

      super.dispatchDraw(var1);
      if (this.mScene != null) {
         if ((this.mDebugPath & 1) == 1 && !this.isInEditMode()) {
            this.mFrames++;
            long var4 = this.getNanoTime();
            long var6 = this.mLastDrawTime;
            if (var6 != -1L) {
               var6 = var4 - var6;
               if (var6 > 200000000L) {
                  this.mLastFps = (float)((int)((float)this.mFrames / ((float)var6 * 1.0E-9F) * 100.0F)) / 100.0F;
                  this.mFrames = 0;
                  this.mLastDrawTime = var4;
               }
            } else {
               this.mLastDrawTime = var4;
            }

            Paint var9 = new Paint();
            var9.setTextSize(42.0F);
            float var2 = (float)((int)(this.getProgress() * 1000.0F)) / 10.0F;
            StringBuilder var14 = new StringBuilder();
            var14.append(this.mLastFps);
            var14.append(" fps ");
            var14.append(Debug.getState(this, this.mBeginState));
            var14.append(" -> ");
            String var15 = var14.toString();
            StringBuilder var10 = new StringBuilder();
            var10.append(var15);
            var10.append(Debug.getState(this, this.mEndState));
            var10.append(" (progress: ");
            var10.append(var2);
            var10.append(" ) state=");
            int var3 = this.mCurrentState;
            String var16;
            if (var3 == -1) {
               var16 = "undefined";
            } else {
               var16 = Debug.getState(this, var3);
            }

            var10.append(var16);
            String var17 = var10.toString();
            var9.setColor(-16777216);
            var1.drawText(var17, 11.0F, (float)(this.getHeight() - 29), var9);
            var9.setColor(-7864184);
            var1.drawText(var17, 10.0F, (float)(this.getHeight() - 30), var9);
         }

         if (this.mDebugPath > 1) {
            if (this.mDevModeDraw == null) {
               this.mDevModeDraw = new MotionLayout.DevModeDraw(this);
            }

            this.mDevModeDraw.draw(var1, this.mFrameArrayList, this.mScene.getDuration(), this.mDebugPath);
         }

         var8 = this.mDecoratorsHelpers;
         if (var8 != null) {
            Iterator var19 = var8.iterator();

            while (var19.hasNext()) {
               ((MotionHelper)var19.next()).onPostDraw(var1);
            }
         }
      }
   }

   public void enableTransition(int var1, boolean var2) {
      MotionScene.Transition var3 = this.getTransition(var1);
      if (var2) {
         var3.setEnabled(true);
      } else {
         if (var3 == this.mScene.mCurrentTransition) {
            for (MotionScene.Transition var4 : this.mScene.getTransitionsWithState(this.mCurrentState)) {
               if (var4.isEnabled()) {
                  this.mScene.mCurrentTransition = var4;
                  break;
               }
            }
         }

         var3.setEnabled(false);
      }
   }

   public void enableViewTransition(int var1, boolean var2) {
      MotionScene var3 = this.mScene;
      if (var3 != null) {
         var3.enableViewTransition(var1, var2);
      }
   }

   void endTrigger(boolean var1) {
      int var3 = this.getChildCount();

      for (int var2 = 0; var2 < var3; var2++) {
         View var4 = this.getChildAt(var2);
         MotionController var5 = this.mFrameArrayList.get(var4);
         if (var5 != null) {
            var5.endTrigger(var1);
         }
      }
   }

   void evaluate(boolean var1) {
      if (this.mTransitionLastTime == -1L) {
         this.mTransitionLastTime = this.getNanoTime();
      }

      float var2 = this.mTransitionLastPosition;
      if (var2 > 0.0F && var2 < 1.0F) {
         this.mCurrentState = -1;
      }

      byte var7;
      boolean var9;
      boolean var10;
      label287: {
         boolean var14 = this.mKeepAnimating;
         var9 = 1;
         var10 = 1;
         int var11 = 0;
         boolean var8 = false;
         if (!var14) {
            var7 = (byte)var11;
            if (!this.mInTransition) {
               break label287;
            }

            if (!var1) {
               var7 = (byte)var11;
               if (this.mTransitionGoalPosition == var2) {
                  break label287;
               }
            }
         }

         float var5 = Math.signum(this.mTransitionGoalPosition - var2);
         long var15 = this.getNanoTime();
         Interpolator var17 = this.mInterpolator;
         float var3;
         if (!(var17 instanceof MotionInterpolator)) {
            var3 = (float)(var15 - this.mTransitionLastTime) * var5 * 1.0E-9F / this.mTransitionDuration;
         } else {
            var3 = 0.0F;
         }

         var2 = this.mTransitionLastPosition + var3;
         if (this.mTransitionInstantly) {
            var2 = this.mTransitionGoalPosition;
         }

         float var51;
         var11 = (var51 = var5 - 0.0F) == 0.0F ? 0 : (var51 < 0.0F ? -1 : 1);
         if ((var11 <= 0 || !(var2 >= this.mTransitionGoalPosition)) && (!(var5 <= 0.0F) || !(var2 <= this.mTransitionGoalPosition))) {
            var7 = (boolean)0;
         } else {
            var2 = this.mTransitionGoalPosition;
            this.mInTransition = false;
            var7 = (boolean)1;
         }

         label282: {
            this.mTransitionLastPosition = var2;
            this.mTransitionPosition = var2;
            this.mTransitionLastTime = var15;
            if (var17 != null && !var7) {
               if (this.mTemporalInterpolator) {
                  float var26 = var17.getInterpolation((float)(var15 - this.mAnimationStartTime) * 1.0E-9F);
                  Interpolator var18 = this.mInterpolator;
                  StopLogic var45 = this.mStopLogic;
                  if (var18 == var45) {
                     if (var45.isStopped()) {
                        var7 = 2;
                     } else {
                        var7 = 1;
                     }
                  } else {
                     var7 = 0;
                  }

                  this.mTransitionLastPosition = var26;
                  this.mTransitionLastTime = var15;
                  var17 = this.mInterpolator;
                  var3 = var26;
                  if (var17 instanceof MotionInterpolator) {
                     float var6 = ((MotionInterpolator)var17).getVelocity();
                     this.mLastVelocity = var6;
                     if (Math.abs(var6) * this.mTransitionDuration <= 1.0E-5F && var7 == 2) {
                        this.mInTransition = false;
                     }

                     var2 = var26;
                     if (var6 > 0.0F) {
                        var2 = var26;
                        if (var26 >= 1.0F) {
                           this.mTransitionLastPosition = 1.0F;
                           this.mInTransition = false;
                           var2 = 1.0F;
                        }
                     }

                     var3 = var2;
                     if (var6 < 0.0F) {
                        var3 = var2;
                        if (var2 <= 0.0F) {
                           this.mTransitionLastPosition = 0.0F;
                           this.mInTransition = false;
                           var2 = 0.0F;
                           break label282;
                        }
                     }
                  }

                  var2 = var3;
                  break label282;
               }

               float var4 = var17.getInterpolation(var2);
               var17 = this.mInterpolator;
               if (var17 instanceof MotionInterpolator) {
                  this.mLastVelocity = ((MotionInterpolator)var17).getVelocity();
               } else {
                  this.mLastVelocity = (var17.getInterpolation(var2 + var3) - var4) * var5 / var3;
               }

               var2 = var4;
            } else {
               this.mLastVelocity = var3;
            }

            var7 = 0;
         }

         if (Math.abs(this.mLastVelocity) > 1.0E-5F) {
            this.setState(MotionLayout.TransitionState.MOVING);
         }

         var3 = var2;
         label207:
         if (var7 != 1) {
            float var27;
            label283: {
               if (var11 <= 0 || !(var2 >= this.mTransitionGoalPosition)) {
                  var27 = var2;
                  if (!(var5 <= 0.0F)) {
                     break label283;
                  }

                  var27 = var2;
                  if (!(var2 <= this.mTransitionGoalPosition)) {
                     break label283;
                  }
               }

               var27 = this.mTransitionGoalPosition;
               this.mInTransition = false;
            }

            if (!(var27 >= 1.0F)) {
               var3 = var27;
               if (!(var27 <= 0.0F)) {
                  break label207;
               }
            }

            this.mInTransition = false;
            this.setState(MotionLayout.TransitionState.FINISHED);
            var3 = var27;
         }

         int var12 = this.getChildCount();
         this.mKeepAnimating = false;
         var15 = this.getNanoTime();
         this.mPostInterpolationPosition = var3;
         var17 = this.mProgressInterpolator;
         if (var17 == null) {
            var2 = var3;
         } else {
            var2 = var17.getInterpolation(var3);
         }

         var17 = this.mProgressInterpolator;
         if (var17 != null) {
            float var28 = var17.getInterpolation(var5 / this.mTransitionDuration + var3);
            this.mLastVelocity = var28;
            this.mLastVelocity = var28 - this.mProgressInterpolator.getInterpolation(var3);
         }

         for (int var31 = 0; var31 < var12; var31++) {
            View var49 = this.getChildAt(var31);
            MotionController var50 = this.mFrameArrayList.get(var49);
            if (var50 != null) {
               var1 = this.mKeepAnimating;
               this.mKeepAnimating = var50.interpolate(var49, var2, var15, this.mKeyCache) | var1;
            }
         }

         boolean var32;
         if ((var11 <= 0 || !(var3 >= this.mTransitionGoalPosition)) && (!(var5 <= 0.0F) || !(var3 <= this.mTransitionGoalPosition))) {
            var32 = false;
         } else {
            var32 = true;
         }

         if (!this.mKeepAnimating && !this.mInTransition && var32) {
            this.setState(MotionLayout.TransitionState.FINISHED);
         }

         if (this.mMeasureDuringTransition) {
            this.requestLayout();
         }

         this.mKeepAnimating |= var32 ^ true;
         var32 = var8;
         if (var3 <= 0.0F) {
            var12 = this.mBeginState;
            var32 = var8;
            if (var12 != -1) {
               var32 = var8;
               if (this.mCurrentState != var12) {
                  this.mCurrentState = var12;
                  this.mScene.getConstraintSet(var12).applyCustomAttributes(this);
                  this.setState(MotionLayout.TransitionState.FINISHED);
                  var32 = true;
               }
            }
         }

         var8 = var32;
         if ((double)var3 >= 1.0) {
            var12 = this.mCurrentState;
            int var13 = this.mEndState;
            var8 = var32;
            if (var12 != var13) {
               this.mCurrentState = var13;
               this.mScene.getConstraintSet(var13).applyCustomAttributes(this);
               this.setState(MotionLayout.TransitionState.FINISHED);
               var8 = true;
            }
         }

         if (!this.mKeepAnimating && !this.mInTransition) {
            if (var11 > 0 && var3 == 1.0F || var5 < 0.0F && var3 == 0.0F) {
               this.setState(MotionLayout.TransitionState.FINISHED);
            }
         } else {
            this.invalidate();
         }

         var7 = var8;
         if (!this.mKeepAnimating) {
            var7 = var8;
            label166:
            if (!this.mInTransition) {
               if (var11 <= 0 || var3 != 1.0F) {
                  var7 = var8;
                  if (!(var5 < 0.0F)) {
                     break label166;
                  }

                  var7 = var8;
                  if (var3 != 0.0F) {
                     break label166;
                  }
               }

               this.onNewStateAttachHandlers();
               var7 = var8;
            }
         }
      }

      int var36;
      label155: {
         var2 = this.mTransitionLastPosition;
         if (var2 >= 1.0F) {
            var9 = this.mCurrentState;
            var36 = this.mEndState;
            if (var9 != var36) {
               var7 = (byte)var10;
            }

            this.mCurrentState = var36;
         } else {
            var36 = var7;
            if (!(var2 <= 0.0F)) {
               break label155;
            }

            var10 = this.mCurrentState;
            var36 = this.mBeginState;
            if (var10 != var36) {
               var7 = (byte)var9;
            }

            this.mCurrentState = var36;
         }

         var36 = var7;
      }

      this.mNeedsFireTransitionCompleted |= var36;
      if (var36 && !this.mInLayout) {
         this.requestLayout();
      }

      this.mTransitionPosition = this.mTransitionLastPosition;
   }

   protected void fireTransitionCompleted() {
      label35: {
         if (this.mTransitionListener == null) {
            CopyOnWriteArrayList var3 = this.mTransitionListeners;
            if (var3 == null || var3.isEmpty()) {
               break label35;
            }
         }

         if (this.mListenerState == -1) {
            this.mListenerState = this.mCurrentState;
            int var1;
            if (!this.mTransitionCompleted.isEmpty()) {
               ArrayList var4 = this.mTransitionCompleted;
               var1 = (Integer)var4.get(var4.size() - 1);
            } else {
               var1 = -1;
            }

            int var2 = this.mCurrentState;
            if (var1 != var2 && var2 != -1) {
               this.mTransitionCompleted.add(var2);
            }
         }
      }

      this.processTransitionCompleted();
      Runnable var5 = this.mOnComplete;
      if (var5 != null) {
         var5.run();
      }

      int[] var6 = this.mScheduledTransitionTo;
      if (var6 != null && this.mScheduledTransitions > 0) {
         this.transitionToState(var6[0]);
         int[] var7 = this.mScheduledTransitionTo;
         System.arraycopy(var7, 1, var7, 0, var7.length - 1);
         this.mScheduledTransitions--;
      }
   }

   public void fireTrigger(int var1, boolean var2, float var3) {
      MotionLayout.TransitionListener var4 = this.mTransitionListener;
      if (var4 != null) {
         var4.onTransitionTrigger(this, var1, var2, var3);
      }

      CopyOnWriteArrayList var5 = this.mTransitionListeners;
      if (var5 != null) {
         Iterator var6 = var5.iterator();

         while (var6.hasNext()) {
            ((MotionLayout.TransitionListener)var6.next()).onTransitionTrigger(this, var1, var2, var3);
         }
      }
   }

   void getAnchorDpDt(int var1, float var2, float var3, float var4, float[] var5) {
      HashMap var7 = this.mFrameArrayList;
      View var6 = this.getViewById(var1);
      MotionController var12 = (MotionController)var7.get(var6);
      if (var12 != null) {
         var12.getDpDt(var2, var3, var4, var5);
         var3 = var6.getY();
         this.lastPos = var2;
         this.lastY = var3;
      } else {
         String var10;
         if (var6 == null) {
            StringBuilder var9 = new StringBuilder();
            var9.append("");
            var9.append(var1);
            var10 = var9.toString();
         } else {
            var10 = var6.getContext().getResources().getResourceName(var1);
         }

         StringBuilder var11 = new StringBuilder();
         var11.append("WARNING could not find view id ");
         var11.append(var10);
         Log.w("MotionLayout", var11.toString());
      }
   }

   public ConstraintSet getConstraintSet(int var1) {
      MotionScene var2 = this.mScene;
      return var2 == null ? null : var2.getConstraintSet(var1);
   }

   public int[] getConstraintSetIds() {
      MotionScene var1 = this.mScene;
      return var1 == null ? null : var1.getConstraintSetIds();
   }

   String getConstraintSetNames(int var1) {
      MotionScene var2 = this.mScene;
      return var2 == null ? null : var2.lookUpConstraintName(var1);
   }

   public int getCurrentState() {
      return this.mCurrentState;
   }

   public void getDebugMode(boolean var1) {
      byte var2;
      if (var1) {
         var2 = 2;
      } else {
         var2 = 1;
      }

      this.mDebugPath = var2;
      this.invalidate();
   }

   public ArrayList<MotionScene.Transition> getDefinedTransitions() {
      MotionScene var1 = this.mScene;
      return var1 == null ? null : var1.getDefinedTransitions();
   }

   public DesignTool getDesignTool() {
      if (this.mDesignTool == null) {
         this.mDesignTool = new DesignTool(this);
      }

      return this.mDesignTool;
   }

   public int getEndState() {
      return this.mEndState;
   }

   MotionController getMotionController(int var1) {
      return this.mFrameArrayList.get(this.findViewById(var1));
   }

   protected long getNanoTime() {
      return System.nanoTime();
   }

   public float getProgress() {
      return this.mTransitionLastPosition;
   }

   public MotionScene getScene() {
      return this.mScene;
   }

   public int getStartState() {
      return this.mBeginState;
   }

   public float getTargetPosition() {
      return this.mTransitionGoalPosition;
   }

   public MotionScene.Transition getTransition(int var1) {
      return this.mScene.getTransitionById(var1);
   }

   public Bundle getTransitionState() {
      if (this.mStateCache == null) {
         this.mStateCache = new MotionLayout.StateCache(this);
      }

      this.mStateCache.recordState();
      return this.mStateCache.getTransitionState();
   }

   public long getTransitionTimeMs() {
      MotionScene var1 = this.mScene;
      if (var1 != null) {
         this.mTransitionDuration = (float)var1.getDuration() / 1000.0F;
      }

      return (long)(this.mTransitionDuration * 1000.0F);
   }

   public float getVelocity() {
      return this.mLastVelocity;
   }

   public void getViewVelocity(View var1, float var2, float var3, float[] var4, int var5) {
      float var6 = this.mLastVelocity;
      float var7 = this.mTransitionLastPosition;
      if (this.mInterpolator != null) {
         float var8 = Math.signum(this.mTransitionGoalPosition - var7);
         var6 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition + 1.0E-5F);
         var7 = this.mInterpolator.getInterpolation(this.mTransitionLastPosition);
         var6 = var8 * ((var6 - var7) / 1.0E-5F) / this.mTransitionDuration;
      }

      Interpolator var9 = this.mInterpolator;
      if (var9 instanceof MotionInterpolator) {
         var6 = ((MotionInterpolator)var9).getVelocity();
      }

      MotionController var11 = this.mFrameArrayList.get(var1);
      if ((var5 & 1) == 0) {
         var11.getPostLayoutDvDp(var7, var1.getWidth(), var1.getHeight(), var2, var3, var4);
      } else {
         var11.getDpDt(var7, var2, var3, var4);
      }

      if (var5 < 2) {
         var4[0] *= var6;
         var4[1] *= var6;
      }
   }

   public boolean isAttachedToWindow() {
      if (android.os.Build.VERSION.SDK_INT >= 19) {
         return super.isAttachedToWindow();
      } else {
         boolean var1;
         if (this.getWindowToken() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public boolean isDelayedApplicationOfInitialState() {
      return this.mDelayedApply;
   }

   public boolean isInRotation() {
      return this.mInRotation;
   }

   public boolean isInteractionEnabled() {
      return this.mInteractionEnabled;
   }

   public boolean isViewTransitionEnabled(int var1) {
      MotionScene var2 = this.mScene;
      return var2 != null ? var2.isViewTransitionEnabled(var1) : false;
   }

   public void jumpToState(int var1) {
      if (!this.isAttachedToWindow()) {
         this.mCurrentState = var1;
      }

      if (this.mBeginState == var1) {
         this.setProgress(0.0F);
      } else if (this.mEndState == var1) {
         this.setProgress(1.0F);
      } else {
         this.setTransition(var1, var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void loadLayoutDescription(int var1) {
      if (var1 != 0) {
         Exception var10000;
         label163: {
            try {
               MotionScene var2 = new MotionScene(this.getContext(), this, var1);
               this.mScene = var2;
               if (this.mCurrentState == -1) {
                  this.mCurrentState = var2.getStartId();
                  this.mBeginState = this.mScene.getStartId();
                  this.mEndState = this.mScene.getEndId();
               }
            } catch (Exception var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label163;
            }

            label164: {
               try {
                  if (android.os.Build.VERSION.SDK_INT >= 19 && !this.isAttachedToWindow()) {
                     break label164;
                  }
               } catch (Exception var21) {
                  var10000 = var21;
                  boolean var34 = false;
                  break label163;
               }

               label165: {
                  label166: {
                     Display var23;
                     try {
                        if (android.os.Build.VERSION.SDK_INT < 17) {
                           break label166;
                        }

                        var23 = this.getDisplay();
                     } catch (Exception var20) {
                        var10000 = var20;
                        boolean var35 = false;
                        break label165;
                     }

                     if (var23 == null) {
                        var1 = 0;
                     } else {
                        try {
                           var1 = var23.getRotation();
                        } catch (Exception var17) {
                           var10000 = var17;
                           boolean var36 = false;
                           break label165;
                        }
                     }

                     try {
                        this.mPreviouseRotation = var1;
                     } catch (Exception var16) {
                        var10000 = var16;
                        boolean var37 = false;
                        break label165;
                     }
                  }

                  MotionScene var24;
                  try {
                     var24 = this.mScene;
                  } catch (Exception var15) {
                     var10000 = var15;
                     boolean var38 = false;
                     break label165;
                  }

                  if (var24 != null) {
                     ArrayList var3;
                     try {
                        var25 = var24.getConstraintSet(this.mCurrentState);
                        this.mScene.readFallback(this);
                        var3 = this.mDecoratorsHelpers;
                     } catch (Exception var14) {
                        var10000 = var14;
                        boolean var39 = false;
                        break label165;
                     }

                     if (var3 != null) {
                        try {
                           var31 = var3.iterator();
                        } catch (Exception var13) {
                           var10000 = var13;
                           boolean var40 = false;
                           break label165;
                        }

                        while (true) {
                           try {
                              if (!var31.hasNext()) {
                                 break;
                              }

                              ((MotionHelper)var31.next()).onFinishedMotionScene(this);
                           } catch (Exception var19) {
                              var10000 = var19;
                              boolean var41 = false;
                              break label165;
                           }
                        }
                     }

                     if (var25 != null) {
                        try {
                           var25.applyTo(this);
                        } catch (Exception var12) {
                           var10000 = var12;
                           boolean var42 = false;
                           break label165;
                        }
                     }

                     try {
                        this.mBeginState = this.mCurrentState;
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var43 = false;
                        break label165;
                     }
                  }

                  try {
                     this.onNewStateAttachHandlers();
                     var26 = this.mStateCache;
                  } catch (Exception var10) {
                     var10000 = var10;
                     boolean var44 = false;
                     break label165;
                  }

                  label107:
                  if (var26 == null) {
                     try {
                        var24 = this.mScene;
                     } catch (Exception var9) {
                        var10000 = var9;
                        boolean var47 = false;
                        break label107;
                     }

                     if (var24 == null) {
                        return;
                     }

                     try {
                        if (var24.mCurrentTransition != null && this.mScene.mCurrentTransition.getAutoTransition() == 4) {
                           this.transitionToEnd();
                           this.setState(MotionLayout.TransitionState.SETUP);
                           this.setState(MotionLayout.TransitionState.MOVING);
                        }

                        return;
                     } catch (Exception var7) {
                        var10000 = var7;
                        boolean var48 = false;
                     }
                  } else {
                     label171: {
                        try {
                           if (this.mDelayedApply) {
                              Runnable var27 = new Runnable(this) {
                                 final MotionLayout this$0;

                                 {
                                    this.this$0 = var1;
                                 }

                                 @Override
                                 public void run() {
                                    this.this$0.mStateCache.apply();
                                 }
                              };
                              this.post(var27);
                              return;
                           }
                        } catch (Exception var18) {
                           var10000 = var18;
                           boolean var45 = false;
                           break label171;
                        }

                        try {
                           var26.apply();
                           return;
                        } catch (Exception var6) {
                           var10000 = var6;
                           boolean var46 = false;
                        }
                     }
                  }
               }

               Exception var32 = var10000;

               try {
                  IllegalArgumentException var29 = new IllegalArgumentException("unable to parse MotionScene file", var32);
                  throw var29;
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var49 = false;
                  break label163;
               }
            }

            try {
               this.mScene = null;
               return;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var50 = false;
            }
         }

         Exception var30 = var10000;
         throw new IllegalArgumentException("unable to parse MotionScene file", var30);
      } else {
         this.mScene = null;
      }
   }

   int lookUpConstraintId(String var1) {
      MotionScene var2 = this.mScene;
      return var2 == null ? 0 : var2.lookUpConstraintId(var1);
   }

   protected MotionLayout.MotionTracker obtainVelocityTracker() {
      return MotionLayout.MyTracker.obtain();
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (android.os.Build.VERSION.SDK_INT >= 17) {
         Display var2 = this.getDisplay();
         if (var2 != null) {
            this.mPreviouseRotation = var2.getRotation();
         }
      }

      MotionScene var4 = this.mScene;
      if (var4 != null) {
         int var1 = this.mCurrentState;
         if (var1 != -1) {
            ConstraintSet var5 = var4.getConstraintSet(var1);
            this.mScene.readFallback(this);
            ArrayList var3 = this.mDecoratorsHelpers;
            if (var3 != null) {
               Iterator var8 = var3.iterator();

               while (var8.hasNext()) {
                  ((MotionHelper)var8.next()).onFinishedMotionScene(this);
               }
            }

            if (var5 != null) {
               var5.applyTo(this);
            }

            this.mBeginState = this.mCurrentState;
         }
      }

      this.onNewStateAttachHandlers();
      MotionLayout.StateCache var6 = this.mStateCache;
      if (var6 != null) {
         if (this.mDelayedApply) {
            this.post(new Runnable(this) {
               final MotionLayout this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public void run() {
                  this.this$0.mStateCache.apply();
               }
            });
         } else {
            var6.apply();
         }
      } else {
         var4 = this.mScene;
         if (var4 != null && var4.mCurrentTransition != null && this.mScene.mCurrentTransition.getAutoTransition() == 4) {
            this.transitionToEnd();
            this.setState(MotionLayout.TransitionState.SETUP);
            this.setState(MotionLayout.TransitionState.MOVING);
         }
      }
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      MotionScene var3 = this.mScene;
      if (var3 != null && this.mInteractionEnabled) {
         if (var3.mViewTransitionController != null) {
            this.mScene.mViewTransitionController.touchEvent(var1);
         }

         MotionScene.Transition var5 = this.mScene.mCurrentTransition;
         if (var5 != null && var5.isEnabled()) {
            TouchResponse var4 = var5.getTouchResponse();
            if (var4 != null) {
               if (var1.getAction() == 0) {
                  RectF var6 = var4.getTouchRegion(this, new RectF());
                  if (var6 != null && !var6.contains(var1.getX(), var1.getY())) {
                     return false;
                  }
               }

               int var2 = var4.getTouchRegionId();
               if (var2 != -1) {
                  View var7 = this.mRegionView;
                  if (var7 == null || var7.getId() != var2) {
                     this.mRegionView = this.findViewById(var2);
                  }

                  View var8 = this.mRegionView;
                  if (var8 != null) {
                     this.mBoundsCheck
                        .set((float)var8.getLeft(), (float)this.mRegionView.getTop(), (float)this.mRegionView.getRight(), (float)this.mRegionView.getBottom());
                     if (this.mBoundsCheck.contains(var1.getX(), var1.getY())
                        && !this.handlesTouchEvent((float)this.mRegionView.getLeft(), (float)this.mRegionView.getTop(), this.mRegionView, var1)) {
                        return this.onTouchEvent(var1);
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      this.mInLayout = true;

      label166: {
         Throwable var10000;
         label170: {
            try {
               if (this.mScene == null) {
                  super.onLayout(var1, var2, var3, var4, var5);
                  break label166;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label170;
            }

            var2 = var4 - var2;
            var3 = var5 - var3;

            label156: {
               try {
                  if (this.mLastLayoutWidth == var2 && this.mLastLayoutHeight == var3) {
                     break label156;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var29 = false;
                  break label170;
               }

               try {
                  this.rebuildScene();
                  this.evaluate(true);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var30 = false;
                  break label170;
               }
            }

            try {
               this.mLastLayoutWidth = var2;
               this.mLastLayoutHeight = var3;
               this.mOldWidth = var2;
               this.mOldHeight = var3;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var31 = false;
               break label170;
            }

            this.mInLayout = false;
            return;
         }

         Throwable var6 = var10000;
         this.mInLayout = false;
         throw var6;
      }

      this.mInLayout = false;
   }

   @Override
   protected void onMeasure(int var1, int var2) {
      if (this.mScene == null) {
         super.onMeasure(var1, var2);
      } else {
         int var3 = this.mLastWidthMeasureSpec;
         int var4 = 0;
         boolean var14;
         if (var3 == var1 && this.mLastHeightMeasureSpec == var2) {
            var14 = 0;
         } else {
            var14 = 1;
         }

         if (this.mNeedsFireTransitionCompleted) {
            this.mNeedsFireTransitionCompleted = false;
            this.onNewStateAttachHandlers();
            this.processTransitionCompleted();
            var14 = 1;
         }

         if (this.mDirtyHierarchy) {
            var14 = 1;
         }

         this.mLastWidthMeasureSpec = var1;
         this.mLastHeightMeasureSpec = var2;
         int var5 = this.mScene.getStartId();
         int var6 = this.mScene.getEndId();
         boolean var7;
         if ((var14 || this.mModel.isNotConfiguredWith(var5, var6)) && this.mBeginState != -1) {
            super.onMeasure(var1, var2);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(var5), this.mScene.getConstraintSet(var6));
            this.mModel.reEvaluateState();
            this.mModel.setMeasuredId(var5, var6);
            var7 = var4;
         } else {
            if (var14) {
               super.onMeasure(var1, var2);
            }

            var7 = 1;
         }

         if (this.mMeasureDuringTransition || var7) {
            var2 = this.getPaddingTop();
            var14 = this.getPaddingBottom();
            var4 = this.getPaddingLeft();
            var7 = this.getPaddingRight();
            var7 = this.mLayoutWidget.getWidth() + var4 + var7;
            var2 = this.mLayoutWidget.getHeight() + var2 + var14;
            var14 = this.mWidthMeasureMode;
            if (var14 == Integer.MIN_VALUE || var14 == 0) {
               var7 = this.mStartWrapWidth;
               var7 = (int)((float)var7 + this.mPostInterpolationPosition * (float)(this.mEndWrapWidth - var7));
               this.requestLayout();
            }

            var14 = this.mHeightMeasureMode;
            if (var14 == Integer.MIN_VALUE || var14 == 0) {
               var2 = this.mStartWrapHeight;
               var2 = (int)((float)var2 + this.mPostInterpolationPosition * (float)(this.mEndWrapHeight - var2));
               this.requestLayout();
            }

            this.setMeasuredDimension(var7, var2);
         }

         this.evaluateLayout();
      }
   }

   @Override
   public boolean onNestedFling(View var1, float var2, float var3, boolean var4) {
      return false;
   }

   @Override
   public boolean onNestedPreFling(View var1, float var2, float var3) {
      return false;
   }

   @Override
   public void onNestedPreScroll(View var1, int var2, int var3, int[] var4, int var5) {
      MotionScene var14 = this.mScene;
      if (var14 != null) {
         MotionScene.Transition var13 = var14.mCurrentTransition;
         if (var13 != null && var13.isEnabled()) {
            boolean var10 = var13.isEnabled();
            byte var9 = -1;
            if (var10) {
               TouchResponse var15 = var13.getTouchResponse();
               if (var15 != null) {
                  var5 = var15.getTouchRegionId();
                  if (var5 != -1 && var1.getId() != var5) {
                     return;
                  }
               }
            }

            if (var14.getMoveWhenScrollAtTop()) {
               TouchResponse var21 = var13.getTouchResponse();
               var5 = var9;
               if (var21 != null) {
                  var5 = var9;
                  if ((var21.getFlags() & 4) != 0) {
                     var5 = var3;
                  }
               }

               float var6 = this.mTransitionPosition;
               if ((var6 == 1.0F || var6 == 0.0F) && var1.canScrollVertically(var5)) {
                  return;
               }
            }

            if (var13.getTouchResponse() != null && (var13.getTouchResponse().getFlags() & 1) != 0) {
               float var7 = var14.getProgressDirection((float)var2, (float)var3);
               float var18 = this.mTransitionLastPosition;
               if (var18 <= 0.0F && var7 < 0.0F || var18 >= 1.0F && var7 > 0.0F) {
                  if (android.os.Build.VERSION.SDK_INT >= 21) {
                     var1.setNestedScrollingEnabled(false);
                     var1.post(new Runnable(this, var1) {
                        final MotionLayout this$0;
                        final View val$target;

                        {
                           this.this$0 = var1;
                           this.val$target = var2;
                        }

                        @Override
                        public void run() {
                           this.val$target.setNestedScrollingEnabled(true);
                        }
                     });
                  }

                  return;
               }
            }

            float var8 = this.mTransitionPosition;
            long var11 = this.getNanoTime();
            float var19 = (float)var2;
            this.mScrollTargetDX = var19;
            float var20 = (float)var3;
            this.mScrollTargetDY = var20;
            this.mScrollTargetDT = (float)((double)(var11 - this.mScrollTargetTime) * 1.0E-9);
            this.mScrollTargetTime = var11;
            var14.processScrollMove(var19, var20);
            if (var8 != this.mTransitionPosition) {
               var4[0] = var2;
               var4[1] = var3;
            }

            this.evaluate(false);
            if (var4[0] != 0 || var4[1] != 0) {
               this.mUndergoingMotion = true;
            }
         }
      }
   }

   @Override
   public void onNestedScroll(View var1, int var2, int var3, int var4, int var5, int var6) {
   }

   @Override
   public void onNestedScroll(View var1, int var2, int var3, int var4, int var5, int var6, int[] var7) {
      if (this.mUndergoingMotion || var2 != 0 || var3 != 0) {
         var7[0] += var4;
         var7[1] += var5;
      }

      this.mUndergoingMotion = false;
   }

   @Override
   public void onNestedScrollAccepted(View var1, View var2, int var3, int var4) {
      this.mScrollTargetTime = this.getNanoTime();
      this.mScrollTargetDT = 0.0F;
      this.mScrollTargetDX = 0.0F;
      this.mScrollTargetDY = 0.0F;
   }

   void onNewStateAttachHandlers() {
      MotionScene var2 = this.mScene;
      if (var2 != null) {
         if (var2.autoTransition(this, this.mCurrentState)) {
            this.requestLayout();
         } else {
            int var1 = this.mCurrentState;
            if (var1 != -1) {
               this.mScene.addOnClickListeners(this, var1);
            }

            if (this.mScene.supportTouch()) {
               this.mScene.setupTouch();
            }
         }
      }
   }

   public void onRtlPropertiesChanged(int var1) {
      MotionScene var2 = this.mScene;
      if (var2 != null) {
         var2.setRtl(this.isRtl());
      }
   }

   @Override
   public boolean onStartNestedScroll(View var1, View var2, int var3, int var4) {
      MotionScene var5 = this.mScene;
      return var5 != null
         && var5.mCurrentTransition != null
         && this.mScene.mCurrentTransition.getTouchResponse() != null
         && (this.mScene.mCurrentTransition.getTouchResponse().getFlags() & 2) == 0;
   }

   @Override
   public void onStopNestedScroll(View var1, int var2) {
      MotionScene var4 = this.mScene;
      if (var4 != null) {
         float var3 = this.mScrollTargetDT;
         if (var3 != 0.0F) {
            var4.processScrollUp(this.mScrollTargetDX / var3, this.mScrollTargetDY / var3);
         }
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      MotionScene var2 = this.mScene;
      if (var2 != null && this.mInteractionEnabled && var2.supportTouch()) {
         MotionScene.Transition var3 = this.mScene.mCurrentTransition;
         if (var3 != null && !var3.isEnabled()) {
            return super.onTouchEvent(var1);
         } else {
            this.mScene.processTouchEvent(var1, this.getCurrentState(), this);
            return this.mScene.mCurrentTransition.isTransitionFlag(4) ? this.mScene.mCurrentTransition.getTouchResponse().isDragStarted() : true;
         }
      } else {
         return super.onTouchEvent(var1);
      }
   }

   @Override
   public void onViewAdded(View var1) {
      super.onViewAdded(var1);
      if (var1 instanceof MotionHelper) {
         MotionHelper var2 = (MotionHelper)var1;
         if (this.mTransitionListeners == null) {
            this.mTransitionListeners = new CopyOnWriteArrayList<>();
         }

         this.mTransitionListeners.add(var2);
         if (var2.isUsedOnShow()) {
            if (this.mOnShowHelpers == null) {
               this.mOnShowHelpers = new ArrayList<>();
            }

            this.mOnShowHelpers.add(var2);
         }

         if (var2.isUseOnHide()) {
            if (this.mOnHideHelpers == null) {
               this.mOnHideHelpers = new ArrayList<>();
            }

            this.mOnHideHelpers.add(var2);
         }

         if (var2.isDecorator()) {
            if (this.mDecoratorsHelpers == null) {
               this.mDecoratorsHelpers = new ArrayList<>();
            }

            this.mDecoratorsHelpers.add(var2);
         }
      }
   }

   @Override
   public void onViewRemoved(View var1) {
      super.onViewRemoved(var1);
      ArrayList var2 = this.mOnShowHelpers;
      if (var2 != null) {
         var2.remove(var1);
      }

      var2 = this.mOnHideHelpers;
      if (var2 != null) {
         var2.remove(var1);
      }
   }

   @Override
   protected void parseLayoutDescription(int var1) {
      this.mConstraintLayoutSpec = null;
   }

   @Deprecated
   public void rebuildMotion() {
      Log.e("MotionLayout", "This method is deprecated. Please call rebuildScene() instead.");
      this.rebuildScene();
   }

   public void rebuildScene() {
      this.mModel.reEvaluateState();
      this.invalidate();
   }

   public boolean removeTransitionListener(MotionLayout.TransitionListener var1) {
      CopyOnWriteArrayList var2 = this.mTransitionListeners;
      return var2 == null ? false : var2.remove(var1);
   }

   @Override
   public void requestLayout() {
      if (!this.mMeasureDuringTransition && this.mCurrentState == -1) {
         MotionScene var3 = this.mScene;
         if (var3 != null && var3.mCurrentTransition != null) {
            int var1 = this.mScene.mCurrentTransition.getLayoutDuringTransition();
            if (var1 == 0) {
               return;
            }

            if (var1 == 2) {
               int var2 = this.getChildCount();

               for (int var4 = 0; var4 < var2; var4++) {
                  View var5 = this.getChildAt(var4);
                  this.mFrameArrayList.get(var5).remeasure();
               }

               return;
            }
         }
      }

      super.requestLayout();
   }

   public void rotateTo(int var1, int var2) {
      byte var3 = 1;
      this.mInRotation = true;
      this.mPreRotateWidth = this.getWidth();
      this.mPreRotateHeight = this.getHeight();
      int var4 = this.getDisplay().getRotation();
      if ((var4 + 1) % 4 <= (this.mPreviouseRotation + 1) % 4) {
         var3 = 2;
      }

      this.mRotatMode = var3;
      this.mPreviouseRotation = var4;
      var4 = this.getChildCount();

      for (int var8 = 0; var8 < var4; var8++) {
         View var7 = this.getChildAt(var8);
         ViewState var6 = this.mPreRotate.get(var7);
         ViewState var5 = var6;
         if (var6 == null) {
            var5 = new ViewState();
            this.mPreRotate.put(var7, var5);
         }

         var5.getState(var7);
      }

      this.mBeginState = -1;
      this.mEndState = var1;
      this.mScene.setTransition(-1, var1);
      this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(this.mEndState));
      this.mTransitionPosition = 0.0F;
      this.mTransitionLastPosition = 0.0F;
      this.invalidate();
      this.transitionToEnd(new Runnable(this) {
         final MotionLayout this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.mInRotation = false;
         }
      });
      if (var2 > 0) {
         this.mTransitionDuration = (float)var2 / 1000.0F;
      }
   }

   public void scheduleTransitionTo(int var1) {
      if (this.getCurrentState() == -1) {
         this.transitionToState(var1);
      } else {
         int[] var3 = this.mScheduledTransitionTo;
         if (var3 == null) {
            this.mScheduledTransitionTo = new int[4];
         } else if (var3.length <= this.mScheduledTransitions) {
            this.mScheduledTransitionTo = Arrays.copyOf(var3, var3.length * 2);
         }

         var3 = this.mScheduledTransitionTo;
         int var2 = this.mScheduledTransitions++;
         var3[var2] = var1;
      }
   }

   public void setDebugMode(int var1) {
      this.mDebugPath = var1;
      this.invalidate();
   }

   public void setDelayedApplicationOfInitialState(boolean var1) {
      this.mDelayedApply = var1;
   }

   public void setInteractionEnabled(boolean var1) {
      this.mInteractionEnabled = var1;
   }

   public void setInterpolatedProgress(float var1) {
      if (this.mScene != null) {
         this.setState(MotionLayout.TransitionState.MOVING);
         Interpolator var2 = this.mScene.getInterpolator();
         if (var2 != null) {
            this.setProgress(var2.getInterpolation(var1));
            return;
         }
      }

      this.setProgress(var1);
   }

   public void setOnHide(float var1) {
      ArrayList var4 = this.mOnHideHelpers;
      if (var4 != null) {
         int var3 = var4.size();

         for (int var2 = 0; var2 < var3; var2++) {
            this.mOnHideHelpers.get(var2).setProgress(var1);
         }
      }
   }

   public void setOnShow(float var1) {
      ArrayList var4 = this.mOnShowHelpers;
      if (var4 != null) {
         int var3 = var4.size();

         for (int var2 = 0; var2 < var3; var2++) {
            this.mOnShowHelpers.get(var2).setProgress(var1);
         }
      }
   }

   public void setProgress(float var1) {
      float var3;
      int var2 = (var3 = var1 - 0.0F) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
      if (var2 < 0 || var1 > 1.0F) {
         Log.w("MotionLayout", "Warning! Progress is defined for values between 0.0 and 1.0 inclusive");
      }

      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setProgress(var1);
      } else {
         if (var2 <= 0) {
            if (this.mTransitionLastPosition == 1.0F && this.mCurrentState == this.mEndState) {
               this.setState(MotionLayout.TransitionState.MOVING);
            }

            this.mCurrentState = this.mBeginState;
            if (this.mTransitionLastPosition == 0.0F) {
               this.setState(MotionLayout.TransitionState.FINISHED);
            }
         } else if (var1 >= 1.0F) {
            if (this.mTransitionLastPosition == 0.0F && this.mCurrentState == this.mBeginState) {
               this.setState(MotionLayout.TransitionState.MOVING);
            }

            this.mCurrentState = this.mEndState;
            if (this.mTransitionLastPosition == 1.0F) {
               this.setState(MotionLayout.TransitionState.FINISHED);
            }
         } else {
            this.mCurrentState = -1;
            this.setState(MotionLayout.TransitionState.MOVING);
         }

         if (this.mScene != null) {
            this.mTransitionInstantly = true;
            this.mTransitionGoalPosition = var1;
            this.mTransitionPosition = var1;
            this.mTransitionLastTime = -1L;
            this.mAnimationStartTime = -1L;
            this.mInterpolator = null;
            this.mInTransition = true;
            this.invalidate();
         }
      }
   }

   public void setProgress(float var1, float var2) {
      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setProgress(var1);
         this.mStateCache.setVelocity(var2);
      } else {
         this.setProgress(var1);
         this.setState(MotionLayout.TransitionState.MOVING);
         this.mLastVelocity = var2;
         float var3 = 1.0F;
         float var5;
         int var4 = (var5 = var2 - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
         if (var4 != 0) {
            if (var4 <= 0) {
               var3 = 0.0F;
            }

            this.animateTo(var3);
         } else if (var1 != 0.0F && var1 != 1.0F) {
            if (!(var1 > 0.5F)) {
               var3 = 0.0F;
            }

            this.animateTo(var3);
         }
      }
   }

   public void setScene(MotionScene var1) {
      this.mScene = var1;
      var1.setRtl(this.isRtl());
      this.rebuildScene();
   }

   void setStartState(int var1) {
      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setStartState(var1);
         this.mStateCache.setEndState(var1);
      } else {
         this.mCurrentState = var1;
      }
   }

   @Override
   public void setState(int var1, int var2, int var3) {
      this.setState(MotionLayout.TransitionState.SETUP);
      this.mCurrentState = var1;
      this.mBeginState = -1;
      this.mEndState = -1;
      if (this.mConstraintLayoutSpec != null) {
         this.mConstraintLayoutSpec.updateConstraints(var1, (float)var2, (float)var3);
      } else {
         MotionScene var4 = this.mScene;
         if (var4 != null) {
            var4.getConstraintSet(var1).applyTo(this);
         }
      }
   }

   void setState(MotionLayout.TransitionState var1) {
      if (var1 != MotionLayout.TransitionState.FINISHED || this.mCurrentState != -1) {
         MotionLayout.TransitionState var3 = this.mTransitionState;
         this.mTransitionState = var1;
         if (var3 == MotionLayout.TransitionState.MOVING && var1 == MotionLayout.TransitionState.MOVING) {
            this.fireTransitionChange();
         }

         int var2 = <unrepresentable>.$SwitchMap$androidx$constraintlayout$motion$widget$MotionLayout$TransitionState[var3.ordinal()];
         if (var2 != 1 && var2 != 2) {
            if (var2 == 3 && var1 == MotionLayout.TransitionState.FINISHED) {
               this.fireTransitionCompleted();
            }
         } else {
            if (var1 == MotionLayout.TransitionState.MOVING) {
               this.fireTransitionChange();
            }

            if (var1 == MotionLayout.TransitionState.FINISHED) {
               this.fireTransitionCompleted();
            }
         }
      }
   }

   public void setTransition(int var1) {
      if (this.mScene != null) {
         MotionScene.Transition var5 = this.getTransition(var1);
         this.mBeginState = var5.getStartConstraintSetId();
         this.mEndState = var5.getEndConstraintSetId();
         if (!this.isAttachedToWindow()) {
            if (this.mStateCache == null) {
               this.mStateCache = new MotionLayout.StateCache(this);
            }

            this.mStateCache.setStartState(this.mBeginState);
            this.mStateCache.setEndState(this.mEndState);
            return;
         }

         float var2 = Float.NaN;
         var1 = this.mCurrentState;
         int var4 = this.mBeginState;
         float var3 = 0.0F;
         if (var1 == var4) {
            var2 = 0.0F;
         } else if (var1 == this.mEndState) {
            var2 = 1.0F;
         }

         this.mScene.setTransition(var5);
         this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
         this.rebuildScene();
         if (this.mTransitionLastPosition != var2) {
            if (var2 == 0.0F) {
               this.endTrigger(true);
               this.mScene.getConstraintSet(this.mBeginState).applyTo(this);
            } else if (var2 == 1.0F) {
               this.endTrigger(false);
               this.mScene.getConstraintSet(this.mEndState).applyTo(this);
            }
         }

         if (!Float.isNaN(var2)) {
            var3 = var2;
         }

         this.mTransitionLastPosition = var3;
         if (Float.isNaN(var2)) {
            StringBuilder var7 = new StringBuilder();
            var7.append(Debug.getLocation());
            var7.append(" transitionToStart ");
            Log.v("MotionLayout", var7.toString());
            this.transitionToStart();
         } else {
            this.setProgress(var2);
         }
      }
   }

   public void setTransition(int var1, int var2) {
      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setStartState(var1);
         this.mStateCache.setEndState(var2);
      } else {
         MotionScene var3 = this.mScene;
         if (var3 != null) {
            this.mBeginState = var1;
            this.mEndState = var2;
            var3.setTransition(var1, var2);
            this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(var1), this.mScene.getConstraintSet(var2));
            this.rebuildScene();
            this.mTransitionLastPosition = 0.0F;
            this.transitionToStart();
         }
      }
   }

   protected void setTransition(MotionScene.Transition var1) {
      this.mScene.setTransition(var1);
      this.setState(MotionLayout.TransitionState.SETUP);
      if (this.mCurrentState == this.mScene.getEndId()) {
         this.mTransitionLastPosition = 1.0F;
         this.mTransitionPosition = 1.0F;
         this.mTransitionGoalPosition = 1.0F;
      } else {
         this.mTransitionLastPosition = 0.0F;
         this.mTransitionPosition = 0.0F;
         this.mTransitionGoalPosition = 0.0F;
      }

      long var4;
      if (var1.isTransitionFlag(1)) {
         var4 = -1L;
      } else {
         var4 = this.getNanoTime();
      }

      this.mTransitionLastTime = var4;
      int var2 = this.mScene.getStartId();
      int var3 = this.mScene.getEndId();
      if (var2 != this.mBeginState || var3 != this.mEndState) {
         this.mBeginState = var2;
         this.mEndState = var3;
         this.mScene.setTransition(var2, var3);
         this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
         this.mModel.setMeasuredId(this.mBeginState, this.mEndState);
         this.mModel.reEvaluateState();
         this.rebuildScene();
      }
   }

   public void setTransitionDuration(int var1) {
      MotionScene var2 = this.mScene;
      if (var2 == null) {
         Log.e("MotionLayout", "MotionScene not defined");
      } else {
         var2.setDuration(var1);
      }
   }

   public void setTransitionListener(MotionLayout.TransitionListener var1) {
      this.mTransitionListener = var1;
   }

   public void setTransitionState(Bundle var1) {
      if (this.mStateCache == null) {
         this.mStateCache = new MotionLayout.StateCache(this);
      }

      this.mStateCache.setTransitionState(var1);
      if (this.isAttachedToWindow()) {
         this.mStateCache.apply();
      }
   }

   @Override
   public String toString() {
      Context var2 = this.getContext();
      StringBuilder var1 = new StringBuilder();
      var1.append(Debug.getName(var2, this.mBeginState));
      var1.append("->");
      var1.append(Debug.getName(var2, this.mEndState));
      var1.append(" (pos:");
      var1.append(this.mTransitionLastPosition);
      var1.append(" Dpos/Dt:");
      var1.append(this.mLastVelocity);
      return var1.toString();
   }

   public void touchAnimateTo(int var1, float var2, float var3) {
      if (this.mScene != null) {
         if (this.mTransitionLastPosition != var2) {
            label64: {
               this.mTemporalInterpolator = true;
               this.mAnimationStartTime = this.getNanoTime();
               this.mTransitionDuration = (float)this.mScene.getDuration() / 1000.0F;
               this.mTransitionGoalPosition = var2;
               this.mInTransition = true;
               if (var1 != 0 && var1 != 1 && var1 != 2) {
                  if (var1 == 4) {
                     this.mDecelerateLogic.config(var3, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                     this.mInterpolator = this.mDecelerateLogic;
                     break label64;
                  }

                  if (var1 == 5) {
                     if (willJump(var3, this.mTransitionLastPosition, this.mScene.getMaxAcceleration())) {
                        this.mDecelerateLogic.config(var3, this.mTransitionLastPosition, this.mScene.getMaxAcceleration());
                        this.mInterpolator = this.mDecelerateLogic;
                     } else {
                        this.mStopLogic
                           .config(
                              this.mTransitionLastPosition,
                              var2,
                              var3,
                              this.mTransitionDuration,
                              this.mScene.getMaxAcceleration(),
                              this.mScene.getMaxVelocity()
                           );
                        this.mLastVelocity = 0.0F;
                        var1 = this.mCurrentState;
                        this.mTransitionGoalPosition = var2;
                        this.mCurrentState = var1;
                        this.mInterpolator = this.mStopLogic;
                     }
                     break label64;
                  }

                  if (var1 != 6 && var1 != 7) {
                     break label64;
                  }
               }

               if (var1 == 1 || var1 == 7) {
                  var2 = 0.0F;
               } else if (var1 == 2 || var1 == 6) {
                  var2 = 1.0F;
               }

               if (this.mScene.getAutoCompleteMode() == 0) {
                  this.mStopLogic
                     .config(this.mTransitionLastPosition, var2, var3, this.mTransitionDuration, this.mScene.getMaxAcceleration(), this.mScene.getMaxVelocity());
               } else {
                  this.mStopLogic
                     .springConfig(
                        this.mTransitionLastPosition,
                        var2,
                        var3,
                        this.mScene.getSpringMass(),
                        this.mScene.getSpringStiffiness(),
                        this.mScene.getSpringDamping(),
                        this.mScene.getSpringStopThreshold(),
                        this.mScene.getSpringBoundary()
                     );
               }

               var1 = this.mCurrentState;
               this.mTransitionGoalPosition = var2;
               this.mCurrentState = var1;
               this.mInterpolator = this.mStopLogic;
            }

            this.mTransitionInstantly = false;
            this.mAnimationStartTime = this.getNanoTime();
            this.invalidate();
         }
      }
   }

   public void touchSpringTo(float var1, float var2) {
      if (this.mScene != null) {
         if (this.mTransitionLastPosition != var1) {
            this.mTemporalInterpolator = true;
            this.mAnimationStartTime = this.getNanoTime();
            this.mTransitionDuration = (float)this.mScene.getDuration() / 1000.0F;
            this.mTransitionGoalPosition = var1;
            this.mInTransition = true;
            this.mStopLogic
               .springConfig(
                  this.mTransitionLastPosition,
                  var1,
                  var2,
                  this.mScene.getSpringMass(),
                  this.mScene.getSpringStiffiness(),
                  this.mScene.getSpringDamping(),
                  this.mScene.getSpringStopThreshold(),
                  this.mScene.getSpringBoundary()
               );
            int var3 = this.mCurrentState;
            this.mTransitionGoalPosition = var1;
            this.mCurrentState = var3;
            this.mInterpolator = this.mStopLogic;
            this.mTransitionInstantly = false;
            this.mAnimationStartTime = this.getNanoTime();
            this.invalidate();
         }
      }
   }

   public void transitionToEnd() {
      this.animateTo(1.0F);
      this.mOnComplete = null;
   }

   public void transitionToEnd(Runnable var1) {
      this.animateTo(1.0F);
      this.mOnComplete = var1;
   }

   public void transitionToStart() {
      this.animateTo(0.0F);
   }

   public void transitionToState(int var1) {
      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setEndState(var1);
      } else {
         this.transitionToState(var1, -1, -1);
      }
   }

   public void transitionToState(int var1, int var2) {
      if (!this.isAttachedToWindow()) {
         if (this.mStateCache == null) {
            this.mStateCache = new MotionLayout.StateCache(this);
         }

         this.mStateCache.setEndState(var1);
      } else {
         this.transitionToState(var1, -1, -1, var2);
      }
   }

   public void transitionToState(int var1, int var2, int var3) {
      this.transitionToState(var1, var2, var3, -1);
   }

   public void transitionToState(int var1, int var2, int var3, int var4) {
      MotionScene var11 = this.mScene;
      int var10 = var1;
      if (var11 != null) {
         var10 = var1;
         if (var11.mStateSet != null) {
            var2 = this.mScene.mStateSet.convertToConstraintSet(this.mCurrentState, var1, (float)var2, (float)var3);
            var10 = var1;
            if (var2 != -1) {
               var10 = var2;
            }
         }
      }

      var1 = this.mCurrentState;
      if (var1 != var10) {
         if (this.mBeginState == var10) {
            this.animateTo(0.0F);
            if (var4 > 0) {
               this.mTransitionDuration = (float)var4 / 1000.0F;
            }
         } else if (this.mEndState == var10) {
            this.animateTo(1.0F);
            if (var4 > 0) {
               this.mTransitionDuration = (float)var4 / 1000.0F;
            }
         } else {
            this.mEndState = var10;
            if (var1 != -1) {
               this.setTransition(var1, var10);
               this.animateTo(1.0F);
               this.mTransitionLastPosition = 0.0F;
               this.transitionToEnd();
               if (var4 > 0) {
                  this.mTransitionDuration = (float)var4 / 1000.0F;
               }
            } else {
               byte var23 = 0;
               this.mTemporalInterpolator = false;
               this.mTransitionGoalPosition = 1.0F;
               this.mTransitionPosition = 0.0F;
               this.mTransitionLastPosition = 0.0F;
               this.mTransitionLastTime = this.getNanoTime();
               this.mAnimationStartTime = this.getNanoTime();
               this.mTransitionInstantly = false;
               this.mInterpolator = null;
               if (var4 == -1) {
                  this.mTransitionDuration = (float)this.mScene.getDuration() / 1000.0F;
               }

               this.mBeginState = -1;
               this.mScene.setTransition(-1, this.mEndState);
               SparseArray var28 = new SparseArray();
               if (var4 == 0) {
                  this.mTransitionDuration = (float)this.mScene.getDuration() / 1000.0F;
               } else if (var4 > 0) {
                  this.mTransitionDuration = (float)var4 / 1000.0F;
               }

               var4 = this.getChildCount();
               this.mFrameArrayList.clear();

               for (int var15 = 0; var15 < var4; var15++) {
                  View var13 = this.getChildAt(var15);
                  MotionController var12 = new MotionController(var13);
                  this.mFrameArrayList.put(var13, var12);
                  var28.put(var13.getId(), this.mFrameArrayList.get(var13));
               }

               this.mInTransition = true;
               this.mModel.initFrom(this.mLayoutWidget, null, this.mScene.getConstraintSet(var10));
               this.rebuildScene();
               this.mModel.build();
               this.computeCurrentPositions();
               var2 = this.getWidth();
               var10 = this.getHeight();
               if (this.mDecoratorsHelpers != null) {
                  for (int var16 = 0; var16 < var4; var16++) {
                     MotionController var29 = this.mFrameArrayList.get(this.getChildAt(var16));
                     if (var29 != null) {
                        this.mScene.getKeyFrames(var29);
                     }
                  }

                  Iterator var30 = this.mDecoratorsHelpers.iterator();

                  while (var30.hasNext()) {
                     ((MotionHelper)var30.next()).onPreSetup(this, this.mFrameArrayList);
                  }

                  for (int var17 = 0; var17 < var4; var17++) {
                     MotionController var31 = this.mFrameArrayList.get(this.getChildAt(var17));
                     if (var31 != null) {
                        var31.setup(var2, var10, this.mTransitionDuration, this.getNanoTime());
                     }
                  }
               } else {
                  for (int var18 = 0; var18 < var4; var18++) {
                     MotionController var32 = this.mFrameArrayList.get(this.getChildAt(var18));
                     if (var32 != null) {
                        this.mScene.getKeyFrames(var32);
                        var32.setup(var2, var10, this.mTransitionDuration, this.getNanoTime());
                     }
                  }
               }

               float var7 = this.mScene.getStaggered();
               if (var7 != 0.0F) {
                  float var6 = Float.MAX_VALUE;
                  float var5 = -Float.MAX_VALUE;
                  var2 = 0;

                  while (true) {
                     var1 = var23;
                     if (var2 >= var4) {
                        while (var1 < var4) {
                           MotionController var34 = this.mFrameArrayList.get(this.getChildAt(var1));
                           float var9 = var34.getFinalX();
                           float var26 = var34.getFinalY();
                           var34.mStaggerScale = 1.0F / (1.0F - var7);
                           var34.mStaggerOffset = var7 - (var9 + var26 - var6) * var7 / (var5 - var6);
                           var1++;
                        }
                        break;
                     }

                     MotionController var33 = this.mFrameArrayList.get(this.getChildAt(var2));
                     float var8 = var33.getFinalX();
                     var8 = var33.getFinalY() + var8;
                     var6 = Math.min(var6, var8);
                     var5 = Math.max(var5, var8);
                     var2++;
                  }
               }

               this.mTransitionPosition = 0.0F;
               this.mTransitionLastPosition = 0.0F;
               this.mInTransition = true;
               this.invalidate();
            }
         }
      }
   }

   public void updateState() {
      this.mModel.initFrom(this.mLayoutWidget, this.mScene.getConstraintSet(this.mBeginState), this.mScene.getConstraintSet(this.mEndState));
      this.rebuildScene();
   }

   public void updateState(int var1, ConstraintSet var2) {
      MotionScene var3 = this.mScene;
      if (var3 != null) {
         var3.setConstraintSet(var1, var2);
      }

      this.updateState();
      if (this.mCurrentState == var1) {
         var2.applyTo(this);
      }
   }

   public void updateStateAnimate(int var1, ConstraintSet var2, int var3) {
      if (this.mScene != null) {
         if (this.mCurrentState == var1) {
            this.updateState(R.id.view_transition, this.getConstraintSet(var1));
            this.setState(R.id.view_transition, -1, -1);
            this.updateState(var1, var2);
            MotionScene.Transition var4 = new MotionScene.Transition(-1, this.mScene, R.id.view_transition, var1);
            var4.setDuration(var3);
            this.setTransition(var4);
            this.transitionToEnd();
         }
      }
   }

   public void viewTransition(int var1, View... var2) {
      MotionScene var3 = this.mScene;
      if (var3 != null) {
         var3.viewTransition(var1, var2);
      } else {
         Log.e("MotionLayout", " no motionScene");
      }
   }

   class DecelerateInterpolator extends MotionInterpolator {
      float currentP;
      float initalV;
      float maxA;
      final MotionLayout this$0;

      DecelerateInterpolator(MotionLayout var1) {
         this.this$0 = var1;
         this.initalV = 0.0F;
         this.currentP = 0.0F;
      }

      public void config(float var1, float var2, float var3) {
         this.initalV = var1;
         this.currentP = var2;
         this.maxA = var3;
      }

      @Override
      public float getInterpolation(float var1) {
         float var3 = this.initalV;
         float var7;
         if (var3 > 0.0F) {
            float var4 = this.maxA;
            var7 = var1;
            if (var3 / var4 < var1) {
               var7 = var3 / var4;
            }

            this.this$0.mLastVelocity = var3 - var4 * var7;
            var7 = this.initalV * var7 - this.maxA * var7 * var7 / 2.0F;
            var1 = this.currentP;
         } else {
            float var5 = -var3;
            float var9 = this.maxA;
            var7 = var1;
            if (var5 / var9 < var1) {
               var7 = -var3 / var9;
            }

            this.this$0.mLastVelocity = var3 + var9 * var7;
            var7 = this.initalV * var7 + this.maxA * var7 * var7 / 2.0F;
            var1 = this.currentP;
         }

         return var7 + var1;
      }

      @Override
      public float getVelocity() {
         return this.this$0.mLastVelocity;
      }
   }

   private class DevModeDraw {
      private static final int DEBUG_PATH_TICKS_PER_MS = 16;
      final int DIAMOND_SIZE;
      final int GRAPH_COLOR;
      final int KEYFRAME_COLOR;
      final int RED_COLOR;
      final int SHADOW_COLOR;
      Rect mBounds;
      DashPathEffect mDashPathEffect;
      Paint mFillPaint;
      int mKeyFrameCount;
      float[] mKeyFramePoints;
      Paint mPaint;
      Paint mPaintGraph;
      Paint mPaintKeyframes;
      Path mPath;
      int[] mPathMode;
      float[] mPoints;
      boolean mPresentationMode;
      private float[] mRectangle;
      int mShadowTranslate;
      Paint mTextPaint;
      final MotionLayout this$0;

      public DevModeDraw(MotionLayout var1) {
         this.this$0 = var1;
         this.RED_COLOR = -21965;
         this.KEYFRAME_COLOR = -2067046;
         this.GRAPH_COLOR = -13391360;
         this.SHADOW_COLOR = 1996488704;
         this.DIAMOND_SIZE = 10;
         this.mBounds = new Rect();
         this.mPresentationMode = false;
         this.mShadowTranslate = 1;
         Paint var2 = new Paint();
         this.mPaint = var2;
         var2.setAntiAlias(true);
         this.mPaint.setColor(-21965);
         this.mPaint.setStrokeWidth(2.0F);
         this.mPaint.setStyle(Style.STROKE);
         var2 = new Paint();
         this.mPaintKeyframes = var2;
         var2.setAntiAlias(true);
         this.mPaintKeyframes.setColor(-2067046);
         this.mPaintKeyframes.setStrokeWidth(2.0F);
         this.mPaintKeyframes.setStyle(Style.STROKE);
         var2 = new Paint();
         this.mPaintGraph = var2;
         var2.setAntiAlias(true);
         this.mPaintGraph.setColor(-13391360);
         this.mPaintGraph.setStrokeWidth(2.0F);
         this.mPaintGraph.setStyle(Style.STROKE);
         var2 = new Paint();
         this.mTextPaint = var2;
         var2.setAntiAlias(true);
         this.mTextPaint.setColor(-13391360);
         this.mTextPaint.setTextSize(var1.getContext().getResources().getDisplayMetrics().density * 12.0F);
         this.mRectangle = new float[8];
         Paint var3 = new Paint();
         this.mFillPaint = var3;
         var3.setAntiAlias(true);
         DashPathEffect var4 = new DashPathEffect(new float[]{4.0F, 8.0F}, 0.0F);
         this.mDashPathEffect = var4;
         this.mPaintGraph.setPathEffect(var4);
         this.mKeyFramePoints = new float[100];
         this.mPathMode = new int[50];
         if (this.mPresentationMode) {
            this.mPaint.setStrokeWidth(8.0F);
            this.mFillPaint.setStrokeWidth(8.0F);
            this.mPaintKeyframes.setStrokeWidth(8.0F);
            this.mShadowTranslate = 4;
         }
      }

      private void drawBasicPath(Canvas var1) {
         var1.drawLines(this.mPoints, this.mPaint);
      }

      private void drawPathAsConfigured(Canvas var1) {
         int var3 = 0;
         boolean var4 = false;

         boolean var2;
         for (var2 = false; var3 < this.mKeyFrameCount; var3++) {
            int[] var5 = this.mPathMode;
            if (var5[var3] == 1) {
               var4 = true;
            }

            if (var5[var3] == 0) {
               var2 = true;
            }
         }

         if (var4) {
            this.drawPathRelative(var1);
         }

         if (var2) {
            this.drawPathCartesian(var1);
         }
      }

      private void drawPathCartesian(Canvas var1) {
         float[] var6 = this.mPoints;
         float var3 = var6[0];
         float var4 = var6[1];
         float var2 = var6[var6.length - 2];
         float var5 = var6[var6.length - 1];
         var1.drawLine(Math.min(var3, var2), Math.max(var4, var5), Math.max(var3, var2), Math.max(var4, var5), this.mPaintGraph);
         var1.drawLine(Math.min(var3, var2), Math.min(var4, var5), Math.min(var3, var2), Math.max(var4, var5), this.mPaintGraph);
      }

      private void drawPathCartesianTicks(Canvas var1, float var2, float var3) {
         float[] var12 = this.mPoints;
         float var7 = var12[0];
         float var6 = var12[1];
         float var9 = var12[var12.length - 2];
         float var11 = var12[var12.length - 1];
         float var10 = Math.min(var7, var9);
         float var5 = Math.max(var6, var11);
         float var8 = var2 - Math.min(var7, var9);
         float var4 = Math.max(var6, var11) - var3;
         StringBuilder var13 = new StringBuilder();
         var13.append("");
         var13.append((float)((int)((double)(var8 * 100.0F / Math.abs(var9 - var7)) + 0.5)) / 100.0F);
         String var14 = var13.toString();
         this.getTextBounds(var14, this.mTextPaint);
         var1.drawText(var14, var8 / 2.0F - (float)(this.mBounds.width() / 2) + var10, var3 - 20.0F, this.mTextPaint);
         var1.drawLine(var2, var3, Math.min(var7, var9), var3, this.mPaintGraph);
         StringBuilder var15 = new StringBuilder();
         var15.append("");
         var15.append((float)((int)((double)(var4 * 100.0F / Math.abs(var11 - var6)) + 0.5)) / 100.0F);
         String var16 = var15.toString();
         this.getTextBounds(var16, this.mTextPaint);
         var1.drawText(var16, var2 + 5.0F, var5 - (var4 / 2.0F - (float)(this.mBounds.height() / 2)), this.mTextPaint);
         var1.drawLine(var2, var3, var2, Math.max(var6, var11), this.mPaintGraph);
      }

      private void drawPathRelative(Canvas var1) {
         float[] var2 = this.mPoints;
         var1.drawLine(var2[0], var2[1], var2[var2.length - 2], var2[var2.length - 1], this.mPaintGraph);
      }

      private void drawPathRelativeTicks(Canvas var1, float var2, float var3) {
         float[] var10 = this.mPoints;
         float var6 = var10[0];
         float var5 = var10[1];
         float var8 = var10[var10.length - 2];
         float var7 = var10[var10.length - 1];
         float var4 = (float)Math.hypot((double)(var6 - var8), (double)(var5 - var7));
         float var9 = var8 - var6;
         var8 = var7 - var5;
         var7 = ((var2 - var6) * var9 + (var3 - var5) * var8) / (var4 * var4);
         var6 += var9 * var7;
         var5 += var7 * var8;
         Path var17 = new Path();
         var17.moveTo(var2, var3);
         var17.lineTo(var6, var5);
         var7 = (float)Math.hypot((double)(var6 - var2), (double)(var5 - var3));
         StringBuilder var11 = new StringBuilder();
         var11.append("");
         var11.append((float)((int)(var7 * 100.0F / var4)) / 100.0F);
         String var18 = var11.toString();
         this.getTextBounds(var18, this.mTextPaint);
         var1.drawTextOnPath(var18, var17, var7 / 2.0F - (float)(this.mBounds.width() / 2), -20.0F, this.mTextPaint);
         var1.drawLine(var2, var3, var6, var5, this.mPaintGraph);
      }

      private void drawPathScreenTicks(Canvas var1, float var2, float var3, int var4, int var5) {
         StringBuilder var6 = new StringBuilder();
         var6.append("");
         var6.append((float)((int)((double)((var2 - (float)(var4 / 2)) * 100.0F / (float)(this.this$0.getWidth() - var4)) + 0.5)) / 100.0F);
         String var7 = var6.toString();
         this.getTextBounds(var7, this.mTextPaint);
         var1.drawText(var7, var2 / 2.0F - (float)(this.mBounds.width() / 2) + 0.0F, var3 - 20.0F, this.mTextPaint);
         var1.drawLine(var2, var3, Math.min(0.0F, 1.0F), var3, this.mPaintGraph);
         var6 = new StringBuilder();
         var6.append("");
         var6.append((float)((int)((double)((var3 - (float)(var5 / 2)) * 100.0F / (float)(this.this$0.getHeight() - var5)) + 0.5)) / 100.0F);
         String var9 = var6.toString();
         this.getTextBounds(var9, this.mTextPaint);
         var1.drawText(var9, var2 + 5.0F, 0.0F - (var3 / 2.0F - (float)(this.mBounds.height() / 2)), this.mTextPaint);
         var1.drawLine(var2, var3, var2, Math.max(0.0F, 1.0F), this.mPaintGraph);
      }

      private void drawRectangle(Canvas var1, MotionController var2) {
         this.mPath.reset();

         for (int var3 = 0; var3 <= 50; var3++) {
            var2.buildRect((float)var3 / (float)50, this.mRectangle, 0);
            Path var5 = this.mPath;
            float[] var4 = this.mRectangle;
            var5.moveTo(var4[0], var4[1]);
            var5 = this.mPath;
            var4 = this.mRectangle;
            var5.lineTo(var4[2], var4[3]);
            var5 = this.mPath;
            var4 = this.mRectangle;
            var5.lineTo(var4[4], var4[5]);
            Path var8 = this.mPath;
            float[] var11 = this.mRectangle;
            var8.lineTo(var11[6], var11[7]);
            this.mPath.close();
         }

         this.mPaint.setColor(1140850688);
         var1.translate(2.0F, 2.0F);
         var1.drawPath(this.mPath, this.mPaint);
         var1.translate(-2.0F, -2.0F);
         this.mPaint.setColor(-65536);
         var1.drawPath(this.mPath, this.mPaint);
      }

      private void drawTicks(Canvas var1, int var2, int var3, MotionController var4) {
         int var7;
         int var8;
         if (var4.mView != null) {
            var7 = var4.mView.getWidth();
            var8 = var4.mView.getHeight();
         } else {
            var7 = 0;
            var8 = 0;
         }

         for (int var9 = 1; var9 < var3 - 1; var9++) {
            if (var2 != 4 || this.mPathMode[var9 - 1] != 0) {
               float[] var11 = this.mKeyFramePoints;
               int var10 = var9 * 2;
               float var5 = var11[var10];
               float var6 = var11[var10 + 1];
               this.mPath.reset();
               this.mPath.moveTo(var5, var6 + 10.0F);
               this.mPath.lineTo(var5 + 10.0F, var6);
               this.mPath.lineTo(var5, var6 - 10.0F);
               this.mPath.lineTo(var5 - 10.0F, var6);
               this.mPath.close();
               var10 = var9 - 1;
               var4.getKeyFrame(var10);
               if (var2 == 4) {
                  int[] var15 = this.mPathMode;
                  if (var15[var10] == 1) {
                     this.drawPathRelativeTicks(var1, var5 - 0.0F, var6 - 0.0F);
                  } else if (var15[var10] == 0) {
                     this.drawPathCartesianTicks(var1, var5 - 0.0F, var6 - 0.0F);
                  } else if (var15[var10] == 2) {
                     this.drawPathScreenTicks(var1, var5 - 0.0F, var6 - 0.0F, var7, var8);
                  }

                  var1.drawPath(this.mPath, this.mFillPaint);
               }

               if (var2 == 2) {
                  this.drawPathRelativeTicks(var1, var5 - 0.0F, var6 - 0.0F);
               }

               if (var2 == 3) {
                  this.drawPathCartesianTicks(var1, var5 - 0.0F, var6 - 0.0F);
               }

               if (var2 == 6) {
                  this.drawPathScreenTicks(var1, var5 - 0.0F, var6 - 0.0F, var7, var8);
               }

               var1.drawPath(this.mPath, this.mFillPaint);
            }
         }

         float[] var12 = this.mPoints;
         if (var12.length > 1) {
            var1.drawCircle(var12[0], var12[1], 8.0F, this.mPaintKeyframes);
            float[] var13 = this.mPoints;
            var1.drawCircle(var13[var13.length - 2], var13[var13.length - 1], 8.0F, this.mPaintKeyframes);
         }
      }

      private void drawTranslation(Canvas var1, float var2, float var3, float var4, float var5) {
         var1.drawRect(var2, var3, var4, var5, this.mPaintGraph);
         var1.drawLine(var2, var3, var4, var5, this.mPaintGraph);
      }

      public void draw(Canvas var1, HashMap<View, MotionController> var2, int var3, int var4) {
         if (var2 != null && var2.size() != 0) {
            var1.save();
            if (!this.this$0.isInEditMode() && (var4 & 1) == 2) {
               StringBuilder var8 = new StringBuilder();
               var8.append(this.this$0.getContext().getResources().getResourceName(this.this$0.mEndState));
               var8.append(":");
               var8.append(this.this$0.getProgress());
               String var13 = var8.toString();
               var1.drawText(var13, 10.0F, (float)(this.this$0.getHeight() - 30), this.mTextPaint);
               var1.drawText(var13, 11.0F, (float)(this.this$0.getHeight() - 29), this.mPaint);
            }

            for (MotionController var14 : var2.values()) {
               int var6 = var14.getDrawPath();
               int var5 = var6;
               if (var4 > 0) {
                  var5 = var6;
                  if (var6 == 0) {
                     var5 = 1;
                  }
               }

               if (var5 != 0) {
                  this.mKeyFrameCount = var14.buildKeyFrames(this.mKeyFramePoints, this.mPathMode);
                  if (var5 >= 1) {
                     var6 = var3 / 16;
                     float[] var9 = this.mPoints;
                     if (var9 == null || var9.length != var6 * 2) {
                        this.mPoints = new float[var6 * 2];
                        this.mPath = new Path();
                     }

                     int var7 = this.mShadowTranslate;
                     var1.translate((float)var7, (float)var7);
                     this.mPaint.setColor(1996488704);
                     this.mFillPaint.setColor(1996488704);
                     this.mPaintKeyframes.setColor(1996488704);
                     this.mPaintGraph.setColor(1996488704);
                     var14.buildPath(this.mPoints, var6);
                     this.drawAll(var1, var5, this.mKeyFrameCount, var14);
                     this.mPaint.setColor(-21965);
                     this.mPaintKeyframes.setColor(-2067046);
                     this.mFillPaint.setColor(-2067046);
                     this.mPaintGraph.setColor(-13391360);
                     var6 = this.mShadowTranslate;
                     var1.translate((float)(-var6), (float)(-var6));
                     this.drawAll(var1, var5, this.mKeyFrameCount, var14);
                     if (var5 == 5) {
                        this.drawRectangle(var1, var14);
                     }
                  }
               }
            }

            var1.restore();
         }
      }

      public void drawAll(Canvas var1, int var2, int var3, MotionController var4) {
         if (var2 == 4) {
            this.drawPathAsConfigured(var1);
         }

         if (var2 == 2) {
            this.drawPathRelative(var1);
         }

         if (var2 == 3) {
            this.drawPathCartesian(var1);
         }

         this.drawBasicPath(var1);
         this.drawTicks(var1, var2, var3, var4);
      }

      void getTextBounds(String var1, Paint var2) {
         var2.getTextBounds(var1, 0, var1.length(), this.mBounds);
      }
   }

   class Model {
      ConstraintSet mEnd;
      int mEndId;
      ConstraintWidgetContainer mLayoutEnd;
      ConstraintWidgetContainer mLayoutStart;
      ConstraintSet mStart;
      int mStartId;
      final MotionLayout this$0;

      Model(MotionLayout var1) {
         this.this$0 = var1;
         this.mLayoutStart = new ConstraintWidgetContainer();
         this.mLayoutEnd = new ConstraintWidgetContainer();
         this.mStart = null;
         this.mEnd = null;
      }

      private void computeStartEndSize(int var1, int var2) {
         int var5 = this.this$0.getOptimizationLevel();
         if (this.this$0.mCurrentState == this.this$0.getStartState()) {
            MotionLayout var7 = this.this$0;
            ConstraintWidgetContainer var6 = this.mLayoutEnd;
            ConstraintSet var8 = this.mEnd;
            int var3;
            if (var8 != null && var8.mRotate != 0) {
               var3 = var2;
            } else {
               var3 = var1;
            }

            var8 = this.mEnd;
            int var4;
            if (var8 != null && var8.mRotate != 0) {
               var4 = var1;
            } else {
               var4 = var2;
            }

            var7.resolveSystem(var6, var5, var3, var4);
            ConstraintSet var16 = this.mStart;
            if (var16 != null) {
               MotionLayout var13 = this.this$0;
               ConstraintWidgetContainer var20 = this.mLayoutStart;
               if (var16.mRotate == 0) {
                  var3 = var1;
               } else {
                  var3 = var2;
               }

               if (this.mStart.mRotate == 0) {
                  var1 = var2;
               }

               var13.resolveSystem(var20, var5, var3, var1);
            }
         } else {
            ConstraintSet var14 = this.mStart;
            if (var14 != null) {
               MotionLayout var17 = this.this$0;
               ConstraintWidgetContainer var21 = this.mLayoutStart;
               int var10;
               if (var14.mRotate == 0) {
                  var10 = var1;
               } else {
                  var10 = var2;
               }

               int var12;
               if (this.mStart.mRotate == 0) {
                  var12 = var2;
               } else {
                  var12 = var1;
               }

               var17.resolveSystem(var21, var5, var10, var12);
            }

            MotionLayout var18 = this.this$0;
            ConstraintWidgetContainer var15 = this.mLayoutEnd;
            ConstraintSet var22 = this.mEnd;
            int var11;
            if (var22 != null && var22.mRotate != 0) {
               var11 = var2;
            } else {
               var11 = var1;
            }

            var22 = this.mEnd;
            if (var22 == null || var22.mRotate == 0) {
               var1 = var2;
            }

            var18.resolveSystem(var15, var5, var11, var1);
         }
      }

      private void debugLayout(String var1, ConstraintWidgetContainer var2) {
         View var5 = (View)var2.getCompanionWidget();
         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append(" ");
         var6.append(Debug.getName(var5));
         String var27 = var6.toString();
         StringBuilder var11 = new StringBuilder();
         var11.append(var27);
         var11.append("  ========= ");
         var11.append(var2);
         Log.v("MotionLayout", var11.toString());
         int var4 = var2.getChildren().size();

         for (int var3 = 0; var3 < var4; var3++) {
            StringBuilder var12 = new StringBuilder();
            var12.append(var27);
            var12.append("[");
            var12.append(var3);
            var12.append("] ");
            String var7 = var12.toString();
            ConstraintWidget var8 = var2.getChildren().get(var3);
            StringBuilder var9 = new StringBuilder();
            var9.append("");
            ConstraintAnchor var13 = var8.mTop.mTarget;
            String var24 = "_";
            if (var13 != null) {
               var1 = "T";
            } else {
               var1 = "_";
            }

            var9.append(var1);
            var1 = var9.toString();
            var9 = new StringBuilder();
            var9.append(var1);
            if (var8.mBottom.mTarget != null) {
               var1 = "B";
            } else {
               var1 = "_";
            }

            var9.append(var1);
            var1 = var9.toString();
            var9 = new StringBuilder();
            var9.append(var1);
            if (var8.mLeft.mTarget != null) {
               var1 = "L";
            } else {
               var1 = "_";
            }

            var9.append(var1);
            var1 = var9.toString();
            var9 = new StringBuilder();
            var9.append(var1);
            var1 = var24;
            if (var8.mRight.mTarget != null) {
               var1 = "R";
            }

            var9.append(var1);
            String var31 = var9.toString();
            View var10 = (View)var8.getCompanionWidget();
            String var25 = Debug.getName(var10);
            var1 = var25;
            if (var10 instanceof TextView) {
               StringBuilder var22 = new StringBuilder();
               var22.append(var25);
               var22.append("(");
               var22.append(((TextView)var10).getText());
               var22.append(")");
               var1 = var22.toString();
            }

            StringBuilder var26 = new StringBuilder();
            var26.append(var7);
            var26.append("  ");
            var26.append(var1);
            var26.append(" ");
            var26.append(var8);
            var26.append(" ");
            var26.append(var31);
            Log.v("MotionLayout", var26.toString());
         }

         StringBuilder var23 = new StringBuilder();
         var23.append(var27);
         var23.append(" done. ");
         Log.v("MotionLayout", var23.toString());
      }

      private void debugLayoutParam(String var1, ConstraintLayout.LayoutParams var2) {
         StringBuilder var5 = new StringBuilder();
         var5.append(" ");
         String var4;
         if (var2.startToStart != -1) {
            var4 = "SS";
         } else {
            var4 = "__";
         }

         var5.append(var4);
         var4 = var5.toString();
         StringBuilder var6 = new StringBuilder();
         var6.append(var4);
         int var3 = var2.startToEnd;
         String var31 = "|__";
         if (var3 != -1) {
            var4 = "|SE";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.endToStart != -1) {
            var4 = "|ES";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.endToEnd != -1) {
            var4 = "|EE";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.leftToLeft != -1) {
            var4 = "|LL";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.leftToRight != -1) {
            var4 = "|LR";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.rightToLeft != -1) {
            var4 = "|RL";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.rightToRight != -1) {
            var4 = "|RR";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.topToTop != -1) {
            var4 = "|TT";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.topToBottom != -1) {
            var4 = "|TB";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         if (var2.bottomToTop != -1) {
            var4 = "|BT";
         } else {
            var4 = "|__";
         }

         var6.append(var4);
         var4 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var4);
         var4 = var31;
         if (var2.bottomToBottom != -1) {
            var4 = "|BB";
         }

         var6.append(var4);
         String var7 = var6.toString();
         StringBuilder var30 = new StringBuilder();
         var30.append(var1);
         var30.append(var7);
         Log.v("MotionLayout", var30.toString());
      }

      private void debugWidget(String var1, ConstraintWidget var2) {
         StringBuilder var6 = new StringBuilder();
         var6.append(" ");
         ConstraintAnchor var3 = var2.mTop.mTarget;
         String var5 = "B";
         String var4 = "__";
         String var9;
         if (var3 != null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("T");
            String var8;
            if (var2.mTop.mTarget.mType == ConstraintAnchor.Type.TOP) {
               var8 = "T";
            } else {
               var8 = "B";
            }

            var7.append(var8);
            var9 = var7.toString();
         } else {
            var9 = "__";
         }

         var6.append(var9);
         String var10 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var10);
         String var12;
         if (var2.mBottom.mTarget != null) {
            StringBuilder var27 = new StringBuilder();
            var27.append("B");
            String var11 = var5;
            if (var2.mBottom.mTarget.mType == ConstraintAnchor.Type.TOP) {
               var11 = "T";
            }

            var27.append(var11);
            var12 = var27.toString();
         } else {
            var12 = "__";
         }

         var6.append(var12);
         String var13 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var13);
         var3 = var2.mLeft.mTarget;
         var5 = "R";
         String var16;
         if (var3 != null) {
            StringBuilder var28 = new StringBuilder();
            var28.append("L");
            String var15;
            if (var2.mLeft.mTarget.mType == ConstraintAnchor.Type.LEFT) {
               var15 = "L";
            } else {
               var15 = "R";
            }

            var28.append(var15);
            var16 = var28.toString();
         } else {
            var16 = "__";
         }

         var6.append(var16);
         String var17 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var17);
         String var18 = var4;
         if (var2.mRight.mTarget != null) {
            StringBuilder var21 = new StringBuilder();
            var21.append("R");
            String var19 = var5;
            if (var2.mRight.mTarget.mType == ConstraintAnchor.Type.LEFT) {
               var19 = "L";
            }

            var21.append(var19);
            var18 = var21.toString();
         }

         var6.append(var18);
         String var20 = var6.toString();
         StringBuilder var22 = new StringBuilder();
         var22.append(var1);
         var22.append(var20);
         var22.append(" ---  ");
         var22.append(var2);
         Log.v("MotionLayout", var22.toString());
      }

      private void setupConstraintWidget(ConstraintWidgetContainer var1, ConstraintSet var2) {
         SparseArray var3 = new SparseArray();
         Constraints.LayoutParams var4 = new Constraints.LayoutParams(-2, -2);
         var3.clear();
         var3.put(0, var1);
         var3.put(this.this$0.getId(), var1);
         if (var2 != null && var2.mRotate != 0) {
            MotionLayout var5 = this.this$0;
            var5.resolveSystem(
               this.mLayoutEnd,
               var5.getOptimizationLevel(),
               MeasureSpec.makeMeasureSpec(this.this$0.getHeight(), 1073741824),
               MeasureSpec.makeMeasureSpec(this.this$0.getWidth(), 1073741824)
            );
         }

         for (ConstraintWidget var6 : var1.getChildren()) {
            var3.put(((View)var6.getCompanionWidget()).getId(), var6);
         }

         for (ConstraintWidget var7 : var1.getChildren()) {
            View var11 = (View)var7.getCompanionWidget();
            var2.applyToLayoutParams(var11.getId(), var4);
            var7.setWidth(var2.getWidth(var11.getId()));
            var7.setHeight(var2.getHeight(var11.getId()));
            if (var11 instanceof ConstraintHelper) {
               var2.applyToHelper((ConstraintHelper)var11, var7, var4, var3);
               if (var11 instanceof Barrier) {
                  ((Barrier)var11).validateParams();
               }
            }

            if (android.os.Build.VERSION.SDK_INT >= 17) {
               var4.resolveLayoutDirection(this.this$0.getLayoutDirection());
            } else {
               var4.resolveLayoutDirection(0);
            }

            this.this$0.applyConstraintsFromLayoutParams(false, var11, var7, var4, var3);
            if (var2.getVisibilityMode(var11.getId()) == 1) {
               var7.setVisibility(var11.getVisibility());
            } else {
               var7.setVisibility(var2.getVisibility(var11.getId()));
            }
         }

         for (ConstraintWidget var12 : var1.getChildren()) {
            if (var12 instanceof VirtualLayout) {
               ConstraintHelper var9 = (ConstraintHelper)var12.getCompanionWidget();
               Helper var13 = (Helper)var12;
               var9.updatePreLayout(var1, var13, var3);
               ((VirtualLayout)var13).captureWidgets();
            }
         }
      }

      public void build() {
         int var2 = this.this$0.getChildCount();
         this.this$0.mFrameArrayList.clear();
         SparseArray var4 = new SparseArray();
         int[] var5 = new int[var2];

         for (int var1 = 0; var1 < var2; var1++) {
            View var7 = this.this$0.getChildAt(var1);
            MotionController var6 = new MotionController(var7);
            int var3 = var7.getId();
            var5[var1] = var3;
            var4.put(var3, var6);
            this.this$0.mFrameArrayList.put(var7, var6);
         }

         for (int var9 = 0; var9 < var2; var9++) {
            View var12 = this.this$0.getChildAt(var9);
            MotionController var14 = this.this$0.mFrameArrayList.get(var12);
            if (var14 != null) {
               if (this.mStart != null) {
                  ConstraintWidget var8 = this.getWidget(this.mLayoutStart, var12);
                  if (var8 != null) {
                     var14.setStartState(this.this$0.toRect(var8), this.mStart, this.this$0.getWidth(), this.this$0.getHeight());
                  } else if (this.this$0.mDebugPath != 0) {
                     StringBuilder var16 = new StringBuilder();
                     var16.append(Debug.getLocation());
                     var16.append("no widget for  ");
                     var16.append(Debug.getName(var12));
                     var16.append(" (");
                     var16.append(var12.getClass().getName());
                     var16.append(")");
                     Log.e("MotionLayout", var16.toString());
                  }
               } else if (this.this$0.mInRotation) {
                  var14.setStartState(
                     this.this$0.mPreRotate.get(var12), var12, this.this$0.mRotatMode, this.this$0.mPreRotateWidth, this.this$0.mPreRotateHeight
                  );
               }

               if (this.mEnd != null) {
                  ConstraintWidget var17 = this.getWidget(this.mLayoutEnd, var12);
                  if (var17 != null) {
                     var14.setEndState(this.this$0.toRect(var17), this.mEnd, this.this$0.getWidth(), this.this$0.getHeight());
                  } else if (this.this$0.mDebugPath != 0) {
                     StringBuilder var15 = new StringBuilder();
                     var15.append(Debug.getLocation());
                     var15.append("no widget for  ");
                     var15.append(Debug.getName(var12));
                     var15.append(" (");
                     var15.append(var12.getClass().getName());
                     var15.append(")");
                     Log.e("MotionLayout", var15.toString());
                  }
               }
            }
         }

         for (int var10 = 0; var10 < var2; var10++) {
            MotionController var13 = (MotionController)var4.get(var5[var10]);
            int var11 = var13.getAnimateRelativeTo();
            if (var11 != -1) {
               var13.setupRelative((MotionController)var4.get(var11));
            }
         }
      }

      void copy(ConstraintWidgetContainer var1, ConstraintWidgetContainer var2) {
         ArrayList var4 = var1.getChildren();
         HashMap var3 = new HashMap();
         var3.put(var1, var2);
         var2.getChildren().clear();
         var2.copy(var1, var3);

         for (ConstraintWidget var6 : var4) {
            Object var7;
            if (var6 instanceof androidx.constraintlayout.core.widgets.Barrier) {
               var7 = new androidx.constraintlayout.core.widgets.Barrier();
            } else if (var6 instanceof Guideline) {
               var7 = new Guideline();
            } else if (var6 instanceof Flow) {
               var7 = new Flow();
            } else if (var6 instanceof Placeholder) {
               var7 = new Placeholder();
            } else if (var6 instanceof Helper) {
               var7 = new HelperWidget();
            } else {
               var7 = new ConstraintWidget();
            }

            var2.add((ConstraintWidget)var7);
            var3.put(var6, var7);
         }

         for (ConstraintWidget var9 : var4) {
            ((ConstraintWidget)var3.get(var9)).copy(var9, var3);
         }
      }

      ConstraintWidget getWidget(ConstraintWidgetContainer var1, View var2) {
         if (var1.getCompanionWidget() == var2) {
            return var1;
         } else {
            ArrayList var6 = var1.getChildren();
            int var4 = var6.size();

            for (int var3 = 0; var3 < var4; var3++) {
               ConstraintWidget var5 = (ConstraintWidget)var6.get(var3);
               if (var5.getCompanionWidget() == var2) {
                  return var5;
               }
            }

            return null;
         }
      }

      void initFrom(ConstraintWidgetContainer var1, ConstraintSet var2, ConstraintSet var3) {
         this.mStart = var2;
         this.mEnd = var3;
         this.mLayoutStart = new ConstraintWidgetContainer();
         this.mLayoutEnd = new ConstraintWidgetContainer();
         this.mLayoutStart.setMeasurer(this.this$0.mLayoutWidget.getMeasurer());
         this.mLayoutEnd.setMeasurer(this.this$0.mLayoutWidget.getMeasurer());
         this.mLayoutStart.removeAllChildren();
         this.mLayoutEnd.removeAllChildren();
         this.copy(this.this$0.mLayoutWidget, this.mLayoutStart);
         this.copy(this.this$0.mLayoutWidget, this.mLayoutEnd);
         if ((double)this.this$0.mTransitionLastPosition > 0.5) {
            if (var2 != null) {
               this.setupConstraintWidget(this.mLayoutStart, var2);
            }

            this.setupConstraintWidget(this.mLayoutEnd, var3);
         } else {
            this.setupConstraintWidget(this.mLayoutEnd, var3);
            if (var2 != null) {
               this.setupConstraintWidget(this.mLayoutStart, var2);
            }
         }

         this.mLayoutStart.setRtl(this.this$0.isRtl());
         this.mLayoutStart.updateHierarchy();
         this.mLayoutEnd.setRtl(this.this$0.isRtl());
         this.mLayoutEnd.updateHierarchy();
         android.view.ViewGroup.LayoutParams var4 = this.this$0.getLayoutParams();
         if (var4 != null) {
            if (var4.width == -2) {
               this.mLayoutStart.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
               this.mLayoutEnd.setHorizontalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }

            if (var4.height == -2) {
               this.mLayoutStart.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
               this.mLayoutEnd.setVerticalDimensionBehaviour(ConstraintWidget.DimensionBehaviour.WRAP_CONTENT);
            }
         }
      }

      public boolean isNotConfiguredWith(int var1, int var2) {
         boolean var3;
         if (var1 == this.mStartId && var2 == this.mEndId) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      }

      public void measure(int var1, int var2) {
         int var4 = MeasureSpec.getMode(var1);
         int var3 = MeasureSpec.getMode(var2);
         this.this$0.mWidthMeasureMode = var4;
         this.this$0.mHeightMeasureMode = var3;
         this.this$0.getOptimizationLevel();
         this.computeStartEndSize(var1, var2);
         boolean var8;
         if (this.this$0.getParent() instanceof MotionLayout && var4 == 1073741824 && var3 == 1073741824) {
            var8 = 0;
         } else {
            var8 = 1;
         }

         if (var8) {
            this.computeStartEndSize(var1, var2);
            this.this$0.mStartWrapWidth = this.mLayoutStart.getWidth();
            this.this$0.mStartWrapHeight = this.mLayoutStart.getHeight();
            this.this$0.mEndWrapWidth = this.mLayoutEnd.getWidth();
            this.this$0.mEndWrapHeight = this.mLayoutEnd.getHeight();
            MotionLayout var7 = this.this$0;
            boolean var5;
            if (var7.mStartWrapWidth == this.this$0.mEndWrapWidth && this.this$0.mStartWrapHeight == this.this$0.mEndWrapHeight) {
               var5 = false;
            } else {
               var5 = true;
            }

            var7.mMeasureDuringTransition = var5;
         }

         var8 = this.this$0.mStartWrapWidth;
         var4 = this.this$0.mStartWrapHeight;
         if (this.this$0.mWidthMeasureMode == Integer.MIN_VALUE || this.this$0.mWidthMeasureMode == 0) {
            var8 = (int)(
               (float)this.this$0.mStartWrapWidth + this.this$0.mPostInterpolationPosition * (float)(this.this$0.mEndWrapWidth - this.this$0.mStartWrapWidth)
            );
         }

         if (this.this$0.mHeightMeasureMode == Integer.MIN_VALUE || this.this$0.mHeightMeasureMode == 0) {
            var4 = (int)(
               (float)this.this$0.mStartWrapHeight
                  + this.this$0.mPostInterpolationPosition * (float)(this.this$0.mEndWrapHeight - this.this$0.mStartWrapHeight)
            );
         }

         boolean var11;
         if (!this.mLayoutStart.isWidthMeasuredTooSmall() && !this.mLayoutEnd.isWidthMeasuredTooSmall()) {
            var11 = false;
         } else {
            var11 = true;
         }

         boolean var6;
         if (!this.mLayoutStart.isHeightMeasuredTooSmall() && !this.mLayoutEnd.isHeightMeasuredTooSmall()) {
            var6 = false;
         } else {
            var6 = true;
         }

         this.this$0.resolveMeasuredDimension(var1, var2, var8, var4, var11, var6);
      }

      public void reEvaluateState() {
         this.measure(this.this$0.mLastWidthMeasureSpec, this.this$0.mLastHeightMeasureSpec);
         this.this$0.setupMotionViews();
      }

      public void setMeasuredId(int var1, int var2) {
         this.mStartId = var1;
         this.mEndId = var2;
      }
   }

   protected interface MotionTracker {
      void addMovement(MotionEvent var1);

      void clear();

      void computeCurrentVelocity(int var1);

      void computeCurrentVelocity(int var1, float var2);

      float getXVelocity();

      float getXVelocity(int var1);

      float getYVelocity();

      float getYVelocity(int var1);

      void recycle();
   }

   private static class MyTracker implements MotionLayout.MotionTracker {
      private static MotionLayout.MyTracker me = new MotionLayout.MyTracker();
      VelocityTracker tracker;

      public static MotionLayout.MyTracker obtain() {
         me.tracker = VelocityTracker.obtain();
         return me;
      }

      @Override
      public void addMovement(MotionEvent var1) {
         VelocityTracker var2 = this.tracker;
         if (var2 != null) {
            var2.addMovement(var1);
         }
      }

      @Override
      public void clear() {
         VelocityTracker var1 = this.tracker;
         if (var1 != null) {
            var1.clear();
         }
      }

      @Override
      public void computeCurrentVelocity(int var1) {
         VelocityTracker var2 = this.tracker;
         if (var2 != null) {
            var2.computeCurrentVelocity(var1);
         }
      }

      @Override
      public void computeCurrentVelocity(int var1, float var2) {
         VelocityTracker var3 = this.tracker;
         if (var3 != null) {
            var3.computeCurrentVelocity(var1, var2);
         }
      }

      @Override
      public float getXVelocity() {
         VelocityTracker var1 = this.tracker;
         return var1 != null ? var1.getXVelocity() : 0.0F;
      }

      @Override
      public float getXVelocity(int var1) {
         VelocityTracker var2 = this.tracker;
         return var2 != null ? var2.getXVelocity(var1) : 0.0F;
      }

      @Override
      public float getYVelocity() {
         VelocityTracker var1 = this.tracker;
         return var1 != null ? var1.getYVelocity() : 0.0F;
      }

      @Override
      public float getYVelocity(int var1) {
         return this.tracker != null ? this.getYVelocity(var1) : 0.0F;
      }

      @Override
      public void recycle() {
         VelocityTracker var1 = this.tracker;
         if (var1 != null) {
            var1.recycle();
            this.tracker = null;
         }
      }
   }

   class StateCache {
      final String KeyEndState;
      final String KeyProgress;
      final String KeyStartState;
      final String KeyVelocity;
      int endState;
      float mProgress;
      float mVelocity;
      int startState;
      final MotionLayout this$0;

      StateCache(MotionLayout var1) {
         this.this$0 = var1;
         this.mProgress = Float.NaN;
         this.mVelocity = Float.NaN;
         this.startState = -1;
         this.endState = -1;
         this.KeyProgress = "motion.progress";
         this.KeyVelocity = "motion.velocity";
         this.KeyStartState = "motion.StartState";
         this.KeyEndState = "motion.EndState";
      }

      void apply() {
         int var1 = this.startState;
         if (var1 != -1 || this.endState != -1) {
            if (var1 == -1) {
               this.this$0.transitionToState(this.endState);
            } else {
               int var2 = this.endState;
               if (var2 == -1) {
                  this.this$0.setState(var1, -1, -1);
               } else {
                  this.this$0.setTransition(var1, var2);
               }
            }

            this.this$0.setState(MotionLayout.TransitionState.SETUP);
         }

         if (Float.isNaN(this.mVelocity)) {
            if (!Float.isNaN(this.mProgress)) {
               this.this$0.setProgress(this.mProgress);
            }
         } else {
            this.this$0.setProgress(this.mProgress, this.mVelocity);
            this.mProgress = Float.NaN;
            this.mVelocity = Float.NaN;
            this.startState = -1;
            this.endState = -1;
         }
      }

      public Bundle getTransitionState() {
         Bundle var1 = new Bundle();
         var1.putFloat("motion.progress", this.mProgress);
         var1.putFloat("motion.velocity", this.mVelocity);
         var1.putInt("motion.StartState", this.startState);
         var1.putInt("motion.EndState", this.endState);
         return var1;
      }

      public void recordState() {
         this.endState = this.this$0.mEndState;
         this.startState = this.this$0.mBeginState;
         this.mVelocity = this.this$0.getVelocity();
         this.mProgress = this.this$0.getProgress();
      }

      public void setEndState(int var1) {
         this.endState = var1;
      }

      public void setProgress(float var1) {
         this.mProgress = var1;
      }

      public void setStartState(int var1) {
         this.startState = var1;
      }

      public void setTransitionState(Bundle var1) {
         this.mProgress = var1.getFloat("motion.progress");
         this.mVelocity = var1.getFloat("motion.velocity");
         this.startState = var1.getInt("motion.StartState");
         this.endState = var1.getInt("motion.EndState");
      }

      public void setVelocity(float var1) {
         this.mVelocity = var1;
      }
   }

   public interface TransitionListener {
      void onTransitionChange(MotionLayout var1, int var2, int var3, float var4);

      void onTransitionCompleted(MotionLayout var1, int var2);

      void onTransitionStarted(MotionLayout var1, int var2, int var3);

      void onTransitionTrigger(MotionLayout var1, int var2, boolean var3, float var4);
   }

   static enum TransitionState {
      FINISHED,
      MOVING,
      SETUP,
      UNDEFINED;
      private static final MotionLayout.TransitionState[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         MotionLayout.TransitionState var2 = new MotionLayout.TransitionState();
         UNDEFINED = var2;
         MotionLayout.TransitionState var1 = new MotionLayout.TransitionState();
         SETUP = var1;
         MotionLayout.TransitionState var0 = new MotionLayout.TransitionState();
         MOVING = var0;
         MotionLayout.TransitionState var3 = new MotionLayout.TransitionState();
         FINISHED = var3;
         $VALUES = new MotionLayout.TransitionState[]{var2, var1, var0, var3};
      }
   }
}

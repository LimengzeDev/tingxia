package com.scwang.smart.refresh.layout;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import com.scwang.smart.refresh.layout.api.RefreshComponent;
import com.scwang.smart.refresh.layout.api.RefreshContent;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.DimensionStatus;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.kernel.R;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshFooterCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshHeaderCreator;
import com.scwang.smart.refresh.layout.listener.DefaultRefreshInitializer;
import com.scwang.smart.refresh.layout.listener.OnLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.OnMultiListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import com.scwang.smart.refresh.layout.listener.OnRefreshLoadMoreListener;
import com.scwang.smart.refresh.layout.listener.ScrollBoundaryDecider;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import com.scwang.smart.refresh.layout.wrapper.RefreshContentWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshFooterWrapper;
import com.scwang.smart.refresh.layout.wrapper.RefreshHeaderWrapper;

public class SmartRefreshLayout extends ViewGroup implements RefreshLayout, NestedScrollingParent {
   protected static MarginLayoutParams sDefaultMarginLP = new MarginLayoutParams(-1, -1);
   protected static DefaultRefreshFooterCreator sFooterCreator;
   protected static DefaultRefreshHeaderCreator sHeaderCreator;
   protected static DefaultRefreshInitializer sRefreshInitializer;
   protected Runnable animationRunnable;
   protected boolean mAttachedToWindow;
   protected int mCurrentVelocity;
   protected boolean mDisableContentWhenLoading;
   protected boolean mDisableContentWhenRefresh;
   protected char mDragDirection;
   protected float mDragRate;
   protected boolean mEnableAutoLoadMore;
   protected boolean mEnableClipFooterWhenFixedBehind;
   protected boolean mEnableClipHeaderWhenFixedBehind;
   protected boolean mEnableDisallowIntercept;
   protected boolean mEnableFooterFollowWhenNoMoreData;
   protected boolean mEnableFooterTranslationContent;
   protected boolean mEnableHeaderTranslationContent;
   protected boolean mEnableLoadMore;
   protected boolean mEnableLoadMoreWhenContentNotFull;
   protected boolean mEnableNestedScrolling;
   protected boolean mEnableOverScrollBounce;
   protected boolean mEnableOverScrollDrag;
   protected boolean mEnablePreviewInEditMode;
   protected boolean mEnablePureScrollMode;
   protected boolean mEnableRefresh;
   protected boolean mEnableScrollContentWhenLoaded;
   protected boolean mEnableScrollContentWhenRefreshed;
   protected MotionEvent mFalsifyEvent;
   protected int mFixedFooterViewId;
   protected int mFixedHeaderViewId;
   protected int mFloorDuration = 300;
   protected int mFooterBackgroundColor;
   protected int mFooterHeight;
   protected DimensionStatus mFooterHeightStatus;
   protected int mFooterInsetStart;
   protected boolean mFooterLocked;
   protected float mFooterMaxDragRate;
   protected boolean mFooterNeedTouchEventWhenLoading;
   protected boolean mFooterNoMoreData;
   protected boolean mFooterNoMoreDataEffective;
   protected int mFooterTranslationViewId;
   protected float mFooterTriggerRate;
   protected Handler mHandler;
   protected int mHeaderBackgroundColor;
   protected int mHeaderHeight;
   protected DimensionStatus mHeaderHeightStatus;
   protected int mHeaderInsetStart;
   protected float mHeaderMaxDragRate;
   protected boolean mHeaderNeedTouchEventWhenRefreshing;
   protected int mHeaderTranslationViewId;
   protected float mHeaderTriggerRate;
   protected boolean mIsBeingDragged;
   protected RefreshKernel mKernel;
   protected long mLastOpenTime;
   protected int mLastSpinner;
   protected float mLastTouchX;
   protected float mLastTouchY;
   protected OnLoadMoreListener mLoadMoreListener;
   protected boolean mManualFooterTranslationContent;
   protected boolean mManualHeaderTranslationContent;
   protected boolean mManualLoadMore;
   protected int mMaximumVelocity;
   protected int mMinimumVelocity;
   protected NestedScrollingChildHelper mNestedChild;
   protected boolean mNestedInProgress;
   protected NestedScrollingParentHelper mNestedParent;
   protected OnMultiListener mOnMultiListener;
   protected Paint mPaint;
   protected int[] mParentOffsetInWindow;
   protected int[] mPrimaryColors;
   protected int mReboundDuration = 300;
   protected Interpolator mReboundInterpolator;
   protected RefreshContent mRefreshContent;
   protected RefreshComponent mRefreshFooter;
   protected RefreshComponent mRefreshHeader;
   protected OnRefreshListener mRefreshListener;
   protected int mScreenHeightPixels;
   protected ScrollBoundaryDecider mScrollBoundaryDecider;
   protected Scroller mScroller;
   protected int mSpinner;
   protected RefreshState mState;
   protected boolean mSuperDispatchTouchEvent;
   protected int mTotalUnconsumed;
   protected int mTouchSlop;
   protected int mTouchSpinner;
   protected float mTouchX;
   protected float mTouchY;
   protected float mTwoLevelBottomPullUpToCloseRate;
   protected VelocityTracker mVelocityTracker;
   protected boolean mVerticalPermit;
   protected RefreshState mViceState;
   protected ValueAnimator reboundAnimator;

   public SmartRefreshLayout(Context var1) {
      this(var1, null);
   }

   public SmartRefreshLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mDragRate = 0.5F;
      this.mDragDirection = 'n';
      this.mFixedHeaderViewId = -1;
      this.mFixedFooterViewId = -1;
      this.mHeaderTranslationViewId = -1;
      this.mFooterTranslationViewId = -1;
      this.mEnableRefresh = true;
      this.mEnableLoadMore = false;
      this.mEnableClipHeaderWhenFixedBehind = true;
      this.mEnableClipFooterWhenFixedBehind = true;
      this.mEnableHeaderTranslationContent = true;
      this.mEnableFooterTranslationContent = true;
      this.mEnableFooterFollowWhenNoMoreData = false;
      this.mEnablePreviewInEditMode = true;
      this.mEnableOverScrollBounce = true;
      this.mEnableOverScrollDrag = false;
      this.mEnableAutoLoadMore = true;
      this.mEnablePureScrollMode = false;
      this.mEnableScrollContentWhenLoaded = true;
      this.mEnableScrollContentWhenRefreshed = true;
      this.mEnableLoadMoreWhenContentNotFull = true;
      this.mEnableNestedScrolling = true;
      this.mDisableContentWhenRefresh = false;
      this.mDisableContentWhenLoading = false;
      this.mFooterNoMoreData = false;
      this.mFooterNoMoreDataEffective = false;
      this.mManualLoadMore = false;
      this.mManualHeaderTranslationContent = false;
      this.mManualFooterTranslationContent = false;
      this.mParentOffsetInWindow = new int[2];
      this.mNestedChild = new NestedScrollingChildHelper(this);
      this.mNestedParent = new NestedScrollingParentHelper(this);
      this.mHeaderHeightStatus = DimensionStatus.DefaultUnNotify;
      this.mFooterHeightStatus = DimensionStatus.DefaultUnNotify;
      this.mHeaderMaxDragRate = 2.5F;
      this.mFooterMaxDragRate = 2.5F;
      this.mHeaderTriggerRate = 1.0F;
      this.mFooterTriggerRate = 1.0F;
      this.mTwoLevelBottomPullUpToCloseRate = 0.16666667F;
      this.mKernel = new SmartRefreshLayout.RefreshKernelImpl(this);
      this.mState = RefreshState.None;
      this.mViceState = RefreshState.None;
      this.mLastOpenTime = 0L;
      this.mHeaderBackgroundColor = 0;
      this.mFooterBackgroundColor = 0;
      this.mFooterLocked = false;
      this.mVerticalPermit = false;
      this.mFalsifyEvent = null;
      ViewConfiguration var6 = ViewConfiguration.get(var1);
      this.mHandler = new Handler(Looper.getMainLooper());
      this.mScroller = new Scroller(var1);
      this.mVelocityTracker = VelocityTracker.obtain();
      this.mScreenHeightPixels = var1.getResources().getDisplayMetrics().heightPixels;
      this.mReboundInterpolator = new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID);
      this.mTouchSlop = var6.getScaledTouchSlop();
      this.mMinimumVelocity = var6.getScaledMinimumFlingVelocity();
      this.mMaximumVelocity = var6.getScaledMaximumFlingVelocity();
      this.mFooterHeight = SmartUtil.dp2px(60.0F);
      this.mHeaderHeight = SmartUtil.dp2px(100.0F);
      TypedArray var9 = var1.obtainStyledAttributes(var2, R.styleable.SmartRefreshLayout);
      if (!var9.hasValue(R.styleable.SmartRefreshLayout_android_clipToPadding)) {
         super.setClipToPadding(false);
      }

      if (!var9.hasValue(R.styleable.SmartRefreshLayout_android_clipChildren)) {
         super.setClipChildren(false);
      }

      DefaultRefreshInitializer var13 = sRefreshInitializer;
      if (var13 != null) {
         var13.initialize(var1, this);
      }

      this.mDragRate = var9.getFloat(R.styleable.SmartRefreshLayout_srlDragRate, this.mDragRate);
      this.mHeaderMaxDragRate = var9.getFloat(R.styleable.SmartRefreshLayout_srlHeaderMaxDragRate, this.mHeaderMaxDragRate);
      this.mFooterMaxDragRate = var9.getFloat(R.styleable.SmartRefreshLayout_srlFooterMaxDragRate, this.mFooterMaxDragRate);
      this.mHeaderTriggerRate = var9.getFloat(R.styleable.SmartRefreshLayout_srlHeaderTriggerRate, this.mHeaderTriggerRate);
      this.mFooterTriggerRate = var9.getFloat(R.styleable.SmartRefreshLayout_srlFooterTriggerRate, this.mFooterTriggerRate);
      this.mEnableRefresh = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableRefresh, this.mEnableRefresh);
      this.mReboundDuration = var9.getInt(R.styleable.SmartRefreshLayout_srlReboundDuration, this.mReboundDuration);
      this.mEnableLoadMore = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableLoadMore, this.mEnableLoadMore);
      this.mHeaderHeight = var9.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderHeight, this.mHeaderHeight);
      this.mFooterHeight = var9.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterHeight, this.mFooterHeight);
      this.mHeaderInsetStart = var9.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlHeaderInsetStart, this.mHeaderInsetStart);
      this.mFooterInsetStart = var9.getDimensionPixelOffset(R.styleable.SmartRefreshLayout_srlFooterInsetStart, this.mFooterInsetStart);
      this.mDisableContentWhenRefresh = var9.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenRefresh, this.mDisableContentWhenRefresh);
      this.mDisableContentWhenLoading = var9.getBoolean(R.styleable.SmartRefreshLayout_srlDisableContentWhenLoading, this.mDisableContentWhenLoading);
      this.mEnableHeaderTranslationContent = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent, this.mEnableHeaderTranslationContent
      );
      this.mEnableFooterTranslationContent = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent, this.mEnableFooterTranslationContent
      );
      this.mEnablePreviewInEditMode = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePreviewInEditMode, this.mEnablePreviewInEditMode);
      this.mEnableAutoLoadMore = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableAutoLoadMore, this.mEnableAutoLoadMore);
      this.mEnableOverScrollBounce = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollBounce, this.mEnableOverScrollBounce);
      this.mEnablePureScrollMode = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnablePureScrollMode, this.mEnablePureScrollMode);
      this.mEnableScrollContentWhenLoaded = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenLoaded, this.mEnableScrollContentWhenLoaded
      );
      this.mEnableScrollContentWhenRefreshed = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableScrollContentWhenRefreshed, this.mEnableScrollContentWhenRefreshed
      );
      this.mEnableLoadMoreWhenContentNotFull = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableLoadMoreWhenContentNotFull, this.mEnableLoadMoreWhenContentNotFull
      );
      this.mEnableFooterFollowWhenNoMoreData = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenLoadFinished, this.mEnableFooterFollowWhenNoMoreData
      );
      this.mEnableFooterFollowWhenNoMoreData = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableFooterFollowWhenNoMoreData, this.mEnableFooterFollowWhenNoMoreData
      );
      this.mEnableClipHeaderWhenFixedBehind = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableClipHeaderWhenFixedBehind, this.mEnableClipHeaderWhenFixedBehind
      );
      this.mEnableClipFooterWhenFixedBehind = var9.getBoolean(
         R.styleable.SmartRefreshLayout_srlEnableClipFooterWhenFixedBehind, this.mEnableClipFooterWhenFixedBehind
      );
      this.mEnableOverScrollDrag = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableOverScrollDrag, this.mEnableOverScrollDrag);
      this.mFixedHeaderViewId = var9.getResourceId(R.styleable.SmartRefreshLayout_srlFixedHeaderViewId, this.mFixedHeaderViewId);
      this.mFixedFooterViewId = var9.getResourceId(R.styleable.SmartRefreshLayout_srlFixedFooterViewId, this.mFixedFooterViewId);
      this.mHeaderTranslationViewId = var9.getResourceId(R.styleable.SmartRefreshLayout_srlHeaderTranslationViewId, this.mHeaderTranslationViewId);
      this.mFooterTranslationViewId = var9.getResourceId(R.styleable.SmartRefreshLayout_srlFooterTranslationViewId, this.mFooterTranslationViewId);
      boolean var5 = var9.getBoolean(R.styleable.SmartRefreshLayout_srlEnableNestedScrolling, this.mEnableNestedScrolling);
      this.mEnableNestedScrolling = var5;
      this.mNestedChild.setNestedScrollingEnabled(var5);
      if (!this.mManualLoadMore && !var9.hasValue(R.styleable.SmartRefreshLayout_srlEnableLoadMore)) {
         var5 = false;
      } else {
         var5 = true;
      }

      this.mManualLoadMore = var5;
      if (!this.mManualHeaderTranslationContent && !var9.hasValue(R.styleable.SmartRefreshLayout_srlEnableHeaderTranslationContent)) {
         var5 = false;
      } else {
         var5 = true;
      }

      this.mManualHeaderTranslationContent = var5;
      if (!this.mManualFooterTranslationContent && !var9.hasValue(R.styleable.SmartRefreshLayout_srlEnableFooterTranslationContent)) {
         var5 = false;
      } else {
         var5 = true;
      }

      this.mManualFooterTranslationContent = var5;
      DimensionStatus var7;
      if (var9.hasValue(R.styleable.SmartRefreshLayout_srlHeaderHeight)) {
         var7 = DimensionStatus.XmlLayoutUnNotify;
      } else {
         var7 = this.mHeaderHeightStatus;
      }

      this.mHeaderHeightStatus = var7;
      DimensionStatus var8;
      if (var9.hasValue(R.styleable.SmartRefreshLayout_srlFooterHeight)) {
         var8 = DimensionStatus.XmlLayoutUnNotify;
      } else {
         var8 = this.mFooterHeightStatus;
      }

      this.mFooterHeightStatus = var8;
      int var3 = var9.getColor(R.styleable.SmartRefreshLayout_srlAccentColor, 0);
      int var4 = var9.getColor(R.styleable.SmartRefreshLayout_srlPrimaryColor, 0);
      if (var4 != 0) {
         if (var3 != 0) {
            this.mPrimaryColors = new int[]{var4, var3};
         } else {
            this.mPrimaryColors = new int[]{var4};
         }
      } else if (var3 != 0) {
         this.mPrimaryColors = new int[]{0, var3};
      }

      if (this.mEnablePureScrollMode && !this.mManualLoadMore && !this.mEnableLoadMore) {
         this.mEnableLoadMore = true;
      }

      var9.recycle();
   }

   public static void setDefaultRefreshFooterCreator(DefaultRefreshFooterCreator var0) {
      sFooterCreator = var0;
   }

   public static void setDefaultRefreshHeaderCreator(DefaultRefreshHeaderCreator var0) {
      sHeaderCreator = var0;
   }

   public static void setDefaultRefreshInitializer(DefaultRefreshInitializer var0) {
      sRefreshInitializer = var0;
   }

   protected ValueAnimator animSpinner(int var1, int var2, Interpolator var3, int var4) {
      if (this.mSpinner != var1) {
         ValueAnimator var5 = this.reboundAnimator;
         if (var5 != null) {
            var5.setDuration(0L);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
         }

         this.animationRunnable = null;
         var5 = ValueAnimator.ofInt(new int[]{this.mSpinner, var1});
         this.reboundAnimator = var5;
         var5.setDuration((long)var4);
         this.reboundAnimator.setInterpolator(var3);
         this.reboundAnimator.addListener(new AnimatorListenerAdapter(this) {
            final SmartRefreshLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               if (var1 == null || var1.getDuration() != 0L) {
                  this.this$0.reboundAnimator = null;
                  if (this.this$0.mSpinner == 0 && this.this$0.mState != RefreshState.None && !this.this$0.mState.isOpening && !this.this$0.mState.isDragging) {
                     this.this$0.notifyStateChanged(RefreshState.None);
                  } else if (this.this$0.mState != this.this$0.mViceState) {
                     SmartRefreshLayout var2 = this.this$0;
                     var2.setViceState(var2.mState);
                  }
               }
            }
         });
         this.reboundAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
            final SmartRefreshLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               this.this$0.mKernel.moveSpinner((Integer)var1.getAnimatedValue(), false);
            }
         });
         this.reboundAnimator.setStartDelay((long)var2);
         this.reboundAnimator.start();
         return this.reboundAnimator;
      } else {
         return null;
      }
   }

   protected void animSpinnerBounce(float var1) {
      if (this.reboundAnimator == null) {
         if (!(var1 > 0.0F) || this.mState != RefreshState.Refreshing && this.mState != RefreshState.TwoLevel) {
            if (!(var1 < 0.0F)
               || this.mState != RefreshState.Loading
                  && (
                     !this.mEnableFooterFollowWhenNoMoreData
                        || !this.mFooterNoMoreData
                        || !this.mFooterNoMoreDataEffective
                        || !this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
                  )
                  && (
                     !this.mEnableAutoLoadMore
                        || this.mFooterNoMoreData
                        || !this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
                        || this.mState == RefreshState.Refreshing
                  )) {
               if (this.mSpinner == 0 && this.mEnableOverScrollBounce) {
                  this.animationRunnable = new SmartRefreshLayout.BounceRunnable(this, var1, 0);
               }
            } else {
               this.animationRunnable = new SmartRefreshLayout.BounceRunnable(this, var1, -this.mFooterHeight);
            }
         } else {
            this.animationRunnable = new SmartRefreshLayout.BounceRunnable(this, var1, this.mHeaderHeight);
         }
      }
   }

   @Override
   public boolean autoLoadMore() {
      return this.autoLoadMore(0, this.mReboundDuration, (this.mFooterMaxDragRate + this.mFooterTriggerRate) / 2.0F, false);
   }

   @Override
   public boolean autoLoadMore(int var1) {
      return this.autoLoadMore(var1, this.mReboundDuration, (this.mFooterMaxDragRate + this.mFooterTriggerRate) / 2.0F, false);
   }

   @Override
   public boolean autoLoadMore(int var1, int var2, float var3, boolean var4) {
      if (this.mState == RefreshState.None && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore) && !this.mFooterNoMoreData) {
         Runnable var5 = new Runnable(this, var3, var2, var4) {
            final SmartRefreshLayout this$0;
            final boolean val$animationOnly;
            final float val$dragRate;
            final int val$duration;

            {
               this.this$0 = var1;
               this.val$dragRate = var2;
               this.val$duration = var3;
               this.val$animationOnly = var4;
            }

            @Override
            public void run() {
               if (this.this$0.mViceState == RefreshState.Loading) {
                  if (this.this$0.reboundAnimator != null) {
                     this.this$0.reboundAnimator.setDuration(0L);
                     this.this$0.reboundAnimator.cancel();
                     this.this$0.reboundAnimator = null;
                  }

                  SmartRefreshLayout var4 = this.this$0;
                  var4.mLastTouchX = (float)var4.getMeasuredWidth() / 2.0F;
                  this.this$0.mKernel.setState(RefreshState.PullUpToLoad);
                  float var2;
                  if (this.this$0.mFooterHeight == 0) {
                     var2 = this.this$0.mFooterTriggerRate;
                  } else {
                     var2 = (float)this.this$0.mFooterHeight;
                  }

                  float var3 = this.val$dragRate;
                  float var1 = var3;
                  if (var3 < 10.0F) {
                     var1 = var3 * var2;
                  }

                  var4 = this.this$0;
                  var4.reboundAnimator = ValueAnimator.ofInt(new int[]{var4.mSpinner, -((int)var1)});
                  this.this$0.reboundAnimator.setDuration((long)this.val$duration);
                  this.this$0.reboundAnimator.setInterpolator(new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID));
                  this.this$0.reboundAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onAnimationUpdate(ValueAnimator var1) {
                        if (this.this$1.this$0.reboundAnimator != null && this.this$1.this$0.mRefreshFooter != null) {
                           this.this$1.this$0.mKernel.moveSpinner((Integer)var1.getAnimatedValue(), true);
                        }
                     }
                  });
                  this.this$0.reboundAnimator.addListener(new AnimatorListenerAdapter(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onAnimationEnd(Animator var1) {
                        if (var1 == null || var1.getDuration() != 0L) {
                           this.this$1.this$0.reboundAnimator = null;
                           if (this.this$1.this$0.mRefreshFooter != null) {
                              if (this.this$1.this$0.mState != RefreshState.ReleaseToLoad) {
                                 this.this$1.this$0.mKernel.setState(RefreshState.ReleaseToLoad);
                              }

                              this.this$1.this$0.setStateLoading(this.this$1.val$animationOnly ^ true);
                           } else {
                              this.this$1.this$0.mKernel.setState(RefreshState.None);
                           }
                        }
                     }
                  });
                  this.this$0.reboundAnimator.start();
               }
            }
         };
         this.setViceState(RefreshState.Loading);
         if (var1 > 0) {
            this.mHandler.postDelayed(var5, (long)var1);
         } else {
            var5.run();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean autoLoadMoreAnimationOnly() {
      return this.autoLoadMore(0, this.mReboundDuration, (this.mFooterMaxDragRate + this.mFooterTriggerRate) / 2.0F, true);
   }

   @Override
   public boolean autoRefresh() {
      short var1;
      if (this.mAttachedToWindow) {
         var1 = 0;
      } else {
         var1 = 400;
      }

      return this.autoRefresh(var1, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0F, false);
   }

   @Override
   public boolean autoRefresh(int var1) {
      return this.autoRefresh(var1, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0F, false);
   }

   @Override
   public boolean autoRefresh(int var1, int var2, float var3, boolean var4) {
      if (this.mState == RefreshState.None && this.isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
         Runnable var5 = new Runnable(this, var3, var2, var4) {
            final SmartRefreshLayout this$0;
            final boolean val$animationOnly;
            final float val$dragRate;
            final int val$duration;

            {
               this.this$0 = var1;
               this.val$dragRate = var2;
               this.val$duration = var3;
               this.val$animationOnly = var4;
            }

            @Override
            public void run() {
               if (this.this$0.mViceState == RefreshState.Refreshing) {
                  if (this.this$0.reboundAnimator != null) {
                     this.this$0.reboundAnimator.setDuration(0L);
                     this.this$0.reboundAnimator.cancel();
                     this.this$0.reboundAnimator = null;
                  }

                  SmartRefreshLayout var4 = this.this$0;
                  var4.mLastTouchX = (float)var4.getMeasuredWidth() / 2.0F;
                  this.this$0.mKernel.setState(RefreshState.PullDownToRefresh);
                  float var1;
                  if (this.this$0.mHeaderHeight == 0) {
                     var1 = this.this$0.mHeaderTriggerRate;
                  } else {
                     var1 = (float)this.this$0.mHeaderHeight;
                  }

                  float var3 = this.val$dragRate;
                  float var2 = var3;
                  if (var3 < 10.0F) {
                     var2 = var3 * var1;
                  }

                  var4 = this.this$0;
                  var4.reboundAnimator = ValueAnimator.ofInt(new int[]{var4.mSpinner, (int)var2});
                  this.this$0.reboundAnimator.setDuration((long)this.val$duration);
                  this.this$0.reboundAnimator.setInterpolator(new SmartUtil(SmartUtil.INTERPOLATOR_VISCOUS_FLUID));
                  this.this$0.reboundAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onAnimationUpdate(ValueAnimator var1) {
                        if (this.this$1.this$0.reboundAnimator != null && this.this$1.this$0.mRefreshHeader != null) {
                           this.this$1.this$0.mKernel.moveSpinner((Integer)var1.getAnimatedValue(), true);
                        }
                     }
                  });
                  this.this$0.reboundAnimator.addListener(new AnimatorListenerAdapter(this) {
                     final <unrepresentable> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onAnimationEnd(Animator var1) {
                        if (var1 == null || var1.getDuration() != 0L) {
                           this.this$1.this$0.reboundAnimator = null;
                           if (this.this$1.this$0.mRefreshHeader != null) {
                              if (this.this$1.this$0.mState != RefreshState.ReleaseToRefresh) {
                                 this.this$1.this$0.mKernel.setState(RefreshState.ReleaseToRefresh);
                              }

                              this.this$1.this$0.setStateRefreshing(this.this$1.val$animationOnly ^ true);
                           } else {
                              this.this$1.this$0.mKernel.setState(RefreshState.None);
                           }
                        }
                     }
                  });
                  this.this$0.reboundAnimator.start();
               }
            }
         };
         this.setViceState(RefreshState.Refreshing);
         if (var1 > 0) {
            this.mHandler.postDelayed(var5, (long)var1);
         } else {
            var5.run();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean autoRefreshAnimationOnly() {
      short var1;
      if (this.mAttachedToWindow) {
         var1 = 0;
      } else {
         var1 = 400;
      }

      return this.autoRefresh(var1, this.mReboundDuration, (this.mHeaderMaxDragRate + this.mHeaderTriggerRate) / 2.0F, true);
   }

   @Override
   public RefreshLayout closeHeaderOrFooter() {
      if (this.mState == RefreshState.None && (this.mViceState == RefreshState.Refreshing || this.mViceState == RefreshState.Loading)) {
         this.mViceState = RefreshState.None;
      }

      if (this.mState == RefreshState.Refreshing) {
         this.finishRefresh();
      } else if (this.mState == RefreshState.Loading) {
         this.finishLoadMore();
      } else if (this.mKernel.animSpinner(0) == null) {
         this.notifyStateChanged(RefreshState.None);
      } else if (this.mState.isHeader) {
         this.notifyStateChanged(RefreshState.PullDownCanceled);
      } else {
         this.notifyStateChanged(RefreshState.PullUpCanceled);
      }

      return this;
   }

   public void computeScroll() {
      this.mScroller.getCurrY();
      if (this.mScroller.computeScrollOffset()) {
         int var2 = this.mScroller.getFinalY();
         if (var2 < 0 && (this.mEnableRefresh || this.mEnableOverScrollDrag) && this.mRefreshContent.canRefresh()
            || var2 > 0 && (this.mEnableLoadMore || this.mEnableOverScrollDrag) && this.mRefreshContent.canLoadMore()) {
            if (this.mVerticalPermit) {
               float var1;
               if (var2 > 0) {
                  var1 = -this.mScroller.getCurrVelocity();
               } else {
                  var1 = this.mScroller.getCurrVelocity();
               }

               this.animSpinnerBounce(var1);
            }

            this.mScroller.forceFinished(true);
         } else {
            this.mVerticalPermit = true;
            this.invalidate();
         }
      }
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      int var12 = var1.getActionMasked();
      byte var9 = 0;
      byte var10 = 1;
      boolean var6;
      if (var12 == 6) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      int var7;
      if (var6) {
         var7 = var1.getActionIndex();
      } else {
         var7 = -1;
      }

      int var11 = var1.getPointerCount();
      int var8 = 0;
      float var3 = 0.0F;

      float var2;
      for (var2 = 0.0F; var8 < var11; var8++) {
         if (var7 != var8) {
            var3 += var1.getX(var8);
            var2 += var1.getY(var8);
         }
      }

      var7 = var11;
      if (var6) {
         var7 = var11 - 1;
      }

      float var4 = (float)var7;
      var3 /= var4;
      var4 = var2 / var4;
      if ((var12 == 6 || var12 == 5) && this.mIsBeingDragged) {
         this.mTouchY = this.mTouchY + (var4 - this.mLastTouchY);
      }

      this.mLastTouchX = var3;
      this.mLastTouchY = var4;
      if (this.mNestedInProgress) {
         var6 = this.mTotalUnconsumed;
         boolean var13 = super.dispatchTouchEvent(var1);
         if (var12 == 2 && var6 == this.mTotalUnconsumed) {
            var8 = (int)this.mLastTouchX;
            var7 = this.getWidth();
            var2 = this.mLastTouchX;
            if (var7 == 0) {
               var6 = var10;
            } else {
               var6 = var7;
            }

            var2 /= (float)var6;
            if (this.isEnableRefreshOrLoadMore(this.mEnableRefresh) && this.mSpinner > 0) {
               RefreshComponent var20 = this.mRefreshHeader;
               if (var20 != null && var20.isSupportHorizontalDrag()) {
                  this.mRefreshHeader.onHorizontalDrag(var2, var8, var7);
                  return var13;
               }
            }

            if (this.isEnableRefreshOrLoadMore(this.mEnableLoadMore) && this.mSpinner < 0) {
               RefreshComponent var21 = this.mRefreshFooter;
               if (var21 != null && var21.isSupportHorizontalDrag()) {
                  this.mRefreshFooter.onHorizontalDrag(var2, var8, var7);
               }
            }
         }

         return var13;
      } else if (this.isEnabled()
         && (this.mEnableRefresh || this.mEnableLoadMore || this.mEnableOverScrollDrag)
         && (!this.mHeaderNeedTouchEventWhenRefreshing || !this.mState.isOpening && !this.mState.isFinishing || !this.mState.isHeader)
         && (!this.mFooterNeedTouchEventWhenLoading || !this.mState.isOpening && !this.mState.isFinishing || !this.mState.isFooter)) {
         if (!this.interceptAnimatorByAction(var12)
            && !this.mState.isFinishing
            && (this.mState != RefreshState.Loading || !this.mDisableContentWhenLoading)
            && (this.mState != RefreshState.Refreshing || !this.mDisableContentWhenRefresh)) {
            if (var12 == 0) {
               this.mCurrentVelocity = 0;
               this.mVelocityTracker.addMovement(var1);
               this.mScroller.forceFinished(true);
               this.mTouchX = var3;
               this.mTouchY = var4;
               this.mLastSpinner = 0;
               this.mTouchSpinner = this.mSpinner;
               this.mIsBeingDragged = false;
               this.mEnableDisallowIntercept = false;
               this.mSuperDispatchTouchEvent = super.dispatchTouchEvent(var1);
               if (this.mState == RefreshState.TwoLevel && this.mTouchY < (float)this.getMeasuredHeight() * (1.0F - this.mTwoLevelBottomPullUpToCloseRate)) {
                  this.mDragDirection = 'h';
                  return this.mSuperDispatchTouchEvent;
               } else {
                  RefreshContent var42 = this.mRefreshContent;
                  if (var42 != null) {
                     var42.onActionDown(var1);
                  }

                  return true;
               }
            } else {
               if (var12 != 1) {
                  if (var12 == 2) {
                     float var5 = var3 - this.mTouchX;
                     var3 = var4 - this.mTouchY;
                     this.mVelocityTracker.addMovement(var1);
                     var2 = var3;
                     if (!this.mIsBeingDragged) {
                        var2 = var3;
                        if (!this.mEnableDisallowIntercept) {
                           int var29 = this.mDragDirection;
                           var2 = var3;
                           if (var29 != 104) {
                              var2 = var3;
                              if (this.mRefreshContent != null) {
                                 if (var29 == 118 || Math.abs(var3) >= (float)this.mTouchSlop && Math.abs(var5) < Math.abs(var3)) {
                                    this.mDragDirection = 'v';
                                    if (!(var3 > 0.0F)
                                       || this.mSpinner >= 0 && (!this.mEnableOverScrollDrag && !this.mEnableRefresh || !this.mRefreshContent.canRefresh())) {
                                       if (var3 < 0.0F
                                          && (
                                             this.mSpinner > 0
                                                || (this.mEnableOverScrollDrag || this.mEnableLoadMore)
                                                   && (this.mState == RefreshState.Loading && this.mFooterLocked || this.mRefreshContent.canLoadMore())
                                          )) {
                                          this.mIsBeingDragged = true;
                                          this.mTouchY = (float)this.mTouchSlop + var4;
                                       }
                                    } else {
                                       this.mIsBeingDragged = true;
                                       this.mTouchY = var4 - (float)this.mTouchSlop;
                                    }

                                    var2 = var3;
                                    if (this.mIsBeingDragged) {
                                       var3 = var4 - this.mTouchY;
                                       if (this.mSuperDispatchTouchEvent) {
                                          var1.setAction(3);
                                          super.dispatchTouchEvent(var1);
                                       }

                                       RefreshKernel var17 = this.mKernel;
                                       var29 = this.mSpinner;
                                       RefreshState var16;
                                       if (var29 > 0 || var29 == 0 && var3 > 0.0F) {
                                          var16 = RefreshState.PullDownToRefresh;
                                       } else {
                                          var16 = RefreshState.PullUpToLoad;
                                       }

                                       var17.setState(var16);
                                       ViewParent var39 = this.getParent();
                                       var2 = var3;
                                       if (var39 instanceof ViewGroup) {
                                          ((ViewGroup)var39).requestDisallowInterceptTouchEvent(true);
                                          var2 = var3;
                                       }
                                    }
                                 } else {
                                    var2 = var3;
                                    if (Math.abs(var5) >= (float)this.mTouchSlop) {
                                       var2 = var3;
                                       if (Math.abs(var5) > Math.abs(var3)) {
                                          var2 = var3;
                                          if (this.mDragDirection != 'v') {
                                             this.mDragDirection = 'h';
                                             var2 = var3;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (this.mIsBeingDragged) {
                        label406: {
                           var7 = (int)var2 + this.mTouchSpinner;
                           if (!this.mViceState.isHeader || var7 >= 0 && this.mLastSpinner >= 0) {
                              var6 = var7;
                              if (!this.mViceState.isFooter) {
                                 break label406;
                              }

                              if (var7 <= 0) {
                                 var6 = var7;
                                 if (this.mLastSpinner <= 0) {
                                    break label406;
                                 }
                              }
                           }

                           this.mLastSpinner = var7;
                           long var14 = var1.getEventTime();
                           if (this.mFalsifyEvent == null) {
                              var1 = MotionEvent.obtain(var14, var14, 0, this.mTouchX + var5, this.mTouchY, 0);
                              this.mFalsifyEvent = var1;
                              super.dispatchTouchEvent(var1);
                           }

                           var1 = MotionEvent.obtain(var14, var14, 2, this.mTouchX + var5, this.mTouchY + (float)var7, 0);
                           super.dispatchTouchEvent(var1);
                           if (this.mFooterLocked && var2 > (float)this.mTouchSlop && this.mSpinner < 0) {
                              this.mFooterLocked = false;
                           }

                           if (var7 > 0 && (this.mEnableOverScrollDrag || this.mEnableRefresh) && this.mRefreshContent.canRefresh()) {
                              this.mLastTouchY = var4;
                              this.mTouchY = var4;
                              this.mTouchSpinner = 0;
                              this.mKernel.setState(RefreshState.PullDownToRefresh);
                              var6 = var9;
                           } else if (var7 < 0 && (this.mEnableOverScrollDrag || this.mEnableLoadMore) && this.mRefreshContent.canLoadMore()) {
                              this.mLastTouchY = var4;
                              this.mTouchY = var4;
                              this.mTouchSpinner = 0;
                              this.mKernel.setState(RefreshState.PullUpToLoad);
                              var6 = var9;
                           } else {
                              var6 = var7;
                           }

                           if (this.mViceState.isHeader && var6 < 0 || this.mViceState.isFooter && var6 > 0) {
                              if (this.mSpinner != 0) {
                                 this.moveSpinnerInfinitely(0.0F);
                              }

                              return true;
                           }

                           if (this.mFalsifyEvent != null) {
                              this.mFalsifyEvent = null;
                              var1.setAction(3);
                              super.dispatchTouchEvent(var1);
                           }

                           var1.recycle();
                        }

                        this.moveSpinnerInfinitely((float)var6);
                        return true;
                     }

                     if (this.mFooterLocked && var2 > (float)this.mTouchSlop && this.mSpinner < 0) {
                        this.mFooterLocked = false;
                     }

                     return super.dispatchTouchEvent(var1);
                  }

                  if (var12 != 3) {
                     return super.dispatchTouchEvent(var1);
                  }
               } else {
                  this.mVelocityTracker.addMovement(var1);
                  this.mVelocityTracker.computeCurrentVelocity(1000, (float)this.mMaximumVelocity);
                  this.mCurrentVelocity = (int)this.mVelocityTracker.getYVelocity();
                  this.startFlingIfNeed(0.0F);
               }

               this.mVelocityTracker.clear();
               this.mDragDirection = 'n';
               MotionEvent var40 = this.mFalsifyEvent;
               if (var40 != null) {
                  var40.recycle();
                  this.mFalsifyEvent = null;
                  long var38 = var1.getEventTime();
                  var40 = MotionEvent.obtain(var38, var38, var12, this.mTouchX, var4, 0);
                  super.dispatchTouchEvent(var40);
                  var40.recycle();
               }

               this.overSpinner();
               if (this.mIsBeingDragged) {
                  this.mIsBeingDragged = false;
                  return true;
               } else {
                  return super.dispatchTouchEvent(var1);
               }
            }
         } else {
            return false;
         }
      } else {
         return super.dispatchTouchEvent(var1);
      }
   }

   protected boolean drawChild(Canvas var1, View var2, long var3) {
      RefreshContent var9 = this.mRefreshContent;
      View var15;
      if (var9 != null) {
         var15 = var9.getView();
      } else {
         var15 = null;
      }

      RefreshComponent var10 = this.mRefreshHeader;
      if (var10 != null && var10.getView() == var2) {
         if (!this.isEnableRefreshOrLoadMore(this.mEnableRefresh) || !this.mEnablePreviewInEditMode && this.isInEditMode()) {
            return true;
         }

         if (var15 != null) {
            int var5 = Math.max(var15.getTop() + var15.getPaddingTop() + this.mSpinner, var2.getTop());
            int var7 = this.mHeaderBackgroundColor;
            int var6 = var5;
            if (var7 != 0) {
               Paint var17 = this.mPaint;
               var6 = var5;
               if (var17 != null) {
                  var17.setColor(var7);
                  if (this.mRefreshHeader.getSpinnerStyle().scale) {
                     var5 = var2.getBottom();
                  } else if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                     var5 = var2.getBottom() + this.mSpinner;
                  }

                  var1.drawRect(0.0F, (float)var2.getTop(), (float)this.getWidth(), (float)var5, this.mPaint);
                  var6 = var5;
               }
            }

            if (this.mEnableClipHeaderWhenFixedBehind && this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind
               || this.mRefreshHeader.getSpinnerStyle().scale) {
               var1.save();
               var1.clipRect(var2.getLeft(), var2.getTop(), var2.getRight(), var6);
               boolean var14 = super.drawChild(var1, var2, var3);
               var1.restore();
               return var14;
            }
         }
      }

      var10 = this.mRefreshFooter;
      if (var10 != null && var10.getView() == var2) {
         if (!this.isEnableRefreshOrLoadMore(this.mEnableLoadMore) || !this.mEnablePreviewInEditMode && this.isInEditMode()) {
            return true;
         }

         if (var15 != null) {
            int var12 = Math.min(var15.getBottom() - var15.getPaddingBottom() + this.mSpinner, var2.getBottom());
            int var13 = this.mFooterBackgroundColor;
            int var11 = var12;
            if (var13 != 0) {
               Paint var16 = this.mPaint;
               var11 = var12;
               if (var16 != null) {
                  var16.setColor(var13);
                  if (this.mRefreshFooter.getSpinnerStyle().scale) {
                     var11 = var2.getTop();
                  } else {
                     var11 = var12;
                     if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                        var11 = var2.getTop() + this.mSpinner;
                     }
                  }

                  var1.drawRect(0.0F, (float)var11, (float)this.getWidth(), (float)var2.getBottom(), this.mPaint);
               }
            }

            if (this.mEnableClipFooterWhenFixedBehind && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.FixedBehind
               || this.mRefreshFooter.getSpinnerStyle().scale) {
               var1.save();
               var1.clipRect(var2.getLeft(), var11, var2.getRight(), var2.getBottom());
               boolean var8 = super.drawChild(var1, var2, var3);
               var1.restore();
               return var8;
            }
         }
      }

      return super.drawChild(var1, var2, var3);
   }

   @Override
   public RefreshLayout finishLoadMore() {
      return this.finishLoadMore(true);
   }

   @Override
   public RefreshLayout finishLoadMore(int var1) {
      return this.finishLoadMore(var1, true, false);
   }

   @Override
   public RefreshLayout finishLoadMore(int var1, boolean var2, boolean var3) {
      int var4 = var1 << 16 >> 16;
      Runnable var5 = new Runnable(this, var1 >> 16, var3, var2) {
         int count;
         final SmartRefreshLayout this$0;
         final int val$more;
         final boolean val$noMoreData;
         final boolean val$success;

         {
            this.this$0 = var1;
            this.val$more = var2;
            this.val$noMoreData = var3;
            this.val$success = var4;
            this.count = 0;
         }

         @Override
         public void run() {
            int var5 = this.count;
            int var4 = 1;
            if (var5 == 0) {
               if (this.this$0.mState == RefreshState.None && this.this$0.mViceState == RefreshState.Loading) {
                  this.this$0.mViceState = RefreshState.None;
               } else if (this.this$0.reboundAnimator != null
                  && (this.this$0.mState.isDragging || this.this$0.mState == RefreshState.LoadReleased)
                  && this.this$0.mState.isFooter) {
                  this.this$0.reboundAnimator.setDuration(0L);
                  this.this$0.reboundAnimator.cancel();
                  this.this$0.reboundAnimator = null;
                  if (this.this$0.mKernel.animSpinner(0) == null) {
                     this.this$0.notifyStateChanged(RefreshState.None);
                  } else {
                     this.this$0.notifyStateChanged(RefreshState.PullUpCanceled);
                  }
               } else if (this.this$0.mState == RefreshState.Loading && this.this$0.mRefreshFooter != null && this.this$0.mRefreshContent != null) {
                  this.count++;
                  this.this$0.mHandler.postDelayed(this, (long)this.val$more);
                  this.this$0.notifyStateChanged(RefreshState.LoadFinish);
                  return;
               }

               if (this.val$noMoreData) {
                  this.this$0.setNoMoreData(true);
               }
            } else {
               int var6 = this.this$0.mRefreshFooter.onFinish(this.this$0, this.val$success);
               if (this.this$0.mOnMultiListener != null && this.this$0.mRefreshFooter instanceof RefreshFooter) {
                  this.this$0.mOnMultiListener.onFooterFinish((RefreshFooter)this.this$0.mRefreshFooter, this.val$success);
               }

               if (var6 < Integer.MAX_VALUE) {
                  if (!this.val$noMoreData
                     || !this.this$0.mEnableFooterFollowWhenNoMoreData
                     || this.this$0.mSpinner >= 0
                     || !this.this$0.mRefreshContent.canLoadMore()) {
                     var4 = 0;
                  }

                  var5 = this.this$0.mSpinner;
                  if (var4) {
                     var4 = Math.max(this.this$0.mSpinner, -this.this$0.mFooterHeight);
                  } else {
                     var4 = 0;
                  }

                  var5 -= var4;
                  if (this.this$0.mIsBeingDragged || this.this$0.mNestedInProgress) {
                     long var7 = System.currentTimeMillis();
                     if (this.this$0.mIsBeingDragged) {
                        SmartRefreshLayout var9 = this.this$0;
                        var9.mTouchY = var9.mLastTouchY;
                        var9 = this.this$0;
                        var9.mTouchSpinner = var9.mSpinner - var5;
                        this.this$0.mIsBeingDragged = false;
                        if (this.this$0.mEnableFooterTranslationContent) {
                           var4 = var5;
                        } else {
                           var4 = 0;
                        }

                        var9 = this.this$0;
                        float var2 = var9.mLastTouchX;
                        float var1 = this.this$0.mLastTouchY;
                        float var3 = (float)var4;
                        var9.dispatchTouchEvent(MotionEvent.obtain(var7, var7, 0, var2, var1 + var3 + (float)(this.this$0.mTouchSlop * 2), 0));
                        var9 = this.this$0;
                        var9.dispatchTouchEvent(MotionEvent.obtain(var7, var7, 2, var9.mLastTouchX, this.this$0.mLastTouchY + var3, 0));
                     }

                     if (this.this$0.mNestedInProgress) {
                        this.this$0.mTotalUnconsumed = 0;
                        SmartRefreshLayout var19 = this.this$0;
                        var19.dispatchTouchEvent(MotionEvent.obtain(var7, var7, 1, var19.mLastTouchX, this.this$0.mLastTouchY, 0));
                        this.this$0.mNestedInProgress = false;
                        this.this$0.mTouchSpinner = 0;
                     }
                  }

                  Handler var10 = this.this$0.mHandler;
                  Runnable var20 = new Runnable(this, var5) {
                     final <unrepresentable> this$1;
                     final int val$offset;

                     {
                        this.this$1 = var1;
                        this.val$offset = var2;
                     }

                     @Override
                     public void run() {
                        AnimatorUpdateListener var1;
                        if (this.this$1.this$0.mEnableScrollContentWhenLoaded && this.val$offset < 0) {
                           AnimatorUpdateListener var2 = this.this$1.this$0.mRefreshContent.scrollContentWhenFinished(this.this$1.this$0.mSpinner);
                           var1 = var2;
                           if (var2 != null) {
                              var2.onAnimationUpdate(ValueAnimator.ofInt(new int[]{0, 0}));
                              var1 = var2;
                           }
                        } else {
                           var1 = null;
                        }

                        AnimatorListenerAdapter var4 = new AnimatorListenerAdapter(this) {
                           final <unrepresentable> this$2;

                           {
                              this.this$2 = var1;
                           }

                           public void onAnimationEnd(Animator var1) {
                              if (var1 == null || var1.getDuration() != 0L) {
                                 this.this$2.this$1.this$0.mFooterLocked = false;
                                 if (this.this$2.this$1.val$noMoreData) {
                                    this.this$2.this$1.this$0.setNoMoreData(true);
                                 }

                                 if (this.this$2.this$1.this$0.mState == RefreshState.LoadFinish) {
                                    this.this$2.this$1.this$0.notifyStateChanged(RefreshState.None);
                                 }
                              }
                           }
                        };
                        ValueAnimator var3;
                        if (this.this$1.this$0.mSpinner > 0) {
                           var3 = this.this$1.this$0.mKernel.animSpinner(0);
                        } else {
                           label61: {
                              if (var1 == null && this.this$1.this$0.mSpinner != 0) {
                                 if (!this.this$1.val$noMoreData || !this.this$1.this$0.mEnableFooterFollowWhenNoMoreData) {
                                    var3 = this.this$1.this$0.mKernel.animSpinner(0);
                                    break label61;
                                 }

                                 if (this.this$1.this$0.mSpinner < -this.this$1.this$0.mFooterHeight) {
                                    var3 = this.this$1.this$0.mKernel.animSpinner(-this.this$1.this$0.mFooterHeight);
                                    break label61;
                                 }

                                 this.this$1.this$0.notifyStateChanged(RefreshState.None);
                              } else {
                                 if (this.this$1.this$0.reboundAnimator != null) {
                                    this.this$1.this$0.reboundAnimator.setDuration(0L);
                                    this.this$1.this$0.reboundAnimator.cancel();
                                    this.this$1.this$0.reboundAnimator = null;
                                 }

                                 this.this$1.this$0.mKernel.moveSpinner(0, false);
                                 this.this$1.this$0.mKernel.setState(RefreshState.None);
                              }

                              var3 = null;
                           }
                        }

                        if (var3 != null) {
                           var3.addListener(var4);
                        } else {
                           var4.onAnimationEnd(null);
                        }
                     }
                  };
                  long var15;
                  if (this.this$0.mSpinner < 0) {
                     var15 = (long)var6;
                  } else {
                     var15 = 0L;
                  }

                  var10.postDelayed(var20, var15);
               }
            }
         }
      };
      if (var4 > 0) {
         this.mHandler.postDelayed(var5, (long)var4);
      } else {
         var5.run();
      }

      return this;
   }

   @Override
   public RefreshLayout finishLoadMore(boolean var1) {
      long var5 = System.currentTimeMillis();
      long var3 = this.mLastOpenTime;
      int var2;
      if (var1) {
         var2 = Math.min(Math.max(0, 300 - (int)(var5 - var3)), 300) << 16;
      } else {
         var2 = 0;
      }

      return this.finishLoadMore(var2, var1, false);
   }

   @Override
   public RefreshLayout finishLoadMoreWithNoMoreData() {
      return this.finishLoadMore(Math.min(Math.max(0, 300 - (int)(System.currentTimeMillis() - this.mLastOpenTime)), 300) << 16, true, true);
   }

   @Override
   public RefreshLayout finishRefresh() {
      return this.finishRefresh(true);
   }

   @Override
   public RefreshLayout finishRefresh(int var1) {
      return this.finishRefresh(var1, true, Boolean.FALSE);
   }

   @Override
   public RefreshLayout finishRefresh(int var1, boolean var2, Boolean var3) {
      int var4 = var1 << 16 >> 16;
      Runnable var5 = new Runnable(this, var1 >> 16, var3, var2) {
         int count;
         final SmartRefreshLayout this$0;
         final int val$more;
         final Boolean val$noMoreData;
         final boolean val$success;

         {
            this.this$0 = var1;
            this.val$more = var2;
            this.val$noMoreData = var3;
            this.val$success = var4;
            this.count = 0;
         }

         @Override
         public void run() {
            int var1 = this.count;
            AnimatorUpdateListener var4 = null;
            if (var1 == 0) {
               if (this.this$0.mState == RefreshState.None && this.this$0.mViceState == RefreshState.Refreshing) {
                  this.this$0.mViceState = RefreshState.None;
               } else if (this.this$0.reboundAnimator != null
                  && this.this$0.mState.isHeader
                  && (this.this$0.mState.isDragging || this.this$0.mState == RefreshState.RefreshReleased)) {
                  this.this$0.reboundAnimator.setDuration(0L);
                  this.this$0.reboundAnimator.cancel();
                  this.this$0.reboundAnimator = null;
                  if (this.this$0.mKernel.animSpinner(0) == null) {
                     this.this$0.notifyStateChanged(RefreshState.None);
                  } else {
                     this.this$0.notifyStateChanged(RefreshState.PullDownCanceled);
                  }
               } else if (this.this$0.mState == RefreshState.Refreshing && this.this$0.mRefreshHeader != null && this.this$0.mRefreshContent != null) {
                  this.count++;
                  this.this$0.mHandler.postDelayed(this, (long)this.val$more);
                  this.this$0.notifyStateChanged(RefreshState.RefreshFinish);
                  if (this.val$noMoreData == Boolean.FALSE) {
                     this.this$0.setNoMoreData(false);
                  }
               }

               if (this.val$noMoreData == Boolean.TRUE) {
                  this.this$0.setNoMoreData(true);
               }
            } else {
               var1 = this.this$0.mRefreshHeader.onFinish(this.this$0, this.val$success);
               if (this.this$0.mOnMultiListener != null && this.this$0.mRefreshHeader instanceof RefreshHeader) {
                  this.this$0.mOnMultiListener.onHeaderFinish((RefreshHeader)this.this$0.mRefreshHeader, this.val$success);
               }

               if (var1 < Integer.MAX_VALUE) {
                  if (this.this$0.mIsBeingDragged || this.this$0.mNestedInProgress) {
                     long var2 = System.currentTimeMillis();
                     if (this.this$0.mIsBeingDragged) {
                        SmartRefreshLayout var5 = this.this$0;
                        var5.mTouchY = var5.mLastTouchY;
                        this.this$0.mTouchSpinner = 0;
                        this.this$0.mIsBeingDragged = false;
                        var5 = this.this$0;
                        var5.dispatchTouchEvent(
                           MotionEvent.obtain(
                              var2, var2, 0, var5.mLastTouchX, this.this$0.mLastTouchY + (float)this.this$0.mSpinner - (float)(this.this$0.mTouchSlop * 2), 0
                           )
                        );
                        var5 = this.this$0;
                        var5.dispatchTouchEvent(MotionEvent.obtain(var2, var2, 2, var5.mLastTouchX, this.this$0.mLastTouchY + (float)this.this$0.mSpinner, 0));
                     }

                     if (this.this$0.mNestedInProgress) {
                        this.this$0.mTotalUnconsumed = 0;
                        SmartRefreshLayout var10 = this.this$0;
                        var10.dispatchTouchEvent(MotionEvent.obtain(var2, var2, 1, var10.mLastTouchX, this.this$0.mLastTouchY, 0));
                        this.this$0.mNestedInProgress = false;
                        this.this$0.mTouchSpinner = 0;
                     }
                  }

                  if (this.this$0.mSpinner > 0) {
                     SmartRefreshLayout var11 = this.this$0;
                     ValueAnimator var12 = var11.animSpinner(0, var1, var11.mReboundInterpolator, this.this$0.mReboundDuration);
                     if (this.this$0.mEnableScrollContentWhenRefreshed) {
                        var4 = this.this$0.mRefreshContent.scrollContentWhenFinished(this.this$0.mSpinner);
                     }

                     if (var12 != null && var4 != null) {
                        var12.addUpdateListener(var4);
                     }
                  } else if (this.this$0.mSpinner < 0) {
                     SmartRefreshLayout var7 = this.this$0;
                     var7.animSpinner(0, var1, var7.mReboundInterpolator, this.this$0.mReboundDuration);
                  } else {
                     this.this$0.mKernel.moveSpinner(0, false);
                     this.this$0.mKernel.setState(RefreshState.None);
                  }
               }
            }
         }
      };
      if (var4 > 0) {
         this.mHandler.postDelayed(var5, (long)var4);
      } else {
         var5.run();
      }

      return this;
   }

   @Override
   public RefreshLayout finishRefresh(boolean var1) {
      return var1
         ? this.finishRefresh(Math.min(Math.max(0, 300 - (int)(System.currentTimeMillis() - this.mLastOpenTime)), 300) << 16, true, Boolean.FALSE)
         : this.finishRefresh(0, false, null);
   }

   @Override
   public RefreshLayout finishRefreshWithNoMoreData() {
      return this.finishRefresh(Math.min(Math.max(0, 300 - (int)(System.currentTimeMillis() - this.mLastOpenTime)), 300) << 16, true, Boolean.TRUE);
   }

   public android.view.ViewGroup.LayoutParams generateLayoutParams(AttributeSet var1) {
      return new SmartRefreshLayout.LayoutParams(this.getContext(), var1);
   }

   @Override
   public ViewGroup getLayout() {
      return this;
   }

   public int getNestedScrollAxes() {
      return this.mNestedParent.getNestedScrollAxes();
   }

   @Override
   public RefreshFooter getRefreshFooter() {
      RefreshComponent var1 = this.mRefreshFooter;
      RefreshFooter var2;
      if (var1 instanceof RefreshFooter) {
         var2 = (RefreshFooter)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public RefreshHeader getRefreshHeader() {
      RefreshComponent var1 = this.mRefreshHeader;
      RefreshHeader var2;
      if (var1 instanceof RefreshHeader) {
         var2 = (RefreshHeader)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public RefreshState getState() {
      return this.mState;
   }

   protected boolean interceptAnimatorByAction(int var1) {
      boolean var2 = true;
      if (var1 == 0) {
         if (this.reboundAnimator != null) {
            if (this.mState.isFinishing
               || this.mState == RefreshState.TwoLevelReleased
               || this.mState == RefreshState.RefreshReleased
               || this.mState == RefreshState.LoadReleased) {
               return true;
            }

            if (this.mState == RefreshState.PullDownCanceled) {
               this.mKernel.setState(RefreshState.PullDownToRefresh);
            } else if (this.mState == RefreshState.PullUpCanceled) {
               this.mKernel.setState(RefreshState.PullUpToLoad);
            }

            this.reboundAnimator.setDuration(0L);
            this.reboundAnimator.cancel();
            this.reboundAnimator = null;
         }

         this.animationRunnable = null;
      }

      if (this.reboundAnimator == null) {
         var2 = false;
      }

      return var2;
   }

   protected boolean isEnableRefreshOrLoadMore(boolean var1) {
      if (var1 && !this.mEnablePureScrollMode) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected boolean isEnableTranslationContent(boolean var1, RefreshComponent var2) {
      if (!var1 && !this.mEnablePureScrollMode && var2 != null && var2.getSpinnerStyle() != SpinnerStyle.FixedBehind) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isLoading() {
      boolean var1;
      if (this.mState == RefreshState.Loading) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNestedScrollingEnabled() {
      boolean var1;
      if (!this.mEnableNestedScrolling || !this.mEnableOverScrollDrag && !this.mEnableRefresh && !this.mEnableLoadMore) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public boolean isRefreshing() {
      boolean var1;
      if (this.mState == RefreshState.Refreshing) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void moveSpinnerInfinitely(float var1) {
      if (this.mNestedInProgress && !this.mEnableLoadMoreWhenContentNotFull && var1 < 0.0F && !this.mRefreshContent.canLoadMore()) {
         var1 = 0.0F;
      }

      if (var1 > (float)(this.mScreenHeightPixels * 5) && this.getTag() == null && this.getTag(R.id.srl_tag) == null) {
         float var12 = this.mLastTouchY;
         int var14 = this.mScreenHeightPixels;
         if (var12 < (float)var14 / 6.0F && this.mLastTouchX < (float)var14 / 16.0F) {
            Toast.makeText(this.getContext(), "你这么死拉，臣妾做不到啊！", 0).show();
            this.setTag(R.id.srl_tag, "你这么死拉，臣妾做不到啊！");
         }
      }

      if (this.mState == RefreshState.TwoLevel && var1 > 0.0F) {
         this.mKernel.moveSpinner(Math.min((int)var1, this.getMeasuredHeight()), true);
      } else if (this.mState == RefreshState.Refreshing && var1 >= 0.0F) {
         int var41 = this.mHeaderHeight;
         if (var1 < (float)var41) {
            this.mKernel.moveSpinner((int)var1, true);
         } else {
            float var38 = this.mHeaderMaxDragRate;
            float var37 = var38;
            if (var38 < 10.0F) {
               var37 = var38 * (float)var41;
            }

            double var31 = (double)(var37 - (float)var41);
            int var43 = Math.max(this.mScreenHeightPixels * 4 / 3, this.getHeight());
            var41 = this.mHeaderHeight;
            double var25 = (double)(var43 - var41);
            double var33 = (double)Math.max(0.0F, (var1 - (float)var41) * this.mDragRate);
            double var28 = -var33;
            double var21 = var25;
            if (var25 == 0.0) {
               var21 = 1.0;
            }

            var21 = Math.min(var31 * (1.0 - Math.pow(100.0, var28 / var21)), var33);
            this.mKernel.moveSpinner((int)var21 + this.mHeaderHeight, true);
         }
      } else if (var1 < 0.0F
         && (
            this.mState == RefreshState.Loading
               || this.mEnableFooterFollowWhenNoMoreData
                  && this.mFooterNoMoreData
                  && this.mFooterNoMoreDataEffective
                  && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
               || this.mEnableAutoLoadMore && !this.mFooterNoMoreData && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
         )) {
         int var39 = this.mFooterHeight;
         if (var1 > (float)(-var39)) {
            this.mKernel.moveSpinner((int)var1, true);
         } else {
            float var13 = this.mFooterMaxDragRate;
            float var36 = var13;
            if (var13 < 10.0F) {
               var36 = var13 * (float)var39;
            }

            double var32 = (double)(var36 - (float)var39);
            int var15 = Math.max(this.mScreenHeightPixels * 4 / 3, this.getHeight());
            var39 = this.mFooterHeight;
            double var24 = (double)(var15 - var39);
            double var27 = (double)(-Math.min(0.0F, ((float)var39 + var1) * this.mDragRate));
            double var30 = -var27;
            double var19 = var24;
            if (var24 == 0.0) {
               var19 = 1.0;
            }

            var19 = -Math.min(var32 * (1.0 - Math.pow(100.0, var30 / var19)), var27);
            this.mKernel.moveSpinner((int)var19 - this.mFooterHeight, true);
         }
      } else if (var1 >= 0.0F) {
         float var34 = this.mHeaderMaxDragRate;
         double var2;
         if (var34 < 10.0F) {
            var2 = (double)((float)this.mHeaderHeight * var34);
         } else {
            var2 = (double)var34;
         }

         double var6 = (double)Math.max(this.mScreenHeightPixels / 2, this.getHeight());
         double var8 = (double)Math.max(0.0F, this.mDragRate * var1);
         double var10 = -var8;
         double var4 = var6;
         if (var6 == 0.0) {
            var4 = 1.0;
         }

         var2 = Math.min(var2 * (1.0 - Math.pow(100.0, var10 / var4)), var8);
         this.mKernel.moveSpinner((int)var2, true);
      } else {
         float var35 = this.mFooterMaxDragRate;
         double var17;
         if (var35 < 10.0F) {
            var17 = (double)((float)this.mFooterHeight * var35);
         } else {
            var17 = (double)var35;
         }

         double var23 = (double)Math.max(this.mScreenHeightPixels / 2, this.getHeight());
         double var29 = (double)(-Math.min(0.0F, this.mDragRate * var1));
         double var26 = -var29;
         if (var23 == 0.0) {
            var23 = 1.0;
         }

         var17 = -Math.min(var17 * (1.0 - Math.pow(100.0, var26 / var23)), var29);
         this.mKernel.moveSpinner((int)var17, true);
      }

      if (this.mEnableAutoLoadMore
         && !this.mFooterNoMoreData
         && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
         && var1 < 0.0F
         && this.mState != RefreshState.Refreshing
         && this.mState != RefreshState.Loading
         && this.mState != RefreshState.LoadFinish) {
         if (this.mDisableContentWhenLoading) {
            this.animationRunnable = null;
            this.mKernel.animSpinner(-this.mFooterHeight);
         }

         this.setStateDirectLoading(false);
         this.mHandler.postDelayed(new Runnable(this) {
            final SmartRefreshLayout this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               if (this.this$0.mLoadMoreListener != null) {
                  this.this$0.mLoadMoreListener.onLoadMore(this.this$0);
               } else if (this.this$0.mOnMultiListener == null) {
                  this.this$0.finishLoadMore(2000);
               }

               OnMultiListener var1 = this.this$0.mOnMultiListener;
               if (var1 != null) {
                  var1.onLoadMore(this.this$0);
               }
            }
         }, (long)this.mReboundDuration);
      }
   }

   protected void notifyStateChanged(RefreshState var1) {
      RefreshState var5 = this.mState;
      if (var5 != var1) {
         this.mState = var1;
         this.mViceState = var1;
         RefreshComponent var4 = this.mRefreshHeader;
         RefreshComponent var2 = this.mRefreshFooter;
         OnMultiListener var3 = this.mOnMultiListener;
         if (var4 != null) {
            var4.onStateChanged(this, var5, var1);
         }

         if (var2 != null) {
            var2.onStateChanged(this, var5, var1);
         }

         if (var3 != null) {
            var3.onStateChanged(this, var5, var1);
         }

         if (var1 == RefreshState.LoadFinish) {
            this.mFooterLocked = false;
         }
      } else if (this.mViceState != var5) {
         this.mViceState = var5;
      }
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      boolean var4 = true;
      this.mAttachedToWindow = true;
      if (!this.isInEditMode()) {
         if (this.mRefreshHeader == null) {
            DefaultRefreshHeaderCreator var5 = sHeaderCreator;
            if (var5 != null) {
               RefreshHeader var8 = var5.createRefreshHeader(this.getContext(), this);
               if (var8 == null) {
                  throw new RuntimeException("DefaultRefreshHeaderCreator can not return null");
               }

               this.setRefreshHeader(var8);
            }
         }

         if (this.mRefreshFooter == null) {
            DefaultRefreshFooterCreator var9 = sFooterCreator;
            if (var9 != null) {
               RefreshFooter var10 = var9.createRefreshFooter(this.getContext(), this);
               if (var10 == null) {
                  throw new RuntimeException("DefaultRefreshFooterCreator can not return null");
               }

               this.setRefreshFooter(var10);
            }
         } else {
            boolean var3 = var4;
            if (!this.mEnableLoadMore) {
               if (!this.mManualLoadMore) {
                  var3 = var4;
               } else {
                  var3 = false;
               }
            }

            this.mEnableLoadMore = var3;
         }

         if (this.mRefreshContent == null) {
            int var2 = this.getChildCount();

            for (int var1 = 0; var1 < var2; var1++) {
               View var11 = this.getChildAt(var1);
               RefreshComponent var6 = this.mRefreshHeader;
               if (var6 == null || var11 != var6.getView()) {
                  var6 = this.mRefreshFooter;
                  if (var6 == null || var11 != var6.getView()) {
                     this.mRefreshContent = new RefreshContentWrapper(var11);
                  }
               }
            }
         }

         if (this.mRefreshContent == null) {
            int var7 = SmartUtil.dp2px(20.0F);
            TextView var12 = new TextView(this.getContext());
            var12.setTextColor(-39424);
            var12.setGravity(17);
            var12.setTextSize(20.0F);
            var12.setText(R.string.srl_content_empty);
            super.addView(var12, 0, new SmartRefreshLayout.LayoutParams(-1, -1));
            RefreshContentWrapper var13 = new RefreshContentWrapper(var12);
            this.mRefreshContent = var13;
            var13.getView().setPadding(var7, var7, var7, var7);
         }

         View var14 = this.findViewById(this.mFixedHeaderViewId);
         View var22 = this.findViewById(this.mFixedFooterViewId);
         this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
         this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
         this.mRefreshContent.setUpComponent(this.mKernel, var14, var22);
         if (this.mSpinner != 0) {
            this.notifyStateChanged(RefreshState.None);
            RefreshContent var15 = this.mRefreshContent;
            this.mSpinner = 0;
            var15.moveSpinner(0, this.mHeaderTranslationViewId, this.mFooterTranslationViewId);
         }
      }

      int[] var16 = this.mPrimaryColors;
      if (var16 != null) {
         RefreshComponent var23 = this.mRefreshHeader;
         if (var23 != null) {
            var23.setPrimaryColors(var16);
         }

         RefreshComponent var17 = this.mRefreshFooter;
         if (var17 != null) {
            var17.setPrimaryColors(this.mPrimaryColors);
         }
      }

      RefreshContent var18 = this.mRefreshContent;
      if (var18 != null) {
         super.bringChildToFront(var18.getView());
      }

      RefreshComponent var19 = this.mRefreshHeader;
      if (var19 != null && var19.getSpinnerStyle().front) {
         super.bringChildToFront(this.mRefreshHeader.getView());
      }

      RefreshComponent var20 = this.mRefreshFooter;
      if (var20 != null && var20.getSpinnerStyle().front) {
         super.bringChildToFront(this.mRefreshFooter.getView());
      }
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.mAttachedToWindow = false;
      this.mManualLoadMore = true;
      this.animationRunnable = null;
      ValueAnimator var1 = this.reboundAnimator;
      if (var1 != null) {
         var1.removeAllListeners();
         this.reboundAnimator.removeAllUpdateListeners();
         this.reboundAnimator.setDuration(0L);
         this.reboundAnimator.cancel();
         this.reboundAnimator = null;
      }

      if (this.mRefreshHeader != null && this.mState == RefreshState.Refreshing) {
         this.mRefreshHeader.onFinish(this, false);
      }

      if (this.mRefreshFooter != null && this.mState == RefreshState.Loading) {
         this.mRefreshFooter.onFinish(this, false);
      }

      if (this.mSpinner != 0) {
         this.mKernel.moveSpinner(0, true);
      }

      if (this.mState != RefreshState.None) {
         this.notifyStateChanged(RefreshState.None);
      }

      Handler var2 = this.mHandler;
      if (var2 != null) {
         var2.removeCallbacksAndMessages(null);
      }

      this.mFooterLocked = false;
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      int var6 = super.getChildCount();
      if (var6 > 3) {
         throw new RuntimeException("最多只支持3个子View，Most only support three sub view");
      } else {
         int var1 = 0;
         int var5 = -1;
         byte var4 = 0;

         while (true) {
            int var2 = 2;
            if (var1 >= var6) {
               label100: {
                  label99: {
                     if (var5 >= 0) {
                        this.mRefreshContent = new RefreshContentWrapper(super.getChildAt(var5));
                        if (var5 == 1) {
                           if (var6 == 3) {
                              var9 = 0;
                              break label100;
                           }

                           var9 = 0;
                           break label99;
                        }

                        if (var6 == 2) {
                           var9 = -1;
                           var2 = 1;
                           break label100;
                        }
                     }

                     var9 = -1;
                  }

                  var2 = -1;
               }

               for (int var11 = 0; var11 < var6; var11++) {
                  View var12 = super.getChildAt(var11);
                  if (var11 != var9 && (var11 == var2 || var9 != -1 || this.mRefreshHeader != null || !(var12 instanceof RefreshHeader))) {
                     if (var11 == var2 || var2 == -1 && var12 instanceof RefreshFooter) {
                        boolean var7;
                        if (!this.mEnableLoadMore && this.mManualLoadMore) {
                           var7 = false;
                        } else {
                           var7 = true;
                        }

                        this.mEnableLoadMore = var7;
                        if (var12 instanceof RefreshFooter) {
                           var12 = (RefreshFooter)var12;
                        } else {
                           var12 = new RefreshFooterWrapper(var12);
                        }

                        this.mRefreshFooter = var12;
                     }
                  } else {
                     if (var12 instanceof RefreshHeader) {
                        var12 = (RefreshHeader)var12;
                     } else {
                        var12 = new RefreshHeaderWrapper(var12);
                     }

                     this.mRefreshHeader = var12;
                  }
               }

               return;
            }

            View var8 = super.getChildAt(var1);
            byte var3;
            if (!SmartUtil.isContentView(var8) || var4 >= 2 && var1 != 1) {
               var2 = var5;
               var3 = var4;
               if (!(var8 instanceof RefreshComponent)) {
                  var2 = var5;
                  var3 = var4;
                  if (var4 < 1) {
                     if (var1 > 0) {
                        var3 = 1;
                     } else {
                        var3 = 0;
                     }

                     var2 = var1;
                  }
               }
            } else {
               var2 = var1;
               var3 = 2;
            }

            var1++;
            var5 = var2;
            var4 = var3;
         }
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var11 = this.getPaddingLeft();
      int var10 = this.getPaddingTop();
      this.getPaddingBottom();
      int var9 = super.getChildCount();

      for (int var31 = 0; var31 < var9; var31++) {
         View var15 = super.getChildAt(var31);
         if (var15.getVisibility() != 8 && !"GONE".equals(var15.getTag(R.id.srl_tag))) {
            RefreshContent var14 = this.mRefreshContent;
            int var6 = 1;
            if (var14 != null && var14.getView() == var15) {
               boolean var32;
               if (this.isInEditMode() && this.mEnablePreviewInEditMode && this.isEnableRefreshOrLoadMore(this.mEnableRefresh) && this.mRefreshHeader != null) {
                  var32 = true;
               } else {
                  var32 = false;
               }

               View var16 = this.mRefreshContent.getView();
               android.view.ViewGroup.LayoutParams var40 = var16.getLayoutParams();
               MarginLayoutParams var41;
               if (var40 instanceof MarginLayoutParams) {
                  var41 = (MarginLayoutParams)var40;
               } else {
                  var41 = sDefaultMarginLP;
               }

               int var13 = var41.leftMargin + var11;
               int var8 = var41.topMargin + var10;
               int var12 = var16.getMeasuredWidth();
               int var7 = var16.getMeasuredHeight() + var8;
               var3 = var8;
               var2 = var7;
               if (var32) {
                  var3 = var8;
                  var2 = var7;
                  if (this.isEnableTranslationContent(this.mEnableHeaderTranslationContent, this.mRefreshHeader)) {
                     var2 = this.mHeaderHeight;
                     var3 = var8 + var2;
                     var2 = var7 + var2;
                  }
               }

               var16.layout(var13, var3, var12 + var13, var2);
            }

            RefreshComponent var42 = this.mRefreshHeader;
            if (var42 != null && var42.getView() == var15) {
               boolean var26;
               if (this.isInEditMode() && this.mEnablePreviewInEditMode && this.isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
                  var26 = true;
               } else {
                  var26 = false;
               }

               View var49 = this.mRefreshHeader.getView();
               android.view.ViewGroup.LayoutParams var43 = var49.getLayoutParams();
               MarginLayoutParams var44;
               if (var43 instanceof MarginLayoutParams) {
                  var44 = (MarginLayoutParams)var43;
               } else {
                  var44 = sDefaultMarginLP;
               }

               int var38 = var44.leftMargin;
               int var37 = var44.topMargin + this.mHeaderInsetStart;
               int var39 = var49.getMeasuredWidth();
               int var36 = var49.getMeasuredHeight() + var37;
               var5 = var37;
               var2 = var36;
               if (!var26) {
                  var5 = var37;
                  var2 = var36;
                  if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                     var2 = this.mHeaderHeight;
                     var5 = var37 - var2;
                     var2 = var36 - var2;
                  }
               }

               var49.layout(var38, var5, var39 + var38, var2);
            }

            RefreshComponent var45 = this.mRefreshFooter;
            if (var45 != null && var45.getView() == var15) {
               boolean var27;
               if (this.isInEditMode() && this.mEnablePreviewInEditMode && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                  var27 = var6;
               } else {
                  var27 = 0;
               }

               var15 = this.mRefreshFooter.getView();
               android.view.ViewGroup.LayoutParams var46 = var15.getLayoutParams();
               MarginLayoutParams var47;
               if (var46 instanceof MarginLayoutParams) {
                  var47 = (MarginLayoutParams)var46;
               } else {
                  var47 = sDefaultMarginLP;
               }

               SpinnerStyle var18 = this.mRefreshFooter.getSpinnerStyle();
               var6 = var47.leftMargin;
               var5 = var47.topMargin + this.getMeasuredHeight() - this.mFooterInsetStart;
               var2 = var5;
               if (this.mFooterNoMoreData) {
                  var2 = var5;
                  if (this.mFooterNoMoreDataEffective) {
                     var2 = var5;
                     if (this.mEnableFooterFollowWhenNoMoreData) {
                        var2 = var5;
                        if (this.mRefreshContent != null) {
                           var2 = var5;
                           if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                              var2 = var5;
                              if (this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                                 View var50 = this.mRefreshContent.getView();
                                 android.view.ViewGroup.LayoutParams var17 = var50.getLayoutParams();
                                 if (var17 instanceof MarginLayoutParams) {
                                    var2 = ((MarginLayoutParams)var17).topMargin;
                                 } else {
                                    var2 = 0;
                                 }

                                 var2 = var50.getMeasuredHeight() + var10 + var10 + var2;
                              }
                           }
                        }
                     }
                  }
               }

               if (var18 == SpinnerStyle.MatchLayout) {
                  var27 = var47.topMargin - this.mFooterInsetStart;
               } else {
                  label170: {
                     if (!var27 && var18 != SpinnerStyle.FixedFront && var18 != SpinnerStyle.FixedBehind) {
                        var27 = var2;
                        if (!var18.scale) {
                           break label170;
                        }

                        var27 = var2;
                        if (this.mSpinner >= 0) {
                           break label170;
                        }

                        if (this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                           var27 = -this.mSpinner;
                        } else {
                           var27 = 0;
                        }

                        var27 = Math.max(var27, 0);
                     } else {
                        var27 = this.mFooterHeight;
                     }

                     var27 = var2 - var27;
                  }
               }

               var15.layout(var6, var27, var15.getMeasuredWidth() + var6, var15.getMeasuredHeight() + var27);
            }
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      boolean var10;
      if (this.isInEditMode() && this.mEnablePreviewInEditMode) {
         var10 = 1;
      } else {
         var10 = 0;
      }

      int var12 = super.getChildCount();
      int var11 = 0;
      int var7 = 0;
      int var6 = 0;

      while (var11 < var12) {
         View var18 = super.getChildAt(var11);
         int var9 = var7;
         int var8 = var6;
         if (var18.getVisibility() != 8) {
            if ("GONE".equals(var18.getTag(R.id.srl_tag))) {
               var9 = var7;
               var8 = var6;
            } else {
               RefreshComponent var17 = this.mRefreshHeader;
               var9 = var7;
               var8 = var6;
               if (var17 != null) {
                  var9 = var7;
                  var8 = var6;
                  if (var17.getView() == var18) {
                     View var20 = this.mRefreshHeader.getView();
                     android.view.ViewGroup.LayoutParams var19 = var20.getLayoutParams();
                     MarginLayoutParams var53;
                     if (var19 instanceof MarginLayoutParams) {
                        var53 = (MarginLayoutParams)var19;
                     } else {
                        var53 = sDefaultMarginLP;
                     }

                     var9 = ViewGroup.getChildMeasureSpec(var1, var53.leftMargin + var53.rightMargin, var19.width);
                     var8 = this.mHeaderHeight;
                     int var5 = var8;
                     if (this.mHeaderHeightStatus.ordinal < DimensionStatus.XmlLayoutUnNotify.ordinal) {
                        if (var19.height > 0) {
                           var8 = var19.height;
                           var5 = var53.bottomMargin;
                           int var13 = var53.topMargin;
                           if (this.mHeaderHeightStatus.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                              this.mHeaderHeight = var19.height + var53.bottomMargin + var53.topMargin;
                              this.mHeaderHeightStatus = DimensionStatus.XmlExactUnNotify;
                           }

                           var5 = var8 + var5 + var13;
                        } else {
                           var5 = var8;
                           label205:
                           if (var19.height == -2) {
                              if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                                 var5 = var8;
                                 if (this.mHeaderHeightStatus.notified) {
                                    break label205;
                                 }
                              }

                              int var48 = Math.max(MeasureSpec.getSize(var2) - var53.bottomMargin - var53.topMargin, 0);
                              var20.measure(var9, MeasureSpec.makeMeasureSpec(var48, Integer.MIN_VALUE));
                              int var14 = var20.getMeasuredHeight();
                              var5 = var8;
                              if (var14 > 0) {
                                 if (var14 != var48 && this.mHeaderHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                    this.mHeaderHeight = var14 + var53.bottomMargin + var53.topMargin;
                                    this.mHeaderHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                 }

                                 var5 = -1;
                              }
                           }
                        }
                     }

                     if (this.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                        var5 = MeasureSpec.getSize(var2);
                     } else if (this.mRefreshHeader.getSpinnerStyle().scale && !var10) {
                        if (this.isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
                           var5 = this.mSpinner;
                        } else {
                           var5 = 0;
                        }

                        var5 = Math.max(0, var5);
                     }

                     if (var5 != -1) {
                        var20.measure(var9, MeasureSpec.makeMeasureSpec(Math.max(var5 - var53.bottomMargin - var53.topMargin, 0), 1073741824));
                     }

                     if (!this.mHeaderHeightStatus.notified) {
                        float var4 = this.mHeaderMaxDragRate;
                        float var3 = var4;
                        if (var4 < 10.0F) {
                           var3 = var4 * (float)this.mHeaderHeight;
                        }

                        this.mHeaderHeightStatus = this.mHeaderHeightStatus.notified();
                        this.mRefreshHeader.onInitialized(this.mKernel, this.mHeaderHeight, (int)var3);
                     }

                     var9 = var7;
                     var8 = var6;
                     if (var10) {
                        var9 = var7;
                        var8 = var6;
                        if (this.isEnableRefreshOrLoadMore(this.mEnableRefresh)) {
                           var9 = var7 + var20.getMeasuredWidth();
                           var8 = var6 + var20.getMeasuredHeight();
                        }
                     }
                  }
               }

               var17 = this.mRefreshFooter;
               int var25;
               if (var17 != null && var17.getView() == var18) {
                  View var59 = this.mRefreshFooter.getView();
                  android.view.ViewGroup.LayoutParams var61 = var59.getLayoutParams();
                  MarginLayoutParams var55;
                  if (var61 instanceof MarginLayoutParams) {
                     var55 = (MarginLayoutParams)var61;
                  } else {
                     var55 = sDefaultMarginLP;
                  }

                  label189: {
                     var7 = ViewGroup.getChildMeasureSpec(var1, var55.leftMargin + var55.rightMargin, var61.width);
                     var6 = this.mFooterHeight;
                     var25 = var6;
                     if (this.mFooterHeightStatus.ordinal < DimensionStatus.XmlLayoutUnNotify.ordinal) {
                        if (var61.height > 0) {
                           var6 = var61.height + var55.topMargin + var55.bottomMargin;
                           var25 = var6;
                           if (this.mFooterHeightStatus.canReplaceWith(DimensionStatus.XmlExactUnNotify)) {
                              this.mFooterHeight = var61.height + var55.topMargin + var55.bottomMargin;
                              this.mFooterHeightStatus = DimensionStatus.XmlExactUnNotify;
                              var25 = var6;
                           }
                        } else {
                           var25 = var6;
                           label186:
                           if (var61.height == -2) {
                              if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                                 var25 = var6;
                                 if (this.mFooterHeightStatus.notified) {
                                    break label186;
                                 }
                              }

                              int var49 = Math.max(MeasureSpec.getSize(var2) - var55.bottomMargin - var55.topMargin, 0);
                              var59.measure(var7, MeasureSpec.makeMeasureSpec(var49, Integer.MIN_VALUE));
                              int var51 = var59.getMeasuredHeight();
                              var25 = var6;
                              if (var51 > 0) {
                                 if (var51 != var49 && this.mFooterHeightStatus.canReplaceWith(DimensionStatus.XmlWrapUnNotify)) {
                                    this.mFooterHeight = var51 + var55.topMargin + var55.bottomMargin;
                                    this.mFooterHeightStatus = DimensionStatus.XmlWrapUnNotify;
                                 }

                                 var6 = -1;
                                 break label189;
                              }
                           }
                        }
                     }

                     var6 = var25;
                  }

                  if (this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.MatchLayout) {
                     var25 = MeasureSpec.getSize(var2);
                  } else {
                     var25 = var6;
                     if (this.mRefreshFooter.getSpinnerStyle().scale) {
                        var25 = var6;
                        if (!var10) {
                           if (this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                              var25 = -this.mSpinner;
                           } else {
                              var25 = 0;
                           }

                           var25 = Math.max(0, var25);
                        }
                     }
                  }

                  if (var25 != -1) {
                     var59.measure(var7, MeasureSpec.makeMeasureSpec(Math.max(var25 - var55.bottomMargin - var55.topMargin, 0), 1073741824));
                  }

                  if (!this.mFooterHeightStatus.notified) {
                     float var22 = this.mFooterMaxDragRate;
                     float var21 = var22;
                     if (var22 < 10.0F) {
                        var21 = var22 * (float)this.mFooterHeight;
                     }

                     this.mFooterHeightStatus = this.mFooterHeightStatus.notified();
                     this.mRefreshFooter.onInitialized(this.mKernel, this.mFooterHeight, (int)var21);
                  }

                  var25 = var9;
                  var6 = var8;
                  if (var10) {
                     var25 = var9;
                     var6 = var8;
                     if (this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)) {
                        var25 = var9 + var59.getMeasuredWidth();
                        var6 = var8 + var59.getMeasuredHeight();
                     }
                  }
               } else {
                  var6 = var8;
                  var25 = var9;
               }

               RefreshContent var56 = this.mRefreshContent;
               var9 = var25;
               var8 = var6;
               if (var56 != null) {
                  var9 = var25;
                  var8 = var6;
                  if (var56.getView() == var18) {
                     View var60 = this.mRefreshContent.getView();
                     android.view.ViewGroup.LayoutParams var58 = var60.getLayoutParams();
                     MarginLayoutParams var57;
                     if (var58 instanceof MarginLayoutParams) {
                        var57 = (MarginLayoutParams)var58;
                     } else {
                        var57 = sDefaultMarginLP;
                     }

                     boolean var40;
                     if (this.mRefreshHeader != null
                        && this.isEnableRefreshOrLoadMore(this.mEnableRefresh)
                        && this.isEnableTranslationContent(this.mEnableHeaderTranslationContent, this.mRefreshHeader)) {
                        var40 = 1;
                     } else {
                        var40 = 0;
                     }

                     boolean var35;
                     if (this.mRefreshFooter != null
                        && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
                        && this.isEnableTranslationContent(this.mEnableFooterTranslationContent, this.mRefreshFooter)) {
                        var35 = 1;
                     } else {
                        var35 = 0;
                     }

                     var9 = ViewGroup.getChildMeasureSpec(
                        var1, this.getPaddingLeft() + this.getPaddingRight() + var57.leftMargin + var57.rightMargin, var58.width
                     );
                     int var15 = this.getPaddingTop();
                     int var16 = this.getPaddingBottom();
                     int var50 = var57.topMargin;
                     int var52 = var57.bottomMargin;
                     if (var10 && var40) {
                        var40 = this.mHeaderHeight;
                     } else {
                        var40 = 0;
                     }

                     if (var10 && var35) {
                        var35 = this.mFooterHeight;
                     } else {
                        var35 = 0;
                     }

                     var60.measure(var9, ViewGroup.getChildMeasureSpec(var2, var15 + var16 + var50 + var52 + var40 + var35, var58.height));
                     var9 = var25 + var60.getMeasuredWidth() + var57.leftMargin + var57.rightMargin;
                     var8 = var6 + var60.getMeasuredHeight() + var57.topMargin + var57.bottomMargin;
                  }
               }
            }
         }

         var11++;
         var7 = var9;
         var6 = var8;
      }

      var10 = this.getPaddingLeft();
      int var29 = this.getPaddingRight();
      int var42 = this.getPaddingTop();
      int var46 = this.getPaddingBottom();
      super.setMeasuredDimension(
         View.resolveSize(Math.max(var7 + var10 + var29, super.getSuggestedMinimumWidth()), var1),
         View.resolveSize(Math.max(var6 + var42 + var46, super.getSuggestedMinimumHeight()), var2)
      );
      this.mLastTouchX = (float)this.getMeasuredWidth() / 2.0F;
   }

   public boolean onNestedFling(View var1, float var2, float var3, boolean var4) {
      return this.mNestedChild.dispatchNestedFling(var2, var3, var4);
   }

   public boolean onNestedPreFling(View var1, float var2, float var3) {
      boolean var4;
      if ((!this.mFooterLocked || !(var3 > 0.0F)) && !this.startFlingIfNeed(-var3) && !this.mNestedChild.dispatchNestedPreFling(var2, var3)) {
         var4 = false;
      } else {
         var4 = true;
      }

      return var4;
   }

   public void onNestedPreScroll(View var1, int var2, int var3, int[] var4) {
      int var7 = this.mTotalUnconsumed;
      byte var6 = 0;
      int var5;
      if (var3 * var7 > 0) {
         if (Math.abs(var3) > Math.abs(this.mTotalUnconsumed)) {
            var5 = this.mTotalUnconsumed;
            this.mTotalUnconsumed = 0;
         } else {
            this.mTotalUnconsumed -= var3;
            var5 = var3;
         }

         this.moveSpinnerInfinitely((float)this.mTotalUnconsumed);
      } else {
         var5 = var6;
         if (var3 > 0) {
            var5 = var6;
            if (this.mFooterLocked) {
               var5 = var7 - var3;
               this.mTotalUnconsumed = var5;
               this.moveSpinnerInfinitely((float)var5);
               var5 = var3;
            }
         }
      }

      this.mNestedChild.dispatchNestedPreScroll(var2, var3 - var5, var4, null);
      var4[1] += var5;
   }

   public void onNestedScroll(View var1, int var2, int var3, int var4, int var5) {
      label71: {
         boolean var6;
         label66: {
            var6 = this.mNestedChild.dispatchNestedScroll(var2, var3, var4, var5, this.mParentOffsetInWindow);
            var2 = var5 + this.mParentOffsetInWindow[1];
            if (var2 < 0 && (this.mEnableRefresh || this.mEnableOverScrollDrag)) {
               if (this.mTotalUnconsumed != 0) {
                  break label66;
               }

               ScrollBoundaryDecider var8 = this.mScrollBoundaryDecider;
               if (var8 == null || var8.canRefresh(this.mRefreshContent.getView())) {
                  break label66;
               }
            }

            if (var2 <= 0 || !this.mEnableLoadMore && !this.mEnableOverScrollDrag) {
               break label71;
            }

            if (this.mTotalUnconsumed == 0) {
               ScrollBoundaryDecider var9 = this.mScrollBoundaryDecider;
               if (var9 != null && !var9.canLoadMore(this.mRefreshContent.getView())) {
                  break label71;
               }
            }
         }

         if (this.mViceState == RefreshState.None || this.mViceState.isOpening) {
            RefreshKernel var7 = this.mKernel;
            RefreshState var10;
            if (var2 > 0) {
               var10 = RefreshState.PullUpToLoad;
            } else {
               var10 = RefreshState.PullDownToRefresh;
            }

            var7.setState(var10);
            if (!var6) {
               ViewParent var11 = this.getParent();
               if (var11 != null) {
                  var11.requestDisallowInterceptTouchEvent(true);
               }
            }
         }

         var2 = this.mTotalUnconsumed - var2;
         this.mTotalUnconsumed = var2;
         this.moveSpinnerInfinitely((float)var2);
      }

      if (this.mFooterLocked && var3 < 0) {
         this.mFooterLocked = false;
      }
   }

   public void onNestedScrollAccepted(View var1, View var2, int var3) {
      this.mNestedParent.onNestedScrollAccepted(var1, var2, var3);
      this.mNestedChild.startNestedScroll(var3 & 2);
      this.mTotalUnconsumed = this.mSpinner;
      this.mNestedInProgress = true;
      this.interceptAnimatorByAction(0);
   }

   public boolean onStartNestedScroll(View var1, View var2, int var3) {
      boolean var4 = this.isEnabled();
      boolean var5 = true;
      boolean var6;
      if (var4 && this.isNestedScrollingEnabled() && (var3 & 2) != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         if (this.mEnableOverScrollDrag) {
            return var5;
         }

         if (this.mEnableRefresh) {
            return var5;
         }

         if (this.mEnableLoadMore) {
            return var5;
         }
      }

      return false;
   }

   public void onStopNestedScroll(View var1) {
      this.mNestedParent.onStopNestedScroll(var1);
      this.mNestedInProgress = false;
      this.mTotalUnconsumed = 0;
      this.overSpinner();
      this.mNestedChild.stopNestedScroll();
   }

   protected void overSpinner() {
      if (this.mState == RefreshState.TwoLevel) {
         if (this.mCurrentVelocity > -1000 && this.mSpinner > this.getHeight() / 2) {
            ValueAnimator var3 = this.mKernel.animSpinner(this.getHeight());
            if (var3 != null) {
               var3.setDuration((long)this.mFloorDuration);
            }
         } else if (this.mIsBeingDragged) {
            this.mKernel.finishTwoLevel();
         }
      } else if (this.mState != RefreshState.Loading
         && (
            !this.mEnableFooterFollowWhenNoMoreData
               || !this.mFooterNoMoreData
               || !this.mFooterNoMoreDataEffective
               || this.mSpinner >= 0
               || !this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
         )) {
         if (this.mState == RefreshState.Refreshing) {
            int var4 = this.mSpinner;
            int var5 = this.mHeaderHeight;
            if (var4 > var5) {
               this.mKernel.animSpinner(var5);
            } else if (var4 < 0) {
               this.mKernel.animSpinner(0);
            }
         } else if (this.mState == RefreshState.PullDownToRefresh) {
            this.mKernel.setState(RefreshState.PullDownCanceled);
         } else if (this.mState == RefreshState.PullUpToLoad) {
            this.mKernel.setState(RefreshState.PullUpCanceled);
         } else if (this.mState == RefreshState.ReleaseToRefresh) {
            this.mKernel.setState(RefreshState.Refreshing);
         } else if (this.mState == RefreshState.ReleaseToLoad) {
            this.mKernel.setState(RefreshState.Loading);
         } else if (this.mState == RefreshState.ReleaseToTwoLevel) {
            this.mKernel.setState(RefreshState.TwoLevelReleased);
         } else if (this.mState == RefreshState.RefreshReleased) {
            if (this.reboundAnimator == null) {
               this.mKernel.animSpinner(this.mHeaderHeight);
            }
         } else if (this.mState == RefreshState.LoadReleased) {
            if (this.reboundAnimator == null) {
               this.mKernel.animSpinner(-this.mFooterHeight);
            }
         } else if (this.mState != RefreshState.LoadFinish && this.mSpinner != 0) {
            this.mKernel.animSpinner(0);
         }
      } else {
         int var2 = this.mSpinner;
         int var1 = this.mFooterHeight;
         if (var2 < -var1) {
            this.mKernel.animSpinner(-var1);
         } else if (var2 > 0) {
            this.mKernel.animSpinner(0);
         }
      }
   }

   public void requestDisallowInterceptTouchEvent(boolean var1) {
      View var2 = this.mRefreshContent.getScrollableView();
      if ((VERSION.SDK_INT >= 21 || !(var2 instanceof AbsListView)) && ViewCompat.isNestedScrollingEnabled(var2)) {
         this.mEnableDisallowIntercept = var1;
         super.requestDisallowInterceptTouchEvent(var1);
      }
   }

   @Override
   public RefreshLayout resetNoMoreData() {
      return this.setNoMoreData(false);
   }

   @Override
   public RefreshLayout setDisableContentWhenLoading(boolean var1) {
      this.mDisableContentWhenLoading = var1;
      return this;
   }

   @Override
   public RefreshLayout setDisableContentWhenRefresh(boolean var1) {
      this.mDisableContentWhenRefresh = var1;
      return this;
   }

   @Override
   public RefreshLayout setDragRate(float var1) {
      this.mDragRate = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableAutoLoadMore(boolean var1) {
      this.mEnableAutoLoadMore = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableClipFooterWhenFixedBehind(boolean var1) {
      this.mEnableClipFooterWhenFixedBehind = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableClipHeaderWhenFixedBehind(boolean var1) {
      this.mEnableClipHeaderWhenFixedBehind = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableFooterFollowWhenNoMoreData(boolean var1) {
      this.mEnableFooterFollowWhenNoMoreData = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableFooterTranslationContent(boolean var1) {
      this.mEnableFooterTranslationContent = var1;
      this.mManualFooterTranslationContent = true;
      return this;
   }

   @Override
   public RefreshLayout setEnableHeaderTranslationContent(boolean var1) {
      this.mEnableHeaderTranslationContent = var1;
      this.mManualHeaderTranslationContent = true;
      return this;
   }

   @Override
   public RefreshLayout setEnableLoadMore(boolean var1) {
      this.mManualLoadMore = true;
      this.mEnableLoadMore = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableLoadMoreWhenContentNotFull(boolean var1) {
      this.mEnableLoadMoreWhenContentNotFull = var1;
      RefreshContent var2 = this.mRefreshContent;
      if (var2 != null) {
         var2.setEnableLoadMoreWhenContentNotFull(var1);
      }

      return this;
   }

   @Override
   public RefreshLayout setEnableNestedScroll(boolean var1) {
      this.setNestedScrollingEnabled(var1);
      return this;
   }

   @Override
   public RefreshLayout setEnableOverScrollBounce(boolean var1) {
      this.mEnableOverScrollBounce = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableOverScrollDrag(boolean var1) {
      this.mEnableOverScrollDrag = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnablePureScrollMode(boolean var1) {
      this.mEnablePureScrollMode = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableRefresh(boolean var1) {
      this.mEnableRefresh = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableScrollContentWhenLoaded(boolean var1) {
      this.mEnableScrollContentWhenLoaded = var1;
      return this;
   }

   @Override
   public RefreshLayout setEnableScrollContentWhenRefreshed(boolean var1) {
      this.mEnableScrollContentWhenRefreshed = var1;
      return this;
   }

   @Override
   public RefreshLayout setFixedFooterViewId(int var1) {
      this.mFixedFooterViewId = var1;
      return this;
   }

   @Override
   public RefreshLayout setFixedHeaderViewId(int var1) {
      this.mFixedHeaderViewId = var1;
      return this;
   }

   @Override
   public RefreshLayout setFooterHeight(float var1) {
      return this.setFooterHeightPx(SmartUtil.dp2px(var1));
   }

   @Override
   public RefreshLayout setFooterHeightPx(int var1) {
      if (var1 == this.mFooterHeight) {
         return this;
      } else {
         if (this.mFooterHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mFooterHeight = var1;
            if (this.mRefreshFooter != null && this.mAttachedToWindow && this.mFooterHeightStatus.notified) {
               SpinnerStyle var10 = this.mRefreshFooter.getSpinnerStyle();
               if (var10 != SpinnerStyle.MatchLayout && !var10.scale) {
                  View var9 = this.mRefreshFooter.getView();
                  android.view.ViewGroup.LayoutParams var8 = var9.getLayoutParams();
                  MarginLayoutParams var17;
                  if (var8 instanceof MarginLayoutParams) {
                     var17 = (MarginLayoutParams)var8;
                  } else {
                     var17 = sDefaultMarginLP;
                  }

                  int var4 = MeasureSpec.makeMeasureSpec(var9.getMeasuredWidth(), 1073741824);
                  int var5 = this.mFooterHeight;
                  int var6 = var17.bottomMargin;
                  int var7 = var17.topMargin;
                  var1 = 0;
                  var9.measure(var4, MeasureSpec.makeMeasureSpec(Math.max(var5 - var6 - var7, 0), 1073741824));
                  var4 = var17.leftMargin;
                  var7 = var17.topMargin;
                  var6 = this.getMeasuredHeight();
                  var5 = this.mFooterInsetStart;
                  if (var10 != SpinnerStyle.Translate) {
                     var1 = this.mFooterHeight;
                  }

                  var1 = var7 + var6 - var5 - var1;
                  var9.layout(var4, var1, var9.getMeasuredWidth() + var4, var9.getMeasuredHeight() + var1);
               }

               float var3 = this.mFooterMaxDragRate;
               float var2 = var3;
               if (var3 < 10.0F) {
                  var2 = var3 * (float)this.mFooterHeight;
               }

               this.mFooterHeightStatus = DimensionStatus.CodeExact;
               this.mRefreshFooter.onInitialized(this.mKernel, this.mFooterHeight, (int)var2);
            } else {
               this.mFooterHeightStatus = DimensionStatus.CodeExactUnNotify;
            }
         }

         return this;
      }
   }

   @Override
   public RefreshLayout setFooterInsetStart(float var1) {
      this.mFooterInsetStart = SmartUtil.dp2px(var1);
      return this;
   }

   @Override
   public RefreshLayout setFooterInsetStartPx(int var1) {
      this.mFooterInsetStart = var1;
      return this;
   }

   @Override
   public RefreshLayout setFooterMaxDragRate(float var1) {
      this.mFooterMaxDragRate = var1;
      RefreshComponent var3 = this.mRefreshFooter;
      if (var3 != null && this.mAttachedToWindow) {
         float var2 = var1;
         if (var1 < 10.0F) {
            var2 = var1 * (float)this.mFooterHeight;
         }

         var3.onInitialized(this.mKernel, this.mFooterHeight, (int)var2);
      } else {
         this.mFooterHeightStatus = this.mFooterHeightStatus.unNotify();
      }

      return this;
   }

   @Override
   public RefreshLayout setFooterTranslationViewId(int var1) {
      this.mFooterTranslationViewId = var1;
      return this;
   }

   @Override
   public RefreshLayout setFooterTriggerRate(float var1) {
      this.mFooterTriggerRate = var1;
      return this;
   }

   @Override
   public RefreshLayout setHeaderHeight(float var1) {
      return this.setHeaderHeightPx(SmartUtil.dp2px(var1));
   }

   @Override
   public RefreshLayout setHeaderHeightPx(int var1) {
      if (var1 == this.mHeaderHeight) {
         return this;
      } else {
         if (this.mHeaderHeightStatus.canReplaceWith(DimensionStatus.CodeExact)) {
            this.mHeaderHeight = var1;
            if (this.mRefreshHeader != null && this.mAttachedToWindow && this.mHeaderHeightStatus.notified) {
               SpinnerStyle var9 = this.mRefreshHeader.getSpinnerStyle();
               if (var9 != SpinnerStyle.MatchLayout && !var9.scale) {
                  View var10 = this.mRefreshHeader.getView();
                  android.view.ViewGroup.LayoutParams var8 = var10.getLayoutParams();
                  MarginLayoutParams var17;
                  if (var8 instanceof MarginLayoutParams) {
                     var17 = (MarginLayoutParams)var8;
                  } else {
                     var17 = sDefaultMarginLP;
                  }

                  int var4 = MeasureSpec.makeMeasureSpec(var10.getMeasuredWidth(), 1073741824);
                  int var7 = this.mHeaderHeight;
                  int var6 = var17.bottomMargin;
                  int var5 = var17.topMargin;
                  var1 = 0;
                  var10.measure(var4, MeasureSpec.makeMeasureSpec(Math.max(var7 - var6 - var5, 0), 1073741824));
                  var4 = var17.leftMargin;
                  var6 = var17.topMargin;
                  var5 = this.mHeaderInsetStart;
                  if (var9 == SpinnerStyle.Translate) {
                     var1 = this.mHeaderHeight;
                  }

                  var1 = var6 + var5 - var1;
                  var10.layout(var4, var1, var10.getMeasuredWidth() + var4, var10.getMeasuredHeight() + var1);
               }

               float var3 = this.mHeaderMaxDragRate;
               float var2 = var3;
               if (var3 < 10.0F) {
                  var2 = var3 * (float)this.mHeaderHeight;
               }

               var1 = (int)var2;
               this.mHeaderHeightStatus = DimensionStatus.CodeExact;
               this.mRefreshHeader.onInitialized(this.mKernel, this.mHeaderHeight, var1);
            } else {
               this.mHeaderHeightStatus = DimensionStatus.CodeExactUnNotify;
            }
         }

         return this;
      }
   }

   @Override
   public RefreshLayout setHeaderInsetStart(float var1) {
      this.mHeaderInsetStart = SmartUtil.dp2px(var1);
      return this;
   }

   @Override
   public RefreshLayout setHeaderInsetStartPx(int var1) {
      this.mHeaderInsetStart = var1;
      return this;
   }

   @Override
   public RefreshLayout setHeaderMaxDragRate(float var1) {
      this.mHeaderMaxDragRate = var1;
      RefreshComponent var4 = this.mRefreshHeader;
      if (var4 != null && this.mAttachedToWindow) {
         float var2 = var1;
         if (var1 < 10.0F) {
            var2 = var1 * (float)this.mHeaderHeight;
         }

         int var3 = (int)var2;
         var4.onInitialized(this.mKernel, this.mHeaderHeight, var3);
      } else {
         this.mHeaderHeightStatus = this.mHeaderHeightStatus.unNotify();
      }

      return this;
   }

   @Override
   public RefreshLayout setHeaderTranslationViewId(int var1) {
      this.mHeaderTranslationViewId = var1;
      return this;
   }

   @Override
   public RefreshLayout setHeaderTriggerRate(float var1) {
      this.mHeaderTriggerRate = var1;
      return this;
   }

   public void setNestedScrollingEnabled(boolean var1) {
      this.mEnableNestedScrolling = var1;
      this.mNestedChild.setNestedScrollingEnabled(var1);
   }

   @Override
   public RefreshLayout setNoMoreData(boolean var1) {
      if (this.mState == RefreshState.Refreshing && var1) {
         this.finishRefreshWithNoMoreData();
      } else if (this.mState == RefreshState.Loading && var1) {
         this.finishLoadMoreWithNoMoreData();
      } else if (this.mFooterNoMoreData != var1) {
         this.mFooterNoMoreData = var1;
         RefreshComponent var2 = this.mRefreshFooter;
         if (var2 instanceof RefreshFooter) {
            if (((RefreshFooter)var2).setNoMoreData(var1)) {
               this.mFooterNoMoreDataEffective = true;
               if (this.mFooterNoMoreData
                  && this.mEnableFooterFollowWhenNoMoreData
                  && this.mSpinner > 0
                  && this.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate
                  && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
                  && this.isEnableTranslationContent(this.mEnableRefresh, this.mRefreshHeader)) {
                  this.mRefreshFooter.getView().setTranslationY((float)this.mSpinner);
               }
            } else {
               this.mFooterNoMoreDataEffective = false;
               StringBuilder var3 = new StringBuilder();
               var3.append("Footer:");
               var3.append(this.mRefreshFooter);
               var3.append(" NoMoreData is not supported.(不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true])");
               new RuntimeException(var3.toString()).printStackTrace();
            }
         }
      }

      return this;
   }

   @Override
   public RefreshLayout setOnLoadMoreListener(OnLoadMoreListener var1) {
      this.mLoadMoreListener = var1;
      boolean var2;
      if (this.mEnableLoadMore || !this.mManualLoadMore && var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mEnableLoadMore = var2;
      return this;
   }

   @Override
   public RefreshLayout setOnMultiListener(OnMultiListener var1) {
      this.mOnMultiListener = var1;
      return this;
   }

   @Override
   public RefreshLayout setOnRefreshListener(OnRefreshListener var1) {
      this.mRefreshListener = var1;
      return this;
   }

   @Override
   public RefreshLayout setOnRefreshLoadMoreListener(OnRefreshLoadMoreListener var1) {
      this.mRefreshListener = var1;
      this.mLoadMoreListener = var1;
      boolean var2;
      if (this.mEnableLoadMore || !this.mManualLoadMore && var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mEnableLoadMore = var2;
      return this;
   }

   @Override
   public RefreshLayout setPrimaryColors(int... var1) {
      RefreshComponent var2 = this.mRefreshHeader;
      if (var2 != null) {
         var2.setPrimaryColors(var1);
      }

      var2 = this.mRefreshFooter;
      if (var2 != null) {
         var2.setPrimaryColors(var1);
      }

      this.mPrimaryColors = var1;
      return this;
   }

   @Override
   public RefreshLayout setPrimaryColorsId(int... var1) {
      int[] var3 = new int[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = ContextCompat.getColor(this.getContext(), var1[var2]);
      }

      this.setPrimaryColors(var3);
      return this;
   }

   @Override
   public RefreshLayout setReboundDuration(int var1) {
      this.mReboundDuration = var1;
      return this;
   }

   @Override
   public RefreshLayout setReboundInterpolator(Interpolator var1) {
      this.mReboundInterpolator = var1;
      return this;
   }

   @Override
   public RefreshLayout setRefreshContent(View var1) {
      return this.setRefreshContent(var1, 0, 0);
   }

   @Override
   public RefreshLayout setRefreshContent(View var1, int var2, int var3) {
      RefreshContent var5 = this.mRefreshContent;
      if (var5 != null) {
         super.removeView(var5.getView());
      }

      int var4 = var2;
      if (var2 == 0) {
         var4 = -1;
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = -1;
      }

      SmartRefreshLayout.LayoutParams var11 = new SmartRefreshLayout.LayoutParams(var4, var2);
      android.view.ViewGroup.LayoutParams var6 = var1.getLayoutParams();
      if (var6 instanceof SmartRefreshLayout.LayoutParams) {
         var11 = (SmartRefreshLayout.LayoutParams)var6;
      }

      super.addView(var1, this.getChildCount(), var11);
      this.mRefreshContent = new RefreshContentWrapper(var1);
      if (this.mAttachedToWindow) {
         View var12 = this.findViewById(this.mFixedHeaderViewId);
         var1 = this.findViewById(this.mFixedFooterViewId);
         this.mRefreshContent.setScrollBoundaryDecider(this.mScrollBoundaryDecider);
         this.mRefreshContent.setEnableLoadMoreWhenContentNotFull(this.mEnableLoadMoreWhenContentNotFull);
         this.mRefreshContent.setUpComponent(this.mKernel, var12, var1);
      }

      RefreshComponent var8 = this.mRefreshHeader;
      if (var8 != null && var8.getSpinnerStyle().front) {
         super.bringChildToFront(this.mRefreshHeader.getView());
      }

      RefreshComponent var9 = this.mRefreshFooter;
      if (var9 != null && var9.getSpinnerStyle().front) {
         super.bringChildToFront(this.mRefreshFooter.getView());
      }

      return this;
   }

   @Override
   public RefreshLayout setRefreshFooter(RefreshFooter var1) {
      return this.setRefreshFooter(var1, 0, 0);
   }

   @Override
   public RefreshLayout setRefreshFooter(RefreshFooter var1, int var2, int var3) {
      RefreshComponent var6 = this.mRefreshFooter;
      if (var6 != null) {
         super.removeView(var6.getView());
      }

      this.mRefreshFooter = var1;
      this.mFooterLocked = false;
      this.mFooterBackgroundColor = 0;
      this.mFooterNoMoreDataEffective = false;
      this.mFooterNeedTouchEventWhenLoading = false;
      this.mFooterHeightStatus = DimensionStatus.DefaultUnNotify;
      boolean var5;
      if (this.mManualLoadMore && !this.mEnableLoadMore) {
         var5 = false;
      } else {
         var5 = true;
      }

      this.mEnableLoadMore = var5;
      int var4 = var2;
      if (var2 == 0) {
         var4 = -1;
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = -2;
      }

      SmartRefreshLayout.LayoutParams var11 = new SmartRefreshLayout.LayoutParams(var4, var2);
      android.view.ViewGroup.LayoutParams var7 = var1.getView().getLayoutParams();
      SmartRefreshLayout.LayoutParams var8 = var11;
      if (var7 instanceof SmartRefreshLayout.LayoutParams) {
         var8 = (SmartRefreshLayout.LayoutParams)var7;
      }

      if (this.mRefreshFooter.getSpinnerStyle().front) {
         super.addView(this.mRefreshFooter.getView(), this.getChildCount(), var8);
      } else {
         super.addView(this.mRefreshFooter.getView(), 0, var8);
      }

      int[] var9 = this.mPrimaryColors;
      if (var9 != null) {
         var6 = this.mRefreshFooter;
         if (var6 != null) {
            var6.setPrimaryColors(var9);
         }
      }

      return this;
   }

   @Override
   public RefreshLayout setRefreshHeader(RefreshHeader var1) {
      return this.setRefreshHeader(var1, 0, 0);
   }

   @Override
   public RefreshLayout setRefreshHeader(RefreshHeader var1, int var2, int var3) {
      RefreshComponent var5 = this.mRefreshHeader;
      if (var5 != null) {
         super.removeView(var5.getView());
      }

      this.mRefreshHeader = var1;
      this.mHeaderBackgroundColor = 0;
      this.mHeaderNeedTouchEventWhenRefreshing = false;
      this.mHeaderHeightStatus = DimensionStatus.DefaultUnNotify;
      int var4 = var2;
      if (var2 == 0) {
         var4 = -1;
      }

      var2 = var3;
      if (var3 == 0) {
         var2 = -2;
      }

      SmartRefreshLayout.LayoutParams var10 = new SmartRefreshLayout.LayoutParams(var4, var2);
      android.view.ViewGroup.LayoutParams var6 = var1.getView().getLayoutParams();
      SmartRefreshLayout.LayoutParams var7 = var10;
      if (var6 instanceof SmartRefreshLayout.LayoutParams) {
         var7 = (SmartRefreshLayout.LayoutParams)var6;
      }

      if (this.mRefreshHeader.getSpinnerStyle().front) {
         super.addView(this.mRefreshHeader.getView(), this.getChildCount(), var7);
      } else {
         super.addView(this.mRefreshHeader.getView(), 0, var7);
      }

      int[] var8 = this.mPrimaryColors;
      if (var8 != null) {
         var5 = this.mRefreshHeader;
         if (var5 != null) {
            var5.setPrimaryColors(var8);
         }
      }

      return this;
   }

   @Override
   public RefreshLayout setScrollBoundaryDecider(ScrollBoundaryDecider var1) {
      this.mScrollBoundaryDecider = var1;
      RefreshContent var2 = this.mRefreshContent;
      if (var2 != null) {
         var2.setScrollBoundaryDecider(var1);
      }

      return this;
   }

   protected void setStateDirectLoading(boolean var1) {
      if (this.mState != RefreshState.Loading) {
         this.mLastOpenTime = System.currentTimeMillis();
         this.mFooterLocked = true;
         this.notifyStateChanged(RefreshState.Loading);
         OnLoadMoreListener var4 = this.mLoadMoreListener;
         if (var4 != null) {
            if (var1) {
               var4.onLoadMore(this);
            }
         } else if (this.mOnMultiListener == null) {
            this.finishLoadMore(2000);
         }

         RefreshComponent var7 = this.mRefreshFooter;
         if (var7 != null) {
            float var3 = this.mFooterMaxDragRate;
            float var2 = var3;
            if (var3 < 10.0F) {
               var2 = var3 * (float)this.mFooterHeight;
            }

            var7.onStartAnimator(this, this.mFooterHeight, (int)var2);
         }

         OnMultiListener var8 = this.mOnMultiListener;
         if (var8 != null && this.mRefreshFooter instanceof RefreshFooter) {
            if (var1) {
               var8.onLoadMore(this);
            }

            float var6 = this.mFooterMaxDragRate;
            float var5 = var6;
            if (var6 < 10.0F) {
               var5 = var6 * (float)this.mFooterHeight;
            }

            this.mOnMultiListener.onFooterStartAnimator((RefreshFooter)this.mRefreshFooter, this.mFooterHeight, (int)var5);
         }
      }
   }

   protected void setStateLoading(boolean var1) {
      AnimatorListenerAdapter var5 = new AnimatorListenerAdapter(this, var1) {
         final SmartRefreshLayout this$0;
         final boolean val$notify;

         {
            this.this$0 = var1;
            this.val$notify = var2;
         }

         public void onAnimationEnd(Animator var1) {
            if (var1 == null || var1.getDuration() != 0L) {
               this.this$0.setStateDirectLoading(this.val$notify);
            }
         }
      };
      this.notifyStateChanged(RefreshState.LoadReleased);
      ValueAnimator var4 = this.mKernel.animSpinner(-this.mFooterHeight);
      if (var4 != null) {
         var4.addListener(var5);
      }

      RefreshComponent var6 = this.mRefreshFooter;
      if (var6 != null) {
         float var3 = this.mFooterMaxDragRate;
         float var2 = var3;
         if (var3 < 10.0F) {
            var2 = var3 * (float)this.mFooterHeight;
         }

         var6.onReleased(this, this.mFooterHeight, (int)var2);
      }

      OnMultiListener var10 = this.mOnMultiListener;
      if (var10 != null) {
         RefreshComponent var7 = this.mRefreshFooter;
         if (var7 instanceof RefreshFooter) {
            float var9 = this.mFooterMaxDragRate;
            float var8 = var9;
            if (var9 < 10.0F) {
               var8 = var9 * (float)this.mFooterHeight;
            }

            var10.onFooterReleased((RefreshFooter)var7, this.mFooterHeight, (int)var8);
         }
      }

      if (var4 == null) {
         var5.onAnimationEnd(null);
      }
   }

   protected void setStateRefreshing(boolean var1) {
      AnimatorListenerAdapter var6 = new AnimatorListenerAdapter(this, var1) {
         final SmartRefreshLayout this$0;
         final boolean val$notify;

         {
            this.this$0 = var1;
            this.val$notify = var2;
         }

         public void onAnimationEnd(Animator var1) {
            if (var1 == null || var1.getDuration() != 0L) {
               this.this$0.mLastOpenTime = System.currentTimeMillis();
               this.this$0.notifyStateChanged(RefreshState.Refreshing);
               if (this.this$0.mRefreshListener != null) {
                  if (this.val$notify) {
                     this.this$0.mRefreshListener.onRefresh(this.this$0);
                  }
               } else if (this.this$0.mOnMultiListener == null) {
                  this.this$0.finishRefresh(3000);
               }

               if (this.this$0.mRefreshHeader != null) {
                  float var2;
                  if (this.this$0.mHeaderMaxDragRate < 10.0F) {
                     var2 = (float)this.this$0.mHeaderHeight * this.this$0.mHeaderMaxDragRate;
                  } else {
                     var2 = this.this$0.mHeaderMaxDragRate;
                  }

                  int var3 = (int)var2;
                  RefreshComponent var5 = this.this$0.mRefreshHeader;
                  SmartRefreshLayout var4 = this.this$0;
                  var5.onStartAnimator(var4, var4.mHeaderHeight, var3);
               }

               if (this.this$0.mOnMultiListener != null && this.this$0.mRefreshHeader instanceof RefreshHeader) {
                  if (this.val$notify) {
                     this.this$0.mOnMultiListener.onRefresh(this.this$0);
                  }

                  float var6;
                  if (this.this$0.mHeaderMaxDragRate < 10.0F) {
                     var6 = (float)this.this$0.mHeaderHeight * this.this$0.mHeaderMaxDragRate;
                  } else {
                     var6 = this.this$0.mHeaderMaxDragRate;
                  }

                  int var7 = (int)var6;
                  this.this$0.mOnMultiListener.onHeaderStartAnimator((RefreshHeader)this.this$0.mRefreshHeader, this.this$0.mHeaderHeight, var7);
               }
            }
         }
      };
      this.notifyStateChanged(RefreshState.RefreshReleased);
      ValueAnimator var5 = this.mKernel.animSpinner(this.mHeaderHeight);
      if (var5 != null) {
         var5.addListener(var6);
      }

      RefreshComponent var7 = this.mRefreshHeader;
      if (var7 != null) {
         float var3 = this.mHeaderMaxDragRate;
         float var2 = var3;
         if (var3 < 10.0F) {
            var2 = var3 * (float)this.mHeaderHeight;
         }

         int var4 = (int)var2;
         var7.onReleased(this, this.mHeaderHeight, var4);
      }

      OnMultiListener var8 = this.mOnMultiListener;
      if (var8 != null) {
         var7 = this.mRefreshHeader;
         if (var7 instanceof RefreshHeader) {
            float var10 = this.mHeaderMaxDragRate;
            float var9 = var10;
            if (var10 < 10.0F) {
               var9 = var10 * (float)this.mHeaderHeight;
            }

            int var11 = (int)var9;
            var8.onHeaderReleased((RefreshHeader)var7, this.mHeaderHeight, var11);
         }
      }

      if (var5 == null) {
         var6.onAnimationEnd(null);
      }
   }

   protected void setViceState(RefreshState var1) {
      if (this.mState.isDragging && this.mState.isHeader != var1.isHeader) {
         this.notifyStateChanged(RefreshState.None);
      }

      if (this.mViceState != var1) {
         this.mViceState = var1;
      }
   }

   protected boolean startFlingIfNeed(float var1) {
      float var2 = var1;
      if (var1 == 0.0F) {
         var2 = (float)this.mCurrentVelocity;
      }

      var1 = var2;
      if (VERSION.SDK_INT > 27) {
         var1 = var2;
         if (this.mRefreshContent != null) {
            this.getScaleY();
            View var3 = this.mRefreshContent.getView();
            var1 = var2;
            if (this.getScaleY() == -1.0F) {
               var1 = var2;
               if (var3.getScaleY() == -1.0F) {
                  var1 = -var2;
               }
            }
         }
      }

      if (Math.abs(var1) > (float)this.mMinimumVelocity) {
         if ((float)this.mSpinner * var1 < 0.0F) {
            if (this.mState == RefreshState.Refreshing || this.mState == RefreshState.Loading || this.mSpinner < 0 && this.mFooterNoMoreData) {
               this.animationRunnable = new SmartRefreshLayout.FlingRunnable(this, var1).start();
               return true;
            }

            if (this.mState.isReleaseToOpening) {
               return true;
            }
         }

         if (var1 < 0.0F
               && (
                  this.mEnableOverScrollBounce && (this.mEnableLoadMore || this.mEnableOverScrollDrag)
                     || this.mState == RefreshState.Loading && this.mSpinner >= 0
                     || this.mEnableAutoLoadMore && this.isEnableRefreshOrLoadMore(this.mEnableLoadMore)
               )
            || var1 > 0.0F
               && (
                  this.mEnableOverScrollBounce && this.mEnableRefresh
                     || this.mEnableOverScrollDrag
                     || this.mState == RefreshState.Refreshing && this.mSpinner <= 0
               )) {
            this.mVerticalPermit = false;
            this.mScroller.fling(0, 0, 0, (int)(-var1), 0, 0, -2147483647, Integer.MAX_VALUE);
            this.mScroller.computeScrollOffset();
            this.invalidate();
         }
      }

      return false;
   }

   protected class BounceRunnable implements Runnable {
      int mFrame;
      int mFrameDelay;
      long mLastTime;
      float mOffset;
      int mSmoothDistance;
      float mVelocity;
      final SmartRefreshLayout this$0;

      BounceRunnable(SmartRefreshLayout var1, float var2, int var3) {
         this.this$0 = var1;
         this.mFrame = 0;
         this.mFrameDelay = 10;
         this.mOffset = 0.0F;
         this.mVelocity = var2;
         this.mSmoothDistance = var3;
         this.mLastTime = AnimationUtils.currentAnimationTimeMillis();
         var1.mHandler.postDelayed(this, (long)this.mFrameDelay);
         if (var2 > 0.0F) {
            var1.mKernel.setState(RefreshState.PullDownToRefresh);
         } else {
            var1.mKernel.setState(RefreshState.PullUpToLoad);
         }
      }

      @Override
      public void run() {
         if (this.this$0.animationRunnable == this && !this.this$0.mState.isFinishing) {
            if (Math.abs(this.this$0.mSpinner) >= Math.abs(this.mSmoothDistance)) {
               if (this.mSmoothDistance != 0) {
                  double var1 = (double)this.mVelocity;
                  int var4 = this.mFrame + 1;
                  this.mFrame = var4;
                  this.mVelocity = (float)(var1 * Math.pow(0.45F, (double)(var4 * 2)));
               } else {
                  double var8 = (double)this.mVelocity;
                  int var12 = this.mFrame + 1;
                  this.mFrame = var12;
                  this.mVelocity = (float)(var8 * Math.pow(0.85F, (double)(var12 * 2)));
               }
            } else {
               double var9 = (double)this.mVelocity;
               int var13 = this.mFrame + 1;
               this.mFrame = var13;
               this.mVelocity = (float)(var9 * Math.pow(0.95F, (double)(var13 * 2)));
            }

            long var5 = AnimationUtils.currentAnimationTimeMillis();
            float var3 = (float)(var5 - this.mLastTime) * 1.0F / 1000.0F;
            var3 = this.mVelocity * var3;
            if (Math.abs(var3) >= 1.0F) {
               this.mLastTime = var5;
               var3 = this.mOffset + var3;
               this.mOffset = var3;
               this.this$0.moveSpinnerInfinitely(var3);
               this.this$0.mHandler.postDelayed(this, (long)this.mFrameDelay);
            } else {
               if (this.this$0.mViceState.isDragging && this.this$0.mViceState.isHeader) {
                  this.this$0.mKernel.setState(RefreshState.PullDownCanceled);
               } else if (this.this$0.mViceState.isDragging && this.this$0.mViceState.isFooter) {
                  this.this$0.mKernel.setState(RefreshState.PullUpCanceled);
               }

               this.this$0.animationRunnable = null;
               if (Math.abs(this.this$0.mSpinner) >= Math.abs(this.mSmoothDistance)) {
                  int var14 = Math.min(Math.max((int)SmartUtil.px2dp(Math.abs(this.this$0.mSpinner - this.mSmoothDistance)), 30), 100);
                  SmartRefreshLayout var7 = this.this$0;
                  var7.animSpinner(this.mSmoothDistance, 0, var7.mReboundInterpolator, var14 * 10);
               }
            }
         }
      }
   }

   protected class FlingRunnable implements Runnable {
      float mDamping;
      int mFrame;
      int mFrameDelay;
      long mLastTime;
      int mOffset;
      long mStartTime;
      float mVelocity;
      final SmartRefreshLayout this$0;

      FlingRunnable(SmartRefreshLayout var1, float var2) {
         this.this$0 = var1;
         this.mFrame = 0;
         this.mFrameDelay = 10;
         this.mDamping = 0.98F;
         this.mStartTime = 0L;
         this.mLastTime = AnimationUtils.currentAnimationTimeMillis();
         this.mVelocity = var2;
         this.mOffset = var1.mSpinner;
      }

      @Override
      public void run() {
         if (this.this$0.animationRunnable == this && !this.this$0.mState.isFinishing) {
            long var4 = AnimationUtils.currentAnimationTimeMillis();
            long var2 = this.mLastTime;
            float var1 = (float)(
               (double)this.mVelocity * Math.pow((double)this.mDamping, (double)((float)(var4 - this.mStartTime) / (1000.0F / (float)this.mFrameDelay)))
            );
            this.mVelocity = var1;
            var1 *= (float)(var4 - var2) * 1.0F / 1000.0F;
            if (Math.abs(var1) > 1.0F) {
               this.mLastTime = var4;
               this.mOffset = (int)((float)this.mOffset + var1);
               if (this.this$0.mSpinner * this.mOffset > 0) {
                  this.this$0.mKernel.moveSpinner(this.mOffset, true);
                  this.this$0.mHandler.postDelayed(this, (long)this.mFrameDelay);
               } else {
                  this.this$0.animationRunnable = null;
                  this.this$0.mKernel.moveSpinner(0, true);
                  SmartUtil.fling(this.this$0.mRefreshContent.getScrollableView(), (int)(-this.mVelocity));
                  if (this.this$0.mFooterLocked && var1 > 0.0F) {
                     this.this$0.mFooterLocked = false;
                  }
               }
            } else {
               this.this$0.animationRunnable = null;
            }
         }
      }

      public Runnable start() {
         if (this.this$0.mState.isFinishing) {
            return null;
         } else {
            label51:
            if (this.this$0.mSpinner != 0) {
               label83: {
                  if (!this.this$0.mState.isOpening) {
                     if (!this.this$0.mFooterNoMoreData || !this.this$0.mEnableFooterFollowWhenNoMoreData || !this.this$0.mFooterNoMoreDataEffective) {
                        break label83;
                     }

                     SmartRefreshLayout var10 = this.this$0;
                     if (!var10.isEnableRefreshOrLoadMore(var10.mEnableLoadMore)) {
                        break label83;
                     }
                  }

                  label64: {
                     if (this.this$0.mState != RefreshState.Loading) {
                        if (!this.this$0.mFooterNoMoreData || !this.this$0.mEnableFooterFollowWhenNoMoreData || !this.this$0.mFooterNoMoreDataEffective) {
                           break label64;
                        }

                        SmartRefreshLayout var11 = this.this$0;
                        if (!var11.isEnableRefreshOrLoadMore(var11.mEnableLoadMore)) {
                           break label64;
                        }
                     }

                     if (this.this$0.mSpinner < -this.this$0.mFooterHeight) {
                        break label83;
                     }
                  }

                  if (this.this$0.mState != RefreshState.Refreshing || this.this$0.mSpinner <= this.this$0.mHeaderHeight) {
                     break label51;
                  }
               }

               int var8 = 0;
               int var7 = this.this$0.mSpinner;
               int var9 = this.this$0.mSpinner;
               float var5 = this.mVelocity;

               while (var9 * var7 > 0) {
                  double var3 = (double)var5;
                  double var1 = (double)this.mDamping;
                  var8++;
                  var5 = (float)(var3 * Math.pow(var1, (double)((float)(this.mFrameDelay * var8) / 10.0F)));
                  float var6 = (float)this.mFrameDelay * 1.0F / 1000.0F * var5;
                  if (Math.abs(var6) < 1.0F) {
                     if (!this.this$0.mState.isOpening
                        || this.this$0.mState == RefreshState.Refreshing && var7 > this.this$0.mHeaderHeight
                        || this.this$0.mState != RefreshState.Refreshing && var7 < -this.this$0.mFooterHeight) {
                        return null;
                     }
                     break;
                  }

                  var7 = (int)((float)var7 + var6);
               }
            }

            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.this$0.mHandler.postDelayed(this, (long)this.mFrameDelay);
            return this;
         }
      }
   }

   public static class LayoutParams extends MarginLayoutParams {
      public int backgroundColor = 0;
      public SpinnerStyle spinnerStyle = null;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.SmartRefreshLayout_Layout);
         this.backgroundColor = var3.getColor(R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor, this.backgroundColor);
         if (var3.hasValue(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle)) {
            this.spinnerStyle = SpinnerStyle.values[var3.getInt(R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle, SpinnerStyle.Translate.ordinal)];
         }

         var3.recycle();
      }
   }

   public class RefreshKernelImpl implements RefreshKernel {
      final SmartRefreshLayout this$0;

      public RefreshKernelImpl(SmartRefreshLayout var1) {
         this.this$0 = var1;
      }

      @Override
      public ValueAnimator animSpinner(int var1) {
         SmartRefreshLayout var2 = this.this$0;
         return var2.animSpinner(var1, 0, var2.mReboundInterpolator, this.this$0.mReboundDuration);
      }

      @Override
      public RefreshKernel finishTwoLevel() {
         if (this.this$0.mState == RefreshState.TwoLevel) {
            this.this$0.mKernel.setState(RefreshState.TwoLevelFinish);
            if (this.this$0.mSpinner == 0) {
               this.moveSpinner(0, false);
               this.this$0.notifyStateChanged(RefreshState.None);
            } else {
               this.animSpinner(0).setDuration((long)this.this$0.mFloorDuration);
            }
         }

         return this;
      }

      @Override
      public RefreshContent getRefreshContent() {
         return this.this$0.mRefreshContent;
      }

      @Override
      public RefreshLayout getRefreshLayout() {
         return this.this$0;
      }

      @Override
      public RefreshKernel moveSpinner(int var1, boolean var2) {
         if (this.this$0.mSpinner != var1
            || this.this$0.mRefreshHeader != null && this.this$0.mRefreshHeader.isSupportHorizontalDrag()
            || this.this$0.mRefreshFooter != null && this.this$0.mRefreshFooter.isSupportHorizontalDrag()) {
            SmartRefreshLayout var13 = this.this$0;
            int var9 = var13.mSpinner;
            this.this$0.mSpinner = var1;
            if (var2 && (this.this$0.mViceState.isDragging || this.this$0.mViceState.isOpening)) {
               float var4 = (float)this.this$0.mSpinner;
               float var3;
               if (this.this$0.mHeaderTriggerRate < 10.0F) {
                  var3 = (float)this.this$0.mHeaderHeight * this.this$0.mHeaderTriggerRate;
               } else {
                  var3 = this.this$0.mHeaderTriggerRate;
               }

               if (var4 > var3) {
                  if (this.this$0.mState != RefreshState.ReleaseToTwoLevel) {
                     this.this$0.mKernel.setState(RefreshState.ReleaseToRefresh);
                  }
               } else {
                  var4 = (float)(-this.this$0.mSpinner);
                  if (this.this$0.mFooterTriggerRate < 10.0F) {
                     var3 = (float)this.this$0.mFooterHeight * this.this$0.mFooterTriggerRate;
                  } else {
                     var3 = this.this$0.mFooterTriggerRate;
                  }

                  if (var4 > var3 && !this.this$0.mFooterNoMoreData) {
                     this.this$0.mKernel.setState(RefreshState.ReleaseToLoad);
                  } else if (this.this$0.mSpinner < 0 && !this.this$0.mFooterNoMoreData) {
                     this.this$0.mKernel.setState(RefreshState.PullUpToLoad);
                  } else if (this.this$0.mSpinner > 0) {
                     this.this$0.mKernel.setState(RefreshState.PullDownToRefresh);
                  }
               }
            }

            if (this.this$0.mRefreshContent != null) {
               int var5;
               boolean var6;
               label279: {
                  label278: {
                     if (var1 >= 0) {
                        SmartRefreshLayout var12 = this.this$0;
                        if (var12.isEnableTranslationContent(var12.mEnableHeaderTranslationContent, this.this$0.mRefreshHeader)) {
                           var5 = var1;
                           break label278;
                        }

                        if (var9 < 0) {
                           var5 = 0;
                           break label278;
                        }
                     }

                     var5 = 0;
                     var6 = false;
                     break label279;
                  }

                  var6 = true;
               }

               int var7;
               boolean var8;
               var7 = var5;
               var8 = var6;
               label269:
               if (var1 <= 0) {
                  SmartRefreshLayout var48 = this.this$0;
                  if (var48.isEnableTranslationContent(var48.mEnableFooterTranslationContent, this.this$0.mRefreshFooter)) {
                     var5 = var1;
                  } else {
                     var7 = var5;
                     var8 = var6;
                     if (var9 <= 0) {
                        break label269;
                     }

                     var5 = 0;
                  }

                  var8 = true;
                  var7 = var5;
               }

               if (var8) {
                  this.this$0.mRefreshContent.moveSpinner(var7, this.this$0.mHeaderTranslationViewId, this.this$0.mFooterTranslationViewId);
                  if (this.this$0.mFooterNoMoreData
                     && this.this$0.mFooterNoMoreDataEffective
                     && this.this$0.mEnableFooterFollowWhenNoMoreData
                     && this.this$0.mRefreshFooter instanceof RefreshFooter
                     && this.this$0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                     SmartRefreshLayout var49 = this.this$0;
                     if (var49.isEnableRefreshOrLoadMore(var49.mEnableLoadMore)) {
                        this.this$0.mRefreshFooter.getView().setTranslationY((float)Math.max(0, var7));
                     }
                  }

                  boolean var32;
                  if (this.this$0.mEnableClipHeaderWhenFixedBehind
                     && this.this$0.mRefreshHeader != null
                     && this.this$0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                     var32 = true;
                  } else {
                     var32 = false;
                  }

                  if (!var32 && this.this$0.mHeaderBackgroundColor == 0) {
                     var32 = false;
                  } else {
                     var32 = true;
                  }

                  if (this.this$0.mEnableClipFooterWhenFixedBehind
                     && this.this$0.mRefreshFooter != null
                     && this.this$0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.FixedBehind) {
                     var6 = true;
                  } else {
                     var6 = false;
                  }

                  if (!var6 && this.this$0.mFooterBackgroundColor == 0) {
                     var6 = false;
                  } else {
                     var6 = true;
                  }

                  if (var32 && (var7 >= 0 || var9 > 0) || var6 && (var7 <= 0 || var9 < 0)) {
                     var13.invalidate();
                  }
               }
            }

            if ((var1 >= 0 || var9 > 0) && this.this$0.mRefreshHeader != null) {
               int var10 = Math.max(var1, 0);
               int var45 = this.this$0.mHeaderHeight;
               float var18;
               if (this.this$0.mHeaderMaxDragRate < 10.0F) {
                  var18 = (float)this.this$0.mHeaderHeight * this.this$0.mHeaderMaxDragRate;
               } else {
                  var18 = this.this$0.mHeaderMaxDragRate;
               }

               int var43 = (int)var18;
               float var25 = (float)var10;
               if (this.this$0.mHeaderTriggerRate < 10.0F) {
                  var18 = this.this$0.mHeaderTriggerRate * (float)this.this$0.mHeaderHeight;
               } else {
                  var18 = this.this$0.mHeaderTriggerRate;
               }

               var18 = var25 * 1.0F / var18;
               SmartRefreshLayout var50 = this.this$0;
               if (var50.isEnableRefreshOrLoadMore(var50.mEnableRefresh) || this.this$0.mState == RefreshState.RefreshFinish && !var2) {
                  if (var9 != this.this$0.mSpinner) {
                     if (this.this$0.mRefreshHeader.getSpinnerStyle() == SpinnerStyle.Translate) {
                        this.this$0.mRefreshHeader.getView().setTranslationY((float)this.this$0.mSpinner);
                        if (this.this$0.mHeaderBackgroundColor != 0 && this.this$0.mPaint != null) {
                           var50 = this.this$0;
                           if (!var50.isEnableTranslationContent(var50.mEnableHeaderTranslationContent, this.this$0.mRefreshHeader)) {
                              var13.invalidate();
                           }
                        }
                     } else if (this.this$0.mRefreshHeader.getSpinnerStyle().scale) {
                        View var14 = this.this$0.mRefreshHeader.getView();
                        android.view.ViewGroup.LayoutParams var52 = var14.getLayoutParams();
                        MarginLayoutParams var53;
                        if (var52 instanceof MarginLayoutParams) {
                           var53 = (MarginLayoutParams)var52;
                        } else {
                           var53 = SmartRefreshLayout.sDefaultMarginLP;
                        }

                        var14.measure(
                           MeasureSpec.makeMeasureSpec(var14.getMeasuredWidth(), 1073741824),
                           MeasureSpec.makeMeasureSpec(Math.max(this.this$0.mSpinner - var53.bottomMargin - var53.topMargin, 0), 1073741824)
                        );
                        int var40 = var53.leftMargin;
                        int var34 = var53.topMargin + this.this$0.mHeaderInsetStart;
                        var14.layout(var40, var34, var14.getMeasuredWidth() + var40, var14.getMeasuredHeight() + var34);
                     }

                     this.this$0.mRefreshHeader.onMoving(var2, var18, var10, var45, var43);
                  }

                  if (var2 && this.this$0.mRefreshHeader.isSupportHorizontalDrag()) {
                     int var11 = (int)this.this$0.mLastTouchX;
                     int var41 = var13.getWidth();
                     var25 = this.this$0.mLastTouchX;
                     int var35;
                     if (var41 == 0) {
                        var35 = 1;
                     } else {
                        var35 = var41;
                     }

                     var25 /= (float)var35;
                     this.this$0.mRefreshHeader.onHorizontalDrag(var25, var11, var41);
                  }
               }

               if (var9 != this.this$0.mSpinner && this.this$0.mOnMultiListener != null && this.this$0.mRefreshHeader instanceof RefreshHeader) {
                  this.this$0.mOnMultiListener.onHeaderMoving((RefreshHeader)this.this$0.mRefreshHeader, var2, var18, var10, var45, var43);
               }
            }

            if ((var1 <= 0 || var9 < 0) && this.this$0.mRefreshFooter != null) {
               int var46 = -Math.min(var1, 0);
               int var42 = this.this$0.mFooterHeight;
               float var21;
               if (this.this$0.mFooterMaxDragRate < 10.0F) {
                  var21 = (float)this.this$0.mFooterHeight * this.this$0.mFooterMaxDragRate;
               } else {
                  var21 = this.this$0.mFooterMaxDragRate;
               }

               int var44 = (int)var21;
               float var28 = (float)var46;
               if (this.this$0.mFooterTriggerRate < 10.0F) {
                  var21 = this.this$0.mFooterTriggerRate * (float)this.this$0.mFooterHeight;
               } else {
                  var21 = this.this$0.mFooterTriggerRate;
               }

               var21 = var28 * 1.0F / var21;
               SmartRefreshLayout var54 = this.this$0;
               if (var54.isEnableRefreshOrLoadMore(var54.mEnableLoadMore) || this.this$0.mState == RefreshState.LoadFinish && !var2) {
                  if (var9 != this.this$0.mSpinner) {
                     if (this.this$0.mRefreshFooter.getSpinnerStyle() == SpinnerStyle.Translate) {
                        this.this$0.mRefreshFooter.getView().setTranslationY((float)this.this$0.mSpinner);
                        if (this.this$0.mFooterBackgroundColor != 0 && this.this$0.mPaint != null) {
                           var54 = this.this$0;
                           if (!var54.isEnableTranslationContent(var54.mEnableFooterTranslationContent, this.this$0.mRefreshFooter)) {
                              var13.invalidate();
                           }
                        }
                     } else if (this.this$0.mRefreshFooter.getSpinnerStyle().scale) {
                        View var58 = this.this$0.mRefreshFooter.getView();
                        android.view.ViewGroup.LayoutParams var56 = var58.getLayoutParams();
                        MarginLayoutParams var57;
                        if (var56 instanceof MarginLayoutParams) {
                           var57 = (MarginLayoutParams)var56;
                        } else {
                           var57 = SmartRefreshLayout.sDefaultMarginLP;
                        }

                        var58.measure(
                           MeasureSpec.makeMeasureSpec(var58.getMeasuredWidth(), 1073741824),
                           MeasureSpec.makeMeasureSpec(Math.max(-this.this$0.mSpinner - var57.bottomMargin - var57.topMargin, 0), 1073741824)
                        );
                        var1 = var57.leftMargin;
                        int var36 = var57.topMargin + var13.getMeasuredHeight() - this.this$0.mFooterInsetStart;
                        var58.layout(var1, var36 - var58.getMeasuredHeight(), var58.getMeasuredWidth() + var1, var36);
                     }

                     this.this$0.mRefreshFooter.onMoving(var2, var21, var46, var42, var44);
                  }

                  if (var2 && this.this$0.mRefreshFooter.isSupportHorizontalDrag()) {
                     int var47 = (int)this.this$0.mLastTouchX;
                     int var37 = var13.getWidth();
                     var28 = this.this$0.mLastTouchX;
                     if (var37 == 0) {
                        var1 = 1;
                     } else {
                        var1 = var37;
                     }

                     var28 /= (float)var1;
                     this.this$0.mRefreshFooter.onHorizontalDrag(var28, var47, var37);
                  }
               }

               if (var9 != this.this$0.mSpinner && this.this$0.mOnMultiListener != null && this.this$0.mRefreshFooter instanceof RefreshFooter) {
                  this.this$0.mOnMultiListener.onFooterMoving((RefreshFooter)this.this$0.mRefreshFooter, var2, var21, var46, var42, var44);
               }
            }

            return this;
         } else {
            return this;
         }
      }

      @Override
      public RefreshKernel requestDefaultTranslationContentFor(RefreshComponent var1, boolean var2) {
         if (var1.equals(this.this$0.mRefreshHeader)) {
            if (!this.this$0.mManualHeaderTranslationContent) {
               this.this$0.mManualHeaderTranslationContent = true;
               this.this$0.mEnableHeaderTranslationContent = var2;
            }
         } else if (var1.equals(this.this$0.mRefreshFooter) && !this.this$0.mManualFooterTranslationContent) {
            this.this$0.mManualFooterTranslationContent = true;
            this.this$0.mEnableFooterTranslationContent = var2;
         }

         return this;
      }

      @Override
      public RefreshKernel requestDrawBackgroundFor(RefreshComponent var1, int var2) {
         if (this.this$0.mPaint == null && var2 != 0) {
            this.this$0.mPaint = new Paint();
         }

         if (var1.equals(this.this$0.mRefreshHeader)) {
            this.this$0.mHeaderBackgroundColor = var2;
         } else if (var1.equals(this.this$0.mRefreshFooter)) {
            this.this$0.mFooterBackgroundColor = var2;
         }

         return this;
      }

      @Override
      public RefreshKernel requestFloorBottomPullUpToCloseRate(float var1) {
         this.this$0.mTwoLevelBottomPullUpToCloseRate = var1;
         return this;
      }

      @Override
      public RefreshKernel requestFloorDuration(int var1) {
         this.this$0.mFloorDuration = var1;
         return this;
      }

      @Override
      public RefreshKernel requestNeedTouchEventFor(RefreshComponent var1, boolean var2) {
         if (var1.equals(this.this$0.mRefreshHeader)) {
            this.this$0.mHeaderNeedTouchEventWhenRefreshing = var2;
         } else if (var1.equals(this.this$0.mRefreshFooter)) {
            this.this$0.mFooterNeedTouchEventWhenLoading = var2;
         }

         return this;
      }

      @Override
      public RefreshKernel requestRemeasureHeightFor(RefreshComponent var1) {
         if (var1.equals(this.this$0.mRefreshHeader)) {
            if (this.this$0.mHeaderHeightStatus.notified) {
               SmartRefreshLayout var2 = this.this$0;
               var2.mHeaderHeightStatus = var2.mHeaderHeightStatus.unNotify();
            }
         } else if (var1.equals(this.this$0.mRefreshFooter) && this.this$0.mFooterHeightStatus.notified) {
            SmartRefreshLayout var3 = this.this$0;
            var3.mFooterHeightStatus = var3.mFooterHeightStatus.unNotify();
         }

         return this;
      }

      @Override
      public RefreshKernel setState(RefreshState var1) {
         switch (<unrepresentable>.$SwitchMap$com$scwang$smart$refresh$layout$constant$RefreshState[var1.ordinal()]) {
            case 1:
               if (this.this$0.mState != RefreshState.None && this.this$0.mSpinner == 0) {
                  this.this$0.notifyStateChanged(RefreshState.None);
               } else if (this.this$0.mSpinner != 0) {
                  this.animSpinner(0);
               }
               break;
            case 2:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var10 = this.this$0;
                  if (var10.isEnableRefreshOrLoadMore(var10.mEnableRefresh)) {
                     this.this$0.notifyStateChanged(RefreshState.PullDownToRefresh);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.PullDownToRefresh);
               break;
            case 3:
               SmartRefreshLayout var9 = this.this$0;
               if (!var9.isEnableRefreshOrLoadMore(var9.mEnableLoadMore)
                  || this.this$0.mState.isOpening
                  || this.this$0.mState.isFinishing
                  || this.this$0.mFooterNoMoreData && this.this$0.mEnableFooterFollowWhenNoMoreData && this.this$0.mFooterNoMoreDataEffective) {
                  this.this$0.setViceState(RefreshState.PullUpToLoad);
               } else {
                  this.this$0.notifyStateChanged(RefreshState.PullUpToLoad);
               }
               break;
            case 4:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var8 = this.this$0;
                  if (var8.isEnableRefreshOrLoadMore(var8.mEnableRefresh)) {
                     this.this$0.notifyStateChanged(RefreshState.PullDownCanceled);
                     this.setState(RefreshState.None);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.PullDownCanceled);
               break;
            case 5:
               SmartRefreshLayout var7 = this.this$0;
               if (!var7.isEnableRefreshOrLoadMore(var7.mEnableLoadMore)
                  || this.this$0.mState.isOpening
                  || this.this$0.mFooterNoMoreData && this.this$0.mEnableFooterFollowWhenNoMoreData && this.this$0.mFooterNoMoreDataEffective) {
                  this.this$0.setViceState(RefreshState.PullUpCanceled);
               } else {
                  this.this$0.notifyStateChanged(RefreshState.PullUpCanceled);
                  this.setState(RefreshState.None);
               }
               break;
            case 6:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var6 = this.this$0;
                  if (var6.isEnableRefreshOrLoadMore(var6.mEnableRefresh)) {
                     this.this$0.notifyStateChanged(RefreshState.ReleaseToRefresh);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.ReleaseToRefresh);
               break;
            case 7:
               SmartRefreshLayout var5 = this.this$0;
               if (!var5.isEnableRefreshOrLoadMore(var5.mEnableLoadMore)
                  || this.this$0.mState.isOpening
                  || this.this$0.mState.isFinishing
                  || this.this$0.mFooterNoMoreData && this.this$0.mEnableFooterFollowWhenNoMoreData && this.this$0.mFooterNoMoreDataEffective) {
                  this.this$0.setViceState(RefreshState.ReleaseToLoad);
               } else {
                  this.this$0.notifyStateChanged(RefreshState.ReleaseToLoad);
               }
               break;
            case 8:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var4 = this.this$0;
                  if (var4.isEnableRefreshOrLoadMore(var4.mEnableRefresh)) {
                     this.this$0.notifyStateChanged(RefreshState.ReleaseToTwoLevel);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.ReleaseToTwoLevel);
               break;
            case 9:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var3 = this.this$0;
                  if (var3.isEnableRefreshOrLoadMore(var3.mEnableRefresh)) {
                     this.this$0.notifyStateChanged(RefreshState.RefreshReleased);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.RefreshReleased);
               break;
            case 10:
               if (!this.this$0.mState.isOpening) {
                  SmartRefreshLayout var2 = this.this$0;
                  if (var2.isEnableRefreshOrLoadMore(var2.mEnableLoadMore)) {
                     this.this$0.notifyStateChanged(RefreshState.LoadReleased);
                     break;
                  }
               }

               this.this$0.setViceState(RefreshState.LoadReleased);
               break;
            case 11:
               this.this$0.setStateRefreshing(true);
               break;
            case 12:
               this.this$0.setStateLoading(true);
               break;
            default:
               this.this$0.notifyStateChanged(var1);
         }

         return null;
      }

      @Override
      public RefreshKernel startTwoLevel(boolean var1) {
         if (var1) {
            AnimatorListenerAdapter var3 = new AnimatorListenerAdapter(this) {
               final SmartRefreshLayout.RefreshKernelImpl this$1;

               {
                  this.this$1 = var1;
               }

               public void onAnimationEnd(Animator var1) {
                  if (var1 == null || var1.getDuration() != 0L) {
                     this.this$1.this$0.mKernel.setState(RefreshState.TwoLevel);
                  }
               }
            };
            ValueAnimator var2 = this.animSpinner(this.this$0.getMeasuredHeight());
            if (var2 != null && var2 == this.this$0.reboundAnimator) {
               var2.setDuration((long)this.this$0.mFloorDuration);
               var2.addListener(var3);
            } else {
               var3.onAnimationEnd(null);
            }
         } else if (this.animSpinner(0) == null) {
            this.this$0.notifyStateChanged(RefreshState.None);
         }

         return this;
      }
   }
}

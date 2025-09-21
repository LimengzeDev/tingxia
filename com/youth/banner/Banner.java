package com.youth.banner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AdapterDataObserver;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import androidx.viewpager2.widget.ViewPager2.PageTransformer;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.config.BannerConfig;
import com.youth.banner.config.IndicatorConfig;
import com.youth.banner.indicator.Indicator;
import com.youth.banner.listener.OnBannerListener;
import com.youth.banner.listener.OnPageChangeListener;
import com.youth.banner.transformer.MZScaleInTransformer;
import com.youth.banner.transformer.ScaleInTransformer;
import com.youth.banner.util.BannerLifecycleObserver;
import com.youth.banner.util.BannerLifecycleObserverAdapter;
import com.youth.banner.util.BannerUtils;
import com.youth.banner.util.ScrollSpeedManger;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.List;

public class Banner<T, BA extends BannerAdapter<T, ? extends ViewHolder>> extends FrameLayout implements BannerLifecycleObserver {
   public static final int HORIZONTAL = 0;
   public static final int INVALID_VALUE = -1;
   public static final int VERTICAL = 1;
   private int indicatorGravity;
   private int indicatorHeight;
   private int indicatorMargin;
   private int indicatorMarginBottom;
   private int indicatorMarginLeft;
   private int indicatorMarginRight;
   private int indicatorMarginTop;
   private int indicatorRadius;
   private int indicatorSpace;
   private boolean isIntercept;
   private BA mAdapter;
   private final AdapterDataObserver mAdapterDataObserver;
   private float mBannerRadius;
   private CompositePageTransformer mCompositePageTransformer;
   private Paint mImagePaint;
   private Indicator mIndicator;
   private boolean mIsAutoLoop;
   private boolean mIsInfiniteLoop = true;
   private boolean mIsViewPager2Drag;
   private Banner.AutoLoopTask mLoopTask;
   private long mLoopTime;
   private OnPageChangeListener mOnPageChangeListener;
   private int mOrientation;
   private Banner<T, BA>.BannerOnPageChangeCallback mPageChangeCallback;
   private boolean mRoundBottomLeft;
   private boolean mRoundBottomRight;
   private Paint mRoundPaint;
   private boolean mRoundTopLeft;
   private boolean mRoundTopRight;
   private int mScrollTime;
   private int mStartPosition;
   private float mStartX;
   private float mStartY;
   private int mTouchSlop;
   private ViewPager2 mViewPager2;
   private int normalColor;
   private int normalWidth;
   private int selectedColor;
   private int selectedWidth;

   public Banner(Context var1) {
      this(var1, null);
   }

   public Banner(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public Banner(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIsAutoLoop = true;
      this.mLoopTime = 3000L;
      this.mScrollTime = 600;
      this.mStartPosition = 1;
      this.mBannerRadius = 0.0F;
      this.normalWidth = BannerConfig.INDICATOR_NORMAL_WIDTH;
      this.selectedWidth = BannerConfig.INDICATOR_SELECTED_WIDTH;
      this.normalColor = -1996488705;
      this.selectedColor = -2013265920;
      this.indicatorGravity = 1;
      this.indicatorHeight = BannerConfig.INDICATOR_HEIGHT;
      this.indicatorRadius = BannerConfig.INDICATOR_RADIUS;
      this.mOrientation = 0;
      this.isIntercept = true;
      this.mAdapterDataObserver = new AdapterDataObserver(this) {
         final Banner this$0;

         {
            this.this$0 = var1;
         }

         public void onChanged() {
            if (this.this$0.getItemCount() <= 1) {
               this.this$0.stop();
            } else {
               this.this$0.start();
            }

            this.this$0.setIndicatorPageChange();
         }
      };
      this.init(var1);
      this.initTypedArray(var1, var2);
   }

   private void drawBottomLeft(Canvas var1) {
      int var4 = this.getHeight();
      Path var5 = new Path();
      float var2 = (float)var4;
      var5.moveTo(0.0F, var2 - this.mBannerRadius);
      var5.lineTo(0.0F, var2);
      var5.lineTo(this.mBannerRadius, var2);
      float var3 = this.mBannerRadius;
      var5.arcTo(new RectF(0.0F, var2 - var3 * 2.0F, var3 * 2.0F, var2), 90.0F, 90.0F);
      var5.close();
      var1.drawPath(var5, this.mRoundPaint);
   }

   private void drawBottomRight(Canvas var1) {
      int var6 = this.getHeight();
      int var5 = this.getWidth();
      Path var7 = new Path();
      float var2 = (float)var5;
      float var4 = this.mBannerRadius;
      float var3 = (float)var6;
      var7.moveTo(var2 - var4, var3);
      var7.lineTo(var2, var3);
      var7.lineTo(var2, var3 - this.mBannerRadius);
      var4 = this.mBannerRadius;
      var7.arcTo(new RectF(var2 - var4 * 2.0F, var3 - var4 * 2.0F, var2, var3), 0.0F, 90.0F);
      var7.close();
      var1.drawPath(var7, this.mRoundPaint);
   }

   private void drawTopLeft(Canvas var1) {
      Path var3 = new Path();
      var3.moveTo(0.0F, this.mBannerRadius);
      var3.lineTo(0.0F, 0.0F);
      var3.lineTo(this.mBannerRadius, 0.0F);
      float var2 = this.mBannerRadius;
      var3.arcTo(new RectF(0.0F, 0.0F, var2 * 2.0F, var2 * 2.0F), -90.0F, -90.0F);
      var3.close();
      var1.drawPath(var3, this.mRoundPaint);
   }

   private void drawTopRight(Canvas var1) {
      int var4 = this.getWidth();
      Path var5 = new Path();
      float var2 = (float)var4;
      var5.moveTo(var2 - this.mBannerRadius, 0.0F);
      var5.lineTo(var2, 0.0F);
      var5.lineTo(var2, this.mBannerRadius);
      float var3 = this.mBannerRadius;
      var5.arcTo(new RectF(var2 - var3 * 2.0F, 0.0F, var2, var3 * 2.0F), 0.0F, -90.0F);
      var5.close();
      var1.drawPath(var5, this.mRoundPaint);
   }

   private void init(Context var1) {
      this.mTouchSlop = ViewConfiguration.get(var1).getScaledTouchSlop() / 2;
      this.mCompositePageTransformer = new CompositePageTransformer();
      this.mPageChangeCallback = new Banner.BannerOnPageChangeCallback(this);
      this.mLoopTask = new Banner.AutoLoopTask(this);
      ViewPager2 var2 = new ViewPager2(var1);
      this.mViewPager2 = var2;
      var2.setLayoutParams(new LayoutParams(-1, -1));
      this.mViewPager2.setOffscreenPageLimit(2);
      this.mViewPager2.registerOnPageChangeCallback(this.mPageChangeCallback);
      this.mViewPager2.setPageTransformer(this.mCompositePageTransformer);
      ScrollSpeedManger.reflectLayoutManager(this);
      this.addView(this.mViewPager2);
      Paint var3 = new Paint();
      this.mRoundPaint = var3;
      var3.setColor(-1);
      this.mRoundPaint.setAntiAlias(true);
      this.mRoundPaint.setStyle(Style.FILL);
      this.mRoundPaint.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
      Paint var4 = new Paint();
      this.mImagePaint = var4;
      var4.setXfermode(null);
   }

   private void initIndicator() {
      if (this.getIndicator() != null && this.getAdapter() != null) {
         if (this.getIndicator().getIndicatorConfig().isAttachToBanner()) {
            this.removeIndicator();
            this.addView(this.getIndicator().getIndicatorView());
         }

         this.initIndicatorAttr();
         this.setIndicatorPageChange();
      }
   }

   private void initIndicatorAttr() {
      int var1 = this.indicatorMargin;
      if (var1 != 0) {
         this.setIndicatorMargins(new IndicatorConfig.Margins(var1));
      } else {
         var1 = this.indicatorMarginLeft;
         if (var1 != 0 || this.indicatorMarginTop != 0 || this.indicatorMarginRight != 0 || this.indicatorMarginBottom != 0) {
            this.setIndicatorMargins(new IndicatorConfig.Margins(var1, this.indicatorMarginTop, this.indicatorMarginRight, this.indicatorMarginBottom));
         }
      }

      var1 = this.indicatorSpace;
      if (var1 > 0) {
         this.setIndicatorSpace(var1);
      }

      var1 = this.indicatorGravity;
      if (var1 != 1) {
         this.setIndicatorGravity(var1);
      }

      var1 = this.normalWidth;
      if (var1 > 0) {
         this.setIndicatorNormalWidth(var1);
      }

      var1 = this.selectedWidth;
      if (var1 > 0) {
         this.setIndicatorSelectedWidth(var1);
      }

      var1 = this.indicatorHeight;
      if (var1 > 0) {
         this.setIndicatorHeight(var1);
      }

      var1 = this.indicatorRadius;
      if (var1 > 0) {
         this.setIndicatorRadius(var1);
      }

      this.setIndicatorNormalColor(this.normalColor);
      this.setIndicatorSelectedColor(this.selectedColor);
   }

   private void initTypedArray(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.Banner);
         this.mBannerRadius = (float)var3.getDimensionPixelSize(R.styleable.Banner_banner_radius, 0);
         this.mLoopTime = (long)var3.getInt(R.styleable.Banner_banner_loop_time, 3000);
         this.mIsAutoLoop = var3.getBoolean(R.styleable.Banner_banner_auto_loop, true);
         this.mIsInfiniteLoop = var3.getBoolean(R.styleable.Banner_banner_infinite_loop, true);
         this.normalWidth = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_normal_width, BannerConfig.INDICATOR_NORMAL_WIDTH);
         this.selectedWidth = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_selected_width, BannerConfig.INDICATOR_SELECTED_WIDTH);
         this.normalColor = var3.getColor(R.styleable.Banner_banner_indicator_normal_color, -1996488705);
         this.selectedColor = var3.getColor(R.styleable.Banner_banner_indicator_selected_color, -2013265920);
         this.indicatorGravity = var3.getInt(R.styleable.Banner_banner_indicator_gravity, 1);
         this.indicatorSpace = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_space, 0);
         this.indicatorMargin = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_margin, 0);
         this.indicatorMarginLeft = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_marginLeft, 0);
         this.indicatorMarginTop = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_marginTop, 0);
         this.indicatorMarginRight = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_marginRight, 0);
         this.indicatorMarginBottom = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_marginBottom, 0);
         this.indicatorHeight = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_height, BannerConfig.INDICATOR_HEIGHT);
         this.indicatorRadius = var3.getDimensionPixelSize(R.styleable.Banner_banner_indicator_radius, BannerConfig.INDICATOR_RADIUS);
         this.mOrientation = var3.getInt(R.styleable.Banner_banner_orientation, 0);
         this.mRoundTopLeft = var3.getBoolean(R.styleable.Banner_banner_round_top_left, false);
         this.mRoundTopRight = var3.getBoolean(R.styleable.Banner_banner_round_top_right, false);
         this.mRoundBottomLeft = var3.getBoolean(R.styleable.Banner_banner_round_bottom_left, false);
         this.mRoundBottomRight = var3.getBoolean(R.styleable.Banner_banner_round_bottom_right, false);
         var3.recycle();
      }

      this.setOrientation(this.mOrientation);
      this.setInfiniteLoop();
   }

   private void setInfiniteLoop() {
      boolean var2 = this.isInfiniteLoop();
      int var1 = 0;
      if (!var2) {
         this.isAutoLoop(false);
      }

      if (this.isInfiniteLoop()) {
         var1 = this.mStartPosition;
      }

      this.setStartPosition(var1);
   }

   private void setRecyclerViewPadding(int var1) {
      this.setRecyclerViewPadding(var1, var1);
   }

   private void setRecyclerViewPadding(int var1, int var2) {
      RecyclerView var3 = (RecyclerView)this.getViewPager2().getChildAt(0);
      if (this.getViewPager2().getOrientation() == 1) {
         var3.setPadding(this.mViewPager2.getPaddingLeft(), var1, this.mViewPager2.getPaddingRight(), var2);
      } else {
         var3.setPadding(var1, this.mViewPager2.getPaddingTop(), var2, this.mViewPager2.getPaddingBottom());
      }

      var3.setClipToPadding(false);
   }

   public Banner addBannerLifecycleObserver(LifecycleOwner var1) {
      if (var1 != null) {
         var1.getLifecycle().addObserver(new BannerLifecycleObserverAdapter(var1, this));
      }

      return this;
   }

   public Banner addItemDecoration(ItemDecoration var1) {
      this.getViewPager2().addItemDecoration(var1);
      return this;
   }

   public Banner addItemDecoration(ItemDecoration var1, int var2) {
      this.getViewPager2().addItemDecoration(var1, var2);
      return this;
   }

   public Banner addOnPageChangeListener(OnPageChangeListener var1) {
      this.mOnPageChangeListener = var1;
      return this;
   }

   public Banner addPageTransformer(PageTransformer var1) {
      this.mCompositePageTransformer.addTransformer(var1);
      return this;
   }

   public void destroy() {
      if (this.getViewPager2() != null && this.mPageChangeCallback != null) {
         this.getViewPager2().unregisterOnPageChangeCallback(this.mPageChangeCallback);
         this.mPageChangeCallback = null;
      }

      this.stop();
   }

   protected void dispatchDraw(Canvas var1) {
      if (this.mBannerRadius > 0.0F) {
         var1.saveLayer(new RectF(0.0F, 0.0F, (float)var1.getWidth(), (float)var1.getHeight()), this.mImagePaint, 31);
         super.dispatchDraw(var1);
         if (!this.mRoundTopRight && !this.mRoundTopLeft && !this.mRoundBottomRight && !this.mRoundBottomLeft) {
            this.drawTopLeft(var1);
            this.drawTopRight(var1);
            this.drawBottomLeft(var1);
            this.drawBottomRight(var1);
            var1.restore();
            return;
         }

         if (this.mRoundTopLeft) {
            this.drawTopLeft(var1);
         }

         if (this.mRoundTopRight) {
            this.drawTopRight(var1);
         }

         if (this.mRoundBottomLeft) {
            this.drawBottomLeft(var1);
         }

         if (this.mRoundBottomRight) {
            this.drawBottomRight(var1);
         }

         var1.restore();
      } else {
         super.dispatchDraw(var1);
      }
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      if (!this.getViewPager2().isUserInputEnabled()) {
         return super.dispatchTouchEvent(var1);
      } else {
         int var2 = var1.getActionMasked();
         if (var2 == 1 || var2 == 3 || var2 == 4) {
            this.start();
         } else if (var2 == 0) {
            this.stop();
         }

         return super.dispatchTouchEvent(var1);
      }
   }

   public BannerAdapter getAdapter() {
      return this.mAdapter;
   }

   public int getCurrentItem() {
      return this.getViewPager2().getCurrentItem();
   }

   public Indicator getIndicator() {
      return this.mIndicator;
   }

   public IndicatorConfig getIndicatorConfig() {
      return this.getIndicator() != null ? this.getIndicator().getIndicatorConfig() : null;
   }

   public int getItemCount() {
      return this.getAdapter() != null ? this.getAdapter().getItemCount() : 0;
   }

   public int getRealCount() {
      return this.getAdapter() != null ? this.getAdapter().getRealCount() : 0;
   }

   public int getScrollTime() {
      return this.mScrollTime;
   }

   public int getStartPosition() {
      return this.mStartPosition;
   }

   public ViewPager2 getViewPager2() {
      return this.mViewPager2;
   }

   public Banner isAutoLoop(boolean var1) {
      this.mIsAutoLoop = var1;
      return this;
   }

   public boolean isInfiniteLoop() {
      return this.mIsInfiniteLoop;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.start();
   }

   @Override
   public void onDestroy(LifecycleOwner var1) {
      this.destroy();
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.stop();
   }

   public boolean onInterceptTouchEvent(MotionEvent var1) {
      if (this.getViewPager2().isUserInputEnabled() && this.isIntercept) {
         int var4 = var1.getAction();
         boolean var6 = true;
         boolean var5 = true;
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 == 2) {
                  float var3 = var1.getX();
                  float var2 = var1.getY();
                  var3 = Math.abs(var3 - this.mStartX);
                  var2 = Math.abs(var2 - this.mStartY);
                  if (this.getViewPager2().getOrientation() == 0) {
                     if (!(var3 > (float)this.mTouchSlop) || !(var3 > var2)) {
                        var5 = false;
                     }

                     this.mIsViewPager2Drag = var5;
                  } else {
                     if (var2 > (float)this.mTouchSlop && var2 > var3) {
                        var5 = var6;
                     } else {
                        var5 = false;
                     }

                     this.mIsViewPager2Drag = var5;
                  }

                  this.getParent().requestDisallowInterceptTouchEvent(this.mIsViewPager2Drag);
                  return super.onInterceptTouchEvent(var1);
               }

               if (var4 != 3) {
                  return super.onInterceptTouchEvent(var1);
               }
            }

            this.getParent().requestDisallowInterceptTouchEvent(false);
         } else {
            this.mStartX = var1.getX();
            this.mStartY = var1.getY();
            this.getParent().requestDisallowInterceptTouchEvent(true);
         }

         return super.onInterceptTouchEvent(var1);
      } else {
         return super.onInterceptTouchEvent(var1);
      }
   }

   @Override
   public void onStart(LifecycleOwner var1) {
      this.start();
   }

   @Override
   public void onStop(LifecycleOwner var1) {
      this.stop();
   }

   public Banner removeIndicator() {
      if (this.getIndicator() != null) {
         this.removeView(this.getIndicator().getIndicatorView());
      }

      return this;
   }

   public Banner removeTransformer(PageTransformer var1) {
      this.mCompositePageTransformer.removeTransformer(var1);
      return this;
   }

   public Banner setAdapter(BA var1) {
      if (var1 != null) {
         this.mAdapter = (BA)var1;
         if (!this.isInfiniteLoop()) {
            this.getAdapter().setIncreaseCount(0);
         }

         this.getAdapter().registerAdapterDataObserver(this.mAdapterDataObserver);
         this.mViewPager2.setAdapter(var1);
         this.setCurrentItem(this.mStartPosition, false);
         this.initIndicator();
         return this;
      } else {
         throw new NullPointerException(this.getContext().getString(R.string.banner_adapter_null_error));
      }
   }

   public Banner setAdapter(BA var1, boolean var2) {
      this.mIsInfiniteLoop = var2;
      this.setInfiniteLoop();
      this.setAdapter((BA)var1);
      return this;
   }

   public Banner setBannerGalleryEffect(int var1, int var2) {
      return this.setBannerGalleryEffect(var1, var2, 0.85F);
   }

   public Banner setBannerGalleryEffect(int var1, int var2, float var3) {
      return this.setBannerGalleryEffect(var1, var1, var2, var3);
   }

   public Banner setBannerGalleryEffect(int var1, int var2, int var3) {
      return this.setBannerGalleryEffect(var1, var2, var3, 0.85F);
   }

   public Banner setBannerGalleryEffect(int var1, int var2, int var3, float var4) {
      if (var3 > 0) {
         this.addPageTransformer(new MarginPageTransformer(BannerUtils.dp2px((float)var3)));
      }

      if (var4 < 1.0F && var4 > 0.0F) {
         this.addPageTransformer(new ScaleInTransformer(var4));
      }

      int var5 = 0;
      if (var1 > 0) {
         var1 = BannerUtils.dp2px((float)(var1 + var3));
      } else {
         var1 = 0;
      }

      if (var2 > 0) {
         var5 = BannerUtils.dp2px((float)(var2 + var3));
      }

      this.setRecyclerViewPadding(var1, var5);
      return this;
   }

   public Banner setBannerGalleryMZ(int var1) {
      return this.setBannerGalleryMZ(var1, 0.88F);
   }

   public Banner setBannerGalleryMZ(int var1, float var2) {
      if (var2 < 1.0F && var2 > 0.0F) {
         this.addPageTransformer(new MZScaleInTransformer(var2));
      }

      this.setRecyclerViewPadding(BannerUtils.dp2px((float)var1));
      return this;
   }

   public Banner setBannerRound(float var1) {
      this.mBannerRadius = var1;
      return this;
   }

   public Banner setBannerRound2(float var1) {
      BannerUtils.setBannerRound(this, var1);
      return this;
   }

   public Banner setCurrentItem(int var1) {
      return this.setCurrentItem(var1, true);
   }

   public Banner setCurrentItem(int var1, boolean var2) {
      this.getViewPager2().setCurrentItem(var1, var2);
      return this;
   }

   public Banner setDatas(List<T> var1) {
      if (this.getAdapter() != null) {
         this.getAdapter().setDatas(var1);
         this.setCurrentItem(this.mStartPosition, false);
         this.setIndicatorPageChange();
         this.start();
      }

      return this;
   }

   public Banner setIndicator(Indicator var1) {
      return this.setIndicator(var1, true);
   }

   public Banner setIndicator(Indicator var1, boolean var2) {
      this.removeIndicator();
      var1.getIndicatorConfig().setAttachToBanner(var2);
      this.mIndicator = var1;
      this.initIndicator();
      return this;
   }

   public Banner setIndicatorGravity(int var1) {
      if (this.getIndicatorConfig() != null && this.getIndicatorConfig().isAttachToBanner()) {
         this.getIndicatorConfig().setGravity(var1);
         this.getIndicator().getIndicatorView().postInvalidate();
      }

      return this;
   }

   public Banner setIndicatorHeight(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setHeight(var1);
      }

      return this;
   }

   public Banner setIndicatorMargins(IndicatorConfig.Margins var1) {
      if (this.getIndicatorConfig() != null && this.getIndicatorConfig().isAttachToBanner()) {
         this.getIndicatorConfig().setMargins(var1);
         this.getIndicator().getIndicatorView().requestLayout();
      }

      return this;
   }

   public Banner setIndicatorNormalColor(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setNormalColor(var1);
      }

      return this;
   }

   public Banner setIndicatorNormalColorRes(int var1) {
      this.setIndicatorNormalColor(ContextCompat.getColor(this.getContext(), var1));
      return this;
   }

   public Banner setIndicatorNormalWidth(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setNormalWidth(var1);
      }

      return this;
   }

   public Banner setIndicatorPageChange() {
      if (this.getIndicator() != null) {
         int var1 = BannerUtils.getRealPosition(this.isInfiniteLoop(), this.getCurrentItem(), this.getRealCount());
         this.getIndicator().onPageChanged(this.getRealCount(), var1);
      }

      return this;
   }

   public Banner setIndicatorRadius(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setRadius(var1);
      }

      return this;
   }

   public Banner setIndicatorSelectedColor(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setSelectedColor(var1);
      }

      return this;
   }

   public Banner setIndicatorSelectedColorRes(int var1) {
      this.setIndicatorSelectedColor(ContextCompat.getColor(this.getContext(), var1));
      return this;
   }

   public Banner setIndicatorSelectedWidth(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setSelectedWidth(var1);
      }

      return this;
   }

   public Banner setIndicatorSpace(int var1) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setIndicatorSpace(var1);
      }

      return this;
   }

   public Banner setIndicatorWidth(int var1, int var2) {
      if (this.getIndicatorConfig() != null) {
         this.getIndicatorConfig().setNormalWidth(var1);
         this.getIndicatorConfig().setSelectedWidth(var2);
      }

      return this;
   }

   public Banner setIntercept(boolean var1) {
      this.isIntercept = var1;
      return this;
   }

   public Banner setLoopTime(long var1) {
      this.mLoopTime = var1;
      return this;
   }

   public Banner setOnBannerListener(OnBannerListener<T> var1) {
      if (this.getAdapter() != null) {
         this.getAdapter().setOnBannerListener(var1);
      }

      return this;
   }

   public Banner setOrientation(int var1) {
      this.getViewPager2().setOrientation(var1);
      return this;
   }

   public Banner setPageTransformer(PageTransformer var1) {
      this.getViewPager2().setPageTransformer(var1);
      return this;
   }

   public Banner setScrollTime(int var1) {
      this.mScrollTime = var1;
      return this;
   }

   public Banner setStartPosition(int var1) {
      this.mStartPosition = var1;
      return this;
   }

   public Banner setTouchSlop(int var1) {
      this.mTouchSlop = var1;
      return this;
   }

   public Banner setUserInputEnabled(boolean var1) {
      this.getViewPager2().setUserInputEnabled(var1);
      return this;
   }

   public Banner start() {
      if (this.mIsAutoLoop) {
         this.stop();
         this.postDelayed(this.mLoopTask, this.mLoopTime);
      }

      return this;
   }

   public Banner stop() {
      if (this.mIsAutoLoop) {
         this.removeCallbacks(this.mLoopTask);
      }

      return this;
   }

   static class AutoLoopTask implements Runnable {
      private final WeakReference<Banner> reference;

      AutoLoopTask(Banner var1) {
         this.reference = new WeakReference<>(var1);
      }

      @Override
      public void run() {
         Banner var2 = this.reference.get();
         if (var2 != null && var2.mIsAutoLoop) {
            int var1 = var2.getItemCount();
            if (var1 == 0) {
               return;
            }

            var2.setCurrentItem((var2.getCurrentItem() + 1) % var1);
            var2.postDelayed(var2.mLoopTask, var2.mLoopTime);
         }
      }
   }

   class BannerOnPageChangeCallback extends OnPageChangeCallback {
      private boolean isScrolled;
      private int mTempPosition;
      final Banner this$0;

      BannerOnPageChangeCallback(Banner var1) {
         this.this$0 = var1;
         this.mTempPosition = -1;
      }

      public void onPageScrollStateChanged(int var1) {
         if (var1 == 1 || var1 == 2) {
            this.isScrolled = true;
         } else if (var1 == 0) {
            this.isScrolled = false;
            if (this.mTempPosition != -1 && this.this$0.mIsInfiniteLoop) {
               int var2 = this.mTempPosition;
               if (var2 == 0) {
                  Banner var3 = this.this$0;
                  var3.setCurrentItem(var3.getRealCount(), false);
               } else if (var2 == this.this$0.getItemCount() - 1) {
                  this.this$0.setCurrentItem(1, false);
               }
            }
         }

         if (this.this$0.mOnPageChangeListener != null) {
            this.this$0.mOnPageChangeListener.onPageScrollStateChanged(var1);
         }

         if (this.this$0.getIndicator() != null) {
            this.this$0.getIndicator().onPageScrollStateChanged(var1);
         }
      }

      public void onPageScrolled(int var1, float var2, int var3) {
         var1 = BannerUtils.getRealPosition(this.this$0.isInfiniteLoop(), var1, this.this$0.getRealCount());
         if (this.this$0.mOnPageChangeListener != null && var1 == this.this$0.getCurrentItem() - 1) {
            this.this$0.mOnPageChangeListener.onPageScrolled(var1, var2, var3);
         }

         if (this.this$0.getIndicator() != null && var1 == this.this$0.getCurrentItem() - 1) {
            this.this$0.getIndicator().onPageScrolled(var1, var2, var3);
         }
      }

      public void onPageSelected(int var1) {
         if (this.isScrolled) {
            this.mTempPosition = var1;
            var1 = BannerUtils.getRealPosition(this.this$0.isInfiniteLoop(), var1, this.this$0.getRealCount());
            if (this.this$0.mOnPageChangeListener != null) {
               this.this$0.mOnPageChangeListener.onPageSelected(var1);
            }

            if (this.this$0.getIndicator() != null) {
               this.this$0.getIndicator().onPageSelected(var1);
            }
         }
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface Orientation {
   }
}

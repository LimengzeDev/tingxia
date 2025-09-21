package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.flyco.tablayout.utils.FragmentChangeManager;
import com.flyco.tablayout.utils.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

public class SegmentTabLayout extends FrameLayout implements AnimatorUpdateListener {
   private static final int TEXT_BOLD_BOTH = 2;
   private static final int TEXT_BOLD_NONE = 0;
   private static final int TEXT_BOLD_WHEN_SELECT = 1;
   private int mBarColor;
   private int mBarStrokeColor;
   private float mBarStrokeWidth;
   private Context mContext;
   private SegmentTabLayout.IndicatorPoint mCurrentP;
   private int mCurrentTab;
   private int mDividerColor;
   private float mDividerPadding;
   private Paint mDividerPaint;
   private float mDividerWidth;
   private FragmentChangeManager mFragmentChangeManager;
   private int mHeight;
   private long mIndicatorAnimDuration;
   private boolean mIndicatorAnimEnable;
   private boolean mIndicatorBounceEnable;
   private int mIndicatorColor;
   private float mIndicatorCornerRadius;
   private GradientDrawable mIndicatorDrawable;
   private float mIndicatorHeight;
   private float mIndicatorMarginBottom;
   private float mIndicatorMarginLeft;
   private float mIndicatorMarginRight;
   private float mIndicatorMarginTop;
   private Rect mIndicatorRect = new Rect();
   private SparseArray<Boolean> mInitSetMap;
   private OvershootInterpolator mInterpolator;
   private boolean mIsFirstDraw;
   private SegmentTabLayout.IndicatorPoint mLastP;
   private int mLastTab;
   private OnTabSelectListener mListener;
   private float[] mRadiusArr;
   private GradientDrawable mRectDrawable;
   private int mTabCount;
   private float mTabPadding;
   private boolean mTabSpaceEqual;
   private float mTabWidth;
   private LinearLayout mTabsContainer;
   private boolean mTextAllCaps;
   private int mTextBold;
   private Paint mTextPaint;
   private int mTextSelectColor;
   private int mTextUnselectColor;
   private float mTextsize;
   private String[] mTitles;
   private ValueAnimator mValueAnimator;

   public SegmentTabLayout(Context var1) {
      this(var1, null, 0);
   }

   public SegmentTabLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SegmentTabLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIndicatorDrawable = new GradientDrawable();
      this.mRectDrawable = new GradientDrawable();
      this.mDividerPaint = new Paint(1);
      this.mInterpolator = new OvershootInterpolator(0.8F);
      this.mRadiusArr = new float[8];
      this.mIsFirstDraw = true;
      this.mTextPaint = new Paint(1);
      this.mInitSetMap = new SparseArray();
      this.mCurrentP = new SegmentTabLayout.IndicatorPoint(this);
      this.mLastP = new SegmentTabLayout.IndicatorPoint(this);
      this.setWillNotDraw(false);
      this.setClipChildren(false);
      this.setClipToPadding(false);
      this.mContext = var1;
      LinearLayout var4 = new LinearLayout(var1);
      this.mTabsContainer = var4;
      this.addView(var4);
      this.obtainAttributes(var1, var2);
      String var7 = var2.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
      if (!var7.equals("-1") && !var7.equals("-2")) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, new int[]{16842997});
         this.mHeight = var5.getDimensionPixelSize(0, -2);
         var5.recycle();
      }

      ValueAnimator var6 = ValueAnimator.ofObject(new SegmentTabLayout.PointEvaluator(this), new Object[]{this.mLastP, this.mCurrentP});
      this.mValueAnimator = var6;
      var6.addUpdateListener(this);
   }

   private void addTab(int var1, View var2) {
      ((TextView)var2.findViewById(R.id.tv_tab_title)).setText(this.mTitles[var1]);
      var2.setOnClickListener(new OnClickListener(this) {
         final SegmentTabLayout this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            int var2 = (Integer)var1.getTag();
            if (this.this$0.mCurrentTab != var2) {
               this.this$0.setCurrentTab(var2);
               if (this.this$0.mListener != null) {
                  this.this$0.mListener.onTabSelect(var2);
               }
            } else if (this.this$0.mListener != null) {
               this.this$0.mListener.onTabReselect(var2);
            }
         }
      });
      LayoutParams var3;
      if (this.mTabSpaceEqual) {
         var3 = new LayoutParams(0, -1, 1.0F);
      } else {
         var3 = new LayoutParams(-2, -1);
      }

      if (this.mTabWidth > 0.0F) {
         var3 = new LayoutParams((int)this.mTabWidth, -1);
      }

      this.mTabsContainer.addView(var2, var1, var3);
   }

   private void calcIndicatorRect() {
      View var4 = this.mTabsContainer.getChildAt(this.mCurrentTab);
      float var2 = (float)var4.getLeft();
      float var1 = (float)var4.getRight();
      this.mIndicatorRect.left = (int)var2;
      this.mIndicatorRect.right = (int)var1;
      if (!this.mIndicatorAnimEnable) {
         int var3 = this.mCurrentTab;
         if (var3 == 0) {
            float[] var8 = this.mRadiusArr;
            var1 = this.mIndicatorCornerRadius;
            var8[0] = var1;
            var8[1] = var1;
            var8[2] = 0.0F;
            var8[3] = 0.0F;
            var8[4] = 0.0F;
            var8[5] = 0.0F;
            var8[6] = var1;
            var8[7] = var1;
         } else if (var3 == this.mTabCount - 1) {
            float[] var9 = this.mRadiusArr;
            var9[0] = 0.0F;
            var9[1] = 0.0F;
            var1 = this.mIndicatorCornerRadius;
            var9[2] = var1;
            var9[3] = var1;
            var9[4] = var1;
            var9[5] = var1;
            var9[6] = 0.0F;
            var9[7] = 0.0F;
         } else {
            float[] var10 = this.mRadiusArr;
            var10[0] = 0.0F;
            var10[1] = 0.0F;
            var10[2] = 0.0F;
            var10[3] = 0.0F;
            var10[4] = 0.0F;
            var10[5] = 0.0F;
            var10[6] = 0.0F;
            var10[7] = 0.0F;
         }
      } else {
         float[] var11 = this.mRadiusArr;
         var1 = this.mIndicatorCornerRadius;
         var11[0] = var1;
         var11[1] = var1;
         var11[2] = var1;
         var11[3] = var1;
         var11[4] = var1;
         var11[5] = var1;
         var11[6] = var1;
         var11[7] = var1;
      }
   }

   private void calcOffset() {
      View var3 = this.mTabsContainer.getChildAt(this.mCurrentTab);
      this.mCurrentP.left = (float)var3.getLeft();
      this.mCurrentP.right = (float)var3.getRight();
      var3 = this.mTabsContainer.getChildAt(this.mLastTab);
      this.mLastP.left = (float)var3.getLeft();
      this.mLastP.right = (float)var3.getRight();
      if (this.mLastP.left == this.mCurrentP.left && this.mLastP.right == this.mCurrentP.right) {
         this.invalidate();
      } else {
         this.mValueAnimator.setObjectValues(new Object[]{this.mLastP, this.mCurrentP});
         if (this.mIndicatorBounceEnable) {
            this.mValueAnimator.setInterpolator(this.mInterpolator);
         }

         if (this.mIndicatorAnimDuration < 0L) {
            long var1;
            if (this.mIndicatorBounceEnable) {
               var1 = 500L;
            } else {
               var1 = 250L;
            }

            this.mIndicatorAnimDuration = var1;
         }

         this.mValueAnimator.setDuration(this.mIndicatorAnimDuration);
         this.mValueAnimator.start();
      }
   }

   private void obtainAttributes(Context var1, AttributeSet var2) {
      TypedArray var5 = var1.obtainStyledAttributes(var2, R.styleable.SegmentTabLayout);
      this.mIndicatorColor = var5.getColor(R.styleable.SegmentTabLayout_tl_indicator_color, Color.parseColor("#222831"));
      this.mIndicatorHeight = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_height, -1.0F);
      this.mIndicatorCornerRadius = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_corner_radius, -1.0F);
      this.mIndicatorMarginLeft = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_left, (float)this.dp2px(0.0F));
      this.mIndicatorMarginTop = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_top, 0.0F);
      this.mIndicatorMarginRight = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_right, (float)this.dp2px(0.0F));
      this.mIndicatorMarginBottom = var5.getDimension(R.styleable.SegmentTabLayout_tl_indicator_margin_bottom, 0.0F);
      this.mIndicatorAnimEnable = var5.getBoolean(R.styleable.SegmentTabLayout_tl_indicator_anim_enable, false);
      this.mIndicatorBounceEnable = var5.getBoolean(R.styleable.SegmentTabLayout_tl_indicator_bounce_enable, true);
      this.mIndicatorAnimDuration = (long)var5.getInt(R.styleable.SegmentTabLayout_tl_indicator_anim_duration, -1);
      this.mDividerColor = var5.getColor(R.styleable.SegmentTabLayout_tl_divider_color, this.mIndicatorColor);
      this.mDividerWidth = var5.getDimension(R.styleable.SegmentTabLayout_tl_divider_width, (float)this.dp2px(1.0F));
      this.mDividerPadding = var5.getDimension(R.styleable.SegmentTabLayout_tl_divider_padding, 0.0F);
      this.mTextsize = var5.getDimension(R.styleable.SegmentTabLayout_tl_textsize, (float)this.sp2px(13.0F));
      this.mTextSelectColor = var5.getColor(R.styleable.SegmentTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
      this.mTextUnselectColor = var5.getColor(R.styleable.SegmentTabLayout_tl_textUnselectColor, this.mIndicatorColor);
      this.mTextBold = var5.getInt(R.styleable.SegmentTabLayout_tl_textBold, 0);
      this.mTextAllCaps = var5.getBoolean(R.styleable.SegmentTabLayout_tl_textAllCaps, false);
      this.mTabSpaceEqual = var5.getBoolean(R.styleable.SegmentTabLayout_tl_tab_space_equal, true);
      this.mTabWidth = var5.getDimension(R.styleable.SegmentTabLayout_tl_tab_width, (float)this.dp2px(-1.0F));
      int var4 = R.styleable.SegmentTabLayout_tl_tab_padding;
      int var3;
      if (!this.mTabSpaceEqual && !(this.mTabWidth > 0.0F)) {
         var3 = this.dp2px(10.0F);
      } else {
         var3 = this.dp2px(0.0F);
      }

      this.mTabPadding = var5.getDimension(var4, (float)var3);
      this.mBarColor = var5.getColor(R.styleable.SegmentTabLayout_tl_bar_color, 0);
      this.mBarStrokeColor = var5.getColor(R.styleable.SegmentTabLayout_tl_bar_stroke_color, this.mIndicatorColor);
      this.mBarStrokeWidth = var5.getDimension(R.styleable.SegmentTabLayout_tl_bar_stroke_width, (float)this.dp2px(1.0F));
      var5.recycle();
   }

   private void updateTabSelection(int var1) {
      for (int var2 = 0; var2 < this.mTabCount; var2++) {
         View var5 = this.mTabsContainer.getChildAt(var2);
         boolean var4;
         if (var2 == var1) {
            var4 = true;
         } else {
            var4 = false;
         }

         TextView var6 = (TextView)var5.findViewById(R.id.tv_tab_title);
         int var3;
         if (var4) {
            var3 = this.mTextSelectColor;
         } else {
            var3 = this.mTextUnselectColor;
         }

         var6.setTextColor(var3);
         if (this.mTextBold == 1) {
            var6.getPaint().setFakeBoldText(var4);
         }
      }
   }

   private void updateTabStyles() {
      for (int var2 = 0; var2 < this.mTabCount; var2++) {
         View var4 = this.mTabsContainer.getChildAt(var2);
         float var1 = this.mTabPadding;
         var4.setPadding((int)var1, 0, (int)var1, 0);
         TextView var6 = (TextView)var4.findViewById(R.id.tv_tab_title);
         int var3;
         if (var2 == this.mCurrentTab) {
            var3 = this.mTextSelectColor;
         } else {
            var3 = this.mTextUnselectColor;
         }

         var6.setTextColor(var3);
         var6.setTextSize(0, this.mTextsize);
         if (this.mTextAllCaps) {
            var6.setText(var6.getText().toString().toUpperCase());
         }

         var3 = this.mTextBold;
         if (var3 == 2) {
            var6.getPaint().setFakeBoldText(true);
         } else if (var3 == 0) {
            var6.getPaint().setFakeBoldText(false);
         }
      }
   }

   protected int dp2px(float var1) {
      return (int)(var1 * this.mContext.getResources().getDisplayMetrics().density + 0.5F);
   }

   public int getCurrentTab() {
      return this.mCurrentTab;
   }

   public int getDividerColor() {
      return this.mDividerColor;
   }

   public float getDividerPadding() {
      return this.mDividerPadding;
   }

   public float getDividerWidth() {
      return this.mDividerWidth;
   }

   public long getIndicatorAnimDuration() {
      return this.mIndicatorAnimDuration;
   }

   public int getIndicatorColor() {
      return this.mIndicatorColor;
   }

   public float getIndicatorCornerRadius() {
      return this.mIndicatorCornerRadius;
   }

   public float getIndicatorHeight() {
      return this.mIndicatorHeight;
   }

   public float getIndicatorMarginBottom() {
      return this.mIndicatorMarginBottom;
   }

   public float getIndicatorMarginLeft() {
      return this.mIndicatorMarginLeft;
   }

   public float getIndicatorMarginRight() {
      return this.mIndicatorMarginRight;
   }

   public float getIndicatorMarginTop() {
      return this.mIndicatorMarginTop;
   }

   public MsgView getMsgView(int var1) {
      int var3 = this.mTabCount;
      int var2 = var1;
      if (var1 >= var3) {
         var2 = var3 - 1;
      }

      return (MsgView)this.mTabsContainer.getChildAt(var2).findViewById(R.id.rtv_msg_tip);
   }

   public int getTabCount() {
      return this.mTabCount;
   }

   public float getTabPadding() {
      return this.mTabPadding;
   }

   public float getTabWidth() {
      return this.mTabWidth;
   }

   public int getTextBold() {
      return this.mTextBold;
   }

   public int getTextSelectColor() {
      return this.mTextSelectColor;
   }

   public int getTextUnselectColor() {
      return this.mTextUnselectColor;
   }

   public float getTextsize() {
      return this.mTextsize;
   }

   public TextView getTitleView(int var1) {
      return (TextView)this.mTabsContainer.getChildAt(var1).findViewById(R.id.tv_tab_title);
   }

   public void hideMsg(int var1) {
      int var3 = this.mTabCount;
      int var2 = var1;
      if (var1 >= var3) {
         var2 = var3 - 1;
      }

      MsgView var4 = (MsgView)this.mTabsContainer.getChildAt(var2).findViewById(R.id.rtv_msg_tip);
      if (var4 != null) {
         var4.setVisibility(8);
      }
   }

   public boolean isIndicatorAnimEnable() {
      return this.mIndicatorAnimEnable;
   }

   public boolean isIndicatorBounceEnable() {
      return this.mIndicatorBounceEnable;
   }

   public boolean isTabSpaceEqual() {
      return this.mTabSpaceEqual;
   }

   public boolean isTextAllCaps() {
      return this.mTextAllCaps;
   }

   public void notifyDataSetChanged() {
      this.mTabsContainer.removeAllViews();
      this.mTabCount = this.mTitles.length;

      for (int var1 = 0; var1 < this.mTabCount; var1++) {
         View var2 = View.inflate(this.mContext, R.layout.layout_tab_segment, null);
         var2.setTag(var1);
         this.addTab(var1, var2);
      }

      this.updateTabStyles();
   }

   public void onAnimationUpdate(ValueAnimator var1) {
      SegmentTabLayout.IndicatorPoint var2 = (SegmentTabLayout.IndicatorPoint)var1.getAnimatedValue();
      this.mIndicatorRect.left = (int)var2.left;
      this.mIndicatorRect.right = (int)var2.right;
      this.invalidate();
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (!this.isInEditMode() && this.mTabCount > 0) {
         int var4 = this.getHeight();
         int var5 = this.getPaddingLeft();
         if (this.mIndicatorHeight < 0.0F) {
            this.mIndicatorHeight = (float)var4 - this.mIndicatorMarginTop - this.mIndicatorMarginBottom;
         }

         float var2 = this.mIndicatorCornerRadius;
         if (var2 < 0.0F || var2 > this.mIndicatorHeight / 2.0F) {
            this.mIndicatorCornerRadius = this.mIndicatorHeight / 2.0F;
         }

         this.mRectDrawable.setColor(this.mBarColor);
         this.mRectDrawable.setStroke((int)this.mBarStrokeWidth, this.mBarStrokeColor);
         this.mRectDrawable.setCornerRadius(this.mIndicatorCornerRadius);
         this.mRectDrawable
            .setBounds(this.getPaddingLeft(), this.getPaddingTop(), this.getWidth() - this.getPaddingRight(), this.getHeight() - this.getPaddingBottom());
         this.mRectDrawable.draw(var1);
         if (!this.mIndicatorAnimEnable) {
            var2 = this.mDividerWidth;
            if (var2 > 0.0F) {
               this.mDividerPaint.setStrokeWidth(var2);
               this.mDividerPaint.setColor(this.mDividerColor);

               for (int var3 = 0; var3 < this.mTabCount - 1; var3++) {
                  View var6 = this.mTabsContainer.getChildAt(var3);
                  var1.drawLine(
                     (float)(var6.getRight() + var5),
                     this.mDividerPadding,
                     (float)(var6.getRight() + var5),
                     (float)var4 - this.mDividerPadding,
                     this.mDividerPaint
                  );
               }
            }
         }

         if (this.mIndicatorAnimEnable) {
            if (this.mIsFirstDraw) {
               this.mIsFirstDraw = false;
               this.calcIndicatorRect();
            }
         } else {
            this.calcIndicatorRect();
         }

         this.mIndicatorDrawable.setColor(this.mIndicatorColor);
         this.mIndicatorDrawable
            .setBounds(
               (int)this.mIndicatorMarginLeft + var5 + this.mIndicatorRect.left,
               (int)this.mIndicatorMarginTop,
               (int)((float)(var5 + this.mIndicatorRect.right) - this.mIndicatorMarginRight),
               (int)(this.mIndicatorMarginTop + this.mIndicatorHeight)
            );
         this.mIndicatorDrawable.setCornerRadii(this.mRadiusArr);
         this.mIndicatorDrawable.draw(var1);
      }
   }

   protected void onRestoreInstanceState(Parcelable var1) {
      Parcelable var2 = var1;
      if (var1 instanceof Bundle) {
         Bundle var3 = (Bundle)var1;
         this.mCurrentTab = var3.getInt("mCurrentTab");
         var1 = var3.getParcelable("instanceState");
         var2 = var1;
         if (this.mCurrentTab != 0) {
            var2 = var1;
            if (this.mTabsContainer.getChildCount() > 0) {
               this.updateTabSelection(this.mCurrentTab);
               var2 = var1;
            }
         }
      }

      super.onRestoreInstanceState(var2);
   }

   protected Parcelable onSaveInstanceState() {
      Bundle var1 = new Bundle();
      var1.putParcelable("instanceState", super.onSaveInstanceState());
      var1.putInt("mCurrentTab", this.mCurrentTab);
      return var1;
   }

   public void setCurrentTab(int var1) {
      this.mLastTab = this.mCurrentTab;
      this.mCurrentTab = var1;
      this.updateTabSelection(var1);
      FragmentChangeManager var2 = this.mFragmentChangeManager;
      if (var2 != null) {
         var2.setFragments(var1);
      }

      if (this.mIndicatorAnimEnable) {
         this.calcOffset();
      } else {
         this.invalidate();
      }
   }

   public void setDividerColor(int var1) {
      this.mDividerColor = var1;
      this.invalidate();
   }

   public void setDividerPadding(float var1) {
      this.mDividerPadding = (float)this.dp2px(var1);
      this.invalidate();
   }

   public void setDividerWidth(float var1) {
      this.mDividerWidth = (float)this.dp2px(var1);
      this.invalidate();
   }

   public void setIndicatorAnimDuration(long var1) {
      this.mIndicatorAnimDuration = var1;
   }

   public void setIndicatorAnimEnable(boolean var1) {
      this.mIndicatorAnimEnable = var1;
   }

   public void setIndicatorBounceEnable(boolean var1) {
      this.mIndicatorBounceEnable = var1;
   }

   public void setIndicatorColor(int var1) {
      this.mIndicatorColor = var1;
      this.invalidate();
   }

   public void setIndicatorCornerRadius(float var1) {
      this.mIndicatorCornerRadius = (float)this.dp2px(var1);
      this.invalidate();
   }

   public void setIndicatorHeight(float var1) {
      this.mIndicatorHeight = (float)this.dp2px(var1);
      this.invalidate();
   }

   public void setIndicatorMargin(float var1, float var2, float var3, float var4) {
      this.mIndicatorMarginLeft = (float)this.dp2px(var1);
      this.mIndicatorMarginTop = (float)this.dp2px(var2);
      this.mIndicatorMarginRight = (float)this.dp2px(var3);
      this.mIndicatorMarginBottom = (float)this.dp2px(var4);
      this.invalidate();
   }

   public void setMsgMargin(int var1, float var2, float var3) {
      int var7 = this.mTabCount;
      int var6 = var1;
      if (var1 >= var7) {
         var6 = var7 - 1;
      }

      View var9 = this.mTabsContainer.getChildAt(var6);
      MsgView var8 = (MsgView)var9.findViewById(R.id.rtv_msg_tip);
      if (var8 != null) {
         TextView var12 = (TextView)var9.findViewById(R.id.tv_tab_title);
         this.mTextPaint.setTextSize(this.mTextsize);
         this.mTextPaint.measureText(var12.getText().toString());
         float var5 = this.mTextPaint.descent();
         float var4 = this.mTextPaint.ascent();
         MarginLayoutParams var13 = (MarginLayoutParams)var8.getLayoutParams();
         var13.leftMargin = this.dp2px(var2);
         var1 = this.mHeight;
         if (var1 > 0) {
            var1 = (int)((float)var1 - (var5 - var4)) / 2 - this.dp2px(var3);
         } else {
            var1 = this.dp2px(var3);
         }

         var13.topMargin = var1;
         var8.setLayoutParams(var13);
      }
   }

   public void setOnTabSelectListener(OnTabSelectListener var1) {
      this.mListener = var1;
   }

   public void setTabData(String[] var1) {
      if (var1 != null && var1.length != 0) {
         this.mTitles = var1;
         this.notifyDataSetChanged();
      } else {
         throw new IllegalStateException("Titles can not be NULL or EMPTY !");
      }
   }

   public void setTabData(String[] var1, FragmentActivity var2, int var3, ArrayList<Fragment> var4) {
      this.mFragmentChangeManager = new FragmentChangeManager(var2.getSupportFragmentManager(), var3, var4);
      this.setTabData(var1);
   }

   public void setTabPadding(float var1) {
      this.mTabPadding = (float)this.dp2px(var1);
      this.updateTabStyles();
   }

   public void setTabSpaceEqual(boolean var1) {
      this.mTabSpaceEqual = var1;
      this.updateTabStyles();
   }

   public void setTabWidth(float var1) {
      this.mTabWidth = (float)this.dp2px(var1);
      this.updateTabStyles();
   }

   public void setTextAllCaps(boolean var1) {
      this.mTextAllCaps = var1;
      this.updateTabStyles();
   }

   public void setTextBold(int var1) {
      this.mTextBold = var1;
      this.updateTabStyles();
   }

   public void setTextSelectColor(int var1) {
      this.mTextSelectColor = var1;
      this.updateTabStyles();
   }

   public void setTextUnselectColor(int var1) {
      this.mTextUnselectColor = var1;
      this.updateTabStyles();
   }

   public void setTextsize(float var1) {
      this.mTextsize = (float)this.sp2px(var1);
      this.updateTabStyles();
   }

   public void showDot(int var1) {
      int var3 = this.mTabCount;
      int var2 = var1;
      if (var1 >= var3) {
         var2 = var3 - 1;
      }

      this.showMsg(var2, 0);
   }

   public void showMsg(int var1, int var2) {
      int var4 = this.mTabCount;
      int var3 = var1;
      if (var1 >= var4) {
         var3 = var4 - 1;
      }

      MsgView var5 = (MsgView)this.mTabsContainer.getChildAt(var3).findViewById(R.id.rtv_msg_tip);
      if (var5 != null) {
         UnreadMsgUtils.show(var5, var2);
         if (this.mInitSetMap.get(var3) != null && (Boolean)this.mInitSetMap.get(var3)) {
            return;
         }

         this.setMsgMargin(var3, 2.0F, 2.0F);
         this.mInitSetMap.put(var3, true);
      }
   }

   protected int sp2px(float var1) {
      return (int)(var1 * this.mContext.getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }

   class IndicatorPoint {
      public float left;
      public float right;
      final SegmentTabLayout this$0;

      IndicatorPoint(SegmentTabLayout var1) {
         this.this$0 = var1;
      }
   }

   class PointEvaluator implements TypeEvaluator<SegmentTabLayout.IndicatorPoint> {
      final SegmentTabLayout this$0;

      PointEvaluator(SegmentTabLayout var1) {
         this.this$0 = var1;
      }

      public SegmentTabLayout.IndicatorPoint evaluate(float var1, SegmentTabLayout.IndicatorPoint var2, SegmentTabLayout.IndicatorPoint var3) {
         float var6 = var2.left;
         float var7 = var3.left;
         float var8 = var2.left;
         float var4 = var2.right;
         float var5 = var3.right;
         float var9 = var2.right;
         var2 = this.this$0.new IndicatorPoint(this.this$0);
         var2.left = var6 + (var7 - var8) * var1;
         var2.right = var4 + var1 * (var5 - var9);
         return var2;
      }
   }
}

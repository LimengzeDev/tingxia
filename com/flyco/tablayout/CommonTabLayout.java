package com.flyco.tablayout;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.flyco.tablayout.listener.CustomTabEntity;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.flyco.tablayout.utils.FragmentChangeManager;
import com.flyco.tablayout.utils.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;

public class CommonTabLayout extends FrameLayout implements AnimatorUpdateListener {
   private static final int STYLE_BLOCK = 2;
   private static final int STYLE_NORMAL = 0;
   private static final int STYLE_TRIANGLE = 1;
   private static final int TEXT_BOLD_BOTH = 2;
   private static final int TEXT_BOLD_NONE = 0;
   private static final int TEXT_BOLD_WHEN_SELECT = 1;
   private Context mContext;
   private CommonTabLayout.IndicatorPoint mCurrentP;
   private int mCurrentTab;
   private int mDividerColor;
   private float mDividerPadding;
   private Paint mDividerPaint;
   private float mDividerWidth;
   private FragmentChangeManager mFragmentChangeManager;
   private int mHeight;
   private int mIconGravity;
   private float mIconHeight;
   private float mIconMargin;
   private boolean mIconVisible;
   private float mIconWidth;
   private long mIndicatorAnimDuration;
   private boolean mIndicatorAnimEnable;
   private boolean mIndicatorBounceEnable;
   private int mIndicatorColor;
   private float mIndicatorCornerRadius;
   private GradientDrawable mIndicatorDrawable;
   private int mIndicatorGravity;
   private float mIndicatorHeight;
   private float mIndicatorMarginBottom;
   private float mIndicatorMarginLeft;
   private float mIndicatorMarginRight;
   private float mIndicatorMarginTop;
   private Rect mIndicatorRect;
   private int mIndicatorStyle;
   private float mIndicatorWidth;
   private SparseArray<Boolean> mInitSetMap;
   private OvershootInterpolator mInterpolator;
   private boolean mIsFirstDraw;
   private CommonTabLayout.IndicatorPoint mLastP;
   private int mLastTab;
   private OnTabSelectListener mListener;
   private Paint mRectPaint;
   private int mTabCount;
   private ArrayList<CustomTabEntity> mTabEntitys = new ArrayList<>();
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
   private Paint mTrianglePaint;
   private Path mTrianglePath;
   private int mUnderlineColor;
   private int mUnderlineGravity;
   private float mUnderlineHeight;
   private ValueAnimator mValueAnimator;

   public CommonTabLayout(Context var1) {
      this(var1, null, 0);
   }

   public CommonTabLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CommonTabLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIndicatorRect = new Rect();
      this.mIndicatorDrawable = new GradientDrawable();
      this.mRectPaint = new Paint(1);
      this.mDividerPaint = new Paint(1);
      this.mTrianglePaint = new Paint(1);
      this.mTrianglePath = new Path();
      this.mIndicatorStyle = 0;
      this.mInterpolator = new OvershootInterpolator(1.5F);
      this.mIsFirstDraw = true;
      this.mTextPaint = new Paint(1);
      this.mInitSetMap = new SparseArray();
      this.mCurrentP = new CommonTabLayout.IndicatorPoint(this);
      this.mLastP = new CommonTabLayout.IndicatorPoint(this);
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

      ValueAnimator var6 = ValueAnimator.ofObject(new CommonTabLayout.PointEvaluator(this), new Object[]{this.mLastP, this.mCurrentP});
      this.mValueAnimator = var6;
      var6.addUpdateListener(this);
   }

   private void addTab(int var1, View var2) {
      ((TextView)var2.findViewById(R.id.tv_tab_title)).setText(this.mTabEntitys.get(var1).getTabTitle());
      ((ImageView)var2.findViewById(R.id.iv_tab_icon)).setImageResource(this.mTabEntitys.get(var1).getTabUnselectedIcon());
      var2.setOnClickListener(new OnClickListener(this) {
         final CommonTabLayout this$0;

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
      View var3 = this.mTabsContainer.getChildAt(this.mCurrentTab);
      float var2 = (float)var3.getLeft();
      float var1 = (float)var3.getRight();
      this.mIndicatorRect.left = (int)var2;
      this.mIndicatorRect.right = (int)var1;
      if (!(this.mIndicatorWidth < 0.0F)) {
         var2 = (float)var3.getLeft();
         var1 = ((float)var3.getWidth() - this.mIndicatorWidth) / 2.0F;
         this.mIndicatorRect.left = (int)(var2 + var1);
         Rect var6 = this.mIndicatorRect;
         var6.right = (int)((float)var6.left + this.mIndicatorWidth);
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
      TypedArray var8 = var1.obtainStyledAttributes(var2, R.styleable.CommonTabLayout);
      this.mIndicatorStyle = var8.getInt(R.styleable.CommonTabLayout_tl_indicator_style, 0);
      int var5 = R.styleable.CommonTabLayout_tl_indicator_color;
      String var7;
      if (this.mIndicatorStyle == 2) {
         var7 = "#4B6A87";
      } else {
         var7 = "#ffffff";
      }

      this.mIndicatorColor = var8.getColor(var5, Color.parseColor(var7));
      int var6 = R.styleable.CommonTabLayout_tl_indicator_height;
      var5 = this.mIndicatorStyle;
      float var3;
      if (var5 == 1) {
         var3 = 4.0F;
      } else {
         byte var14;
         if (var5 == 2) {
            var14 = -1;
         } else {
            var14 = 2;
         }

         var3 = (float)var14;
      }

      this.mIndicatorHeight = var8.getDimension(var6, (float)this.dp2px(var3));
      var5 = R.styleable.CommonTabLayout_tl_indicator_width;
      if (this.mIndicatorStyle == 1) {
         var3 = 10.0F;
      } else {
         var3 = -1.0F;
      }

      this.mIndicatorWidth = var8.getDimension(var5, (float)this.dp2px(var3));
      var5 = R.styleable.CommonTabLayout_tl_indicator_corner_radius;
      if (this.mIndicatorStyle == 2) {
         var3 = -1.0F;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorCornerRadius = var8.getDimension(var5, (float)this.dp2px(var3));
      this.mIndicatorMarginLeft = var8.getDimension(R.styleable.CommonTabLayout_tl_indicator_margin_left, (float)this.dp2px(0.0F));
      var6 = R.styleable.CommonTabLayout_tl_indicator_margin_top;
      var5 = this.mIndicatorStyle;
      float var4 = 7.0F;
      if (var5 == 2) {
         var3 = 7.0F;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorMarginTop = var8.getDimension(var6, (float)this.dp2px(var3));
      this.mIndicatorMarginRight = var8.getDimension(R.styleable.CommonTabLayout_tl_indicator_margin_right, (float)this.dp2px(0.0F));
      var5 = R.styleable.CommonTabLayout_tl_indicator_margin_bottom;
      if (this.mIndicatorStyle == 2) {
         var3 = var4;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorMarginBottom = var8.getDimension(var5, (float)this.dp2px(var3));
      this.mIndicatorAnimEnable = var8.getBoolean(R.styleable.CommonTabLayout_tl_indicator_anim_enable, true);
      this.mIndicatorBounceEnable = var8.getBoolean(R.styleable.CommonTabLayout_tl_indicator_bounce_enable, true);
      this.mIndicatorAnimDuration = (long)var8.getInt(R.styleable.CommonTabLayout_tl_indicator_anim_duration, -1);
      this.mIndicatorGravity = var8.getInt(R.styleable.CommonTabLayout_tl_indicator_gravity, 80);
      this.mUnderlineColor = var8.getColor(R.styleable.CommonTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
      this.mUnderlineHeight = var8.getDimension(R.styleable.CommonTabLayout_tl_underline_height, (float)this.dp2px(0.0F));
      this.mUnderlineGravity = var8.getInt(R.styleable.CommonTabLayout_tl_underline_gravity, 80);
      this.mDividerColor = var8.getColor(R.styleable.CommonTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
      this.mDividerWidth = var8.getDimension(R.styleable.CommonTabLayout_tl_divider_width, (float)this.dp2px(0.0F));
      this.mDividerPadding = var8.getDimension(R.styleable.CommonTabLayout_tl_divider_padding, (float)this.dp2px(12.0F));
      this.mTextsize = var8.getDimension(R.styleable.CommonTabLayout_tl_textsize, (float)this.sp2px(13.0F));
      this.mTextSelectColor = var8.getColor(R.styleable.CommonTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
      this.mTextUnselectColor = var8.getColor(R.styleable.CommonTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
      this.mTextBold = var8.getInt(R.styleable.CommonTabLayout_tl_textBold, 0);
      this.mTextAllCaps = var8.getBoolean(R.styleable.CommonTabLayout_tl_textAllCaps, false);
      this.mIconVisible = var8.getBoolean(R.styleable.CommonTabLayout_tl_iconVisible, true);
      this.mIconGravity = var8.getInt(R.styleable.CommonTabLayout_tl_iconGravity, 48);
      this.mIconWidth = var8.getDimension(R.styleable.CommonTabLayout_tl_iconWidth, (float)this.dp2px(0.0F));
      this.mIconHeight = var8.getDimension(R.styleable.CommonTabLayout_tl_iconHeight, (float)this.dp2px(0.0F));
      this.mIconMargin = var8.getDimension(R.styleable.CommonTabLayout_tl_iconMargin, (float)this.dp2px(2.5F));
      this.mTabSpaceEqual = var8.getBoolean(R.styleable.CommonTabLayout_tl_tab_space_equal, true);
      this.mTabWidth = var8.getDimension(R.styleable.CommonTabLayout_tl_tab_width, (float)this.dp2px(-1.0F));
      var6 = R.styleable.CommonTabLayout_tl_tab_padding;
      if (!this.mTabSpaceEqual && !(this.mTabWidth > 0.0F)) {
         var5 = this.dp2px(10.0F);
      } else {
         var5 = this.dp2px(0.0F);
      }

      this.mTabPadding = var8.getDimension(var6, (float)var5);
      var8.recycle();
   }

   private void updateTabSelection(int var1) {
      for (int var2 = 0; var2 < this.mTabCount; var2++) {
         View var6 = this.mTabsContainer.getChildAt(var2);
         boolean var4;
         if (var2 == var1) {
            var4 = true;
         } else {
            var4 = false;
         }

         TextView var5 = (TextView)var6.findViewById(R.id.tv_tab_title);
         int var3;
         if (var4) {
            var3 = this.mTextSelectColor;
         } else {
            var3 = this.mTextUnselectColor;
         }

         var5.setTextColor(var3);
         ImageView var7 = (ImageView)var6.findViewById(R.id.iv_tab_icon);
         CustomTabEntity var9 = this.mTabEntitys.get(var2);
         if (var4) {
            var3 = var9.getTabSelectedIcon();
         } else {
            var3 = var9.getTabUnselectedIcon();
         }

         var7.setImageResource(var3);
         if (this.mTextBold == 1) {
            var5.getPaint().setFakeBoldText(var4);
         }
      }
   }

   private void updateTabStyles() {
      for (int var2 = 0; var2 < this.mTabCount; var2++) {
         View var5 = this.mTabsContainer.getChildAt(var2);
         float var1 = this.mTabPadding;
         var5.setPadding((int)var1, 0, (int)var1, 0);
         TextView var6 = (TextView)var5.findViewById(R.id.tv_tab_title);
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

         ImageView var13 = (ImageView)var5.findViewById(R.id.iv_tab_icon);
         if (this.mIconVisible) {
            var13.setVisibility(0);
            CustomTabEntity var14 = this.mTabEntitys.get(var2);
            if (var2 == this.mCurrentTab) {
               var3 = var14.getTabSelectedIcon();
            } else {
               var3 = var14.getTabUnselectedIcon();
            }

            var13.setImageResource(var3);
            var1 = this.mIconWidth;
            int var4 = -2;
            if (var1 <= 0.0F) {
               var3 = -2;
            } else {
               var3 = (int)var1;
            }

            var1 = this.mIconHeight;
            if (!(var1 <= 0.0F)) {
               var4 = (int)var1;
            }

            LayoutParams var15 = new LayoutParams(var3, var4);
            var3 = this.mIconGravity;
            if (var3 == 3) {
               var15.rightMargin = (int)this.mIconMargin;
            } else if (var3 == 5) {
               var15.leftMargin = (int)this.mIconMargin;
            } else if (var3 == 80) {
               var15.topMargin = (int)this.mIconMargin;
            } else {
               var15.bottomMargin = (int)this.mIconMargin;
            }

            var13.setLayoutParams(var15);
         } else {
            var13.setVisibility(8);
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

   public int getIconGravity() {
      return this.mIconGravity;
   }

   public float getIconHeight() {
      return this.mIconHeight;
   }

   public float getIconMargin() {
      return this.mIconMargin;
   }

   public ImageView getIconView(int var1) {
      return (ImageView)this.mTabsContainer.getChildAt(var1).findViewById(R.id.iv_tab_icon);
   }

   public float getIconWidth() {
      return this.mIconWidth;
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

   public int getIndicatorStyle() {
      return this.mIndicatorStyle;
   }

   public float getIndicatorWidth() {
      return this.mIndicatorWidth;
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

   public int getUnderlineColor() {
      return this.mUnderlineColor;
   }

   public float getUnderlineHeight() {
      return this.mUnderlineHeight;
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

   public boolean isIconVisible() {
      return this.mIconVisible;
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
      this.mTabCount = this.mTabEntitys.size();

      for (int var1 = 0; var1 < this.mTabCount; var1++) {
         int var2 = this.mIconGravity;
         View var3;
         if (var2 == 3) {
            var3 = View.inflate(this.mContext, R.layout.layout_tab_left, null);
         } else if (var2 == 5) {
            var3 = View.inflate(this.mContext, R.layout.layout_tab_right, null);
         } else if (var2 == 80) {
            var3 = View.inflate(this.mContext, R.layout.layout_tab_bottom, null);
         } else {
            var3 = View.inflate(this.mContext, R.layout.layout_tab_top, null);
         }

         var3.setTag(var1);
         this.addTab(var1, var3);
      }

      this.updateTabStyles();
   }

   public void onAnimationUpdate(ValueAnimator var1) {
      View var4 = this.mTabsContainer.getChildAt(this.mCurrentTab);
      CommonTabLayout.IndicatorPoint var5 = (CommonTabLayout.IndicatorPoint)var1.getAnimatedValue();
      this.mIndicatorRect.left = (int)var5.left;
      this.mIndicatorRect.right = (int)var5.right;
      if (!(this.mIndicatorWidth < 0.0F)) {
         float var3 = var5.left;
         float var2 = ((float)var4.getWidth() - this.mIndicatorWidth) / 2.0F;
         this.mIndicatorRect.left = (int)(var3 + var2);
         Rect var6 = this.mIndicatorRect;
         var6.right = (int)((float)var6.left + this.mIndicatorWidth);
      }

      this.invalidate();
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (!this.isInEditMode() && this.mTabCount > 0) {
         int var5 = this.getHeight();
         int var6 = this.getPaddingLeft();
         float var2 = this.mDividerWidth;
         if (var2 > 0.0F) {
            this.mDividerPaint.setStrokeWidth(var2);
            this.mDividerPaint.setColor(this.mDividerColor);

            for (int var4 = 0; var4 < this.mTabCount - 1; var4++) {
               View var7 = this.mTabsContainer.getChildAt(var4);
               var1.drawLine(
                  (float)(var7.getRight() + var6),
                  this.mDividerPadding,
                  (float)(var7.getRight() + var6),
                  (float)var5 - this.mDividerPadding,
                  this.mDividerPaint
               );
            }
         }

         if (this.mUnderlineHeight > 0.0F) {
            this.mRectPaint.setColor(this.mUnderlineColor);
            if (this.mUnderlineGravity == 80) {
               float var3 = (float)var6;
               var2 = (float)var5;
               var1.drawRect(var3, var2 - this.mUnderlineHeight, (float)(this.mTabsContainer.getWidth() + var6), var2, this.mRectPaint);
            } else {
               var1.drawRect((float)var6, 0.0F, (float)(this.mTabsContainer.getWidth() + var6), this.mUnderlineHeight, this.mRectPaint);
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

         int var13 = this.mIndicatorStyle;
         if (var13 == 1) {
            if (this.mIndicatorHeight > 0.0F) {
               this.mTrianglePaint.setColor(this.mIndicatorColor);
               this.mTrianglePath.reset();
               Path var14 = this.mTrianglePath;
               float var11 = (float)(this.mIndicatorRect.left + var6);
               var2 = (float)var5;
               var14.moveTo(var11, var2);
               this.mTrianglePath.lineTo((float)(this.mIndicatorRect.left / 2 + var6 + this.mIndicatorRect.right / 2), var2 - this.mIndicatorHeight);
               this.mTrianglePath.lineTo((float)(var6 + this.mIndicatorRect.right), var2);
               this.mTrianglePath.close();
               var1.drawPath(this.mTrianglePath, this.mTrianglePaint);
            }
         } else if (var13 == 2) {
            if (this.mIndicatorHeight < 0.0F) {
               this.mIndicatorHeight = (float)var5 - this.mIndicatorMarginTop - this.mIndicatorMarginBottom;
            }

            var2 = this.mIndicatorHeight;
            if (var2 > 0.0F) {
               float var12 = this.mIndicatorCornerRadius;
               if (var12 < 0.0F || var12 > var2 / 2.0F) {
                  this.mIndicatorCornerRadius = var2 / 2.0F;
               }

               this.mIndicatorDrawable.setColor(this.mIndicatorColor);
               this.mIndicatorDrawable
                  .setBounds(
                     (int)this.mIndicatorMarginLeft + var6 + this.mIndicatorRect.left,
                     (int)this.mIndicatorMarginTop,
                     (int)((float)(var6 + this.mIndicatorRect.right) - this.mIndicatorMarginRight),
                     (int)(this.mIndicatorMarginTop + this.mIndicatorHeight)
                  );
               this.mIndicatorDrawable.setCornerRadius(this.mIndicatorCornerRadius);
               this.mIndicatorDrawable.draw(var1);
            }
         } else if (this.mIndicatorHeight > 0.0F) {
            this.mIndicatorDrawable.setColor(this.mIndicatorColor);
            if (this.mIndicatorGravity == 80) {
               this.mIndicatorDrawable
                  .setBounds(
                     (int)this.mIndicatorMarginLeft + var6 + this.mIndicatorRect.left,
                     var5 - (int)this.mIndicatorHeight - (int)this.mIndicatorMarginBottom,
                     var6 + this.mIndicatorRect.right - (int)this.mIndicatorMarginRight,
                     var5 - (int)this.mIndicatorMarginBottom
                  );
            } else {
               this.mIndicatorDrawable
                  .setBounds(
                     (int)this.mIndicatorMarginLeft + var6 + this.mIndicatorRect.left,
                     (int)this.mIndicatorMarginTop,
                     var6 + this.mIndicatorRect.right - (int)this.mIndicatorMarginRight,
                     (int)this.mIndicatorHeight + (int)this.mIndicatorMarginTop
                  );
            }

            this.mIndicatorDrawable.setCornerRadius(this.mIndicatorCornerRadius);
            this.mIndicatorDrawable.draw(var1);
         }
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

   public void setIconGravity(int var1) {
      this.mIconGravity = var1;
      this.notifyDataSetChanged();
   }

   public void setIconHeight(float var1) {
      this.mIconHeight = (float)this.dp2px(var1);
      this.updateTabStyles();
   }

   public void setIconMargin(float var1) {
      this.mIconMargin = (float)this.dp2px(var1);
      this.updateTabStyles();
   }

   public void setIconVisible(boolean var1) {
      this.mIconVisible = var1;
      this.updateTabStyles();
   }

   public void setIconWidth(float var1) {
      this.mIconWidth = (float)this.dp2px(var1);
      this.updateTabStyles();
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

   public void setIndicatorGravity(int var1) {
      this.mIndicatorGravity = var1;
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

   public void setIndicatorStyle(int var1) {
      this.mIndicatorStyle = var1;
      this.invalidate();
   }

   public void setIndicatorWidth(float var1) {
      this.mIndicatorWidth = (float)this.dp2px(var1);
      this.invalidate();
   }

   public void setMsgMargin(int var1, float var2, float var3) {
      int var9 = this.mTabCount;
      int var8 = var1;
      if (var1 >= var9) {
         var8 = var9 - 1;
      }

      View var12 = this.mTabsContainer.getChildAt(var8);
      MsgView var11 = (MsgView)var12.findViewById(R.id.rtv_msg_tip);
      if (var11 != null) {
         TextView var18 = (TextView)var12.findViewById(R.id.tv_tab_title);
         this.mTextPaint.setTextSize(this.mTextsize);
         this.mTextPaint.measureText(var18.getText().toString());
         float var7 = this.mTextPaint.descent() - this.mTextPaint.ascent();
         MarginLayoutParams var19 = (MarginLayoutParams)var11.getLayoutParams();
         float var5 = this.mIconHeight;
         boolean var10 = this.mIconVisible;
         float var6 = 0.0F;
         float var4 = var5;
         if (var10) {
            var4 = var5;
            if (var5 <= 0.0F) {
               var4 = (float)this.mContext.getResources().getDrawable(this.mTabEntitys.get(var8).getTabSelectedIcon()).getIntrinsicHeight();
            }

            var6 = this.mIconMargin;
         }

         var1 = this.mIconGravity;
         if (var1 != 48 && var1 != 80) {
            var19.leftMargin = this.dp2px(var2);
            var1 = this.mHeight;
            if (var1 > 0) {
               var1 = (int)((float)var1 - Math.max(var7, var4)) / 2 - this.dp2px(var3);
            } else {
               var1 = this.dp2px(var3);
            }

            var19.topMargin = var1;
         } else {
            var19.leftMargin = this.dp2px(var2);
            var1 = this.mHeight;
            if (var1 > 0) {
               var1 = (int)((float)var1 - var7 - var4 - var6) / 2 - this.dp2px(var3);
            } else {
               var1 = this.dp2px(var3);
            }

            var19.topMargin = var1;
         }

         var11.setLayoutParams(var19);
      }
   }

   public void setOnTabSelectListener(OnTabSelectListener var1) {
      this.mListener = var1;
   }

   public void setTabData(ArrayList<CustomTabEntity> var1) {
      if (var1 != null && var1.size() != 0) {
         this.mTabEntitys.clear();
         this.mTabEntitys.addAll(var1);
         this.notifyDataSetChanged();
      } else {
         throw new IllegalStateException("TabEntitys can not be NULL or EMPTY !");
      }
   }

   public void setTabData(ArrayList<CustomTabEntity> var1, FragmentActivity var2, int var3, ArrayList<Fragment> var4) {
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

   public void setUnderlineColor(int var1) {
      this.mUnderlineColor = var1;
      this.invalidate();
   }

   public void setUnderlineGravity(int var1) {
      this.mUnderlineGravity = var1;
      this.invalidate();
   }

   public void setUnderlineHeight(float var1) {
      this.mUnderlineHeight = (float)this.dp2px(var1);
      this.invalidate();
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
      int var5 = this.mTabCount;
      int var4 = var1;
      if (var1 >= var5) {
         var4 = var5 - 1;
      }

      MsgView var6 = (MsgView)this.mTabsContainer.getChildAt(var4).findViewById(R.id.rtv_msg_tip);
      if (var6 != null) {
         UnreadMsgUtils.show(var6, var2);
         if (this.mInitSetMap.get(var4) != null && (Boolean)this.mInitSetMap.get(var4)) {
            return;
         }

         if (!this.mIconVisible) {
            this.setMsgMargin(var4, 2.0F, 2.0F);
         } else {
            var1 = this.mIconGravity;
            float var3;
            if (var1 != 3 && var1 != 5) {
               var3 = 0.0F;
            } else {
               var3 = 4.0F;
            }

            this.setMsgMargin(var4, 0.0F, var3);
         }

         this.mInitSetMap.put(var4, true);
      }
   }

   protected int sp2px(float var1) {
      return (int)(var1 * this.mContext.getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }

   class IndicatorPoint {
      public float left;
      public float right;
      final CommonTabLayout this$0;

      IndicatorPoint(CommonTabLayout var1) {
         this.this$0 = var1;
      }
   }

   class PointEvaluator implements TypeEvaluator<CommonTabLayout.IndicatorPoint> {
      final CommonTabLayout this$0;

      PointEvaluator(CommonTabLayout var1) {
         this.this$0 = var1;
      }

      public CommonTabLayout.IndicatorPoint evaluate(float var1, CommonTabLayout.IndicatorPoint var2, CommonTabLayout.IndicatorPoint var3) {
         float var9 = var2.left;
         float var5 = var3.left;
         float var7 = var2.left;
         float var8 = var2.right;
         float var6 = var3.right;
         float var4 = var2.right;
         var2 = this.this$0.new IndicatorPoint(this.this$0);
         var2.left = var9 + (var5 - var7) * var1;
         var2.right = var8 + var1 * (var6 - var4);
         return var2;
      }
   }
}

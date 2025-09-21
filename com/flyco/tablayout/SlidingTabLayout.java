package com.flyco.tablayout;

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
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.LinearLayout.LayoutParams;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.flyco.tablayout.utils.UnreadMsgUtils;
import com.flyco.tablayout.widget.MsgView;
import java.util.ArrayList;
import java.util.Collections;

public class SlidingTabLayout extends HorizontalScrollView implements ViewPager.OnPageChangeListener {
   private static final int STYLE_BLOCK = 2;
   private static final int STYLE_NORMAL = 0;
   private static final int STYLE_TRIANGLE = 1;
   private static final int TEXT_BOLD_BOTH = 2;
   private static final int TEXT_BOLD_NONE = 0;
   private static final int TEXT_BOLD_WHEN_SELECT = 1;
   private Context mContext;
   private float mCurrentPositionOffset;
   private int mCurrentTab;
   private int mDividerColor;
   private float mDividerPadding;
   private Paint mDividerPaint;
   private float mDividerWidth;
   private int mHeight;
   private int mIndicatorColor;
   private float mIndicatorCornerRadius;
   private GradientDrawable mIndicatorDrawable;
   private int mIndicatorGravity;
   private float mIndicatorHeight;
   private float mIndicatorMarginBottom;
   private float mIndicatorMarginLeft;
   private float mIndicatorMarginRight;
   private float mIndicatorMarginTop;
   private Rect mIndicatorRect = new Rect();
   private int mIndicatorStyle;
   private float mIndicatorWidth;
   private boolean mIndicatorWidthEqualTitle;
   private SparseArray<Boolean> mInitSetMap;
   private int mLastScrollX;
   private OnTabSelectListener mListener;
   private Paint mRectPaint;
   private boolean mSnapOnTabClick;
   private int mTabCount;
   private float mTabPadding;
   private Rect mTabRect = new Rect();
   private boolean mTabSpaceEqual;
   private float mTabWidth;
   private LinearLayout mTabsContainer;
   private boolean mTextAllCaps;
   private int mTextBold;
   private Paint mTextPaint;
   private int mTextSelectColor;
   private int mTextUnselectColor;
   private float mTextsize;
   private ArrayList<String> mTitles;
   private Paint mTrianglePaint;
   private Path mTrianglePath;
   private int mUnderlineColor;
   private int mUnderlineGravity;
   private float mUnderlineHeight;
   private ViewPager mViewPager;
   private float margin;

   public SlidingTabLayout(Context var1) {
      this(var1, null, 0);
   }

   public SlidingTabLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SlidingTabLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mIndicatorDrawable = new GradientDrawable();
      this.mRectPaint = new Paint(1);
      this.mDividerPaint = new Paint(1);
      this.mTrianglePaint = new Paint(1);
      this.mTrianglePath = new Path();
      this.mIndicatorStyle = 0;
      this.mTextPaint = new Paint(1);
      this.mInitSetMap = new SparseArray();
      this.setFillViewport(true);
      this.setWillNotDraw(false);
      this.setClipChildren(false);
      this.setClipToPadding(false);
      this.mContext = var1;
      LinearLayout var4 = new LinearLayout(var1);
      this.mTabsContainer = var4;
      this.addView(var4);
      this.obtainAttributes(var1, var2);
      String var6 = var2.getAttributeValue("http://schemas.android.com/apk/res/android", "layout_height");
      if (!var6.equals("-1") && !var6.equals("-2")) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, new int[]{16842997});
         this.mHeight = var5.getDimensionPixelSize(0, -2);
         var5.recycle();
      }
   }

   private void addTab(int var1, String var2, View var3) {
      TextView var4 = (TextView)var3.findViewById(R.id.tv_tab_title);
      if (var4 != null && var2 != null) {
         var4.setText(var2);
      }

      var3.setOnClickListener(new OnClickListener(this) {
         final SlidingTabLayout this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            int var2 = this.this$0.mTabsContainer.indexOfChild(var1);
            if (var2 != -1) {
               if (this.this$0.mViewPager.getCurrentItem() != var2) {
                  if (this.this$0.mSnapOnTabClick) {
                     this.this$0.mViewPager.setCurrentItem(var2, false);
                  } else {
                     this.this$0.mViewPager.setCurrentItem(var2);
                  }

                  if (this.this$0.mListener != null) {
                     this.this$0.mListener.onTabSelect(var2);
                  }
               } else if (this.this$0.mListener != null) {
                  this.this$0.mListener.onTabReselect(var2);
               }
            }
         }
      });
      LayoutParams var5;
      if (this.mTabSpaceEqual) {
         var5 = new LayoutParams(0, -1, 1.0F);
      } else {
         var5 = new LayoutParams(-2, -1);
      }

      if (this.mTabWidth > 0.0F) {
         var5 = new LayoutParams((int)this.mTabWidth, -1);
      }

      this.mTabsContainer.addView(var3, var1, var5);
   }

   private void calcIndicatorRect() {
      View var9 = this.mTabsContainer.getChildAt(this.mCurrentTab);
      float var3 = (float)var9.getLeft();
      float var4 = (float)var9.getRight();
      if (this.mIndicatorStyle == 0 && this.mIndicatorWidthEqualTitle) {
         TextView var10 = (TextView)var9.findViewById(R.id.tv_tab_title);
         this.mTextPaint.setTextSize(this.mTextsize);
         this.margin = (var4 - var3 - this.mTextPaint.measureText(var10.getText().toString())) / 2.0F;
      }

      int var7 = this.mCurrentTab;
      float var2 = var3;
      float var1 = var4;
      if (var7 < this.mTabCount - 1) {
         View var21 = this.mTabsContainer.getChildAt(var7 + 1);
         float var6 = (float)var21.getLeft();
         float var5 = (float)var21.getRight();
         var1 = this.mCurrentPositionOffset;
         var3 += (var6 - var3) * var1;
         var4 += var1 * (var5 - var4);
         var2 = var3;
         var1 = var4;
         if (this.mIndicatorStyle == 0) {
            var2 = var3;
            var1 = var4;
            if (this.mIndicatorWidthEqualTitle) {
               TextView var22 = (TextView)var21.findViewById(R.id.tv_tab_title);
               this.mTextPaint.setTextSize(this.mTextsize);
               var2 = (var5 - var6 - this.mTextPaint.measureText(var22.getText().toString())) / 2.0F;
               var1 = this.margin;
               this.margin = var1 + this.mCurrentPositionOffset * (var2 - var1);
               var1 = var4;
               var2 = var3;
            }
         }
      }

      Rect var23 = this.mIndicatorRect;
      var7 = (int)var2;
      var23.left = var7;
      var23 = this.mIndicatorRect;
      int var8 = (int)var1;
      var23.right = var8;
      if (this.mIndicatorStyle == 0 && this.mIndicatorWidthEqualTitle) {
         this.mIndicatorRect.left = (int)(var2 + this.margin - 1.0F);
         this.mIndicatorRect.right = (int)(var1 - this.margin - 1.0F);
      }

      this.mTabRect.left = var7;
      this.mTabRect.right = var8;
      if (!(this.mIndicatorWidth < 0.0F)) {
         var2 = (float)var9.getLeft() + ((float)var9.getWidth() - this.mIndicatorWidth) / 2.0F;
         var7 = this.mCurrentTab;
         var1 = var2;
         if (var7 < this.mTabCount - 1) {
            View var25 = this.mTabsContainer.getChildAt(var7 + 1);
            var1 = var2 + this.mCurrentPositionOffset * (float)(var9.getWidth() / 2 + var25.getWidth() / 2);
         }

         this.mIndicatorRect.left = (int)var1;
         Rect var20 = this.mIndicatorRect;
         var20.right = (int)((float)var20.left + this.mIndicatorWidth);
      }
   }

   private void obtainAttributes(Context var1, AttributeSet var2) {
      TypedArray var8 = var1.obtainStyledAttributes(var2, R.styleable.SlidingTabLayout);
      this.mIndicatorStyle = var8.getInt(R.styleable.SlidingTabLayout_tl_indicator_style, 0);
      int var5 = R.styleable.SlidingTabLayout_tl_indicator_color;
      String var7;
      if (this.mIndicatorStyle == 2) {
         var7 = "#4B6A87";
      } else {
         var7 = "#ffffff";
      }

      this.mIndicatorColor = var8.getColor(var5, Color.parseColor(var7));
      int var6 = R.styleable.SlidingTabLayout_tl_indicator_height;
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
      var5 = R.styleable.SlidingTabLayout_tl_indicator_width;
      if (this.mIndicatorStyle == 1) {
         var3 = 10.0F;
      } else {
         var3 = -1.0F;
      }

      this.mIndicatorWidth = var8.getDimension(var5, (float)this.dp2px(var3));
      var5 = R.styleable.SlidingTabLayout_tl_indicator_corner_radius;
      if (this.mIndicatorStyle == 2) {
         var3 = -1.0F;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorCornerRadius = var8.getDimension(var5, (float)this.dp2px(var3));
      this.mIndicatorMarginLeft = var8.getDimension(R.styleable.SlidingTabLayout_tl_indicator_margin_left, (float)this.dp2px(0.0F));
      var6 = R.styleable.SlidingTabLayout_tl_indicator_margin_top;
      var5 = this.mIndicatorStyle;
      float var4 = 7.0F;
      if (var5 == 2) {
         var3 = 7.0F;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorMarginTop = var8.getDimension(var6, (float)this.dp2px(var3));
      this.mIndicatorMarginRight = var8.getDimension(R.styleable.SlidingTabLayout_tl_indicator_margin_right, (float)this.dp2px(0.0F));
      var5 = R.styleable.SlidingTabLayout_tl_indicator_margin_bottom;
      if (this.mIndicatorStyle == 2) {
         var3 = var4;
      } else {
         var3 = 0.0F;
      }

      this.mIndicatorMarginBottom = var8.getDimension(var5, (float)this.dp2px(var3));
      this.mIndicatorGravity = var8.getInt(R.styleable.SlidingTabLayout_tl_indicator_gravity, 80);
      this.mIndicatorWidthEqualTitle = var8.getBoolean(R.styleable.SlidingTabLayout_tl_indicator_width_equal_title, false);
      this.mUnderlineColor = var8.getColor(R.styleable.SlidingTabLayout_tl_underline_color, Color.parseColor("#ffffff"));
      this.mUnderlineHeight = var8.getDimension(R.styleable.SlidingTabLayout_tl_underline_height, (float)this.dp2px(0.0F));
      this.mUnderlineGravity = var8.getInt(R.styleable.SlidingTabLayout_tl_underline_gravity, 80);
      this.mDividerColor = var8.getColor(R.styleable.SlidingTabLayout_tl_divider_color, Color.parseColor("#ffffff"));
      this.mDividerWidth = var8.getDimension(R.styleable.SlidingTabLayout_tl_divider_width, (float)this.dp2px(0.0F));
      this.mDividerPadding = var8.getDimension(R.styleable.SlidingTabLayout_tl_divider_padding, (float)this.dp2px(12.0F));
      this.mTextsize = var8.getDimension(R.styleable.SlidingTabLayout_tl_textsize, (float)this.sp2px(14.0F));
      this.mTextSelectColor = var8.getColor(R.styleable.SlidingTabLayout_tl_textSelectColor, Color.parseColor("#ffffff"));
      this.mTextUnselectColor = var8.getColor(R.styleable.SlidingTabLayout_tl_textUnselectColor, Color.parseColor("#AAffffff"));
      this.mTextBold = var8.getInt(R.styleable.SlidingTabLayout_tl_textBold, 0);
      this.mTextAllCaps = var8.getBoolean(R.styleable.SlidingTabLayout_tl_textAllCaps, false);
      this.mTabSpaceEqual = var8.getBoolean(R.styleable.SlidingTabLayout_tl_tab_space_equal, false);
      this.mTabWidth = var8.getDimension(R.styleable.SlidingTabLayout_tl_tab_width, (float)this.dp2px(-1.0F));
      var6 = R.styleable.SlidingTabLayout_tl_tab_padding;
      if (!this.mTabSpaceEqual && !(this.mTabWidth > 0.0F)) {
         var5 = this.dp2px(20.0F);
      } else {
         var5 = this.dp2px(0.0F);
      }

      this.mTabPadding = var8.getDimension(var6, (float)var5);
      var8.recycle();
   }

   private void scrollToCurrentTab() {
      if (this.mTabCount > 0) {
         int var1;
         label18: {
            int var3 = (int)(this.mCurrentPositionOffset * (float)this.mTabsContainer.getChildAt(this.mCurrentTab).getWidth());
            int var2 = this.mTabsContainer.getChildAt(this.mCurrentTab).getLeft() + var3;
            if (this.mCurrentTab <= 0) {
               var1 = var2;
               if (var3 <= 0) {
                  break label18;
               }
            }

            var3 = this.getWidth() / 2;
            var1 = this.getPaddingLeft();
            this.calcIndicatorRect();
            var1 = var2 - (var3 - var1) + (this.mTabRect.right - this.mTabRect.left) / 2;
         }

         if (var1 != this.mLastScrollX) {
            this.mLastScrollX = var1;
            this.scrollTo(var1, 0);
         }
      }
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
         if (var6 != null) {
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
   }

   private void updateTabStyles() {
      for (int var2 = 0; var2 < this.mTabCount; var2++) {
         TextView var4 = (TextView)this.mTabsContainer.getChildAt(var2).findViewById(R.id.tv_tab_title);
         if (var4 != null) {
            int var3;
            if (var2 == this.mCurrentTab) {
               var3 = this.mTextSelectColor;
            } else {
               var3 = this.mTextUnselectColor;
            }

            var4.setTextColor(var3);
            var4.setTextSize(0, this.mTextsize);
            float var1 = this.mTabPadding;
            var4.setPadding((int)var1, 0, (int)var1, 0);
            if (this.mTextAllCaps) {
               var4.setText(var4.getText().toString().toUpperCase());
            }

            var3 = this.mTextBold;
            if (var3 == 2) {
               var4.getPaint().setFakeBoldText(true);
            } else if (var3 == 0) {
               var4.getPaint().setFakeBoldText(false);
            }
         }
      }
   }

   public void addNewTab(String var1) {
      View var3 = View.inflate(this.mContext, R.layout.layout_tab, null);
      ArrayList var4 = this.mTitles;
      if (var4 != null) {
         var4.add(var1);
      }

      ArrayList var5 = this.mTitles;
      CharSequence var6;
      if (var5 == null) {
         var6 = this.mViewPager.getAdapter().getPageTitle(this.mTabCount);
      } else {
         var6 = (CharSequence)var5.get(this.mTabCount);
      }

      this.addTab(this.mTabCount, var6.toString(), var3);
      ArrayList var7 = this.mTitles;
      int var2;
      if (var7 == null) {
         var2 = this.mViewPager.getAdapter().getCount();
      } else {
         var2 = var7.size();
      }

      this.mTabCount = var2;
      this.updateTabStyles();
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

   public boolean isTabSpaceEqual() {
      return this.mTabSpaceEqual;
   }

   public boolean isTextAllCaps() {
      return this.mTextAllCaps;
   }

   public void notifyDataSetChanged() {
      this.mTabsContainer.removeAllViews();
      ArrayList var2 = this.mTitles;
      int var1;
      if (var2 == null) {
         var1 = this.mViewPager.getAdapter().getCount();
      } else {
         var1 = var2.size();
      }

      this.mTabCount = var1;

      for (int var4 = 0; var4 < this.mTabCount; var4++) {
         View var3 = View.inflate(this.mContext, R.layout.layout_tab, null);
         var2 = this.mTitles;
         CharSequence var6;
         if (var2 == null) {
            var6 = this.mViewPager.getAdapter().getPageTitle(var4);
         } else {
            var6 = (CharSequence)var2.get(var4);
         }

         this.addTab(var4, var6.toString(), var3);
      }

      this.updateTabStyles();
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
               var2 = (float)var6;
               float var3 = (float)var5;
               var1.drawRect(var2, var3 - this.mUnderlineHeight, (float)(this.mTabsContainer.getWidth() + var6), var3, this.mRectPaint);
            } else {
               var1.drawRect((float)var6, 0.0F, (float)(this.mTabsContainer.getWidth() + var6), this.mUnderlineHeight, this.mRectPaint);
            }
         }

         this.calcIndicatorRect();
         int var13 = this.mIndicatorStyle;
         if (var13 == 1) {
            if (this.mIndicatorHeight > 0.0F) {
               this.mTrianglePaint.setColor(this.mIndicatorColor);
               this.mTrianglePath.reset();
               Path var14 = this.mTrianglePath;
               var2 = (float)(this.mIndicatorRect.left + var6);
               float var11 = (float)var5;
               var14.moveTo(var2, var11);
               this.mTrianglePath.lineTo((float)(this.mIndicatorRect.left / 2 + var6 + this.mIndicatorRect.right / 2), var11 - this.mIndicatorHeight);
               this.mTrianglePath.lineTo((float)(var6 + this.mIndicatorRect.right), var11);
               this.mTrianglePath.close();
               var1.drawPath(this.mTrianglePath, this.mTrianglePaint);
            }
         } else if (var13 == 2) {
            if (this.mIndicatorHeight < 0.0F) {
               this.mIndicatorHeight = (float)var5 - this.mIndicatorMarginTop - this.mIndicatorMarginBottom;
            }

            float var12 = this.mIndicatorHeight;
            if (var12 > 0.0F) {
               var2 = this.mIndicatorCornerRadius;
               if (var2 < 0.0F || var2 > var12 / 2.0F) {
                  this.mIndicatorCornerRadius = var12 / 2.0F;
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

   @Override
   public void onPageScrollStateChanged(int var1) {
   }

   @Override
   public void onPageScrolled(int var1, float var2, int var3) {
      this.mCurrentTab = var1;
      this.mCurrentPositionOffset = var2;
      this.scrollToCurrentTab();
      this.invalidate();
   }

   @Override
   public void onPageSelected(int var1) {
      this.updateTabSelection(var1);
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
               this.scrollToCurrentTab();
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
      this.mCurrentTab = var1;
      this.mViewPager.setCurrentItem(var1);
   }

   public void setCurrentTab(int var1, boolean var2) {
      this.mCurrentTab = var1;
      this.mViewPager.setCurrentItem(var1, var2);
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

   public void setIndicatorWidthEqualTitle(boolean var1) {
      this.mIndicatorWidthEqualTitle = var1;
      this.invalidate();
   }

   public void setMsgMargin(int var1, float var2, float var3) {
      int var9 = this.mTabCount;
      int var8 = var1;
      if (var1 >= var9) {
         var8 = var9 - 1;
      }

      View var11 = this.mTabsContainer.getChildAt(var8);
      MsgView var10 = (MsgView)var11.findViewById(R.id.rtv_msg_tip);
      if (var10 != null) {
         TextView var15 = (TextView)var11.findViewById(R.id.tv_tab_title);
         this.mTextPaint.setTextSize(this.mTextsize);
         float var4 = this.mTextPaint.measureText(var15.getText().toString());
         float var7 = this.mTextPaint.descent();
         float var6 = this.mTextPaint.ascent();
         MarginLayoutParams var16 = (MarginLayoutParams)var10.getLayoutParams();
         float var5 = this.mTabWidth;
         if (var5 >= 0.0F) {
            var5 /= 2.0F;
            var4 /= 2.0F;
         } else {
            var5 = this.mTabPadding;
         }

         var16.leftMargin = (int)(var5 + var4 + (float)this.dp2px(var2));
         var1 = this.mHeight;
         if (var1 > 0) {
            var1 = (int)((float)var1 - (var7 - var6)) / 2 - this.dp2px(var3);
         } else {
            var1 = 0;
         }

         var16.topMargin = var1;
         var10.setLayoutParams(var16);
      }
   }

   public void setOnTabSelectListener(OnTabSelectListener var1) {
      this.mListener = var1;
   }

   public void setSnapOnTabClick(boolean var1) {
      this.mSnapOnTabClick = var1;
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

   public void setViewPager(ViewPager var1) {
      if (var1 != null && var1.getAdapter() != null) {
         this.mViewPager = var1;
         var1.removeOnPageChangeListener(this);
         this.mViewPager.addOnPageChangeListener(this);
         this.notifyDataSetChanged();
      } else {
         throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
      }
   }

   public void setViewPager(ViewPager var1, String[] var2) {
      if (var1 == null || var1.getAdapter() == null) {
         throw new IllegalStateException("ViewPager or ViewPager adapter can not be NULL !");
      } else if (var2 != null && var2.length != 0) {
         if (var2.length == var1.getAdapter().getCount()) {
            this.mViewPager = var1;
            ArrayList var3 = new ArrayList();
            this.mTitles = var3;
            Collections.addAll(var3, var2);
            this.mViewPager.removeOnPageChangeListener(this);
            this.mViewPager.addOnPageChangeListener(this);
            this.notifyDataSetChanged();
         } else {
            throw new IllegalStateException("Titles length must be the same as the page count !");
         }
      } else {
         throw new IllegalStateException("Titles can not be EMPTY !");
      }
   }

   public void setViewPager(ViewPager var1, String[] var2, FragmentActivity var3, ArrayList<Fragment> var4) {
      if (var1 != null) {
         if (var2 != null && var2.length != 0) {
            this.mViewPager = var1;
            var1.setAdapter(new SlidingTabLayout.InnerPagerAdapter(this, var3.getSupportFragmentManager(), var4, var2));
            this.mViewPager.removeOnPageChangeListener(this);
            this.mViewPager.addOnPageChangeListener(this);
            this.notifyDataSetChanged();
         } else {
            throw new IllegalStateException("Titles can not be EMPTY !");
         }
      } else {
         throw new IllegalStateException("ViewPager can not be NULL !");
      }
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

         this.setMsgMargin(var3, 4.0F, 2.0F);
         this.mInitSetMap.put(var3, true);
      }
   }

   protected int sp2px(float var1) {
      return (int)(var1 * this.mContext.getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }

   class InnerPagerAdapter extends FragmentPagerAdapter {
      private ArrayList<Fragment> fragments;
      final SlidingTabLayout this$0;
      private String[] titles;

      public InnerPagerAdapter(FragmentManager var1, ArrayList<Fragment> var2, String[] var3, String[] var4) {
         super(var2);
         this.this$0 = var1;
         this.fragments = new ArrayList<>();
         this.fragments = var3;
         this.titles = var4;
      }

      @Override
      public void destroyItem(ViewGroup var1, int var2, Object var3) {
      }

      @Override
      public int getCount() {
         return this.fragments.size();
      }

      @Override
      public Fragment getItem(int var1) {
         return this.fragments.get(var1);
      }

      @Override
      public int getItemPosition(Object var1) {
         return -2;
      }

      @Override
      public CharSequence getPageTitle(int var1) {
         return this.titles[var1];
      }
   }
}

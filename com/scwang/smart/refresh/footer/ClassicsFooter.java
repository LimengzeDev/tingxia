package com.scwang.smart.refresh.footer;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.scwang.smart.drawable.ProgressDrawable;
import com.scwang.smart.refresh.classics.ArrowDrawable;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.footer.classics.R;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.util.SmartUtil;

public class ClassicsFooter extends ClassicsAbstract<ClassicsFooter> implements RefreshFooter {
   public static String REFRESH_FOOTER_FAILED;
   public static String REFRESH_FOOTER_FINISH;
   public static String REFRESH_FOOTER_LOADING;
   public static String REFRESH_FOOTER_NOTHING;
   public static String REFRESH_FOOTER_PULLING;
   public static String REFRESH_FOOTER_REFRESHING;
   public static String REFRESH_FOOTER_RELEASE;
   protected boolean mNoMoreData = false;
   protected String mTextFailed;
   protected String mTextFinish;
   protected String mTextLoading;
   protected String mTextNothing;
   protected String mTextPulling;
   protected String mTextRefreshing;
   protected String mTextRelease;

   public ClassicsFooter(Context var1) {
      this(var1, null);
   }

   public ClassicsFooter(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
      View.inflate(var1, R.layout.srl_classics_footer, this);
      ImageView var3 = (ImageView)this.findViewById(R.id.srl_classics_arrow);
      this.mArrowView = var3;
      ImageView var4 = (ImageView)this.findViewById(R.id.srl_classics_progress);
      this.mProgressView = var4;
      this.mTitleText = (TextView)this.findViewById(R.id.srl_classics_title);
      TypedArray var8 = var1.obtainStyledAttributes(var2, R.styleable.ClassicsFooter);
      LayoutParams var6 = (LayoutParams)var3.getLayoutParams();
      LayoutParams var5 = (LayoutParams)var4.getLayoutParams();
      var5.rightMargin = var8.getDimensionPixelSize(R.styleable.ClassicsFooter_srlDrawableMarginRight, SmartUtil.dp2px(20.0F));
      var6.rightMargin = var5.rightMargin;
      var6.width = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, var6.width);
      var6.height = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableArrowSize, var6.height);
      var5.width = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, var5.width);
      var5.height = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableProgressSize, var5.height);
      var6.width = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, var6.width);
      var6.height = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, var6.height);
      var5.width = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, var5.width);
      var5.height = var8.getLayoutDimension(R.styleable.ClassicsFooter_srlDrawableSize, var5.height);
      this.mFinishDuration = var8.getInt(R.styleable.ClassicsFooter_srlFinishDuration, this.mFinishDuration);
      this.mSpinnerStyle = SpinnerStyle.values[var8.getInt(R.styleable.ClassicsFooter_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal)];
      if (var8.hasValue(R.styleable.ClassicsFooter_srlDrawableArrow)) {
         this.mArrowView.setImageDrawable(var8.getDrawable(R.styleable.ClassicsFooter_srlDrawableArrow));
      } else if (this.mArrowView.getDrawable() == null) {
         this.mArrowDrawable = new ArrowDrawable();
         this.mArrowDrawable.setColor(-10066330);
         this.mArrowView.setImageDrawable(this.mArrowDrawable);
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlDrawableProgress)) {
         this.mProgressView.setImageDrawable(var8.getDrawable(R.styleable.ClassicsFooter_srlDrawableProgress));
      } else if (this.mProgressView.getDrawable() == null) {
         this.mProgressDrawable = new ProgressDrawable();
         this.mProgressDrawable.setColor(-10066330);
         this.mProgressView.setImageDrawable(this.mProgressDrawable);
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextSizeTitle)) {
         this.mTitleText.setTextSize(0, (float)var8.getDimensionPixelSize(R.styleable.ClassicsFooter_srlTextSizeTitle, SmartUtil.dp2px(16.0F)));
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlPrimaryColor)) {
         super.setPrimaryColor(var8.getColor(R.styleable.ClassicsFooter_srlPrimaryColor, 0));
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlAccentColor)) {
         super.setAccentColor(var8.getColor(R.styleable.ClassicsFooter_srlAccentColor, 0));
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextPulling)) {
         this.mTextPulling = var8.getString(R.styleable.ClassicsFooter_srlTextPulling);
      } else {
         String var10 = REFRESH_FOOTER_PULLING;
         if (var10 != null) {
            this.mTextPulling = var10;
         } else {
            this.mTextPulling = var1.getString(R.string.srl_footer_pulling);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextRelease)) {
         this.mTextRelease = var8.getString(R.styleable.ClassicsFooter_srlTextRelease);
      } else {
         String var11 = REFRESH_FOOTER_RELEASE;
         if (var11 != null) {
            this.mTextRelease = var11;
         } else {
            this.mTextRelease = var1.getString(R.string.srl_footer_release);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextLoading)) {
         this.mTextLoading = var8.getString(R.styleable.ClassicsFooter_srlTextLoading);
      } else {
         String var12 = REFRESH_FOOTER_LOADING;
         if (var12 != null) {
            this.mTextLoading = var12;
         } else {
            this.mTextLoading = var1.getString(R.string.srl_footer_loading);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextRefreshing)) {
         this.mTextRefreshing = var8.getString(R.styleable.ClassicsFooter_srlTextRefreshing);
      } else {
         String var13 = REFRESH_FOOTER_REFRESHING;
         if (var13 != null) {
            this.mTextRefreshing = var13;
         } else {
            this.mTextRefreshing = var1.getString(R.string.srl_footer_refreshing);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextFinish)) {
         this.mTextFinish = var8.getString(R.styleable.ClassicsFooter_srlTextFinish);
      } else {
         String var14 = REFRESH_FOOTER_FINISH;
         if (var14 != null) {
            this.mTextFinish = var14;
         } else {
            this.mTextFinish = var1.getString(R.string.srl_footer_finish);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextFailed)) {
         this.mTextFailed = var8.getString(R.styleable.ClassicsFooter_srlTextFailed);
      } else {
         String var15 = REFRESH_FOOTER_FAILED;
         if (var15 != null) {
            this.mTextFailed = var15;
         } else {
            this.mTextFailed = var1.getString(R.string.srl_footer_failed);
         }
      }

      if (var8.hasValue(R.styleable.ClassicsFooter_srlTextNothing)) {
         this.mTextNothing = var8.getString(R.styleable.ClassicsFooter_srlTextNothing);
      } else {
         String var16 = REFRESH_FOOTER_NOTHING;
         if (var16 != null) {
            this.mTextNothing = var16;
         } else {
            this.mTextNothing = var1.getString(R.string.srl_footer_nothing);
         }
      }

      var8.recycle();
      var4.animate().setInterpolator(null);
      TextView var9 = this.mTitleText;
      String var7;
      if (this.isInEditMode()) {
         var7 = this.mTextLoading;
      } else {
         var7 = this.mTextPulling;
      }

      var9.setText(var7);
      if (this.isInEditMode()) {
         var3.setVisibility(8);
      } else {
         var4.setVisibility(8);
      }
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      super.onFinish(var1, var2);
      if (!this.mNoMoreData) {
         TextView var3 = this.mTitleText;
         String var4;
         if (var2) {
            var4 = this.mTextFinish;
         } else {
            var4 = this.mTextFailed;
         }

         var3.setText(var4);
         return this.mFinishDuration;
      } else {
         return 0;
      }
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
      ImageView var4 = this.mArrowView;
      if (!this.mNoMoreData) {
         switch (<unrepresentable>.$SwitchMap$com$scwang$smart$refresh$layout$constant$RefreshState[var3.ordinal()]) {
            case 1:
               var4.setVisibility(0);
            case 2:
               this.mTitleText.setText(this.mTextPulling);
               var4.animate().rotation(180.0F);
               break;
            case 3:
            case 4:
               var4.setVisibility(8);
               this.mTitleText.setText(this.mTextLoading);
               break;
            case 5:
               this.mTitleText.setText(this.mTextRelease);
               var4.animate().rotation(0.0F);
               break;
            case 6:
               this.mTitleText.setText(this.mTextRefreshing);
               var4.setVisibility(8);
         }
      }
   }

   @Override
   public boolean setNoMoreData(boolean var1) {
      if (this.mNoMoreData != var1) {
         this.mNoMoreData = var1;
         ImageView var2 = this.mArrowView;
         if (var1) {
            this.mTitleText.setText(this.mTextNothing);
            var2.setVisibility(8);
         } else {
            this.mTitleText.setText(this.mTextPulling);
            var2.setVisibility(0);
         }
      }

      return true;
   }

   @Deprecated
   @Override
   public void setPrimaryColors(int... var1) {
      if (this.mSpinnerStyle == SpinnerStyle.FixedBehind) {
         super.setPrimaryColors(var1);
      }
   }
}

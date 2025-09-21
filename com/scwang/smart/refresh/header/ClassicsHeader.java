package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.fragment.app.FragmentActivity;
import com.scwang.smart.drawable.ProgressDrawable;
import com.scwang.smart.refresh.classics.ArrowDrawable;
import com.scwang.smart.refresh.classics.ClassicsAbstract;
import com.scwang.smart.refresh.header.classics.R;
import com.scwang.smart.refresh.layout.api.RefreshHeader;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.constant.SpinnerStyle;
import com.scwang.smart.refresh.layout.util.SmartUtil;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ClassicsHeader extends ClassicsAbstract<ClassicsHeader> implements RefreshHeader {
   public static final int ID_TEXT_UPDATE = R.id.srl_classics_update;
   public static String REFRESH_HEADER_FAILED = null;
   public static String REFRESH_HEADER_FINISH = null;
   public static String REFRESH_HEADER_LOADING = null;
   public static String REFRESH_HEADER_PULLING = null;
   public static String REFRESH_HEADER_REFRESHING = null;
   public static String REFRESH_HEADER_RELEASE = null;
   public static String REFRESH_HEADER_SECONDARY = null;
   public static String REFRESH_HEADER_UPDATE = null;
   protected String KEY_LAST_UPDATE_TIME = "LAST_UPDATE_TIME";
   protected boolean mEnableLastTime = true;
   protected Date mLastTime;
   protected DateFormat mLastUpdateFormat;
   protected TextView mLastUpdateText;
   protected SharedPreferences mShared;
   protected String mTextFailed;
   protected String mTextFinish;
   protected String mTextLoading;
   protected String mTextPulling;
   protected String mTextRefreshing;
   protected String mTextRelease;
   protected String mTextSecondary;
   protected String mTextUpdate;

   public ClassicsHeader(Context var1) {
      this(var1, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ClassicsHeader(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
      View.inflate(var1, R.layout.srl_classics_header, this);
      ImageView var5 = (ImageView)this.findViewById(R.id.srl_classics_arrow);
      this.mArrowView = var5;
      TextView var6 = (TextView)this.findViewById(R.id.srl_classics_update);
      this.mLastUpdateText = var6;
      ImageView var4 = (ImageView)this.findViewById(R.id.srl_classics_progress);
      this.mProgressView = var4;
      this.mTitleText = (TextView)this.findViewById(R.id.srl_classics_title);
      TypedArray var15 = var1.obtainStyledAttributes(var2, R.styleable.ClassicsHeader);
      LayoutParams var8 = (LayoutParams)var5.getLayoutParams();
      LayoutParams var7 = (LayoutParams)var4.getLayoutParams();
      (new android.widget.LinearLayout.LayoutParams(-2, -2)).topMargin = var15.getDimensionPixelSize(
         R.styleable.ClassicsHeader_srlTextTimeMarginTop, SmartUtil.dp2px(0.0F)
      );
      var7.rightMargin = var15.getDimensionPixelSize(R.styleable.ClassicsHeader_srlDrawableMarginRight, SmartUtil.dp2px(20.0F));
      var8.rightMargin = var7.rightMargin;
      var8.width = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableArrowSize, var8.width);
      var8.height = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableArrowSize, var8.height);
      var7.width = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableProgressSize, var7.width);
      var7.height = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableProgressSize, var7.height);
      var8.width = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, var8.width);
      var8.height = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, var8.height);
      var7.width = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, var7.width);
      var7.height = var15.getLayoutDimension(R.styleable.ClassicsHeader_srlDrawableSize, var7.height);
      this.mFinishDuration = var15.getInt(R.styleable.ClassicsHeader_srlFinishDuration, this.mFinishDuration);
      this.mEnableLastTime = var15.getBoolean(R.styleable.ClassicsHeader_srlEnableLastTime, this.mEnableLastTime);
      this.mSpinnerStyle = SpinnerStyle.values[var15.getInt(R.styleable.ClassicsHeader_srlClassicsSpinnerStyle, this.mSpinnerStyle.ordinal)];
      if (var15.hasValue(R.styleable.ClassicsHeader_srlDrawableArrow)) {
         this.mArrowView.setImageDrawable(var15.getDrawable(R.styleable.ClassicsHeader_srlDrawableArrow));
      } else if (this.mArrowView.getDrawable() == null) {
         this.mArrowDrawable = new ArrowDrawable();
         this.mArrowDrawable.setColor(-10066330);
         this.mArrowView.setImageDrawable(this.mArrowDrawable);
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlDrawableProgress)) {
         this.mProgressView.setImageDrawable(var15.getDrawable(R.styleable.ClassicsHeader_srlDrawableProgress));
      } else if (this.mProgressView.getDrawable() == null) {
         this.mProgressDrawable = new ProgressDrawable();
         this.mProgressDrawable.setColor(-10066330);
         this.mProgressView.setImageDrawable(this.mProgressDrawable);
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextSizeTitle)) {
         this.mTitleText.setTextSize(0, (float)var15.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextSizeTitle, SmartUtil.dp2px(16.0F)));
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextSizeTime)) {
         this.mLastUpdateText.setTextSize(0, (float)var15.getDimensionPixelSize(R.styleable.ClassicsHeader_srlTextSizeTime, SmartUtil.dp2px(12.0F)));
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlPrimaryColor)) {
         super.setPrimaryColor(var15.getColor(R.styleable.ClassicsHeader_srlPrimaryColor, 0));
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlAccentColor)) {
         this.setAccentColor(var15.getColor(R.styleable.ClassicsHeader_srlAccentColor, 0));
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextPulling)) {
         this.mTextPulling = var15.getString(R.styleable.ClassicsHeader_srlTextPulling);
      } else {
         String var22 = REFRESH_HEADER_PULLING;
         if (var22 != null) {
            this.mTextPulling = var22;
         } else {
            this.mTextPulling = var1.getString(R.string.srl_header_pulling);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextLoading)) {
         this.mTextLoading = var15.getString(R.styleable.ClassicsHeader_srlTextLoading);
      } else {
         String var23 = REFRESH_HEADER_LOADING;
         if (var23 != null) {
            this.mTextLoading = var23;
         } else {
            this.mTextLoading = var1.getString(R.string.srl_header_loading);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextRelease)) {
         this.mTextRelease = var15.getString(R.styleable.ClassicsHeader_srlTextRelease);
      } else {
         String var24 = REFRESH_HEADER_RELEASE;
         if (var24 != null) {
            this.mTextRelease = var24;
         } else {
            this.mTextRelease = var1.getString(R.string.srl_header_release);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextFinish)) {
         this.mTextFinish = var15.getString(R.styleable.ClassicsHeader_srlTextFinish);
      } else {
         String var25 = REFRESH_HEADER_FINISH;
         if (var25 != null) {
            this.mTextFinish = var25;
         } else {
            this.mTextFinish = var1.getString(R.string.srl_header_finish);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextFailed)) {
         this.mTextFailed = var15.getString(R.styleable.ClassicsHeader_srlTextFailed);
      } else {
         String var26 = REFRESH_HEADER_FAILED;
         if (var26 != null) {
            this.mTextFailed = var26;
         } else {
            this.mTextFailed = var1.getString(R.string.srl_header_failed);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextSecondary)) {
         this.mTextSecondary = var15.getString(R.styleable.ClassicsHeader_srlTextSecondary);
      } else {
         String var27 = REFRESH_HEADER_SECONDARY;
         if (var27 != null) {
            this.mTextSecondary = var27;
         } else {
            this.mTextSecondary = var1.getString(R.string.srl_header_secondary);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextRefreshing)) {
         this.mTextRefreshing = var15.getString(R.styleable.ClassicsHeader_srlTextRefreshing);
      } else {
         String var28 = REFRESH_HEADER_REFRESHING;
         if (var28 != null) {
            this.mTextRefreshing = var28;
         } else {
            this.mTextRefreshing = var1.getString(R.string.srl_header_refreshing);
         }
      }

      if (var15.hasValue(R.styleable.ClassicsHeader_srlTextUpdate)) {
         this.mTextUpdate = var15.getString(R.styleable.ClassicsHeader_srlTextUpdate);
      } else {
         String var29 = REFRESH_HEADER_UPDATE;
         if (var29 != null) {
            this.mTextUpdate = var29;
         } else {
            this.mTextUpdate = var1.getString(R.string.srl_header_update);
         }
      }

      this.mLastUpdateFormat = new SimpleDateFormat(this.mTextUpdate, Locale.getDefault());
      var15.recycle();
      var4.animate().setInterpolator(null);
      byte var3;
      if (this.mEnableLastTime) {
         var3 = 0;
      } else {
         var3 = 8;
      }

      var6.setVisibility(var3);
      var6 = this.mTitleText;
      String var16;
      if (this.isInEditMode()) {
         var16 = this.mTextRefreshing;
      } else {
         var16 = this.mTextPulling;
      }

      var6.setText(var16);
      if (this.isInEditMode()) {
         var5.setVisibility(8);
      } else {
         var4.setVisibility(8);
      }

      label254: {
         Throwable var10000;
         label264: {
            try {
               if (!(var1 instanceof FragmentActivity)) {
                  break label254;
               }

               var17 = ((FragmentActivity)var1).getSupportFragmentManager();
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label264;
            }

            if (var17 == null) {
               break label254;
            }

            label249:
            try {
               if (var17.getFragments().size() > 0) {
                  Date var19 = new Date();
                  this.setLastUpdateTime(var19);
                  return;
               }
               break label254;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var30 = false;
               break label249;
            }
         }

         Throwable var18 = var10000;
         var18.printStackTrace();
      }

      StringBuilder var20 = new StringBuilder();
      var20.append(this.KEY_LAST_UPDATE_TIME);
      var20.append(var1.getClass().getName());
      this.KEY_LAST_UPDATE_TIME = var20.toString();
      this.mShared = var1.getSharedPreferences("ClassicsHeader", 0);
      this.setLastUpdateTime(new Date(this.mShared.getLong(this.KEY_LAST_UPDATE_TIME, System.currentTimeMillis())));
   }

   @Override
   public int onFinish(RefreshLayout var1, boolean var2) {
      if (var2) {
         this.mTitleText.setText(this.mTextFinish);
         if (this.mLastTime != null) {
            this.setLastUpdateTime(new Date());
         }
      } else {
         this.mTitleText.setText(this.mTextFailed);
      }

      return super.onFinish(var1, var2);
   }

   @Override
   public void onStateChanged(RefreshLayout var1, RefreshState var2, RefreshState var3) {
      ImageView var7 = this.mArrowView;
      TextView var6 = this.mLastUpdateText;
      int var5 = <unrepresentable>.$SwitchMap$com$scwang$smart$refresh$layout$constant$RefreshState[var3.ordinal()];
      byte var4 = 8;
      switch (var5) {
         case 1:
            if (this.mEnableLastTime) {
               var4 = 0;
            }

            var6.setVisibility(var4);
         case 2:
            this.mTitleText.setText(this.mTextPulling);
            var7.setVisibility(0);
            var7.animate().rotation(0.0F);
            break;
         case 3:
         case 4:
            this.mTitleText.setText(this.mTextRefreshing);
            var7.setVisibility(8);
            break;
         case 5:
            this.mTitleText.setText(this.mTextRelease);
            var7.animate().rotation(180.0F);
            break;
         case 6:
            this.mTitleText.setText(this.mTextSecondary);
            var7.animate().rotation(0.0F);
            break;
         case 7:
            var7.setVisibility(8);
            if (this.mEnableLastTime) {
               var4 = 4;
            }

            var6.setVisibility(var4);
            this.mTitleText.setText(this.mTextLoading);
      }
   }

   public ClassicsHeader setAccentColor(int var1) {
      this.mLastUpdateText.setTextColor(16777215 & var1 | -872415232);
      return (ClassicsHeader)super.setAccentColor(var1);
   }

   public ClassicsHeader setEnableLastTime(boolean var1) {
      TextView var3 = this.mLastUpdateText;
      this.mEnableLastTime = var1;
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var3.setVisibility(var2);
      if (this.mRefreshKernel != null) {
         this.mRefreshKernel.requestRemeasureHeightFor(this);
      }

      return this;
   }

   public ClassicsHeader setLastUpdateText(CharSequence var1) {
      this.mLastTime = null;
      this.mLastUpdateText.setText(var1);
      return this;
   }

   public ClassicsHeader setLastUpdateTime(Date var1) {
      this.mLastTime = var1;
      this.mLastUpdateText.setText(this.mLastUpdateFormat.format(var1));
      if (this.mShared != null && !this.isInEditMode()) {
         this.mShared.edit().putLong(this.KEY_LAST_UPDATE_TIME, var1.getTime()).apply();
      }

      return this;
   }

   public ClassicsHeader setTextSizeTime(float var1) {
      this.mLastUpdateText.setTextSize(var1);
      if (this.mRefreshKernel != null) {
         this.mRefreshKernel.requestRemeasureHeightFor(this);
      }

      return this;
   }

   public ClassicsHeader setTextSizeTime(int var1, float var2) {
      this.mLastUpdateText.setTextSize(var1, var2);
      if (this.mRefreshKernel != null) {
         this.mRefreshKernel.requestRemeasureHeightFor(this);
      }

      return this;
   }

   public ClassicsHeader setTextTimeMarginTop(float var1) {
      TextView var2 = this.mLastUpdateText;
      MarginLayoutParams var3 = (MarginLayoutParams)var2.getLayoutParams();
      var3.topMargin = SmartUtil.dp2px(var1);
      var2.setLayoutParams(var3);
      return this;
   }

   public ClassicsHeader setTextTimeMarginTopPx(int var1) {
      MarginLayoutParams var2 = (MarginLayoutParams)this.mLastUpdateText.getLayoutParams();
      var2.topMargin = var1;
      this.mLastUpdateText.setLayoutParams(var2);
      return this;
   }

   public ClassicsHeader setTimeFormat(DateFormat var1) {
      this.mLastUpdateFormat = var1;
      Date var2 = this.mLastTime;
      if (var2 != null) {
         this.mLastUpdateText.setText(var1.format(var2));
      }

      return this;
   }
}

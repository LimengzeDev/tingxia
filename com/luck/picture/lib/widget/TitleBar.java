package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.style.TitleBarStyle;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.StyleUtils;

public class TitleBar extends RelativeLayout implements OnClickListener {
   protected PictureSelectionConfig config;
   protected ImageView ivArrow;
   protected ImageView ivDelete;
   protected ImageView ivLeftBack;
   protected RelativeLayout rlAlbumBg;
   protected RelativeLayout titleBarLayout;
   protected View titleBarLine;
   protected TitleBar.OnTitleBarListener titleBarListener;
   protected TextView tvCancel;
   protected MarqueeTextView tvTitle;
   protected View viewAlbumClickArea;
   protected View viewTopStatusBar;

   public TitleBar(Context var1) {
      super(var1);
      this.init();
   }

   public TitleBar(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public TitleBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   public ImageView getImageArrow() {
      return this.ivArrow;
   }

   public ImageView getImageDelete() {
      return this.ivDelete;
   }

   public View getTitleBarLine() {
      return this.titleBarLine;
   }

   public TextView getTitleCancelView() {
      return this.tvCancel;
   }

   public String getTitleText() {
      return this.tvTitle.getText().toString();
   }

   protected void handleLayoutUI() {
   }

   protected void inflateLayout() {
      LayoutInflater.from(this.getContext()).inflate(R.layout.ps_title_bar, this);
   }

   protected void init() {
      this.inflateLayout();
      this.setClickable(true);
      this.setFocusable(true);
      this.config = PictureSelectionConfig.getInstance();
      this.viewTopStatusBar = this.findViewById(R.id.top_status_bar);
      this.titleBarLayout = (RelativeLayout)this.findViewById(R.id.rl_title_bar);
      this.ivLeftBack = (ImageView)this.findViewById(R.id.ps_iv_left_back);
      this.rlAlbumBg = (RelativeLayout)this.findViewById(R.id.ps_rl_album_bg);
      this.ivDelete = (ImageView)this.findViewById(R.id.ps_iv_delete);
      this.viewAlbumClickArea = this.findViewById(R.id.ps_rl_album_click);
      this.tvTitle = (MarqueeTextView)this.findViewById(R.id.ps_tv_title);
      this.ivArrow = (ImageView)this.findViewById(R.id.ps_iv_arrow);
      this.tvCancel = (TextView)this.findViewById(R.id.ps_tv_cancel);
      this.titleBarLine = this.findViewById(R.id.title_bar_line);
      this.ivLeftBack.setOnClickListener(this);
      this.tvCancel.setOnClickListener(this);
      this.rlAlbumBg.setOnClickListener(this);
      this.titleBarLayout.setOnClickListener(this);
      this.viewAlbumClickArea.setOnClickListener(this);
      this.setBackgroundColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_grey));
      this.handleLayoutUI();
      if (TextUtils.isEmpty(this.config.defaultAlbumName)) {
         int var1;
         Context var2;
         if (this.config.chooseMode == SelectMimeType.ofAudio()) {
            var2 = this.getContext();
            var1 = R.string.ps_all_audio;
         } else {
            var2 = this.getContext();
            var1 = R.string.ps_camera_roll;
         }

         this.setTitle(var2.getString(var1));
      } else {
         this.setTitle(this.config.defaultAlbumName);
      }
   }

   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == R.id.ps_iv_left_back || var2 == R.id.ps_tv_cancel) {
         TitleBar.OnTitleBarListener var5 = this.titleBarListener;
         if (var5 != null) {
            var5.onBackPressed();
         }
      } else if (var2 == R.id.ps_rl_album_bg || var2 == R.id.ps_rl_album_click) {
         TitleBar.OnTitleBarListener var4 = this.titleBarListener;
         if (var4 != null) {
            var4.onShowAlbumPopWindow(this);
         }
      } else if (var2 == R.id.rl_title_bar) {
         TitleBar.OnTitleBarListener var3 = this.titleBarListener;
         if (var3 != null) {
            var3.onTitleDoubleClick();
         }
      }
   }

   public void setOnTitleBarListener(TitleBar.OnTitleBarListener var1) {
      this.titleBarListener = var1;
   }

   public void setTitle(String var1) {
      this.tvTitle.setText(var1);
   }

   public void setTitleBarStyle() {
      if (this.config.isPreviewFullScreenMode) {
         this.viewTopStatusBar.getLayoutParams().height = DensityUtil.getStatusBarHeight(this.getContext());
      }

      TitleBarStyle var2 = PictureSelectionConfig.selectorStyle.getTitleBarStyle();
      int var1 = var2.getTitleBarHeight();
      if (StyleUtils.checkSizeValidity(var1)) {
         this.titleBarLayout.getLayoutParams().height = var1;
      } else {
         this.titleBarLayout.getLayoutParams().height = DensityUtil.dip2px(this.getContext(), 48.0F);
      }

      if (this.titleBarLine != null) {
         if (var2.isDisplayTitleBarLine()) {
            this.titleBarLine.setVisibility(0);
            if (StyleUtils.checkStyleValidity(var2.getTitleBarLineColor())) {
               this.titleBarLine.setBackgroundColor(var2.getTitleBarLineColor());
            }
         } else {
            this.titleBarLine.setVisibility(8);
         }
      }

      var1 = var2.getTitleBackgroundColor();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.setBackgroundColor(var1);
      }

      var1 = var2.getTitleLeftBackResource();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.ivLeftBack.setImageResource(var1);
      }

      String var3 = var2.getTitleDefaultText();
      if (StyleUtils.checkTextValidity(var3)) {
         this.tvTitle.setText(var3);
      }

      var1 = var2.getTitleTextSize();
      if (StyleUtils.checkSizeValidity(var1)) {
         this.tvTitle.setTextSize((float)var1);
      }

      var1 = var2.getTitleTextColor();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.tvTitle.setTextColor(var1);
      }

      if (this.config.isOnlySandboxDir) {
         this.ivArrow.setImageResource(R.drawable.ps_ic_trans_1px);
      } else {
         var1 = var2.getTitleDrawableRightResource();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.ivArrow.setImageResource(var1);
         }
      }

      var1 = var2.getTitleAlbumBackgroundResource();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.rlAlbumBg.setBackgroundResource(var1);
      }

      if (var2.isHideCancelButton()) {
         this.tvCancel.setVisibility(8);
      } else {
         this.tvCancel.setVisibility(0);
         var1 = var2.getTitleCancelBackgroundResource();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.tvCancel.setBackgroundResource(var1);
         }

         var3 = var2.getTitleCancelText();
         if (StyleUtils.checkTextValidity(var3)) {
            this.tvCancel.setText(var3);
         }

         var1 = var2.getTitleCancelTextColor();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.tvCancel.setTextColor(var1);
         }

         var1 = var2.getTitleCancelTextSize();
         if (StyleUtils.checkSizeValidity(var1)) {
            this.tvCancel.setTextSize((float)var1);
         }
      }

      var1 = var2.getPreviewDeleteBackgroundResource();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.ivDelete.setBackgroundResource(var1);
      } else {
         this.ivDelete.setBackgroundResource(R.drawable.ps_ic_delete);
      }
   }

   public static class OnTitleBarListener {
      public void onBackPressed() {
      }

      public void onShowAlbumPopWindow(View var1) {
      }

      public void onTitleDoubleClick() {
      }
   }
}

package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout.LayoutParams;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.TitleBarStyle;
import com.luck.picture.lib.utils.StyleUtils;

public class PreviewTitleBar extends TitleBar {
   public PreviewTitleBar(Context var1) {
      super(var1);
   }

   public PreviewTitleBar(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public PreviewTitleBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public void setTitleBarStyle() {
      super.setTitleBarStyle();
      TitleBarStyle var1 = PictureSelectionConfig.selectorStyle.getTitleBarStyle();
      if (StyleUtils.checkStyleValidity(var1.getPreviewTitleBackgroundColor())) {
         this.setBackgroundColor(var1.getPreviewTitleBackgroundColor());
      } else if (StyleUtils.checkSizeValidity(var1.getTitleBackgroundColor())) {
         this.setBackgroundColor(var1.getTitleBackgroundColor());
      }

      if (StyleUtils.checkStyleValidity(var1.getTitleLeftBackResource())) {
         this.ivLeftBack.setImageResource(var1.getTitleLeftBackResource());
      } else if (StyleUtils.checkStyleValidity(var1.getPreviewTitleLeftBackResource())) {
         this.ivLeftBack.setImageResource(var1.getPreviewTitleLeftBackResource());
      }

      this.rlAlbumBg.setOnClickListener(null);
      this.viewAlbumClickArea.setOnClickListener(null);
      LayoutParams var2 = (LayoutParams)this.rlAlbumBg.getLayoutParams();
      var2.removeRule(17);
      var2.addRule(14);
      this.rlAlbumBg.setBackgroundResource(R.drawable.ps_ic_trans_1px);
      this.tvCancel.setVisibility(8);
      this.ivArrow.setVisibility(8);
      this.viewAlbumClickArea.setVisibility(8);
   }
}

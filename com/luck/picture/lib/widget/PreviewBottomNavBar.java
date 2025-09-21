package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.utils.StyleUtils;

public class PreviewBottomNavBar extends BottomNavBar {
   public PreviewBottomNavBar(Context var1) {
      super(var1);
   }

   public PreviewBottomNavBar(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public PreviewBottomNavBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public TextView getEditor() {
      return this.tvImageEditor;
   }

   @Override
   protected void handleLayoutUI() {
      TextView var2 = this.tvPreview;
      byte var1 = 8;
      var2.setVisibility(8);
      this.tvImageEditor.setOnClickListener(this);
      var2 = this.tvImageEditor;
      if (PictureSelectionConfig.onEditMediaEventListener != null) {
         var1 = 0;
      }

      var2.setVisibility(var1);
   }

   public void isDisplayEditor(boolean var1) {
      TextView var3 = this.tvImageEditor;
      byte var2;
      if (PictureSelectionConfig.onEditMediaEventListener != null && !var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var3.setVisibility(var2);
   }

   @Override
   public void onClick(View var1) {
      super.onClick(var1);
      if (var1.getId() == R.id.ps_tv_editor && this.bottomNavBarListener != null) {
         this.bottomNavBarListener.onEditImage();
      }
   }

   @Override
   public void setBottomNavBarStyle() {
      super.setBottomNavBarStyle();
      BottomNavBarStyle var1 = PictureSelectionConfig.selectorStyle.getBottomBarStyle();
      if (StyleUtils.checkStyleValidity(var1.getBottomPreviewNarBarBackgroundColor())) {
         this.setBackgroundColor(var1.getBottomPreviewNarBarBackgroundColor());
      } else if (StyleUtils.checkSizeValidity(var1.getBottomNarBarBackgroundColor())) {
         this.setBackgroundColor(var1.getBottomNarBarBackgroundColor());
      }
   }
}

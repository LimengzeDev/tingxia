package com.luck.picture.lib.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.style.PictureSelectorStyle;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.StyleUtils;
import com.luck.picture.lib.utils.ValueOf;

public class CompleteSelectView extends LinearLayout {
   private PictureSelectionConfig config;
   private Animation numberChangeAnimation;
   private TextView tvComplete;
   private TextView tvSelectNum;

   public CompleteSelectView(Context var1) {
      super(var1);
      this.init();
   }

   public CompleteSelectView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public CompleteSelectView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private void init() {
      this.inflateLayout();
      this.setOrientation(0);
      this.tvSelectNum = (TextView)this.findViewById(R.id.ps_tv_select_num);
      this.tvComplete = (TextView)this.findViewById(R.id.ps_tv_complete);
      this.setGravity(16);
      this.numberChangeAnimation = AnimationUtils.loadAnimation(this.getContext(), R.anim.ps_anim_modal_in);
      this.config = PictureSelectionConfig.getInstance();
   }

   protected void inflateLayout() {
      LayoutInflater.from(this.getContext()).inflate(R.layout.ps_complete_selected_layout, this);
   }

   public void setCompleteSelectViewStyle() {
      PictureSelectorStyle var2 = PictureSelectionConfig.selectorStyle;
      SelectMainStyle var3 = var2.getSelectMainStyle();
      if (StyleUtils.checkStyleValidity(var3.getSelectNormalBackgroundResources())) {
         this.setBackgroundResource(var3.getSelectNormalBackgroundResources());
      }

      String var4 = var3.getSelectNormalText();
      if (StyleUtils.checkTextValidity(var4)) {
         if (StyleUtils.checkTextTwoFormatValidity(var4)) {
            this.tvComplete.setText(String.format(var4, SelectedManager.getSelectCount(), this.config.maxSelectNum));
         } else {
            this.tvComplete.setText(var4);
         }
      }

      int var1 = var3.getSelectNormalTextSize();
      if (StyleUtils.checkSizeValidity(var1)) {
         this.tvComplete.setTextSize((float)var1);
      }

      var1 = var3.getSelectNormalTextColor();
      if (StyleUtils.checkStyleValidity(var1)) {
         this.tvComplete.setTextColor(var1);
      }

      BottomNavBarStyle var9 = var2.getBottomBarStyle();
      if (var9.isCompleteCountTips()) {
         var1 = var9.getBottomSelectNumResources();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.tvSelectNum.setBackgroundResource(var1);
         }

         var1 = var9.getBottomSelectNumTextSize();
         if (StyleUtils.checkSizeValidity(var1)) {
            this.tvSelectNum.setTextSize((float)var1);
         }

         var1 = var9.getBottomSelectNumTextColor();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.tvSelectNum.setTextColor(var1);
         }
      }
   }

   public void setSelectedChange(boolean var1) {
      PictureSelectorStyle var5 = PictureSelectionConfig.selectorStyle;
      SelectMainStyle var3 = var5.getSelectMainStyle();
      if (SelectedManager.getSelectCount() > 0) {
         this.setEnabled(true);
         int var2 = var3.getSelectBackgroundResources();
         if (StyleUtils.checkStyleValidity(var2)) {
            this.setBackgroundResource(var2);
         } else {
            this.setBackgroundResource(R.drawable.ps_ic_trans_1px);
         }

         String var4 = var3.getSelectText();
         if (StyleUtils.checkTextValidity(var4)) {
            if (StyleUtils.checkTextTwoFormatValidity(var4)) {
               this.tvComplete.setText(String.format(var4, SelectedManager.getSelectCount(), this.config.maxSelectNum));
            } else {
               this.tvComplete.setText(var4);
            }
         } else {
            this.tvComplete.setText(this.getContext().getString(R.string.ps_completed));
         }

         var2 = var3.getSelectTextSize();
         if (StyleUtils.checkSizeValidity(var2)) {
            this.tvComplete.setTextSize((float)var2);
         }

         var2 = var3.getSelectTextColor();
         if (StyleUtils.checkStyleValidity(var2)) {
            this.tvComplete.setTextColor(var2);
         } else {
            this.tvComplete.setTextColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_fa632d));
         }

         if (var5.getBottomBarStyle().isCompleteCountTips()) {
            if (this.tvSelectNum.getVisibility() == 8 || this.tvSelectNum.getVisibility() == 4) {
               this.tvSelectNum.setVisibility(0);
            }

            if (!TextUtils.equals(ValueOf.toString(SelectedManager.getSelectCount()), this.tvSelectNum.getText())) {
               this.tvSelectNum.setText(ValueOf.toString(SelectedManager.getSelectCount()));
               this.tvSelectNum.startAnimation(this.numberChangeAnimation);
            }
         } else {
            this.tvSelectNum.setVisibility(8);
         }
      } else {
         if (var1 && var3.isCompleteSelectRelativeTop()) {
            this.setEnabled(true);
            int var10 = var3.getSelectBackgroundResources();
            if (StyleUtils.checkStyleValidity(var10)) {
               this.setBackgroundResource(var10);
            } else {
               this.setBackgroundResource(R.drawable.ps_ic_trans_1px);
            }

            var10 = var3.getSelectTextColor();
            if (StyleUtils.checkStyleValidity(var10)) {
               this.tvComplete.setTextColor(var10);
            } else {
               this.tvComplete.setTextColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_9b));
            }
         } else {
            this.setEnabled(this.config.isEmptyResultReturn);
            int var8 = var3.getSelectNormalBackgroundResources();
            if (StyleUtils.checkStyleValidity(var8)) {
               this.setBackgroundResource(var8);
            } else {
               this.setBackgroundResource(R.drawable.ps_ic_trans_1px);
            }

            var8 = var3.getSelectNormalTextColor();
            if (StyleUtils.checkStyleValidity(var8)) {
               this.tvComplete.setTextColor(var8);
            } else {
               this.tvComplete.setTextColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_9b));
            }
         }

         this.tvSelectNum.setVisibility(8);
         String var13 = var3.getSelectNormalText();
         if (StyleUtils.checkTextValidity(var13)) {
            if (StyleUtils.checkTextTwoFormatValidity(var13)) {
               this.tvComplete.setText(String.format(var13, SelectedManager.getSelectCount(), this.config.maxSelectNum));
            } else {
               this.tvComplete.setText(var13);
            }
         } else {
            this.tvComplete.setText(this.getContext().getString(R.string.ps_please_select));
         }

         int var12 = var3.getSelectNormalTextSize();
         if (StyleUtils.checkSizeValidity(var12)) {
            this.tvComplete.setTextSize((float)var12);
         }
      }
   }
}

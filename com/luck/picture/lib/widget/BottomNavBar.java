package com.luck.picture.lib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.CompoundButton.OnCheckedChangeListener;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.BottomNavBarStyle;
import com.luck.picture.lib.utils.DensityUtil;
import com.luck.picture.lib.utils.PictureFileUtils;
import com.luck.picture.lib.utils.StyleUtils;

public class BottomNavBar extends RelativeLayout implements OnClickListener {
   protected BottomNavBar.OnBottomNavBarListener bottomNavBarListener;
   protected PictureSelectionConfig config;
   private CheckBox originalCheckbox;
   protected TextView tvImageEditor;
   protected TextView tvPreview;

   public BottomNavBar(Context var1) {
      super(var1);
      this.init();
   }

   public BottomNavBar(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public BottomNavBar(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   private void calculateFileTotalSize() {
      if (this.config.isOriginalControl) {
         long var2 = 0L;

         for (int var1 = 0; var1 < SelectedManager.getSelectCount(); var1++) {
            var2 += SelectedManager.getSelectedResult().get(var1).getSize();
         }

         if (var2 > 0L) {
            String var4 = PictureFileUtils.formatAccurateUnitFileSize(var2);
            this.originalCheckbox.setText(this.getContext().getString(R.string.ps_original_image, new Object[]{var4}));
         } else {
            this.originalCheckbox.setText(this.getContext().getString(R.string.ps_default_original_image));
         }
      } else {
         this.originalCheckbox.setText(this.getContext().getString(R.string.ps_default_original_image));
      }
   }

   protected void handleLayoutUI() {
   }

   protected void inflateLayout() {
      inflate(this.getContext(), R.layout.ps_bottom_nav_bar, this);
   }

   protected void init() {
      this.inflateLayout();
      this.setClickable(true);
      this.setFocusable(true);
      this.config = PictureSelectionConfig.getInstance();
      this.tvPreview = (TextView)this.findViewById(R.id.ps_tv_preview);
      this.tvImageEditor = (TextView)this.findViewById(R.id.ps_tv_editor);
      this.originalCheckbox = (CheckBox)this.findViewById(R.id.cb_original);
      this.tvPreview.setOnClickListener(this);
      this.tvImageEditor.setVisibility(8);
      this.setBackgroundColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_grey));
      this.originalCheckbox.setChecked(this.config.isCheckOriginalImage);
      this.originalCheckbox.setOnCheckedChangeListener(new OnCheckedChangeListener(this) {
         final BottomNavBar this$0;

         {
            this.this$0 = var1;
         }

         public void onCheckedChanged(CompoundButton var1, boolean var2) {
            this.this$0.config.isCheckOriginalImage = var2;
            this.this$0.originalCheckbox.setChecked(this.this$0.config.isCheckOriginalImage);
            if (this.this$0.bottomNavBarListener != null) {
               this.this$0.bottomNavBarListener.onCheckOriginalChange();
               if (var2 && SelectedManager.getSelectCount() == 0) {
                  this.this$0.bottomNavBarListener.onFirstCheckOriginalSelectedChange();
               }
            }
         }
      });
      this.handleLayoutUI();
   }

   public void onClick(View var1) {
      if (this.bottomNavBarListener != null) {
         if (var1.getId() == R.id.ps_tv_preview) {
            this.bottomNavBarListener.onPreview();
         }
      }
   }

   public void setBottomNavBarStyle() {
      if (this.config.isDirectReturnSingle) {
         this.setVisibility(8);
      } else {
         BottomNavBarStyle var2 = PictureSelectionConfig.selectorStyle.getBottomBarStyle();
         if (this.config.isOriginalControl) {
            this.originalCheckbox.setVisibility(0);
            int var1 = var2.getBottomOriginalDrawableLeft();
            if (StyleUtils.checkStyleValidity(var1)) {
               this.originalCheckbox.setButtonDrawable(var1);
            }

            String var3 = var2.getBottomOriginalText();
            if (StyleUtils.checkTextValidity(var3)) {
               this.originalCheckbox.setText(var3);
            }

            var1 = var2.getBottomOriginalTextSize();
            if (StyleUtils.checkSizeValidity(var1)) {
               this.originalCheckbox.setTextSize((float)var1);
            }

            var1 = var2.getBottomOriginalTextColor();
            if (StyleUtils.checkStyleValidity(var1)) {
               this.originalCheckbox.setTextColor(var1);
            }
         }

         int var6 = var2.getBottomNarBarHeight();
         if (StyleUtils.checkSizeValidity(var6)) {
            this.getLayoutParams().height = var6;
         } else {
            this.getLayoutParams().height = DensityUtil.dip2px(this.getContext(), 46.0F);
         }

         var6 = var2.getBottomNarBarBackgroundColor();
         if (StyleUtils.checkStyleValidity(var6)) {
            this.setBackgroundColor(var6);
         }

         var6 = var2.getBottomPreviewNormalTextColor();
         if (StyleUtils.checkStyleValidity(var6)) {
            this.tvPreview.setTextColor(var6);
         }

         var6 = var2.getBottomPreviewNormalTextSize();
         if (StyleUtils.checkSizeValidity(var6)) {
            this.tvPreview.setTextSize((float)var6);
         }

         String var15 = var2.getBottomPreviewNormalText();
         if (StyleUtils.checkTextValidity(var15)) {
            this.tvPreview.setText(var15);
         }

         var15 = var2.getBottomEditorText();
         if (StyleUtils.checkTextValidity(var15)) {
            this.tvImageEditor.setText(var15);
         }

         var6 = var2.getBottomEditorTextSize();
         if (StyleUtils.checkSizeValidity(var6)) {
            this.tvImageEditor.setTextSize((float)var6);
         }

         var6 = var2.getBottomEditorTextColor();
         if (StyleUtils.checkStyleValidity(var6)) {
            this.tvImageEditor.setTextColor(var6);
         }

         var6 = var2.getBottomOriginalDrawableLeft();
         if (StyleUtils.checkStyleValidity(var6)) {
            this.originalCheckbox.setButtonDrawable(var6);
         }

         var15 = var2.getBottomOriginalText();
         if (StyleUtils.checkTextValidity(var15)) {
            this.originalCheckbox.setText(var15);
         }

         var6 = var2.getBottomOriginalTextSize();
         if (StyleUtils.checkSizeValidity(var6)) {
            this.originalCheckbox.setTextSize((float)var6);
         }

         var6 = var2.getBottomOriginalTextColor();
         if (StyleUtils.checkStyleValidity(var6)) {
            this.originalCheckbox.setTextColor(var6);
         }
      }
   }

   public void setOnBottomNavBarListener(BottomNavBar.OnBottomNavBarListener var1) {
      this.bottomNavBarListener = var1;
   }

   public void setOriginalCheck() {
      this.originalCheckbox.setChecked(this.config.isCheckOriginalImage);
   }

   public void setSelectedChange() {
      this.calculateFileTotalSize();
      BottomNavBarStyle var2 = PictureSelectionConfig.selectorStyle.getBottomBarStyle();
      if (SelectedManager.getSelectCount() > 0) {
         this.tvPreview.setEnabled(true);
         int var1 = var2.getBottomPreviewSelectTextColor();
         if (StyleUtils.checkStyleValidity(var1)) {
            this.tvPreview.setTextColor(var1);
         } else {
            this.tvPreview.setTextColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_fa632d));
         }

         String var4 = var2.getBottomPreviewSelectText();
         if (StyleUtils.checkTextValidity(var4)) {
            if (StyleUtils.checkTextFormatValidity(var4)) {
               this.tvPreview.setText(String.format(var4, SelectedManager.getSelectCount()));
            } else {
               this.tvPreview.setText(var4);
            }
         } else {
            this.tvPreview.setText(this.getContext().getString(R.string.ps_preview_num, new Object[]{SelectedManager.getSelectCount()}));
         }
      } else {
         this.tvPreview.setEnabled(false);
         int var3 = var2.getBottomPreviewNormalTextColor();
         if (StyleUtils.checkStyleValidity(var3)) {
            this.tvPreview.setTextColor(var3);
         } else {
            this.tvPreview.setTextColor(ContextCompat.getColor(this.getContext(), R.color.ps_color_9b));
         }

         String var5 = var2.getBottomPreviewNormalText();
         if (StyleUtils.checkTextValidity(var5)) {
            this.tvPreview.setText(var5);
         } else {
            this.tvPreview.setText(this.getContext().getString(R.string.ps_preview));
         }
      }
   }

   public static class OnBottomNavBarListener {
      public void onCheckOriginalChange() {
      }

      public void onEditImage() {
      }

      public void onFirstCheckOriginalSelectedChange() {
      }

      public void onPreview() {
      }
   }
}

package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.DateUtils;
import com.luck.picture.lib.utils.StyleUtils;

public class AudioViewHolder extends BaseRecyclerMediaHolder {
   private final TextView tvDuration;

   public AudioViewHolder(View var1, PictureSelectionConfig var2) {
      super(var1, var2);
      TextView var7 = (TextView)var1.findViewById(R.id.tv_duration);
      this.tvDuration = var7;
      SelectMainStyle var8 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      int var4 = var8.getAdapterDurationDrawableLeft();
      boolean var6 = StyleUtils.checkStyleValidity(var4);
      int var3 = 0;
      if (var6) {
         var7.setCompoundDrawablesRelativeWithIntrinsicBounds(var4, 0, 0, 0);
      }

      var4 = var8.getAdapterDurationTextSize();
      if (StyleUtils.checkSizeValidity(var4)) {
         var7.setTextSize((float)var4);
      }

      var4 = var8.getAdapterDurationTextColor();
      if (StyleUtils.checkStyleValidity(var4)) {
         var7.setTextColor(var4);
      }

      var4 = var8.getAdapterDurationBackgroundResources();
      if (StyleUtils.checkStyleValidity(var4)) {
         var7.setBackgroundResource(var4);
      }

      int[] var9 = var8.getAdapterDurationGravity();
      if (StyleUtils.checkArrayValidity(var9) && var7.getLayoutParams() instanceof LayoutParams) {
         ((LayoutParams)var7.getLayoutParams()).removeRule(12);

         for (int var13 = var9.length; var3 < var13; var3++) {
            int var5 = var9[var3];
            ((LayoutParams)this.tvDuration.getLayoutParams()).addRule(var5);
         }
      }
   }

   @Override
   public void bindData(LocalMedia var1, int var2) {
      super.bindData(var1, var2);
      this.tvDuration.setText(DateUtils.formatDurationTime(var1.getDuration()));
   }

   @Override
   protected void loadCover(String var1) {
      this.ivPicture.setImageResource(R.drawable.ps_audio_placeholder);
   }
}

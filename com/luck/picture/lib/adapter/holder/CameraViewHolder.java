package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.StyleUtils;

public class CameraViewHolder extends BaseRecyclerMediaHolder {
   public CameraViewHolder(View var1) {
      super(var1);
      TextView var4 = (TextView)var1.findViewById(R.id.tvCamera);
      SelectMainStyle var5 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      int var2 = var5.getAdapterCameraBackgroundColor();
      if (StyleUtils.checkStyleValidity(var2)) {
         var4.setBackgroundColor(var2);
      }

      var2 = var5.getAdapterCameraDrawableTop();
      if (StyleUtils.checkStyleValidity(var2)) {
         var4.setCompoundDrawablesRelativeWithIntrinsicBounds(0, var2, 0, 0);
      }

      String var3 = var5.getAdapterCameraText();
      if (StyleUtils.checkTextValidity(var3)) {
         var4.setText(var3);
      } else if (PictureSelectionConfig.getInstance().chooseMode == SelectMimeType.ofAudio()) {
         var4.setText(var1.getContext().getString(R.string.ps_tape));
      }

      var2 = var5.getAdapterCameraTextSize();
      if (StyleUtils.checkSizeValidity(var2)) {
         var4.setTextSize((float)var2);
      }

      var2 = var5.getAdapterCameraTextColor();
      if (StyleUtils.checkStyleValidity(var2)) {
         var4.setTextColor(var2);
      }
   }
}

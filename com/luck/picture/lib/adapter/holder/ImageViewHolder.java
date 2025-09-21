package com.luck.picture.lib.adapter.holder;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.RelativeLayout.LayoutParams;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.StyleUtils;

public class ImageViewHolder extends BaseRecyclerMediaHolder {
   private final ImageView ivEditor;
   private final TextView tvMediaTag;

   public ImageViewHolder(View var1, PictureSelectionConfig var2) {
      super(var1, var2);
      this.tvMediaTag = (TextView)var1.findViewById(R.id.tv_media_tag);
      ImageView var10 = (ImageView)var1.findViewById(R.id.ivEditor);
      this.ivEditor = var10;
      SelectMainStyle var9 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
      int var3 = var9.getAdapterImageEditorResources();
      if (StyleUtils.checkStyleValidity(var3)) {
         var10.setImageResource(var3);
      }

      int[] var8 = var9.getAdapterImageEditorGravity();
      boolean var7 = StyleUtils.checkArrayValidity(var8);
      int var4 = 0;
      if (var7 && var10.getLayoutParams() instanceof LayoutParams) {
         ((LayoutParams)var10.getLayoutParams()).removeRule(12);

         for (int var6 : var8) {
            ((LayoutParams)this.ivEditor.getLayoutParams()).addRule(var6);
         }
      }

      int[] var11 = var9.getAdapterTagGravity();
      if (StyleUtils.checkArrayValidity(var11) && this.tvMediaTag.getLayoutParams() instanceof LayoutParams) {
         ((LayoutParams)this.tvMediaTag.getLayoutParams()).removeRule(21);
         ((LayoutParams)this.tvMediaTag.getLayoutParams()).removeRule(12);
         int var18 = var11.length;

         for (int var13 = var4; var13 < var18; var13++) {
            var4 = var11[var13];
            ((LayoutParams)this.tvMediaTag.getLayoutParams()).addRule(var4);
         }
      }

      var3 = var9.getAdapterTagBackgroundResources();
      if (StyleUtils.checkStyleValidity(var3)) {
         this.tvMediaTag.setBackgroundResource(var3);
      }

      var3 = var9.getAdapterTagTextSize();
      if (StyleUtils.checkSizeValidity(var3)) {
         this.tvMediaTag.setTextSize((float)var3);
      }

      var3 = var9.getAdapterTagTextColor();
      if (StyleUtils.checkStyleValidity(var3)) {
         this.tvMediaTag.setTextColor(var3);
      }
   }

   @Override
   public void bindData(LocalMedia var1, int var2) {
      super.bindData(var1, var2);
      if (var1.isEditorImage() && var1.isCut()) {
         this.ivEditor.setVisibility(0);
      } else {
         this.ivEditor.setVisibility(8);
      }

      this.tvMediaTag.setVisibility(0);
      if (PictureMimeType.isHasGif(var1.getMimeType())) {
         this.tvMediaTag.setText(this.mContext.getString(R.string.ps_gif_tag));
      } else if (PictureMimeType.isHasWebp(var1.getMimeType())) {
         this.tvMediaTag.setText(this.mContext.getString(R.string.ps_webp_tag));
      } else if (MediaUtils.isLongImage(var1.getWidth(), var1.getHeight())) {
         this.tvMediaTag.setText(this.mContext.getString(R.string.ps_long_chart));
      } else {
         this.tvMediaTag.setVisibility(8);
      }
   }
}

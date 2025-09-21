package com.luck.picture.lib.adapter.holder;

import android.content.Context;
import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout.LayoutParams;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.SelectMainStyle;
import com.luck.picture.lib.utils.StyleUtils;
import java.util.ArrayList;
import java.util.List;

public class PreviewGalleryAdapter extends Adapter<PreviewGalleryAdapter.ViewHolder> {
   private final boolean isBottomPreview;
   private PreviewGalleryAdapter.OnItemClickListener listener;
   private final List<LocalMedia> mData;
   private PreviewGalleryAdapter.OnItemLongClickListener mItemLongClickListener;

   public PreviewGalleryAdapter(boolean var1, List<LocalMedia> var2) {
      this.isBottomPreview = var1;
      this.mData = new ArrayList<>(var2);

      for (int var3 = 0; var3 < this.mData.size(); var3++) {
         LocalMedia var4 = this.mData.get(var3);
         var4.setGalleryEnabledMask(false);
         var4.setChecked(false);
      }
   }

   private int getCurrentPosition(LocalMedia var1) {
      for (int var2 = 0; var2 < this.mData.size(); var2++) {
         LocalMedia var3 = this.mData.get(var2);
         if (TextUtils.equals(var3.getPath(), var1.getPath()) || var3.getId() == var1.getId()) {
            return var2;
         }
      }

      return -1;
   }

   public void addGalleryData(LocalMedia var1) {
      int var2 = this.getLastCheckPosition();
      if (var2 != -1) {
         this.mData.get(var2).setChecked(false);
         this.notifyItemChanged(var2);
      }

      if (this.isBottomPreview && this.mData.contains(var1)) {
         var2 = this.getCurrentPosition(var1);
         var1 = this.mData.get(var2);
         var1.setGalleryEnabledMask(false);
         var1.setChecked(true);
         this.notifyItemChanged(var2);
      } else {
         var1.setChecked(true);
         this.mData.add(var1);
         this.notifyItemChanged(this.mData.size() - 1);
      }
   }

   public void clear() {
      this.mData.clear();
   }

   public List<LocalMedia> getData() {
      return this.mData;
   }

   public int getItemCount() {
      return this.mData.size();
   }

   public int getLastCheckPosition() {
      for (int var1 = 0; var1 < this.mData.size(); var1++) {
         if (this.mData.get(var1).isChecked()) {
            return var1;
         }
      }

      return -1;
   }

   public void isSelectMedia(LocalMedia var1) {
      int var2 = this.getLastCheckPosition();
      if (var2 != -1) {
         this.mData.get(var2).setChecked(false);
         this.notifyItemChanged(var2);
      }

      var2 = this.getCurrentPosition(var1);
      if (var2 != -1) {
         this.mData.get(var2).setChecked(true);
         this.notifyItemChanged(var2);
      }
   }

   public void onBindViewHolder(PreviewGalleryAdapter.ViewHolder var1, int var2) {
      LocalMedia var6 = this.mData.get(var2);
      Context var5 = var1.itemView.getContext();
      if (var6.isGalleryEnabledMask()) {
         var2 = R.color.ps_color_half_white;
      } else {
         var2 = R.color.ps_color_transparent;
      }

      ColorFilter var7 = StyleUtils.getColorFilter(var5, var2);
      boolean var4 = var6.isChecked();
      byte var3 = 8;
      if (var4 && var6.isGalleryEnabledMask()) {
         var1.viewBorder.setVisibility(0);
      } else {
         View var11 = var1.viewBorder;
         byte var9;
         if (var6.isChecked()) {
            var9 = 0;
         } else {
            var9 = 8;
         }

         var11.setVisibility(var9);
      }

      String var12 = var6.getPath();
      if (var6.isEditorImage() && !TextUtils.isEmpty(var6.getCutPath())) {
         var12 = var6.getCutPath();
         var1.ivEditor.setVisibility(0);
      } else {
         var1.ivEditor.setVisibility(8);
      }

      var1.ivImage.setColorFilter(var7);
      if (PictureSelectionConfig.imageEngine != null) {
         PictureSelectionConfig.imageEngine.loadGridImage(var1.itemView.getContext(), var12, var1.ivImage);
      }

      ImageView var13 = var1.ivPlay;
      byte var10 = var3;
      if (PictureMimeType.isHasVideo(var6.getMimeType())) {
         var10 = 0;
      }

      var13.setVisibility(var10);
      var1.itemView.setOnClickListener(new OnClickListener(this, var1, var6) {
         final PreviewGalleryAdapter this$0;
         final PreviewGalleryAdapter.ViewHolder val$holder;
         final LocalMedia val$item;

         {
            this.this$0 = var1;
            this.val$holder = var2;
            this.val$item = var3;
         }

         public void onClick(View var1) {
            if (this.this$0.listener != null) {
               this.this$0.listener.onItemClick(this.val$holder.getAbsoluteAdapterPosition(), this.val$item, var1);
            }
         }
      });
      var1.itemView.setOnLongClickListener(new OnLongClickListener(this, var1) {
         final PreviewGalleryAdapter this$0;
         final PreviewGalleryAdapter.ViewHolder val$holder;

         {
            this.this$0 = var1;
            this.val$holder = var2;
         }

         public boolean onLongClick(View var1) {
            if (this.this$0.mItemLongClickListener != null) {
               int var2 = this.val$holder.getAbsoluteAdapterPosition();
               this.this$0.mItemLongClickListener.onItemLongClick(this.val$holder, var2, var1);
            }

            return true;
         }
      });
   }

   public PreviewGalleryAdapter.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      var2 = InjectResourceSource.getLayoutResource(var1.getContext(), 9);
      LayoutInflater var3 = LayoutInflater.from(var1.getContext());
      if (var2 == 0) {
         var2 = R.layout.ps_preview_gallery_item;
      }

      return new PreviewGalleryAdapter.ViewHolder(var3.inflate(var2, var1, false));
   }

   public void removeGalleryData(LocalMedia var1) {
      int var2 = this.getCurrentPosition(var1);
      if (var2 != -1) {
         if (this.isBottomPreview) {
            this.mData.get(var2).setGalleryEnabledMask(true);
            this.notifyItemChanged(var2);
         } else {
            this.mData.remove(var2);
            this.notifyItemRemoved(var2);
         }
      }
   }

   public void setItemClickListener(PreviewGalleryAdapter.OnItemClickListener var1) {
      this.listener = var1;
   }

   public void setItemLongClickListener(PreviewGalleryAdapter.OnItemLongClickListener var1) {
      this.mItemLongClickListener = var1;
   }

   public interface OnItemClickListener {
      void onItemClick(int var1, LocalMedia var2, View var3);
   }

   public interface OnItemLongClickListener {
      void onItemLongClick(androidx.recyclerview.widget.RecyclerView.ViewHolder var1, int var2, View var3);
   }

   static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
      ImageView ivEditor;
      ImageView ivImage;
      ImageView ivPlay;
      View viewBorder;

      public ViewHolder(View var1) {
         super(var1);
         this.ivImage = (ImageView)var1.findViewById(R.id.ivImage);
         this.ivPlay = (ImageView)var1.findViewById(R.id.ivPlay);
         this.ivEditor = (ImageView)var1.findViewById(R.id.ivEditor);
         this.viewBorder = var1.findViewById(R.id.viewBorder);
         SelectMainStyle var3 = PictureSelectionConfig.selectorStyle.getSelectMainStyle();
         if (StyleUtils.checkStyleValidity(var3.getAdapterImageEditorResources())) {
            this.ivEditor.setImageResource(var3.getAdapterImageEditorResources());
         }

         if (StyleUtils.checkStyleValidity(var3.getAdapterPreviewGalleryFrameResource())) {
            this.viewBorder.setBackgroundResource(var3.getAdapterPreviewGalleryFrameResource());
         }

         int var2 = var3.getAdapterPreviewGalleryItemSize();
         if (StyleUtils.checkSizeValidity(var2)) {
            var1.setLayoutParams(new LayoutParams(var2, var2));
         }
      }
   }
}

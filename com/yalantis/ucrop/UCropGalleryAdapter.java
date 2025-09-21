package com.yalantis.ucrop;

import android.graphics.ColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.BlendModeColorFilterCompat;
import androidx.core.graphics.BlendModeCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import java.util.List;

public class UCropGalleryAdapter extends Adapter<UCropGalleryAdapter.ViewHolder> {
   private int currentSelectPosition;
   private final List<String> list;
   private UCropGalleryAdapter.OnItemClickListener listener;

   public UCropGalleryAdapter(List<String> var1) {
      this.list = var1;
   }

   public int getCurrentSelectPosition() {
      return this.currentSelectPosition;
   }

   public int getItemCount() {
      List var2 = this.list;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public void onBindViewHolder(UCropGalleryAdapter.ViewHolder var1, int var2) {
      String var3 = this.list.get(var2);
      if (UCropDevelopConfig.imageEngine != null) {
         UCropDevelopConfig.imageEngine.loadImage(var1.itemView.getContext(), var3, var1.mIvPhoto);
      }

      ColorFilter var4;
      if (this.currentSelectPosition == var2) {
         var1.mViewCurrentSelect.setVisibility(0);
         var4 = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(
            ContextCompat.getColor(var1.itemView.getContext(), R.color.ucrop_color_80), BlendModeCompat.SRC_ATOP
         );
      } else {
         var4 = BlendModeColorFilterCompat.createBlendModeColorFilterCompat(
            ContextCompat.getColor(var1.itemView.getContext(), R.color.ucrop_color_20), BlendModeCompat.SRC_ATOP
         );
         var1.mViewCurrentSelect.setVisibility(8);
      }

      var1.mIvPhoto.setColorFilter(var4);
      var1.itemView.setOnClickListener(new OnClickListener(this, var1) {
         final UCropGalleryAdapter this$0;
         final UCropGalleryAdapter.ViewHolder val$holder;

         {
            this.this$0 = var1;
            this.val$holder = var2;
         }

         public void onClick(View var1) {
            if (this.this$0.listener != null) {
               this.this$0.listener.onItemClick(this.val$holder.getAbsoluteAdapterPosition(), var1);
            }
         }
      });
   }

   public UCropGalleryAdapter.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return new UCropGalleryAdapter.ViewHolder(LayoutInflater.from(var1.getContext()).inflate(R.layout.ucrop_gallery_adapter_item, var1, false));
   }

   public void setCurrentSelectPosition(int var1) {
      this.currentSelectPosition = var1;
   }

   public void setOnItemClickListener(UCropGalleryAdapter.OnItemClickListener var1) {
      this.listener = var1;
   }

   public interface OnItemClickListener {
      void onItemClick(int var1, View var2);
   }

   public static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
      ImageView mIvPhoto;
      View mViewCurrentSelect;

      public ViewHolder(View var1) {
         super(var1);
         this.mIvPhoto = (ImageView)var1.findViewById(R.id.iv_photo);
         this.mViewCurrentSelect = var1.findViewById(R.id.view_current_select);
      }
   }
}

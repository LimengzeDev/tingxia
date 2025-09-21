package com.luck.picture.lib.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.interfaces.OnAlbumItemClickListener;
import com.luck.picture.lib.manager.SelectedManager;
import com.luck.picture.lib.style.AlbumWindowStyle;
import java.util.ArrayList;
import java.util.List;

public class PictureAlbumAdapter extends Adapter<PictureAlbumAdapter.ViewHolder> {
   private List<LocalMediaFolder> albumList;
   private OnAlbumItemClickListener onAlbumItemClickListener;

   public void bindAlbumData(List<LocalMediaFolder> var1) {
      this.albumList = new ArrayList<>(var1);
   }

   public List<LocalMediaFolder> getAlbumList() {
      Object var1 = this.albumList;
      if (var1 == null) {
         var1 = new ArrayList();
      }

      return (List<LocalMediaFolder>)var1;
   }

   public int getItemCount() {
      return this.albumList.size();
   }

   public void onBindViewHolder(PictureAlbumAdapter.ViewHolder var1, int var2) {
      LocalMediaFolder var6 = this.albumList.get(var2);
      String var7 = var6.getFolderName();
      int var4 = var6.getFolderTotalNum();
      String var8 = var6.getFirstImagePath();
      TextView var9 = var1.tvSelectTag;
      byte var3;
      if (var6.isSelectTag()) {
         var3 = 0;
      } else {
         var3 = 4;
      }

      var9.setVisibility(var3);
      LocalMediaFolder var10 = SelectedManager.getCurrentLocalMediaFolder();
      View var12 = var1.itemView;
      boolean var5;
      if (var10 != null && var6.getBucketId() == var10.getBucketId()) {
         var5 = true;
      } else {
         var5 = false;
      }

      var12.setSelected(var5);
      if (PictureMimeType.isHasAudio(var6.getFirstMimeType())) {
         var1.ivFirstImage.setImageResource(R.drawable.ps_audio_placeholder);
      } else if (PictureSelectionConfig.imageEngine != null) {
         PictureSelectionConfig.imageEngine.loadAlbumCover(var1.itemView.getContext(), var8, var1.ivFirstImage);
      }

      Context var11 = var1.itemView.getContext();
      var1.tvFolderName.setText(var11.getString(R.string.ps_camera_roll_num, new Object[]{var7, var4}));
      var1.itemView.setOnClickListener(new OnClickListener(this, var2, var6) {
         final PictureAlbumAdapter this$0;
         final LocalMediaFolder val$folder;
         final int val$position;

         {
            this.this$0 = var1;
            this.val$position = var2;
            this.val$folder = var3;
         }

         public void onClick(View var1) {
            if (this.this$0.onAlbumItemClickListener != null) {
               this.this$0.onAlbumItemClickListener.onItemClick(this.val$position, this.val$folder);
            }
         }
      });
   }

   public PictureAlbumAdapter.ViewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      var2 = InjectResourceSource.getLayoutResource(var1.getContext(), 6);
      LayoutInflater var3 = LayoutInflater.from(var1.getContext());
      if (var2 == 0) {
         var2 = R.layout.ps_album_folder_item;
      }

      return new PictureAlbumAdapter.ViewHolder(var3.inflate(var2, var1, false));
   }

   public void setOnIBridgeAlbumWidget(OnAlbumItemClickListener var1) {
      this.onAlbumItemClickListener = var1;
   }

   static class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
      ImageView ivFirstImage;
      TextView tvFolderName;
      TextView tvSelectTag;

      public ViewHolder(View var1) {
         super(var1);
         this.ivFirstImage = (ImageView)var1.findViewById(R.id.first_image);
         this.tvFolderName = (TextView)var1.findViewById(R.id.tv_folder_name);
         this.tvSelectTag = (TextView)var1.findViewById(R.id.tv_select_tag);
         AlbumWindowStyle var3 = PictureSelectionConfig.selectorStyle.getAlbumWindowStyle();
         int var2 = var3.getAlbumAdapterItemBackground();
         if (var2 != 0) {
            var1.setBackgroundResource(var2);
         }

         var2 = var3.getAlbumAdapterItemSelectStyle();
         if (var2 != 0) {
            this.tvSelectTag.setBackgroundResource(var2);
         }

         var2 = var3.getAlbumAdapterItemTitleColor();
         if (var2 != 0) {
            this.tvFolderName.setTextColor(var2);
         }

         var2 = var3.getAlbumAdapterItemTitleSize();
         if (var2 > 0) {
            this.tvFolderName.setTextSize((float)var2);
         }
      }
   }
}

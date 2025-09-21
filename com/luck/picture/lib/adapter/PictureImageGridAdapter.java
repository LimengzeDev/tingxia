package com.luck.picture.lib.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.holder.BaseRecyclerMediaHolder;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;

public class PictureImageGridAdapter extends Adapter<BaseRecyclerMediaHolder> {
   public static final int ADAPTER_TYPE_AUDIO = 4;
   public static final int ADAPTER_TYPE_CAMERA = 1;
   public static final int ADAPTER_TYPE_IMAGE = 2;
   public static final int ADAPTER_TYPE_VIDEO = 3;
   private boolean isDisplayCamera;
   private PictureImageGridAdapter.OnItemClickListener listener;
   private final PictureSelectionConfig mConfig;
   private final Context mContext;
   private ArrayList<LocalMedia> mData = new ArrayList<>();

   public PictureImageGridAdapter(Context var1, PictureSelectionConfig var2) {
      this.mConfig = var2;
      this.mContext = var1;
   }

   private int getItemResourceId(int var1) {
      if (var1 != 1) {
         if (var1 != 3) {
            if (var1 != 4) {
               var1 = InjectResourceSource.getLayoutResource(this.mContext, 3);
               if (var1 == 0) {
                  var1 = R.layout.ps_item_grid_image;
               }

               return var1;
            } else {
               var1 = InjectResourceSource.getLayoutResource(this.mContext, 5);
               if (var1 == 0) {
                  var1 = R.layout.ps_item_grid_audio;
               }

               return var1;
            }
         } else {
            var1 = InjectResourceSource.getLayoutResource(this.mContext, 4);
            if (var1 == 0) {
               var1 = R.layout.ps_item_grid_video;
            }

            return var1;
         }
      } else {
         return R.layout.ps_item_grid_camera;
      }
   }

   public ArrayList<LocalMedia> getData() {
      return this.mData;
   }

   public int getItemCount() {
      int var1;
      if (this.isDisplayCamera) {
         var1 = this.mData.size() + 1;
      } else {
         var1 = this.mData.size();
      }

      return var1;
   }

   public int getItemViewType(int var1) {
      boolean var3 = this.isDisplayCamera;
      if (var3 && var1 == 0) {
         return 1;
      } else {
         int var2 = var1;
         if (var3) {
            var2 = var1 - 1;
         }

         String var4 = this.mData.get(var2).getMimeType();
         if (PictureMimeType.isHasVideo(var4)) {
            return 3;
         } else {
            return PictureMimeType.isHasAudio(var4) ? 4 : 2;
         }
      }
   }

   public boolean isDataEmpty() {
      boolean var1;
      if (this.mData.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDisplayCamera() {
      return this.isDisplayCamera;
   }

   public void notifyItemPositionChanged(int var1) {
      this.notifyItemChanged(var1);
   }

   public void onBindViewHolder(BaseRecyclerMediaHolder var1, int var2) {
      if (this.getItemViewType(var2) == 1) {
         var1.itemView.setOnClickListener(new OnClickListener(this) {
            final PictureImageGridAdapter this$0;

            {
               this.this$0 = var1;
            }

            public void onClick(View var1) {
               if (this.this$0.listener != null) {
                  this.this$0.listener.openCameraClick();
               }
            }
         });
      } else {
         int var3 = var2;
         if (this.isDisplayCamera) {
            var3 = var2 - 1;
         }

         var1.bindData(this.mData.get(var3), var3);
         var1.setOnItemClickListener(this.listener);
      }
   }

   public BaseRecyclerMediaHolder onCreateViewHolder(ViewGroup var1, int var2) {
      return BaseRecyclerMediaHolder.generate(var1, var2, this.getItemResourceId(var2), this.mConfig);
   }

   public void setDataAndDataSetChanged(ArrayList<LocalMedia> var1) {
      if (var1 != null) {
         this.mData = var1;
         this.notifyDataSetChanged();
      }
   }

   public void setDisplayCamera(boolean var1) {
      this.isDisplayCamera = var1;
   }

   public void setOnItemClickListener(PictureImageGridAdapter.OnItemClickListener var1) {
      this.listener = var1;
   }

   public interface OnItemClickListener {
      void onItemClick(View var1, int var2, LocalMedia var3);

      void onItemLongClick(View var1, int var2);

      int onSelected(View var1, int var2, LocalMedia var3);

      void openCameraClick();
   }
}

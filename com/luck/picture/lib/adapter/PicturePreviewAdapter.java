package com.luck.picture.lib.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.holder.BasePreviewHolder;
import com.luck.picture.lib.adapter.holder.PreviewAudioHolder;
import com.luck.picture.lib.adapter.holder.PreviewVideoHolder;
import com.luck.picture.lib.config.InjectResourceSource;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.LinkedHashMap;
import java.util.List;

public class PicturePreviewAdapter extends Adapter<BasePreviewHolder> {
   private List<LocalMedia> mData;
   private final LinkedHashMap<Integer, BasePreviewHolder> mHolderCache = new LinkedHashMap<>();
   private BasePreviewHolder.OnPreviewEventListener onPreviewEventListener;

   public void destroy() {
      for (Integer var2 : this.mHolderCache.keySet()) {
         BasePreviewHolder var3 = this.mHolderCache.get(var2);
         if (var3 instanceof PreviewVideoHolder) {
            ((PreviewVideoHolder)var3).releaseVideo();
         } else if (var3 instanceof PreviewAudioHolder) {
            ((PreviewAudioHolder)var3).releaseAudio();
         }
      }
   }

   public BasePreviewHolder getCurrentHolder(int var1) {
      return this.mHolderCache.get(var1);
   }

   public LocalMedia getItem(int var1) {
      return var1 > this.mData.size() ? null : this.mData.get(var1);
   }

   public int getItemCount() {
      List var2 = this.mData;
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getItemViewType(int var1) {
      if (PictureMimeType.isHasVideo(this.mData.get(var1).getMimeType())) {
         return 2;
      } else {
         return PictureMimeType.isHasAudio(this.mData.get(var1).getMimeType()) ? 3 : 1;
      }
   }

   public void onBindViewHolder(BasePreviewHolder var1, int var2) {
      var1.setOnPreviewEventListener(this.onPreviewEventListener);
      LocalMedia var3 = this.getItem(var2);
      this.mHolderCache.put(Integer.valueOf(var2), var1);
      var1.bindData(var3, var2);
   }

   public BasePreviewHolder onCreateViewHolder(ViewGroup var1, int var2) {
      if (var2 == 2) {
         int var5 = InjectResourceSource.getLayoutResource(var1.getContext(), 8);
         if (var5 == 0) {
            var5 = R.layout.ps_preview_video;
         }

         return BasePreviewHolder.generate(var1, var2, var5);
      } else if (var2 == 3) {
         int var4 = InjectResourceSource.getLayoutResource(var1.getContext(), 10);
         if (var4 == 0) {
            var4 = R.layout.ps_preview_audio;
         }

         return BasePreviewHolder.generate(var1, var2, var4);
      } else {
         int var3 = InjectResourceSource.getLayoutResource(var1.getContext(), 7);
         if (var3 == 0) {
            var3 = R.layout.ps_preview_image;
         }

         return BasePreviewHolder.generate(var1, var2, var3);
      }
   }

   public void onViewAttachedToWindow(BasePreviewHolder var1) {
      super.onViewAttachedToWindow(var1);
      var1.onViewAttachedToWindow();
   }

   public void onViewDetachedFromWindow(BasePreviewHolder var1) {
      super.onViewDetachedFromWindow(var1);
      var1.onViewDetachedFromWindow();
   }

   public void setData(List<LocalMedia> var1) {
      this.mData = var1;
   }

   public void setOnPreviewEventListener(BasePreviewHolder.OnPreviewEventListener var1) {
      this.onPreviewEventListener = var1;
   }

   public void setVideoPlayButtonUI(int var1) {
      BasePreviewHolder var2 = this.getCurrentHolder(var1);
      if (var2 instanceof PreviewVideoHolder) {
         PreviewVideoHolder var3 = (PreviewVideoHolder)var2;
         if (var3.ivPlayButton.getVisibility() == 8) {
            var3.ivPlayButton.setVisibility(0);
         }
      }
   }

   public void startAutoVideoPlay(int var1) {
      BasePreviewHolder var2 = this.getCurrentHolder(var1);
      if (var2 instanceof PreviewVideoHolder) {
         ((PreviewVideoHolder)var2).startPlay();
      }
   }
}

package com.listendown.music.ui.adapter

import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.listendown.music.data.BannerData
import com.makeramen.roundedimageview.RoundedImageView
import com.nmmedit.protect.NativeUtil
import com.youth.banner.adapter.BannerAdapter

class HomeBannerAdapter(datas: List<BannerData>) : BannerAdapter(var1) {
   @JvmStatic
   fun {
      NativeUtil.classes2Init0(766);
   }


   public open fun onBindView(holder: com.listendown.music.ui.adapter.HomeBannerAdapter.BannerViewHolder, data: BannerData, position: Int, size: Int) {
   }

   public open fun onCreateHolder(parent: ViewGroup, viewType: Int): com.listendown.music.ui.adapter.HomeBannerAdapter.BannerViewHolder {
   }

   class BannerViewHolder(itemView: View) : ViewHolder(var1) {
      public final val down: TextView
      public final val icon: RoundedImageView
      public final val itemView: View
      public final val ivCover: ImageView
      public final val subTitle: TextView
      public final val title: TextView
      public final val tvAd: TextView

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(707);
      }

      init {
         this.itemView = var1;
         var var2: View = var1.findViewById(2131362184);
         this.icon = var2 as RoundedImageView;
         var2 = var1.findViewById(2131362699);
         this.title = var2 as TextView;
         var2 = var1.findViewById(2131362620);
         this.subTitle = var2 as TextView;
         var2 = var1.findViewById(2131362046);
         this.down = var2 as TextView;
         var2 = var1.findViewById(2131362240);
         this.ivCover = var2 as ImageView;
         var1 = var1.findViewById(2131362728);
         this.tvAd = var1 as TextView;
      }
   }
}

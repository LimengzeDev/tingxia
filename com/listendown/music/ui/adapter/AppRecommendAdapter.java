package com.listendown.music.ui.adapter

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.nmmedit.protect.NativeUtil
import java.util.ArrayList

class AppRecommendAdapter(context: Context) : Adapter<AppRecommendAdapter.AppRecommendViewHolder> {
   public final val context: Context
   public final val list: ArrayList<com.listendown.music.ui.adapter.AppRecommendAdapter.Item>

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(566);
   }

   init {
      this.context = var1;
      this.list = new ArrayList<>();
   }

   @JvmStatic
   fun `onBindViewHolder$lambda-0`(var0: AppRecommendAdapter, var1: AppRecommendAdapter.Item, var2: View)

   public fun addData(item: com.listendown.music.ui.adapter.AppRecommendAdapter.Item) {
   }

   public fun addData(list: ArrayList<com.listendown.music.ui.adapter.AppRecommendAdapter.Item>) {
   }

   public open fun getItemCount(): Int {
   }

   public open fun onBindViewHolder(holder: com.listendown.music.ui.adapter.AppRecommendAdapter.AppRecommendViewHolder, position: Int) {
   }

   public open fun onCreateViewHolder(parent: ViewGroup, viewType: Int): com.listendown.music.ui.adapter.AppRecommendAdapter.AppRecommendViewHolder {
   }

   class AppRecommendViewHolder(itemView: View) : ViewHolder(var1) {
      public final val ivIcon: ImageView
      public final val root: FrameLayout
      public final val tvDownload: TextView
      public final val tvInfo: TextView
      public final val tvInfo2: TextView
      public final val tvTitle: TextView

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(148);
      }

      init {
         var var2: View = var1.findViewById(2131362518);
         this.root = var2 as FrameLayout;
         var2 = var1.findViewById(2131362247);
         this.ivIcon = var2 as ImageView;
         var2 = var1.findViewById(2131362758);
         this.tvTitle = var2 as TextView;
         var2 = var1.findViewById(2131362742);
         this.tvInfo = var2 as TextView;
         var2 = var1.findViewById(2131362743);
         this.tvInfo2 = var2 as TextView;
         var1 = var1.findViewById(2131362739);
         this.tvDownload = var1 as TextView;
      }
   }

   data class Item(imageUrl: String, title: String, info: String, introduce: String, downloadUrl: String) {
      public final val downloadUrl: String
      public final val imageUrl: String
      public final val info: String
      public final val introduce: String
      public final val title: String

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(657);
      }

      init {
         this.imageUrl = var1;
         this.title = var2;
         this.info = var3;
         this.introduce = var4;
         this.downloadUrl = var5;
      }

      public operator fun component1(): String {
      }

      public operator fun component2(): String {
      }

      public operator fun component3(): String {
      }

      public operator fun component4(): String {
      }

      public operator fun component5(): String {
      }

      public fun copy(imageUrl: String, title: String, info: String, introduce: String, downloadUrl: String): com.listendown.music.ui.adapter.AppRecommendAdapter.Item {
      }

      public override operator fun equals(other: Any?): Boolean {
      }

      public override fun hashCode(): Int {
      }

      public override fun toString(): String {
      }
   }
}

package com.listendown.music.ui.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.listendown.music.entity.kuWoSongList.KuWoSongListItem;
import com.nmmedit.protect.NativeUtil;

public class HomeKuWoSongListAdapter extends BaseQuickAdapter<KuWoSongListItem, BaseViewHolder> {
   private static final String TAG = "HomeListAdapter";
   private final Context context;

   static {
      NativeUtil.classes2Init0(217);
   }

   public HomeKuWoSongListAdapter(Context var1) {
      super(2131558543);
      this.context = var1;
   }

   private native float dp2px(float var1);

   public native void clear();

   protected native void convert(BaseViewHolder var1, KuWoSongListItem var2);

   public final native int dp(int var1);

   public native int getDefItemCount();

   public native void onAttachedToRecyclerView(RecyclerView var1);

   public native void onBindViewHolder(BaseViewHolder var1, int var2);

   public native String secToTime(int var1);

   public native String unitFormat(int var1);
}

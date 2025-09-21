package com.listendown.music.ui.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.listendown.music.entity.music.Music;
import com.nmmedit.protect.NativeUtil;

public class WhiteNoiseListAdapter extends BaseQuickAdapter<Music, BaseViewHolder> {
   private static final String TAG = "WhiteNoiseListAdapter";
   private final Context context;

   static {
      NativeUtil.classes2Init0(1030);
   }

   public WhiteNoiseListAdapter(Context var1) {
      super(2131558554);
      this.context = var1;
   }

   public native void clear();

   protected native void convert(BaseViewHolder var1, Music var2);

   public native int getDefItemCount();

   public native String secToTime(int var1);

   public native String unitFormat(int var1);
}

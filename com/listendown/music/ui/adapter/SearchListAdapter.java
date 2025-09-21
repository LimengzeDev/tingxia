package com.listendown.music.ui.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.listendown.music.entity.music.Music;
import com.nmmedit.protect.NativeUtil;

public class SearchListAdapter extends BaseQuickAdapter<Music, BaseViewHolder> {
   private static final String TAG = "SearchListAdapter";
   private final Context context;

   static {
      NativeUtil.classes2Init0(305);
   }

   public SearchListAdapter(Context var1) {
      super(2131558561);
      this.context = var1;
   }

   private native float dp2px(float var1);

   public native void clear();

   protected native void convert(BaseViewHolder var1, Music var2);

   public final native int dp(int var1);

   public native int getDefItemCount();
}

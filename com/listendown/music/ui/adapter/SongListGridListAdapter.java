package com.listendown.music.ui.adapter;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.nmmedit.protect.NativeUtil;

public class SongListGridListAdapter extends BaseQuickAdapter<SongListGridListAdapter.SongListItem, BaseViewHolder> {
   private static final String TAG = "HomeListAdapter";
   private final Context context;
   private boolean isShowPlayIcon = true;

   static {
      NativeUtil.classes2Init0(668);
   }

   public SongListGridListAdapter(Context var1) {
      super(2131558558);
      this.context = var1;
   }

   private native float dp2px(float var1);

   public native void clear();

   protected native void convert(BaseViewHolder var1, SongListGridListAdapter.SongListItem var2);

   public final native int dp(int var1);

   public native int getDefItemCount();

   public native void onBindViewHolder(BaseViewHolder var1, int var2);

   public native void setShowPlayIcon(boolean var1);

   public static class SongListItem {
      public String id = "";
      public String img = "";
      public String info;
      public String listencnt;
      public String title;
      public String url = "";

      public SongListItem() {
         this.title = "";
         this.info = "";
         this.listencnt = "";
      }
   }
}

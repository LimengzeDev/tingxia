package com.listendown.music.dialog.playPageMenuDialog;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.nmmedit.protect.NativeUtil;

public class PlayPageMenuAdapter extends BaseQuickAdapter<PlayPageMenuAdapter.Item, BaseViewHolder> {
   private static final String TAG = "HomeListAdapter";

   static {
      NativeUtil.classes2Init0(722);
   }

   public PlayPageMenuAdapter() {
      super(2131558548);
   }

   private native float dp2px(float var1);

   public native void clear();

   protected native void convert(BaseViewHolder var1, PlayPageMenuAdapter.Item var2);

   public final native int dp(int var1);

   public native int getDefItemCount();

   public native void onBindViewHolder(BaseViewHolder var1, int var2);

   public static class Item {
      public int resId;
      public String title;

      public Item(String var1, int var2) {
         this.title = var1;
         this.resId = var2;
      }
   }
}

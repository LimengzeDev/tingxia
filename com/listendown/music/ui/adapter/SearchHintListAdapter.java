package com.listendown.music.ui.adapter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.nmmedit.protect.NativeUtil;

public class SearchHintListAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
   static {
      NativeUtil.classes2Init0(389);
   }

   public SearchHintListAdapter() {
      super(2131558562);
   }

   public native void clear();

   protected native void convert(BaseViewHolder var1, String var2);

   public native int getDefItemCount();
}

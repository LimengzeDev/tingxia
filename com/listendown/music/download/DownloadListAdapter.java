package com.listendown.music.download;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.nmmedit.protect.NativeUtil;

public class DownloadListAdapter extends BaseQuickAdapter<TasksManagerModel, BaseViewHolder> {
   private static final String TAG = "MListAdapter2";
   private boolean isAllSelect = false;

   static {
      NativeUtil.classes2Init0(582);
   }

   public DownloadListAdapter() {
      super(2131558557);
   }

   private native float dp2px(float var1);

   public static native String toTimeText(String var0);

   public native void clear();

   protected native void convert(BaseViewHolder var1, TasksManagerModel var2);

   public final native int dp(int var1);

   public native int getDefItemCount();

   public native boolean isAllSelect();

   public native boolean isChecked(int var1);

   public native void selectAll(boolean var1);

   public native void setChecked(int var1, boolean var2);
}

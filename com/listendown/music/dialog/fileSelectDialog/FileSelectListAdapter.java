package com.listendown.music.dialog.fileSelectDialog;

import android.content.Context;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.nmmedit.protect.NativeUtil;

public class FileSelectListAdapter extends BaseQuickAdapter<FileSelectListAdapter.FileSelectHolder, BaseViewHolder> {
   private static final String TAG = "FileSelectListAdapter";
   private Context context;

   static {
      NativeUtil.classes2Init0(224);
   }

   public FileSelectListAdapter(Context var1) {
      super(2131558541);
      this.context = var1;
   }

   public native void clear();

   protected native void convert(BaseViewHolder var1, FileSelectListAdapter.FileSelectHolder var2);

   public native int getDefItemCount();

   public static class FileSelectHolder {
      public String FileName;
      public String dirName = "";
      public boolean isSelect;
      public String path;

      public FileSelectHolder() {
         this.FileName = "";
         this.isSelect = false;
         this.path = "";
      }
   }
}

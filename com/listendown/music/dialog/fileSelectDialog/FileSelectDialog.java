package com.listendown.music.dialog.fileSelectDialog;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.BottomPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.ArrayList;
import java.util.List;

public class FileSelectDialog {
   private static final String TAG = "FileSelectDialog";
   private final FileSelectDialog.CommentPopup commentPopup;
   private final Context context;
   private View root;
   private BasePopupView xp;

   static {
      NativeUtil.classes2Init0(703);
   }

   public FileSelectDialog(Context var1) {
      this.context = var1;
      this.commentPopup = new FileSelectDialog.CommentPopup(var1);
   }

   public native void dismiss();

   public native void setOnItemChildClickListener(FileSelectDialog.OnItemChildClickListener var1);

   public native void setOnItemClickListener(FileSelectDialog.OnItemClickListener var1);

   public native void setOnStartScan(FileSelectDialog.OnStartScanListener var1);

   public native void show();

   public static class CommentPopup extends BottomPopupView {
      private FileSelectListAdapter adapter;
      private CheckBox allCheckBox;
      private final Context context;
      private List<FileSelectListAdapter.FileSelectHolder> fileList = new ArrayList<>();
      private ImageView img_back;
      private String nowPath;
      private FileSelectDialog.OnItemChildClickListener onItemChildClickListener;
      private FileSelectDialog.OnItemClickListener onItemClickListener;
      private FileSelectDialog.OnStartScanListener onStartScanListener;
      private TextView tv_now_path;

      static {
         NativeUtil.classes2Init0(910);
      }

      public CommentPopup(Context var1) {
         super(var1);
         this.context = var1;
      }

      public static native int DaoZhaoText(String var0, String var1, int var2);

      public static native void TextArraySort(String[] var0);

      private native void allSelect(boolean var1);

      private native void backDir();

      private native void browseDir(String var1);

      public static native String findFileKeyword(String var0, String var1);

      private native String getSdCardPath();

      @Override
      protected native int getImplLayoutId();

      @Override
      protected native void onCreate();

      public native boolean onKeyDown(int var1, KeyEvent var2);

      public native void setOnItemChildClickListener(FileSelectDialog.OnItemChildClickListener var1);

      public native void setOnItemClickListener(FileSelectDialog.OnItemClickListener var1);

      public native void setOnStartScan(FileSelectDialog.OnStartScanListener var1);
   }

   public static class Data {
      String content;
      String title = "";

      public Data() {
         this.content = "";
      }
   }

   public interface OnItemChildClickListener {
      void onItemChildClick(BaseQuickAdapter<?, ?> var1, View var2, int var3);
   }

   public interface OnItemClickListener {
      void onItemClick(BaseQuickAdapter<?, ?> var1, View var2, int var3);
   }

   public interface OnStartScanListener {
      void onOnStartScan(ArrayList<String> var1);
   }
}

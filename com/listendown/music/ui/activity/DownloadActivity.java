package com.listendown.music.ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.listendown.music.download.DownloadListAdapter;
import com.listendown.music.download.TaskItemViewHolder;
import com.listendown.music.download.TasksManagerModel;
import com.listendown.music.ui.base.MusicBaseActivity;
import com.listendown.music.widget.RecyclerViewEmptySupport;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloadSampleListener;
import com.nmmedit.protect.NativeUtil;

public class DownloadActivity extends MusicBaseActivity implements OnClickListener {
   private static final String TAG = "DownloadActivity";
   private DownloadActivity.TaskItemAdapter adapter;
   private DownloadListAdapter checkAdapter;
   private ImageView img_dx;
   private ImageView img_dx2;
   private ImageView img_setting;
   boolean isAllChecked;
   private boolean isCheckState = false;
   private ImageButton ivDelete;
   private ImageButton ivShare;
   public LinearLayout lin_Layout;
   private LinearLayout llAllSelect;
   private LinearLayout ll_all_play;
   private Context mContext;
   private String mParam1;
   private String mParam2;
   private RadioButton radioButton;
   private RecyclerViewEmptySupport recyclerView;
   private RecyclerViewEmptySupport recyclerView2;
   private ImageView returnn;
   private TextView tvDelete;
   private TextView tvShare;

   static {
      NativeUtil.classes2Init0(196);
   }

   public DownloadActivity() {
      this.isAllChecked = false;
   }

   public static native void deleteDataBaseTaskById(int var0);

   private native void downloadMenu(TasksManagerModel var1, TaskItemViewHolder var2);

   public static native boolean downloadTaskIsExist(String var0);

   public static native String getDownloadDataBaseTimeById(int var0);

   private native void initDownloader();

   private native void initView();

   private native void setDownloadAdapter();

   public static native void upDownloadDataBaseSizeById(int var0, String var1);

   public native void batchSelect();

   public native boolean isCheckState();

   public native void onBackPressed();

   public native void onClick(View var1);

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onMenuItemClick(MenuItem var1);

   public native void postNotifyDataChanged();

   private class TaskItemAdapter extends Adapter<TaskItemViewHolder> {
      private static final int TYPE_EMPTY = 2;
      public static final int TYPE_FOOTER = -2;
      public static final int TYPE_HEADER = -1;
      private static final int TYPE_ITEM = 1;
      private int footIndex;
      private int footViewTag;
      private SparseArray<View> footViews;
      private int headIndex;
      private int headViewTag;
      private SparseArray<View> headViews;
      private boolean showEmptyView;
      private final OnClickListener taskActionOnClickListener;
      public FileDownloadListener taskDownloadListener;
      private final OnLongClickListener taskOnLongClickListener;
      final DownloadActivity this$0;

      static {
         NativeUtil.classes2Init0(639);
      }

      public TaskItemAdapter(DownloadActivity var1) {
         this.this$0 = var1;
         this.showEmptyView = false;
         this.headViewTag = 0;
         this.footViewTag = 0;
         this.headIndex = 0;
         this.footIndex = 0;
         this.taskDownloadListener = new FileDownloadSampleListener(this) {
            final DownloadActivity.TaskItemAdapter this$1;

            static {
               NativeUtil.classes2Init0(575);
            }

            {
               this.this$1 = var1;
            }

            private native TaskItemViewHolder checkCurrentHolder(BaseDownloadTask var1);

            @Override
            protected native void completed(BaseDownloadTask var1);

            @Override
            protected native void connected(BaseDownloadTask var1, String var2, boolean var3, int var4, int var5);

            @Override
            protected native void error(BaseDownloadTask var1, Throwable var2);

            @Override
            protected native void paused(BaseDownloadTask var1, int var2, int var3);

            @Override
            protected native void pending(BaseDownloadTask var1, int var2, int var3);

            @Override
            protected native void progress(BaseDownloadTask var1, int var2, int var3);

            @Override
            protected native void started(BaseDownloadTask var1);
         };
         this.taskOnLongClickListener = new OnLongClickListener(this) {
            final DownloadActivity.TaskItemAdapter this$1;

            static {
               NativeUtil.classes2Init0(577);
            }

            {
               this.this$1 = var1;
            }

            public native boolean onLongClick(View var1);
         };
         this.taskActionOnClickListener = new DownloadActivity$TaskItemAdapter$$ExternalSyntheticLambda0(this);
         Log.d("DownloadActivity", "TaskItemAdapter:");
      }

      private native void AllPlay();

      private native float dp2px(float var1);

      private native View getEmptyView(ViewGroup var1);

      private native void playMusic(int var1);

      public native void deleteTask(TaskItemViewHolder var1);

      public final native int dp(int var1);

      public native int getItemCount();

      public native int getItemViewType(int var1);

      public native void onBindViewHolder(TaskItemViewHolder var1, int var2);

      public native TaskItemViewHolder onCreateViewHolder(ViewGroup var1, int var2);

      public native void showEmptyView(boolean var1);

      public native void startTask(TaskItemViewHolder var1);
   }
}

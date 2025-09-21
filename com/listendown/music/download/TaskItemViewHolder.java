package com.listendown.music.download;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.nmmedit.protect.NativeUtil;

public class TaskItemViewHolder extends ViewHolder {
   private static final String TAG = "TaskItemViewHolder";
   public int id;
   public ImageView img_select;
   public ImageView ivCover;
   public ImageButton ivMenu;
   public int position;
   public LinearLayout root;
   public TextView taskActionBtn;
   public ImageView taskImage;
   public TextView taskNameTv;
   public ProgressBar taskPb;
   public TextView taskStatusTv;
   public TextView tasksize;

   static {
      NativeUtil.classes2Init0(302);
   }

   public TaskItemViewHolder(View var1) {
      super(var1);
      this.assignViews();
      Log.d("TaskItemViewHolder", "TaskItemViewHolder itemView");
   }

   private native View findViewById(int var1);

   public static native TaskItemViewHolder get(Context var0, ViewGroup var1, int var2);

   public native void assignViews();

   public native void setChecked(boolean var1);

   public native void update(int var1, int var2);

   public native void updateDownloaded(long var1);

   public native void updateDownloaded(String var1);

   public native void updateDownloading(int var1, long var2, long var4, int var6);

   public native void updateNotDownloaded(int var1, long var2, long var4);
}

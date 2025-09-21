package com.listendown.music.download;

import android.util.SparseArray;
import com.listendown.music.entity.music.Music;
import com.listendown.music.ui.activity.DownloadActivity;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadConnectListener;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloadSampleListener;
import com.nmmedit.protect.NativeUtil;
import java.lang.ref.WeakReference;
import java.util.List;

public class TasksManager {
   static final boolean $assertionsDisabled = false;
   private static final String TAG = "TasksManager";
   private final TasksManagerDBController dbController;
   private FileDownloadConnectListener listener;
   private List<TasksManagerModel> modelList;
   public FileDownloadListener taskDownloadListener = new FileDownloadSampleListener(this) {
      final TasksManager this$0;

      static {
         NativeUtil.classes2Init0(339);
      }

      {
         this.this$0 = var1;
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
   private final SparseArray<BaseDownloadTask> taskSparseArray = new SparseArray();

   static {
      NativeUtil.classes2Init0(341);
   }

   private TasksManager() {
      TasksManagerDBController var1 = new TasksManagerDBController();
      this.dbController = var1;
      this.modelList = var1.getAllTasks();
   }

   public static native String FilteringIllegalText(String var0);

   private native boolean addLike(Music var1, String var2, String var3);

   private native void addLocal(BaseDownloadTask var1);

   public static native TasksManager getImpl();

   private native void registerServiceConnectionListener(WeakReference<DownloadActivity> var1);

   private native void unregisterServiceConnectionListener();

   public native TasksManagerModel addTask(String var1, String var2);

   public native TasksManagerModel addTask(String var1, String var2, String var3);

   public native void addTaskForViewHolder(BaseDownloadTask var1);

   public native TasksManagerModel get(int var1);

   public native TasksManagerModel getById(int var1);

   public native List<TasksManagerModel> getModelList();

   public native long getSoFar(int var1);

   public native int getStatus(int var1, String var2);

   public native int getTaskCounts();

   public native long getTotal(int var1);

   public native void initDemo();

   public native boolean isDownloaded(int var1);

   public native boolean isReady();

   public native void onCreate(WeakReference<DownloadActivity> var1);

   public native void onDestroy();

   public native void releaseTask();

   public native void removeTask(int var1);

   public native void removeTaskForViewHolder(int var1);

   public native void upDataModelList();

   public native void updateViewHolder(int var1, TaskItemViewHolder var2);

   private static final class HolderClass {
      private static final TasksManager INSTANCE = new TasksManager();
   }
}

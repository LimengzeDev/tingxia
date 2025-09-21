package com.listendown.music.download;

import android.database.sqlite.SQLiteDatabase;
import com.listendown.music.app.App;
import com.nmmedit.protect.NativeUtil;
import java.util.List;

public class TasksManagerDBController {
   public static final String TABLE_NAME = "tasksmanger";
   private final SQLiteDatabase db = new TasksManagerDBOpenHelper(App.getContext()).getWritableDatabase();

   static {
      NativeUtil.classes2Init0(739);
   }

   public native TasksManagerModel addTask(String var1, String var2, String var3);

   public native List<TasksManagerModel> getAllTasks();
}

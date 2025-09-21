package com.listendown.music.download;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.nmmedit.protect.NativeUtil;

public class TasksManagerDBOpenHelper extends SQLiteOpenHelper {
   public static final String DATABASE_NAME = "tasksmanager.db";
   public static final int DATABASE_VERSION = 2;

   static {
      NativeUtil.classes2Init0(724);
   }

   public TasksManagerDBOpenHelper(Context var1) {
      super(var1, "tasksmanager.db", null, 2);
   }

   public native void onCreate(SQLiteDatabase var1);

   public native void onUpgrade(SQLiteDatabase var1, int var2, int var3);
}

package com.listendown.music.download;

import android.content.ContentValues;
import com.nmmedit.protect.NativeUtil;

public class TasksManagerModel {
   public static final String FILESIZE = "fileSize";
   public static final String ID = "id";
   public static final String NAME = "name";
   public static final String PATH = "path";
   public static final String TIME = "time";
   public static final String URL = "url";
   private String fileSize;
   private int id;
   public boolean isChecked = false;
   private String name;
   private String path;
   private String time;
   private String url;

   static {
      NativeUtil.classes2Init0(187);
   }

   public native String getFileSize();

   public native int getId();

   public native String getName();

   public native String getPath();

   public native String getTime();

   public native String getUrl();

   public native boolean isChecked();

   public native void setChecked(boolean var1);

   public native void setFileSize(String var1);

   public native void setId(int var1);

   public native void setName(String var1);

   public native void setPath(String var1);

   public native void setTime(String var1);

   public native void setUrl(String var1);

   public native ContentValues toContentValues();
}

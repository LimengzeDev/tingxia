package com.danikula.videocache.sourcestorage;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.danikula.videocache.Preconditions;
import com.danikula.videocache.SourceInfo;

class DatabaseSourceInfoStorage extends SQLiteOpenHelper implements SourceInfoStorage {
   private static final String[] ALL_COLUMNS = new String[]{"_id", "url", "length", "mime"};
   private static final String COLUMN_ID = "_id";
   private static final String COLUMN_LENGTH = "length";
   private static final String COLUMN_MIME = "mime";
   private static final String COLUMN_URL = "url";
   private static final String CREATE_SQL = "CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);";
   private static final String TABLE = "SourceInfo";

   DatabaseSourceInfoStorage(Context var1) {
      super(var1, "AndroidVideoCache.db", null, 1);
      Preconditions.checkNotNull(var1);
   }

   private ContentValues convert(SourceInfo var1) {
      ContentValues var2 = new ContentValues();
      var2.put("url", var1.url);
      var2.put("length", var1.length);
      var2.put("mime", var1.mime);
      return var2;
   }

   private SourceInfo convert(Cursor var1) {
      return new SourceInfo(
         var1.getString(var1.getColumnIndexOrThrow("url")),
         var1.getLong(var1.getColumnIndexOrThrow("length")),
         var1.getString(var1.getColumnIndexOrThrow("mime"))
      );
   }

   @Override
   public SourceInfo get(String var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = null;

      Cursor var2;
      try {
         var2 = this.getReadableDatabase().query("SourceInfo", ALL_COLUMNS, "url=?", new String[]{var1}, null, null, null);
      } finally {
         ;
      }

      var10 = (SourceInfo)var3;
      label86:
      if (var2 != null) {
         try {
            if (var2.moveToFirst()) {
               var10 = this.convert(var2);
               break label86;
            }
         } finally {
            if (var2 != null) {
               var2.close();
            }

            throw var10;
         }

         var10 = (SourceInfo)var3;
      }

      if (var2 != null) {
         var2.close();
      }

      return var10;
   }

   public void onCreate(SQLiteDatabase var1) {
      Preconditions.checkNotNull(var1);
      var1.execSQL("CREATE TABLE SourceInfo (_id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,url TEXT NOT NULL,mime TEXT,length INTEGER);");
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      throw new IllegalStateException("Should not be called. There is no any migration");
   }

   @Override
   public void put(String var1, SourceInfo var2) {
      Preconditions.checkAllNotNull(var1, var2);
      boolean var3;
      if (this.get(var1) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      ContentValues var4 = this.convert(var2);
      if (var3) {
         this.getWritableDatabase().update("SourceInfo", var4, "url=?", new String[]{var1});
      } else {
         this.getWritableDatabase().insert("SourceInfo", null, var4);
      }
   }

   @Override
   public void release() {
      this.close();
   }
}

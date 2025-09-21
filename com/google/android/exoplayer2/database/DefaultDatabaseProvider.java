package com.google.android.exoplayer2.database;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public final class DefaultDatabaseProvider implements DatabaseProvider {
   private final SQLiteOpenHelper sqliteOpenHelper;

   public DefaultDatabaseProvider(SQLiteOpenHelper var1) {
      this.sqliteOpenHelper = var1;
   }

   @Override
   public SQLiteDatabase getReadableDatabase() {
      return this.sqliteOpenHelper.getReadableDatabase();
   }

   @Override
   public SQLiteDatabase getWritableDatabase() {
      return this.sqliteOpenHelper.getWritableDatabase();
   }
}

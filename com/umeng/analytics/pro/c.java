package com.umeng.analytics.pro;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import java.io.File;

class c extends ContextWrapper {
   private String a;

   public c(Context var1, String var2) {
      super(var1);
      this.a = var2;
   }

   public File getDatabasePath(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.a);
      var2.append(var1);
      File var3 = new File(var2.toString());
      if (!var3.getParentFile().exists() && !var3.getParentFile().isDirectory()) {
         var3.getParentFile().mkdirs();
      }

      return var3;
   }

   public SQLiteDatabase openOrCreateDatabase(String var1, int var2, CursorFactory var3) {
      return SQLiteDatabase.openDatabase(this.getDatabasePath(var1).getAbsolutePath(), var3, 268435472);
   }

   public SQLiteDatabase openOrCreateDatabase(String var1, int var2, CursorFactory var3, DatabaseErrorHandler var4) {
      return SQLiteDatabase.openDatabase(this.getDatabasePath(var1).getAbsolutePath(), var3, 268435472);
   }
}

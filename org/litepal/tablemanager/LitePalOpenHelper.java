package org.litepal.tablemanager;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import org.litepal.LitePalApplication;
import org.litepal.Operator;
import org.litepal.parser.LitePalAttr;
import org.litepal.tablemanager.callback.DatabaseListener;
import org.litepal.util.SharedUtil;

class LitePalOpenHelper extends SQLiteOpenHelper {
   public static final String TAG = "LitePalHelper";

   LitePalOpenHelper(Context var1, String var2, CursorFactory var3, int var4) {
      super(var1, var2, var3, var4);
   }

   LitePalOpenHelper(String var1, int var2) {
      this(LitePalApplication.getContext(), var1, null, var2);
   }

   public void onCreate(SQLiteDatabase var1) {
      Generator.create(var1);
      DatabaseListener var2 = Operator.getDBListener();
      if (var2 != null) {
         LitePalApplication.sHandler.post(new Runnable(this, var2) {
            final LitePalOpenHelper this$0;
            final DatabaseListener val$listener;

            {
               this.this$0 = var1;
               this.val$listener = var2;
            }

            @Override
            public void run() {
               this.val$listener.onCreate();
            }
         });
      }
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      Generator.upgrade(var1);
      SharedUtil.updateVersion(LitePalAttr.getInstance().getExtraKeyName(), var3);
      DatabaseListener var4 = Operator.getDBListener();
      if (var4 != null) {
         LitePalApplication.sHandler.post(new Runnable(this, var4, var2, var3) {
            final LitePalOpenHelper this$0;
            final DatabaseListener val$listener;
            final int val$newVersion;
            final int val$oldVersion;

            {
               this.this$0 = var1;
               this.val$listener = var2;
               this.val$oldVersion = var3;
               this.val$newVersion = var4;
            }

            @Override
            public void run() {
               this.val$listener.onUpgrade(this.val$oldVersion, this.val$newVersion);
            }
         });
      }
   }
}

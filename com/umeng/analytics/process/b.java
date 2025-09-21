package com.umeng.analytics.process;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.text.TextUtils;
import com.umeng.analytics.pro.h;
import java.io.File;

class b extends SQLiteOpenHelper {
   b(Context var1, String var2, CursorFactory var3, int var4) {
      super(var1, var2, var3, var4);
   }

   static b a(Context var0, String var1) {
      String var2 = b(var0, var1);
      "_main_".equals(var1);
      return new b(var0, var2, null, 1);
   }

   public static String a(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(h.b(var0));
      var1.append("subprocess/");
      return var1.toString();
   }

   private void a(SQLiteDatabase var1) {
      try {
         var1.execSQL(
            "create table if not exists __et_p(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __pn TEXT, __av TEXT, __vc TEXT)"
         );
      } catch (SQLException var2) {
      }
   }

   public static String b(Context var0, String var1) {
      String var2 = var1;
      if (TextUtils.isEmpty(var1)) {
         var2 = "_main_";
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(h.b(var0));
      var5.append("subprocess/");
      var1 = var5.toString();
      if ("_main_".equals(var2)) {
         var1 = h.b(var0);
      }

      File var3 = new File(var1);
      if (!var3.exists()) {
         var3.mkdirs();
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append("ua_%s.db");
      return String.format(var4.toString(), var2);
   }

   public void onCreate(SQLiteDatabase var1) {
      this.a(var1);
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
   }
}

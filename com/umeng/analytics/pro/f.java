package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import android.text.TextUtils;

class f extends SQLiteOpenHelper {
   private static Context b;
   private String a;

   private f(Context var1, String var2, CursorFactory var3, int var4) {
      String var5 = var2;
      if (TextUtils.isEmpty(var2)) {
         var5 = "ua.db";
      }

      super(var1, var5, var3, var4);
      this.a = null;
      this.a();
   }

   private f(Context var1, String var2, String var3, CursorFactory var4, int var5) {
      this(new c(var1, var2), var3, var4, var5);
   }

   public static f a(Context var0) {
      if (b == null) {
         b = var0.getApplicationContext();
      }

      return f.a.a;
   }

   private void a(SQLiteDatabase var1) {
      try {
         this.a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
         var1.execSQL("create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
      } catch (SQLException var2) {
      }
   }

   private void a(SQLiteDatabase var1, String var2) {
      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("DROP TABLE IF EXISTS ");
         var3.append(var2);
         var1.execSQL(var3.toString());
      } catch (SQLException var4) {
      }
   }

   private void b(SQLiteDatabase var1) {
      try {
         this.a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)";
         var1.execSQL("create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER, __av TEXT, __vc TEXT)");
      } catch (SQLException var2) {
      }
   }

   private void c(SQLiteDatabase var1) {
      try {
         this.a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
         var1.execSQL(
            "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)"
         );
      } catch (SQLException var2) {
      }
   }

   private void d(SQLiteDatabase var1) {
      try {
         this.a = "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)";
         var1.execSQL(
            "create table if not exists __is(id INTEGER primary key autoincrement, __ii TEXT unique, __e TEXT, __sp TEXT, __pp TEXT, __av TEXT, __vc TEXT)"
         );
      } catch (SQLException var2) {
      }
   }

   private void e(SQLiteDatabase var1) {
      if (!h.a(var1, "__sd", "__av")) {
         h.a(var1, "__sd", "__sp", "TEXT");
         h.a(var1, "__sd", "__pp", "TEXT");
         h.a(var1, "__sd", "__av", "TEXT");
         h.a(var1, "__sd", "__vc", "TEXT");
      }

      if (!h.a(var1, "__et", "__av")) {
         h.a(var1, "__et", "__av", "TEXT");
         h.a(var1, "__et", "__vc", "TEXT");
      }

      if (!h.a(var1, "__er", "__av")) {
         h.a(var1, "__er", "__av", "TEXT");
         h.a(var1, "__er", "__vc", "TEXT");
      }
   }

   private void f(SQLiteDatabase var1) {
      this.a(var1, "__sd");
      this.a(var1, "__et");
      this.a(var1, "__er");
      this.a();
   }

   public void a() {
      try {
         SQLiteDatabase var1 = this.getWritableDatabase();
         if (!h.a("__sd", var1)) {
            this.c(var1);
         }

         if (!h.a("__is", var1)) {
            this.d(var1);
         }

         if (!h.a("__et", var1)) {
            this.b(var1);
         }

         if (!h.a("__er", var1)) {
            this.a(var1);
         }
      } catch (Exception var2) {
      }
   }

   public void onCreate(SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:64)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:70)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:266)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:359)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.<init>(IfStatement.java:77)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.isHead(IfStatement.java:190)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.detectStatement(DomHelper.java:775)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findSimpleStatements(DomHelper.java:704)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:439)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:184)
      //
      // Bytecode:
      // 00: aload 1
      // 01: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 04: aload 0
      // 05: aload 1
      // 06: invokespecial com/umeng/analytics/pro/f.c (Landroid/database/sqlite/SQLiteDatabase;)V
      // 09: aload 0
      // 0a: aload 1
      // 0b: invokespecial com/umeng/analytics/pro/f.d (Landroid/database/sqlite/SQLiteDatabase;)V
      // 0e: aload 0
      // 0f: aload 1
      // 10: invokespecial com/umeng/analytics/pro/f.b (Landroid/database/sqlite/SQLiteDatabase;)V
      // 13: aload 0
      // 14: aload 1
      // 15: invokespecial com/umeng/analytics/pro/f.a (Landroid/database/sqlite/SQLiteDatabase;)V
      // 18: aload 1
      // 19: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 1c: aload 1
      // 1d: ifnull 3d
      // 20: aload 1
      // 21: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 24: goto 3d
      // 27: astore 2
      // 28: aload 1
      // 29: ifnull 3d
      // 2c: goto 20
      // 2f: astore 2
      // 30: getstatic com/umeng/analytics/pro/f.b Landroid/content/Context;
      // 33: invokestatic com/umeng/analytics/pro/h.a (Landroid/content/Context;)V
      // 36: aload 1
      // 37: ifnull 3d
      // 3a: goto 20
      // 3d: return
      // 3e: astore 2
      // 3f: aload 1
      // 40: ifnull 47
      // 43: aload 1
      // 44: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 47: aload 2
      // 48: athrow
      // 49: astore 1
      // 4a: goto 3d
      // 4d: astore 1
      // 4e: goto 47
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      if (var3 > var2 && var2 == 1) {
         try {
            this.e(var1);
         } catch (Exception var6) {
            try {
               this.e(var1);
            } catch (Exception var5) {
               this.f(var1);
            }
         }
      }
   }

   private static class a {
      private static final f a = new f(f.b, h.b(f.b), "ua.db", null, 2);
   }
}

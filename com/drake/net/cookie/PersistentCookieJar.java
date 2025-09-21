package com.drake.net.cookie

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import java.io.Closeable
import java.util.ArrayList
import okhttp3.Cookie
import okhttp3.CookieJar
import okhttp3.HttpUrl
import okhttp3.Cookie.Companion

class PersistentCookieJar(context: Context, dbName: String) : CookieJar {
   public final val context: Context
   public final val dbName: String
   private final var sqlHelper: SQLiteOpenHelper

   init {
      this.context = var1;
      this.dbName = var2;
      this.sqlHelper = new SQLiteOpenHelper(var1, var2) {
         {
            super(var1, var2, null, 1);
         }

         public void onCreate(SQLiteDatabase var1) {
            var1.execSQL("CREATE TABLE IF NOT EXISTS cookies (url TEXT, name TEXT, cookie TEXT, PRIMARY KEY(url, name))");
         }

         public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
            if (var1 != null) {
               var1.execSQL("DROP TABLE IF EXISTS cookies");
            }
         }
      };
   }

   public fun addAll(url: HttpUrl, cookies: List<Cookie>) {
      var var3: SQLiteDatabase = this.sqlHelper.getWritableDatabase();

      for (Cookie var5 : var2) {
         if (var5.expiresAt() > System.currentTimeMillis()) {
            var var4: ContentValues = new ContentValues();
            var4.put("url", var1.host());
            var4.put("name", var5.name());
            var4.put("cookie", var5.toString());
            var3.replace("cookies", null, var4);
         }
      }
   }

   public fun clear() {
      this.sqlHelper.getWritableDatabase().delete("cookies", null, null);
   }

   public fun getAll(url: HttpUrl): List<Cookie> {
      label55: {
         var var3: SQLiteDatabase = this.sqlHelper.getWritableDatabase();
         var var2: Closeable = var3.rawQuery("SELECT * FROM cookies WHERE url = ?", new java.lang.String[]{var1.host()}) as Closeable;

         var var39: java.util.List;
         label56: {
            var var10000: java.lang.Throwable;
            label51: {
               var var4: Cursor;
               try {
                  var4 = var2 as Cursor;
                  var39 = new ArrayList();
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label51;
               }

               while (true) {
                  var var40: Cookie;
                  try {
                     if (!var4.moveToNext()) {
                        break label56;
                     }

                     var var6: java.lang.String = var4.getString(var4.getColumnIndex("cookie"));
                     var var7: Companion = Cookie.Companion;
                     var40 = var7.parse(var1, var6);
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break;
                  }

                  if (var40 != null) {
                     try {
                        if (var40.expiresAt() > System.currentTimeMillis()) {
                           var39.add(var40);
                           continue;
                        }
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break;
                     }

                     try {
                        var3.delete("cookies", "url = ? AND name = ?", new java.lang.String[]{var1.host(), var40.name()});
                     } catch (java.lang.Throwable var9) {
                        var10000 = var9;
                        break;
                     }
                  }
               }
            }

            var var38: java.lang.Throwable = var10000;

            try {
               throw var38;
            } catch (java.lang.Throwable var8) {
               CloseableKt.closeFinally(var2, var10000);
            }
         }

         CloseableKt.closeFinally(var2, null);
         return var39;
      }
   }

   public open fun loadForRequest(url: HttpUrl): List<Cookie> {
      return this.getAll(var1);
   }

   public fun remove(url: HttpUrl) {
      this.sqlHelper.getWritableDatabase().delete("cookies", "url = ?", new java.lang.String[]{var1.host()});
   }

   public fun remove(url: HttpUrl, cookieName: String) {
      this.sqlHelper.getWritableDatabase().delete("cookies", "url = ? AND name = ?", new java.lang.String[]{var1.host(), var2});
   }

   public open fun saveFromResponse(url: HttpUrl, cookies: List<Cookie>) {
      this.addAll(var1, var2);
   }
}

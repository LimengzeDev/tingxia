package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteDatabase.CursorFactory;
import com.umeng.commonsdk.debug.UMRTLog;

public class am extends SQLiteOpenHelper {
   private static final Object b = new Object();
   private static am c;
   private static final String d = "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)";
   private static final String e = "DROP TABLE IF EXISTS stf";
   private static final String f = "DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)";
   private final Context a;

   private am(Context var1, String var2, CursorFactory var3, int var4) {
      super(var1, var2, var3, var4);
      this.a = var1;
   }

   public static final int a() {
      return 1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static am a(Context var0) {
      Object var1 = b;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (c == null) {
               am var2 = new am(var0, "umeng_zero_cache.db", null, 1);
               c = var2;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            am var16 = c;
            // $VF: monitorexit
            return var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   private void a(SQLiteDatabase var1) {
      try {
         var1.execSQL("DROP TABLE IF EXISTS stf");
         var1.execSQL(
            "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)"
         );
      } catch (SQLException var2) {
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void b(SQLiteDatabase var1) {
      try {
         try {
            var1.execSQL(
               "CREATE TABLE IF NOT EXISTS stf(_id INTEGER PRIMARY KEY AUTOINCREMENT, _tp TEXT, _hd TEXT, _bd TEXT, _ts TEXT, _uuid TEXT, _re1 TEXT, _re2 TEXT)"
            );
            return;
         } catch (SQLiteDatabaseCorruptException var5) {
         }
      } catch (Throwable var6) {
         StringBuilder var2 = new StringBuilder();
         var2.append("--->>> [有状态]创建二级缓存数据库失败: ");
         var2.append(var6.getMessage());
         UMRTLog.e("MobclickRT", var2.toString());
         return;
      }

      this.a(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d() {
      label152: {
         SQLiteDatabase var3;
         try {
            var3 = this.getWritableDatabase();
         } catch (Throwable var23) {
            boolean var10001 = false;
            return;
         }

         if (var3 != null) {
            boolean var1;
            try {
               var1 = var3.isOpen();
            } catch (Throwable var22) {
               boolean var24 = false;
               return;
            }

            if (var1) {
               try {
                  var3.execSQL("DELETE FROM stf WHERE _id IN( SELECT _id FROM stf ORDER BY _id LIMIT 1)");
               } finally {
                  if (var3 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var21) {
                        boolean var25 = false;
                        return;
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Cursor a(String var1, String[] var2, String var3, String[] var4, String var5, String var6, String var7, String var8) {
      Object var10 = null;

      SQLiteDatabase var11;
      try {
         var11 = this.getWritableDatabase();
      } catch (Throwable var17) {
         boolean var10001 = false;
         return (Cursor)var10;
      }

      if (var11 == null) {
         return (Cursor)var10;
      } else {
         Cursor var9 = (Cursor)var10;

         try {
            if (var11.isOpen()) {
               var9 = var11.query(var1, var2, var3, var4, var5, var6, var7, var8);
            }

            return var9;
         } catch (Throwable var16) {
            boolean var18 = false;
            return (Cursor)var10;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public an a(String var1) {
      Object var3 = null;
      Object var4 = null;
      boolean var22 = false /* VF: Semaphore variable */;

      Cursor var2;
      label196: {
         label201: {
            label202: {
               try {
                  var22 = true;
                  var2 = this.a(var1, new String[]{"_uuid", "_tp", "_hd", "_bd", "_re1", "_re2"}, null, null, null, null, null, "1");
                  var22 = false;
               } finally {
                  if (var22) {
                     var2 = null;
                     var27 = (an)var3;
                     break label202;
                  }
               }

               var27 = (an)var4;
               if (var2 == null) {
                  break label201;
               }

               var27 = (an)var4;

               try {
                  if (!var2.moveToFirst()) {
                     break label201;
                  }

                  var27 = new an();
               } finally {
                  ;
               }

               label190:
               try {
                  var27.a = var2.getString(0);
                  var27.b = var2.getString(1);
                  var3 = var2.getString(2);
                  var4 = var2.getString(3);
                  var27.c = i.a(this.a).d((String)var3);
                  var27.d = i.a(this.a).d((String)var4);
                  var27.e = var2.getString(4);
                  var27.f = var2.getString(5);
                  break label201;
               } finally {
                  break label190;
               }
            }

            boolean var9 = false /* VF: Semaphore variable */;

            try {
               var9 = true;
               this.d();
               var9 = false;
            } finally {
               if (var9) {
                  if (var2 != null) {
                     var2.close();
                  }
               }
            }

            if (var2 == null) {
               return var27;
            }
            break label196;
         }

         if (var2 == null) {
            return var27;
         }
      }

      var2.close();
      return var27;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(String var1, ContentValues var2) {
      label152: {
         SQLiteDatabase var4;
         try {
            var4 = this.getWritableDatabase();
         } catch (Throwable var24) {
            boolean var10001 = false;
            return;
         }

         if (var4 != null) {
            boolean var3;
            try {
               var3 = var4.isOpen();
            } catch (Throwable var23) {
               boolean var25 = false;
               return;
            }

            if (var3) {
               try {
                  var4.beginTransaction();
                  var4.insert(var1, null, var2);
                  var4.setTransactionSuccessful();
                  UMRTLog.e("MobclickRT", "--->>> [有状态]插入二级缓存数据记录 成功。");
               } finally {
                  if (var4 != null) {
                     try {
                        var4.endTransaction();
                        var4.close();
                     } catch (Throwable var22) {
                        boolean var26 = false;
                        return;
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   public void a(String var1, String var2) {
      this.a(var1, "_uuid=?", new String[]{var2});
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(String var1, String var2, String[] var3) {
      label152: {
         SQLiteDatabase var5;
         try {
            var5 = this.getWritableDatabase();
         } catch (Throwable var25) {
            boolean var10001 = false;
            return;
         }

         if (var5 != null) {
            boolean var4;
            try {
               var4 = var5.isOpen();
            } catch (Throwable var24) {
               boolean var26 = false;
               return;
            }

            if (var4) {
               try {
                  var5.beginTransaction();
                  var5.delete(var1, var2, var3);
                  var5.setTransactionSuccessful();
               } finally {
                  if (var5 != null) {
                     try {
                        var5.endTransaction();
                        var5.close();
                     } catch (Throwable var23) {
                        boolean var27 = false;
                        return;
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      SQLiteDatabase var1;
      try {
         var1 = this.getWritableDatabase();
      } catch (Throwable var7) {
         boolean var10001 = false;
         return;
      }

      if (var1 != null) {
         try {
            if (var1.isOpen()) {
               var1.close();
            }
         } catch (Throwable var6) {
            boolean var8 = false;
            return;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean b(String var1) {
      Object var7 = null;
      Cursor var3 = null;
      Object var6 = null;

      SQLiteDatabase var5;
      try {
         var5 = this.getWritableDatabase();
      } finally {
         ;
      }

      label286: {
         Cursor var4;
         label280: {
            int var2;
            label287: {
               label292: {
                  var4 = (Cursor)var7;
                  label276:
                  if (var5 != null) {
                     var3 = (Cursor)var6;
                     var4 = (Cursor)var7;

                     try {
                        if (!var5.isOpen()) {
                           break label276;
                        }
                     } catch (Throwable var27) {
                        boolean var10001 = false;
                        break label292;
                     }

                     var3 = (Cursor)var6;

                     try {
                        var4 = var5.query(var1, null, null, null, null, null, null, null);
                     } catch (Throwable var26) {
                        boolean var30 = false;
                        break label292;
                     }
                  }

                  if (var4 == null) {
                     break label280;
                  }

                  var3 = var4;

                  label266:
                  try {
                     var2 = var4.getCount();
                     break label287;
                  } catch (Throwable var25) {
                     boolean var31 = false;
                     break label266;
                  }
               }

               var28 = var5;
               if (var3 != null) {
                  var3.close();
               }

               if (var5 == null) {
                  return false;
               }
               break label286;
            }

            if (var2 > 0) {
               if (var4 != null) {
                  var4.close();
               }

               if (var5 != null) {
                  var5.close();
               }

               return true;
            }
         }

         if (var4 != null) {
            var4.close();
         }

         if (var5 == null) {
            return false;
         }

         var28 = var5;
      }

      var28.close();
      return false;
   }

   public boolean c() {
      return !this.b("stf");
   }

   public void onCreate(SQLiteDatabase var1) {
      this.b(var1);
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
   }
}

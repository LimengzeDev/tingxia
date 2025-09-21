package org.litepal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.litepal.crud.DeleteHandler;
import org.litepal.crud.LitePalSupport;
import org.litepal.crud.SaveHandler;
import org.litepal.crud.async.AverageExecutor;
import org.litepal.crud.async.CountExecutor;
import org.litepal.crud.async.FindExecutor;
import org.litepal.crud.async.FindMultiExecutor;
import org.litepal.crud.async.SaveExecutor;
import org.litepal.crud.async.UpdateOrDeleteExecutor;
import org.litepal.parser.LitePalAttr;
import org.litepal.parser.LitePalParser;
import org.litepal.tablemanager.Connector;
import org.litepal.tablemanager.callback.DatabaseListener;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;
import org.litepal.util.SharedUtil;
import org.litepal.util.cipher.CipherUtil;

public class Operator {
   private static DatabaseListener dbListener = null;
   private static Handler handler = new Handler(Looper.getMainLooper());

   public static void aesKey(String var0) {
      CipherUtil.aesKey = var0;
   }

   public static double average(Class<?> var0, String var1) {
      return average(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1);
   }

   public static double average(String param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 4
      // 04: aload 4
      // 06: monitorenter
      // 07: new org/litepal/FluentQuery
      // 0a: astore 5
      // 0c: aload 5
      // 0e: invokespecial org/litepal/FluentQuery.<init> ()V
      // 11: aload 5
      // 13: aload 0
      // 14: aload 1
      // 15: invokevirtual org/litepal/FluentQuery.average (Ljava/lang/String;Ljava/lang/String;)D
      // 18: dstore 2
      // 19: aload 4
      // 1b: monitorexit
      // 1c: dload 2
      // 1d: dreturn
      // 1e: astore 0
      // 1f: aload 4
      // 21: monitorexit
      // 22: aload 0
      // 23: athrow
   }

   @Deprecated
   public static AverageExecutor averageAsync(Class<?> var0, String var1) {
      return averageAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1);
   }

   @Deprecated
   public static AverageExecutor averageAsync(String var0, String var1) {
      AverageExecutor var2 = new AverageExecutor();
      var2.submit(
         new Runnable(var0, var1, var2) {
            final String val$column;
            final AverageExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$column = var2;
               this.val$executor = var3;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var3 = LitePalSupport.class;
               synchronized (var3){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     double var1 = Operator.average(this.val$tableName, this.val$column);
                     if (this.val$executor.getListener() != null) {
                        Handler var5 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final double val$average;

                           {
                              this.this$0 = var1;
                              this.val$average = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$average);
                           }
                        };
                        var5.post(var4);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var19 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var18 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var18;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var20 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var2;
   }

   public static void beginTransaction() {
      getDatabase().beginTransaction();
   }

   public static int count(Class<?> var0) {
      return count(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())));
   }

   public static int count(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: new org/litepal/FluentQuery
      // 08: astore 3
      // 09: aload 3
      // 0a: invokespecial org/litepal/FluentQuery.<init> ()V
      // 0d: aload 3
      // 0e: aload 0
      // 0f: invokevirtual org/litepal/FluentQuery.count (Ljava/lang/String;)I
      // 12: istore 1
      // 13: aload 2
      // 14: monitorexit
      // 15: iload 1
      // 16: ireturn
      // 17: astore 0
      // 18: aload 2
      // 19: monitorexit
      // 1a: aload 0
      // 1b: athrow
   }

   @Deprecated
   public static CountExecutor countAsync(Class<?> var0) {
      return countAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())));
   }

   @Deprecated
   public static CountExecutor countAsync(String var0) {
      CountExecutor var1 = new CountExecutor();
      var1.submit(
         new Runnable(var0, var1) {
            final CountExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$executor = var2;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.count(this.val$tableName);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$count;

                           {
                              this.this$0 = var1;
                              this.val$count = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$count);
                           }
                        };
                        var4.post(var3);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int delete(Class<?> var0, long var1) {
      Class<LitePalSupport> var4 = LitePalSupport.class;
      synchronized (var4){} // $VF: monitorenter 

      int var3;
      label160: {
         Throwable var10000;
         label155: {
            SQLiteDatabase var5;
            try {
               var5 = Connector.getDatabase();
               var5.beginTransaction();
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label155;
            }

            try {
               DeleteHandler var6 = new DeleteHandler(var5);
               var3 = var6.onDelete(var0, var1);
               var5.setTransactionSuccessful();
               break label160;
            } finally {
               label149:
               try {
                  var5.endTransaction();
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var36 = false;
                  break label149;
               }
            }
         }

         while (true) {
            Throwable var35 = var10000;

            try {
               // $VF: monitorexit
               throw var35;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var37 = false;
               continue;
            }
         }
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int deleteAll(Class<?> var0, String... var1) {
      Class<LitePalSupport> var3 = LitePalSupport.class;
      synchronized (var3){} // $VF: monitorenter 

      int var2;
      label160: {
         Throwable var10000;
         label155: {
            SQLiteDatabase var4;
            try {
               var4 = Connector.getDatabase();
               var4.beginTransaction();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label155;
            }

            try {
               DeleteHandler var5 = new DeleteHandler(var4);
               var2 = var5.onDeleteAll(var0, var1);
               var4.setTransactionSuccessful();
               break label160;
            } finally {
               label149:
               try {
                  var4.endTransaction();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var35 = false;
                  break label149;
               }
            }
         }

         while (true) {
            Throwable var34 = var10000;

            try {
               // $VF: monitorexit
               throw var34;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var36 = false;
               continue;
            }
         }
      }

      // $VF: monitorexit
      return var2;
   }

   public static int deleteAll(String param0, String... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new org/litepal/crud/DeleteHandler
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 0f: invokespecial org/litepal/crud/DeleteHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 12: aload 4
      // 14: aload 0
      // 15: aload 1
      // 16: invokevirtual org/litepal/crud/DeleteHandler.onDeleteAll (Ljava/lang/String;[Ljava/lang/String;)I
      // 19: istore 2
      // 1a: aload 3
      // 1b: monitorexit
      // 1c: iload 2
      // 1d: ireturn
      // 1e: astore 0
      // 1f: aload 3
      // 20: monitorexit
      // 21: aload 0
      // 22: athrow
   }

   @Deprecated
   public static UpdateOrDeleteExecutor deleteAllAsync(Class<?> var0, String... var1) {
      UpdateOrDeleteExecutor var2 = new UpdateOrDeleteExecutor();
      var2.submit(
         new Runnable(var0, var1, var2) {
            final String[] val$conditions;
            final UpdateOrDeleteExecutor val$executor;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$conditions = var2;
               this.val$executor = var3;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.deleteAll(this.val$modelClass, this.val$conditions);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$rowsAffected;

                           {
                              this.this$0 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$rowsAffected);
                           }
                        };
                        var3.post(var4);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var2;
   }

   @Deprecated
   public static UpdateOrDeleteExecutor deleteAllAsync(String var0, String... var1) {
      UpdateOrDeleteExecutor var2 = new UpdateOrDeleteExecutor();
      var2.submit(
         new Runnable(var0, var1, var2) {
            final String[] val$conditions;
            final UpdateOrDeleteExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$conditions = var2;
               this.val$executor = var3;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.deleteAll(this.val$tableName, this.val$conditions);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$rowsAffected;

                           {
                              this.this$0 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$rowsAffected);
                           }
                        };
                        var4.post(var3);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var2;
   }

   @Deprecated
   public static UpdateOrDeleteExecutor deleteAsync(Class<?> var0, long var1) {
      UpdateOrDeleteExecutor var3 = new UpdateOrDeleteExecutor();
      var3.submit(
         new Runnable(var0, var1, var3) {
            final UpdateOrDeleteExecutor val$executor;
            final long val$id;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$id = var2;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.delete(this.val$modelClass, this.val$id);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$rowsAffected;

                           {
                              this.this$0 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$rowsAffected);
                           }
                        };
                        var4.post(var3);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean deleteDatabase(String var0) {
      Class<LitePalSupport> var3 = LitePalSupport.class;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label602: {
         label597: {
            try {
               if (!TextUtils.isEmpty(var0)) {
                  break label597;
               }

               // $VF: monitorexit
            } catch (Throwable var115) {
               var10000 = var115;
               boolean var10001 = false;
               break label602;
            }

            try {
               return false;
            } catch (Throwable var114) {
               var10000 = var114;
               boolean var122 = false;
               break label602;
            }
         }

         String var2 = var0;

         try {
            if (!var0.endsWith(".db")) {
               StringBuilder var121 = new StringBuilder();
               var121.append(var0);
               var121.append(".db");
               var2 = var121.toString();
            }
         } catch (Throwable var113) {
            var10000 = var113;
            boolean var123 = false;
            break label602;
         }

         boolean var120;
         label603: {
            try {
               File var116 = LitePalApplication.getContext().getDatabasePath(var2);
               if (var116.exists()) {
                  var120 = var116.delete();
                  break label603;
               }
            } catch (Throwable var112) {
               var10000 = var112;
               boolean var124 = false;
               break label602;
            }

            try {
               StringBuilder var117 = new StringBuilder();
               var117.append(LitePalApplication.getContext().getExternalFilesDir(""));
               var117.append("/databases/");
               String var4 = var117.toString();
               StringBuilder var5 = new StringBuilder();
               var5.append(var4);
               var5.append(var2);
               File var118 = new File(var5.toString());
               var120 = var118.delete();
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var125 = false;
               break label602;
            }

            if (var120) {
               try {
                  removeVersionInSharedPreferences(var2);
                  Connector.clearLitePalOpenHelperInstance();
               } catch (Throwable var110) {
                  var10000 = var110;
                  boolean var126 = false;
                  break label602;
               }
            }

            try {
               // $VF: monitorexit
               return var120;
            } catch (Throwable var109) {
               var10000 = var109;
               boolean var127 = false;
               break label602;
            }
         }

         if (var120) {
            try {
               removeVersionInSharedPreferences(var2);
               Connector.clearLitePalOpenHelperInstance();
            } catch (Throwable var108) {
               var10000 = var108;
               boolean var128 = false;
               break label602;
            }
         }

         label564:
         try {
            // $VF: monitorexit
            return var120;
         } catch (Throwable var107) {
            var10000 = var107;
            boolean var129 = false;
            break label564;
         }
      }

      while (true) {
         Throwable var119 = var10000;

         try {
            // $VF: monitorexit
            throw var119;
         } catch (Throwable var106) {
            var10000 = var106;
            boolean var130 = false;
            continue;
         }
      }
   }

   public static void endTransaction() {
      getDatabase().endTransaction();
   }

   public static <T> T find(Class<T> var0, long var1) {
      return find(var0, var1, false);
   }

   public static <T> T find(Class<T> param0, long param1, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 4
      // 04: aload 4
      // 06: monitorenter
      // 07: new org/litepal/crud/QueryHandler
      // 0a: astore 5
      // 0c: aload 5
      // 0e: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 11: invokespecial org/litepal/crud/QueryHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 14: aload 5
      // 16: aload 0
      // 17: lload 1
      // 18: iload 3
      // 19: invokevirtual org/litepal/crud/QueryHandler.onFind (Ljava/lang/Class;JZ)Ljava/lang/Object;
      // 1c: astore 0
      // 1d: aload 4
      // 1f: monitorexit
      // 20: aload 0
      // 21: areturn
      // 22: astore 0
      // 23: aload 4
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
   }

   public static <T> List<T> findAll(Class<T> param0, boolean param1, long... param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new org/litepal/crud/QueryHandler
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 0f: invokespecial org/litepal/crud/QueryHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 12: aload 4
      // 14: aload 0
      // 15: iload 1
      // 16: aload 2
      // 17: invokevirtual org/litepal/crud/QueryHandler.onFindAll (Ljava/lang/Class;Z[J)Ljava/util/List;
      // 1a: astore 0
      // 1b: aload 3
      // 1c: monitorexit
      // 1d: aload 0
      // 1e: areturn
      // 1f: astore 0
      // 20: aload 3
      // 21: monitorexit
      // 22: aload 0
      // 23: athrow
   }

   public static <T> List<T> findAll(Class<T> var0, long... var1) {
      return findAll(var0, false, var1);
   }

   @Deprecated
   public static <T> FindMultiExecutor<T> findAllAsync(Class<T> var0, boolean var1, long... var2) {
      FindMultiExecutor var3 = new FindMultiExecutor();
      var3.submit(
         new Runnable(var0, var1, var2, var3) {
            final FindMultiExecutor val$executor;
            final long[] val$ids;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$isEager = var2;
               this.val$ids = var3;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     List var4 = Operator.findAll(this.val$modelClass, this.val$isEager, this.val$ids);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var4) {
                           final <unrepresentable> this$0;
                           final List val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var3.post(var2);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   @Deprecated
   public static <T> FindMultiExecutor<T> findAllAsync(Class<T> var0, long... var1) {
      return findAllAsync(var0, false, var1);
   }

   @Deprecated
   public static <T> FindExecutor<T> findAsync(Class<T> var0, long var1) {
      return findAsync(var0, var1, false);
   }

   @Deprecated
   public static <T> FindExecutor<T> findAsync(Class<T> var0, long var1, boolean var3) {
      FindExecutor var4 = new FindExecutor();
      var4.submit(
         new Runnable(var0, var1, var3, var4) {
            final FindExecutor val$executor;
            final long val$id;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$id = var2;
               this.val$isEager = var4;
               this.val$executor = var5;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var2 = Operator.find(this.val$modelClass, this.val$id, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var2) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var4.post(var3);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Cursor findBySQL(String... var0) {
      Class<LitePalSupport> var2 = LitePalSupport.class;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label299: {
         try {
            BaseUtility.checkConditionsCorrect(var0);
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var10001 = false;
            break label299;
         }

         String[] var1 = null;
         if (var0 == null) {
            label281:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var61 = false;
               break label281;
            }
         } else {
            label304: {
               try {
                  if (var0.length <= 0) {
                     // $VF: monitorexit
                     return null;
                  }
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var62 = false;
                  break label304;
               }

               label290: {
                  try {
                     if (var0.length == 1) {
                        break label290;
                     }
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var63 = false;
                     break label304;
                  }

                  try {
                     var1 = new String[var0.length - 1];
                     System.arraycopy(var0, 1, var1, 0, var0.length - 1);
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var64 = false;
                     break label304;
                  }
               }

               label283:
               try {
                  Cursor var60 = Connector.getDatabase().rawQuery(var0[0], var1);
                  // $VF: monitorexit
                  return var60;
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var65 = false;
                  break label283;
               }
            }
         }
      }

      while (true) {
         Throwable var59 = var10000;

         try {
            // $VF: monitorexit
            throw var59;
         } catch (Throwable var52) {
            var10000 = var52;
            boolean var66 = false;
            continue;
         }
      }
   }

   public static <T> T findFirst(Class<T> var0) {
      return findFirst(var0, false);
   }

   public static <T> T findFirst(Class<T> param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: new org/litepal/crud/QueryHandler
      // 08: astore 3
      // 09: aload 3
      // 0a: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 0d: invokespecial org/litepal/crud/QueryHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 10: aload 3
      // 11: aload 0
      // 12: iload 1
      // 13: invokevirtual org/litepal/crud/QueryHandler.onFindFirst (Ljava/lang/Class;Z)Ljava/lang/Object;
      // 16: astore 0
      // 17: aload 2
      // 18: monitorexit
      // 19: aload 0
      // 1a: areturn
      // 1b: astore 0
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 0
      // 1f: athrow
   }

   @Deprecated
   public static <T> FindExecutor<T> findFirstAsync(Class<T> var0) {
      return findFirstAsync(var0, false);
   }

   @Deprecated
   public static <T> FindExecutor<T> findFirstAsync(Class<T> var0, boolean var1) {
      FindExecutor var2 = new FindExecutor();
      var2.submit(
         new Runnable(var0, var1, var2) {
            final FindExecutor val$executor;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$isEager = var2;
               this.val$executor = var3;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var3 = Operator.findFirst(this.val$modelClass, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var3) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var4.post(var2);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var2;
   }

   public static <T> T findLast(Class<T> var0) {
      return findLast(var0, false);
   }

   public static <T> T findLast(Class<T> param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: new org/litepal/crud/QueryHandler
      // 08: astore 3
      // 09: aload 3
      // 0a: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 0d: invokespecial org/litepal/crud/QueryHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 10: aload 3
      // 11: aload 0
      // 12: iload 1
      // 13: invokevirtual org/litepal/crud/QueryHandler.onFindLast (Ljava/lang/Class;Z)Ljava/lang/Object;
      // 16: astore 0
      // 17: aload 2
      // 18: monitorexit
      // 19: aload 0
      // 1a: areturn
      // 1b: astore 0
      // 1c: aload 2
      // 1d: monitorexit
      // 1e: aload 0
      // 1f: athrow
   }

   @Deprecated
   public static <T> FindExecutor<T> findLastAsync(Class<T> var0) {
      return findLastAsync(var0, false);
   }

   @Deprecated
   public static <T> FindExecutor<T> findLastAsync(Class<T> var0, boolean var1) {
      FindExecutor var2 = new FindExecutor();
      var2.submit(
         new Runnable(var0, var1, var2) {
            final FindExecutor val$executor;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.val$modelClass = var1;
               this.val$isEager = var2;
               this.val$executor = var3;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var2 = Operator.findLast(this.val$modelClass, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var2) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var3.post(var4);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var2;
   }

   public static DatabaseListener getDBListener() {
      return dbListener;
   }

   public static SQLiteDatabase getDatabase() {
      return Connector.getDatabase();
   }

   public static Handler getHandler() {
      return handler;
   }

   public static void initialize(Context var0) {
      LitePalApplication.sContext = var0;
   }

   private static boolean isDefaultDatabase(String var0) {
      if (BaseUtility.isLitePalXMLExists()) {
         String var1 = var0;
         if (!var0.endsWith(".db")) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var0);
            var5.append(".db");
            var1 = var5.toString();
         }

         String var2 = LitePalParser.parseLitePalConfiguration().getDbName();
         var0 = var2;
         if (!var2.endsWith(".db")) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var2);
            var4.append(".db");
            var0 = var4.toString();
         }

         return var1.equalsIgnoreCase(var0);
      } else {
         return false;
      }
   }

   public static <T> boolean isExist(Class<T> var0, String... var1) {
      boolean var2;
      if (var1 != null && where(var1).count(var0) > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static FluentQuery limit(int var0) {
      FluentQuery var1 = new FluentQuery();
      var1.mLimit = String.valueOf(var0);
      return var1;
   }

   public static <T extends LitePalSupport> void markAsDeleted(Collection<T> var0) {
      Iterator var1 = var0.iterator();

      while (var1.hasNext()) {
         ((LitePalSupport)var1.next()).clearSavedState();
      }
   }

   public static <T> T max(Class<?> var0, String var1, Class<T> var2) {
      return max(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   public static <T> T max(String param0, String param1, Class<T> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new org/litepal/FluentQuery
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokespecial org/litepal/FluentQuery.<init> ()V
      // 0f: aload 4
      // 11: aload 0
      // 12: aload 1
      // 13: aload 2
      // 14: invokevirtual org/litepal/FluentQuery.max (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 17: astore 0
      // 18: aload 3
      // 19: monitorexit
      // 1a: aload 0
      // 1b: areturn
      // 1c: astore 0
      // 1d: aload 3
      // 1e: monitorexit
      // 1f: aload 0
      // 20: athrow
   }

   @Deprecated
   public static <T> FindExecutor<T> maxAsync(Class<?> var0, String var1, Class<T> var2) {
      return maxAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   @Deprecated
   public static <T> FindExecutor<T> maxAsync(String var0, String var1, Class<T> var2) {
      FindExecutor var3 = new FindExecutor();
      var3.submit(
         new Runnable(var0, var1, var2, var3) {
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$columnName = var2;
               this.val$columnType = var3;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var4 = Operator.max(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var4) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var3.post(var2);
                     }

                     // $VF: monitorexit
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   public static <T> T min(Class<?> var0, String var1, Class<T> var2) {
      return min(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   public static <T> T min(String param0, String param1, Class<T> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new org/litepal/FluentQuery
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokespecial org/litepal/FluentQuery.<init> ()V
      // 0f: aload 4
      // 11: aload 0
      // 12: aload 1
      // 13: aload 2
      // 14: invokevirtual org/litepal/FluentQuery.min (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 17: astore 0
      // 18: aload 3
      // 19: monitorexit
      // 1a: aload 0
      // 1b: areturn
      // 1c: astore 0
      // 1d: aload 3
      // 1e: monitorexit
      // 1f: aload 0
      // 20: athrow
   }

   @Deprecated
   public static <T> FindExecutor<T> minAsync(Class<?> var0, String var1, Class<T> var2) {
      return minAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   @Deprecated
   public static <T> FindExecutor<T> minAsync(String var0, String var1, Class<T> var2) {
      FindExecutor var3 = new FindExecutor();
      var3.submit(
         new Runnable(var0, var1, var2, var3) {
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$columnName = var2;
               this.val$columnType = var3;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var3 = Operator.min(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var2 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var3) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var2.post(var4);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   public static FluentQuery offset(int var0) {
      FluentQuery var1 = new FluentQuery();
      var1.mOffset = String.valueOf(var0);
      return var1;
   }

   public static FluentQuery order(String var0) {
      FluentQuery var1 = new FluentQuery();
      var1.mOrderBy = var0;
      return var1;
   }

   public static void registerDatabaseListener(DatabaseListener var0) {
      dbListener = var0;
   }

   private static void removeVersionInSharedPreferences(String var0) {
      if (isDefaultDatabase(var0)) {
         SharedUtil.removeVersion(null);
      } else {
         SharedUtil.removeVersion(var0);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static <T extends LitePalSupport> boolean saveAll(Collection<T> var0) {
      Class<LitePalSupport> var1 = LitePalSupport.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label324: {
         SQLiteDatabase var2;
         try {
            var2 = Connector.getDatabase();
            var2.beginTransaction();
         } catch (Throwable var67) {
            var10000 = var67;
            boolean var10001 = false;
            break label324;
         }

         label325: {
            label326: {
               try {
                  try {
                     SaveHandler var3 = new SaveHandler(var2);
                     var3.onSaveAll(var0);
                     var2.setTransactionSuccessful();
                     break label325;
                  } catch (Exception var65) {
                     var68 = var65;
                  }
               } catch (Throwable var66) {
                  var10000 = var66;
                  boolean var72 = false;
                  break label326;
               }

               try {
                  var68.printStackTrace();
               } catch (Throwable var64) {
                  var10000 = var64;
                  boolean var73 = false;
                  break label326;
               }

               try {
                  var2.endTransaction();
                  // $VF: monitorexit
                  return false;
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var75 = false;
                  break label324;
               }
            }

            Throwable var69 = var10000;

            try {
               var2.endTransaction();
               throw var69;
            } catch (Throwable var62) {
               var10000 = var62;
               boolean var74 = false;
               break label324;
            }
         }

         label305:
         try {
            var2.endTransaction();
            // $VF: monitorexit
            return true;
         } catch (Throwable var63) {
            var10000 = var63;
            boolean var76 = false;
            break label305;
         }
      }

      while (true) {
         Throwable var70 = var10000;

         try {
            // $VF: monitorexit
            throw var70;
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var77 = false;
            continue;
         }
      }
   }

   @Deprecated
   public static <T extends LitePalSupport> SaveExecutor saveAllAsync(Collection<T> var0) {
      SaveExecutor var1 = new SaveExecutor();
      var1.submit(
         new Runnable(var0, var1) {
            final Collection val$collection;
            final SaveExecutor val$executor;

            {
               this.val$collection = var1;
               this.val$executor = var2;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label172: {
                  boolean var1;
                  label167: {
                     label166: {
                        try {
                           try {
                              Operator.saveAll(this.val$collection);
                              break label166;
                           } catch (Exception var28) {
                           }
                        } catch (Throwable var29) {
                           var10000 = var29;
                           boolean var10001 = false;
                           break label172;
                        }

                        var1 = false;
                        break label167;
                     }

                     var1 = true;
                  }

                  try {
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final boolean val$result;

                           {
                              this.this$0 = var1;
                              this.val$result = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$result);
                           }
                        };
                        var4.post(var3);
                     }
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var31 = false;
                     break label172;
                  }

                  label156:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var26) {
                     var10000 = var26;
                     boolean var32 = false;
                     break label156;
                  }
               }

               while (true) {
                  Throwable var30 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var30;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     boolean var33 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var1;
   }

   public static FluentQuery select(String... var0) {
      FluentQuery var1 = new FluentQuery();
      var1.mColumns = var0;
      return var1;
   }

   public static void setTransactionSuccessful() {
      getDatabase().setTransactionSuccessful();
   }

   public static <T> T sum(Class<?> var0, String var1, Class<T> var2) {
      return sum(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   public static <T> T sum(String param0, String param1, Class<T> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: new org/litepal/FluentQuery
      // 08: astore 4
      // 0a: aload 4
      // 0c: invokespecial org/litepal/FluentQuery.<init> ()V
      // 0f: aload 4
      // 11: aload 0
      // 12: aload 1
      // 13: aload 2
      // 14: invokevirtual org/litepal/FluentQuery.sum (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 17: astore 0
      // 18: aload 3
      // 19: monitorexit
      // 1a: aload 0
      // 1b: areturn
      // 1c: astore 0
      // 1d: aload 3
      // 1e: monitorexit
      // 1f: aload 0
      // 20: athrow
   }

   @Deprecated
   public static <T> FindExecutor<T> sumAsync(Class<?> var0, String var1, Class<T> var2) {
      return sumAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   @Deprecated
   public static <T> FindExecutor<T> sumAsync(String var0, String var1, Class<T> var2) {
      FindExecutor var3 = new FindExecutor();
      var3.submit(
         new Runnable(var0, var1, var2, var3) {
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.val$tableName = var1;
               this.val$columnName = var2;
               this.val$columnType = var3;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var1 = LitePalSupport.class;
               synchronized (var1){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     Object var4 = Operator.sum(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var4) {
                           final <unrepresentable> this$0;
                           final Object val$t;

                           {
                              this.this$0 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var3.post(var2);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   public static int update(Class<?> param0, ContentValues param1, long param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 5
      // 04: aload 5
      // 06: monitorenter
      // 07: new org/litepal/crud/UpdateHandler
      // 0a: astore 6
      // 0c: aload 6
      // 0e: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 11: invokespecial org/litepal/crud/UpdateHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 14: aload 6
      // 16: aload 0
      // 17: lload 2
      // 18: aload 1
      // 19: invokevirtual org/litepal/crud/UpdateHandler.onUpdate (Ljava/lang/Class;JLandroid/content/ContentValues;)I
      // 1c: istore 4
      // 1e: aload 5
      // 20: monitorexit
      // 21: iload 4
      // 23: ireturn
      // 24: astore 0
      // 25: aload 5
      // 27: monitorexit
      // 28: aload 0
      // 29: athrow
   }

   public static int updateAll(Class<?> var0, ContentValues var1, String... var2) {
      return updateAll(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   public static int updateAll(String param0, ContentValues param1, String... param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 4
      // 04: aload 4
      // 06: monitorenter
      // 07: new org/litepal/crud/UpdateHandler
      // 0a: astore 5
      // 0c: aload 5
      // 0e: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 11: invokespecial org/litepal/crud/UpdateHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 14: aload 5
      // 16: aload 0
      // 17: aload 1
      // 18: aload 2
      // 19: invokevirtual org/litepal/crud/UpdateHandler.onUpdateAll (Ljava/lang/String;Landroid/content/ContentValues;[Ljava/lang/String;)I
      // 1c: istore 3
      // 1d: aload 4
      // 1f: monitorexit
      // 20: iload 3
      // 21: ireturn
      // 22: astore 0
      // 23: aload 4
      // 25: monitorexit
      // 26: aload 0
      // 27: athrow
   }

   @Deprecated
   public static UpdateOrDeleteExecutor updateAllAsync(Class<?> var0, ContentValues var1, String... var2) {
      return updateAllAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var0.getName())), var1, var2);
   }

   @Deprecated
   public static UpdateOrDeleteExecutor updateAllAsync(String var0, ContentValues var1, String... var2) {
      UpdateOrDeleteExecutor var3 = new UpdateOrDeleteExecutor();
      var3.submit(
         new Runnable(var0, var1, var2, var3) {
            final String[] val$conditions;
            final UpdateOrDeleteExecutor val$executor;
            final String val$tableName;
            final ContentValues val$values;

            {
               this.val$tableName = var1;
               this.val$values = var2;
               this.val$conditions = var3;
               this.val$executor = var4;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.updateAll(this.val$tableName, this.val$values, this.val$conditions);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$rowsAffected;

                           {
                              this.this$0 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$rowsAffected);
                           }
                        };
                        var4.post(var3);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var3;
   }

   @Deprecated
   public static UpdateOrDeleteExecutor updateAsync(Class<?> var0, ContentValues var1, long var2) {
      UpdateOrDeleteExecutor var4 = new UpdateOrDeleteExecutor();
      var4.submit(
         new Runnable(var0, var1, var2, var4) {
            final UpdateOrDeleteExecutor val$executor;
            final long val$id;
            final Class val$modelClass;
            final ContentValues val$values;

            {
               this.val$modelClass = var1;
               this.val$values = var2;
               this.val$id = var3;
               this.val$executor = var5;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // $VF: Could not create synchronized statement, marking monitor enters and exits
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void run() {
               Class<LitePalSupport> var2 = LitePalSupport.class;
               synchronized (var2){} // $VF: monitorenter 

               Throwable var10000;
               label96: {
                  try {
                     int var1 = Operator.update(this.val$modelClass, this.val$values, this.val$id);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$0;
                           final int val$rowsAffected;

                           {
                              this.this$0 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$0.val$executor.getListener().onFinish(this.val$rowsAffected);
                           }
                        };
                        var3.post(var4);
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     boolean var10001 = false;
                     break label96;
                  }

                  label93:
                  try {
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label93;
                  }
               }

               while (true) {
                  Throwable var17 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var17;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var19 = false;
                     continue;
                  }
               }
            }
         }
      );
      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void use(LitePalDB var0) {
      Class<LitePalSupport> var1 = LitePalSupport.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            LitePalAttr var2 = LitePalAttr.getInstance();
            var2.setDbName(var0.getDbName());
            var2.setVersion(var0.getVersion());
            var2.setStorage(var0.getStorage());
            var2.setClassNames(var0.getClassNames());
            if (!isDefaultDatabase(var0.getDbName())) {
               var2.setExtraKeyName(var0.getDbName());
               var2.setCases("lower");
            }

            Connector.clearLitePalOpenHelperInstance();
            // $VF: monitorexit
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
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
            boolean var17 = false;
            continue;
         }
      }
   }

   public static void useDefault() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: invokestatic org/litepal/parser/LitePalAttr.clearInstance ()V
      // 08: invokestatic org/litepal/tablemanager/Connector.clearLitePalOpenHelperInstance ()V
      // 0b: aload 1
      // 0c: monitorexit
      // 0d: return
      // 0e: astore 0
      // 0f: aload 1
      // 10: monitorexit
      // 11: aload 0
      // 12: athrow
   }

   public static FluentQuery where(String... var0) {
      FluentQuery var1 = new FluentQuery();
      var1.mConditions = var0;
      return var1;
   }
}

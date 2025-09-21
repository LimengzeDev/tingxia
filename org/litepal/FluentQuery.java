package org.litepal;

import android.os.Handler;
import android.text.TextUtils;
import java.util.List;
import org.litepal.crud.LitePalSupport;
import org.litepal.crud.QueryHandler;
import org.litepal.crud.async.AverageExecutor;
import org.litepal.crud.async.CountExecutor;
import org.litepal.crud.async.FindExecutor;
import org.litepal.crud.async.FindMultiExecutor;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.tablemanager.Connector;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class FluentQuery {
   String[] mColumns;
   String[] mConditions;
   String mLimit;
   String mOffset;
   String mOrderBy;

   FluentQuery() {
   }

   public double average(Class<?> var1, String var2) {
      return this.average(BaseUtility.changeCase(var1.getSimpleName()), var2);
   }

   public double average(String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 5
      // 04: aload 5
      // 06: monitorenter
      // 07: new org/litepal/crud/QueryHandler
      // 0a: astore 6
      // 0c: aload 6
      // 0e: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 11: invokespecial org/litepal/crud/QueryHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 14: aload 6
      // 16: aload 1
      // 17: aload 2
      // 18: aload 0
      // 19: getfield org/litepal/FluentQuery.mConditions [Ljava/lang/String;
      // 1c: invokevirtual org/litepal/crud/QueryHandler.onAverage (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)D
      // 1f: dstore 3
      // 20: aload 5
      // 22: monitorexit
      // 23: dload 3
      // 24: dreturn
      // 25: astore 1
      // 26: aload 5
      // 28: monitorexit
      // 29: aload 1
      // 2a: athrow
   }

   @Deprecated
   public AverageExecutor averageAsync(Class<?> var1, String var2) {
      return this.averageAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName())), var2);
   }

   @Deprecated
   public AverageExecutor averageAsync(String var1, String var2) {
      AverageExecutor var3 = new AverageExecutor();
      var3.submit(
         new Runnable(this, var1, var2, var3) {
            final FluentQuery this$0;
            final String val$column;
            final AverageExecutor val$executor;
            final String val$tableName;

            {
               this.this$0 = var1;
               this.val$tableName = var2;
               this.val$column = var3;
               this.val$executor = var4;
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
                     double var1 = this.this$0.average(this.val$tableName, this.val$column);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var5 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final double val$average;

                           {
                              this.this$1 = var1;
                              this.val$average = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$average);
                           }
                        };
                        var4.post(var5);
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
      return var3;
   }

   public int count(Class<?> var1) {
      return this.count(BaseUtility.changeCase(var1.getSimpleName()));
   }

   public int count(String param1) {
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
      // 14: aload 1
      // 15: aload 0
      // 16: getfield org/litepal/FluentQuery.mConditions [Ljava/lang/String;
      // 19: invokevirtual org/litepal/crud/QueryHandler.onCount (Ljava/lang/String;[Ljava/lang/String;)I
      // 1c: istore 2
      // 1d: aload 3
      // 1e: monitorexit
      // 1f: iload 2
      // 20: ireturn
      // 21: astore 1
      // 22: aload 3
      // 23: monitorexit
      // 24: aload 1
      // 25: athrow
   }

   @Deprecated
   public CountExecutor countAsync(Class<?> var1) {
      return this.countAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName())));
   }

   @Deprecated
   public CountExecutor countAsync(String var1) {
      CountExecutor var2 = new CountExecutor();
      var2.submit(
         new Runnable(this, var1, var2) {
            final FluentQuery this$0;
            final CountExecutor val$executor;
            final String val$tableName;

            {
               this.this$0 = var1;
               this.val$tableName = var2;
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
                     int var1 = this.this$0.count(this.val$tableName);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final int val$count;

                           {
                              this.this$1 = var1;
                              this.val$count = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$count);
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
      return var2;
   }

   public <T> List<T> find(Class<T> var1) {
      return this.find(var1, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> List<T> find(Class<T> var1, boolean var2) {
      Class<LitePalSupport> var4 = LitePalSupport.class;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label203: {
         QueryHandler var5;
         String var38;
         label204: {
            try {
               var5 = new QueryHandler(Connector.getDatabase());
               if (this.mOffset == null) {
                  var38 = this.mLimit;
                  break label204;
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label203;
            }

            try {
               if (this.mLimit == null) {
                  this.mLimit = "0";
               }
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var39 = false;
               break label203;
            }

            try {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.mOffset);
               var3.append(",");
               var3.append(this.mLimit);
               var38 = var3.toString();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var40 = false;
               break label203;
            }
         }

         label185:
         try {
            List var37 = var5.onFind(var1, this.mColumns, this.mConditions, this.mOrderBy, var38, var2);
            // $VF: monitorexit
            return var37;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var41 = false;
            break label185;
         }
      }

      while (true) {
         Throwable var36 = var10000;

         try {
            // $VF: monitorexit
            throw var36;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var42 = false;
            continue;
         }
      }
   }

   @Deprecated
   public <T> FindMultiExecutor<T> findAsync(Class<T> var1) {
      return this.findAsync(var1, false);
   }

   @Deprecated
   public <T> FindMultiExecutor<T> findAsync(Class<T> var1, boolean var2) {
      FindMultiExecutor var3 = new FindMultiExecutor();
      var3.submit(
         new Runnable(this, var1, var2, var3) {
            final FluentQuery this$0;
            final FindMultiExecutor val$executor;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.this$0 = var1;
               this.val$modelClass = var2;
               this.val$isEager = var3;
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
                     List var4 = this.this$0.find(this.val$modelClass, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var2 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var4) {
                           final <unrepresentable> this$1;
                           final List val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var2.post(var3);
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

   public <T> T findFirst(Class<T> var1) {
      return this.findFirst(var1, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> T findFirst(Class<T> var1, boolean var2) {
      Class<LitePalSupport> var3 = LitePalSupport.class;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label221: {
         String var4;
         try {
            var4 = this.mLimit;
            if (!"0".equals(var4)) {
               this.mLimit = "1";
            }
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label221;
         }

         label215: {
            try {
               List var35 = this.find(var1, var2);
               this.mLimit = var4;
               if (var35.size() > 0) {
                  if (var35.size() != 1) {
                     break label215;
                  }

                  Object var36 = var35.get(0);
                  // $VF: monitorexit
                  return (T)var36;
               }
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var39 = false;
               break label221;
            }

            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var40 = false;
               break label221;
            }
         }

         label201:
         try {
            LitePalSupportException var38 = new LitePalSupportException("Found multiple records while only one record should be found at most.");
            throw var38;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var41 = false;
            break label201;
         }
      }

      while (true) {
         Throwable var37 = var10000;

         try {
            // $VF: monitorexit
            throw var37;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var42 = false;
            continue;
         }
      }
   }

   @Deprecated
   public <T> FindExecutor<T> findFirstAsync(Class<T> var1) {
      return this.findFirstAsync(var1, false);
   }

   @Deprecated
   public <T> FindExecutor<T> findFirstAsync(Class<T> var1, boolean var2) {
      FindExecutor var3 = new FindExecutor();
      var3.submit(
         new Runnable(this, var1, var2, var3) {
            final FluentQuery this$0;
            final FindExecutor val$executor;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.this$0 = var1;
               this.val$modelClass = var2;
               this.val$isEager = var3;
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
                     Object var2 = this.this$0.findFirst(this.val$modelClass, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var2) {
                           final <unrepresentable> this$1;
                           final Object val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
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
      return var3;
   }

   public <T> T findLast(Class<T> var1) {
      return this.findLast(var1, false);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> T findLast(Class<T> var1, boolean var2) {
      Class<LitePalSupport> var4 = LitePalSupport.class;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label486: {
         String var5;
         String var6;
         label489: {
            label490: {
               try {
                  var5 = this.mOrderBy;
                  var6 = this.mLimit;
                  if (!TextUtils.isEmpty(this.mOffset) || !TextUtils.isEmpty(this.mLimit)) {
                     break label489;
                  }

                  if (TextUtils.isEmpty(this.mOrderBy)) {
                     this.mOrderBy = "id desc";
                     break label490;
                  }
               } catch (Throwable var79) {
                  var10000 = var79;
                  boolean var10001 = false;
                  break label486;
               }

               try {
                  if (this.mOrderBy.endsWith(" desc")) {
                     this.mOrderBy = this.mOrderBy.replace(" desc", "");
                     break label490;
                  }
               } catch (Throwable var78) {
                  var10000 = var78;
                  boolean var83 = false;
                  break label486;
               }

               try {
                  StringBuilder var7 = new StringBuilder();
                  var7.append(this.mOrderBy);
                  var7.append(" desc");
                  this.mOrderBy = var7.toString();
               } catch (Throwable var77) {
                  var10000 = var77;
                  boolean var84 = false;
                  break label486;
               }
            }

            try {
               if (!"0".equals(this.mLimit)) {
                  this.mLimit = "1";
               }
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var85 = false;
               break label486;
            }
         }

         int var3;
         try {
            var80 = this.find(var1, var2);
            this.mOrderBy = var5;
            this.mLimit = var6;
            var3 = var80.size();
         } catch (Throwable var75) {
            var10000 = var75;
            boolean var86 = false;
            break label486;
         }

         if (var3 > 0) {
            label450:
            try {
               Object var81 = var80.get(var3 - 1);
               // $VF: monitorexit
               return (T)var81;
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var87 = false;
               break label450;
            }
         } else {
            label452:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var88 = false;
               break label452;
            }
         }
      }

      while (true) {
         Throwable var82 = var10000;

         try {
            // $VF: monitorexit
            throw var82;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var89 = false;
            continue;
         }
      }
   }

   @Deprecated
   public <T> FindExecutor<T> findLastAsync(Class<T> var1) {
      return this.findLastAsync(var1, false);
   }

   @Deprecated
   public <T> FindExecutor<T> findLastAsync(Class<T> var1, boolean var2) {
      FindExecutor var3 = new FindExecutor();
      var3.submit(
         new Runnable(this, var1, var2, var3) {
            final FluentQuery this$0;
            final FindExecutor val$executor;
            final boolean val$isEager;
            final Class val$modelClass;

            {
               this.this$0 = var1;
               this.val$modelClass = var2;
               this.val$isEager = var3;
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
                     Object var4 = this.this$0.findLast(this.val$modelClass, this.val$isEager);
                     if (this.val$executor.getListener() != null) {
                        Handler var2 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var4) {
                           final <unrepresentable> this$1;
                           final Object val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var2.post(var3);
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

   public FluentQuery limit(int var1) {
      this.mLimit = String.valueOf(var1);
      return this;
   }

   public <T> T max(Class<?> var1, String var2, Class<T> var3) {
      return this.max(BaseUtility.changeCase(var1.getSimpleName()), var2, var3);
   }

   public <T> T max(String param1, String param2, Class<T> param3) {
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
      // 16: aload 1
      // 17: aload 2
      // 18: aload 0
      // 19: getfield org/litepal/FluentQuery.mConditions [Ljava/lang/String;
      // 1c: aload 3
      // 1d: invokevirtual org/litepal/crud/QueryHandler.onMax (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 20: astore 1
      // 21: aload 4
      // 23: monitorexit
      // 24: aload 1
      // 25: areturn
      // 26: astore 1
      // 27: aload 4
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
   }

   @Deprecated
   public <T> FindExecutor<T> maxAsync(Class<?> var1, String var2, Class<T> var3) {
      return this.maxAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName())), var2, var3);
   }

   @Deprecated
   public <T> FindExecutor<T> maxAsync(String var1, String var2, Class<T> var3) {
      FindExecutor var4 = new FindExecutor();
      var4.submit(
         new Runnable(this, var1, var2, var3, var4) {
            final FluentQuery this$0;
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.this$0 = var1;
               this.val$tableName = var2;
               this.val$columnName = var3;
               this.val$columnType = var4;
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
                     Object var4 = this.this$0.max(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var4) {
                           final <unrepresentable> this$1;
                           final Object val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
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
      return var4;
   }

   public <T> T min(Class<?> var1, String var2, Class<T> var3) {
      return this.min(BaseUtility.changeCase(var1.getSimpleName()), var2, var3);
   }

   public <T> T min(String param1, String param2, Class<T> param3) {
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
      // 16: aload 1
      // 17: aload 2
      // 18: aload 0
      // 19: getfield org/litepal/FluentQuery.mConditions [Ljava/lang/String;
      // 1c: aload 3
      // 1d: invokevirtual org/litepal/crud/QueryHandler.onMin (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 20: astore 1
      // 21: aload 4
      // 23: monitorexit
      // 24: aload 1
      // 25: areturn
      // 26: astore 1
      // 27: aload 4
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
   }

   @Deprecated
   public <T> FindExecutor<T> minAsync(Class<?> var1, String var2, Class<T> var3) {
      return this.minAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName())), var2, var3);
   }

   @Deprecated
   public <T> FindExecutor<T> minAsync(String var1, String var2, Class<T> var3) {
      FindExecutor var4 = new FindExecutor();
      var4.submit(
         new Runnable(this, var1, var2, var3, var4) {
            final FluentQuery this$0;
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.this$0 = var1;
               this.val$tableName = var2;
               this.val$columnName = var3;
               this.val$columnType = var4;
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
                     Object var3 = this.this$0.min(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var2 = new Runnable(this, var3) {
                           final <unrepresentable> this$1;
                           final Object val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
                           }
                        };
                        var4.post(var2);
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

   public FluentQuery offset(int var1) {
      this.mOffset = String.valueOf(var1);
      return this;
   }

   public FluentQuery order(String var1) {
      this.mOrderBy = var1;
      return this;
   }

   public FluentQuery select(String... var1) {
      this.mColumns = var1;
      return this;
   }

   public <T> T sum(Class<?> var1, String var2, Class<T> var3) {
      return this.sum(BaseUtility.changeCase(var1.getSimpleName()), var2, var3);
   }

   public <T> T sum(String param1, String param2, Class<T> param3) {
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
      // 16: aload 1
      // 17: aload 2
      // 18: aload 0
      // 19: getfield org/litepal/FluentQuery.mConditions [Ljava/lang/String;
      // 1c: aload 3
      // 1d: invokevirtual org/litepal/crud/QueryHandler.onSum (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 20: astore 1
      // 21: aload 4
      // 23: monitorexit
      // 24: aload 1
      // 25: areturn
      // 26: astore 1
      // 27: aload 4
      // 29: monitorexit
      // 2a: aload 1
      // 2b: athrow
   }

   @Deprecated
   public <T> FindExecutor<T> sumAsync(Class<?> var1, String var2, Class<T> var3) {
      return this.sumAsync(BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName())), var2, var3);
   }

   @Deprecated
   public <T> FindExecutor<T> sumAsync(String var1, String var2, Class<T> var3) {
      FindExecutor var4 = new FindExecutor();
      var4.submit(
         new Runnable(this, var1, var2, var3, var4) {
            final FluentQuery this$0;
            final String val$columnName;
            final Class val$columnType;
            final FindExecutor val$executor;
            final String val$tableName;

            {
               this.this$0 = var1;
               this.val$tableName = var2;
               this.val$columnName = var3;
               this.val$columnType = var4;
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
                     Object var2 = this.this$0.sum(this.val$tableName, this.val$columnName, this.val$columnType);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var2) {
                           final <unrepresentable> this$1;
                           final Object val$t;

                           {
                              this.this$1 = var1;
                              this.val$t = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$t);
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
      return var4;
   }

   public FluentQuery where(String... var1) {
      this.mConditions = var1;
      return this;
   }
}

package org.litepal.crud;

import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.litepal.Operator;
import org.litepal.crud.async.SaveExecutor;
import org.litepal.crud.async.UpdateOrDeleteExecutor;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.tablemanager.Connector;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class LitePalSupport {
   protected static final String AES = "AES";
   protected static final String MD5 = "MD5";
   Map<String, List<Long>> associatedModelsMapForJoinTable;
   private Map<String, Set<Long>> associatedModelsMapWithFK;
   private Map<String, Long> associatedModelsMapWithoutFK;
   long baseObjId;
   private List<String> fieldsToSetToDefault;
   private List<String> listToClearAssociatedFK;
   private List<String> listToClearSelfFK;

   protected LitePalSupport() {
   }

   private void clearFKNameList() {
      this.getListToClearSelfFK().clear();
      this.getListToClearAssociatedFK().clear();
   }

   private void clearIdOfModelForJoinTable() {
      for (String var1 : this.getAssociatedModelsMapForJoinTable().keySet()) {
         this.associatedModelsMapForJoinTable.get(var1).clear();
      }

      this.associatedModelsMapForJoinTable.clear();
   }

   private void clearIdOfModelWithFK() {
      for (String var1 : this.getAssociatedModelsMapWithFK().keySet()) {
         this.associatedModelsMapWithFK.get(var1).clear();
      }

      this.associatedModelsMapWithFK.clear();
   }

   private void clearIdOfModelWithoutFK() {
      this.getAssociatedModelsMapWithoutFK().clear();
   }

   void addAssociatedModelForJoinTable(String var1, long var2) {
      List var4 = this.getAssociatedModelsMapForJoinTable().get(var1);
      if (var4 == null) {
         ArrayList var5 = new ArrayList();
         var5.add(var2);
         this.associatedModelsMapForJoinTable.put(var1, var5);
      } else {
         var4.add(var2);
      }
   }

   void addAssociatedModelWithFK(String var1, long var2) {
      Set var4 = this.getAssociatedModelsMapWithFK().get(var1);
      if (var4 == null) {
         HashSet var5 = new HashSet();
         var5.add(var2);
         this.associatedModelsMapWithFK.put(var1, var5);
      } else {
         var4.add(var2);
      }
   }

   void addAssociatedModelWithoutFK(String var1, long var2) {
      this.getAssociatedModelsMapWithoutFK().put(var1, var2);
   }

   void addAssociatedTableNameToClearFK(String var1) {
      List var2 = this.getListToClearAssociatedFK();
      if (!var2.contains(var1)) {
         var2.add(var1);
      }
   }

   void addEmptyModelForJoinTable(String var1) {
      if ((List)this.getAssociatedModelsMapForJoinTable().get(var1) == null) {
         ArrayList var2 = new ArrayList();
         this.associatedModelsMapForJoinTable.put(var1, var2);
      }
   }

   void addFKNameToClearSelf(String var1) {
      List var2 = this.getListToClearSelfFK();
      if (!var2.contains(var1)) {
         var2.add(var1);
      }
   }

   public void assignBaseObjId(long var1) {
      this.baseObjId = var1;
   }

   void clearAssociatedData() {
      this.clearIdOfModelWithFK();
      this.clearIdOfModelWithoutFK();
      this.clearIdOfModelForJoinTable();
      this.clearFKNameList();
   }

   public void clearSavedState() {
      this.baseObjId = 0L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int delete() {
      Class<LitePalSupport> var2 = LitePalSupport.class;
      synchronized (var2){} // $VF: monitorenter 

      int var1;
      label160: {
         Throwable var10000;
         label155: {
            SQLiteDatabase var3;
            try {
               var3 = Connector.getDatabase();
               var3.beginTransaction();
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label155;
            }

            try {
               DeleteHandler var4 = new DeleteHandler(var3);
               var1 = var4.onDelete(this);
               this.baseObjId = 0L;
               var3.setTransactionSuccessful();
               break label160;
            } finally {
               label149:
               try {
                  var3.endTransaction();
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var34 = false;
                  break label149;
               }
            }
         }

         while (true) {
            Throwable var33 = var10000;

            try {
               // $VF: monitorexit
               throw var33;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var35 = false;
               continue;
            }
         }
      }

      // $VF: monitorexit
      return var1;
   }

   @Deprecated
   public UpdateOrDeleteExecutor deleteAsync() {
      UpdateOrDeleteExecutor var1 = new UpdateOrDeleteExecutor();
      var1.submit(
         new Runnable(this, var1) {
            final LitePalSupport this$0;
            final UpdateOrDeleteExecutor val$executor;

            {
               this.this$0 = var1;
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
                     int var1 = this.this$0.delete();
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final int val$rowsAffected;

                           {
                              this.this$1 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$rowsAffected);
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

   Map<String, List<Long>> getAssociatedModelsMapForJoinTable() {
      if (this.associatedModelsMapForJoinTable == null) {
         this.associatedModelsMapForJoinTable = new HashMap<>();
      }

      return this.associatedModelsMapForJoinTable;
   }

   Map<String, Set<Long>> getAssociatedModelsMapWithFK() {
      if (this.associatedModelsMapWithFK == null) {
         this.associatedModelsMapWithFK = new HashMap<>();
      }

      return this.associatedModelsMapWithFK;
   }

   Map<String, Long> getAssociatedModelsMapWithoutFK() {
      if (this.associatedModelsMapWithoutFK == null) {
         this.associatedModelsMapWithoutFK = new HashMap<>();
      }

      return this.associatedModelsMapWithoutFK;
   }

   protected long getBaseObjId() {
      return this.baseObjId;
   }

   protected String getClassName() {
      return this.getClass().getName();
   }

   List<String> getFieldsToSetToDefault() {
      if (this.fieldsToSetToDefault == null) {
         this.fieldsToSetToDefault = new ArrayList<>();
      }

      return this.fieldsToSetToDefault;
   }

   List<String> getListToClearAssociatedFK() {
      if (this.listToClearAssociatedFK == null) {
         this.listToClearAssociatedFK = new ArrayList<>();
      }

      return this.listToClearAssociatedFK;
   }

   List<String> getListToClearSelfFK() {
      if (this.listToClearSelfFK == null) {
         this.listToClearSelfFK = new ArrayList<>();
      }

      return this.listToClearSelfFK;
   }

   protected String getTableName() {
      return BaseUtility.changeCase(DBUtility.getTableNameByClassName(this.getClassName()));
   }

   public boolean isSaved() {
      boolean var1;
      if (this.baseObjId > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean save() {
      try {
         this.saveThrows();
         return true;
      } catch (Exception var2) {
         var2.printStackTrace();
         return false;
      }
   }

   @Deprecated
   public SaveExecutor saveAsync() {
      SaveExecutor var1 = new SaveExecutor();
      var1.submit(
         new Runnable(this, var1) {
            final LitePalSupport this$0;
            final SaveExecutor val$executor;

            {
               this.this$0 = var1;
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
                     boolean var1 = this.this$0.save();
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final boolean val$success;

                           {
                              this.this$1 = var1;
                              this.val$success = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$success);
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
      return var1;
   }

   public boolean saveOrUpdate(String... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc org/litepal/crud/LitePalSupport
      // 02: astore 3
      // 03: aload 3
      // 04: monitorenter
      // 05: aload 1
      // 06: ifnonnull 12
      // 09: aload 0
      // 0a: invokevirtual org/litepal/crud/LitePalSupport.save ()Z
      // 0d: istore 2
      // 0e: aload 3
      // 0f: monitorexit
      // 10: iload 2
      // 11: ireturn
      // 12: aload 1
      // 13: invokestatic org/litepal/Operator.where ([Ljava/lang/String;)Lorg/litepal/FluentQuery;
      // 16: aload 0
      // 17: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 1a: invokevirtual org/litepal/FluentQuery.find (Ljava/lang/Class;)Ljava/util/List;
      // 1d: astore 4
      // 1f: aload 4
      // 21: invokeinterface java/util/List.isEmpty ()Z 1
      // 26: ifeq 32
      // 29: aload 0
      // 2a: invokevirtual org/litepal/crud/LitePalSupport.save ()Z
      // 2d: istore 2
      // 2e: aload 3
      // 2f: monitorexit
      // 30: iload 2
      // 31: ireturn
      // 32: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 35: astore 1
      // 36: aload 1
      // 37: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransaction ()V
      // 3a: aload 4
      // 3c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 41: astore 5
      // 43: aload 5
      // 45: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4a: ifeq 76
      // 4d: aload 0
      // 4e: aload 5
      // 50: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 55: checkcast org/litepal/crud/LitePalSupport
      // 58: invokevirtual org/litepal/crud/LitePalSupport.getBaseObjId ()J
      // 5b: putfield org/litepal/crud/LitePalSupport.baseObjId J
      // 5e: new org/litepal/crud/SaveHandler
      // 61: astore 4
      // 63: aload 4
      // 65: aload 1
      // 66: invokespecial org/litepal/crud/SaveHandler.<init> (Landroid/database/sqlite/SQLiteDatabase;)V
      // 69: aload 4
      // 6b: aload 0
      // 6c: invokevirtual org/litepal/crud/SaveHandler.onSave (Lorg/litepal/crud/LitePalSupport;)V
      // 6f: aload 0
      // 70: invokevirtual org/litepal/crud/LitePalSupport.clearAssociatedData ()V
      // 73: goto 43
      // 76: aload 1
      // 77: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 7a: aload 1
      // 7b: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 7e: aload 3
      // 7f: monitorexit
      // 80: bipush 1
      // 81: ireturn
      // 82: astore 4
      // 84: goto 96
      // 87: astore 4
      // 89: aload 4
      // 8b: invokevirtual java/lang/Exception.printStackTrace ()V
      // 8e: aload 1
      // 8f: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 92: aload 3
      // 93: monitorexit
      // 94: bipush 0
      // 95: ireturn
      // 96: aload 1
      // 97: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 9a: aload 4
      // 9c: athrow
      // 9d: astore 1
      // 9e: aload 3
      // 9f: monitorexit
      // a0: aload 1
      // a1: athrow
   }

   @Deprecated
   public SaveExecutor saveOrUpdateAsync(String... var1) {
      SaveExecutor var2 = new SaveExecutor();
      var2.submit(
         new Runnable(this, var1, var2) {
            final LitePalSupport this$0;
            final String[] val$conditions;
            final SaveExecutor val$executor;

            {
               this.this$0 = var1;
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
                     boolean var1 = this.this$0.saveOrUpdate(this.val$conditions);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final boolean val$success;

                           {
                              this.this$1 = var1;
                              this.val$success = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$success);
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

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void saveThrows() {
      Class<LitePalSupport> var1 = LitePalSupport.class;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label256: {
         SQLiteDatabase var2;
         try {
            var2 = Connector.getDatabase();
            var2.beginTransaction();
         } catch (Throwable var53) {
            var10000 = var53;
            boolean var10001 = false;
            break label256;
         }

         label257: {
            label247: {
               Exception var3;
               try {
                  try {
                     SaveHandler var56 = new SaveHandler(var2);
                     var56.onSave(this);
                     this.clearAssociatedData();
                     var2.setTransactionSuccessful();
                     break label257;
                  } catch (Exception var51) {
                     var3 = var51;
                  }
               } catch (Throwable var52) {
                  var10000 = var52;
                  boolean var58 = false;
                  break label247;
               }

               label238:
               try {
                  LitePalSupportException var4 = new LitePalSupportException(var3.getMessage(), var3);
                  throw var4;
               } catch (Throwable var49) {
                  var10000 = var49;
                  boolean var59 = false;
                  break label238;
               }
            }

            Throwable var55 = var10000;

            try {
               var2.endTransaction();
               throw var55;
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var60 = false;
               break label256;
            }
         }

         label240:
         try {
            var2.endTransaction();
            // $VF: monitorexit
            return;
         } catch (Throwable var50) {
            var10000 = var50;
            boolean var61 = false;
            break label240;
         }
      }

      while (true) {
         Throwable var54 = var10000;

         try {
            // $VF: monitorexit
            throw var54;
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var62 = false;
            continue;
         }
      }
   }

   public void setToDefault(String var1) {
      this.getFieldsToSetToDefault().add(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int update(long var1) {
      Class<LitePalSupport> var4 = LitePalSupport.class;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label256: {
         SQLiteDatabase var5;
         try {
            var5 = Connector.getDatabase();
            var5.beginTransaction();
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var10001 = false;
            break label256;
         }

         int var3;
         label257: {
            label247: {
               Exception var7;
               try {
                  try {
                     UpdateHandler var59 = new UpdateHandler(Connector.getDatabase());
                     var3 = var59.onUpdate(this, var1);
                     this.getFieldsToSetToDefault().clear();
                     var5.setTransactionSuccessful();
                     break label257;
                  } catch (Exception var54) {
                     var7 = var54;
                  }
               } catch (Throwable var55) {
                  var10000 = var55;
                  boolean var61 = false;
                  break label247;
               }

               label238:
               try {
                  LitePalSupportException var58 = new LitePalSupportException(var7.getMessage(), var7);
                  throw var58;
               } catch (Throwable var52) {
                  var10000 = var52;
                  boolean var62 = false;
                  break label238;
               }
            }

            Throwable var6 = var10000;

            try {
               var5.endTransaction();
               throw var6;
            } catch (Throwable var51) {
               var10000 = var51;
               boolean var63 = false;
               break label256;
            }
         }

         label240:
         try {
            var5.endTransaction();
            // $VF: monitorexit
            return var3;
         } catch (Throwable var53) {
            var10000 = var53;
            boolean var64 = false;
            break label240;
         }
      }

      while (true) {
         Throwable var57 = var10000;

         try {
            // $VF: monitorexit
            throw var57;
         } catch (Throwable var50) {
            var10000 = var50;
            boolean var65 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int updateAll(String... var1) {
      Class<LitePalSupport> var3 = LitePalSupport.class;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label256: {
         SQLiteDatabase var4;
         try {
            var4 = Connector.getDatabase();
            var4.beginTransaction();
         } catch (Throwable var54) {
            var10000 = var54;
            boolean var10001 = false;
            break label256;
         }

         int var2;
         label257: {
            label247: {
               Exception var5;
               try {
                  try {
                     UpdateHandler var58 = new UpdateHandler(Connector.getDatabase());
                     var2 = var58.onUpdateAll(this, var1);
                     this.getFieldsToSetToDefault().clear();
                     var4.setTransactionSuccessful();
                     break label257;
                  } catch (Exception var52) {
                     var5 = var52;
                  }
               } catch (Throwable var53) {
                  var10000 = var53;
                  boolean var60 = false;
                  break label247;
               }

               label238:
               try {
                  LitePalSupportException var56 = new LitePalSupportException(var5.getMessage(), var5);
                  throw var56;
               } catch (Throwable var50) {
                  var10000 = var50;
                  boolean var61 = false;
                  break label238;
               }
            }

            Throwable var55 = var10000;

            try {
               var4.endTransaction();
               throw var55;
            } catch (Throwable var49) {
               var10000 = var49;
               boolean var62 = false;
               break label256;
            }
         }

         label240:
         try {
            var4.endTransaction();
            // $VF: monitorexit
            return var2;
         } catch (Throwable var51) {
            var10000 = var51;
            boolean var63 = false;
            break label240;
         }
      }

      while (true) {
         Throwable var57 = var10000;

         try {
            // $VF: monitorexit
            throw var57;
         } catch (Throwable var48) {
            var10000 = var48;
            boolean var64 = false;
            continue;
         }
      }
   }

   @Deprecated
   public UpdateOrDeleteExecutor updateAllAsync(String... var1) {
      UpdateOrDeleteExecutor var2 = new UpdateOrDeleteExecutor();
      var2.submit(
         new Runnable(this, var1, var2) {
            final LitePalSupport this$0;
            final String[] val$conditions;
            final UpdateOrDeleteExecutor val$executor;

            {
               this.this$0 = var1;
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
                     int var1 = this.this$0.updateAll(this.val$conditions);
                     if (this.val$executor.getListener() != null) {
                        Handler var4 = Operator.getHandler();
                        Runnable var3 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final int val$rowsAffected;

                           {
                              this.this$1 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$rowsAffected);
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

   @Deprecated
   public UpdateOrDeleteExecutor updateAsync(long var1) {
      UpdateOrDeleteExecutor var3 = new UpdateOrDeleteExecutor();
      var3.submit(
         new Runnable(this, var1, var3) {
            final LitePalSupport this$0;
            final UpdateOrDeleteExecutor val$executor;
            final long val$id;

            {
               this.this$0 = var1;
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
                     int var1 = this.this$0.update(this.val$id);
                     if (this.val$executor.getListener() != null) {
                        Handler var3 = Operator.getHandler();
                        Runnable var4 = new Runnable(this, var1) {
                           final <unrepresentable> this$1;
                           final int val$rowsAffected;

                           {
                              this.this$1 = var1;
                              this.val$rowsAffected = var2;
                           }

                           @Override
                           public void run() {
                              this.this$1.val$executor.getListener().onFinish(this.val$rowsAffected);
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
      return var3;
   }
}

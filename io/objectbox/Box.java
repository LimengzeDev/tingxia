package io.objectbox;

import io.objectbox.exception.DbException;
import io.objectbox.internal.CallWithHandle;
import io.objectbox.internal.IdGetter;
import io.objectbox.internal.ReflectionCache;
import io.objectbox.query.QueryBuilder;
import io.objectbox.query.QueryCondition;
import io.objectbox.relation.RelationInfo;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public class Box<T> {
   final ThreadLocal<Cursor<T>> activeTxCursor = new ThreadLocal<>();
   private volatile Field boxStoreField;
   private final Class<T> entityClass;
   private EntityInfo<T> entityInfo;
   private final IdGetter<T> idGetter;
   private final BoxStore store;
   private final ThreadLocal<Cursor<T>> threadLocalReader = new ThreadLocal<>();

   Box(BoxStore var1, Class<T> var2) {
      this.store = var1;
      this.entityClass = var2;
      this.idGetter = var1.getEntityInfo(var2).getIdGetter();
   }

   private boolean isChanged(T var1) {
      return false;
   }

   private boolean putIfChanged(T var1) {
      return false;
   }

   public void attach(T var1) {
      if (this.boxStoreField == null) {
         try {
            this.boxStoreField = ReflectionCache.getInstance().getField(this.entityClass, "__boxStore");
         } catch (Exception var4) {
            var1 = new StringBuilder();
            var1.append("Entity cannot be attached - only active entities with relationships support attaching (class has no __boxStore field(?)) : ");
            var1.append(this.entityClass);
            throw new DbException(var1.toString(), var4);
         }
      }

      try {
         this.boxStoreField.set(var1, this.store);
      } catch (IllegalAccessException var3) {
         throw new RuntimeException(var3);
      }
   }

   public void closeThreadResources() {
      Cursor var1 = this.threadLocalReader.get();
      if (var1 != null) {
         var1.close();
         var1.getTx().close();
         this.threadLocalReader.remove();
      }
   }

   void commitWriter(Cursor<T> var1) {
      if (this.activeTxCursor.get() == null) {
         var1.close();
         var1.getTx().commitAndClose();
      }
   }

   public boolean contains(long var1) {
      Cursor var4 = this.getReader();

      boolean var3;
      try {
         var3 = var4.seek(var1);
      } finally {
         this.releaseReader(var4);
      }

      return var3;
   }

   public long count() {
      return this.count(0L);
   }

   public long count(long var1) {
      Cursor var4 = this.getReader();

      try {
         var1 = var4.count(var1);
      } finally {
         this.releaseReader(var4);
      }

      return var1;
   }

   public T get(long var1) {
      Cursor var3 = this.getReader();

      Object var4;
      try {
         var4 = var3.get(var1);
      } finally {
         this.releaseReader(var3);
      }

      return (T)var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<T> get(Iterable<Long> var1) {
      ArrayList var3 = new ArrayList();
      Cursor var2 = this.getReader();

      label100: {
         Throwable var10000;
         label99: {
            Iterator var4;
            try {
               var4 = var1.iterator();
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label99;
            }

            while (true) {
               try {
                  if (!var4.hasNext()) {
                     break label100;
                  }

                  var17 = var2.get((Long)var4.next());
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var19 = false;
                  break;
               }

               if (var17 != null) {
                  try {
                     var3.add(var17);
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var20 = false;
                     break;
                  }
               }
            }
         }

         Throwable var18 = var10000;
         this.releaseReader(var2);
         throw var18;
      }

      this.releaseReader(var2);
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<T> get(long[] var1) {
      ArrayList var5 = new ArrayList(var1.length);
      Cursor var4 = this.getReader();

      Throwable var10000;
      label108: {
         int var3;
         try {
            var3 = var1.length;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var10001 = false;
            break label108;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               this.releaseReader(var4);
               return var5;
            }

            Object var6;
            try {
               var6 = var4.get(Long.valueOf(var1[var2]));
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var20 = false;
               break;
            }

            if (var6 != null) {
               try {
                  var5.add(var6);
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var21 = false;
                  break;
               }
            }

            var2++;
         }
      }

      Throwable var19 = var10000;
      this.releaseReader(var4);
      throw var19;
   }

   Cursor<T> getActiveTxCursor() {
      Transaction var3 = this.store.activeTx.get();
      if (var3 != null) {
         if (var3.isClosed()) {
            throw new IllegalStateException("Active TX is closed");
         } else {
            Cursor var2 = this.activeTxCursor.get();
            if (var2 != null && !var2.getTx().isClosed()) {
               return var2;
            } else {
               Cursor var1 = var3.createCursor(this.entityClass);
               this.activeTxCursor.set(var1);
               return var1;
            }
         }
      } else {
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<T> getAll() {
      ArrayList var3 = new ArrayList();
      Cursor var2 = this.getReader();

      Throwable var10000;
      label56: {
         Object var1;
         try {
            var1 = var2.first();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label56;
         }

         while (true) {
            if (var1 == null) {
               this.releaseReader(var2);
               return var3;
            }

            try {
               var3.add(var1);
               var1 = var2.next();
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break;
            }
         }
      }

      Throwable var10 = var10000;
      this.releaseReader(var2);
      throw var10;
   }

   public Class<T> getEntityClass() {
      return this.entityClass;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public EntityInfo<T> getEntityInfo() {
      synchronized (this){} // $VF: monitorenter 

      EntityInfo var31;
      label160: {
         Throwable var10000;
         label159: {
            label158: {
               Cursor var2;
               try {
                  if (this.entityInfo != null) {
                     break label158;
                  }

                  var2 = this.getReader();
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var10001 = false;
                  break label159;
               }

               try {
                  this.entityInfo = var2.getEntityInfo();
               } finally {
                  try {
                     this.releaseReader(var2);
                  } catch (Throwable var27) {
                     var10000 = var27;
                     boolean var32 = false;
                     break label159;
                  }
               }
            }

            label151:
            try {
               var31 = this.entityInfo;
               break label160;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var33 = false;
               break label151;
            }
         }

         Throwable var1 = var10000;
         // $VF: monitorexit
         throw var1;
      }

      // $VF: monitorexit
      return var31;
   }

   public long getId(T var1) {
      return this.idGetter.getId(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Map<Long, T> getMap(Iterable<Long> var1) {
      HashMap var3 = new HashMap();
      Cursor var2 = this.getReader();

      label60: {
         Throwable var10000;
         label59: {
            try {
               var11 = var1.iterator();
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label59;
            }

            while (true) {
               try {
                  if (!var11.hasNext()) {
                     break label60;
                  }

                  Long var4 = (Long)var11.next();
                  var3.put(var4, var2.get(var4));
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var13 = false;
                  break;
               }
            }
         }

         Throwable var12 = var10000;
         this.releaseReader(var2);
         throw var12;
      }

      this.releaseReader(var2);
      return var3;
   }

   int getPropertyId(String var1) {
      Cursor var3 = this.getReader();

      int var2;
      try {
         var2 = var3.getPropertyId(var1);
      } finally {
         this.releaseReader(var3);
      }

      return var2;
   }

   Cursor<T> getReader() {
      Cursor var1 = this.getActiveTxCursor();
      if (var1 != null) {
         return var1;
      } else {
         var1 = this.threadLocalReader.get();
         if (var1 != null) {
            Transaction var2 = var1.tx;
            if (var2.isClosed() || !var2.isRecycled()) {
               throw new IllegalStateException("Illegal reader TX state");
            }

            var2.renew();
            var1.renew();
         } else {
            var1 = this.store.beginReadTx().createCursor(this.entityClass);
            this.threadLocalReader.set(var1);
         }

         return var1;
      }
   }

   public String getReaderDebugInfo() {
      Cursor var1 = this.getReader();

      String var5;
      try {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" with ");
         var2.append(var1.getTx());
         var2.append("; store's commit count: ");
         var2.append(this.getStore().commitCount);
         var5 = var2.toString();
      } finally {
         this.releaseReader(var1);
      }

      return var5;
   }

   public List<T> getRelationBacklinkEntities(RelationInfo<T, ?> var1, long var2) {
      return this.internalGetRelationEntities(var1.sourceInfo.getEntityId(), var1.relationId, var2, true);
   }

   public long[] getRelationBacklinkIds(RelationInfo<T, ?> var1, long var2) {
      return this.internalGetRelationIds(var1.sourceInfo.getEntityId(), var1.relationId, var2, true);
   }

   public List<T> getRelationEntities(RelationInfo<?, T> var1, long var2) {
      return this.internalGetRelationEntities(var1.sourceInfo.getEntityId(), var1.relationId, var2, false);
   }

   public long[] getRelationIds(RelationInfo<?, T> var1, long var2) {
      return this.internalGetRelationIds(var1.sourceInfo.getEntityId(), var1.relationId, var2, false);
   }

   public BoxStore getStore() {
      return this.store;
   }

   Cursor<T> getWriter() {
      Cursor var1 = this.getActiveTxCursor();
      if (var1 != null) {
         return var1;
      } else {
         Transaction var4 = this.store.beginTx();

         try {
            return var4.createCursor(this.entityClass);
         } catch (RuntimeException var3) {
            var4.close();
            throw var3;
         }
      }
   }

   public <RESULT> RESULT internalCallWithReaderHandle(CallWithHandle<RESULT> var1) {
      Cursor var2 = this.getReader();

      try {
         var5 = var1.call(var2.internalHandle());
      } finally {
         this.releaseReader(var2);
      }

      return (RESULT)var5;
   }

   public <RESULT> RESULT internalCallWithWriterHandle(CallWithHandle<RESULT> var1) {
      Cursor var2 = this.getWriter();

      try {
         var5 = var1.call(var2.internalHandle());
         this.commitWriter(var2);
      } finally {
         this.releaseWriter(var2);
      }

      return (RESULT)var5;
   }

   public List<T> internalGetBacklinkEntities(int var1, Property<?> var2, long var3) {
      Cursor var5 = this.getReader();

      try {
         var8 = var5.getBacklinkEntities(var1, var2, var3);
      } finally {
         this.releaseReader(var5);
      }

      return var8;
   }

   public List<T> internalGetRelationEntities(int var1, int var2, long var3, boolean var5) {
      Cursor var6 = this.getReader();

      List var7;
      try {
         var7 = var6.getRelationEntities(var1, var2, var3, var5);
      } finally {
         this.releaseReader(var6);
      }

      return var7;
   }

   public long[] internalGetRelationIds(int var1, int var2, long var3, boolean var5) {
      Cursor var6 = this.getReader();

      long[] var7;
      try {
         var7 = var6.getRelationIds(var1, var2, var3, var5);
      } finally {
         this.releaseReader(var6);
      }

      return var7;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.count(1L) == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public long panicModeRemoveAll() {
      return this.store.panicModeRemoveAllObjects(this.getEntityInfo().getEntityId());
   }

   public long put(T var1) {
      Cursor var4 = this.getWriter();

      long var2;
      try {
         var2 = var4.put(var1);
         this.commitWriter(var4);
      } finally {
         this.releaseWriter(var4);
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void put(@Nullable Collection<T> var1) {
      if (var1 != null && !var1.isEmpty()) {
         Cursor var2 = this.getWriter();

         label113: {
            Throwable var10000;
            label112: {
               try {
                  var15 = var1.iterator();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label112;
               }

               while (true) {
                  try {
                     if (var15.hasNext()) {
                        var2.put(var15.next());
                        continue;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var17 = false;
                     break;
                  }

                  try {
                     this.commitWriter(var2);
                     break label113;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break;
                  }
               }
            }

            Throwable var16 = var10000;
            this.releaseWriter(var2);
            throw var16;
         }

         this.releaseWriter(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @SafeVarargs
   public final void put(@Nullable T... var1) {
      if (var1 != null && var1.length != 0) {
         Cursor var4 = this.getWriter();

         label120: {
            Throwable var10000;
            label127: {
               int var3;
               try {
                  var3 = var1.length;
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label127;
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  try {
                     var4.put(var1[var2]);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label127;
                  }
               }

               label107:
               try {
                  this.commitWriter(var4);
                  break label120;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label107;
               }
            }

            Throwable var17 = var10000;
            this.releaseWriter(var4);
            throw var17;
         }

         this.releaseWriter(var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void putBatched(@Nullable Collection<T> var1, int var2) {
      if (var2 < 1) {
         StringBuilder var12 = new StringBuilder();
         var12.append("Batch size must be 1 or greater but was ");
         var12.append(var2);
         throw new IllegalArgumentException(var12.toString());
      } else if (var1 != null) {
         Iterator var4 = var1.iterator();

         while (var4.hasNext()) {
            Cursor var11 = this.getWriter();
            int var3 = 0;

            while (true) {
               label96: {
                  Throwable var10000;
                  label95: {
                     if (var3 < var2) {
                        try {
                           if (var4.hasNext()) {
                              var11.put(var4.next());
                              break label96;
                           }
                        } catch (Throwable var10) {
                           var10000 = var10;
                           boolean var10001 = false;
                           break label95;
                        }
                     }

                     label89:
                     try {
                        this.commitWriter(var11);
                        break;
                     } catch (Throwable var9) {
                        var10000 = var9;
                        boolean var14 = false;
                        break label89;
                     }
                  }

                  Throwable var13 = var10000;
                  this.releaseWriter(var11);
                  throw var13;
               }

               var3++;
            }

            this.releaseWriter(var11);
         }
      }
   }

   public QueryBuilder<T> query() {
      return new QueryBuilder<>(this, this.store.internalHandle(), this.store.getDbName(this.entityClass));
   }

   public QueryBuilder<T> query(QueryCondition<T> var1) {
      return this.query().apply(var1);
   }

   void readTxFinished(Transaction var1) {
      Cursor var2 = this.activeTxCursor.get();
      if (var2 != null && var2.getTx() == var1) {
         this.activeTxCursor.remove();
         var2.close();
      }
   }

   void releaseReader(Cursor<T> var1) {
      if (this.activeTxCursor.get() == null) {
         Transaction var2 = var1.getTx();
         if (var2.isClosed() || var2.isRecycled() || !var2.isReadOnly()) {
            throw new IllegalStateException("Illegal reader TX state");
         }

         var2.recycle();
      }
   }

   void releaseWriter(Cursor<T> var1) {
      if (this.activeTxCursor.get() == null) {
         Transaction var2 = var1.getTx();
         if (!var2.isClosed()) {
            var1.close();
            var2.abort();
            var2.close();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void remove(@Nullable Collection<T> var1) {
      if (var1 != null && !var1.isEmpty()) {
         Cursor var2 = this.getWriter();

         label113: {
            Throwable var10000;
            label112: {
               try {
                  var15 = var1.iterator();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label112;
               }

               while (true) {
                  try {
                     if (var15.hasNext()) {
                        var2.deleteEntity(var2.getId(var15.next()));
                        continue;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var17 = false;
                     break;
                  }

                  try {
                     this.commitWriter(var2);
                     break label113;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break;
                  }
               }
            }

            Throwable var16 = var10000;
            this.releaseWriter(var2);
            throw var16;
         }

         this.releaseWriter(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void remove(@Nullable long... var1) {
      if (var1 != null && var1.length != 0) {
         Cursor var4 = this.getWriter();

         label120: {
            Throwable var10000;
            label127: {
               int var3;
               try {
                  var3 = var1.length;
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label127;
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  try {
                     var4.deleteEntity(var1[var2]);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label127;
                  }
               }

               label107:
               try {
                  this.commitWriter(var4);
                  break label120;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label107;
               }
            }

            Throwable var17 = var10000;
            this.releaseWriter(var4);
            throw var17;
         }

         this.releaseWriter(var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @SafeVarargs
   public final void remove(@Nullable T... var1) {
      if (var1 != null && var1.length != 0) {
         Cursor var4 = this.getWriter();

         label120: {
            Throwable var10000;
            label127: {
               int var3;
               try {
                  var3 = var1.length;
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label127;
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  try {
                     var4.deleteEntity(var4.getId(var1[var2]));
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var18 = false;
                     break label127;
                  }
               }

               label107:
               try {
                  this.commitWriter(var4);
                  break label120;
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label107;
               }
            }

            Throwable var17 = var10000;
            this.releaseWriter(var4);
            throw var17;
         }

         this.releaseWriter(var4);
      }
   }

   public boolean remove(long var1) {
      Cursor var5 = this.getWriter();

      boolean var3;
      try {
         var3 = var5.deleteEntity(var1);
         this.commitWriter(var5);
      } finally {
         this.releaseWriter(var5);
      }

      return var3;
   }

   public boolean remove(T var1) {
      Cursor var3 = this.getWriter();

      boolean var2;
      try {
         var2 = var3.deleteEntity(var3.getId(var1));
         this.commitWriter(var3);
      } finally {
         this.releaseWriter(var3);
      }

      return var2;
   }

   public void removeAll() {
      Cursor var2 = this.getWriter();

      try {
         var2.deleteAll();
         this.commitWriter(var2);
      } finally {
         this.releaseWriter(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void removeByIds(@Nullable Collection<Long> var1) {
      if (var1 != null && !var1.isEmpty()) {
         Cursor var2 = this.getWriter();

         label113: {
            Throwable var10000;
            label112: {
               try {
                  var15 = var1.iterator();
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label112;
               }

               while (true) {
                  try {
                     if (var15.hasNext()) {
                        var2.deleteEntity((Long)var15.next());
                        continue;
                     }
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var17 = false;
                     break;
                  }

                  try {
                     this.commitWriter(var2);
                     break label113;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var18 = false;
                     break;
                  }
               }
            }

            Throwable var16 = var10000;
            this.releaseWriter(var2);
            throw var16;
         }

         this.releaseWriter(var2);
      }
   }

   @Deprecated
   public void removeByKeys(@Nullable Collection<Long> var1) {
      this.removeByIds(var1);
   }

   void txCommitted(Transaction var1) {
      Cursor var2 = this.activeTxCursor.get();
      if (var2 != null) {
         this.activeTxCursor.remove();
         var2.close();
      }
   }
}

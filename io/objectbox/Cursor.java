package io.objectbox;

import io.objectbox.relation.ToMany;
import java.io.Closeable;
import java.util.List;
import javax.annotation.Nullable;

public abstract class Cursor<T> implements Closeable {
   static boolean LOG_READ_NOT_CLOSED;
   protected static final int PUT_FLAG_COMPLETE = 2;
   protected static final int PUT_FLAG_FIRST = 1;
   static boolean TRACK_CREATION_STACK;
   protected final BoxStore boxStoreForEntities;
   protected boolean closed;
   private final Throwable creationThrowable;
   protected final long cursor;
   protected final EntityInfo<T> entityInfo;
   protected final boolean readOnly;
   protected final Transaction tx;

   protected Cursor(Transaction var1, long var2, EntityInfo<T> var4, BoxStore var5) {
      if (var1 != null) {
         this.tx = var1;
         this.readOnly = var1.isReadOnly();
         this.cursor = var2;
         this.entityInfo = var4;
         this.boxStoreForEntities = var5;

         for (Property var8 : var4.getAllProperties()) {
            if (!var8.isIdVerified()) {
               var8.verifyId(this.getPropertyId(var8.dbName));
            }
         }

         Throwable var9;
         if (TRACK_CREATION_STACK) {
            var9 = new Throwable();
         } else {
            var9 = null;
         }

         this.creationThrowable = var9;
         this.nativeSetBoxStoreForEntities(var2, var5);
      } else {
         throw new IllegalArgumentException("Transaction is null");
      }
   }

   protected static native long collect002033(
      long var0,
      long var2,
      int var4,
      int var5,
      long var6,
      int var8,
      long var9,
      int var11,
      float var12,
      int var13,
      float var14,
      int var15,
      float var16,
      int var17,
      double var18,
      int var20,
      double var21,
      int var23,
      double var24
   );

   protected static native long collect004000(
      long var0, long var2, int var4, int var5, long var6, int var8, long var9, int var11, long var12, int var14, long var15
   );

   protected static native long collect313311(
      long var0,
      long var2,
      int var4,
      int var5,
      @Nullable String var6,
      int var7,
      @Nullable String var8,
      int var9,
      @Nullable String var10,
      int var11,
      @Nullable byte[] var12,
      int var13,
      long var14,
      int var16,
      long var17,
      int var19,
      long var20,
      int var22,
      int var23,
      int var24,
      int var25,
      int var26,
      int var27,
      int var28,
      float var29,
      int var30,
      double var31
   );

   protected static native long collect400000(
      long var0,
      long var2,
      int var4,
      int var5,
      @Nullable String var6,
      int var7,
      @Nullable String var8,
      int var9,
      @Nullable String var10,
      int var11,
      @Nullable String var12
   );

   protected static native long collect430000(
      long var0,
      long var2,
      int var4,
      int var5,
      @Nullable String var6,
      int var7,
      @Nullable String var8,
      int var9,
      @Nullable String var10,
      int var11,
      @Nullable String var12,
      int var13,
      @Nullable byte[] var14,
      int var15,
      @Nullable byte[] var16,
      int var17,
      @Nullable byte[] var18
   );

   protected static native long collectStringArray(long var0, long var2, int var4, int var5, @Nullable String[] var6);

   protected static native long collectStringList(long var0, long var2, int var4, int var5, @Nullable List<String> var6);

   static native boolean nativeDeleteEntity(long var0, long var2);

   static native Object nativeFirstEntity(long var0);

   static native Object nativeGetEntity(long var0, long var2);

   static native long nativeLookupKeyUsingIndex(long var0, int var2, String var3);

   static native Object nativeNextEntity(long var0);

   static native boolean nativeSeek(long var0, long var2);

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected <TARGET> void checkApplyToManyToDb(List<TARGET> var1, Class<TARGET> var2) {
      if (var1 instanceof ToMany) {
         ToMany var9 = (ToMany)var1;
         if (var9.internalCheckApplyToDbRequired()) {
            Cursor var10 = this.getRelationTargetCursor(var2);

            try {
               var9.internalApplyToDb(this, var10);
            } catch (Throwable var8) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                     throw var8;
                  }
               }

               throw var8;
            }

            if (var10 != null) {
               var10.close();
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      label66: {
         Throwable var10000;
         label70: {
            Transaction var1;
            try {
               if (this.closed) {
                  break label66;
               }

               this.closed = true;
               var1 = this.tx;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label70;
            }

            if (var1 == null) {
               break label66;
            }

            label61:
            try {
               if (!var1.getStore().isClosed()) {
                  this.nativeDestroy(this.cursor);
               }
               break label66;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label61;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   public long count(long var1) {
      return this.nativeCount(this.cursor, var1);
   }

   public void deleteAll() {
      this.nativeDeleteAll(this.cursor);
   }

   public boolean deleteEntity(long var1) {
      return nativeDeleteEntity(this.cursor, var1);
   }

   @Override
   protected void finalize() throws Throwable {
      if (!this.closed) {
         if (!this.readOnly || LOG_READ_NOT_CLOSED) {
            System.err.println("Cursor was not closed.");
            if (this.creationThrowable != null) {
               System.err.println("Cursor was initially created here:");
               this.creationThrowable.printStackTrace();
            }

            System.err.flush();
         }

         this.close();
         super.finalize();
      }
   }

   public T first() {
      return (T)nativeFirstEntity(this.cursor);
   }

   public T get(long var1) {
      return (T)nativeGetEntity(this.cursor, var1);
   }

   public List<T> getAll() {
      return this.nativeGetAllEntities(this.cursor);
   }

   List<T> getBacklinkEntities(int var1, Property<?> var2, long var3) {
      try {
         return this.nativeGetBacklinkEntities(this.cursor, var1, var2.getId(), var3);
      } catch (IllegalArgumentException var7) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Please check if the given property belongs to a valid @Relation: ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString(), var7);
      }
   }

   long[] getBacklinkIds(int var1, Property<?> var2, long var3) {
      try {
         return this.nativeGetBacklinkIds(this.cursor, var1, var2.getId(), var3);
      } catch (IllegalArgumentException var7) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Please check if the given property belongs to a valid @Relation: ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString(), var7);
      }
   }

   public EntityInfo<T> getEntityInfo() {
      return this.entityInfo;
   }

   protected abstract long getId(T var1);

   public int getPropertyId(String var1) {
      return this.nativePropertyId(this.cursor, var1);
   }

   public List<T> getRelationEntities(int var1, int var2, long var3, boolean var5) {
      return this.nativeGetRelationEntities(this.cursor, var1, var2, var3, var5);
   }

   public long[] getRelationIds(int var1, int var2, long var3, boolean var5) {
      return this.nativeGetRelationIds(this.cursor, var1, var2, var3, var5);
   }

   protected <TARGET> Cursor<TARGET> getRelationTargetCursor(Class<TARGET> var1) {
      EntityInfo var4 = this.boxStoreForEntities.getEntityInfo(var1);
      long var2 = this.nativeGetCursorFor(this.cursor, var4.getEntityId());
      return var4.getCursorFactory().createCursor(this.tx, var2, this.boxStoreForEntities);
   }

   public Transaction getTx() {
      return this.tx;
   }

   long internalHandle() {
      return this.cursor;
   }

   public boolean isClosed() {
      return this.closed;
   }

   public boolean isObsolete() {
      return this.tx.isObsolete();
   }

   long lookupKeyUsingIndex(int var1, String var2) {
      return nativeLookupKeyUsingIndex(this.cursor, var1, var2);
   }

   public void modifyRelations(int var1, long var2, long[] var4, boolean var5) {
      this.nativeModifyRelations(this.cursor, var1, var2, var4, var5);
   }

   public void modifyRelationsSingle(int var1, long var2, long var4, boolean var6) {
      this.nativeModifyRelationsSingle(this.cursor, var1, var2, var4, var6);
   }

   native long nativeCount(long var1, long var3);

   native void nativeDeleteAll(long var1);

   native void nativeDestroy(long var1);

   native List<T> nativeGetAllEntities(long var1);

   native List<T> nativeGetBacklinkEntities(long var1, int var3, int var4, long var5);

   native long[] nativeGetBacklinkIds(long var1, int var3, int var4, long var5);

   native long nativeGetCursorFor(long var1, int var3);

   native List<T> nativeGetRelationEntities(long var1, int var3, int var4, long var5, boolean var7);

   native long[] nativeGetRelationIds(long var1, int var3, int var4, long var5, boolean var7);

   native void nativeModifyRelations(long var1, int var3, long var4, long[] var6, boolean var7);

   native void nativeModifyRelationsSingle(long var1, int var3, long var4, long var6, boolean var8);

   native int nativePropertyId(long var1, String var3);

   native long nativeRenew(long var1);

   native void nativeSetBoxStoreForEntities(long var1, Object var3);

   public T next() {
      return (T)nativeNextEntity(this.cursor);
   }

   public abstract long put(T var1);

   public void renew() {
      this.nativeRenew(this.cursor);
   }

   public boolean seek(long var1) {
      return nativeSeek(this.cursor, var1);
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cursor ");
      var2.append(Long.toString(this.cursor, 16));
      String var1;
      if (this.isClosed()) {
         var1 = "(closed)";
      } else {
         var1 = "";
      }

      var2.append(var1);
      return var2.toString();
   }
}

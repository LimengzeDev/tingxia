package io.objectbox;

import io.objectbox.exception.DbException;
import io.objectbox.internal.CursorFactory;
import java.io.Closeable;
import java.io.PrintStream;

public class Transaction implements Closeable {
   static boolean TRACK_CREATION_STACK;
   private volatile boolean closed;
   private final Throwable creationThrowable;
   private int initialCommitCount;
   private final boolean readOnly;
   private final BoxStore store;
   private final long transaction;

   public Transaction(BoxStore var1, long var2, int var4) {
      this.store = var1;
      this.transaction = var2;
      this.initialCommitCount = var4;
      this.readOnly = this.nativeIsReadOnly(var2);
      Throwable var5;
      if (TRACK_CREATION_STACK) {
         var5 = new Throwable();
      } else {
         var5 = null;
      }

      this.creationThrowable = var5;
   }

   public void abort() {
      this.checkOpen();
      this.nativeAbort(this.transaction);
   }

   void checkOpen() {
      if (this.closed) {
         throw new IllegalStateException("Transaction is closed");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      label340: {
         Throwable var10000;
         label339: {
            label344: {
               boolean var1;
               boolean var2;
               try {
                  if (this.closed) {
                     break label340;
                  }

                  this.closed = true;
                  this.store.unregisterTransaction(this);
                  if (this.nativeIsOwnerThread(this.transaction)) {
                     break label344;
                  }

                  var2 = this.nativeIsActive(this.transaction);
                  var1 = this.nativeIsRecycled(this.transaction);
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var10001 = false;
                  break label339;
               }

               if (var2 || var1) {
                  String var62;
                  try {
                     StringBuilder var3 = new StringBuilder();
                     var3.append(" (initial commit count: ");
                     var3.append(this.initialCommitCount);
                     var3.append(").");
                     var62 = var3.toString();
                  } catch (Throwable var59) {
                     var10000 = var59;
                     boolean var66 = false;
                     break label339;
                  }

                  if (var2) {
                     try {
                        PrintStream var5 = System.err;
                        StringBuilder var4 = new StringBuilder();
                        var4.append("Transaction is still active");
                        var4.append(var62);
                        var5.println(var4.toString());
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var67 = false;
                        break label339;
                     }
                  } else {
                     try {
                        PrintStream var65 = System.out;
                        StringBuilder var64 = new StringBuilder();
                        var64.append("Hint: use closeThreadResources() to avoid finalizing recycled transactions");
                        var64.append(var62);
                        var65.println(var64.toString());
                        System.out.flush();
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var68 = false;
                        break label339;
                     }
                  }

                  try {
                     if (this.creationThrowable != null) {
                        System.err.println("Transaction was initially created here:");
                        this.creationThrowable.printStackTrace();
                     }
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var69 = false;
                     break label339;
                  }

                  try {
                     System.err.flush();
                  } catch (Throwable var56) {
                     var10000 = var56;
                     boolean var70 = false;
                     break label339;
                  }
               }
            }

            label314:
            try {
               if (!this.store.isClosed()) {
                  this.nativeDestroy(this.transaction);
               }
               break label340;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var71 = false;
               break label314;
            }
         }

         Throwable var63 = var10000;
         // $VF: monitorexit
         throw var63;
      }

      // $VF: monitorexit
   }

   public void commit() {
      this.checkOpen();
      int[] var1 = this.nativeCommit(this.transaction);
      this.store.txCommitted(this, var1);
   }

   public void commitAndClose() {
      this.commit();
      this.close();
   }

   public <T> Cursor<T> createCursor(Class<T> var1) {
      this.checkOpen();
      EntityInfo var4 = this.store.getEntityInfo(var1);
      CursorFactory var5 = var4.getCursorFactory();
      long var2 = this.nativeCreateCursor(this.transaction, var4.getDbName(), var1);
      if (var2 != 0L) {
         return var5.createCursor(this, var2, this.store);
      } else {
         throw new DbException("Could not create native cursor");
      }
   }

   public KeyValueCursor createKeyValueCursor() {
      this.checkOpen();
      return new KeyValueCursor(this.nativeCreateKeyValueCursor(this.transaction));
   }

   @Override
   protected void finalize() throws Throwable {
      this.close();
      super.finalize();
   }

   public BoxStore getStore() {
      return this.store;
   }

   long internalHandle() {
      return this.transaction;
   }

   public boolean isActive() {
      this.checkOpen();
      return this.nativeIsActive(this.transaction);
   }

   public boolean isClosed() {
      return this.closed;
   }

   public boolean isObsolete() {
      boolean var1;
      if (this.initialCommitCount != this.store.commitCount) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isReadOnly() {
      return this.readOnly;
   }

   public boolean isRecycled() {
      this.checkOpen();
      return this.nativeIsRecycled(this.transaction);
   }

   native void nativeAbort(long var1);

   native int[] nativeCommit(long var1);

   native long nativeCreateCursor(long var1, String var3, Class<?> var4);

   native long nativeCreateKeyValueCursor(long var1);

   native void nativeDestroy(long var1);

   native boolean nativeIsActive(long var1);

   native boolean nativeIsOwnerThread(long var1);

   native boolean nativeIsReadOnly(long var1);

   native boolean nativeIsRecycled(long var1);

   native void nativeRecycle(long var1);

   native void nativeRenew(long var1);

   native void nativeReset(long var1);

   public void recycle() {
      this.checkOpen();
      this.nativeRecycle(this.transaction);
   }

   public void renew() {
      this.checkOpen();
      this.initialCommitCount = this.store.commitCount;
      this.nativeRenew(this.transaction);
   }

   public void reset() {
      this.checkOpen();
      this.initialCommitCount = this.store.commitCount;
      this.nativeReset(this.transaction);
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("TX ");
      var2.append(Long.toString(this.transaction, 16));
      var2.append(" (");
      String var1;
      if (this.readOnly) {
         var1 = "read-only";
      } else {
         var1 = "write";
      }

      var2.append(var1);
      var2.append(", initialCommitCount=");
      var2.append(this.initialCommitCount);
      var2.append(")");
      return var2.toString();
   }
}

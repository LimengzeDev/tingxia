package io.objectbox;

import io.objectbox.sync.SyncClient;
import javax.annotation.Nullable;

public class InternalAccess {
   public static <T> void commitWriter(Box<T> var0, Cursor<T> var1) {
      var0.commitWriter(var1);
   }

   public static void enableCreationStackTracking() {
      Transaction.TRACK_CREATION_STACK = true;
      Cursor.TRACK_CREATION_STACK = true;
   }

   public static Transaction getActiveTx(BoxStore var0) {
      Transaction var1 = var0.activeTx.get();
      if (var1 != null) {
         var1.checkOpen();
         return var1;
      } else {
         throw new IllegalStateException("No active transaction");
      }
   }

   public static <T> Cursor<T> getActiveTxCursor(Box<T> var0) {
      return var0.getActiveTxCursor();
   }

   public static <T> long getActiveTxCursorHandle(Box<T> var0) {
      return var0.getActiveTxCursor().internalHandle();
   }

   public static long getHandle(BoxStore var0) {
      return var0.internalHandle();
   }

   public static long getHandle(Cursor var0) {
      return var0.internalHandle();
   }

   public static long getHandle(Transaction var0) {
      return var0.internalHandle();
   }

   public static <T> Cursor<T> getReader(Box<T> var0) {
      return var0.getReader();
   }

   public static <T> Cursor<T> getWriter(Box<T> var0) {
      return var0.getWriter();
   }

   public static <T> void releaseReader(Box<T> var0, Cursor<T> var1) {
      var0.releaseReader(var1);
   }

   public static <T> void releaseWriter(Box<T> var0, Cursor<T> var1) {
      var0.releaseWriter(var1);
   }

   public static void setSyncClient(BoxStore var0, @Nullable SyncClient var1) {
      var0.setSyncClient(var1);
   }
}

package io.objectbox.internal;

import io.objectbox.InternalAccess;
import io.objectbox.Transaction;
import io.objectbox.exception.DbException;
import java.io.Closeable;

public class DebugCursor implements Closeable {
   private boolean closed;
   private final long handle;
   private final Transaction tx;

   public DebugCursor(Transaction var1, long var2) {
      this.tx = var1;
      this.handle = var2;
   }

   public static DebugCursor create(Transaction var0) {
      long var1 = nativeCreate(InternalAccess.getHandle(var0));
      if (var1 != 0L) {
         return new DebugCursor(var0, var1);
      } else {
         throw new DbException("Could not create native debug cursor");
      }
   }

   static native long nativeCreate(long var0);

   static native void nativeDestroy(long var0);

   static native byte[] nativeGet(long var0, byte[] var2);

   static native byte[] nativeSeekOrNext(long var0, byte[] var2);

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
                  nativeDestroy(this.handle);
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

   @Override
   protected void finalize() throws Throwable {
      if (!this.closed) {
         this.close();
         super.finalize();
      }
   }

   public byte[] get(byte[] var1) {
      return nativeGet(this.handle, var1);
   }

   public byte[] seekOrNext(byte[] var1) {
      return nativeSeekOrNext(this.handle, var1);
   }
}

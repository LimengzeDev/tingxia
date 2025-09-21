package com.google.common.io;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class CharSequenceReader extends Reader {
   private int mark;
   private int pos;
   @CheckForNull
   private CharSequence seq;

   public CharSequenceReader(CharSequence var1) {
      this.seq = Preconditions.checkNotNull(var1);
   }

   private void checkOpen() throws IOException {
      if (this.seq == null) {
         throw new IOException("reader closed");
      }
   }

   private boolean hasRemaining() {
      boolean var1;
      if (this.remaining() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private int remaining() {
      Objects.requireNonNull(this.seq);
      return this.seq.length() - this.pos;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void close() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.seq = null;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void mark(int var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      try {
         Preconditions.checkArgument(var2, "readAheadLimit (%s) may not be negative", var1);
         this.checkOpen();
         this.mark = this.pos;
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public boolean markSupported() {
      return true;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read() throws IOException {
      synchronized (this){} // $VF: monitorenter 
      boolean var4 = false /* VF: Semaphore variable */;

      int var1;
      label30: {
         try {
            var4 = true;
            this.checkOpen();
            Objects.requireNonNull(this.seq);
            if (this.hasRemaining()) {
               CharSequence var2 = this.seq;
               var1 = this.pos++;
               var1 = var2.charAt(var1);
               var4 = false;
               break label30;
            }

            var4 = false;
         } finally {
            if (var4) {
               // $VF: monitorexit
            }
         }

         var1 = -1;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read(CharBuffer var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label121: {
         boolean var5;
         try {
            Preconditions.checkNotNull(var1);
            this.checkOpen();
            Objects.requireNonNull(this.seq);
            var5 = this.hasRemaining();
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var10001 = false;
            break label121;
         }

         if (!var5) {
            // $VF: monitorexit
            return -1;
         }

         int var3;
         try {
            var3 = Math.min(var1.remaining(), this.remaining());
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var20 = false;
            break label121;
         }

         int var2 = 0;

         while (true) {
            if (var2 >= var3) {
               // $VF: monitorexit
               return var3;
            }

            try {
               CharSequence var6 = this.seq;
               int var4 = this.pos++;
               var1.put(var6.charAt(var4));
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var21 = false;
               break;
            }

            var2++;
         }
      }

      Throwable var19 = var10000;
      // $VF: monitorexit
      throw var19;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read(char[] var1, int var2, int var3) throws IOException {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label121: {
         boolean var6;
         try {
            Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);
            this.checkOpen();
            Objects.requireNonNull(this.seq);
            var6 = this.hasRemaining();
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var10001 = false;
            break label121;
         }

         if (!var6) {
            // $VF: monitorexit
            return -1;
         }

         int var4;
         try {
            var4 = Math.min(var3, this.remaining());
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var22 = false;
            break label121;
         }

         var3 = 0;

         while (true) {
            if (var3 >= var4) {
               // $VF: monitorexit
               return var4;
            }

            try {
               CharSequence var7 = this.seq;
               int var5 = this.pos++;
               var1[var2 + var3] = var7.charAt(var5);
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var23 = false;
               break;
            }

            var3++;
         }
      }

      Throwable var20 = var10000;
      // $VF: monitorexit
      throw var20;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean ready() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.checkOpen();
      } finally {
         // $VF: monitorexit
      }

      return true;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void reset() throws IOException {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.checkOpen();
         this.pos = this.mark;
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long skip(long var1) throws IOException {
      synchronized (this){} // $VF: monitorenter 
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var7 = false /* VF: Semaphore variable */;

      int var3;
      try {
         var7 = true;
         Preconditions.checkArgument(var4, "n (%s) may not be negative", var1);
         this.checkOpen();
         var3 = (int)Math.min((long)this.remaining(), var1);
         this.pos += var3;
         var7 = false;
      } finally {
         if (var7) {
            // $VF: monitorexit
         }
      }

      var1 = (long)var3;
      // $VF: monitorexit
      return var1;
   }
}

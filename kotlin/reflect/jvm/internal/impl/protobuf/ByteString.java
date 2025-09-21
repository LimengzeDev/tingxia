package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public abstract class ByteString implements Iterable<Byte> {
   static final boolean $assertionsDisabled = false;
   public static final ByteString EMPTY = new LiteralByteString(new byte[0]);

   ByteString() {
   }

   private static ByteString balancedConcat(Iterator<ByteString> var0, int var1) {
      ByteString var3;
      if (var1 == 1) {
         var3 = (ByteString)var0.next();
      } else {
         int var2 = var1 >>> 1;
         var3 = balancedConcat(var0, var2).concat(balancedConcat(var0, var1 - var2));
      }

      return var3;
   }

   public static ByteString copyFrom(Iterable<ByteString> var0) {
      Object var3;
      if (!(var0 instanceof Collection)) {
         ArrayList var1 = new ArrayList();
         Iterator var2 = var0.iterator();

         while (true) {
            var3 = var1;
            if (!var2.hasNext()) {
               break;
            }

            var1.add((ByteString)var2.next());
         }
      } else {
         var3 = (Collection)var0;
      }

      if (var3.isEmpty()) {
         var3 = EMPTY;
      } else {
         var3 = balancedConcat(var3.iterator(), var3.size());
      }

      return var3;
   }

   public static ByteString copyFrom(byte[] var0) {
      return copyFrom(var0, 0, var0.length);
   }

   public static ByteString copyFrom(byte[] var0, int var1, int var2) {
      byte[] var3 = new byte[var2];
      System.arraycopy(var0, var1, var3, 0, var2);
      return new LiteralByteString(var3);
   }

   public static ByteString copyFromUtf8(String var0) {
      try {
         return new LiteralByteString(var0.getBytes("UTF-8"));
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException("UTF-8 not supported?", var1);
      }
   }

   public static ByteString.Output newOutput() {
      return new ByteString.Output(128);
   }

   public ByteString concat(ByteString var1) {
      int var2 = this.size();
      int var3 = var1.size();
      if ((long)var2 + (long)var3 < 2147483647L) {
         return RopeByteString.concatenate(this, var1);
      } else {
         StringBuilder var4 = new StringBuilder(53);
         var4.append("ByteString would be too long: ");
         var4.append(var2);
         var4.append("+");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void copyTo(byte[] var1, int var2, int var3, int var4) {
      if (var2 >= 0) {
         if (var3 >= 0) {
            if (var4 >= 0) {
               int var5 = var2 + var4;
               if (var5 <= this.size()) {
                  var5 = var3 + var4;
                  if (var5 <= var1.length) {
                     if (var4 > 0) {
                        this.copyToInternal(var1, var2, var3, var4);
                     }
                  } else {
                     StringBuilder var10 = new StringBuilder(34);
                     var10.append("Target end offset < 0: ");
                     var10.append(var5);
                     throw new IndexOutOfBoundsException(var10.toString());
                  }
               } else {
                  StringBuilder var9 = new StringBuilder(34);
                  var9.append("Source end offset < 0: ");
                  var9.append(var5);
                  throw new IndexOutOfBoundsException(var9.toString());
               }
            } else {
               StringBuilder var8 = new StringBuilder(23);
               var8.append("Length < 0: ");
               var8.append(var4);
               throw new IndexOutOfBoundsException(var8.toString());
            }
         } else {
            StringBuilder var7 = new StringBuilder(30);
            var7.append("Target offset < 0: ");
            var7.append(var3);
            throw new IndexOutOfBoundsException(var7.toString());
         }
      } else {
         StringBuilder var6 = new StringBuilder(30);
         var6.append("Source offset < 0: ");
         var6.append(var2);
         throw new IndexOutOfBoundsException(var6.toString());
      }
   }

   protected abstract void copyToInternal(byte[] var1, int var2, int var3, int var4);

   protected abstract int getTreeDepth();

   protected abstract boolean isBalanced();

   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public abstract boolean isValidUtf8();

   public abstract ByteString.ByteIterator iterator();

   public abstract CodedInputStream newCodedInput();

   protected abstract int partialHash(int var1, int var2, int var3);

   protected abstract int partialIsValidUtf8(int var1, int var2, int var3);

   protected abstract int peekCachedHashCode();

   public abstract int size();

   public byte[] toByteArray() {
      int var1 = this.size();
      if (var1 == 0) {
         return Internal.EMPTY_BYTE_ARRAY;
      } else {
         byte[] var2 = new byte[var1];
         this.copyToInternal(var2, 0, 0, var1);
         return var2;
      }
   }

   @Override
   public String toString() {
      return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
   }

   public abstract String toString(String var1) throws UnsupportedEncodingException;

   public String toStringUtf8() {
      try {
         return this.toString("UTF-8");
      } catch (UnsupportedEncodingException var2) {
         throw new RuntimeException("UTF-8 not supported?", var2);
      }
   }

   void writeTo(OutputStream var1, int var2, int var3) throws IOException {
      if (var2 >= 0) {
         if (var3 >= 0) {
            int var4 = var2 + var3;
            if (var4 <= this.size()) {
               if (var3 > 0) {
                  this.writeToInternal(var1, var2, var3);
               }
            } else {
               StringBuilder var7 = new StringBuilder(39);
               var7.append("Source end offset exceeded: ");
               var7.append(var4);
               throw new IndexOutOfBoundsException(var7.toString());
            }
         } else {
            StringBuilder var6 = new StringBuilder(23);
            var6.append("Length < 0: ");
            var6.append(var3);
            throw new IndexOutOfBoundsException(var6.toString());
         }
      } else {
         StringBuilder var5 = new StringBuilder(30);
         var5.append("Source offset < 0: ");
         var5.append(var2);
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   abstract void writeToInternal(OutputStream var1, int var2, int var3) throws IOException;

   public interface ByteIterator extends Iterator<Byte> {
      byte nextByte();
   }

   public static final class Output extends OutputStream {
      private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
      private byte[] buffer;
      private int bufferPos;
      private final ArrayList<ByteString> flushedBuffers;
      private int flushedBuffersTotalBytes;
      private final int initialCapacity;

      Output(int var1) {
         if (var1 >= 0) {
            this.initialCapacity = var1;
            this.flushedBuffers = new ArrayList<>();
            this.buffer = new byte[var1];
         } else {
            throw new IllegalArgumentException("Buffer size < 0");
         }
      }

      private byte[] copyArray(byte[] var1, int var2) {
         byte[] var3 = new byte[var2];
         System.arraycopy(var1, 0, var3, 0, Math.min(var1.length, var2));
         return var3;
      }

      private void flushFullBuffer(int var1) {
         this.flushedBuffers.add(new LiteralByteString(this.buffer));
         int var2 = this.flushedBuffersTotalBytes + this.buffer.length;
         this.flushedBuffersTotalBytes = var2;
         this.buffer = new byte[Math.max(this.initialCapacity, Math.max(var1, var2 >>> 1))];
         this.bufferPos = 0;
      }

      private void flushLastBuffer() {
         int var1 = this.bufferPos;
         byte[] var2 = this.buffer;
         if (var1 < var2.length) {
            if (var1 > 0) {
               var2 = this.copyArray(var2, var1);
               this.flushedBuffers.add(new LiteralByteString(var2));
            }
         } else {
            this.flushedBuffers.add(new LiteralByteString(this.buffer));
            this.buffer = EMPTY_BYTE_ARRAY;
         }

         this.flushedBuffersTotalBytes = this.flushedBuffersTotalBytes + this.bufferPos;
         this.bufferPos = 0;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public int size() {
         synchronized (this){} // $VF: monitorenter 

         int var1;
         int var2;
         try {
            var2 = this.flushedBuffersTotalBytes;
            var1 = this.bufferPos;
         } finally {
            // $VF: monitorexit
         }

         return var2 + var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public ByteString toByteString() {
         synchronized (this){} // $VF: monitorenter 

         ByteString var1;
         try {
            this.flushLastBuffer();
            var1 = ByteString.copyFrom(this.flushedBuffers);
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      @Override
      public String toString() {
         return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
      }

      // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void write(int var1) {
         synchronized (this){} // $VF: monitorenter 
         boolean var5 = false /* VF: Semaphore variable */;

         int var2;
         byte[] var3;
         try {
            var5 = true;
            if (this.bufferPos == this.buffer.length) {
               this.flushFullBuffer(1);
            }

            var3 = this.buffer;
            var2 = this.bufferPos++;
            var5 = false;
         } finally {
            if (var5) {
               // $VF: monitorexit
            }
         }

         var3[var2] = (byte)var1;
         // $VF: monitorexit
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void write(byte[] var1, int var2, int var3) {
         synchronized (this){} // $VF: monitorenter 

         label120: {
            Throwable var10000;
            label119: {
               int var4;
               int var5;
               byte[] var6;
               try {
                  var6 = this.buffer;
                  var5 = var6.length;
                  var4 = this.bufferPos;
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var10001 = false;
                  break label119;
               }

               if (var3 <= var5 - var4) {
                  label109:
                  try {
                     System.arraycopy(var1, var2, var6, var4, var3);
                     this.bufferPos += var3;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var30 = false;
                     break label109;
                  }
               } else {
                  label124: {
                     try {
                        var5 = var6.length - var4;
                        System.arraycopy(var1, var2, var6, var4, var5);
                     } catch (Throwable var25) {
                        var10000 = var25;
                        boolean var31 = false;
                        break label124;
                     }

                     var3 -= var5;

                     label111:
                     try {
                        this.flushFullBuffer(var3);
                        System.arraycopy(var1, var2 + var5, this.buffer, 0, var3);
                        this.bufferPos = var3;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        boolean var32 = false;
                        break label111;
                     }
                  }
               }
               break label120;
            }

            Throwable var27 = var10000;
            // $VF: monitorexit
            throw var27;
         }

         // $VF: monitorexit
      }
   }
}

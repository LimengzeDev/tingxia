package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ByteStreams {
   private static final int BUFFER_SIZE = 8192;
   private static final int MAX_ARRAY_LEN = 2147483639;
   private static final OutputStream NULL_OUTPUT_STREAM = new OutputStream() {
      @Override
      public String toString() {
         return "ByteStreams.nullOutputStream()";
      }

      @Override
      public void write(int var1) {
      }

      @Override
      public void write(byte[] var1) {
         Preconditions.checkNotNull(var1);
      }

      @Override
      public void write(byte[] var1, int var2, int var3) {
         Preconditions.checkNotNull(var1);
      }
   };
   private static final int TO_BYTE_ARRAY_DEQUE_SIZE = 20;
   private static final int ZERO_COPY_CHUNK_SIZE = 524288;

   private ByteStreams() {
   }

   private static byte[] combineBuffers(Queue<byte[]> var0, int var1) {
      byte[] var4 = new byte[var1];
      int var2 = var1;

      while (var2 > 0) {
         byte[] var5 = (byte[])var0.remove();
         int var3 = Math.min(var2, var5.length);
         System.arraycopy(var5, 0, var4, var1 - var2, var3);
         var2 -= var3;
      }

      return var4;
   }

   public static long copy(InputStream var0, OutputStream var1) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      byte[] var5 = createBuffer();
      long var3 = 0L;

      while (true) {
         int var2 = var0.read(var5);
         if (var2 == -1) {
            return var3;
         }

         var1.write(var5, 0, var2);
         var3 += (long)var2;
      }
   }

   public static long copy(ReadableByteChannel var0, WritableByteChannel var1) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      boolean var10 = var0 instanceof FileChannel;
      long var2 = 0L;
      if (var10) {
         FileChannel var12 = (FileChannel)var0;
         long var4 = var12.position();
         var2 = var4;

         while (true) {
            long var8 = var12.transferTo(var2, 524288L, var1);
            long var6 = var2 + var8;
            var12.position(var6);
            var2 = var6;
            if (var8 <= 0L) {
               var2 = var6;
               if (var6 >= var12.size()) {
                  return var6 - var4;
               }
            }
         }
      } else {
         ByteBuffer var11 = ByteBuffer.wrap(createBuffer());

         while (var0.read(var11) != -1) {
            Java8Compatibility.flip(var11);

            while (var11.hasRemaining()) {
               var2 += (long)var1.write(var11);
            }

            Java8Compatibility.clear(var11);
         }

         return var2;
      }
   }

   static byte[] createBuffer() {
      return new byte[8192];
   }

   public static long exhaust(InputStream var0) throws IOException {
      byte[] var5 = createBuffer();
      long var1 = 0L;

      while (true) {
         long var3 = (long)var0.read(var5);
         if (var3 == -1L) {
            return var1;
         }

         var1 += var3;
      }
   }

   public static InputStream limit(InputStream var0, long var1) {
      return new ByteStreams.LimitedInputStream(var0, var1);
   }

   public static ByteArrayDataInput newDataInput(ByteArrayInputStream var0) {
      return new ByteStreams.ByteArrayDataInputStream(Preconditions.checkNotNull(var0));
   }

   public static ByteArrayDataInput newDataInput(byte[] var0) {
      return newDataInput(new ByteArrayInputStream(var0));
   }

   public static ByteArrayDataInput newDataInput(byte[] var0, int var1) {
      Preconditions.checkPositionIndex(var1, var0.length);
      return newDataInput(new ByteArrayInputStream(var0, var1, var0.length - var1));
   }

   public static ByteArrayDataOutput newDataOutput() {
      return newDataOutput(new ByteArrayOutputStream());
   }

   public static ByteArrayDataOutput newDataOutput(int var0) {
      if (var0 >= 0) {
         return newDataOutput(new ByteArrayOutputStream(var0));
      } else {
         throw new IllegalArgumentException(String.format("Invalid size: %s", var0));
      }
   }

   public static ByteArrayDataOutput newDataOutput(ByteArrayOutputStream var0) {
      return new ByteStreams.ByteArrayDataOutputStream(Preconditions.checkNotNull(var0));
   }

   public static OutputStream nullOutputStream() {
      return NULL_OUTPUT_STREAM;
   }

   public static int read(InputStream var0, byte[] var1, int var2, int var3) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      int var4 = 0;
      if (var3 < 0) {
         throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", var3));
      } else {
         Preconditions.checkPositionIndexes(var2, var2 + var3, var1.length);

         while (var4 < var3) {
            int var5 = var0.read(var1, var2 + var4, var3 - var4);
            if (var5 == -1) {
               break;
            }

            var4 += var5;
         }

         return var4;
      }
   }

   @ParametricNullness
   public static <T> T readBytes(InputStream var0, ByteProcessor<T> var1) throws IOException {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      byte[] var3 = createBuffer();

      int var2;
      do {
         var2 = var0.read(var3);
      } while (var2 != -1 && var1.processBytes(var3, 0, var2));

      return (T)var1.getResult();
   }

   public static void readFully(InputStream var0, byte[] var1) throws IOException {
      readFully(var0, var1, 0, var1.length);
   }

   public static void readFully(InputStream var0, byte[] var1, int var2, int var3) throws IOException {
      var2 = read(var0, var1, var2, var3);
      if (var2 != var3) {
         StringBuilder var4 = new StringBuilder(81);
         var4.append("reached end of stream after reading ");
         var4.append(var2);
         var4.append(" bytes; ");
         var4.append(var3);
         var4.append(" bytes expected");
         throw new EOFException(var4.toString());
      }
   }

   public static void skipFully(InputStream var0, long var1) throws IOException {
      long var3 = skipUpTo(var0, var1);
      if (var3 < var1) {
         StringBuilder var5 = new StringBuilder(100);
         var5.append("reached end of stream after skipping ");
         var5.append(var3);
         var5.append(" bytes; ");
         var5.append(var1);
         var5.append(" bytes expected");
         throw new EOFException(var5.toString());
      }
   }

   private static long skipSafely(InputStream var0, long var1) throws IOException {
      int var3 = var0.available();
      if (var3 == 0) {
         var1 = 0L;
      } else {
         var1 = var0.skip(Math.min((long)var3, var1));
      }

      return var1;
   }

   static long skipUpTo(InputStream var0, long var1) throws IOException {
      byte[] var12 = null;
      long var4 = 0L;

      while (var4 < var1) {
         long var10 = var1 - var4;
         long var8 = skipSafely(var0, var10);
         byte[] var13 = var12;
         long var6 = var8;
         if (var8 == 0L) {
            int var3 = (int)Math.min(var10, 8192L);
            var13 = var12;
            if (var12 == null) {
               var13 = new byte[var3];
            }

            var8 = (long)var0.read(var13, 0, var3);
            var6 = var8;
            if (var8 == -1L) {
               break;
            }
         }

         var4 += var6;
         var12 = var13;
      }

      return var4;
   }

   public static byte[] toByteArray(InputStream var0) throws IOException {
      Preconditions.checkNotNull(var0);
      return toByteArrayInternal(var0, new ArrayDeque<>(20), 0);
   }

   static byte[] toByteArray(InputStream var0, long var1) throws IOException {
      boolean var7;
      if (var1 >= 0L) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7, "expectedSize (%s) must be non-negative", var1);
      if (var1 <= 2147483639L) {
         int var4 = (int)var1;
         byte[] var8 = new byte[var4];
         int var3 = var4;

         while (var3 > 0) {
            int var6 = var4 - var3;
            int var5 = var0.read(var8, var6, var3);
            if (var5 == -1) {
               return Arrays.copyOf(var8, var6);
            }

            var3 -= var5;
         }

         var3 = var0.read();
         if (var3 == -1) {
            return var8;
         } else {
            ArrayDeque var9 = new ArrayDeque(22);
            var9.add(var8);
            var9.add(new byte[]{(byte)var3});
            return toByteArrayInternal(var0, var9, var4 + 1);
         }
      } else {
         StringBuilder var10 = new StringBuilder(62);
         var10.append(var1);
         var10.append(" bytes is too large to fit in a byte array");
         throw new OutOfMemoryError(var10.toString());
      }
   }

   private static byte[] toByteArrayInternal(InputStream var0, Queue<byte[]> var1, int var2) throws IOException {
      int var4 = 8192;
      int var3 = var2;

      for (int var8 = var4; var3 < 2147483639; var8 = IntMath.saturatedMultiply(var8, 2)) {
         int var5 = Math.min(var8, 2147483639 - var3);
         byte[] var7 = new byte[var5];
         var1.add(var7);
         var4 = 0;

         while (var4 < var5) {
            int var6 = var0.read(var7, var4, var5 - var4);
            if (var6 == -1) {
               return combineBuffers(var1, var3);
            }

            var4 += var6;
            var3 += var6;
         }
      }

      if (var0.read() == -1) {
         return combineBuffers(var1, 2147483639);
      } else {
         throw new OutOfMemoryError("input is too large to fit in a byte array");
      }
   }

   private static class ByteArrayDataInputStream implements ByteArrayDataInput {
      final DataInput input;

      ByteArrayDataInputStream(ByteArrayInputStream var1) {
         this.input = new DataInputStream(var1);
      }

      @Override
      public boolean readBoolean() {
         try {
            return this.input.readBoolean();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public byte readByte() {
         try {
            return this.input.readByte();
         } catch (EOFException var3) {
            throw new IllegalStateException(var3);
         } catch (IOException var4) {
            throw new AssertionError(var4);
         }
      }

      @Override
      public char readChar() {
         try {
            return this.input.readChar();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public double readDouble() {
         try {
            return this.input.readDouble();
         } catch (IOException var4) {
            throw new IllegalStateException(var4);
         }
      }

      @Override
      public float readFloat() {
         try {
            return this.input.readFloat();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public void readFully(byte[] var1) {
         try {
            this.input.readFully(var1);
         } catch (IOException var2) {
            throw new IllegalStateException(var2);
         }
      }

      @Override
      public void readFully(byte[] var1, int var2, int var3) {
         try {
            this.input.readFully(var1, var2, var3);
         } catch (IOException var4) {
            throw new IllegalStateException(var4);
         }
      }

      @Override
      public int readInt() {
         try {
            return this.input.readInt();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @CheckForNull
      @Override
      public String readLine() {
         try {
            return this.input.readLine();
         } catch (IOException var2) {
            throw new IllegalStateException(var2);
         }
      }

      @Override
      public long readLong() {
         try {
            return this.input.readLong();
         } catch (IOException var4) {
            throw new IllegalStateException(var4);
         }
      }

      @Override
      public short readShort() {
         try {
            return this.input.readShort();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public String readUTF() {
         try {
            return this.input.readUTF();
         } catch (IOException var2) {
            throw new IllegalStateException(var2);
         }
      }

      @Override
      public int readUnsignedByte() {
         try {
            return this.input.readUnsignedByte();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public int readUnsignedShort() {
         try {
            return this.input.readUnsignedShort();
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }

      @Override
      public int skipBytes(int var1) {
         try {
            return this.input.skipBytes(var1);
         } catch (IOException var3) {
            throw new IllegalStateException(var3);
         }
      }
   }

   private static class ByteArrayDataOutputStream implements ByteArrayDataOutput {
      final ByteArrayOutputStream byteArrayOutputStream;
      final DataOutput output;

      ByteArrayDataOutputStream(ByteArrayOutputStream var1) {
         this.byteArrayOutputStream = var1;
         this.output = new DataOutputStream(var1);
      }

      @Override
      public byte[] toByteArray() {
         return this.byteArrayOutputStream.toByteArray();
      }

      @Override
      public void write(int var1) {
         try {
            this.output.write(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void write(byte[] var1) {
         try {
            this.output.write(var1);
         } catch (IOException var2) {
            throw new AssertionError(var2);
         }
      }

      @Override
      public void write(byte[] var1, int var2, int var3) {
         try {
            this.output.write(var1, var2, var3);
         } catch (IOException var4) {
            throw new AssertionError(var4);
         }
      }

      @Override
      public void writeBoolean(boolean var1) {
         try {
            this.output.writeBoolean(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeByte(int var1) {
         try {
            this.output.writeByte(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeBytes(String var1) {
         try {
            this.output.writeBytes(var1);
         } catch (IOException var2) {
            throw new AssertionError(var2);
         }
      }

      @Override
      public void writeChar(int var1) {
         try {
            this.output.writeChar(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeChars(String var1) {
         try {
            this.output.writeChars(var1);
         } catch (IOException var2) {
            throw new AssertionError(var2);
         }
      }

      @Override
      public void writeDouble(double var1) {
         try {
            this.output.writeDouble(var1);
         } catch (IOException var4) {
            throw new AssertionError(var4);
         }
      }

      @Override
      public void writeFloat(float var1) {
         try {
            this.output.writeFloat(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeInt(int var1) {
         try {
            this.output.writeInt(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeLong(long var1) {
         try {
            this.output.writeLong(var1);
         } catch (IOException var4) {
            throw new AssertionError(var4);
         }
      }

      @Override
      public void writeShort(int var1) {
         try {
            this.output.writeShort(var1);
         } catch (IOException var3) {
            throw new AssertionError(var3);
         }
      }

      @Override
      public void writeUTF(String var1) {
         try {
            this.output.writeUTF(var1);
         } catch (IOException var2) {
            throw new AssertionError(var2);
         }
      }
   }

   private static final class LimitedInputStream extends FilterInputStream {
      private long left;
      private long mark = -1L;

      LimitedInputStream(InputStream var1, long var2) {
         super(var1);
         Preconditions.checkNotNull(var1);
         boolean var4;
         if (var2 >= 0L) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "limit must be non-negative");
         this.left = var2;
      }

      @Override
      public int available() throws IOException {
         return (int)Math.min((long)this.in.available(), this.left);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void mark(int var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.in.mark(var1);
            this.mark = this.left;
         } finally {
            // $VF: monitorexit
         }
      }

      @Override
      public int read() throws IOException {
         if (this.left == 0L) {
            return -1;
         } else {
            int var1 = this.in.read();
            if (var1 != -1) {
               this.left--;
            }

            return var1;
         }
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         long var4 = this.left;
         if (var4 == 0L) {
            return -1;
         } else {
            var3 = (int)Math.min((long)var3, var4);
            var2 = this.in.read(var1, var2, var3);
            if (var2 != -1) {
               this.left -= (long)var2;
            }

            return var2;
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void reset() throws IOException {
         synchronized (this) {
            if (!this.in.markSupported()) {
               IOException var3 = new IOException("Mark not supported");
               throw var3;
            }

            if (this.mark == -1L) {
               IOException var1 = new IOException("Mark not set");
               throw var1;
            }

            this.in.reset();
            this.left = this.mark;
         }

         // $VF: monitorexit
      }

      @Override
      public long skip(long var1) throws IOException {
         var1 = Math.min(var1, this.left);
         var1 = this.in.skip(var1);
         this.left -= var1;
         return var1;
      }
   }
}

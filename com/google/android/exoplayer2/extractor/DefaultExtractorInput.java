package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

public final class DefaultExtractorInput implements ExtractorInput {
   private static final int PEEK_MAX_FREE_SPACE = 524288;
   private static final int PEEK_MIN_FREE_SPACE_AFTER_RESIZE = 65536;
   private static final int SCRATCH_SPACE_SIZE = 4096;
   private final DataReader dataReader;
   private byte[] peekBuffer;
   private int peekBufferLength;
   private int peekBufferPosition;
   private long position;
   private final byte[] scratchSpace;
   private final long streamLength;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.extractor");
   }

   public DefaultExtractorInput(DataReader var1, long var2, long var4) {
      this.dataReader = var1;
      this.position = var2;
      this.streamLength = var4;
      this.peekBuffer = new byte[65536];
      this.scratchSpace = new byte[4096];
   }

   private void commitBytesRead(int var1) {
      if (var1 != -1) {
         this.position += (long)var1;
      }
   }

   private void ensureSpaceForPeek(int var1) {
      var1 = this.peekBufferPosition + var1;
      byte[] var2 = this.peekBuffer;
      if (var1 > var2.length) {
         var1 = Util.constrainValue(var2.length * 2, 65536 + var1, var1 + 524288);
         this.peekBuffer = Arrays.copyOf(this.peekBuffer, var1);
      }
   }

   private int readFromPeekBuffer(byte[] var1, int var2, int var3) {
      int var4 = this.peekBufferLength;
      if (var4 == 0) {
         return 0;
      } else {
         var3 = Math.min(var4, var3);
         System.arraycopy(this.peekBuffer, 0, var1, var2, var3);
         this.updatePeekBuffer(var3);
         return var3;
      }
   }

   private int readFromUpstream(byte[] var1, int var2, int var3, int var4, boolean var5) throws IOException {
      if (!Thread.interrupted()) {
         var2 = this.dataReader.read(var1, var2 + var4, var3 - var4);
         if (var2 == -1) {
            if (var4 == 0 && var5) {
               return -1;
            } else {
               throw new EOFException();
            }
         } else {
            return var4 + var2;
         }
      } else {
         throw new InterruptedIOException();
      }
   }

   private int skipFromPeekBuffer(int var1) {
      var1 = Math.min(this.peekBufferLength, var1);
      this.updatePeekBuffer(var1);
      return var1;
   }

   private void updatePeekBuffer(int var1) {
      int var2 = this.peekBufferLength - var1;
      this.peekBufferLength = var2;
      this.peekBufferPosition = 0;
      byte[] var4 = this.peekBuffer;
      byte[] var3;
      if (var2 < var4.length - 524288) {
         var3 = new byte[65536 + var2];
      } else {
         var3 = var4;
      }

      System.arraycopy(var4, var1, var3, 0, var2);
      this.peekBuffer = var3;
   }

   @Override
   public void advancePeekPosition(int var1) throws IOException {
      this.advancePeekPosition(var1, false);
   }

   @Override
   public boolean advancePeekPosition(int var1, boolean var2) throws IOException {
      this.ensureSpaceForPeek(var1);

      for (int var3 = this.peekBufferLength - this.peekBufferPosition; var3 < var1; this.peekBufferLength = this.peekBufferPosition + var3) {
         var3 = this.readFromUpstream(this.peekBuffer, this.peekBufferPosition, var1, var3, var2);
         if (var3 == -1) {
            return false;
         }
      }

      this.peekBufferPosition += var1;
      return true;
   }

   @Override
   public long getLength() {
      return this.streamLength;
   }

   @Override
   public long getPeekPosition() {
      return this.position + (long)this.peekBufferPosition;
   }

   @Override
   public long getPosition() {
      return this.position;
   }

   @Override
   public int peek(byte[] var1, int var2, int var3) throws IOException {
      this.ensureSpaceForPeek(var3);
      int var5 = this.peekBufferLength;
      int var4 = this.peekBufferPosition;
      var5 -= var4;
      if (var5 == 0) {
         var3 = this.readFromUpstream(this.peekBuffer, var4, var3, 0, true);
         if (var3 == -1) {
            return -1;
         }

         this.peekBufferLength += var3;
      } else {
         var3 = Math.min(var3, var5);
      }

      System.arraycopy(this.peekBuffer, this.peekBufferPosition, var1, var2, var3);
      this.peekBufferPosition += var3;
      return var3;
   }

   @Override
   public void peekFully(byte[] var1, int var2, int var3) throws IOException {
      this.peekFully(var1, var2, var3, false);
   }

   @Override
   public boolean peekFully(byte[] var1, int var2, int var3, boolean var4) throws IOException {
      if (!this.advancePeekPosition(var3, var4)) {
         return false;
      } else {
         System.arraycopy(this.peekBuffer, this.peekBufferPosition - var3, var1, var2, var3);
         return true;
      }
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var5 = this.readFromPeekBuffer(var1, var2, var3);
      int var4 = var5;
      if (var5 == 0) {
         var4 = this.readFromUpstream(var1, var2, var3, 0, true);
      }

      this.commitBytesRead(var4);
      return var4;
   }

   @Override
   public void readFully(byte[] var1, int var2, int var3) throws IOException {
      this.readFully(var1, var2, var3, false);
   }

   @Override
   public boolean readFully(byte[] var1, int var2, int var3, boolean var4) throws IOException {
      int var5 = this.readFromPeekBuffer(var1, var2, var3);

      while (var5 < var3 && var5 != -1) {
         var5 = this.readFromUpstream(var1, var2, var3, var5, var4);
      }

      this.commitBytesRead(var5);
      if (var5 != -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   @Override
   public void resetPeekPosition() {
      this.peekBufferPosition = 0;
   }

   @Override
   public <E extends Throwable> void setRetryPosition(long var1, E var3) throws E {
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      this.position = var1;
      throw var3;
   }

   @Override
   public int skip(int var1) throws IOException {
      int var3 = this.skipFromPeekBuffer(var1);
      int var2 = var3;
      if (var3 == 0) {
         byte[] var4 = this.scratchSpace;
         var2 = this.readFromUpstream(var4, 0, Math.min(var1, var4.length), 0, true);
      }

      this.commitBytesRead(var2);
      return var2;
   }

   @Override
   public void skipFully(int var1) throws IOException {
      this.skipFully(var1, false);
   }

   @Override
   public boolean skipFully(int var1, boolean var2) throws IOException {
      int var3 = this.skipFromPeekBuffer(var1);

      while (var3 < var1 && var3 != -1) {
         int var4 = Math.min(var1, this.scratchSpace.length + var3);
         var3 = this.readFromUpstream(this.scratchSpace, -var3, var4, var3, var2);
      }

      this.commitBytesRead(var3);
      if (var3 != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}

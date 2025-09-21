package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.decoder.CryptoInfo;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.Allocation;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.Allocator$AllocationNode;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

class SampleDataQueue {
   private static final int INITIAL_SCRATCH_SIZE = 32;
   private final int allocationLength;
   private final Allocator allocator;
   private SampleDataQueue.AllocationNode firstAllocationNode;
   private SampleDataQueue.AllocationNode readAllocationNode;
   private final ParsableByteArray scratch;
   private long totalBytesWritten;
   private SampleDataQueue.AllocationNode writeAllocationNode;

   public SampleDataQueue(Allocator var1) {
      this.allocator = var1;
      int var2 = var1.getIndividualAllocationLength();
      this.allocationLength = var2;
      this.scratch = new ParsableByteArray(32);
      SampleDataQueue.AllocationNode var3 = new SampleDataQueue.AllocationNode(0L, var2);
      this.firstAllocationNode = var3;
      this.readAllocationNode = var3;
      this.writeAllocationNode = var3;
   }

   private void clearAllocationNodes(SampleDataQueue.AllocationNode var1) {
      if (var1.allocation != null) {
         this.allocator.release(var1);
         var1.clear();
      }
   }

   private static SampleDataQueue.AllocationNode getNodeContainingPosition(SampleDataQueue.AllocationNode var0, long var1) {
      while (var1 >= var0.endPosition) {
         var0 = var0.next;
      }

      return var0;
   }

   private void postAppend(int var1) {
      long var2 = this.totalBytesWritten + (long)var1;
      this.totalBytesWritten = var2;
      if (var2 == this.writeAllocationNode.endPosition) {
         this.writeAllocationNode = this.writeAllocationNode.next;
      }
   }

   private int preAppend(int var1) {
      if (this.writeAllocationNode.allocation == null) {
         this.writeAllocationNode
            .initialize(this.allocator.allocate(), new SampleDataQueue.AllocationNode(this.writeAllocationNode.endPosition, this.allocationLength));
      }

      return Math.min(var1, (int)(this.writeAllocationNode.endPosition - this.totalBytesWritten));
   }

   private static SampleDataQueue.AllocationNode readData(SampleDataQueue.AllocationNode var0, long var1, ByteBuffer var3, int var4) {
      var0 = getNodeContainingPosition(var0, var1);

      while (var4 > 0) {
         int var6 = Math.min(var4, (int)(var0.endPosition - var1));
         var3.put(var0.allocation.data, var0.translateOffset(var1), var6);
         int var5 = var4 - var6;
         long var7 = var1 + (long)var6;
         var1 = var7;
         var4 = var5;
         if (var7 == var0.endPosition) {
            var0 = var0.next;
            var1 = var7;
            var4 = var5;
         }
      }

      return var0;
   }

   private static SampleDataQueue.AllocationNode readData(SampleDataQueue.AllocationNode var0, long var1, byte[] var3, int var4) {
      var0 = getNodeContainingPosition(var0, var1);
      int var5 = var4;

      while (var5 > 0) {
         int var7 = Math.min(var5, (int)(var0.endPosition - var1));
         System.arraycopy(var0.allocation.data, var0.translateOffset(var1), var3, var4 - var5, var7);
         int var6 = var5 - var7;
         long var8 = var1 + (long)var7;
         var5 = var6;
         var1 = var8;
         if (var8 == var0.endPosition) {
            var0 = var0.next;
            var5 = var6;
            var1 = var8;
         }
      }

      return var0;
   }

   private static SampleDataQueue.AllocationNode readEncryptionData(
      SampleDataQueue.AllocationNode var0, DecoderInputBuffer var1, SampleQueue.SampleExtrasHolder var2, ParsableByteArray var3
   ) {
      long var7 = var2.offset;
      var3.reset(1);
      var0 = readData(var0, var7, var3.getData(), 1);
      var7++;
      byte[] var11 = var3.getData();
      byte var6 = 0;
      int var5 = var11[0];
      boolean var4;
      if ((var5 & 128) != 0) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      var5 &= 127;
      CryptoInfo var13 = var1.cryptoInfo;
      if (var13.iv == null) {
         var13.iv = new byte[16];
      } else {
         Arrays.fill(var13.iv, (byte)0);
      }

      var0 = readData(var0, var7, var13.iv, var5);
      var7 += (long)var5;
      if (var4) {
         var3.reset(2);
         var0 = readData(var0, var7, var3.getData(), 2);
         var7 += 2L;
         var5 = var3.readUnsignedShort();
      } else {
         var5 = 1;
      }

      label45: {
         int[] var25 = var13.numBytesOfClearData;
         if (var25 != null) {
            var16 = var25;
            if (var25.length >= var5) {
               break label45;
            }
         }

         var16 = new int[var5];
      }

      label40: {
         int[] var12 = var13.numBytesOfEncryptedData;
         if (var12 != null) {
            var26 = var12;
            if (var12.length >= var5) {
               break label40;
            }
         }

         var26 = new int[var5];
      }

      if (var4) {
         var4 = var5 * 6;
         var3.reset(var4);
         SampleDataQueue.AllocationNode var27 = readData(var0, var7, var3.getData(), var4);
         long var9 = var7 + (long)var4;
         var3.setPosition(0);
         var4 = var6;

         while (true) {
            var7 = var9;
            var0 = var27;
            if (var4 >= var5) {
               break;
            }

            var16[var4] = var3.readUnsignedShort();
            var26[var4] = var3.readUnsignedIntToInt();
            var4++;
         }
      } else {
         var16[0] = 0;
         var26[0] = var2.size - (int)(var7 - var2.offset);
      }

      TrackOutput.CryptoData var17 = (TrackOutput.CryptoData)Util.castNonNull(var2.cryptoData);
      var13.set(var5, var16, var26, var17.encryptionKey, var13.iv, var17.cryptoMode, var17.encryptedBlocks, var17.clearBlocks);
      var4 = (int)(var7 - var2.offset);
      var2.offset += (long)var4;
      var2.size -= var4;
      return var0;
   }

   private static SampleDataQueue.AllocationNode readSampleData(
      SampleDataQueue.AllocationNode var0, DecoderInputBuffer var1, SampleQueue.SampleExtrasHolder var2, ParsableByteArray var3
   ) {
      SampleDataQueue.AllocationNode var5 = var0;
      if (var1.isEncrypted()) {
         var5 = readEncryptionData(var0, var1, var2, var3);
      }

      if (var1.hasSupplementalData()) {
         var3.reset(4);
         var0 = readData(var5, var2.offset, var3.getData(), 4);
         int var4 = var3.readUnsignedIntToInt();
         var2.offset += 4L;
         var2.size -= 4;
         var1.ensureSpaceForWrite(var4);
         var0 = readData(var0, var2.offset, var1.data, var4);
         var2.offset += (long)var4;
         var2.size -= var4;
         var1.resetSupplementalData(var2.size);
         var0 = readData(var0, var2.offset, var1.supplementalData, var2.size);
      } else {
         var1.ensureSpaceForWrite(var2.size);
         var0 = readData(var5, var2.offset, var1.data, var2.size);
      }

      return var0;
   }

   public void discardDownstreamTo(long var1) {
      if (var1 != -1L) {
         while (var1 >= this.firstAllocationNode.endPosition) {
            this.allocator.release(this.firstAllocationNode.allocation);
            this.firstAllocationNode = this.firstAllocationNode.clear();
         }

         if (this.readAllocationNode.startPosition < this.firstAllocationNode.startPosition) {
            this.readAllocationNode = this.firstAllocationNode;
         }
      }
   }

   public void discardUpstreamSampleBytes(long var1) {
      boolean var3;
      if (var1 <= this.totalBytesWritten) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.totalBytesWritten = var1;
      if (var1 != 0L && var1 != this.firstAllocationNode.startPosition) {
         SampleDataQueue.AllocationNode var7 = this.firstAllocationNode;

         while (this.totalBytesWritten > var7.endPosition) {
            var7 = var7.next;
         }

         SampleDataQueue.AllocationNode var6 = (SampleDataQueue.AllocationNode)Assertions.checkNotNull(var7.next);
         this.clearAllocationNodes(var6);
         var7.next = new SampleDataQueue.AllocationNode(var7.endPosition, this.allocationLength);
         SampleDataQueue.AllocationNode var5;
         if (this.totalBytesWritten == var7.endPosition) {
            var5 = var7.next;
         } else {
            var5 = var7;
         }

         this.writeAllocationNode = var5;
         if (this.readAllocationNode == var6) {
            this.readAllocationNode = var7.next;
         }
      } else {
         this.clearAllocationNodes(this.firstAllocationNode);
         SampleDataQueue.AllocationNode var4 = new SampleDataQueue.AllocationNode(this.totalBytesWritten, this.allocationLength);
         this.firstAllocationNode = var4;
         this.readAllocationNode = var4;
         this.writeAllocationNode = var4;
      }
   }

   public long getTotalBytesWritten() {
      return this.totalBytesWritten;
   }

   public void peekToBuffer(DecoderInputBuffer var1, SampleQueue.SampleExtrasHolder var2) {
      readSampleData(this.readAllocationNode, var1, var2, this.scratch);
   }

   public void readToBuffer(DecoderInputBuffer var1, SampleQueue.SampleExtrasHolder var2) {
      this.readAllocationNode = readSampleData(this.readAllocationNode, var1, var2, this.scratch);
   }

   public void reset() {
      this.clearAllocationNodes(this.firstAllocationNode);
      this.firstAllocationNode.reset(0L, this.allocationLength);
      SampleDataQueue.AllocationNode var1 = this.firstAllocationNode;
      this.readAllocationNode = var1;
      this.writeAllocationNode = var1;
      this.totalBytesWritten = 0L;
      this.allocator.trim();
   }

   public void rewind() {
      this.readAllocationNode = this.firstAllocationNode;
   }

   public int sampleData(DataReader var1, int var2, boolean var3) throws IOException {
      var2 = this.preAppend(var2);
      var2 = var1.read(this.writeAllocationNode.allocation.data, this.writeAllocationNode.translateOffset(this.totalBytesWritten), var2);
      if (var2 == -1) {
         if (var3) {
            return -1;
         } else {
            throw new EOFException();
         }
      } else {
         this.postAppend(var2);
         return var2;
      }
   }

   public void sampleData(ParsableByteArray var1, int var2) {
      while (var2 > 0) {
         int var3 = this.preAppend(var2);
         var1.readBytes(this.writeAllocationNode.allocation.data, this.writeAllocationNode.translateOffset(this.totalBytesWritten), var3);
         var2 -= var3;
         this.postAppend(var3);
      }
   }

   private static final class AllocationNode implements Allocator$AllocationNode {
      public Allocation allocation;
      public long endPosition;
      public SampleDataQueue.AllocationNode next;
      public long startPosition;

      public AllocationNode(long var1, int var3) {
         this.reset(var1, var3);
      }

      public SampleDataQueue.AllocationNode clear() {
         this.allocation = null;
         SampleDataQueue.AllocationNode var1 = this.next;
         this.next = null;
         return var1;
      }

      @Override
      public Allocation getAllocation() {
         return (Allocation)Assertions.checkNotNull(this.allocation);
      }

      public void initialize(Allocation var1, SampleDataQueue.AllocationNode var2) {
         this.allocation = var1;
         this.next = var2;
      }

      @Override
      public Allocator$AllocationNode next() {
         SampleDataQueue.AllocationNode var1 = this.next;
         return var1 != null && var1.allocation != null ? var1 : null;
      }

      public void reset(long var1, int var3) {
         boolean var4;
         if (this.allocation == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkState(var4);
         this.startPosition = var1;
         this.endPosition = var1 + (long)var3;
      }

      public int translateOffset(long var1) {
         return (int)(var1 - this.startPosition) + this.allocation.offset;
      }
   }
}

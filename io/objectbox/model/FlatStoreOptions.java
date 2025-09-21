package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.ByteVector;
import io.objectbox.flatbuffers.Constants;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class FlatStoreOptions extends Table {
   public static void ValidateVersion() {
      Constants.FLATBUFFERS_2_0_8();
   }

   public static void addDebugFlags(FlatBufferBuilder var0, long var1) {
      var0.addInt(12, (int)var1, 0);
   }

   public static void addDirectoryPath(FlatBufferBuilder var0, int var1) {
      var0.addOffset(0, var1, 0);
   }

   public static void addFileMode(FlatBufferBuilder var0, long var1) {
      var0.addInt(3, (int)var1, 0);
   }

   public static void addMaxDataSizeInKbyte(FlatBufferBuilder var0, long var1) {
      var0.addLong(14, var1, 0L);
   }

   public static void addMaxDbSizeInKbyte(FlatBufferBuilder var0, long var1) {
      var0.addLong(2, var1, 0L);
   }

   public static void addMaxReaders(FlatBufferBuilder var0, long var1) {
      var0.addInt(4, (int)var1, 0);
   }

   public static void addModelBytes(FlatBufferBuilder var0, int var1) {
      var0.addOffset(1, var1, 0);
   }

   public static void addNoReaderThreadLocals(FlatBufferBuilder var0, boolean var1) {
      var0.addBoolean(13, var1, false);
   }

   public static void addPutPaddingMode(FlatBufferBuilder var0, int var1) {
      var0.addShort(7, (short)var1, 0);
   }

   public static void addReadOnly(FlatBufferBuilder var0, boolean var1) {
      var0.addBoolean(11, var1, false);
   }

   public static void addSkipReadSchema(FlatBufferBuilder var0, boolean var1) {
      var0.addBoolean(8, var1, false);
   }

   public static void addUsePreviousCommit(FlatBufferBuilder var0, boolean var1) {
      var0.addBoolean(9, var1, false);
   }

   public static void addUsePreviousCommitOnValidationFailure(FlatBufferBuilder var0, boolean var1) {
      var0.addBoolean(10, var1, false);
   }

   public static void addValidateOnOpen(FlatBufferBuilder var0, int var1) {
      var0.addShort(5, (short)var1, 0);
   }

   public static void addValidateOnOpenPageLimit(FlatBufferBuilder var0, long var1) {
      var0.addLong(6, var1, 0L);
   }

   public static int createFlatStoreOptions(
      FlatBufferBuilder var0,
      int var1,
      int var2,
      long var3,
      long var5,
      long var7,
      int var9,
      long var10,
      int var12,
      boolean var13,
      boolean var14,
      boolean var15,
      boolean var16,
      long var17,
      boolean var19,
      long var20
   ) {
      var0.startTable(15);
      addMaxDataSizeInKbyte(var0, var20);
      addValidateOnOpenPageLimit(var0, var10);
      addMaxDbSizeInKbyte(var0, var3);
      addDebugFlags(var0, var17);
      addMaxReaders(var0, var7);
      addFileMode(var0, var5);
      addModelBytes(var0, var2);
      addDirectoryPath(var0, var1);
      addPutPaddingMode(var0, var12);
      addValidateOnOpen(var0, var9);
      addNoReaderThreadLocals(var0, var19);
      addReadOnly(var0, var16);
      addUsePreviousCommitOnValidationFailure(var0, var15);
      addUsePreviousCommit(var0, var14);
      addSkipReadSchema(var0, var13);
      return endFlatStoreOptions(var0);
   }

   public static int createModelBytesVector(FlatBufferBuilder var0, ByteBuffer var1) {
      return var0.createByteVector(var1);
   }

   public static int createModelBytesVector(FlatBufferBuilder var0, byte[] var1) {
      return var0.createByteVector(var1);
   }

   public static int endFlatStoreOptions(FlatBufferBuilder var0) {
      return var0.endTable();
   }

   public static void finishFlatStoreOptionsBuffer(FlatBufferBuilder var0, int var1) {
      var0.finish(var1);
   }

   public static void finishSizePrefixedFlatStoreOptionsBuffer(FlatBufferBuilder var0, int var1) {
      var0.finishSizePrefixed(var1);
   }

   public static FlatStoreOptions getRootAsFlatStoreOptions(ByteBuffer var0) {
      return getRootAsFlatStoreOptions(var0, new FlatStoreOptions());
   }

   public static FlatStoreOptions getRootAsFlatStoreOptions(ByteBuffer var0, FlatStoreOptions var1) {
      var0.order(ByteOrder.LITTLE_ENDIAN);
      return var1.__assign(var0.getInt(var0.position()) + var0.position(), var0);
   }

   public static void startFlatStoreOptions(FlatBufferBuilder var0) {
      var0.startTable(15);
   }

   public static void startModelBytesVector(FlatBufferBuilder var0, int var1) {
      var0.startVector(1, var1, 1);
   }

   public FlatStoreOptions __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public long debugFlags() {
      int var1 = this.__offset(28);
      long var2;
      if (var1 != 0) {
         var2 = (long)this.bb.getInt(var1 + this.bb_pos) & 4294967295L;
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public String directoryPath() {
      int var1 = this.__offset(4);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer directoryPathAsByteBuffer() {
      return this.__vector_as_bytebuffer(4, 1);
   }

   public ByteBuffer directoryPathInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 4, 1);
   }

   public long fileMode() {
      int var1 = this.__offset(10);
      long var2;
      if (var1 != 0) {
         var2 = (long)this.bb.getInt(var1 + this.bb_pos) & 4294967295L;
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public long maxDataSizeInKbyte() {
      int var1 = this.__offset(32);
      long var2;
      if (var1 != 0) {
         var2 = this.bb.getLong(var1 + this.bb_pos);
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public long maxDbSizeInKbyte() {
      int var1 = this.__offset(8);
      long var2;
      if (var1 != 0) {
         var2 = this.bb.getLong(var1 + this.bb_pos);
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public long maxReaders() {
      int var1 = this.__offset(12);
      long var2;
      if (var1 != 0) {
         var2 = (long)this.bb.getInt(var1 + this.bb_pos) & 4294967295L;
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public int modelBytes(int var1) {
      int var2 = this.__offset(6);
      if (var2 != 0) {
         var1 = this.bb.get(this.__vector(var2) + var1 * 1) & 255;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ByteBuffer modelBytesAsByteBuffer() {
      return this.__vector_as_bytebuffer(6, 1);
   }

   public ByteBuffer modelBytesInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 6, 1);
   }

   public int modelBytesLength() {
      int var1 = this.__offset(6);
      if (var1 != 0) {
         var1 = this.__vector_len(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ByteVector modelBytesVector() {
      return this.modelBytesVector(new ByteVector());
   }

   public ByteVector modelBytesVector(ByteVector var1) {
      int var2 = this.__offset(6);
      if (var2 != 0) {
         var1 = var1.__assign(this.__vector(var2), this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public boolean noReaderThreadLocals() {
      int var1 = this.__offset(30);
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != 0) {
         var2 = var3;
         if (this.bb.get(var1 + this.bb_pos) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public int putPaddingMode() {
      int var1 = this.__offset(18);
      if (var1 != 0) {
         var1 = this.bb.getShort(var1 + this.bb_pos) & '\uffff';
      } else {
         var1 = 0;
      }

      return var1;
   }

   public boolean readOnly() {
      int var1 = this.__offset(26);
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != 0) {
         var2 = var3;
         if (this.bb.get(var1 + this.bb_pos) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public boolean skipReadSchema() {
      int var1 = this.__offset(20);
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != 0) {
         var2 = var3;
         if (this.bb.get(var1 + this.bb_pos) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public boolean usePreviousCommit() {
      int var1 = this.__offset(22);
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != 0) {
         var2 = var3;
         if (this.bb.get(var1 + this.bb_pos) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public boolean usePreviousCommitOnValidationFailure() {
      int var1 = this.__offset(24);
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != 0) {
         var2 = var3;
         if (this.bb.get(var1 + this.bb_pos) != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   public int validateOnOpen() {
      int var1 = this.__offset(14);
      if (var1 != 0) {
         var1 = this.bb.getShort(var1 + this.bb_pos) & '\uffff';
      } else {
         var1 = 0;
      }

      return var1;
   }

   public long validateOnOpenPageLimit() {
      int var1 = this.__offset(16);
      long var2;
      if (var1 != 0) {
         var2 = this.bb.getLong(var1 + this.bb_pos);
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public static final class Vector extends BaseVector {
      public FlatStoreOptions.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public FlatStoreOptions get(int var1) {
         return this.get(new FlatStoreOptions(), var1);
      }

      public FlatStoreOptions get(FlatStoreOptions var1, int var2) {
         return var1.__assign(FlatStoreOptions.__indirect(this.__element(var2), this.bb), this.bb);
      }
   }
}

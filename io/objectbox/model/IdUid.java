package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Struct;
import java.nio.ByteBuffer;

public final class IdUid extends Struct {
   public static int createIdUid(FlatBufferBuilder var0, long var1, long var3) {
      var0.prep(8, 16);
      var0.putLong(var3);
      var0.pad(4);
      var0.putInt((int)var1);
      return var0.offset();
   }

   public IdUid __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public long id() {
      return (long)this.bb.getInt(this.bb_pos + 0) & 4294967295L;
   }

   public long uid() {
      return this.bb.getLong(this.bb_pos + 8);
   }

   public static final class Vector extends BaseVector {
      public IdUid.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public IdUid get(int var1) {
         return this.get(new IdUid(), var1);
      }

      public IdUid get(IdUid var1, int var2) {
         return var1.__assign(this.__element(var2), this.bb);
      }
   }
}

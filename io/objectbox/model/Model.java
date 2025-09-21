package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.ByteVector;
import io.objectbox.flatbuffers.Constants;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class Model extends Table {
   public static void ValidateVersion() {
      Constants.FLATBUFFERS_2_0_8();
   }

   public static void addEntities(FlatBufferBuilder var0, int var1) {
      var0.addOffset(3, var1, 0);
   }

   public static void addHash(FlatBufferBuilder var0, int var1) {
      var0.addOffset(8, var1, 0);
   }

   public static void addLastEntityId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(4, var1, 0);
   }

   public static void addLastIndexId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(5, var1, 0);
   }

   public static void addLastRelationId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(7, var1, 0);
   }

   public static void addLastSequenceId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(6, var1, 0);
   }

   public static void addModelVersion(FlatBufferBuilder var0, long var1) {
      var0.addInt(0, (int)var1, 0);
   }

   public static void addName(FlatBufferBuilder var0, int var1) {
      var0.addOffset(1, var1, 0);
   }

   public static void addVersion(FlatBufferBuilder var0, long var1) {
      var0.addLong(2, var1, 0L);
   }

   public static int createEntitiesVector(FlatBufferBuilder var0, int[] var1) {
      var0.startVector(4, var1.length, 4);

      for (int var2 = var1.length - 1; var2 >= 0; var2--) {
         var0.addOffset(var1[var2]);
      }

      return var0.endVector();
   }

   public static int createHashVector(FlatBufferBuilder var0, ByteBuffer var1) {
      return var0.createByteVector(var1);
   }

   public static int createHashVector(FlatBufferBuilder var0, byte[] var1) {
      return var0.createByteVector(var1);
   }

   public static int endModel(FlatBufferBuilder var0) {
      return var0.endTable();
   }

   public static void finishModelBuffer(FlatBufferBuilder var0, int var1) {
      var0.finish(var1);
   }

   public static void finishSizePrefixedModelBuffer(FlatBufferBuilder var0, int var1) {
      var0.finishSizePrefixed(var1);
   }

   public static Model getRootAsModel(ByteBuffer var0) {
      return getRootAsModel(var0, new Model());
   }

   public static Model getRootAsModel(ByteBuffer var0, Model var1) {
      var0.order(ByteOrder.LITTLE_ENDIAN);
      return var1.__assign(var0.getInt(var0.position()) + var0.position(), var0);
   }

   public static void startEntitiesVector(FlatBufferBuilder var0, int var1) {
      var0.startVector(4, var1, 4);
   }

   public static void startHashVector(FlatBufferBuilder var0, int var1) {
      var0.startVector(1, var1, 1);
   }

   public static void startModel(FlatBufferBuilder var0) {
      var0.startTable(9);
   }

   public Model __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public ModelEntity entities(int var1) {
      return this.entities(new ModelEntity(), var1);
   }

   public ModelEntity entities(ModelEntity var1, int var2) {
      int var3 = this.__offset(10);
      if (var3 != 0) {
         var1 = var1.__assign(this.__indirect(this.__vector(var3) + var2 * 4), this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int entitiesLength() {
      int var1 = this.__offset(10);
      if (var1 != 0) {
         var1 = this.__vector_len(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ModelEntity.Vector entitiesVector() {
      return this.entitiesVector(new ModelEntity.Vector());
   }

   public ModelEntity.Vector entitiesVector(ModelEntity.Vector var1) {
      int var2 = this.__offset(10);
      if (var2 != 0) {
         var1 = var1.__assign(this.__vector(var2), 4, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int hash(int var1) {
      int var2 = this.__offset(20);
      if (var2 != 0) {
         var1 = this.bb.get(this.__vector(var2) + var1 * 1) & 255;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ByteBuffer hashAsByteBuffer() {
      return this.__vector_as_bytebuffer(20, 1);
   }

   public ByteBuffer hashInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 20, 1);
   }

   public int hashLength() {
      int var1 = this.__offset(20);
      if (var1 != 0) {
         var1 = this.__vector_len(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ByteVector hashVector() {
      return this.hashVector(new ByteVector());
   }

   public ByteVector hashVector(ByteVector var1) {
      int var2 = this.__offset(20);
      if (var2 != 0) {
         var1 = var1.__assign(this.__vector(var2), this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public IdUid lastEntityId() {
      return this.lastEntityId(new IdUid());
   }

   public IdUid lastEntityId(IdUid var1) {
      int var2 = this.__offset(12);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public IdUid lastIndexId() {
      return this.lastIndexId(new IdUid());
   }

   public IdUid lastIndexId(IdUid var1) {
      int var2 = this.__offset(14);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public IdUid lastRelationId() {
      return this.lastRelationId(new IdUid());
   }

   public IdUid lastRelationId(IdUid var1) {
      int var2 = this.__offset(18);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public IdUid lastSequenceId() {
      return this.lastSequenceId(new IdUid());
   }

   public IdUid lastSequenceId(IdUid var1) {
      int var2 = this.__offset(16);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public long modelVersion() {
      int var1 = this.__offset(4);
      long var2;
      if (var1 != 0) {
         var2 = (long)this.bb.getInt(var1 + this.bb_pos) & 4294967295L;
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public String name() {
      int var1 = this.__offset(6);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer nameAsByteBuffer() {
      return this.__vector_as_bytebuffer(6, 1);
   }

   public ByteBuffer nameInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 6, 1);
   }

   public long version() {
      int var1 = this.__offset(8);
      long var2;
      if (var1 != 0) {
         var2 = this.bb.getLong(var1 + this.bb_pos);
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public static final class Vector extends BaseVector {
      public Model.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public Model get(int var1) {
         return this.get(new Model(), var1);
      }

      public Model get(Model var1, int var2) {
         return var1.__assign(Model.__indirect(this.__element(var2), this.bb), this.bb);
      }
   }
}

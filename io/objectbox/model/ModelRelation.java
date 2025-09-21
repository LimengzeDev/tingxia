package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.Constants;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class ModelRelation extends Table {
   public static void ValidateVersion() {
      Constants.FLATBUFFERS_2_0_8();
   }

   public static void addId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(0, var1, 0);
   }

   public static void addName(FlatBufferBuilder var0, int var1) {
      var0.addOffset(1, var1, 0);
   }

   public static void addTargetEntityId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(2, var1, 0);
   }

   public static int endModelRelation(FlatBufferBuilder var0) {
      return var0.endTable();
   }

   public static ModelRelation getRootAsModelRelation(ByteBuffer var0) {
      return getRootAsModelRelation(var0, new ModelRelation());
   }

   public static ModelRelation getRootAsModelRelation(ByteBuffer var0, ModelRelation var1) {
      var0.order(ByteOrder.LITTLE_ENDIAN);
      return var1.__assign(var0.getInt(var0.position()) + var0.position(), var0);
   }

   public static void startModelRelation(FlatBufferBuilder var0) {
      var0.startTable(3);
   }

   public ModelRelation __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public IdUid id() {
      return this.id(new IdUid());
   }

   public IdUid id(IdUid var1) {
      int var2 = this.__offset(4);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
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

   public IdUid targetEntityId() {
      return this.targetEntityId(new IdUid());
   }

   public IdUid targetEntityId(IdUid var1) {
      int var2 = this.__offset(8);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public static final class Vector extends BaseVector {
      public ModelRelation.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public ModelRelation get(int var1) {
         return this.get(new ModelRelation(), var1);
      }

      public ModelRelation get(ModelRelation var1, int var2) {
         return var1.__assign(ModelRelation.__indirect(this.__element(var2), this.bb), this.bb);
      }
   }
}

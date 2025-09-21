package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.Constants;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class ModelProperty extends Table {
   public static void ValidateVersion() {
      Constants.FLATBUFFERS_2_0_8();
   }

   public static void addFlags(FlatBufferBuilder var0, long var1) {
      var0.addInt(3, (int)var1, 0);
   }

   public static void addId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(0, var1, 0);
   }

   public static void addIndexId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(4, var1, 0);
   }

   public static void addMaxIndexValueLength(FlatBufferBuilder var0, long var1) {
      var0.addInt(8, (int)var1, 0);
   }

   public static void addName(FlatBufferBuilder var0, int var1) {
      var0.addOffset(1, var1, 0);
   }

   public static void addNameSecondary(FlatBufferBuilder var0, int var1) {
      var0.addOffset(7, var1, 0);
   }

   public static void addTargetEntity(FlatBufferBuilder var0, int var1) {
      var0.addOffset(5, var1, 0);
   }

   public static void addType(FlatBufferBuilder var0, int var1) {
      var0.addShort(2, (short)var1, 0);
   }

   public static void addVirtualTarget(FlatBufferBuilder var0, int var1) {
      var0.addOffset(6, var1, 0);
   }

   public static int endModelProperty(FlatBufferBuilder var0) {
      return var0.endTable();
   }

   public static ModelProperty getRootAsModelProperty(ByteBuffer var0) {
      return getRootAsModelProperty(var0, new ModelProperty());
   }

   public static ModelProperty getRootAsModelProperty(ByteBuffer var0, ModelProperty var1) {
      var0.order(ByteOrder.LITTLE_ENDIAN);
      return var1.__assign(var0.getInt(var0.position()) + var0.position(), var0);
   }

   public static void startModelProperty(FlatBufferBuilder var0) {
      var0.startTable(9);
   }

   public ModelProperty __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public long flags() {
      int var1 = this.__offset(10);
      long var2;
      if (var1 != 0) {
         var2 = (long)this.bb.getInt(var1 + this.bb_pos) & 4294967295L;
      } else {
         var2 = 0L;
      }

      return var2;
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

   public IdUid indexId() {
      return this.indexId(new IdUid());
   }

   public IdUid indexId(IdUid var1) {
      int var2 = this.__offset(12);
      if (var2 != 0) {
         var1 = var1.__assign(var2 + this.bb_pos, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public long maxIndexValueLength() {
      int var1 = this.__offset(20);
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

   public String nameSecondary() {
      int var1 = this.__offset(18);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer nameSecondaryAsByteBuffer() {
      return this.__vector_as_bytebuffer(18, 1);
   }

   public ByteBuffer nameSecondaryInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 18, 1);
   }

   public String targetEntity() {
      int var1 = this.__offset(14);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer targetEntityAsByteBuffer() {
      return this.__vector_as_bytebuffer(14, 1);
   }

   public ByteBuffer targetEntityInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 14, 1);
   }

   public int type() {
      int var1 = this.__offset(8);
      if (var1 != 0) {
         var1 = this.bb.getShort(var1 + this.bb_pos) & '\uffff';
      } else {
         var1 = 0;
      }

      return var1;
   }

   public String virtualTarget() {
      int var1 = this.__offset(16);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer virtualTargetAsByteBuffer() {
      return this.__vector_as_bytebuffer(16, 1);
   }

   public ByteBuffer virtualTargetInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 16, 1);
   }

   public static final class Vector extends BaseVector {
      public ModelProperty.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public ModelProperty get(int var1) {
         return this.get(new ModelProperty(), var1);
      }

      public ModelProperty get(ModelProperty var1, int var2) {
         return var1.__assign(ModelProperty.__indirect(this.__element(var2), this.bb), this.bb);
      }
   }
}

package io.objectbox.model;

import io.objectbox.flatbuffers.BaseVector;
import io.objectbox.flatbuffers.Constants;
import io.objectbox.flatbuffers.FlatBufferBuilder;
import io.objectbox.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class ModelEntity extends Table {
   public static void ValidateVersion() {
      Constants.FLATBUFFERS_2_0_8();
   }

   public static void addFlags(FlatBufferBuilder var0, long var1) {
      var0.addInt(5, (int)var1, 0);
   }

   public static void addId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(0, var1, 0);
   }

   public static void addLastPropertyId(FlatBufferBuilder var0, int var1) {
      var0.addStruct(3, var1, 0);
   }

   public static void addName(FlatBufferBuilder var0, int var1) {
      var0.addOffset(1, var1, 0);
   }

   public static void addNameSecondary(FlatBufferBuilder var0, int var1) {
      var0.addOffset(6, var1, 0);
   }

   public static void addProperties(FlatBufferBuilder var0, int var1) {
      var0.addOffset(2, var1, 0);
   }

   public static void addRelations(FlatBufferBuilder var0, int var1) {
      var0.addOffset(4, var1, 0);
   }

   public static int createPropertiesVector(FlatBufferBuilder var0, int[] var1) {
      var0.startVector(4, var1.length, 4);

      for (int var2 = var1.length - 1; var2 >= 0; var2--) {
         var0.addOffset(var1[var2]);
      }

      return var0.endVector();
   }

   public static int createRelationsVector(FlatBufferBuilder var0, int[] var1) {
      var0.startVector(4, var1.length, 4);

      for (int var2 = var1.length - 1; var2 >= 0; var2--) {
         var0.addOffset(var1[var2]);
      }

      return var0.endVector();
   }

   public static int endModelEntity(FlatBufferBuilder var0) {
      return var0.endTable();
   }

   public static ModelEntity getRootAsModelEntity(ByteBuffer var0) {
      return getRootAsModelEntity(var0, new ModelEntity());
   }

   public static ModelEntity getRootAsModelEntity(ByteBuffer var0, ModelEntity var1) {
      var0.order(ByteOrder.LITTLE_ENDIAN);
      return var1.__assign(var0.getInt(var0.position()) + var0.position(), var0);
   }

   public static void startModelEntity(FlatBufferBuilder var0) {
      var0.startTable(7);
   }

   public static void startPropertiesVector(FlatBufferBuilder var0, int var1) {
      var0.startVector(4, var1, 4);
   }

   public static void startRelationsVector(FlatBufferBuilder var0, int var1) {
      var0.startVector(4, var1, 4);
   }

   public ModelEntity __assign(int var1, ByteBuffer var2) {
      this.__init(var1, var2);
      return this;
   }

   public void __init(int var1, ByteBuffer var2) {
      this.__reset(var1, var2);
   }

   public long flags() {
      int var1 = this.__offset(14);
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

   public IdUid lastPropertyId() {
      return this.lastPropertyId(new IdUid());
   }

   public IdUid lastPropertyId(IdUid var1) {
      int var2 = this.__offset(10);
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

   public String nameSecondary() {
      int var1 = this.__offset(16);
      String var2;
      if (var1 != 0) {
         var2 = this.__string(var1 + this.bb_pos);
      } else {
         var2 = null;
      }

      return var2;
   }

   public ByteBuffer nameSecondaryAsByteBuffer() {
      return this.__vector_as_bytebuffer(16, 1);
   }

   public ByteBuffer nameSecondaryInByteBuffer(ByteBuffer var1) {
      return this.__vector_in_bytebuffer(var1, 16, 1);
   }

   public ModelProperty properties(int var1) {
      return this.properties(new ModelProperty(), var1);
   }

   public ModelProperty properties(ModelProperty var1, int var2) {
      int var3 = this.__offset(8);
      if (var3 != 0) {
         var1 = var1.__assign(this.__indirect(this.__vector(var3) + var2 * 4), this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int propertiesLength() {
      int var1 = this.__offset(8);
      if (var1 != 0) {
         var1 = this.__vector_len(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ModelProperty.Vector propertiesVector() {
      return this.propertiesVector(new ModelProperty.Vector());
   }

   public ModelProperty.Vector propertiesVector(ModelProperty.Vector var1) {
      int var2 = this.__offset(8);
      if (var2 != 0) {
         var1 = var1.__assign(this.__vector(var2), 4, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public ModelRelation relations(int var1) {
      return this.relations(new ModelRelation(), var1);
   }

   public ModelRelation relations(ModelRelation var1, int var2) {
      int var3 = this.__offset(12);
      if (var3 != 0) {
         var1 = var1.__assign(this.__indirect(this.__vector(var3) + var2 * 4), this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int relationsLength() {
      int var1 = this.__offset(12);
      if (var1 != 0) {
         var1 = this.__vector_len(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public ModelRelation.Vector relationsVector() {
      return this.relationsVector(new ModelRelation.Vector());
   }

   public ModelRelation.Vector relationsVector(ModelRelation.Vector var1) {
      int var2 = this.__offset(12);
      if (var2 != 0) {
         var1 = var1.__assign(this.__vector(var2), 4, this.bb);
      } else {
         var1 = null;
      }

      return var1;
   }

   public static final class Vector extends BaseVector {
      public ModelEntity.Vector __assign(int var1, int var2, ByteBuffer var3) {
         this.__reset(var1, var2, var3);
         return this;
      }

      public ModelEntity get(int var1) {
         return this.get(new ModelEntity(), var1);
      }

      public ModelEntity get(ModelEntity var1, int var2) {
         return var1.__assign(ModelEntity.__indirect(this.__element(var2), this.bb), this.bb);
      }
   }
}

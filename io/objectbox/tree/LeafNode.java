package io.objectbox.tree;

public class LeafNode {
   public final long branchId;
   public double floatingValue;
   public final long id;
   public long integerValue;
   public final long metaId;
   public Object objectValue;
   public short valueType;

   public LeafNode(long var1, long var3, long var5, long var7, double var9, Object var11, short var12) {
      this.id = var1;
      this.branchId = var3;
      this.metaId = var5;
      this.integerValue = var7;
      this.floatingValue = var9;
      this.objectValue = var11;
      this.valueType = var12;
   }
}

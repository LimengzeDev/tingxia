package com.google.firebase.database.collection;

public class LLRBRedValueNode<K, V> extends LLRBValueNode<K, V> {
   LLRBRedValueNode(K var1, V var2) {
      super((K)var1, (V)var2, LLRBEmptyNode.getInstance(), LLRBEmptyNode.getInstance());
   }

   LLRBRedValueNode(K var1, V var2, LLRBNode<K, V> var3, LLRBNode<K, V> var4) {
      super((K)var1, (V)var2, var3, var4);
   }

   @Override
   protected LLRBValueNode<K, V> copy(K var1, V var2, LLRBNode<K, V> var3, LLRBNode<K, V> var4) {
      Object var5 = var1;
      if (var1 == null) {
         var5 = this.getKey();
      }

      var1 = var2;
      if (var2 == null) {
         var1 = this.getValue();
      }

      var2 = var3;
      if (var3 == null) {
         var2 = this.getLeft();
      }

      var3 = var4;
      if (var4 == null) {
         var3 = this.getRight();
      }

      return new LLRBRedValueNode<>((K)var5, (V)var1, var2, var3);
   }

   @Override
   protected LLRBNode.Color getColor() {
      return LLRBNode.Color.RED;
   }

   @Override
   public boolean isRed() {
      return true;
   }

   @Override
   public int size() {
      return this.getLeft().size() + 1 + this.getRight().size();
   }
}

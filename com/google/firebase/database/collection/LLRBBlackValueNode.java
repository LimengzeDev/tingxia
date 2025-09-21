package com.google.firebase.database.collection;

public class LLRBBlackValueNode<K, V> extends LLRBValueNode<K, V> {
   private int size = -1;

   LLRBBlackValueNode(K var1, V var2, LLRBNode<K, V> var3, LLRBNode<K, V> var4) {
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

      return new LLRBBlackValueNode<>((K)var5, (V)var1, var2, var3);
   }

   @Override
   protected LLRBNode.Color getColor() {
      return LLRBNode.Color.BLACK;
   }

   @Override
   public boolean isRed() {
      return false;
   }

   @Override
   void setLeft(LLRBNode<K, V> var1) {
      if (this.size == -1) {
         super.setLeft(var1);
      } else {
         throw new IllegalStateException("Can't set left after using size");
      }
   }

   @Override
   public int size() {
      if (this.size == -1) {
         this.size = this.getLeft().size() + 1 + this.getRight().size();
      }

      return this.size;
   }
}

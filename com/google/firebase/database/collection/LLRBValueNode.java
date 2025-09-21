package com.google.firebase.database.collection;

import java.util.Comparator;

public abstract class LLRBValueNode<K, V> implements LLRBNode<K, V> {
   private final K key;
   private LLRBNode<K, V> left;
   private final LLRBNode<K, V> right;
   private final V value;

   LLRBValueNode(K var1, V var2, LLRBNode<K, V> var3, LLRBNode<K, V> var4) {
      this.key = (K)var1;
      this.value = (V)var2;
      var1 = var3;
      if (var3 == null) {
         var1 = LLRBEmptyNode.getInstance();
      }

      this.left = (LLRBNode<K, V>)var1;
      var1 = var4;
      if (var4 == null) {
         var1 = LLRBEmptyNode.getInstance();
      }

      this.right = (LLRBNode<K, V>)var1;
   }

   private LLRBValueNode<K, V> colorFlip() {
      LLRBNode var1 = this.left;
      var1 = var1.copy(null, null, oppositeColor(var1), null, null);
      LLRBNode var2 = this.right;
      var2 = var2.copy(null, null, oppositeColor(var2), null, null);
      return this.copy(null, null, oppositeColor(this), var1, var2);
   }

   private LLRBValueNode<K, V> fixUp() {
      LLRBValueNode var2;
      if (this.right.isRed() && !this.left.isRed()) {
         var2 = this.rotateLeft();
      } else {
         var2 = this;
      }

      LLRBValueNode var1 = var2;
      if (var2.left.isRed()) {
         var1 = var2;
         if (((LLRBValueNode)var2.left).left.isRed()) {
            var1 = var2.rotateRight();
         }
      }

      var2 = var1;
      if (var1.left.isRed()) {
         var2 = var1;
         if (var1.right.isRed()) {
            var2 = var1.colorFlip();
         }
      }

      return var2;
   }

   private LLRBValueNode<K, V> moveRedLeft() {
      LLRBValueNode var2 = this.colorFlip();
      LLRBValueNode var1 = var2;
      if (var2.getRight().getLeft().isRed()) {
         var1 = var2.copy(null, null, null, ((LLRBValueNode)var2.getRight()).rotateRight()).rotateLeft().colorFlip();
      }

      return var1;
   }

   private LLRBValueNode<K, V> moveRedRight() {
      LLRBValueNode var2 = this.colorFlip();
      LLRBValueNode var1 = var2;
      if (var2.getLeft().getLeft().isRed()) {
         var1 = var2.rotateRight().colorFlip();
      }

      return var1;
   }

   private static LLRBNode.Color oppositeColor(LLRBNode var0) {
      LLRBNode.Color var1;
      if (var0.isRed()) {
         var1 = LLRBNode.Color.BLACK;
      } else {
         var1 = LLRBNode.Color.RED;
      }

      return var1;
   }

   private LLRBNode<K, V> removeMin() {
      if (this.left.isEmpty()) {
         return LLRBEmptyNode.getInstance();
      } else {
         LLRBValueNode var1;
         if (!this.getLeft().isRed() && !this.getLeft().getLeft().isRed()) {
            var1 = this.moveRedLeft();
         } else {
            var1 = this;
         }

         return var1.copy(null, null, ((LLRBValueNode)var1.left).removeMin(), null).fixUp();
      }
   }

   private LLRBValueNode<K, V> rotateLeft() {
      LLRBValueNode var1 = this.copy(null, null, LLRBNode.Color.RED, null, ((LLRBValueNode)this.right).left);
      return (LLRBValueNode<K, V>)this.right.copy(null, null, this.getColor(), var1, null);
   }

   private LLRBValueNode<K, V> rotateRight() {
      LLRBValueNode var1 = this.copy(null, null, LLRBNode.Color.RED, ((LLRBValueNode)this.left).right, null);
      return (LLRBValueNode<K, V>)this.left.copy(null, null, this.getColor(), null, var1);
   }

   public LLRBValueNode<K, V> copy(K var1, V var2, LLRBNode.Color var3, LLRBNode<K, V> var4, LLRBNode<K, V> var5) {
      Object var6 = var1;
      if (var1 == null) {
         var6 = this.key;
      }

      var1 = var2;
      if (var2 == null) {
         var1 = this.value;
      }

      var2 = var4;
      if (var4 == null) {
         var2 = this.left;
      }

      var4 = var5;
      if (var5 == null) {
         var4 = this.right;
      }

      return (LLRBValueNode<K, V>)(var3 == LLRBNode.Color.RED
         ? new LLRBRedValueNode<>((K)var6, (V)var1, var2, var4)
         : new LLRBBlackValueNode<>((K)var6, (V)var1, var2, var4));
   }

   protected abstract LLRBValueNode<K, V> copy(K var1, V var2, LLRBNode<K, V> var3, LLRBNode<K, V> var4);

   protected abstract LLRBNode.Color getColor();

   @Override
   public K getKey() {
      return this.key;
   }

   @Override
   public LLRBNode<K, V> getLeft() {
      return this.left;
   }

   @Override
   public LLRBNode<K, V> getMax() {
      return (LLRBNode<K, V>)(this.right.isEmpty() ? this : this.right.getMax());
   }

   @Override
   public LLRBNode<K, V> getMin() {
      return (LLRBNode<K, V>)(this.left.isEmpty() ? this : this.left.getMin());
   }

   @Override
   public LLRBNode<K, V> getRight() {
      return this.right;
   }

   @Override
   public V getValue() {
      return this.value;
   }

   @Override
   public void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1) {
      this.left.inOrderTraversal(var1);
      var1.visitEntry(this.key, this.value);
      this.right.inOrderTraversal(var1);
   }

   @Override
   public LLRBNode<K, V> insert(K var1, V var2, Comparator<K> var3) {
      int var4 = var3.compare(var1, this.key);
      if (var4 < 0) {
         var1 = this.copy(null, null, this.left.insert((K)var1, (V)var2, var3), null);
      } else if (var4 == 0) {
         var1 = this.copy((K)var1, (V)var2, null, null);
      } else {
         var1 = this.copy(null, null, null, this.right.insert((K)var1, (V)var2, var3));
      }

      return var1.fixUp();
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   public LLRBNode<K, V> remove(K var1, Comparator<K> var2) {
      if (var2.compare(var1, this.key) < 0) {
         LLRBValueNode var3;
         if (!this.left.isEmpty() && !this.left.isRed() && !((LLRBValueNode)this.left).left.isRed()) {
            var3 = this.moveRedLeft();
         } else {
            var3 = this;
         }

         var1 = var3.copy(null, null, var3.left.remove((K)var1, var2), null);
      } else {
         LLRBValueNode var4;
         if (this.left.isRed()) {
            var4 = this.rotateRight();
         } else {
            var4 = this;
         }

         LLRBValueNode var6 = var4;
         if (!var4.right.isEmpty()) {
            var6 = var4;
            if (!var4.right.isRed()) {
               var6 = var4;
               if (!((LLRBValueNode)var4.right).left.isRed()) {
                  var6 = var4.moveRedRight();
               }
            }
         }

         var4 = var6;
         if (var2.compare(var1, var6.key) == 0) {
            if (var6.right.isEmpty()) {
               return LLRBEmptyNode.getInstance();
            }

            LLRBNode var8 = var6.right.getMin();
            var4 = var6.copy(var8.getKey(), var8.getValue(), null, ((LLRBValueNode)var6.right).removeMin());
         }

         var1 = var4.copy(null, null, null, var4.right.remove((K)var1, var2));
      }

      return var1.fixUp();
   }

   void setLeft(LLRBNode<K, V> var1) {
      this.left = var1;
   }

   @Override
   public boolean shortCircuitingInOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1) {
      return this.left.shortCircuitingInOrderTraversal(var1) && var1.shouldContinue(this.key, this.value)
         ? this.right.shortCircuitingInOrderTraversal(var1)
         : false;
   }

   @Override
   public boolean shortCircuitingReverseOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1) {
      return this.right.shortCircuitingReverseOrderTraversal(var1) && var1.shouldContinue(this.key, this.value)
         ? this.left.shortCircuitingReverseOrderTraversal(var1)
         : false;
   }
}

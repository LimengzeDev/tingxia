package com.google.firebase.database.collection;

import java.util.Comparator;

public interface LLRBNode<K, V> {
   LLRBNode<K, V> copy(K var1, V var2, LLRBNode.Color var3, LLRBNode<K, V> var4, LLRBNode<K, V> var5);

   K getKey();

   LLRBNode<K, V> getLeft();

   LLRBNode<K, V> getMax();

   LLRBNode<K, V> getMin();

   LLRBNode<K, V> getRight();

   V getValue();

   void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1);

   LLRBNode<K, V> insert(K var1, V var2, Comparator<K> var3);

   boolean isEmpty();

   boolean isRed();

   LLRBNode<K, V> remove(K var1, Comparator<K> var2);

   boolean shortCircuitingInOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1);

   boolean shortCircuitingReverseOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1);

   int size();

   public static enum Color {
      BLACK,
      RED;
      private static final LLRBNode.Color[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LLRBNode.Color var0 = new LLRBNode.Color();
         RED = var0;
         LLRBNode.Color var1 = new LLRBNode.Color();
         BLACK = var1;
         $VALUES = new LLRBNode.Color[]{var0, var1};
      }
   }

   public abstract static class NodeVisitor<K, V> implements LLRBNode.ShortCircuitingNodeVisitor<K, V> {
      @Override
      public boolean shouldContinue(K var1, V var2) {
         this.visitEntry((K)var1, (V)var2);
         return true;
      }

      public abstract void visitEntry(K var1, V var2);
   }

   public interface ShortCircuitingNodeVisitor<K, V> {
      boolean shouldContinue(K var1, V var2);
   }
}

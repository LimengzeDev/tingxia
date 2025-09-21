package com.google.firebase.database.collection;

import java.util.Comparator;

public class LLRBEmptyNode<K, V> implements LLRBNode<K, V> {
   private static final LLRBEmptyNode INSTANCE = new LLRBEmptyNode();

   private LLRBEmptyNode() {
   }

   public static <K, V> LLRBEmptyNode<K, V> getInstance() {
      return INSTANCE;
   }

   @Override
   public LLRBNode<K, V> copy(K var1, V var2, LLRBNode.Color var3, LLRBNode<K, V> var4, LLRBNode<K, V> var5) {
      return this;
   }

   @Override
   public K getKey() {
      return null;
   }

   @Override
   public LLRBNode<K, V> getLeft() {
      return this;
   }

   @Override
   public LLRBNode<K, V> getMax() {
      return this;
   }

   @Override
   public LLRBNode<K, V> getMin() {
      return this;
   }

   @Override
   public LLRBNode<K, V> getRight() {
      return this;
   }

   @Override
   public V getValue() {
      return null;
   }

   @Override
   public void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1) {
   }

   @Override
   public LLRBNode<K, V> insert(K var1, V var2, Comparator<K> var3) {
      return new LLRBRedValueNode<>((K)var1, (V)var2);
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   public boolean isRed() {
      return false;
   }

   @Override
   public LLRBNode<K, V> remove(K var1, Comparator<K> var2) {
      return this;
   }

   @Override
   public boolean shortCircuitingInOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1) {
      return true;
   }

   @Override
   public boolean shortCircuitingReverseOrderTraversal(LLRBNode.ShortCircuitingNodeVisitor<K, V> var1) {
      return true;
   }

   @Override
   public int size() {
      return 0;
   }
}

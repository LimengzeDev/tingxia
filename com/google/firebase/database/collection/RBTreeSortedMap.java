package com.google.firebase.database.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class RBTreeSortedMap<K, V> extends ImmutableSortedMap<K, V> {
   private Comparator<K> comparator;
   private LLRBNode<K, V> root;

   private RBTreeSortedMap(LLRBNode<K, V> var1, Comparator<K> var2) {
      this.root = var1;
      this.comparator = var2;
   }

   RBTreeSortedMap(Comparator<K> var1) {
      this.root = LLRBEmptyNode.getInstance();
      this.comparator = var1;
   }

   public static <A, B, C> RBTreeSortedMap<A, C> buildFrom(
      List<A> var0, Map<B, C> var1, ImmutableSortedMap.Builder.KeyTranslator<A, B> var2, Comparator<A> var3
   ) {
      return RBTreeSortedMap.Builder.buildFrom(var0, var1, var2, var3);
   }

   public static <A, B> RBTreeSortedMap<A, B> fromMap(Map<A, B> var0, Comparator<A> var1) {
      return RBTreeSortedMap.Builder.buildFrom(new ArrayList<>(var0.keySet()), var0, ImmutableSortedMap.Builder.identityTranslator(), var1);
   }

   private LLRBNode<K, V> getNode(K var1) {
      LLRBNode var3 = this.root;

      while (!var3.isEmpty()) {
         int var2 = this.comparator.compare((K)var1, (K)var3.getKey());
         if (var2 < 0) {
            var3 = var3.getLeft();
         } else {
            if (var2 == 0) {
               return var3;
            }

            var3 = var3.getRight();
         }
      }

      return null;
   }

   @Override
   public boolean containsKey(K var1) {
      boolean var2;
      if (this.getNode((K)var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public V get(K var1) {
      var1 = this.getNode((K)var1);
      if (var1 != null) {
         var1 = var1.getValue();
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   public Comparator<K> getComparator() {
      return this.comparator;
   }

   @Override
   public K getMaxKey() {
      return this.root.getMax().getKey();
   }

   @Override
   public K getMinKey() {
      return this.root.getMin().getKey();
   }

   @Override
   public K getPredecessorKey(K var1) {
      LLRBNode var3 = this.root;
      LLRBNode var4 = null;

      while (!var3.isEmpty()) {
         int var2 = this.comparator.compare((K)var1, (K)var3.getKey());
         if (var2 == 0) {
            if (var3.getLeft().isEmpty()) {
               if (var4 != null) {
                  return (K)var4.getKey();
               }

               return null;
            }

            var1 = var3.getLeft();

            while (!var1.getRight().isEmpty()) {
               var1 = var1.getRight();
            }

            return (K)var1.getKey();
         }

         if (var2 < 0) {
            var3 = var3.getLeft();
         } else {
            LLRBNode var5 = var3.getRight();
            var4 = var3;
            var3 = var5;
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("Couldn't find predecessor key of non-present key: ");
      var7.append(var1);
      throw new IllegalArgumentException(var7.toString());
   }

   LLRBNode<K, V> getRoot() {
      return this.root;
   }

   @Override
   public K getSuccessorKey(K var1) {
      LLRBNode var3 = this.root;
      LLRBNode var4 = null;

      while (!var3.isEmpty()) {
         int var2 = this.comparator.compare((K)var3.getKey(), (K)var1);
         if (var2 == 0) {
            if (var3.getRight().isEmpty()) {
               if (var4 != null) {
                  return (K)var4.getKey();
               }

               return null;
            }

            var1 = var3.getRight();

            while (!var1.getLeft().isEmpty()) {
               var1 = var1.getLeft();
            }

            return (K)var1.getKey();
         }

         if (var2 < 0) {
            var3 = var3.getRight();
         } else {
            LLRBNode var5 = var3.getLeft();
            var4 = var3;
            var3 = var5;
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("Couldn't find successor key of non-present key: ");
      var7.append(var1);
      throw new IllegalArgumentException(var7.toString());
   }

   @Override
   public void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1) {
      this.root.inOrderTraversal(var1);
   }

   @Override
   public int indexOf(K var1) {
      LLRBNode var4 = this.root;
      int var2 = 0;

      while (!var4.isEmpty()) {
         int var3 = this.comparator.compare((K)var1, (K)var4.getKey());
         if (var3 == 0) {
            return var2 + var4.getLeft().size();
         }

         if (var3 < 0) {
            var4 = var4.getLeft();
         } else {
            var2 += var4.getLeft().size() + 1;
            var4 = var4.getRight();
         }
      }

      return -1;
   }

   @Override
   public ImmutableSortedMap<K, V> insert(K var1, V var2) {
      return new RBTreeSortedMap<>(this.root.insert((K)var1, (V)var2, this.comparator).copy(null, null, LLRBNode.Color.BLACK, null, null), this.comparator);
   }

   @Override
   public boolean isEmpty() {
      return this.root.isEmpty();
   }

   @Override
   public Iterator<Entry<K, V>> iterator() {
      return new ImmutableSortedMapIterator<>(this.root, null, this.comparator, false);
   }

   @Override
   public Iterator<Entry<K, V>> iteratorFrom(K var1) {
      return new ImmutableSortedMapIterator<>(this.root, (K)var1, this.comparator, false);
   }

   @Override
   public ImmutableSortedMap<K, V> remove(K var1) {
      return !this.containsKey((K)var1)
         ? this
         : new RBTreeSortedMap<>(this.root.remove((K)var1, this.comparator).copy(null, null, LLRBNode.Color.BLACK, null, null), this.comparator);
   }

   @Override
   public Iterator<Entry<K, V>> reverseIterator() {
      return new ImmutableSortedMapIterator<>(this.root, null, this.comparator, true);
   }

   @Override
   public Iterator<Entry<K, V>> reverseIteratorFrom(K var1) {
      return new ImmutableSortedMapIterator<>(this.root, (K)var1, this.comparator, true);
   }

   @Override
   public int size() {
      return this.root.size();
   }

   private static class Builder<A, B, C> {
      private final ImmutableSortedMap.Builder.KeyTranslator<A, B> keyTranslator;
      private final List<A> keys;
      private LLRBValueNode<A, C> leaf;
      private LLRBValueNode<A, C> root;
      private final Map<B, C> values;

      private Builder(List<A> var1, Map<B, C> var2, ImmutableSortedMap.Builder.KeyTranslator<A, B> var3) {
         this.keys = var1;
         this.values = var2;
         this.keyTranslator = var3;
      }

      private LLRBNode<A, C> buildBalancedTree(int var1, int var2) {
         if (var2 == 0) {
            return LLRBEmptyNode.getInstance();
         } else if (var2 == 1) {
            Object var8 = this.keys.get(var1);
            return (LLRBNode<A, C>)(new LLRBBlackValueNode<>(var8, this.getValue((A)var8), null, null));
         } else {
            var2 /= 2;
            int var3 = var1 + var2;
            LLRBNode var6 = this.buildBalancedTree(var1, var2);
            LLRBNode var4 = this.buildBalancedTree(var3 + 1, var2);
            Object var5 = this.keys.get(var3);
            return (LLRBNode<A, C>)(new LLRBBlackValueNode<>(var5, this.getValue((A)var5), var6, var4));
         }
      }

      public static <A, B, C> RBTreeSortedMap<A, C> buildFrom(
         List<A> var0, Map<B, C> var1, ImmutableSortedMap.Builder.KeyTranslator<A, B> var2, Comparator<A> var3
      ) {
         RBTreeSortedMap.Builder var9 = new RBTreeSortedMap.Builder(var0, var1, var2);
         Collections.sort(var0, var3);
         Iterator var7 = new RBTreeSortedMap.Builder.Base1_2(var0.size()).iterator();
         int var4 = var0.size();

         while (var7.hasNext()) {
            RBTreeSortedMap.Builder.BooleanChunk var5 = (RBTreeSortedMap.Builder.BooleanChunk)var7.next();
            var4 -= var5.chunkSize;
            if (var5.isOne) {
               var9.buildPennant(LLRBNode.Color.BLACK, var5.chunkSize, var4);
            } else {
               var9.buildPennant(LLRBNode.Color.BLACK, var5.chunkSize, var4);
               var4 -= var5.chunkSize;
               var9.buildPennant(LLRBNode.Color.RED, var5.chunkSize, var4);
            }
         }

         LLRBValueNode var8 = var9.root;
         Object var6 = var8;
         if (var8 == null) {
            var6 = LLRBEmptyNode.getInstance();
         }

         return new RBTreeSortedMap((LLRBNode)var6, var3);
      }

      private void buildPennant(LLRBNode.Color var1, int var2, int var3) {
         LLRBNode var5 = this.buildBalancedTree(var3 + 1, var2 - 1);
         Object var4 = this.keys.get(var3);
         Object var6;
         if (var1 == LLRBNode.Color.RED) {
            var6 = new LLRBRedValueNode<>(var4, this.getValue((A)var4), null, var5);
         } else {
            var6 = new LLRBBlackValueNode<>(var4, this.getValue((A)var4), null, var5);
         }

         if (this.root == null) {
            this.root = (LLRBValueNode<A, C>)var6;
            this.leaf = (LLRBValueNode<A, C>)var6;
         } else {
            this.leaf.setLeft((LLRBNode<A, C>)var6);
            this.leaf = (LLRBValueNode<A, C>)var6;
         }
      }

      private C getValue(A var1) {
         return this.values.get(this.keyTranslator.translate((A)var1));
      }

      static class Base1_2 implements Iterable<RBTreeSortedMap.Builder.BooleanChunk> {
         private final int length;
         private long value;

         public Base1_2(int var1) {
            int var2 = var1 + 1;
            var1 = (int)Math.floor(Math.log((double)var2) / Math.log(2.0));
            this.length = var1;
            this.value = (long)Math.pow(2.0, (double)var1) - 1L & (long)var2;
         }

         @Override
         public Iterator<RBTreeSortedMap.Builder.BooleanChunk> iterator() {
            return new Iterator<RBTreeSortedMap.Builder.BooleanChunk>(this) {
               private int current;
               final RBTreeSortedMap.Builder.Base1_2 this$0;

               {
                  this.this$0 = var1;
                  this.current = var1.length - 1;
               }

               @Override
               public boolean hasNext() {
                  boolean var1;
                  if (this.current >= 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }

               public RBTreeSortedMap.Builder.BooleanChunk next() {
                  long var4 = this.this$0.value;
                  long var2 = (long)(1 << this.current);
                  RBTreeSortedMap.Builder.BooleanChunk var6 = new RBTreeSortedMap.Builder.BooleanChunk();
                  boolean var1;
                  if ((var4 & var2) == 0L) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  var6.isOne = var1;
                  var6.chunkSize = (int)Math.pow(2.0, (double)this.current);
                  this.current--;
                  return var6;
               }

               @Override
               public void remove() {
               }
            };
         }
      }

      static class BooleanChunk {
         public int chunkSize;
         public boolean isOne;
      }
   }
}

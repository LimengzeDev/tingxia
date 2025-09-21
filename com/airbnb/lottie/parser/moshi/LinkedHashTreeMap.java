package com.airbnb.lottie.parser.moshi;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;

final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
   static final boolean $assertionsDisabled = false;
   private static final Comparator<Comparable> NATURAL_ORDER = new Comparator<Comparable>() {
      public int compare(Comparable var1, Comparable var2) {
         return var1.compareTo(var2);
      }
   };
   Comparator<? super K> comparator;
   private LinkedHashTreeMap<K, V>.EntrySet entrySet;
   final LinkedHashTreeMap.Node<K, V> header;
   private LinkedHashTreeMap<K, V>.KeySet keySet;
   int modCount;
   int size = 0;
   LinkedHashTreeMap.Node<K, V>[] table;
   int threshold;

   LinkedHashTreeMap() {
      this(null);
   }

   LinkedHashTreeMap(Comparator<? super K> var1) {
      this.modCount = 0;
      if (var1 == null) {
         var1 = NATURAL_ORDER;
      }

      this.comparator = var1;
      this.header = new LinkedHashTreeMap.Node<>();
      LinkedHashTreeMap.Node[] var2 = new LinkedHashTreeMap.Node[16];
      this.table = var2;
      this.threshold = var2.length / 2 + var2.length / 4;
   }

   private void doubleCapacity() {
      LinkedHashTreeMap.Node[] var1 = doubleCapacity(this.table);
      this.table = var1;
      this.threshold = var1.length / 2 + var1.length / 4;
   }

   static <K, V> LinkedHashTreeMap.Node<K, V>[] doubleCapacity(LinkedHashTreeMap.Node<K, V>[] var0) {
      int var4 = var0.length;
      LinkedHashTreeMap.Node[] var7 = new LinkedHashTreeMap.Node[var4 * 2];
      LinkedHashTreeMap.AvlIterator var9 = new LinkedHashTreeMap.AvlIterator();
      LinkedHashTreeMap.AvlBuilder var8 = new LinkedHashTreeMap.AvlBuilder();
      LinkedHashTreeMap.AvlBuilder var10 = new LinkedHashTreeMap.AvlBuilder();

      label50:
      for (int var1 = 0; var1 < var4; var1++) {
         LinkedHashTreeMap.Node var5 = var0[var1];
         if (var5 != null) {
            var9.reset(var5);
            int var3 = 0;
            int var2 = 0;

            while (true) {
               LinkedHashTreeMap.Node var6 = var9.next();
               if (var6 == null) {
                  var8.reset(var3);
                  var10.reset(var2);
                  var9.reset(var5);

                  while (true) {
                     var5 = var9.next();
                     if (var5 == null) {
                        var6 = null;
                        if (var3 > 0) {
                           var5 = var8.root();
                        } else {
                           var5 = null;
                        }

                        var7[var1] = var5;
                        var5 = var6;
                        if (var2 > 0) {
                           var5 = var10.root();
                        }

                        var7[var1 + var4] = var5;
                        continue label50;
                     }

                     if ((var5.hash & var4) == 0) {
                        var8.add(var5);
                     } else {
                        var10.add(var5);
                     }
                  }
               }

               if ((var6.hash & var4) == 0) {
                  var3++;
               } else {
                  var2++;
               }
            }
         }
      }

      return var7;
   }

   private boolean equal(Object var1, Object var2) {
      boolean var3;
      if (var1 == var2 || var1 != null && var1.equals(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private void rebalance(LinkedHashTreeMap.Node<K, V> var1, boolean var2) {
      while (true) {
         label86: {
            if (var1 != null) {
               LinkedHashTreeMap.Node var8 = var1.left;
               LinkedHashTreeMap.Node var9 = var1.right;
               byte var6 = 0;
               byte var5 = 0;
               int var3;
               if (var8 != null) {
                  var3 = var8.height;
               } else {
                  var3 = 0;
               }

               int var4;
               if (var9 != null) {
                  var4 = var9.height;
               } else {
                  var4 = 0;
               }

               int var7 = var3 - var4;
               if (var7 == -2) {
                  LinkedHashTreeMap.Node var10 = var9.left;
                  var8 = var9.right;
                  if (var8 != null) {
                     var3 = var8.height;
                  } else {
                     var3 = 0;
                  }

                  var4 = var5;
                  if (var10 != null) {
                     var4 = var10.height;
                  }

                  var3 = var4 - var3;
                  if (var3 == -1 || var3 == 0 && !var2) {
                     this.rotateLeft(var1);
                  } else {
                     this.rotateRight(var9);
                     this.rotateLeft(var1);
                  }

                  if (!var2) {
                     break label86;
                  }
               } else if (var7 == 2) {
                  LinkedHashTreeMap.Node var19 = var8.left;
                  var9 = var8.right;
                  if (var9 != null) {
                     var3 = var9.height;
                  } else {
                     var3 = 0;
                  }

                  var4 = var6;
                  if (var19 != null) {
                     var4 = var19.height;
                  }

                  var3 = var4 - var3;
                  if (var3 == 1 || var3 == 0 && !var2) {
                     this.rotateRight(var1);
                  } else {
                     this.rotateLeft(var8);
                     this.rotateRight(var1);
                  }

                  if (!var2) {
                     break label86;
                  }
               } else if (var7 == 0) {
                  var1.height = var3 + 1;
                  if (!var2) {
                     break label86;
                  }
               } else {
                  var1.height = Math.max(var3, var4) + 1;
                  if (var2) {
                     break label86;
                  }
               }
            }

            return;
         }

         var1 = var1.parent;
      }
   }

   private void replaceInParent(LinkedHashTreeMap.Node<K, V> var1, LinkedHashTreeMap.Node<K, V> var2) {
      LinkedHashTreeMap.Node var4 = var1.parent;
      var1.parent = null;
      if (var2 != null) {
         var2.parent = var4;
      }

      if (var4 != null) {
         if (var4.left == var1) {
            var4.left = var2;
         } else {
            var4.right = var2;
         }
      } else {
         int var3 = var1.hash;
         LinkedHashTreeMap.Node[] var5 = this.table;
         var5[var3 & var5.length - 1] = var2;
      }
   }

   private void rotateLeft(LinkedHashTreeMap.Node<K, V> var1) {
      LinkedHashTreeMap.Node var5 = var1.left;
      LinkedHashTreeMap.Node var7 = var1.right;
      LinkedHashTreeMap.Node var8 = var7.left;
      LinkedHashTreeMap.Node var6 = var7.right;
      var1.right = var8;
      if (var8 != null) {
         var8.parent = var1;
      }

      this.replaceInParent(var1, var7);
      var7.left = var1;
      var1.parent = var7;
      byte var4 = 0;
      int var2;
      if (var5 != null) {
         var2 = var5.height;
      } else {
         var2 = 0;
      }

      int var3;
      if (var8 != null) {
         var3 = var8.height;
      } else {
         var3 = 0;
      }

      var1.height = Math.max(var2, var3) + 1;
      var3 = var1.height;
      var2 = var4;
      if (var6 != null) {
         var2 = var6.height;
      }

      var7.height = Math.max(var3, var2) + 1;
   }

   private void rotateRight(LinkedHashTreeMap.Node<K, V> var1) {
      LinkedHashTreeMap.Node var6 = var1.left;
      LinkedHashTreeMap.Node var7 = var1.right;
      LinkedHashTreeMap.Node var8 = var6.left;
      LinkedHashTreeMap.Node var5 = var6.right;
      var1.left = var5;
      if (var5 != null) {
         var5.parent = var1;
      }

      this.replaceInParent(var1, var6);
      var6.right = var1;
      var1.parent = var6;
      byte var4 = 0;
      int var2;
      if (var7 != null) {
         var2 = var7.height;
      } else {
         var2 = 0;
      }

      int var3;
      if (var5 != null) {
         var3 = var5.height;
      } else {
         var3 = 0;
      }

      var1.height = Math.max(var2, var3) + 1;
      var3 = var1.height;
      var2 = var4;
      if (var8 != null) {
         var2 = var8.height;
      }

      var6.height = Math.max(var3, var2) + 1;
   }

   private static int secondaryHash(int var0) {
      var0 ^= var0 >>> 20 ^ var0 >>> 12;
      return var0 >>> 4 ^ var0 >>> 7 ^ var0;
   }

   private Object writeReplace() throws ObjectStreamException {
      return new LinkedHashMap<>(this);
   }

   @Override
   public void clear() {
      Arrays.fill(this.table, null);
      this.size = 0;
      this.modCount++;
      LinkedHashTreeMap.Node var3 = this.header;
      LinkedHashTreeMap.Node var1 = var3.next;

      while (var1 != var3) {
         LinkedHashTreeMap.Node var2 = var1.next;
         var1.prev = null;
         var1.next = null;
         var1 = var2;
      }

      var3.prev = var3;
      var3.next = var3;
   }

   @Override
   public boolean containsKey(Object var1) {
      boolean var2;
      if (this.findByObject(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      LinkedHashTreeMap.EntrySet var1 = this.entrySet;
      if (var1 == null) {
         var1 = new LinkedHashTreeMap.EntrySet(this);
         this.entrySet = var1;
      }

      return var1;
   }

   LinkedHashTreeMap.Node<K, V> find(K var1, boolean var2) {
      Comparator var10 = this.comparator;
      LinkedHashTreeMap.Node[] var9 = this.table;
      int var5 = secondaryHash(var1.hashCode());
      int var4 = var9.length - 1 & var5;
      LinkedHashTreeMap.Node var6 = var9[var4];
      int var3;
      if (var6 != null) {
         Comparable var8;
         if (var10 == NATURAL_ORDER) {
            var8 = (Comparable)var1;
         } else {
            var8 = null;
         }

         while (true) {
            if (var8 != null) {
               var3 = var8.compareTo(var6.key);
            } else {
               var3 = var10.compare(var1, var6.key);
            }

            if (var3 == 0) {
               return var6;
            }

            LinkedHashTreeMap.Node var7;
            if (var3 < 0) {
               var7 = var6.left;
            } else {
               var7 = var6.right;
            }

            if (var7 == null) {
               break;
            }

            var6 = var7;
         }
      } else {
         var3 = 0;
      }

      if (!var2) {
         return null;
      } else {
         LinkedHashTreeMap.Node var14 = this.header;
         if (var6 == null) {
            if (var10 == NATURAL_ORDER && !(var1 instanceof Comparable)) {
               StringBuilder var13 = new StringBuilder();
               var13.append(var1.getClass().getName());
               var13.append(" is not Comparable");
               throw new ClassCastException(var13.toString());
            }

            var1 = new LinkedHashTreeMap.Node<>(var6, var1, var5, var14, var14.prev);
            var9[var4] = var1;
         } else {
            var1 = new LinkedHashTreeMap.Node<>(var6, var1, var5, var14, var14.prev);
            if (var3 < 0) {
               var6.left = var1;
            } else {
               var6.right = var1;
            }

            this.rebalance(var6, true);
         }

         var3 = this.size++;
         if (var3 > this.threshold) {
            this.doubleCapacity();
         }

         this.modCount++;
         return var1;
      }
   }

   LinkedHashTreeMap.Node<K, V> findByEntry(Entry<?, ?> var1) {
      LinkedHashTreeMap.Node var3 = this.findByObject(var1.getKey());
      boolean var2;
      if (var3 != null && this.equal(var3.value, var1.getValue())) {
         var2 = true;
      } else {
         var2 = false;
      }

      LinkedHashTreeMap.Node var4;
      if (var2) {
         var4 = var3;
      } else {
         var4 = null;
      }

      return var4;
   }

   LinkedHashTreeMap.Node<K, V> findByObject(Object var1) {
      Object var3 = null;
      LinkedHashTreeMap.Node var2 = (LinkedHashTreeMap.Node)var3;
      if (var1 != null) {
         try {
            var2 = this.find((K)var1, false);
         } catch (ClassCastException var4) {
            var2 = (LinkedHashTreeMap.Node)var3;
         }
      }

      return var2;
   }

   @Override
   public V get(Object var1) {
      var1 = this.findByObject(var1);
      if (var1 != null) {
         var1 = var1.value;
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   public Set<K> keySet() {
      LinkedHashTreeMap.KeySet var1 = this.keySet;
      if (var1 == null) {
         var1 = new LinkedHashTreeMap.KeySet(this);
         this.keySet = var1;
      }

      return var1;
   }

   @Override
   public V put(K var1, V var2) {
      Objects.requireNonNull(var1, "key == null");
      var1 = this.find((K)var1, true);
      Object var3 = var1.value;
      var1.value = (V)var2;
      return (V)var3;
   }

   @Override
   public V remove(Object var1) {
      var1 = this.removeInternalByKey(var1);
      if (var1 != null) {
         var1 = var1.value;
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   void removeInternal(LinkedHashTreeMap.Node<K, V> var1, boolean var2) {
      if (var2) {
         var1.prev.next = var1.next;
         var1.next.prev = var1.prev;
         var1.prev = null;
         var1.next = null;
      }

      LinkedHashTreeMap.Node var7 = var1.left;
      LinkedHashTreeMap.Node var6 = var1.right;
      LinkedHashTreeMap.Node var5 = var1.parent;
      int var4 = 0;
      if (var7 != null && var6 != null) {
         if (var7.height > var6.height) {
            var5 = var7.last();
         } else {
            var5 = var6.first();
         }

         this.removeInternal(var5, false);
         var6 = var1.left;
         int var3;
         if (var6 != null) {
            var3 = var6.height;
            var5.left = var6;
            var6.parent = var5;
            var1.left = null;
         } else {
            var3 = 0;
         }

         var6 = var1.right;
         if (var6 != null) {
            var4 = var6.height;
            var5.right = var6;
            var6.parent = var5;
            var1.right = null;
         }

         var5.height = Math.max(var3, var4) + 1;
         this.replaceInParent(var1, var5);
      } else {
         if (var7 != null) {
            this.replaceInParent(var1, var7);
            var1.left = null;
         } else if (var6 != null) {
            this.replaceInParent(var1, var6);
            var1.right = null;
         } else {
            this.replaceInParent(var1, null);
         }

         this.rebalance(var5, false);
         this.size--;
         this.modCount++;
      }
   }

   LinkedHashTreeMap.Node<K, V> removeInternalByKey(Object var1) {
      var1 = this.findByObject(var1);
      if (var1 != null) {
         this.removeInternal(var1, true);
      }

      return var1;
   }

   @Override
   public int size() {
      return this.size;
   }

   static final class AvlBuilder<K, V> {
      private int leavesSkipped;
      private int leavesToSkip;
      private int size;
      private LinkedHashTreeMap.Node<K, V> stack;

      void add(LinkedHashTreeMap.Node<K, V> var1) {
         var1.right = null;
         var1.parent = null;
         var1.left = null;
         var1.height = 1;
         int var2 = this.leavesToSkip;
         if (var2 > 0) {
            int var3 = this.size;
            if ((var3 & 1) == 0) {
               this.size = var3 + 1;
               this.leavesToSkip = var2 - 1;
               this.leavesSkipped++;
            }
         }

         var1.parent = this.stack;
         this.stack = var1;
         var2 = this.size + 1;
         this.size = var2;
         int var11 = this.leavesToSkip;
         if (var11 > 0 && (var2 & 1) == 0) {
            this.size = var2 + 1;
            this.leavesToSkip = var11 - 1;
            this.leavesSkipped++;
         }

         byte var10 = 4;

         while (true) {
            var11 = this.size;
            int var4 = var10 - 1;
            if ((var11 & var4) != var4) {
               return;
            }

            var11 = this.leavesSkipped;
            if (var11 == 0) {
               LinkedHashTreeMap.Node var6 = this.stack;
               LinkedHashTreeMap.Node var5 = var6.parent;
               var1 = var5.parent;
               var5.parent = var1.parent;
               this.stack = var5;
               var5.left = var1;
               var5.right = var6;
               var5.height = var6.height + 1;
               var1.parent = var5;
               var6.parent = var5;
            } else if (var11 == 1) {
               var1 = this.stack;
               LinkedHashTreeMap.Node var14 = var1.parent;
               this.stack = var14;
               var14.right = var1;
               var14.height = var1.height + 1;
               var1.parent = var14;
               this.leavesSkipped = 0;
            } else if (var11 == 2) {
               this.leavesSkipped = 0;
            }

            var10 *= 2;
         }
      }

      void reset(int var1) {
         this.leavesToSkip = Integer.highestOneBit(var1) * 2 - 1 - var1;
         this.size = 0;
         this.leavesSkipped = 0;
         this.stack = null;
      }

      LinkedHashTreeMap.Node<K, V> root() {
         LinkedHashTreeMap.Node var1 = this.stack;
         if (var1.parent == null) {
            return var1;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   static class AvlIterator<K, V> {
      private LinkedHashTreeMap.Node<K, V> stackTop;

      public LinkedHashTreeMap.Node<K, V> next() {
         LinkedHashTreeMap.Node var4 = this.stackTop;
         if (var4 == null) {
            return null;
         } else {
            LinkedHashTreeMap.Node var2 = var4.parent;
            var4.parent = null;
            LinkedHashTreeMap.Node var1 = var4.right;

            while (true) {
               LinkedHashTreeMap.Node var3 = var2;
               var2 = var1;
               if (var1 == null) {
                  this.stackTop = var3;
                  return var4;
               }

               var1.parent = var3;
               var1 = var1.left;
            }
         }
      }

      void reset(LinkedHashTreeMap.Node<K, V> var1) {
         LinkedHashTreeMap.Node var3 = null;

         while (var1 != null) {
            var1.parent = var3;
            LinkedHashTreeMap.Node var2 = var1.left;
            var3 = var1;
            var1 = var2;
         }

         this.stackTop = var3;
      }
   }

   final class EntrySet extends AbstractSet<Entry<K, V>> {
      final LinkedHashTreeMap this$0;

      EntrySet(LinkedHashTreeMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2;
         if (var1 instanceof Entry && this.this$0.findByEntry((Entry<?, ?>)var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<Entry<K, V>>(this) {
            final LinkedHashTreeMap.EntrySet this$1;

            {
               this.this$1 = var1;
            }

            public Entry<K, V> next() {
               return this.nextNode();
            }
         };
      }

      @Override
      public boolean remove(Object var1) {
         if (!(var1 instanceof Entry)) {
            return false;
         } else {
            var1 = this.this$0.findByEntry(var1);
            if (var1 == null) {
               return false;
            } else {
               this.this$0.removeInternal(var1, true);
               return true;
            }
         }
      }

      @Override
      public int size() {
         return this.this$0.size;
      }
   }

   final class KeySet extends AbstractSet<K> {
      final LinkedHashTreeMap this$0;

      KeySet(LinkedHashTreeMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
      }

      @Override
      public Iterator<K> iterator() {
         return new LinkedHashTreeMap<K, V>.LinkedTreeMapIterator<K>(this) {
            final LinkedHashTreeMap.KeySet this$1;

            {
               this.this$1 = var1;
            }

            @Override
            public K next() {
               return this.nextNode().key;
            }
         };
      }

      @Override
      public boolean remove(Object var1) {
         boolean var2;
         if (this.this$0.removeInternalByKey(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         return this.this$0.size;
      }
   }

   abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
      int expectedModCount;
      LinkedHashTreeMap.Node<K, V> lastReturned;
      LinkedHashTreeMap.Node<K, V> next;
      final LinkedHashTreeMap this$0;

      LinkedTreeMapIterator(LinkedHashTreeMap var1) {
         this.this$0 = var1;
         this.next = var1.header.next;
         this.lastReturned = null;
         this.expectedModCount = var1.modCount;
      }

      @Override
      public final boolean hasNext() {
         boolean var1;
         if (this.next != this.this$0.header) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      final LinkedHashTreeMap.Node<K, V> nextNode() {
         LinkedHashTreeMap.Node var1 = this.next;
         if (var1 != this.this$0.header) {
            if (this.this$0.modCount == this.expectedModCount) {
               this.next = var1.next;
               this.lastReturned = var1;
               return var1;
            } else {
               throw new ConcurrentModificationException();
            }
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public final void remove() {
         LinkedHashTreeMap.Node var1 = this.lastReturned;
         if (var1 != null) {
            this.this$0.removeInternal(var1, true);
            this.lastReturned = null;
            this.expectedModCount = this.this$0.modCount;
         } else {
            throw new IllegalStateException();
         }
      }
   }

   static final class Node<K, V> implements Entry<K, V> {
      final int hash;
      int height;
      final K key;
      LinkedHashTreeMap.Node<K, V> left;
      LinkedHashTreeMap.Node<K, V> next;
      LinkedHashTreeMap.Node<K, V> parent;
      LinkedHashTreeMap.Node<K, V> prev;
      LinkedHashTreeMap.Node<K, V> right;
      V value;

      Node() {
         this.key = null;
         this.hash = -1;
         this.prev = this;
         this.next = this;
      }

      Node(LinkedHashTreeMap.Node<K, V> var1, K var2, int var3, LinkedHashTreeMap.Node<K, V> var4, LinkedHashTreeMap.Node<K, V> var5) {
         this.parent = var1;
         this.key = (K)var2;
         this.hash = var3;
         this.height = 1;
         this.next = var4;
         this.prev = var5;
         var5.next = this;
         var4.prev = this;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            Object var5 = this.key;
            if (var5 == null) {
               if (var1.getKey() != null) {
                  return var3;
               }
            } else if (!var5.equals(var1.getKey())) {
               return var3;
            }

            var5 = this.value;
            if (var5 == null) {
               if (var1.getValue() != null) {
                  return var3;
               }
            } else if (!var5.equals(var1.getValue())) {
               return var3;
            }

            var2 = true;
         }

         return var2;
      }

      public LinkedHashTreeMap.Node<K, V> first() {
         LinkedHashTreeMap.Node var1 = this.left;
         LinkedHashTreeMap.Node var2 = this;

         while (var1 != null) {
            LinkedHashTreeMap.Node var3 = var1.left;
            var2 = var1;
            var1 = var3;
         }

         return var2;
      }

      @Override
      public K getKey() {
         return this.key;
      }

      @Override
      public V getValue() {
         return this.value;
      }

      @Override
      public int hashCode() {
         Object var3 = this.key;
         int var2 = 0;
         int var1;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = var3.hashCode();
         }

         var3 = this.value;
         if (var3 != null) {
            var2 = var3.hashCode();
         }

         return var1 ^ var2;
      }

      public LinkedHashTreeMap.Node<K, V> last() {
         LinkedHashTreeMap.Node var1 = this.right;
         LinkedHashTreeMap.Node var2 = this;

         while (var1 != null) {
            LinkedHashTreeMap.Node var3 = var1.right;
            var2 = var1;
            var1 = var3;
         }

         return var2;
      }

      @Override
      public V setValue(V var1) {
         Object var2 = this.value;
         this.value = (V)var1;
         return (V)var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key);
         var1.append("=");
         var1.append(this.value);
         return var1.toString();
      }
   }
}

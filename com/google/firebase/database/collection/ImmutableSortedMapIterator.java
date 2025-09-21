package com.google.firebase.database.collection;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

public class ImmutableSortedMapIterator<K, V> implements Iterator<Entry<K, V>> {
   private final boolean isReverse;
   private final ArrayDeque<LLRBValueNode<K, V>> nodeStack = new ArrayDeque<>();

   ImmutableSortedMapIterator(LLRBNode<K, V> var1, K var2, Comparator<K> var3, boolean var4) {
      this.isReverse = var4;

      while (!var1.isEmpty()) {
         int var5;
         if (var2 != null) {
            if (var4) {
               var5 = var3.compare(var2, var1.getKey());
            } else {
               var5 = var3.compare(var1.getKey(), var2);
            }
         } else {
            var5 = 1;
         }

         if (var5 < 0) {
            if (var4) {
               var1 = var1.getLeft();
            } else {
               var1 = var1.getRight();
            }
         } else {
            if (var5 == 0) {
               this.nodeStack.push((LLRBValueNode<K, V>)var1);
               break;
            }

            this.nodeStack.push((LLRBValueNode<K, V>)var1);
            if (var4) {
               var1 = var1.getRight();
            } else {
               var1 = var1.getLeft();
            }
         }
      }
   }

   @Override
   public boolean hasNext() {
      boolean var1;
      if (this.nodeStack.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Entry<K, V> next() {
      SimpleEntry var2;
      label47: {
         LLRBNode var9;
         label50: {
            try {
               var9 = this.nodeStack.pop();
               var2 = new SimpleEntry<>(var9.getKey(), var9.getValue());
               if (this.isReverse) {
                  var9 = var9.getLeft();
                  break label50;
               }
            } catch (EmptyStackException var7) {
               boolean var10001 = false;
               throw new NoSuchElementException();
            }

            try {
               var9 = var9.getRight();
            } catch (EmptyStackException var4) {
               boolean var10 = false;
               throw new NoSuchElementException();
            }

            while (true) {
               try {
                  if (var9.isEmpty()) {
                     break label47;
                  }

                  this.nodeStack.push((LLRBValueNode<K, V>)var9);
                  var9 = var9.getLeft();
               } catch (EmptyStackException var6) {
                  boolean var11 = false;
                  throw new NoSuchElementException();
               }
            }
         }

         while (true) {
            try {
               if (var9.isEmpty()) {
                  break;
               }

               this.nodeStack.push((LLRBValueNode<K, V>)var9);
               var9 = var9.getRight();
            } catch (EmptyStackException var5) {
               boolean var12 = false;
               throw new NoSuchElementException();
            }
         }
      }

      try {
         return var2;
      } catch (EmptyStackException var3) {
         boolean var13 = false;
         throw new NoSuchElementException();
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException("remove called on immutable collection");
   }
}

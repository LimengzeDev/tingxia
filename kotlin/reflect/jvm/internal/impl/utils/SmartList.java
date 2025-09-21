package kotlin.reflect.jvm.internal.impl.utils;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

public class SmartList<E> extends AbstractList<E> implements RandomAccess {
   private Object myElem;
   private int mySize;

   @Override
   public void add(int var1, E var2) {
      if (var1 >= 0) {
         int var3 = this.mySize;
         if (var1 <= var3) {
            if (var3 == 0) {
               this.myElem = var2;
            } else if (var3 == 1 && var1 == 0) {
               this.myElem = new Object[]{var2, this.myElem};
            } else {
               Object[] var5 = new Object[var3 + 1];
               if (var3 == 1) {
                  var5[0] = this.myElem;
               } else {
                  Object[] var4 = (Object[])this.myElem;
                  System.arraycopy(var4, 0, var5, 0, var1);
                  System.arraycopy(var4, var1, var5, var1 + 1, this.mySize - var1);
               }

               var5[var1] = var2;
               this.myElem = var5;
            }

            this.mySize++;
            this.modCount++;
            return;
         }
      }

      var2 = new StringBuilder();
      var2.append("Index: ");
      var2.append(var1);
      var2.append(", Size: ");
      var2.append(this.mySize);
      throw new IndexOutOfBoundsException(var2.toString());
   }

   @Override
   public boolean add(E var1) {
      int var2 = this.mySize;
      if (var2 == 0) {
         this.myElem = var1;
      } else if (var2 == 1) {
         this.myElem = new Object[]{this.myElem, var1};
      } else {
         Object[] var7 = (Object[])this.myElem;
         int var5 = var7.length;
         Object[] var6 = var7;
         if (var2 >= var5) {
            int var3 = var5 * 3 / 2 + 1;
            int var4 = var2 + 1;
            var2 = var3;
            if (var3 < var4) {
               var2 = var4;
            }

            var6 = new Object[var2];
            this.myElem = var6;
            System.arraycopy(var7, 0, var6, 0, var5);
         }

         var6[this.mySize] = var1;
      }

      this.mySize++;
      this.modCount++;
      return true;
   }

   @Override
   public void clear() {
      this.myElem = null;
      this.mySize = 0;
      this.modCount++;
   }

   @Override
   public E get(int var1) {
      if (var1 >= 0) {
         int var2 = this.mySize;
         if (var1 < var2) {
            if (var2 == 1) {
               return (E)this.myElem;
            }

            return (E)this.myElem[var1];
         }
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("Index: ");
      var3.append(var1);
      var3.append(", Size: ");
      var3.append(this.mySize);
      throw new IndexOutOfBoundsException(var3.toString());
   }

   @Override
   public Iterator<E> iterator() {
      int var1 = this.mySize;
      if (var1 == 0) {
         SmartList.EmptyIterator var3 = SmartList.EmptyIterator.getInstance();
         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         return var3;
      } else if (var1 == 1) {
         return new SmartList.SingletonIterator(this);
      } else {
         Iterator var2 = super.iterator();
         if (var2 == null) {
            $$$reportNull$$$0(3);
         }

         return var2;
      }
   }

   @Override
   public E remove(int var1) {
      if (var1 >= 0) {
         int var2 = this.mySize;
         if (var1 < var2) {
            Object var6;
            if (var2 == 1) {
               var6 = this.myElem;
               this.myElem = null;
            } else {
               Object[] var4 = (Object[])this.myElem;
               var6 = var4[var1];
               if (var2 == 2) {
                  this.myElem = var4[1 - var1];
               } else {
                  var2 = var2 - var1 - 1;
                  if (var2 > 0) {
                     System.arraycopy(var4, var1 + 1, var4, var1, var2);
                  }

                  var4[this.mySize - 1] = null;
               }
            }

            this.mySize--;
            this.modCount++;
            return (E)var6;
         }
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("Index: ");
      var3.append(var1);
      var3.append(", Size: ");
      var3.append(this.mySize);
      throw new IndexOutOfBoundsException(var3.toString());
   }

   @Override
   public E set(int var1, E var2) {
      if (var1 >= 0) {
         int var3 = this.mySize;
         if (var1 < var3) {
            if (var3 == 1) {
               Object var4 = this.myElem;
               this.myElem = var2;
               var2 = var4;
            } else {
               Object[] var5 = (Object[])this.myElem;
               Object var8 = var5[var1];
               var5[var1] = var2;
               var2 = var8;
            }

            return (E)var2;
         }
      }

      var2 = new StringBuilder();
      var2.append("Index: ");
      var2.append(var1);
      var2.append(", Size: ");
      var2.append(this.mySize);
      throw new IndexOutOfBoundsException(var2.toString());
   }

   @Override
   public int size() {
      return this.mySize;
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      int var2 = var1.length;
      int var3 = this.mySize;
      if (var3 == 1) {
         if (var2 == 0) {
            var1 = (Object[])Array.newInstance(var1.getClass().getComponentType(), 1);
            var1[0] = this.myElem;
            if (var1 == null) {
               $$$reportNull$$$0(5);
            }

            return (T[])var1;
         }

         var1[0] = this.myElem;
      } else {
         if (var2 < var3) {
            var1 = Arrays.copyOf((Object[])this.myElem, var3, (Class<? extends Object[]>)var1.getClass());
            if (var1 == null) {
               $$$reportNull$$$0(6);
            }

            return (T[])var1;
         }

         if (var3 != 0) {
            System.arraycopy(this.myElem, 0, var1, 0, var3);
         }
      }

      var3 = this.mySize;
      if (var2 > var3) {
         var1[var3] = null;
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return (T[])var1;
   }

   private static class EmptyIterator<T> implements Iterator<T> {
      private static final SmartList.EmptyIterator INSTANCE = new SmartList.EmptyIterator();

      public static <T> SmartList.EmptyIterator<T> getInstance() {
         return INSTANCE;
      }

      @Override
      public boolean hasNext() {
         return false;
      }

      @Override
      public T next() {
         throw new NoSuchElementException();
      }

      @Override
      public void remove() {
         throw new IllegalStateException();
      }
   }

   private class SingletonIterator extends SmartList.SingletonIteratorBase<E> {
      private final int myInitialModCount;
      final SmartList this$0;

      public SingletonIterator(SmartList var1) {
         this.this$0 = var1;
         this.myInitialModCount = var1.modCount;
      }

      @Override
      protected void checkCoModification() {
         if (this.this$0.modCount != this.myInitialModCount) {
            StringBuilder var1 = new StringBuilder();
            var1.append("ModCount: ");
            var1.append(this.this$0.modCount);
            var1.append("; expected: ");
            var1.append(this.myInitialModCount);
            throw new ConcurrentModificationException(var1.toString());
         }
      }

      @Override
      protected E getElement() {
         return (E)this.this$0.myElem;
      }

      @Override
      public void remove() {
         this.checkCoModification();
         this.this$0.clear();
      }
   }

   private abstract static class SingletonIteratorBase<T> implements Iterator<T> {
      private boolean myVisited;

      private SingletonIteratorBase() {
      }

      protected abstract void checkCoModification();

      protected abstract T getElement();

      @Override
      public final boolean hasNext() {
         return this.myVisited ^ true;
      }

      @Override
      public final T next() {
         if (!this.myVisited) {
            this.myVisited = true;
            this.checkCoModification();
            return this.getElement();
         } else {
            throw new NoSuchElementException();
         }
      }
   }
}

package io.objectbox.query;

import io.objectbox.Box;
import io.objectbox.exception.DbException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import javax.annotation.Nullable;

public class LazyList<E> implements List<E> {
   private final Box<E> box;
   private final List<E> entities;
   private volatile int loadedCount;
   private final long[] objectIds;
   final int size;

   LazyList(Box<E> var1, long[] var2, boolean var3) {
      if (var1 != null && var2 != null) {
         this.box = var1;
         this.objectIds = var2;
         int var4 = var2.length;
         this.size = var4;
         if (var3) {
            this.entities = new ArrayList<>(var4);

            for (int var5 = 0; var5 < this.size; var5++) {
               this.entities.add(null);
            }
         } else {
            this.entities = null;
         }
      } else {
         throw new NullPointerException("Illegal null parameters passed");
      }
   }

   @Override
   public void add(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean add(E var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(int var1, Collection<? extends E> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(Collection<? extends E> var1) {
      throw new UnsupportedOperationException();
   }

   protected void checkCached() {
      if (this.entities == null) {
         throw new DbException("This operation only works with cached lazy lists");
      }
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean contains(Object var1) {
      this.loadRemaining();
      return this.entities.contains(var1);
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      this.loadRemaining();
      return this.entities.containsAll(var1);
   }

   @Nullable
   @Override
   public E get(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: iload 1
      // 01: iflt 82
      // 04: iload 1
      // 05: aload 0
      // 06: getfield io/objectbox/query/LazyList.size I
      // 09: if_icmpgt 82
      // 0c: aload 0
      // 0d: getfield io/objectbox/query/LazyList.entities Ljava/util/List;
      // 10: astore 2
      // 11: aload 2
      // 12: ifnull 69
      // 15: aload 2
      // 16: iload 1
      // 17: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1c: astore 3
      // 1d: aload 3
      // 1e: astore 2
      // 1f: aload 3
      // 20: ifnonnull 67
      // 23: aload 0
      // 24: getfield io/objectbox/query/LazyList.box Lio/objectbox/Box;
      // 27: aload 0
      // 28: getfield io/objectbox/query/LazyList.objectIds [J
      // 2b: iload 1
      // 2c: laload
      // 2d: invokevirtual io/objectbox/Box.get (J)Ljava/lang/Object;
      // 30: astore 2
      // 31: aload 0
      // 32: monitorenter
      // 33: aload 0
      // 34: getfield io/objectbox/query/LazyList.entities Ljava/util/List;
      // 37: iload 1
      // 38: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 3d: astore 3
      // 3e: aload 3
      // 3f: ifnonnull 5b
      // 42: aload 0
      // 43: getfield io/objectbox/query/LazyList.entities Ljava/util/List;
      // 46: iload 1
      // 47: aload 2
      // 48: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
      // 4d: pop
      // 4e: aload 0
      // 4f: aload 0
      // 50: getfield io/objectbox/query/LazyList.loadedCount I
      // 53: bipush 1
      // 54: iadd
      // 55: putfield io/objectbox/query/LazyList.loadedCount I
      // 58: goto 5d
      // 5b: aload 3
      // 5c: astore 2
      // 5d: aload 0
      // 5e: monitorexit
      // 5f: goto 67
      // 62: astore 2
      // 63: aload 0
      // 64: monitorexit
      // 65: aload 2
      // 66: athrow
      // 67: aload 2
      // 68: areturn
      // 69: aload 0
      // 6a: monitorenter
      // 6b: aload 0
      // 6c: getfield io/objectbox/query/LazyList.box Lio/objectbox/Box;
      // 6f: aload 0
      // 70: getfield io/objectbox/query/LazyList.objectIds [J
      // 73: iload 1
      // 74: laload
      // 75: invokevirtual io/objectbox/Box.get (J)Ljava/lang/Object;
      // 78: astore 2
      // 79: aload 0
      // 7a: monitorexit
      // 7b: aload 2
      // 7c: areturn
      // 7d: astore 2
      // 7e: aload 0
      // 7f: monitorexit
      // 80: aload 2
      // 81: athrow
      // 82: new java/lang/StringBuilder
      // 85: dup
      // 86: invokespecial java/lang/StringBuilder.<init> ()V
      // 89: astore 2
      // 8a: aload 2
      // 8b: ldc "Illegal cursor location "
      // 8d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 90: pop
      // 91: aload 2
      // 92: iload 1
      // 93: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 96: pop
      // 97: new java/lang/IndexOutOfBoundsException
      // 9a: dup
      // 9b: aload 2
      // 9c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 9f: invokespecial java/lang/IndexOutOfBoundsException.<init> (Ljava/lang/String;)V
      // a2: athrow
   }

   public int getLoadedCount() {
      return this.loadedCount;
   }

   @Override
   public int indexOf(Object var1) {
      this.loadRemaining();
      return this.entities.indexOf(var1);
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isLoadedCompletely() {
      boolean var1;
      if (this.loadedCount == this.size) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<E> iterator() {
      return new LazyList.LazyIterator(this, 0);
   }

   @Override
   public int lastIndexOf(Object var1) {
      this.loadRemaining();
      return this.entities.lastIndexOf(var1);
   }

   @Override
   public ListIterator<E> listIterator() {
      return new LazyList.LazyIterator(this, 0);
   }

   @Override
   public ListIterator<E> listIterator(int var1) {
      return new LazyList.LazyIterator(this, var1);
   }

   public void loadRemaining() {
      if (this.loadedCount != this.size) {
         this.checkCached();
         this.box.getStore().runInReadTx(new LazyList$$ExternalSyntheticLambda0(this));
      }
   }

   public E peek(int var1) {
      List var2 = this.entities;
      return (E)(var2 != null ? var2.get(var1) : null);
   }

   @Override
   public E remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public E set(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public List<E> subList(int var1, int var2) {
      this.checkCached();

      for (int var3 = var1; var3 < var2; var3++) {
         this.get(var3);
      }

      return this.entities.subList(var1, var2);
   }

   @Override
   public Object[] toArray() {
      this.loadRemaining();
      return this.entities.toArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      this.loadRemaining();
      return (T[])this.entities.toArray(var1);
   }

   protected class LazyIterator implements ListIterator<E> {
      private int index;
      final LazyList this$0;

      public LazyIterator(LazyList var1, int var2) {
         this.this$0 = var1;
         this.index = var2;
      }

      @Override
      public void add(E var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.index < this.this$0.size) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasPrevious() {
         boolean var1;
         if (this.index > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public E next() {
         if (this.index < this.this$0.size) {
            Object var1 = this.this$0.get(this.index);
            this.index++;
            return (E)var1;
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public int nextIndex() {
         return this.index;
      }

      @Override
      public E previous() {
         int var1 = this.index;
         if (var1 > 0) {
            this.index = --var1;
            return (E)this.this$0.get(var1);
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public int previousIndex() {
         return this.index - 1;
      }

      @Override
      public void remove() {
         throw new UnsupportedOperationException();
      }

      @Override
      public void set(E var1) {
         throw new UnsupportedOperationException();
      }
   }
}

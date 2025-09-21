package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class CompactHashSet<E> extends AbstractSet<E> implements Serializable {
   static final double HASH_FLOODING_FPP = 0.001;
   private static final int MAX_HASH_BUCKET_LENGTH = 9;
   @CheckForNull
   transient Object[] elements;
   @CheckForNull
   private transient int[] entries;
   private transient int metadata;
   private transient int size;
   @CheckForNull
   private transient Object table;

   CompactHashSet() {
      this.init(3);
   }

   CompactHashSet(int var1) {
      this.init(var1);
   }

   public static <E> CompactHashSet<E> create() {
      return new CompactHashSet<>();
   }

   public static <E> CompactHashSet<E> create(Collection<? extends E> var0) {
      CompactHashSet var1 = createWithExpectedSize(var0.size());
      var1.addAll(var0);
      return var1;
   }

   @SafeVarargs
   public static <E> CompactHashSet<E> create(E... var0) {
      CompactHashSet var1 = createWithExpectedSize(var0.length);
      Collections.addAll(var1, (E[])var0);
      return var1;
   }

   private Set<E> createHashFloodingResistantDelegate(int var1) {
      return new LinkedHashSet<>(var1, 1.0F);
   }

   public static <E> CompactHashSet<E> createWithExpectedSize(int var0) {
      return new CompactHashSet<>(var0);
   }

   private E element(int var1) {
      return (E)this.requireElements()[var1];
   }

   private int entry(int var1) {
      return this.requireEntries()[var1];
   }

   private int hashTableMask() {
      return (1 << (this.metadata & 31)) - 1;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var3 = var1.readInt();
      if (var3 < 0) {
         StringBuilder var4 = new StringBuilder(25);
         var4.append("Invalid size: ");
         var4.append(var3);
         throw new InvalidObjectException(var4.toString());
      } else {
         this.init(var3);

         for (int var2 = 0; var2 < var3; var2++) {
            this.add((E)var1.readObject());
         }
      }
   }

   private Object[] requireElements() {
      Object[] var1 = this.elements;
      Objects.requireNonNull(var1);
      return var1;
   }

   private int[] requireEntries() {
      int[] var1 = this.entries;
      Objects.requireNonNull(var1);
      return var1;
   }

   private Object requireTable() {
      Object var1 = this.table;
      Objects.requireNonNull(var1);
      return var1;
   }

   private void resizeMeMaybe(int var1) {
      int var2 = this.requireEntries().length;
      if (var1 > var2) {
         var1 = Math.min(1073741823, Math.max(1, var2 >>> 1) + var2 | 1);
         if (var1 != var2) {
            this.resizeEntries(var1);
         }
      }
   }

   private int resizeTable(int var1, int var2, int var3, int var4) {
      Object var12 = CompactHashing.createTable(var2);
      int var5 = var2 - 1;
      if (var4 != 0) {
         CompactHashing.tableSet(var12, var3 & var5, var4 + 1);
      }

      Object var11 = this.requireTable();
      int[] var10 = this.requireEntries();

      for (int var13 = 0; var13 <= var1; var13++) {
         var3 = CompactHashing.tableGet(var11, var13);

         while (var3 != 0) {
            var4 = var3 - 1;
            int var8 = var10[var4];
            int var7 = CompactHashing.getHashPrefix(var8, var1) | var13;
            int var6 = var7 & var5;
            int var9 = CompactHashing.tableGet(var12, var6);
            CompactHashing.tableSet(var12, var6, var3);
            var10[var4] = CompactHashing.maskCombine(var7, var9, var5);
            var3 = CompactHashing.getNext(var8, var1);
         }
      }

      this.table = var12;
      this.setHashTableMask(var5);
      return var5;
   }

   private void setElement(int var1, E var2) {
      this.requireElements()[var1] = var2;
   }

   private void setEntry(int var1, int var2) {
      this.requireEntries()[var1] = var2;
   }

   private void setHashTableMask(int var1) {
      var1 = Integer.numberOfLeadingZeros(var1);
      this.metadata = CompactHashing.maskCombine(this.metadata, 32 - var1, 31);
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.size());
      Iterator var2 = this.iterator();

      while (var2.hasNext()) {
         var1.writeObject(var2.next());
      }
   }

   @Override
   public boolean add(@ParametricNullness E var1) {
      if (this.needsAllocArrays()) {
         this.allocArrays();
      }

      Set var11 = this.delegateOrNull();
      if (var11 != null) {
         return var11.add(var1);
      } else {
         int[] var12 = this.requireEntries();
         Object[] var15 = this.requireElements();
         int var6 = this.size;
         int var7 = var6 + 1;
         int var5 = Hashing.smearedHash(var1);
         int var4 = this.hashTableMask();
         int var2 = var5 & var4;
         int var3 = CompactHashing.tableGet(this.requireTable(), var2);
         if (var3 == 0) {
            if (var7 > var4) {
               var2 = this.resizeTable(var4, CompactHashing.newCapacity(var4), var5, var6);
            } else {
               CompactHashing.tableSet(this.requireTable(), var2, var7);
               var2 = var4;
            }
         } else {
            int var8 = CompactHashing.getHashPrefix(var5, var4);
            var2 = 0;

            int var9;
            int var10;
            do {
               var9 = var3 - 1;
               var10 = var12[var9];
               if (CompactHashing.getHashPrefix(var10, var4) == var8 && com.google.common.base.Objects.equal(var1, var15[var9])) {
                  return false;
               }

               var3 = CompactHashing.getNext(var10, var4);
               var2++;
            } while (var3 != 0);

            if (var2 >= 9) {
               return this.convertToHashFloodingResistantImplementation().add((E)var1);
            }

            if (var7 > var4) {
               var2 = this.resizeTable(var4, CompactHashing.newCapacity(var4), var5, var6);
            } else {
               var12[var9] = CompactHashing.maskCombine(var10, var7, var4);
               var2 = var4;
            }
         }

         this.resizeMeMaybe(var7);
         this.insertEntry(var6, (E)var1, var5, var2);
         this.size = var7;
         this.incrementModCount();
         return true;
      }
   }

   int adjustAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   int allocArrays() {
      Preconditions.checkState(this.needsAllocArrays(), "Arrays already allocated");
      int var1 = this.metadata;
      int var2 = CompactHashing.tableSize(var1);
      this.table = CompactHashing.createTable(var2);
      this.setHashTableMask(var2 - 1);
      this.entries = new int[var1];
      this.elements = new Object[var1];
      return var1;
   }

   @Override
   public void clear() {
      if (!this.needsAllocArrays()) {
         this.incrementModCount();
         Set var1 = this.delegateOrNull();
         if (var1 != null) {
            this.metadata = Ints.constrainToRange(this.size(), 3, 1073741823);
            var1.clear();
            this.table = null;
            this.size = 0;
         } else {
            Arrays.fill(this.requireElements(), 0, this.size, null);
            CompactHashing.tableClear(this.requireTable());
            Arrays.fill(this.requireEntries(), 0, this.size, 0);
            this.size = 0;
         }
      }
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      if (this.needsAllocArrays()) {
         return false;
      } else {
         Set var6 = this.delegateOrNull();
         if (var6 != null) {
            return var6.contains(var1);
         } else {
            int var3 = Hashing.smearedHash(var1);
            int var4 = this.hashTableMask();
            int var2 = CompactHashing.tableGet(this.requireTable(), var3 & var4);
            if (var2 == 0) {
               return false;
            } else {
               int var5 = CompactHashing.getHashPrefix(var3, var4);

               do {
                  var3 = var2 - 1;
                  var2 = this.entry(var3);
                  if (CompactHashing.getHashPrefix(var2, var4) == var5 && com.google.common.base.Objects.equal(var1, this.element(var3))) {
                     return true;
                  }

                  var3 = CompactHashing.getNext(var2, var4);
                  var2 = var3;
               } while (var3 != 0);

               return false;
            }
         }
      }
   }

   Set<E> convertToHashFloodingResistantImplementation() {
      Set var2 = this.createHashFloodingResistantDelegate(this.hashTableMask() + 1);

      for (int var1 = this.firstEntryIndex(); var1 >= 0; var1 = this.getSuccessor(var1)) {
         var2.add(this.element(var1));
      }

      this.table = var2;
      this.entries = null;
      this.elements = null;
      this.incrementModCount();
      return var2;
   }

   @CheckForNull
   Set<E> delegateOrNull() {
      Object var1 = this.table;
      return var1 instanceof Set ? (Set)var1 : null;
   }

   int firstEntryIndex() {
      byte var1;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   int getSuccessor(int var1) {
      if (++var1 >= this.size) {
         var1 = -1;
      }

      return var1;
   }

   void incrementModCount() {
      this.metadata += 32;
   }

   void init(int var1) {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Expected size must be >= 0");
      this.metadata = Ints.constrainToRange(var1, 1, 1073741823);
   }

   void insertEntry(int var1, @ParametricNullness E var2, int var3, int var4) {
      this.setEntry(var1, CompactHashing.maskCombine(var3, 0, var4));
      this.setElement(var1, (E)var2);
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isUsingHashFloodingResistance() {
      boolean var1;
      if (this.delegateOrNull() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<E> iterator() {
      Set var1 = this.delegateOrNull();
      return var1 != null ? var1.iterator() : new Iterator<E>(this) {
         int currentIndex;
         int expectedMetadata;
         int indexToRemove;
         final CompactHashSet this$0;

         {
            this.this$0 = var1;
            this.expectedMetadata = var1.metadata;
            this.currentIndex = var1.firstEntryIndex();
            this.indexToRemove = -1;
         }

         private void checkForConcurrentModification() {
            if (this.this$0.metadata != this.expectedMetadata) {
               throw new ConcurrentModificationException();
            }
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.currentIndex >= 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         void incrementExpectedModCount() {
            this.expectedMetadata += 32;
         }

         @ParametricNullness
         @Override
         public E next() {
            this.checkForConcurrentModification();
            if (this.hasNext()) {
               int var1 = this.currentIndex;
               this.indexToRemove = var1;
               Object var2 = this.this$0.element(var1);
               this.currentIndex = this.this$0.getSuccessor(this.currentIndex);
               return (E)var2;
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            this.checkForConcurrentModification();
            boolean var1;
            if (this.indexToRemove >= 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            CollectPreconditions.checkRemove(var1);
            this.incrementExpectedModCount();
            CompactHashSet var2 = this.this$0;
            var2.remove(var2.element(this.indexToRemove));
            this.currentIndex = this.this$0.adjustAfterRemove(this.currentIndex, this.indexToRemove);
            this.indexToRemove = -1;
         }
      };
   }

   void moveLastEntry(int var1, int var2) {
      Object var7 = this.requireTable();
      int[] var10 = this.requireEntries();
      Object[] var8 = this.requireElements();
      int var3 = this.size() - 1;
      if (var1 < var3) {
         Object var9 = var8[var3];
         var8[var1] = var9;
         var8[var3] = null;
         var10[var1] = var10[var3];
         var10[var3] = 0;
         int var6 = Hashing.smearedHash(var9) & var2;
         int var4 = CompactHashing.tableGet(var7, var6);
         int var5 = var3 + 1;
         var3 = var4;
         if (var4 == var5) {
            CompactHashing.tableSet(var7, var6, var1 + 1);
         } else {
            do {
               var4 = var3 - 1;
               var6 = var10[var4];
               var3 = CompactHashing.getNext(var6, var2);
            } while (var3 != var5);

            var10[var4] = CompactHashing.maskCombine(var6, var1 + 1, var2);
         }
      } else {
         var8[var1] = null;
         var10[var1] = 0;
      }
   }

   boolean needsAllocArrays() {
      boolean var1;
      if (this.table == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      if (this.needsAllocArrays()) {
         return false;
      } else {
         Set var4 = this.delegateOrNull();
         if (var4 != null) {
            return var4.remove(var1);
         } else {
            int var3 = this.hashTableMask();
            int var2 = CompactHashing.remove(var1, null, var3, this.requireTable(), this.requireEntries(), this.requireElements(), null);
            if (var2 == -1) {
               return false;
            } else {
               this.moveLastEntry(var2, var3);
               this.size--;
               this.incrementModCount();
               return true;
            }
         }
      }
   }

   void resizeEntries(int var1) {
      this.entries = Arrays.copyOf(this.requireEntries(), var1);
      this.elements = Arrays.copyOf(this.requireElements(), var1);
   }

   @Override
   public int size() {
      Set var2 = this.delegateOrNull();
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = this.size;
      }

      return var1;
   }

   @Override
   public Object[] toArray() {
      if (this.needsAllocArrays()) {
         return new Object[0];
      } else {
         Set var1 = this.delegateOrNull();
         Object[] var2;
         if (var1 != null) {
            var2 = var1.toArray();
         } else {
            var2 = Arrays.copyOf(this.requireElements(), this.size);
         }

         return var2;
      }
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      if (this.needsAllocArrays()) {
         if (var1.length > 0) {
            var1[0] = null;
         }

         return (T[])var1;
      } else {
         Set var2 = this.delegateOrNull();
         if (var2 != null) {
            var1 = var2.toArray(var1);
         } else {
            var1 = ObjectArrays.toArrayImpl(this.requireElements(), 0, this.size, var1);
         }

         return (T[])var1;
      }
   }

   public void trimToSize() {
      if (!this.needsAllocArrays()) {
         Set var4 = this.delegateOrNull();
         if (var4 != null) {
            Set var3 = this.createHashFloodingResistantDelegate(this.size());
            var3.addAll(var4);
            this.table = var3;
         } else {
            int var1 = this.size;
            if (var1 < this.requireEntries().length) {
               this.resizeEntries(var1);
            }

            var1 = CompactHashing.tableSize(var1);
            int var2 = this.hashTableMask();
            if (var1 < var2) {
               this.resizeTable(var2, var1, 0, 0);
            }
         }
      }
   }
}

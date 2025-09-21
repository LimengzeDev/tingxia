package androidx.collection;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class ArraySet<E> implements Collection<E>, Set<E> {
   private static final int BASE_SIZE = 4;
   private static final int CACHE_SIZE = 10;
   private static final boolean DEBUG = false;
   private static final int[] INT = new int[0];
   private static final Object[] OBJECT = new Object[0];
   private static final String TAG = "ArraySet";
   private static Object[] sBaseCache;
   private static int sBaseCacheSize;
   private static Object[] sTwiceBaseCache;
   private static int sTwiceBaseCacheSize;
   Object[] mArray;
   private MapCollections<E, E> mCollections;
   private int[] mHashes;
   int mSize;

   public ArraySet() {
      this(0);
   }

   public ArraySet(int var1) {
      if (var1 == 0) {
         this.mHashes = INT;
         this.mArray = OBJECT;
      } else {
         this.allocArrays(var1);
      }

      this.mSize = 0;
   }

   public ArraySet(ArraySet<E> var1) {
      this();
      if (var1 != null) {
         this.addAll(var1);
      }
   }

   public ArraySet(Collection<E> var1) {
      this();
      if (var1 != null) {
         this.addAll(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void allocArrays(int var1) {
      Class<ArraySet> var2 = ArraySet.class;
      label625:
      if (var1 == 8) {
         synchronized (var2){} // $VF: monitorenter 

         Throwable var117;
         label612: {
            Object[] var115;
            try {
               var115 = sTwiceBaseCache;
            } catch (Throwable var111) {
               var117 = var111;
               boolean var122 = false;
               break label612;
            }

            label609:
            if (var115 != null) {
               try {
                  this.mArray = var115;
                  sTwiceBaseCache = (Object[])var115[0];
                  this.mHashes = (int[])var115[1];
               } catch (Throwable var107) {
                  var117 = var107;
                  boolean var123 = false;
                  break label609;
               }

               var115[1] = null;
               var115[0] = null;

               label593:
               try {
                  sTwiceBaseCacheSize--;
                  // $VF: monitorexit
                  return;
               } catch (Throwable var106) {
                  var117 = var106;
                  boolean var124 = false;
                  break label593;
               }
            } else {
               label608:
               try {
                  // $VF: monitorexit
                  break label625;
               } catch (Throwable var110) {
                  var117 = var110;
                  boolean var125 = false;
                  break label608;
               }
            }
         }

         while (true) {
            Throwable var116 = var117;

            try {
               // $VF: monitorexit
               throw var116;
            } catch (Throwable var105) {
               var117 = var105;
               boolean var126 = false;
               continue;
            }
         }
      } else {
         label605:
         if (var1 == 4) {
            synchronized (var2){} // $VF: monitorenter 

            Throwable var10000;
            label621: {
               Object[] var3;
               try {
                  var3 = sBaseCache;
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var10001 = false;
                  break label621;
               }

               label618:
               if (var3 != null) {
                  try {
                     this.mArray = var3;
                     sBaseCache = (Object[])var3[0];
                     this.mHashes = (int[])var3[1];
                  } catch (Throwable var109) {
                     var10000 = var109;
                     boolean var118 = false;
                     break label618;
                  }

                  var3[1] = null;
                  var3[0] = null;

                  label599:
                  try {
                     sBaseCacheSize--;
                     // $VF: monitorexit
                     return;
                  } catch (Throwable var108) {
                     var10000 = var108;
                     boolean var119 = false;
                     break label599;
                  }
               } else {
                  label617:
                  try {
                     // $VF: monitorexit
                     break label605;
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var120 = false;
                     break label617;
                  }
               }
            }

            while (true) {
               Throwable var114 = var10000;

               try {
                  // $VF: monitorexit
                  throw var114;
               } catch (Throwable var104) {
                  var10000 = var104;
                  boolean var121 = false;
                  continue;
               }
            }
         }
      }

      this.mHashes = new int[var1];
      this.mArray = new Object[var1];
   }

   private static void freeArrays(int[] param0, Object[] param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc androidx/collection/ArraySet
      // 02: astore 3
      // 03: aload 0
      // 04: arraylength
      // 05: bipush 8
      // 07: if_icmpne 46
      // 0a: aload 3
      // 0b: monitorenter
      // 0c: getstatic androidx/collection/ArraySet.sTwiceBaseCacheSize I
      // 0f: bipush 10
      // 11: if_icmpge 3c
      // 14: aload 1
      // 15: bipush 0
      // 16: getstatic androidx/collection/ArraySet.sTwiceBaseCache [Ljava/lang/Object;
      // 19: aastore
      // 1a: aload 1
      // 1b: bipush 1
      // 1c: aload 0
      // 1d: aastore
      // 1e: iinc 2 -1
      // 21: iload 2
      // 22: bipush 2
      // 23: if_icmplt 30
      // 26: aload 1
      // 27: iload 2
      // 28: aconst_null
      // 29: aastore
      // 2a: iinc 2 -1
      // 2d: goto 21
      // 30: aload 1
      // 31: putstatic androidx/collection/ArraySet.sTwiceBaseCache [Ljava/lang/Object;
      // 34: getstatic androidx/collection/ArraySet.sTwiceBaseCacheSize I
      // 37: bipush 1
      // 38: iadd
      // 39: putstatic androidx/collection/ArraySet.sTwiceBaseCacheSize I
      // 3c: aload 3
      // 3d: monitorexit
      // 3e: goto 88
      // 41: astore 0
      // 42: aload 3
      // 43: monitorexit
      // 44: aload 0
      // 45: athrow
      // 46: aload 0
      // 47: arraylength
      // 48: bipush 4
      // 49: if_icmpne 88
      // 4c: aload 3
      // 4d: monitorenter
      // 4e: getstatic androidx/collection/ArraySet.sBaseCacheSize I
      // 51: bipush 10
      // 53: if_icmpge 7e
      // 56: aload 1
      // 57: bipush 0
      // 58: getstatic androidx/collection/ArraySet.sBaseCache [Ljava/lang/Object;
      // 5b: aastore
      // 5c: aload 1
      // 5d: bipush 1
      // 5e: aload 0
      // 5f: aastore
      // 60: iinc 2 -1
      // 63: iload 2
      // 64: bipush 2
      // 65: if_icmplt 72
      // 68: aload 1
      // 69: iload 2
      // 6a: aconst_null
      // 6b: aastore
      // 6c: iinc 2 -1
      // 6f: goto 63
      // 72: aload 1
      // 73: putstatic androidx/collection/ArraySet.sBaseCache [Ljava/lang/Object;
      // 76: getstatic androidx/collection/ArraySet.sBaseCacheSize I
      // 79: bipush 1
      // 7a: iadd
      // 7b: putstatic androidx/collection/ArraySet.sBaseCacheSize I
      // 7e: aload 3
      // 7f: monitorexit
      // 80: goto 88
      // 83: astore 0
      // 84: aload 3
      // 85: monitorexit
      // 86: aload 0
      // 87: athrow
      // 88: return
   }

   private MapCollections<E, E> getCollection() {
      if (this.mCollections == null) {
         this.mCollections = new MapCollections<E, E>(this) {
            final ArraySet this$0;

            {
               this.this$0 = var1;
            }

            @Override
            protected void colClear() {
               this.this$0.clear();
            }

            @Override
            protected Object colGetEntry(int var1, int var2) {
               return this.this$0.mArray[var1];
            }

            @Override
            protected Map<E, E> colGetMap() {
               throw new UnsupportedOperationException("not a map");
            }

            @Override
            protected int colGetSize() {
               return this.this$0.mSize;
            }

            @Override
            protected int colIndexOfKey(Object var1) {
               return this.this$0.indexOf(var1);
            }

            @Override
            protected int colIndexOfValue(Object var1) {
               return this.this$0.indexOf(var1);
            }

            @Override
            protected void colPut(E var1, E var2) {
               this.this$0.add(var1);
            }

            @Override
            protected void colRemoveAt(int var1) {
               this.this$0.removeAt(var1);
            }

            @Override
            protected E colSetValue(int var1, E var2) {
               throw new UnsupportedOperationException("not a map");
            }
         };
      }

      return this.mCollections;
   }

   private int indexOf(Object var1, int var2) {
      int var5 = this.mSize;
      if (var5 == 0) {
         return -1;
      } else {
         int var4 = ContainerHelpers.binarySearch(this.mHashes, var5, var2);
         if (var4 < 0) {
            return var4;
         } else if (var1.equals(this.mArray[var4])) {
            return var4;
         } else {
            int var3;
            for (var3 = var4 + 1; var3 < var5 && this.mHashes[var3] == var2; var3++) {
               if (var1.equals(this.mArray[var3])) {
                  return var3;
               }
            }

            var4--;

            while (var4 >= 0 && this.mHashes[var4] == var2) {
               if (var1.equals(this.mArray[var4])) {
                  return var4;
               }

               var4--;
            }

            return ~var3;
         }
      }
   }

   private int indexOfNull() {
      int var2 = this.mSize;
      if (var2 == 0) {
         return -1;
      } else {
         int var3 = ContainerHelpers.binarySearch(this.mHashes, var2, 0);
         if (var3 < 0) {
            return var3;
         } else if (this.mArray[var3] == null) {
            return var3;
         } else {
            int var1;
            for (var1 = var3 + 1; var1 < var2 && this.mHashes[var1] == 0; var1++) {
               if (this.mArray[var1] == null) {
                  return var1;
               }
            }

            for (int var4 = var3 - 1; var4 >= 0 && this.mHashes[var4] == 0; var4--) {
               if (this.mArray[var4] == null) {
                  return var4;
               }
            }

            return ~var1;
         }
      }
   }

   @Override
   public boolean add(E var1) {
      int var2;
      int var3;
      if (var1 == null) {
         var2 = this.indexOfNull();
         var3 = 0;
      } else {
         var3 = var1.hashCode();
         var2 = this.indexOf(var1, var3);
      }

      if (var2 >= 0) {
         return false;
      } else {
         int var4 = ~var2;
         int var5 = this.mSize;
         int[] var8 = this.mHashes;
         if (var5 >= var8.length) {
            var2 = 4;
            if (var5 >= 8) {
               var2 = (var5 >> 1) + var5;
            } else if (var5 >= 4) {
               var2 = 8;
            }

            Object[] var7 = this.mArray;
            this.allocArrays(var2);
            int[] var6 = this.mHashes;
            if (var6.length > 0) {
               System.arraycopy(var8, 0, var6, 0, var8.length);
               System.arraycopy(var7, 0, this.mArray, 0, var7.length);
            }

            freeArrays(var8, var7, this.mSize);
         }

         var2 = this.mSize;
         if (var4 < var2) {
            int[] var12 = this.mHashes;
            var5 = var4 + 1;
            System.arraycopy(var12, var4, var12, var5, var2 - var4);
            Object[] var13 = this.mArray;
            System.arraycopy(var13, var4, var13, var5, this.mSize - var4);
         }

         this.mHashes[var4] = var3;
         this.mArray[var4] = var1;
         this.mSize++;
         return true;
      }
   }

   public void addAll(ArraySet<? extends E> var1) {
      int var3 = var1.mSize;
      this.ensureCapacity(this.mSize + var3);
      int var4 = this.mSize;
      int var2 = 0;
      if (var4 == 0) {
         if (var3 > 0) {
            System.arraycopy(var1.mHashes, 0, this.mHashes, 0, var3);
            System.arraycopy(var1.mArray, 0, this.mArray, 0, var3);
            this.mSize = var3;
         }
      } else {
         while (var2 < var3) {
            this.add((E)var1.valueAt(var2));
            var2++;
         }
      }
   }

   @Override
   public boolean addAll(Collection<? extends E> var1) {
      this.ensureCapacity(this.mSize + var1.size());
      Iterator var3 = var1.iterator();
      boolean var2 = false;

      while (var3.hasNext()) {
         var2 |= this.add((E)var3.next());
      }

      return var2;
   }

   @Override
   public void clear() {
      int var1 = this.mSize;
      if (var1 != 0) {
         freeArrays(this.mHashes, this.mArray, var1);
         this.mHashes = INT;
         this.mArray = OBJECT;
         this.mSize = 0;
      }
   }

   @Override
   public boolean contains(Object var1) {
      boolean var2;
      if (this.indexOf(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!this.contains(var2.next())) {
            return false;
         }
      }

      return true;
   }

   public void ensureCapacity(int var1) {
      int[] var2 = this.mHashes;
      if (var2.length < var1) {
         Object[] var3 = this.mArray;
         this.allocArrays(var1);
         var1 = this.mSize;
         if (var1 > 0) {
            System.arraycopy(var2, 0, this.mHashes, 0, var1);
            System.arraycopy(var3, 0, this.mArray, 0, this.mSize);
         }

         freeArrays(var2, var3, this.mSize);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         if (var1 instanceof Set) {
            var1 = var1;
            if (this.size() != var1.size()) {
               return false;
            }

            int var2 = 0;

            while (true) {
               boolean var3;
               try {
                  if (var2 >= this.mSize) {
                     return true;
                  }

                  var3 = var1.contains(this.valueAt(var2));
               } catch (ClassCastException | NullPointerException var4) {
                  break;
               }

               if (!var3) {
                  return false;
               }

               var2++;
            }
         }

         return false;
      }
   }

   @Override
   public int hashCode() {
      int[] var4 = this.mHashes;
      int var3 = this.mSize;
      int var1 = 0;

      int var2;
      for (var2 = 0; var1 < var3; var1++) {
         var2 += var4[var1];
      }

      return var2;
   }

   public int indexOf(Object var1) {
      int var2;
      if (var1 == null) {
         var2 = this.indexOfNull();
      } else {
         var2 = this.indexOf(var1, var1.hashCode());
      }

      return var2;
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.mSize <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<E> iterator() {
      return this.getCollection().getKeySet().iterator();
   }

   @Override
   public boolean remove(Object var1) {
      int var2 = this.indexOf(var1);
      if (var2 >= 0) {
         this.removeAt(var2);
         return true;
      } else {
         return false;
      }
   }

   public boolean removeAll(ArraySet<? extends E> var1) {
      int var3 = var1.mSize;
      int var4 = this.mSize;
      boolean var5 = false;

      for (int var2 = 0; var2 < var3; var2++) {
         this.remove(var1.valueAt(var2));
      }

      if (var4 != this.mSize) {
         var5 = true;
      }

      return var5;
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      Iterator var3 = var1.iterator();
      boolean var2 = false;

      while (var3.hasNext()) {
         var2 |= this.remove(var3.next());
      }

      return var2;
   }

   public E removeAt(int var1) {
      Object[] var7 = this.mArray;
      Object var5 = var7[var1];
      int var3 = this.mSize;
      if (var3 <= 1) {
         freeArrays(this.mHashes, var7, var3);
         this.mHashes = INT;
         this.mArray = OBJECT;
         this.mSize = 0;
      } else {
         int[] var6 = this.mHashes;
         int var4 = var6.length;
         int var2 = 8;
         if (var4 > 8 && var3 < var6.length / 3) {
            if (var3 > 8) {
               var2 = var3 + (var3 >> 1);
            }

            this.allocArrays(var2);
            this.mSize--;
            if (var1 > 0) {
               System.arraycopy(var6, 0, this.mHashes, 0, var1);
               System.arraycopy(var7, 0, this.mArray, 0, var1);
            }

            var2 = this.mSize;
            if (var1 < var2) {
               var3 = var1 + 1;
               System.arraycopy(var6, var3, this.mHashes, var1, var2 - var1);
               System.arraycopy(var7, var3, this.mArray, var1, this.mSize - var1);
            }
         } else {
            var2 = var3 - 1;
            this.mSize = var2;
            if (var1 < var2) {
               var3 = var1 + 1;
               System.arraycopy(var6, var3, var6, var1, var2 - var1);
               Object[] var12 = this.mArray;
               System.arraycopy(var12, var3, var12, var1, this.mSize - var1);
            }

            this.mArray[this.mSize] = null;
         }
      }

      return (E)var5;
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      int var2 = this.mSize - 1;

      boolean var3;
      for (var3 = false; var2 >= 0; var2--) {
         if (!var1.contains(this.mArray[var2])) {
            this.removeAt(var2);
            var3 = true;
         }
      }

      return var3;
   }

   @Override
   public int size() {
      return this.mSize;
   }

   @Override
   public Object[] toArray() {
      int var1 = this.mSize;
      Object[] var2 = new Object[var1];
      System.arraycopy(this.mArray, 0, var2, 0, var1);
      return var2;
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      Object[] var4 = var1;
      if (var1.length < this.mSize) {
         var4 = (Object[])Array.newInstance(var1.getClass().getComponentType(), this.mSize);
      }

      System.arraycopy(this.mArray, 0, var4, 0, this.mSize);
      int var3 = var4.length;
      int var2 = this.mSize;
      if (var3 > var2) {
         var4[var2] = null;
      }

      return (T[])var4;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "{}";
      } else {
         StringBuilder var3 = new StringBuilder(this.mSize * 14);
         var3.append('{');

         for (int var1 = 0; var1 < this.mSize; var1++) {
            if (var1 > 0) {
               var3.append(", ");
            }

            Object var2 = this.valueAt(var1);
            if (var2 != this) {
               var3.append(var2);
            } else {
               var3.append("(this Set)");
            }
         }

         var3.append('}');
         return var3.toString();
      }
   }

   public E valueAt(int var1) {
      return (E)this.mArray[var1];
   }
}

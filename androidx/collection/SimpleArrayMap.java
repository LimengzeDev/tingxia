package androidx.collection;

import java.util.ConcurrentModificationException;
import java.util.Map;

public class SimpleArrayMap<K, V> {
   private static final int BASE_SIZE = 4;
   private static final int CACHE_SIZE = 10;
   private static final boolean CONCURRENT_MODIFICATION_EXCEPTIONS = true;
   private static final boolean DEBUG = false;
   private static final String TAG = "ArrayMap";
   static Object[] mBaseCache;
   static int mBaseCacheSize;
   static Object[] mTwiceBaseCache;
   static int mTwiceBaseCacheSize;
   Object[] mArray;
   int[] mHashes;
   int mSize;

   public SimpleArrayMap() {
      this.mHashes = ContainerHelpers.EMPTY_INTS;
      this.mArray = ContainerHelpers.EMPTY_OBJECTS;
      this.mSize = 0;
   }

   public SimpleArrayMap(int var1) {
      if (var1 == 0) {
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
      } else {
         this.allocArrays(var1);
      }

      this.mSize = 0;
   }

   public SimpleArrayMap(SimpleArrayMap<K, V> var1) {
      this();
      if (var1 != null) {
         this.putAll(var1);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void allocArrays(int var1) {
      Class<SimpleArrayMap> var2 = SimpleArrayMap.class;
      label625:
      if (var1 == 8) {
         synchronized (var2){} // $VF: monitorenter 

         Throwable var117;
         label612: {
            Object[] var115;
            try {
               var115 = mTwiceBaseCache;
            } catch (Throwable var111) {
               var117 = var111;
               boolean var122 = false;
               break label612;
            }

            label609:
            if (var115 != null) {
               try {
                  this.mArray = var115;
                  mTwiceBaseCache = (Object[])var115[0];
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
                  mTwiceBaseCacheSize--;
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
                  var3 = mBaseCache;
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var10001 = false;
                  break label621;
               }

               label618:
               if (var3 != null) {
                  try {
                     this.mArray = var3;
                     mBaseCache = (Object[])var3[0];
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
                     mBaseCacheSize--;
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
      this.mArray = new Object[var1 << 1];
   }

   private static int binarySearchHashes(int[] var0, int var1, int var2) {
      try {
         return ContainerHelpers.binarySearch(var0, var1, var2);
      } catch (ArrayIndexOutOfBoundsException var3) {
         throw new ConcurrentModificationException();
      }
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
      // 00: ldc androidx/collection/SimpleArrayMap
      // 02: astore 3
      // 03: aload 0
      // 04: arraylength
      // 05: bipush 8
      // 07: if_icmpne 49
      // 0a: aload 3
      // 0b: monitorenter
      // 0c: getstatic androidx/collection/SimpleArrayMap.mTwiceBaseCacheSize I
      // 0f: bipush 10
      // 11: if_icmpge 3f
      // 14: aload 1
      // 15: bipush 0
      // 16: getstatic androidx/collection/SimpleArrayMap.mTwiceBaseCache [Ljava/lang/Object;
      // 19: aastore
      // 1a: aload 1
      // 1b: bipush 1
      // 1c: aload 0
      // 1d: aastore
      // 1e: iload 2
      // 1f: bipush 1
      // 20: ishl
      // 21: bipush 1
      // 22: isub
      // 23: istore 2
      // 24: iload 2
      // 25: bipush 2
      // 26: if_icmplt 33
      // 29: aload 1
      // 2a: iload 2
      // 2b: aconst_null
      // 2c: aastore
      // 2d: iinc 2 -1
      // 30: goto 24
      // 33: aload 1
      // 34: putstatic androidx/collection/SimpleArrayMap.mTwiceBaseCache [Ljava/lang/Object;
      // 37: getstatic androidx/collection/SimpleArrayMap.mTwiceBaseCacheSize I
      // 3a: bipush 1
      // 3b: iadd
      // 3c: putstatic androidx/collection/SimpleArrayMap.mTwiceBaseCacheSize I
      // 3f: aload 3
      // 40: monitorexit
      // 41: goto 8e
      // 44: astore 0
      // 45: aload 3
      // 46: monitorexit
      // 47: aload 0
      // 48: athrow
      // 49: aload 0
      // 4a: arraylength
      // 4b: bipush 4
      // 4c: if_icmpne 8e
      // 4f: aload 3
      // 50: monitorenter
      // 51: getstatic androidx/collection/SimpleArrayMap.mBaseCacheSize I
      // 54: bipush 10
      // 56: if_icmpge 84
      // 59: aload 1
      // 5a: bipush 0
      // 5b: getstatic androidx/collection/SimpleArrayMap.mBaseCache [Ljava/lang/Object;
      // 5e: aastore
      // 5f: aload 1
      // 60: bipush 1
      // 61: aload 0
      // 62: aastore
      // 63: iload 2
      // 64: bipush 1
      // 65: ishl
      // 66: bipush 1
      // 67: isub
      // 68: istore 2
      // 69: iload 2
      // 6a: bipush 2
      // 6b: if_icmplt 78
      // 6e: aload 1
      // 6f: iload 2
      // 70: aconst_null
      // 71: aastore
      // 72: iinc 2 -1
      // 75: goto 69
      // 78: aload 1
      // 79: putstatic androidx/collection/SimpleArrayMap.mBaseCache [Ljava/lang/Object;
      // 7c: getstatic androidx/collection/SimpleArrayMap.mBaseCacheSize I
      // 7f: bipush 1
      // 80: iadd
      // 81: putstatic androidx/collection/SimpleArrayMap.mBaseCacheSize I
      // 84: aload 3
      // 85: monitorexit
      // 86: goto 8e
      // 89: astore 0
      // 8a: aload 3
      // 8b: monitorexit
      // 8c: aload 0
      // 8d: athrow
      // 8e: return
   }

   public void clear() {
      int var1 = this.mSize;
      if (var1 > 0) {
         int[] var3 = this.mHashes;
         Object[] var2 = this.mArray;
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
         this.mSize = 0;
         freeArrays(var3, var2, var1);
      }

      if (this.mSize > 0) {
         throw new ConcurrentModificationException();
      }
   }

   public boolean containsKey(Object var1) {
      boolean var2;
      if (this.indexOfKey(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsValue(Object var1) {
      boolean var2;
      if (this.indexOfValue(var1) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void ensureCapacity(int var1) {
      int var2 = this.mSize;
      int[] var4 = this.mHashes;
      if (var4.length < var1) {
         Object[] var3 = this.mArray;
         this.allocArrays(var1);
         if (this.mSize > 0) {
            System.arraycopy(var4, 0, this.mHashes, 0, var2);
            System.arraycopy(var3, 0, this.mArray, 0, var2 << 1);
         }

         freeArrays(var4, var3, var2);
      }

      if (this.mSize != var2) {
         throw new ConcurrentModificationException();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof SimpleArrayMap) {
         var1 = var1;
         if (this.size() != var1.size()) {
            return false;
         } else {
            int var15 = 0;

            while (true) {
               Object var17;
               Object var18;
               Object var19;
               try {
                  if (var15 >= this.mSize) {
                     return true;
                  }

                  var18 = this.keyAt(var15);
                  var17 = this.valueAt(var15);
                  var19 = var1.get(var18);
               } catch (ClassCastException | NullPointerException var9) {
                  boolean var22 = false;
                  break;
               }

               if (var17 == null) {
                  if (var19 != null) {
                     return false;
                  }

                  try {
                     if (!var1.containsKey(var18)) {
                        return false;
                     }
                  } catch (ClassCastException | NullPointerException var8) {
                     boolean var23 = false;
                     break;
                  }
               } else {
                  boolean var16;
                  try {
                     var16 = var17.equals(var19);
                  } catch (ClassCastException | NullPointerException var7) {
                     boolean var24 = false;
                     break;
                  }

                  if (!var16) {
                     return false;
                  }
               }

               var15++;
            }

            return false;
         }
      } else {
         if (var1 instanceof Map) {
            Map var13 = (Map)var1;
            if (this.size() != var13.size()) {
               return false;
            }

            int var2 = 0;

            while (true) {
               Object var4;
               Object var5;
               Object var6;
               try {
                  if (var2 >= this.mSize) {
                     return true;
                  }

                  var6 = this.keyAt(var2);
                  var5 = this.valueAt(var2);
                  var4 = var13.get(var6);
               } catch (ClassCastException | NullPointerException var12) {
                  boolean var10001 = false;
                  break;
               }

               if (var5 == null) {
                  if (var4 != null) {
                     return false;
                  }

                  try {
                     if (!var13.containsKey(var6)) {
                        return false;
                     }
                  } catch (ClassCastException | NullPointerException var11) {
                     boolean var20 = false;
                     break;
                  }
               } else {
                  boolean var3;
                  try {
                     var3 = var5.equals(var4);
                  } catch (ClassCastException | NullPointerException var10) {
                     boolean var21 = false;
                     break;
                  }

                  if (!var3) {
                     return false;
                  }
               }

               var2++;
            }
         }

         return false;
      }
   }

   public V get(Object var1) {
      return this.getOrDefault(var1, null);
   }

   public V getOrDefault(Object var1, V var2) {
      int var3 = this.indexOfKey(var1);
      if (var3 >= 0) {
         var2 = this.mArray[(var3 << 1) + 1];
      }

      return (V)var2;
   }

   @Override
   public int hashCode() {
      int[] var8 = this.mHashes;
      Object[] var9 = this.mArray;
      int var5 = this.mSize;
      byte var1 = 1;
      int var3 = 0;

      int var2;
      for (var2 = 0; var3 < var5; var1 += 2) {
         Object var7 = var9[var1];
         int var6 = var8[var3];
         int var4;
         if (var7 == null) {
            var4 = 0;
         } else {
            var4 = var7.hashCode();
         }

         var2 += var4 ^ var6;
         var3++;
      }

      return var2;
   }

   int indexOf(Object var1, int var2) {
      int var4 = this.mSize;
      if (var4 == 0) {
         return -1;
      } else {
         int var5 = binarySearchHashes(this.mHashes, var4, var2);
         if (var5 < 0) {
            return var5;
         } else if (var1.equals(this.mArray[var5 << 1])) {
            return var5;
         } else {
            int var3;
            for (var3 = var5 + 1; var3 < var4 && this.mHashes[var3] == var2; var3++) {
               if (var1.equals(this.mArray[var3 << 1])) {
                  return var3;
               }
            }

            for (int var6 = var5 - 1; var6 >= 0 && this.mHashes[var6] == var2; var6--) {
               if (var1.equals(this.mArray[var6 << 1])) {
                  return var6;
               }
            }

            return ~var3;
         }
      }
   }

   public int indexOfKey(Object var1) {
      int var2;
      if (var1 == null) {
         var2 = this.indexOfNull();
      } else {
         var2 = this.indexOf(var1, var1.hashCode());
      }

      return var2;
   }

   int indexOfNull() {
      int var3 = this.mSize;
      if (var3 == 0) {
         return -1;
      } else {
         int var2 = binarySearchHashes(this.mHashes, var3, 0);
         if (var2 < 0) {
            return var2;
         } else if (this.mArray[var2 << 1] == null) {
            return var2;
         } else {
            int var1;
            for (var1 = var2 + 1; var1 < var3 && this.mHashes[var1] == 0; var1++) {
               if (this.mArray[var1 << 1] == null) {
                  return var1;
               }
            }

            var2--;

            while (var2 >= 0 && this.mHashes[var2] == 0) {
               if (this.mArray[var2 << 1] == null) {
                  return var2;
               }

               var2--;
            }

            return ~var1;
         }
      }
   }

   int indexOfValue(Object var1) {
      int var3 = this.mSize * 2;
      Object[] var4 = this.mArray;
      if (var1 == null) {
         for (byte var2 = 1; var2 < var3; var2 += 2) {
            if (var4[var2] == null) {
               return var2 >> 1;
            }
         }
      } else {
         for (byte var5 = 1; var5 < var3; var5 += 2) {
            if (var1.equals(var4[var5])) {
               return var5 >> 1;
            }
         }
      }

      return -1;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.mSize <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public K keyAt(int var1) {
      return (K)this.mArray[var1 << 1];
   }

   public V put(K var1, V var2) {
      int var5 = this.mSize;
      int var3;
      int var4;
      if (var1 == null) {
         var3 = this.indexOfNull();
         var4 = 0;
      } else {
         var4 = var1.hashCode();
         var3 = this.indexOf(var1, var4);
      }

      if (var3 >= 0) {
         var3 = (var3 << 1) + 1;
         var1 = this.mArray;
         Object var20 = var1[var3];
         var1[var3] = var2;
         return (V)var20;
      } else {
         int var6 = ~var3;
         int[] var9 = this.mHashes;
         if (var5 >= var9.length) {
            var3 = 4;
            if (var5 >= 8) {
               var3 = (var5 >> 1) + var5;
            } else if (var5 >= 4) {
               var3 = 8;
            }

            Object[] var8 = this.mArray;
            this.allocArrays(var3);
            if (var5 != this.mSize) {
               throw new ConcurrentModificationException();
            }

            int[] var7 = this.mHashes;
            if (var7.length > 0) {
               System.arraycopy(var9, 0, var7, 0, var9.length);
               System.arraycopy(var8, 0, this.mArray, 0, var8.length);
            }

            freeArrays(var9, var8, var5);
         }

         if (var6 < var5) {
            int[] var16 = this.mHashes;
            var3 = var6 + 1;
            System.arraycopy(var16, var6, var16, var3, var5 - var6);
            Object[] var17 = this.mArray;
            System.arraycopy(var17, var6 << 1, var17, var3 << 1, this.mSize - var6 << 1);
         }

         var3 = this.mSize;
         if (var5 == var3) {
            int[] var18 = this.mHashes;
            if (var6 < var18.length) {
               var18[var6] = var4;
               Object[] var19 = this.mArray;
               var4 = var6 << 1;
               var19[var4] = var1;
               var19[var4 + 1] = var2;
               this.mSize = var3 + 1;
               return null;
            }
         }

         throw new ConcurrentModificationException();
      }
   }

   public void putAll(SimpleArrayMap<? extends K, ? extends V> var1) {
      int var3 = var1.mSize;
      this.ensureCapacity(this.mSize + var3);
      int var4 = this.mSize;
      int var2 = 0;
      if (var4 == 0) {
         if (var3 > 0) {
            System.arraycopy(var1.mHashes, 0, this.mHashes, 0, var3);
            System.arraycopy(var1.mArray, 0, this.mArray, 0, var3 << 1);
            this.mSize = var3;
         }
      } else {
         while (var2 < var3) {
            this.put((K)var1.keyAt(var2), (V)var1.valueAt(var2));
            var2++;
         }
      }
   }

   public V putIfAbsent(K var1, V var2) {
      Object var4 = this.get(var1);
      Object var3 = var4;
      if (var4 == null) {
         var3 = this.put((K)var1, (V)var2);
      }

      return (V)var3;
   }

   public V remove(Object var1) {
      int var2 = this.indexOfKey(var1);
      return var2 >= 0 ? this.removeAt(var2) : null;
   }

   public boolean remove(Object var1, Object var2) {
      int var3 = this.indexOfKey(var1);
      if (var3 >= 0) {
         var1 = this.valueAt(var3);
         if (var2 == var1 || var2 != null && var2.equals(var1)) {
            this.removeAt(var3);
            return true;
         }
      }

      return false;
   }

   public V removeAt(int var1) {
      Object[] var9 = this.mArray;
      int var5 = var1 << 1;
      Object var7 = var9[var5 + 1];
      int var4 = this.mSize;
      int var2 = 0;
      if (var4 <= 1) {
         freeArrays(this.mHashes, var9, var4);
         this.mHashes = ContainerHelpers.EMPTY_INTS;
         this.mArray = ContainerHelpers.EMPTY_OBJECTS;
         var1 = var2;
      } else {
         int var3 = var4 - 1;
         int[] var10 = this.mHashes;
         int var6 = var10.length;
         var2 = 8;
         if (var6 > 8 && var4 < var10.length / 3) {
            if (var4 > 8) {
               var2 = var4 + (var4 >> 1);
            }

            this.allocArrays(var2);
            if (var4 != this.mSize) {
               throw new ConcurrentModificationException();
            }

            if (var1 > 0) {
               System.arraycopy(var10, 0, this.mHashes, 0, var1);
               System.arraycopy(var9, 0, this.mArray, 0, var5);
            }

            if (var1 < var3) {
               var6 = var1 + 1;
               int[] var19 = this.mHashes;
               var2 = var3 - var1;
               System.arraycopy(var10, var6, var19, var1, var2);
               System.arraycopy(var9, var6 << 1, this.mArray, var5, var2 << 1);
            }
         } else {
            if (var1 < var3) {
               var2 = var1 + 1;
               var6 = var3 - var1;
               System.arraycopy(var10, var2, var10, var1, var6);
               Object[] var8 = this.mArray;
               System.arraycopy(var8, var2 << 1, var8, var5, var6 << 1);
            }

            Object[] var18 = this.mArray;
            var1 = var3 << 1;
            var18[var1] = null;
            var18[var1 + 1] = null;
         }

         var1 = var3;
      }

      if (var4 == this.mSize) {
         this.mSize = var1;
         return (V)var7;
      } else {
         throw new ConcurrentModificationException();
      }
   }

   public V replace(K var1, V var2) {
      int var3 = this.indexOfKey(var1);
      return var3 >= 0 ? this.setValueAt(var3, (V)var2) : null;
   }

   public boolean replace(K var1, V var2, V var3) {
      int var4 = this.indexOfKey(var1);
      if (var4 >= 0) {
         var1 = this.valueAt(var4);
         if (var1 == var2 || var2 != null && var2.equals(var1)) {
            this.setValueAt(var4, (V)var3);
            return true;
         }
      }

      return false;
   }

   public V setValueAt(int var1, V var2) {
      var1 = (var1 << 1) + 1;
      Object[] var3 = this.mArray;
      Object var4 = var3[var1];
      var3[var1] = var2;
      return (V)var4;
   }

   public int size() {
      return this.mSize;
   }

   @Override
   public String toString() {
      if (this.isEmpty()) {
         return "{}";
      } else {
         StringBuilder var2 = new StringBuilder(this.mSize * 28);
         var2.append('{');

         for (int var1 = 0; var1 < this.mSize; var1++) {
            if (var1 > 0) {
               var2.append(", ");
            }

            Object var3 = this.keyAt(var1);
            if (var3 != this) {
               var2.append(var3);
            } else {
               var2.append("(this Map)");
            }

            var2.append('=');
            var3 = this.valueAt(var1);
            if (var3 != this) {
               var2.append(var3);
            } else {
               var2.append("(this Map)");
            }
         }

         var2.append('}');
         return var2.toString();
      }
   }

   public V valueAt(int var1) {
      return (V)this.mArray[(var1 << 1) + 1];
   }
}

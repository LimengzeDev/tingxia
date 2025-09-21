package org.greenrobot.essentials;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class ObjectCache<KEY, VALUE> {
   private volatile int countEvicted;
   private volatile int countExpired;
   private volatile int countHit;
   private volatile int countMiss;
   private volatile int countPut;
   private volatile int countPutCountSinceEviction;
   private volatile int countRefCleared;
   private final long expirationMillis;
   private final boolean isExpiring;
   private final boolean isStrongReference;
   private final int maxSize;
   private volatile long nextCleanUpTimestamp;
   private final ObjectCache.ReferenceType referenceType;
   private final Map<KEY, ObjectCache.CacheEntry<VALUE>> values;

   public ObjectCache(ObjectCache.ReferenceType var1, int var2, long var3) {
      this.referenceType = var1;
      ObjectCache.ReferenceType var7 = ObjectCache.ReferenceType.STRONG;
      boolean var6 = true;
      boolean var5;
      if (var1 == var7) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.isStrongReference = var5;
      this.maxSize = var2;
      this.expirationMillis = var3;
      if (var3 > 0L) {
         var5 = var6;
      } else {
         var5 = false;
      }

      this.isExpiring = var5;
      this.values = new LinkedHashMap<>();
   }

   private VALUE getValue(KEY param1, ObjectCache.CacheEntry<VALUE> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 2
      // 01: ifnull 43
      // 04: aload 0
      // 05: getfield org/greenrobot/essentials/ObjectCache.isStrongReference Z
      // 08: ifeq 10
      // 0b: aload 2
      // 0c: getfield org/greenrobot/essentials/ObjectCache$CacheEntry.referenceStrong Ljava/lang/Object;
      // 0f: areturn
      // 10: aload 2
      // 11: getfield org/greenrobot/essentials/ObjectCache$CacheEntry.reference Ljava/lang/ref/Reference;
      // 14: invokevirtual java/lang/ref/Reference.get ()Ljava/lang/Object;
      // 17: astore 2
      // 18: aload 2
      // 19: ifnonnull 41
      // 1c: aload 0
      // 1d: aload 0
      // 1e: getfield org/greenrobot/essentials/ObjectCache.countRefCleared I
      // 21: bipush 1
      // 22: iadd
      // 23: putfield org/greenrobot/essentials/ObjectCache.countRefCleared I
      // 26: aload 1
      // 27: ifnull 41
      // 2a: aload 0
      // 2b: monitorenter
      // 2c: aload 0
      // 2d: getfield org/greenrobot/essentials/ObjectCache.values Ljava/util/Map;
      // 30: aload 1
      // 31: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 36: pop
      // 37: aload 0
      // 38: monitorexit
      // 39: goto 41
      // 3c: astore 1
      // 3d: aload 0
      // 3e: monitorexit
      // 3f: aload 1
      // 40: athrow
      // 41: aload 2
      // 42: areturn
      // 43: aconst_null
      // 44: areturn
   }

   private VALUE getValueForRemoved(ObjectCache.CacheEntry<VALUE> var1) {
      if (var1 != null) {
         Object var2;
         if (this.isStrongReference) {
            var2 = var1.referenceStrong;
         } else {
            var2 = var1.reference.get();
         }

         return (VALUE)var2;
      } else {
         return null;
      }
   }

   void checkCleanUpObsoleteEntries() {
      if ((!this.isStrongReference || this.isExpiring)
         && (
            this.isExpiring && this.nextCleanUpTimestamp != 0L && System.currentTimeMillis() > this.nextCleanUpTimestamp
               || this.countPutCountSinceEviction > this.maxSize / 2
         )) {
         this.cleanUpObsoleteEntries();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int cleanUpObsoleteEntries() {
      synchronized (this){} // $VF: monitorenter 
      int var1 = 0;

      label490: {
         Throwable var10000;
         label494: {
            try {
               this.countPutCountSinceEviction = 0;
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var10001 = false;
               break label494;
            }

            long var2 = 0L;

            try {
               this.nextCleanUpTimestamp = 0L;
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var79 = false;
               break label494;
            }

            try {
               if (this.isExpiring) {
                  var2 = System.currentTimeMillis() - this.expirationMillis;
               }
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var80 = false;
               break label494;
            }

            Iterator var5;
            try {
               var5 = this.values.values().iterator();
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var81 = false;
               break label494;
            }

            label476:
            while (true) {
               while (true) {
                  ObjectCache.CacheEntry var4;
                  try {
                     if (!var5.hasNext()) {
                        break label490;
                     }

                     var4 = (ObjectCache.CacheEntry)var5.next();
                     if (!this.isStrongReference && var4.reference == null) {
                        this.countRefCleared++;
                        break;
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var82 = false;
                     break label476;
                  }

                  try {
                     if (var4.timeCreated >= var2) {
                        continue;
                     }

                     this.countExpired++;
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var83 = false;
                     break label476;
                  }

                  var1++;

                  try {
                     var5.remove();
                  } catch (Throwable var71) {
                     var10000 = var71;
                     boolean var84 = false;
                     break label476;
                  }
               }

               var1++;

               try {
                  var5.remove();
               } catch (Throwable var70) {
                  var10000 = var70;
                  boolean var85 = false;
                  break;
               }
            }
         }

         Throwable var78 = var10000;
         // $VF: monitorexit
         throw var78;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.values.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean containsKey(KEY var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.values.containsKey(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   public boolean containsKeyWithValue(KEY var1) {
      boolean var2;
      if (this.get((KEY)var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void evictToTargetSize(int var1) {
      label99: {
         synchronized (this){} // $VF: monitorenter 
         Throwable var10000;
         if (var1 <= 0) {
            label90:
            try {
               this.values.clear();
               break label99;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label90;
            }
         } else {
            label97: {
               Iterator var2;
               try {
                  this.checkCleanUpObsoleteEntries();
                  var2 = this.values.keySet().iterator();
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var16 = false;
                  break label97;
               }

               while (true) {
                  try {
                     if (!var2.hasNext() || this.values.size() <= var1) {
                        break label99;
                     }

                     this.countEvicted++;
                     var2.next();
                     var2.remove();
                  } catch (Throwable var13) {
                     var10000 = var13;
                     boolean var17 = false;
                     break;
                  }
               }
            }
         }

         Throwable var15 = var10000;
         // $VF: monitorexit
         throw var15;
      }

      // $VF: monitorexit
   }

   public VALUE get(KEY param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield org/greenrobot/essentials/ObjectCache.values Ljava/util/Map;
      // 06: aload 1
      // 07: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0c: checkcast org/greenrobot/essentials/ObjectCache$CacheEntry
      // 0f: astore 4
      // 11: aload 0
      // 12: monitorexit
      // 13: aconst_null
      // 14: astore 3
      // 15: aload 3
      // 16: astore 2
      // 17: aload 4
      // 19: ifnull 6a
      // 1c: aload 0
      // 1d: getfield org/greenrobot/essentials/ObjectCache.isExpiring Z
      // 20: ifeq 62
      // 23: invokestatic java/lang/System.currentTimeMillis ()J
      // 26: aload 4
      // 28: getfield org/greenrobot/essentials/ObjectCache$CacheEntry.timeCreated J
      // 2b: lsub
      // 2c: aload 0
      // 2d: getfield org/greenrobot/essentials/ObjectCache.expirationMillis J
      // 30: lcmp
      // 31: ifge 3f
      // 34: aload 0
      // 35: aload 1
      // 36: aload 4
      // 38: invokespecial org/greenrobot/essentials/ObjectCache.getValue (Ljava/lang/Object;Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;
      // 3b: astore 2
      // 3c: goto 6a
      // 3f: aload 0
      // 40: aload 0
      // 41: getfield org/greenrobot/essentials/ObjectCache.countExpired I
      // 44: bipush 1
      // 45: iadd
      // 46: putfield org/greenrobot/essentials/ObjectCache.countExpired I
      // 49: aload 0
      // 4a: monitorenter
      // 4b: aload 0
      // 4c: getfield org/greenrobot/essentials/ObjectCache.values Ljava/util/Map;
      // 4f: aload 1
      // 50: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 55: pop
      // 56: aload 0
      // 57: monitorexit
      // 58: aload 3
      // 59: astore 2
      // 5a: goto 6a
      // 5d: astore 1
      // 5e: aload 0
      // 5f: monitorexit
      // 60: aload 1
      // 61: athrow
      // 62: aload 0
      // 63: aload 1
      // 64: aload 4
      // 66: invokespecial org/greenrobot/essentials/ObjectCache.getValue (Ljava/lang/Object;Lorg/greenrobot/essentials/ObjectCache$CacheEntry;)Ljava/lang/Object;
      // 69: astore 2
      // 6a: aload 2
      // 6b: ifnull 7b
      // 6e: aload 0
      // 6f: aload 0
      // 70: getfield org/greenrobot/essentials/ObjectCache.countHit I
      // 73: bipush 1
      // 74: iadd
      // 75: putfield org/greenrobot/essentials/ObjectCache.countHit I
      // 78: goto 85
      // 7b: aload 0
      // 7c: aload 0
      // 7d: getfield org/greenrobot/essentials/ObjectCache.countMiss I
      // 80: bipush 1
      // 81: iadd
      // 82: putfield org/greenrobot/essentials/ObjectCache.countMiss I
      // 85: aload 2
      // 86: areturn
      // 87: astore 1
      // 88: aload 0
      // 89: monitorexit
      // 8a: aload 1
      // 8b: athrow
   }

   public int getCountEvicted() {
      return this.countEvicted;
   }

   public int getCountExpired() {
      return this.countExpired;
   }

   public int getCountHit() {
      return this.countHit;
   }

   public int getCountMiss() {
      return this.countMiss;
   }

   public int getCountPut() {
      return this.countPut;
   }

   public int getCountRefCleared() {
      return this.countRefCleared;
   }

   public int getMaxSize() {
      return this.maxSize;
   }

   public String getStatsStringRemoved() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ObjectCache-Removed[expired=");
      var1.append(this.countExpired);
      var1.append(", refCleared=");
      var1.append(this.countRefCleared);
      var1.append(", evicted=");
      var1.append(this.countEvicted);
      return var1.toString();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Set<KEY> keySet() {
      synchronized (this){} // $VF: monitorenter 

      Set var1;
      try {
         var1 = this.values.keySet();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public VALUE put(KEY var1, VALUE var2) {
      if (this.referenceType == ObjectCache.ReferenceType.WEAK) {
         var2 = new ObjectCache.CacheEntry<>(new WeakReference<>(var2), null);
      } else if (this.referenceType == ObjectCache.ReferenceType.SOFT) {
         var2 = new ObjectCache.CacheEntry<>(new SoftReference<>(var2), null);
      } else {
         var2 = new ObjectCache.CacheEntry<>(null, var2);
      }

      this.countPutCountSinceEviction++;
      this.countPut++;
      if (this.isExpiring && this.nextCleanUpTimestamp == 0L) {
         this.nextCleanUpTimestamp = System.currentTimeMillis() + this.expirationMillis + 1L;
      }

      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label176: {
         int var3;
         int var4;
         try {
            var3 = this.values.size();
            var4 = this.maxSize;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label176;
         }

         if (var3 >= var4) {
            try {
               this.evictToTargetSize(var4 - 1);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var28 = false;
               break label176;
            }
         }

         label160:
         try {
            var1 = this.values.put((KEY)var1, var2);
            // $VF: monitorexit
            return this.getValueForRemoved(var1);
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var29 = false;
            break label160;
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            continue;
         }
      }
   }

   public void putAll(Map<KEY, VALUE> var1) {
      int var2 = this.maxSize - var1.size();
      if (this.maxSize > 0 && this.values.size() > var2) {
         this.evictToTargetSize(var2);
      }

      for (Entry var3 : var1.entrySet()) {
         this.put((KEY)var3.getKey(), (VALUE)var3.getValue());
      }
   }

   public VALUE remove(KEY var1) {
      return this.getValueForRemoved(this.values.remove(var1));
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int size() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.values.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ObjectCache[maxSize=");
      var1.append(this.maxSize);
      var1.append(", hits=");
      var1.append(this.countHit);
      var1.append(", misses=");
      var1.append(this.countMiss);
      var1.append("]");
      return var1.toString();
   }

   static class CacheEntry<V> {
      final Reference<V> reference;
      final V referenceStrong;
      final long timeCreated;

      CacheEntry(Reference<V> var1, V var2) {
         this.reference = var1;
         this.referenceStrong = (V)var2;
         this.timeCreated = System.currentTimeMillis();
      }
   }

   public static enum ReferenceType {
      SOFT,
      STRONG,
      WEAK;
      private static final ObjectCache.ReferenceType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ObjectCache.ReferenceType var2 = new ObjectCache.ReferenceType();
         SOFT = var2;
         ObjectCache.ReferenceType var1 = new ObjectCache.ReferenceType();
         WEAK = var1;
         ObjectCache.ReferenceType var0 = new ObjectCache.ReferenceType();
         STRONG = var0;
         $VALUES = new ObjectCache.ReferenceType[]{var2, var1, var0};
      }
   }
}

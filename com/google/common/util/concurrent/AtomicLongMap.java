package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class AtomicLongMap<K> implements Serializable {
   @CheckForNull
   private transient Map<K, Long> asMap;
   private final ConcurrentHashMap<K, AtomicLong> map;

   private AtomicLongMap(ConcurrentHashMap<K, AtomicLong> var1) {
      this.map = Preconditions.checkNotNull(var1);
   }

   public static <K> AtomicLongMap<K> create() {
      return new AtomicLongMap<>(new ConcurrentHashMap<>());
   }

   public static <K> AtomicLongMap<K> create(Map<? extends K, ? extends Long> var0) {
      AtomicLongMap var1 = create();
      var1.putAll(var0);
      return var1;
   }

   private Map<K, Long> createAsMap() {
      return Collections.unmodifiableMap(Maps.transformValues(this.map, new Function<AtomicLong, Long>(this) {
         public Long apply(AtomicLong var1) {
            return var1.get();
         }
      }));
   }

   public long addAndGet(K var1, long var2) {
      label23:
      while (true) {
         AtomicLong var9 = this.map.get(var1);
         AtomicLong var8 = var9;
         if (var9 == null) {
            var9 = this.map.putIfAbsent((K)var1, new AtomicLong(var2));
            var8 = var9;
            if (var9 == null) {
               return var2;
            }
         }

         long var4;
         long var6;
         do {
            var4 = var8.get();
            if (var4 == 0L) {
               if (this.map.replace((K)var1, var8, new AtomicLong(var2))) {
                  break label23;
               }
               continue label23;
            }

            var6 = var4 + var2;
         } while (!var8.compareAndSet(var4, var6));

         return var6;
      }

      return var2;
   }

   public Map<K, Long> asMap() {
      Map var2 = this.asMap;
      Map var1 = var2;
      if (var2 == null) {
         var1 = this.createAsMap();
         this.asMap = var1;
      }

      return var1;
   }

   public void clear() {
      this.map.clear();
   }

   public boolean containsKey(Object var1) {
      return this.map.containsKey(var1);
   }

   public long decrementAndGet(K var1) {
      return this.addAndGet((K)var1, -1L);
   }

   public long get(K var1) {
      var1 = this.map.get(var1);
      long var2;
      if (var1 == null) {
         var2 = 0L;
      } else {
         var2 = var1.get();
      }

      return var2;
   }

   public long getAndAdd(K var1, long var2) {
      label23:
      while (true) {
         AtomicLong var7 = this.map.get(var1);
         AtomicLong var6 = var7;
         if (var7 == null) {
            var7 = this.map.putIfAbsent((K)var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4;
         do {
            var4 = var6.get();
            if (var4 == 0L) {
               if (this.map.replace((K)var1, var6, new AtomicLong(var2))) {
                  break label23;
               }
               continue label23;
            }
         } while (!var6.compareAndSet(var4, var4 + var2));

         return var4;
      }

      return 0L;
   }

   public long getAndDecrement(K var1) {
      return this.getAndAdd((K)var1, -1L);
   }

   public long getAndIncrement(K var1) {
      return this.getAndAdd((K)var1, 1L);
   }

   public long incrementAndGet(K var1) {
      return this.addAndGet((K)var1, 1L);
   }

   public boolean isEmpty() {
      return this.map.isEmpty();
   }

   public long put(K var1, long var2) {
      label23:
      while (true) {
         AtomicLong var7 = this.map.get(var1);
         AtomicLong var6 = var7;
         if (var7 == null) {
            var7 = this.map.putIfAbsent((K)var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4;
         do {
            var4 = var6.get();
            if (var4 == 0L) {
               if (this.map.replace((K)var1, var6, new AtomicLong(var2))) {
                  break label23;
               }
               continue label23;
            }
         } while (!var6.compareAndSet(var4, var2));

         return var4;
      }

      return 0L;
   }

   public void putAll(Map<? extends K, ? extends Long> var1) {
      for (Entry var2 : var1.entrySet()) {
         this.put((K)var2.getKey(), (Long)var2.getValue());
      }
   }

   long putIfAbsent(K var1, long var2) {
      while (true) {
         AtomicLong var7 = this.map.get(var1);
         AtomicLong var6 = var7;
         if (var7 == null) {
            var7 = this.map.putIfAbsent((K)var1, new AtomicLong(var2));
            var6 = var7;
            if (var7 == null) {
               return 0L;
            }
         }

         long var4 = var6.get();
         if (var4 == 0L) {
            if (!this.map.replace((K)var1, var6, new AtomicLong(var2))) {
               continue;
            }

            return 0L;
         }

         return var4;
      }
   }

   public long remove(K var1) {
      AtomicLong var4 = this.map.get(var1);
      if (var4 == null) {
         return 0L;
      } else {
         long var2;
         do {
            var2 = var4.get();
         } while (var2 != 0L && !var4.compareAndSet(var2, 0L));

         this.map.remove(var1, var4);
         return var2;
      }
   }

   boolean remove(K var1, long var2) {
      AtomicLong var6 = this.map.get(var1);
      if (var6 == null) {
         return false;
      } else {
         long var4 = var6.get();
         if (var4 != var2) {
            return false;
         } else if (var4 != 0L && !var6.compareAndSet(var4, 0L)) {
            return false;
         } else {
            this.map.remove(var1, var6);
            return true;
         }
      }
   }

   public void removeAllZeros() {
      Iterator var2 = this.map.entrySet().iterator();

      while (var2.hasNext()) {
         AtomicLong var1 = (AtomicLong)((Entry)var2.next()).getValue();
         if (var1 != null && var1.get() == 0L) {
            var2.remove();
         }
      }
   }

   public boolean removeIfZero(K var1) {
      return this.remove((K)var1, 0L);
   }

   boolean replace(K var1, long var2, long var4) {
      boolean var7 = false;
      boolean var6 = false;
      if (var2 == 0L) {
         if (this.putIfAbsent((K)var1, var4) == 0L) {
            var6 = true;
         }

         return var6;
      } else {
         var1 = this.map.get(var1);
         if (var1 == null) {
            var6 = var7;
         } else {
            var6 = var1.compareAndSet(var2, var4);
         }

         return var6;
      }
   }

   public int size() {
      return this.map.size();
   }

   public long sum() {
      Iterator var3 = this.map.values().iterator();
      long var1 = 0L;

      while (var3.hasNext()) {
         var1 += ((AtomicLong)var3.next()).get();
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.map.toString();
   }
}

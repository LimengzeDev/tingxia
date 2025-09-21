package com.google.common.cache;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.base.Ticker;
import com.google.errorprone.annotations.CheckReturnValue;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

@ElementTypesAreNonnullByDefault
public final class CacheBuilder<K, V> {
   static final Supplier<AbstractCache.StatsCounter> CACHE_STATS_COUNTER = new Supplier<AbstractCache.StatsCounter>() {
      public AbstractCache.StatsCounter get() {
         return new AbstractCache.SimpleStatsCounter();
      }
   };
   private static final int DEFAULT_CONCURRENCY_LEVEL = 4;
   private static final int DEFAULT_EXPIRATION_NANOS = 0;
   private static final int DEFAULT_INITIAL_CAPACITY = 16;
   private static final int DEFAULT_REFRESH_NANOS = 0;
   static final CacheStats EMPTY_STATS = new CacheStats(0L, 0L, 0L, 0L, 0L, 0L);
   static final Supplier<? extends AbstractCache.StatsCounter> NULL_STATS_COUNTER = Suppliers.ofInstance(new AbstractCache.StatsCounter() {
      @Override
      public void recordEviction() {
      }

      @Override
      public void recordHits(int var1) {
      }

      @Override
      public void recordLoadException(long var1) {
      }

      @Override
      public void recordLoadSuccess(long var1) {
      }

      @Override
      public void recordMisses(int var1) {
      }

      @Override
      public CacheStats snapshot() {
         return CacheBuilder.EMPTY_STATS;
      }
   });
   static final Ticker NULL_TICKER = new Ticker() {
      @Override
      public long read() {
         return 0L;
      }
   };
   static final int UNSET_INT = -1;
   private static final Logger logger = Logger.getLogger(CacheBuilder.class.getName());
   int concurrencyLevel;
   long expireAfterAccessNanos;
   long expireAfterWriteNanos;
   int initialCapacity;
   Equivalence<Object> keyEquivalence;
   LocalCache.Strength keyStrength;
   long maximumSize;
   long maximumWeight;
   long refreshNanos;
   RemovalListener<? super K, ? super V> removalListener;
   Supplier<? extends AbstractCache.StatsCounter> statsCounterSupplier;
   boolean strictParsing = true;
   Ticker ticker;
   Equivalence<Object> valueEquivalence;
   LocalCache.Strength valueStrength;
   Weigher<? super K, ? super V> weigher;

   private CacheBuilder() {
      this.initialCapacity = -1;
      this.concurrencyLevel = -1;
      this.maximumSize = -1L;
      this.maximumWeight = -1L;
      this.expireAfterWriteNanos = -1L;
      this.expireAfterAccessNanos = -1L;
      this.refreshNanos = -1L;
      this.statsCounterSupplier = NULL_STATS_COUNTER;
   }

   private void checkNonLoadingCache() {
      boolean var1;
      if (this.refreshNanos == -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1, "refreshAfterWrite requires a LoadingCache");
   }

   private void checkWeightWithWeigher() {
      Weigher var3 = this.weigher;
      boolean var1 = true;
      boolean var2 = true;
      if (var3 == null) {
         if (this.maximumWeight == -1L) {
            var1 = var2;
         } else {
            var1 = false;
         }

         Preconditions.checkState(var1, "maximumWeight requires weigher");
      } else if (this.strictParsing) {
         if (this.maximumWeight == -1L) {
            var1 = false;
         }

         Preconditions.checkState(var1, "weigher requires maximumWeight");
      } else if (this.maximumWeight == -1L) {
         logger.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
      }
   }

   @CheckReturnValue
   public static CacheBuilder<Object, Object> from(CacheBuilderSpec var0) {
      return var0.toCacheBuilder().lenientParsing();
   }

   @CheckReturnValue
   public static CacheBuilder<Object, Object> from(String var0) {
      return from(CacheBuilderSpec.parse(var0));
   }

   @CheckReturnValue
   public static CacheBuilder<Object, Object> newBuilder() {
      return new CacheBuilder<>();
   }

   @CheckReturnValue
   public <K1 extends K, V1 extends V> Cache<K1, V1> build() {
      this.checkWeightWithWeigher();
      this.checkNonLoadingCache();
      return new LocalCache.LocalManualCache<>(this);
   }

   @CheckReturnValue
   public <K1 extends K, V1 extends V> LoadingCache<K1, V1> build(CacheLoader<? super K1, V1> var1) {
      this.checkWeightWithWeigher();
      return new LocalCache.LocalLoadingCache<>(this, var1);
   }

   public CacheBuilder<K, V> concurrencyLevel(int var1) {
      int var2 = this.concurrencyLevel;
      boolean var4 = true;
      boolean var3;
      if (var2 == -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3, "concurrency level was already set to %s", var2);
      if (var1 > 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.concurrencyLevel = var1;
      return this;
   }

   public CacheBuilder<K, V> expireAfterAccess(long var1, TimeUnit var3) {
      long var4 = this.expireAfterAccessNanos;
      boolean var7 = true;
      boolean var6;
      if (var4 == -1L) {
         var6 = true;
      } else {
         var6 = false;
      }

      Preconditions.checkState(var6, "expireAfterAccess was already set to %s ns", var4);
      if (var1 >= 0L) {
         var6 = var7;
      } else {
         var6 = false;
      }

      Preconditions.checkArgument(var6, "duration cannot be negative: %s %s", var1, var3);
      this.expireAfterAccessNanos = var3.toNanos(var1);
      return this;
   }

   public CacheBuilder<K, V> expireAfterWrite(long var1, TimeUnit var3) {
      long var6 = this.expireAfterWriteNanos;
      boolean var5 = true;
      boolean var4;
      if (var6 == -1L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkState(var4, "expireAfterWrite was already set to %s ns", var6);
      if (var1 >= 0L) {
         var4 = var5;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "duration cannot be negative: %s %s", var1, var3);
      this.expireAfterWriteNanos = var3.toNanos(var1);
      return this;
   }

   int getConcurrencyLevel() {
      int var2 = this.concurrencyLevel;
      int var1 = var2;
      if (var2 == -1) {
         var1 = 4;
      }

      return var1;
   }

   long getExpireAfterAccessNanos() {
      long var3 = this.expireAfterAccessNanos;
      long var1 = var3;
      if (var3 == -1L) {
         var1 = 0L;
      }

      return var1;
   }

   long getExpireAfterWriteNanos() {
      long var3 = this.expireAfterWriteNanos;
      long var1 = var3;
      if (var3 == -1L) {
         var1 = 0L;
      }

      return var1;
   }

   int getInitialCapacity() {
      int var2 = this.initialCapacity;
      int var1 = var2;
      if (var2 == -1) {
         var1 = 16;
      }

      return var1;
   }

   Equivalence<Object> getKeyEquivalence() {
      return MoreObjects.firstNonNull(this.keyEquivalence, this.getKeyStrength().defaultEquivalence());
   }

   LocalCache.Strength getKeyStrength() {
      return MoreObjects.firstNonNull(this.keyStrength, LocalCache.Strength.STRONG);
   }

   long getMaximumWeight() {
      if (this.expireAfterWriteNanos != 0L && this.expireAfterAccessNanos != 0L) {
         long var1;
         if (this.weigher == null) {
            var1 = this.maximumSize;
         } else {
            var1 = this.maximumWeight;
         }

         return var1;
      } else {
         return 0L;
      }
   }

   long getRefreshNanos() {
      long var3 = this.refreshNanos;
      long var1 = var3;
      if (var3 == -1L) {
         var1 = 0L;
      }

      return var1;
   }

   <K1 extends K, V1 extends V> RemovalListener<K1, V1> getRemovalListener() {
      return MoreObjects.firstNonNull(this.removalListener, CacheBuilder.NullListener.INSTANCE);
   }

   Supplier<? extends AbstractCache.StatsCounter> getStatsCounterSupplier() {
      return this.statsCounterSupplier;
   }

   Ticker getTicker(boolean var1) {
      Ticker var2 = this.ticker;
      if (var2 != null) {
         return var2;
      } else {
         if (var1) {
            var2 = Ticker.systemTicker();
         } else {
            var2 = NULL_TICKER;
         }

         return var2;
      }
   }

   Equivalence<Object> getValueEquivalence() {
      return MoreObjects.firstNonNull(this.valueEquivalence, this.getValueStrength().defaultEquivalence());
   }

   LocalCache.Strength getValueStrength() {
      return MoreObjects.firstNonNull(this.valueStrength, LocalCache.Strength.STRONG);
   }

   <K1 extends K, V1 extends V> Weigher<K1, V1> getWeigher() {
      return MoreObjects.firstNonNull(this.weigher, CacheBuilder.OneWeigher.INSTANCE);
   }

   public CacheBuilder<K, V> initialCapacity(int var1) {
      int var2 = this.initialCapacity;
      boolean var4 = true;
      boolean var3;
      if (var2 == -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3, "initial capacity was already set to %s", var2);
      if (var1 >= 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      this.initialCapacity = var1;
      return this;
   }

   boolean isRecordingStats() {
      boolean var1;
      if (this.statsCounterSupplier == CACHE_STATS_COUNTER) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   CacheBuilder<K, V> keyEquivalence(Equivalence<Object> var1) {
      Equivalence var3 = this.keyEquivalence;
      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2, "key equivalence was already set to %s", var3);
      this.keyEquivalence = Preconditions.checkNotNull(var1);
      return this;
   }

   CacheBuilder<K, V> lenientParsing() {
      this.strictParsing = false;
      return this;
   }

   public CacheBuilder<K, V> maximumSize(long var1) {
      long var3 = this.maximumSize;
      boolean var6 = true;
      boolean var5;
      if (var3 == -1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5, "maximum size was already set to %s", var3);
      var3 = this.maximumWeight;
      if (var3 == -1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5, "maximum weight was already set to %s", var3);
      if (this.weigher == null) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5, "maximum size can not be combined with weigher");
      if (var1 >= 0L) {
         var5 = var6;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "maximum size must not be negative");
      this.maximumSize = var1;
      return this;
   }

   public CacheBuilder<K, V> maximumWeight(long var1) {
      long var3 = this.maximumWeight;
      boolean var6 = true;
      boolean var5;
      if (var3 == -1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5, "maximum weight was already set to %s", var3);
      var3 = this.maximumSize;
      if (var3 == -1L) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5, "maximum size was already set to %s", var3);
      if (var1 >= 0L) {
         var5 = var6;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5, "maximum weight must not be negative");
      this.maximumWeight = var1;
      return this;
   }

   public CacheBuilder<K, V> recordStats() {
      this.statsCounterSupplier = CACHE_STATS_COUNTER;
      return this;
   }

   public CacheBuilder<K, V> refreshAfterWrite(long var1, TimeUnit var3) {
      Preconditions.checkNotNull(var3);
      long var4 = this.refreshNanos;
      boolean var7 = true;
      boolean var6;
      if (var4 == -1L) {
         var6 = true;
      } else {
         var6 = false;
      }

      Preconditions.checkState(var6, "refresh was already set to %s ns", var4);
      if (var1 > 0L) {
         var6 = var7;
      } else {
         var6 = false;
      }

      Preconditions.checkArgument(var6, "duration must be positive: %s %s", var1, var3);
      this.refreshNanos = var3.toNanos(var1);
      return this;
   }

   @CheckReturnValue
   public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> removalListener(RemovalListener<? super K1, ? super V1> var1) {
      boolean var2;
      if (this.removalListener == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      this.removalListener = Preconditions.checkNotNull(var1);
      return this;
   }

   CacheBuilder<K, V> setKeyStrength(LocalCache.Strength var1) {
      LocalCache.Strength var3 = this.keyStrength;
      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2, "Key strength was already set to %s", var3);
      this.keyStrength = Preconditions.checkNotNull(var1);
      return this;
   }

   CacheBuilder<K, V> setValueStrength(LocalCache.Strength var1) {
      LocalCache.Strength var3 = this.valueStrength;
      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2, "Value strength was already set to %s", var3);
      this.valueStrength = Preconditions.checkNotNull(var1);
      return this;
   }

   public CacheBuilder<K, V> softValues() {
      return this.setValueStrength(LocalCache.Strength.SOFT);
   }

   public CacheBuilder<K, V> ticker(Ticker var1) {
      boolean var2;
      if (this.ticker == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      this.ticker = Preconditions.checkNotNull(var1);
      return this;
   }

   @Override
   public String toString() {
      MoreObjects.ToStringHelper var4 = MoreObjects.toStringHelper(this);
      int var1 = this.initialCapacity;
      if (var1 != -1) {
         var4.add("initialCapacity", var1);
      }

      var1 = this.concurrencyLevel;
      if (var1 != -1) {
         var4.add("concurrencyLevel", var1);
      }

      long var2 = this.maximumSize;
      if (var2 != -1L) {
         var4.add("maximumSize", var2);
      }

      var2 = this.maximumWeight;
      if (var2 != -1L) {
         var4.add("maximumWeight", var2);
      }

      var2 = this.expireAfterWriteNanos;
      if (var2 != -1L) {
         StringBuilder var5 = new StringBuilder(22);
         var5.append(var2);
         var5.append("ns");
         var4.add("expireAfterWrite", var5.toString());
      }

      var2 = this.expireAfterAccessNanos;
      if (var2 != -1L) {
         StringBuilder var10 = new StringBuilder(22);
         var10.append(var2);
         var10.append("ns");
         var4.add("expireAfterAccess", var10.toString());
      }

      LocalCache.Strength var11 = this.keyStrength;
      if (var11 != null) {
         var4.add("keyStrength", Ascii.toLowerCase(var11.toString()));
      }

      var11 = this.valueStrength;
      if (var11 != null) {
         var4.add("valueStrength", Ascii.toLowerCase(var11.toString()));
      }

      if (this.keyEquivalence != null) {
         var4.addValue("keyEquivalence");
      }

      if (this.valueEquivalence != null) {
         var4.addValue("valueEquivalence");
      }

      if (this.removalListener != null) {
         var4.addValue("removalListener");
      }

      return var4.toString();
   }

   CacheBuilder<K, V> valueEquivalence(Equivalence<Object> var1) {
      Equivalence var3 = this.valueEquivalence;
      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2, "value equivalence was already set to %s", var3);
      this.valueEquivalence = Preconditions.checkNotNull(var1);
      return this;
   }

   public CacheBuilder<K, V> weakKeys() {
      return this.setKeyStrength(LocalCache.Strength.WEAK);
   }

   public CacheBuilder<K, V> weakValues() {
      return this.setValueStrength(LocalCache.Strength.WEAK);
   }

   public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> weigher(Weigher<? super K1, ? super V1> var1) {
      Weigher var6 = this.weigher;
      boolean var3 = true;
      boolean var2;
      if (var6 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      if (this.strictParsing) {
         long var4 = this.maximumSize;
         if (var4 == -1L) {
            var2 = var3;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "weigher can not be combined with maximum size", var4);
      }

      this.weigher = Preconditions.checkNotNull(var1);
      return this;
   }

   static enum NullListener implements RemovalListener<Object, Object> {
      INSTANCE;
      private static final CacheBuilder.NullListener[] $VALUES = $values();

      @Override
      public void onRemoval(RemovalNotification<Object, Object> var1) {
      }
   }

   static enum OneWeigher implements Weigher<Object, Object> {
      INSTANCE;
      private static final CacheBuilder.OneWeigher[] $VALUES = $values();

      @Override
      public int weigh(Object var1, Object var2) {
         return 1;
      }
   }
}

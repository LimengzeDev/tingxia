package com.google.common.cache;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class CacheBuilderSpec {
   private static final Splitter KEYS_SPLITTER = Splitter.on(',').trimResults();
   private static final Splitter KEY_VALUE_SPLITTER = Splitter.on('=').trimResults();
   private static final ImmutableMap<String, CacheBuilderSpec.ValueParser> VALUE_PARSERS = ImmutableMap.<String, CacheBuilderSpec.ValueParser>builder()
      .put("initialCapacity", new CacheBuilderSpec.InitialCapacityParser())
      .put("maximumSize", new CacheBuilderSpec.MaximumSizeParser())
      .put("maximumWeight", new CacheBuilderSpec.MaximumWeightParser())
      .put("concurrencyLevel", new CacheBuilderSpec.ConcurrencyLevelParser())
      .put("weakKeys", new CacheBuilderSpec.KeyStrengthParser(LocalCache.Strength.WEAK))
      .put("softValues", new CacheBuilderSpec.ValueStrengthParser(LocalCache.Strength.SOFT))
      .put("weakValues", new CacheBuilderSpec.ValueStrengthParser(LocalCache.Strength.WEAK))
      .put("recordStats", new CacheBuilderSpec.RecordStatsParser())
      .put("expireAfterAccess", new CacheBuilderSpec.AccessDurationParser())
      .put("expireAfterWrite", new CacheBuilderSpec.WriteDurationParser())
      .put("refreshAfterWrite", new CacheBuilderSpec.RefreshDurationParser())
      .put("refreshInterval", new CacheBuilderSpec.RefreshDurationParser())
      .build();
   long accessExpirationDuration;
   @CheckForNull
   TimeUnit accessExpirationTimeUnit;
   @CheckForNull
   Integer concurrencyLevel;
   @CheckForNull
   Integer initialCapacity;
   @CheckForNull
   LocalCache.Strength keyStrength;
   @CheckForNull
   Long maximumSize;
   @CheckForNull
   Long maximumWeight;
   @CheckForNull
   Boolean recordStats;
   long refreshDuration;
   @CheckForNull
   TimeUnit refreshTimeUnit;
   private final String specification;
   @CheckForNull
   LocalCache.Strength valueStrength;
   long writeExpirationDuration;
   @CheckForNull
   TimeUnit writeExpirationTimeUnit;

   private CacheBuilderSpec(String var1) {
      this.specification = var1;
   }

   public static CacheBuilderSpec disableCaching() {
      return parse("maximumSize=0");
   }

   @CheckForNull
   private static Long durationInNanos(long var0, @CheckForNull TimeUnit var2) {
      Long var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.toNanos(var0);
      }

      return var3;
   }

   private static String format(String var0, Object... var1) {
      return String.format(Locale.ROOT, var0, var1);
   }

   public static CacheBuilderSpec parse(String var0) {
      CacheBuilderSpec var4 = new CacheBuilderSpec(var0);
      if (!var0.isEmpty()) {
         for (String var6 : KEYS_SPLITTER.split(var0)) {
            ImmutableList var8 = ImmutableList.copyOf(KEY_VALUE_SPLITTER.split(var6));
            Preconditions.checkArgument(var8.isEmpty() ^ true, "blank key-value pair");
            int var1 = var8.size();
            boolean var3 = false;
            boolean var2;
            if (var1 <= 2) {
               var2 = true;
            } else {
               var2 = false;
            }

            Preconditions.checkArgument(var2, "key-value pair %s with more than one equals sign", var6);
            String var7 = (String)var8.get(0);
            CacheBuilderSpec.ValueParser var11 = VALUE_PARSERS.get(var7);
            var2 = var3;
            if (var11 != null) {
               var2 = true;
            }

            Preconditions.checkArgument(var2, "unknown key %s", var7);
            if (var8.size() == 1) {
               var0 = null;
            } else {
               var0 = (String)var8.get(1);
            }

            var11.parse(var4, var7, var0);
         }
      }

      return var4;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof CacheBuilderSpec)) {
         return false;
      } else {
         var1 = var1;
         if (!Objects.equal(this.initialCapacity, var1.initialCapacity)
            || !Objects.equal(this.maximumSize, var1.maximumSize)
            || !Objects.equal(this.maximumWeight, var1.maximumWeight)
            || !Objects.equal(this.concurrencyLevel, var1.concurrencyLevel)
            || !Objects.equal(this.keyStrength, var1.keyStrength)
            || !Objects.equal(this.valueStrength, var1.valueStrength)
            || !Objects.equal(this.recordStats, var1.recordStats)
            || !Objects.equal(
               durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit),
               durationInNanos(var1.writeExpirationDuration, var1.writeExpirationTimeUnit)
            )
            || !Objects.equal(
               durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit),
               durationInNanos(var1.accessExpirationDuration, var1.accessExpirationTimeUnit)
            )
            || !Objects.equal(durationInNanos(this.refreshDuration, this.refreshTimeUnit), durationInNanos(var1.refreshDuration, var1.refreshTimeUnit))) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(
         this.initialCapacity,
         this.maximumSize,
         this.maximumWeight,
         this.concurrencyLevel,
         this.keyStrength,
         this.valueStrength,
         this.recordStats,
         durationInNanos(this.writeExpirationDuration, this.writeExpirationTimeUnit),
         durationInNanos(this.accessExpirationDuration, this.accessExpirationTimeUnit),
         durationInNanos(this.refreshDuration, this.refreshTimeUnit)
      );
   }

   CacheBuilder<Object, Object> toCacheBuilder() {
      CacheBuilder var2 = CacheBuilder.newBuilder();
      Integer var3 = this.initialCapacity;
      if (var3 != null) {
         var2.initialCapacity(var3);
      }

      Long var4 = this.maximumSize;
      if (var4 != null) {
         var2.maximumSize(var4);
      }

      Long var5 = this.maximumWeight;
      if (var5 != null) {
         var2.maximumWeight(var5);
      }

      var3 = this.concurrencyLevel;
      if (var3 != null) {
         var2.concurrencyLevel(var3);
      }

      if (this.keyStrength != null) {
         if (<unrepresentable>.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.keyStrength.ordinal()] != 1) {
            throw new AssertionError();
         }

         var2.weakKeys();
      }

      if (this.valueStrength != null) {
         int var1 = <unrepresentable>.$SwitchMap$com$google$common$cache$LocalCache$Strength[this.valueStrength.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               throw new AssertionError();
            }

            var2.softValues();
         } else {
            var2.weakValues();
         }
      }

      Boolean var7 = this.recordStats;
      if (var7 != null && var7) {
         var2.recordStats();
      }

      TimeUnit var8 = this.writeExpirationTimeUnit;
      if (var8 != null) {
         var2.expireAfterWrite(this.writeExpirationDuration, var8);
      }

      TimeUnit var9 = this.accessExpirationTimeUnit;
      if (var9 != null) {
         var2.expireAfterAccess(this.accessExpirationDuration, var9);
      }

      TimeUnit var10 = this.refreshTimeUnit;
      if (var10 != null) {
         var2.refreshAfterWrite(this.refreshDuration, var10);
      }

      return var2;
   }

   public String toParsableString() {
      return this.specification;
   }

   @Override
   public String toString() {
      return MoreObjects.toStringHelper(this).addValue(this.toParsableString()).toString();
   }

   static class AccessDurationParser extends CacheBuilderSpec.DurationParser {
      @Override
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.accessExpirationTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "expireAfterAccess already set");
         var1.accessExpirationDuration = var2;
         var1.accessExpirationTimeUnit = var4;
      }
   }

   static class ConcurrencyLevelParser extends CacheBuilderSpec.IntegerParser {
      @Override
      protected void parseInteger(CacheBuilderSpec var1, int var2) {
         boolean var3;
         if (var1.concurrencyLevel == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "concurrency level was already set to ", var1.concurrencyLevel);
         var1.concurrencyLevel = var2;
      }
   }

   abstract static class DurationParser implements CacheBuilderSpec.ValueParser {
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void parse(CacheBuilderSpec var1, String var2, @CheckForNull String var3) {
         if (!Strings.isNullOrEmpty(var3)) {
            char var4;
            try {
               var4 = var3.charAt(var3.length() - 1);
            } catch (NumberFormatException var12) {
               boolean var10001 = false;
               throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
            }

            TimeUnit var5;
            if (var4 != 'd') {
               if (var4 != 'h') {
                  if (var4 != 'm') {
                     if (var4 != 's') {
                        try {
                           IllegalArgumentException var14 = new IllegalArgumentException(
                              CacheBuilderSpec.format("key %s invalid unit: was %s, must end with one of [dhms]", var2, var3)
                           );
                           throw var14;
                        } catch (NumberFormatException var6) {
                           boolean var16 = false;
                           throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                        }
                     }

                     try {
                        var5 = TimeUnit.SECONDS;
                     } catch (NumberFormatException var11) {
                        boolean var15 = false;
                        throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                     }
                  } else {
                     try {
                        var5 = TimeUnit.MINUTES;
                     } catch (NumberFormatException var10) {
                        boolean var17 = false;
                        throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                     }
                  }
               } else {
                  try {
                     var5 = TimeUnit.HOURS;
                  } catch (NumberFormatException var9) {
                     boolean var18 = false;
                     throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
                  }
               }
            } else {
               try {
                  var5 = TimeUnit.DAYS;
               } catch (NumberFormatException var8) {
                  boolean var19 = false;
                  throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
               }
            }

            try {
               this.parseDuration(var1, Long.parseLong(var3.substring(0, var3.length() - 1)), var5);
            } catch (NumberFormatException var7) {
               boolean var20 = false;
               throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3));
            }
         } else {
            StringBuilder var13 = new StringBuilder(String.valueOf(var2).length() + 21);
            var13.append("value of key ");
            var13.append(var2);
            var13.append(" omitted");
            throw new IllegalArgumentException(var13.toString());
         }
      }

      protected abstract void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4);
   }

   static class InitialCapacityParser extends CacheBuilderSpec.IntegerParser {
      @Override
      protected void parseInteger(CacheBuilderSpec var1, int var2) {
         boolean var3;
         if (var1.initialCapacity == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkArgument(var3, "initial capacity was already set to ", var1.initialCapacity);
         var1.initialCapacity = var2;
      }
   }

   abstract static class IntegerParser implements CacheBuilderSpec.ValueParser {
      @Override
      public void parse(CacheBuilderSpec var1, String var2, String var3) {
         if (!Strings.isNullOrEmpty(var3)) {
            try {
               this.parseInteger(var1, Integer.parseInt(var3));
            } catch (NumberFormatException var4) {
               throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3), var4);
            }
         } else {
            StringBuilder var5 = new StringBuilder(String.valueOf(var2).length() + 21);
            var5.append("value of key ");
            var5.append(var2);
            var5.append(" omitted");
            throw new IllegalArgumentException(var5.toString());
         }
      }

      protected abstract void parseInteger(CacheBuilderSpec var1, int var2);
   }

   static class KeyStrengthParser implements CacheBuilderSpec.ValueParser {
      private final LocalCache.Strength strength;

      public KeyStrengthParser(LocalCache.Strength var1) {
         this.strength = var1;
      }

      @Override
      public void parse(CacheBuilderSpec var1, String var2, @CheckForNull String var3) {
         boolean var5 = true;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "key %s does not take values", var2);
         if (var1.keyStrength == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "%s was already set to %s", var2, var1.keyStrength);
         var1.keyStrength = this.strength;
      }
   }

   abstract static class LongParser implements CacheBuilderSpec.ValueParser {
      @Override
      public void parse(CacheBuilderSpec var1, String var2, String var3) {
         if (!Strings.isNullOrEmpty(var3)) {
            try {
               this.parseLong(var1, Long.parseLong(var3));
            } catch (NumberFormatException var4) {
               throw new IllegalArgumentException(CacheBuilderSpec.format("key %s value set to %s, must be integer", var2, var3), var4);
            }
         } else {
            StringBuilder var5 = new StringBuilder(String.valueOf(var2).length() + 21);
            var5.append("value of key ");
            var5.append(var2);
            var5.append(" omitted");
            throw new IllegalArgumentException(var5.toString());
         }
      }

      protected abstract void parseLong(CacheBuilderSpec var1, long var2);
   }

   static class MaximumSizeParser extends CacheBuilderSpec.LongParser {
      @Override
      protected void parseLong(CacheBuilderSpec var1, long var2) {
         Long var6 = var1.maximumSize;
         boolean var5 = true;
         boolean var4;
         if (var6 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum size was already set to ", var1.maximumSize);
         if (var1.maximumWeight == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum weight was already set to ", var1.maximumWeight);
         var1.maximumSize = var2;
      }
   }

   static class MaximumWeightParser extends CacheBuilderSpec.LongParser {
      @Override
      protected void parseLong(CacheBuilderSpec var1, long var2) {
         Long var6 = var1.maximumWeight;
         boolean var5 = true;
         boolean var4;
         if (var6 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum weight was already set to ", var1.maximumWeight);
         if (var1.maximumSize == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "maximum size was already set to ", var1.maximumSize);
         var1.maximumWeight = var2;
      }
   }

   static class RecordStatsParser implements CacheBuilderSpec.ValueParser {
      @Override
      public void parse(CacheBuilderSpec var1, String var2, @CheckForNull String var3) {
         boolean var5 = false;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "recordStats does not take values");
         var4 = var5;
         if (var1.recordStats == null) {
            var4 = true;
         }

         Preconditions.checkArgument(var4, "recordStats already set");
         var1.recordStats = true;
      }
   }

   static class RefreshDurationParser extends CacheBuilderSpec.DurationParser {
      @Override
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.refreshTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "refreshAfterWrite already set");
         var1.refreshDuration = var2;
         var1.refreshTimeUnit = var4;
      }
   }

   private interface ValueParser {
      void parse(CacheBuilderSpec var1, String var2, @CheckForNull String var3);
   }

   static class ValueStrengthParser implements CacheBuilderSpec.ValueParser {
      private final LocalCache.Strength strength;

      public ValueStrengthParser(LocalCache.Strength var1) {
         this.strength = var1;
      }

      @Override
      public void parse(CacheBuilderSpec var1, String var2, @CheckForNull String var3) {
         boolean var5 = true;
         boolean var4;
         if (var3 == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "key %s does not take values", var2);
         if (var1.valueStrength == null) {
            var4 = var5;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "%s was already set to %s", var2, var1.valueStrength);
         var1.valueStrength = this.strength;
      }
   }

   static class WriteDurationParser extends CacheBuilderSpec.DurationParser {
      @Override
      protected void parseDuration(CacheBuilderSpec var1, long var2, TimeUnit var4) {
         boolean var5;
         if (var1.writeExpirationTimeUnit == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "expireAfterWrite already set");
         var1.writeExpirationDuration = var2;
         var1.writeExpirationTimeUnit = var4;
      }
   }
}

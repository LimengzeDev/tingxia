package okhttp3

import java.time.Instant
import java.util.ArrayList
import java.util.Arrays
import java.util.Collections
import java.util.Date
import java.util.Locale
import java.util.Objects
import java.util.TreeMap
import java.util.TreeSet
import java.util.Map.Entry
import kotlin.jvm.internal.ArrayIteratorKt
import kotlin.jvm.internal.StringCompanionObject
import kotlin.jvm.internal.markers.KMappedMarker
import okhttp3.internal.Util
import okhttp3.internal.http.DatesKt

class Headers private constructor(vararg namesAndValues: Any) : java.lang.Iterable<Pair<? extends java.lang.String, ? extends java.lang.String>>, KMappedMarker {
   @JvmStatic
   public Headers.Companion Companion = new Headers.Companion(null);
   private java.lang.String[] namesAndValues;

   private final val namesAndValues: Array<String>
   public final val size: Int
      public final get() {
         return this.namesAndValues.length / 2;
      }


   init {
      this.namesAndValues = var1;
   }

   @JvmStatic
   fun of(var0: MutableMap<java.lang.String, java.lang.String>): Headers {
      return Companion.of(var0);
   }

   @JvmStatic
   fun of(vararg var0: java.lang.String): Headers {
      return Companion.of(var0);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = []))
   public fun size(): Int {
      return this.size();
   }

   public fun byteCount(): Long {
      var var3: Long = (long)(this.namesAndValues.length * 2);
      var var2: Int = this.namesAndValues.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3 += (long)this.namesAndValues[var1].length();
      }

      return var3;
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is Headers && Arrays.equals((Object[])this.namesAndValues, (Object[])(var1 as Headers).namesAndValues)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public operator fun get(name: String): String? {
      return Headers.Companion.access$get(Companion, this.namesAndValues, var1);
   }

   public fun getDate(name: String): Date? {
      var1 = this.get(var1);
      var var3: Date;
      if (var1 != null) {
         var3 = DatesKt.toHttpDateOrNull(var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   public fun getInstant(name: String): Instant? {
      var var2: Date = this.getDate(var1);
      var var3: Instant;
      if (var2 != null) {
         var3 = var2.toInstant();
      } else {
         var3 = null;
      }

      return var3;
   }

   public override fun hashCode(): Int {
      return Arrays.hashCode((Object[])this.namesAndValues);
   }

   public override operator fun iterator(): Iterator<Pair<String, String>> {
      var var2: Int = this.size();
      var var3: Array<Pair> = new Pair[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = TuplesKt.to(this.name(var1), this.value(var1));
      }

      return ArrayIteratorKt.iterator(var3);
   }

   public fun name(index: Int): String {
      return this.namesAndValues[var1 * 2];
   }

   public fun names(): Set<String> {
      var var3: TreeSet = new TreeSet<>(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
      var var2: Int = this.size();

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(this.name(var1));
      }

      var var4: java.util.Set = Collections.unmodifiableSet(var3);
      return var4;
   }

   public fun newBuilder(): okhttp3.Headers.Builder {
      var var1: Headers.Builder = new Headers.Builder();
      CollectionsKt.addAll(var1.getNamesAndValues$okhttp(), this.namesAndValues);
      return var1;
   }

   public fun toMultimap(): Map<String, List<String>> {
      var var5: TreeMap = new TreeMap<>(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
      var var2: Int = this.size();

      for (int var1 = 0; var1 < var2; var1++) {
         var var4: java.lang.String = this.name(var1);
         var var3: Locale = Locale.US;
         Objects.requireNonNull(var4, "null cannot be cast to non-null type java.lang.String");
         var var6: java.lang.String = var4.toLowerCase(var3);
         var var8: java.util.List = var5.get(var6) as java.util.List;
         var var7: java.util.List = var8;
         if (var8 == null) {
            var7 = new ArrayList(2);
            var5.put(var6, var7);
         }

         var7.add(this.value(var1));
      }

      return var5;
   }

   public override fun toString(): String {
      var var4: StringBuilder = new StringBuilder();
      var var2: Int = this.size();

      for (int var1 = 0; var1 < var2; var1++) {
         var var5: java.lang.String = this.name(var1);
         var var3: java.lang.String = this.value(var1);
         var4.append(var5);
         var4.append(": ");
         if (Util.isSensitiveHeader(var5)) {
            var3 = "██";
         }

         var4.append(var3);
         var4.append("\n");
      }

      var var6: java.lang.String = var4.toString();
      return var6;
   }

   public fun value(index: Int): String {
      return this.namesAndValues[var1 * 2 + 1];
   }

   public fun values(name: String): List<String> {
      var var4: java.util.List = null as java.util.List;
      var var3: Int = this.size();
      var var2: Int = 0;

      while (var2 < var3) {
         var var5: java.util.List = var4;
         if (StringsKt.equals(var1, this.name(var2), true)) {
            var5 = var4;
            if (var4 == null) {
               var5 = new ArrayList(2);
            }

            var5.add(this.value(var2));
         }

         var2++;
         var4 = var5;
      }

      var var6: java.util.List;
      if (var4 != null) {
         var6 = Collections.unmodifiableList(var4);
      } else {
         var6 = CollectionsKt.emptyList();
      }

      return var6;
   }

   class Builder {
      internal final val namesAndValues: MutableList<String> = (new ArrayList(20)) as java.util.List


      public fun add(line: String): okhttp3.Headers.Builder {
         var var4: Headers.Builder = this;
         var var3: Int = StringsKt.indexOf$default(var1, ':', 0, false, 6, null);
         var var2: Boolean;
         if (var3 != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            var var5: java.lang.String = var1.substring(0, var3);
            Objects.requireNonNull(var5, "null cannot be cast to non-null type kotlin.CharSequence");
            var5 = StringsKt.trim(var5).toString();
            var1 = var1.substring(var3 + 1);
            var4.add(var5, var1);
            return var4;
         } else {
            var var7: StringBuilder = new StringBuilder();
            var7.append("Unexpected header: ");
            var7.append(var1);
            throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun add(name: String, value: String): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         Headers.Companion.access$checkName(Headers.Companion, var1);
         Headers.Companion.access$checkValue(Headers.Companion, var2, var1);
         var3.addLenient$okhttp(var1, var2);
         return var3;
      }

      public fun add(name: String, value: Instant): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         this.add(var1, new Date(var2.toEpochMilli()));
         return var3;
      }

      public fun add(name: String, value: Date): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         this.add(var1, DatesKt.toHttpDateString(var2));
         return var3;
      }

      public fun addAll(headers: Headers): okhttp3.Headers.Builder {
         var var4: Headers.Builder = this;
         var var3: Int = var1.size();

         for (int var2 = 0; var2 < var3; var2++) {
            var4.addLenient$okhttp(var1.name(var2), var1.value(var2));
         }

         return var4;
      }

      internal fun addLenient(line: String): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         var var2: Int = StringsKt.indexOf$default(var1, ':', 1, false, 4, null);
         if (var2 != -1) {
            var var4: java.lang.String = var1.substring(0, var2);
            var1 = var1.substring(var2 + 1);
            var3.addLenient$okhttp(var4, var1);
         } else if (var1.charAt(0) == ':') {
            var1 = var1.substring(1);
            var3.addLenient$okhttp("", var1);
         } else {
            var3.addLenient$okhttp("", var1);
         }

         return var3;
      }

      internal fun addLenient(name: String, value: String): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         this.namesAndValues.add(var1);
         var3.namesAndValues.add(StringsKt.trim(var2).toString());
         return var3;
      }

      public fun addUnsafeNonAscii(name: String, value: String): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         Headers.Companion.access$checkName(Headers.Companion, var1);
         var3.addLenient$okhttp(var1, var2);
         return var3;
      }

      public fun build(): Headers {
         var var1: Array<Any> = this.namesAndValues.toArray(new java.lang.String[0]);
         Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.Array<T>");
         return new Headers(var1 as java.lang.String[], null);
      }

      public operator fun get(name: String): String? {
         var var5: IntProgression = RangesKt.step(RangesKt.downTo(this.namesAndValues.size() - 2, 0), 2);
         var var2: Int = var5.getFirst();
         var var4: Int = var5.getLast();
         var var3: Int = var5.getStep();
         if (if (var3 >= 0) var2 <= var4 else var2 >= var4) {
            while (true) {
               if (StringsKt.equals(var1, this.namesAndValues.get(var2), true)) {
                  return this.namesAndValues.get(var2 + 1);
               }

               if (var2 == var4) {
                  break;
               }

               var2 += var3;
            }
         }

         return null;
      }

      public fun removeAll(name: String): okhttp3.Headers.Builder {
         var var4: Headers.Builder = this;
         var var2: Int = 0;

         while (var2 < var4.namesAndValues.size()) {
            var var3: Int = var2;
            if (StringsKt.equals(var1, var4.namesAndValues.get(var2), true)) {
               var4.namesAndValues.remove(var2);
               var4.namesAndValues.remove(var2);
               var3 = var2 - 2;
            }

            var2 = var3 + 2;
         }

         return var4;
      }

      public operator fun set(name: String, value: String): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         Headers.Companion.access$checkName(Headers.Companion, var1);
         Headers.Companion.access$checkValue(Headers.Companion, var2, var1);
         var3.removeAll(var1);
         var3.addLenient$okhttp(var1, var2);
         return var3;
      }

      public operator fun set(name: String, value: Instant): okhttp3.Headers.Builder {
         return this.set(var1, new Date(var2.toEpochMilli()));
      }

      public operator fun set(name: String, value: Date): okhttp3.Headers.Builder {
         var var3: Headers.Builder = this;
         this.set(var1, DatesKt.toHttpDateString(var2));
         return var3;
      }
   }

   companion object Companion private constructor() {
      private fun checkName(name: String) {
         var var6: java.lang.CharSequence = var1;
         var var2: Boolean;
         if (var1.length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw (new IllegalArgumentException("name is empty".toString())) as java.lang.Throwable;
         } else {
            var var4: Int = var6.length();

            for (int var7 = 0; var7 < var4; var7++) {
               var var5: Char = var1.charAt(var7);
               var var3: Boolean;
               if ('!' <= var5 && '~' >= var5) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw (
                     new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(var5), var7, var1).toString())
                  ) as java.lang.Throwable;
               }
            }
         }
      }

      private fun checkValue(value: String, name: String) {
         var var5: Int = var1.length();

         for (int var3 = 0; var3 < var5; var3++) {
            var var6: Char = var1.charAt(var3);
            var var4: Boolean;
            if (var6 == '\t' || ' ' <= var6 && '~' >= var6) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               var var7: StringBuilder = new StringBuilder();
               var7.append(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(var6), var3, var2));
               if (Util.isSensitiveHeader(var2)) {
                  var1 = "";
               } else {
                  var var9: StringBuilder = new StringBuilder();
                  var9.append(": ");
                  var9.append(var1);
                  var1 = var9.toString();
               }

               var7.append(var1);
               throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
            }
         }
      }

      private fun get(namesAndValues: Array<String>, name: String): String? {
         var var6: IntProgression = RangesKt.step(RangesKt.downTo(var1.length - 2, 0), 2);
         var var3: Int = var6.getFirst();
         var var5: Int = var6.getLast();
         var var4: Int = var6.getStep();
         if (if (var4 >= 0) var3 <= var5 else var3 >= var5) {
            while (true) {
               if (StringsKt.equals(var2, var1[var3], true)) {
                  return var1[var3 + 1];
               }

               if (var3 == var5) {
                  break;
               }

               var3 += var4;
            }
         }

         return null;
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "function moved to extension", replaceWith = @ReplaceWith(expression = "headers.toHeaders()", imports = []))
      public fun of(headers: Map<String, String>): Headers {
         return this.of(var1);
      }

      @Deprecated(level = DeprecationLevel.ERROR, message = "function name changed", replaceWith = @ReplaceWith(expression = "headersOf(*namesAndValues)", imports = []))
      public fun of(vararg namesAndValues: String): Headers {
         return this.of(Arrays.copyOf(var1, var1.length));
      }

      public fun Map<String, String>.toHeaders(): Headers {
         var var3: Array<java.lang.String> = new java.lang.String[var1.size() * 2];
         var var7: java.util.Iterator = var1.entrySet().iterator();

         for (int var2 = 0; var7.hasNext(); var2 += 2) {
            var var5: Entry = var7.next() as Entry;
            var var4: java.lang.String = var5.getKey() as java.lang.String;
            var var9: java.lang.String = var5.getValue() as java.lang.String;
            Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.CharSequence");
            var4 = StringsKt.trim(var4).toString();
            Objects.requireNonNull(var9, "null cannot be cast to non-null type kotlin.CharSequence");
            var var10: java.lang.String = StringsKt.trim(var9).toString();
            var var6: Headers.Companion = this;
            this.checkName(var4);
            var6.checkValue(var10, var4);
            var3[var2] = var4;
            var3[var2 + 1] = var10;
         }

         return new Headers(var3, null);
      }

      public fun headersOf(vararg namesAndValues: String): Headers {
         var var2: Boolean;
         if (var1.length % 2 == 0) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         if (!var2) {
            throw (new IllegalArgumentException("Expected alternating header names and values".toString())) as java.lang.Throwable;
         } else {
            var var8: Any = var1.clone();
            Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            var var9: Array<java.lang.String> = var8 as java.lang.String[];
            var var4: Int = (var8 as java.lang.String[]).length;

            for (int var10 = 0; var10 < var4; var10++) {
               var var3: Boolean;
               if (var9[var10] != null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw (new IllegalArgumentException("Headers cannot be null".toString())) as java.lang.Throwable;
               }

               var var5: java.lang.String = var9[var10];
               Objects.requireNonNull(var9[var10], "null cannot be cast to non-null type kotlin.CharSequence");
               var9[var10] = StringsKt.trim(var5).toString();
            }

            var var14: IntProgression = RangesKt.step(ArraysKt.getIndices(var9), 2);
            var2 = var14.getFirst();
            var4 = var14.getLast();
            var var12: Int = var14.getStep();
            if (if (var12 >= 0) var2 <= var4 else var2 >= var4) {
               while (true) {
                  var var6: java.lang.String = var9[var2];
                  var var15: java.lang.String = var9[var2 + 1];
                  var var7: Headers.Companion = this;
                  this.checkName(var6);
                  var7.checkValue(var15, var6);
                  if (var2 == var4) {
                     break;
                  }

                  var2 += var12;
               }
            }

            return new Headers(var9, null);
         }
      }
   }
}

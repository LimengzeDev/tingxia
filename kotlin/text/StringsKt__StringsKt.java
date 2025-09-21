package kotlin.text

import java.util.ArrayList
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2

// $VF: Class flags could not be determined
internal class StringsKt__StringsKt : StringsKt__StringsJVMKt {
   public final val indices: IntRange
      public final get() {
         return new IntRange(0, var0.length() - 1);
      }

   public final val lastIndex: Int
      public final get() {
         return var0.length() - 1;
      }


   open fun StringsKt__StringsKt() {
   }

   @JvmStatic
   public fun CharSequence.commonPrefixWith(other: CharSequence, ignoreCase: Boolean): String {
      label28: {
         var var4: Int = Math.min(var0.length(), var1.length());
         var var3: Int = 0;

         while (var3 < var4 && CharsKt.equals(var0.charAt(var3), var1.charAt(var3), var2)) {
            var3++;
         }

         return if (!StringsKt.hasSurrogatePairAt(var0, var3 - 1) && !StringsKt.hasSurrogatePairAt(var1, var3 - 1))
            var0.subSequence(0, var3).toString()
            else
            var0.subSequence(0, var3 - 1).toString();
      }
   }

   @JvmStatic
   public fun CharSequence.commonSuffixWith(other: CharSequence, ignoreCase: Boolean): String {
      label28: {
         var var5: Int = var0.length();
         var var6: Int = var1.length();
         var var4: Int = Math.min(var5, var6);
         var var3: Int = 0;

         while (var3 < var4 && CharsKt.equals(var0.charAt(var5 - var3 - 1), var1.charAt(var6 - var3 - 1), var2)) {
            var3++;
         }

         return if (!StringsKt.hasSurrogatePairAt(var0, var5 - var3 - 1) && !StringsKt.hasSurrogatePairAt(var1, var6 - var3 - 1))
            var0.subSequence(var5 - var3, var5).toString()
            else
            var0.subSequence(var5 - (var3 - 1), var5).toString();
      }
   }

   @JvmStatic
   public operator fun CharSequence.contains(char: Char, ignoreCase: Boolean): Boolean {
      if (StringsKt.indexOf$default(var0, var1, 0, var2, 2, null) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public operator fun CharSequence.contains(other: CharSequence, ignoreCase: Boolean): Boolean {
      if (var1 is java.lang.String) {
         if (StringsKt.indexOf$default(var0, var1 as java.lang.String, 0, var2, 2, null) >= 0) {
            return true;
         }
      } else if (indexOf$StringsKt__StringsKt$default(var0, var1, 0, var0.length(), var2, false, 16, null) >= 0) {
         return true;
      }

      return false;
   }

   @JvmStatic
   public inline operator fun CharSequence.contains(regex: Regex): Boolean {
      return var1.containsMatchIn(var0);
   }

   @JvmStatic
   internal fun CharSequence?.contentEqualsIgnoreCaseImpl(other: CharSequence?): Boolean {
      if (var0 is java.lang.String && var1 is java.lang.String) {
         return StringsKt.equals(var0 as java.lang.String, var1 as java.lang.String, true);
      } else if (var0 === var1) {
         return true;
      } else if (var0 != null && var1 != null && var0.length() == var1.length()) {
         var var3: Int = var0.length();

         for (int var2 = 0; var2 < var3; var2++) {
            if (!CharsKt.equals(var0.charAt(var2), var1.charAt(var2), true)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   internal fun CharSequence?.contentEqualsImpl(other: CharSequence?): Boolean {
      if (var0 is java.lang.String && var1 is java.lang.String) {
         return var0 == var1;
      } else if (var0 === var1) {
         return true;
      } else if (var0 != null && var1 != null && var0.length() == var1.length()) {
         var var3: Int = var0.length();

         for (int var2 = 0; var2 < var3; var2++) {
            if (var0.charAt(var2) != var1.charAt(var2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   public fun CharSequence.endsWith(char: Char, ignoreCase: Boolean): Boolean {
      if (var0.length() > 0 && CharsKt.equals(var0.charAt(StringsKt.getLastIndex(var0)), var1, var2)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.endsWith(suffix: CharSequence, ignoreCase: Boolean): Boolean {
      return if (!var2 && var0 is java.lang.String && var1 is java.lang.String)
         StringsKt.endsWith$default(var0 as java.lang.String, var1 as java.lang.String, false, 2, null)
         else
         StringsKt.regionMatchesImpl(var0, var0.length() - var1.length(), var1, 0, var1.length(), var2);
   }

   @JvmStatic
   public fun CharSequence.findAnyOf(strings: Collection<String>, startIndex: Int, ignoreCase: Boolean): Pair<Int, String>? {
      return findAnyOf$StringsKt__StringsKt(var0, var1, var2, var3, false);
   }

   @JvmStatic
   private fun CharSequence.findAnyOf(strings: Collection<String>, startIndex: Int, ignoreCase: Boolean, last: Boolean): Pair<Int, String>? {
      if (!var3 && var1.size() == 1) {
         var var12: java.lang.String = CollectionsKt.single(var1);
         if (!var4) {
            var2 = StringsKt.indexOf$default(var0, var12, var2, false, 4, null);
         } else {
            var2 = StringsKt.lastIndexOf$default(var0, var12, var2, false, 4, null);
         }

         var var11: Pair;
         if (var2 < 0) {
            var11 = null;
         } else {
            var11 = TuplesKt.to(var2, var12);
         }

         return var11;
      } else {
         var var19: IntProgression;
         if (!var4) {
            var19 = new IntRange(RangesKt.coerceAtLeast(var2, 0), var0.length());
         } else {
            var19 = RangesKt.downTo(RangesKt.coerceAtMost(var2, StringsKt.getLastIndex(var0)), 0);
         }

         if (var0 is java.lang.String) {
            var var6: Int;
            var var7: Int;
            label103: {
               var var5: Int = var19.getFirst();
               var7 = var19.getLast();
               var6 = var19.getStep();
               if (var6 > 0) {
                  var2 = var5;
                  if (var5 <= var7) {
                     break label103;
                  }
               }

               if (var6 >= 0 || var7 > var5) {
                  return null;
               }

               var2 = var5;
            }

            while (true) {
               var var9: java.util.Iterator = var1.iterator();

               do {
                  if (!var9.hasNext()) {
                     var20 = null;
                     break;
                  }

                  var20 = var9.next();
               } while (!StringsKt.regionMatches((java.lang.String)var20, 0, (java.lang.String)var0, var2, ((java.lang.String)var20).length(), var3));

               var var21: java.lang.String = var20 as java.lang.String;
               if (var20 as java.lang.String != null) {
                  return TuplesKt.to(var2, var21);
               }

               if (var2 == var7) {
                  break;
               }

               var2 += var6;
            }
         } else {
            var var17: Int;
            var var18: Int;
            label105: {
               var var16: Int = var19.getFirst();
               var17 = var19.getLast();
               var18 = var19.getStep();
               if (var18 > 0) {
                  var2 = var16;
                  if (var16 <= var17) {
                     break label105;
                  }
               }

               if (var18 >= 0 || var17 > var16) {
                  return null;
               }

               var2 = var16;
            }

            while (true) {
               var var25: java.util.Iterator = var1.iterator();

               do {
                  if (!var25.hasNext()) {
                     var22 = null;
                     break;
                  }

                  var22 = var25.next();
               } while (!StringsKt.regionMatchesImpl((java.lang.String)var22, 0, var0, var2, ((java.lang.String)var22).length(), var3));

               var var23: java.lang.String = var22 as java.lang.String;
               if (var22 as java.lang.String != null) {
                  return TuplesKt.to(var2, var23);
               }

               if (var2 == var17) {
                  break;
               }

               var2 += var18;
            }
         }

         return null;
      }
   }

   @JvmStatic
   public fun CharSequence.findLastAnyOf(strings: Collection<String>, startIndex: Int, ignoreCase: Boolean): Pair<Int, String>? {
      return findAnyOf$StringsKt__StringsKt(var0, var1, var2, var3, true);
   }

   @JvmStatic
   public fun CharSequence.hasSurrogatePairAt(index: Int): Boolean {
      var var2: Int = var0.length();
      var var3: Boolean = false;
      if (new IntRange(0, var2 - 2).contains(var1)) {
         var3 = false;
         if (Character.isHighSurrogate(var0.charAt(var1))) {
            var3 = false;
            if (Character.isLowSurrogate(var0.charAt(var1 + 1))) {
               var3 = true;
            }
         }
      }

      return var3;
   }

   @JvmStatic
   public inline fun <C, R> C.ifBlank(defaultValue: () -> R): R where C : CharSequence, C : R {
      var var2: Any = var0;
      if (StringsKt.isBlank(var0)) {
         var2 = var1.invoke();
      }

      return (R)var2;
   }

   @JvmStatic
   public inline fun <C, R> C.ifEmpty(defaultValue: () -> R): R where C : CharSequence, C : R {
      var var2: Boolean;
      if (var0.length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var0 = var1.invoke();
      }

      return (R)var0;
   }

   @JvmStatic
   public fun CharSequence.indexOf(char: Char, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var0 is java.lang.String) {
         var2 = (var0 as java.lang.String).indexOf(var1, var2);
      } else {
         var2 = StringsKt.indexOfAny(var0, new char[]{var1}, var2, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.indexOf(string: String, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var0 is java.lang.String) {
         var2 = (var0 as java.lang.String).indexOf(var1, var2);
      } else {
         var2 = indexOf$StringsKt__StringsKt$default(var0, var1, var2, var0.length(), var3, false, 16, null);
      }

      return var2;
   }

   @JvmStatic
   private fun CharSequence.indexOf(other: CharSequence, startIndex: Int, endIndex: Int, ignoreCase: Boolean, last: Boolean): Int {
      var var8: IntProgression;
      if (!var5) {
         var8 = new IntRange(RangesKt.coerceAtLeast(var2, 0), RangesKt.coerceAtMost(var3, var0.length()));
      } else {
         var8 = RangesKt.downTo(RangesKt.coerceAtMost(var2, StringsKt.getLastIndex(var0)), RangesKt.coerceAtLeast(var3, 0));
      }

      if (var0 is java.lang.String && var1 is java.lang.String) {
         var var13: Int;
         var var14: Int;
         label67: {
            var3 = var8.getFirst();
            var13 = var8.getLast();
            var14 = var8.getStep();
            if (var14 > 0) {
               var2 = var3;
               if (var3 <= var13) {
                  break label67;
               }
            }

            if (var14 >= 0 || var13 > var3) {
               return -1;
            }

            var2 = var3;
         }

         while (true) {
            if (StringsKt.regionMatches(var1 as java.lang.String, 0, var0 as java.lang.String, var2, var1.length(), var4)) {
               return var2;
            }

            if (var2 == var13) {
               break;
            }

            var2 += var14;
         }
      } else {
         var var6: Int;
         var var7: Int;
         label69: {
            var3 = var8.getFirst();
            var6 = var8.getLast();
            var7 = var8.getStep();
            if (var7 > 0) {
               var2 = var3;
               if (var3 <= var6) {
                  break label69;
               }
            }

            if (var7 >= 0 || var6 > var3) {
               return -1;
            }

            var2 = var3;
         }

         while (true) {
            if (StringsKt.regionMatchesImpl(var1, 0, var0, var2, var1.length(), var4)) {
               return var2;
            }

            if (var2 == var6) {
               break;
            }

            var2 += var7;
         }
      }

      return -1;
   }

   @JvmStatic
   public fun CharSequence.indexOfAny(strings: Collection<String>, startIndex: Int, ignoreCase: Boolean): Int {
      var var4: Pair = findAnyOf$StringsKt__StringsKt(var0, var1, var2, var3, false);
      if (var4 != null) {
         var2 = (var4.getFirst() as java.lang.Number).intValue();
      } else {
         var2 = -1;
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.indexOfAny(chars: CharArray, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var1.length == 1 && var0 is java.lang.String) {
         return (var0 as java.lang.String).indexOf(ArraysKt.single(var1), var2);
      } else {
         var var7: IntIterator = new IntRange(RangesKt.coerceAtLeast(var2, 0), StringsKt.getLastIndex(var0)).iterator();

         while (var7.hasNext()) {
            var var5: Int = var7.nextInt();
            var var4: Char = var0.charAt(var5);
            var var6: Int = var1.length;
            var2 = 0;

            while (true) {
               if (var2 >= var6) {
                  var9 = false;
                  break;
               }

               if (CharsKt.equals(var1[var2], var4, var3)) {
                  var9 = true;
                  break;
               }

               var2++;
            }

            if (var9) {
               return var5;
            }
         }

         return -1;
      }
   }

   @JvmStatic
   public inline fun CharSequence.isEmpty(): Boolean {
      var var1: Boolean;
      if (var0.length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JvmStatic
   public inline fun CharSequence.isNotBlank(): Boolean {
      return StringsKt.isBlank(var0) xor true;
   }

   @JvmStatic
   public inline fun CharSequence.isNotEmpty(): Boolean {
      var var1: Boolean;
      if (var0.length() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JvmStatic
   public inline fun CharSequence?.isNullOrBlank(): Boolean {
      contract {
         returns(false) implies (this != null)
      }

      var var1: Boolean;
      if (var0 != null && !StringsKt.isBlank(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @JvmStatic
   public inline fun CharSequence?.isNullOrEmpty(): Boolean {
      contract {
         returns(false) implies (this != null)
      }

      var var1: Boolean;
      if (var0 != null && var0.length() != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @JvmStatic
   public operator fun CharSequence.iterator(): CharIterator {
      return new CharIterator(var0) {
         final java.lang.CharSequence $this_iterator;
         private int index;

         {
            this.$this_iterator = var1;
         }

         @Override
         public boolean hasNext() {
            var var1: Boolean;
            if (this.index < this.$this_iterator.length()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         @Override
         public char nextChar() {
            return this.$this_iterator.charAt(this.index++);
         }
      };
   }

   @JvmStatic
   public fun CharSequence.lastIndexOf(char: Char, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var0 is java.lang.String) {
         var2 = (var0 as java.lang.String).lastIndexOf(var1, var2);
      } else {
         var2 = StringsKt.lastIndexOfAny(var0, new char[]{var1}, var2, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.lastIndexOf(string: String, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var0 is java.lang.String) {
         var2 = (var0 as java.lang.String).lastIndexOf(var1, var2);
      } else {
         var2 = indexOf$StringsKt__StringsKt(var0, var1, var2, 0, var3, true);
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.lastIndexOfAny(strings: Collection<String>, startIndex: Int, ignoreCase: Boolean): Int {
      var var4: Pair = findAnyOf$StringsKt__StringsKt(var0, var1, var2, var3, true);
      if (var4 != null) {
         var2 = (var4.getFirst() as java.lang.Number).intValue();
      } else {
         var2 = -1;
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.lastIndexOfAny(chars: CharArray, startIndex: Int, ignoreCase: Boolean): Int {
      if (!var3 && var1.length == 1 && var0 is java.lang.String) {
         return (var0 as java.lang.String).lastIndexOf(ArraysKt.single(var1), var2);
      } else {
         for (int var9 = RangesKt.coerceAtMost(var2, StringsKt.getLastIndex(var0)); -1 < var9; var9--) {
            var var4: Char = var0.charAt(var9);
            var var8: Int = var1.length;
            var var7: Boolean = false;
            var var5: Int = 0;

            var var6: Boolean;
            while (true) {
               var6 = var7;
               if (var5 >= var8) {
                  break;
               }

               if (CharsKt.equals(var1[var5], var4, var3)) {
                  var6 = true;
                  break;
               }

               var5++;
            }

            if (var6) {
               return var9;
            }
         }

         return -1;
      }
   }

   @JvmStatic
   public fun CharSequence.lineSequence(): Sequence<String> {
      return StringsKt.splitToSequence$default(var0, new java.lang.String[]{"\r\n", "\n", "\r"}, false, 0, 6, null);
   }

   @JvmStatic
   public fun CharSequence.lines(): List<String> {
      return SequencesKt.toList(StringsKt.lineSequence(var0));
   }

   @JvmStatic
   public inline infix fun CharSequence.matches(regex: Regex): Boolean {
      return var1.matches(var0);
   }

   @JvmStatic
   public inline fun String?.orEmpty(): String {
      var var1: java.lang.String = var0;
      if (var0 == null) {
         var1 = "";
      }

      return var1;
   }

   @JvmStatic
   public fun CharSequence.padEnd(length: Int, padChar: Char): CharSequence {
      if (var1 < 0) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Desired length ");
         var5.append(var1);
         var5.append(" is less than zero.");
         throw new IllegalArgumentException(var5.toString());
      } else if (var1 <= var0.length()) {
         return var0.subSequence(0, var0.length());
      } else {
         var var3: StringBuilder = new StringBuilder(var1);
         var3.append(var0);
         var var4: IntIterator = new IntRange(1, var1 - var0.length()).iterator();

         while (var4.hasNext()) {
            var4.nextInt();
            var3.append(var2);
         }

         return var3;
      }
   }

   @JvmStatic
   public fun String.padEnd(length: Int, padChar: Char): String {
      return StringsKt.padEnd(var0, var1, var2).toString();
   }

   @JvmStatic
   public fun CharSequence.padStart(length: Int, padChar: Char): CharSequence {
      if (var1 < 0) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Desired length ");
         var5.append(var1);
         var5.append(" is less than zero.");
         throw new IllegalArgumentException(var5.toString());
      } else if (var1 <= var0.length()) {
         return var0.subSequence(0, var0.length());
      } else {
         var var4: StringBuilder = new StringBuilder(var1);
         var var3: IntIterator = new IntRange(1, var1 - var0.length()).iterator();

         while (var3.hasNext()) {
            var3.nextInt();
            var4.append(var2);
         }

         var4.append(var0);
         return var4;
      }
   }

   @JvmStatic
   public fun String.padStart(length: Int, padChar: Char): String {
      return StringsKt.padStart(var0, var1, var2).toString();
   }

   @JvmStatic
   private fun CharSequence.rangesDelimitedBy(delimiters: CharArray, startIndex: Int, ignoreCase: Boolean, limit: Int): Sequence<IntRange> {
      StringsKt.requireNonNegativeLimit(var4);
      return new DelimitedRangesSequence(
         var0, var2, var4, (new Function2<java.lang.CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>(var1, var3) {
            final char[] $delimiters;
            final boolean $ignoreCase;

            {
               super(2);
               this.$delimiters = var1;
               this.$ignoreCase = var2;
            }

            public final Pair<Integer, Integer> invoke(java.lang.CharSequence var1, int var2) {
               var2 = StringsKt.indexOfAny(var1, this.$delimiters, var2, this.$ignoreCase);
               var var3: Pair;
               if (var2 < 0) {
                  var3 = null;
               } else {
                  var3 = TuplesKt.to(var2, 1);
               }

               return var3;
            }
         }) as Function2<? super java.lang.CharSequence, ? super Integer, Pair<Integer, Integer>>
      );
   }

   @JvmStatic
   private fun CharSequence.rangesDelimitedBy(delimiters: Array<out String>, startIndex: Int, ignoreCase: Boolean, limit: Int): Sequence<IntRange> {
      StringsKt.requireNonNegativeLimit(var4);
      return new DelimitedRangesSequence(
         var0, var2, var4, (new Function2<java.lang.CharSequence, Integer, Pair<? extends Integer, ? extends Integer>>(ArraysKt.asList(var1), var3) {
            final java.util.List<java.lang.String> $delimitersList;
            final boolean $ignoreCase;

            {
               super(2);
               this.$delimitersList = var1;
               this.$ignoreCase = var2;
            }

            public final Pair<Integer, Integer> invoke(java.lang.CharSequence var1, int var2) {
               var var3: Pair = StringsKt__StringsKt.access$findAnyOf(var1, this.$delimitersList, var2, this.$ignoreCase, false);
               var var4: Pair;
               if (var3 != null) {
                  var4 = TuplesKt.to(var3.getFirst(), (var3.getSecond() as java.lang.String).length());
               } else {
                  var4 = null;
               }

               return var4;
            }
         }) as Function2<? super java.lang.CharSequence, ? super Integer, Pair<Integer, Integer>>
      );
   }

   @JvmStatic
   internal fun CharSequence.regionMatchesImpl(thisOffset: Int, other: CharSequence, otherOffset: Int, length: Int, ignoreCase: Boolean): Boolean {
      if (var3 >= 0 && var1 >= 0 && var1 <= var0.length() - var4 && var3 <= var2.length() - var4) {
         for (int var6 = 0; var6 < var4; var6++) {
            if (!CharsKt.equals(var0.charAt(var1 + var6), var2.charAt(var3 + var6), var5)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   public fun CharSequence.removePrefix(prefix: CharSequence): CharSequence {
      return if (StringsKt.startsWith$default(var0, var1, false, 2, null))
         var0.subSequence(var1.length(), var0.length())
         else
         var0.subSequence(0, var0.length());
   }

   @JvmStatic
   public fun String.removePrefix(prefix: CharSequence): String {
      var var2: java.lang.String = var0;
      if (StringsKt.startsWith$default(var0, var1, false, 2, null)) {
         var2 = var0.substring(var1.length());
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.removeRange(startIndex: Int, endIndex: Int): CharSequence {
      if (var2 >= var1) {
         if (var2 == var1) {
            return var0.subSequence(0, var0.length());
         } else {
            var var3: StringBuilder = new StringBuilder(var0.length() - (var2 - var1));
            var3.append(var0, 0, var1);
            var3.append(var0, var2, var0.length());
            return var3;
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("End index (");
         var4.append(var2);
         var4.append(") is less than start index (");
         var4.append(var1);
         var4.append(").");
         throw new IndexOutOfBoundsException(var4.toString());
      }
   }

   @JvmStatic
   public fun CharSequence.removeRange(range: IntRange): CharSequence {
      return StringsKt.removeRange(var0, var1.getStart(), var1.getEndInclusive() + 1);
   }

   @JvmStatic
   public inline fun String.removeRange(startIndex: Int, endIndex: Int): String {
      return StringsKt.removeRange(var0, var1, var2).toString();
   }

   @JvmStatic
   public inline fun String.removeRange(range: IntRange): String {
      return StringsKt.removeRange(var0, var1).toString();
   }

   @JvmStatic
   public fun CharSequence.removeSuffix(suffix: CharSequence): CharSequence {
      return if (StringsKt.endsWith$default(var0, var1, false, 2, null))
         var0.subSequence(0, var0.length() - var1.length())
         else
         var0.subSequence(0, var0.length());
   }

   @JvmStatic
   public fun String.removeSuffix(suffix: CharSequence): String {
      var var2: java.lang.String = var0;
      if (StringsKt.endsWith$default(var0, var1, false, 2, null)) {
         var2 = var0.substring(0, var0.length() - var1.length());
      }

      return var2;
   }

   @JvmStatic
   public fun CharSequence.removeSurrounding(delimiter: CharSequence): CharSequence {
      return StringsKt.removeSurrounding(var0, var1, var1);
   }

   @JvmStatic
   public fun CharSequence.removeSurrounding(prefix: CharSequence, suffix: CharSequence): CharSequence {
      return if (var0.length() >= var1.length() + var2.length()
            && StringsKt.startsWith$default(var0, var1, false, 2, null)
            && StringsKt.endsWith$default(var0, var2, false, 2, null))
         var0.subSequence(var1.length(), var0.length() - var2.length())
         else
         var0.subSequence(0, var0.length());
   }

   @JvmStatic
   public fun String.removeSurrounding(delimiter: CharSequence): String {
      return StringsKt.removeSurrounding(var0, var1, var1);
   }

   @JvmStatic
   public fun String.removeSurrounding(prefix: CharSequence, suffix: CharSequence): String {
      var var3: java.lang.String = var0;
      if (var0.length() >= var1.length() + var2.length()) {
         var var4: java.lang.CharSequence = var0;
         var3 = var0;
         if (StringsKt.startsWith$default(var4, var1, false, 2, null)) {
            var3 = var0;
            if (StringsKt.endsWith$default(var4, var2, false, 2, null)) {
               var3 = var0.substring(var1.length(), var0.length() - var2.length());
            }
         }
      }

      return var3;
   }

   @JvmStatic
   public inline fun CharSequence.replace(regex: Regex, replacement: String): String {
      return var1.replace(var0, var2);
   }

   @JvmStatic
   public inline fun CharSequence.replace(regex: Regex, noinline transform: (MatchResult) -> CharSequence): String {
      return var1.replace(var0, var2);
   }

   @JvmStatic
   public fun String.replaceAfter(delimiter: Char, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, var4 + 1, var0.length(), var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceAfter(delimiter: String, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, var4 + var1.length(), var0.length(), var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceAfterLast(delimiter: Char, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, var4 + 1, var0.length(), var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceAfterLast(delimiter: String, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, var4 + var1.length(), var0.length(), var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceBefore(delimiter: Char, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, 0, var4, var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceBefore(delimiter: String, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, 0, var4, var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceBeforeLast(delimiter: Char, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, 0, var4, var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public fun String.replaceBeforeLast(delimiter: String, replacement: String, missingDelimiterValue: String): String {
      var var5: java.lang.CharSequence = var0;
      var var4: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var4 != -1) {
         var3 = StringsKt.replaceRange(var5, 0, var4, var2).toString();
      }

      return var3;
   }

   @JvmStatic
   public inline fun CharSequence.replaceFirst(regex: Regex, replacement: String): String {
      return var1.replaceFirst(var0, var2);
   }

   @JvmStatic
   public inline fun String.replaceFirstChar(transform: (Char) -> Char): String {
      var var3: Boolean;
      if (var0.length() > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      var var4: java.lang.String = var0;
      if (var3) {
         var var2: Char = var1.invoke(var0.charAt(0)) as Character;
         var0 = var0.substring(1);
         var var6: StringBuilder = new StringBuilder();
         var6.append(var2);
         var6.append(var0);
         var4 = var6.toString();
      }

      return var4;
   }

   @JvmStatic
   public inline fun String.replaceFirstChar(transform: (Char) -> CharSequence): String {
      var var2: Boolean;
      if (var0.length() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      var var3: java.lang.String = var0;
      if (var2) {
         var var5: StringBuilder = new StringBuilder();
         var5.append(var1.invoke(var0.charAt(0)));
         var0 = var0.substring(1);
         var5.append(var0);
         var3 = var5.toString();
      }

      return var3;
   }

   @JvmStatic
   public fun CharSequence.replaceRange(startIndex: Int, endIndex: Int, replacement: CharSequence): CharSequence {
      if (var2 >= var1) {
         var var4: StringBuilder = new StringBuilder();
         var4.append(var0, 0, var1);
         var4.append(var3);
         var4.append(var0, var2, var0.length());
         return var4;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("End index (");
         var5.append(var2);
         var5.append(") is less than start index (");
         var5.append(var1);
         var5.append(").");
         throw new IndexOutOfBoundsException(var5.toString());
      }
   }

   @JvmStatic
   public fun CharSequence.replaceRange(range: IntRange, replacement: CharSequence): CharSequence {
      return StringsKt.replaceRange(var0, var1.getStart(), var1.getEndInclusive() + 1, var2);
   }

   @JvmStatic
   public inline fun String.replaceRange(startIndex: Int, endIndex: Int, replacement: CharSequence): String {
      return StringsKt.replaceRange(var0, var1, var2, var3).toString();
   }

   @JvmStatic
   public inline fun String.replaceRange(range: IntRange, replacement: CharSequence): String {
      return StringsKt.replaceRange(var0, var1, var2).toString();
   }

   @JvmStatic
   internal fun requireNonNegativeLimit(limit: Int) {
      var var1: Boolean;
      if (var0 >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         var var2: StringBuilder = new StringBuilder();
         var2.append("Limit must be non-negative, but was ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString().toString());
      }
   }

   @JvmStatic
   public inline fun CharSequence.split(regex: Regex, limit: Int): List<String> {
      return var1.split(var0, var2);
   }

   @JvmStatic
   public fun CharSequence.split(delimiters: CharArray, ignoreCase: Boolean, limit: Int): List<String> {
      if (var1.length == 1) {
         return split$StringsKt__StringsKt(var0, java.lang.String.valueOf(var1[0]), var2, var3);
      } else {
         var var4: java.lang.Iterable = SequencesKt.asIterable(rangesDelimitedBy$StringsKt__StringsKt$default(var0, var1, 0, var2, var3, 2, null));
         var var5: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10));
         var var6: java.util.Iterator = var4.iterator();

         while (var6.hasNext()) {
            var5.add(StringsKt.substring(var0, var6.next() as IntRange));
         }

         return var5 as java.util.List<java.lang.String>;
      }
   }

   @JvmStatic
   public fun CharSequence.split(vararg delimiters: String, ignoreCase: Boolean, limit: Int): List<String> {
      var var5: Int = var1.length;
      var var4: Boolean = true;
      if (var5 == 1) {
         var var6: java.lang.String = var1[0];
         if (var1[0].length() != 0) {
            var4 = false;
         }

         if (!var4) {
            return split$StringsKt__StringsKt(var0, var6, var2, var3);
         }
      }

      var var8: java.lang.Iterable = SequencesKt.asIterable(rangesDelimitedBy$StringsKt__StringsKt$default(var0, var1, 0, var2, var3, 2, null));
      var var7: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10));
      var var9: java.util.Iterator = var8.iterator();

      while (var9.hasNext()) {
         var7.add(StringsKt.substring(var0, var9.next() as IntRange));
      }

      return var7 as java.util.List<java.lang.String>;
   }

   @JvmStatic
   private fun CharSequence.split(delimiter: String, ignoreCase: Boolean, limit: Int): List<String> {
      StringsKt.requireNonNegativeLimit(var3);
      var var6: Int = 0;
      var var7: Int = StringsKt.indexOf(var0, var1, 0, var2);
      if (var7 != -1 && var3 != 1) {
         var var4: Boolean;
         if (var3 > 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var var5: Int = 10;
         if (var4) {
            var5 = RangesKt.coerceAtMost(var3, 10);
         }

         var var9: ArrayList = new ArrayList(var5);
         var5 = var7;

         var var8: Int;
         do {
            var9.add(var0.subSequence(var6, var5).toString());
            var7 = var1.length() + var5;
            if (var4 && var9.size() == var3 - 1) {
               break;
            }

            var8 = StringsKt.indexOf(var0, var1, var7, var2);
            var6 = var7;
            var5 = var8;
         } while (var8 != -1);

         var9.add(var0.subSequence(var7, var0.length()).toString());
         return var9;
      } else {
         return CollectionsKt.listOf(var0.toString());
      }
   }

   @JvmStatic
   public inline fun CharSequence.splitToSequence(regex: Regex, limit: Int): Sequence<String> {
      return var1.splitToSequence(var0, var2);
   }

   @JvmStatic
   public fun CharSequence.splitToSequence(delimiters: CharArray, ignoreCase: Boolean, limit: Int): Sequence<String> {
      return SequencesKt.map(
         rangesDelimitedBy$StringsKt__StringsKt$default(var0, var1, 0, var2, var3, 2, null), (new Function1<IntRange, java.lang.String>(var0) {
            final java.lang.CharSequence $this_splitToSequence;

            {
               super(1);
               this.$this_splitToSequence = var1;
            }

            public final java.lang.String invoke(IntRange var1) {
               return StringsKt.substring(this.$this_splitToSequence, var1);
            }
         }) as Function1
      );
   }

   @JvmStatic
   public fun CharSequence.splitToSequence(vararg delimiters: String, ignoreCase: Boolean, limit: Int): Sequence<String> {
      return SequencesKt.map(
         rangesDelimitedBy$StringsKt__StringsKt$default(var0, var1, 0, var2, var3, 2, null), (new Function1<IntRange, java.lang.String>(var0) {
            final java.lang.CharSequence $this_splitToSequence;

            {
               super(1);
               this.$this_splitToSequence = var1;
            }

            public final java.lang.String invoke(IntRange var1) {
               return StringsKt.substring(this.$this_splitToSequence, var1);
            }
         }) as Function1
      );
   }

   @JvmStatic
   public fun CharSequence.startsWith(char: Char, ignoreCase: Boolean): Boolean {
      var var3: Int = var0.length();
      var var4: Boolean = false;
      if (var3 > 0) {
         var4 = false;
         if (CharsKt.equals(var0.charAt(0), var1, var2)) {
            var4 = true;
         }
      }

      return var4;
   }

   @JvmStatic
   public fun CharSequence.startsWith(prefix: CharSequence, startIndex: Int, ignoreCase: Boolean): Boolean {
      return if (!var3 && var0 is java.lang.String && var1 is java.lang.String)
         StringsKt.startsWith$default(var0 as java.lang.String, var1 as java.lang.String, var2, false, 4, null)
         else
         StringsKt.regionMatchesImpl(var0, var2, var1, 0, var1.length(), var3);
   }

   @JvmStatic
   public fun CharSequence.startsWith(prefix: CharSequence, ignoreCase: Boolean): Boolean {
      return if (!var2 && var0 is java.lang.String && var1 is java.lang.String)
         StringsKt.startsWith$default(var0 as java.lang.String, var1 as java.lang.String, false, 2, null)
         else
         StringsKt.regionMatchesImpl(var0, 0, var1, 0, var1.length(), var2);
   }

   @JvmStatic
   public fun CharSequence.subSequence(range: IntRange): CharSequence {
      return var0.subSequence(var1.getStart(), var1.getEndInclusive() + 1);
   }

   @Deprecated(message = "Use parameters named startIndex and endIndex.", replaceWith = @ReplaceWith(expression = "subSequence(startIndex = start, endIndex = end)", imports = []))
   @JvmStatic
   public inline fun String.subSequence(start: Int, end: Int): CharSequence {
      return var0.subSequence(var1, var2);
   }

   @JvmStatic
   public inline fun CharSequence.substring(startIndex: Int, endIndex: Int): String {
      return var0.subSequence(var1, var2).toString();
   }

   @JvmStatic
   public fun CharSequence.substring(range: IntRange): String {
      return var0.subSequence(var1.getStart(), var1.getEndInclusive() + 1).toString();
   }

   @JvmStatic
   public fun String.substring(range: IntRange): String {
      var0 = var0.substring(var1.getStart(), var1.getEndInclusive() + 1);
      return var0;
   }

   @JvmStatic
   public fun String.substringAfter(delimiter: Char, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(var3 + 1, var0.length());
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringAfter(delimiter: String, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(var3 + var1.length(), var0.length());
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringAfterLast(delimiter: Char, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(var3 + 1, var0.length());
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringAfterLast(delimiter: String, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(var3 + var1.length(), var0.length());
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringBefore(delimiter: Char, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(0, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringBefore(delimiter: String, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.indexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(0, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringBeforeLast(delimiter: Char, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(0, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun String.substringBeforeLast(delimiter: String, missingDelimiterValue: String): String {
      var var3: Int = StringsKt.lastIndexOf$default(var0, var1, 0, false, 6, null);
      if (var3 != -1) {
         var2 = var0.substring(0, var3);
      }

      return var2;
   }

   @JvmStatic
   public fun String.toBooleanStrict(): Boolean {
      var var1: Boolean;
      if (var0 == "true") {
         var1 = true;
      } else {
         if (!(var0 == "false")) {
            var var2: StringBuilder = new StringBuilder();
            var2.append("The string doesn't represent a boolean value: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }

         var1 = false;
      }

      return var1;
   }

   @JvmStatic
   public fun String.toBooleanStrictOrNull(): Boolean? {
      var var1: java.lang.Boolean;
      if (var0 == "true") {
         var1 = true;
      } else if (var0 == "false") {
         var1 = false;
      } else {
         var1 = null;
      }

      return var1;
   }

   @JvmStatic
   public fun CharSequence.trim(): CharSequence {
      var var2: Int = var0.length() - 1;
      var var1: Int = 0;
      var var3: Boolean = false;

      while (var1 <= var2) {
         var var4: Int;
         if (!var3) {
            var4 = var1;
         } else {
            var4 = var2;
         }

         var var5: Boolean = CharsKt.isWhitespace(var0.charAt(var4));
         if (!var3) {
            if (!var5) {
               var3 = true;
            } else {
               var1++;
            }
         } else {
            if (!var5) {
               break;
            }

            var2--;
         }
      }

      return var0.subSequence(var1, var2 + 1);
   }

   @JvmStatic
   public inline fun CharSequence.trim(predicate: (Char) -> Boolean): CharSequence {
      var var3: Int = var0.length() - 1;
      var var2: Int = 0;
      var var4: Boolean = false;

      while (var2 <= var3) {
         var var5: Int;
         if (!var4) {
            var5 = var2;
         } else {
            var5 = var3;
         }

         var var6: Boolean = var1.invoke(var0.charAt(var5)) as java.lang.Boolean;
         if (!var4) {
            if (!var6) {
               var4 = true;
            } else {
               var2++;
            }
         } else {
            if (!var6) {
               break;
            }

            var3--;
         }
      }

      return var0.subSequence(var2, var3 + 1);
   }

   @JvmStatic
   public fun CharSequence.trim(chars: CharArray): CharSequence {
      var var3: Int = var0.length() - 1;
      var var2: Int = 0;
      var var4: Boolean = false;

      while (var2 <= var3) {
         var var5: Int;
         if (!var4) {
            var5 = var2;
         } else {
            var5 = var3;
         }

         var var6: Boolean = ArraysKt.contains(var1, var0.charAt(var5));
         if (!var4) {
            if (!var6) {
               var4 = true;
            } else {
               var2++;
            }
         } else {
            if (!var6) {
               break;
            }

            var3--;
         }
      }

      return var0.subSequence(var2, var3 + 1);
   }

   @JvmStatic
   public inline fun String.trim(): String {
      return StringsKt.trim(var0).toString();
   }

   @JvmStatic
   public inline fun String.trim(predicate: (Char) -> Boolean): String {
      var var7: java.lang.CharSequence = var0;
      var var3: Int = var0.length() - 1;
      var var2: Int = 0;
      var var4: Boolean = false;

      while (var2 <= var3) {
         var var5: Int;
         if (!var4) {
            var5 = var2;
         } else {
            var5 = var3;
         }

         var var6: Boolean = var1.invoke(var7.charAt(var5)) as java.lang.Boolean;
         if (!var4) {
            if (!var6) {
               var4 = true;
            } else {
               var2++;
            }
         } else {
            if (!var6) {
               break;
            }

            var3--;
         }
      }

      return var7.subSequence(var2, var3 + 1).toString();
   }

   @JvmStatic
   public fun String.trim(chars: CharArray): String {
      var var7: java.lang.CharSequence = var0;
      var var3: Int = var0.length() - 1;
      var var2: Int = 0;
      var var4: Boolean = false;

      while (var2 <= var3) {
         var var5: Int;
         if (!var4) {
            var5 = var2;
         } else {
            var5 = var3;
         }

         var var6: Boolean = ArraysKt.contains(var1, var7.charAt(var5));
         if (!var4) {
            if (!var6) {
               var4 = true;
            } else {
               var2++;
            }
         } else {
            if (!var6) {
               break;
            }

            var3--;
         }
      }

      return var7.subSequence(var2, var3 + 1).toString();
   }

   @JvmStatic
   public fun CharSequence.trimEnd(): CharSequence {
      var var1: Int = var0.length() - 1;
      if (var1 >= 0) {
         while (true) {
            var var2: Int = var1 - 1;
            if (!CharsKt.isWhitespace(var0.charAt(var1))) {
               return var0.subSequence(0, var1 + 1);
            }

            if (var2 < 0) {
               break;
            }

            var1 = var2;
         }
      }

      return "";
   }

   @JvmStatic
   public inline fun CharSequence.trimEnd(predicate: (Char) -> Boolean): CharSequence {
      var var2: Int = var0.length() - 1;
      if (var2 >= 0) {
         while (true) {
            var var3: Int = var2 - 1;
            if (!var1.invoke(var0.charAt(var2)) as java.lang.Boolean) {
               return var0.subSequence(0, var2 + 1);
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      return "";
   }

   @JvmStatic
   public fun CharSequence.trimEnd(chars: CharArray): CharSequence {
      var var2: Int = var0.length() - 1;
      if (var2 >= 0) {
         while (true) {
            var var3: Int = var2 - 1;
            if (!ArraysKt.contains(var1, var0.charAt(var2))) {
               return var0.subSequence(0, var2 + 1);
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      return "";
   }

   @JvmStatic
   public inline fun String.trimEnd(): String {
      return StringsKt.trimEnd(var0).toString();
   }

   @JvmStatic
   public inline fun String.trimEnd(predicate: (Char) -> Boolean): String {
      var var4: java.lang.CharSequence = var0;
      var var2: Int = var0.length() - 1;
      if (var2 >= 0) {
         while (true) {
            var var3: Int = var2 - 1;
            if (!var1.invoke(var4.charAt(var2)) as java.lang.Boolean) {
               return var4.subSequence(0, var2 + 1).toString();
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      return "".toString();
   }

   @JvmStatic
   public fun String.trimEnd(chars: CharArray): String {
      var var4: java.lang.CharSequence = var0;
      var var2: Int = var0.length() - 1;
      if (var2 >= 0) {
         while (true) {
            var var3: Int = var2 - 1;
            if (!ArraysKt.contains(var1, var4.charAt(var2))) {
               return var4.subSequence(0, var2 + 1).toString();
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      return "".toString();
   }

   @JvmStatic
   public fun CharSequence.trimStart(): CharSequence {
      var var2: Int = var0.length();
      var var1: Int = 0;

      while (true) {
         if (var1 >= var2) {
            var0 = "";
            break;
         }

         if (!CharsKt.isWhitespace(var0.charAt(var1))) {
            var0 = var0.subSequence(var1, var0.length());
            break;
         }

         var1++;
      }

      return var0;
   }

   @JvmStatic
   public inline fun CharSequence.trimStart(predicate: (Char) -> Boolean): CharSequence {
      var var3: Int = var0.length();

      for (int var2 = 0; var2 < var3; var2++) {
         if (!var1.invoke(var0.charAt(var2)) as java.lang.Boolean) {
            return var0.subSequence(var2, var0.length());
         }
      }

      return "";
   }

   @JvmStatic
   public fun CharSequence.trimStart(chars: CharArray): CharSequence {
      var var3: Int = var0.length();
      var var2: Int = 0;

      while (true) {
         if (var2 >= var3) {
            var0 = "";
            break;
         }

         if (!ArraysKt.contains(var1, var0.charAt(var2))) {
            var0 = var0.subSequence(var2, var0.length());
            break;
         }

         var2++;
      }

      return var0;
   }

   @JvmStatic
   public inline fun String.trimStart(): String {
      return StringsKt.trimStart(var0).toString();
   }

   @JvmStatic
   public inline fun String.trimStart(predicate: (Char) -> Boolean): String {
      var var4: java.lang.CharSequence = var0;
      var var3: Int = var0.length();
      var var2: Int = 0;

      while (true) {
         if (var2 >= var3) {
            var5 = "";
            break;
         }

         if (!var1.invoke(var4.charAt(var2)) as java.lang.Boolean) {
            var5 = var4.subSequence(var2, var4.length());
            break;
         }

         var2++;
      }

      return var5.toString();
   }

   @JvmStatic
   public fun String.trimStart(chars: CharArray): String {
      var var4: java.lang.CharSequence = var0;
      var var3: Int = var0.length();
      var var2: Int = 0;

      while (true) {
         if (var2 >= var3) {
            var5 = "";
            break;
         }

         if (!ArraysKt.contains(var1, var4.charAt(var2))) {
            var5 = var4.subSequence(var2, var4.length());
            break;
         }

         var2++;
      }

      return var5.toString();
   }
}

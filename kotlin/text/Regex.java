package kotlin.text

import java.io.Serializable
import java.util.ArrayList
import java.util.Collections
import java.util.EnumSet
import java.util.regex.Matcher
import java.util.regex.Pattern
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2

class Regex  internal constructor(nativePattern: Pattern) : Serializable {
   @JvmStatic
   public Regex.Companion Companion = new Regex.Companion(null);

   private final var _options: Set<RegexOption>?
   private final val nativePattern: Pattern
   public final val options: Set<RegexOption>
      public final get() {
         var var2: java.util.Set = this._options;
         if (this._options == null) {
            var var1: Int = this.nativePattern.flags();
            var var4: EnumSet = EnumSet.allOf(RegexOption.class);
            CollectionsKt.retainAll(var4, (new Function1<RegexOption, java.lang.Boolean>(var1) {
               final int $value;

               {
                  super(1);
                  this.$value = var1;
               }

               public final java.lang.Boolean invoke(RegexOption var1) {
                  var var3: Boolean;
                  if ((this.$value and (var1 as FlagEnum).getMask()) == (var1 as FlagEnum).getValue()) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  return var3;
               }
            }) as Function1);
            var2 = Collections.unmodifiableSet(var4);
            this._options = var2;
         }

         return var2;
      }

   public final val pattern: String
      public final get() {
         var var1: java.lang.String = this.nativePattern.pattern();
         return var1;
      }


   public constructor(pattern: String)  {
      var var2: Pattern = Pattern.compile(var1);
      this(var2);
   }

   public constructor(pattern: String, options: Set<RegexOption>)  {
      var var3: Pattern = Pattern.compile(var1, Regex.Companion.access$ensureUnicodeCase(Companion, RegexKt.access$toInt(var2)));
      this(var3);
   }

   public constructor(pattern: String, option: RegexOption)  {
      var var3: Pattern = Pattern.compile(var1, Regex.Companion.access$ensureUnicodeCase(Companion, var2.getValue()));
      this(var3);
   }

   init {
      this.nativePattern = var1;
   }

   private fun writeReplace(): Any {
      var var1: java.lang.String = this.nativePattern.pattern();
      return new Regex.Serialized(var1, this.nativePattern.flags());
   }

   public fun containsMatchIn(input: CharSequence): Boolean {
      return this.nativePattern.matcher(var1).find();
   }

   public fun find(input: CharSequence, startIndex: Int): MatchResult? {
      var var3: Matcher = this.nativePattern.matcher(var1);
      return RegexKt.access$findNext(var3, var2, var1);
   }

   public fun findAll(input: CharSequence, startIndex: Int): Sequence<MatchResult> {
      if (var2 >= 0 && var2 <= var1.length()) {
         return SequencesKt.generateSequence((new Function0<MatchResult>(this, var1, var2) {
            final java.lang.CharSequence $input;
            final int $startIndex;
            final Regex this$0;

            {
               super(0);
               this.this$0 = var1;
               this.$input = var2;
               this.$startIndex = var3;
            }

            public final MatchResult invoke() {
               return this.this$0.find(this.$input, this.$startIndex);
            }
         }) as Function0<? extends MatchResult>, <unrepresentable>.INSTANCE);
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Start index out of bounds: ");
         var3.append(var2);
         var3.append(", input length: ");
         var3.append(var1.length());
         throw new IndexOutOfBoundsException(var3.toString());
      }
   }

   public fun matchAt(input: CharSequence, index: Int): MatchResult? {
      var var3: Matcher = this.nativePattern.matcher(var1).useAnchoringBounds(false).useTransparentBounds(true).region(var2, var1.length());
      var var4: MatcherMatchResult;
      if (var3.lookingAt()) {
         var4 = new MatcherMatchResult(var3, var1);
      } else {
         var4 = null;
      }

      return var4;
   }

   public fun matchEntire(input: CharSequence): MatchResult? {
      var var2: Matcher = this.nativePattern.matcher(var1);
      return RegexKt.access$matchEntire(var2, var1);
   }

   public infix fun matches(input: CharSequence): Boolean {
      return this.nativePattern.matcher(var1).matches();
   }

   public fun matchesAt(input: CharSequence, index: Int): Boolean {
      return this.nativePattern.matcher(var1).useAnchoringBounds(false).useTransparentBounds(true).region(var2, var1.length()).lookingAt();
   }

   public fun replace(input: CharSequence, replacement: String): String {
      var var3: java.lang.String = this.nativePattern.matcher(var1).replaceAll(var2);
      return var3;
   }

   public fun replace(input: CharSequence, transform: (MatchResult) -> CharSequence): String {
      var var3: Int = 0;
      var var6: MatchResult = find$default(this, var1, 0, 2, null);
      if (var6 == null) {
         return var1.toString();
      } else {
         var var5: Int = var1.length();
         var var8: StringBuilder = new StringBuilder(var5);

         var var4: Int;
         var var7: MatchResult;
         do {
            var8.append(var1, var3, var6.getRange().getStart());
            var8.append(var2.invoke(var6) as java.lang.CharSequence);
            var4 = var6.getRange().getEndInclusive() + 1;
            var7 = var6.next();
            if (var4 >= var5) {
               break;
            }

            var3 = var4;
            var6 = var7;
         } while (var7 != null);

         if (var4 < var5) {
            var8.append(var1, var4, var5);
         }

         var var9: java.lang.String = var8.toString();
         return var9;
      }
   }

   public fun replaceFirst(input: CharSequence, replacement: String): String {
      var var3: java.lang.String = this.nativePattern.matcher(var1).replaceFirst(var2);
      return var3;
   }

   public fun split(input: CharSequence, limit: Int): List<String> {
      StringsKt.requireNonNegativeLimit(var2);
      var var6: Matcher = this.nativePattern.matcher(var1);
      if (var2 != 1 && var6.find()) {
         var var3: Int = 10;
         if (var2 > 0) {
            var3 = RangesKt.coerceAtMost(var2, 10);
         }

         var var5: ArrayList = new ArrayList(var3);
         var var4: Int = var2 - 1;
         var2 = 0;

         do {
            var5.add(var1.subSequence(var2, var6.start()).toString());
            var3 = var6.end();
            if (var4 >= 0 && var5.size() == var4) {
               break;
            }

            var2 = var3;
         } while (var6.find());

         var5.add(var1.subSequence(var3, var1.length()).toString());
         return var5;
      } else {
         return CollectionsKt.listOf(var1.toString());
      }
   }

   public fun splitToSequence(input: CharSequence, limit: Int): Sequence<String> {
      StringsKt.requireNonNegativeLimit(var2);
      return SequencesKt.sequence((new Function2<SequenceScope<? super java.lang.String>, Continuation<? super Unit>, Object>(this, var1, var2, null) {
         final java.lang.CharSequence $input;
         final int $limit;
         int I$0;
         private Object L$0;
         Object L$1;
         int label;
         final Regex this$0;

         {
            super(2, var4);
            this.this$0 = var1;
            this.$input = var2;
            this.$limit = var3;
         }

         @Override
         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.this$0, this.$input, this.$limit, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super java.lang.String> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         @Override
         public final Object invokeSuspend(Object var1) {
            var var10: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var5: <unrepresentable>;
            var var7: Matcher;
            var var15: Int;
            if (this.label != 0) {
               if (this.label == 1) {
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               if (this.label != 2) {
                  if (this.label != 3) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var15 = this.I$0;
               var7 = this.L$1 as Matcher;
               var var6: SequenceScope = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var5 = this;
               var1 = var6;
            } else {
               ResultKt.throwOnFailure(var1);
               var var8: SequenceScope = this.L$0 as SequenceScope;
               var var9: Matcher = Regex.access$getNativePattern$p(this.this$0).matcher(this.$input);
               if (this.$limit == 1 || !var9.find()) {
                  var var14: java.lang.String = this.$input.toString();
                  var var16: Continuation = this;
                  this.label = 1;
                  if (var8.yield(var14, var16) === var10) {
                     return var10;
                  }

                  return Unit.INSTANCE;
               }

               var15 = 0;
               var var12: java.lang.String = this.$input.subSequence(0, var9.start()).toString();
               var var11: Continuation = this;
               this.L$0 = var8;
               this.L$1 = var9;
               this.I$0 = 0;
               this.label = 2;
               var7 = var9;
               var1 = var8;
               var5 = this;
               if (var8.yield(var12, var11) === var10) {
                  return var10;
               }
            }

            while (true) {
               var var4: Int = var7.end();
               if (++var15 != var5.$limit - 1) {
                  var var20: SequenceScope = var1;
                  if (var7.find()) {
                     var var22: java.lang.String = var5.$input.subSequence(var4, var7.start()).toString();
                     var var21: Continuation = var5;
                     var5.L$0 = var1;
                     var5.L$1 = var7;
                     var5.I$0 = var15;
                     var5.label = 2;
                     var7 = var7;
                     var1 = var1;
                     var5 = var5;
                     if (var20.yield(var22, var21) === var10) {
                        break;
                     }
                     continue;
                  }
               }

               var var19: java.lang.String = var5.$input.subSequence(var4, var5.$input.length()).toString();
               var var18: Continuation = var5;
               var5.L$0 = null;
               var5.L$1 = null;
               var5.label = 3;
               if (var1.yield(var19, var18) === var10) {
                  return var10;
               }

               return Unit.INSTANCE;
            }

            return var10;
         }
      }) as Function2<? super SequenceScope<? super java.lang.String>, ? super Continuation<? super Unit>, ? extends Object>);
   }

   public fun toPattern(): Pattern {
      return this.nativePattern;
   }

   public override fun toString(): String {
      var var1: java.lang.String = this.nativePattern.toString();
      return var1;
   }

   companion object Companion private constructor() {
      private fun ensureUnicodeCase(flags: Int): Int {
         var var2: Int = var1;
         if ((var1 and 2) != 0) {
            var2 = var1 or 64;
         }

         return var2;
      }

      public fun escape(literal: String): String {
         var1 = Pattern.quote(var1);
         return var1;
      }

      public fun escapeReplacement(literal: String): String {
         var1 = Matcher.quoteReplacement(var1);
         return var1;
      }

      public fun fromLiteral(literal: String): Regex {
         return new Regex(var1, RegexOption.LITERAL);
      }
   }

   private class Serialized(pattern: String, flags: Int) : Serializable {
      @JvmStatic
      public Regex.Serialized.Companion Companion = new Regex.Serialized.Companion(null);
      @JvmStatic
      private long serialVersionUID = 0L;

      public final val flags: Int
      public final val pattern: String

      init {
         this.pattern = var1;
         this.flags = var2;
      }

      private fun readResolve(): Any {
         var var1: Pattern = Pattern.compile(this.pattern, this.flags);
         return new Regex(var1);
      }

      companion object Companion private constructor() {
         private const val serialVersionUID: Long

      }
   }
}

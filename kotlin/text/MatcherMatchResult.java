package kotlin.text

import java.util.regex.Matcher
import kotlin.internal.PlatformImplementationsKt
import kotlin.jvm.functions.Function1

private class MatcherMatchResult(matcher: Matcher, input: CharSequence) : MatchResult {
   public open val groupValues: List<String>
      public open get() {
         if (this.groupValues_ == null) {
            this.groupValues_ = new AbstractList<java.lang.String>(this) {
               final MatcherMatchResult this$0;

               {
                  this.this$0 = var1;
               }

               public java.lang.String get(int var1) {
                  var var3: java.lang.String = MatcherMatchResult.access$getMatchResult(this.this$0).group(var1);
                  var var2: java.lang.String = var3;
                  if (var3 == null) {
                     var2 = "";
                  }

                  return var2;
               }

               @Override
               public int getSize() {
                  return MatcherMatchResult.access$getMatchResult(this.this$0).groupCount() + 1;
               }
            };
         }

         var var1: java.util.List = this.groupValues_;
         return var1;
      }

   private final var groupValues_: List<String>?
   public open val groups: MatchGroupCollection
   private final val input: CharSequence
   private final val matchResult: java.util.regex.MatchResult
      private final get() {
         return this.matcher;
      }

   private final val matcher: Matcher
   public open val range: IntRange
      public open get() {
         return RegexKt.access$range(this.getMatchResult());
      }

   public open val value: String
      public open get() {
         var var1: java.lang.String = this.getMatchResult().group();
         return var1;
      }


   init {
      this.matcher = var1;
      this.input = var2;
      this.groups = (
         new MatchNamedGroupCollection(this) {
            final MatcherMatchResult this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public MatchGroup get(int var1) {
               var var2: IntRange = RegexKt.access$range(MatcherMatchResult.access$getMatchResult(this.this$0), var1);
               var var4: MatchGroup;
               if (var2.getStart() >= 0) {
                  var var3: java.lang.String = MatcherMatchResult.access$getMatchResult(this.this$0).group(var1);
                  var4 = new MatchGroup(var3, var2);
               } else {
                  var4 = null;
               }

               return var4;
            }

            @Override
            public MatchGroup get(java.lang.String var1) {
               return PlatformImplementationsKt.IMPLEMENTATIONS.getMatchResultNamedGroup(MatcherMatchResult.access$getMatchResult(this.this$0), var1);
            }

            @Override
            public int getSize() {
               return MatcherMatchResult.access$getMatchResult(this.this$0).groupCount() + 1;
            }

            @Override
            public boolean isEmpty() {
               return false;
            }

            @Override
            public java.util.Iterator<MatchGroup> iterator() {
               return SequencesKt.<Integer, MatchGroup>map(
                     CollectionsKt.asSequence(CollectionsKt.getIndices(this as java.util.Collection<?>)), (new Function1<Integer, MatchGroup>(this) {
                        final <unrepresentable> this$0;

                        {
                           super(1);
                           this.this$0 = var1;
                        }

                        public final MatchGroup invoke(int var1) {
                           return this.this$0.get(var1);
                        }
                     }) as Function1<? super Integer, ? extends MatchGroup>
                  )
                  .iterator();
            }
         }
      ) as MatchGroupCollection;
   }

   override fun getDestructured(): MatchResult.Destructured {
      return MatchResult.DefaultImpls.getDestructured(this);
   }

   public override fun next(): MatchResult? {
      var var2: Int = this.getMatchResult().end();
      var var1: Byte;
      if (this.getMatchResult().end() == this.getMatchResult().start()) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      var1 = var2 + var1;
      var var5: MatchResult;
      if (var2 + var1 <= this.input.length()) {
         var var3: Matcher = this.matcher.pattern().matcher(this.input);
         var5 = RegexKt.access$findNext(var3, var1, this.input);
      } else {
         var5 = null;
      }

      return var5;
   }
}

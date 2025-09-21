package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Splitter {
   private final int limit;
   private final boolean omitEmptyStrings;
   private final Splitter.Strategy strategy;
   private final CharMatcher trimmer;

   private Splitter(Splitter.Strategy var1) {
      this(var1, false, CharMatcher.none(), Integer.MAX_VALUE);
   }

   private Splitter(Splitter.Strategy var1, boolean var2, CharMatcher var3, int var4) {
      this.strategy = var1;
      this.omitEmptyStrings = var2;
      this.trimmer = var3;
      this.limit = var4;
   }

   public static Splitter fixedLength(int var0) {
      boolean var1;
      if (var0 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "The length may not be less than 1");
      return new Splitter(new Splitter.Strategy(var0) {
         final int val$length;

         {
            this.val$length = var1;
         }

         public Splitter.SplittingIterator iterator(Splitter var1, CharSequence var2) {
            return new Splitter.SplittingIterator(this, var1, var2) {
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public int separatorEnd(int var1) {
                  return var1;
               }

               @Override
               public int separatorStart(int var1) {
                  var1 += this.this$0.val$length;
                  if (var1 >= this.toSplit.length()) {
                     var1 = -1;
                  }

                  return var1;
               }
            };
         }
      });
   }

   public static Splitter on(char var0) {
      return on(CharMatcher.is(var0));
   }

   public static Splitter on(CharMatcher var0) {
      Preconditions.checkNotNull(var0);
      return new Splitter(new Splitter.Strategy(var0) {
         final CharMatcher val$separatorMatcher;

         {
            this.val$separatorMatcher = var1;
         }

         public Splitter.SplittingIterator iterator(Splitter var1, CharSequence var2) {
            return new Splitter.SplittingIterator(this, var1, var2) {
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               int separatorEnd(int var1) {
                  return var1 + 1;
               }

               @Override
               int separatorStart(int var1) {
                  return this.this$0.val$separatorMatcher.indexIn(this.toSplit, var1);
               }
            };
         }
      });
   }

   private static Splitter on(CommonPattern var0) {
      Preconditions.checkArgument(var0.matcher("").matches() ^ true, "The pattern may not match the empty string: %s", var0);
      return new Splitter(new Splitter.Strategy(var0) {
         final CommonPattern val$separatorPattern;

         {
            this.val$separatorPattern = var1;
         }

         public Splitter.SplittingIterator iterator(Splitter var1, CharSequence var2) {
            return new Splitter.SplittingIterator(this, var1, var2, this.val$separatorPattern.matcher(var2)) {
               final CommonMatcher val$matcher;

               {
                  this.val$matcher = var4;
               }

               @Override
               public int separatorEnd(int var1) {
                  return this.val$matcher.end();
               }

               @Override
               public int separatorStart(int var1) {
                  if (this.val$matcher.find(var1)) {
                     var1 = this.val$matcher.start();
                  } else {
                     var1 = -1;
                  }

                  return var1;
               }
            };
         }
      });
   }

   public static Splitter on(String var0) {
      boolean var1;
      if (var0.length() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "The separator may not be the empty string.");
      return var0.length() == 1 ? on(var0.charAt(0)) : new Splitter(new Splitter.Strategy(var0) {
         final String val$separator;

         {
            this.val$separator = var1;
         }

         public Splitter.SplittingIterator iterator(Splitter var1, CharSequence var2) {
            return new Splitter.SplittingIterator(this, var1, var2) {
               final <unrepresentable> this$0;

               {
                  this.this$0 = var1;
               }

               @Override
               public int separatorEnd(int var1) {
                  return var1 + this.this$0.val$separator.length();
               }

               @Override
               public int separatorStart(int var1) {
                  int var4 = this.this$0.val$separator.length();
                  int var3 = this.toSplit.length();

                  label23:
                  while (var1 <= var3 - var4) {
                     for (int var2 = 0; var2 < var4; var2++) {
                        if (this.toSplit.charAt(var2 + var1) != this.this$0.val$separator.charAt(var2)) {
                           var1++;
                           continue label23;
                        }
                     }

                     return var1;
                  }

                  return -1;
               }
            };
         }
      });
   }

   public static Splitter on(Pattern var0) {
      return on(new JdkPattern(var0));
   }

   public static Splitter onPattern(String var0) {
      return on(Platform.compilePattern(var0));
   }

   private Iterator<String> splittingIterator(CharSequence var1) {
      return this.strategy.iterator(this, var1);
   }

   public Splitter limit(int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "must be greater than zero: %s", var1);
      return new Splitter(this.strategy, this.omitEmptyStrings, this.trimmer, var1);
   }

   public Splitter omitEmptyStrings() {
      return new Splitter(this.strategy, true, this.trimmer, this.limit);
   }

   public Iterable<String> split(CharSequence var1) {
      Preconditions.checkNotNull(var1);
      return new Iterable<String>(this, var1) {
         final Splitter this$0;
         final CharSequence val$sequence;

         {
            this.this$0 = var1;
            this.val$sequence = var2;
         }

         @Override
         public Iterator<String> iterator() {
            return this.this$0.splittingIterator(this.val$sequence);
         }

         @Override
         public String toString() {
            Joiner var1 = Joiner.on(", ");
            StringBuilder var2 = new StringBuilder();
            var2.append('[');
            StringBuilder var3 = var1.appendTo(var2, this);
            var3.append(']');
            return var3.toString();
         }
      };
   }

   public List<String> splitToList(CharSequence var1) {
      Preconditions.checkNotNull(var1);
      Iterator var3 = this.splittingIterator(var1);
      ArrayList var2 = new ArrayList();

      while (var3.hasNext()) {
         var2.add((String)var3.next());
      }

      return Collections.unmodifiableList(var2);
   }

   public Splitter trimResults() {
      return this.trimResults(CharMatcher.whitespace());
   }

   public Splitter trimResults(CharMatcher var1) {
      Preconditions.checkNotNull(var1);
      return new Splitter(this.strategy, this.omitEmptyStrings, var1, this.limit);
   }

   public Splitter.MapSplitter withKeyValueSeparator(char var1) {
      return this.withKeyValueSeparator(on(var1));
   }

   public Splitter.MapSplitter withKeyValueSeparator(Splitter var1) {
      return new Splitter.MapSplitter(this, var1);
   }

   public Splitter.MapSplitter withKeyValueSeparator(String var1) {
      return this.withKeyValueSeparator(on(var1));
   }

   public static final class MapSplitter {
      private static final String INVALID_ENTRY_MESSAGE = "Chunk [%s] is not a valid entry";
      private final Splitter entrySplitter;
      private final Splitter outerSplitter;

      private MapSplitter(Splitter var1, Splitter var2) {
         this.outerSplitter = var1;
         this.entrySplitter = Preconditions.checkNotNull(var2);
      }

      public Map<String, String> split(CharSequence var1) {
         LinkedHashMap var2 = new LinkedHashMap();

         for (String var5 : this.outerSplitter.split(var1)) {
            Iterator var4 = this.entrySplitter.splittingIterator(var5);
            Preconditions.checkArgument(var4.hasNext(), "Chunk [%s] is not a valid entry", var5);
            String var3 = (String)var4.next();
            Preconditions.checkArgument(var2.containsKey(var3) ^ true, "Duplicate key [%s] found.", var3);
            Preconditions.checkArgument(var4.hasNext(), "Chunk [%s] is not a valid entry", var5);
            var2.put(var3, (String)var4.next());
            Preconditions.checkArgument(var4.hasNext() ^ true, "Chunk [%s] is not a valid entry", var5);
         }

         return Collections.unmodifiableMap(var2);
      }
   }

   private abstract static class SplittingIterator extends AbstractIterator<String> {
      int limit;
      int offset = 0;
      final boolean omitEmptyStrings;
      final CharSequence toSplit;
      final CharMatcher trimmer;

      protected SplittingIterator(Splitter var1, CharSequence var2) {
         this.trimmer = var1.trimmer;
         this.omitEmptyStrings = var1.omitEmptyStrings;
         this.limit = var1.limit;
         this.toSplit = var2;
      }

      @CheckForNull
      protected String computeNext() {
         int var1 = this.offset;

         while (true) {
            int var2 = this.offset;
            if (var2 == -1) {
               return this.endOfData();
            }

            var2 = this.separatorStart(var2);
            if (var2 == -1) {
               var2 = this.toSplit.length();
               this.offset = -1;
            } else {
               this.offset = this.separatorEnd(var2);
            }

            int var4 = this.offset;
            int var3 = var1;
            if (var4 != var1) {
               while (true) {
                  var1 = var2;
                  if (var3 >= var2) {
                     break;
                  }

                  var1 = var2;
                  if (!this.trimmer.matches(this.toSplit.charAt(var3))) {
                     break;
                  }

                  var3++;
               }

               while (var1 > var3 && this.trimmer.matches(this.toSplit.charAt(var1 - 1))) {
                  var1--;
               }

               if (!this.omitEmptyStrings || var3 != var1) {
                  var2 = this.limit;
                  if (var2 == 1) {
                     var1 = this.toSplit.length();
                     this.offset = -1;

                     while (true) {
                        var2 = var1;
                        if (var1 <= var3) {
                           break;
                        }

                        var2 = var1;
                        if (!this.trimmer.matches(this.toSplit.charAt(var1 - 1))) {
                           break;
                        }

                        var1--;
                     }
                  } else {
                     this.limit = var2 - 1;
                     var2 = var1;
                  }

                  return this.toSplit.subSequence(var3, var2).toString();
               }

               var1 = this.offset;
            } else {
               var2 = var4 + 1;
               this.offset = var2;
               if (var2 > this.toSplit.length()) {
                  this.offset = -1;
               }
            }
         }
      }

      abstract int separatorEnd(int var1);

      abstract int separatorStart(int var1);
   }

   private interface Strategy {
      Iterator<String> iterator(Splitter var1, CharSequence var2);
   }
}

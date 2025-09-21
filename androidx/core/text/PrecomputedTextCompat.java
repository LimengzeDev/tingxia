package androidx.core.text;

import android.os.Build.VERSION;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.style.MetricAffectingSpan;
import androidx.core.os.TraceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

public class PrecomputedTextCompat implements Spannable {
   private static final char LINE_FEED = '\n';
   private static Executor sExecutor;
   private static final Object sLock = new Object();
   private final int[] mParagraphEnds;
   private final PrecomputedTextCompat.Params mParams;
   private final Spannable mText;
   private final PrecomputedText mWrapped;

   private PrecomputedTextCompat(PrecomputedText var1, PrecomputedTextCompat.Params var2) {
      this.mText = var1;
      this.mParams = var2;
      this.mParagraphEnds = null;
      if (VERSION.SDK_INT < 29) {
         var1 = null;
      }

      this.mWrapped = var1;
   }

   private PrecomputedTextCompat(CharSequence var1, PrecomputedTextCompat.Params var2, int[] var3) {
      this.mText = new SpannableString(var1);
      this.mParams = var2;
      this.mParagraphEnds = var3;
      this.mWrapped = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static PrecomputedTextCompat create(CharSequence var0, PrecomputedTextCompat.Params var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);

      label641: {
         Throwable var10000;
         label647: {
            try {
               TraceCompat.beginSection("PrecomputedText");
               if (VERSION.SDK_INT >= 29 && var1.mWrapped != null) {
                  var98 = new PrecomputedTextCompat(PrecomputedText.create(var0, var1.mWrapped), var1);
                  break label641;
               }
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var10001 = false;
               break label647;
            }

            int var3;
            ArrayList var5;
            try {
               var5 = new ArrayList();
               var3 = var0.length();
            } catch (Throwable var94) {
               var10000 = var94;
               boolean var101 = false;
               break label647;
            }

            int var99 = 0;

            while (var99 < var3) {
               try {
                  var99 = TextUtils.indexOf(var0, '\n', var99, var3);
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var102 = false;
                  break label647;
               }

               if (var99 < 0) {
                  var99 = var3;
               } else {
                  var99++;
               }

               try {
                  var5.add(var99);
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var103 = false;
                  break label647;
               }
            }

            int[] var4;
            try {
               var4 = new int[var5.size()];
            } catch (Throwable var91) {
               var10000 = var91;
               boolean var104 = false;
               break label647;
            }

            var99 = 0;

            while (true) {
               try {
                  if (var99 >= var5.size()) {
                     break;
                  }

                  var4[var99] = (Integer)var5.get(var99);
               } catch (Throwable var90) {
                  var10000 = var90;
                  boolean var105 = false;
                  break label647;
               }

               var99++;
            }

            label604: {
               try {
                  if (VERSION.SDK_INT >= 23) {
                     android.text.StaticLayout.Builder.obtain(var0, 0, var0.length(), var1.getTextPaint(), Integer.MAX_VALUE)
                        .setBreakStrategy(var1.getBreakStrategy())
                        .setHyphenationFrequency(var1.getHyphenationFrequency())
                        .setTextDirection(var1.getTextDirection())
                        .build();
                     break label604;
                  }
               } catch (Throwable var89) {
                  var10000 = var89;
                  boolean var106 = false;
                  break label647;
               }

               try {
                  if (VERSION.SDK_INT >= 21) {
                     new StaticLayout(var0, var1.getTextPaint(), Integer.MAX_VALUE, Alignment.ALIGN_NORMAL, 1.0F, 0.0F, false);
                  }
               } catch (Throwable var88) {
                  var10000 = var88;
                  boolean var107 = false;
                  break label647;
               }
            }

            try {
               var97 = new PrecomputedTextCompat(var0, var1, var4);
            } catch (Throwable var87) {
               var10000 = var87;
               boolean var108 = false;
               break label647;
            }

            TraceCompat.endSection();
            return var97;
         }

         Throwable var96 = var10000;
         TraceCompat.endSection();
         throw var96;
      }

      TraceCompat.endSection();
      return var98;
   }

   public static Future<PrecomputedTextCompat> getTextFuture(CharSequence param0, PrecomputedTextCompat.Params param1, Executor param2) {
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
      // 00: new androidx/core/text/PrecomputedTextCompat$PrecomputedTextFutureTask
      // 03: dup
      // 04: aload 1
      // 05: aload 0
      // 06: invokespecial androidx/core/text/PrecomputedTextCompat$PrecomputedTextFutureTask.<init> (Landroidx/core/text/PrecomputedTextCompat$Params;Ljava/lang/CharSequence;)V
      // 09: astore 1
      // 0a: aload 2
      // 0b: astore 0
      // 0c: aload 2
      // 0d: ifnonnull 31
      // 10: getstatic androidx/core/text/PrecomputedTextCompat.sLock Ljava/lang/Object;
      // 13: astore 2
      // 14: aload 2
      // 15: monitorenter
      // 16: getstatic androidx/core/text/PrecomputedTextCompat.sExecutor Ljava/util/concurrent/Executor;
      // 19: ifnonnull 23
      // 1c: bipush 1
      // 1d: invokestatic java/util/concurrent/Executors.newFixedThreadPool (I)Ljava/util/concurrent/ExecutorService;
      // 20: putstatic androidx/core/text/PrecomputedTextCompat.sExecutor Ljava/util/concurrent/Executor;
      // 23: getstatic androidx/core/text/PrecomputedTextCompat.sExecutor Ljava/util/concurrent/Executor;
      // 26: astore 0
      // 27: aload 2
      // 28: monitorexit
      // 29: goto 31
      // 2c: astore 0
      // 2d: aload 2
      // 2e: monitorexit
      // 2f: aload 0
      // 30: athrow
      // 31: aload 0
      // 32: aload 1
      // 33: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 38: aload 1
      // 39: areturn
   }

   public char charAt(int var1) {
      return this.mText.charAt(var1);
   }

   public int getParagraphCount() {
      return VERSION.SDK_INT >= 29 ? this.mWrapped.getParagraphCount() : this.mParagraphEnds.length;
   }

   public int getParagraphEnd(int var1) {
      Preconditions.checkArgumentInRange(var1, 0, this.getParagraphCount(), "paraIndex");
      return VERSION.SDK_INT >= 29 ? this.mWrapped.getParagraphEnd(var1) : this.mParagraphEnds[var1];
   }

   public int getParagraphStart(int var1) {
      int var3 = this.getParagraphCount();
      byte var2 = 0;
      Preconditions.checkArgumentInRange(var1, 0, var3, "paraIndex");
      if (VERSION.SDK_INT >= 29) {
         return this.mWrapped.getParagraphStart(var1);
      } else {
         if (var1 == 0) {
            var1 = var2;
         } else {
            var1 = this.mParagraphEnds[var1 - 1];
         }

         return var1;
      }
   }

   public PrecomputedTextCompat.Params getParams() {
      return this.mParams;
   }

   public PrecomputedText getPrecomputedText() {
      Spannable var1 = this.mText;
      return var1 instanceof PrecomputedText ? (PrecomputedText)var1 : null;
   }

   public int getSpanEnd(Object var1) {
      return this.mText.getSpanEnd(var1);
   }

   public int getSpanFlags(Object var1) {
      return this.mText.getSpanFlags(var1);
   }

   public int getSpanStart(Object var1) {
      return this.mText.getSpanStart(var1);
   }

   public <T> T[] getSpans(int var1, int var2, Class<T> var3) {
      return (T[])(VERSION.SDK_INT >= 29 ? this.mWrapped.getSpans(var1, var2, var3) : this.mText.getSpans(var1, var2, var3));
   }

   public int length() {
      return this.mText.length();
   }

   public int nextSpanTransition(int var1, int var2, Class var3) {
      return this.mText.nextSpanTransition(var1, var2, var3);
   }

   public void removeSpan(Object var1) {
      if (!(var1 instanceof MetricAffectingSpan)) {
         if (VERSION.SDK_INT >= 29) {
            this.mWrapped.removeSpan(var1);
         } else {
            this.mText.removeSpan(var1);
         }
      } else {
         throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
      }
   }

   public void setSpan(Object var1, int var2, int var3, int var4) {
      if (!(var1 instanceof MetricAffectingSpan)) {
         if (VERSION.SDK_INT >= 29) {
            this.mWrapped.setSpan(var1, var2, var3, var4);
         } else {
            this.mText.setSpan(var1, var2, var3, var4);
         }
      } else {
         throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
      }
   }

   public CharSequence subSequence(int var1, int var2) {
      return this.mText.subSequence(var1, var2);
   }

   @Override
   public String toString() {
      return this.mText.toString();
   }

   public static final class Params {
      private final int mBreakStrategy;
      private final int mHyphenationFrequency;
      private final TextPaint mPaint;
      private final TextDirectionHeuristic mTextDir;
      final android.text.PrecomputedText.Params mWrapped;

      public Params(android.text.PrecomputedText.Params var1) {
         this.mPaint = var1.getTextPaint();
         this.mTextDir = var1.getTextDirection();
         this.mBreakStrategy = var1.getBreakStrategy();
         this.mHyphenationFrequency = var1.getHyphenationFrequency();
         if (VERSION.SDK_INT < 29) {
            var1 = null;
         }

         this.mWrapped = var1;
      }

      Params(TextPaint var1, TextDirectionHeuristic var2, int var3, int var4) {
         if (VERSION.SDK_INT >= 29) {
            this.mWrapped = new android.text.PrecomputedText.Params.Builder(var1)
               .setBreakStrategy(var3)
               .setHyphenationFrequency(var4)
               .setTextDirection(var2)
               .build();
         } else {
            this.mWrapped = null;
         }

         this.mPaint = var1;
         this.mTextDir = var2;
         this.mBreakStrategy = var3;
         this.mHyphenationFrequency = var4;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof PrecomputedTextCompat.Params)) {
            return false;
         } else {
            var1 = var1;
            return !this.equalsWithoutTextDirection(var1) ? false : VERSION.SDK_INT < 18 || this.mTextDir == var1.getTextDirection();
         }
      }

      public boolean equalsWithoutTextDirection(PrecomputedTextCompat.Params var1) {
         if (VERSION.SDK_INT >= 23) {
            if (this.mBreakStrategy != var1.getBreakStrategy()) {
               return false;
            }

            if (this.mHyphenationFrequency != var1.getHyphenationFrequency()) {
               return false;
            }
         }

         if (this.mPaint.getTextSize() != var1.getTextPaint().getTextSize()) {
            return false;
         } else if (this.mPaint.getTextScaleX() != var1.getTextPaint().getTextScaleX()) {
            return false;
         } else if (this.mPaint.getTextSkewX() != var1.getTextPaint().getTextSkewX()) {
            return false;
         } else {
            if (VERSION.SDK_INT >= 21) {
               if (this.mPaint.getLetterSpacing() != var1.getTextPaint().getLetterSpacing()) {
                  return false;
               }

               if (!TextUtils.equals(this.mPaint.getFontFeatureSettings(), var1.getTextPaint().getFontFeatureSettings())) {
                  return false;
               }
            }

            if (this.mPaint.getFlags() != var1.getTextPaint().getFlags()) {
               return false;
            } else {
               if (VERSION.SDK_INT >= 24) {
                  if (!this.mPaint.getTextLocales().equals(var1.getTextPaint().getTextLocales())) {
                     return false;
                  }
               } else if (VERSION.SDK_INT >= 17 && !this.mPaint.getTextLocale().equals(var1.getTextPaint().getTextLocale())) {
                  return false;
               }

               if (this.mPaint.getTypeface() == null) {
                  if (var1.getTextPaint().getTypeface() != null) {
                     return false;
                  }
               } else if (!this.mPaint.getTypeface().equals(var1.getTextPaint().getTypeface())) {
                  return false;
               }

               return true;
            }
         }
      }

      public int getBreakStrategy() {
         return this.mBreakStrategy;
      }

      public int getHyphenationFrequency() {
         return this.mHyphenationFrequency;
      }

      public TextDirectionHeuristic getTextDirection() {
         return this.mTextDir;
      }

      public TextPaint getTextPaint() {
         return this.mPaint;
      }

      @Override
      public int hashCode() {
         if (VERSION.SDK_INT >= 24) {
            return ObjectsCompat.hash(
               this.mPaint.getTextSize(),
               this.mPaint.getTextScaleX(),
               this.mPaint.getTextSkewX(),
               this.mPaint.getLetterSpacing(),
               this.mPaint.getFlags(),
               this.mPaint.getTextLocales(),
               this.mPaint.getTypeface(),
               this.mPaint.isElegantTextHeight(),
               this.mTextDir,
               this.mBreakStrategy,
               this.mHyphenationFrequency
            );
         } else if (VERSION.SDK_INT >= 21) {
            return ObjectsCompat.hash(
               this.mPaint.getTextSize(),
               this.mPaint.getTextScaleX(),
               this.mPaint.getTextSkewX(),
               this.mPaint.getLetterSpacing(),
               this.mPaint.getFlags(),
               this.mPaint.getTextLocale(),
               this.mPaint.getTypeface(),
               this.mPaint.isElegantTextHeight(),
               this.mTextDir,
               this.mBreakStrategy,
               this.mHyphenationFrequency
            );
         } else if (VERSION.SDK_INT >= 18) {
            return ObjectsCompat.hash(
               this.mPaint.getTextSize(),
               this.mPaint.getTextScaleX(),
               this.mPaint.getTextSkewX(),
               this.mPaint.getFlags(),
               this.mPaint.getTextLocale(),
               this.mPaint.getTypeface(),
               this.mTextDir,
               this.mBreakStrategy,
               this.mHyphenationFrequency
            );
         } else {
            return VERSION.SDK_INT >= 17
               ? ObjectsCompat.hash(
                  this.mPaint.getTextSize(),
                  this.mPaint.getTextScaleX(),
                  this.mPaint.getTextSkewX(),
                  this.mPaint.getFlags(),
                  this.mPaint.getTextLocale(),
                  this.mPaint.getTypeface(),
                  this.mTextDir,
                  this.mBreakStrategy,
                  this.mHyphenationFrequency
               )
               : ObjectsCompat.hash(
                  this.mPaint.getTextSize(),
                  this.mPaint.getTextScaleX(),
                  this.mPaint.getTextSkewX(),
                  this.mPaint.getFlags(),
                  this.mPaint.getTypeface(),
                  this.mTextDir,
                  this.mBreakStrategy,
                  this.mHyphenationFrequency
               );
         }
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("{");
         StringBuilder var2 = new StringBuilder();
         var2.append("textSize=");
         var2.append(this.mPaint.getTextSize());
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append(", textScaleX=");
         var2.append(this.mPaint.getTextScaleX());
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append(", textSkewX=");
         var2.append(this.mPaint.getTextSkewX());
         var1.append(var2.toString());
         if (VERSION.SDK_INT >= 21) {
            var2 = new StringBuilder();
            var2.append(", letterSpacing=");
            var2.append(this.mPaint.getLetterSpacing());
            var1.append(var2.toString());
            var2 = new StringBuilder();
            var2.append(", elegantTextHeight=");
            var2.append(this.mPaint.isElegantTextHeight());
            var1.append(var2.toString());
         }

         if (VERSION.SDK_INT >= 24) {
            var2 = new StringBuilder();
            var2.append(", textLocale=");
            var2.append(this.mPaint.getTextLocales());
            var1.append(var2.toString());
         } else if (VERSION.SDK_INT >= 17) {
            var2 = new StringBuilder();
            var2.append(", textLocale=");
            var2.append(this.mPaint.getTextLocale());
            var1.append(var2.toString());
         }

         var2 = new StringBuilder();
         var2.append(", typeface=");
         var2.append(this.mPaint.getTypeface());
         var1.append(var2.toString());
         if (VERSION.SDK_INT >= 26) {
            var2 = new StringBuilder();
            var2.append(", variationSettings=");
            var2.append(this.mPaint.getFontVariationSettings());
            var1.append(var2.toString());
         }

         var2 = new StringBuilder();
         var2.append(", textDir=");
         var2.append(this.mTextDir);
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append(", breakStrategy=");
         var2.append(this.mBreakStrategy);
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append(", hyphenationFrequency=");
         var2.append(this.mHyphenationFrequency);
         var1.append(var2.toString());
         var1.append("}");
         return var1.toString();
      }

      public static class Builder {
         private int mBreakStrategy;
         private int mHyphenationFrequency;
         private final TextPaint mPaint;
         private TextDirectionHeuristic mTextDir;

         public Builder(TextPaint var1) {
            this.mPaint = var1;
            if (VERSION.SDK_INT >= 23) {
               this.mBreakStrategy = 1;
               this.mHyphenationFrequency = 1;
            } else {
               this.mHyphenationFrequency = 0;
               this.mBreakStrategy = 0;
            }

            if (VERSION.SDK_INT >= 18) {
               this.mTextDir = TextDirectionHeuristics.FIRSTSTRONG_LTR;
            } else {
               this.mTextDir = null;
            }
         }

         public PrecomputedTextCompat.Params build() {
            return new PrecomputedTextCompat.Params(this.mPaint, this.mTextDir, this.mBreakStrategy, this.mHyphenationFrequency);
         }

         public PrecomputedTextCompat.Params.Builder setBreakStrategy(int var1) {
            this.mBreakStrategy = var1;
            return this;
         }

         public PrecomputedTextCompat.Params.Builder setHyphenationFrequency(int var1) {
            this.mHyphenationFrequency = var1;
            return this;
         }

         public PrecomputedTextCompat.Params.Builder setTextDirection(TextDirectionHeuristic var1) {
            this.mTextDir = var1;
            return this;
         }
      }
   }

   private static class PrecomputedTextFutureTask extends FutureTask<PrecomputedTextCompat> {
      PrecomputedTextFutureTask(PrecomputedTextCompat.Params var1, CharSequence var2) {
         super(new PrecomputedTextCompat.PrecomputedTextFutureTask.PrecomputedTextCallback(var1, var2));
      }

      private static class PrecomputedTextCallback implements Callable<PrecomputedTextCompat> {
         private PrecomputedTextCompat.Params mParams;
         private CharSequence mText;

         PrecomputedTextCallback(PrecomputedTextCompat.Params var1, CharSequence var2) {
            this.mParams = var1;
            this.mText = var2;
         }

         public PrecomputedTextCompat call() throws Exception {
            return PrecomputedTextCompat.create(this.mText, this.mParams);
         }
      }
   }
}

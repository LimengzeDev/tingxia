package com.google.android.material.internal;

import android.os.Build.VERSION;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.StaticLayout.Builder;
import android.text.TextUtils.TruncateAt;
import androidx.core.util.Preconditions;
import java.lang.reflect.Constructor;

final class StaticLayoutBuilderCompat {
   static final int DEFAULT_HYPHENATION_FREQUENCY;
   static final float DEFAULT_LINE_SPACING_ADD = 0.0F;
   static final float DEFAULT_LINE_SPACING_MULTIPLIER = 1.0F;
   private static final String TEXT_DIRS_CLASS = "android.text.TextDirectionHeuristics";
   private static final String TEXT_DIR_CLASS = "android.text.TextDirectionHeuristic";
   private static final String TEXT_DIR_CLASS_LTR = "LTR";
   private static final String TEXT_DIR_CLASS_RTL = "RTL";
   private static Constructor<StaticLayout> constructor;
   private static boolean initialized;
   private static Object textDirection;
   private Alignment alignment;
   private TruncateAt ellipsize;
   private int end;
   private int hyphenationFrequency;
   private boolean includePad;
   private boolean isRtl;
   private float lineSpacingAdd;
   private float lineSpacingMultiplier;
   private int maxLines;
   private final TextPaint paint;
   private CharSequence source;
   private int start;
   private final int width;

   static {
      byte var0;
      if (VERSION.SDK_INT >= 23) {
         var0 = 1;
      } else {
         var0 = 0;
      }

      DEFAULT_HYPHENATION_FREQUENCY = var0;
   }

   private StaticLayoutBuilderCompat(CharSequence var1, TextPaint var2, int var3) {
      this.source = var1;
      this.paint = var2;
      this.width = var3;
      this.start = 0;
      this.end = var1.length();
      this.alignment = Alignment.ALIGN_NORMAL;
      this.maxLines = Integer.MAX_VALUE;
      this.lineSpacingAdd = 0.0F;
      this.lineSpacingMultiplier = 1.0F;
      this.hyphenationFrequency = DEFAULT_HYPHENATION_FREQUENCY;
      this.includePad = true;
      this.ellipsize = null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void createConstructorWithReflection() throws StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException {
      if (!initialized) {
         Exception var10000;
         label84: {
            boolean var1;
            label79: {
               label78: {
                  try {
                     if (this.isRtl && VERSION.SDK_INT >= 23) {
                        break label78;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var10001 = false;
                     break label84;
                  }

                  var1 = false;
                  break label79;
               }

               var1 = true;
            }

            Class<TextDirectionHeuristic> var13;
            label85: {
               label86: {
                  try {
                     if (VERSION.SDK_INT >= 18) {
                        break label86;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     boolean var19 = false;
                     break label84;
                  }

                  ClassLoader var4;
                  label61: {
                     label60: {
                        try {
                           var4 = StaticLayoutBuilderCompat.class.getClassLoader();
                           if (this.isRtl) {
                              break label60;
                           }
                        } catch (Exception var10) {
                           var10000 = var10;
                           boolean var20 = false;
                           break label84;
                        }

                        var2 = "LTR";
                        break label61;
                     }

                     var2 = "RTL";
                  }

                  Class var3;
                  try {
                     var3 = var4.loadClass("android.text.TextDirectionHeuristic");
                     Class var18 = var4.loadClass("android.text.TextDirectionHeuristics");
                     textDirection = var18.getField(var2).get(var18);
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var21 = false;
                     break label84;
                  }

                  var13 = var3;
                  break label85;
               }

               Class<TextDirectionHeuristic> var17 = TextDirectionHeuristic.class;
               TextDirectionHeuristic var14;
               if (var1) {
                  try {
                     var14 = TextDirectionHeuristics.RTL;
                  } catch (Exception var9) {
                     var10000 = var9;
                     boolean var22 = false;
                     break label84;
                  }
               } else {
                  try {
                     var14 = TextDirectionHeuristics.LTR;
                  } catch (Exception var8) {
                     var10000 = var8;
                     boolean var23 = false;
                     break label84;
                  }
               }

               try {
                  textDirection = var14;
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var24 = false;
                  break label84;
               }

               var13 = var17;
            }

            try {
               Constructor var16 = StaticLayout.class
                  .getDeclaredConstructor(
                     CharSequence.class,
                     int.class,
                     int.class,
                     TextPaint.class,
                     int.class,
                     Alignment.class,
                     var13,
                     float.class,
                     float.class,
                     boolean.class,
                     TruncateAt.class,
                     int.class,
                     int.class
                  );
               constructor = var16;
               var16.setAccessible(true);
               initialized = true;
               return;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var25 = false;
            }
         }

         Exception var15 = var10000;
         throw new StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException(var15);
      }
   }

   public static StaticLayoutBuilderCompat obtain(CharSequence var0, TextPaint var1, int var2) {
      return new StaticLayoutBuilderCompat(var0, var1, var2);
   }

   public StaticLayout build() throws StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException {
      if (this.source == null) {
         this.source = "";
      }

      int var2 = Math.max(0, this.width);
      CharSequence var4 = this.source;
      CharSequence var3 = var4;
      if (this.maxLines == 1) {
         var3 = TextUtils.ellipsize(var4, this.paint, (float)var2, this.ellipsize);
      }

      this.end = Math.min(var3.length(), this.end);
      if (VERSION.SDK_INT < 23) {
         this.createConstructorWithReflection();

         try {
            return (StaticLayout)((Constructor)Preconditions.checkNotNull(constructor))
               .newInstance(
                  var3,
                  this.start,
                  this.end,
                  this.paint,
                  var2,
                  this.alignment,
                  Preconditions.checkNotNull(textDirection),
                  1.0F,
                  0.0F,
                  this.includePad,
                  null,
                  var2,
                  this.maxLines
               );
         } catch (Exception var5) {
            throw new StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException(var5);
         }
      } else {
         if (this.isRtl && this.maxLines == 1) {
            this.alignment = Alignment.ALIGN_OPPOSITE;
         }

         Builder var8 = Builder.obtain(var3, this.start, this.end, this.paint, var2);
         var8.setAlignment(this.alignment);
         var8.setIncludePad(this.includePad);
         TextDirectionHeuristic var6;
         if (this.isRtl) {
            var6 = TextDirectionHeuristics.RTL;
         } else {
            var6 = TextDirectionHeuristics.LTR;
         }

         var8.setTextDirection(var6);
         TruncateAt var7 = this.ellipsize;
         if (var7 != null) {
            var8.setEllipsize(var7);
         }

         var8.setMaxLines(this.maxLines);
         float var1 = this.lineSpacingAdd;
         if (var1 != 0.0F || this.lineSpacingMultiplier != 1.0F) {
            var8.setLineSpacing(var1, this.lineSpacingMultiplier);
         }

         if (this.maxLines > 1) {
            var8.setHyphenationFrequency(this.hyphenationFrequency);
         }

         return var8.build();
      }
   }

   public StaticLayoutBuilderCompat setAlignment(Alignment var1) {
      this.alignment = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setEllipsize(TruncateAt var1) {
      this.ellipsize = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setEnd(int var1) {
      this.end = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setHyphenationFrequency(int var1) {
      this.hyphenationFrequency = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setIncludePad(boolean var1) {
      this.includePad = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setIsRtl(boolean var1) {
      this.isRtl = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setLineSpacing(float var1, float var2) {
      this.lineSpacingAdd = var1;
      this.lineSpacingMultiplier = var2;
      return this;
   }

   public StaticLayoutBuilderCompat setMaxLines(int var1) {
      this.maxLines = var1;
      return this;
   }

   public StaticLayoutBuilderCompat setStart(int var1) {
      this.start = var1;
      return this;
   }

   static class StaticLayoutBuilderCompatException extends Exception {
      StaticLayoutBuilderCompatException(Throwable var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Error thrown initializing StaticLayout ");
         var2.append(var1.getMessage());
         super(var2.toString(), var1);
      }
   }
}

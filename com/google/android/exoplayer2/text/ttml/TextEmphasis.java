package com.google.android.exoplayer2.text.ttml;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.google.common.collect.Sets.SetView;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

final class TextEmphasis {
   private static final ImmutableSet<String> MARK_FILL_VALUES = ImmutableSet.of("filled", "open");
   public static final int MARK_SHAPE_AUTO = -1;
   private static final ImmutableSet<String> MARK_SHAPE_VALUES = ImmutableSet.of("dot", "sesame", "circle");
   public static final int POSITION_OUTSIDE = -2;
   private static final ImmutableSet<String> POSITION_VALUES = ImmutableSet.of("after", "before", "outside");
   private static final ImmutableSet<String> SINGLE_STYLE_VALUES = ImmutableSet.of("auto", "none");
   private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
   public final int markFill;
   public final int markShape;
   public final int position;

   private TextEmphasis(int var1, int var2, int var3) {
      this.markShape = var1;
      this.markFill = var2;
      this.position = var3;
   }

   public static TextEmphasis parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0 = Ascii.toLowerCase(var0.trim());
         return var0.isEmpty() ? null : parseWords(ImmutableSet.copyOf(TextUtils.split(var0, WHITESPACE_PATTERN)));
      }
   }

   private static TextEmphasis parseWords(ImmutableSet<String> var0) {
      byte var3;
      byte var4;
      byte var5;
      int var10;
      label105: {
         String var6 = (String)Iterables.getFirst(Sets.intersection(POSITION_VALUES, var0), "outside");
         var10 = var6.hashCode();
         var5 = 2;
         var3 = -1;
         var4 = 1;
         if (var10 != -1392885889) {
            if (var10 != -1106037339) {
               if (var10 == 92734940 && var6.equals("after")) {
                  var10 = 0;
                  break label105;
               }
            } else if (var6.equals("outside")) {
               var10 = 1;
               break label105;
            }
         } else if (var6.equals("before")) {
            var10 = 2;
            break label105;
         }

         var10 = -1;
      }

      byte var2;
      if (var10 != 0) {
         if (var10 != 1) {
            var2 = 1;
         } else {
            var2 = -2;
         }
      } else {
         var2 = 2;
      }

      SetView var19 = Sets.intersection(SINGLE_STYLE_VALUES, var0);
      if (!var19.isEmpty()) {
         label85: {
            String var9 = (String)var19.iterator().next();
            var10 = var9.hashCode();
            if (var10 != 3005871) {
               if (var10 == 3387192 && var9.equals("none")) {
                  var16 = 0;
                  break label85;
               }
            } else if (var9.equals("auto")) {
               var16 = var4;
               break label85;
            }

            var16 = -1;
         }

         if (var16 == 0) {
            var3 = 0;
         }

         return new TextEmphasis(var3, 0, var2);
      } else {
         var19 = Sets.intersection(MARK_FILL_VALUES, var0);
         SetView var7 = Sets.intersection(MARK_SHAPE_VALUES, var0);
         if (var19.isEmpty() && var7.isEmpty()) {
            return new TextEmphasis(-1, 0, var2);
         } else {
            label92: {
               String var21 = (String)Iterables.getFirst(var19, "filled");
               var10 = var21.hashCode();
               if (var10 != -1274499742) {
                  if (var10 == 3417674 && var21.equals("open")) {
                     var12 = 0;
                     break label92;
                  }
               } else if (var21.equals("filled")) {
                  var12 = 1;
                  break label92;
               }

               var12 = -1;
            }

            if (var12 != 0) {
               var4 = 1;
            } else {
               var4 = 2;
            }

            String var8 = (String)Iterables.getFirst(var7, "circle");
            var10 = var8.hashCode();
            byte var14;
            if (var10 != -1360216880) {
               if (var10 != -905816648) {
                  if (var10 != 99657) {
                     var14 = var3;
                  } else {
                     var14 = var3;
                     if (var8.equals("dot")) {
                        var14 = 0;
                     }
                  }
               } else {
                  var14 = var3;
                  if (var8.equals("sesame")) {
                     var14 = 1;
                  }
               }
            } else {
               var14 = var3;
               if (var8.equals("circle")) {
                  var14 = 2;
               }
            }

            var3 = var5;
            if (var14 != 0) {
               if (var14 != 1) {
                  var3 = 1;
               } else {
                  var3 = 3;
               }
            }

            return new TextEmphasis(var3, var4, var2);
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Position {
   }
}

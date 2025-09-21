package com.google.common.escape;

import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Escapers {
   private static final Escaper NULL_ESCAPER = new CharEscaper() {
      @Override
      public String escape(String var1) {
         return Preconditions.checkNotNull(var1);
      }

      @CheckForNull
      @Override
      protected char[] escape(char var1) {
         return null;
      }
   };

   private Escapers() {
   }

   static UnicodeEscaper asUnicodeEscaper(Escaper var0) {
      Preconditions.checkNotNull(var0);
      if (var0 instanceof UnicodeEscaper) {
         return (UnicodeEscaper)var0;
      } else if (var0 instanceof CharEscaper) {
         return wrap((CharEscaper)var0);
      } else {
         String var1 = String.valueOf(var0.getClass().getName());
         String var2;
         if (var1.length() != 0) {
            var2 = "Cannot create a UnicodeEscaper from: ".concat(var1);
         } else {
            var2 = new String("Cannot create a UnicodeEscaper from: ");
         }

         throw new IllegalArgumentException(var2);
      }
   }

   public static Escapers.Builder builder() {
      return new Escapers.Builder();
   }

   @CheckForNull
   public static String computeReplacement(CharEscaper var0, char var1) {
      return stringOrNull(var0.escape(var1));
   }

   @CheckForNull
   public static String computeReplacement(UnicodeEscaper var0, int var1) {
      return stringOrNull(var0.escape(var1));
   }

   public static Escaper nullEscaper() {
      return NULL_ESCAPER;
   }

   @CheckForNull
   private static String stringOrNull(@CheckForNull char[] var0) {
      String var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = new String(var0);
      }

      return var1;
   }

   private static UnicodeEscaper wrap(CharEscaper var0) {
      return new UnicodeEscaper(var0) {
         final CharEscaper val$escaper;

         {
            this.val$escaper = var1;
         }

         @CheckForNull
         @Override
         protected char[] escape(int var1) {
            if (var1 < 65536) {
               return this.val$escaper.escape((char)var1);
            } else {
               char[] var4 = new char[2];
               byte var3 = 0;
               Character.toChars(var1, var4, 0);
               char[] var7 = this.val$escaper.escape(var4[0]);
               char[] var5 = this.val$escaper.escape(var4[1]);
               if (var7 == null && var5 == null) {
                  return null;
               } else {
                  if (var7 != null) {
                     var1 = var7.length;
                  } else {
                     var1 = 1;
                  }

                  int var2;
                  if (var5 != null) {
                     var2 = var5.length;
                  } else {
                     var2 = 1;
                  }

                  char[] var6 = new char[var2 + var1];
                  if (var7 != null) {
                     for (int var9 = 0; var9 < var7.length; var9++) {
                        var6[var9] = var7[var9];
                     }
                  } else {
                     var6[0] = var4[0];
                  }

                  if (var5 != null) {
                     for (int var10 = var3; var10 < var5.length; var10++) {
                        var6[var1 + var10] = var5[var10];
                     }
                  } else {
                     var6[var1] = var4[1];
                  }

                  return var6;
               }
            }
         }
      };
   }

   public static final class Builder {
      private final Map<Character, String> replacementMap = new HashMap<>();
      private char safeMax;
      private char safeMin = 0;
      @CheckForNull
      private String unsafeReplacement;

      private Builder() {
         this.safeMax = '\uffff';
         this.unsafeReplacement = null;
      }

      public Escapers.Builder addEscape(char var1, String var2) {
         Preconditions.checkNotNull(var2);
         this.replacementMap.put(var1, var2);
         return this;
      }

      public Escaper build() {
         return new ArrayBasedCharEscaper(this, this.replacementMap, this.safeMin, this.safeMax) {
            @CheckForNull
            private final char[] replacementChars;
            final Escapers.Builder this$0;

            {
               this.this$0 = var1;
               char[] var5;
               if (var1.unsafeReplacement != null) {
                  var5 = var1.unsafeReplacement.toCharArray();
               } else {
                  var5 = null;
               }

               this.replacementChars = var5;
            }

            @CheckForNull
            @Override
            protected char[] escapeUnsafe(char var1) {
               return this.replacementChars;
            }
         };
      }

      public Escapers.Builder setSafeRange(char var1, char var2) {
         this.safeMin = var1;
         this.safeMax = var2;
         return this;
      }

      public Escapers.Builder setUnsafeReplacement(String var1) {
         this.unsafeReplacement = var1;
         return this;
      }
   }
}

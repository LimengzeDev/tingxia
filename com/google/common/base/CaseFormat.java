package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public enum CaseFormat {
   LOWER_CAMEL(CharMatcher.inRange('A', 'Z'), "") {
      @Override
      String normalizeFirstWord(String var1) {
         return Ascii.toLowerCase(var1);
      }

      @Override
      String normalizeWord(String var1) {
         return CaseFormat.firstCharOnlyToUpper(var1);
      }
   },
   LOWER_HYPHEN(CharMatcher.is('-'), "-") {
      @Override
      String convert(CaseFormat var1, String var2) {
         if (var1 == LOWER_UNDERSCORE) {
            return var2.replace('-', '_');
         } else {
            return var1 == UPPER_UNDERSCORE ? Ascii.toUpperCase(var2.replace('-', '_')) : super.convert(var1, var2);
         }
      }

      @Override
      String normalizeWord(String var1) {
         return Ascii.toLowerCase(var1);
      }
   },
   LOWER_UNDERSCORE(CharMatcher.is('_'), "_") {
      @Override
      String convert(CaseFormat var1, String var2) {
         if (var1 == LOWER_HYPHEN) {
            return var2.replace('_', '-');
         } else {
            return var1 == UPPER_UNDERSCORE ? Ascii.toUpperCase(var2) : super.convert(var1, var2);
         }
      }

      @Override
      String normalizeWord(String var1) {
         return Ascii.toLowerCase(var1);
      }
   },
   UPPER_CAMEL(CharMatcher.inRange('A', 'Z'), "") {
      @Override
      String normalizeWord(String var1) {
         return CaseFormat.firstCharOnlyToUpper(var1);
      }
   },
   UPPER_UNDERSCORE(CharMatcher.is('_'), "_") {
      @Override
      String convert(CaseFormat var1, String var2) {
         if (var1 == LOWER_HYPHEN) {
            return Ascii.toLowerCase(var2.replace('_', '-'));
         } else {
            return var1 == LOWER_UNDERSCORE ? Ascii.toLowerCase(var2) : super.convert(var1, var2);
         }
      }

      @Override
      String normalizeWord(String var1) {
         return Ascii.toUpperCase(var1);
      }
   };

   private static final CaseFormat[] $VALUES = $values();
   private final CharMatcher wordBoundary;
   private final String wordSeparator;

   private CaseFormat(CharMatcher var3, String var4) {
      this.wordBoundary = var3;
      this.wordSeparator = var4;
   }

   private static String firstCharOnlyToUpper(String var0) {
      if (!var0.isEmpty()) {
         char var1 = Ascii.toUpperCase(var0.charAt(0));
         String var2 = Ascii.toLowerCase(var0.substring(1));
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 1);
         var3.append(var1);
         var3.append(var2);
         var0 = var3.toString();
      }

      return var0;
   }

   String convert(CaseFormat var1, String var2) {
      StringBuilder var5 = null;
      int var3 = 0;
      int var4 = -1;

      while (true) {
         var4 = this.wordBoundary.indexIn(var2, var4 + 1);
         if (var4 == -1) {
            String var6;
            if (var3 == 0) {
               var6 = var1.normalizeFirstWord(var2);
            } else {
               java.util.Objects.requireNonNull(var5);
               var5 = var5;
               var5.append(var1.normalizeWord(var2.substring(var3)));
               var6 = var5.toString();
            }

            return var6;
         }

         if (var3 == 0) {
            var5 = new StringBuilder(var2.length() + var1.wordSeparator.length() * 4);
            var5.append(var1.normalizeFirstWord(var2.substring(var3, var4)));
         } else {
            java.util.Objects.requireNonNull(var5);
            var5.append(var1.normalizeWord(var2.substring(var3, var4)));
         }

         var5.append(var1.wordSeparator);
         var3 = this.wordSeparator.length() + var4;
      }
   }

   public Converter<String, String> converterTo(CaseFormat var1) {
      return new CaseFormat.StringConverter(this, var1);
   }

   String normalizeFirstWord(String var1) {
      return this.normalizeWord(var1);
   }

   abstract String normalizeWord(String var1);

   public final String to(CaseFormat var1, String var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      if (var1 != this) {
         var2 = this.convert(var1, var2);
      }

      return var2;
   }

   private static final class StringConverter extends Converter<String, String> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final CaseFormat sourceFormat;
      private final CaseFormat targetFormat;

      StringConverter(CaseFormat var1, CaseFormat var2) {
         this.sourceFormat = Preconditions.checkNotNull(var1);
         this.targetFormat = Preconditions.checkNotNull(var2);
      }

      protected String doBackward(String var1) {
         return this.targetFormat.to(this.sourceFormat, var1);
      }

      protected String doForward(String var1) {
         return this.sourceFormat.to(this.targetFormat, var1);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var4 = var1 instanceof CaseFormat.StringConverter;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.sourceFormat.equals(var1.sourceFormat)) {
               var2 = var3;
               if (this.targetFormat.equals(var1.targetFormat)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
      }

      @Override
      public String toString() {
         String var3 = String.valueOf(this.sourceFormat);
         String var2 = String.valueOf(this.targetFormat);
         StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + 14 + String.valueOf(var2).length());
         var1.append(var3);
         var1.append(".converterTo(");
         var1.append(var2);
         var1.append(")");
         return var1.toString();
      }
   }
}

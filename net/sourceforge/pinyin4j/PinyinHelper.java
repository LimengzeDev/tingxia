package net.sourceforge.pinyin4j;

import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

public class PinyinHelper {
   private PinyinHelper() {
   }

   private static String[] convertToGwoyeuRomatzyhStringArray(char var0) {
      String[] var3 = getUnformattedHanyuPinyinStringArray(var0);
      if (var3 == null) {
         return null;
      } else {
         String[] var2 = new String[var3.length];

         for (int var1 = 0; var1 < var3.length; var1++) {
            var2[var1] = GwoyeuRomatzyhTranslator.convertHanyuPinyinToGwoyeuRomatzyh(var3[var1]);
         }

         return var2;
      }
   }

   private static String[] convertToTargetPinyinStringArray(char var0, PinyinRomanizationType var1) {
      String[] var3 = getUnformattedHanyuPinyinStringArray(var0);
      if (var3 == null) {
         return null;
      } else {
         String[] var4 = new String[var3.length];

         for (int var2 = 0; var2 < var3.length; var2++) {
            var4[var2] = PinyinRomanizationTranslator.convertRomanizationSystem(var3[var2], PinyinRomanizationType.HANYU_PINYIN, var1);
         }

         return var4;
      }
   }

   private static String getFirstHanyuPinyinString(char var0, HanyuPinyinOutputFormat var1) throws BadHanyuPinyinOutputFormatCombination {
      String[] var2 = getFormattedHanyuPinyinStringArray(var0, var1);
      return var2 != null && var2.length > 0 ? var2[0] : null;
   }

   private static String[] getFormattedHanyuPinyinStringArray(char var0, HanyuPinyinOutputFormat var1) throws BadHanyuPinyinOutputFormatCombination {
      String[] var3 = getUnformattedHanyuPinyinStringArray(var0);
      if (var3 == null) {
         return null;
      } else {
         for (int var2 = 0; var2 < var3.length; var2++) {
            var3[var2] = PinyinFormatter.formatHanyuPinyin(var3[var2], var1);
         }

         return var3;
      }
   }

   private static String[] getUnformattedHanyuPinyinStringArray(char var0) {
      return ChineseToPinyinResource.getInstance().getHanyuPinyinStringArray(var0);
   }

   public static String[] toGwoyeuRomatzyhStringArray(char var0) {
      return convertToGwoyeuRomatzyhStringArray(var0);
   }

   public static String toHanyuPinyinString(String var0, HanyuPinyinOutputFormat var1, String var2) throws BadHanyuPinyinOutputFormatCombination {
      StringBuffer var4 = new StringBuffer();

      for (int var3 = 0; var3 < var0.length(); var3++) {
         String var5 = getFirstHanyuPinyinString(var0.charAt(var3), var1);
         if (var5 != null) {
            var4.append(var5);
            if (var3 != var0.length() - 1) {
               var4.append(var2);
            }
         } else {
            var4.append(var0.charAt(var3));
         }
      }

      return var4.toString();
   }

   public static String[] toHanyuPinyinStringArray(char var0) {
      return getUnformattedHanyuPinyinStringArray(var0);
   }

   public static String[] toHanyuPinyinStringArray(char var0, HanyuPinyinOutputFormat var1) throws BadHanyuPinyinOutputFormatCombination {
      return getFormattedHanyuPinyinStringArray(var0, var1);
   }

   public static String[] toMPS2PinyinStringArray(char var0) {
      return convertToTargetPinyinStringArray(var0, PinyinRomanizationType.MPS2_PINYIN);
   }

   public static String[] toTongyongPinyinStringArray(char var0) {
      return convertToTargetPinyinStringArray(var0, PinyinRomanizationType.TONGYONG_PINYIN);
   }

   public static String[] toWadeGilesPinyinStringArray(char var0) {
      return convertToTargetPinyinStringArray(var0, PinyinRomanizationType.WADEGILES_PINYIN);
   }

   public static String[] toYalePinyinStringArray(char var0) {
      return convertToTargetPinyinStringArray(var0, PinyinRomanizationType.YALE_PINYIN);
   }
}

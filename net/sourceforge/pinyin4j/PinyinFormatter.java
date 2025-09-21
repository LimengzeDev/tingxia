package net.sourceforge.pinyin4j;

import net.sourceforge.pinyin4j.format.HanyuPinyinCaseType;
import net.sourceforge.pinyin4j.format.HanyuPinyinOutputFormat;
import net.sourceforge.pinyin4j.format.HanyuPinyinToneType;
import net.sourceforge.pinyin4j.format.HanyuPinyinVCharType;
import net.sourceforge.pinyin4j.format.exception.BadHanyuPinyinOutputFormatCombination;

class PinyinFormatter {
   private static String convertToneNumber2ToneMark(String var0) {
      var0 = var0.toLowerCase();
      String var7 = var0;
      if (var0.matches("[a-z]*[1-5]?")) {
         if (var0.matches("[a-z]*[1-5]")) {
            int var6 = Character.getNumericValue(var0.charAt(var0.length() - 1));
            char var2 = 'a';
            int var4 = var0.indexOf(97);
            int var5 = var0.indexOf(101);
            int var3 = var0.indexOf("ou");
            if (-1 != var4) {
               var3 = var4;
            } else if (-1 != var5) {
               var3 = var5;
               var2 = 'e';
            } else if (-1 != var3) {
               var2 = "ou".charAt(0);
            } else {
               var3 = var0.length() - 1;

               while (true) {
                  if (var3 < 0) {
                     var2 = '$';
                     var3 = -1;
                     break;
                  }

                  if (String.valueOf(var0.charAt(var3)).matches("[aeiouv]")) {
                     var2 = var0.charAt(var3);
                     break;
                  }

                  var3--;
               }
            }

            var7 = var0;
            if ('$' != var2) {
               var7 = var0;
               if (-1 != var3) {
                  char var1 = "āáăàaēéĕèeīíĭìiōóŏòoūúŭùuǖǘǚǜü".charAt("aeiouv".indexOf(var2) * 5 + (var6 - 1));
                  StringBuffer var10 = new StringBuffer();
                  var10.append(var0.substring(0, var3).replaceAll("v", "ü"));
                  var10.append(var1);
                  var10.append(var0.substring(var3 + 1, var0.length() - 1).replaceAll("v", "ü"));
                  var7 = var10.toString();
               }
            }

            return var7;
         }

         var7 = var0.replaceAll("v", "ü");
      }

      return var7;
   }

   static String formatHanyuPinyin(String var0, HanyuPinyinOutputFormat var1) throws BadHanyuPinyinOutputFormatCombination {
      if (HanyuPinyinToneType.WITH_TONE_MARK != var1.getToneType()
         || HanyuPinyinVCharType.WITH_V != var1.getVCharType() && HanyuPinyinVCharType.WITH_U_AND_COLON != var1.getVCharType()) {
         String var2;
         if (HanyuPinyinToneType.WITHOUT_TONE == var1.getToneType()) {
            var2 = var0.replaceAll("[1-5]", "");
         } else {
            var2 = var0;
            if (HanyuPinyinToneType.WITH_TONE_MARK == var1.getToneType()) {
               var2 = convertToneNumber2ToneMark(var0.replaceAll("u:", "v"));
            }
         }

         if (HanyuPinyinVCharType.WITH_V == var1.getVCharType()) {
            var0 = var2.replaceAll("u:", "v");
         } else {
            var0 = var2;
            if (HanyuPinyinVCharType.WITH_U_UNICODE == var1.getVCharType()) {
               var0 = var2.replaceAll("u:", "ü");
            }
         }

         var2 = var0;
         if (HanyuPinyinCaseType.UPPERCASE == var1.getCaseType()) {
            var2 = var0.toUpperCase();
         }

         return var2;
      } else {
         throw new BadHanyuPinyinOutputFormatCombination("tone marks cannot be added to v or u:");
      }
   }
}

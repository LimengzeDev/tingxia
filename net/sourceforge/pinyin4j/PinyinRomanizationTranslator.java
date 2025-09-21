package net.sourceforge.pinyin4j;

import com.hp.hpl.sparta.ParseException;

class PinyinRomanizationTranslator {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static String convertRomanizationSystem(String var0, PinyinRomanizationType var1, PinyinRomanizationType var2) {
      String var5 = TextHelper.extractPinyinString(var0);
      String var4 = TextHelper.extractToneNumber(var0);
      Object var3 = null;

      ParseException var10000;
      label28: {
         try {
            StringBuilder var8 = new StringBuilder();
            var8.append("//");
            var8.append(var1.getTagName());
            var8.append("[text()='");
            var8.append(var5);
            var8.append("']");
            var0 = var8.toString();
            var14 = PinyinRomanizationResource.getInstance().getPinyinMappingDoc().xpathSelectElement(var0);
         } catch (ParseException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label28;
         }

         if (var14 == null) {
            return (String)var3;
         }

         try {
            StringBuilder var12 = new StringBuilder();
            var12.append("../");
            var12.append(var2.getTagName());
            var12.append("/text()");
            var0 = var14.xpathSelectString(var12.toString());
            StringBuilder var15 = new StringBuilder();
            var15.append(var0);
            var15.append(var4);
            return var15.toString();
         } catch (ParseException var6) {
            var10000 = var6;
            boolean var16 = false;
         }
      }

      ParseException var11 = var10000;
      var11.printStackTrace();
      return (String)var3;
   }
}

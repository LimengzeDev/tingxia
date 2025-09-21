package net.sourceforge.pinyin4j;

import com.hp.hpl.sparta.ParseException;

class GwoyeuRomatzyhTranslator {
   private static String[] tones = new String[]{"_I", "_II", "_III", "_IV", "_V"};

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static String convertHanyuPinyinToGwoyeuRomatzyh(String var0) {
      String var3 = TextHelper.extractPinyinString(var0);
      String var2 = TextHelper.extractToneNumber(var0);
      Object var1 = null;

      ParseException var10000;
      label28: {
         try {
            StringBuilder var6 = new StringBuilder();
            var6.append("//");
            var6.append(PinyinRomanizationType.HANYU_PINYIN.getTagName());
            var6.append("[text()='");
            var6.append(var3);
            var6.append("']");
            var0 = var6.toString();
            var11 = GwoyeuRomatzyhResource.getInstance().getPinyinToGwoyeuMappingDoc().xpathSelectElement(var0);
         } catch (ParseException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label28;
         }

         if (var11 == null) {
            return (String)var1;
         }

         try {
            StringBuilder var10 = new StringBuilder();
            var10.append("../");
            var10.append(PinyinRomanizationType.GWOYEU_ROMATZYH.getTagName());
            var10.append(tones[Integer.parseInt(var2) - 1]);
            var10.append("/text()");
            return var11.xpathSelectString(var10.toString());
         } catch (ParseException var4) {
            var10000 = var4;
            boolean var12 = false;
         }
      }

      ParseException var9 = var10000;
      var9.printStackTrace();
      return (String)var1;
   }
}

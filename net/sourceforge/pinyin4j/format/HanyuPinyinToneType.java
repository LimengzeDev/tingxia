package net.sourceforge.pinyin4j.format;

public class HanyuPinyinToneType {
   public static final HanyuPinyinToneType WITHOUT_TONE = new HanyuPinyinToneType("WITHOUT_TONE");
   public static final HanyuPinyinToneType WITH_TONE_MARK = new HanyuPinyinToneType("WITH_TONE_MARK");
   public static final HanyuPinyinToneType WITH_TONE_NUMBER = new HanyuPinyinToneType("WITH_TONE_NUMBER");
   protected String name;

   protected HanyuPinyinToneType(String var1) {
      this.setName(var1);
   }

   public String getName() {
      return this.name;
   }

   protected void setName(String var1) {
      this.name = var1;
   }
}

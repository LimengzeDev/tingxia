package net.sourceforge.pinyin4j.format;

public class HanyuPinyinVCharType {
   public static final HanyuPinyinVCharType WITH_U_AND_COLON = new HanyuPinyinVCharType("WITH_U_AND_COLON");
   public static final HanyuPinyinVCharType WITH_U_UNICODE = new HanyuPinyinVCharType("WITH_U_UNICODE");
   public static final HanyuPinyinVCharType WITH_V = new HanyuPinyinVCharType("WITH_V");
   protected String name;

   protected HanyuPinyinVCharType(String var1) {
      this.setName(var1);
   }

   public String getName() {
      return this.name;
   }

   protected void setName(String var1) {
      this.name = var1;
   }
}

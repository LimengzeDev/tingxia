package net.sourceforge.pinyin4j;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

class ChineseToPinyinResource {
   private Properties unicodeToHanyuPinyinTable = null;

   private ChineseToPinyinResource() {
      this.initializeResource();
   }

   private String getHanyuPinyinRecordFromChar(char var1) {
      String var2 = Integer.toHexString(var1).toUpperCase();
      var2 = this.getUnicodeToHanyuPinyinTable().getProperty(var2);
      if (!this.isValidRecord(var2)) {
         var2 = null;
      }

      return var2;
   }

   static ChineseToPinyinResource getInstance() {
      return ChineseToPinyinResource.ChineseToPinyinResourceHolder.theInstance;
   }

   private Properties getUnicodeToHanyuPinyinTable() {
      return this.unicodeToHanyuPinyinTable;
   }

   private void initializeResource() {
      try {
         Properties var1 = new Properties();
         this.setUnicodeToHanyuPinyinTable(var1);
         this.getUnicodeToHanyuPinyinTable().load(ResourceHelper.getResourceInputStream("/pinyindb/unicode_to_hanyu_pinyin.txt"));
      } catch (FileNotFoundException var2) {
         var2.printStackTrace();
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }

   private boolean isValidRecord(String var1) {
      return var1 != null && !var1.equals("(none0)") && var1.startsWith("(") && var1.endsWith(")");
   }

   private void setUnicodeToHanyuPinyinTable(Properties var1) {
      this.unicodeToHanyuPinyinTable = var1;
   }

   String[] getHanyuPinyinStringArray(char var1) {
      String var2 = this.getHanyuPinyinRecordFromChar(var1);
      return var2 != null ? var2.substring(var2.indexOf("(") + 1, var2.lastIndexOf(")")).split(",") : null;
   }

   private static class ChineseToPinyinResourceHolder {
      static final ChineseToPinyinResource theInstance = new ChineseToPinyinResource();
   }

   class Field {
      static final String COMMA = ",";
      static final String LEFT_BRACKET = "(";
      static final String RIGHT_BRACKET = ")";
      final ChineseToPinyinResource this$0;

      Field(ChineseToPinyinResource var1) {
         this.this$0 = var1;
      }
   }
}

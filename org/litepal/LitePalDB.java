package org.litepal;

import java.util.ArrayList;
import java.util.List;
import org.litepal.parser.LitePalConfig;
import org.litepal.parser.LitePalParser;

public class LitePalDB {
   private List<String> classNames;
   private String dbName;
   private boolean isExternalStorage = false;
   private String storage;
   private int version;

   public LitePalDB(String var1, int var2) {
      this.dbName = var1;
      this.version = var2;
   }

   public static LitePalDB fromDefault(String var0) {
      LitePalConfig var1 = LitePalParser.parseLitePalConfiguration();
      LitePalDB var2 = new LitePalDB(var0, var1.getVersion());
      var2.setStorage(var1.getStorage());
      var2.setClassNames(var1.getClassNames());
      return var2;
   }

   public void addClassName(String var1) {
      this.getClassNames().add(var1);
   }

   public List<String> getClassNames() {
      List var1 = this.classNames;
      if (var1 == null) {
         ArrayList var2 = new ArrayList();
         this.classNames = var2;
         var2.add("org.litepal.model.Table_Schema");
      } else if (var1.isEmpty()) {
         this.classNames.add("org.litepal.model.Table_Schema");
      }

      return this.classNames;
   }

   public String getDbName() {
      return this.dbName;
   }

   public String getStorage() {
      return this.storage;
   }

   public int getVersion() {
      return this.version;
   }

   public boolean isExternalStorage() {
      return this.isExternalStorage;
   }

   void setClassNames(List<String> var1) {
      this.classNames = var1;
   }

   public void setExternalStorage(boolean var1) {
      this.isExternalStorage = var1;
   }

   public void setStorage(String var1) {
      this.storage = var1;
   }
}

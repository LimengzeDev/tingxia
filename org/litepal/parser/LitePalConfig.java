package org.litepal.parser;

import java.util.ArrayList;
import java.util.List;

public class LitePalConfig {
   private String cases;
   private List<String> classNames;
   private String dbName;
   private String storage;
   private int version;

   public void addClassName(String var1) {
      this.getClassNames().add(var1);
   }

   public String getCases() {
      return this.cases;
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

   public void setCases(String var1) {
      this.cases = var1;
   }

   public void setClassNames(List<String> var1) {
      this.classNames = var1;
   }

   public void setDbName(String var1) {
      this.dbName = var1;
   }

   public void setStorage(String var1) {
      this.storage = var1;
   }

   public void setVersion(int var1) {
      this.version = var1;
   }
}

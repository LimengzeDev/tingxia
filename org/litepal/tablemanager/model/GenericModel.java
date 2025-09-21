package org.litepal.tablemanager.model;

public class GenericModel {
   private String getMethodName;
   private String tableName;
   private String valueColumnName;
   private String valueColumnType;
   private String valueIdColumnName;

   public String getGetMethodName() {
      return this.getMethodName;
   }

   public String getTableName() {
      return this.tableName;
   }

   public String getValueColumnName() {
      return this.valueColumnName;
   }

   public String getValueColumnType() {
      return this.valueColumnType;
   }

   public String getValueIdColumnName() {
      return this.valueIdColumnName;
   }

   public void setGetMethodName(String var1) {
      this.getMethodName = var1;
   }

   public void setTableName(String var1) {
      this.tableName = var1;
   }

   public void setValueColumnName(String var1) {
      this.valueColumnName = var1;
   }

   public void setValueColumnType(String var1) {
      this.valueColumnType = var1;
   }

   public void setValueIdColumnName(String var1) {
      this.valueIdColumnName = var1;
   }
}

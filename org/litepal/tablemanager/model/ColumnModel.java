package org.litepal.tablemanager.model;

import android.text.TextUtils;

public class ColumnModel {
   private String columnName;
   private String columnType;
   private String defaultValue;
   private boolean hasIndex;
   private boolean isNullable = true;
   private boolean isUnique = false;

   public ColumnModel() {
      this.defaultValue = "";
      this.hasIndex = false;
   }

   public String getColumnName() {
      return this.columnName;
   }

   public String getColumnType() {
      return this.columnType;
   }

   public String getDefaultValue() {
      return this.defaultValue;
   }

   public boolean hasIndex() {
      return this.hasIndex;
   }

   public boolean isIdColumn() {
      boolean var1;
      if (!"_id".equalsIgnoreCase(this.columnName) && !"id".equalsIgnoreCase(this.columnName)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isNullable() {
      return this.isNullable;
   }

   public boolean isUnique() {
      return this.isUnique;
   }

   public void setColumnName(String var1) {
      this.columnName = var1;
   }

   public void setColumnType(String var1) {
      this.columnType = var1;
   }

   public void setDefaultValue(String var1) {
      if ("text".equalsIgnoreCase(this.columnType)) {
         if (!TextUtils.isEmpty(var1)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("'");
            var2.append(var1);
            var2.append("'");
            this.defaultValue = var2.toString();
         }
      } else {
         this.defaultValue = var1;
      }
   }

   public void setHasIndex(boolean var1) {
      this.hasIndex = var1;
   }

   public void setNullable(boolean var1) {
      this.isNullable = var1;
   }

   public void setUnique(boolean var1) {
      this.isUnique = var1;
   }
}

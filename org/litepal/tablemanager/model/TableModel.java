package org.litepal.tablemanager.model;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import org.litepal.util.BaseUtility;

public class TableModel {
   private String className;
   private Map<String, ColumnModel> columnModelMap = new HashMap<>();
   private String tableName;

   public void addColumnModel(ColumnModel var1) {
      this.columnModelMap.put(BaseUtility.changeCase(var1.getColumnName()), var1);
   }

   public boolean containsColumn(String var1) {
      return this.columnModelMap.containsKey(BaseUtility.changeCase(var1));
   }

   public String getClassName() {
      return this.className;
   }

   public ColumnModel getColumnModelByName(String var1) {
      return this.columnModelMap.get(BaseUtility.changeCase(var1));
   }

   public Collection<ColumnModel> getColumnModels() {
      return this.columnModelMap.values();
   }

   public String getTableName() {
      return this.tableName;
   }

   public void removeColumnModelByName(String var1) {
      this.columnModelMap.remove(BaseUtility.changeCase(var1));
   }

   public void setClassName(String var1) {
      this.className = var1;
   }

   public void setTableName(String var1) {
      this.tableName = var1;
   }
}

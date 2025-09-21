package org.litepal.tablemanager.model;

public class AssociationsModel {
   private String associatedTableName;
   private int associationType;
   private String tableHoldsForeignKey;
   private String tableName;

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof AssociationsModel) {
         var1 = var1;
         if (var1.getTableName() != null
            && var1.getAssociatedTableName() != null
            && var1.getAssociationType() == this.associationType
            && var1.getTableHoldsForeignKey().equals(this.tableHoldsForeignKey)) {
            if (var1.getTableName().equals(this.tableName)
               && var1.getAssociatedTableName().equals(this.associatedTableName)
               && var1.getTableHoldsForeignKey().equals(this.tableHoldsForeignKey)) {
               return true;
            }

            if (var1.getTableName().equals(this.associatedTableName)
               && var1.getAssociatedTableName().equals(this.tableName)
               && var1.getTableHoldsForeignKey().equals(this.tableHoldsForeignKey)) {
               return true;
            }
         }
      }

      return false;
   }

   public String getAssociatedTableName() {
      return this.associatedTableName;
   }

   public int getAssociationType() {
      return this.associationType;
   }

   public String getTableHoldsForeignKey() {
      return this.tableHoldsForeignKey;
   }

   public String getTableName() {
      return this.tableName;
   }

   public void setAssociatedTableName(String var1) {
      this.associatedTableName = var1;
   }

   public void setAssociationType(int var1) {
      this.associationType = var1;
   }

   public void setTableHoldsForeignKey(String var1) {
      this.tableHoldsForeignKey = var1;
   }

   public void setTableName(String var1) {
      this.tableName = var1;
   }
}

package org.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.tablemanager.model.ColumnModel;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.util.DBUtility;
import org.litepal.util.LitePalLog;

public class Upgrader extends AssociationUpdater {
   private boolean hasConstraintChanged;
   protected TableModel mTableModel;
   protected TableModel mTableModelDB;

   private void addColumns(List<ColumnModel> var1) {
      LitePalLog.d("AssociationUpdater", "do addColumn");
      this.execute(this.getAddColumnSQLs(var1), this.mDb);

      for (ColumnModel var2 : var1) {
         this.mTableModelDB.addColumnModel(var2);
      }
   }

   private void changeColumnsConstraints() {
      if (this.hasConstraintChanged) {
         LitePalLog.d("AssociationUpdater", "do changeColumnsConstraints");
         this.execute(this.getChangeColumnsConstraintsSQL(), this.mDb);
      }
   }

   private void changeColumnsType(List<ColumnModel> var1) {
      LitePalLog.d("AssociationUpdater", "do changeColumnsType");
      ArrayList var3 = new ArrayList();
      if (var1 != null && !var1.isEmpty()) {
         Iterator var2 = var1.iterator();

         while (var2.hasNext()) {
            var3.add(((ColumnModel)var2.next()).getColumnName());
         }
      }

      this.removeColumns(var3);
      this.addColumns(var1);
   }

   private List<ColumnModel> findColumnTypesToChange() {
      ArrayList var1 = new ArrayList();

      for (ColumnModel var4 : this.mTableModelDB.getColumnModels()) {
         for (ColumnModel var5 : this.mTableModel.getColumnModels()) {
            if (var4.getColumnName().equalsIgnoreCase(var5.getColumnName())) {
               if (!var4.getColumnType().equalsIgnoreCase(var5.getColumnType())
                  && (!var5.getColumnType().equalsIgnoreCase("blob") || !TextUtils.isEmpty(var4.getColumnType()))) {
                  var1.add(var5);
               }

               if (!this.hasConstraintChanged) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("default value db is:");
                  var6.append(var4.getDefaultValue());
                  var6.append(", default value is:");
                  var6.append(var5.getDefaultValue());
                  LitePalLog.d("AssociationUpdater", var6.toString());
                  if (var4.isNullable() != var5.isNullable()
                     || !var4.getDefaultValue().equalsIgnoreCase(var5.getDefaultValue())
                     || var4.hasIndex() != var5.hasIndex()
                     || var4.isUnique() && !var5.isUnique()) {
                     this.hasConstraintChanged = true;
                  }
               }
            }
         }
      }

      return var1;
   }

   private List<ColumnModel> findColumnsToAdd() {
      ArrayList var1 = new ArrayList();

      for (ColumnModel var3 : this.mTableModel.getColumnModels()) {
         String var4 = var3.getColumnName();
         if (!this.mTableModelDB.containsColumn(var4)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   private List<String> findColumnsToRemove() {
      String var1 = this.mTableModel.getTableName();
      ArrayList var2 = new ArrayList();
      Iterator var4 = this.mTableModelDB.getColumnModels().iterator();

      while (var4.hasNext()) {
         String var3 = ((ColumnModel)var4.next()).getColumnName();
         if (this.isNeedToRemove(var3)) {
            var2.add(var3);
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("remove columns from ");
      var5.append(var1);
      var5.append(" >> ");
      var5.append(var2);
      LitePalLog.d("AssociationUpdater", var5.toString());
      return var2;
   }

   private List<String> generateAddColumnSQLs(ColumnModel var1) {
      ArrayList var2 = new ArrayList();
      var2.add(this.generateAddColumnSQL(this.mTableModel.getTableName(), var1));
      if (var1.hasIndex()) {
         var2.add(this.generateCreateIndexSQL(this.mTableModel.getTableName(), var1));
      }

      return var2;
   }

   private List<String> generateAddForeignKeySQL() {
      ArrayList var1 = new ArrayList();

      for (String var3 : this.getForeignKeyColumns(this.mTableModel)) {
         if (!this.mTableModel.containsColumn(var3)) {
            ColumnModel var2 = new ColumnModel();
            var2.setColumnName(var3);
            var2.setColumnType("integer");
            var1.add(this.generateAddColumnSQL(this.mTableModel.getTableName(), var2));
         }
      }

      return var1;
   }

   private List<String> getAddColumnSQLs(List<ColumnModel> var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      while (var3.hasNext()) {
         var2.addAll(this.generateAddColumnSQLs((ColumnModel)var3.next()));
      }

      return var2;
   }

   private List<String> getChangeColumnsConstraintsSQL() {
      String var2 = this.generateAlterToTempTableSQL(this.mTableModel.getTableName());
      String var6 = this.generateCreateTableSQL(this.mTableModel);
      List var5 = this.generateAddForeignKeySQL();
      String var3 = this.generateDataMigrationSQL(this.mTableModelDB);
      String var4 = this.generateDropTempTableSQL(this.mTableModel.getTableName());
      List var7 = this.generateCreateIndexSQLs(this.mTableModel);
      ArrayList var1 = new ArrayList();
      var1.add(var2);
      var1.add(var6);
      var1.addAll(var5);
      var1.add(var3);
      var1.add(var4);
      var1.addAll(var7);
      LitePalLog.d("AssociationUpdater", "generateChangeConstraintSQL >> ");
      Iterator var8 = var1.iterator();

      while (var8.hasNext()) {
         LitePalLog.d("AssociationUpdater", (String)var8.next());
      }

      LitePalLog.d("AssociationUpdater", "<< generateChangeConstraintSQL");
      return var1;
   }

   private boolean hasNewUniqueOrNotNullColumn() {
      for (ColumnModel var2 : this.mTableModel.getColumnModels()) {
         if (!var2.isIdColumn()) {
            ColumnModel var1 = this.mTableModelDB.getColumnModelByName(var2.getColumnName());
            if (var2.isUnique() && (var1 == null || !var1.isUnique())) {
               return true;
            }

            if (var1 != null && !var2.isNullable() && var1.isNullable()) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean isNeedToRemove(String var1) {
      boolean var2;
      if (this.isRemovedFromClass(var1) && !this.isIdColumn(var1) && !this.isForeignKeyColumn(this.mTableModel, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean isRemovedFromClass(String var1) {
      return this.mTableModel.containsColumn(var1) ^ true;
   }

   private void removeColumns(List<String> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("do removeColumns ");
      var2.append(var1);
      LitePalLog.d("AssociationUpdater", var2.toString());
      this.removeColumns(var1, this.mTableModel.getTableName());

      for (String var3 : var1) {
         this.mTableModelDB.removeColumnModelByName(var3);
      }
   }

   private void upgradeTable() {
      if (this.hasNewUniqueOrNotNullColumn()) {
         this.createOrUpgradeTable(this.mTableModel, this.mDb, true);

         for (AssociationsInfo var2 : this.getAssociationInfo(this.mTableModel.getClassName())) {
            if ((var2.getAssociationType() == 2 || var2.getAssociationType() == 1)
               && var2.getClassHoldsForeignKey().equalsIgnoreCase(this.mTableModel.getClassName())) {
               String var3 = DBUtility.getTableNameByClassName(var2.getAssociatedClassName());
               this.addForeignKeyColumn(this.mTableModel.getTableName(), var3, this.mTableModel.getTableName(), this.mDb);
            }
         }
      } else {
         this.hasConstraintChanged = false;
         this.removeColumns(this.findColumnsToRemove());
         this.addColumns(this.findColumnsToAdd());
         this.changeColumnsType(this.findColumnTypesToChange());
         this.changeColumnsConstraints();
      }
   }

   @Override
   protected void createOrUpgradeTable(SQLiteDatabase var1, boolean var2) {
      this.mDb = var1;

      for (TableModel var3 : this.getAllTableModels()) {
         this.mTableModel = var3;
         this.mTableModelDB = this.getTableModelFromDB(var3.getTableName());
         StringBuilder var5 = new StringBuilder();
         var5.append("createOrUpgradeTable: model is ");
         var5.append(this.mTableModel.getTableName());
         LitePalLog.d("AssociationUpdater", var5.toString());
         this.upgradeTable();
      }
   }
}

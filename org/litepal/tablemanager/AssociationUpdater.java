package org.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.litepal.parser.LitePalAttr;
import org.litepal.tablemanager.model.AssociationsModel;
import org.litepal.tablemanager.model.ColumnModel;
import org.litepal.tablemanager.model.GenericModel;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;
import org.litepal.util.LitePalLog;

public abstract class AssociationUpdater extends Creator {
   public static final String TAG = "AssociationUpdater";
   private Collection<AssociationsModel> mAssociationModels;
   protected SQLiteDatabase mDb;

   private List<String> findForeignKeyToRemove(TableModel var1) {
      ArrayList var2 = new ArrayList();
      List var4 = this.getForeignKeyColumns(var1);
      String var3 = var1.getTableName();

      for (String var7 : var4) {
         if (this.shouldDropForeignKey(var3, DBUtility.getTableNameByForeignColumn(var7))) {
            var2.add(var7);
         }
      }

      StringBuilder var6 = new StringBuilder();
      var6.append("findForeignKeyToRemove >> ");
      var6.append(var1.getTableName());
      var6.append(" ");
      var6.append(var2);
      LitePalLog.d("AssociationUpdater", var6.toString());
      return var2;
   }

   private List<String> findGenericTablesToDrop() {
      ArrayList var6 = new ArrayList();

      for (String var5 : DBUtility.findAllTableNames(this.mDb)) {
         if (DBUtility.isGenericTable(var5, this.mDb)) {
            boolean var2 = true;
            Iterator var4 = this.getGenericModels().iterator();

            boolean var1;
            while (true) {
               var1 = var2;
               if (!var4.hasNext()) {
                  break;
               }

               if (var5.equalsIgnoreCase(((GenericModel)var4.next()).getTableName())) {
                  var1 = false;
                  break;
               }
            }

            if (var1) {
               var6.add(var5);
            }
         }
      }

      return var6;
   }

   private List<String> findIntermediateTablesToDrop() {
      ArrayList var2 = new ArrayList();

      for (String var5 : DBUtility.findAllTableNames(this.mDb)) {
         if (DBUtility.isIntermediateTable(var5, this.mDb)) {
            boolean var1 = true;

            for (AssociationsModel var6 : this.mAssociationModels) {
               if (var6.getAssociationType() == 3
                  && var5.equalsIgnoreCase(DBUtility.getIntermediateTableName(var6.getTableName(), var6.getAssociatedTableName()))) {
                  var1 = false;
               }
            }

            if (var1) {
               var2.add(var5);
            }
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("findIntermediateTablesToDrop >> ");
      var7.append(var2);
      LitePalLog.d("AssociationUpdater", var7.toString());
      return var2;
   }

   private String generateCreateNewTableSQL(Collection<String> var1, TableModel var2) {
      Iterator var3 = var1.iterator();

      while (var3.hasNext()) {
         var2.removeColumnModelByName((String)var3.next());
      }

      return this.generateCreateTableSQL(var2);
   }

   private List<String> getRemoveColumnSQLs(Collection<String> var1, String var2) {
      TableModel var4 = this.getTableModelFromDB(var2);
      String var3 = this.generateAlterToTempTableSQL(var2);
      StringBuilder var5 = new StringBuilder();
      var5.append("generateRemoveColumnSQL >> ");
      var5.append(var3);
      LitePalLog.d("AssociationUpdater", var5.toString());
      String var7 = this.generateCreateNewTableSQL(var1, var4);
      var5 = new StringBuilder();
      var5.append("generateRemoveColumnSQL >> ");
      var5.append(var7);
      LitePalLog.d("AssociationUpdater", var5.toString());
      String var11 = this.generateDataMigrationSQL(var4);
      StringBuilder var6 = new StringBuilder();
      var6.append("generateRemoveColumnSQL >> ");
      var6.append(var11);
      LitePalLog.d("AssociationUpdater", var6.toString());
      var2 = this.generateDropTempTableSQL(var2);
      var6 = new StringBuilder();
      var6.append("generateRemoveColumnSQL >> ");
      var6.append(var2);
      LitePalLog.d("AssociationUpdater", var6.toString());
      List var9 = this.generateCreateIndexSQLs(var4);
      ArrayList var13 = new ArrayList();
      var13.add(var3);
      var13.add(var7);
      var13.add(var11);
      var13.add(var2);
      var13.addAll(var9);
      return var13;
   }

   private boolean isRelationCorrect(AssociationsModel var1, String var2, String var3) {
      boolean var4;
      if (var1.getTableName().equalsIgnoreCase(var2) && var1.getAssociatedTableName().equalsIgnoreCase(var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private void removeAssociations() {
      this.removeForeignKeyColumns();
      this.removeIntermediateTables();
      this.removeGenericTables();
   }

   private void removeForeignKeyColumns() {
      Iterator var1 = LitePalAttr.getInstance().getClassNames().iterator();

      while (var1.hasNext()) {
         TableModel var2 = this.getTableModel((String)var1.next());
         this.removeColumns(this.findForeignKeyToRemove(var2), var2.getTableName());
      }
   }

   private void removeGenericTables() {
      List var1 = this.findGenericTablesToDrop();
      this.dropTables(var1, this.mDb);
      this.clearCopyInTableSchema(var1);
   }

   private void removeIntermediateTables() {
      List var1 = this.findIntermediateTablesToDrop();
      this.dropTables(var1, this.mDb);
      this.clearCopyInTableSchema(var1);
   }

   private boolean shouldDropForeignKey(String var1, String var2) {
      for (AssociationsModel var4 : this.mAssociationModels) {
         if (var4.getAssociationType() == 1) {
            if (var1.equalsIgnoreCase(var4.getTableHoldsForeignKey())) {
               if (var4.getTableName().equalsIgnoreCase(var1)) {
                  if (this.isRelationCorrect(var4, var1, var2)) {
                     return false;
                  }
               } else if (var4.getAssociatedTableName().equalsIgnoreCase(var1) && this.isRelationCorrect(var4, var2, var1)) {
                  return false;
               }
            }
         } else if (var4.getAssociationType() == 2 && this.isRelationCorrect(var4, var2, var1)) {
            return false;
         }
      }

      return true;
   }

   @Override
   protected void addOrUpdateAssociation(SQLiteDatabase var1, boolean var2) {
      this.mAssociationModels = this.getAllAssociations();
      this.mDb = var1;
      this.removeAssociations();
   }

   protected void clearCopyInTableSchema(List<String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var3 = new StringBuilder("delete from ");
         var3.append("table_schema");
         var3.append(" where");
         boolean var2 = false;

         for (String var5 : var1) {
            if (var2) {
               var3.append(" or ");
            }

            var2 = true;
            var3.append(" lower(");
            var3.append("name");
            var3.append(") ");
            var3.append("=");
            var3.append(" lower('");
            var3.append(var5);
            var3.append("')");
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("clear table schema value sql is ");
         var6.append((Object)var3);
         LitePalLog.d("AssociationUpdater", var6.toString());
         ArrayList var7 = new ArrayList();
         var7.add(var3.toString());
         this.execute(var7, this.mDb);
      }
   }

   @Override
   protected abstract void createOrUpgradeTable(SQLiteDatabase var1, boolean var2);

   protected void dropTables(List<String> var1, SQLiteDatabase var2) {
      if (var1 != null && !var1.isEmpty()) {
         ArrayList var4 = new ArrayList();

         for (int var3 = 0; var3 < var1.size(); var3++) {
            var4.add(this.generateDropTableSQL((String)var1.get(var3)));
         }

         this.execute(var4, var2);
      }
   }

   protected String generateAlterToTempTableSQL(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("alter table ");
      var2.append(var1);
      var2.append(" rename to ");
      var2.append(this.getTempTableName(var1));
      return var2.toString();
   }

   protected String generateDataMigrationSQL(TableModel var1) {
      String var4 = var1.getTableName();
      Collection var6 = var1.getColumnModels();
      if (!var6.isEmpty()) {
         StringBuilder var8 = new StringBuilder();
         var8.append("insert into ");
         var8.append(var4);
         var8.append("(");
         Iterator var5 = var6.iterator();
         boolean var3 = false;

         for (boolean var2 = false; var5.hasNext(); var2 = true) {
            ColumnModel var7 = (ColumnModel)var5.next();
            if (var2) {
               var8.append(", ");
            }

            var8.append(var7.getColumnName());
         }

         var8.append(") ");
         var8.append("select ");
         Iterator var11 = var6.iterator();

         for (boolean var9 = var3; var11.hasNext(); var9 = true) {
            ColumnModel var10 = (ColumnModel)var11.next();
            if (var9) {
               var8.append(", ");
            }

            var8.append(var10.getColumnName());
         }

         var8.append(" from ");
         var8.append(this.getTempTableName(var4));
         return var8.toString();
      } else {
         return null;
      }
   }

   protected String generateDropTempTableSQL(String var1) {
      return this.generateDropTableSQL(this.getTempTableName(var1));
   }

   protected List<String> getForeignKeyColumns(TableModel var1) {
      ArrayList var2 = new ArrayList();

      for (ColumnModel var5 : this.getTableModelFromDB(var1.getTableName()).getColumnModels()) {
         String var3 = var5.getColumnName();
         if (this.isForeignKeyColumnFormat(var5.getColumnName()) && !var1.containsColumn(var3)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("getForeignKeyColumnNames >> foreign key column is ");
            var6.append(var3);
            LitePalLog.d("AssociationUpdater", var6.toString());
            var2.add(var3);
         }
      }

      return var2;
   }

   protected TableModel getTableModelFromDB(String var1) {
      return DBUtility.findPragmaTableInfo(var1, this.mDb);
   }

   protected String getTempTableName(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("_temp");
      return var2.toString();
   }

   protected boolean isForeignKeyColumn(TableModel var1, String var2) {
      return BaseUtility.containsIgnoreCases(this.getForeignKeyColumns(var1), var2);
   }

   protected void removeColumns(Collection<String> var1, String var2) {
      if (var1 != null && !var1.isEmpty()) {
         this.execute(this.getRemoveColumnSQLs(var1, var2), this.mDb);
      }
   }
}

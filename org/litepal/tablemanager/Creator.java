package org.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.util.DBUtility;

class Creator extends AssociationCreator {
   public static final String TAG = "Creator";

   private String generateDropTableSQL(TableModel var1) {
      return this.generateDropTableSQL(var1.getTableName());
   }

   @Override
   protected void createOrUpgradeTable(SQLiteDatabase var1, boolean var2) {
      Iterator var3 = this.getAllTableModels().iterator();

      while (var3.hasNext()) {
         this.createOrUpgradeTable((TableModel)var3.next(), var1, var2);
      }
   }

   protected void createOrUpgradeTable(TableModel var1, SQLiteDatabase var2, boolean var3) {
      this.execute(this.getCreateTableSQLs(var1, var2, var3), var2);
      this.giveTableSchemaACopy(var1.getTableName(), 0, var2);
   }

   List<String> generateCreateIndexSQLs(TableModel var1) {
      return this.generateCreateIndexSQLs(var1.getTableName(), var1.getColumnModels());
   }

   String generateCreateTableSQL(TableModel var1) {
      return this.generateCreateTableSQL(var1.getTableName(), var1.getColumnModels(), true);
   }

   protected List<String> getCreateTableSQLs(TableModel var1, SQLiteDatabase var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      if (var3) {
         var4.add(this.generateDropTableSQL(var1));
         var4.add(this.generateCreateTableSQL(var1));
      } else {
         if (DBUtility.isTableExists(var1.getTableName(), var2)) {
            return null;
         }

         var4.add(this.generateCreateTableSQL(var1));
      }

      var4.addAll(this.generateCreateIndexSQLs(var1));
      return var4;
   }
}

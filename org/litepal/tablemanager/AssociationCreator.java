package org.litepal.tablemanager;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.litepal.exceptions.DatabaseGenerateException;
import org.litepal.tablemanager.model.AssociationsModel;
import org.litepal.tablemanager.model.ColumnModel;
import org.litepal.tablemanager.model.GenericModel;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;
import org.litepal.util.LitePalLog;

public abstract class AssociationCreator extends Generator {
   private void addAssociations(Collection<AssociationsModel> var1, SQLiteDatabase var2, boolean var3) {
      for (AssociationsModel var4 : var1) {
         if (2 == var4.getAssociationType() || 1 == var4.getAssociationType()) {
            this.addForeignKeyColumn(var4.getTableName(), var4.getAssociatedTableName(), var4.getTableHoldsForeignKey(), var2);
         } else if (3 == var4.getAssociationType()) {
            this.createIntermediateTable(var4.getTableName(), var4.getAssociatedTableName(), var2, var3);
         }
      }

      Iterator var6 = this.getGenericModels().iterator();

      while (var6.hasNext()) {
         this.createGenericTable((GenericModel)var6.next(), var2, var3);
      }
   }

   private void createGenericTable(GenericModel var1, SQLiteDatabase var2, boolean var3) {
      String var4 = var1.getTableName();
      String var7 = var1.getValueColumnName();
      String var5 = var1.getValueColumnType();
      String var6 = var1.getValueIdColumnName();
      ArrayList var9 = new ArrayList();
      ColumnModel var8 = new ColumnModel();
      var8.setColumnName(var7);
      var8.setColumnType(var5);
      ColumnModel var10 = new ColumnModel();
      var10.setColumnName(var6);
      var10.setColumnType("integer");
      var9.add(var8);
      var9.add(var10);
      ArrayList var11 = new ArrayList();
      if (DBUtility.isTableExists(var4, var2)) {
         if (var3) {
            var11.add(this.generateDropTableSQL(var4));
            var11.add(this.generateCreateTableSQL(var4, var9, false));
         }
      } else {
         var11.add(this.generateCreateTableSQL(var4, var9, false));
      }

      this.execute(var11, var2);
      this.giveTableSchemaACopy(var4, 2, var2);
   }

   private void createIntermediateTable(String var1, String var2, SQLiteDatabase var3, boolean var4) {
      ArrayList var5 = new ArrayList();
      ColumnModel var6 = new ColumnModel();
      StringBuilder var7 = new StringBuilder();
      var7.append(var1);
      var7.append("_id");
      var6.setColumnName(var7.toString());
      var6.setColumnType("integer");
      ColumnModel var8 = new ColumnModel();
      var7 = new StringBuilder();
      var7.append(var2);
      var7.append("_id");
      var8.setColumnName(var7.toString());
      var8.setColumnType("integer");
      var5.add(var6);
      var5.add(var8);
      var1 = DBUtility.getIntermediateTableName(var1, var2);
      ArrayList var10 = new ArrayList();
      if (DBUtility.isTableExists(var1, var3)) {
         if (var4) {
            var10.add(this.generateDropTableSQL(var1));
            var10.add(this.generateCreateTableSQL(var1, var5, false));
         }
      } else {
         var10.add(this.generateCreateTableSQL(var1, var5, false));
      }

      this.execute(var10, var3);
      this.giveTableSchemaACopy(var1, 1, var3);
   }

   private boolean isContainsOnlyIdField(Collection<ColumnModel> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (!((ColumnModel)var2.next()).isIdColumn()) {
            return false;
         }
      }

      return true;
   }

   private boolean isNeedtoGiveACopy(Cursor var1, String var2) {
      boolean var3;
      if (!this.isValueExists(var1, var2) && !this.isSpecialTable(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private boolean isSpecialTable(String var1) {
      return "table_schema".equalsIgnoreCase(var1);
   }

   private boolean isValueExists(Cursor var1, String var2) {
      if (var1.moveToFirst()) {
         do {
            if (var1.getString(var1.getColumnIndexOrThrow("name")).equalsIgnoreCase(var2)) {
               return true;
            }
         } while (var1.moveToNext());
      }

      return false;
   }

   protected void addForeignKeyColumn(String var1, String var2, String var3, SQLiteDatabase var4) {
      if (DBUtility.isTableExists(var1, var4)) {
         if (DBUtility.isTableExists(var2, var4)) {
            String var5 = null;
            if (var1.equals(var3)) {
               var5 = this.getForeignKeyColumnName(var2);
            } else if (var2.equals(var3)) {
               var5 = this.getForeignKeyColumnName(var1);
            }

            if (!DBUtility.isColumnExists(var5, var3, var4)) {
               ColumnModel var7 = new ColumnModel();
               var7.setColumnName(var5);
               var7.setColumnType("integer");
               ArrayList var10 = new ArrayList();
               var10.add(this.generateAddColumnSQL(var3, var7));
               this.execute(var10, var4);
            } else {
               StringBuilder var8 = new StringBuilder();
               var8.append("column ");
               var8.append(var5);
               var8.append(" is already exist, no need to add one");
               LitePalLog.d("Generator", var8.toString());
            }
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Table doesn't exist with the name of ");
            var6.append(var2);
            throw new DatabaseGenerateException(var6.toString());
         }
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Table doesn't exist with the name of ");
         var9.append(var1);
         throw new DatabaseGenerateException(var9.toString());
      }
   }

   @Override
   protected void addOrUpdateAssociation(SQLiteDatabase var1, boolean var2) {
      this.addAssociations(this.getAllAssociations(), var1, var2);
   }

   @Override
   protected abstract void createOrUpgradeTable(SQLiteDatabase var1, boolean var2);

   protected String generateAddColumnSQL(String var1, ColumnModel var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("alter table ");
      var3.append(var1);
      var3.append(" add column ");
      var3.append(var2.getColumnName());
      var3.append(" ");
      var3.append(var2.getColumnType());
      if (!var2.isNullable()) {
         var3.append(" not null");
      }

      if (var2.isUnique()) {
         var3.append(" unique");
      }

      var1 = var2.getDefaultValue();
      if (!TextUtils.isEmpty(var1)) {
         var3.append(" default ");
         var3.append(var1);
      } else if (!var2.isNullable()) {
         if ("integer".equalsIgnoreCase(var2.getColumnType())) {
            var1 = "0";
         } else if ("text".equalsIgnoreCase(var2.getColumnType())) {
            var1 = "''";
         } else if ("real".equalsIgnoreCase(var2.getColumnType())) {
            var1 = "0.0";
         }

         var3.append(" default ");
         var3.append(var1);
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("add column sql is >> ");
      var5.append((Object)var3);
      LitePalLog.d("Generator", var5.toString());
      return var3.toString();
   }

   protected String generateCreateIndexSQL(String var1, ColumnModel var2) {
      StringBuilder var3 = new StringBuilder();
      if (var2.hasIndex()) {
         var3.append("create index ");
         var3.append(DBUtility.getIndexName(var1, var2.getColumnName()));
         var3.append(" on ");
         var3.append(var1);
         var3.append(" (");
         var3.append(var2.getColumnName());
         var3.append(")");
         StringBuilder var4 = new StringBuilder();
         var4.append("create table index sql is >> ");
         var4.append((Object)var3);
         LitePalLog.d("Generator", var4.toString());
      }

      return var3.toString();
   }

   protected List<String> generateCreateIndexSQLs(String var1, Collection<ColumnModel> var2) {
      ArrayList var3 = new ArrayList();

      for (ColumnModel var4 : var2) {
         if (var4.hasIndex()) {
            var3.add(this.generateCreateIndexSQL(var1, var4));
         }
      }

      return var3;
   }

   protected String generateCreateTableSQL(String var1, Collection<ColumnModel> var2, boolean var3) {
      StringBuilder var5 = new StringBuilder("create table ");
      var5.append(var1);
      var5.append(" (");
      if (var3) {
         var5.append("id integer primary key autoincrement,");
      }

      if (this.isContainsOnlyIdField(var2)) {
         var5.deleteCharAt(var5.length() - 1);
      }

      boolean var4 = false;

      for (ColumnModel var8 : var2) {
         if (!var8.isIdColumn()) {
            if (var4) {
               var5.append(", ");
            }

            var5.append(var8.getColumnName());
            var5.append(" ");
            var5.append(var8.getColumnType());
            if (!var8.isNullable()) {
               var5.append(" not null");
            }

            if (var8.isUnique()) {
               var5.append(" unique");
            }

            String var9 = var8.getDefaultValue();
            if (!TextUtils.isEmpty(var9)) {
               var5.append(" default ");
               var5.append(var9);
            }

            var4 = true;
         }
      }

      var5.append(")");
      StringBuilder var7 = new StringBuilder();
      var7.append("create table sql is >> ");
      var7.append((Object)var5);
      LitePalLog.d("Generator", var7.toString());
      return var5.toString();
   }

   protected String generateDropTableSQL(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("drop table if exists ");
      var2.append(var1);
      return var2.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void giveTableSchemaACopy(String var1, int var2, SQLiteDatabase var3) {
      StringBuilder var5 = new StringBuilder("select * from ");
      var5.append("table_schema");
      StringBuilder var4 = new StringBuilder();
      var4.append("giveTableSchemaACopy SQL is >> ");
      var4.append((Object)var5);
      LitePalLog.d("Generator", var4.toString());
      Object var6 = null;
      Cursor var30 = null;

      label180: {
         Throwable var10000;
         label186: {
            label182: {
               label172: {
                  try {
                     try {
                        var32 = var3.rawQuery(var5.toString(), null);
                        break label172;
                     } catch (Exception var25) {
                        var29 = var25;
                     }
                  } catch (Throwable var26) {
                     var10000 = var26;
                     boolean var10001 = false;
                     break label186;
                  }

                  var27 = (Cursor)var6;
                  break label182;
               }

               try {
                  if (this.isNeedtoGiveACopy(var32, var1)) {
                     ContentValues var31 = new ContentValues();
                     var31.put("name", BaseUtility.changeCase(var1));
                     var31.put("type", var2);
                     var3.insert("table_schema", null, var31);
                  }
                  break label180;
               } catch (Exception var23) {
                  var29 = var23;
               } finally {
                  ;
               }

               var27 = var32;
            }

            var30 = var27;

            try {
               var29.printStackTrace();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var33 = false;
               break label186;
            }

            if (var27 != null) {
               var27.close();
            }

            return;
         }

         Throwable var28 = var10000;
         if (var30 != null) {
            var30.close();
         }

         throw var28;
      }

      if (var32 != null) {
         var32.close();
      }
   }

   protected boolean isForeignKeyColumnFormat(String var1) {
      boolean var4 = TextUtils.isEmpty(var1);
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         var2 = var3;
         if (var1.toLowerCase(Locale.US).endsWith("_id")) {
            var2 = var3;
            if (!var1.equalsIgnoreCase("_id")) {
               var2 = true;
            }
         }
      }

      return var2;
   }
}

package org.litepal.tablemanager;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.litepal.LitePalBase;
import org.litepal.exceptions.DatabaseGenerateException;
import org.litepal.parser.LitePalAttr;
import org.litepal.tablemanager.model.AssociationsModel;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.util.BaseUtility;

public abstract class Generator extends LitePalBase {
   public static final String TAG = "Generator";
   private Collection<AssociationsModel> mAllRelationModels;
   private Collection<TableModel> mTableModels;

   private static void addAssociation(SQLiteDatabase var0, boolean var1) {
      new Creator().addOrUpdateAssociation(var0, var1);
   }

   private boolean canUseCache() {
      Collection var2 = this.mTableModels;
      boolean var1 = false;
      if (var2 == null) {
         return false;
      } else {
         if (var2.size() == LitePalAttr.getInstance().getClassNames().size()) {
            var1 = true;
         }

         return var1;
      }
   }

   static void create(SQLiteDatabase var0) {
      create(var0, true);
      addAssociation(var0, true);
   }

   private static void create(SQLiteDatabase var0, boolean var1) {
      new Creator().createOrUpgradeTable(var0, var1);
   }

   private static void drop(SQLiteDatabase var0) {
      new Dropper().createOrUpgradeTable(var0, false);
   }

   private static void updateAssociations(SQLiteDatabase var0) {
      new Upgrader().addOrUpdateAssociation(var0, false);
   }

   static void upgrade(SQLiteDatabase var0) {
      drop(var0);
      create(var0, false);
      updateAssociations(var0);
      upgradeTables(var0);
      addAssociation(var0, false);
   }

   private static void upgradeTables(SQLiteDatabase var0) {
      new Upgrader().createOrUpgradeTable(var0, false);
   }

   protected abstract void addOrUpdateAssociation(SQLiteDatabase var1, boolean var2);

   protected abstract void createOrUpgradeTable(SQLiteDatabase var1, boolean var2);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void execute(List<String> var1, SQLiteDatabase var2) {
      String var4 = "";
      if (var1 != null) {
         String var3 = var4;

         label73: {
            try {
               if (var1.isEmpty()) {
                  return;
               }
            } catch (SQLException var12) {
               boolean var10001 = false;
               break label73;
            }

            var3 = var4;

            Iterator var5;
            try {
               var5 = var1.iterator();
            } catch (SQLException var11) {
               boolean var16 = false;
               break label73;
            }

            String var13 = var4;

            while (true) {
               var3 = var13;

               try {
                  if (!var5.hasNext()) {
                     return;
                  }
               } catch (SQLException var10) {
                  boolean var17 = false;
                  break;
               }

               var3 = var13;

               try {
                  var4 = (String)var5.next();
               } catch (SQLException var9) {
                  boolean var18 = false;
                  break;
               }

               var3 = var13;

               try {
                  if (TextUtils.isEmpty(var4)) {
                     continue;
                  }
               } catch (SQLException var8) {
                  boolean var19 = false;
                  break;
               }

               var3 = var13;

               try {
                  var13 = BaseUtility.changeCase(var4);
               } catch (SQLException var7) {
                  boolean var20 = false;
                  break;
               }

               var3 = var13;

               try {
                  var2.execSQL(var13);
               } catch (SQLException var6) {
                  boolean var21 = false;
                  break;
               }
            }
         }

         StringBuilder var14 = new StringBuilder();
         var14.append("An exception that indicates there was an error with SQL parsing or execution. ");
         var14.append(var3);
         throw new DatabaseGenerateException(var14.toString());
      }
   }

   protected Collection<AssociationsModel> getAllAssociations() {
      Collection var1 = this.mAllRelationModels;
      if (var1 == null || var1.isEmpty()) {
         this.mAllRelationModels = this.getAssociations(LitePalAttr.getInstance().getClassNames());
      }

      return this.mAllRelationModels;
   }

   protected Collection<TableModel> getAllTableModels() {
      if (this.mTableModels == null) {
         this.mTableModels = new ArrayList<>();
      }

      if (!this.canUseCache()) {
         this.mTableModels.clear();

         for (String var2 : LitePalAttr.getInstance().getClassNames()) {
            this.mTableModels.add(this.getTableModel(var2));
         }
      }

      return this.mTableModels;
   }
}

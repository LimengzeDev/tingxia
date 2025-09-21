package org.litepal.crud;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.litepal.Operator;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class DeleteHandler extends DataHandler {
   private List<String> foreignKeyTableToDelete;

   public DeleteHandler(SQLiteDatabase var1) {
      this.mDatabase = var1;
   }

   private Collection<AssociationsInfo> analyzeAssociations(LitePalSupport var1) {
      try {
         Collection var2 = this.getAssociationInfo(var1.getClassName());
         this.analyzeAssociatedModels(var1, var2);
         return var2;
      } catch (Exception var3) {
         throw new LitePalSupportException(var3.getMessage(), var3);
      }
   }

   private void analyzeAssociations(Class<?> var1) {
      for (AssociationsInfo var4 : this.getAssociationInfo(var1.getName())) {
         String var3 = DBUtility.getTableNameByClassName(var4.getAssociatedClassName());
         if (var4.getAssociationType() == 2 || var4.getAssociationType() == 1) {
            String var6 = var4.getClassHoldsForeignKey();
            if (!var1.getName().equals(var6)) {
               this.getForeignKeyTableToDelete().add(var3);
            }
         } else if (var4.getAssociationType() == 3) {
            var3 = BaseUtility.changeCase(DBUtility.getIntermediateTableName(this.getTableName(var1), var3));
            this.getForeignKeyTableToDelete().add(var3);
         }
      }
   }

   private String buildConditionString(String... var1) {
      int var3 = var1.length;
      int var2 = 0;
      String var4 = var1[0];

      while (var2 < var3 - 1) {
         StringBuilder var5 = new StringBuilder();
         var5.append("'");
         var5.append(var1[++var2]);
         var5.append("'");
         var4 = var4.replaceFirst("\\?", var5.toString());
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void clearAssociatedModelSaveState(LitePalSupport var1, Collection<AssociationsInfo> var2) {
      Exception var10000;
      label76: {
         try {
            var13 = var2.iterator();
         } catch (Exception var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label76;
         }

         label73:
         while (true) {
            Collection var15;
            while (true) {
               try {
                  if (!var13.hasNext()) {
                     return;
                  }

                  var3 = (AssociationsInfo)var13.next();
                  if (var3.getAssociationType() == 2 && !var1.getClassName().equals(var3.getClassHoldsForeignKey())) {
                     var15 = this.getAssociatedModels(var1, var3);
                     break;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  boolean var17 = false;
                  break label73;
               }

               try {
                  if (var3.getAssociationType() != 1) {
                     continue;
                  }

                  var14 = this.getAssociatedModel(var1, var3);
               } catch (Exception var9) {
                  var10000 = var9;
                  boolean var18 = false;
                  break label73;
               }

               if (var14 != null) {
                  try {
                     var14.clearSavedState();
                  } catch (Exception var8) {
                     var10000 = var8;
                     boolean var19 = false;
                     break label73;
                  }
               }
            }

            if (var15 != null) {
               try {
                  if (var15.isEmpty()) {
                     continue;
                  }

                  var16 = var15.iterator();
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var20 = false;
                  break;
               }

               while (true) {
                  LitePalSupport var4;
                  try {
                     if (!var16.hasNext()) {
                        break;
                     }

                     var4 = (LitePalSupport)var16.next();
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var21 = false;
                     break label73;
                  }

                  if (var4 != null) {
                     try {
                        var4.clearSavedState();
                     } catch (Exception var5) {
                        var10000 = var5;
                        boolean var22 = false;
                        break label73;
                     }
                  }
               }
            }
         }
      }

      Exception var12 = var10000;
      throw new LitePalSupportException(var12.getMessage(), var12);
   }

   private int deleteAllCascade(Class<?> var1, String... var2) {
      Iterator var7 = this.getForeignKeyTableToDelete().iterator();
      int var3 = 0;

      while (var7.hasNext()) {
         String var8 = (String)var7.next();
         String var5 = this.getTableName(var1);
         String var4 = this.getForeignKeyColumnName(var5);
         StringBuilder var6 = new StringBuilder();
         var6.append(var4);
         var6.append(" in (select id from ");
         var6.append(var5);
         if (var2 != null && var2.length > 0) {
            var6.append(" where ");
            var6.append(this.buildConditionString(var2));
         }

         var6.append(")");
         var3 += this.mDatabase.delete(var8, BaseUtility.changeCase(var6.toString()), null);
      }

      return var3;
   }

   private int deleteAssociatedForeignKeyRows(LitePalSupport var1) {
      Iterator var7 = var1.getAssociatedModelsMapWithFK().keySet().iterator();
      int var2 = 0;

      while (var7.hasNext()) {
         String var5 = (String)var7.next();
         String var3 = this.getForeignKeyColumnName(var1.getTableName());
         SQLiteDatabase var6 = this.mDatabase;
         StringBuilder var4 = new StringBuilder();
         var4.append(var3);
         var4.append(" = ");
         var4.append(var1.getBaseObjId());
         var2 += var6.delete(var5, var4.toString(), null);
      }

      return var2;
   }

   private int deleteAssociatedJoinTableRows(LitePalSupport var1) {
      Iterator var3 = var1.getAssociatedModelsMapForJoinTable().keySet().iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         String var4 = (String)var3.next();
         var4 = DBUtility.getIntermediateTableName(var1.getTableName(), var4);
         String var7 = this.getForeignKeyColumnName(var1.getTableName());
         SQLiteDatabase var5 = this.mDatabase;
         StringBuilder var6 = new StringBuilder();
         var6.append(var7);
         var6.append(" = ");
         var6.append(var1.getBaseObjId());
         var2 += var5.delete(var4, var6.toString(), null);
      }

      return var2;
   }

   private int deleteCascade(Class<?> var1, long var2) {
      Iterator var5 = this.getForeignKeyTableToDelete().iterator();
      int var4 = 0;

      while (var5.hasNext()) {
         String var8 = (String)var5.next();
         String var6 = this.getForeignKeyColumnName(this.getTableName(var1));
         SQLiteDatabase var7 = this.mDatabase;
         StringBuilder var9 = new StringBuilder();
         var9.append(var6);
         var9.append(" = ");
         var9.append(var2);
         var4 += var7.delete(var8, var9.toString(), null);
      }

      return var4;
   }

   private int deleteCascade(LitePalSupport var1) {
      return this.deleteAssociatedForeignKeyRows(var1) + this.deleteAssociatedJoinTableRows(var1);
   }

   private void deleteGenericData(Class<?> var1, List<Field> var2, long... var3) {
      for (Field var12 : var2) {
         String var13 = DBUtility.getGenericTableName(var1.getName(), var12.getName());
         String var16 = DBUtility.getGenericValueIdColumnName(var1.getName());
         int var8 = var3.length;
         int var9 = (var8 - 1) / 500;
         int var4 = 0;

         while (var4 <= var9) {
            StringBuilder var14 = new StringBuilder();
            int var5 = 500 * var4;
            boolean var6 = false;

            while (true) {
               int var7 = var4 + 1;
               if (var5 >= 500 * var7 || var5 >= var8) {
                  if (!TextUtils.isEmpty(var14.toString())) {
                     this.mDatabase.delete(var13, var14.toString(), null);
                  }

                  var4 = var7;
                  break;
               }

               long var10 = var3[var5];
               if (var6) {
                  var14.append(" or ");
               }

               var14.append(var16);
               var14.append(" = ");
               var14.append(var10);
               var5++;
               var6 = true;
            }
         }
      }
   }

   private List<String> getForeignKeyTableToDelete() {
      if (this.foreignKeyTableToDelete == null) {
         this.foreignKeyTableToDelete = new ArrayList<>();
      }

      return this.foreignKeyTableToDelete;
   }

   public int onDelete(Class<?> var1, long var2) {
      this.deleteGenericData(var1, this.getSupportedGenericFields(var1.getName()), var2);
      this.analyzeAssociations(var1);
      int var5 = this.deleteCascade(var1, var2);
      SQLiteDatabase var6 = this.mDatabase;
      String var8 = this.getTableName(var1);
      StringBuilder var7 = new StringBuilder();
      var7.append("id = ");
      var7.append(var2);
      int var4 = var6.delete(var8, var7.toString(), null);
      this.getForeignKeyTableToDelete().clear();
      return var5 + var4;
   }

   int onDelete(LitePalSupport var1) {
      boolean var3 = var1.isSaved();
      int var2 = 0;
      if (var3) {
         List var4 = this.getSupportedGenericFields(var1.getClassName());
         this.deleteGenericData(var1.getClass(), var4, var1.getBaseObjId());
         Collection var9 = this.analyzeAssociations(var1);
         var2 = this.deleteCascade(var1);
         SQLiteDatabase var6 = this.mDatabase;
         String var5 = var1.getTableName();
         StringBuilder var7 = new StringBuilder();
         var7.append("id = ");
         var7.append(var1.getBaseObjId());
         var2 += var6.delete(var5, var7.toString(), null);
         this.clearAssociatedModelSaveState(var1, var9);
      }

      return var2;
   }

   public int onDeleteAll(Class<?> var1, String... var2) {
      BaseUtility.checkConditionsCorrect(var2);
      int var3 = 0;
      if (var2 != null && var2.length > 0) {
         var2[0] = DBUtility.convertWhereClauseToColumnName(var2[0]);
      }

      List var5 = this.getSupportedGenericFields(var1.getName());
      if (!var5.isEmpty()) {
         List var7 = Operator.select("id").where(var2).find(var1);
         if (var7.size() > 0) {
            int var4 = var7.size();

            long[] var6;
            for (var6 = new long[var4]; var3 < var4; var3++) {
               var6[var3] = ((LitePalSupport)var7.get(var3)).getBaseObjId();
            }

            this.deleteGenericData(var1, var5, var6);
         }
      }

      this.analyzeAssociations(var1);
      int var9 = this.deleteAllCascade(var1, var2);
      var3 = this.mDatabase.delete(this.getTableName(var1), this.getWhereClause(var2), this.getWhereArgs(var2));
      this.getForeignKeyTableToDelete().clear();
      return var9 + var3;
   }

   public int onDeleteAll(String var1, String... var2) {
      BaseUtility.checkConditionsCorrect(var2);
      if (var2 != null && var2.length > 0) {
         var2[0] = DBUtility.convertWhereClauseToColumnName(var2[0]);
      }

      return this.mDatabase.delete(var1, this.getWhereClause(var2), this.getWhereArgs(var2));
   }
}

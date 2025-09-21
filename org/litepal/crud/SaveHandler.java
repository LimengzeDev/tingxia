package org.litepal.crud;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.litepal.annotation.Encrypt;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class SaveHandler extends DataHandler {
   private ContentValues values = new ContentValues();

   public SaveHandler(SQLiteDatabase var1) {
      this.mDatabase = var1;
   }

   private void afterSave(LitePalSupport var1, List<Field> var2, List<Field> var3, long var4) throws IllegalAccessException, InvocationTargetException {
      this.throwIfSaveFailed(var4);
      this.assignIdValue(var1, this.getIdField(var2), var4);
      this.updateGenericTables(var1, var3, var4);
      this.updateAssociatedTableWithFK(var1);
      this.insertIntermediateJoinTableValue(var1, false);
   }

   private void afterUpdate(LitePalSupport var1, List<Field> var2) throws InvocationTargetException, IllegalAccessException {
      this.updateGenericTables(var1, var2, var1.getBaseObjId());
      this.updateAssociatedTableWithFK(var1);
      this.insertIntermediateJoinTableValue(var1, true);
      this.clearFKValueInAssociatedTable(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void assignIdValue(LitePalSupport var1, Field var2, long var3) {
      Exception var10000;
      label24: {
         try {
            this.giveBaseObjIdValue(var1, var3);
         } catch (Exception var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label24;
         }

         if (var2 == null) {
            return;
         }

         try {
            this.giveModelIdValue(var1, var2.getName(), var2.getType(), var3);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            boolean var8 = false;
         }
      }

      Exception var7 = var10000;
      throw new LitePalSupportException(var7.getMessage(), var7);
   }

   private void beforeSave(LitePalSupport var1, List<Field> var2, ContentValues var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.putFieldsValue(var1, var2, var3);
      this.putForeignKeyValue(var3, var1);
   }

   private void beforeUpdate(LitePalSupport var1, List<Field> var2, ContentValues var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.putFieldsValue(var1, var2, var3);
      this.putForeignKeyValue(var3, var1);
      Iterator var4 = var1.getListToClearSelfFK().iterator();

      while (var4.hasNext()) {
         var3.putNull((String)var4.next());
      }
   }

   private void clearFKValueInAssociatedTable(LitePalSupport var1) {
      for (String var2 : var1.getListToClearAssociatedFK()) {
         String var6 = this.getForeignKeyColumnName(var1.getTableName());
         ContentValues var4 = new ContentValues();
         var4.putNull(var6);
         StringBuilder var5 = new StringBuilder();
         var5.append(var6);
         var5.append(" = ");
         var5.append(var1.getBaseObjId());
         String var7 = var5.toString();
         this.mDatabase.update(var2, var4, var7, null);
      }
   }

   private void doSaveAction(LitePalSupport var1, List<Field> var2, List<Field> var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.values.clear();
      this.beforeSave(var1, var2, this.values);
      this.afterSave(var1, var2, var3, this.saving(var1, this.values));
   }

   private void doUpdateAction(LitePalSupport var1, List<Field> var2, List<Field> var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      this.values.clear();
      this.beforeUpdate(var1, var2, this.values);
      this.updating(var1, this.values);
      this.afterUpdate(var1, var3);
   }

   private Field getIdField(List<Field> var1) {
      for (Field var2 : var1) {
         if (this.isIdColumn(var2.getName())) {
            return var2;
         }
      }

      return null;
   }

   private String getWhereForJoinTableToDelete(LitePalSupport var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getForeignKeyColumnName(var1.getTableName()));
      var2.append(" = ?");
      return var2.toString();
   }

   private void giveModelIdValue(LitePalSupport var1, String var2, Class<?> var3, long var4) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      if (this.shouldGiveModelIdValue(var2, var3, var4)) {
         Object var6;
         if (var3 != int.class && var3 != Integer.class) {
            if (var3 != long.class && var3 != Long.class) {
               throw new LitePalSupportException("id type is not supported. Only int or long is acceptable for id");
            }

            var6 = var4;
         } else {
            var6 = (int)var4;
         }

         DynamicExecutor.setField(var1, var2, var6, var1.getClass());
      }
   }

   private void insertIntermediateJoinTableValue(LitePalSupport var1, boolean var2) {
      Map var8 = var1.getAssociatedModelsMapForJoinTable();
      ContentValues var6 = new ContentValues();

      for (String var7 : var8.keySet()) {
         String var5 = this.getIntermediateTableName(var1, var7);
         if (var2) {
            this.mDatabase.delete(var5, this.getWhereForJoinTableToDelete(var1), new String[]{String.valueOf(var1.getBaseObjId())});
         }

         List var10 = (List)var8.get(var7);
         if (var10 != null) {
            for (long var3 : var10) {
               var6.clear();
               var6.put(this.getForeignKeyColumnName(var1.getTableName()), var1.getBaseObjId());
               var6.put(this.getForeignKeyColumnName(var7), var3);
               this.mDatabase.insert(var5, null, var6);
            }
         }
      }
   }

   private void putForeignKeyValue(ContentValues var1, LitePalSupport var2) {
      Map var3 = var2.getAssociatedModelsMapWithoutFK();

      for (String var4 : var3.keySet()) {
         var1.put(this.getForeignKeyColumnName(var4), (Long)var3.get(var4));
      }
   }

   private long saving(LitePalSupport var1, ContentValues var2) {
      if (var2.size() == 0) {
         var2.putNull("id");
      }

      return this.mDatabase.insert(var1.getTableName(), null, var2);
   }

   private boolean shouldGiveModelIdValue(String var1, Class<?> var2, long var3) {
      boolean var5;
      if (var1 != null && var2 != null && var3 > 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private void throwIfSaveFailed(long var1) {
      if (var1 == -1L) {
         throw new LitePalSupportException("Save current model failed.");
      }
   }

   private void updateAssociatedTableWithFK(LitePalSupport var1) {
      Map var4 = var1.getAssociatedModelsMapWithFK();
      ContentValues var2 = new ContentValues();

      for (String var3 : var4.keySet()) {
         var2.clear();
         var2.put(this.getForeignKeyColumnName(var1.getTableName()), var1.getBaseObjId());
         Set var6 = (Set)var4.get(var3);
         if (var6 != null && !var6.isEmpty()) {
            this.mDatabase.update(var3, var2, this.getWhereOfIdsWithOr(var6), null);
         }
      }
   }

   private void updateGenericTables(LitePalSupport var1, List<Field> var2, long var3) throws IllegalAccessException, InvocationTargetException {
      for (Field var7 : var2) {
         Encrypt var18 = var7.getAnnotation(Encrypt.class);
         String var9 = this.getGenericTypeName(var7);
         String var19;
         if (var18 != null && "java.lang.String".equals(var9)) {
            var19 = var18.algorithm();
         } else {
            var19 = null;
         }

         var7.setAccessible(true);
         Collection var12 = (Collection)var7.get(var1);
         if (var12 != null) {
            StringBuilder var10 = new StringBuilder();
            var10.append("updateGenericTables: class name is ");
            var10.append(var1.getClassName());
            var10.append(" , field name is ");
            var10.append(var7.getName());
            Log.d("DataHandler", var10.toString());
            String var11 = DBUtility.getGenericTableName(var1.getClassName(), var7.getName());
            String var20 = DBUtility.getGenericValueIdColumnName(var1.getClassName());
            SQLiteDatabase var13 = this.mDatabase;
            StringBuilder var14 = new StringBuilder();
            var14.append(var20);
            var14.append(" = ?");
            var13.delete(var11, var14.toString(), new String[]{String.valueOf(var3)});

            for (Object var23 : var12) {
               ContentValues var21 = new ContentValues();
               var21.put(var20, var3);
               Object var16 = this.encryptValue(var19, var23);
               if (var1.getClassName().equals(var9)) {
                  LitePalSupport var24 = (LitePalSupport)var16;
                  if (var24 == null) {
                     continue;
                  }

                  long var5 = var24.getBaseObjId();
                  if (var5 <= 0L) {
                     continue;
                  }

                  var21.put(DBUtility.getM2MSelfRefColumnName(var7), var5);
               } else {
                  String var17 = BaseUtility.changeCase(DBUtility.convertToValidColumnName(var7.getName()));
                  Class var15 = this.getGenericTypeClass(var7);
                  Class var25 = var21.getClass();
                  DynamicExecutor.send(var21, "put", new Object[]{var17, var16}, var25, new Class[]{String.class, var15});
               }

               this.mDatabase.insert(var11, null, var21);
            }
         }
      }
   }

   private void updating(LitePalSupport var1, ContentValues var2) {
      if (var2.size() > 0) {
         this.mDatabase.update(var1.getTableName(), var2, "id = ?", new String[]{String.valueOf(var1.getBaseObjId())});
      }
   }

   void onSave(LitePalSupport var1) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      String var4 = var1.getClassName();
      List var2 = this.getSupportedFields(var4);
      List var3 = this.getSupportedGenericFields(var4);
      Collection var5 = this.getAssociationInfo(var4);
      if (!var1.isSaved()) {
         this.analyzeAssociatedModels(var1, var5);
         this.doSaveAction(var1, var2, var3);
         this.analyzeAssociatedModels(var1, var5);
      } else {
         this.analyzeAssociatedModels(var1, var5);
         this.doUpdateAction(var1, var2, var3);
      }
   }

   public <T extends LitePalSupport> void onSaveAll(Collection<T> var1) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      if (var1 != null && var1.size() > 0) {
         int var2 = 0;
         LitePalSupport[] var8 = var1.toArray(new LitePalSupport[0]);
         String var6 = var8[0].getClassName();
         List var5 = this.getSupportedFields(var6);
         List var4 = this.getSupportedGenericFields(var6);
         Collection var7 = this.getAssociationInfo(var6);

         for (int var3 = var8.length; var2 < var3; var2++) {
            LitePalSupport var9 = var8[var2];
            if (!var9.isSaved()) {
               this.analyzeAssociatedModels(var9, var7);
               this.doSaveAction(var9, var5, var4);
               this.analyzeAssociatedModels(var9, var7);
            } else {
               this.analyzeAssociatedModels(var9, var7);
               this.doUpdateAction(var9, var5, var4);
            }

            var9.clearAssociatedData();
         }
      }
   }
}

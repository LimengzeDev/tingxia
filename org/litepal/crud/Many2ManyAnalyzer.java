package org.litepal.crud;

import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class Many2ManyAnalyzer extends AssociationsAnalyzer {
   private void addNewModelForAssociatedModel(Collection<LitePalSupport> var1, LitePalSupport var2) {
      if (!var1.contains(var2)) {
         var1.add(var2);
      }
   }

   private void dealAssociatedModel(LitePalSupport var1, LitePalSupport var2) {
      if (var2.isSaved()) {
         var1.addAssociatedModelForJoinTable(var2.getTableName(), var2.getBaseObjId());
      }
   }

   private void declareAssociations(LitePalSupport var1, AssociationsInfo var2) {
      var1.addEmptyModelForJoinTable(this.getAssociatedTableName(var2));
   }

   private String getAssociatedTableName(AssociationsInfo var1) {
      return BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getAssociatedClassName()));
   }

   private String getJoinTableName(LitePalSupport var1, LitePalSupport var2) {
      return this.getIntermediateTableName(var1, var2.getTableName());
   }

   private String getSelection(LitePalSupport var1, LitePalSupport var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getForeignKeyColumnName(var1.getTableName()));
      var3.append(" = ? and ");
      var3.append(this.getForeignKeyColumnName(var2.getTableName()));
      var3.append(" = ?");
      return var3.toString();
   }

   private String[] getSelectionArgs(LitePalSupport var1, LitePalSupport var2) {
      return new String[]{String.valueOf(var1.getBaseObjId()), String.valueOf(var2.getBaseObjId())};
   }

   @Deprecated
   private boolean isDataExists(LitePalSupport param1, LitePalSupport param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: invokestatic org/litepal/tablemanager/Connector.getDatabase ()Landroid/database/sqlite/SQLiteDatabase;
      // 03: astore 7
      // 05: bipush 1
      // 06: istore 4
      // 08: aconst_null
      // 09: astore 6
      // 0b: aconst_null
      // 0c: astore 5
      // 0e: aload 7
      // 10: aload 0
      // 11: aload 1
      // 12: aload 2
      // 13: invokespecial org/litepal/crud/Many2ManyAnalyzer.getJoinTableName (Lorg/litepal/crud/LitePalSupport;Lorg/litepal/crud/LitePalSupport;)Ljava/lang/String;
      // 16: aconst_null
      // 17: aload 0
      // 18: aload 1
      // 19: aload 2
      // 1a: invokespecial org/litepal/crud/Many2ManyAnalyzer.getSelection (Lorg/litepal/crud/LitePalSupport;Lorg/litepal/crud/LitePalSupport;)Ljava/lang/String;
      // 1d: aload 0
      // 1e: aload 1
      // 1f: aload 2
      // 20: invokespecial org/litepal/crud/Many2ManyAnalyzer.getSelectionArgs (Lorg/litepal/crud/LitePalSupport;Lorg/litepal/crud/LitePalSupport;)[Ljava/lang/String;
      // 23: aconst_null
      // 24: aconst_null
      // 25: aconst_null
      // 26: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 29: astore 1
      // 2a: aload 1
      // 2b: astore 5
      // 2d: aload 1
      // 2e: astore 6
      // 30: aload 1
      // 31: invokeinterface android/database/Cursor.getCount ()I 1
      // 36: istore 3
      // 37: iload 3
      // 38: ifle 3e
      // 3b: goto 41
      // 3e: bipush 0
      // 3f: istore 4
      // 41: aload 1
      // 42: invokeinterface android/database/Cursor.close ()V 1
      // 47: iload 4
      // 49: ireturn
      // 4a: astore 1
      // 4b: goto 60
      // 4e: astore 1
      // 4f: aload 6
      // 51: astore 5
      // 53: aload 1
      // 54: invokevirtual java/lang/Exception.printStackTrace ()V
      // 57: aload 6
      // 59: invokeinterface android/database/Cursor.close ()V 1
      // 5e: bipush 1
      // 5f: ireturn
      // 60: aload 5
      // 62: invokeinterface android/database/Cursor.close ()V 1
      // 67: aload 1
      // 68: athrow
   }

   void analyze(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      Collection var3 = this.getAssociatedModels(var1, var2);
      this.declareAssociations(var1, var2);
      if (var3 != null) {
         for (LitePalSupport var5 : var3) {
            var3 = this.checkAssociatedModelCollection(this.getReverseAssociatedModels(var5, var2), var2.getAssociateSelfFromOtherModel());
            this.addNewModelForAssociatedModel(var3, var1);
            this.setReverseAssociatedModels(var5, var2, var3);
            this.dealAssociatedModel(var1, var5);
         }
      }
   }
}

package org.litepal.tablemanager;

import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.litepal.tablemanager.model.TableModel;
import org.litepal.util.BaseUtility;

public class Dropper extends AssociationUpdater {
   private Collection<TableModel> mTableModels;

   private void dropTables() {
      List var1 = this.findTablesToDrop();
      this.dropTables(var1, this.mDb);
      this.clearCopyInTableSchema(var1);
   }

   private List<String> findTablesToDrop() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: new java/util/ArrayList
      // 03: dup
      // 04: invokespecial java/util/ArrayList.<init> ()V
      // 07: astore 5
      // 09: aconst_null
      // 0a: astore 2
      // 0b: aconst_null
      // 0c: astore 3
      // 0d: aload 0
      // 0e: getfield org/litepal/tablemanager/Dropper.mDb Landroid/database/sqlite/SQLiteDatabase;
      // 11: ldc "table_schema"
      // 13: aconst_null
      // 14: aconst_null
      // 15: aconst_null
      // 16: aconst_null
      // 17: aconst_null
      // 18: aconst_null
      // 19: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1c: astore 4
      // 1e: aload 4
      // 20: astore 3
      // 21: aload 4
      // 23: astore 2
      // 24: aload 4
      // 26: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 2b: ifeq c9
      // 2e: aload 4
      // 30: astore 3
      // 31: aload 4
      // 33: astore 2
      // 34: aload 4
      // 36: aload 4
      // 38: ldc "name"
      // 3a: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 3f: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 44: astore 7
      // 46: aload 4
      // 48: astore 3
      // 49: aload 4
      // 4b: astore 2
      // 4c: aload 0
      // 4d: aload 7
      // 4f: aload 4
      // 51: aload 4
      // 53: ldc "type"
      // 55: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 5a: invokeinterface android/database/Cursor.getInt (I)I 2
      // 5f: invokespecial org/litepal/tablemanager/Dropper.shouldDropThisTable (Ljava/lang/String;I)Z
      // 62: ifeq b7
      // 65: aload 4
      // 67: astore 3
      // 68: aload 4
      // 6a: astore 2
      // 6b: new java/lang/StringBuilder
      // 6e: astore 6
      // 70: aload 4
      // 72: astore 3
      // 73: aload 4
      // 75: astore 2
      // 76: aload 6
      // 78: invokespecial java/lang/StringBuilder.<init> ()V
      // 7b: aload 4
      // 7d: astore 3
      // 7e: aload 4
      // 80: astore 2
      // 81: aload 6
      // 83: ldc "need to drop "
      // 85: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 88: pop
      // 89: aload 4
      // 8b: astore 3
      // 8c: aload 4
      // 8e: astore 2
      // 8f: aload 6
      // 91: aload 7
      // 93: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 96: pop
      // 97: aload 4
      // 99: astore 3
      // 9a: aload 4
      // 9c: astore 2
      // 9d: ldc "AssociationUpdater"
      // 9f: aload 6
      // a1: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // a4: invokestatic org/litepal/util/LitePalLog.d (Ljava/lang/String;Ljava/lang/String;)V
      // a7: aload 4
      // a9: astore 3
      // aa: aload 4
      // ac: astore 2
      // ad: aload 5
      // af: aload 7
      // b1: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // b6: pop
      // b7: aload 4
      // b9: astore 3
      // ba: aload 4
      // bc: astore 2
      // bd: aload 4
      // bf: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // c4: istore 1
      // c5: iload 1
      // c6: ifne 2e
      // c9: aload 4
      // cb: ifnull eb
      // ce: aload 4
      // d0: astore 2
      // d1: goto e5
      // d4: astore 2
      // d5: goto ee
      // d8: astore 4
      // da: aload 2
      // db: astore 3
      // dc: aload 4
      // de: invokevirtual java/lang/Exception.printStackTrace ()V
      // e1: aload 2
      // e2: ifnull eb
      // e5: aload 2
      // e6: invokeinterface android/database/Cursor.close ()V 1
      // eb: aload 5
      // ed: areturn
      // ee: aload 3
      // ef: ifnull f8
      // f2: aload 3
      // f3: invokeinterface android/database/Cursor.close ()V 1
      // f8: aload 2
      // f9: athrow
   }

   private List<String> pickTableNamesFromTableModels() {
      ArrayList var2 = new ArrayList();
      Iterator var1 = this.mTableModels.iterator();

      while (var1.hasNext()) {
         var2.add(((TableModel)var1.next()).getTableName());
      }

      return var2;
   }

   private boolean shouldDropThisTable(String var1, int var2) {
      boolean var3;
      if (!BaseUtility.containsIgnoreCases(this.pickTableNamesFromTableModels(), var1) && var2 == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   protected void createOrUpgradeTable(SQLiteDatabase var1, boolean var2) {
      this.mTableModels = this.getAllTableModels();
      this.mDb = var1;
      this.dropTables();
   }
}

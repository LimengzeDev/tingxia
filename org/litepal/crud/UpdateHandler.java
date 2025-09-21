package org.litepal.crud;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build.VERSION;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.litepal.Operator;
import org.litepal.annotation.Encrypt;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;

public class UpdateHandler extends DataHandler {
   public UpdateHandler(SQLiteDatabase var1) {
      this.mDatabase = var1;
   }

   private void analyzeAssociations(LitePalSupport var1) {
      try {
         this.analyzeAssociatedModels(var1, this.getAssociationInfo(var1.getClassName()));
      } catch (Exception var2) {
         throw new LitePalSupportException(var2.getMessage(), var2);
      }
   }

   private void convertContentValues(ContentValues var1) {
      if (VERSION.SDK_INT >= 11) {
         HashMap var3 = new HashMap();

         for (String var2 : var1.keySet()) {
            if (DBUtility.isFieldNameConflictWithSQLiteKeywords(var2)) {
               var3.put(var2, var1.get(var2));
            }
         }

         for (String var5 : var3.keySet()) {
            String var8 = DBUtility.convertToValidColumnName(var5);
            Object var6 = var1.get(var5);
            var1.remove(var5);
            if (var6 == null) {
               var1.putNull(var8);
            } else {
               var5 = var6.getClass().getName();
               if ("java.lang.Byte".equals(var5)) {
                  var1.put(var8, (Byte)var6);
               } else if ("[B".equals(var5)) {
                  var1.put(var8, (byte[])var6);
               } else if ("java.lang.Boolean".equals(var5)) {
                  var1.put(var8, (Boolean)var6);
               } else if ("java.lang.String".equals(var5)) {
                  var1.put(var8, (String)var6);
               } else if ("java.lang.Float".equals(var5)) {
                  var1.put(var8, (Float)var6);
               } else if ("java.lang.Long".equals(var5)) {
                  var1.put(var8, (Long)var6);
               } else if ("java.lang.Integer".equals(var5)) {
                  var1.put(var8, (Integer)var6);
               } else if ("java.lang.Short".equals(var5)) {
                  var1.put(var8, (Short)var6);
               } else if ("java.lang.Double".equals(var5)) {
                  var1.put(var8, (Double)var6);
               }
            }
         }
      }
   }

   private int doUpdateAllAction(String var1, ContentValues var2, String... var3) {
      BaseUtility.checkConditionsCorrect(var3);
      return var2.size() > 0 ? this.mDatabase.update(var1, var2, this.getWhereClause(var3), this.getWhereArgs(var3)) : 0;
   }

   private int doUpdateAssociations(LitePalSupport var1, long var2, ContentValues var4) {
      this.analyzeAssociations(var1);
      this.updateSelfTableForeignKey(var1, var4);
      return this.updateAssociatedTableForeignKey(var1, var2) + 0;
   }

   private void putFieldsToDefaultValue(LitePalSupport param1, ContentValues param2, long... param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aconst_null
      // 001: astore 10
      // 003: aload 0
      // 004: aload 1
      // 005: invokevirtual org/litepal/crud/UpdateHandler.getEmptyModel (Lorg/litepal/crud/LitePalSupport;)Lorg/litepal/crud/LitePalSupport;
      // 008: astore 14
      // 00a: aload 14
      // 00c: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 00f: astore 13
      // 011: aload 1
      // 012: invokevirtual org/litepal/crud/LitePalSupport.getFieldsToSetToDefault ()Ljava/util/List;
      // 015: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 01a: astore 12
      // 01c: aconst_null
      // 01d: astore 10
      // 01f: aload 12
      // 021: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 026: ifeq 101
      // 029: aload 12
      // 02b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 030: checkcast java/lang/String
      // 033: astore 11
      // 035: aload 0
      // 036: aload 11
      // 038: invokevirtual org/litepal/crud/UpdateHandler.isIdColumn (Ljava/lang/String;)Z
      // 03b: istore 9
      // 03d: iload 9
      // 03f: ifne 0fe
      // 042: aload 13
      // 044: aload 11
      // 046: invokevirtual java/lang/Class.getDeclaredField (Ljava/lang/String;)Ljava/lang/reflect/Field;
      // 049: astore 10
      // 04b: aload 0
      // 04c: aload 10
      // 04e: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 051: invokevirtual org/litepal/crud/UpdateHandler.isCollection (Ljava/lang/Class;)Z
      // 054: ifeq 0e7
      // 057: aload 3
      // 058: ifnull 0e4
      // 05b: aload 3
      // 05c: arraylength
      // 05d: ifle 0e4
      // 060: aload 0
      // 061: aload 10
      // 063: invokevirtual org/litepal/crud/UpdateHandler.getGenericTypeName (Ljava/lang/reflect/Field;)Ljava/lang/String;
      // 066: invokestatic org/litepal/util/BaseUtility.isGenericTypeSupported (Ljava/lang/String;)Z
      // 069: ifeq 0e4
      // 06c: aload 1
      // 06d: invokevirtual org/litepal/crud/LitePalSupport.getClassName ()Ljava/lang/String;
      // 070: aload 10
      // 072: invokevirtual java/lang/reflect/Field.getName ()Ljava/lang/String;
      // 075: invokestatic org/litepal/util/DBUtility.getGenericTableName (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 078: astore 15
      // 07a: aload 1
      // 07b: invokevirtual org/litepal/crud/LitePalSupport.getClassName ()Ljava/lang/String;
      // 07e: invokestatic org/litepal/util/DBUtility.getGenericValueIdColumnName (Ljava/lang/String;)Ljava/lang/String;
      // 081: astore 10
      // 083: new java/lang/StringBuilder
      // 086: astore 16
      // 088: aload 16
      // 08a: invokespecial java/lang/StringBuilder.<init> ()V
      // 08d: aload 3
      // 08e: arraylength
      // 08f: istore 6
      // 091: bipush 0
      // 092: istore 4
      // 094: bipush 0
      // 095: istore 5
      // 097: iload 4
      // 099: iload 6
      // 09b: if_icmpge 0d4
      // 09e: aload 3
      // 09f: iload 4
      // 0a1: laload
      // 0a2: lstore 7
      // 0a4: iload 5
      // 0a6: ifeq 0b2
      // 0a9: aload 16
      // 0ab: ldc_w " or "
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: aload 16
      // 0b4: aload 10
      // 0b6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b9: pop
      // 0ba: aload 16
      // 0bc: ldc_w " = "
      // 0bf: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c2: pop
      // 0c3: aload 16
      // 0c5: lload 7
      // 0c7: invokevirtual java/lang/StringBuilder.append (J)Ljava/lang/StringBuilder;
      // 0ca: pop
      // 0cb: iinc 4 1
      // 0ce: bipush 1
      // 0cf: istore 5
      // 0d1: goto 097
      // 0d4: aload 0
      // 0d5: getfield org/litepal/crud/UpdateHandler.mDatabase Landroid/database/sqlite/SQLiteDatabase;
      // 0d8: aload 15
      // 0da: aload 16
      // 0dc: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0df: aconst_null
      // 0e0: invokevirtual android/database/sqlite/SQLiteDatabase.delete (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)I
      // 0e3: pop
      // 0e4: goto 0f0
      // 0e7: aload 0
      // 0e8: aload 14
      // 0ea: aload 10
      // 0ec: aload 2
      // 0ed: invokevirtual org/litepal/crud/UpdateHandler.putContentValuesForUpdate (Lorg/litepal/crud/LitePalSupport;Ljava/lang/reflect/Field;Landroid/content/ContentValues;)V
      // 0f0: aload 11
      // 0f2: astore 10
      // 0f4: goto 01f
      // 0f7: astore 2
      // 0f8: aload 11
      // 0fa: astore 3
      // 0fb: goto 11b
      // 0fe: goto 01f
      // 101: return
      // 102: astore 2
      // 103: aload 10
      // 105: astore 3
      // 106: goto 11b
      // 109: astore 1
      // 10a: new org/litepal/exceptions/LitePalSupportException
      // 10d: dup
      // 10e: aload 1
      // 10f: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 112: aload 1
      // 113: invokespecial org/litepal/exceptions/LitePalSupportException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 116: athrow
      // 117: astore 2
      // 118: aload 10
      // 11a: astore 3
      // 11b: new org/litepal/exceptions/LitePalSupportException
      // 11e: dup
      // 11f: aload 1
      // 120: invokevirtual org/litepal/crud/LitePalSupport.getClassName ()Ljava/lang/String;
      // 123: aload 3
      // 124: invokestatic org/litepal/exceptions/LitePalSupportException.noSuchFieldExceptioin (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 127: aload 2
      // 128: invokespecial org/litepal/exceptions/LitePalSupportException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 12b: athrow
   }

   private int updateAssociatedTableForeignKey(LitePalSupport var1, long var2) {
      Map var4 = var1.getAssociatedModelsMapWithFK();
      ContentValues var6 = new ContentValues();

      for (String var8 : var4.keySet()) {
         var6.clear();
         var6.put(this.getForeignKeyColumnName(var1.getTableName()), var2);
         Set var5 = (Set)var4.get(var8);
         if (var5 != null && !var5.isEmpty()) {
            return this.mDatabase.update(var8, var6, this.getWhereOfIdsWithOr(var5), null);
         }
      }

      return 0;
   }

   private void updateGenericTables(LitePalSupport var1, List<Field> var2, long... var3) throws IllegalAccessException, InvocationTargetException {
      if (var3 != null && var3.length > 0) {
         Iterator var22 = var2.iterator();

         while (var22.hasNext()) {
            Field var12 = (Field)var22.next();
            Encrypt var10 = var12.getAnnotation(Encrypt.class);
            String var13 = this.getGenericTypeName(var12);
            String var11;
            if (var10 != null && "java.lang.String".equals(var13)) {
               var11 = var10.algorithm();
            } else {
               var11 = null;
            }

            var12.setAccessible(true);
            Collection var16 = (Collection)var12.get(var1);
            Iterator var23 = var22;
            if (var16 != null) {
               var23 = var22;
               if (!var16.isEmpty()) {
                  String var15 = DBUtility.getGenericTableName(var1.getClassName(), var12.getName());
                  String var14 = DBUtility.getGenericValueIdColumnName(var1.getClassName());
                  int var5 = var3.length;
                  int var4 = 0;

                  while (true) {
                     var23 = var22;
                     if (var4 >= var5) {
                        break;
                     }

                     long var6 = var3[var4];
                     SQLiteDatabase var24 = this.mDatabase;
                     StringBuilder var17 = new StringBuilder();
                     var17.append(var14);
                     var17.append(" = ?");
                     var24.delete(var15, var17.toString(), new String[]{String.valueOf(var6)});

                     for (LitePalSupport var18 : var16) {
                        ContentValues var26 = new ContentValues();
                        var26.put(var14, var6);
                        Object var21 = this.encryptValue(var11, var18);
                        if (var1.getClassName().equals(var13)) {
                           var18 = (LitePalSupport)var21;
                           if (var18 == null) {
                              continue;
                           }

                           long var8 = var18.getBaseObjId();
                           if (var8 <= 0L) {
                              continue;
                           }

                           var26.put(DBUtility.getM2MSelfRefColumnName(var12), var8);
                        } else {
                           String var28 = DBUtility.convertToValidColumnName(BaseUtility.changeCase(var12.getName()));
                           Class var19 = this.getGenericTypeClass(var12);
                           Class var20 = var26.getClass();
                           DynamicExecutor.send(var26, "put", new Object[]{var28, var21}, var20, new Class[]{String.class, var19});
                        }

                        this.mDatabase.insert(var15, null, var26);
                     }

                     var4++;
                  }
               }
            }

            var22 = var23;
         }
      }
   }

   private void updateSelfTableForeignKey(LitePalSupport var1, ContentValues var2) {
      Map var3 = var1.getAssociatedModelsMapWithoutFK();

      for (String var4 : var3.keySet()) {
         var2.put(this.getForeignKeyColumnName(var4), (Long)var3.get(var4));
      }
   }

   public int onUpdate(Class<?> var1, long var2, ContentValues var4) {
      if (var4.size() > 0) {
         this.convertContentValues(var4);
         SQLiteDatabase var5 = this.mDatabase;
         String var7 = this.getTableName(var1);
         StringBuilder var6 = new StringBuilder();
         var6.append("id = ");
         var6.append(var2);
         return var5.update(var7, var4, var6.toString(), null);
      } else {
         return 0;
      }
   }

   int onUpdate(LitePalSupport var1, long var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      List var5 = this.getSupportedFields(var1.getClassName());
      this.updateGenericTables(var1, this.getSupportedGenericFields(var1.getClassName()), var2);
      ContentValues var4 = new ContentValues();
      this.putFieldsValue(var1, var5, var4);
      this.putFieldsToDefaultValue(var1, var4, var2);
      if (var4.size() > 0) {
         SQLiteDatabase var8 = this.mDatabase;
         String var7 = var1.getTableName();
         StringBuilder var6 = new StringBuilder();
         var6.append("id = ");
         var6.append(var2);
         return var8.update(var7, var4, var6.toString(), null);
      } else {
         return 0;
      }
   }

   public int onUpdateAll(String var1, ContentValues var2, String... var3) {
      BaseUtility.checkConditionsCorrect(var3);
      if (var3 != null && var3.length > 0) {
         var3[0] = DBUtility.convertWhereClauseToColumnName(var3[0]);
      }

      this.convertContentValues(var2);
      return this.doUpdateAllAction(var1, var2, var3);
   }

   int onUpdateAll(LitePalSupport var1, String... var2) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      BaseUtility.checkConditionsCorrect(var2);
      int var3 = 0;
      if (var2 != null && var2.length > 0) {
         var2[0] = DBUtility.convertWhereClauseToColumnName(var2[0]);
      }

      List var7 = this.getSupportedFields(var1.getClassName());
      List var8 = this.getSupportedGenericFields(var1.getClassName());
      Object var6 = null;
      long[] var5 = (long[])var6;
      if (!var8.isEmpty()) {
         List var9 = Operator.select("id").where(var2).find(var1.getClass());
         var5 = (long[])var6;
         if (var9.size() > 0) {
            int var4 = var9.size();

            for (var5 = new long[var4]; var3 < var4; var3++) {
               var5[var3] = ((LitePalSupport)var9.get(var3)).getBaseObjId();
            }

            this.updateGenericTables(var1, var8, var5);
         }
      }

      var6 = new ContentValues();
      this.putFieldsValue(var1, var7, (ContentValues)var6);
      this.putFieldsToDefaultValue(var1, (ContentValues)var6, var5);
      return this.doUpdateAllAction(var1.getTableName(), (ContentValues)var6, var2);
   }
}

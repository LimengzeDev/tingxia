package org.litepal.crud;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.litepal.LitePalBase;
import org.litepal.Operator;
import org.litepal.annotation.Column;
import org.litepal.annotation.Encrypt;
import org.litepal.crud.model.AssociationsInfo;
import org.litepal.exceptions.DatabaseGenerateException;
import org.litepal.exceptions.LitePalSupportException;
import org.litepal.tablemanager.model.GenericModel;
import org.litepal.util.BaseUtility;
import org.litepal.util.DBUtility;
import org.litepal.util.cipher.CipherUtil;

abstract class DataHandler extends LitePalBase {
   public static final String TAG = "DataHandler";
   private List<AssociationsInfo> fkInCurrentModel;
   private List<AssociationsInfo> fkInOtherModel;
   SQLiteDatabase mDatabase;
   private LitePalSupport tempEmptyModel;

   private void analyzeAssociations(String var1) {
      Collection var2 = this.getAssociationInfo(var1);
      List var3 = this.fkInCurrentModel;
      if (var3 == null) {
         this.fkInCurrentModel = new ArrayList<>();
      } else {
         var3.clear();
      }

      var3 = this.fkInOtherModel;
      if (var3 == null) {
         this.fkInOtherModel = new ArrayList<>();
      } else {
         var3.clear();
      }

      for (AssociationsInfo var4 : var2) {
         if (var4.getAssociationType() != 2 && var4.getAssociationType() != 1) {
            if (var4.getAssociationType() == 3) {
               this.fkInOtherModel.add(var4);
            }
         } else if (var4.getClassHoldsForeignKey().equals(var1)) {
            this.fkInCurrentModel.add(var4);
         } else {
            this.fkInOtherModel.add(var4);
         }
      }
   }

   private String genGetColumnMethod(Class<?> var1) {
      String var4;
      if (var1.isPrimitive()) {
         var4 = BaseUtility.capitalize(var1.getName());
      } else {
         var4 = var1.getSimpleName();
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("get");
      var3.append(var4);
      String var5 = var3.toString();
      var5.hashCode();
      switch (var5) {
         case "getInteger":
         case "getBoolean":
            var5 = "getInt";
            break;
         case "getChar":
         case "getCharacter":
            var5 = "getString";
            break;
         case "getDate":
            var5 = "getLong";
      }

      return var5;
   }

   private String genGetColumnMethod(Field var1) {
      Class var2;
      if (this.isCollection(var1.getType())) {
         var2 = this.getGenericTypeClass(var1);
      } else {
         var2 = var1.getType();
      }

      return this.genGetColumnMethod(var2);
   }

   private String[] getCustomizedColumns(String[] var1, List<Field> var2, List<AssociationsInfo> var3) {
      if (var1 != null && var1.length > 0) {
         ArrayList var6 = new ArrayList<>(Arrays.asList(var1));
         ArrayList var9 = new ArrayList();
         ArrayList var8 = new ArrayList();
         ArrayList var7 = new ArrayList();
         ArrayList var11 = new ArrayList();
         Iterator var10 = var2.iterator();

         while (var10.hasNext()) {
            var9.add(((Field)var10.next()).getName());
         }

         int var5 = 0;

         boolean var4;
         for (var4 = false; var5 < var6.size(); var5++) {
            String var16 = (String)var6.get(var5);
            if (BaseUtility.containsIgnoreCases(var9, var16)) {
               var8.add(var5);
            } else if (this.isIdColumn(var16)) {
               if ("_id".equalsIgnoreCase(var16)) {
                  var6.set(var5, BaseUtility.changeCase("id"));
               }

               var4 = true;
            }
         }

         for (int var12 = var8.size() - 1; var12 >= 0; var12--) {
            var7.add((String)var6.remove(((Integer)var8.get(var12)).intValue()));
         }

         for (Field var15 : var2) {
            if (BaseUtility.containsIgnoreCases(var7, var15.getName())) {
               var11.add(var15);
            }
         }

         var2.clear();
         var2.addAll(var11);
         if (var3 != null && var3.size() > 0) {
            for (int var13 = 0; var13 < var3.size(); var13++) {
               var6.add(this.getForeignKeyColumnName(DBUtility.getTableNameByClassName(((AssociationsInfo)var3.get(var13)).getAssociatedClassName())));
            }
         }

         if (!var4) {
            var6.add(BaseUtility.changeCase("id"));
         }

         return var6.toArray(new String[0]);
      } else {
         return null;
      }
   }

   private Object getInitParamValue(Class<?> var1, Class<?> var2) {
      String var5 = var2.getName();
      boolean var3 = "boolean".equals(var5);
      Integer var4 = 0;
      if (var3 || "java.lang.Boolean".equals(var5)) {
         return false;
      } else if ("float".equals(var5) || "java.lang.Float".equals(var5)) {
         return 0.0F;
      } else if ("double".equals(var5) || "java.lang.Double".equals(var5)) {
         return 0.0;
      } else if ("int".equals(var5) || "java.lang.Integer".equals(var5)) {
         return var4;
      } else if ("long".equals(var5) || "java.lang.Long".equals(var5)) {
         return 0L;
      } else if ("short".equals(var5) || "java.lang.Short".equals(var5)) {
         return var4;
      } else if ("char".equals(var5) || "java.lang.Character".equals(var5)) {
         return ' ';
      } else if ("[B".equals(var5) || "[Ljava.lang.Byte;".equals(var5)) {
         return new byte[0];
      } else if ("java.lang.String".equals(var5)) {
         return "";
      } else {
         return var1 == var2 ? null : this.createInstanceFromClass(var2);
      }
   }

   private Class<?> getObjectType(Class<?> var1) {
      if (var1 != null && var1.isPrimitive()) {
         String var3 = var1.getName();
         var3.hashCode();
         switch (var3) {
            case "double":
               return Double.class;
            case "int":
               return Integer.class;
            case "char":
               return Character.class;
            case "long":
               return Long.class;
            case "boolean":
               return Boolean.class;
            case "float":
               return Float.class;
            case "short":
               return Short.class;
         }
      }

      return null;
   }

   private boolean isCharType(Field var1) {
      String var3 = var1.getType().getName();
      boolean var2;
      if (!var3.equals("char") && !var3.endsWith("Character")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isFieldWithDefaultValue(LitePalSupport var1, Field var2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
      LitePalSupport var4 = this.getEmptyModel(var1);
      Object var5 = this.getFieldValue(var1, var2);
      Object var6 = this.getFieldValue(var4, var2);
      if (var5 != null && var6 != null) {
         return var5.toString().equals(var6.toString());
      } else {
         boolean var3;
         if (var5 == var6) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   private boolean isPrimitiveBooleanType(Field var1) {
      return "boolean".equals(var1.getType().getName());
   }

   private boolean isSaving() {
      return SaveHandler.class.getName().equals(this.getClass().getName());
   }

   private boolean isUpdating() {
      return UpdateHandler.class.getName().equals(this.getClass().getName());
   }

   private void putFieldsValueDependsOnSaveOrUpdate(LitePalSupport var1, Field var2, ContentValues var3) throws SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (this.isUpdating()) {
         if (!this.isFieldWithDefaultValue(var1, var2)) {
            this.putContentValuesForUpdate(var1, var2, var3);
         }
      } else if (this.isSaving()) {
         this.putContentValuesForSave(var1, var2, var3);
      }
   }

   private void setAssociatedModel(LitePalSupport param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield org/litepal/crud/DataHandler.fkInOtherModel Ljava/util/List;
      // 004: astore 3
      // 005: aload 3
      // 006: ifnonnull 00a
      // 009: return
      // 00a: aload 3
      // 00b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 010: astore 7
      // 012: aload 7
      // 014: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 019: ifeq 2cb
      // 01c: aload 7
      // 01e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 023: checkcast org/litepal/crud/model/AssociationsInfo
      // 026: astore 9
      // 028: aload 9
      // 02a: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociatedClassName ()Ljava/lang/String;
      // 02d: astore 10
      // 02f: aload 9
      // 031: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociationType ()I
      // 034: bipush 3
      // 035: if_icmpne 03d
      // 038: bipush 1
      // 039: istore 2
      // 03a: goto 03f
      // 03d: bipush 0
      // 03e: istore 2
      // 03f: aload 0
      // 040: aload 10
      // 042: invokevirtual org/litepal/crud/DataHandler.getSupportedFields (Ljava/lang/String;)Ljava/util/List;
      // 045: astore 8
      // 047: aload 0
      // 048: aload 10
      // 04a: invokevirtual org/litepal/crud/DataHandler.getSupportedGenericFields (Ljava/lang/String;)Ljava/util/List;
      // 04d: astore 11
      // 04f: iload 2
      // 050: ifeq 0e7
      // 053: aload 1
      // 054: invokevirtual org/litepal/crud/LitePalSupport.getTableName ()Ljava/lang/String;
      // 057: astore 5
      // 059: aload 10
      // 05b: invokestatic org/litepal/util/DBUtility.getTableNameByClassName (Ljava/lang/String;)Ljava/lang/String;
      // 05e: astore 6
      // 060: aload 5
      // 062: aload 6
      // 064: invokestatic org/litepal/util/DBUtility.getIntermediateTableName (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 067: astore 3
      // 068: new java/lang/StringBuilder
      // 06b: astore 4
      // 06d: aload 4
      // 06f: invokespecial java/lang/StringBuilder.<init> ()V
      // 072: aload 4
      // 074: ldc_w "select * from "
      // 077: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07a: pop
      // 07b: aload 4
      // 07d: aload 6
      // 07f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 082: pop
      // 083: aload 4
      // 085: ldc_w " a inner join "
      // 088: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08b: pop
      // 08c: aload 4
      // 08e: aload 3
      // 08f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 092: pop
      // 093: aload 4
      // 095: ldc_w " b on a.id = b."
      // 098: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09b: pop
      // 09c: aload 4
      // 09e: aload 6
      // 0a0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a3: pop
      // 0a4: aload 4
      // 0a6: ldc "_id"
      // 0a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ab: pop
      // 0ac: aload 4
      // 0ae: ldc_w " where b."
      // 0b1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b4: pop
      // 0b5: aload 4
      // 0b7: aload 5
      // 0b9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bc: pop
      // 0bd: aload 4
      // 0bf: ldc_w "_id = ?"
      // 0c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c5: pop
      // 0c6: bipush 2
      // 0c7: anewarray 74
      // 0ca: dup
      // 0cb: bipush 0
      // 0cc: aload 4
      // 0ce: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d1: invokestatic org/litepal/util/BaseUtility.changeCase (Ljava/lang/String;)Ljava/lang/String;
      // 0d4: aastore
      // 0d5: dup
      // 0d6: bipush 1
      // 0d7: aload 1
      // 0d8: invokevirtual org/litepal/crud/LitePalSupport.getBaseObjId ()J
      // 0db: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 0de: aastore
      // 0df: invokestatic org/litepal/Operator.findBySQL ([Ljava/lang/String;)Landroid/database/Cursor;
      // 0e2: astore 4
      // 0e4: goto 143
      // 0e7: aload 0
      // 0e8: aload 9
      // 0ea: invokevirtual org/litepal/crud/model/AssociationsInfo.getSelfClassName ()Ljava/lang/String;
      // 0ed: invokestatic org/litepal/util/DBUtility.getTableNameByClassName (Ljava/lang/String;)Ljava/lang/String;
      // 0f0: invokevirtual org/litepal/crud/DataHandler.getForeignKeyColumnName (Ljava/lang/String;)Ljava/lang/String;
      // 0f3: astore 3
      // 0f4: aload 10
      // 0f6: invokestatic org/litepal/util/DBUtility.getTableNameByClassName (Ljava/lang/String;)Ljava/lang/String;
      // 0f9: astore 5
      // 0fb: aload 0
      // 0fc: getfield org/litepal/crud/DataHandler.mDatabase Landroid/database/sqlite/SQLiteDatabase;
      // 0ff: astore 4
      // 101: aload 5
      // 103: invokestatic org/litepal/util/BaseUtility.changeCase (Ljava/lang/String;)Ljava/lang/String;
      // 106: astore 6
      // 108: new java/lang/StringBuilder
      // 10b: astore 5
      // 10d: aload 5
      // 10f: invokespecial java/lang/StringBuilder.<init> ()V
      // 112: aload 5
      // 114: aload 3
      // 115: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 118: pop
      // 119: aload 5
      // 11b: ldc_w "=?"
      // 11e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 121: pop
      // 122: aload 4
      // 124: aload 6
      // 126: aconst_null
      // 127: aload 5
      // 129: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 12c: bipush 1
      // 12d: anewarray 74
      // 130: dup
      // 131: bipush 0
      // 132: aload 1
      // 133: invokevirtual org/litepal/crud/LitePalSupport.getBaseObjId ()J
      // 136: invokestatic java/lang/String.valueOf (J)Ljava/lang/String;
      // 139: aastore
      // 13a: aconst_null
      // 13b: aconst_null
      // 13c: aconst_null
      // 13d: aconst_null
      // 13e: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 141: astore 4
      // 143: aload 4
      // 145: ifnull 28d
      // 148: aload 4
      // 14a: astore 3
      // 14b: aload 4
      // 14d: astore 5
      // 14f: aload 4
      // 151: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 156: ifeq 28d
      // 159: aload 4
      // 15b: astore 3
      // 15c: aload 4
      // 15e: astore 5
      // 160: new android/util/SparseArray
      // 163: astore 12
      // 165: aload 4
      // 167: astore 3
      // 168: aload 4
      // 16a: astore 5
      // 16c: aload 12
      // 16e: invokespecial android/util/SparseArray.<init> ()V
      // 171: aload 4
      // 173: astore 3
      // 174: aload 4
      // 176: astore 5
      // 178: new java/util/HashMap
      // 17b: astore 6
      // 17d: aload 4
      // 17f: astore 3
      // 180: aload 4
      // 182: astore 5
      // 184: aload 6
      // 186: invokespecial java/util/HashMap.<init> ()V
      // 189: aload 4
      // 18b: astore 3
      // 18c: aload 4
      // 18e: astore 5
      // 190: aload 0
      // 191: aload 10
      // 193: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
      // 196: invokevirtual org/litepal/crud/DataHandler.createInstanceFromClass (Ljava/lang/Class;)Ljava/lang/Object;
      // 199: checkcast org/litepal/crud/LitePalSupport
      // 19c: astore 13
      // 19e: aload 4
      // 1a0: astore 3
      // 1a1: aload 4
      // 1a3: astore 5
      // 1a5: aload 0
      // 1a6: aload 13
      // 1a8: aload 4
      // 1aa: aload 4
      // 1ac: ldc "id"
      // 1ae: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 1b3: invokeinterface android/database/Cursor.getLong (I)J 2
      // 1b8: invokevirtual org/litepal/crud/DataHandler.giveBaseObjIdValue (Lorg/litepal/crud/LitePalSupport;J)V
      // 1bb: aload 4
      // 1bd: astore 3
      // 1be: aload 0
      // 1bf: aload 13
      // 1c1: aload 8
      // 1c3: aconst_null
      // 1c4: aload 4
      // 1c6: aload 12
      // 1c8: invokevirtual org/litepal/crud/DataHandler.setValueToModel (Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;Landroid/util/SparseArray;)V
      // 1cb: aload 0
      // 1cc: aload 13
      // 1ce: aload 11
      // 1d0: aload 6
      // 1d2: invokevirtual org/litepal/crud/DataHandler.setGenericValueToModel (Lorg/litepal/crud/LitePalSupport;Ljava/util/List;Ljava/util/Map;)V
      // 1d5: aload 9
      // 1d7: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociationType ()I
      // 1da: bipush 2
      // 1db: if_icmpeq 1fd
      // 1de: iload 2
      // 1df: ifeq 1e5
      // 1e2: goto 1fd
      // 1e5: aload 9
      // 1e7: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociationType ()I
      // 1ea: bipush 1
      // 1eb: if_icmpne 254
      // 1ee: aload 0
      // 1ef: aload 1
      // 1f0: aload 9
      // 1f2: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociateOtherModelFromSelf ()Ljava/lang/reflect/Field;
      // 1f5: aload 13
      // 1f7: invokevirtual org/litepal/crud/DataHandler.setFieldValue (Lorg/litepal/crud/LitePalSupport;Ljava/lang/reflect/Field;Ljava/lang/Object;)V
      // 1fa: goto 254
      // 1fd: aload 9
      // 1ff: invokevirtual org/litepal/crud/model/AssociationsInfo.getAssociateOtherModelFromSelf ()Ljava/lang/reflect/Field;
      // 202: astore 14
      // 204: aload 0
      // 205: aload 1
      // 206: aload 14
      // 208: invokevirtual org/litepal/crud/DataHandler.getFieldValue (Lorg/litepal/crud/LitePalSupport;Ljava/lang/reflect/Field;)Ljava/lang/Object;
      // 20b: checkcast java/util/Collection
      // 20e: astore 5
      // 210: aload 5
      // 212: astore 4
      // 214: aload 5
      // 216: ifnonnull 24a
      // 219: aload 0
      // 21a: aload 14
      // 21c: invokevirtual java/lang/reflect/Field.getType ()Ljava/lang/Class;
      // 21f: invokevirtual org/litepal/crud/DataHandler.isList (Ljava/lang/Class;)Z
      // 222: ifeq 232
      // 225: new java/util/ArrayList
      // 228: astore 4
      // 22a: aload 4
      // 22c: invokespecial java/util/ArrayList.<init> ()V
      // 22f: goto 23b
      // 232: new java/util/HashSet
      // 235: dup
      // 236: invokespecial java/util/HashSet.<init> ()V
      // 239: astore 4
      // 23b: aload 1
      // 23c: aload 14
      // 23e: invokevirtual java/lang/reflect/Field.getName ()Ljava/lang/String;
      // 241: aload 4
      // 243: aload 1
      // 244: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 247: invokestatic org/litepal/crud/DynamicExecutor.setField (Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)V
      // 24a: aload 4
      // 24c: aload 13
      // 24e: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 253: pop
      // 254: aload 3
      // 255: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 25a: ifne 26c
      // 25d: aload 12
      // 25f: invokevirtual android/util/SparseArray.clear ()V
      // 262: aload 6
      // 264: invokeinterface java/util/Map.clear ()V 1
      // 269: goto 290
      // 26c: aload 3
      // 26d: astore 4
      // 26f: goto 189
      // 272: astore 1
      // 273: goto 27b
      // 276: astore 1
      // 277: goto 282
      // 27a: astore 1
      // 27b: goto 2bf
      // 27e: astore 1
      // 27f: aload 5
      // 281: astore 3
      // 282: aload 3
      // 283: astore 4
      // 285: aload 1
      // 286: astore 3
      // 287: aload 4
      // 289: astore 1
      // 28a: goto 2a6
      // 28d: aload 4
      // 28f: astore 3
      // 290: aload 3
      // 291: ifnull 012
      // 294: aload 3
      // 295: invokeinterface android/database/Cursor.close ()V 1
      // 29a: goto 012
      // 29d: astore 1
      // 29e: aconst_null
      // 29f: astore 3
      // 2a0: goto 2bf
      // 2a3: astore 3
      // 2a4: aconst_null
      // 2a5: astore 1
      // 2a6: new org/litepal/exceptions/LitePalSupportException
      // 2a9: astore 4
      // 2ab: aload 4
      // 2ad: aload 3
      // 2ae: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 2b1: aload 3
      // 2b2: invokespecial org/litepal/exceptions/LitePalSupportException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2b5: aload 4
      // 2b7: athrow
      // 2b8: astore 4
      // 2ba: aload 1
      // 2bb: astore 3
      // 2bc: aload 4
      // 2be: astore 1
      // 2bf: aload 3
      // 2c0: ifnull 2c9
      // 2c3: aload 3
      // 2c4: invokeinterface android/database/Cursor.close ()V 1
      // 2c9: aload 1
      // 2ca: athrow
      // 2cb: return
   }

   private void setToModelByReflection(Object var1, Field var2, int var3, String var4, Cursor var5) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
      Class var8 = var5.getClass();
      if (!var5.isNull(var3)) {
         Object var12 = var8.getMethod(var4, int.class).invoke(var5, var3);
         Object var11;
         if (var2.getType() != boolean.class && var2.getType() != Boolean.class) {
            if (var2.getType() != char.class && var2.getType() != Character.class) {
               var11 = var12;
               if (var2.getType() == Date.class) {
                  long var6 = (Long)var12;
                  if (var6 == Long.MAX_VALUE) {
                     var11 = null;
                  } else {
                     var11 = new Date(var6);
                  }
               }
            } else {
               var11 = ((String)var12).charAt(0);
            }
         } else if ("0".equals(String.valueOf(var12))) {
            var11 = false;
         } else {
            var11 = var12;
            if ("1".equals(String.valueOf(var12))) {
               var11 = true;
            }
         }

         if (this.isCollection(var2.getType())) {
            Collection var15 = (Collection)DynamicExecutor.getField(var1, var2.getName(), var1.getClass());
            var12 = var15;
            if (var15 == null) {
               if (this.isList(var2.getType())) {
                  var12 = new ArrayList();
               } else {
                  var12 = new HashSet();
               }

               DynamicExecutor.setField(var1, var2.getName(), var12, var1.getClass());
            }

            String var16 = this.getGenericTypeName(var2);
            Object var10;
            if ("java.lang.String".equals(var16)) {
               var1 = var2.getAnnotation(Encrypt.class);
               var10 = var11;
               if (var1 != null) {
                  var10 = this.decryptValue(var1.algorithm(), var11);
               }
            } else {
               var10 = var11;
               label56:
               if (var1.getClass().getName().equals(var16)) {
                  if (!(var11 instanceof Long)) {
                     var10 = var11;
                     if (!(var11 instanceof Integer)) {
                        break label56;
                     }
                  }

                  var10 = Operator.find(var1.getClass(), (Long)var11);
               }
            }

            var12.add(var10);
         } else {
            Encrypt var17 = var2.getAnnotation(Encrypt.class);
            var12 = var11;
            if (var17 != null) {
               var12 = var11;
               if ("java.lang.String".equals(var2.getType().getName())) {
                  var12 = this.decryptValue(var17.algorithm(), var11);
               }
            }

            DynamicExecutor.setField(var1, var2.getName(), var12, var1.getClass());
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void analyzeAssociatedModels(LitePalSupport var1, Collection<AssociationsInfo> var2) {
      Exception var10000;
      label52: {
         try {
            var10 = var2.iterator();
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label52;
         }

         while (true) {
            AssociationsInfo var3;
            try {
               if (!var10.hasNext()) {
                  return;
               }

               var3 = (AssociationsInfo)var10.next();
               if (var3.getAssociationType() == 2) {
                  Many2OneAnalyzer var12 = new Many2OneAnalyzer();
                  var12.analyze(var1, var3);
                  continue;
               }
            } catch (Exception var7) {
               var10000 = var7;
               boolean var13 = false;
               break;
            }

            try {
               if (var3.getAssociationType() == 1) {
                  One2OneAnalyzer var11 = new One2OneAnalyzer();
                  var11.analyze(var1, var3);
                  continue;
               }
            } catch (Exception var6) {
               var10000 = var6;
               boolean var14 = false;
               break;
            }

            try {
               if (var3.getAssociationType() == 3) {
                  Many2ManyAnalyzer var4 = new Many2ManyAnalyzer();
                  var4.analyze(var1, var3);
               }
            } catch (Exception var5) {
               var10000 = var5;
               boolean var15 = false;
               break;
            }
         }
      }

      Exception var9 = var10000;
      throw new LitePalSupportException(var9.getMessage(), var9);
   }

   protected Object createInstanceFromClass(Class<?> var1) {
      try {
         Constructor var2 = this.findBestSuitConstructor(var1);
         return var2.newInstance(this.getConstructorParams(var1, var2));
      } catch (Exception var3) {
         throw new LitePalSupportException(var3.getMessage(), var3);
      }
   }

   protected Object decryptValue(String var1, Object var2) {
      Object var3 = var2;
      if (var1 != null) {
         var3 = var2;
         if (var2 != null) {
            var3 = var2;
            if ("AES".equalsIgnoreCase(var1)) {
               var3 = CipherUtil.aesDecrypt((String)var2);
            }
         }
      }

      return var3;
   }

   protected Object encryptValue(String var1, Object var2) {
      Object var3 = var2;
      if (var1 != null) {
         var3 = var2;
         if (var2 != null) {
            if ("AES".equalsIgnoreCase(var1)) {
               var3 = CipherUtil.aesEncrypt((String)var2);
            } else {
               var3 = var2;
               if ("MD5".equalsIgnoreCase(var1)) {
                  var3 = CipherUtil.md5Encrypt((String)var2);
               }
            }
         }
      }

      return var3;
   }

   protected Constructor<?> findBestSuitConstructor(Class<?> var1) {
      Constructor[] var13 = var1.getDeclaredConstructors();
      if (var13.length == 0) {
         StringBuilder var20 = new StringBuilder();
         var20.append(var1.getName());
         var20.append(" has no constructor. LitePal could not handle it");
         throw new LitePalSupportException(var20.toString());
      } else {
         Constructor var10 = null;
         int var3 = Integer.MAX_VALUE;
         int var8 = var13.length;
         byte var6 = 0;
         int var2 = 0;

         while (true) {
            boolean var7 = true;
            if (var2 >= var8) {
               if (var10 != null) {
                  var10.setAccessible(true);
                  return var10;
               }

               StringBuilder var15 = new StringBuilder(var1.getName());
               var15.append(" has no suited constructor to new instance. Constructors defined in class:");
               var3 = var13.length;

               for (int var16 = var6; var16 < var3; var16++) {
                  var10 = var13[var16];
                  var15.append("\n");
                  var15.append(var10.toString());
               }

               throw new LitePalSupportException(var15.toString());
            }

            Constructor var12 = var13[var2];
            Class[] var14 = var12.getParameterTypes();
            int var9 = var14.length;
            int var5 = 0;

            boolean var4;
            while (true) {
               var4 = var7;
               if (var5 >= var9) {
                  break;
               }

               Class var11 = var14[var5];
               if (var11 == var1 || var11.getName().startsWith("com.android") && var11.getName().endsWith("InstantReloadException")) {
                  var4 = false;
                  break;
               }

               var5++;
            }

            Constructor var21 = var10;
            var5 = var3;
            if (var4) {
               var21 = var10;
               var5 = var3;
               if (var14.length < var3) {
                  var5 = var14.length;
                  var21 = var12;
               }
            }

            var2++;
            var10 = var21;
            var3 = var5;
         }
      }
   }

   protected LitePalSupport getAssociatedModel(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      return (LitePalSupport)this.getFieldValue(var1, var2.getAssociateOtherModelFromSelf());
   }

   protected Collection<LitePalSupport> getAssociatedModels(LitePalSupport var1, AssociationsInfo var2) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      return (Collection<LitePalSupport>)this.getFieldValue(var1, var2.getAssociateOtherModelFromSelf());
   }

   protected Object[] getConstructorParams(Class<?> var1, Constructor<?> var2) {
      Class[] var4 = var2.getParameterTypes();
      Object[] var5 = new Object[var4.length];

      for (int var3 = 0; var3 < var4.length; var3++) {
         var5[var3] = this.getInitParamValue(var1, var4[var3]);
      }

      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected LitePalSupport getEmptyModel(LitePalSupport var1) {
      LitePalSupport var2 = this.tempEmptyModel;
      if (var2 != null) {
         return var2;
      } else {
         String var3 = null;
         String var18 = null;

         label49: {
            InstantiationException var20;
            label48: {
               label55: {
                  try {
                     var14 = var1.getClassName();
                  } catch (ClassNotFoundException var11) {
                     boolean var22 = false;
                     break label49;
                  } catch (InstantiationException var12) {
                     var20 = var12;
                     boolean var21 = false;
                     break label48;
                  } catch (Exception var13) {
                     var20 = var13;
                     boolean var10001 = false;
                     break label55;
                  }

                  var18 = var14;
                  var3 = var14;

                  LitePalSupport var4;
                  try {
                     var4 = (LitePalSupport)Class.forName(var14).newInstance();
                  } catch (ClassNotFoundException var8) {
                     boolean var25 = false;
                     break label49;
                  } catch (InstantiationException var9) {
                     var20 = var9;
                     boolean var24 = false;
                     break label48;
                  } catch (Exception var10) {
                     var20 = var10;
                     boolean var23 = false;
                     break label55;
                  }

                  var18 = var14;
                  var3 = var14;

                  try {
                     this.tempEmptyModel = var4;
                     return var4;
                  } catch (ClassNotFoundException var5) {
                     boolean var28 = false;
                     break label49;
                  } catch (InstantiationException var6) {
                     var20 = var6;
                     boolean var27 = false;
                     break label48;
                  } catch (Exception var7) {
                     var20 = var7;
                     boolean var26 = false;
                  }
               }

               Exception var15 = var20;
               throw new LitePalSupportException(var15.getMessage(), var15);
            }

            InstantiationException var16 = var20;
            StringBuilder var19 = new StringBuilder();
            var19.append(var18);
            var19.append(" needs a default constructor.");
            throw new LitePalSupportException(var19.toString(), var16);
         }

         StringBuilder var17 = new StringBuilder();
         var17.append("can not find a class named ");
         var17.append(var3);
         throw new DatabaseGenerateException(var17.toString());
      }
   }

   protected Object getFieldValue(LitePalSupport var1, Field var2) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      return this.shouldGetOrSet(var1, var2) ? DynamicExecutor.getField(var1, var2.getName(), var1.getClass()) : null;
   }

   protected List<AssociationsInfo> getForeignKeyAssociations(String var1, boolean var2) {
      if (var2) {
         this.analyzeAssociations(var1);
         return this.fkInCurrentModel;
      } else {
         return null;
      }
   }

   protected String getIntermediateTableName(LitePalSupport var1, String var2) {
      return BaseUtility.changeCase(DBUtility.getIntermediateTableName(var1.getTableName(), var2));
   }

   protected Class<?>[] getParameterTypes(Field var1, Object var2, Object[] var3) {
      Class[] var4;
      if (this.isCharType(var1)) {
         var3[1] = String.valueOf(var2);
         var4 = new Class[]{String.class, String.class};
      } else if (var1.getType().isPrimitive()) {
         var2 = new Class[]{String.class, this.getObjectType(var1.getType())};
         var4 = var2;
      } else if ("java.util.Date".equals(var1.getType().getName())) {
         var4 = new Class[]{String.class, Long.class};
      } else {
         var2 = new Class[]{String.class, var1.getType()};
         var4 = var2;
      }

      return var4;
   }

   protected String getTableName(Class<?> var1) {
      return BaseUtility.changeCase(DBUtility.getTableNameByClassName(var1.getName()));
   }

   protected String[] getWhereArgs(String... var1) {
      if (this.isAffectAllLines(var1)) {
         return null;
      } else if (var1 != null && var1.length > 1) {
         String[] var2 = new String[var1.length - 1];
         System.arraycopy(var1, 1, var2, 0, var1.length - 1);
         return var2;
      } else {
         return null;
      }
   }

   protected String getWhereClause(String... var1) {
      if (this.isAffectAllLines(var1)) {
         return null;
      } else {
         return var1 != null && var1.length > 0 ? var1[0] : null;
      }
   }

   protected String getWhereOfIdsWithOr(Collection<Long> var1) {
      StringBuilder var5 = new StringBuilder();
      Iterator var6 = var1.iterator();
      boolean var2 = false;

      while (var6.hasNext()) {
         long var3 = (Long)var6.next();
         if (var2) {
            var5.append(" or ");
         }

         var2 = true;
         var5.append("id = ");
         var5.append(var3);
      }

      return BaseUtility.changeCase(var5.toString());
   }

   protected String getWhereOfIdsWithOr(long... var1) {
      StringBuilder var7 = new StringBuilder();
      int var4 = var1.length;
      int var3 = 0;

      for (boolean var2 = false; var3 < var4; var2 = true) {
         long var5 = var1[var3];
         if (var2) {
            var7.append(" or ");
         }

         var7.append("id = ");
         var7.append(var5);
         var3++;
      }

      return BaseUtility.changeCase(var7.toString());
   }

   protected void giveBaseObjIdValue(LitePalSupport var1, long var2) throws SecurityException, NoSuchFieldException, IllegalArgumentException, IllegalAccessException {
      if (var2 > 0L) {
         DynamicExecutor.set(var1, "baseObjId", var2, LitePalSupport.class);
      }
   }

   protected boolean isAffectAllLines(Object... var1) {
      boolean var2;
      if (var1 != null && var1.length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected String makeGetterMethodName(Field var1) {
      String var3 = var1.getName();
      String var2;
      String var4;
      if (this.isPrimitiveBooleanType(var1)) {
         var4 = var3;
         if (var3.matches("^is[A-Z]{1}.*$")) {
            var4 = var3.substring(2);
         }

         var2 = "is";
      } else {
         var2 = "get";
         var4 = var3;
      }

      if (var4.matches("^[a-z]{1}[A-Z]{1}.*")) {
         StringBuilder var6 = new StringBuilder();
         var6.append(var2);
         var6.append(var4);
         return var6.toString();
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(BaseUtility.capitalize(var4));
         return var5.toString();
      }
   }

   protected String makeSetterMethodName(Field var1) {
      String var3;
      if (this.isPrimitiveBooleanType(var1) && var1.getName().matches("^is[A-Z]{1}.*$")) {
         StringBuilder var5 = new StringBuilder();
         var5.append("set");
         var5.append(var1.getName().substring(2));
         var3 = var5.toString();
      } else if (var1.getName().matches("^[a-z]{1}[A-Z]{1}.*")) {
         StringBuilder var2 = new StringBuilder();
         var2.append("set");
         var2.append(var1.getName());
         var3 = var2.toString();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("set");
         var4.append(BaseUtility.capitalize(var1.getName()));
         var3 = var4.toString();
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected <T> T mathQuery(String var1, String[] var2, String[] var3, Class<T> var4) {
      BaseUtility.checkConditionsCorrect(var3);
      Cursor var5 = null;
      Object var6 = null;
      Object var7 = null;

      label284: {
         label279: {
            Throwable var10000;
            label285: {
               label286: {
                  label276: {
                     try {
                        try {
                           var50 = this.mDatabase.query(var1, var2, this.getWhereClause(var3), this.getWhereArgs(var3), null, null, null);
                           break label276;
                        } catch (Exception var48) {
                           var52 = var48;
                        }
                     } catch (Throwable var49) {
                        var10000 = var49;
                        boolean var10001 = false;
                        break label285;
                     }

                     var50 = (Cursor)var6;
                     break label286;
                  }

                  var53 = var7;

                  try {
                     try {
                        if (var50.moveToFirst()) {
                           var53 = var50.getClass().getMethod(this.genGetColumnMethod(var4), int.class).invoke(var50, 0);
                        }
                        break label284;
                     } catch (Exception var44) {
                        var52 = var44;
                     }
                  } catch (Throwable var45) {
                     var5 = var50;
                     var51 = var45;
                     break label279;
                  }
               }

               var5 = var50;

               try {
                  var54 = new LitePalSupportException;
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var55 = false;
                  break label285;
               }

               var5 = var50;

               try {
                  var54./* $VF: Unable to resugar constructor */<init>(var52.getMessage(), var52);
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var56 = false;
                  break label285;
               }

               var5 = var50;

               label257:
               try {
                  throw var54;
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var57 = false;
                  break label257;
               }
            }

            var51 = var10000;
         }

         if (var5 != null) {
            var5.close();
         }

         throw var51;
      }

      if (var50 != null) {
         var50.close();
      }

      return (T)var53;
   }

   protected void putContentValuesForSave(LitePalSupport var1, Field var2, ContentValues var3) throws SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      Object var8 = this.getFieldValue(var1, var2);
      Column var6 = (Column)var8;
      if ("java.util.Date".equals(var2.getType().getName())) {
         if (var8 != null) {
            var6 = ((Date)var8).getTime();
         } else {
            var6 = var2.getAnnotation(Column.class);
            Object var7 = var8;
            if (var6 != null) {
               String var13 = var6.defaultValue();
               var7 = var8;
               label31:
               if (!var13.isEmpty()) {
                  long var4;
                  try {
                     var4 = Long.parseLong(var13);
                  } catch (NumberFormatException var9) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append(var2);
                     var14.append(" in ");
                     var14.append(var1.getClass());
                     var14.append(" with invalid defaultValue. So we use null instead");
                     Log.w("DataHandler", var14.toString());
                     var7 = var8;
                     break label31;
                  }

                  var7 = var4;
               }
            }

            var6 = (Column)var7;
            if (var7 == null) {
               var6 = Long.MAX_VALUE;
            }
         }
      }

      if (var6 != null) {
         Encrypt var16 = var2.getAnnotation(Encrypt.class);
         Object var10 = var6;
         if (var16 != null) {
            var10 = var6;
            if ("java.lang.String".equals(var2.getType().getName())) {
               var10 = this.encryptValue(var16.algorithm(), var6);
            }
         }

         Object[] var15 = new Object[]{BaseUtility.changeCase(DBUtility.convertToValidColumnName(var2.getName())), var10};
         var10 = this.getParameterTypes(var2, var10, var15);
         DynamicExecutor.send(var3, "put", var15, var3.getClass(), (Class<?>[])var10);
      }
   }

   protected void putContentValuesForUpdate(LitePalSupport var1, Field var2, ContentValues var3) throws SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      Object var4 = this.getFieldValue(var1, var2);
      Object var6 = var4;
      if ("java.util.Date".equals(var2.getType().getName())) {
         if (var4 != null) {
            var6 = ((Date)var4).getTime();
         } else {
            var6 = Long.MAX_VALUE;
         }
      }

      Encrypt var5 = var2.getAnnotation(Encrypt.class);
      var4 = var6;
      if (var5 != null) {
         var4 = var6;
         if ("java.lang.String".equals(var2.getType().getName())) {
            var4 = this.encryptValue(var5.algorithm(), var6);
         }
      }

      var6 = new Object[]{BaseUtility.changeCase(DBUtility.convertToValidColumnName(var2.getName())), var4};
      Class[] var8 = this.getParameterTypes(var2, var4, (Object[])var6);
      DynamicExecutor.send(var3, "put", (Object[])var6, var3.getClass(), var8);
   }

   protected void putFieldsValue(LitePalSupport var1, List<Field> var2, ContentValues var3) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      for (Field var5 : var2) {
         if (!this.isIdColumn(var5.getName())) {
            this.putFieldsValueDependsOnSaveOrUpdate(var1, var5, var3);
         }
      }
   }

   protected <T> List<T> query(
      Class<T> param1,
      String[] param2,
      String param3,
      String[] param4,
      String param5,
      String param6,
      String param7,
      String param8,
      List<AssociationsInfo> param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/ArrayList
      // 003: dup
      // 004: invokespecial java/util/ArrayList.<init> ()V
      // 007: astore 16
      // 009: aconst_null
      // 00a: astore 13
      // 00c: aconst_null
      // 00d: astore 12
      // 00f: aload 12
      // 011: astore 10
      // 013: aload 13
      // 015: astore 11
      // 017: aload 0
      // 018: aload 1
      // 019: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 01c: invokevirtual org/litepal/crud/DataHandler.getSupportedFields (Ljava/lang/String;)Ljava/util/List;
      // 01f: astore 15
      // 021: aload 12
      // 023: astore 10
      // 025: aload 13
      // 027: astore 11
      // 029: aload 0
      // 02a: aload 1
      // 02b: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 02e: invokevirtual org/litepal/crud/DataHandler.getSupportedGenericFields (Ljava/lang/String;)Ljava/util/List;
      // 031: astore 14
      // 033: aload 12
      // 035: astore 10
      // 037: aload 13
      // 039: astore 11
      // 03b: aload 0
      // 03c: aload 2
      // 03d: aload 14
      // 03f: aload 9
      // 041: invokespecial org/litepal/crud/DataHandler.getCustomizedColumns ([Ljava/lang/String;Ljava/util/List;Ljava/util/List;)[Ljava/lang/String;
      // 044: invokestatic org/litepal/util/DBUtility.convertSelectClauseToValidNames ([Ljava/lang/String;)[Ljava/lang/String;
      // 047: astore 2
      // 048: aload 12
      // 04a: astore 10
      // 04c: aload 13
      // 04e: astore 11
      // 050: aload 0
      // 051: aload 1
      // 052: invokevirtual org/litepal/crud/DataHandler.getTableName (Ljava/lang/Class;)Ljava/lang/String;
      // 055: astore 17
      // 057: aload 12
      // 059: astore 10
      // 05b: aload 13
      // 05d: astore 11
      // 05f: aload 0
      // 060: getfield org/litepal/crud/DataHandler.mDatabase Landroid/database/sqlite/SQLiteDatabase;
      // 063: aload 17
      // 065: aload 2
      // 066: aload 3
      // 067: aload 4
      // 069: aload 5
      // 06b: aload 6
      // 06d: aload 7
      // 06f: aload 8
      // 071: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 074: astore 2
      // 075: aload 2
      // 076: astore 10
      // 078: aload 2
      // 079: astore 11
      // 07b: aload 2
      // 07c: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 081: ifeq 145
      // 084: aload 2
      // 085: astore 10
      // 087: aload 2
      // 088: astore 11
      // 08a: new android/util/SparseArray
      // 08d: astore 5
      // 08f: aload 2
      // 090: astore 10
      // 092: aload 2
      // 093: astore 11
      // 095: aload 5
      // 097: invokespecial android/util/SparseArray.<init> ()V
      // 09a: aload 2
      // 09b: astore 10
      // 09d: aload 2
      // 09e: astore 11
      // 0a0: new java/util/HashMap
      // 0a3: astore 4
      // 0a5: aload 2
      // 0a6: astore 10
      // 0a8: aload 2
      // 0a9: astore 11
      // 0ab: aload 4
      // 0ad: invokespecial java/util/HashMap.<init> ()V
      // 0b0: aload 2
      // 0b1: astore 10
      // 0b3: aload 2
      // 0b4: astore 11
      // 0b6: aload 0
      // 0b7: aload 1
      // 0b8: invokevirtual org/litepal/crud/DataHandler.createInstanceFromClass (Ljava/lang/Class;)Ljava/lang/Object;
      // 0bb: astore 3
      // 0bc: aload 2
      // 0bd: astore 10
      // 0bf: aload 2
      // 0c0: astore 11
      // 0c2: aload 0
      // 0c3: aload 3
      // 0c4: checkcast org/litepal/crud/LitePalSupport
      // 0c7: aload 2
      // 0c8: aload 2
      // 0c9: ldc "id"
      // 0cb: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0d0: invokeinterface android/database/Cursor.getLong (I)J 2
      // 0d5: invokevirtual org/litepal/crud/DataHandler.giveBaseObjIdValue (Lorg/litepal/crud/LitePalSupport;J)V
      // 0d8: aload 2
      // 0d9: astore 10
      // 0db: aload 2
      // 0dc: astore 11
      // 0de: aload 0
      // 0df: aload 3
      // 0e0: aload 15
      // 0e2: aload 9
      // 0e4: aload 2
      // 0e5: aload 5
      // 0e7: invokevirtual org/litepal/crud/DataHandler.setValueToModel (Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Landroid/database/Cursor;Landroid/util/SparseArray;)V
      // 0ea: aload 2
      // 0eb: astore 10
      // 0ed: aload 2
      // 0ee: astore 11
      // 0f0: aload 0
      // 0f1: aload 3
      // 0f2: checkcast org/litepal/crud/LitePalSupport
      // 0f5: aload 14
      // 0f7: aload 4
      // 0f9: invokevirtual org/litepal/crud/DataHandler.setGenericValueToModel (Lorg/litepal/crud/LitePalSupport;Ljava/util/List;Ljava/util/Map;)V
      // 0fc: aload 9
      // 0fe: ifnull 10f
      // 101: aload 2
      // 102: astore 10
      // 104: aload 2
      // 105: astore 11
      // 107: aload 0
      // 108: aload 3
      // 109: checkcast org/litepal/crud/LitePalSupport
      // 10c: invokespecial org/litepal/crud/DataHandler.setAssociatedModel (Lorg/litepal/crud/LitePalSupport;)V
      // 10f: aload 2
      // 110: astore 10
      // 112: aload 2
      // 113: astore 11
      // 115: aload 16
      // 117: aload 3
      // 118: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 11d: pop
      // 11e: aload 2
      // 11f: astore 10
      // 121: aload 2
      // 122: astore 11
      // 124: aload 2
      // 125: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 12a: ifne 0b0
      // 12d: aload 2
      // 12e: astore 10
      // 130: aload 2
      // 131: astore 11
      // 133: aload 5
      // 135: invokevirtual android/util/SparseArray.clear ()V
      // 138: aload 2
      // 139: astore 10
      // 13b: aload 2
      // 13c: astore 11
      // 13e: aload 4
      // 140: invokeinterface java/util/Map.clear ()V 1
      // 145: aload 2
      // 146: ifnull 14f
      // 149: aload 2
      // 14a: invokeinterface android/database/Cursor.close ()V 1
      // 14f: aload 16
      // 151: areturn
      // 152: astore 1
      // 153: goto 172
      // 156: astore 1
      // 157: aload 11
      // 159: astore 10
      // 15b: new org/litepal/exceptions/LitePalSupportException
      // 15e: astore 2
      // 15f: aload 11
      // 161: astore 10
      // 163: aload 2
      // 164: aload 1
      // 165: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 168: aload 1
      // 169: invokespecial org/litepal/exceptions/LitePalSupportException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 16c: aload 11
      // 16e: astore 10
      // 170: aload 2
      // 171: athrow
      // 172: aload 10
      // 174: ifnull 17e
      // 177: aload 10
      // 179: invokeinterface android/database/Cursor.close ()V 1
      // 17e: aload 1
      // 17f: athrow
   }

   protected void setFieldValue(LitePalSupport var1, Field var2, Object var3) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      if (this.shouldGetOrSet(var1, var2)) {
         DynamicExecutor.setField(var1, var2.getName(), var3, var1.getClass());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void setGenericValueToModel(LitePalSupport var1, List<Field> var2, Map<Field, GenericModel> var3) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      for (Field var12 : var2) {
         Object var10 = null;
         GenericModel var6 = (GenericModel)var3.get(var12);
         String var7;
         String var8;
         String var47;
         String var49;
         if (var6 == null) {
            String var45 = this.getGenericTypeName(var12);
            String var46;
            String var48;
            if (var1.getClassName().equals(var45)) {
               var48 = DBUtility.getM2MSelfRefColumnName(var12);
               var46 = "getLong";
            } else {
               var48 = DBUtility.convertToValidColumnName(var12.getName());
               var46 = this.genGetColumnMethod(var12);
            }

            var8 = DBUtility.getGenericTableName(var1.getClassName(), var12.getName());
            var7 = DBUtility.getGenericValueIdColumnName(var1.getClassName());
            GenericModel var9 = new GenericModel();
            var9.setTableName(var8);
            var9.setValueColumnName(var48);
            var9.setValueIdColumnName(var7);
            var9.setGetMethodName(var46);
            var3.put(var12, var9);
            var47 = var48;
            var49 = var46;
         } else {
            var8 = var6.getTableName();
            var47 = var6.getValueColumnName();
            var7 = var6.getValueIdColumnName();
            var49 = var6.getGetMethodName();
         }

         try {
            SQLiteDatabase var52 = this.mDatabase;
            StringBuilder var13 = new StringBuilder();
            var13.append(var7);
            var13.append(" = ?");
            var50 = var52.query(var8, null, var13.toString(), new String[]{String.valueOf(var1.getBaseObjId())}, null, null, null);
         } finally {
            ;
         }

         label270: {
            Throwable var10000;
            label263: {
               try {
                  if (!var50.moveToFirst()) {
                     break label270;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var10001 = false;
                  break label263;
               }

               while (true) {
                  int var4;
                  try {
                     var4 = var50.getColumnIndex(BaseUtility.changeCase(var47));
                  } catch (Throwable var42) {
                     var10000 = var42;
                     boolean var53 = false;
                     break;
                  }

                  if (var4 != -1) {
                     try {
                        this.setToModelByReflection(var1, var12, var4, var49, var50);
                     } catch (Throwable var41) {
                        var10000 = var41;
                        boolean var54 = false;
                        break;
                     }
                  }

                  boolean var5;
                  try {
                     var5 = var50.moveToNext();
                  } catch (Throwable var40) {
                     var10000 = var40;
                     boolean var55 = false;
                     break;
                  }

                  if (!var5) {
                     break label270;
                  }
               }
            }

            Throwable var44 = var10000;
            if (var50 != null) {
               var50.close();
            }

            throw var44;
         }

         if (var50 != null) {
            var50.close();
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected void setValueToModel(Object var1, List<Field> var2, List<AssociationsInfo> var3, Cursor var4, SparseArray<DataHandler.QueryInfoCache> var5) throws SecurityException, IllegalArgumentException, NoSuchMethodException, IllegalAccessException, InvocationTargetException {
      int var7 = var5.size();
      if (var7 > 0) {
         for (int var6 = 0; var6 < var7; var6++) {
            int var8 = var5.keyAt(var6);
            DataHandler.QueryInfoCache var16 = (DataHandler.QueryInfoCache)var5.get(var8);
            this.setToModelByReflection(var1, var16.field, var8, var16.getMethodName, var4);
         }
      } else {
         for (Field var12 : var2) {
            String var11 = this.genGetColumnMethod(var12);
            String var17;
            if (this.isIdColumn(var12.getName())) {
               var17 = "id";
            } else {
               var17 = DBUtility.convertToValidColumnName(var12.getName());
            }

            int var23 = var4.getColumnIndex(BaseUtility.changeCase(var17));
            if (var23 != -1) {
               this.setToModelByReflection(var1, var12, var23, var11, var4);
               DataHandler.QueryInfoCache var18 = new DataHandler.QueryInfoCache();
               var18.getMethodName = var11;
               var18.field = var12;
               var5.put(var23, var18);
            }
         }
      }

      if (var3 != null) {
         for (AssociationsInfo var20 : var3) {
            int var24 = var4.getColumnIndex(this.getForeignKeyColumnName(DBUtility.getTableNameByClassName(var20.getAssociatedClassName())));
            if (var24 != -1) {
               long var9 = var4.getLong(var24);

               ClassNotFoundException var10000;
               label71: {
                  try {
                     var22 = Operator.find((Class<LitePalSupport>)Class.forName(var20.getAssociatedClassName()), var9);
                  } catch (ClassNotFoundException var15) {
                     var10000 = var15;
                     boolean var10001 = false;
                     break label71;
                  }

                  if (var22 == null) {
                     continue;
                  }

                  try {
                     this.setFieldValue((LitePalSupport)var1, var20.getAssociateOtherModelFromSelf(), var22);
                     continue;
                  } catch (ClassNotFoundException var14) {
                     var10000 = var14;
                     boolean var25 = false;
                  }
               }

               ClassNotFoundException var21 = var10000;
               var21.printStackTrace();
            }
         }
      }
   }

   protected boolean shouldGetOrSet(LitePalSupport var1, Field var2) {
      boolean var3;
      if (var1 != null && var2 != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   static class QueryInfoCache {
      Field field;
      String getMethodName;
   }
}

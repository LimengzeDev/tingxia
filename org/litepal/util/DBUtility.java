package org.litepal.util;

import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.util.Pair;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.litepal.tablemanager.model.TableModel;

public class DBUtility {
   private static final String KEYWORDS_COLUMN_SUFFIX = "_lpcolumn";
   private static final String REG_COLLECTION = "\\s+(not\\s+)?(in)\\s*\\(";
   private static final String REG_FUZZY = "\\s+(not\\s+)?(like|between)\\s+";
   private static final String REG_OPERATOR = "\\s*(=|!=|<>|<|>)";
   private static final String SQLITE_KEYWORDS = ",abort,add,after,all,alter,and,as,asc,autoincrement,before,begin,between,by,cascade,check,collate,column,commit,conflict,constraint,create,cross,database,deferrable,deferred,delete,desc,distinct,drop,each,end,escape,except,exclusive,exists,foreign,from,glob,group,having,in,index,inner,insert,intersect,into,is,isnull,join,like,limit,match,natural,not,notnull,null,of,offset,on,or,order,outer,plan,pragma,primary,query,raise,references,regexp,reindex,release,rename,replace,restrict,right,rollback,row,savepoint,select,set,table,temp,temporary,then,to,transaction,trigger,union,unique,update,using,vacuum,values,view,virtual,when,where,";
   private static final String TAG = "DBUtility";

   private DBUtility() {
   }

   public static String convertOrderByClauseToValidName(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return null;
      } else {
         var0 = var0.trim().toLowerCase(Locale.US);
         if (var0.contains(",")) {
            String[] var7 = var0.split(",");
            StringBuilder var5 = new StringBuilder();
            int var3 = var7.length;
            int var2 = 0;

            for (boolean var1 = false; var2 < var3; var1 = true) {
               String var4 = var7[var2];
               if (var1) {
                  var5.append(",");
               }

               var5.append(convertOrderByItem(var4));
               var2++;
            }

            var0 = var5.toString();
         } else {
            var0 = convertOrderByItem(var0);
         }

         return var0;
      }
   }

   private static String convertOrderByItem(String var0) {
      boolean var1 = var0.endsWith("asc");
      String var3 = "";
      String var2;
      if (var1) {
         var2 = var0.replace("asc", "").trim();
         var3 = " asc";
      } else {
         var2 = var0;
         if (var0.endsWith("desc")) {
            var2 = var0.replace("desc", "").trim();
            var3 = " desc";
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(convertToValidColumnName(var2));
      var4.append(var3);
      return var4.toString();
   }

   public static String[] convertSelectClauseToValidNames(String[] var0) {
      if (var0 != null && var0.length > 0) {
         String[] var2 = new String[var0.length];

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2[var1] = convertToValidColumnName(var0[var1]);
         }

         return var2;
      } else {
         return null;
      }
   }

   public static String convertToValidColumnName(String var0) {
      String var1 = var0;
      if (isFieldNameConflictWithSQLiteKeywords(var0)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append("_lpcolumn");
         var1 = var2.toString();
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String convertWhereClauseToColumnName(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         Exception var10000;
         label34: {
            Matcher var1;
            StringBuffer var2;
            try {
               var2 = new StringBuffer();
               var1 = Pattern.compile("(\\w+\\s*(=|!=|<>|<|>)|\\w+\\s+(not\\s+)?(like|between)\\s+|\\w+\\s+(not\\s+)?(in)\\s*\\()").matcher(var0);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label34;
            }

            while (true) {
               try {
                  if (var1.find()) {
                     String var3 = var1.group();
                     String var4 = var3.replaceAll("(\\s*(=|!=|<>|<|>)|\\s+(not\\s+)?(like|between)\\s+|\\s+(not\\s+)?(in)\\s*\\()", "");
                     var3 = var3.replace(var4, "");
                     var4 = convertToValidColumnName(var4);
                     StringBuilder var5 = new StringBuilder();
                     var5.append(var4);
                     var5.append(var3);
                     var1.appendReplacement(var2, var5.toString());
                     continue;
                  }
               } catch (Exception var8) {
                  var10000 = var8;
                  boolean var12 = false;
                  break;
               }

               try {
                  var1.appendTail(var2);
                  return var2.toString();
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var13 = false;
                  break;
               }
            }
         }

         Exception var9 = var10000;
         var9.printStackTrace();
      }

      return var0;
   }

   public static List<String> findAllTableNames(SQLiteDatabase param0) {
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
      // 07: astore 4
      // 09: aconst_null
      // 0a: astore 3
      // 0b: aconst_null
      // 0c: astore 2
      // 0d: aload 0
      // 0e: ldc "select * from sqlite_master where type = ?"
      // 10: bipush 1
      // 11: anewarray 38
      // 14: dup
      // 15: bipush 0
      // 16: ldc "table"
      // 18: aastore
      // 19: invokevirtual android/database/sqlite/SQLiteDatabase.rawQuery (Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
      // 1c: astore 0
      // 1d: aload 0
      // 1e: astore 2
      // 1f: aload 0
      // 20: astore 3
      // 21: aload 0
      // 22: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 27: ifeq 6b
      // 2a: aload 0
      // 2b: astore 2
      // 2c: aload 0
      // 2d: astore 3
      // 2e: aload 0
      // 2f: aload 0
      // 30: ldc "tbl_name"
      // 32: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 37: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 3c: astore 5
      // 3e: aload 0
      // 3f: astore 2
      // 40: aload 0
      // 41: astore 3
      // 42: aload 4
      // 44: aload 5
      // 46: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 4b: ifne 5c
      // 4e: aload 0
      // 4f: astore 2
      // 50: aload 0
      // 51: astore 3
      // 52: aload 4
      // 54: aload 5
      // 56: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 5b: pop
      // 5c: aload 0
      // 5d: astore 2
      // 5e: aload 0
      // 5f: astore 3
      // 60: aload 0
      // 61: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 66: istore 1
      // 67: iload 1
      // 68: ifne 2a
      // 6b: aload 0
      // 6c: ifnull 75
      // 6f: aload 0
      // 70: invokeinterface android/database/Cursor.close ()V 1
      // 75: aload 4
      // 77: areturn
      // 78: astore 0
      // 79: goto 9a
      // 7c: astore 0
      // 7d: aload 3
      // 7e: astore 2
      // 7f: aload 0
      // 80: invokevirtual java/lang/Exception.printStackTrace ()V
      // 83: aload 3
      // 84: astore 2
      // 85: new org/litepal/exceptions/DatabaseGenerateException
      // 88: astore 4
      // 8a: aload 3
      // 8b: astore 2
      // 8c: aload 4
      // 8e: aload 0
      // 8f: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 92: invokespecial org/litepal/exceptions/DatabaseGenerateException.<init> (Ljava/lang/String;)V
      // 95: aload 3
      // 96: astore 2
      // 97: aload 4
      // 99: athrow
      // 9a: aload 2
      // 9b: ifnull a4
      // 9e: aload 2
      // 9f: invokeinterface android/database/Cursor.close ()V 1
      // a4: aload 0
      // a5: athrow
   }

   public static Pair<Set<String>, Set<String>> findIndexedColumns(String param0, SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/util/HashSet
      // 003: dup
      // 004: invokespecial java/util/HashSet.<init> ()V
      // 007: astore 9
      // 009: new java/util/HashSet
      // 00c: dup
      // 00d: invokespecial java/util/HashSet.<init> ()V
      // 010: astore 10
      // 012: aconst_null
      // 013: astore 6
      // 015: aconst_null
      // 016: astore 5
      // 018: aconst_null
      // 019: astore 7
      // 01b: new java/lang/StringBuilder
      // 01e: astore 8
      // 020: aload 8
      // 022: invokespecial java/lang/StringBuilder.<init> ()V
      // 025: aload 8
      // 027: ldc "pragma index_list("
      // 029: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02c: pop
      // 02d: aload 8
      // 02f: aload 0
      // 030: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 033: pop
      // 034: aload 8
      // 036: ldc ")"
      // 038: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03b: pop
      // 03c: aload 1
      // 03d: aload 8
      // 03f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 042: aconst_null
      // 043: invokevirtual android/database/sqlite/SQLiteDatabase.rawQuery (Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
      // 046: astore 8
      // 048: aload 8
      // 04a: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 04f: istore 4
      // 051: aload 7
      // 053: astore 0
      // 054: iload 4
      // 056: ifeq 16b
      // 059: aconst_null
      // 05a: astore 0
      // 05b: aload 0
      // 05c: astore 7
      // 05e: aload 0
      // 05f: astore 6
      // 061: aload 8
      // 063: aload 8
      // 065: ldc "unique"
      // 067: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 06c: invokeinterface android/database/Cursor.getInt (I)I 2
      // 071: istore 3
      // 072: bipush 1
      // 073: istore 2
      // 074: iload 3
      // 075: bipush 1
      // 076: if_icmpne 07c
      // 079: goto 07e
      // 07c: bipush 0
      // 07d: istore 2
      // 07e: aload 0
      // 07f: astore 7
      // 081: aload 0
      // 082: astore 6
      // 084: aload 8
      // 086: aload 8
      // 088: ldc "name"
      // 08a: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 08f: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 094: astore 11
      // 096: aload 0
      // 097: astore 7
      // 099: aload 0
      // 09a: astore 6
      // 09c: new java/lang/StringBuilder
      // 09f: astore 5
      // 0a1: aload 0
      // 0a2: astore 7
      // 0a4: aload 0
      // 0a5: astore 6
      // 0a7: aload 5
      // 0a9: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ac: aload 0
      // 0ad: astore 7
      // 0af: aload 0
      // 0b0: astore 6
      // 0b2: aload 5
      // 0b4: ldc "pragma index_info("
      // 0b6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b9: pop
      // 0ba: aload 0
      // 0bb: astore 7
      // 0bd: aload 0
      // 0be: astore 6
      // 0c0: aload 5
      // 0c2: aload 11
      // 0c4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c7: pop
      // 0c8: aload 0
      // 0c9: astore 7
      // 0cb: aload 0
      // 0cc: astore 6
      // 0ce: aload 5
      // 0d0: ldc ")"
      // 0d2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d5: pop
      // 0d6: aload 0
      // 0d7: astore 7
      // 0d9: aload 0
      // 0da: astore 6
      // 0dc: aload 1
      // 0dd: aload 5
      // 0df: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e2: aconst_null
      // 0e3: invokevirtual android/database/sqlite/SQLiteDatabase.rawQuery (Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
      // 0e6: astore 5
      // 0e8: aload 5
      // 0ea: astore 7
      // 0ec: aload 5
      // 0ee: astore 6
      // 0f0: aload 5
      // 0f2: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 0f7: ifeq 13c
      // 0fa: aload 5
      // 0fc: astore 7
      // 0fe: aload 5
      // 100: astore 6
      // 102: aload 5
      // 104: aload 5
      // 106: ldc "name"
      // 108: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 10d: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 112: astore 0
      // 113: iload 2
      // 114: ifeq 12b
      // 117: aload 5
      // 119: astore 7
      // 11b: aload 5
      // 11d: astore 6
      // 11f: aload 10
      // 121: aload 0
      // 122: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 127: pop
      // 128: goto 13c
      // 12b: aload 5
      // 12d: astore 7
      // 12f: aload 5
      // 131: astore 6
      // 133: aload 9
      // 135: aload 0
      // 136: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 13b: pop
      // 13c: aload 5
      // 13e: astore 7
      // 140: aload 5
      // 142: astore 6
      // 144: aload 8
      // 146: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 14b: istore 4
      // 14d: aload 5
      // 14f: astore 0
      // 150: iload 4
      // 152: ifne 05b
      // 155: aload 5
      // 157: astore 0
      // 158: goto 16b
      // 15b: astore 0
      // 15c: aload 7
      // 15e: astore 5
      // 160: goto 191
      // 163: astore 5
      // 165: aload 6
      // 167: astore 1
      // 168: goto 19e
      // 16b: aload 8
      // 16d: ifnull 177
      // 170: aload 8
      // 172: invokeinterface android/database/Cursor.close ()V 1
      // 177: aload 0
      // 178: ifnull 181
      // 17b: aload 0
      // 17c: invokeinterface android/database/Cursor.close ()V 1
      // 181: new android/util/Pair
      // 184: dup
      // 185: aload 9
      // 187: aload 10
      // 189: invokespecial android/util/Pair.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 18c: areturn
      // 18d: astore 0
      // 18e: aconst_null
      // 18f: astore 5
      // 191: aload 8
      // 193: astore 1
      // 194: aload 0
      // 195: astore 6
      // 197: goto 1d6
      // 19a: astore 5
      // 19c: aconst_null
      // 19d: astore 1
      // 19e: aload 8
      // 1a0: astore 0
      // 1a1: goto 1b8
      // 1a4: astore 6
      // 1a6: aconst_null
      // 1a7: astore 0
      // 1a8: aload 5
      // 1aa: astore 1
      // 1ab: aload 0
      // 1ac: astore 5
      // 1ae: goto 1d6
      // 1b1: astore 5
      // 1b3: aconst_null
      // 1b4: astore 1
      // 1b5: aload 6
      // 1b7: astore 0
      // 1b8: aload 5
      // 1ba: invokevirtual java/lang/Exception.printStackTrace ()V
      // 1bd: new org/litepal/exceptions/DatabaseGenerateException
      // 1c0: astore 6
      // 1c2: aload 6
      // 1c4: aload 5
      // 1c6: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 1c9: invokespecial org/litepal/exceptions/DatabaseGenerateException.<init> (Ljava/lang/String;)V
      // 1cc: aload 6
      // 1ce: athrow
      // 1cf: astore 6
      // 1d1: aload 1
      // 1d2: astore 5
      // 1d4: aload 0
      // 1d5: astore 1
      // 1d6: aload 1
      // 1d7: ifnull 1e0
      // 1da: aload 1
      // 1db: invokeinterface android/database/Cursor.close ()V 1
      // 1e0: aload 5
      // 1e2: ifnull 1ec
      // 1e5: aload 5
      // 1e7: invokeinterface android/database/Cursor.close ()V 1
      // 1ec: aload 6
      // 1ee: athrow
   }

   public static TableModel findPragmaTableInfo(String param0, SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: aload 1
      // 002: invokestatic org/litepal/util/DBUtility.isTableExists (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)Z
      // 005: ifeq 1c5
      // 008: aload 0
      // 009: aload 1
      // 00a: invokestatic org/litepal/util/DBUtility.findIndexedColumns (Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase;)Landroid/util/Pair;
      // 00d: astore 6
      // 00f: aload 6
      // 011: getfield android/util/Pair.first Ljava/lang/Object;
      // 014: checkcast java/util/Set
      // 017: astore 8
      // 019: aload 6
      // 01b: getfield android/util/Pair.second Ljava/lang/Object;
      // 01e: checkcast java/util/Set
      // 021: astore 10
      // 023: new org/litepal/tablemanager/model/TableModel
      // 026: dup
      // 027: invokespecial org/litepal/tablemanager/model/TableModel.<init> ()V
      // 02a: astore 9
      // 02c: aload 9
      // 02e: aload 0
      // 02f: invokevirtual org/litepal/tablemanager/model/TableModel.setTableName (Ljava/lang/String;)V
      // 032: new java/lang/StringBuilder
      // 035: dup
      // 036: invokespecial java/lang/StringBuilder.<init> ()V
      // 039: astore 6
      // 03b: aload 6
      // 03d: ldc "pragma table_info("
      // 03f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 042: pop
      // 043: aload 6
      // 045: aload 0
      // 046: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 049: pop
      // 04a: aload 6
      // 04c: ldc ")"
      // 04e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 051: pop
      // 052: aload 6
      // 054: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 057: astore 7
      // 059: aconst_null
      // 05a: astore 6
      // 05c: aconst_null
      // 05d: astore 0
      // 05e: aload 1
      // 05f: aload 7
      // 061: aconst_null
      // 062: invokevirtual android/database/sqlite/SQLiteDatabase.rawQuery (Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
      // 065: astore 1
      // 066: aload 1
      // 067: astore 0
      // 068: aload 1
      // 069: astore 6
      // 06b: aload 1
      // 06c: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 071: ifeq 186
      // 074: aload 1
      // 075: astore 0
      // 076: aload 1
      // 077: astore 6
      // 079: new org/litepal/tablemanager/model/ColumnModel
      // 07c: astore 11
      // 07e: aload 1
      // 07f: astore 0
      // 080: aload 1
      // 081: astore 6
      // 083: aload 11
      // 085: invokespecial org/litepal/tablemanager/model/ColumnModel.<init> ()V
      // 088: aload 1
      // 089: astore 0
      // 08a: aload 1
      // 08b: astore 6
      // 08d: aload 1
      // 08e: aload 1
      // 08f: ldc "name"
      // 091: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 096: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 09b: astore 7
      // 09d: aload 1
      // 09e: astore 0
      // 09f: aload 1
      // 0a0: astore 6
      // 0a2: aload 1
      // 0a3: aload 1
      // 0a4: ldc "type"
      // 0a6: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0ab: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0b0: astore 13
      // 0b2: aload 1
      // 0b3: astore 0
      // 0b4: aload 1
      // 0b5: astore 6
      // 0b7: aload 1
      // 0b8: aload 1
      // 0b9: ldc_w "notnull"
      // 0bc: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0c1: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0c6: istore 2
      // 0c7: bipush 1
      // 0c8: istore 3
      // 0c9: iload 2
      // 0ca: bipush 1
      // 0cb: if_icmpeq 0d1
      // 0ce: goto 0d3
      // 0d1: bipush 0
      // 0d2: istore 3
      // 0d3: aload 1
      // 0d4: astore 0
      // 0d5: aload 1
      // 0d6: astore 6
      // 0d8: aload 10
      // 0da: aload 7
      // 0dc: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0e1: istore 4
      // 0e3: aload 1
      // 0e4: astore 0
      // 0e5: aload 1
      // 0e6: astore 6
      // 0e8: aload 8
      // 0ea: aload 7
      // 0ec: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 0f1: istore 5
      // 0f3: aload 1
      // 0f4: astore 0
      // 0f5: aload 1
      // 0f6: astore 6
      // 0f8: aload 1
      // 0f9: aload 1
      // 0fa: ldc_w "dflt_value"
      // 0fd: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 102: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 107: astore 12
      // 109: aload 1
      // 10a: astore 0
      // 10b: aload 1
      // 10c: astore 6
      // 10e: aload 11
      // 110: aload 7
      // 112: invokevirtual org/litepal/tablemanager/model/ColumnModel.setColumnName (Ljava/lang/String;)V
      // 115: aload 1
      // 116: astore 0
      // 117: aload 1
      // 118: astore 6
      // 11a: aload 11
      // 11c: aload 13
      // 11e: invokevirtual org/litepal/tablemanager/model/ColumnModel.setColumnType (Ljava/lang/String;)V
      // 121: aload 1
      // 122: astore 0
      // 123: aload 1
      // 124: astore 6
      // 126: aload 11
      // 128: iload 3
      // 129: invokevirtual org/litepal/tablemanager/model/ColumnModel.setNullable (Z)V
      // 12c: aload 1
      // 12d: astore 0
      // 12e: aload 1
      // 12f: astore 6
      // 131: aload 11
      // 133: iload 4
      // 135: invokevirtual org/litepal/tablemanager/model/ColumnModel.setUnique (Z)V
      // 138: aload 1
      // 139: astore 0
      // 13a: aload 1
      // 13b: astore 6
      // 13d: aload 11
      // 13f: iload 5
      // 141: invokevirtual org/litepal/tablemanager/model/ColumnModel.setHasIndex (Z)V
      // 144: ldc ""
      // 146: astore 7
      // 148: aload 12
      // 14a: ifnull 15e
      // 14d: aload 1
      // 14e: astore 0
      // 14f: aload 1
      // 150: astore 6
      // 152: aload 12
      // 154: ldc_w "'"
      // 157: ldc ""
      // 159: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15c: astore 7
      // 15e: aload 1
      // 15f: astore 0
      // 160: aload 1
      // 161: astore 6
      // 163: aload 11
      // 165: aload 7
      // 167: invokevirtual org/litepal/tablemanager/model/ColumnModel.setDefaultValue (Ljava/lang/String;)V
      // 16a: aload 1
      // 16b: astore 0
      // 16c: aload 1
      // 16d: astore 6
      // 16f: aload 9
      // 171: aload 11
      // 173: invokevirtual org/litepal/tablemanager/model/TableModel.addColumnModel (Lorg/litepal/tablemanager/model/ColumnModel;)V
      // 176: aload 1
      // 177: astore 0
      // 178: aload 1
      // 179: astore 6
      // 17b: aload 1
      // 17c: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 181: istore 3
      // 182: iload 3
      // 183: ifne 074
      // 186: aload 1
      // 187: ifnull 190
      // 18a: aload 1
      // 18b: invokeinterface android/database/Cursor.close ()V 1
      // 190: aload 9
      // 192: areturn
      // 193: astore 1
      // 194: goto 1b9
      // 197: astore 1
      // 198: aload 6
      // 19a: astore 0
      // 19b: aload 1
      // 19c: invokevirtual java/lang/Exception.printStackTrace ()V
      // 19f: aload 6
      // 1a1: astore 0
      // 1a2: new org/litepal/exceptions/DatabaseGenerateException
      // 1a5: astore 7
      // 1a7: aload 6
      // 1a9: astore 0
      // 1aa: aload 7
      // 1ac: aload 1
      // 1ad: invokevirtual java/lang/Exception.getMessage ()Ljava/lang/String;
      // 1b0: invokespecial org/litepal/exceptions/DatabaseGenerateException.<init> (Ljava/lang/String;)V
      // 1b3: aload 6
      // 1b5: astore 0
      // 1b6: aload 7
      // 1b8: athrow
      // 1b9: aload 0
      // 1ba: ifnull 1c3
      // 1bd: aload 0
      // 1be: invokeinterface android/database/Cursor.close ()V 1
      // 1c3: aload 1
      // 1c4: athrow
      // 1c5: new java/lang/StringBuilder
      // 1c8: dup
      // 1c9: invokespecial java/lang/StringBuilder.<init> ()V
      // 1cc: astore 1
      // 1cd: aload 1
      // 1ce: ldc_w "Table doesn't exist when executing "
      // 1d1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d4: pop
      // 1d5: aload 1
      // 1d6: aload 0
      // 1d7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1da: pop
      // 1db: new org/litepal/exceptions/DatabaseGenerateException
      // 1de: dup
      // 1df: aload 1
      // 1e0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1e3: invokespecial org/litepal/exceptions/DatabaseGenerateException.<init> (Ljava/lang/String;)V
      // 1e6: athrow
   }

   public static String getGenericTableName(String var0, String var1) {
      var0 = getTableNameByClassName(var0);
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      var2.append("_");
      var2.append(var1);
      return BaseUtility.changeCase(var2.toString());
   }

   public static String getGenericValueIdColumnName(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(getTableNameByClassName(var0));
      var1.append("_id");
      return BaseUtility.changeCase(var1.toString());
   }

   public static String getIndexName(String var0, String var1) {
      if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append("_");
         var2.append(var1);
         var2.append("_index");
         return var2.toString();
      } else {
         return null;
      }
   }

   public static String getIntermediateTableName(String var0, String var1) {
      if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
         if (var0.toLowerCase(Locale.US).compareTo(var1.toLowerCase(Locale.US)) <= 0) {
            StringBuilder var2 = new StringBuilder();
            var2.append(var0);
            var2.append("_");
            var2.append(var1);
            var0 = var2.toString();
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(var1);
            var4.append("_");
            var4.append(var0);
            var0 = var4.toString();
         }

         return var0;
      } else {
         return null;
      }
   }

   public static String getM2MSelfRefColumnName(Field var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getName());
      var1.append("_id");
      return BaseUtility.changeCase(var1.toString());
   }

   public static String getTableNameByClassName(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         return '.' == var0.charAt(var0.length() - 1) ? null : var0.substring(var0.lastIndexOf(".") + 1);
      } else {
         return null;
      }
   }

   public static String getTableNameByForeignColumn(String var0) {
      return !TextUtils.isEmpty(var0) && var0.toLowerCase(Locale.US).endsWith("_id") ? var0.substring(0, var0.length() - 3) : null;
   }

   public static List<String> getTableNameListByClassNameList(List<String> var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null && !var0.isEmpty()) {
         Iterator var2 = var0.iterator();

         while (var2.hasNext()) {
            var1.add(getTableNameByClassName((String)var2.next()));
         }
      }

      return var1;
   }

   public static boolean isColumnExists(String param0, String param1, SQLiteDatabase param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 004: istore 3
      // 005: bipush 0
      // 006: istore 5
      // 008: bipush 0
      // 009: istore 6
      // 00b: bipush 0
      // 00c: istore 4
      // 00e: iload 3
      // 00f: ifne 107
      // 012: aload 1
      // 013: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 016: ifeq 01c
      // 019: goto 107
      // 01c: aconst_null
      // 01d: astore 9
      // 01f: aconst_null
      // 020: astore 10
      // 022: aload 10
      // 024: astore 8
      // 026: aload 9
      // 028: astore 7
      // 02a: new java/lang/StringBuilder
      // 02d: astore 11
      // 02f: aload 10
      // 031: astore 8
      // 033: aload 9
      // 035: astore 7
      // 037: aload 11
      // 039: invokespecial java/lang/StringBuilder.<init> ()V
      // 03c: aload 10
      // 03e: astore 8
      // 040: aload 9
      // 042: astore 7
      // 044: aload 11
      // 046: ldc "pragma table_info("
      // 048: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04b: pop
      // 04c: aload 10
      // 04e: astore 8
      // 050: aload 9
      // 052: astore 7
      // 054: aload 11
      // 056: aload 1
      // 057: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05a: pop
      // 05b: aload 10
      // 05d: astore 8
      // 05f: aload 9
      // 061: astore 7
      // 063: aload 11
      // 065: ldc ")"
      // 067: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 06a: pop
      // 06b: aload 10
      // 06d: astore 8
      // 06f: aload 9
      // 071: astore 7
      // 073: aload 2
      // 074: aload 11
      // 076: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 079: aconst_null
      // 07a: invokevirtual android/database/sqlite/SQLiteDatabase.rawQuery (Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;
      // 07d: astore 1
      // 07e: iload 4
      // 080: istore 3
      // 081: aload 1
      // 082: astore 8
      // 084: aload 1
      // 085: astore 7
      // 087: aload 1
      // 088: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 08d: ifeq 0c4
      // 090: aload 1
      // 091: astore 8
      // 093: aload 1
      // 094: astore 7
      // 096: aload 0
      // 097: aload 1
      // 098: aload 1
      // 099: ldc "name"
      // 09b: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 0a0: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 0a5: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0a8: ifeq 0b0
      // 0ab: bipush 1
      // 0ac: istore 3
      // 0ad: goto 0c4
      // 0b0: aload 1
      // 0b1: astore 8
      // 0b3: aload 1
      // 0b4: astore 7
      // 0b6: aload 1
      // 0b7: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 0bc: istore 3
      // 0bd: iload 3
      // 0be: ifne 090
      // 0c1: iload 4
      // 0c3: istore 3
      // 0c4: iload 3
      // 0c5: istore 4
      // 0c7: aload 1
      // 0c8: ifnull 0f6
      // 0cb: aload 1
      // 0cc: invokeinterface android/database/Cursor.close ()V 1
      // 0d1: iload 3
      // 0d2: istore 4
      // 0d4: goto 0f6
      // 0d7: astore 0
      // 0d8: goto 0f9
      // 0db: astore 0
      // 0dc: aload 7
      // 0de: astore 8
      // 0e0: aload 0
      // 0e1: invokevirtual java/lang/Exception.printStackTrace ()V
      // 0e4: iload 6
      // 0e6: istore 4
      // 0e8: aload 7
      // 0ea: ifnull 0f6
      // 0ed: aload 7
      // 0ef: astore 1
      // 0f0: iload 5
      // 0f2: istore 3
      // 0f3: goto 0cb
      // 0f6: iload 4
      // 0f8: ireturn
      // 0f9: aload 8
      // 0fb: ifnull 105
      // 0fe: aload 8
      // 100: invokeinterface android/database/Cursor.close ()V 1
      // 105: aload 0
      // 106: athrow
      // 107: bipush 0
      // 108: ireturn
   }

   public static boolean isFieldNameConflictWithSQLiteKeywords(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append(",");
         var1.append(var0.toLowerCase(Locale.US));
         var1.append(",");
         return ",abort,add,after,all,alter,and,as,asc,autoincrement,before,begin,between,by,cascade,check,collate,column,commit,conflict,constraint,create,cross,database,deferrable,deferred,delete,desc,distinct,drop,each,end,escape,except,exclusive,exists,foreign,from,glob,group,having,in,index,inner,insert,intersect,into,is,isnull,join,like,limit,match,natural,not,notnull,null,of,offset,on,or,order,outer,plan,pragma,primary,query,raise,references,regexp,reindex,release,rename,replace,restrict,right,rollback,row,savepoint,select,set,table,temp,temporary,then,to,transaction,trigger,union,unique,update,using,vacuum,values,view,virtual,when,where,"
            .contains(var1.toString());
      } else {
         return false;
      }
   }

   public static boolean isGenericTable(String param0, SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifne b9
      // 07: aload 0
      // 08: ldc_w "[0-9a-zA-Z]+_[0-9a-zA-Z]+"
      // 0b: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 0e: ifeq b9
      // 11: aconst_null
      // 12: astore 4
      // 14: aconst_null
      // 15: astore 5
      // 17: aload 1
      // 18: ldc_w "table_schema"
      // 1b: aconst_null
      // 1c: aconst_null
      // 1d: aconst_null
      // 1e: aconst_null
      // 1f: aconst_null
      // 20: aconst_null
      // 21: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 24: astore 1
      // 25: aload 1
      // 26: astore 5
      // 28: aload 1
      // 29: astore 4
      // 2b: aload 1
      // 2c: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 31: ifeq 86
      // 34: aload 1
      // 35: astore 5
      // 37: aload 1
      // 38: astore 4
      // 3a: aload 0
      // 3b: aload 1
      // 3c: aload 1
      // 3d: ldc "name"
      // 3f: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 44: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 49: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 4c: ifeq 75
      // 4f: aload 1
      // 50: astore 5
      // 52: aload 1
      // 53: astore 4
      // 55: aload 1
      // 56: aload 1
      // 57: ldc "type"
      // 59: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 5e: invokeinterface android/database/Cursor.getInt (I)I 2
      // 63: istore 2
      // 64: iload 2
      // 65: bipush 2
      // 66: if_icmpne 86
      // 69: aload 1
      // 6a: ifnull 73
      // 6d: aload 1
      // 6e: invokeinterface android/database/Cursor.close ()V 1
      // 73: bipush 1
      // 74: ireturn
      // 75: aload 1
      // 76: astore 5
      // 78: aload 1
      // 79: astore 4
      // 7b: aload 1
      // 7c: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 81: istore 3
      // 82: iload 3
      // 83: ifne 34
      // 86: aload 1
      // 87: ifnull b9
      // 8a: goto a2
      // 8d: astore 0
      // 8e: goto ab
      // 91: astore 0
      // 92: aload 4
      // 94: astore 5
      // 96: aload 0
      // 97: invokevirtual java/lang/Exception.printStackTrace ()V
      // 9a: aload 4
      // 9c: ifnull b9
      // 9f: aload 4
      // a1: astore 1
      // a2: aload 1
      // a3: invokeinterface android/database/Cursor.close ()V 1
      // a8: goto b9
      // ab: aload 5
      // ad: ifnull b7
      // b0: aload 5
      // b2: invokeinterface android/database/Cursor.close ()V 1
      // b7: aload 0
      // b8: athrow
      // b9: bipush 0
      // ba: ireturn
   }

   public static boolean isIntermediateTable(String param0, SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 04: ifne b9
      // 07: aload 0
      // 08: ldc_w "[0-9a-zA-Z]+_[0-9a-zA-Z]+"
      // 0b: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 0e: ifeq b9
      // 11: aconst_null
      // 12: astore 4
      // 14: aconst_null
      // 15: astore 5
      // 17: aload 1
      // 18: ldc_w "table_schema"
      // 1b: aconst_null
      // 1c: aconst_null
      // 1d: aconst_null
      // 1e: aconst_null
      // 1f: aconst_null
      // 20: aconst_null
      // 21: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 24: astore 1
      // 25: aload 1
      // 26: astore 5
      // 28: aload 1
      // 29: astore 4
      // 2b: aload 1
      // 2c: invokeinterface android/database/Cursor.moveToFirst ()Z 1
      // 31: ifeq 86
      // 34: aload 1
      // 35: astore 5
      // 37: aload 1
      // 38: astore 4
      // 3a: aload 0
      // 3b: aload 1
      // 3c: aload 1
      // 3d: ldc "name"
      // 3f: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 44: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 49: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 4c: ifeq 75
      // 4f: aload 1
      // 50: astore 5
      // 52: aload 1
      // 53: astore 4
      // 55: aload 1
      // 56: aload 1
      // 57: ldc "type"
      // 59: invokeinterface android/database/Cursor.getColumnIndexOrThrow (Ljava/lang/String;)I 2
      // 5e: invokeinterface android/database/Cursor.getInt (I)I 2
      // 63: istore 2
      // 64: iload 2
      // 65: bipush 1
      // 66: if_icmpne 86
      // 69: aload 1
      // 6a: ifnull 73
      // 6d: aload 1
      // 6e: invokeinterface android/database/Cursor.close ()V 1
      // 73: bipush 1
      // 74: ireturn
      // 75: aload 1
      // 76: astore 5
      // 78: aload 1
      // 79: astore 4
      // 7b: aload 1
      // 7c: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 81: istore 3
      // 82: iload 3
      // 83: ifne 34
      // 86: aload 1
      // 87: ifnull b9
      // 8a: goto a2
      // 8d: astore 0
      // 8e: goto ab
      // 91: astore 0
      // 92: aload 4
      // 94: astore 5
      // 96: aload 0
      // 97: invokevirtual java/lang/Exception.printStackTrace ()V
      // 9a: aload 4
      // 9c: ifnull b9
      // 9f: aload 4
      // a1: astore 1
      // a2: aload 1
      // a3: invokeinterface android/database/Cursor.close ()V 1
      // a8: goto b9
      // ab: aload 5
      // ad: ifnull b7
      // b0: aload 5
      // b2: invokeinterface android/database/Cursor.close ()V 1
      // b7: aload 0
      // b8: athrow
      // b9: bipush 0
      // ba: ireturn
   }

   public static boolean isTableExists(String var0, SQLiteDatabase var1) {
      boolean var2;
      try {
         var2 = BaseUtility.containsIgnoreCases(findAllTableNames(var1), var0);
      } catch (Exception var3) {
         var3.printStackTrace();
         var2 = false;
      }

      return var2;
   }
}

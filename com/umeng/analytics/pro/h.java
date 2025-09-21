package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class h {
   public static String a(List<String> var0) {
      return TextUtils.join("!", var0);
   }

   public static List<String> a(String var0) {
      return new ArrayList<>(Arrays.asList(var0.split("!")));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(Context var0) {
      if (var0 != null) {
         File var1;
         try {
            var1 = var0.getDatabasePath("ua.db");
         } catch (Throwable var13) {
            boolean var10001 = false;
            return;
         }

         if (var1 != null) {
            try {
               if (var1.exists()) {
                  var1.delete();
               }
            } catch (Throwable var12) {
               boolean var14 = false;
               return;
            }
         }

         try {
            f.a(var0).a();
         } catch (Throwable var11) {
            boolean var15 = false;
            return;
         }
      }
   }

   public static void a(SQLiteDatabase var0, String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("alter table ");
      var4.append(var1);
      var4.append(" add ");
      var4.append(var2);
      var4.append(" ");
      var4.append(var3);
      var0.execSQL(var4.toString());
   }

   public static boolean a(SQLiteDatabase param0, String param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 7
      // 03: bipush 0
      // 04: istore 6
      // 06: bipush 0
      // 07: istore 5
      // 09: aconst_null
      // 0a: astore 8
      // 0c: aconst_null
      // 0d: astore 9
      // 0f: aload 0
      // 10: aload 1
      // 11: aconst_null
      // 12: aconst_null
      // 13: aconst_null
      // 14: aconst_null
      // 15: aconst_null
      // 16: ldc "LIMIT 0"
      // 18: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 1b: astore 0
      // 1c: iload 5
      // 1e: istore 4
      // 20: aload 0
      // 21: ifnull 3e
      // 24: aload 0
      // 25: astore 9
      // 27: aload 0
      // 28: astore 8
      // 2a: aload 0
      // 2b: aload 2
      // 2c: invokeinterface android/database/Cursor.getColumnIndex (Ljava/lang/String;)I 2
      // 31: istore 3
      // 32: iload 5
      // 34: istore 4
      // 36: iload 3
      // 37: bipush -1
      // 38: if_icmpeq 3e
      // 3b: bipush 1
      // 3c: istore 4
      // 3e: iload 4
      // 40: istore 5
      // 42: aload 0
      // 43: ifnull 9b
      // 46: iload 4
      // 48: istore 5
      // 4a: aload 0
      // 4b: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 50: ifne 9b
      // 53: aload 0
      // 54: invokeinterface android/database/Cursor.close ()V 1
      // 59: iload 4
      // 5b: istore 5
      // 5d: goto 9b
      // 60: astore 0
      // 61: aload 9
      // 63: ifnull 77
      // 66: aload 9
      // 68: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 6d: ifne 77
      // 70: aload 9
      // 72: invokeinterface android/database/Cursor.close ()V 1
      // 77: aload 0
      // 78: athrow
      // 79: astore 0
      // 7a: iload 6
      // 7c: istore 5
      // 7e: aload 8
      // 80: ifnull 9b
      // 83: iload 6
      // 85: istore 5
      // 87: aload 8
      // 89: invokeinterface android/database/Cursor.isClosed ()Z 1
      // 8e: ifne 9b
      // 91: iload 7
      // 93: istore 4
      // 95: aload 8
      // 97: astore 0
      // 98: goto 53
      // 9b: iload 5
      // 9d: ireturn
   }

   public static boolean a(String param0, SQLiteDatabase param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: bipush 0
      // 01: istore 5
      // 03: bipush 0
      // 04: istore 4
      // 06: bipush 0
      // 07: istore 6
      // 09: aload 0
      // 0a: ifnonnull 0f
      // 0d: bipush 0
      // 0e: ireturn
      // 0f: aconst_null
      // 10: astore 9
      // 12: aconst_null
      // 13: astore 10
      // 15: aload 10
      // 17: astore 8
      // 19: aload 9
      // 1b: astore 7
      // 1d: aload 0
      // 1e: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 21: astore 0
      // 22: aload 10
      // 24: astore 8
      // 26: aload 9
      // 28: astore 7
      // 2a: aload 1
      // 2b: ldc "sqlite_master"
      // 2d: bipush 1
      // 2e: anewarray 27
      // 31: dup
      // 32: bipush 0
      // 33: ldc "count(*)"
      // 35: aastore
      // 36: ldc "type=? and name=?"
      // 38: bipush 2
      // 39: anewarray 27
      // 3c: dup
      // 3d: bipush 0
      // 3e: ldc "table"
      // 40: aastore
      // 41: dup
      // 42: bipush 1
      // 43: aload 0
      // 44: aastore
      // 45: aconst_null
      // 46: aconst_null
      // 47: aconst_null
      // 48: aconst_null
      // 49: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 4c: astore 0
      // 4d: iload 6
      // 4f: istore 3
      // 50: aload 0
      // 51: astore 8
      // 53: aload 0
      // 54: astore 7
      // 56: aload 0
      // 57: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 5c: ifeq 76
      // 5f: aload 0
      // 60: astore 8
      // 62: aload 0
      // 63: astore 7
      // 65: aload 0
      // 66: bipush 0
      // 67: invokeinterface android/database/Cursor.getInt (I)I 2
      // 6c: istore 2
      // 6d: iload 6
      // 6f: istore 3
      // 70: iload 2
      // 71: ifle 76
      // 74: bipush 1
      // 75: istore 3
      // 76: iload 3
      // 77: istore 4
      // 79: aload 0
      // 7a: ifnull a7
      // 7d: aload 0
      // 7e: invokeinterface android/database/Cursor.close ()V 1
      // 83: iload 3
      // 84: istore 4
      // 86: goto a7
      // 89: astore 0
      // 8a: aload 8
      // 8c: ifnull 96
      // 8f: aload 8
      // 91: invokeinterface android/database/Cursor.close ()V 1
      // 96: aload 0
      // 97: athrow
      // 98: astore 0
      // 99: aload 7
      // 9b: ifnull a7
      // 9e: iload 5
      // a0: istore 3
      // a1: aload 7
      // a3: astore 0
      // a4: goto 7d
      // a7: iload 4
      // a9: ireturn
   }

   public static String b(Context var0) {
      File var2 = var0.getDatabasePath("ua.db");
      StringBuilder var1 = new StringBuilder();
      var1.append(var2.getParent());
      var1.append(File.separator);
      return var1.toString();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static List<String> b(List<String> var0) {
      ArrayList var1 = new ArrayList();

      Exception var10000;
      label30: {
         try {
            var5 = var0.iterator();
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label30;
         }

         while (true) {
            try {
               if (!var5.hasNext()) {
                  return var1;
               }

               String var2 = (String)var5.next();
               if (Collections.frequency(var1, var2) < 1) {
                  var1.add(var2);
               }
            } catch (Exception var3) {
               var10000 = var3;
               boolean var7 = false;
               break;
            }
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
      return var1;
   }

   public static String c(Context var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(b(var0));
      var1.append("subprocess/");
      return var1.toString();
   }
}

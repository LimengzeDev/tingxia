package com.google.android.exoplayer2.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class StandaloneDatabaseProvider extends SQLiteOpenHelper implements DatabaseProvider {
   public static final String DATABASE_NAME = "exoplayer_internal.db";
   private static final String TAG = "SADatabaseProvider";
   private static final int VERSION = 1;

   public StandaloneDatabaseProvider(Context var1) {
      super(var1.getApplicationContext(), "exoplayer_internal.db", null, 1);
   }

   private static void wipeDatabase(SQLiteDatabase param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: ldc "sqlite_master"
      // 03: bipush 2
      // 04: anewarray 36
      // 07: dup
      // 08: bipush 0
      // 09: ldc "type"
      // 0b: aastore
      // 0c: dup
      // 0d: bipush 1
      // 0e: ldc "name"
      // 10: aastore
      // 11: aconst_null
      // 12: aconst_null
      // 13: aconst_null
      // 14: aconst_null
      // 15: aconst_null
      // 16: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 19: astore 4
      // 1b: aload 4
      // 1d: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 22: ifeq b9
      // 25: aload 4
      // 27: bipush 0
      // 28: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 2d: astore 5
      // 2f: aload 4
      // 31: bipush 1
      // 32: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 37: astore 6
      // 39: ldc "sqlite_sequence"
      // 3b: aload 6
      // 3d: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 40: ifne 1b
      // 43: aload 5
      // 45: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 48: invokevirtual java/lang/String.length ()I
      // 4b: istore 2
      // 4c: aload 6
      // 4e: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 51: invokevirtual java/lang/String.length ()I
      // 54: istore 1
      // 55: new java/lang/StringBuilder
      // 58: astore 3
      // 59: aload 3
      // 5a: iload 2
      // 5b: bipush 16
      // 5d: iadd
      // 5e: iload 1
      // 5f: iadd
      // 60: invokespecial java/lang/StringBuilder.<init> (I)V
      // 63: aload 3
      // 64: ldc "DROP "
      // 66: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 69: pop
      // 6a: aload 3
      // 6b: aload 5
      // 6d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 70: pop
      // 71: aload 3
      // 72: ldc " IF EXISTS "
      // 74: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 77: pop
      // 78: aload 3
      // 79: aload 6
      // 7b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 7e: pop
      // 7f: aload 3
      // 80: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 83: astore 3
      // 84: aload 0
      // 85: aload 3
      // 86: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 89: goto 1b
      // 8c: astore 5
      // 8e: aload 3
      // 8f: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 92: astore 3
      // 93: aload 3
      // 94: invokevirtual java/lang/String.length ()I
      // 97: ifeq a4
      // 9a: ldc "Error executing "
      // 9c: aload 3
      // 9d: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // a0: astore 3
      // a1: goto ae
      // a4: new java/lang/String
      // a7: dup
      // a8: ldc "Error executing "
      // aa: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // ad: astore 3
      // ae: ldc "SADatabaseProvider"
      // b0: aload 3
      // b1: aload 5
      // b3: invokestatic com/google/android/exoplayer2/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // b6: goto 1b
      // b9: aload 4
      // bb: ifnull c5
      // be: aload 4
      // c0: invokeinterface android/database/Cursor.close ()V 1
      // c5: return
      // c6: astore 0
      // c7: aload 4
      // c9: ifnull dc
      // cc: aload 4
      // ce: invokeinterface android/database/Cursor.close ()V 1
      // d3: goto dc
      // d6: astore 3
      // d7: aload 0
      // d8: aload 3
      // d9: invokevirtual java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // dc: aload 0
      // dd: athrow
   }

   public void onCreate(SQLiteDatabase var1) {
   }

   public void onDowngrade(SQLiteDatabase var1, int var2, int var3) {
      wipeDatabase(var1);
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
   }
}

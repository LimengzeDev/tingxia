package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

final class CacheFileMetadataIndex {
   private static final String[] COLUMNS = new String[]{"name", "length", "last_touch_timestamp"};
   private static final int COLUMN_INDEX_LAST_TOUCH_TIMESTAMP = 2;
   private static final int COLUMN_INDEX_LENGTH = 1;
   private static final int COLUMN_INDEX_NAME = 0;
   private static final String COLUMN_LAST_TOUCH_TIMESTAMP = "last_touch_timestamp";
   private static final String COLUMN_LENGTH = "length";
   private static final String COLUMN_NAME = "name";
   private static final String TABLE_PREFIX = "ExoPlayerCacheFileMetadata";
   private static final String TABLE_SCHEMA = "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)";
   private static final int TABLE_VERSION = 1;
   private static final String WHERE_NAME_EQUALS = "name = ?";
   private final DatabaseProvider databaseProvider;
   private String tableName;

   public CacheFileMetadataIndex(DatabaseProvider var1) {
      this.databaseProvider = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void delete(DatabaseProvider var0, long var1) throws DatabaseIOException {
      String var4 = Long.toHexString(var1);

      SQLException var10000;
      label47: {
         String var3;
         try {
            var3 = getTableName(var4);
            var12 = var0.getWritableDatabase();
            var12.beginTransactionNonExclusive();
         } catch (SQLException var11) {
            var10000 = var11;
            boolean var10001 = false;
            break label47;
         }

         try {
            VersionTable.removeVersion(var12, 2, var4);
            dropTable(var12, var3);
            var12.setTransactionSuccessful();
            return;
         } finally {
            label41:
            try {
               var12.endTransaction();
            } catch (SQLException var9) {
               var10000 = var9;
               boolean var14 = false;
               break label41;
            }
         }
      }

      SQLException var13 = var10000;
      throw new DatabaseIOException(var13);
   }

   private static void dropTable(SQLiteDatabase var0, String var1) {
      var1 = String.valueOf(var1);
      if (var1.length() != 0) {
         var1 = "DROP TABLE IF EXISTS ".concat(var1);
      } else {
         var1 = new String("DROP TABLE IF EXISTS ");
      }

      var0.execSQL(var1);
   }

   private Cursor getCursor() {
      Assertions.checkNotNull(this.tableName);
      return this.databaseProvider.getReadableDatabase().query(this.tableName, COLUMNS, null, null, null, null, null);
   }

   private static String getTableName(String var0) {
      var0 = String.valueOf(var0);
      if (var0.length() != 0) {
         var0 = "ExoPlayerCacheFileMetadata".concat(var0);
      } else {
         var0 = new String("ExoPlayerCacheFileMetadata");
      }

      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Map<String, CacheFileMetadata> getAll() throws DatabaseIOException {
      SQLException var10000;
      label176: {
         Cursor var5;
         try {
            var5 = this.getCursor();
         } catch (SQLException var36) {
            var10000 = var36;
            boolean var10001 = false;
            break label176;
         }

         HashMap var6;
         label177: {
            label168: {
               try {
                  var6 = new HashMap(var5.getCount());
               } catch (Throwable var35) {
                  var40 = var35;
                  boolean var41 = false;
                  break label168;
               }

               while (true) {
                  try {
                     if (!var5.moveToNext()) {
                        break label177;
                     }

                     String var7 = Assertions.checkNotNull(var5.getString(0));
                     long var3 = var5.getLong(1);
                     long var1 = var5.getLong(2);
                     CacheFileMetadata var8 = new CacheFileMetadata(var3, var1);
                     var6.put(var7, var8);
                  } catch (Throwable var34) {
                     var40 = var34;
                     boolean var42 = false;
                     break;
                  }
               }
            }

            Throwable var39 = var40;
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var32) {
                  Throwable var37 = var32;

                  label149:
                  try {
                     var39.addSuppressed(var37);
                     break label149;
                  } catch (SQLException var31) {
                     var10000 = var31;
                     boolean var43 = false;
                     break label176;
                  }
               }
            }

            try {
               throw var39;
            } catch (SQLException var30) {
               var10000 = var30;
               boolean var44 = false;
               break label176;
            }
         }

         if (var5 == null) {
            return var6;
         }

         try {
            var5.close();
            return var6;
         } catch (SQLException var33) {
            var10000 = var33;
            boolean var45 = false;
         }
      }

      SQLException var38 = var10000;
      throw new DatabaseIOException(var38);
   }

   public void initialize(long param1) throws DatabaseIOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: lload 1
      // 01: invokestatic java/lang/Long.toHexString (J)Ljava/lang/String;
      // 04: astore 5
      // 06: aload 0
      // 07: aload 5
      // 09: invokestatic com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.getTableName (Ljava/lang/String;)Ljava/lang/String;
      // 0c: putfield com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.tableName Ljava/lang/String;
      // 0f: aload 0
      // 10: getfield com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.databaseProvider Lcom/google/android/exoplayer2/database/DatabaseProvider;
      // 13: invokeinterface com/google/android/exoplayer2/database/DatabaseProvider.getReadableDatabase ()Landroid/database/sqlite/SQLiteDatabase; 1
      // 18: bipush 2
      // 19: aload 5
      // 1b: invokestatic com/google/android/exoplayer2/database/VersionTable.getVersion (Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)I
      // 1e: bipush 1
      // 1f: if_icmpeq a2
      // 22: aload 0
      // 23: getfield com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.databaseProvider Lcom/google/android/exoplayer2/database/DatabaseProvider;
      // 26: invokeinterface com/google/android/exoplayer2/database/DatabaseProvider.getWritableDatabase ()Landroid/database/sqlite/SQLiteDatabase; 1
      // 2b: astore 4
      // 2d: aload 4
      // 2f: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransactionNonExclusive ()V
      // 32: aload 4
      // 34: bipush 2
      // 35: aload 5
      // 37: bipush 1
      // 38: invokestatic com/google/android/exoplayer2/database/VersionTable.setVersion (Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;I)V
      // 3b: aload 4
      // 3d: aload 0
      // 3e: getfield com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.tableName Ljava/lang/String;
      // 41: invokestatic com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.dropTable (Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;)V
      // 44: aload 0
      // 45: getfield com/google/android/exoplayer2/upstream/cache/CacheFileMetadataIndex.tableName Ljava/lang/String;
      // 48: astore 5
      // 4a: aload 5
      // 4c: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 4f: invokevirtual java/lang/String.length ()I
      // 52: istore 3
      // 53: new java/lang/StringBuilder
      // 56: astore 6
      // 58: aload 6
      // 5a: iload 3
      // 5b: bipush 108
      // 5d: iadd
      // 5e: invokespecial java/lang/StringBuilder.<init> (I)V
      // 61: aload 6
      // 63: ldc "CREATE TABLE "
      // 65: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 68: pop
      // 69: aload 6
      // 6b: aload 5
      // 6d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 70: pop
      // 71: aload 6
      // 73: ldc " "
      // 75: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 78: pop
      // 79: aload 6
      // 7b: ldc "(name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)"
      // 7d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 80: pop
      // 81: aload 4
      // 83: aload 6
      // 85: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 88: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 8b: aload 4
      // 8d: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 90: aload 4
      // 92: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 95: goto a2
      // 98: astore 5
      // 9a: aload 4
      // 9c: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 9f: aload 5
      // a1: athrow
      // a2: return
      // a3: astore 4
      // a5: new com/google/android/exoplayer2/database/DatabaseIOException
      // a8: dup
      // a9: aload 4
      // ab: invokespecial com/google/android/exoplayer2/database/DatabaseIOException.<init> (Landroid/database/SQLException;)V
      // ae: athrow
   }

   public void remove(String var1) throws DatabaseIOException {
      Assertions.checkNotNull(this.tableName);

      try {
         this.databaseProvider.getWritableDatabase().delete(this.tableName, "name = ?", new String[]{var1});
      } catch (SQLException var2) {
         throw new DatabaseIOException(var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void removeAll(Set<String> var1) throws DatabaseIOException {
      Assertions.checkNotNull(this.tableName);

      SQLException var10000;
      label164: {
         SQLiteDatabase var2;
         try {
            var2 = this.databaseProvider.getWritableDatabase();
            var2.beginTransactionNonExclusive();
         } catch (SQLException var27) {
            var10000 = var27;
            boolean var10001 = false;
            break label164;
         }

         label165: {
            label155: {
               try {
                  var28 = var1.iterator();
               } catch (Throwable var25) {
                  var31 = var25;
                  boolean var32 = false;
                  break label155;
               }

               while (true) {
                  try {
                     if (var28.hasNext()) {
                        String var3 = (String)var28.next();
                        var2.delete(this.tableName, "name = ?", new String[]{var3});
                        continue;
                     }
                  } catch (Throwable var26) {
                     var31 = var26;
                     boolean var33 = false;
                     break;
                  }

                  try {
                     var2.setTransactionSuccessful();
                     break label165;
                  } catch (Throwable var24) {
                     var31 = var24;
                     boolean var34 = false;
                     break;
                  }
               }
            }

            Throwable var29 = var31;

            try {
               var2.endTransaction();
               throw var29;
            } catch (SQLException var22) {
               var10000 = var22;
               boolean var35 = false;
               break label164;
            }
         }

         try {
            var2.endTransaction();
            return;
         } catch (SQLException var23) {
            var10000 = var23;
            boolean var36 = false;
         }
      }

      SQLException var30 = var10000;
      throw new DatabaseIOException(var30);
   }

   public void set(String var1, long var2, long var4) throws DatabaseIOException {
      Assertions.checkNotNull(this.tableName);

      try {
         SQLiteDatabase var6 = this.databaseProvider.getWritableDatabase();
         ContentValues var7 = new ContentValues();
         var7.put("name", var1);
         var7.put("length", var2);
         var7.put("last_touch_timestamp", var4);
         var6.replaceOrThrow(this.tableName, null, var7);
      } catch (SQLException var8) {
         throw new DatabaseIOException(var8);
      }
   }
}

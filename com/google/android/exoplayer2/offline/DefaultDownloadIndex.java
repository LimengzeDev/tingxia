package com.google.android.exoplayer2.offline;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;

public final class DefaultDownloadIndex implements WritableDownloadIndex {
   private static final String[] COLUMNS = new String[]{
      "id",
      "mime_type",
      "uri",
      "stream_keys",
      "custom_cache_key",
      "data",
      "state",
      "start_time_ms",
      "update_time_ms",
      "content_length",
      "stop_reason",
      "failure_reason",
      "percent_downloaded",
      "bytes_downloaded",
      "key_set_id"
   };
   private static final String COLUMN_BYTES_DOWNLOADED = "bytes_downloaded";
   private static final String COLUMN_CONTENT_LENGTH = "content_length";
   private static final String COLUMN_CUSTOM_CACHE_KEY = "custom_cache_key";
   private static final String COLUMN_DATA = "data";
   private static final String COLUMN_FAILURE_REASON = "failure_reason";
   private static final String COLUMN_ID = "id";
   private static final int COLUMN_INDEX_BYTES_DOWNLOADED = 13;
   private static final int COLUMN_INDEX_CONTENT_LENGTH = 9;
   private static final int COLUMN_INDEX_CUSTOM_CACHE_KEY = 4;
   private static final int COLUMN_INDEX_DATA = 5;
   private static final int COLUMN_INDEX_FAILURE_REASON = 11;
   private static final int COLUMN_INDEX_ID = 0;
   private static final int COLUMN_INDEX_KEY_SET_ID = 14;
   private static final int COLUMN_INDEX_MIME_TYPE = 1;
   private static final int COLUMN_INDEX_PERCENT_DOWNLOADED = 12;
   private static final int COLUMN_INDEX_START_TIME_MS = 7;
   private static final int COLUMN_INDEX_STATE = 6;
   private static final int COLUMN_INDEX_STOP_REASON = 10;
   private static final int COLUMN_INDEX_STREAM_KEYS = 3;
   private static final int COLUMN_INDEX_UPDATE_TIME_MS = 8;
   private static final int COLUMN_INDEX_URI = 2;
   private static final String COLUMN_KEY_SET_ID = "key_set_id";
   private static final String COLUMN_MIME_TYPE = "mime_type";
   private static final String COLUMN_PERCENT_DOWNLOADED = "percent_downloaded";
   private static final String COLUMN_START_TIME_MS = "start_time_ms";
   private static final String COLUMN_STATE = "state";
   private static final String COLUMN_STOP_REASON = "stop_reason";
   private static final String COLUMN_STREAM_KEYS = "stream_keys";
   private static final String COLUMN_UPDATE_TIME_MS = "update_time_ms";
   private static final String COLUMN_URI = "uri";
   private static final String TABLE_PREFIX = "ExoPlayerDownloads";
   private static final String TABLE_SCHEMA = "(id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)";
   static final int TABLE_VERSION = 3;
   private static final String TRUE = "1";
   private static final String WHERE_ID_EQUALS = "id = ?";
   private static final String WHERE_STATE_IS_DOWNLOADING = "state = 2";
   private static final String WHERE_STATE_IS_TERMINAL = getStateQuery(3, 4);
   private final DatabaseProvider databaseProvider;
   private final Object initializationLock;
   private boolean initialized;
   private final String name;
   private final String tableName;

   public DefaultDownloadIndex(DatabaseProvider var1) {
      this(var1, "");
   }

   public DefaultDownloadIndex(DatabaseProvider var1, String var2) {
      this.name = var2;
      this.databaseProvider = var1;
      String var3 = String.valueOf(var2);
      String var4;
      if (var3.length() != 0) {
         var4 = "ExoPlayerDownloads".concat(var3);
      } else {
         var4 = new String("ExoPlayerDownloads");
      }

      this.tableName = var4;
      this.initializationLock = new Object();
   }

   private static List<StreamKey> decodeStreamKeys(String var0) {
      ArrayList var4 = new ArrayList();
      if (TextUtils.isEmpty(var0)) {
         return var4;
      } else {
         String[] var5 = Util.split(var0, ",");
         int var2 = var5.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String[] var6 = Util.split(var5[var1], "\\.");
            boolean var3;
            if (var6.length == 3) {
               var3 = true;
            } else {
               var3 = false;
            }

            Assertions.checkState(var3);
            var4.add(new StreamKey(Integer.parseInt(var6[0]), Integer.parseInt(var6[1]), Integer.parseInt(var6[2])));
         }

         return var4;
      }
   }

   static String encodeStreamKeys(List<StreamKey> var0) {
      StringBuilder var2 = new StringBuilder();

      for (int var1 = 0; var1 < var0.size(); var1++) {
         StreamKey var3 = (StreamKey)var0.get(var1);
         var2.append(var3.periodIndex);
         var2.append('.');
         var2.append(var3.groupIndex);
         var2.append('.');
         var2.append(var3.streamIndex);
         var2.append(',');
      }

      if (var2.length() > 0) {
         var2.setLength(var2.length() - 1);
      }

      return var2.toString();
   }

   private void ensureInitialized() throws DatabaseIOException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.initializationLock Ljava/lang/Object;
      // 004: astore 4
      // 006: aload 4
      // 008: monitorenter
      // 009: aload 0
      // 00a: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.initialized Z
      // 00d: ifeq 014
      // 010: aload 4
      // 012: monitorexit
      // 013: return
      // 014: aload 0
      // 015: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.databaseProvider Lcom/google/android/exoplayer2/database/DatabaseProvider;
      // 018: invokeinterface com/google/android/exoplayer2/database/DatabaseProvider.getReadableDatabase ()Landroid/database/sqlite/SQLiteDatabase; 1
      // 01d: bipush 0
      // 01e: aload 0
      // 01f: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.name Ljava/lang/String;
      // 022: invokestatic com/google/android/exoplayer2/database/VersionTable.getVersion (Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;)I
      // 025: istore 1
      // 026: iload 1
      // 027: bipush 3
      // 028: if_icmpeq 102
      // 02b: aload 0
      // 02c: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.databaseProvider Lcom/google/android/exoplayer2/database/DatabaseProvider;
      // 02f: invokeinterface com/google/android/exoplayer2/database/DatabaseProvider.getWritableDatabase ()Landroid/database/sqlite/SQLiteDatabase; 1
      // 034: astore 5
      // 036: aload 5
      // 038: invokevirtual android/database/sqlite/SQLiteDatabase.beginTransactionNonExclusive ()V
      // 03b: aload 5
      // 03d: bipush 0
      // 03e: aload 0
      // 03f: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.name Ljava/lang/String;
      // 042: bipush 3
      // 043: invokestatic com/google/android/exoplayer2/database/VersionTable.setVersion (Landroid/database/sqlite/SQLiteDatabase;ILjava/lang/String;I)V
      // 046: iload 1
      // 047: bipush 2
      // 048: if_icmpne 055
      // 04b: aload 0
      // 04c: aload 5
      // 04e: invokespecial com/google/android/exoplayer2/offline/DefaultDownloadIndex.loadDownloadsFromVersion2 (Landroid/database/sqlite/SQLiteDatabase;)Ljava/util/List;
      // 051: astore 2
      // 052: goto 05d
      // 055: new java/util/ArrayList
      // 058: dup
      // 059: invokespecial java/util/ArrayList.<init> ()V
      // 05c: astore 2
      // 05d: aload 0
      // 05e: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.tableName Ljava/lang/String;
      // 061: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 064: astore 3
      // 065: aload 3
      // 066: invokevirtual java/lang/String.length ()I
      // 069: ifeq 077
      // 06c: ldc_w "DROP TABLE IF EXISTS "
      // 06f: aload 3
      // 070: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 073: astore 3
      // 074: goto 082
      // 077: new java/lang/String
      // 07a: dup
      // 07b: ldc_w "DROP TABLE IF EXISTS "
      // 07e: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 081: astore 3
      // 082: aload 5
      // 084: aload 3
      // 085: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 088: aload 0
      // 089: getfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.tableName Ljava/lang/String;
      // 08c: astore 6
      // 08e: aload 6
      // 090: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 093: invokevirtual java/lang/String.length ()I
      // 096: istore 1
      // 097: new java/lang/StringBuilder
      // 09a: astore 3
      // 09b: aload 3
      // 09c: iload 1
      // 09d: sipush 415
      // 0a0: iadd
      // 0a1: invokespecial java/lang/StringBuilder.<init> (I)V
      // 0a4: aload 3
      // 0a5: ldc_w "CREATE TABLE "
      // 0a8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ab: pop
      // 0ac: aload 3
      // 0ad: aload 6
      // 0af: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b2: pop
      // 0b3: aload 3
      // 0b4: ldc_w " "
      // 0b7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ba: pop
      // 0bb: aload 3
      // 0bc: ldc "(id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)"
      // 0be: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c1: pop
      // 0c2: aload 5
      // 0c4: aload 3
      // 0c5: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0c8: invokevirtual android/database/sqlite/SQLiteDatabase.execSQL (Ljava/lang/String;)V
      // 0cb: aload 2
      // 0cc: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0d1: astore 2
      // 0d2: aload 2
      // 0d3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d8: ifeq 0ed
      // 0db: aload 0
      // 0dc: aload 2
      // 0dd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e2: checkcast com/google/android/exoplayer2/offline/Download
      // 0e5: aload 5
      // 0e7: invokespecial com/google/android/exoplayer2/offline/DefaultDownloadIndex.putDownloadInternal (Lcom/google/android/exoplayer2/offline/Download;Landroid/database/sqlite/SQLiteDatabase;)V
      // 0ea: goto 0d2
      // 0ed: aload 5
      // 0ef: invokevirtual android/database/sqlite/SQLiteDatabase.setTransactionSuccessful ()V
      // 0f2: aload 5
      // 0f4: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 0f7: goto 102
      // 0fa: astore 2
      // 0fb: aload 5
      // 0fd: invokevirtual android/database/sqlite/SQLiteDatabase.endTransaction ()V
      // 100: aload 2
      // 101: athrow
      // 102: aload 0
      // 103: bipush 1
      // 104: putfield com/google/android/exoplayer2/offline/DefaultDownloadIndex.initialized Z
      // 107: aload 4
      // 109: monitorexit
      // 10a: return
      // 10b: astore 2
      // 10c: new com/google/android/exoplayer2/database/DatabaseIOException
      // 10f: astore 3
      // 110: aload 3
      // 111: aload 2
      // 112: invokespecial com/google/android/exoplayer2/database/DatabaseIOException.<init> (Landroid/database/SQLException;)V
      // 115: aload 3
      // 116: athrow
      // 117: astore 2
      // 118: aload 4
      // 11a: monitorexit
      // 11b: aload 2
      // 11c: athrow
   }

   private Cursor getCursor(String var1, String[] var2) throws DatabaseIOException {
      try {
         return this.databaseProvider.getReadableDatabase().query(this.tableName, COLUMNS, var1, var2, null, null, "start_time_ms ASC");
      } catch (SQLiteException var3) {
         throw new DatabaseIOException(var3);
      }
   }

   private static Download getDownloadForCurrentRow(Cursor var0) {
      byte[] var3 = var0.getBlob(14);
      DownloadRequest.Builder var4 = new DownloadRequest.Builder(
            (String)Assertions.checkNotNull(var0.getString(0)), Uri.parse((String)Assertions.checkNotNull(var0.getString(2)))
         )
         .setMimeType(var0.getString(1))
         .setStreamKeys(decodeStreamKeys(var0.getString(3)));
      if (var3.length <= 0) {
         var3 = null;
      }

      DownloadRequest var5 = var4.setKeySetId(var3).setCustomCacheKey(var0.getString(4)).setData(var0.getBlob(5)).build();
      DownloadProgress var6 = new DownloadProgress();
      var6.bytesDownloaded = var0.getLong(13);
      var6.percentDownloaded = var0.getFloat(12);
      int var2 = var0.getInt(6);
      int var1;
      if (var2 == 4) {
         var1 = var0.getInt(11);
      } else {
         var1 = 0;
      }

      return new Download(var5, var2, var0.getLong(7), var0.getLong(8), var0.getLong(9), var0.getInt(10), var1, var6);
   }

   private static Download getDownloadForCurrentRowV2(Cursor var0) {
      DownloadRequest var4 = new DownloadRequest.Builder(
            (String)Assertions.checkNotNull(var0.getString(0)), Uri.parse((String)Assertions.checkNotNull(var0.getString(2)))
         )
         .setMimeType(inferMimeType(var0.getString(1)))
         .setStreamKeys(decodeStreamKeys(var0.getString(3)))
         .setCustomCacheKey(var0.getString(4))
         .setData(var0.getBlob(5))
         .build();
      DownloadProgress var3 = new DownloadProgress();
      var3.bytesDownloaded = var0.getLong(13);
      var3.percentDownloaded = var0.getFloat(12);
      int var2 = var0.getInt(6);
      int var1;
      if (var2 == 4) {
         var1 = var0.getInt(11);
      } else {
         var1 = 0;
      }

      return new Download(var4, var2, var0.getLong(7), var0.getLong(8), var0.getLong(9), var0.getInt(10), var1, var3);
   }

   private static String getStateQuery(int... var0) {
      if (var0.length == 0) {
         return "1";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("state");
         var2.append(" IN (");

         for (int var1 = 0; var1 < var0.length; var1++) {
            if (var1 > 0) {
               var2.append(',');
            }

            var2.append(var0[var1]);
         }

         var2.append(')');
         return var2.toString();
      }
   }

   private static String inferMimeType(String var0) {
      if ("dash".equals(var0)) {
         return "application/dash+xml";
      } else if ("hls".equals(var0)) {
         return "application/x-mpegURL";
      } else {
         return "ss".equals(var0) ? "application/vnd.ms-sstr+xml" : "video/x-unknown";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private List<Download> loadDownloadsFromVersion2(SQLiteDatabase var1) {
      ArrayList var2 = new ArrayList();
      if (!Util.tableExists(var1, this.tableName)) {
         return var2;
      } else {
         Cursor var3 = var1.query(
            this.tableName,
            new String[]{
               "id",
               "title",
               "uri",
               "stream_keys",
               "custom_cache_key",
               "data",
               "state",
               "start_time_ms",
               "update_time_ms",
               "content_length",
               "stop_reason",
               "failure_reason",
               "percent_downloaded",
               "bytes_downloaded"
            },
            null,
            null,
            null,
            null,
            null
         );

         while (true) {
            try {
               if (!var3.moveToNext()) {
                  break;
               }

               var2.add(getDownloadForCurrentRowV2(var3));
            } catch (Throwable var9) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var8) {
                     var9.addSuppressed(var8);
                     throw var9;
                  }
               }

               throw var9;
            }
         }

         if (var3 != null) {
            var3.close();
         }

         return var2;
      }
   }

   private void putDownloadInternal(Download var1, SQLiteDatabase var2) {
      byte[] var3;
      if (var1.request.keySetId == null) {
         var3 = Util.EMPTY_BYTE_ARRAY;
      } else {
         var3 = var1.request.keySetId;
      }

      ContentValues var4 = new ContentValues();
      var4.put("id", var1.request.id);
      var4.put("mime_type", var1.request.mimeType);
      var4.put("uri", var1.request.uri.toString());
      var4.put("stream_keys", encodeStreamKeys(var1.request.streamKeys));
      var4.put("custom_cache_key", var1.request.customCacheKey);
      var4.put("data", var1.request.data);
      var4.put("state", var1.state);
      var4.put("start_time_ms", var1.startTimeMs);
      var4.put("update_time_ms", var1.updateTimeMs);
      var4.put("content_length", var1.contentLength);
      var4.put("stop_reason", var1.stopReason);
      var4.put("failure_reason", var1.failureReason);
      var4.put("percent_downloaded", var1.getPercentDownloaded());
      var4.put("bytes_downloaded", var1.getBytesDownloaded());
      var4.put("key_set_id", var3);
      var2.replaceOrThrow(this.tableName, null, var4);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Download getDownload(String var1) throws DatabaseIOException {
      this.ensureInitialized();

      SQLiteException var10000;
      label189: {
         try {
            var36 = this.getCursor("id = ?", new String[]{var1});
         } catch (SQLiteException var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label189;
         }

         label190: {
            int var2;
            try {
               var2 = var36.getCount();
            } catch (Throwable var34) {
               var40 = var34;
               boolean var41 = false;
               break label190;
            }

            if (var2 == 0) {
               if (var36 != null) {
                  try {
                     var36.close();
                  } catch (SQLiteException var31) {
                     var10000 = var31;
                     boolean var46 = false;
                     break label189;
                  }
               }

               return null;
            }

            Download var39;
            try {
               var36.moveToNext();
               var39 = getDownloadForCurrentRow(var36);
            } catch (Throwable var33) {
               var40 = var33;
               boolean var42 = false;
               break label190;
            }

            if (var36 != null) {
               try {
                  var36.close();
               } catch (SQLiteException var32) {
                  var10000 = var32;
                  boolean var45 = false;
                  break label189;
               }
            }

            return var39;
         }

         Throwable var3 = var40;
         if (var36 != null) {
            try {
               var36.close();
            } catch (Throwable var30) {
               Throwable var37 = var30;

               label159:
               try {
                  var3.addSuppressed(var37);
                  break label159;
               } catch (SQLiteException var29) {
                  var10000 = var29;
                  boolean var43 = false;
                  break label189;
               }
            }
         }

         try {
            throw var3;
         } catch (SQLiteException var28) {
            var10000 = var28;
            boolean var44 = false;
         }
      }

      SQLiteException var38 = var10000;
      throw new DatabaseIOException(var38);
   }

   @Override
   public DownloadCursor getDownloads(int... var1) throws DatabaseIOException {
      this.ensureInitialized();
      return new DefaultDownloadIndex.DownloadCursorImpl(this.getCursor(getStateQuery(var1), null));
   }

   @Override
   public void putDownload(Download var1) throws DatabaseIOException {
      this.ensureInitialized();

      try {
         this.putDownloadInternal(var1, this.databaseProvider.getWritableDatabase());
      } catch (SQLiteException var2) {
         throw new DatabaseIOException(var2);
      }
   }

   @Override
   public void removeDownload(String var1) throws DatabaseIOException {
      this.ensureInitialized();

      try {
         this.databaseProvider.getWritableDatabase().delete(this.tableName, "id = ?", new String[]{var1});
      } catch (SQLiteException var2) {
         throw new DatabaseIOException(var2);
      }
   }

   @Override
   public void setDownloadingStatesToQueued() throws DatabaseIOException {
      this.ensureInitialized();

      try {
         ContentValues var1 = new ContentValues();
         var1.put("state", 0);
         this.databaseProvider.getWritableDatabase().update(this.tableName, var1, "state = 2", null);
      } catch (SQLException var2) {
         throw new DatabaseIOException(var2);
      }
   }

   @Override
   public void setStatesToRemoving() throws DatabaseIOException {
      this.ensureInitialized();

      try {
         ContentValues var1 = new ContentValues();
         var1.put("state", 5);
         var1.put("failure_reason", 0);
         this.databaseProvider.getWritableDatabase().update(this.tableName, var1, null, null);
      } catch (SQLException var2) {
         throw new DatabaseIOException(var2);
      }
   }

   @Override
   public void setStopReason(int var1) throws DatabaseIOException {
      this.ensureInitialized();

      try {
         ContentValues var2 = new ContentValues();
         var2.put("stop_reason", var1);
         this.databaseProvider.getWritableDatabase().update(this.tableName, var2, WHERE_STATE_IS_TERMINAL, null);
      } catch (SQLException var3) {
         throw new DatabaseIOException(var3);
      }
   }

   @Override
   public void setStopReason(String var1, int var2) throws DatabaseIOException {
      this.ensureInitialized();

      try {
         ContentValues var5 = new ContentValues();
         var5.put("stop_reason", var2);
         SQLiteDatabase var3 = this.databaseProvider.getWritableDatabase();
         String var7 = this.tableName;
         String var6 = WHERE_STATE_IS_TERMINAL;
         var2 = String.valueOf(var6).length();
         StringBuilder var4 = new StringBuilder(var2 + 11);
         var4.append(var6);
         var4.append(" AND ");
         var4.append("id = ?");
         var3.update(var7, var5, var4.toString(), new String[]{var1});
      } catch (SQLException var8) {
         throw new DatabaseIOException(var8);
      }
   }

   private static final class DownloadCursorImpl implements DownloadCursor {
      private final Cursor cursor;

      private DownloadCursorImpl(Cursor var1) {
         this.cursor = var1;
      }

      @Override
      public void close() {
         this.cursor.close();
      }

      @Override
      public int getCount() {
         return this.cursor.getCount();
      }

      @Override
      public Download getDownload() {
         return DefaultDownloadIndex.getDownloadForCurrentRow(this.cursor);
      }

      @Override
      public int getPosition() {
         return this.cursor.getPosition();
      }

      @Override
      public boolean isClosed() {
         return this.cursor.isClosed();
      }

      @Override
      public boolean moveToPosition(int var1) {
         return this.cursor.moveToPosition(var1);
      }
   }
}

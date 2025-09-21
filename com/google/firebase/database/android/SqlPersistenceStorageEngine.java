package com.google.firebase.database.android;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.firebase.database.DatabaseException;
import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.UserWriteRecord;
import com.google.firebase.database.core.persistence.PersistenceStorageEngine;
import com.google.firebase.database.core.persistence.PruneForest;
import com.google.firebase.database.core.persistence.TrackedQuery;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.NodeSizeEstimator;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.NodeUtilities;
import com.google.firebase.database.util.JsonMapper;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;

public class SqlPersistenceStorageEngine implements PersistenceStorageEngine {
   private static final int CHILDREN_NODE_SPLIT_SIZE_THRESHOLD = 16384;
   private static final String CREATE_SERVER_CACHE = "CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);";
   private static final String CREATE_TRACKED_KEYS = "CREATE TABLE trackedKeys (id INTEGER, key TEXT);";
   private static final String CREATE_TRACKED_QUERIES = "CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);";
   private static final String CREATE_WRITES = "CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));";
   private static final String FIRST_PART_KEY = ".part-0000";
   private static final String LOGGER_COMPONENT = "Persistence";
   private static final String PART_KEY_FORMAT = ".part-%04d";
   private static final String PART_KEY_PREFIX = ".part-";
   private static final String PATH_COLUMN_NAME = "path";
   private static final String ROW_ID_COLUMN_NAME = "rowid";
   private static final int ROW_SPLIT_SIZE = 262144;
   private static final String SERVER_CACHE_TABLE = "serverCache";
   private static final String TRACKED_KEYS_ID_COLUMN_NAME = "id";
   private static final String TRACKED_KEYS_KEY_COLUMN_NAME = "key";
   private static final String TRACKED_KEYS_TABLE = "trackedKeys";
   private static final String TRACKED_QUERY_ACTIVE_COLUMN_NAME = "active";
   private static final String TRACKED_QUERY_COMPLETE_COLUMN_NAME = "complete";
   private static final String TRACKED_QUERY_ID_COLUMN_NAME = "id";
   private static final String TRACKED_QUERY_LAST_USE_COLUMN_NAME = "lastUse";
   private static final String TRACKED_QUERY_PARAMS_COLUMN_NAME = "queryParams";
   private static final String TRACKED_QUERY_PATH_COLUMN_NAME = "path";
   private static final String TRACKED_QUERY_TABLE = "trackedQueries";
   private static final Charset UTF8_CHARSET = Charset.forName("UTF-8");
   private static final String VALUE_COLUMN_NAME = "value";
   private static final String WRITES_TABLE = "writes";
   private static final String WRITE_ID_COLUMN_NAME = "id";
   private static final String WRITE_NODE_COLUMN_NAME = "node";
   private static final String WRITE_PART_COLUMN_NAME = "part";
   private static final String WRITE_TYPE_COLUMN_NAME = "type";
   private static final String WRITE_TYPE_MERGE = "m";
   private static final String WRITE_TYPE_OVERWRITE = "o";
   private final SQLiteDatabase database;
   private boolean insideTransaction;
   private final LogWrapper logger;
   private long transactionStart = 0L;

   public SqlPersistenceStorageEngine(Context var1, com.google.firebase.database.core.Context var2, String var3) {
      try {
         var3 = URLEncoder.encode(var3, "utf-8");
      } catch (IOException var4) {
         throw new RuntimeException(var4);
      }

      this.logger = var2.getLogger("Persistence");
      this.database = this.openDatabase(var1, var3);
   }

   private static String buildAncestorWhereClause(Path var0, String[] var1) {
      int var3 = var1.length;
      int var4 = var0.size();
      boolean var5 = true;
      int var2 = 0;
      if (var3 < var4 + 1) {
         var5 = false;
      }

      Utilities.hardAssert(var5);

      StringBuilder var6;
      for (var6 = new StringBuilder("("); !var0.isEmpty(); var2++) {
         var6.append("path");
         var6.append(" = ? OR ");
         var1[var2] = pathToKey(var0);
         var0 = var0.getParent();
      }

      var6.append("path");
      var6.append(" = ?)");
      var1[var2] = pathToKey(Path.getEmptyPath());
      return var6.toString();
   }

   private String commaSeparatedList(Collection<Long> var1) {
      StringBuilder var5 = new StringBuilder();
      Iterator var6 = var1.iterator();
      boolean var2 = true;

      while (var6.hasNext()) {
         long var3 = (Long)var6.next();
         if (!var2) {
            var5.append(",");
         }

         var2 = false;
         var5.append(var3);
      }

      return var5.toString();
   }

   private Node deserializeNode(byte[] var1) {
      try {
         String var2 = new String(var1, UTF8_CHARSET);
         return NodeUtilities.NodeFromJSON(JsonMapper.parseJsonValue(var2));
      } catch (IOException var4) {
         String var5 = new String(var1, UTF8_CHARSET);
         StringBuilder var3 = new StringBuilder();
         var3.append("Could not deserialize node: ");
         var3.append(var5);
         throw new RuntimeException(var3.toString(), var4);
      }
   }

   private byte[] joinBytes(List<byte[]> var1) {
      Iterator var3 = var1.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 += ((byte[])var3.next()).length;
      }

      byte[] var7 = new byte[var2];
      Iterator var4 = var1.iterator();
      var2 = 0;

      while (var4.hasNext()) {
         byte[] var5 = (byte[])var4.next();
         System.arraycopy(var5, 0, var7, var2, var5.length);
         var2 += var5.length;
      }

      return var7;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Node loadNested(Path var1) {
      ArrayList var21 = new ArrayList();
      ArrayList var20 = new ArrayList();
      long var9 = System.currentTimeMillis();
      Cursor var17 = this.loadNestedQuery(var1, new String[]{"path", "value"});
      long var7 = System.currentTimeMillis() - var9;
      long var5 = System.currentTimeMillis();

      while (true) {
         boolean var25 = false /* VF: Semaphore variable */;

         try {
            var25 = true;
            if (!var17.moveToNext()) {
               var25 = false;
               break;
            }

            var21.add(var17.getString(0));
            var20.add(var17.getBlob(1));
            var25 = false;
         } finally {
            if (var25) {
               var17.close();
            }
         }
      }

      var17.close();
      var5 = System.currentTimeMillis() - var5;
      long var11 = System.currentTimeMillis();
      Object var29 = EmptyNode.Empty();
      HashMap var22 = new HashMap();
      int var2 = 0;

      for (boolean var3 = false; var2 < var20.size(); var2++) {
         Path var30;
         Node var32;
         if (((String)var21.get(var2)).endsWith(".part-0000")) {
            String var18 = (String)var21.get(var2);
            var30 = new Path(var18.substring(0, var18.length() - 10));
            int var4 = this.splitNodeRunLength(var30, var21, var2);
            if (this.logger.logsDebug()) {
               LogWrapper var23 = this.logger;
               StringBuilder var19 = new StringBuilder();
               var19.append("Loading split node with ");
               var19.append(var4);
               var19.append(" parts.");
               var23.debug(var19.toString());
            }

            var4 += var2;
            var32 = this.deserializeNode(this.joinBytes(var20.subList(var2, var4)));
            var2 = var4 - 1;
         } else {
            var32 = this.deserializeNode((byte[])var20.get(var2));
            var30 = new Path((String)var21.get(var2));
         }

         if (var30.getBack() != null && var30.getBack().isPriorityChildName()) {
            var22.put(var30, var32);
         } else if (var30.contains(var1)) {
            Utilities.hardAssert(var3 ^ true, "Descendants of path must come after ancestors.");
            var29 = var32.getChild(Path.getRelative(var30, var1));
         } else {
            if (!var1.contains(var30)) {
               throw new IllegalStateException(String.format("Loading an unrelated row with path %s for %s", var30, var1));
            }

            var29 = ((Node)var29).updateChild(Path.getRelative(var1, var30), var32);
            var3 = true;
         }
      }

      for (Entry var33 : var22.entrySet()) {
         var29 = ((Node)var29).updateChild(Path.getRelative(var1, (Path)var33.getKey()), (Node)var33.getValue());
      }

      long var13 = System.currentTimeMillis();
      long var15 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger
            .debug(
               String.format(
                  Locale.US,
                  "Loaded a total of %d rows for a total of %d nodes at %s in %dms (Query: %dms, Loading: %dms, Serializing: %dms)",
                  var20.size(),
                  NodeSizeEstimator.nodeCount((Node)var29),
                  var1,
                  var15 - var9,
                  var7,
                  var5,
                  var13 - var11
               )
            );
      }

      return (Node)var29;
   }

   private Cursor loadNestedQuery(Path var1, String[] var2) {
      String var4 = pathToKey(var1);
      String var3 = pathPrefixStartToPrefixEnd(var4);
      String[] var5 = new String[var1.size() + 3];
      String var6 = buildAncestorWhereClause(var1, var5);
      StringBuilder var7 = new StringBuilder();
      var7.append(var6);
      var7.append(" OR (path > ? AND path < ?)");
      var6 = var7.toString();
      var5[var1.size() + 1] = var4;
      var5[var1.size() + 2] = var3;
      return this.database.query("serverCache", var2, var6, var5, null, null, "path");
   }

   private SQLiteDatabase openDatabase(Context var1, String var2) {
      SqlPersistenceStorageEngine.PersistentCacheOpenHelper var4 = new SqlPersistenceStorageEngine.PersistentCacheOpenHelper(var1, var2);

      try {
         SQLiteDatabase var5 = var4.getWritableDatabase();
         var5.rawQuery("PRAGMA locking_mode = EXCLUSIVE", null).close();
         var5.beginTransaction();
         var5.endTransaction();
         return var5;
      } catch (SQLiteException var3) {
         if (var3 instanceof SQLiteDatabaseLockedException) {
            throw new DatabaseException(
               "Failed to gain exclusive lock to Firebase Database's offline persistence. This generally means you are using Firebase Database from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing FirebaseDatabase in your Application class. If you are intentionally using Firebase Database from multiple processes, you can only enable offline persistence (i.e. call setPersistenceEnabled(true)) in one of them.",
               var3
            );
         } else {
            throw var3;
         }
      }
   }

   private String partKey(Path var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(pathToKey(var1));
      var3.append(String.format(Locale.US, ".part-%04d", var2));
      return var3.toString();
   }

   private static String pathPrefixStartToPrefixEnd(String var0) {
      Utilities.hardAssert(var0.endsWith("/"), "Path keys must end with a '/'");
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.substring(0, var0.length() - 1));
      var1.append('0');
      return var1.toString();
   }

   private static String pathToKey(Path var0) {
      if (var0.isEmpty()) {
         return "/";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(var0.toString());
         var1.append("/");
         return var1.toString();
      }
   }

   private void pruneTreeRecursive(Path var1, Path var2, ImmutableTree<Long> var3, ImmutableTree<Long> var4, PruneForest var5, List<Pair<Path, Node>> var6) {
      if (var3.getValue() != null) {
         int var7 = var5.foldKeptNodes(0, new ImmutableTree.TreeVisitor<Void, Integer>(this, var4) {
            final SqlPersistenceStorageEngine this$0;
            final ImmutableTree val$rowIdsToKeep;

            {
               this.this$0 = var1;
               this.val$rowIdsToKeep = var2;
            }

            public Integer onNodeValue(Path var1, Void var2, Integer var3) {
               int var4;
               if (this.val$rowIdsToKeep.get(var1) == null) {
                  var4 = var3 + 1;
               } else {
                  var4 = var3;
               }

               return var4;
            }
         });
         if (var7 > 0) {
            var1 = var1.child(var2);
            if (this.logger.logsDebug()) {
               this.logger.debug(String.format(Locale.US, "Need to rewrite %d nodes below path %s", var7, var1));
            }

            var5.foldKeptNodes(null, new ImmutableTree.TreeVisitor<Void, Void>(this, var4, var6, var2, this.loadNested(var1)) {
               final SqlPersistenceStorageEngine this$0;
               final Node val$currentNode;
               final Path val$relativePath;
               final ImmutableTree val$rowIdsToKeep;
               final List val$rowsToResaveAccumulator;

               {
                  this.this$0 = var1;
                  this.val$rowIdsToKeep = var2;
                  this.val$rowsToResaveAccumulator = var3;
                  this.val$relativePath = var4;
                  this.val$currentNode = var5;
               }

               public Void onNodeValue(Path var1, Void var2, Void var3) {
                  if (this.val$rowIdsToKeep.get(var1) == null) {
                     this.val$rowsToResaveAccumulator.add(new Pair<>(this.val$relativePath.child(var1), this.val$currentNode.getChild(var1)));
                  }

                  return null;
               }
            });
         }
      } else {
         for (Entry var9 : var3.getChildren()) {
            ChildKey var10 = (ChildKey)var9.getKey();
            PruneForest var8 = var5.child((ChildKey)var9.getKey());
            this.pruneTreeRecursive(var1, var2.child(var10), (ImmutableTree<Long>)var9.getValue(), var4.getChild(var10), var8, var6);
         }
      }
   }

   private int removeNested(String var1, Path var2) {
      String var4 = pathToKey(var2);
      String var3 = pathPrefixStartToPrefixEnd(var4);
      return this.database.delete(var1, "path >= ? AND path < ?", new String[]{var4, var3});
   }

   private int saveNested(Path var1, Node var2) {
      long var5 = NodeSizeEstimator.estimateSerializedNodeSize(var2);
      if (var2 instanceof ChildrenNode && var5 > 16384L) {
         boolean var7 = this.logger.logsDebug();
         int var3 = 0;
         if (var7) {
            this.logger
               .debug(
                  String.format(Locale.US, "Node estimated serialized size at path %s of %d bytes exceeds limit of %d bytes. Splitting up.", var1, var5, 16384)
               );
         }

         for (NamedNode var8 : var2) {
            var3 += this.saveNested(var1.child(var8.getName()), var8.getNode());
         }

         int var4 = var3;
         if (!var2.getPriority().isEmpty()) {
            this.saveNode(var1.child(ChildKey.getPriorityKey()), var2.getPriority());
            var4 = var3 + 1;
         }

         this.saveNode(var1, EmptyNode.Empty());
         return var4 + 1;
      } else {
         this.saveNode(var1, var2);
         return 1;
      }
   }

   private void saveNode(Path var1, Node var2) {
      byte[] var8 = this.serializeObject(var2.getValue(true));
      if (var8.length >= 262144) {
         List var9 = splitBytes(var8, 262144);
         boolean var5 = this.logger.logsDebug();
         byte var4 = 0;
         int var3 = var4;
         if (var5) {
            LogWrapper var6 = this.logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("Saving huge leaf node with ");
            var7.append(var9.size());
            var7.append(" parts.");
            var6.debug(var7.toString());
            var3 = var4;
         }

         while (var3 < var9.size()) {
            ContentValues var10 = new ContentValues();
            var10.put("path", this.partKey(var1, var3));
            var10.put("value", (byte[])var9.get(var3));
            this.database.insertWithOnConflict("serverCache", null, var10, 5);
            var3++;
         }
      } else {
         ContentValues var11 = new ContentValues();
         var11.put("path", pathToKey(var1));
         var11.put("value", var8);
         this.database.insertWithOnConflict("serverCache", null, var11, 5);
      }
   }

   private void saveWrite(Path var1, long var2, String var4, byte[] var5) {
      this.verifyInsideTransaction();
      SQLiteDatabase var7 = this.database;
      int var6 = 0;
      var7.delete("writes", "id = ?", new String[]{String.valueOf(var2)});
      if (var5.length >= 262144) {
         for (List var8 = splitBytes(var5, 262144); var6 < var8.size(); var6++) {
            ContentValues var9 = new ContentValues();
            var9.put("id", var2);
            var9.put("path", pathToKey(var1));
            var9.put("type", var4);
            var9.put("part", var6);
            var9.put("node", (byte[])var8.get(var6));
            this.database.insertWithOnConflict("writes", null, var9, 5);
         }
      } else {
         ContentValues var10 = new ContentValues();
         var10.put("id", var2);
         var10.put("path", pathToKey(var1));
         var10.put("type", var4);
         var10.put("part", (Integer)null);
         var10.put("node", var5);
         this.database.insertWithOnConflict("writes", null, var10, 5);
      }
   }

   private byte[] serializeObject(Object var1) {
      try {
         return JsonMapper.serializeJsonValue(var1).getBytes(UTF8_CHARSET);
      } catch (IOException var2) {
         throw new RuntimeException("Could not serialize leaf node", var2);
      }
   }

   private static List<byte[]> splitBytes(byte[] var0, int var1) {
      int var3 = (var0.length - 1) / var1 + 1;
      ArrayList var6 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         int var5 = var0.length;
         int var4 = var2 * var1;
         var5 = Math.min(var1, var5 - var4);
         byte[] var7 = new byte[var5];
         System.arraycopy(var0, var4, var7, 0, var5);
         var6.add(var7);
      }

      return var6;
   }

   private int splitNodeRunLength(Path var1, List<String> var2, int var3) {
      int var4 = var3 + 1;
      String var5 = pathToKey(var1);
      if (!((String)var2.get(var3)).startsWith(var5)) {
         throw new IllegalStateException("Extracting split nodes needs to start with path prefix");
      } else {
         while (var4 < var2.size() && ((String)var2.get(var4)).equals(this.partKey(var1, var4 - var3))) {
            var4++;
         }

         if (var4 < var2.size()) {
            String var7 = (String)var2.get(var4);
            StringBuilder var6 = new StringBuilder();
            var6.append(var5);
            var6.append(".part-");
            if (var7.startsWith(var6.toString())) {
               throw new IllegalStateException("Run did not finish with all parts");
            }
         }

         return var4 - var3;
      }
   }

   private void updateServerCache(Path var1, Node var2, boolean var3) {
      long var8 = System.currentTimeMillis();
      int var4;
      int var5;
      if (!var3) {
         var4 = this.removeNested("serverCache", var1);
         var5 = this.saveNested(var1, var2);
      } else {
         Iterator var11 = var2.iterator();
         var5 = 0;
         var4 = 0;

         while (var11.hasNext()) {
            NamedNode var10 = (NamedNode)var11.next();
            var4 += this.removeNested("serverCache", var1.child(var10.getName()));
            var5 += this.saveNested(var1.child(var10.getName()), var10.getNode());
         }
      }

      long var6 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger
            .debug(
               String.format(Locale.US, "Persisted a total of %d rows and deleted %d rows for a set at %s in %dms", var5, var4, var1.toString(), var6 - var8)
            );
      }
   }

   private void verifyInsideTransaction() {
      Utilities.hardAssert(this.insideTransaction, "Transaction expected to already be in progress.");
   }

   @Override
   public void beginTransaction() {
      Utilities.hardAssert(this.insideTransaction ^ true, "runInTransaction called when an existing transaction is already in progress.");
      if (this.logger.logsDebug()) {
         this.logger.debug("Starting transaction.");
      }

      this.database.beginTransaction();
      this.insideTransaction = true;
      this.transactionStart = System.currentTimeMillis();
   }

   @Override
   public void close() {
      this.database.close();
   }

   @Override
   public void deleteTrackedQuery(long var1) {
      this.verifyInsideTransaction();
      String var3 = String.valueOf(var1);
      this.database.delete("trackedQueries", "id = ?", new String[]{var3});
      this.database.delete("trackedKeys", "id = ?", new String[]{var3});
   }

   @Override
   public void endTransaction() {
      this.database.endTransaction();
      this.insideTransaction = false;
      long var3 = System.currentTimeMillis();
      long var1 = this.transactionStart;
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Transaction completed. Elapsed: %dms", var3 - var1));
      }
   }

   @Override
   public List<TrackedQuery> loadTrackedQueries() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic java/lang/System.currentTimeMillis ()J
      // 003: lstore 1
      // 004: aload 0
      // 005: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.database Landroid/database/sqlite/SQLiteDatabase;
      // 008: ldc "trackedQueries"
      // 00a: bipush 6
      // 00c: anewarray 241
      // 00f: dup
      // 010: bipush 0
      // 011: ldc "id"
      // 013: aastore
      // 014: dup
      // 015: bipush 1
      // 016: ldc "path"
      // 018: aastore
      // 019: dup
      // 01a: bipush 2
      // 01b: ldc "queryParams"
      // 01d: aastore
      // 01e: dup
      // 01f: bipush 3
      // 020: ldc "lastUse"
      // 022: aastore
      // 023: dup
      // 024: bipush 4
      // 025: ldc "complete"
      // 027: aastore
      // 028: dup
      // 029: bipush 5
      // 02a: ldc "active"
      // 02c: aastore
      // 02d: aconst_null
      // 02e: aconst_null
      // 02f: aconst_null
      // 030: aconst_null
      // 031: ldc "id"
      // 033: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 036: astore 9
      // 038: new java/util/ArrayList
      // 03b: dup
      // 03c: invokespecial java/util/ArrayList.<init> ()V
      // 03f: astore 10
      // 041: aload 9
      // 043: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 048: ifeq 0e3
      // 04b: aload 9
      // 04d: bipush 0
      // 04e: invokeinterface android/database/Cursor.getLong (I)J 2
      // 053: lstore 5
      // 055: new com/google/firebase/database/core/Path
      // 058: astore 11
      // 05a: aload 11
      // 05c: aload 9
      // 05e: bipush 1
      // 05f: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 064: invokespecial com/google/firebase/database/core/Path.<init> (Ljava/lang/String;)V
      // 067: aload 9
      // 069: bipush 2
      // 06a: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 06f: astore 12
      // 071: aload 12
      // 073: invokestatic com/google/firebase/database/util/JsonMapper.parseJson (Ljava/lang/String;)Ljava/util/Map;
      // 076: astore 12
      // 078: aload 11
      // 07a: aload 12
      // 07c: invokestatic com/google/firebase/database/core/view/QuerySpec.fromPathAndQueryObject (Lcom/google/firebase/database/core/Path;Ljava/util/Map;)Lcom/google/firebase/database/core/view/QuerySpec;
      // 07f: astore 12
      // 081: aload 9
      // 083: bipush 3
      // 084: invokeinterface android/database/Cursor.getLong (I)J 2
      // 089: lstore 3
      // 08a: aload 9
      // 08c: bipush 4
      // 08d: invokeinterface android/database/Cursor.getInt (I)I 2
      // 092: ifeq 09b
      // 095: bipush 1
      // 096: istore 7
      // 098: goto 09e
      // 09b: bipush 0
      // 09c: istore 7
      // 09e: aload 9
      // 0a0: bipush 5
      // 0a1: invokeinterface android/database/Cursor.getInt (I)I 2
      // 0a6: ifeq 0af
      // 0a9: bipush 1
      // 0aa: istore 8
      // 0ac: goto 0b2
      // 0af: bipush 0
      // 0b0: istore 8
      // 0b2: new com/google/firebase/database/core/persistence/TrackedQuery
      // 0b5: astore 11
      // 0b7: aload 11
      // 0b9: lload 5
      // 0bb: aload 12
      // 0bd: lload 3
      // 0be: iload 7
      // 0c0: iload 8
      // 0c2: invokespecial com/google/firebase/database/core/persistence/TrackedQuery.<init> (JLcom/google/firebase/database/core/view/QuerySpec;JZZ)V
      // 0c5: aload 10
      // 0c7: aload 11
      // 0c9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0ce: pop
      // 0cf: goto 041
      // 0d2: astore 10
      // 0d4: new java/lang/RuntimeException
      // 0d7: astore 11
      // 0d9: aload 11
      // 0db: aload 10
      // 0dd: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/Throwable;)V
      // 0e0: aload 11
      // 0e2: athrow
      // 0e3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e6: lstore 3
      // 0e7: aload 0
      // 0e8: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.logger Lcom/google/firebase/database/logging/LogWrapper;
      // 0eb: invokevirtual com/google/firebase/database/logging/LogWrapper.logsDebug ()Z
      // 0ee: ifeq 11f
      // 0f1: aload 0
      // 0f2: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.logger Lcom/google/firebase/database/logging/LogWrapper;
      // 0f5: getstatic java/util/Locale.US Ljava/util/Locale;
      // 0f8: ldc_w "Loaded %d tracked queries in %dms"
      // 0fb: bipush 2
      // 0fc: anewarray 4
      // 0ff: dup
      // 100: bipush 0
      // 101: aload 10
      // 103: invokeinterface java/util/List.size ()I 1
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: aastore
      // 10c: dup
      // 10d: bipush 1
      // 10e: lload 3
      // 10f: lload 1
      // 110: lsub
      // 111: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 114: aastore
      // 115: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 118: bipush 0
      // 119: anewarray 4
      // 11c: invokevirtual com/google/firebase/database/logging/LogWrapper.debug (Ljava/lang/String;[Ljava/lang/Object;)V
      // 11f: aload 9
      // 121: invokeinterface android/database/Cursor.close ()V 1
      // 126: aload 10
      // 128: areturn
      // 129: astore 10
      // 12b: aload 9
      // 12d: invokeinterface android/database/Cursor.close ()V 1
      // 132: aload 10
      // 134: athrow
   }

   @Override
   public Set<ChildKey> loadTrackedQueryKeys(long var1) {
      return this.loadTrackedQueryKeys(Collections.singleton(var1));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Set<ChildKey> loadTrackedQueryKeys(Set<Long> var1) {
      long var4 = System.currentTimeMillis();
      StringBuilder var6 = new StringBuilder();
      var6.append("id IN (");
      var6.append(this.commaSeparatedList(var1));
      var6.append(")");
      String var11 = var6.toString();
      Cursor var12 = this.database.query(true, "trackedKeys", new String[]{"key"}, var11, null, null, null, null, null);
      HashSet var7 = new HashSet();

      while (true) {
         boolean var9 = false /* VF: Semaphore variable */;

         try {
            var9 = true;
            if (!var12.moveToNext()) {
               long var2 = System.currentTimeMillis();
               if (this.logger.logsDebug()) {
                  this.logger
                     .debug(
                        String.format(Locale.US, "Loaded %d tracked queries keys for tracked queries %s in %dms", var7.size(), var1.toString(), var2 - var4)
                     );
                  var9 = false;
               } else {
                  var9 = false;
               }
               break;
            }

            var7.add(ChildKey.fromString(var12.getString(0)));
            var9 = false;
         } finally {
            if (var9) {
               var12.close();
            }
         }
      }

      var12.close();
      return var7;
   }

   @Override
   public List<UserWriteRecord> loadUserWrites() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic java/lang/System.currentTimeMillis ()J
      // 003: lstore 1
      // 004: aload 0
      // 005: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.database Landroid/database/sqlite/SQLiteDatabase;
      // 008: ldc "writes"
      // 00a: bipush 5
      // 00b: anewarray 241
      // 00e: dup
      // 00f: bipush 0
      // 010: ldc "id"
      // 012: aastore
      // 013: dup
      // 014: bipush 1
      // 015: ldc "path"
      // 017: aastore
      // 018: dup
      // 019: bipush 2
      // 01a: ldc "type"
      // 01c: aastore
      // 01d: dup
      // 01e: bipush 3
      // 01f: ldc "part"
      // 021: aastore
      // 022: dup
      // 023: bipush 4
      // 024: ldc "node"
      // 026: aastore
      // 027: aconst_null
      // 028: aconst_null
      // 029: aconst_null
      // 02a: aconst_null
      // 02b: ldc_w "id, part"
      // 02e: invokevirtual android/database/sqlite/SQLiteDatabase.query (Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
      // 031: astore 6
      // 033: new java/util/ArrayList
      // 036: dup
      // 037: invokespecial java/util/ArrayList.<init> ()V
      // 03a: astore 7
      // 03c: aload 6
      // 03e: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 043: ifeq 156
      // 046: aload 6
      // 048: bipush 0
      // 049: invokeinterface android/database/Cursor.getLong (I)J 2
      // 04e: lstore 3
      // 04f: new com/google/firebase/database/core/Path
      // 052: astore 8
      // 054: aload 8
      // 056: aload 6
      // 058: bipush 1
      // 059: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 05e: invokespecial com/google/firebase/database/core/Path.<init> (Ljava/lang/String;)V
      // 061: aload 6
      // 063: bipush 2
      // 064: invokeinterface android/database/Cursor.getString (I)Ljava/lang/String; 2
      // 069: astore 9
      // 06b: aload 6
      // 06d: bipush 3
      // 06e: invokeinterface android/database/Cursor.isNull (I)Z 2
      // 073: ifeq 083
      // 076: aload 6
      // 078: bipush 4
      // 079: invokeinterface android/database/Cursor.getBlob (I)[B 2
      // 07e: astore 5
      // 080: goto 0c4
      // 083: new java/util/ArrayList
      // 086: astore 5
      // 088: aload 5
      // 08a: invokespecial java/util/ArrayList.<init> ()V
      // 08d: aload 5
      // 08f: aload 6
      // 091: bipush 4
      // 092: invokeinterface android/database/Cursor.getBlob (I)[B 2
      // 097: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 09c: pop
      // 09d: aload 6
      // 09f: invokeinterface android/database/Cursor.moveToNext ()Z 1
      // 0a4: ifeq 0b4
      // 0a7: aload 6
      // 0a9: bipush 0
      // 0aa: invokeinterface android/database/Cursor.getLong (I)J 2
      // 0af: lload 3
      // 0b0: lcmp
      // 0b1: ifeq 08d
      // 0b4: aload 6
      // 0b6: invokeinterface android/database/Cursor.moveToPrevious ()Z 1
      // 0bb: pop
      // 0bc: aload 0
      // 0bd: aload 5
      // 0bf: invokespecial com/google/firebase/database/android/SqlPersistenceStorageEngine.joinBytes (Ljava/util/List;)[B
      // 0c2: astore 5
      // 0c4: new java/lang/String
      // 0c7: astore 10
      // 0c9: aload 10
      // 0cb: aload 5
      // 0cd: getstatic com/google/firebase/database/android/SqlPersistenceStorageEngine.UTF8_CHARSET Ljava/nio/charset/Charset;
      // 0d0: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 0d3: aload 10
      // 0d5: invokestatic com/google/firebase/database/util/JsonMapper.parseJsonValue (Ljava/lang/String;)Ljava/lang/Object;
      // 0d8: astore 5
      // 0da: ldc "o"
      // 0dc: aload 9
      // 0de: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0e1: ifeq 0fe
      // 0e4: aload 5
      // 0e6: invokestatic com/google/firebase/database/snapshot/NodeUtilities.NodeFromJSON (Ljava/lang/Object;)Lcom/google/firebase/database/snapshot/Node;
      // 0e9: astore 9
      // 0eb: new com/google/firebase/database/core/UserWriteRecord
      // 0ee: astore 5
      // 0f0: aload 5
      // 0f2: lload 3
      // 0f3: aload 8
      // 0f5: aload 9
      // 0f7: bipush 1
      // 0f8: invokespecial com/google/firebase/database/core/UserWriteRecord.<init> (JLcom/google/firebase/database/core/Path;Lcom/google/firebase/database/snapshot/Node;Z)V
      // 0fb: goto 11c
      // 0fe: ldc "m"
      // 100: aload 9
      // 102: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 105: ifeq 129
      // 108: new com/google/firebase/database/core/UserWriteRecord
      // 10b: dup
      // 10c: lload 3
      // 10d: aload 8
      // 10f: aload 5
      // 111: checkcast java/util/Map
      // 114: invokestatic com/google/firebase/database/core/CompoundWrite.fromValue (Ljava/util/Map;)Lcom/google/firebase/database/core/CompoundWrite;
      // 117: invokespecial com/google/firebase/database/core/UserWriteRecord.<init> (JLcom/google/firebase/database/core/Path;Lcom/google/firebase/database/core/CompoundWrite;)V
      // 11a: astore 5
      // 11c: aload 7
      // 11e: aload 5
      // 120: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 125: pop
      // 126: goto 03c
      // 129: new java/lang/IllegalStateException
      // 12c: astore 5
      // 12e: new java/lang/StringBuilder
      // 131: astore 7
      // 133: aload 7
      // 135: invokespecial java/lang/StringBuilder.<init> ()V
      // 138: aload 7
      // 13a: ldc_w "Got invalid write type: "
      // 13d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 140: pop
      // 141: aload 7
      // 143: aload 9
      // 145: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 148: pop
      // 149: aload 5
      // 14b: aload 7
      // 14d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 150: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 153: aload 5
      // 155: athrow
      // 156: invokestatic java/lang/System.currentTimeMillis ()J
      // 159: lstore 3
      // 15a: aload 0
      // 15b: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.logger Lcom/google/firebase/database/logging/LogWrapper;
      // 15e: invokevirtual com/google/firebase/database/logging/LogWrapper.logsDebug ()Z
      // 161: ifeq 192
      // 164: aload 0
      // 165: getfield com/google/firebase/database/android/SqlPersistenceStorageEngine.logger Lcom/google/firebase/database/logging/LogWrapper;
      // 168: getstatic java/util/Locale.US Ljava/util/Locale;
      // 16b: ldc_w "Loaded %d writes in %dms"
      // 16e: bipush 2
      // 16f: anewarray 4
      // 172: dup
      // 173: bipush 0
      // 174: aload 7
      // 176: invokeinterface java/util/List.size ()I 1
      // 17b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 17e: aastore
      // 17f: dup
      // 180: bipush 1
      // 181: lload 3
      // 182: lload 1
      // 183: lsub
      // 184: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 187: aastore
      // 188: invokestatic java/lang/String.format (Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 18b: bipush 0
      // 18c: anewarray 4
      // 18f: invokevirtual com/google/firebase/database/logging/LogWrapper.debug (Ljava/lang/String;[Ljava/lang/Object;)V
      // 192: aload 6
      // 194: invokeinterface android/database/Cursor.close ()V 1
      // 199: aload 7
      // 19b: areturn
      // 19c: astore 5
      // 19e: goto 1b5
      // 1a1: astore 5
      // 1a3: new java/lang/RuntimeException
      // 1a6: astore 7
      // 1a8: aload 7
      // 1aa: ldc_w "Failed to load writes"
      // 1ad: aload 5
      // 1af: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b2: aload 7
      // 1b4: athrow
      // 1b5: aload 6
      // 1b7: invokeinterface android/database/Cursor.close ()V 1
      // 1bc: aload 5
      // 1be: athrow
   }

   @Override
   public void mergeIntoServerCache(Path var1, CompoundWrite var2) {
      this.verifyInsideTransaction();
      long var5 = System.currentTimeMillis();
      Iterator var10 = var2.iterator();
      int var4 = 0;
      int var3 = 0;

      while (var10.hasNext()) {
         Entry var9 = (Entry)var10.next();
         var4 += this.removeNested("serverCache", var1.child((Path)var9.getKey()));
         var3 += this.saveNested(var1.child((Path)var9.getKey()), (Node)var9.getValue());
      }

      long var7 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger
            .debug(
               String.format(Locale.US, "Persisted a total of %d rows and deleted %d rows for a merge at %s in %dms", var3, var4, var1.toString(), var7 - var5)
            );
      }
   }

   @Override
   public void mergeIntoServerCache(Path var1, Node var2) {
      this.verifyInsideTransaction();
      this.updateServerCache(var1, var2, true);
   }

   @Override
   public void overwriteServerCache(Path var1, Node var2) {
      this.verifyInsideTransaction();
      this.updateServerCache(var1, var2, false);
   }

   @Override
   public void pruneCache(Path var1, PruneForest var2) {
      if (var2.prunesAnything()) {
         this.verifyInsideTransaction();
         long var5 = System.currentTimeMillis();
         Cursor var11 = this.loadNestedQuery(var1, new String[]{"rowid", "path"});
         ImmutableTree var9 = new ImmutableTree(null);
         ImmutableTree var10 = new ImmutableTree(null);

         while (var11.moveToNext()) {
            long var7 = var11.getLong(0);
            Path var12 = new Path(var11.getString(1));
            if (!var1.contains(var12)) {
               LogWrapper var13 = this.logger;
               StringBuilder var14 = new StringBuilder();
               var14.append("We are pruning at ");
               var14.append(var1);
               var14.append(" but we have data stored higher up at ");
               var14.append(var12);
               var14.append(". Ignoring.");
               var13.warn(var14.toString());
            } else {
               Path var22 = Path.getRelative(var1, var12);
               if (var2.shouldPruneUnkeptDescendants(var22)) {
                  var9 = var9.set(var22, var7);
               } else if (var2.shouldKeep(var22)) {
                  var10 = var10.set(var22, var7);
               } else {
                  LogWrapper var23 = this.logger;
                  StringBuilder var24 = new StringBuilder();
                  var24.append("We are pruning at ");
                  var24.append(var1);
                  var24.append(" and have data at ");
                  var24.append(var12);
                  var24.append(" that isn't marked for pruning or keeping. Ignoring.");
                  var23.warn(var24.toString());
               }
            }
         }

         int var3;
         int var4;
         if (!var9.isEmpty()) {
            ArrayList var21 = new ArrayList();
            this.pruneTreeRecursive(var1, Path.getEmptyPath(), var9, var10, var2, var21);
            Collection var15 = var9.values();
            StringBuilder var17 = new StringBuilder();
            var17.append("rowid IN (");
            var17.append(this.commaSeparatedList(var15));
            var17.append(")");
            String var18 = var17.toString();
            this.database.delete("serverCache", var18, null);

            for (Pair var20 : var21) {
               this.saveNested(var1.child((Path)var20.getFirst()), (Node)var20.getSecond());
            }

            var3 = var15.size();
            var4 = var21.size();
         } else {
            var3 = 0;
            var4 = 0;
         }

         long var16 = System.currentTimeMillis();
         if (this.logger.logsDebug()) {
            this.logger.debug(String.format(Locale.US, "Pruned %d rows with %d nodes resaved in %dms", var3, var4, var16 - var5));
         }
      }
   }

   public void purgeCache() {
      this.verifyInsideTransaction();
      this.database.delete("serverCache", null, null);
      this.database.delete("writes", null, null);
      this.database.delete("trackedQueries", null, null);
      this.database.delete("trackedKeys", null, null);
   }

   @Override
   public void removeAllUserWrites() {
      this.verifyInsideTransaction();
      long var4 = System.currentTimeMillis();
      int var1 = this.database.delete("writes", null, null);
      long var2 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Deleted %d (all) write(s) in %dms", var1, var2 - var4));
      }
   }

   @Override
   public void removeUserWrite(long var1) {
      this.verifyInsideTransaction();
      long var6 = System.currentTimeMillis();
      int var3 = this.database.delete("writes", "id = ?", new String[]{String.valueOf(var1)});
      long var4 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Deleted %d write(s) with writeId %d in %dms", var3, var1, var4 - var6));
      }
   }

   @Override
   public void resetPreviouslyActiveTrackedQueries(long var1) {
      this.verifyInsideTransaction();
      long var3 = System.currentTimeMillis();
      ContentValues var5 = new ContentValues();
      var5.put("active", false);
      var5.put("lastUse", var1);
      this.database.updateWithOnConflict("trackedQueries", var5, "active = 1", new String[0], 5);
      var1 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Reset active tracked queries in %dms", var1 - var3));
      }
   }

   @Override
   public void saveTrackedQuery(TrackedQuery var1) {
      this.verifyInsideTransaction();
      long var4 = System.currentTimeMillis();
      ContentValues var6 = new ContentValues();
      var6.put("id", var1.id);
      var6.put("path", pathToKey(var1.querySpec.getPath()));
      var6.put("queryParams", var1.querySpec.getParams().toJSON());
      var6.put("lastUse", var1.lastUse);
      var6.put("complete", var1.complete);
      var6.put("active", var1.active);
      this.database.insertWithOnConflict("trackedQueries", null, var6, 5);
      long var2 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Saved new tracked query in %dms", var2 - var4));
      }
   }

   @Override
   public void saveTrackedQueryKeys(long var1, Set<ChildKey> var3) {
      this.verifyInsideTransaction();
      long var6 = System.currentTimeMillis();
      this.database.delete("trackedKeys", "id = ?", new String[]{String.valueOf(var1)});

      for (ChildKey var10 : var3) {
         ContentValues var8 = new ContentValues();
         var8.put("id", var1);
         var8.put("key", var10.asString());
         this.database.insertWithOnConflict("trackedKeys", null, var8, 5);
      }

      long var4 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Set %d tracked query keys for tracked query %d in %dms", var3.size(), var1, var4 - var6));
      }
   }

   @Override
   public void saveUserMerge(Path var1, CompoundWrite var2, long var3) {
      this.verifyInsideTransaction();
      long var5 = System.currentTimeMillis();
      this.saveWrite(var1, var3, "m", this.serializeObject(var2.getValue(true)));
      var3 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Persisted user merge in %dms", var3 - var5));
      }
   }

   @Override
   public void saveUserOverwrite(Path var1, Node var2, long var3) {
      this.verifyInsideTransaction();
      long var5 = System.currentTimeMillis();
      this.saveWrite(var1, var3, "o", this.serializeObject(var2.getValue(true)));
      var3 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger.debug(String.format(Locale.US, "Persisted user overwrite in %dms", var3 - var5));
      }
   }

   @Override
   public Node serverCache(Path var1) {
      return this.loadNested(var1);
   }

   @Override
   public long serverCacheEstimatedSizeInBytes() {
      String var3 = String.format("SELECT sum(length(%s) + length(%s)) FROM %s", "value", "path", "serverCache");
      Cursor var7 = this.database.rawQuery(var3, null);

      long var1;
      try {
         if (!var7.moveToFirst()) {
            IllegalStateException var4 = new IllegalStateException("Couldn't read database result!");
            throw var4;
         }

         var1 = var7.getLong(0);
      } finally {
         var7.close();
      }

      return var1;
   }

   @Override
   public void setTransactionSuccessful() {
      this.database.setTransactionSuccessful();
   }

   @Override
   public void updateTrackedQueryKeys(long var1, Set<ChildKey> var3, Set<ChildKey> var4) {
      this.verifyInsideTransaction();
      long var5 = System.currentTimeMillis();

      for (ChildKey var9 : var4) {
         this.database.delete("trackedKeys", "id = ? AND key = ?", new String[]{String.valueOf(var1), var9.asString()});
      }

      for (ChildKey var13 : var3) {
         ContentValues var11 = new ContentValues();
         var11.put("id", var1);
         var11.put("key", var13.asString());
         this.database.insertWithOnConflict("trackedKeys", null, var11, 5);
      }

      long var7 = System.currentTimeMillis();
      if (this.logger.logsDebug()) {
         this.logger
            .debug(
               String.format(
                  Locale.US, "Updated tracked query keys (%d added, %d removed) for tracked query id %d in %dms", var3.size(), var4.size(), var1, var7 - var5
               )
            );
      }
   }

   private static class PersistentCacheOpenHelper extends SQLiteOpenHelper {
      private static final int DATABASE_VERSION = 2;

      public PersistentCacheOpenHelper(Context var1, String var2) {
         super(var1, var2, null, 2);
      }

      private void dropTable(SQLiteDatabase var1, String var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("DROP TABLE IF EXISTS ");
         var3.append(var2);
         var1.execSQL(var3.toString());
      }

      public void onCreate(SQLiteDatabase var1) {
         var1.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
         var1.execSQL("CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));");
         var1.execSQL("CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);");
         var1.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
      }

      public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
         boolean var4;
         if (var3 == 2) {
            var4 = true;
         } else {
            var4 = false;
         }

         Utilities.hardAssert(var4, "Why is onUpgrade() called with a different version?");
         if (var2 <= 1) {
            this.dropTable(var1, "serverCache");
            var1.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
            this.dropTable(var1, "complete");
            var1.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
            var1.execSQL(
               "CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);"
            );
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("We don't handle upgrading to ");
            var5.append(var3);
            throw new AssertionError(var5.toString());
         }
      }
   }
}

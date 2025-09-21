package com.google.android.exoplayer2.upstream.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.DatabaseProvider;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.AtomicFile;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.Map.Entry;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

class CachedContentIndex {
   static final String FILE_NAME_ATOMIC = "cached_content_index.exi";
   private static final int INCREMENTAL_METADATA_READ_LENGTH = 10485760;
   private final SparseArray<String> idToKey;
   private final HashMap<String, CachedContent> keyToContent;
   private final SparseBooleanArray newIds;
   private CachedContentIndex.Storage previousStorage;
   private final SparseBooleanArray removedIds;
   private CachedContentIndex.Storage storage;

   public CachedContentIndex(DatabaseProvider var1) {
      this(var1, null, null, false, false);
   }

   public CachedContentIndex(DatabaseProvider var1, File var2, byte[] var3, boolean var4, boolean var5) {
      boolean var6;
      if (var1 == null && var2 == null) {
         var6 = false;
      } else {
         var6 = true;
      }

      Assertions.checkState(var6);
      this.keyToContent = new HashMap<>();
      this.idToKey = new SparseArray();
      this.removedIds = new SparseBooleanArray();
      this.newIds = new SparseBooleanArray();
      CachedContentIndex.LegacyStorage var7 = null;
      CachedContentIndex.DatabaseStorage var8;
      if (var1 != null) {
         var8 = new CachedContentIndex.DatabaseStorage(var1);
      } else {
         var8 = null;
      }

      if (var2 != null) {
         var7 = new CachedContentIndex.LegacyStorage(new File(var2, "cached_content_index.exi"), var3, var4);
      }

      if (var8 == null || var7 != null && var5) {
         this.storage = Util.castNonNull(var7);
         this.previousStorage = var8;
      } else {
         this.storage = var8;
         this.previousStorage = var7;
      }
   }

   private CachedContent addNew(String var1) {
      int var2 = getNewId(this.idToKey);
      CachedContent var3 = new CachedContent(var2, var1);
      this.keyToContent.put(var1, var3);
      this.idToKey.put(var2, var1);
      this.newIds.put(var2, true);
      this.storage.onUpdate(var3);
      return var3;
   }

   public static void delete(DatabaseProvider var0, long var1) throws DatabaseIOException {
      CachedContentIndex.DatabaseStorage.delete(var0, var1);
   }

   private static Cipher getCipher() throws NoSuchPaddingException, NoSuchAlgorithmException {
      if (Util.SDK_INT == 18) {
         try {
            return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
         } finally {
            return Cipher.getInstance("AES/CBC/PKCS5PADDING");
         }
      } else {
         return Cipher.getInstance("AES/CBC/PKCS5PADDING");
      }
   }

   static int getNewId(SparseArray<String> var0) {
      int var4 = var0.size();
      byte var3 = 0;
      int var1;
      if (var4 == 0) {
         var1 = 0;
      } else {
         var1 = var0.keyAt(var4 - 1) + 1;
      }

      int var2 = var1;
      if (var1 < 0) {
         var1 = var3;

         while (var1 < var4 && var1 == var0.keyAt(var1)) {
            var1++;
         }

         var2 = var1;
      }

      return var2;
   }

   public static boolean isIndexFile(String var0) {
      return var0.startsWith("cached_content_index.exi");
   }

   private static DefaultContentMetadata readContentMetadata(DataInputStream var0) throws IOException {
      int var5 = var0.readInt();
      HashMap var8 = new HashMap();

      for (int var1 = 0; var1 < var5; var1++) {
         String var9 = var0.readUTF();
         int var6 = var0.readInt();
         if (var6 < 0) {
            StringBuilder var10 = new StringBuilder(31);
            var10.append("Invalid value size: ");
            var10.append(var6);
            throw new IOException(var10.toString());
         }

         int var2 = Math.min(var6, 10485760);
         byte[] var7 = Util.EMPTY_BYTE_ARRAY;
         int var3 = 0;

         while (var3 != var6) {
            int var4 = var3 + var2;
            var7 = Arrays.copyOf(var7, var4);
            var0.readFully(var7, var3, var2);
            var2 = Math.min(var6 - var4, 10485760);
            var3 = var4;
         }

         var8.put(var9, var7);
      }

      return new DefaultContentMetadata(var8);
   }

   private static void writeContentMetadata(DefaultContentMetadata var0, DataOutputStream var1) throws IOException {
      Set var3 = var0.entrySet();
      var1.writeInt(var3.size());

      for (Entry var2 : var3) {
         var1.writeUTF((String)var2.getKey());
         byte[] var5 = (byte[])var2.getValue();
         var1.writeInt(var5.length);
         var1.write(var5);
      }
   }

   public void applyContentMetadataMutations(String var1, ContentMetadataMutations var2) {
      CachedContent var3 = this.getOrAdd(var1);
      if (var3.applyMetadataMutations(var2)) {
         this.storage.onUpdate(var3);
      }
   }

   public int assignIdForKey(String var1) {
      return this.getOrAdd(var1).id;
   }

   public CachedContent get(String var1) {
      return this.keyToContent.get(var1);
   }

   public Collection<CachedContent> getAll() {
      return Collections.unmodifiableCollection(this.keyToContent.values());
   }

   public ContentMetadata getContentMetadata(String var1) {
      CachedContent var2 = this.get(var1);
      DefaultContentMetadata var3;
      if (var2 != null) {
         var3 = var2.getMetadata();
      } else {
         var3 = DefaultContentMetadata.EMPTY;
      }

      return var3;
   }

   public String getKeyForId(int var1) {
      return (String)this.idToKey.get(var1);
   }

   public Set<String> getKeys() {
      return this.keyToContent.keySet();
   }

   public CachedContent getOrAdd(String var1) {
      CachedContent var3 = this.keyToContent.get(var1);
      CachedContent var2 = var3;
      if (var3 == null) {
         var2 = this.addNew(var1);
      }

      return var2;
   }

   public void initialize(long var1) throws IOException {
      this.storage.initialize(var1);
      CachedContentIndex.Storage var3 = this.previousStorage;
      if (var3 != null) {
         var3.initialize(var1);
      }

      label21: {
         if (!this.storage.exists()) {
            var3 = this.previousStorage;
            if (var3 != null && var3.exists()) {
               this.previousStorage.load(this.keyToContent, this.idToKey);
               this.storage.storeFully(this.keyToContent);
               break label21;
            }
         }

         this.storage.load(this.keyToContent, this.idToKey);
      }

      var3 = this.previousStorage;
      if (var3 != null) {
         var3.delete();
         this.previousStorage = null;
      }
   }

   public void maybeRemove(String var1) {
      CachedContent var4 = this.keyToContent.get(var1);
      if (var4 != null && var4.isEmpty() && var4.isFullyUnlocked()) {
         this.keyToContent.remove(var1);
         int var2 = var4.id;
         boolean var3 = this.newIds.get(var2);
         this.storage.onRemove(var4, var3);
         if (var3) {
            this.idToKey.remove(var2);
            this.newIds.delete(var2);
         } else {
            this.idToKey.put(var2, null);
            this.removedIds.put(var2, true);
         }
      }
   }

   public void removeEmpty() {
      UnmodifiableIterator var1 = ImmutableSet.copyOf(this.keyToContent.keySet()).iterator();

      while (var1.hasNext()) {
         this.maybeRemove((String)var1.next());
      }
   }

   public void store() throws IOException {
      this.storage.storeIncremental(this.keyToContent);
      int var2 = this.removedIds.size();

      for (int var1 = 0; var1 < var2; var1++) {
         this.idToKey.remove(this.removedIds.keyAt(var1));
      }

      this.removedIds.clear();
      this.newIds.clear();
   }

   private static final class DatabaseStorage implements CachedContentIndex.Storage {
      private static final String[] COLUMNS = new String[]{"id", "key", "metadata"};
      private static final String COLUMN_ID = "id";
      private static final int COLUMN_INDEX_ID = 0;
      private static final int COLUMN_INDEX_KEY = 1;
      private static final int COLUMN_INDEX_METADATA = 2;
      private static final String COLUMN_KEY = "key";
      private static final String COLUMN_METADATA = "metadata";
      private static final String TABLE_PREFIX = "ExoPlayerCacheIndex";
      private static final String TABLE_SCHEMA = "(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)";
      private static final int TABLE_VERSION = 1;
      private static final String WHERE_ID_EQUALS = "id = ?";
      private final DatabaseProvider databaseProvider;
      private String hexUid;
      private final SparseArray<CachedContent> pendingUpdates;
      private String tableName;

      public DatabaseStorage(DatabaseProvider var1) {
         this.databaseProvider = var1;
         this.pendingUpdates = new SparseArray();
      }

      private void addOrUpdateRow(SQLiteDatabase var1, CachedContent var2) throws IOException {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         CachedContentIndex.writeContentMetadata(var2.getMetadata(), new DataOutputStream(var3));
         byte[] var4 = var3.toByteArray();
         ContentValues var5 = new ContentValues();
         var5.put("id", var2.id);
         var5.put("key", var2.key);
         var5.put("metadata", var4);
         var1.replaceOrThrow(Assertions.checkNotNull(this.tableName), null, var5);
      }

      public static void delete(DatabaseProvider var0, long var1) throws DatabaseIOException {
         delete(var0, Long.toHexString(var1));
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private static void delete(DatabaseProvider var0, String var1) throws DatabaseIOException {
         SQLException var10000;
         label43: {
            String var2;
            try {
               var2 = getTableName(var1);
               var10 = var0.getWritableDatabase();
               var10.beginTransactionNonExclusive();
            } catch (SQLException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label43;
            }

            try {
               VersionTable.removeVersion(var10, 1, var1);
               dropTable(var10, var2);
               var10.setTransactionSuccessful();
               return;
            } finally {
               label37:
               try {
                  var10.endTransaction();
               } catch (SQLException var7) {
                  var10000 = var7;
                  boolean var12 = false;
                  break label37;
               }
            }
         }

         SQLException var11 = var10000;
         throw new DatabaseIOException(var11);
      }

      private void deleteRow(SQLiteDatabase var1, int var2) {
         var1.delete(Assertions.checkNotNull(this.tableName), "id = ?", new String[]{Integer.toString(var2)});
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
         return this.databaseProvider.getReadableDatabase().query(Assertions.checkNotNull(this.tableName), COLUMNS, null, null, null, null, null);
      }

      private static String getTableName(String var0) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "ExoPlayerCacheIndex".concat(var0);
         } else {
            var0 = new String("ExoPlayerCacheIndex");
         }

         return var0;
      }

      private void initializeTable(SQLiteDatabase var1) throws DatabaseIOException {
         VersionTable.setVersion(var1, 1, Assertions.checkNotNull(this.hexUid), 1);
         dropTable(var1, Assertions.checkNotNull(this.tableName));
         String var2 = this.tableName;
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 88);
         var3.append("CREATE TABLE ");
         var3.append(var2);
         var3.append(" ");
         var3.append("(id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
         var1.execSQL(var3.toString());
      }

      @Override
      public void delete() throws DatabaseIOException {
         delete(this.databaseProvider, Assertions.checkNotNull(this.hexUid));
      }

      @Override
      public boolean exists() throws DatabaseIOException {
         SQLiteDatabase var3 = this.databaseProvider.getReadableDatabase();
         String var2 = Assertions.checkNotNull(this.hexUid);
         boolean var1 = true;
         if (VersionTable.getVersion(var3, 1, var2) == -1) {
            var1 = false;
         }

         return var1;
      }

      @Override
      public void initialize(long var1) {
         String var3 = Long.toHexString(var1);
         this.hexUid = var3;
         this.tableName = getTableName(var3);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void load(HashMap<String, CachedContent> var1, SparseArray<String> var2) throws IOException {
         boolean var4;
         if (this.pendingUpdates.size() == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Assertions.checkState(var4);

         SQLiteException var10000;
         label235: {
            label229: {
               SQLiteDatabase var6;
               try {
                  if (VersionTable.getVersion(this.databaseProvider.getReadableDatabase(), 1, Assertions.checkNotNull(this.hexUid)) == 1) {
                     break label229;
                  }

                  var6 = this.databaseProvider.getWritableDatabase();
                  var6.beginTransactionNonExclusive();
               } catch (SQLiteException var47) {
                  var10000 = var47;
                  boolean var10001 = false;
                  break label235;
               }

               try {
                  this.initializeTable(var6);
                  var6.setTransactionSuccessful();
               } finally {
                  try {
                     var6.endTransaction();
                  } catch (SQLiteException var42) {
                     var10000 = var42;
                     boolean var55 = false;
                     break label235;
                  }
               }
            }

            Cursor var5;
            try {
               var5 = this.getCursor();
            } catch (SQLiteException var44) {
               var10000 = var44;
               boolean var56 = false;
               break label235;
            }

            while (true) {
               try {
                  if (!var5.moveToNext()) {
                     break;
                  }

                  int var3 = var5.getInt(0);
                  String var51 = Assertions.checkNotNull(var5.getString(1));
                  byte[] var8 = var5.getBlob(2);
                  ByteArrayInputStream var7 = new ByteArrayInputStream(var8);
                  DataInputStream var53 = new DataInputStream(var7);
                  DefaultContentMetadata var52 = CachedContentIndex.readContentMetadata(var53);
                  CachedContent var54 = new CachedContent(var3, var51, var52);
                  var1.put(var54.key, var54);
                  var2.put(var54.id, var54.key);
               } catch (Throwable var45) {
                  Throwable var50 = var45;
                  if (var5 != null) {
                     try {
                        var5.close();
                     } catch (Throwable var41) {
                        Throwable var48 = var41;

                        label201:
                        try {
                           var50.addSuppressed(var48);
                           break label201;
                        } catch (SQLiteException var40) {
                           var10000 = var40;
                           boolean var57 = false;
                           break label235;
                        }
                     }
                  }

                  try {
                     throw var50;
                  } catch (SQLiteException var39) {
                     var10000 = var39;
                     boolean var58 = false;
                     break label235;
                  }
               }
            }

            if (var5 == null) {
               return;
            }

            try {
               var5.close();
               return;
            } catch (SQLiteException var43) {
               var10000 = var43;
               boolean var59 = false;
            }
         }

         SQLiteException var49 = var10000;
         var1.clear();
         var2.clear();
         throw new DatabaseIOException(var49);
      }

      @Override
      public void onRemove(CachedContent var1, boolean var2) {
         if (var2) {
            this.pendingUpdates.delete(var1.id);
         } else {
            this.pendingUpdates.put(var1.id, null);
         }
      }

      @Override
      public void onUpdate(CachedContent var1) {
         this.pendingUpdates.put(var1.id, var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void storeFully(HashMap<String, CachedContent> var1) throws IOException {
         SQLException var10000;
         label151: {
            SQLiteDatabase var2;
            try {
               var2 = this.databaseProvider.getWritableDatabase();
               var2.beginTransactionNonExclusive();
            } catch (SQLException var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label151;
            }

            label152: {
               label144: {
                  try {
                     this.initializeTable(var2);
                     var27 = var1.values().iterator();
                  } catch (Throwable var24) {
                     var30 = var24;
                     boolean var31 = false;
                     break label144;
                  }

                  while (true) {
                     try {
                        if (var27.hasNext()) {
                           this.addOrUpdateRow(var2, (CachedContent)var27.next());
                           continue;
                        }
                     } catch (Throwable var25) {
                        var30 = var25;
                        boolean var32 = false;
                        break;
                     }

                     try {
                        var2.setTransactionSuccessful();
                        this.pendingUpdates.clear();
                        break label152;
                     } catch (Throwable var23) {
                        var30 = var23;
                        boolean var33 = false;
                        break;
                     }
                  }
               }

               Throwable var28 = var30;

               try {
                  var2.endTransaction();
                  throw var28;
               } catch (SQLException var21) {
                  var10000 = var21;
                  boolean var34 = false;
                  break label151;
               }
            }

            try {
               var2.endTransaction();
               return;
            } catch (SQLException var22) {
               var10000 = var22;
               boolean var35 = false;
            }
         }

         SQLException var29 = var10000;
         throw new DatabaseIOException(var29);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void storeIncremental(HashMap<String, CachedContent> var1) throws IOException {
         if (this.pendingUpdates.size() != 0) {
            SQLException var10000;
            label230: {
               try {
                  var39 = this.databaseProvider.getWritableDatabase();
                  var39.beginTransactionNonExclusive();
               } catch (SQLException var38) {
                  var10000 = var38;
                  boolean var10001 = false;
                  break label230;
               }

               int var2 = 0;

               label231: {
                  while (true) {
                     CachedContent var3;
                     label217: {
                        try {
                           if (var2 < this.pendingUpdates.size()) {
                              var3 = (CachedContent)this.pendingUpdates.valueAt(var2);
                              break label217;
                           }
                        } catch (Throwable var37) {
                           var42 = var37;
                           boolean var43 = false;
                           break;
                        }

                        try {
                           var39.setTransactionSuccessful();
                           this.pendingUpdates.clear();
                           break label231;
                        } catch (Throwable var36) {
                           var42 = var36;
                           boolean var44 = false;
                           break;
                        }
                     }

                     if (var3 == null) {
                        try {
                           this.deleteRow(var39, this.pendingUpdates.keyAt(var2));
                        } catch (Throwable var35) {
                           var42 = var35;
                           boolean var46 = false;
                           break;
                        }
                     } else {
                        try {
                           this.addOrUpdateRow(var39, var3);
                        } catch (Throwable var34) {
                           var42 = var34;
                           boolean var47 = false;
                           break;
                        }
                     }

                     var2++;
                  }

                  Throwable var41 = var42;

                  try {
                     var39.endTransaction();
                     throw var41;
                  } catch (SQLException var32) {
                     var10000 = var32;
                     boolean var48 = false;
                     break label230;
                  }
               }

               try {
                  var39.endTransaction();
                  return;
               } catch (SQLException var33) {
                  var10000 = var33;
                  boolean var45 = false;
               }
            }

            SQLException var40 = var10000;
            throw new DatabaseIOException(var40);
         }
      }
   }

   private static class LegacyStorage implements CachedContentIndex.Storage {
      private static final int FLAG_ENCRYPTED_INDEX = 1;
      private static final int VERSION = 2;
      private static final int VERSION_METADATA_INTRODUCED = 2;
      private final AtomicFile atomicFile;
      private ReusableBufferedOutputStream bufferedOutputStream;
      private boolean changed;
      private final Cipher cipher;
      private final boolean encrypt;
      private final SecureRandom random;
      private final SecretKeySpec secretKeySpec;

      public LegacyStorage(File var1, byte[] var2, boolean var3) {
         boolean var5 = false;
         boolean var4;
         if (var2 == null && var3) {
            var4 = false;
         } else {
            var4 = true;
         }

         Cipher var6;
         Object var7;
         Assertions.checkState(var4);
         var7 = null;
         label33:
         if (var2 != null) {
            var4 = var5;
            if (var2.length == 16) {
               var4 = true;
            }

            Assertions.checkArgument(var4);

            try {
               var6 = CachedContentIndex.getCipher();
               var11 = new SecretKeySpec(var2, "AES");
               break label33;
            } catch (NoSuchAlgorithmException var8) {
               var10 = var8;
            } catch (NoSuchPaddingException var9) {
               var10 = var9;
            }

            throw new IllegalStateException((Throwable)var10);
         } else {
            Assertions.checkArgument(var3 ^ true);
            var6 = null;
            var11 = null;
         }

         this.encrypt = var3;
         this.cipher = var6;
         this.secretKeySpec = var11;
         SecureRandom var12 = (SecureRandom)var7;
         if (var3) {
            var12 = new SecureRandom();
         }

         this.random = var12;
         this.atomicFile = new AtomicFile(var1);
      }

      private int hashCachedContent(CachedContent var1, int var2) {
         int var3 = var1.id * 31 + var1.key.hashCode();
         if (var2 < 2) {
            long var4 = ContentMetadata$-CC.getContentLength(var1.getMetadata());
            var2 = var3 * 31 + (int)(var4 ^ var4 >>> 32);
         } else {
            var2 = var3 * 31 + var1.getMetadata().hashCode();
         }

         return var2;
      }

      private CachedContent readCachedContent(int var1, DataInputStream var2) throws IOException {
         int var3 = var2.readInt();
         String var6 = var2.readUTF();
         DefaultContentMetadata var8;
         if (var1 < 2) {
            long var4 = var2.readLong();
            ContentMetadataMutations var7 = new ContentMetadataMutations();
            ContentMetadataMutations.setContentLength(var7, var4);
            var8 = DefaultContentMetadata.EMPTY.copyWithMutationsApplied(var7);
         } else {
            var8 = CachedContentIndex.readContentMetadata(var2);
         }

         return new CachedContent(var3, var6, var8);
      }

      private boolean readFile(HashMap<String, CachedContent> param1, SparseArray<String> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.atomicFile Lcom/google/android/exoplayer2/util/AtomicFile;
         // 004: invokevirtual com/google/android/exoplayer2/util/AtomicFile.exists ()Z
         // 007: ifne 00c
         // 00a: bipush 1
         // 00b: ireturn
         // 00c: aconst_null
         // 00d: astore 10
         // 00f: aconst_null
         // 010: astore 7
         // 012: new java/io/BufferedInputStream
         // 015: astore 11
         // 017: aload 11
         // 019: aload 0
         // 01a: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.atomicFile Lcom/google/android/exoplayer2/util/AtomicFile;
         // 01d: invokevirtual com/google/android/exoplayer2/util/AtomicFile.openRead ()Ljava/io/InputStream;
         // 020: invokespecial java/io/BufferedInputStream.<init> (Ljava/io/InputStream;)V
         // 023: new java/io/DataInputStream
         // 026: astore 8
         // 028: aload 8
         // 02a: aload 11
         // 02c: invokespecial java/io/DataInputStream.<init> (Ljava/io/InputStream;)V
         // 02f: aload 8
         // 031: astore 9
         // 033: aload 8
         // 035: astore 10
         // 037: aload 8
         // 039: invokevirtual java/io/DataInputStream.readInt ()I
         // 03c: istore 5
         // 03e: iload 5
         // 040: iflt 211
         // 043: iload 5
         // 045: bipush 2
         // 046: if_icmple 04c
         // 049: goto 211
         // 04c: aload 8
         // 04e: astore 9
         // 050: aload 8
         // 052: astore 10
         // 054: aload 8
         // 056: invokevirtual java/io/DataInputStream.readInt ()I
         // 059: bipush 1
         // 05a: iand
         // 05b: ifeq 134
         // 05e: aload 8
         // 060: astore 9
         // 062: aload 8
         // 064: astore 10
         // 066: aload 0
         // 067: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.cipher Ljavax/crypto/Cipher;
         // 06a: astore 7
         // 06c: aload 7
         // 06e: ifnonnull 078
         // 071: aload 8
         // 073: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 076: bipush 0
         // 077: ireturn
         // 078: aload 8
         // 07a: astore 9
         // 07c: aload 8
         // 07e: astore 10
         // 080: bipush 16
         // 082: newarray 8
         // 084: astore 7
         // 086: aload 8
         // 088: astore 9
         // 08a: aload 8
         // 08c: astore 10
         // 08e: aload 8
         // 090: aload 7
         // 092: invokevirtual java/io/DataInputStream.readFully ([B)V
         // 095: aload 8
         // 097: astore 9
         // 099: aload 8
         // 09b: astore 10
         // 09d: new javax/crypto/spec/IvParameterSpec
         // 0a0: astore 12
         // 0a2: aload 8
         // 0a4: astore 9
         // 0a6: aload 8
         // 0a8: astore 10
         // 0aa: aload 12
         // 0ac: aload 7
         // 0ae: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
         // 0b1: aload 8
         // 0b3: astore 9
         // 0b5: aload 8
         // 0b7: astore 10
         // 0b9: aload 0
         // 0ba: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.cipher Ljavax/crypto/Cipher;
         // 0bd: bipush 2
         // 0be: aload 0
         // 0bf: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.secretKeySpec Ljavax/crypto/spec/SecretKeySpec;
         // 0c2: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 0c5: checkcast java/security/Key
         // 0c8: aload 12
         // 0ca: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
         // 0cd: aload 8
         // 0cf: astore 9
         // 0d1: aload 8
         // 0d3: astore 10
         // 0d5: new java/io/DataInputStream
         // 0d8: astore 7
         // 0da: aload 8
         // 0dc: astore 9
         // 0de: aload 8
         // 0e0: astore 10
         // 0e2: new javax/crypto/CipherInputStream
         // 0e5: astore 12
         // 0e7: aload 8
         // 0e9: astore 9
         // 0eb: aload 8
         // 0ed: astore 10
         // 0ef: aload 12
         // 0f1: aload 11
         // 0f3: aload 0
         // 0f4: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.cipher Ljavax/crypto/Cipher;
         // 0f7: invokespecial javax/crypto/CipherInputStream.<init> (Ljava/io/InputStream;Ljavax/crypto/Cipher;)V
         // 0fa: aload 8
         // 0fc: astore 9
         // 0fe: aload 8
         // 100: astore 10
         // 102: aload 7
         // 104: aload 12
         // 106: invokespecial java/io/DataInputStream.<init> (Ljava/io/InputStream;)V
         // 109: goto 158
         // 10c: astore 1
         // 10d: goto 111
         // 110: astore 1
         // 111: aload 8
         // 113: astore 9
         // 115: aload 8
         // 117: astore 10
         // 119: new java/lang/IllegalStateException
         // 11c: astore 2
         // 11d: aload 8
         // 11f: astore 9
         // 121: aload 8
         // 123: astore 10
         // 125: aload 2
         // 126: aload 1
         // 127: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/Throwable;)V
         // 12a: aload 8
         // 12c: astore 9
         // 12e: aload 8
         // 130: astore 10
         // 132: aload 2
         // 133: athrow
         // 134: aload 8
         // 136: astore 7
         // 138: aload 8
         // 13a: astore 9
         // 13c: aload 8
         // 13e: astore 10
         // 140: aload 0
         // 141: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.encrypt Z
         // 144: ifeq 158
         // 147: aload 8
         // 149: astore 9
         // 14b: aload 8
         // 14d: astore 10
         // 14f: aload 0
         // 150: bipush 1
         // 151: putfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.changed Z
         // 154: aload 8
         // 156: astore 7
         // 158: aload 7
         // 15a: astore 9
         // 15c: aload 7
         // 15e: astore 10
         // 160: aload 7
         // 162: invokevirtual java/io/DataInputStream.readInt ()I
         // 165: istore 6
         // 167: bipush 0
         // 168: istore 4
         // 16a: bipush 0
         // 16b: istore 3
         // 16c: iload 4
         // 16e: iload 6
         // 170: if_icmpge 1c8
         // 173: aload 7
         // 175: astore 9
         // 177: aload 7
         // 179: astore 10
         // 17b: aload 0
         // 17c: iload 5
         // 17e: aload 7
         // 180: invokespecial com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.readCachedContent (ILjava/io/DataInputStream;)Lcom/google/android/exoplayer2/upstream/cache/CachedContent;
         // 183: astore 8
         // 185: aload 7
         // 187: astore 9
         // 189: aload 7
         // 18b: astore 10
         // 18d: aload 1
         // 18e: aload 8
         // 190: getfield com/google/android/exoplayer2/upstream/cache/CachedContent.key Ljava/lang/String;
         // 193: aload 8
         // 195: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
         // 198: pop
         // 199: aload 7
         // 19b: astore 9
         // 19d: aload 7
         // 19f: astore 10
         // 1a1: aload 2
         // 1a2: aload 8
         // 1a4: getfield com/google/android/exoplayer2/upstream/cache/CachedContent.id I
         // 1a7: aload 8
         // 1a9: getfield com/google/android/exoplayer2/upstream/cache/CachedContent.key Ljava/lang/String;
         // 1ac: invokevirtual android/util/SparseArray.put (ILjava/lang/Object;)V
         // 1af: aload 7
         // 1b1: astore 9
         // 1b3: aload 7
         // 1b5: astore 10
         // 1b7: iload 3
         // 1b8: aload 0
         // 1b9: aload 8
         // 1bb: iload 5
         // 1bd: invokespecial com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.hashCachedContent (Lcom/google/android/exoplayer2/upstream/cache/CachedContent;I)I
         // 1c0: iadd
         // 1c1: istore 3
         // 1c2: iinc 4 1
         // 1c5: goto 16c
         // 1c8: aload 7
         // 1ca: astore 9
         // 1cc: aload 7
         // 1ce: astore 10
         // 1d0: aload 7
         // 1d2: invokevirtual java/io/DataInputStream.readInt ()I
         // 1d5: istore 5
         // 1d7: aload 7
         // 1d9: astore 9
         // 1db: aload 7
         // 1dd: astore 10
         // 1df: aload 7
         // 1e1: invokevirtual java/io/DataInputStream.read ()I
         // 1e4: istore 4
         // 1e6: iload 4
         // 1e8: bipush -1
         // 1e9: if_icmpne 1f2
         // 1ec: bipush 1
         // 1ed: istore 4
         // 1ef: goto 1f5
         // 1f2: bipush 0
         // 1f3: istore 4
         // 1f5: iload 5
         // 1f7: iload 3
         // 1f8: if_icmpne 20a
         // 1fb: iload 4
         // 1fd: ifne 203
         // 200: goto 20a
         // 203: aload 7
         // 205: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 208: bipush 1
         // 209: ireturn
         // 20a: aload 7
         // 20c: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 20f: bipush 0
         // 210: ireturn
         // 211: aload 8
         // 213: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 216: bipush 0
         // 217: ireturn
         // 218: astore 1
         // 219: aload 9
         // 21b: astore 2
         // 21c: goto 227
         // 21f: astore 1
         // 220: goto 232
         // 223: astore 1
         // 224: aload 7
         // 226: astore 2
         // 227: aload 2
         // 228: ifnull 22f
         // 22b: aload 2
         // 22c: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 22f: aload 1
         // 230: athrow
         // 231: astore 1
         // 232: aload 10
         // 234: ifnull 23c
         // 237: aload 10
         // 239: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 23c: bipush 0
         // 23d: ireturn
      }

      private void writeCachedContent(CachedContent var1, DataOutputStream var2) throws IOException {
         var2.writeInt(var1.id);
         var2.writeUTF(var1.key);
         CachedContentIndex.writeContentMetadata(var1.getMetadata(), var2);
      }

      private void writeFile(HashMap<String, CachedContent> param1) throws IOException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aconst_null
         // 001: astore 5
         // 003: aload 0
         // 004: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.atomicFile Lcom/google/android/exoplayer2/util/AtomicFile;
         // 007: invokevirtual com/google/android/exoplayer2/util/AtomicFile.startWrite ()Ljava/io/OutputStream;
         // 00a: astore 6
         // 00c: aload 0
         // 00d: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.bufferedOutputStream Lcom/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream;
         // 010: astore 7
         // 012: aload 7
         // 014: ifnonnull 02c
         // 017: new com/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream
         // 01a: astore 7
         // 01c: aload 7
         // 01e: aload 6
         // 020: invokespecial com/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream.<init> (Ljava/io/OutputStream;)V
         // 023: aload 0
         // 024: aload 7
         // 026: putfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.bufferedOutputStream Lcom/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream;
         // 029: goto 033
         // 02c: aload 7
         // 02e: aload 6
         // 030: invokevirtual com/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream.reset (Ljava/io/OutputStream;)V
         // 033: aload 0
         // 034: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.bufferedOutputStream Lcom/google/android/exoplayer2/upstream/cache/ReusableBufferedOutputStream;
         // 037: astore 8
         // 039: new java/io/DataOutputStream
         // 03c: astore 7
         // 03e: aload 7
         // 040: aload 8
         // 042: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
         // 045: aload 7
         // 047: astore 5
         // 049: aload 7
         // 04b: bipush 2
         // 04c: invokevirtual java/io/DataOutputStream.writeInt (I)V
         // 04f: aload 7
         // 051: astore 5
         // 053: aload 0
         // 054: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.encrypt Z
         // 057: istore 4
         // 059: bipush 0
         // 05a: istore 3
         // 05b: iload 4
         // 05d: ifeq 065
         // 060: bipush 1
         // 061: istore 2
         // 062: goto 067
         // 065: bipush 0
         // 066: istore 2
         // 067: aload 7
         // 069: astore 5
         // 06b: aload 7
         // 06d: iload 2
         // 06e: invokevirtual java/io/DataOutputStream.writeInt (I)V
         // 071: aload 7
         // 073: astore 6
         // 075: aload 7
         // 077: astore 5
         // 079: aload 0
         // 07a: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.encrypt Z
         // 07d: ifeq 131
         // 080: aload 7
         // 082: astore 5
         // 084: bipush 16
         // 086: newarray 8
         // 088: astore 9
         // 08a: aload 7
         // 08c: astore 5
         // 08e: aload 0
         // 08f: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.random Ljava/security/SecureRandom;
         // 092: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 095: checkcast java/security/SecureRandom
         // 098: aload 9
         // 09a: invokevirtual java/security/SecureRandom.nextBytes ([B)V
         // 09d: aload 7
         // 09f: astore 5
         // 0a1: aload 7
         // 0a3: aload 9
         // 0a5: invokevirtual java/io/DataOutputStream.write ([B)V
         // 0a8: aload 7
         // 0aa: astore 5
         // 0ac: new javax/crypto/spec/IvParameterSpec
         // 0af: astore 6
         // 0b1: aload 7
         // 0b3: astore 5
         // 0b5: aload 6
         // 0b7: aload 9
         // 0b9: invokespecial javax/crypto/spec/IvParameterSpec.<init> ([B)V
         // 0bc: aload 7
         // 0be: astore 5
         // 0c0: aload 0
         // 0c1: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.cipher Ljavax/crypto/Cipher;
         // 0c4: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 0c7: checkcast javax/crypto/Cipher
         // 0ca: bipush 1
         // 0cb: aload 0
         // 0cc: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.secretKeySpec Ljavax/crypto/spec/SecretKeySpec;
         // 0cf: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 0d2: checkcast java/security/Key
         // 0d5: aload 6
         // 0d7: invokevirtual javax/crypto/Cipher.init (ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V
         // 0da: aload 7
         // 0dc: astore 5
         // 0de: aload 7
         // 0e0: invokevirtual java/io/DataOutputStream.flush ()V
         // 0e3: aload 7
         // 0e5: astore 5
         // 0e7: new java/io/DataOutputStream
         // 0ea: astore 6
         // 0ec: aload 7
         // 0ee: astore 5
         // 0f0: new javax/crypto/CipherOutputStream
         // 0f3: astore 9
         // 0f5: aload 7
         // 0f7: astore 5
         // 0f9: aload 9
         // 0fb: aload 8
         // 0fd: aload 0
         // 0fe: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.cipher Ljavax/crypto/Cipher;
         // 101: invokespecial javax/crypto/CipherOutputStream.<init> (Ljava/io/OutputStream;Ljavax/crypto/Cipher;)V
         // 104: aload 7
         // 106: astore 5
         // 108: aload 6
         // 10a: aload 9
         // 10c: invokespecial java/io/DataOutputStream.<init> (Ljava/io/OutputStream;)V
         // 10f: goto 131
         // 112: astore 1
         // 113: goto 117
         // 116: astore 1
         // 117: aload 7
         // 119: astore 5
         // 11b: new java/lang/IllegalStateException
         // 11e: astore 6
         // 120: aload 7
         // 122: astore 5
         // 124: aload 6
         // 126: aload 1
         // 127: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/Throwable;)V
         // 12a: aload 7
         // 12c: astore 5
         // 12e: aload 6
         // 130: athrow
         // 131: aload 6
         // 133: astore 5
         // 135: aload 6
         // 137: aload 1
         // 138: invokevirtual java/util/HashMap.size ()I
         // 13b: invokevirtual java/io/DataOutputStream.writeInt (I)V
         // 13e: aload 6
         // 140: astore 5
         // 142: aload 1
         // 143: invokevirtual java/util/HashMap.values ()Ljava/util/Collection;
         // 146: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
         // 14b: astore 7
         // 14d: iload 3
         // 14e: istore 2
         // 14f: aload 6
         // 151: astore 5
         // 153: aload 7
         // 155: invokeinterface java/util/Iterator.hasNext ()Z 1
         // 15a: ifeq 187
         // 15d: aload 6
         // 15f: astore 5
         // 161: aload 7
         // 163: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
         // 168: checkcast com/google/android/exoplayer2/upstream/cache/CachedContent
         // 16b: astore 1
         // 16c: aload 6
         // 16e: astore 5
         // 170: aload 0
         // 171: aload 1
         // 172: aload 6
         // 174: invokespecial com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.writeCachedContent (Lcom/google/android/exoplayer2/upstream/cache/CachedContent;Ljava/io/DataOutputStream;)V
         // 177: aload 6
         // 179: astore 5
         // 17b: iload 2
         // 17c: aload 0
         // 17d: aload 1
         // 17e: bipush 2
         // 17f: invokespecial com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.hashCachedContent (Lcom/google/android/exoplayer2/upstream/cache/CachedContent;I)I
         // 182: iadd
         // 183: istore 2
         // 184: goto 14f
         // 187: aload 6
         // 189: astore 5
         // 18b: aload 6
         // 18d: iload 2
         // 18e: invokevirtual java/io/DataOutputStream.writeInt (I)V
         // 191: aload 6
         // 193: astore 5
         // 195: aload 0
         // 196: getfield com/google/android/exoplayer2/upstream/cache/CachedContentIndex$LegacyStorage.atomicFile Lcom/google/android/exoplayer2/util/AtomicFile;
         // 199: aload 6
         // 19b: invokevirtual com/google/android/exoplayer2/util/AtomicFile.endWrite (Ljava/io/OutputStream;)V
         // 19e: aconst_null
         // 19f: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 1a2: return
         // 1a3: astore 1
         // 1a4: goto 1a8
         // 1a7: astore 1
         // 1a8: aload 5
         // 1aa: invokestatic com/google/android/exoplayer2/util/Util.closeQuietly (Ljava/io/Closeable;)V
         // 1ad: aload 1
         // 1ae: athrow
      }

      @Override
      public void delete() {
         this.atomicFile.delete();
      }

      @Override
      public boolean exists() {
         return this.atomicFile.exists();
      }

      @Override
      public void initialize(long var1) {
      }

      @Override
      public void load(HashMap<String, CachedContent> var1, SparseArray<String> var2) {
         Assertions.checkState(this.changed ^ true);
         if (!this.readFile(var1, var2)) {
            var1.clear();
            var2.clear();
            this.atomicFile.delete();
         }
      }

      @Override
      public void onRemove(CachedContent var1, boolean var2) {
         this.changed = true;
      }

      @Override
      public void onUpdate(CachedContent var1) {
         this.changed = true;
      }

      @Override
      public void storeFully(HashMap<String, CachedContent> var1) throws IOException {
         this.writeFile(var1);
         this.changed = false;
      }

      @Override
      public void storeIncremental(HashMap<String, CachedContent> var1) throws IOException {
         if (this.changed) {
            this.storeFully(var1);
         }
      }
   }

   private interface Storage {
      void delete() throws IOException;

      boolean exists() throws IOException;

      void initialize(long var1);

      void load(HashMap<String, CachedContent> var1, SparseArray<String> var2) throws IOException;

      void onRemove(CachedContent var1, boolean var2);

      void onUpdate(CachedContent var1);

      void storeFully(HashMap<String, CachedContent> var1) throws IOException;

      void storeIncremental(HashMap<String, CachedContent> var1) throws IOException;
   }
}

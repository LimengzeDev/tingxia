package com.google.android.exoplayer2.database;

import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Util;

public final class VersionTable {
   private static final String COLUMN_FEATURE = "feature";
   private static final String COLUMN_INSTANCE_UID = "instance_uid";
   private static final String COLUMN_VERSION = "version";
   public static final int FEATURE_CACHE_CONTENT_METADATA = 1;
   public static final int FEATURE_CACHE_FILE_METADATA = 2;
   public static final int FEATURE_EXTERNAL = 1000;
   public static final int FEATURE_OFFLINE = 0;
   private static final String PRIMARY_KEY = "PRIMARY KEY (feature, instance_uid)";
   private static final String SQL_CREATE_TABLE_IF_NOT_EXISTS = "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))";
   private static final String TABLE_NAME = "ExoPlayerVersions";
   public static final int VERSION_UNSET = -1;
   private static final String WHERE_FEATURE_AND_INSTANCE_UID_EQUALS = "feature = ? AND instance_uid = ?";

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.database");
   }

   private VersionTable() {
   }

   private static String[] featureAndInstanceUidArguments(int var0, String var1) {
      return new String[]{Integer.toString(var0), var1};
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getVersion(SQLiteDatabase var0, int var1, String var2) throws DatabaseIOException {
      SQLException var10000;
      label204: {
         try {
            if (!Util.tableExists(var0, "ExoPlayerVersions")) {
               return -1;
            }
         } catch (SQLException var38) {
            var10000 = var38;
            boolean var10001 = false;
            break label204;
         }

         try {
            String[] var43 = featureAndInstanceUidArguments(var1, var2);
            var44 = var0.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", var43, null, null, null);
         } catch (SQLException var37) {
            var10000 = var37;
            boolean var47 = false;
            break label204;
         }

         label205: {
            try {
               var1 = var44.getCount();
            } catch (Throwable var36) {
               var46 = var36;
               boolean var48 = false;
               break label205;
            }

            if (var1 == 0) {
               if (var44 != null) {
                  try {
                     var44.close();
                  } catch (SQLException var33) {
                     var10000 = var33;
                     boolean var53 = false;
                     break label204;
                  }
               }

               return -1;
            }

            try {
               var44.moveToNext();
               var1 = var44.getInt(0);
            } catch (Throwable var35) {
               var46 = var35;
               boolean var49 = false;
               break label205;
            }

            if (var44 != null) {
               try {
                  var44.close();
               } catch (SQLException var34) {
                  var10000 = var34;
                  boolean var52 = false;
                  break label204;
               }
            }

            return var1;
         }

         Throwable var39 = var46;
         if (var44 != null) {
            try {
               var44.close();
            } catch (Throwable var32) {
               Throwable var45 = var32;

               label170:
               try {
                  var39.addSuppressed(var45);
                  break label170;
               } catch (SQLException var31) {
                  var10000 = var31;
                  boolean var50 = false;
                  break label204;
               }
            }
         }

         try {
            throw var39;
         } catch (SQLException var30) {
            var10000 = var30;
            boolean var51 = false;
         }
      }

      SQLException var40 = var10000;
      throw new DatabaseIOException(var40);
   }

   public static void removeVersion(SQLiteDatabase var0, int var1, String var2) throws DatabaseIOException {
      try {
         if (Util.tableExists(var0, "ExoPlayerVersions")) {
            var0.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", featureAndInstanceUidArguments(var1, var2));
         }
      } catch (SQLException var3) {
         throw new DatabaseIOException(var3);
      }
   }

   public static void setVersion(SQLiteDatabase var0, int var1, String var2, int var3) throws DatabaseIOException {
      try {
         var0.execSQL(
            "CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))"
         );
         ContentValues var4 = new ContentValues();
         var4.put("feature", var1);
         var4.put("instance_uid", var2);
         var4.put("version", var3);
         var0.replaceOrThrow("ExoPlayerVersions", null, var4);
      } catch (SQLException var5) {
         throw new DatabaseIOException(var5);
      }
   }
}

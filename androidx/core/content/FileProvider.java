package androidx.core.content;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map.Entry;
import org.xmlpull.v1.XmlPullParserException;

public class FileProvider extends ContentProvider {
   private static final String ATTR_NAME = "name";
   private static final String ATTR_PATH = "path";
   private static final String[] COLUMNS = new String[]{"_display_name", "_size"};
   private static final File DEVICE_ROOT = new File("/");
   private static final String DISPLAYNAME_FIELD = "displayName";
   private static final String META_DATA_FILE_PROVIDER_PATHS = "android.support.FILE_PROVIDER_PATHS";
   private static final String TAG_CACHE_PATH = "cache-path";
   private static final String TAG_EXTERNAL = "external-path";
   private static final String TAG_EXTERNAL_CACHE = "external-cache-path";
   private static final String TAG_EXTERNAL_FILES = "external-files-path";
   private static final String TAG_EXTERNAL_MEDIA = "external-media-path";
   private static final String TAG_FILES_PATH = "files-path";
   private static final String TAG_ROOT_PATH = "root-path";
   private static HashMap<String, FileProvider.PathStrategy> sCache = new HashMap<>();
   private FileProvider.PathStrategy mStrategy;

   private static File buildPath(File var0, String... var1) {
      int var3 = var1.length;
      int var2 = 0;
      File var4 = var0;

      while (var2 < var3) {
         String var5 = var1[var2];
         var0 = var4;
         if (var5 != null) {
            var0 = new File(var4, var5);
         }

         var2++;
         var4 = var0;
      }

      return var4;
   }

   private static Object[] copyOf(Object[] var0, int var1) {
      Object[] var2 = new Object[var1];
      System.arraycopy(var0, 0, var2, 0, var1);
      return var2;
   }

   private static String[] copyOf(String[] var0, int var1) {
      String[] var2 = new String[var1];
      System.arraycopy(var0, 0, var2, 0, var1);
      return var2;
   }

   private static FileProvider.PathStrategy getPathStrategy(Context param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic androidx/core/content/FileProvider.sCache Ljava/util/HashMap;
      // 03: astore 4
      // 05: aload 4
      // 07: monitorenter
      // 08: getstatic androidx/core/content/FileProvider.sCache Ljava/util/HashMap;
      // 0b: aload 1
      // 0c: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f: checkcast androidx/core/content/FileProvider$PathStrategy
      // 12: astore 3
      // 13: aload 3
      // 14: astore 2
      // 15: aload 3
      // 16: ifnonnull 47
      // 19: aload 0
      // 1a: aload 1
      // 1b: invokestatic androidx/core/content/FileProvider.parsePathStrategy (Landroid/content/Context;Ljava/lang/String;)Landroidx/core/content/FileProvider$PathStrategy;
      // 1e: astore 2
      // 1f: getstatic androidx/core/content/FileProvider.sCache Ljava/util/HashMap;
      // 22: aload 1
      // 23: aload 2
      // 24: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 27: pop
      // 28: goto 47
      // 2b: astore 1
      // 2c: new java/lang/IllegalArgumentException
      // 2f: astore 0
      // 30: aload 0
      // 31: ldc "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data"
      // 33: aload 1
      // 34: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 37: aload 0
      // 38: athrow
      // 39: astore 0
      // 3a: new java/lang/IllegalArgumentException
      // 3d: astore 1
      // 3e: aload 1
      // 3f: ldc "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data"
      // 41: aload 0
      // 42: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 45: aload 1
      // 46: athrow
      // 47: aload 4
      // 49: monitorexit
      // 4a: aload 2
      // 4b: areturn
      // 4c: astore 0
      // 4d: aload 4
      // 4f: monitorexit
      // 50: aload 0
      // 51: athrow
   }

   public static Uri getUriForFile(Context var0, String var1, File var2) {
      return getPathStrategy(var0, var1).getUriForFile(var2);
   }

   public static Uri getUriForFile(Context var0, String var1, File var2, String var3) {
      return getUriForFile(var0, var1, var2).buildUpon().appendQueryParameter("displayName", var3).build();
   }

   private static int modeToMode(String var0) {
      int var1;
      if ("r".equals(var0)) {
         var1 = 268435456;
      } else if ("w".equals(var0) || "wt".equals(var0)) {
         var1 = 738197504;
      } else if ("wa".equals(var0)) {
         var1 = 704643072;
      } else if ("rw".equals(var0)) {
         var1 = 939524096;
      } else {
         if (!"rwt".equals(var0)) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Invalid mode: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }

         var1 = 1006632960;
      }

      return var1;
   }

   private static FileProvider.PathStrategy parsePathStrategy(Context var0, String var1) throws IOException, XmlPullParserException {
      FileProvider.SimplePathStrategy var4 = new FileProvider.SimplePathStrategy(var1);
      ProviderInfo var3 = var0.getPackageManager().resolveContentProvider(var1, 128);
      if (var3 != null) {
         XmlResourceParser var5 = var3.loadXmlMetaData(var0.getPackageManager(), "android.support.FILE_PROVIDER_PATHS");
         if (var5 != null) {
            while (true) {
               int var2 = var5.next();
               if (var2 == 1) {
                  return var4;
               }

               if (var2 == 2) {
                  String var8 = var5.getName();
                  Object var11 = null;
                  String var6 = var5.getAttributeValue(null, "name");
                  String var7 = var5.getAttributeValue(null, "path");
                  File var10;
                  if ("root-path".equals(var8)) {
                     var10 = DEVICE_ROOT;
                  } else if ("files-path".equals(var8)) {
                     var10 = var0.getFilesDir();
                  } else if ("cache-path".equals(var8)) {
                     var10 = var0.getCacheDir();
                  } else if ("external-path".equals(var8)) {
                     var10 = Environment.getExternalStorageDirectory();
                  } else if ("external-files-path".equals(var8)) {
                     File[] var12 = ContextCompat.getExternalFilesDirs(var0, null);
                     var10 = (File)var11;
                     if (var12.length > 0) {
                        var10 = var12[0];
                     }
                  } else if ("external-cache-path".equals(var8)) {
                     File[] var13 = ContextCompat.getExternalCacheDirs(var0);
                     var10 = (File)var11;
                     if (var13.length > 0) {
                        var10 = var13[0];
                     }
                  } else {
                     var10 = (File)var11;
                     if (VERSION.SDK_INT >= 21) {
                        var10 = (File)var11;
                        if ("external-media-path".equals(var8)) {
                           File[] var14 = var0.getExternalMediaDirs();
                           var10 = (File)var11;
                           if (var14.length > 0) {
                              var10 = var14[0];
                           }
                        }
                     }
                  }

                  if (var10 != null) {
                     var4.addRoot(var6, buildPath(var10, var7));
                  }
               }
            }
         } else {
            throw new IllegalArgumentException("Missing android.support.FILE_PROVIDER_PATHS meta-data");
         }
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Couldn't find meta-data for provider with authority ");
         var9.append(var1);
         throw new IllegalArgumentException(var9.toString());
      }
   }

   public void attachInfo(Context var1, ProviderInfo var2) {
      super.attachInfo(var1, var2);
      if (!var2.exported) {
         if (var2.grantUriPermissions) {
            this.mStrategy = getPathStrategy(var1, var2.authority.split(";")[0]);
         } else {
            throw new SecurityException("Provider must grant uri permissions");
         }
      } else {
         throw new SecurityException("Provider must not be exported");
      }
   }

   public int delete(Uri var1, String var2, String[] var3) {
      return this.mStrategy.getFileForUri(var1).delete();
   }

   public String getType(Uri var1) {
      File var3 = this.mStrategy.getFileForUri(var1);
      int var2 = var3.getName().lastIndexOf(46);
      if (var2 >= 0) {
         String var4 = var3.getName().substring(var2 + 1);
         String var5 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(var4);
         if (var5 != null) {
            return var5;
         }
      }

      return "application/octet-stream";
   }

   public Uri insert(Uri var1, ContentValues var2) {
      throw new UnsupportedOperationException("No external inserts");
   }

   public boolean onCreate() {
      return true;
   }

   public ParcelFileDescriptor openFile(Uri var1, String var2) throws FileNotFoundException {
      return ParcelFileDescriptor.open(this.mStrategy.getFileForUri(var1), modeToMode(var2));
   }

   public Cursor query(Uri var1, String[] var2, String var3, String[] var4, String var5) {
      File var18 = this.mStrategy.getFileForUri(var1);
      var3 = var1.getQueryParameter("displayName");
      String[] var11 = var2;
      if (var2 == null) {
         var11 = COLUMNS;
      }

      String[] var10 = new String[var11.length];
      Object[] var19 = new Object[var11.length];
      int var9 = var11.length;
      int var7 = 0;
      int var6 = 0;

      while (var7 < var9) {
         int var21;
         label28: {
            String var13 = var11[var7];
            if ("_display_name".equals(var13)) {
               var10[var6] = "_display_name";
               var21 = var6 + 1;
               String var14;
               if (var3 == null) {
                  var14 = var18.getName();
               } else {
                  var14 = var3;
               }

               var19[var6] = var14;
               var6 = var21;
            } else {
               var21 = var6;
               if (!"_size".equals(var13)) {
                  break label28;
               }

               var10[var6] = "_size";
               var21 = var6 + 1;
               var19[var6] = var18.length();
               var6 = var21;
            }

            var21 = var6;
         }

         var7++;
         var6 = var21;
      }

      var2 = copyOf(var10, var6);
      Object[] var12 = copyOf(var19, var6);
      MatrixCursor var16 = new MatrixCursor(var2, 1);
      var16.addRow(var12);
      return var16;
   }

   public int update(Uri var1, ContentValues var2, String var3, String[] var4) {
      throw new UnsupportedOperationException("No external updates");
   }

   interface PathStrategy {
      File getFileForUri(Uri var1);

      Uri getUriForFile(File var1);
   }

   static class SimplePathStrategy implements FileProvider.PathStrategy {
      private final String mAuthority;
      private final HashMap<String, File> mRoots = new HashMap<>();

      SimplePathStrategy(String var1) {
         this.mAuthority = var1;
      }

      void addRoot(String var1, File var2) {
         if (!TextUtils.isEmpty(var1)) {
            File var3;
            try {
               var3 = var2.getCanonicalFile();
            } catch (IOException var4) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Failed to resolve canonical path for ");
               var5.append(var2);
               throw new IllegalArgumentException(var5.toString(), var4);
            }

            this.mRoots.put(var1, var3);
         } else {
            throw new IllegalArgumentException("Name must not be empty");
         }
      }

      @Override
      public File getFileForUri(Uri var1) {
         String var4 = var1.getEncodedPath();
         int var2 = var4.indexOf(47, 1);
         String var3 = Uri.decode(var4.substring(1, var2));
         var4 = Uri.decode(var4.substring(var2 + 1));
         File var7 = this.mRoots.get(var3);
         if (var7 != null) {
            File var6 = new File(var7, var4);

            try {
               var11 = var6.getCanonicalFile();
            } catch (IOException var5) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Failed to resolve canonical path for ");
               var9.append(var6);
               throw new IllegalArgumentException(var9.toString());
            }

            if (var11.getPath().startsWith(var7.getPath())) {
               return var11;
            } else {
               throw new SecurityException("Resolved path jumped beyond configured root");
            }
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("Unable to find configured root for ");
            var8.append(var1);
            throw new IllegalArgumentException(var8.toString());
         }
      }

      @Override
      public Uri getUriForFile(File var1) {
         String var3;
         try {
            var3 = var1.getCanonicalPath();
         } catch (IOException var6) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Failed to resolve canonical path for ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }

         Entry var7 = null;

         for (Entry var10 : this.mRoots.entrySet()) {
            String var5 = ((File)var10.getValue()).getPath();
            if (var3.startsWith(var5) && (var7 == null || var5.length() > ((File)var7.getValue()).getPath().length())) {
               var7 = var10;
            }
         }

         if (var7 != null) {
            String var11 = ((File)var7.getValue()).getPath();
            if (var11.endsWith("/")) {
               var11 = var3.substring(var11.length());
            } else {
               var11 = var3.substring(var11.length() + 1);
            }

            StringBuilder var13 = new StringBuilder();
            var13.append(Uri.encode((String)var7.getKey()));
            var13.append('/');
            var13.append(Uri.encode(var11, "/"));
            String var9 = var13.toString();
            return new Builder().scheme("content").authority(this.mAuthority).encodedPath(var9).build();
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("Failed to find configured root that contains ");
            var8.append(var3);
            throw new IllegalArgumentException(var8.toString());
         }
      }
   }
}

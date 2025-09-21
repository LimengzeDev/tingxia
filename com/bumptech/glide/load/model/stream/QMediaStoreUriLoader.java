package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.os.Build.VERSION;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

public final class QMediaStoreUriLoader<DataT> implements ModelLoader<Uri, DataT> {
   private final Context context;
   private final Class<DataT> dataClass;
   private final ModelLoader<File, DataT> fileDelegate;
   private final ModelLoader<Uri, DataT> uriDelegate;

   QMediaStoreUriLoader(Context var1, ModelLoader<File, DataT> var2, ModelLoader<Uri, DataT> var3, Class<DataT> var4) {
      this.context = var1.getApplicationContext();
      this.fileDelegate = var2;
      this.uriDelegate = var3;
      this.dataClass = var4;
   }

   public ModelLoader.LoadData<DataT> buildLoadData(Uri var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData<>(
         new ObjectKey(var1),
         new QMediaStoreUriLoader.QMediaStoreUriFetcher<>(this.context, this.fileDelegate, this.uriDelegate, var1, var2, var3, var4, this.dataClass)
      );
   }

   public boolean handles(Uri var1) {
      boolean var2;
      if (VERSION.SDK_INT >= 29 && MediaStoreUtil.isMediaStoreUri(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private abstract static class Factory<DataT> implements ModelLoaderFactory<Uri, DataT> {
      private final Context context;
      private final Class<DataT> dataClass;

      Factory(Context var1, Class<DataT> var2) {
         this.context = var1;
         this.dataClass = var2;
      }

      @Override
      public final ModelLoader<Uri, DataT> build(MultiModelLoaderFactory var1) {
         return new QMediaStoreUriLoader<>(this.context, var1.build(File.class, this.dataClass), var1.build(Uri.class, this.dataClass), this.dataClass);
      }

      @Override
      public final void teardown() {
      }
   }

   public static final class FileDescriptorFactory extends QMediaStoreUriLoader.Factory<ParcelFileDescriptor> {
      public FileDescriptorFactory(Context var1) {
         super(var1, ParcelFileDescriptor.class);
      }
   }

   public static final class InputStreamFactory extends QMediaStoreUriLoader.Factory<InputStream> {
      public InputStreamFactory(Context var1) {
         super(var1, InputStream.class);
      }
   }

   private static final class QMediaStoreUriFetcher<DataT> implements DataFetcher<DataT> {
      private static final String[] PROJECTION = new String[]{"_data"};
      private final Context context;
      private final Class<DataT> dataClass;
      private volatile DataFetcher<DataT> delegate;
      private final ModelLoader<File, DataT> fileDelegate;
      private final int height;
      private volatile boolean isCancelled;
      private final Options options;
      private final Uri uri;
      private final ModelLoader<Uri, DataT> uriDelegate;
      private final int width;

      QMediaStoreUriFetcher(
         Context var1, ModelLoader<File, DataT> var2, ModelLoader<Uri, DataT> var3, Uri var4, int var5, int var6, Options var7, Class<DataT> var8
      ) {
         this.context = var1.getApplicationContext();
         this.fileDelegate = var2;
         this.uriDelegate = var3;
         this.uri = var4;
         this.width = var5;
         this.height = var6;
         this.options = var7;
         this.dataClass = var8;
      }

      private ModelLoader.LoadData<DataT> buildDelegateData() throws FileNotFoundException {
         if (Environment.isExternalStorageLegacy()) {
            return this.fileDelegate.buildLoadData(this.queryForFilePath(this.uri), this.width, this.height, this.options);
         } else {
            Uri var1;
            if (this.isAccessMediaLocationGranted()) {
               var1 = MediaStore.setRequireOriginal(this.uri);
            } else {
               var1 = this.uri;
            }

            return this.uriDelegate.buildLoadData(var1, this.width, this.height, this.options);
         }
      }

      private DataFetcher<DataT> buildDelegateFetcher() throws FileNotFoundException {
         ModelLoader.LoadData var1 = this.buildDelegateData();
         DataFetcher var2;
         if (var1 != null) {
            var2 = var1.fetcher;
         } else {
            var2 = null;
         }

         return var2;
      }

      private boolean isAccessMediaLocationGranted() {
         boolean var1;
         if (this.context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private File queryForFilePath(Uri var1) throws FileNotFoundException {
         Cursor var2 = null;

         Throwable var10000;
         label1962: {
            Cursor var3;
            try {
               var3 = this.context.getContentResolver().query(var1, PROJECTION, null, null, null);
            } catch (Throwable var385) {
               var10000 = var385;
               boolean var10001 = false;
               break label1962;
            }

            label1963: {
               if (var3 != null) {
                  var2 = var3;

                  try {
                     if (var3.moveToFirst()) {
                        break label1963;
                     }
                  } catch (Throwable var384) {
                     var10000 = var384;
                     boolean var391 = false;
                     break label1962;
                  }
               }

               var2 = var3;

               FileNotFoundException var4;
               try {
                  var4 = new FileNotFoundException;
               } catch (Throwable var383) {
                  var10000 = var383;
                  boolean var392 = false;
                  break label1962;
               }

               var2 = var3;

               StringBuilder var5;
               try {
                  var5 = new StringBuilder;
               } catch (Throwable var382) {
                  var10000 = var382;
                  boolean var393 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var5./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var381) {
                  var10000 = var381;
                  boolean var394 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var5.append("Failed to media store entry for: ");
               } catch (Throwable var380) {
                  var10000 = var380;
                  boolean var395 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var5.append(var1);
               } catch (Throwable var379) {
                  var10000 = var379;
                  boolean var396 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var4./* $VF: Unable to resugar constructor */<init>(var5.toString());
               } catch (Throwable var378) {
                  var10000 = var378;
                  boolean var397 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  throw var4;
               } catch (Throwable var377) {
                  var10000 = var377;
                  boolean var398 = false;
                  break label1962;
               }
            }

            var2 = var3;

            String var388;
            try {
               var388 = var3.getString(var3.getColumnIndexOrThrow("_data"));
            } catch (Throwable var376) {
               var10000 = var376;
               boolean var399 = false;
               break label1962;
            }

            var2 = var3;

            label1964: {
               try {
                  if (!TextUtils.isEmpty(var388)) {
                     break label1964;
                  }
               } catch (Throwable var375) {
                  var10000 = var375;
                  boolean var400 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var389 = new FileNotFoundException;
               } catch (Throwable var374) {
                  var10000 = var374;
                  boolean var401 = false;
                  break label1962;
               }

               var2 = var3;

               StringBuilder var390;
               try {
                  var390 = new StringBuilder;
               } catch (Throwable var373) {
                  var10000 = var373;
                  boolean var402 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var390./* $VF: Unable to resugar constructor */<init>();
               } catch (Throwable var372) {
                  var10000 = var372;
                  boolean var403 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var390.append("File path was empty in media store for: ");
               } catch (Throwable var371) {
                  var10000 = var371;
                  boolean var404 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var390.append(var1);
               } catch (Throwable var370) {
                  var10000 = var370;
                  boolean var405 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  var389./* $VF: Unable to resugar constructor */<init>(var390.toString());
               } catch (Throwable var369) {
                  var10000 = var369;
                  boolean var406 = false;
                  break label1962;
               }

               var2 = var3;

               try {
                  throw var389;
               } catch (Throwable var368) {
                  var10000 = var368;
                  boolean var407 = false;
                  break label1962;
               }
            }

            var2 = var3;

            try {
               var387 = new File(var388);
            } catch (Throwable var367) {
               var10000 = var367;
               boolean var408 = false;
               break label1962;
            }

            if (var3 != null) {
               var3.close();
            }

            return var387;
         }

         Throwable var386 = var10000;
         if (var2 != null) {
            var2.close();
         }

         throw var386;
      }

      @Override
      public void cancel() {
         this.isCancelled = true;
         DataFetcher var1 = this.delegate;
         if (var1 != null) {
            var1.cancel();
         }
      }

      @Override
      public void cleanup() {
         DataFetcher var1 = this.delegate;
         if (var1 != null) {
            var1.cleanup();
         }
      }

      @Override
      public Class<DataT> getDataClass() {
         return this.dataClass;
      }

      @Override
      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      @Override
      public void loadData(Priority var1, DataFetcher.DataCallback<? super DataT> var2) {
         FileNotFoundException var10000;
         label42: {
            DataFetcher var3;
            try {
               var3 = this.buildDelegateFetcher();
            } catch (FileNotFoundException var6) {
               var10000 = var6;
               boolean var10001 = false;
               break label42;
            }

            if (var3 == null) {
               try {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Failed to build fetcher for: ");
                  var10.append(this.uri);
                  IllegalArgumentException var9 = new IllegalArgumentException(var10.toString());
                  var2.onLoadFailed(var9);
                  return;
               } catch (FileNotFoundException var4) {
                  var10000 = var4;
                  boolean var13 = false;
               }
            } else {
               label43: {
                  try {
                     this.delegate = var3;
                     if (this.isCancelled) {
                        this.cancel();
                        return;
                     }
                  } catch (FileNotFoundException var7) {
                     var10000 = var7;
                     boolean var11 = false;
                     break label43;
                  }

                  try {
                     var3.loadData(var1, var2);
                     return;
                  } catch (FileNotFoundException var5) {
                     var10000 = var5;
                     boolean var12 = false;
                  }
               }
            }
         }

         FileNotFoundException var8 = var10000;
         var2.onLoadFailed(var8);
      }
   }
}

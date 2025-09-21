package com.bumptech.glide.load.model;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class FileLoader<Data> implements ModelLoader<File, Data> {
   private static final String TAG = "FileLoader";
   private final FileLoader.FileOpener<Data> fileOpener;

   public FileLoader(FileLoader.FileOpener<Data> var1) {
      this.fileOpener = var1;
   }

   public ModelLoader.LoadData<Data> buildLoadData(File var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData<>(new ObjectKey(var1), new FileLoader.FileFetcher<>(var1, this.fileOpener));
   }

   public boolean handles(File var1) {
      return true;
   }

   public static class Factory<Data> implements ModelLoaderFactory<File, Data> {
      private final FileLoader.FileOpener<Data> opener;

      public Factory(FileLoader.FileOpener<Data> var1) {
         this.opener = var1;
      }

      @Override
      public final ModelLoader<File, Data> build(MultiModelLoaderFactory var1) {
         return new FileLoader<>(this.opener);
      }

      @Override
      public final void teardown() {
      }
   }

   public static class FileDescriptorFactory extends FileLoader.Factory<ParcelFileDescriptor> {
      public FileDescriptorFactory() {
         super(new FileLoader.FileOpener<ParcelFileDescriptor>() {
            public void close(ParcelFileDescriptor var1) throws IOException {
               var1.close();
            }

            @Override
            public Class<ParcelFileDescriptor> getDataClass() {
               return ParcelFileDescriptor.class;
            }

            public ParcelFileDescriptor open(File var1) throws FileNotFoundException {
               return ParcelFileDescriptor.open(var1, 268435456);
            }
         });
      }
   }

   private static final class FileFetcher<Data> implements DataFetcher<Data> {
      private Data data;
      private final File file;
      private final FileLoader.FileOpener<Data> opener;

      FileFetcher(File var1, FileLoader.FileOpener<Data> var2) {
         this.file = var1;
         this.opener = var2;
      }

      @Override
      public void cancel() {
      }

      @Override
      public void cleanup() {
         Object var1 = this.data;
         if (var1 != null) {
            try {
               this.opener.close((Data)var1);
            } catch (IOException var2) {
            }
         }
      }

      @Override
      public Class<Data> getDataClass() {
         return this.opener.getDataClass();
      }

      @Override
      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      @Override
      public void loadData(Priority var1, DataFetcher.DataCallback<? super Data> var2) {
         try {
            Object var4 = this.opener.open(this.file);
            this.data = (Data)var4;
            var2.onDataReady(var4);
         } catch (FileNotFoundException var3) {
            if (Log.isLoggable("FileLoader", 3)) {
               Log.d("FileLoader", "Failed to open file", var3);
            }

            var2.onLoadFailed(var3);
         }
      }
   }

   public interface FileOpener<Data> {
      void close(Data var1) throws IOException;

      Class<Data> getDataClass();

      Data open(File var1) throws FileNotFoundException;
   }

   public static class StreamFactory extends FileLoader.Factory<InputStream> {
      public StreamFactory() {
         super(new FileLoader.FileOpener<InputStream>() {
            public void close(InputStream var1) throws IOException {
               var1.close();
            }

            @Override
            public Class<InputStream> getDataClass() {
               return InputStream.class;
            }

            public InputStream open(File var1) throws FileNotFoundException {
               return new FileInputStream(var1);
            }
         });
      }
   }
}

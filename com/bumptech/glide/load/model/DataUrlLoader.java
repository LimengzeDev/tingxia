package com.bumptech.glide.load.model;

import android.util.Base64;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class DataUrlLoader<Model, Data> implements ModelLoader<Model, Data> {
   private static final String BASE64_TAG = ";base64";
   private static final String DATA_SCHEME_IMAGE = "data:image";
   private final DataUrlLoader.DataDecoder<Data> dataDecoder;

   public DataUrlLoader(DataUrlLoader.DataDecoder<Data> var1) {
      this.dataDecoder = var1;
   }

   @Override
   public ModelLoader.LoadData<Data> buildLoadData(Model var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData<>(new ObjectKey(var1), new DataUrlLoader.DataUriFetcher<>(var1.toString(), this.dataDecoder));
   }

   @Override
   public boolean handles(Model var1) {
      return var1.toString().startsWith("data:image");
   }

   public interface DataDecoder<Data> {
      void close(Data var1) throws IOException;

      Data decode(String var1) throws IllegalArgumentException;

      Class<Data> getDataClass();
   }

   private static final class DataUriFetcher<Data> implements DataFetcher<Data> {
      private Data data;
      private final String dataUri;
      private final DataUrlLoader.DataDecoder<Data> reader;

      DataUriFetcher(String var1, DataUrlLoader.DataDecoder<Data> var2) {
         this.dataUri = var1;
         this.reader = var2;
      }

      @Override
      public void cancel() {
      }

      @Override
      public void cleanup() {
         try {
            this.reader.close(this.data);
         } catch (IOException var2) {
         }
      }

      @Override
      public Class<Data> getDataClass() {
         return this.reader.getDataClass();
      }

      @Override
      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      @Override
      public void loadData(Priority var1, DataFetcher.DataCallback<? super Data> var2) {
         try {
            Object var4 = this.reader.decode(this.dataUri);
            this.data = (Data)var4;
            var2.onDataReady(var4);
         } catch (IllegalArgumentException var3) {
            var2.onLoadFailed(var3);
         }
      }
   }

   public static final class StreamFactory<Model> implements ModelLoaderFactory<Model, InputStream> {
      private final DataUrlLoader.DataDecoder<InputStream> opener = new DataUrlLoader.DataDecoder<InputStream>(this) {
         final DataUrlLoader.StreamFactory this$0;

         {
            this.this$0 = var1;
         }

         public void close(InputStream var1) throws IOException {
            var1.close();
         }

         public InputStream decode(String var1) {
            if (var1.startsWith("data:image")) {
               int var2 = var1.indexOf(44);
               if (var2 != -1) {
                  if (var1.substring(0, var2).endsWith(";base64")) {
                     return new ByteArrayInputStream(Base64.decode(var1.substring(var2 + 1), 0));
                  } else {
                     throw new IllegalArgumentException("Not a base64 image data URL.");
                  }
               } else {
                  throw new IllegalArgumentException("Missing comma in data URL.");
               }
            } else {
               throw new IllegalArgumentException("Not a valid image data URL.");
            }
         }

         @Override
         public Class<InputStream> getDataClass() {
            return InputStream.class;
         }
      };

      @Override
      public ModelLoader<Model, InputStream> build(MultiModelLoaderFactory var1) {
         return new DataUrlLoader<>(this.opener);
      }

      @Override
      public void teardown() {
      }
   }
}

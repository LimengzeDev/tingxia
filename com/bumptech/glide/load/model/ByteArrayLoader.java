package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

public class ByteArrayLoader<Data> implements ModelLoader<byte[], Data> {
   private final ByteArrayLoader.Converter<Data> converter;

   public ByteArrayLoader(ByteArrayLoader.Converter<Data> var1) {
      this.converter = var1;
   }

   public ModelLoader.LoadData<Data> buildLoadData(byte[] var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData<>(new ObjectKey(var1), new ByteArrayLoader.Fetcher<>(var1, this.converter));
   }

   public boolean handles(byte[] var1) {
      return true;
   }

   public static class ByteBufferFactory implements ModelLoaderFactory<byte[], ByteBuffer> {
      @Override
      public ModelLoader<byte[], ByteBuffer> build(MultiModelLoaderFactory var1) {
         return new ByteArrayLoader<>(new ByteArrayLoader.Converter<ByteBuffer>(this) {
            final ByteArrayLoader.ByteBufferFactory this$0;

            {
               this.this$0 = var1;
            }

            public ByteBuffer convert(byte[] var1) {
               return ByteBuffer.wrap(var1);
            }

            @Override
            public Class<ByteBuffer> getDataClass() {
               return ByteBuffer.class;
            }
         });
      }

      @Override
      public void teardown() {
      }
   }

   public interface Converter<Data> {
      Data convert(byte[] var1);

      Class<Data> getDataClass();
   }

   private static class Fetcher<Data> implements DataFetcher<Data> {
      private final ByteArrayLoader.Converter<Data> converter;
      private final byte[] model;

      Fetcher(byte[] var1, ByteArrayLoader.Converter<Data> var2) {
         this.model = var1;
         this.converter = var2;
      }

      @Override
      public void cancel() {
      }

      @Override
      public void cleanup() {
      }

      @Override
      public Class<Data> getDataClass() {
         return this.converter.getDataClass();
      }

      @Override
      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      @Override
      public void loadData(Priority var1, DataFetcher.DataCallback<? super Data> var2) {
         var2.onDataReady(this.converter.convert(this.model));
      }
   }

   public static class StreamFactory implements ModelLoaderFactory<byte[], InputStream> {
      @Override
      public ModelLoader<byte[], InputStream> build(MultiModelLoaderFactory var1) {
         return new ByteArrayLoader<>(new ByteArrayLoader.Converter<InputStream>(this) {
            final ByteArrayLoader.StreamFactory this$0;

            {
               this.this$0 = var1;
            }

            public InputStream convert(byte[] var1) {
               return new ByteArrayInputStream(var1);
            }

            @Override
            public Class<InputStream> getDataClass() {
               return InputStream.class;
            }
         });
      }

      @Override
      public void teardown() {
      }
   }
}

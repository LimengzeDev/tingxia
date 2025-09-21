package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;

public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {
   private static final UnitModelLoader<?> INSTANCE = new UnitModelLoader();

   public static <T> UnitModelLoader<T> getInstance() {
      return (UnitModelLoader<T>)INSTANCE;
   }

   @Override
   public ModelLoader.LoadData<Model> buildLoadData(Model var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData<>(new ObjectKey(var1), new UnitModelLoader.UnitFetcher<>((Model)var1));
   }

   @Override
   public boolean handles(Model var1) {
      return true;
   }

   public static class Factory<Model> implements ModelLoaderFactory<Model, Model> {
      private static final UnitModelLoader.Factory<?> FACTORY = new UnitModelLoader.Factory();

      public static <T> UnitModelLoader.Factory<T> getInstance() {
         return (UnitModelLoader.Factory<T>)FACTORY;
      }

      @Override
      public ModelLoader<Model, Model> build(MultiModelLoaderFactory var1) {
         return UnitModelLoader.getInstance();
      }

      @Override
      public void teardown() {
      }
   }

   private static class UnitFetcher<Model> implements DataFetcher<Model> {
      private final Model resource;

      UnitFetcher(Model var1) {
         this.resource = (Model)var1;
      }

      @Override
      public void cancel() {
      }

      @Override
      public void cleanup() {
      }

      @Override
      public Class<Model> getDataClass() {
         return (Class<Model>)this.resource.getClass();
      }

      @Override
      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      @Override
      public void loadData(Priority var1, DataFetcher.DataCallback<? super Model> var2) {
         var2.onDataReady(this.resource);
      }
   }
}

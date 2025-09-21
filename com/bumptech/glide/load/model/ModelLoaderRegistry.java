package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ModelLoaderRegistry {
   private final ModelLoaderRegistry.ModelLoaderCache cache = new ModelLoaderRegistry.ModelLoaderCache();
   private final MultiModelLoaderFactory multiModelLoaderFactory;

   public ModelLoaderRegistry(Pools.Pool<List<Throwable>> var1) {
      this(new MultiModelLoaderFactory(var1));
   }

   private ModelLoaderRegistry(MultiModelLoaderFactory var1) {
      this.multiModelLoaderFactory = var1;
   }

   private static <A> Class<A> getClass(A var0) {
      return (Class<A>)var0.getClass();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private <A> List<ModelLoader<A, ?>> getModelLoadersForClass(Class<A> var1) {
      synchronized (this){} // $VF: monitorenter 

      List var2;
      label55: {
         Throwable var10000;
         label59: {
            List var3;
            try {
               var3 = this.cache.get(var1);
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label59;
            }

            var2 = var3;
            if (var3 != null) {
               break label55;
            }

            label50:
            try {
               var2 = Collections.unmodifiableList(this.multiModelLoaderFactory.build(var1));
               this.cache.put(var1, var2);
               break label55;
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var11 = false;
               break label50;
            }
         }

         Throwable var10 = var10000;
         // $VF: monitorexit
         throw var10;
      }

      // $VF: monitorexit
      return var2;
   }

   private <Model, Data> void tearDown(List<ModelLoaderFactory<? extends Model, ? extends Data>> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         ((ModelLoaderFactory)var2.next()).teardown();
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> void append(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.multiModelLoaderFactory.append(var1, var2, var3);
         this.cache.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> ModelLoader<Model, Data> build(Class<Model> var1, Class<Data> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var5 = this.multiModelLoaderFactory.build(var1, var2);
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<Class<?>> getDataClasses(Class<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var4 = this.multiModelLoaderFactory.getDataClasses(var1);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public <A> List<ModelLoader<A, ?>> getModelLoaders(A var1) {
      List var8 = this.getModelLoadersForClass(getClass(var1));
      if (!var8.isEmpty()) {
         int var5 = var8.size();
         Object var6 = Collections.emptyList();
         boolean var2 = true;
         int var4 = 0;

         while (var4 < var5) {
            ModelLoader var9 = (ModelLoader)var8.get(var4);
            Object var7 = var6;
            boolean var3 = var2;
            if (var9.handles(var1)) {
               var3 = var2;
               if (var2) {
                  var6 = new ArrayList(var5 - var4);
                  var3 = false;
               }

               var6.add(var9);
               var7 = var6;
            }

            var4++;
            var6 = var7;
            var2 = var3;
         }

         if (!var6.isEmpty()) {
            return (List<ModelLoader<A, ?>>)var6;
         } else {
            throw new Registry.NoModelLoaderAvailableException(var1, var8);
         }
      } else {
         throw new Registry.NoModelLoaderAvailableException(var1);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> void prepend(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.multiModelLoaderFactory.prepend(var1, var2, var3);
         this.cache.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> void remove(Class<Model> var1, Class<Data> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.tearDown(this.multiModelLoaderFactory.remove(var1, var2));
         this.cache.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> void replace(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.tearDown(this.multiModelLoaderFactory.replace(var1, var2, var3));
         this.cache.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   private static class ModelLoaderCache {
      private final Map<Class<?>, ModelLoaderRegistry.ModelLoaderCache.Entry<?>> cachedModelLoaders = new HashMap<>();

      ModelLoaderCache() {
      }

      public void clear() {
         this.cachedModelLoaders.clear();
      }

      public <Model> List<ModelLoader<Model, ?>> get(Class<Model> var1) {
         ModelLoaderRegistry.ModelLoaderCache.Entry var2 = this.cachedModelLoaders.get(var1);
         List var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = var2.loaders;
         }

         return var3;
      }

      public <Model> void put(Class<Model> var1, List<ModelLoader<Model, ?>> var2) {
         if ((ModelLoaderRegistry.ModelLoaderCache.Entry)this.cachedModelLoaders.put(var1, new ModelLoaderRegistry.ModelLoaderCache.Entry(var2)) != null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Already cached loaders for model: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }
      }

      private static class Entry<Model> {
         final List<ModelLoader<Model, ?>> loaders;

         public Entry(List<ModelLoader<Model, ?>> var1) {
            this.loaders = var1;
         }
      }
   }
}

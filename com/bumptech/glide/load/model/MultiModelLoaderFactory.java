package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class MultiModelLoaderFactory {
   private static final MultiModelLoaderFactory.Factory DEFAULT_FACTORY = new MultiModelLoaderFactory.Factory();
   private static final ModelLoader<Object, Object> EMPTY_MODEL_LOADER = new MultiModelLoaderFactory.EmptyModelLoader();
   private final Set<MultiModelLoaderFactory.Entry<?, ?>> alreadyUsedEntries;
   private final List<MultiModelLoaderFactory.Entry<?, ?>> entries = new ArrayList<>();
   private final MultiModelLoaderFactory.Factory factory;
   private final Pools.Pool<List<Throwable>> throwableListPool;

   public MultiModelLoaderFactory(Pools.Pool<List<Throwable>> var1) {
      this(var1, DEFAULT_FACTORY);
   }

   MultiModelLoaderFactory(Pools.Pool<List<Throwable>> var1, MultiModelLoaderFactory.Factory var2) {
      this.alreadyUsedEntries = new HashSet<>();
      this.throwableListPool = var1;
      this.factory = var2;
   }

   private <Model, Data> void add(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3, boolean var4) {
      MultiModelLoaderFactory.Entry var6 = new MultiModelLoaderFactory.Entry(var1, var2, var3);
      List var7 = this.entries;
      int var5;
      if (var4) {
         var5 = var7.size();
      } else {
         var5 = 0;
      }

      var7.add(var5, var6);
   }

   private <Model, Data> ModelLoader<Model, Data> build(MultiModelLoaderFactory.Entry<?, ?> var1) {
      return Preconditions.checkNotNull((ModelLoader<Model, Data>)var1.factory.build(this));
   }

   private static <Model, Data> ModelLoader<Model, Data> emptyModelLoader() {
      return (ModelLoader<Model, Data>)EMPTY_MODEL_LOADER;
   }

   private <Model, Data> ModelLoaderFactory<Model, Data> getFactory(MultiModelLoaderFactory.Entry<?, ?> var1) {
      return (ModelLoaderFactory<Model, Data>)var1.factory;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <Model, Data> void append(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.add(var1, var2, var3, true);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Model, Data> ModelLoader<Model, Data> build(Class<Model> var1, Class<Data> var2) {
      synchronized (this){} // $VF: monitorenter 

      label481: {
         Throwable var10000;
         label482: {
            Iterator var5;
            ArrayList var6;
            try {
               var6 = new ArrayList();
               var5 = this.entries.iterator();
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var10001 = false;
               break label482;
            }

            boolean var3 = false;

            label471:
            while (true) {
               while (true) {
                  MultiModelLoaderFactory.Entry var4;
                  try {
                     if (!var5.hasNext()) {
                        break label471;
                     }

                     var4 = (MultiModelLoaderFactory.Entry)var5.next();
                     if (this.alreadyUsedEntries.contains(var4)) {
                        break;
                     }
                  } catch (Throwable var77) {
                     var10000 = var77;
                     boolean var84 = false;
                     break label482;
                  }

                  try {
                     if (var4.handles(var1, var2)) {
                        this.alreadyUsedEntries.add(var4);
                        var6.add(this.build(var4));
                        this.alreadyUsedEntries.remove(var4);
                     }
                  } catch (Throwable var76) {
                     var10000 = var76;
                     boolean var85 = false;
                     break label482;
                  }
               }

               var3 = true;
            }

            try {
               if (var6.size() > 1) {
                  var82 = this.factory.build(var6, this.throwableListPool);
                  break label481;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var86 = false;
               break label482;
            }

            label457: {
               try {
                  if (var6.size() == 1) {
                     var81 = (ModelLoader)var6.get(0);
                     break label457;
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var87 = false;
                  break label482;
               }

               if (var3) {
                  try {
                     var79 = emptyModelLoader();
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var88 = false;
                     break label482;
                  }

                  // $VF: monitorexit
                  return var79;
               } else {
                  try {
                     Registry.NoModelLoaderAvailableException var83 = new Registry.NoModelLoaderAvailableException(var1, var2);
                     throw var83;
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var89 = false;
                     break label482;
                  }
               }
            }

            // $VF: monitorexit
            return var81;
         }

         Throwable var80 = var10000;

         try {
            this.alreadyUsedEntries.clear();
            throw var80;
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: monitorexit
      return var82;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <Model> List<ModelLoader<Model, ?>> build(Class<Model> var1) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var4;
      label153: {
         Throwable var10000;
         label148: {
            Iterator var2;
            try {
               var4 = new ArrayList();
               var2 = this.entries.iterator();
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label148;
            }

            while (true) {
               MultiModelLoaderFactory.Entry var3;
               try {
                  if (!var2.hasNext()) {
                     break label153;
                  }

                  var3 = (MultiModelLoaderFactory.Entry)var2.next();
                  if (this.alreadyUsedEntries.contains(var3)) {
                     continue;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var26 = false;
                  break;
               }

               try {
                  if (var3.handles(var1)) {
                     this.alreadyUsedEntries.add(var3);
                     var4.add(this.build(var3));
                     this.alreadyUsedEntries.remove(var3);
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var27 = false;
                  break;
               }
            }
         }

         Throwable var25 = var10000;

         try {
            this.alreadyUsedEntries.clear();
            throw var25;
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: monitorexit
      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   List<Class<?>> getDataClasses(Class<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var2;
      label86: {
         Throwable var10000;
         label85: {
            Iterator var4;
            try {
               var2 = new ArrayList();
               var4 = this.entries.iterator();
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label85;
            }

            while (true) {
               try {
                  if (!var4.hasNext()) {
                     break label86;
                  }

                  MultiModelLoaderFactory.Entry var3 = (MultiModelLoaderFactory.Entry)var4.next();
                  if (!var2.contains(var3.dataClass) && var3.handles(var1)) {
                     var2.add(var3.dataClass);
                  }
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var12 = false;
                  break;
               }
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <Model, Data> void prepend(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.add(var1, var2, var3, false);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> remove(Class<Model> var1, Class<Data> var2) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var4;
      label73: {
         Throwable var10000;
         label72: {
            Iterator var5;
            try {
               var4 = new ArrayList();
               var5 = this.entries.iterator();
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label72;
            }

            while (true) {
               try {
                  if (!var5.hasNext()) {
                     break label73;
                  }

                  MultiModelLoaderFactory.Entry var3 = (MultiModelLoaderFactory.Entry)var5.next();
                  if (var3.handles(var1, var2)) {
                     var5.remove();
                     var4.add(this.getFactory(var3));
                  }
               } catch (Throwable var10) {
                  var10000 = var10;
                  boolean var13 = false;
                  break;
               }
            }
         }

         Throwable var12 = var10000;
         // $VF: monitorexit
         throw var12;
      }

      // $VF: monitorexit
      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   <Model, Data> List<ModelLoaderFactory<? extends Model, ? extends Data>> replace(
      Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3
   ) {
      synchronized (this){} // $VF: monitorenter 

      List var4;
      try {
         var4 = this.remove(var1, var2);
         this.append(var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   private static class EmptyModelLoader implements ModelLoader<Object, Object> {
      EmptyModelLoader() {
      }

      @Override
      public ModelLoader.LoadData<Object> buildLoadData(Object var1, int var2, int var3, Options var4) {
         return null;
      }

      @Override
      public boolean handles(Object var1) {
         return false;
      }
   }

   private static class Entry<Model, Data> {
      final Class<Data> dataClass;
      final ModelLoaderFactory<? extends Model, ? extends Data> factory;
      private final Class<Model> modelClass;

      public Entry(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
         this.modelClass = var1;
         this.dataClass = var2;
         this.factory = var3;
      }

      public boolean handles(Class<?> var1) {
         return this.modelClass.isAssignableFrom(var1);
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.handles(var1) && this.dataClass.isAssignableFrom(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   static class Factory {
      public <Model, Data> MultiModelLoader<Model, Data> build(List<ModelLoader<Model, Data>> var1, Pools.Pool<List<Throwable>> var2) {
         return new MultiModelLoader<>(var1, var2);
      }
   }
}

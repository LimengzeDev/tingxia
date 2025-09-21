package com.bumptech.glide.load.data;

import com.bumptech.glide.util.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class DataRewinderRegistry {
   private static final DataRewinder.Factory<?> DEFAULT_FACTORY = new DataRewinder.Factory<Object>() {
      @Override
      public DataRewinder<Object> build(Object var1) {
         return new DataRewinderRegistry.DefaultRewinder(var1);
      }

      @Override
      public Class<Object> getDataClass() {
         throw new UnsupportedOperationException("Not implemented");
      }
   };
   private final Map<Class<?>, DataRewinder.Factory<?>> rewinders = new HashMap<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> DataRewinder<T> build(T var1) {
      synchronized (this){} // $VF: monitorenter 

      label199: {
         Throwable var10000;
         label203: {
            DataRewinder.Factory var3;
            try {
               Preconditions.checkNotNull(var1);
               var3 = this.rewinders.get(var1.getClass());
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break label203;
            }

            DataRewinder.Factory var2 = var3;
            if (var3 == null) {
               Iterator var4;
               try {
                  var4 = this.rewinders.values().iterator();
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var38 = false;
                  break label203;
               }

               while (true) {
                  var2 = var3;

                  try {
                     if (!var4.hasNext()) {
                        break;
                     }

                     var2 = (DataRewinder.Factory)var4.next();
                     if (var2.getDataClass().isAssignableFrom(var1.getClass())) {
                        break;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     boolean var39 = false;
                     break label203;
                  }
               }
            }

            var3 = var2;
            if (var2 == null) {
               try {
                  var3 = DEFAULT_FACTORY;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var40 = false;
                  break label203;
               }
            }

            label179:
            try {
               var1 = var3.build(var1);
               break label199;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var41 = false;
               break label179;
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void register(DataRewinder.Factory<?> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.rewinders.put(var1.getDataClass(), var1);
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class DefaultRewinder implements DataRewinder<Object> {
      private final Object data;

      DefaultRewinder(Object var1) {
         this.data = var1;
      }

      @Override
      public void cleanup() {
      }

      @Override
      public Object rewindAndGet() {
         return this.data;
      }
   }
}

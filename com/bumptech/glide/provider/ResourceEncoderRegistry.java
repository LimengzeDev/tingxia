package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceEncoder;
import java.util.ArrayList;
import java.util.List;

public class ResourceEncoderRegistry {
   private final List<ResourceEncoderRegistry.Entry<?>> encoders = new ArrayList<>();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z> void append(Class<Z> var1, ResourceEncoder<Z> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var4 = this.encoders;
         ResourceEncoderRegistry.Entry var3 = new ResourceEncoderRegistry.Entry(var1, var2);
         var4.add(var3);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z> ResourceEncoder<Z> get(Class<Z> var1) {
      synchronized (this){} // $VF: monitorenter 
      int var2 = 0;

      label76: {
         Throwable var10000;
         label75: {
            int var3;
            try {
               var3 = this.encoders.size();
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label75;
            }

            while (true) {
               if (var2 >= var3) {
                  // $VF: monitorexit
                  return null;
               }

               try {
                  ResourceEncoderRegistry.Entry var4 = this.encoders.get(var2);
                  if (var4.handles(var1)) {
                     var12 = var4.encoder;
                     break label76;
                  }
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var13 = false;
                  break;
               }

               var2++;
            }
         }

         Throwable var11 = var10000;
         // $VF: monitorexit
         throw var11;
      }

      // $VF: monitorexit
      return var12;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z> void prepend(Class<Z> var1, ResourceEncoder<Z> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var4 = this.encoders;
         ResourceEncoderRegistry.Entry var3 = new ResourceEncoderRegistry.Entry(var1, var2);
         var4.add(0, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class Entry<T> {
      final ResourceEncoder<T> encoder;
      private final Class<T> resourceClass;

      Entry(Class<T> var1, ResourceEncoder<T> var2) {
         this.resourceClass = var1;
         this.encoder = var2;
      }

      boolean handles(Class<?> var1) {
         return this.resourceClass.isAssignableFrom(var1);
      }
   }
}

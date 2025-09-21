package com.bumptech.glide.provider;

import com.bumptech.glide.load.Encoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EncoderRegistry {
   private final List<EncoderRegistry.Entry<?>> encoders = new ArrayList<>();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> void append(Class<T> var1, Encoder<T> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var3 = this.encoders;
         EncoderRegistry.Entry var4 = new EncoderRegistry.Entry(var1, var2);
         var3.add(var4);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> Encoder<T> getEncoder(Class<T> var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         Iterator var2 = this.encoders.iterator();

         EncoderRegistry.Entry var3;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var3 = (EncoderRegistry.Entry)var2.next();
         } while (!var3.handles(var1));

         var6 = var3.encoder;
      } finally {
         // $VF: monitorexit
      }

      return var6;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T> void prepend(Class<T> var1, Encoder<T> var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var4 = this.encoders;
         EncoderRegistry.Entry var3 = new EncoderRegistry.Entry(var1, var2);
         var4.add(0, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class Entry<T> {
      private final Class<T> dataClass;
      final Encoder<T> encoder;

      Entry(Class<T> var1, Encoder<T> var2) {
         this.dataClass = var1;
         this.encoder = var2;
      }

      boolean handles(Class<?> var1) {
         return this.dataClass.isAssignableFrom(var1);
      }
   }
}

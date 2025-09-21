package com.bumptech.glide.load.resource.transcode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TranscoderRegistry {
   private final List<TranscoderRegistry.Entry<?, ?>> transcoders = new ArrayList<>();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z, R> ResourceTranscoder<Z, R> get(Class<Z> var1, Class<R> var2) {
      label33: {
         ResourceTranscoder var6;
         synchronized (this) {
            if (var2.isAssignableFrom(var1)) {
               var7 = UnitTranscoder.get();
               break label33;
            }

            Iterator var4 = this.transcoders.iterator();

            TranscoderRegistry.Entry var3;
            do {
               if (!var4.hasNext()) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("No transcoder registered to transcode from ");
                  var8.append(var1);
                  var8.append(" to ");
                  var8.append(var2);
                  IllegalArgumentException var9 = new IllegalArgumentException(var8.toString());
                  throw var9;
               }

               var3 = (TranscoderRegistry.Entry)var4.next();
            } while (!var3.handles(var1, var2));

            var6 = var3.transcoder;
         }

         // $VF: monitorexit
         return var6;
      }

      // $VF: monitorexit
      return var7;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z, R> List<Class<R>> getTranscodeClasses(Class<Z> var1, Class<R> var2) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var3;
      label141: {
         Throwable var10000;
         label145: {
            try {
               var3 = new ArrayList();
               if (var2.isAssignableFrom(var1)) {
                  var3.add(var2);
                  break label141;
               }
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label145;
            }

            Iterator var4;
            try {
               var4 = this.transcoders.iterator();
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label145;
            }

            while (true) {
               try {
                  while (var4.hasNext()) {
                     if (((TranscoderRegistry.Entry)var4.next()).handles(var1, var2)) {
                        var3.add(var2);
                     }
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break;
               }

               // $VF: monitorexit
               return var3;
            }
         }

         Throwable var17 = var10000;
         // $VF: monitorexit
         throw var17;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <Z, R> void register(Class<Z> var1, Class<R> var2, ResourceTranscoder<Z, R> var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var4 = this.transcoders;
         TranscoderRegistry.Entry var5 = new TranscoderRegistry.Entry(var1, var2, var3);
         var4.add(var5);
      } finally {
         // $VF: monitorexit
      }
   }

   private static final class Entry<Z, R> {
      private final Class<Z> fromClass;
      private final Class<R> toClass;
      final ResourceTranscoder<Z, R> transcoder;

      Entry(Class<Z> var1, Class<R> var2, ResourceTranscoder<Z, R> var3) {
         this.fromClass = var1;
         this.toClass = var2;
         this.transcoder = var3;
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.fromClass.isAssignableFrom(var1) && var2.isAssignableFrom(this.toClass)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}

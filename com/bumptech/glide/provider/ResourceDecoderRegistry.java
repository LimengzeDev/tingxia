package com.bumptech.glide.provider;

import com.bumptech.glide.load.ResourceDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ResourceDecoderRegistry {
   private final List<String> bucketPriorityList = new ArrayList<>();
   private final Map<String, List<ResourceDecoderRegistry.Entry<?, ?>>> decoders = new HashMap<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private List<ResourceDecoderRegistry.Entry<?, ?>> getOrAddEntryList(String var1) {
      synchronized (this){} // $VF: monitorenter 

      Object var2;
      label99: {
         Throwable var10000;
         label103: {
            try {
               if (!this.bucketPriorityList.contains(var1)) {
                  this.bucketPriorityList.add(var1);
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label103;
            }

            List var3;
            try {
               var3 = this.decoders.get(var1);
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var17 = false;
               break label103;
            }

            var2 = var3;
            if (var3 != null) {
               break label99;
            }

            label91:
            try {
               var2 = new ArrayList();
               this.decoders.put(var1, (List<ResourceDecoderRegistry.Entry<?, ?>>)var2);
               break label99;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label91;
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
      return (List<ResourceDecoderRegistry.Entry<?, ?>>)var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T, R> void append(String var1, ResourceDecoder<T, R> var2, Class<T> var3, Class<R> var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var8 = this.getOrAddEntryList(var1);
         ResourceDecoderRegistry.Entry var5 = new ResourceDecoderRegistry.Entry(var3, var4, var2);
         var8.add(var5);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T, R> List<ResourceDecoder<T, R>> getDecoders(Class<T> var1, Class<R> var2) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var3;
      label173: {
         Throwable var10000;
         label172: {
            Iterator var4;
            try {
               var3 = new ArrayList();
               var4 = this.bucketPriorityList.iterator();
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label172;
            }

            label169:
            while (true) {
               List var28;
               try {
                  if (!var4.hasNext()) {
                     break label173;
                  }

                  String var5 = (String)var4.next();
                  var28 = this.decoders.get(var5);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var30 = false;
                  break;
               }

               if (var28 != null) {
                  Iterator var6;
                  try {
                     var6 = var28.iterator();
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var31 = false;
                     break;
                  }

                  while (true) {
                     try {
                        if (!var6.hasNext()) {
                           break;
                        }

                        ResourceDecoderRegistry.Entry var29 = (ResourceDecoderRegistry.Entry)var6.next();
                        if (var29.handles(var1, var2)) {
                           var3.add(var29.decoder);
                        }
                     } catch (Throwable var25) {
                        var10000 = var25;
                        boolean var32 = false;
                        break label169;
                     }
                  }
               }
            }
         }

         Throwable var27 = var10000;
         // $VF: monitorexit
         throw var27;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T, R> List<Class<R>> getResourceClasses(Class<T> var1, Class<R> var2) {
      synchronized (this){} // $VF: monitorenter 

      ArrayList var3;
      label194: {
         Throwable var10000;
         label193: {
            Iterator var4;
            try {
               var3 = new ArrayList();
               var4 = this.bucketPriorityList.iterator();
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label193;
            }

            label190:
            while (true) {
               List var28;
               try {
                  if (!var4.hasNext()) {
                     break label194;
                  }

                  String var5 = (String)var4.next();
                  var28 = this.decoders.get(var5);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var30 = false;
                  break;
               }

               if (var28 != null) {
                  try {
                     var29 = var28.iterator();
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var31 = false;
                     break;
                  }

                  while (true) {
                     try {
                        if (!var29.hasNext()) {
                           break;
                        }

                        ResourceDecoderRegistry.Entry var6 = (ResourceDecoderRegistry.Entry)var29.next();
                        if (var6.handles(var1, var2) && !var3.contains(var6.resourceClass)) {
                           var3.add(var6.resourceClass);
                        }
                     } catch (Throwable var25) {
                        var10000 = var25;
                        boolean var32 = false;
                        break label190;
                     }
                  }
               }
            }
         }

         Throwable var27 = var10000;
         // $VF: monitorexit
         throw var27;
      }

      // $VF: monitorexit
      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public <T, R> void prepend(String var1, ResourceDecoder<T, R> var2, Class<T> var3, Class<R> var4) {
      synchronized (this){} // $VF: monitorenter 

      try {
         List var8 = this.getOrAddEntryList(var1);
         ResourceDecoderRegistry.Entry var5 = new ResourceDecoderRegistry.Entry(var3, var4, var2);
         var8.add(0, var5);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setBucketPriorityList(List<String> var1) {
      synchronized (this){} // $VF: monitorenter 

      label187: {
         Throwable var10000;
         label186: {
            ArrayList var2;
            Iterator var4;
            try {
               var2 = new ArrayList<>(this.bucketPriorityList);
               this.bucketPriorityList.clear();
               var4 = var1.iterator();
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label186;
            }

            label185:
            while (true) {
               try {
                  if (var4.hasNext()) {
                     String var27 = (String)var4.next();
                     this.bucketPriorityList.add(var27);
                     continue;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var28 = false;
                  break;
               }

               try {
                  var26 = var2.iterator();
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var29 = false;
                  break;
               }

               while (true) {
                  try {
                     if (!var26.hasNext()) {
                        break label187;
                     }

                     String var3 = (String)var26.next();
                     if (!var1.contains(var3)) {
                        this.bucketPriorityList.add(var3);
                     }
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var30 = false;
                     break label185;
                  }
               }
            }
         }

         Throwable var25 = var10000;
         // $VF: monitorexit
         throw var25;
      }

      // $VF: monitorexit
   }

   private static class Entry<T, R> {
      private final Class<T> dataClass;
      final ResourceDecoder<T, R> decoder;
      final Class<R> resourceClass;

      public Entry(Class<T> var1, Class<R> var2, ResourceDecoder<T, R> var3) {
         this.dataClass = var1;
         this.resourceClass = var2;
         this.decoder = var3;
      }

      public boolean handles(Class<?> var1, Class<?> var2) {
         boolean var3;
         if (this.dataClass.isAssignableFrom(var1) && var2.isAssignableFrom(this.resourceClass)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}

package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.resource.transcode.UnitTranscoder;
import com.bumptech.glide.util.MultiClassKey;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

public class LoadPathCache {
   private static final LoadPath<?, ?, ?> NO_PATHS_SIGNAL = new LoadPath<>(
      Object.class,
      Object.class,
      Object.class,
      Collections.singletonList(new DecodePath<>(Object.class, Object.class, Object.class, Collections.emptyList(), new UnitTranscoder<>(), null)),
      null
   );
   private final ArrayMap<MultiClassKey, LoadPath<?, ?, ?>> cache = new ArrayMap<>();
   private final AtomicReference<MultiClassKey> keyRef = new AtomicReference<>();

   private MultiClassKey getKey(Class<?> var1, Class<?> var2, Class<?> var3) {
      MultiClassKey var5 = this.keyRef.getAndSet(null);
      MultiClassKey var4 = var5;
      if (var5 == null) {
         var4 = new MultiClassKey();
      }

      var4.set(var1, var2, var3);
      return var4;
   }

   public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> get(Class<Data> param1, Class<TResource> param2, Class<Transcode> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 1
      // 02: aload 2
      // 03: aload 3
      // 04: invokespecial com/bumptech/glide/provider/LoadPathCache.getKey (Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)Lcom/bumptech/glide/util/MultiClassKey;
      // 07: astore 2
      // 08: aload 0
      // 09: getfield com/bumptech/glide/provider/LoadPathCache.cache Landroidx/collection/ArrayMap;
      // 0c: astore 1
      // 0d: aload 1
      // 0e: monitorenter
      // 0f: aload 0
      // 10: getfield com/bumptech/glide/provider/LoadPathCache.cache Landroidx/collection/ArrayMap;
      // 13: aload 2
      // 14: invokevirtual androidx/collection/ArrayMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 17: checkcast com/bumptech/glide/load/engine/LoadPath
      // 1a: astore 3
      // 1b: aload 1
      // 1c: monitorexit
      // 1d: aload 0
      // 1e: getfield com/bumptech/glide/provider/LoadPathCache.keyRef Ljava/util/concurrent/atomic/AtomicReference;
      // 21: aload 2
      // 22: invokevirtual java/util/concurrent/atomic/AtomicReference.set (Ljava/lang/Object;)V
      // 25: aload 3
      // 26: areturn
      // 27: astore 2
      // 28: aload 1
      // 29: monitorexit
      // 2a: aload 2
      // 2b: athrow
   }

   public boolean isEmptyLoadPath(LoadPath<?, ?, ?> var1) {
      return NO_PATHS_SIGNAL.equals(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void put(Class<?> var1, Class<?> var2, Class<?> var3, LoadPath<?, ?, ?> var4) {
      ArrayMap var5 = this.cache;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label129: {
         ArrayMap var6;
         MultiClassKey var7;
         try {
            var6 = this.cache;
            var7 = new MultiClassKey(var1, var2, var3);
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var10001 = false;
            break label129;
         }

         if (var4 == null) {
            try {
               var4 = NO_PATHS_SIGNAL;
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var29 = false;
               break label129;
            }
         }

         label118:
         try {
            var6.put(var7, var4);
            // $VF: monitorexit
            return;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var30 = false;
            break label118;
         }
      }

      while (true) {
         Throwable var28 = var10000;

         try {
            // $VF: monitorexit
            throw var28;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var31 = false;
            continue;
         }
      }
   }
}

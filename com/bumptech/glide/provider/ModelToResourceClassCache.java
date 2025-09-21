package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class ModelToResourceClassCache {
   private final ArrayMap<MultiClassKey, List<Class<?>>> registeredResourceClassCache;
   private final AtomicReference<MultiClassKey> resourceClassKeyRef = new AtomicReference<>();

   public ModelToResourceClassCache() {
      this.registeredResourceClassCache = new ArrayMap<>();
   }

   public void clear() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 0b: invokevirtual androidx/collection/ArrayMap.clear ()V
      // 0e: aload 1
      // 0f: monitorexit
      // 10: return
      // 11: astore 2
      // 12: aload 1
      // 13: monitorexit
      // 14: aload 2
      // 15: athrow
   }

   public List<Class<?>> get(Class<?> param1, Class<?> param2, Class<?> param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/provider/ModelToResourceClassCache.resourceClassKeyRef Ljava/util/concurrent/atomic/AtomicReference;
      // 04: aconst_null
      // 05: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 08: checkcast com/bumptech/glide/util/MultiClassKey
      // 0b: astore 4
      // 0d: aload 4
      // 0f: ifnonnull 20
      // 12: new com/bumptech/glide/util/MultiClassKey
      // 15: dup
      // 16: aload 1
      // 17: aload 2
      // 18: aload 3
      // 19: invokespecial com/bumptech/glide/util/MultiClassKey.<init> (Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
      // 1c: astore 1
      // 1d: goto 2b
      // 20: aload 4
      // 22: aload 1
      // 23: aload 2
      // 24: aload 3
      // 25: invokevirtual com/bumptech/glide/util/MultiClassKey.set (Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
      // 28: aload 4
      // 2a: astore 1
      // 2b: aload 0
      // 2c: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 2f: astore 2
      // 30: aload 2
      // 31: monitorenter
      // 32: aload 0
      // 33: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 36: aload 1
      // 37: invokevirtual androidx/collection/ArrayMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3a: checkcast java/util/List
      // 3d: astore 3
      // 3e: aload 2
      // 3f: monitorexit
      // 40: aload 0
      // 41: getfield com/bumptech/glide/provider/ModelToResourceClassCache.resourceClassKeyRef Ljava/util/concurrent/atomic/AtomicReference;
      // 44: aload 1
      // 45: invokevirtual java/util/concurrent/atomic/AtomicReference.set (Ljava/lang/Object;)V
      // 48: aload 3
      // 49: areturn
      // 4a: astore 1
      // 4b: aload 2
      // 4c: monitorexit
      // 4d: aload 1
      // 4e: athrow
   }

   public void put(Class<?> param1, Class<?> param2, Class<?> param3, List<Class<?>> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 04: astore 5
      // 06: aload 5
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield com/bumptech/glide/provider/ModelToResourceClassCache.registeredResourceClassCache Landroidx/collection/ArrayMap;
      // 0d: astore 6
      // 0f: new com/bumptech/glide/util/MultiClassKey
      // 12: astore 7
      // 14: aload 7
      // 16: aload 1
      // 17: aload 2
      // 18: aload 3
      // 19: invokespecial com/bumptech/glide/util/MultiClassKey.<init> (Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/Class;)V
      // 1c: aload 6
      // 1e: aload 7
      // 20: aload 4
      // 22: invokevirtual androidx/collection/ArrayMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 25: pop
      // 26: aload 5
      // 28: monitorexit
      // 29: return
      // 2a: astore 1
      // 2b: aload 5
      // 2d: monitorexit
      // 2e: aload 1
      // 2f: athrow
   }
}

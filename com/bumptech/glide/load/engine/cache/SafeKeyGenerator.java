package com.bumptech.glide.load.engine.cache;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class SafeKeyGenerator {
   private final Pools.Pool<SafeKeyGenerator.PoolableDigestContainer> digestPool;
   private final LruCache<Key, String> loadIdToSafeHash = new LruCache<>(1000L);

   public SafeKeyGenerator() {
      this.digestPool = FactoryPools.threadSafe(10, new FactoryPools.Factory<SafeKeyGenerator.PoolableDigestContainer>(this) {
         final SafeKeyGenerator this$0;

         {
            this.this$0 = var1;
         }

         public SafeKeyGenerator.PoolableDigestContainer create() {
            try {
               return new SafeKeyGenerator.PoolableDigestContainer(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException var2) {
               throw new RuntimeException(var2);
            }
         }
      });
   }

   private String calculateHexStringDigest(Key var1) {
      SafeKeyGenerator.PoolableDigestContainer var2 = Preconditions.checkNotNull(this.digestPool.acquire());

      try {
         var1.updateDiskCacheKey(var2.messageDigest);
         var5 = Util.sha256BytesToHex(var2.messageDigest.digest());
      } finally {
         this.digestPool.release(var2);
      }

      return var5;
   }

   public String getSafeKey(Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/bumptech/glide/load/engine/cache/SafeKeyGenerator.loadIdToSafeHash Lcom/bumptech/glide/util/LruCache;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/bumptech/glide/load/engine/cache/SafeKeyGenerator.loadIdToSafeHash Lcom/bumptech/glide/util/LruCache;
      // 0b: aload 1
      // 0c: invokevirtual com/bumptech/glide/util/LruCache.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0f: checkcast java/lang/String
      // 12: astore 3
      // 13: aload 2
      // 14: monitorexit
      // 15: aload 3
      // 16: astore 2
      // 17: aload 3
      // 18: ifnonnull 21
      // 1b: aload 0
      // 1c: aload 1
      // 1d: invokespecial com/bumptech/glide/load/engine/cache/SafeKeyGenerator.calculateHexStringDigest (Lcom/bumptech/glide/load/Key;)Ljava/lang/String;
      // 20: astore 2
      // 21: aload 0
      // 22: getfield com/bumptech/glide/load/engine/cache/SafeKeyGenerator.loadIdToSafeHash Lcom/bumptech/glide/util/LruCache;
      // 25: astore 3
      // 26: aload 3
      // 27: monitorenter
      // 28: aload 0
      // 29: getfield com/bumptech/glide/load/engine/cache/SafeKeyGenerator.loadIdToSafeHash Lcom/bumptech/glide/util/LruCache;
      // 2c: aload 1
      // 2d: aload 2
      // 2e: invokevirtual com/bumptech/glide/util/LruCache.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 31: pop
      // 32: aload 3
      // 33: monitorexit
      // 34: aload 2
      // 35: areturn
      // 36: astore 1
      // 37: aload 3
      // 38: monitorexit
      // 39: aload 1
      // 3a: athrow
      // 3b: astore 1
      // 3c: aload 2
      // 3d: monitorexit
      // 3e: aload 1
      // 3f: athrow
   }

   private static final class PoolableDigestContainer implements FactoryPools.Poolable {
      final MessageDigest messageDigest;
      private final StateVerifier stateVerifier = StateVerifier.newInstance();

      PoolableDigestContainer(MessageDigest var1) {
         this.messageDigest = var1;
      }

      @Override
      public StateVerifier getVerifier() {
         return this.stateVerifier;
      }
   }
}

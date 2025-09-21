package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSpec;

public interface CacheKeyFactory {
   CacheKeyFactory DEFAULT = CacheKeyFactory$$ExternalSyntheticLambda0.INSTANCE;

   String buildCacheKey(DataSpec var1);
}

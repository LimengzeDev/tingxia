package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public final class LoadEventInfo {
   private static final AtomicLong idSource = new AtomicLong();
   public final long bytesLoaded;
   public final DataSpec dataSpec;
   public final long elapsedRealtimeMs;
   public final long loadDurationMs;
   public final long loadTaskId;
   public final Map<String, List<String>> responseHeaders;
   public final Uri uri;

   public LoadEventInfo(long var1, DataSpec var3, long var4) {
      this(var1, var3, var3.uri, Collections.emptyMap(), var4, 0L, 0L);
   }

   public LoadEventInfo(long var1, DataSpec var3, Uri var4, Map<String, List<String>> var5, long var6, long var8, long var10) {
      this.loadTaskId = var1;
      this.dataSpec = var3;
      this.uri = var4;
      this.responseHeaders = var5;
      this.elapsedRealtimeMs = var6;
      this.loadDurationMs = var8;
      this.bytesLoaded = var10;
   }

   public static long getNewId() {
      return idSource.getAndIncrement();
   }
}

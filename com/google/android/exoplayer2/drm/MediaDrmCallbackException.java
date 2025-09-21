package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class MediaDrmCallbackException extends IOException {
   public final long bytesLoaded;
   public final DataSpec dataSpec;
   public final Map<String, List<String>> responseHeaders;
   public final Uri uriAfterRedirects;

   public MediaDrmCallbackException(DataSpec var1, Uri var2, Map<String, List<String>> var3, long var4, Throwable var6) {
      super(var6);
      this.dataSpec = var1;
      this.uriAfterRedirects = var2;
      this.responseHeaders = var3;
      this.bytesLoaded = var4;
   }
}

package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;

// $VF: synthetic class
public final class ContentMetadata$-CC {
   public static long getContentLength(ContentMetadata var0) {
      return var0.get("exo_len", -1L);
   }

   public static Uri getRedirectedUri(ContentMetadata var0) {
      Object var1 = null;
      String var2 = var0.get("exo_redir", (String)null);
      Uri var3;
      if (var2 == null) {
         var3 = (Uri)var1;
      } else {
         var3 = Uri.parse(var2);
      }

      return var3;
   }
}

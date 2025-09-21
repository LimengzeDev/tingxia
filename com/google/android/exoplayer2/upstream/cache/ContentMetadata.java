package com.google.android.exoplayer2.upstream.cache;

public interface ContentMetadata {
   String KEY_CONTENT_LENGTH = "exo_len";
   String KEY_CUSTOM_PREFIX = "custom_";
   String KEY_REDIRECTED_URI = "exo_redir";

   boolean contains(String var1);

   long get(String var1, long var2);

   String get(String var1, String var2);

   byte[] get(String var1, byte[] var2);
}

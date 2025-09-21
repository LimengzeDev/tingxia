package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public final class FilteringManifestParser<T extends FilterableManifest<T>> implements ParsingLoadable$Parser<T> {
   private final ParsingLoadable$Parser<? extends T> parser;
   private final List<StreamKey> streamKeys;

   public FilteringManifestParser(ParsingLoadable$Parser<? extends T> var1, List<StreamKey> var2) {
      this.parser = var1;
      this.streamKeys = var2;
   }

   public T parse(Uri var1, InputStream var2) throws IOException {
      FilterableManifest var5 = this.parser.parse(var1, var2);
      List var3 = this.streamKeys;
      FilterableManifest var4 = var5;
      if (var3 != null) {
         if (var3.isEmpty()) {
            var4 = var5;
         } else {
            var4 = (FilterableManifest)var5.copy(this.streamKeys);
         }
      }

      return (T)var4;
   }
}

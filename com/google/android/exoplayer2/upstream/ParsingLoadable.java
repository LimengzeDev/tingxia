package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.upstream.Loader.Loadable;
import com.google.android.exoplayer2.upstream.ParsingLoadable.Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class ParsingLoadable<T> implements Loadable {
   private final StatsDataSource dataSource;
   public final DataSpec dataSpec;
   public final long loadTaskId;
   private final Parser<? extends T> parser;
   private volatile T result;
   public final int type;

   public ParsingLoadable(DataSource var1, Uri var2, int var3, Parser<? extends T> var4) {
      this(var1, new DataSpec.Builder().setUri(var2).setFlags(1).build(), var3, var4);
   }

   public ParsingLoadable(DataSource var1, DataSpec var2, int var3, Parser<? extends T> var4) {
      this.dataSource = new StatsDataSource(var1);
      this.dataSpec = var2;
      this.type = var3;
      this.parser = var4;
      this.loadTaskId = LoadEventInfo.getNewId();
   }

   public static <T> T load(DataSource var0, Parser<? extends T> var1, Uri var2, int var3) throws IOException {
      ParsingLoadable var4 = new ParsingLoadable(var0, var2, var3, var1);
      var4.load();
      return Assertions.checkNotNull((T)var4.getResult());
   }

   public static <T> T load(DataSource var0, Parser<? extends T> var1, DataSpec var2, int var3) throws IOException {
      ParsingLoadable var4 = new ParsingLoadable(var0, var2, var3, var1);
      var4.load();
      return Assertions.checkNotNull((T)var4.getResult());
   }

   public long bytesLoaded() {
      return this.dataSource.getBytesRead();
   }

   public final void cancelLoad() {
   }

   public Map<String, List<String>> getResponseHeaders() {
      return this.dataSource.getLastResponseHeaders();
   }

   public final T getResult() {
      return this.result;
   }

   public Uri getUri() {
      return this.dataSource.getLastOpenedUri();
   }

   public final void load() throws IOException {
      this.dataSource.resetBytesRead();
      DataSourceInputStream var1 = new DataSourceInputStream(this.dataSource, this.dataSpec);

      try {
         var1.open();
         Uri var2 = Assertions.checkNotNull(this.dataSource.getUri());
         this.result = (T)this.parser.parse(var2, var1);
      } finally {
         Util.closeQuietly(var1);
      }
   }
}

package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class ResolvingDataSource implements DataSource {
   private final ResolvingDataSource.Resolver resolver;
   private final DataSource upstreamDataSource;
   private boolean upstreamOpened;

   public ResolvingDataSource(DataSource var1, ResolvingDataSource.Resolver var2) {
      this.upstreamDataSource = var1;
      this.resolver = var2;
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.upstreamDataSource.addTransferListener(var1);
   }

   public void close() throws IOException {
      if (this.upstreamOpened) {
         this.upstreamOpened = false;
         this.upstreamDataSource.close();
      }
   }

   public Map<String, List<String>> getResponseHeaders() {
      return this.upstreamDataSource.getResponseHeaders();
   }

   public Uri getUri() {
      Uri var1 = this.upstreamDataSource.getUri();
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = this.resolver.resolveReportedUri(var1);
      }

      return var1;
   }

   public long open(DataSpec var1) throws IOException {
      var1 = this.resolver.resolveDataSpec(var1);
      this.upstreamOpened = true;
      return this.upstreamDataSource.open(var1);
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      return this.upstreamDataSource.read(var1, var2, var3);
   }

   public static final class Factory implements DataSource$Factory {
      private final ResolvingDataSource.Resolver resolver;
      private final DataSource$Factory upstreamFactory;

      public Factory(DataSource$Factory var1, ResolvingDataSource.Resolver var2) {
         this.upstreamFactory = var1;
         this.resolver = var2;
      }

      public ResolvingDataSource createDataSource() {
         return new ResolvingDataSource(this.upstreamFactory.createDataSource(), this.resolver);
      }
   }

   public interface Resolver {
      DataSpec resolveDataSpec(DataSpec var1) throws IOException;

      Uri resolveReportedUri(Uri var1);
   }
}

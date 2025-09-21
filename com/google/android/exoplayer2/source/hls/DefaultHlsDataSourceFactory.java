package com.google.android.exoplayer2.source.hls;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSource.Factory;

public final class DefaultHlsDataSourceFactory implements HlsDataSourceFactory {
   private final Factory dataSourceFactory;

   public DefaultHlsDataSourceFactory(Factory var1) {
      this.dataSourceFactory = var1;
   }

   @Override
   public DataSource createDataSource(int var1) {
      return this.dataSourceFactory.createDataSource();
   }
}

package com.google.android.exoplayer2.upstream;

import android.content.Context;

@Deprecated
public final class DefaultDataSourceFactory implements DataSource$Factory {
   private final DataSource$Factory baseDataSourceFactory;
   private final Context context;
   private final TransferListener listener;

   public DefaultDataSourceFactory(Context var1) {
      this(var1, (String)null, null);
   }

   public DefaultDataSourceFactory(Context var1, DataSource$Factory var2) {
      this(var1, null, var2);
   }

   public DefaultDataSourceFactory(Context var1, TransferListener var2, DataSource$Factory var3) {
      this.context = var1.getApplicationContext();
      this.listener = var2;
      this.baseDataSourceFactory = var3;
   }

   public DefaultDataSourceFactory(Context var1, String var2) {
      this(var1, var2, null);
   }

   public DefaultDataSourceFactory(Context var1, String var2, TransferListener var3) {
      this(var1, var3, new DefaultHttpDataSource.Factory().setUserAgent(var2));
   }

   public DefaultDataSource createDataSource() {
      DefaultDataSource var2 = new DefaultDataSource(this.context, this.baseDataSourceFactory.createDataSource());
      TransferListener var1 = this.listener;
      if (var1 != null) {
         var2.addTransferListener(var1);
      }

      return var2;
   }
}

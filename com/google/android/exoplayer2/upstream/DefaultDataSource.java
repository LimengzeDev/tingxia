package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class DefaultDataSource implements DataSource {
   private static final String SCHEME_ANDROID_RESOURCE = "android.resource";
   private static final String SCHEME_ASSET = "asset";
   private static final String SCHEME_CONTENT = "content";
   private static final String SCHEME_DATA = "data";
   private static final String SCHEME_RAW = "rawresource";
   private static final String SCHEME_RTMP = "rtmp";
   private static final String SCHEME_UDP = "udp";
   private static final String TAG = "DefaultDataSource";
   private DataSource assetDataSource;
   private final DataSource baseDataSource;
   private DataSource contentDataSource;
   private final Context context;
   private DataSource dataSchemeDataSource;
   private DataSource dataSource;
   private DataSource fileDataSource;
   private DataSource rawResourceDataSource;
   private DataSource rtmpDataSource;
   private final List<TransferListener> transferListeners;
   private DataSource udpDataSource;

   public DefaultDataSource(Context var1, DataSource var2) {
      this.context = var1.getApplicationContext();
      this.baseDataSource = Assertions.checkNotNull(var2);
      this.transferListeners = new ArrayList<>();
   }

   public DefaultDataSource(Context var1, String var2, int var3, int var4, boolean var5) {
      this(
         var1,
         new DefaultHttpDataSource.Factory()
            .setUserAgent(var2)
            .setConnectTimeoutMs(var3)
            .setReadTimeoutMs(var4)
            .setAllowCrossProtocolRedirects(var5)
            .createDataSource()
      );
   }

   public DefaultDataSource(Context var1, String var2, boolean var3) {
      this(var1, var2, 8000, 8000, var3);
   }

   public DefaultDataSource(Context var1, boolean var2) {
      this(var1, null, 8000, 8000, var2);
   }

   private void addListenersToDataSource(DataSource var1) {
      for (int var2 = 0; var2 < this.transferListeners.size(); var2++) {
         var1.addTransferListener(this.transferListeners.get(var2));
      }
   }

   private DataSource getAssetDataSource() {
      if (this.assetDataSource == null) {
         AssetDataSource var1 = new AssetDataSource(this.context);
         this.assetDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.assetDataSource;
   }

   private DataSource getContentDataSource() {
      if (this.contentDataSource == null) {
         ContentDataSource var1 = new ContentDataSource(this.context);
         this.contentDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.contentDataSource;
   }

   private DataSource getDataSchemeDataSource() {
      if (this.dataSchemeDataSource == null) {
         DataSchemeDataSource var1 = new DataSchemeDataSource();
         this.dataSchemeDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.dataSchemeDataSource;
   }

   private DataSource getFileDataSource() {
      if (this.fileDataSource == null) {
         FileDataSource var1 = new FileDataSource();
         this.fileDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.fileDataSource;
   }

   private DataSource getRawResourceDataSource() {
      if (this.rawResourceDataSource == null) {
         RawResourceDataSource var1 = new RawResourceDataSource(this.context);
         this.rawResourceDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.rawResourceDataSource;
   }

   private DataSource getRtmpDataSource() {
      if (this.rtmpDataSource == null) {
         try {
            DataSource var1 = (DataSource)Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor().newInstance();
            this.rtmpDataSource = var1;
            this.addListenersToDataSource(var1);
         } catch (ClassNotFoundException var2) {
            Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
         } catch (Exception var3) {
            throw new RuntimeException("Error instantiating RTMP extension", var3);
         }

         if (this.rtmpDataSource == null) {
            this.rtmpDataSource = this.baseDataSource;
         }
      }

      return this.rtmpDataSource;
   }

   private DataSource getUdpDataSource() {
      if (this.udpDataSource == null) {
         UdpDataSource var1 = new UdpDataSource();
         this.udpDataSource = var1;
         this.addListenersToDataSource(var1);
      }

      return this.udpDataSource;
   }

   private void maybeAddListenerToDataSource(DataSource var1, TransferListener var2) {
      if (var1 != null) {
         var1.addTransferListener(var2);
      }
   }

   public void addTransferListener(TransferListener var1) {
      Assertions.checkNotNull(var1);
      this.baseDataSource.addTransferListener(var1);
      this.transferListeners.add(var1);
      this.maybeAddListenerToDataSource(this.fileDataSource, var1);
      this.maybeAddListenerToDataSource(this.assetDataSource, var1);
      this.maybeAddListenerToDataSource(this.contentDataSource, var1);
      this.maybeAddListenerToDataSource(this.rtmpDataSource, var1);
      this.maybeAddListenerToDataSource(this.udpDataSource, var1);
      this.maybeAddListenerToDataSource(this.dataSchemeDataSource, var1);
      this.maybeAddListenerToDataSource(this.rawResourceDataSource, var1);
   }

   public void close() throws IOException {
      DataSource var1 = this.dataSource;
      if (var1 != null) {
         try {
            var1.close();
         } finally {
            this.dataSource = null;
         }
      }
   }

   public Map<String, List<String>> getResponseHeaders() {
      DataSource var1 = this.dataSource;
      Map var2;
      if (var1 == null) {
         var2 = Collections.emptyMap();
      } else {
         var2 = var1.getResponseHeaders();
      }

      return var2;
   }

   public Uri getUri() {
      DataSource var1 = this.dataSource;
      Uri var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.getUri();
      }

      return var2;
   }

   public long open(DataSpec var1) throws IOException {
      boolean var2;
      if (this.dataSource == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      String var3 = var1.uri.getScheme();
      if (Util.isLocalFileUri(var1.uri)) {
         var3 = var1.uri.getPath();
         if (var3 != null && var3.startsWith("/android_asset/")) {
            this.dataSource = this.getAssetDataSource();
         } else {
            this.dataSource = this.getFileDataSource();
         }
      } else if ("asset".equals(var3)) {
         this.dataSource = this.getAssetDataSource();
      } else if ("content".equals(var3)) {
         this.dataSource = this.getContentDataSource();
      } else if ("rtmp".equals(var3)) {
         this.dataSource = this.getRtmpDataSource();
      } else if ("udp".equals(var3)) {
         this.dataSource = this.getUdpDataSource();
      } else if ("data".equals(var3)) {
         this.dataSource = this.getDataSchemeDataSource();
      } else if (!"rawresource".equals(var3) && !"android.resource".equals(var3)) {
         this.dataSource = this.baseDataSource;
      } else {
         this.dataSource = this.getRawResourceDataSource();
      }

      return this.dataSource.open(var1);
   }

   public int read(byte[] var1, int var2, int var3) throws IOException {
      return Assertions.checkNotNull(this.dataSource).read(var1, var2, var3);
   }

   public static final class Factory implements DataSource$Factory {
      private final DataSource$Factory baseDataSourceFactory;
      private final Context context;
      private TransferListener transferListener;

      public Factory(Context var1) {
         this(var1, new DefaultHttpDataSource.Factory());
      }

      public Factory(Context var1, DataSource$Factory var2) {
         this.context = var1.getApplicationContext();
         this.baseDataSourceFactory = var2;
      }

      public DefaultDataSource createDataSource() {
         DefaultDataSource var2 = new DefaultDataSource(this.context, this.baseDataSourceFactory.createDataSource());
         TransferListener var1 = this.transferListener;
         if (var1 != null) {
            var2.addTransferListener(var1);
         }

         return var2;
      }

      public DefaultDataSource.Factory setTransferListener(TransferListener var1) {
         this.transferListener = var1;
         return this;
      }
   }
}

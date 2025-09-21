package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.upstream.HttpDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.util.Iterator;
import java.util.Map.Entry;

public final class DefaultDrmSessionManagerProvider implements DrmSessionManagerProvider {
   private MediaItem.DrmConfiguration drmConfiguration;
   private Factory drmHttpDataSourceFactory;
   private final Object lock = new Object();
   private DrmSessionManager manager;
   private String userAgent;

   private DrmSessionManager createManager(MediaItem.DrmConfiguration var1) {
      Iterator var2 = this.drmHttpDataSourceFactory;
      if (var2 == null) {
         var2 = new com.google.android.exoplayer2.upstream.DefaultHttpDataSource.Factory().setUserAgent(this.userAgent);
      }

      String var3;
      if (var1.licenseUri == null) {
         var3 = null;
      } else {
         var3 = var1.licenseUri.toString();
      }

      HttpMediaDrmCallback var4 = new HttpMediaDrmCallback(var3, var1.forceDefaultLicenseUri, var2);
      var2 = var1.licenseRequestHeaders.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var7 = (Entry)var2.next();
         var4.setKeyRequestProperty((String)var7.getKey(), (String)var7.getValue());
      }

      DefaultDrmSessionManager var6 = new DefaultDrmSessionManager.Builder()
         .setUuidAndExoMediaDrmProvider(var1.scheme, FrameworkMediaDrm.DEFAULT_PROVIDER)
         .setMultiSession(var1.multiSession)
         .setPlayClearSamplesWithoutKeys(var1.playClearContentWithoutKey)
         .setUseDrmSessionsForClearContent(Ints.toArray(var1.forcedSessionTrackTypes))
         .build(var4);
      var6.setMode(0, var1.getKeySetId());
      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public DrmSessionManager get(MediaItem var1) {
      Assertions.checkNotNull(var1.localConfiguration);
      MediaItem.DrmConfiguration var2 = var1.localConfiguration.drmConfiguration;
      if (var2 != null && Util.SDK_INT >= 18) {
         Object var15 = this.lock;
         synchronized (var15){} // $VF: monitorenter 

         Throwable var10000;
         label109: {
            try {
               if (!Util.areEqual(var2, this.drmConfiguration)) {
                  this.drmConfiguration = var2;
                  this.manager = this.createManager(var2);
               }

               var16 = (DrmSessionManager)Assertions.checkNotNull(this.manager);
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label109;
            }

            label106:
            try {
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label106;
            }
         }

         while (true) {
            Throwable var17 = var10000;

            try {
               // $VF: monitorexit
               throw var17;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var19 = false;
               continue;
            }
         }
      } else {
         return DrmSessionManager.DRM_UNSUPPORTED;
      }
   }

   public void setDrmHttpDataSourceFactory(Factory var1) {
      this.drmHttpDataSourceFactory = var1;
   }

   public void setDrmUserAgent(String var1) {
      this.userAgent = var1;
   }
}

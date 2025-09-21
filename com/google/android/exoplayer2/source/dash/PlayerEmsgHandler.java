package com.google.android.exoplayer2.source.dash;

import android.os.Handler;
import android.os.Message;
import android.os.Handler.Callback;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Map.Entry;

public final class PlayerEmsgHandler implements Callback {
   private static final int EMSG_MANIFEST_EXPIRED = 1;
   private final Allocator allocator;
   private boolean chunkLoadedCompletedSinceLastManifestRefreshRequest;
   private final EventMessageDecoder decoder;
   private long expiredManifestPublishTimeUs;
   private final Handler handler;
   private boolean isWaitingForManifestRefresh;
   private DashManifest manifest;
   private final TreeMap<Long, Long> manifestPublishTimeToExpiryTimeUs;
   private final PlayerEmsgHandler.PlayerEmsgCallback playerEmsgCallback;
   private boolean released;

   public PlayerEmsgHandler(DashManifest var1, PlayerEmsgHandler.PlayerEmsgCallback var2, Allocator var3) {
      this.manifest = var1;
      this.playerEmsgCallback = var2;
      this.allocator = var3;
      this.manifestPublishTimeToExpiryTimeUs = new TreeMap<>();
      this.handler = Util.createHandlerForCurrentLooper(this);
      this.decoder = new EventMessageDecoder();
   }

   private Entry<Long, Long> ceilingExpiryEntryForPublishTime(long var1) {
      return this.manifestPublishTimeToExpiryTimeUs.ceilingEntry(var1);
   }

   private static long getManifestPublishTimeMsInEmsg(EventMessage var0) {
      try {
         return Util.parseXsDateTime(Util.fromUtf8Bytes(var0.messageData));
      } catch (ParserException var3) {
         return -9223372036854775807L;
      }
   }

   private void handleManifestExpiredMessage(long var1, long var3) {
      Long var5 = this.manifestPublishTimeToExpiryTimeUs.get(var3);
      if (var5 == null) {
         this.manifestPublishTimeToExpiryTimeUs.put(var3, var1);
      } else if (var5 > var1) {
         this.manifestPublishTimeToExpiryTimeUs.put(var3, var1);
      }
   }

   private static boolean isPlayerEmsgEvent(String var0, String var1) {
      boolean var2;
      if (!"urn:mpeg:dash:event:2012".equals(var0) || !"1".equals(var1) && !"2".equals(var1) && !"3".equals(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void maybeNotifyDashManifestRefreshNeeded() {
      if (this.chunkLoadedCompletedSinceLastManifestRefreshRequest) {
         this.isWaitingForManifestRefresh = true;
         this.chunkLoadedCompletedSinceLastManifestRefreshRequest = false;
         this.playerEmsgCallback.onDashManifestRefreshRequested();
      }
   }

   private void notifyManifestPublishTimeExpired() {
      this.playerEmsgCallback.onDashManifestPublishTimeExpired(this.expiredManifestPublishTimeUs);
   }

   private void removePreviouslyExpiredManifestPublishTimeValues() {
      Iterator var1 = this.manifestPublishTimeToExpiryTimeUs.entrySet().iterator();

      while (var1.hasNext()) {
         if ((Long)((Entry)var1.next()).getKey() < this.manifest.publishTimeMs) {
            var1.remove();
         }
      }
   }

   public boolean handleMessage(Message var1) {
      if (this.released) {
         return true;
      } else if (var1.what != 1) {
         return false;
      } else {
         PlayerEmsgHandler.ManifestExpiryEventInfo var2 = (PlayerEmsgHandler.ManifestExpiryEventInfo)var1.obj;
         this.handleManifestExpiredMessage(var2.eventTimeUs, var2.manifestPublishTimeMsInEmsg);
         return true;
      }
   }

   boolean maybeRefreshManifestBeforeLoadingNextChunk(long var1) {
      boolean var3 = this.manifest.dynamic;
      boolean var4 = false;
      if (!var3) {
         return false;
      } else if (this.isWaitingForManifestRefresh) {
         return true;
      } else {
         Entry var5 = this.ceilingExpiryEntryForPublishTime(this.manifest.publishTimeMs);
         var3 = var4;
         if (var5 != null) {
            var3 = var4;
            if ((Long)var5.getValue() < var1) {
               this.expiredManifestPublishTimeUs = (Long)var5.getKey();
               this.notifyManifestPublishTimeExpired();
               var3 = true;
            }
         }

         if (var3) {
            this.maybeNotifyDashManifestRefreshNeeded();
         }

         return var3;
      }
   }

   public PlayerEmsgHandler.PlayerTrackEmsgHandler newPlayerTrackEmsgHandler() {
      return new PlayerEmsgHandler.PlayerTrackEmsgHandler(this, this.allocator);
   }

   void onChunkLoadCompleted(Chunk var1) {
      this.chunkLoadedCompletedSinceLastManifestRefreshRequest = true;
   }

   boolean onChunkLoadError(boolean var1) {
      if (!this.manifest.dynamic) {
         return false;
      } else if (this.isWaitingForManifestRefresh) {
         return true;
      } else if (var1) {
         this.maybeNotifyDashManifestRefreshNeeded();
         return true;
      } else {
         return false;
      }
   }

   public void release() {
      this.released = true;
      this.handler.removeCallbacksAndMessages(null);
   }

   public void updateManifest(DashManifest var1) {
      this.isWaitingForManifestRefresh = false;
      this.expiredManifestPublishTimeUs = -9223372036854775807L;
      this.manifest = var1;
      this.removePreviouslyExpiredManifestPublishTimeValues();
   }

   private static final class ManifestExpiryEventInfo {
      public final long eventTimeUs;
      public final long manifestPublishTimeMsInEmsg;

      public ManifestExpiryEventInfo(long var1, long var3) {
         this.eventTimeUs = var1;
         this.manifestPublishTimeMsInEmsg = var3;
      }
   }

   public interface PlayerEmsgCallback {
      void onDashManifestPublishTimeExpired(long var1);

      void onDashManifestRefreshRequested();
   }

   public final class PlayerTrackEmsgHandler implements TrackOutput {
      private final MetadataInputBuffer buffer;
      private final FormatHolder formatHolder;
      private long maxLoadedChunkEndTimeUs;
      private final SampleQueue sampleQueue;
      final PlayerEmsgHandler this$0;

      PlayerTrackEmsgHandler(PlayerEmsgHandler var1, Allocator var2) {
         this.this$0 = var1;
         this.sampleQueue = SampleQueue.createWithoutDrm(var2);
         this.formatHolder = new FormatHolder();
         this.buffer = new MetadataInputBuffer();
         this.maxLoadedChunkEndTimeUs = -9223372036854775807L;
      }

      private MetadataInputBuffer dequeueSample() {
         this.buffer.clear();
         if (this.sampleQueue.read(this.formatHolder, this.buffer, 0, false) == -4) {
            this.buffer.flip();
            return this.buffer;
         } else {
            return null;
         }
      }

      private void onManifestExpiredMessageEncountered(long var1, long var3) {
         PlayerEmsgHandler.ManifestExpiryEventInfo var5 = new PlayerEmsgHandler.ManifestExpiryEventInfo(var1, var3);
         this.this$0.handler.sendMessage(this.this$0.handler.obtainMessage(1, var5));
      }

      private void parseAndDiscardSamples() {
         while (this.sampleQueue.isReady(false)) {
            MetadataInputBuffer var3 = this.dequeueSample();
            if (var3 != null) {
               long var1 = var3.timeUs;
               Metadata var4 = this.this$0.decoder.decode(var3);
               if (var4 != null) {
                  EventMessage var5 = (EventMessage)var4.get(0);
                  if (PlayerEmsgHandler.isPlayerEmsgEvent(var5.schemeIdUri, var5.value)) {
                     this.parsePlayerEmsgEvent(var1, var5);
                  }
               }
            }
         }

         this.sampleQueue.discardToRead();
      }

      private void parsePlayerEmsgEvent(long var1, EventMessage var3) {
         long var4 = PlayerEmsgHandler.getManifestPublishTimeMsInEmsg(var3);
         if (var4 != -9223372036854775807L) {
            this.onManifestExpiredMessageEncountered(var1, var4);
         }
      }

      @Override
      public void format(Format var1) {
         this.sampleQueue.format(var1);
      }

      public boolean maybeRefreshManifestBeforeLoadingNextChunk(long var1) {
         return this.this$0.maybeRefreshManifestBeforeLoadingNextChunk(var1);
      }

      public void onChunkLoadCompleted(Chunk var1) {
         if (this.maxLoadedChunkEndTimeUs == -9223372036854775807L || var1.endTimeUs > this.maxLoadedChunkEndTimeUs) {
            this.maxLoadedChunkEndTimeUs = var1.endTimeUs;
         }

         this.this$0.onChunkLoadCompleted(var1);
      }

      public boolean onChunkLoadError(Chunk var1) {
         long var3 = this.maxLoadedChunkEndTimeUs;
         boolean var2;
         if (var3 != -9223372036854775807L && var3 < var1.startTimeUs) {
            var2 = true;
         } else {
            var2 = false;
         }

         return this.this$0.onChunkLoadError(var2);
      }

      public void release() {
         this.sampleQueue.release();
      }

      @Override
      public int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException {
         return this.sampleQueue.sampleData(var1, var2, var3);
      }

      @Override
      public void sampleData(ParsableByteArray var1, int var2, int var3) {
         this.sampleQueue.sampleData(var1, var2);
      }

      @Override
      public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
         this.sampleQueue.sampleMetadata(var1, var3, var4, var5, var6);
         this.parseAndDiscardSamples();
      }
   }
}

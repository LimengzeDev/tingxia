package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.BaseDataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

final class TransferRtpDataChannel extends BaseDataSource implements RtpDataChannel, RtspMessageChannel.InterleavedBinaryDataListener {
   private static final String DEFAULT_TCP_TRANSPORT_FORMAT = "RTP/AVP/TCP;unicast;interleaved=%d-%d";
   private int channelNumber;
   private final LinkedBlockingQueue<byte[]> packetQueue;
   private final long pollTimeoutMs;
   private byte[] unreadData;

   public TransferRtpDataChannel(long var1) {
      super(true);
      this.pollTimeoutMs = var1;
      this.packetQueue = new LinkedBlockingQueue<>();
      this.unreadData = new byte[0];
      this.channelNumber = -1;
   }

   @Override
   public void close() {
   }

   @Override
   public RtspMessageChannel.InterleavedBinaryDataListener getInterleavedBinaryDataListener() {
      return this;
   }

   @Override
   public int getLocalPort() {
      return this.channelNumber;
   }

   @Override
   public String getTransport() {
      boolean var1;
      if (this.channelNumber != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      return Util.formatInvariant("RTP/AVP/TCP;unicast;interleaved=%d-%d", new Object[]{this.channelNumber, this.channelNumber + 1});
   }

   @Override
   public Uri getUri() {
      return null;
   }

   @Override
   public void onInterleavedBinaryDataReceived(byte[] var1) {
      this.packetQueue.add(var1);
   }

   @Override
   public long open(DataSpec var1) {
      this.channelNumber = var1.uri.getPort();
      return -1L;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) {
      if (var3 == 0) {
         return 0;
      } else {
         int var5 = Math.min(var3, this.unreadData.length);
         System.arraycopy(this.unreadData, 0, var1, var2, var5);
         int var4 = var5 + 0;
         byte[] var6 = this.unreadData;
         this.unreadData = Arrays.copyOfRange(var6, var5, var6.length);
         if (var4 == var3) {
            return var4;
         } else {
            try {
               var6 = this.packetQueue.poll(this.pollTimeoutMs, TimeUnit.MILLISECONDS);
            } catch (InterruptedException var7) {
               Thread.currentThread().interrupt();
               return -1;
            }

            if (var6 == null) {
               return -1;
            } else {
               var3 = Math.min(var3 - var4, var6.length);
               System.arraycopy(var6, 0, var1, var2 + var4, var3);
               if (var3 < var6.length) {
                  this.unreadData = Arrays.copyOfRange(var6, var3, var6.length);
               }

               return var4 + var3;
            }
         }
      }
   }
}

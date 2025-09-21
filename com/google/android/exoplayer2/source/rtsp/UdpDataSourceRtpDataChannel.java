package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import com.google.android.exoplayer2.upstream.UdpDataSource.UdpDataSourceException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;

final class UdpDataSourceRtpDataChannel implements RtpDataChannel {
   private static final String DEFAULT_UDP_TRANSPORT_FORMAT = "RTP/AVP;unicast;client_port=%d-%d";
   private final UdpDataSource dataSource;
   private UdpDataSourceRtpDataChannel rtcpChannel;

   public UdpDataSourceRtpDataChannel(long var1) {
      this.dataSource = new UdpDataSource(2000, Ints.checkedCast(var1));
   }

   @Override
   public void addTransferListener(TransferListener var1) {
      this.dataSource.addTransferListener(var1);
   }

   @Override
   public void close() {
      this.dataSource.close();
      UdpDataSourceRtpDataChannel var1 = this.rtcpChannel;
      if (var1 != null) {
         var1.close();
      }
   }

   @Override
   public RtspMessageChannel.InterleavedBinaryDataListener getInterleavedBinaryDataListener() {
      return null;
   }

   @Override
   public int getLocalPort() {
      int var2 = this.dataSource.getLocalPort();
      int var1 = var2;
      if (var2 == -1) {
         var1 = -1;
      }

      return var1;
   }

   @Override
   public String getTransport() {
      int var1 = this.getLocalPort();
      boolean var2;
      if (var1 != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      return Util.formatInvariant("RTP/AVP;unicast;client_port=%d-%d", new Object[]{var1, var1 + 1});
   }

   @Override
   public Uri getUri() {
      return this.dataSource.getUri();
   }

   @Override
   public long open(DataSpec var1) throws IOException {
      return this.dataSource.open(var1);
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      try {
         return this.dataSource.read(var1, var2, var3);
      } catch (UdpDataSourceException var4) {
         if (var4.reason == 2002) {
            return -1;
         } else {
            throw var4;
         }
      }
   }

   public void setRtcpChannel(UdpDataSourceRtpDataChannel var1) {
      boolean var2;
      if (this != var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.rtcpChannel = var1;
   }
}

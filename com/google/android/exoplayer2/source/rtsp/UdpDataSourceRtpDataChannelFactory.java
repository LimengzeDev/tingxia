package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.upstream.DataSourceUtil;
import java.io.IOException;

final class UdpDataSourceRtpDataChannelFactory implements RtpDataChannel.Factory {
   private final long socketTimeoutMs;

   public UdpDataSourceRtpDataChannelFactory(long var1) {
      this.socketTimeoutMs = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public RtpDataChannel createAndOpenDataChannel(int var1) throws IOException {
      UdpDataSourceRtpDataChannel var4 = new UdpDataSourceRtpDataChannel(this.socketTimeoutMs);
      UdpDataSourceRtpDataChannel var3 = new UdpDataSourceRtpDataChannel(this.socketTimeoutMs);
      boolean var10 = false;

      IOException var10000;
      label49: {
         int var2;
         try {
            var4.open(RtpUtils.getIncomingRtpDataSpec(0));
            var2 = var4.getLocalPort();
         } catch (IOException var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label49;
         }

         if (var2 % 2 == 0) {
            var10 = true;
         }

         if (var10) {
            var2++;
         } else {
            var2--;
         }

         try {
            var3.open(RtpUtils.getIncomingRtpDataSpec(var2));
         } catch (IOException var8) {
            var10000 = var8;
            boolean var12 = false;
            break label49;
         }

         if (var10) {
            try {
               var4.setRtcpChannel(var3);
               return var4;
            } catch (IOException var6) {
               var10000 = var6;
               boolean var13 = false;
            }
         } else {
            try {
               var3.setRtcpChannel(var4);
               return var3;
            } catch (IOException var7) {
               var10000 = var7;
               boolean var14 = false;
            }
         }
      }

      IOException var5 = var10000;
      DataSourceUtil.closeQuietly(var4);
      DataSourceUtil.closeQuietly(var3);
      throw var5;
   }

   @Override
   public RtpDataChannel.Factory createFallbackDataChannelFactory() {
      return new TransferRtpDataChannelFactory(this.socketTimeoutMs);
   }
}

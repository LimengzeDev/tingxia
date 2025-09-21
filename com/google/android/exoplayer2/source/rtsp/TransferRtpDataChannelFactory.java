package com.google.android.exoplayer2.source.rtsp;

final class TransferRtpDataChannelFactory implements RtpDataChannel.Factory {
   private static final int INTERLEAVED_CHANNELS_PER_TRACK = 2;
   private final long timeoutMs;

   public TransferRtpDataChannelFactory(long var1) {
      this.timeoutMs = var1;
   }

   @Override
   public RtpDataChannel createAndOpenDataChannel(int var1) {
      TransferRtpDataChannel var2 = new TransferRtpDataChannel(this.timeoutMs);
      var2.open(RtpUtils.getIncomingRtpDataSpec(var1 * 2));
      return var2;
   }
}

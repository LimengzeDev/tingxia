package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.upstream.DataSource;
import java.io.IOException;

interface RtpDataChannel extends DataSource {
   RtspMessageChannel.InterleavedBinaryDataListener getInterleavedBinaryDataListener();

   int getLocalPort();

   String getTransport();

   public interface Factory {
      RtpDataChannel createAndOpenDataChannel(int var1) throws IOException;

      RtpDataChannel.Factory createFallbackDataChannelFactory();
   }
}

package com.google.android.exoplayer2.source.rtsp.reader;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.source.rtsp.RtpPayloadFormat;
import com.google.android.exoplayer2.util.ParsableByteArray;

public interface RtpPayloadReader {
   void consume(ParsableByteArray var1, long var2, int var4, boolean var5) throws ParserException;

   void createTracks(ExtractorOutput var1, int var2);

   void onReceivingFirstPacket(long var1, int var3);

   void seek(long var1, long var3);

   public interface Factory {
      RtpPayloadReader createPayloadReader(RtpPayloadFormat var1);
   }
}

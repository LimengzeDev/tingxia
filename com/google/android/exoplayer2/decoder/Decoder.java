package com.google.android.exoplayer2.decoder;

public interface Decoder<I, O, E extends DecoderException> {
   I dequeueInputBuffer() throws E;

   O dequeueOutputBuffer() throws E;

   void flush();

   String getName();

   void queueInputBuffer(I var1) throws E;

   void release();
}

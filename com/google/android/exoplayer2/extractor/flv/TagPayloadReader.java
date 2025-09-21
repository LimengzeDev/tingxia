package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;

abstract class TagPayloadReader {
   protected final TrackOutput output;

   protected TagPayloadReader(TrackOutput var1) {
      this.output = var1;
   }

   public final boolean consume(ParsableByteArray var1, long var2) throws ParserException {
      boolean var4;
      if (this.parseHeader(var1) && this.parsePayload(var1, var2)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   protected abstract boolean parseHeader(ParsableByteArray var1) throws ParserException;

   protected abstract boolean parsePayload(ParsableByteArray var1, long var2) throws ParserException;

   public abstract void seek();

   public static final class UnsupportedFormatException extends ParserException {
      public UnsupportedFormatException(String var1) {
         super(var1, null, false, 1);
      }
   }
}

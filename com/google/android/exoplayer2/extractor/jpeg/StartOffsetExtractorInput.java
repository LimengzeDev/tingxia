package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ForwardingExtractorInput;
import com.google.android.exoplayer2.util.Assertions;

final class StartOffsetExtractorInput extends ForwardingExtractorInput {
   private final long startOffset;

   public StartOffsetExtractorInput(ExtractorInput var1, long var2) {
      super(var1);
      boolean var4;
      if (var1.getPosition() >= var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkArgument(var4);
      this.startOffset = var2;
   }

   @Override
   public long getLength() {
      return super.getLength() - this.startOffset;
   }

   @Override
   public long getPeekPosition() {
      return super.getPeekPosition() - this.startOffset;
   }

   @Override
   public long getPosition() {
      return super.getPosition() - this.startOffset;
   }

   @Override
   public <E extends Throwable> void setRetryPosition(long var1, E var3) throws E {
      super.setRetryPosition(var1 + this.startOffset, var3);
   }
}

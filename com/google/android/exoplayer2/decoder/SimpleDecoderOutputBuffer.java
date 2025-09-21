package com.google.android.exoplayer2.decoder;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class SimpleDecoderOutputBuffer extends DecoderOutputBuffer {
   public ByteBuffer data;
   private final DecoderOutputBuffer.Owner<SimpleDecoderOutputBuffer> owner;

   public SimpleDecoderOutputBuffer(DecoderOutputBuffer.Owner<SimpleDecoderOutputBuffer> var1) {
      this.owner = var1;
   }

   @Override
   public void clear() {
      super.clear();
      ByteBuffer var1 = this.data;
      if (var1 != null) {
         ((java.nio.Buffer)var1).clear();
      }
   }

   public ByteBuffer init(long var1, int var3) {
      this.timeUs = var1;
      ByteBuffer var4 = this.data;
      if (var4 == null || var4.capacity() < var3) {
         this.data = ByteBuffer.allocateDirect(var3).order(ByteOrder.nativeOrder());
      }

      ((java.nio.Buffer)this.data).position(0);
      ((java.nio.Buffer)this.data).limit(var3);
      return this.data;
   }

   @Override
   public void release() {
      this.owner.releaseOutputBuffer(this);
   }
}

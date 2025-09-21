package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ByteBuffer;

public abstract class SimpleMetadataDecoder implements MetadataDecoder {
   @Override
   public final Metadata decode(MetadataInputBuffer var1) {
      ByteBuffer var3 = (ByteBuffer)Assertions.checkNotNull(var1.data);
      boolean var2;
      if (var3.position() == 0 && var3.hasArray() && var3.arrayOffset() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      Metadata var4;
      if (var1.isDecodeOnly()) {
         var4 = null;
      } else {
         var4 = this.decode(var1, var3);
      }

      return var4;
   }

   protected abstract Metadata decode(MetadataInputBuffer var1, ByteBuffer var2);
}

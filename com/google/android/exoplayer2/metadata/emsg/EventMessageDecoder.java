package com.google.android.exoplayer2.metadata.emsg;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class EventMessageDecoder extends SimpleMetadataDecoder {
   @Override
   protected Metadata decode(MetadataInputBuffer var1, ByteBuffer var2) {
      return new Metadata(this.decode(new ParsableByteArray(var2.array(), var2.limit())));
   }

   public EventMessage decode(ParsableByteArray var1) {
      return new EventMessage(
         (String)Assertions.checkNotNull(var1.readNullTerminatedString()),
         (String)Assertions.checkNotNull(var1.readNullTerminatedString()),
         var1.readLong(),
         var1.readLong(),
         Arrays.copyOfRange(var1.getData(), var1.getPosition(), var1.limit())
      );
   }
}

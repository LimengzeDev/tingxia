package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;

public class LongLongMapConverter extends LongFlexMapConverter {
   @Override
   protected boolean shouldRestoreAsLong(FlexBuffers.Reference var1) {
      return true;
   }
}

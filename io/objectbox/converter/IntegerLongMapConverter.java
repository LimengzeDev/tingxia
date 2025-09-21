package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;

public class IntegerLongMapConverter extends IntegerFlexMapConverter {
   @Override
   protected boolean shouldRestoreAsLong(FlexBuffers.Reference var1) {
      return true;
   }
}

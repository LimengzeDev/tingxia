package io.objectbox.converter;

import io.objectbox.flatbuffers.FlexBuffers;

public class StringLongMapConverter extends StringFlexMapConverter {
   @Override
   protected boolean shouldRestoreAsLong(FlexBuffers.Reference var1) {
      return true;
   }
}

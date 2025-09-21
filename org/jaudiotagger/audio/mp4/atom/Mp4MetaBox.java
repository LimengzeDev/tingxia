package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;
import org.jaudiotagger.logging.ErrorMessage;

public class Mp4MetaBox extends AbstractMp4Box {
   public static final int FLAGS_LENGTH = 4;

   public Mp4MetaBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public static Mp4MetaBox createiTunesStyleMetaBox(int var0) {
      Mp4BoxHeader var1 = new Mp4BoxHeader(Mp4AtomIdentifier.META.getFieldName());
      var1.setLength(var0 + 12);
      return new Mp4MetaBox(var1, ByteBuffer.allocate(4));
   }

   public void processData() throws CannotReadException {
      byte[] var1 = new byte[4];
      this.dataBuffer.get(var1);
      if (var1[0] != 0) {
         throw new CannotReadException(ErrorMessage.MP4_FILE_META_ATOM_CHILD_DATA_NOT_NULL.getMsg());
      }
   }
}

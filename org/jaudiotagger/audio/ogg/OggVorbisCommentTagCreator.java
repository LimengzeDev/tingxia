package org.jaudiotagger.audio.ogg;

import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.ogg.util.VorbisHeader;
import org.jaudiotagger.audio.ogg.util.VorbisPacketType;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentCreator;

public class OggVorbisCommentTagCreator {
   public static final int FIELD_FRAMING_BIT_LENGTH = 1;
   public static final byte FRAMING_BIT_VALID_VALUE = 1;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
   private VorbisCommentCreator creator = new VorbisCommentCreator();

   public ByteBuffer convert(Tag var1) throws UnsupportedEncodingException {
      ByteBuffer var2 = this.creator.convert(var1);
      ByteBuffer var3 = ByteBuffer.allocate(var2.capacity() + 1 + 6 + 1);
      var3.put((byte)VorbisPacketType.COMMENT_HEADER.getType());
      var3.put(VorbisHeader.CAPTURE_PATTERN_AS_BYTES);
      var3.put(var2);
      var3.put((byte)1);
      ((Buffer)var3).rewind();
      return var3;
   }
}

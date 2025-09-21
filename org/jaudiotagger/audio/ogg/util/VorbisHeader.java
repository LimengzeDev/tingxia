package org.jaudiotagger.audio.ogg.util;

public interface VorbisHeader {
   String CAPTURE_PATTERN = "vorbis";
   byte[] CAPTURE_PATTERN_AS_BYTES = new byte[]{118, 111, 114, 98, 105, 115};
   String CHARSET_UTF_8 = "UTF-8";
   int FIELD_CAPTURE_PATTERN_LENGTH = 6;
   int FIELD_CAPTURE_PATTERN_POS = 1;
   int FIELD_PACKET_TYPE_LENGTH = 1;
   int FIELD_PACKET_TYPE_POS = 0;
}

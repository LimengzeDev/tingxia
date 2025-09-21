package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.logging.Logger;
import java.util.regex.Pattern;

public abstract class AbstractID3v1Tag extends AbstractID3Tag {
   protected static final byte END_OF_FIELD = 0;
   protected static final int FIELD_ALBUM_LENGTH = 30;
   protected static final int FIELD_ALBUM_POS = 63;
   protected static final int FIELD_ARTIST_LENGTH = 30;
   protected static final int FIELD_ARTIST_POS = 33;
   protected static final int FIELD_GENRE_LENGTH = 1;
   protected static final int FIELD_GENRE_POS = 127;
   protected static final int FIELD_TAGID_LENGTH = 3;
   protected static final int FIELD_TAGID_POS = 0;
   protected static final int FIELD_TITLE_LENGTH = 30;
   protected static final int FIELD_TITLE_POS = 3;
   protected static final int FIELD_YEAR_LENGTH = 4;
   protected static final int FIELD_YEAR_POS = 93;
   protected static final int TAG_DATA_LENGTH = 125;
   protected static final byte[] TAG_ID = new byte[]{84, 65, 71};
   protected static final int TAG_LENGTH = 128;
   protected static final String TYPE_ALBUM = "album";
   protected static final String TYPE_ARTIST = "artist";
   protected static final String TYPE_GENRE = "genre";
   protected static final String TYPE_TITLE = "title";
   protected static final String TYPE_YEAR = "year";
   protected static Pattern endofStringPattern = Pattern.compile("\\x00");
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   public AbstractID3v1Tag() {
   }

   public AbstractID3v1Tag(AbstractID3v1Tag var1) {
      super(var1);
   }

   public static boolean seekForV1OrV11Tag(ByteBuffer var0) {
      byte[] var1 = new byte[3];
      var0.get(var1, 0, 3);
      return Arrays.equals(var1, TAG_ID);
   }

   @Override
   public void delete(RandomAccessFile var1) throws IOException {
      logger.config("Deleting ID3v1 from file if exists");
      FileChannel var3 = var1.getChannel();
      if (var1.length() >= 128L) {
         var3.position(var1.length() - 128L);
         ByteBuffer var2 = ByteBuffer.allocate(128);
         var3.read(var2);
         ((Buffer)var2).rewind();
         if (seekForV1OrV11Tag(var2)) {
            try {
               logger.config("Deleted ID3v1 tag");
               var1.setLength(var1.length() - 128L);
            } catch (IOException var4) {
               Logger var5 = logger;
               StringBuilder var6 = new StringBuilder();
               var6.append("Unable to delete existing ID3v1 Tag:");
               var6.append(var4.getMessage());
               var5.severe(var6.toString());
            }
         } else {
            logger.config("Unable to find ID3v1 tag to deleteField");
         }
      } else {
         throw new IOException("File not not appear large enough to contain a tag");
      }
   }

   @Override
   public int getSize() {
      return 128;
   }
}

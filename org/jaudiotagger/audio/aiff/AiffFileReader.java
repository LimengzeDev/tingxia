package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.tag.Tag;

public class AiffFileReader extends AudioFileReader {
   private static final int[] sigByte = new int[]{70, 79, 82, 77};
   private AiffAudioHeader aiffHeader = new AiffAudioHeader();
   private org.jaudiotagger.tag.aiff.AiffTag aiffTag = new org.jaudiotagger.tag.aiff.AiffTag();

   public AiffFileReader() {
   }

   public AiffFileReader(RandomAccessFile var1) {
   }

   private boolean readFileType(RandomAccessFile var1) throws IOException {
      String var2 = AiffUtil.read4Chars(var1);
      if ("AIFF".equals(var2)) {
         this.aiffHeader.setFileType(AiffAudioHeader.FileType.AIFFTYPE);
         return true;
      } else if ("AIFC".equals(var2)) {
         this.aiffHeader.setFileType(AiffAudioHeader.FileType.AIFCTYPE);
         return true;
      } else {
         return false;
      }
   }

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      logger.finest("Reading AIFF file ");
      byte[] var5 = new byte[4];
      var1.read(var5);

      for (int var2 = 0; var2 < 4; var2++) {
         if (var5[var2] != sigByte[var2]) {
            logger.finest("AIFF file has incorrect signature");
            throw new CannotReadException("Not an AIFF file: incorrect signature");
         }
      }

      long var3 = AiffUtil.readUINT32(var1);
      if (!this.readFileType(var1)) {
         throw new CannotReadException("Invalid AIFF file: Incorrect file type info");
      } else {
         var3 -= 4L;

         while (var3 > 0L && this.readChunk(var1, var3)) {
         }

         return this.aiffHeader;
      }
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      logger.info("getTag called");
      return this.aiffTag;
   }

   protected boolean readChunk(RandomAccessFile var1, long var2) throws IOException {
      ChunkHeader var6 = new ChunkHeader();
      if (!var6.readHeader(var1)) {
         return false;
      } else {
         int var4 = (int)var6.getSize();
         String var5 = var6.getID();
         if ("FVER".equals(var5)) {
            var5 = new FormatVersionChunk(var6, var1, this.aiffHeader);
         } else if ("APPL".equals(var5)) {
            var5 = new ApplicationChunk(var6, var1, this.aiffHeader);
         } else if ("COMM".equals(var5)) {
            var5 = new CommonChunk(var6, var1, this.aiffHeader);
         } else if ("COMT".equals(var5)) {
            var5 = new CommentsChunk(var6, var1, this.aiffHeader);
         } else if ("NAME".equals(var5)) {
            var5 = new NameChunk(var6, var1, this.aiffHeader);
         } else if ("AUTH".equals(var5)) {
            var5 = new AuthorChunk(var6, var1, this.aiffHeader);
         } else if ("(c) ".equals(var5)) {
            var5 = new CopyrightChunk(var6, var1, this.aiffHeader);
         } else if ("ANNO".equals(var5)) {
            var5 = new AnnotationChunk(var6, var1, this.aiffHeader);
         } else if ("ID3 ".equals(var5)) {
            var5 = new ID3Chunk(var6, var1, this.aiffTag);
         } else {
            var5 = null;
         }

         if (var5 != null) {
            if (!var5.readChunk()) {
               return false;
            }
         } else {
            var1.skipBytes(var4);
         }

         if ((var4 & 1) != 0) {
            var1.skipBytes(1);
         }

         return true;
      }
   }
}

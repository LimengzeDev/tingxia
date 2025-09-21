package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;
import org.jaudiotagger.tag.id3.ID3v22Tag;
import org.jaudiotagger.tag.id3.ID3v23Tag;
import org.jaudiotagger.tag.id3.ID3v24Tag;

public class ID3Chunk extends Chunk {
   private org.jaudiotagger.tag.aiff.AiffTag aiffTag;

   public ID3Chunk(ChunkHeader var1, RandomAccessFile var2, org.jaudiotagger.tag.aiff.AiffTag var3) {
      super(var2, var1);
      this.aiffTag = var3;
   }

   private boolean isId3v2Tag() throws IOException {
      byte[] var1 = new byte[3];
      this.raf.read(var1);
      return "ID3".equals(new String(var1, "ASCII"));
   }

   public void parse(byte[] var1, org.jaudiotagger.tag.aiff.AiffTag var2) throws IOException, CannotReadException {
   }

   @Override
   public boolean readChunk() throws IOException {
      if (!this.isId3v2Tag()) {
         return false;
      } else {
         int var1 = this.raf.read();
         Object var2;
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  return false;
               }

               var2 = new ID3v24Tag();
               AudioFile.logger.finest("Reading ID3V2.4 tag");
            } else {
               var2 = new ID3v23Tag();
               AudioFile.logger.finest("Reading ID3V2.3 tag");
            }
         } else {
            var2 = new ID3v22Tag();
            AudioFile.logger.finest("Reading ID3V2.2 tag");
         }

         this.aiffTag.setID3Tag((AbstractID3v2Tag)var2);
         this.raf.seek(this.raf.getFilePointer() - 4L);
         byte[] var4 = new byte[(int)this.bytesLeft];
         this.raf.read(var4);
         ByteBuffer var3 = ByteBuffer.allocate((int)this.bytesLeft);
         var3.put(var4);

         try {
            ((AbstractID3v2Tag)var2).read(var3);
            return true;
         } catch (TagException var5) {
            Logger var6 = AudioFile.logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("Exception reading ID3 tag: ");
            var7.append(var5.getClass().getName());
            var7.append(": ");
            var7.append(var5.getMessage());
            var6.info(var7.toString());
            return false;
         }
      }
   }
}

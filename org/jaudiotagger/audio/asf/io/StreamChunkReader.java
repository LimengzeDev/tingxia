package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.AudioStreamChunk;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.StreamChunk;
import org.jaudiotagger.audio.asf.data.VideoStreamChunk;
import org.jaudiotagger.audio.asf.util.Utils;

public class StreamChunkReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_STREAM};

   protected StreamChunkReader() {
   }

   @Override
   public boolean canFail() {
      return true;
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }

   @Override
   public Chunk read(GUID var1, InputStream var2, long var3) throws IOException {
      BigInteger var25 = Utils.readBig64(var2);
      var1 = Utils.readGUID(var2);
      Object var29;
      if (!GUID.GUID_AUDIOSTREAM.equals(var1) && !GUID.GUID_VIDEOSTREAM.equals(var1)) {
         var29 = null;
      } else {
         GUID var26 = Utils.readGUID(var2);
         long var12 = Utils.readUINT64(var2);
         long var14 = Utils.readUINT32(var2);
         long var10 = Utils.readUINT32(var2);
         int var6 = Utils.readUINT16(var2);
         int var5 = var6 & 127;
         boolean var24;
         if ((var6 & 32768) != 0) {
            var24 = true;
         } else {
            var24 = false;
         }

         var2.skip(4L);
         long var31;
         if (GUID.GUID_AUDIOSTREAM.equals(var1)) {
            var29 = new AudioStreamChunk(var25);
            var31 = (long)Utils.readUINT16(var2);
            long var16 = (long)Utils.readUINT16(var2);
            long var20 = Utils.readUINT32(var2);
            long var18 = Utils.readUINT32(var2);
            long var22 = (long)Utils.readUINT16(var2);
            var6 = Utils.readUINT16(var2);
            int var7 = Utils.readUINT16(var2);
            byte[] var27 = new byte[var7];
            var2.read(var27);
            ((AudioStreamChunk)var29).setCompressionFormat(var31);
            ((AudioStreamChunk)var29).setChannelCount(var16);
            ((AudioStreamChunk)var29).setSamplingRate(var20);
            ((AudioStreamChunk)var29).setAverageBytesPerSec(var18);
            ((AudioStreamChunk)var29).setErrorConcealment(var26);
            ((AudioStreamChunk)var29).setBlockAlignment(var22);
            ((AudioStreamChunk)var29).setBitsPerSample(var6);
            ((AudioStreamChunk)var29).setCodecData(var27);
            var31 = (long)(var7 + 18);
         } else {
            var29 = new VideoStreamChunk(var25);
            var31 = Utils.readUINT32(var2);
            long var33 = Utils.readUINT32(var2);
            var2.skip(1L);
            var2.skip(2L);
            var2.skip(16L);
            byte[] var34 = new byte[4];
            var2.read(var34);
            ((VideoStreamChunk)var29).setPictureWidth(var31);
            ((VideoStreamChunk)var29).setPictureHeight(var33);
            ((VideoStreamChunk)var29).setCodecId(var34);
            var31 = 31L;
         }

         ((StreamChunk)var29).setStreamNumber(var5);
         ((StreamChunk)var29).setStreamSpecificDataSize(var10);
         ((StreamChunk)var29).setTypeSpecificDataSize(var14);
         ((StreamChunk)var29).setTimeOffset(var12);
         ((StreamChunk)var29).setContentEncrypted(var24);
         ((StreamChunk)var29).setPosition(var3);
         var2.skip(var25.longValue() - 24L - var31 - 54L);
      }

      return (Chunk)var29;
   }
}

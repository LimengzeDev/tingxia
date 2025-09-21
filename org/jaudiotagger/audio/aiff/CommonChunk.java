package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.generic.Utils;

public class CommonChunk extends Chunk {
   private AiffAudioHeader aiffHeader;

   public CommonChunk(ChunkHeader var1, RandomAccessFile var2, AiffAudioHeader var3) {
      super(var2, var1);
      this.aiffHeader = var3;
   }

   @Override
   public boolean readChunk() throws IOException {
      int var4 = Utils.readUint16(this.raf);
      long var5 = Utils.readUint32(this.raf);
      int var3 = Utils.readUint16(this.raf);
      this.bytesLeft -= 8L;
      double var1 = AiffUtil.read80BitDouble(this.raf);
      this.bytesLeft -= 10L;
      AiffAudioHeader.FileType var7 = this.aiffHeader.getFileType();
      AiffAudioHeader.FileType var9 = AiffAudioHeader.FileType.AIFCTYPE;
      String var8 = null;
      String var11;
      if (var7 == var9) {
         if (this.bytesLeft == 0L) {
            return false;
         }

         var8 = AiffUtil.read4Chars(this.raf);
         if (var8.equals("sowt")) {
            this.aiffHeader.setEndian(AiffAudioHeader.Endian.LITTLE_ENDIAN);
         }

         this.bytesLeft -= 4L;
         var11 = AiffUtil.readPascalString(this.raf);
         this.bytesLeft = this.bytesLeft - (long)(var11.length() + 1);
      } else {
         var11 = null;
      }

      this.aiffHeader.setBitsPerSample(var3);
      this.aiffHeader.setSamplingRate((int)var1);
      this.aiffHeader.setChannelNumber(var4);
      AiffAudioHeader var12 = this.aiffHeader;
      var1 = (double)var5 / var1;
      var12.setLength((int)var1);
      this.aiffHeader.setPreciseLength((float)var1);
      this.aiffHeader.setLossless(true);
      if (var8 != null) {
         if (!var8.equals("NONE")) {
            if (var8.equals("raw ")) {
               var11 = "PCM 8-bit offset-binary";
            } else if (var8.equals("twos")) {
               var11 = "PCM 16-bit twos-complement big-endian";
            } else if (var8.equals("sowt")) {
               var11 = "PCM 16-bit twos-complement little-endian";
            } else {
               label65: {
                  if (!var8.equals("fl32")) {
                     if (var8.equals("fl64")) {
                        var11 = "PCM 64-bit floating point";
                        break label65;
                     }

                     if (var8.equals("in24")) {
                        var11 = "PCM 24-bit integer";
                        break label65;
                     }

                     if (!var8.equals("in32")) {
                        this.aiffHeader.setLossless(false);
                        break label65;
                     }
                  }

                  var11 = "PCM 32-bit integer";
               }
            }
         }

         this.aiffHeader.setAudioEncoding(var11);
         if (var11 != null) {
            var11.length();
         }
      }

      return true;
   }
}

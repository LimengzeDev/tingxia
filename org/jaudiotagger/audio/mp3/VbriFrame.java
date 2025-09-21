package org.jaudiotagger.audio.mp3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

public class VbriFrame {
   private static final int BYTE_1 = 0;
   private static final int BYTE_2 = 1;
   private static final int BYTE_3 = 2;
   private static final int BYTE_4 = 3;
   public static final int MAX_BUFFER_SIZE_NEEDED_TO_READ_VBRI = 156;
   private static final int VBRI_AUDIOSIZE_BUFFER_SIZE = 4;
   private static final int VBRI_DELAY_BUFFER_SIZE = 2;
   private static final int VBRI_FRAMECOUNT_BUFFER_SIZE = 4;
   private static final int VBRI_HEADER_BUFFER_SIZE = 120;
   private static final int VBRI_IDENTIFIER_BUFFER_SIZE = 4;
   private static final int VBRI_OFFSET = 36;
   private static final int VBRI_QUALITY_BUFFER_SIZE = 2;
   private static final int VBRI_TOC_ENTRY_BUFFER_SIZE = 2;
   private static final byte[] VBRI_VBR_ID = new byte[]{86, 66, 82, 73};
   private int audioSize;
   private int frameCount;
   private ByteBuffer header;
   private LameFrame lameFrame;
   private boolean vbr = false;

   private VbriFrame(ByteBuffer var1) {
      this.frameCount = -1;
      this.audioSize = -1;
      this.header = var1;
      ((Buffer)var1).rewind();
      ((Buffer)var1).position(10);
      this.setAudioSize();
      this.setFrameCount();
   }

   public static ByteBuffer isVbriFrame(ByteBuffer var0, MPEGFrameHeader var1) {
      int var2 = var0.position();
      Logger var3 = MP3File.logger;
      StringBuilder var5 = new StringBuilder();
      var5.append("Checking VBRI Frame at");
      var5.append(var2);
      var3.finest(var5.toString());
      ((Buffer)var0).position(var2 + 36);
      ByteBuffer var6 = var0.slice();
      ((Buffer)var0).position(var2);
      byte[] var4 = new byte[4];
      var6.get(var4);
      if (!Arrays.equals(var4, VBRI_VBR_ID)) {
         return null;
      } else {
         MP3File.logger.finest("Found VBRI Frame");
         return var6;
      }
   }

   public static VbriFrame parseVBRIFrame(ByteBuffer var0) throws InvalidAudioFrameException {
      return new VbriFrame(var0);
   }

   private void setAudioSize() {
      byte[] var4 = new byte[4];
      this.header.get(var4);
      byte var3 = var4[0];
      byte var2 = var4[1];
      byte var1 = var4[2];
      this.audioSize = var4[3] & 255 | var3 << 24 & 0xFF000000 | var2 << 16 & 0xFF0000 | var1 << 8 & 0xFF00;
   }

   private void setFrameCount() {
      byte[] var4 = new byte[4];
      this.header.get(var4);
      byte var1 = var4[0];
      byte var2 = var4[1];
      byte var3 = var4[2];
      this.frameCount = var4[3] & 255 | var1 << 24 & 0xFF000000 | var2 << 16 & 0xFF0000 | var3 << 8 & 0xFF00;
   }

   public final int getAudioSize() {
      return this.audioSize;
   }

   public String getEncoder() {
      return "Fraunhofer";
   }

   public final int getFrameCount() {
      return this.frameCount;
   }

   public final boolean isVbr() {
      return true;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("VBRIheader vbr:");
      var1.append(this.vbr);
      var1.append(" frameCount:");
      var1.append(this.frameCount);
      var1.append(" audioFileSize:");
      var1.append(this.audioSize);
      var1.append(" encoder:");
      var1.append(this.getEncoder());
      return var1.toString();
   }
}

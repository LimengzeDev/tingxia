package org.jaudiotagger.audio.mp3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

public class XingFrame {
   private static final int BYTE_1 = 0;
   private static final int BYTE_2 = 1;
   private static final int BYTE_3 = 2;
   private static final int BYTE_4 = 3;
   public static final int MAX_BUFFER_SIZE_NEEDED_TO_READ_XING = 192;
   private static final int MPEG_VERSION_1_MODE_MONO_OFFSET = 21;
   private static final int MPEG_VERSION_1_MODE_STEREO_OFFSET = 36;
   private static final int MPEG_VERSION_2_MODE_MONO_OFFSET = 13;
   private static final int MPEG_VERSION_2_MODE_STEREO_OFFSET = 21;
   private static final int XING_AUDIOSIZE_BUFFER_SIZE = 4;
   private static final byte[] XING_CBR_ID = new byte[]{73, 110, 102, 111};
   private static final int XING_FLAG_BUFFER_SIZE = 4;
   private static final int XING_FRAMECOUNT_BUFFER_SIZE = 4;
   private static final int XING_HEADER_BUFFER_SIZE = 120;
   private static final int XING_IDENTIFIER_BUFFER_SIZE = 4;
   private static final byte[] XING_VBR_ID = new byte[]{88, 105, 110, 103};
   private int audioSize;
   private int frameCount;
   private ByteBuffer header;
   private boolean isAudioSizeEnabled;
   private boolean isFrameCountEnabled;
   private LameFrame lameFrame;
   private boolean vbr = false;

   private XingFrame(ByteBuffer var1) {
      this.isFrameCountEnabled = false;
      this.frameCount = -1;
      this.isAudioSizeEnabled = false;
      this.audioSize = -1;
      this.header = var1;
      ((Buffer)var1).rewind();
      this.setVbr();
      byte[] var2 = new byte[4];
      var1.get(var2);
      if ((var2[3] & 1) != 0) {
         this.setFrameCount();
      }

      if ((var2[3] & 2) != 0) {
         this.setAudioSize();
      }

      if (var1.limit() >= 156) {
         ((Buffer)var1).position(120);
         this.lameFrame = LameFrame.parseLameFrame(var1);
      }
   }

   public static ByteBuffer isXingFrame(ByteBuffer var0, MPEGFrameHeader var1) {
      int var2 = var0.position();
      if (var1.getVersion() == 3) {
         if (var1.getChannelMode() == 3) {
            ((Buffer)var0).position(var2 + 21);
         } else {
            ((Buffer)var0).position(var2 + 36);
         }
      } else if (var1.getChannelMode() == 3) {
         ((Buffer)var0).position(var2 + 13);
      } else {
         ((Buffer)var0).position(var2 + 21);
      }

      ByteBuffer var4 = var0.slice();
      ((Buffer)var0).position(var2);
      byte[] var3 = new byte[4];
      var4.get(var3);
      if (!Arrays.equals(var3, XING_VBR_ID) && !Arrays.equals(var3, XING_CBR_ID)) {
         return null;
      } else {
         MP3File.logger.finest("Found Xing Frame");
         return var4;
      }
   }

   public static XingFrame parseXingFrame(ByteBuffer var0) throws InvalidAudioFrameException {
      return new XingFrame(var0);
   }

   private void setAudioSize() {
      byte[] var4 = new byte[4];
      this.header.get(var4);
      this.isAudioSizeEnabled = true;
      byte var2 = var4[0];
      byte var1 = var4[1];
      byte var3 = var4[2];
      this.audioSize = var4[3] & 255 | var1 << 16 & 0xFF0000 | var2 << 24 & 0xFF000000 | var3 << 8 & 0xFF00;
   }

   private void setFrameCount() {
      byte[] var4 = new byte[4];
      this.header.get(var4);
      this.isFrameCountEnabled = true;
      byte var1 = var4[0];
      byte var3 = var4[1];
      byte var2 = var4[2];
      this.frameCount = var4[3] & 255 | var3 << 16 & 0xFF0000 | var1 << 24 & 0xFF000000 | var2 << 8 & 0xFF00;
   }

   private void setVbr() {
      byte[] var1 = new byte[4];
      this.header.get(var1);
      if (Arrays.equals(var1, XING_VBR_ID)) {
         MP3File.logger.finest("Is Vbr");
         this.vbr = true;
      }
   }

   public final int getAudioSize() {
      return this.audioSize;
   }

   public final int getFrameCount() {
      return this.frameCount;
   }

   public LameFrame getLameFrame() {
      return this.lameFrame;
   }

   public final boolean isAudioSizeEnabled() {
      return this.isAudioSizeEnabled;
   }

   public final boolean isFrameCountEnabled() {
      return this.isFrameCountEnabled;
   }

   public final boolean isVbr() {
      return this.vbr;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("xingheader vbr:");
      var1.append(this.vbr);
      var1.append(" frameCountEnabled:");
      var1.append(this.isFrameCountEnabled);
      var1.append(" frameCount:");
      var1.append(this.frameCount);
      var1.append(" audioSizeEnabled:");
      var1.append(this.isAudioSizeEnabled);
      var1.append(" audioFileSize:");
      var1.append(this.audioSize);
      return var1.toString();
   }
}

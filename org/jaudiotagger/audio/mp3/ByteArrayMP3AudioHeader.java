package org.jaudiotagger.audio.mp3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;

public class ByteArrayMP3AudioHeader extends MP3AudioHeader {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public ByteArrayMP3AudioHeader(byte[] var1) {
      ByteBuffer var8 = ByteBuffer.wrap(var1);
      long var2 = 0L;
      boolean var7 = false;

      while (true) {
         boolean var6;
         var6 = var7;
         label36:
         if (MPEGFrameHeader.isMPEGFrame(var8)) {
            try {
               this.mp3FrameHeader = MPEGFrameHeader.parseMPEGHeader(var8);
            } catch (InvalidAudioFrameException var11) {
               var6 = var7;
               break label36;
            }

            label46: {
               label57: {
                  ByteBuffer var9;
                  try {
                     var9 = XingFrame.isXingFrame(var8, this.mp3FrameHeader);
                  } catch (InvalidAudioFrameException var13) {
                     boolean var10001 = false;
                     break label57;
                  }

                  if (var9 != null) {
                     try {
                        this.mp3XingFrame = XingFrame.parseXingFrame(var9);
                     } catch (InvalidAudioFrameException var10) {
                     }
                     break;
                  }

                  try {
                     var7 = this.isNextFrameValid(var8);
                     break label46;
                  } catch (InvalidAudioFrameException var12) {
                     boolean var15 = false;
                  }
               }

               var6 = true;
               break label36;
            }

            var6 = var7;
            if (var7) {
               break;
            }
         }

         ((Buffer)var8).position(var8.position() + 1);
         long var4 = var2 + 1L;
         var2 = var4;
         var7 = var6;
         if (var6) {
            var2 = var4;
            break;
         }
      }

      this.setFileSize((long)var1.length);
      this.setMp3StartByte(var2);
      this.setTimePerFrame();
      this.setNumberOfFrames();
      this.setTrackLength();
      this.setBitRate();
      this.setEncoder();
   }

   private boolean isNextFrameValid(ByteBuffer var1) {
      int var2;
      boolean var3;
      var2 = var1.position();
      ((Buffer)var1).position(var1.position() + this.mp3FrameHeader.getFrameLength());
      boolean var5 = MPEGFrameHeader.isMPEGFrame(var1);
      boolean var4 = false;
      var3 = var4;
      label14:
      if (var5) {
         try {
            MPEGFrameHeader.parseMPEGHeader(var1);
            MP3AudioHeader.logger.finer("Check next frame confirms is an audio header ");
         } catch (InvalidAudioFrameException var7) {
            MP3AudioHeader.logger.finer("Check next frame has identified this is not an audio header");
            var3 = var4;
            break label14;
         }

         var3 = true;
      }

      ((Buffer)var1).position(var2);
      return var3;
   }
}

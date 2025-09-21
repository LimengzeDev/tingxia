package org.jaudiotagger.audio.mp4.atom;

import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

public class Mp4StcoBox extends AbstractMp4Box {
   public static final int NO_OF_OFFSETS_LENGTH = 4;
   public static final int NO_OF_OFFSETS_POS = 4;
   public static final int OFFSET_LENGTH = 4;
   public static final int OTHER_FLAG_LENGTH = 3;
   public static final int OTHER_FLAG_POS = 1;
   public static final int VERSION_FLAG_LENGTH = 1;
   public static final int VERSION_FLAG_POS = 0;
   private int firstOffSet;
   private int noOfOffSets;

   public Mp4StcoBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.noOfOffSets = 0;
      this.header = var1;
      this.dataBuffer = var2.slice();
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 1 + 3);
      this.noOfOffSets = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);
      this.firstOffSet = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
   }

   public Mp4StcoBox(Mp4BoxHeader var1, ByteBuffer var2, int var3) {
      int var4 = 0;
      this.noOfOffSets = 0;
      this.header = var1;
      this.dataBuffer = var2.slice();
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 1 + 3);
      this.noOfOffSets = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);

      while (var4 < this.noOfOffSets) {
         int var5 = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
         this.dataBuffer.put(Utils.getSizeBEInt32(var5 + var3));
         var4++;
      }
   }

   public static void debugShowStcoInfo(RandomAccessFile var0) throws IOException, CannotReadException {
      Mp4BoxHeader var1 = Mp4BoxHeader.seekWithinLevel(var0, Mp4AtomIdentifier.MOOV.getFieldName());
      if (var1 != null) {
         ByteBuffer var2 = ByteBuffer.allocate(var1.getLength() - 8);
         var0.getChannel().read(var2);
         ((Buffer)var2).rewind();
         var1 = Mp4BoxHeader.seekWithinLevel(var2, Mp4AtomIdentifier.MVHD.getFieldName());
         if (var1 != null) {
            ByteBuffer var3 = var2.slice();
            new Mp4MvhdBox(var1, var3);
            ((Buffer)var3).position(var3.position() + var1.getDataLength());
            var1 = Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.TRAK.getFieldName());
            var3.position();
            var1.getDataLength();
            if (var1 != null) {
               if (Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MDIA.getFieldName()) != null) {
                  var1 = Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MDHD.getFieldName());
                  if (var1 != null) {
                     ((Buffer)var3).position(var3.position() + var1.getDataLength());
                     if (Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MINF.getFieldName()) != null) {
                        var1 = Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.SMHD.getFieldName());
                        if (var1 != null) {
                           ((Buffer)var3).position(var3.position() + var1.getDataLength());
                           if (Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.STBL.getFieldName()) != null) {
                              var1 = Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.STCO.getFieldName());
                              if (var1 != null) {
                                 new Mp4StcoBox(var1, var3).printAlloffsets();
                              } else {
                                 throw new CannotReadException("This file does not appear to be an audio file");
                              }
                           } else {
                              throw new CannotReadException("This file does not appear to be an audio file");
                           }
                        } else {
                           throw new CannotReadException("This file does not appear to be an audio file");
                        }
                     } else {
                        throw new CannotReadException("This file does not appear to be an audio file");
                     }
                  } else {
                     throw new CannotReadException("This file does not appear to be an audio file");
                  }
               } else {
                  throw new CannotReadException("This file does not appear to be an audio file");
               }
            } else {
               throw new CannotReadException("This file does not appear to be an audio file");
            }
         } else {
            throw new CannotReadException("This file does not appear to be an audio file");
         }
      } else {
         throw new CannotReadException("This file does not appear to be an audio file");
      }
   }

   public void adjustOffsets(int var1) {
      ((Buffer)this.dataBuffer).rewind();
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 1 + 3 + 4);

      for (int var2 = 0; var2 < this.noOfOffSets; var2++) {
         int var3 = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
         this.dataBuffer.put(Utils.getSizeBEInt32(var3 + var1));
      }
   }

   public int getFirstOffSet() {
      return this.firstOffSet;
   }

   public int getNoOfOffSets() {
      return this.noOfOffSets;
   }

   public void printAlloffsets() {
      System.out.println("Print Offsets:start");
      ((Buffer)this.dataBuffer).rewind();
      ((Buffer)this.dataBuffer).position(8);

      for (int var1 = 0; var1 < this.noOfOffSets - 1; var1++) {
         int var2 = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
         PrintStream var4 = System.out;
         StringBuilder var3 = new StringBuilder();
         var3.append("offset into audio data is:");
         var3.append(var2);
         var4.println(var3.toString());
         ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);
      }

      int var5 = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
      PrintStream var7 = System.out;
      StringBuilder var6 = new StringBuilder();
      var6.append("offset into audio data is:");
      var6.append(var5);
      var7.println(var6.toString());
      System.out.println("Print Offsets:end");
   }

   public void printTotalOffset() {
      ((Buffer)this.dataBuffer).rewind();
      ((Buffer)this.dataBuffer).position(8);
      int var2 = 0;

      int var1;
      for (var1 = 0; var2 < this.noOfOffSets - 1; var2++) {
         var1 += Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
         ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 4);
      }

      var2 = Utils.getIntBE(this.dataBuffer, this.dataBuffer.position(), this.dataBuffer.position() + 4 - 1);
      PrintStream var4 = System.out;
      StringBuilder var3 = new StringBuilder();
      var3.append("Print Offset Total:");
      var3.append(var1 + var2);
      var4.println(var3.toString());
   }
}

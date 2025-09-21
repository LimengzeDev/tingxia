package org.jaudiotagger.audio.mp4;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotReadVideoException;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4AlacBox;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;
import org.jaudiotagger.audio.mp4.atom.Mp4DrmsBox;
import org.jaudiotagger.audio.mp4.atom.Mp4EsdsBox;
import org.jaudiotagger.audio.mp4.atom.Mp4FtypBox;
import org.jaudiotagger.audio.mp4.atom.Mp4MdhdBox;
import org.jaudiotagger.audio.mp4.atom.Mp4Mp4aBox;
import org.jaudiotagger.audio.mp4.atom.Mp4MvhdBox;
import org.jaudiotagger.audio.mp4.atom.Mp4StsdBox;
import org.jaudiotagger.logging.ErrorMessage;

public class Mp4InfoReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.mp4.atom");

   private boolean isTrackAtomVideo(Mp4FtypBox var1, Mp4BoxHeader var2, ByteBuffer var3) throws IOException {
      if (Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MDIA.getFieldName()) == null) {
         return false;
      } else {
         Mp4BoxHeader var4 = Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MDHD.getFieldName());
         if (var4 == null) {
            return false;
         } else {
            ((Buffer)var3).position(var3.position() + var4.getDataLength());
            return Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.MINF.getFieldName()) == null
               ? false
               : Mp4BoxHeader.seekWithinLevel(var3, Mp4AtomIdentifier.VMHD.getFieldName()) != null;
         }
      }
   }

   public GenericAudioHeader read(RandomAccessFile var1) throws CannotReadException, IOException {
      Mp4AudioHeader var5 = new Mp4AudioHeader();
      Mp4BoxHeader var6 = Mp4BoxHeader.seekWithinLevel(var1, Mp4AtomIdentifier.FTYP.getFieldName());
      if (var6 == null) {
         throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_CONTAINER.getMsg());
      } else {
         ByteBuffer var7 = ByteBuffer.allocate(var6.getLength() - 8);
         var1.getChannel().read(var7);
         ((Buffer)var7).rewind();
         Mp4FtypBox var11 = new Mp4FtypBox(var6, var7);
         var11.processData();
         var5.setBrand(var11.getMajorBrand());
         Mp4BoxHeader var12 = Mp4BoxHeader.seekWithinLevel(var1, Mp4AtomIdentifier.MOOV.getFieldName());
         if (var12 == null) {
            throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
         } else {
            var7 = ByteBuffer.allocate(var12.getLength() - 8);
            var1.getChannel().read(var7);
            ((Buffer)var7).rewind();
            Mp4BoxHeader var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.MVHD.getFieldName());
            if (var8 == null) {
               throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
            } else {
               var7 = var7.slice();
               var5.setLength(new Mp4MvhdBox(var8, var7).getLength());
               ((Buffer)var7).position(var7.position() + var8.getDataLength());
               var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.TRAK.getFieldName());
               int var3 = var7.position();
               int var2 = var8.getDataLength();
               if (var8 == null) {
                  throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
               } else if (Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.MDIA.getFieldName()) == null) {
                  throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
               } else {
                  var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.MDHD.getFieldName());
                  if (var8 == null) {
                     throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
                  } else {
                     var5.setSamplingRate(new Mp4MdhdBox(var8, var7.slice()).getSampleRate());
                     ((Buffer)var7).position(var7.position() + var8.getDataLength());
                     if (Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.MINF.getFieldName()) == null) {
                        throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
                     } else {
                        int var4 = var7.position();
                        var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.SMHD.getFieldName());
                        if (var8 == null) {
                           ((Buffer)var7).position(var4);
                           if (Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.VMHD.getFieldName()) != null) {
                              throw new CannotReadVideoException(ErrorMessage.MP4_FILE_IS_VIDEO.getMsg());
                           } else {
                              throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
                           }
                        } else {
                           ((Buffer)var7).position(var7.position() + var8.getDataLength());
                           if (Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.STBL.getFieldName()) == null) {
                              throw new CannotReadException(ErrorMessage.MP4_FILE_NOT_AUDIO.getMsg());
                           } else {
                              var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.STSD.getFieldName());
                              if (var8 != null) {
                                 new Mp4StsdBox(var8, var7).processData();
                                 var4 = var7.position();
                                 Mp4BoxHeader var9 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.MP4A.getFieldName());
                                 if (var9 != null) {
                                    ByteBuffer var19 = var7.slice();
                                    new Mp4Mp4aBox(var9, var19).processData();
                                    var9 = Mp4BoxHeader.seekWithinLevel(var19, Mp4AtomIdentifier.ESDS.getFieldName());
                                    if (var9 != null) {
                                       Mp4EsdsBox var20 = new Mp4EsdsBox(var9, var19.slice());
                                       var5.setBitrate(var20.getAvgBitrate() / 1000);
                                       var5.setChannelNumber(var20.getNumberOfChannels());
                                       var5.setKind(var20.getKind());
                                       var5.setProfile(var20.getAudioProfile());
                                       var5.setEncodingType(EncoderType.AAC.getDescription());
                                    }
                                 } else {
                                    ((Buffer)var7).position(var4);
                                    var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.DRMS.getFieldName());
                                    if (var8 != null) {
                                       new Mp4DrmsBox(var8, var7).processData();
                                       var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.ESDS.getFieldName());
                                       if (var8 != null) {
                                          Mp4EsdsBox var23 = new Mp4EsdsBox(var8, var7.slice());
                                          var5.setBitrate(var23.getAvgBitrate() / 1000);
                                          var5.setChannelNumber(var23.getNumberOfChannels());
                                          var5.setKind(var23.getKind());
                                          var5.setProfile(var23.getAudioProfile());
                                          var5.setEncodingType(EncoderType.DRM_AAC.getDescription());
                                       }
                                    } else {
                                       ((Buffer)var7).position(var4);
                                       var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.ALAC.getFieldName());
                                       if (var8 != null) {
                                          new Mp4AlacBox(var8, var7).processData();
                                          var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.ALAC.getFieldName());
                                          if (var8 != null) {
                                             Mp4AlacBox var26 = new Mp4AlacBox(var8, var7);
                                             var26.processData();
                                             var5.setEncodingType(EncoderType.APPLE_LOSSLESS.getDescription());
                                             var5.setChannelNumber(var26.getChannels());
                                             var5.setBitrate(var26.getBitRate() / 1000);
                                             var5.setBitsPerSample(var26.getSampleSize());
                                          }
                                       }
                                    }
                                 }
                              }

                              if (var5.getChannelNumber() == -1) {
                                 var5.setChannelNumber(2);
                              }

                              if (var5.getBitRateAsNumber() == -1L) {
                                 var5.setBitrate(128);
                              }

                              if (var5.getBitsPerSample() == -1) {
                                 var5.setBitsPerSample(16);
                              }

                              if (var5.getEncodingType().equals("")) {
                                 var5.setEncodingType(EncoderType.AAC.getDescription());
                              }

                              logger.config(var5.toString());
                              ((Buffer)var7).position(var3 + var2);

                              while (var7.hasRemaining()) {
                                 var8 = Mp4BoxHeader.seekWithinLevel(var7, Mp4AtomIdentifier.TRAK.getFieldName());
                                 if (var8 == null) {
                                    break;
                                 }

                                 if (this.isTrackAtomVideo(var11, var8, var7)) {
                                    throw new CannotReadVideoException(ErrorMessage.MP4_FILE_IS_VIDEO.getMsg());
                                 }
                              }

                              new Mp4AtomTree(var1, false);
                              return var5;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}

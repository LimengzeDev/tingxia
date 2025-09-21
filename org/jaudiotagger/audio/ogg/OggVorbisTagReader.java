package org.jaudiotagger.audio.ogg;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;
import org.jaudiotagger.audio.ogg.util.VorbisPacketType;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentReader;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

public class OggVorbisTagReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
   private VorbisCommentReader vorbisCommentReader = new VorbisCommentReader();

   private byte[] convertToVorbisCommentPacket(OggPageHeader var1, RandomAccessFile var2) throws IOException, CannotReadException {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      byte[] var4 = new byte[var1.getPacketList().get(0).getLength() - 7];
      var2.read(var4);
      var3.write(var4);
      if (var1.getPacketList().size() > 1) {
         logger.config("Comments finish on 2nd Page because there is another packet on this page");
         return var3.toByteArray();
      } else if (!var1.isLastPacketIncomplete()) {
         logger.config("Comments finish on 2nd Page because this packet is complete");
         return var3.toByteArray();
      } else {
         do {
            logger.config("Reading next page");
            var1 = OggPageHeader.read(var2);
            var4 = new byte[var1.getPacketList().get(0).getLength()];
            var2.read(var4);
            var3.write(var4);
            if (var1.getPacketList().size() > 1) {
               logger.config("Comments finish on Page because there is another packet on this page");
               return var3.toByteArray();
            }
         } while (var1.isLastPacketIncomplete());

         logger.config("Comments finish on Page because this packet is complete");
         return var3.toByteArray();
      }
   }

   public byte[] convertToVorbisSetupHeaderPacket(long var1, RandomAccessFile var3) throws IOException, CannotReadException {
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      var3.seek(var1);
      OggPageHeader var5 = OggPageHeader.read(var3);
      if (var5.getPacketList().size() > 1) {
         var3.skipBytes(var5.getPacketList().get(0).getLength());
      }

      byte[] var6 = new byte[7];
      var3.read(var6);
      if (this.isVorbisSetupHeader(var6)) {
         var3.seek(var3.getFilePointer() - 7L);
         if (var5.getPacketList().size() > 1) {
            var6 = new byte[var5.getPacketList().get(1).getLength()];
            var3.read(var6);
            var4.write(var6);
         } else {
            var6 = new byte[var5.getPacketList().get(0).getLength()];
            var3.read(var6);
            var4.write(var6);
         }

         if (var5.isLastPacketIncomplete() && var5.getPacketList().size() <= 2) {
            do {
               logger.config("Reading another page");
               var10 = OggPageHeader.read(var3);
               byte[] var7 = new byte[var10.getPacketList().get(0).getLength()];
               var3.read(var7);
               var4.write(var7);
               if (var10.getPacketList().size() > 1) {
                  logger.config("Setupheader finishes on this page");
                  return var4.toByteArray();
               }
            } while (var10.isLastPacketIncomplete());

            logger.config("Setupheader finish on Page because this packet is complete");
            return var4.toByteArray();
         } else {
            logger.config("Setupheader finishes on this page");
            return var4.toByteArray();
         }
      } else {
         throw new CannotReadException("Unable to find setup header(2), unable to write ogg file");
      }
   }

   public byte[] convertToVorbisSetupHeaderPacketAndAdditionalPackets(long var1, RandomAccessFile var3) throws IOException, CannotReadException {
      ByteArrayOutputStream var6 = new ByteArrayOutputStream();
      var3.seek(var1);
      OggPageHeader var7 = OggPageHeader.read(var3);
      if (var7.getPacketList().size() > 1) {
         var3.skipBytes(var7.getPacketList().get(0).getLength());
      }

      byte[] var8 = new byte[7];
      var3.read(var8);
      if (this.isVorbisSetupHeader(var8)) {
         var3.seek(var3.getFilePointer() - 7L);
         if (var7.getPacketList().size() > 1) {
            var8 = new byte[var7.getPacketList().get(1).getLength()];
            var3.read(var8);
            var6.write(var8);
         } else {
            var8 = new byte[var7.getPacketList().get(0).getLength()];
            var3.read(var8);
            var6.write(var8);
         }

         boolean var5 = var7.isLastPacketIncomplete();
         int var4 = 2;
         if (var5 && var7.getPacketList().size() <= 2) {
            do {
               logger.config("Reading another page");
               var13 = OggPageHeader.read(var3);
               byte[] var9 = new byte[var13.getPacketList().get(0).getLength()];
               var3.read(var9);
               var6.write(var9);
               if (var13.getPacketList().size() > 1) {
                  logger.config("Setupheader finishes on this page");
                  return var6.toByteArray();
               }
            } while (var13.isLastPacketIncomplete());

            logger.config("Setupheader finish on Page because this packet is complete");
            return var6.toByteArray();
         } else {
            logger.config("Setupheader finishes on this page");
            if (var7.getPacketList().size() > 2) {
               while (var4 < var7.getPacketList().size()) {
                  var8 = new byte[var7.getPacketList().get(var4).getLength()];
                  var3.read(var8);
                  var6.write(var8);
                  var4++;
               }
            }

            return var6.toByteArray();
         }
      } else {
         throw new CannotReadException("Unable to find setup header(2), unable to write ogg file");
      }
   }

   public boolean isVorbisCommentHeader(byte[] var1) {
      boolean var2 = true;
      String var3 = Utils.getString(var1, 1, 6, "ISO-8859-1");
      if (var1[0] != VorbisPacketType.COMMENT_HEADER.getType() || !var3.equals("vorbis")) {
         var2 = false;
      }

      return var2;
   }

   public boolean isVorbisSetupHeader(byte[] var1) {
      boolean var2 = true;
      String var3 = Utils.getString(var1, 1, 6, "ISO-8859-1");
      if (var1[0] != VorbisPacketType.SETUP_HEADER.getType() || !var3.equals("vorbis")) {
         var2 = false;
      }

      return var2;
   }

   public Tag read(RandomAccessFile var1) throws CannotReadException, IOException {
      logger.config("Starting to read ogg vorbis tag from file:");
      byte[] var2 = this.readRawPacketData(var1);
      VorbisCommentTag var3 = this.vorbisCommentReader.read(var2, true);
      logger.fine("CompletedReadCommentTag");
      return var3;
   }

   public OggVorbisTagReader.OggVorbisHeaderSizes readOggVorbisHeaderSizes(RandomAccessFile var1) throws CannotReadException, IOException {
      logger.fine("Started to read comment and setup header sizes:");
      long var7 = var1.getFilePointer();
      StringBuilder var13 = new ArrayList();
      OggPageHeader var14 = OggPageHeader.read(var1);
      var1.seek(var1.getFilePointer() + (long)var14.getPageLength());
      var14 = OggPageHeader.read(var1);
      long var9 = var1.getFilePointer() - (long)(var14.getSegmentTable().length + 27);
      byte[] var15 = new byte[7];
      var1.read(var15);
      if (!this.isVorbisCommentHeader(var15)) {
         throw new CannotReadException("Cannot find comment block (no vorbiscomment header)");
      } else {
         var1.seek(var1.getFilePointer() - 7L);
         Logger var31 = logger;
         StringBuilder var16 = new StringBuilder();
         var16.append("Found start of comment header at:");
         var16.append(var1.getFilePointer());
         var31.config(var16.toString());
         int var2 = 0;

         while (true) {
            List var32 = var14.getPacketList();
            int var4 = var2 + ((OggPageHeader.PacketStartAndLength)var32.get(0)).getLength();
            var1.skipBytes(((OggPageHeader.PacketStartAndLength)var32.get(0)).getLength());
            if (var32.size() > 1 || !var14.isLastPacketIncomplete()) {
               Logger var33 = logger;
               var16 = new StringBuilder();
               var16.append("Found end of comment:size:");
               var16.append(var4);
               var16.append("finishes at file position:");
               var16.append(var1.getFilePointer());
               var33.config(var16.toString());
               long var21;
               if (var14.getPacketList().size() == 1) {
                  OggPageHeader var34 = OggPageHeader.read(var1);
                  List var24 = var34.getPacketList();
                  OggPageHeader.PacketStartAndLength var40 = var34.getPacketList().get(0);
                  byte[] var17 = new byte[7];
                  var1.read(var17);
                  if (!this.isVorbisSetupHeader(var17)) {
                     throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_VORBIS_HEADER_FOUND.getMsg());
                  }

                  long var11;
                  label110: {
                     var1.seek(var1.getFilePointer() - 7L);
                     Logger var18 = logger;
                     StringBuilder var48 = new StringBuilder();
                     var48.append("Found start of vorbis setup header at file position:");
                     var48.append(var1.getFilePointer());
                     var18.config(var48.toString());
                     var21 = var1.getFilePointer();
                     var11 = (long)(var34.getSegmentTable().length + 27);
                     int var3 = var40.getLength();
                     Logger var49 = logger;
                     StringBuilder var55 = new StringBuilder();
                     var55.append("Adding:");
                     var55.append(var40.getLength());
                     var55.append(" to setup header size");
                     var49.fine(var55.toString());
                     var1.skipBytes(var40.getLength());
                     if (var24.size() <= 1 && var34.isLastPacketIncomplete()) {
                        var14 = OggPageHeader.read(var1);
                        List var36 = var14.getPacketList();

                        while (true) {
                           var3 += ((OggPageHeader.PacketStartAndLength)var36.get(0)).getLength();
                           Logger var50 = logger;
                           var16 = new StringBuilder();
                           var16.append("Adding:");
                           var16.append(((OggPageHeader.PacketStartAndLength)var36.get(0)).getLength());
                           var16.append(" to setup header size");
                           var50.fine(var16.toString());
                           var1.skipBytes(((OggPageHeader.PacketStartAndLength)var36.get(0)).getLength());
                           if (var36.size() > 1 || !var14.isLastPacketIncomplete()) {
                              Logger var26 = logger;
                              var16 = new StringBuilder();
                              var16.append("Found end of setupheader:size:");
                              var16.append(var3);
                              var16.append("finishes at:");
                              var16.append(var1.getFilePointer());
                              var26.fine(var16.toString());
                              var2 = var3;
                              if (var36.size() <= 1) {
                                 break label110;
                              }

                              var13 = var36.subList(1, var36.size());
                              break;
                           }

                           var14 = OggPageHeader.read(var1);
                        }
                     } else {
                        Logger var41 = logger;
                        StringBuilder var35 = new StringBuilder();
                        var35.append("Found end of setupheader:size:");
                        var35.append(var3);
                        var35.append("finishes at:");
                        var35.append(var1.getFilePointer());
                        var41.config(var35.toString());
                        var2 = var3;
                        if (var24.size() <= 1) {
                           break label110;
                        }

                        var13 = var24.subList(1, var24.size());
                     }

                     var2 = var3;
                  }

                  var21 -= var11;
               } else {
                  label111: {
                     OggPageHeader.PacketStartAndLength var44 = var14.getPacketList().get(1);
                     List var37 = var14.getPacketList();
                     byte[] var51 = new byte[7];
                     var1.read(var51);
                     if (!this.isVorbisSetupHeader(var51)) {
                        Logger var30 = logger;
                        var13 = new StringBuilder();
                        var13.append("Expecting but got:");
                        var13.append(new String(var51));
                        var13.append("at ");
                        var13.append(var1.getFilePointer() - (long)7);
                        var30.warning(var13.toString());
                        throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_VORBIS_HEADER_FOUND.getMsg());
                     }

                     var1.seek(var1.getFilePointer() - 7L);
                     Logger var52 = logger;
                     StringBuilder var56 = new StringBuilder();
                     var56.append("Found start of vorbis setup header at file position:");
                     var56.append(var1.getFilePointer());
                     var52.config(var56.toString());
                     var21 = var1.getFilePointer() - (long)(var14.getSegmentTable().length + 27) - (long)var14.getPacketList().get(0).getLength();
                     int var20 = var44.getLength();
                     Logger var57 = logger;
                     StringBuilder var53 = new StringBuilder();
                     var53.append("Adding:");
                     var53.append(var44.getLength());
                     var53.append(" to setup header size");
                     var57.fine(var53.toString());
                     var1.skipBytes(var44.getLength());
                     if (var37.size() <= 2 && var14.isLastPacketIncomplete()) {
                        var14 = OggPageHeader.read(var1);
                        List var38 = var14.getPacketList();

                        while (true) {
                           var20 += ((OggPageHeader.PacketStartAndLength)var38.get(0)).getLength();
                           Logger var54 = logger;
                           var16 = new StringBuilder();
                           var16.append("Adding:");
                           var16.append(((OggPageHeader.PacketStartAndLength)var38.get(0)).getLength());
                           var16.append(" to setup header size");
                           var54.fine(var16.toString());
                           var1.skipBytes(((OggPageHeader.PacketStartAndLength)var38.get(0)).getLength());
                           if (var38.size() > 1 || !var14.isLastPacketIncomplete()) {
                              Logger var47 = logger;
                              StringBuilder var29 = new StringBuilder();
                              var29.append("Found end of setupheader:size:");
                              var29.append(var20);
                              var29.append("finishes at:");
                              var29.append(var1.getFilePointer());
                              var47.fine(var29.toString());
                              var2 = var20;
                              if (var38.size() <= 1) {
                                 break label111;
                              }

                              var13 = var38.subList(1, var38.size());
                              break;
                           }

                           var14 = OggPageHeader.read(var1);
                        }
                     } else {
                        Logger var45 = logger;
                        StringBuilder var27 = new StringBuilder();
                        var27.append("Found end of setupheader:size:");
                        var27.append(var20);
                        var27.append("finishes at:");
                        var27.append(var1.getFilePointer());
                        var45.fine(var27.toString());
                        var2 = var20;
                        if (var37.size() <= 2) {
                           break label111;
                        }

                        var13 = var37.subList(2, var37.size());
                     }

                     var2 = var20;
                  }
               }

               var1.seek(var7);
               return new OggVorbisTagReader.OggVorbisHeaderSizes(var9, var21, var4, var2, var13);
            }

            var14 = OggPageHeader.read(var1);
            var2 = var4;
         }
      }
   }

   public int readOggVorbisRawSize(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.readRawPacketData(var1).length + 1 + 6;
   }

   public byte[] readRawPacketData(RandomAccessFile var1) throws CannotReadException, IOException {
      logger.fine("Read 1st page");
      OggPageHeader var2 = OggPageHeader.read(var1);
      var1.seek(var1.getFilePointer() + (long)var2.getPageLength());
      logger.fine("Read 2nd page");
      OggPageHeader var3 = OggPageHeader.read(var1);
      byte[] var4 = new byte[7];
      var1.read(var4);
      if (this.isVorbisCommentHeader(var4)) {
         return this.convertToVorbisCommentPacket(var3, var1);
      } else {
         throw new CannotReadException("Cannot find comment block (no vorbiscomment header)");
      }
   }

   public static class OggVorbisHeaderSizes {
      private int commentHeaderSize;
      private long commentHeaderStartPosition;
      private List<OggPageHeader.PacketStartAndLength> packetList;
      private int setupHeaderSize;
      private long setupHeaderStartPosition;

      OggVorbisHeaderSizes(long var1, long var3, int var5, int var6, List<OggPageHeader.PacketStartAndLength> var7) {
         this.packetList = var7;
         this.commentHeaderStartPosition = var1;
         this.setupHeaderStartPosition = var3;
         this.commentHeaderSize = var5;
         this.setupHeaderSize = var6;
      }

      public int getCommentHeaderSize() {
         return this.commentHeaderSize;
      }

      public long getCommentHeaderStartPosition() {
         return this.commentHeaderStartPosition;
      }

      public int getExtraPacketDataSize() {
         Iterator var2 = this.packetList.iterator();
         int var1 = 0;

         while (var2.hasNext()) {
            var1 += ((OggPageHeader.PacketStartAndLength)var2.next()).getLength();
         }

         return var1;
      }

      public List<OggPageHeader.PacketStartAndLength> getExtraPacketList() {
         return this.packetList;
      }

      public int getSetupHeaderSize() {
         return this.setupHeaderSize;
      }

      public long getSetupHeaderStartPosition() {
         return this.setupHeaderStartPosition;
      }
   }
}

package org.jaudiotagger.audio.ogg;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.ogg.util.OggCRCFactory;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

public class OggVorbisTagWriter {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
   private OggVorbisTagReader reader;
   private OggVorbisCommentTagCreator tc = new OggVorbisCommentTagCreator();

   public OggVorbisTagWriter() {
      this.reader = new OggVorbisTagReader();
   }

   private void calculateChecksumOverPage(ByteBuffer var1) {
      int var2 = 0;
      var1.putInt(22, 0);

      for (byte[] var3 = OggCRCFactory.computeCRC(var1.array()); var2 < var3.length; var2++) {
         var1.put(var2 + 22, var3[var2]);
      }

      ((Buffer)var1).rewind();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private byte[] createSegmentTable(int var1, int var2, List<OggPageHeader.PacketStartAndLength> var3) {
      Logger var5 = logger;
      StringBuilder var4 = new StringBuilder();
      var4.append("Create SegmentTable CommentLength:");
      var4.append(var1);
      var4.append(":SetupHeaderLength:");
      var4.append(var2);
      var5.finest(var4.toString());
      ByteArrayOutputStream var16 = new ByteArrayOutputStream();
      if (var2 == 0) {
         return this.createSegments(var1, false);
      } else {
         byte[] var6 = this.createSegments(var1, true);
         byte[] var13;
         if (var3.size() > 0) {
            var13 = this.createSegments(var2, true);
         } else {
            var13 = this.createSegments(var2, false);
         }

         Logger var8 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("Created ");
         var7.append(var6.length);
         var7.append(" segments for header");
         var8.finest(var7.toString());
         var8 = logger;
         var7 = new StringBuilder();
         var7.append("Created ");
         var7.append(var13.length);
         var7.append(" segments for setup");
         var8.finest(var7.toString());

         IOException var10000;
         label35: {
            try {
               var16.write(var6);
               var16.write(var13);
               if (var3.size() <= 0) {
                  return var16.toByteArray();
               }

               Logger var17 = logger;
               var4 = new StringBuilder();
               var4.append("Creating segments for ");
               var4.append(var3.size());
               var4.append(" packets");
               var17.finer(var4.toString());
               var11 = var3.iterator();
            } catch (IOException var10) {
               var10000 = var10;
               boolean var10001 = false;
               break label35;
            }

            while (true) {
               try {
                  if (!var11.hasNext()) {
                     return var16.toByteArray();
                  }

                  var16.write(this.createSegments(((OggPageHeader.PacketStartAndLength)var11.next()).getLength(), false));
               } catch (IOException var9) {
                  var10000 = var9;
                  boolean var20 = false;
                  break;
               }
            }
         }

         IOException var12 = var10000;
         var4 = new StringBuilder();
         var4.append("Unable to create segment table:");
         var4.append(var12.getMessage());
         throw new RuntimeException(var4.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private byte[] createSegmentTable(int var1, List<OggPageHeader.PacketStartAndLength> var2) {
      ByteArrayOutputStream var3 = new ByteArrayOutputStream();
      byte[] var4 = this.createSegments(var1, true);

      IOException var10000;
      label28: {
         try {
            var3.write(var4);
            if (var2.size() <= 0) {
               return var3.toByteArray();
            }

            var7 = var2.iterator();
         } catch (IOException var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label28;
         }

         while (true) {
            try {
               if (!var7.hasNext()) {
                  return var3.toByteArray();
               }

               var3.write(this.createSegments(((OggPageHeader.PacketStartAndLength)var7.next()).getLength(), false));
            } catch (IOException var5) {
               var10000 = var5;
               boolean var10 = false;
               break;
            }
         }
      }

      IOException var8 = var10000;
      StringBuilder var9 = new StringBuilder();
      var9.append("Unable to create segment table:");
      var9.append(var8.getMessage());
      throw new RuntimeException(var9.toString());
   }

   private byte[] createSegments(int var1, boolean var2) {
      Logger var6 = logger;
      StringBuilder var7 = new StringBuilder();
      var7.append("Create Segments for length:");
      var7.append(var1);
      var7.append(":QuitStream:");
      var7.append(var2);
      var6.finest(var7.toString());
      int var4 = 0;
      if (var1 == 0) {
         return new byte[]{0};
      } else {
         int var5 = var1 / 255;
         byte var3;
         if (var1 % 255 == 0 && !var2) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         var5 += var3;
         byte[] var11 = new byte[var5];
         var3 = var4;

         while (true) {
            var4 = var5 - 1;
            if (var3 >= var4) {
               var11[var4] = (byte)(var1 - var3 * 255);
               return var11;
            }

            var11[var3] = -1;
            var3++;
         }
      }
   }

   private boolean isCommentAndSetupHeaderFitsOnASinglePage(int var1, int var2, List<OggPageHeader.PacketStartAndLength> var3) {
      boolean var6 = true;
      int var4;
      if (var1 == 0) {
         var4 = 1;
      } else {
         int var5 = var1 / 255 + 1;
         var4 = var5;
         if (var1 % 255 == 0) {
            var4 = var5 + 1;
         }
      }

      Logger var7 = logger;
      StringBuilder var8 = new StringBuilder();
      var8.append("Require:");
      var8.append(var4);
      var8.append(" segments for comment");
      var7.finest(var8.toString());
      if (var2 == 0) {
         var1 = var4 + 1;
      } else {
         var4 += var2 / 255 + 1;
         var1 = var4;
         if (var2 % 255 == 0) {
            var1 = var4 + 1;
         }
      }

      Logger var17 = logger;
      StringBuilder var14 = new StringBuilder();
      var14.append("Require:");
      var14.append(var1);
      var14.append(" segments for comment plus setup");
      var17.finest(var14.toString());

      for (OggPageHeader.PacketStartAndLength var11 : var3) {
         if (var11.getLength() != 0) {
            var2 = var1 + var11.getLength() / 255 + 1;
            var1 = var2;
            if (var11.getLength() % 255 != 0) {
               continue;
            }

            var1 = var2;
         }

         var1++;
      }

      var7 = logger;
      StringBuilder var12 = new StringBuilder();
      var12.append("Total No Of Segment If New Comment And Header Put On One Page:");
      var12.append(var1);
      var7.finest(var12.toString());
      if (var1 > 255) {
         var6 = false;
      }

      return var6;
   }

   private void replacePagesAndRenumberPageSeqs(
      OggVorbisTagReader.OggVorbisHeaderSizes var1, int var2, OggPageHeader var3, ByteBuffer var4, RandomAccessFile var5, RandomAccessFile var6
   ) throws IOException, CannotReadException, CannotWriteException {
      int var8 = var3.getPageSequence();
      int var12 = var2 / 65025;
      Logger var15 = logger;
      StringBuilder var14 = new StringBuilder();
      var14.append("Comment requires:");
      var14.append(var12);
      var14.append(" complete pages");
      var15.config(var14.toString());
      byte var11 = 0;
      char var7;
      if (var12 > 0) {
         int var9 = 0;

         for (var7 = 0; var9 < var12; var9++) {
            byte[] var34 = this.createSegments(65025, false);
            ByteBuffer var30 = ByteBuffer.allocate(var34.length + 27 + 65025);
            var30.order(ByteOrder.LITTLE_ENDIAN);
            var30.put(var3.getRawHeaderData(), 0, 26);
            var30.put((byte)var34.length);
            int var13 = var34.length;

            for (int var10 = 0; var10 < var13; var10++) {
               var30.put(var34[var10]);
            }

            ByteBuffer var35 = var4.slice();
            ((Buffer)var35).limit(65025);
            var30.put(var35);
            var30.putInt(18, var8);
            var8++;
            if (var9 != 0) {
               var30.put(5, OggPageHeader.HeaderTypeFlag.CONTINUED_PACKET.getFileValue());
            }

            this.calculateChecksumOverPage(var30);
            var6.getChannel().write(var30);
            var7 += 65025;
            ((Buffer)var4).position(var7);
         }
      } else {
         var7 = 0;
      }

      var2 %= 65025;
      Logger var31 = logger;
      StringBuilder var36 = new StringBuilder();
      var36.append("Last comment packet size:");
      var36.append(var2);
      var31.fine(var36.toString());
      if (!this.isCommentAndSetupHeaderFitsOnASinglePage(var2, var1.getSetupHeaderSize(), var1.getExtraPacketList())) {
         logger.fine("WriteOgg Type 3");
         byte[] var37 = this.createSegments(var2, true);
         ByteBuffer var32 = ByteBuffer.allocate(var2 + var37.length + 27);
         var32.order(ByteOrder.LITTLE_ENDIAN);
         var32.put(var3.getRawHeaderData(), 0, 26);
         var32.put((byte)var37.length);
         int var27 = var37.length;

         for (int var18 = 0; var18 < var27; var18++) {
            var32.put(var37[var18]);
         }

         ((Buffer)var4).position(var7);
         var32.put(var4.slice());
         var32.putInt(18, var8);
         if (var12 > 0) {
            var32.put(5, OggPageHeader.HeaderTypeFlag.CONTINUED_PACKET.getFileValue());
         }

         var15 = logger;
         StringBuilder var23 = new StringBuilder();
         var23.append("Writing Last Comment Page ");
         var23.append(var8);
         var23.append(" to file");
         var15.fine(var23.toString());
         var8++;
         this.calculateChecksumOverPage(var32);
         var6.getChannel().write(var32);
         byte[] var24 = this.createSegmentTable(var1.getSetupHeaderSize(), var1.getExtraPacketList());
         var2 = var24.length;
         byte[] var33 = this.reader.convertToVorbisSetupHeaderPacketAndAdditionalPackets(var1.getSetupHeaderStartPosition(), var5);
         ByteBuffer var16 = ByteBuffer.allocate(var33.length + var2 + 27);
         var16.order(ByteOrder.LITTLE_ENDIAN);
         var16.put(var3.getRawHeaderData(), 0, 26);
         var16.put((byte)var24.length);
         var7 = var24.length;

         for (int var20 = var11; var20 < var7; var20++) {
            var16.put(var24[var20]);
         }

         var16.put(var33);
         var16.putInt(18, var8);
         Logger var25 = logger;
         StringBuilder var21 = new StringBuilder();
         var21.append("Writing Setup Header and packets Page ");
         var21.append(var8);
         var21.append(" to file");
         var25.fine(var21.toString());
         this.calculateChecksumOverPage(var16);
         var6.getChannel().write(var16);
      } else {
         logger.fine("WriteOgg Type 4");
         int var29 = var1.getSetupHeaderSize();
         int var28 = var1.getExtraPacketDataSize();
         ((Buffer)var4).position(var7);
         ByteBuffer var22 = this.startCreateBasicSecondPage(var1, var2, var28 + var29 + var2, var3, var4.slice());
         var5.seek(var1.getSetupHeaderStartPosition());
         var22.put(this.reader.convertToVorbisSetupHeaderPacketAndAdditionalPackets(var1.getSetupHeaderStartPosition(), var5));
         var22.putInt(18, var8);
         var22.put(5, OggPageHeader.HeaderTypeFlag.CONTINUED_PACKET.getFileValue());
         this.calculateChecksumOverPage(var22);
         var6.getChannel().write(var22);
      }

      this.writeRemainingPages(var8, var5, var6);
   }

   private void replaceSecondPageAndRenumberPageSeqs(
      OggVorbisTagReader.OggVorbisHeaderSizes var1, int var2, int var3, OggPageHeader var4, ByteBuffer var5, RandomAccessFile var6, RandomAccessFile var7
   ) throws IOException, CannotReadException, CannotWriteException {
      logger.fine("WriteOgg Type 2");
      var5 = this.startCreateBasicSecondPage(var1, var2, var3, var4, var5);
      var2 = var4.getPageSequence();
      byte[] var11 = this.reader.convertToVorbisSetupHeaderPacketAndAdditionalPackets(var1.getSetupHeaderStartPosition(), var6);
      Logger var8 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append(var11.length);
      var9.append(":");
      var9.append(var5.position());
      var9.append(":");
      var9.append(var5.capacity());
      var8.finest(var9.toString());
      var5.put(var11);
      this.calculateChecksumOverPage(var5);
      var7.getChannel().write(var5);
      this.writeRemainingPages(var2, var6, var7);
   }

   private void replaceSecondPageOnly(
      OggVorbisTagReader.OggVorbisHeaderSizes var1,
      int var2,
      int var3,
      OggPageHeader var4,
      ByteBuffer var5,
      long var6,
      RandomAccessFile var8,
      RandomAccessFile var9
   ) throws IOException {
      logger.fine("WriteOgg Type 1");
      ByteBuffer var10 = this.startCreateBasicSecondPage(var1, var2, var3, var4, var5);
      var8.seek(var6);
      var8.skipBytes(var1.getCommentHeaderSize());
      var8.getChannel().read(var10);
      this.calculateChecksumOverPage(var10);
      var9.getChannel().write(var10);
      var9.getChannel().transferFrom(var8.getChannel(), var9.getFilePointer(), var8.length() - var8.getFilePointer());
   }

   private ByteBuffer startCreateBasicSecondPage(OggVorbisTagReader.OggVorbisHeaderSizes var1, int var2, int var3, OggPageHeader var4, ByteBuffer var5) throws IOException {
      logger.fine("WriteOgg Type 1");
      byte[] var8 = this.createSegmentTable(var2, var1.getSetupHeaderSize(), var1.getExtraPacketList());
      var2 = var8.length + 27;
      Logger var7 = logger;
      StringBuilder var6 = new StringBuilder();
      var6.append("New second page header length:");
      var6.append(var2);
      var7.fine(var6.toString());
      Logger var13 = logger;
      StringBuilder var15 = new StringBuilder();
      var15.append("No of segments:");
      var15.append(var8.length);
      var13.fine(var15.toString());
      ByteBuffer var14 = ByteBuffer.allocate(var3 + var2);
      var14.order(ByteOrder.LITTLE_ENDIAN);
      byte[] var12 = var4.getRawHeaderData();
      var2 = 0;
      var14.put(var12, 0, 26);
      var14.put((byte)var8.length);

      for (int var11 = var8.length; var2 < var11; var2++) {
         var14.put(var8[var2]);
      }

      var14.put(var5);
      return var14;
   }

   public void delete(RandomAccessFile var1, RandomAccessFile var2) throws IOException, CannotReadException, CannotWriteException {
      try {
         this.reader.read(var1);
      } catch (CannotReadException var4) {
         this.write(VorbisCommentTag.createNewTag(), var1, var2);
         return;
      }

      VorbisCommentTag var3 = VorbisCommentTag.createNewTag();
      var1.seek(0L);
      this.write(var3, var1, var2);
   }

   public void write(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotReadException, CannotWriteException, IOException {
      logger.config("Starting to write file:");
      logger.fine("Read 1st Page:identificationHeader:");
      OggPageHeader var8 = OggPageHeader.read(var2);
      var2.seek(var8.getStartByte());
      var3.getChannel().transferFrom(var2.getChannel(), 0L, (long)(var8.getPageLength() + 27 + var8.getSegmentTable().length));
      var3.skipBytes(var8.getPageLength() + 27 + var8.getSegmentTable().length);
      logger.fine("Written identificationHeader:");
      var8 = OggPageHeader.read(var2);
      long var6 = var2.getFilePointer();
      Logger var10 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append("Read 2nd Page:comment and setup and possibly audio:Header finishes at file position:");
      var9.append(var6);
      var10.fine(var9.toString());
      var2.seek(0L);
      OggVorbisTagReader.OggVorbisHeaderSizes var14 = this.reader.readOggVorbisHeaderSizes(var2);
      ByteBuffer var12 = this.tc.convert(var1);
      int var4 = var12.capacity();
      int var5 = var14.getSetupHeaderSize() + var4 + var14.getExtraPacketDataSize();
      Logger var11 = logger;
      StringBuilder var15 = new StringBuilder();
      var15.append("Old 2nd Page no of packets: ");
      var15.append(var8.getPacketList().size());
      var11.fine(var15.toString());
      var10 = logger;
      StringBuilder var24 = new StringBuilder();
      var24.append("Old 2nd Page size: ");
      var24.append(var8.getPageLength());
      var10.fine(var24.toString());
      var11 = logger;
      StringBuilder var17 = new StringBuilder();
      var17.append("Old last packet incomplete: ");
      var17.append(var8.isLastPacketIncomplete());
      var11.fine(var17.toString());
      var10 = logger;
      StringBuilder var26 = new StringBuilder();
      var26.append("Setup Header Size: ");
      var26.append(var14.getSetupHeaderSize());
      var10.fine(var26.toString());
      var10 = logger;
      StringBuilder var27 = new StringBuilder();
      var27.append("Extra Packets: ");
      var27.append(var14.getExtraPacketList().size());
      var10.fine(var27.toString());
      var11 = logger;
      StringBuilder var20 = new StringBuilder();
      var20.append("Extra Packet Data Size: ");
      var20.append(var14.getExtraPacketDataSize());
      var11.fine(var20.toString());
      var11 = logger;
      StringBuilder var21 = new StringBuilder();
      var21.append("Old comment: ");
      var21.append(var14.getCommentHeaderSize());
      var11.fine(var21.toString());
      var11 = logger;
      StringBuilder var22 = new StringBuilder();
      var22.append("New comment: ");
      var22.append(var4);
      var11.fine(var22.toString());
      var10 = logger;
      StringBuilder var31 = new StringBuilder();
      var31.append("New Page Data Size: ");
      var31.append(var5);
      var10.fine(var31.toString());
      if (this.isCommentAndSetupHeaderFitsOnASinglePage(var4, var14.getSetupHeaderSize(), var14.getExtraPacketList())) {
         if (var8.getPageLength() >= 65025 || (var8.getPacketList().size() != 2 || var8.isLastPacketIncomplete()) && var8.getPacketList().size() <= 2) {
            logger.fine("Header and Setup now on single page:");
            this.replaceSecondPageAndRenumberPageSeqs(var14, var4, var5, var8, var12, var2, var3);
         } else {
            logger.fine("Header and Setup remain on single page:");
            this.replaceSecondPageOnly(var14, var4, var5, var8, var12, var6, var2, var3);
         }
      } else {
         logger.fine("Header and Setup with shift audio:");
         this.replacePagesAndRenumberPageSeqs(var14, var4, var8, var12, var2, var3);
      }
   }

   public void writeRemainingPages(int var1, RandomAccessFile var2, RandomAccessFile var3) throws IOException, CannotReadException, CannotWriteException {
      long var4 = var2.getFilePointer();
      long var6 = var3.getFilePointer();
      ByteBuffer var12 = ByteBuffer.allocate((int)(var2.length() - var2.getFilePointer()));
      ByteBuffer var8 = ByteBuffer.allocate((int)(var2.length() - var2.getFilePointer()));
      var2.getChannel().read(var12);
      ((Buffer)var12).rewind();

      while (var12.hasRemaining()) {
         OggPageHeader var10 = OggPageHeader.read(var12);
         ByteBuffer var11 = ByteBuffer.allocate(var10.getRawHeaderData().length + var10.getPageLength());
         var11.order(ByteOrder.LITTLE_ENDIAN);
         var11.put(var10.getRawHeaderData());
         ByteBuffer var9 = var12.slice();
         ((Buffer)var9).limit(var10.getPageLength());
         var11.put(var9);
         var11.putInt(18, ++var1);
         this.calculateChecksumOverPage(var11);
         ((Buffer)var12).position(var12.position() + var10.getPageLength());
         ((Buffer)var11).rewind();
         var8.put(var11);
      }

      ((Buffer)var8).rewind();
      var3.getChannel().write(var8);
      if (var2.length() - var4 != var3.length() - var6) {
         throw new CannotWriteException("File written counts don't match, file not written");
      }
   }

   public void writeRemainingPagesOld(int var1, RandomAccessFile var2, RandomAccessFile var3) throws IOException, CannotReadException, CannotWriteException {
      long var4 = var2.getFilePointer();
      long var6 = var3.getFilePointer();
      Logger var8 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append("Writing audio, audio starts in original file at :");
      var9.append(var4);
      var9.append(":Written to:");
      var9.append(var6);
      var8.fine(var9.toString());

      while (var2.getFilePointer() < var2.length()) {
         logger.fine("Reading Ogg Page");
         OggPageHeader var10 = OggPageHeader.read(var2);
         ByteBuffer var11 = ByteBuffer.allocate(var10.getRawHeaderData().length + var10.getPageLength());
         var11.order(ByteOrder.LITTLE_ENDIAN);
         var11.put(var10.getRawHeaderData());
         var2.getChannel().read(var11);
         var11.putInt(18, ++var1);
         this.calculateChecksumOverPage(var11);
         var3.getChannel().write(var11);
      }

      if (var2.length() - var4 != var3.length() - var6) {
         throw new CannotWriteException("File written counts don't match, file not written");
      }
   }
}

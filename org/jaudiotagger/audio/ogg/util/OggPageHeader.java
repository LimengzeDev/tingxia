package org.jaudiotagger.audio.ogg.util;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.id3.AbstractID3v2Tag;

public class OggPageHeader {
   public static final byte[] CAPTURE_PATTERN = new byte[]{79, 103, 103, 83};
   public static final int FIELD_ABSOLUTE_GRANULE_LENGTH = 8;
   public static final int FIELD_ABSOLUTE_GRANULE_POS = 6;
   public static final int FIELD_CAPTURE_PATTERN_LENGTH = 4;
   public static final int FIELD_CAPTURE_PATTERN_POS = 0;
   public static final int FIELD_HEADER_TYPE_FLAG_LENGTH = 1;
   public static final int FIELD_HEADER_TYPE_FLAG_POS = 5;
   public static final int FIELD_PAGE_CHECKSUM_LENGTH = 4;
   public static final int FIELD_PAGE_CHECKSUM_POS = 22;
   public static final int FIELD_PAGE_SEGMENTS_LENGTH = 1;
   public static final int FIELD_PAGE_SEGMENTS_POS = 26;
   public static final int FIELD_PAGE_SEQUENCE_NO_LENGTH = 4;
   public static final int FIELD_PAGE_SEQUENCE_NO_POS = 18;
   public static final int FIELD_SEGMENT_TABLE_POS = 27;
   public static final int FIELD_STREAM_SERIAL_NO_LENGTH = 4;
   public static final int FIELD_STREAM_SERIAL_NO_POS = 14;
   public static final int FIELD_STREAM_STRUCTURE_VERSION_LENGTH = 1;
   public static final int FIELD_STREAM_STRUCTURE_VERSION_POS = 4;
   public static final int MAXIMUM_NO_OF_SEGMENT_SIZE = 255;
   public static final int MAXIMUM_PAGE_DATA_SIZE = 65025;
   public static final int MAXIMUM_PAGE_HEADER_SIZE = 282;
   public static final int MAXIMUM_PAGE_SIZE = 65307;
   public static final int MAXIMUM_SEGMENT_SIZE = 255;
   public static final int OGG_PAGE_HEADER_FIXED_LENGTH = 27;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg.atom");
   private double absoluteGranulePosition;
   private int checksum;
   private byte headerTypeFlag;
   private boolean isValid = false;
   private boolean lastPacketIncomplete;
   private List<OggPageHeader.PacketStartAndLength> packetList;
   private int pageLength = 0;
   private int pageSequenceNumber;
   private byte[] rawHeaderData;
   private byte[] segmentTable;
   private long startByte;
   private int streamSerialNumber;

   public OggPageHeader(byte[] var1) {
      this.packetList = new ArrayList<>();
      this.lastPacketIncomplete = false;
      this.startByte = 0L;
      this.rawHeaderData = var1;
      int var2 = var1[4];
      this.headerTypeFlag = var1[5];
      if (var2 == 0) {
         this.absoluteGranulePosition = 0.0;

         for (int var8 = 0; var8 < 8; var8++) {
            this.absoluteGranulePosition = this.absoluteGranulePosition + (double)this.u(var1[var8 + 6]) * Math.pow(2.0, (double)(var8 * 8));
         }

         this.streamSerialNumber = Utils.getIntLE(var1, 14, 17);
         this.pageSequenceNumber = Utils.getIntLE(var1, 18, 21);
         this.checksum = Utils.getIntLE(var1, 22, 25);
         this.u(var1[26]);
         this.segmentTable = new byte[var1.length - 27];
         Integer var5 = null;
         int var3 = 0;
         var2 = 0;

         while (true) {
            byte[] var6 = this.segmentTable;
            if (var3 >= var6.length) {
               if (var5 != null && var5 == 255) {
                  this.packetList.add(new OggPageHeader.PacketStartAndLength(this.pageLength - var2, var2));
                  this.lastPacketIncomplete = true;
               }

               this.isValid = true;
               break;
            }

            var6[var3] = var1[var3 + 27];
            var5 = this.u(var6[var3]);
            this.pageLength = this.pageLength + var5;
            int var4 = var2 + var5;
            var2 = var4;
            if (var5 < 255) {
               this.packetList.add(new OggPageHeader.PacketStartAndLength(this.pageLength - var4, var4));
               var2 = 0;
            }

            var3++;
         }
      }

      if (logger.isLoggable(Level.CONFIG)) {
         Logger var7 = logger;
         StringBuilder var10 = new StringBuilder();
         var10.append("Constructed OggPage:");
         var10.append(this.toString());
         var7.config(var10.toString());
      }
   }

   public static OggPageHeader read(RandomAccessFile var0) throws IOException, CannotReadException {
      long var4 = var0.getFilePointer();
      Logger var6 = logger;
      StringBuilder var7 = new StringBuilder();
      var7.append("Trying to read OggPage at:");
      var7.append(var4);
      var6.fine(var7.toString());
      byte[] var9 = CAPTURE_PATTERN;
      byte[] var11 = new byte[var9.length];
      var0.read(var11);
      long var2 = var4;
      if (!Arrays.equals(var11, var9)) {
         var0.seek(var4);
         if (!AbstractID3v2Tag.isId3Tag(var0)) {
            throw new CannotReadException(ErrorMessage.OGG_HEADER_CANNOT_BE_FOUND.getMsg(new String(var11)));
         }

         logger.warning(ErrorMessage.OGG_CONTAINS_ID3TAG.getMsg(var0.getFilePointer() - var4));
         var0.read(var11);
         var2 = var4;
         if (Arrays.equals(var11, var9)) {
            var2 = var0.getFilePointer() - (long)var9.length;
         }
      }

      var0.seek(26L + var2);
      byte var1 = var0.readByte();
      var0.seek(var2);
      byte[] var10 = new byte[(var1 & 255) + 27];
      var0.read(var10);
      OggPageHeader var8 = new OggPageHeader(var10);
      var8.setStartByte(var2);
      return var8;
   }

   public static OggPageHeader read(ByteBuffer var0) throws IOException, CannotReadException {
      int var2 = var0.position();
      Logger var4 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Trying to read OggPage at:");
      var3.append(var2);
      var4.fine(var3.toString());
      byte[] var5 = CAPTURE_PATTERN;
      byte[] var7 = new byte[var5.length];
      var0.get(var7);
      if (Arrays.equals(var7, var5)) {
         ((Buffer)var0).position(var2 + 26);
         byte var1 = var0.get();
         ((Buffer)var0).position(var2);
         byte[] var6 = new byte[(var1 & 255) + 27];
         var0.get(var6);
         return new OggPageHeader(var6);
      } else {
         throw new CannotReadException(ErrorMessage.OGG_HEADER_CANNOT_BE_FOUND.getMsg(new String(var7)));
      }
   }

   private int u(int var1) {
      return var1 & 0xFF;
   }

   public double getAbsoluteGranulePosition() {
      Logger var2 = logger;
      StringBuilder var1 = new StringBuilder();
      var1.append("Number Of Samples: ");
      var1.append(this.absoluteGranulePosition);
      var2.fine(var1.toString());
      return this.absoluteGranulePosition;
   }

   public int getCheckSum() {
      return this.checksum;
   }

   public byte getHeaderType() {
      return this.headerTypeFlag;
   }

   public List<OggPageHeader.PacketStartAndLength> getPacketList() {
      return this.packetList;
   }

   public int getPageLength() {
      Logger var1 = logger;
      StringBuilder var2 = new StringBuilder();
      var2.append("This page length: ");
      var2.append(this.pageLength);
      var1.fine(var2.toString());
      return this.pageLength;
   }

   public int getPageSequence() {
      return this.pageSequenceNumber;
   }

   public byte[] getRawHeaderData() {
      return this.rawHeaderData;
   }

   public byte[] getSegmentTable() {
      return this.segmentTable;
   }

   public int getSerialNumber() {
      return this.streamSerialNumber;
   }

   public long getStartByte() {
      return this.startByte;
   }

   public boolean isLastPacketIncomplete() {
      return this.lastPacketIncomplete;
   }

   public boolean isValid() {
      return this.isValid;
   }

   public void setStartByte(long var1) {
      this.startByte = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Ogg Page Header:isValid:");
      var1.append(this.isValid);
      var1.append(":type:");
      var1.append(this.headerTypeFlag);
      var1.append(":oggPageHeaderLength:");
      var1.append(this.rawHeaderData.length);
      var1.append(":length:");
      var1.append(this.pageLength);
      var1.append(":seqNo:");
      var1.append(this.getPageSequence());
      var1.append(":packetIncomplete:");
      var1.append(this.isLastPacketIncomplete());
      var1.append(":serNum:");
      var1.append(this.getSerialNumber());
      String var5 = var1.toString();

      for (OggPageHeader.PacketStartAndLength var3 : this.getPacketList()) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var5);
         var4.append(var3.toString());
         var5 = var4.toString();
      }

      return var5;
   }

   public static enum HeaderTypeFlag {
      CONTINUED_PACKET,
      END_OF_BITSTREAM,
      FRESH_PACKET,
      START_OF_BITSTREAM;

      private static final OggPageHeader.HeaderTypeFlag[] $VALUES;
      byte fileValue;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         OggPageHeader.HeaderTypeFlag var2 = new OggPageHeader.HeaderTypeFlag((byte)0);
         FRESH_PACKET = var2;
         OggPageHeader.HeaderTypeFlag var0 = new OggPageHeader.HeaderTypeFlag((byte)1);
         CONTINUED_PACKET = var0;
         OggPageHeader.HeaderTypeFlag var1 = new OggPageHeader.HeaderTypeFlag((byte)2);
         START_OF_BITSTREAM = var1;
         OggPageHeader.HeaderTypeFlag var3 = new OggPageHeader.HeaderTypeFlag((byte)4);
         END_OF_BITSTREAM = var3;
         $VALUES = new OggPageHeader.HeaderTypeFlag[]{var2, var0, var1, var3};
      }

      private HeaderTypeFlag(byte var3) {
         this.fileValue = var3;
      }

      public byte getFileValue() {
         return this.fileValue;
      }
   }

   public static class PacketStartAndLength {
      private Integer length;
      private Integer startPosition;

      public PacketStartAndLength(int var1, int var2) {
         Integer var3 = 0;
         this.startPosition = var3;
         this.length = var3;
         this.startPosition = var1;
         this.length = var2;
      }

      public int getLength() {
         return this.length;
      }

      public int getStartPosition() {
         return this.startPosition;
      }

      public void setLength(int var1) {
         this.length = var1;
      }

      public void setStartPosition(int var1) {
         this.startPosition = var1;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("NextPkt(start:");
         var1.append(this.startPosition);
         var1.append(":length:");
         var1.append(this.length);
         var1.append("),");
         return var1.toString();
      }
   }
}

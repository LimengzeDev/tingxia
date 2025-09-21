package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.math.IntMath;
import java.nio.ByteBuffer;

public final class RtpPacket {
   public static final int CSRC_SIZE = 4;
   private static final byte[] EMPTY = new byte[0];
   public static final int MAX_SEQUENCE_NUMBER = 65535;
   public static final int MAX_SIZE = 65507;
   public static final int MIN_HEADER_SIZE = 12;
   public static final int MIN_SEQUENCE_NUMBER = 0;
   public static final int RTP_VERSION = 2;
   public final byte[] csrc;
   public final byte csrcCount;
   public final boolean extension;
   public final boolean marker;
   public final boolean padding;
   public final byte[] payloadData;
   public final byte payloadType;
   public final int sequenceNumber;
   public final int ssrc;
   public final long timestamp;
   public final byte version = 2;

   private RtpPacket(RtpPacket.Builder var1) {
      this.padding = var1.padding;
      this.extension = false;
      this.marker = var1.marker;
      this.payloadType = var1.payloadType;
      this.sequenceNumber = var1.sequenceNumber;
      this.timestamp = var1.timestamp;
      this.ssrc = var1.ssrc;
      byte[] var2 = var1.csrc;
      this.csrc = var2;
      this.csrcCount = (byte)(var2.length / 4);
      this.payloadData = var1.payloadData;
   }

   public static int getNextSequenceNumber(int var0) {
      return IntMath.mod(var0 + 1, 65536);
   }

   public static int getPreviousSequenceNumber(int var0) {
      return IntMath.mod(var0 - 1, 65536);
   }

   public static RtpPacket parse(ParsableByteArray var0) {
      if (var0.bytesLeft() < 12) {
         return null;
      } else {
         int var3 = var0.readUnsignedByte();
         int var2 = (byte)(var3 >> 6);
         boolean var7 = true;
         boolean var6;
         if ((var3 >> 5 & 1) == 1) {
            var6 = true;
         } else {
            var6 = false;
         }

         byte var14 = (byte)(var3 & 15);
         if (var2 != 2) {
            return null;
         } else {
            var2 = var0.readUnsignedByte();
            if ((var2 >> 7 & 1) != 1) {
               var7 = false;
            }

            byte var1 = (byte)(var2 & 127);
            int var4 = var0.readUnsignedShort();
            long var8 = var0.readUnsignedInt();
            int var5 = var0.readInt();
            byte[] var10;
            if (var14 > 0) {
               byte[] var11 = new byte[var14 * 4];
               var2 = 0;

               while (true) {
                  var10 = var11;
                  if (var2 >= var14) {
                     break;
                  }

                  var0.readBytes(var11, var2 * 4, 4);
                  var2++;
               }
            } else {
               var10 = EMPTY;
            }

            byte[] var15 = new byte[var0.bytesLeft()];
            var0.readBytes(var15, 0, var0.bytesLeft());
            return new RtpPacket.Builder()
               .setPadding(var6)
               .setMarker(var7)
               .setPayloadType(var1)
               .setSequenceNumber(var4)
               .setTimestamp(var8)
               .setSsrc(var5)
               .setCsrc(var10)
               .setPayloadData(var15)
               .build();
         }
      }
   }

   public static RtpPacket parse(byte[] var0, int var1) {
      return parse(new ParsableByteArray(var0, var1));
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.payloadType != var1.payloadType
            || this.sequenceNumber != var1.sequenceNumber
            || this.marker != var1.marker
            || this.timestamp != var1.timestamp
            || this.ssrc != var1.ssrc) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      byte var3 = this.payloadType;
      int var1 = this.sequenceNumber;
      byte var2 = this.marker;
      long var4 = this.timestamp;
      return ((((527 + var3) * 31 + var1) * 31 + var2) * 31 + (int)(var4 ^ var4 >>> 32)) * 31 + this.ssrc;
   }

   @Override
   public String toString() {
      return Util.formatInvariant(
         "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)",
         new Object[]{this.payloadType, this.sequenceNumber, this.timestamp, this.ssrc, this.marker}
      );
   }

   public int writeToBuffer(byte[] var1, int var2, int var3) {
      int var6 = this.csrcCount * 4 + 12 + this.payloadData.length;
      if (var3 >= var6 && var1.length - var2 >= var6) {
         ByteBuffer var7 = ByteBuffer.wrap(var1, var2, var3);
         byte var4 = (byte)(this.padding << 5 | 128 | this.extension << 4 | this.csrcCount & 15);
         byte var5 = (byte)(this.marker << 7 | this.payloadType & 127);
         var7.put(var4).put(var5).putShort((short)this.sequenceNumber).putInt((int)this.timestamp).putInt(this.ssrc).put(this.csrc).put(this.payloadData);
         return var6;
      } else {
         return -1;
      }
   }

   public static final class Builder {
      private byte[] csrc = RtpPacket.EMPTY;
      private boolean marker;
      private boolean padding;
      private byte[] payloadData = RtpPacket.EMPTY;
      private byte payloadType;
      private int sequenceNumber;
      private int ssrc;
      private long timestamp;

      public RtpPacket build() {
         return new RtpPacket(this);
      }

      public RtpPacket.Builder setCsrc(byte[] var1) {
         Assertions.checkNotNull(var1);
         this.csrc = var1;
         return this;
      }

      public RtpPacket.Builder setMarker(boolean var1) {
         this.marker = var1;
         return this;
      }

      public RtpPacket.Builder setPadding(boolean var1) {
         this.padding = var1;
         return this;
      }

      public RtpPacket.Builder setPayloadData(byte[] var1) {
         Assertions.checkNotNull(var1);
         this.payloadData = var1;
         return this;
      }

      public RtpPacket.Builder setPayloadType(byte var1) {
         this.payloadType = var1;
         return this;
      }

      public RtpPacket.Builder setSequenceNumber(int var1) {
         boolean var2;
         if (var1 >= 0 && var1 <= 65535) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.sequenceNumber = var1 & 65535;
         return this;
      }

      public RtpPacket.Builder setSsrc(int var1) {
         this.ssrc = var1;
         return this;
      }

      public RtpPacket.Builder setTimestamp(long var1) {
         this.timestamp = var1;
         return this;
      }
   }
}

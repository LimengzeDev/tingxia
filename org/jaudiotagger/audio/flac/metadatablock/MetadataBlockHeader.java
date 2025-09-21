package org.jaudiotagger.audio.flac.metadatablock;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.logging.ErrorMessage;

public class MetadataBlockHeader {
   public static final int BLOCK_LENGTH = 3;
   public static final int BLOCK_TYPE_LENGTH = 1;
   public static final int HEADER_LENGTH = 4;
   private BlockType blockType;
   private byte[] bytes;
   private int dataLength;
   private boolean isLastBlock;

   public MetadataBlockHeader(ByteBuffer var1) throws CannotReadException {
      int var2 = 0;
      boolean var4;
      if ((var1.get(0) & 128) >>> 7 == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.isLastBlock = var4;
      int var3 = var1.get(0) & 127;
      if (var3 >= BlockType.values().length) {
         throw new CannotReadException(ErrorMessage.FLAC_NO_BLOCKTYPE.getMsg(var3));
      } else {
         this.blockType = BlockType.values()[var3];
         this.dataLength = (this.u(var1.get(1)) << 16) + (this.u(var1.get(2)) << 8) + this.u(var1.get(3));

         for (this.bytes = new byte[4]; var2 < 4; var2++) {
            this.bytes[var2] = var1.get(var2);
         }
      }
   }

   public MetadataBlockHeader(boolean var1, BlockType var2, int var3) {
      ByteBuffer var5 = ByteBuffer.allocate(4);
      this.blockType = var2;
      this.isLastBlock = var1;
      this.dataLength = var3;
      int var4;
      if (var1) {
         var4 = var2.getId() | 128;
      } else {
         var4 = var2.getId();
      }

      var5.put((byte)var4);
      var5.put((byte)((0xFF0000 & var3) >>> 16));
      var5.put((byte)((0xFF00 & var3) >>> 8));
      var5.put((byte)(var3 & 0xFF));
      this.bytes = new byte[4];

      for (int var6 = 0; var6 < 4; var6++) {
         this.bytes[var6] = var5.get(var6);
      }
   }

   public static MetadataBlockHeader readHeader(RandomAccessFile var0) throws CannotReadException, IOException {
      ByteBuffer var2 = ByteBuffer.allocate(4);
      int var1 = var0.getChannel().read(var2);
      if (var1 >= 4) {
         ((Buffer)var2).rewind();
         return new MetadataBlockHeader(var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unable to read required number of databytes read:");
         var3.append(var1);
         var3.append(":required:");
         var3.append(4);
         throw new IOException(var3.toString());
      }
   }

   private int u(int var1) {
      return var1 & 0xFF;
   }

   public BlockType getBlockType() {
      return this.blockType;
   }

   public byte[] getBytes() {
      return this.bytes;
   }

   public byte[] getBytesWithoutIsLastBlockFlag() {
      byte[] var1 = this.bytes;
      var1[0] = (byte)(var1[0] & 127);
      return var1;
   }

   public int getDataLength() {
      return this.dataLength;
   }

   public boolean isLastBlock() {
      return this.isLastBlock;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BlockType:");
      var1.append(this.blockType);
      var1.append(" DataLength:");
      var1.append(this.dataLength);
      var1.append(" isLastBlock:");
      var1.append(this.isLastBlock);
      return var1.toString();
   }
}

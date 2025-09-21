package androidx.emoji2.text;

import android.content.res.AssetManager;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

class MetadataListReader {
   private static final int EMJI_TAG = 1164798569;
   private static final int EMJI_TAG_DEPRECATED = 1701669481;
   private static final int META_TABLE_NAME = 1835365473;

   private MetadataListReader() {
   }

   private static MetadataListReader.OffsetInfo findOffsetInfo(MetadataListReader.OpenTypeReader var0) throws IOException {
      var0.skip(4);
      int var3 = var0.readUnsignedShort();
      if (var3 > 100) {
         throw new IOException("Cannot read metadata.");
      } else {
         var0.skip(6);
         int var2 = 0;
         int var1 = 0;

         long var5;
         while (true) {
            if (var1 >= var3) {
               var5 = -1L;
               break;
            }

            int var4 = var0.readTag();
            var0.skip(4);
            var5 = var0.readUnsignedInt();
            var0.skip(4);
            if (1835365473 == var4) {
               break;
            }

            var1++;
         }

         if (var5 != -1L) {
            var0.skip((int)(var5 - var0.getPosition()));
            var0.skip(12);
            long var7 = var0.readUnsignedInt();

            for (int var13 = var2; (long)var13 < var7; var13++) {
               var2 = var0.readTag();
               long var11 = var0.readUnsignedInt();
               long var9 = var0.readUnsignedInt();
               if (1164798569 == var2 || 1701669481 == var2) {
                  return new MetadataListReader.OffsetInfo(var11 + var5, var9);
               }
            }
         }

         throw new IOException("Cannot read metadata.");
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static MetadataList read(AssetManager var0, String var1) throws IOException {
      InputStream var8 = var0.open(var1);

      try {
         var9 = read(var8);
      } catch (Throwable var7) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
               throw var7;
            }
         }

         throw var7;
      }

      if (var8 != null) {
         var8.close();
      }

      return var9;
   }

   static MetadataList read(InputStream var0) throws IOException {
      MetadataListReader.InputStreamOpenTypeReader var3 = new MetadataListReader.InputStreamOpenTypeReader(var0);
      MetadataListReader.OffsetInfo var2 = findOffsetInfo(var3);
      var3.skip((int)(var2.getStartOffset() - var3.getPosition()));
      ByteBuffer var5 = ByteBuffer.allocate((int)var2.getLength());
      int var1 = var0.read(var5.array());
      if ((long)var1 == var2.getLength()) {
         return MetadataList.getRootAsMetadataList(var5);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Needed ");
         var4.append(var2.getLength());
         var4.append(" bytes, got ");
         var4.append(var1);
         throw new IOException(var4.toString());
      }
   }

   static MetadataList read(ByteBuffer var0) throws IOException {
      var0 = var0.duplicate();
      ((Buffer)var0).position((int)findOffsetInfo(new MetadataListReader.ByteBufferReader(var0)).getStartOffset());
      return MetadataList.getRootAsMetadataList(var0);
   }

   static long toUnsignedInt(int var0) {
      return (long)var0 & 4294967295L;
   }

   static int toUnsignedShort(short var0) {
      return var0 & 65535;
   }

   private static class ByteBufferReader implements MetadataListReader.OpenTypeReader {
      private final ByteBuffer mByteBuffer;

      ByteBufferReader(ByteBuffer var1) {
         this.mByteBuffer = var1;
         var1.order(ByteOrder.BIG_ENDIAN);
      }

      @Override
      public long getPosition() {
         return (long)this.mByteBuffer.position();
      }

      @Override
      public int readTag() throws IOException {
         return this.mByteBuffer.getInt();
      }

      @Override
      public long readUnsignedInt() throws IOException {
         return MetadataListReader.toUnsignedInt(this.mByteBuffer.getInt());
      }

      @Override
      public int readUnsignedShort() throws IOException {
         return MetadataListReader.toUnsignedShort(this.mByteBuffer.getShort());
      }

      @Override
      public void skip(int var1) throws IOException {
         ByteBuffer var2 = this.mByteBuffer;
         ((Buffer)var2).position(var2.position() + var1);
      }
   }

   private static class InputStreamOpenTypeReader implements MetadataListReader.OpenTypeReader {
      private final byte[] mByteArray;
      private final ByteBuffer mByteBuffer;
      private final InputStream mInputStream;
      private long mPosition = 0L;

      InputStreamOpenTypeReader(InputStream var1) {
         this.mInputStream = var1;
         byte[] var2 = new byte[4];
         this.mByteArray = var2;
         ByteBuffer var3 = ByteBuffer.wrap(var2);
         this.mByteBuffer = var3;
         var3.order(ByteOrder.BIG_ENDIAN);
      }

      private void read(int var1) throws IOException {
         if (this.mInputStream.read(this.mByteArray, 0, var1) == var1) {
            this.mPosition += (long)var1;
         } else {
            throw new IOException("read failed");
         }
      }

      @Override
      public long getPosition() {
         return this.mPosition;
      }

      @Override
      public int readTag() throws IOException {
         ((Buffer)this.mByteBuffer).position(0);
         this.read(4);
         return this.mByteBuffer.getInt();
      }

      @Override
      public long readUnsignedInt() throws IOException {
         ((Buffer)this.mByteBuffer).position(0);
         this.read(4);
         return MetadataListReader.toUnsignedInt(this.mByteBuffer.getInt());
      }

      @Override
      public int readUnsignedShort() throws IOException {
         ((Buffer)this.mByteBuffer).position(0);
         this.read(2);
         return MetadataListReader.toUnsignedShort(this.mByteBuffer.getShort());
      }

      @Override
      public void skip(int var1) throws IOException {
         while (var1 > 0) {
            int var2 = (int)this.mInputStream.skip((long)var1);
            if (var2 < 1) {
               throw new IOException("Skip didn't move at least 1 byte forward");
            }

            var1 -= var2;
            this.mPosition += (long)var2;
         }
      }
   }

   private static class OffsetInfo {
      private final long mLength;
      private final long mStartOffset;

      OffsetInfo(long var1, long var3) {
         this.mStartOffset = var1;
         this.mLength = var3;
      }

      long getLength() {
         return this.mLength;
      }

      long getStartOffset() {
         return this.mStartOffset;
      }
   }

   private interface OpenTypeReader {
      int UINT16_BYTE_COUNT = 2;
      int UINT32_BYTE_COUNT = 4;

      long getPosition();

      int readTag() throws IOException;

      long readUnsignedInt() throws IOException;

      int readUnsignedShort() throws IOException;

      void skip(int var1) throws IOException;
   }
}

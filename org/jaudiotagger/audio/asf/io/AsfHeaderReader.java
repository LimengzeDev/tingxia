package org.jaudiotagger.audio.asf.io;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class AsfHeaderReader extends ChunkContainerReader<AsfHeader> {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_HEADER};
   private static final AsfHeaderReader FULL_READER;
   private static final AsfHeaderReader INFO_READER;
   private static final AsfHeaderReader TAG_READER;

   static {
      ArrayList var2 = new ArrayList();
      var2.add(FileHeaderReader.class);
      var2.add(StreamChunkReader.class);
      INFO_READER = new AsfHeaderReader(var2, true);
      var2.clear();
      var2.add(ContentDescriptionReader.class);
      var2.add(ContentBrandingReader.class);
      var2.add(LanguageListReader.class);
      var2.add(MetadataReader.class);
      AsfExtHeaderReader var3 = new AsfExtHeaderReader(var2, true);
      AsfExtHeaderReader var0 = new AsfExtHeaderReader(var2, true);
      AsfHeaderReader var1 = new AsfHeaderReader(var2, true);
      TAG_READER = var1;
      var1.setExtendedHeaderReader(var3);
      var2.add(FileHeaderReader.class);
      var2.add(StreamChunkReader.class);
      var2.add(EncodingChunkReader.class);
      var2.add(EncryptionChunkReader.class);
      var2.add(StreamBitratePropertiesReader.class);
      var1 = new AsfHeaderReader(var2, false);
      FULL_READER = var1;
      var1.setExtendedHeaderReader(var0);
   }

   public AsfHeaderReader(List<Class<? extends ChunkReader>> var1, boolean var2) {
      super(var1, var2);
   }

   private static InputStream createStream(RandomAccessFile var0) {
      return new FullRequestInputStream(new BufferedInputStream(new RandomAccessFileInputstream(var0)));
   }

   public static AsfHeader readHeader(File var0) throws IOException {
      FileInputStream var2 = new FileInputStream(var0);
      AsfHeader var1 = FULL_READER.read(Utils.readGUID(var2), var2, 0L);
      var2.close();
      return var1;
   }

   public static AsfHeader readHeader(RandomAccessFile var0) throws IOException {
      InputStream var1 = createStream(var0);
      return FULL_READER.read(Utils.readGUID(var1), var1, 0L);
   }

   public static AsfHeader readInfoHeader(RandomAccessFile var0) throws IOException {
      InputStream var1 = createStream(var0);
      return INFO_READER.read(Utils.readGUID(var1), var1, 0L);
   }

   public static AsfHeader readTagHeader(RandomAccessFile var0) throws IOException {
      InputStream var1 = createStream(var0);
      return TAG_READER.read(Utils.readGUID(var1), var1, 0L);
   }

   @Override
   public boolean canFail() {
      return false;
   }

   protected AsfHeader createContainer(long var1, BigInteger var3, InputStream var4) throws IOException {
      long var5 = Utils.readUINT32(var4);
      if (var4.read() == 1) {
         if (var4.read() == 2) {
            return new AsfHeader(var1, var3, var5);
         } else {
            throw new IOException("No ASF");
         }
      } else {
         throw new IOException("No ASF");
      }
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }

   public void setExtendedHeaderReader(AsfExtHeaderReader var1) {
      for (GUID var4 : var1.getApplyingIds()) {
         this.readerMap.put(var4, var1);
      }
   }
}

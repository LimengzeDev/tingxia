package org.jaudiotagger.audio.asf;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.asf.data.ChunkContainer;
import org.jaudiotagger.audio.asf.data.MetadataContainer;
import org.jaudiotagger.audio.asf.io.AsfExtHeaderModifier;
import org.jaudiotagger.audio.asf.io.AsfHeaderReader;
import org.jaudiotagger.audio.asf.io.AsfStreamer;
import org.jaudiotagger.audio.asf.io.RandomAccessFileInputstream;
import org.jaudiotagger.audio.asf.io.RandomAccessFileOutputStream;
import org.jaudiotagger.audio.asf.io.WriteableChunkModifer;
import org.jaudiotagger.audio.asf.util.TagConverter;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.generic.AudioFileWriter;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.asf.AsfTag;

public class AsfFileWriter extends AudioFileWriter {
   static final boolean $assertionsDisabled = false;

   private boolean[] searchExistence(ChunkContainer var1, MetadataContainer[] var2) {
      int var4 = var2.length;
      boolean[] var5 = new boolean[var4];

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3] = var1.hasChunkByGUID(var2[var3].getContainerType().getContainerGUID());
      }

      return var5;
   }

   @Override
   protected void deleteTag(RandomAccessFile var1, RandomAccessFile var2) throws CannotWriteException, IOException {
      this.writeTag(new AsfTag(true), var1, var2);
   }

   @Override
   protected void writeTag(Tag var1, RandomAccessFile var2, RandomAccessFile var3) throws CannotWriteException, IOException {
      AsfHeader var6 = AsfHeaderReader.readTagHeader(var2);
      var2.seek(0L);
      MetadataContainer[] var10 = TagConverter.distributeMetadata(new AsfTag(var1, true));
      boolean[] var5 = this.searchExistence(var6, var10);
      boolean[] var11 = this.searchExistence(var6.getExtendedHeader(), var10);
      ArrayList var8 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (int var4 = 0; var4 < var10.length; var4++) {
         WriteableChunkModifer var9 = new WriteableChunkModifer(var10[var4]);
         if (var5[var4]) {
            var8.add(var9);
         } else if (var11[var4]) {
            var7.add(var9);
         } else if (var4 != 0 && var4 != 2 && var4 != 1) {
            var7.add(var9);
         } else {
            var8.add(var9);
         }
      }

      if (!var7.isEmpty()) {
         var8.add(new AsfExtHeaderModifier(var7));
      }

      new AsfStreamer().createModifiedCopy(new RandomAccessFileInputstream(var2), new RandomAccessFileOutputStream(var3), var8);
   }
}

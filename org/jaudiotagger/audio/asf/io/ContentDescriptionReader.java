package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContentDescription;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class ContentDescriptionReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_CONTENTDESCRIPTION};

   protected ContentDescriptionReader() {
   }

   private int[] getStringSizes(InputStream var1) throws IOException {
      int[] var3 = new int[5];

      for (int var2 = 0; var2 < 5; var2++) {
         var3[var2] = Utils.readUINT16(var1);
      }

      return var3;
   }

   @Override
   public boolean canFail() {
      return false;
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }

   @Override
   public Chunk read(GUID var1, InputStream var2, long var3) throws IOException {
      BigInteger var8 = Utils.readBig64(var2);
      int[] var9 = this.getStringSizes(var2);
      int var6 = var9.length;
      String[] var7 = new String[var6];

      for (int var5 = 0; var5 < var6; var5++) {
         if (var9[var5] > 0) {
            var7[var5] = Utils.readFixedSizeUTF16Str(var2, var9[var5]);
         }
      }

      ContentDescription var10 = new ContentDescription(var3, var8);
      if (var9[0] > 0) {
         var10.setTitle(var7[0]);
      }

      if (var9[1] > 0) {
         var10.setAuthor(var7[1]);
      }

      if (var9[2] > 0) {
         var10.setCopyright(var7[2]);
      }

      if (var9[3] > 0) {
         var10.setComment(var7[3]);
      }

      if (var9[4] > 0) {
         var10.setRating(var7[4]);
      }

      return var10;
   }
}

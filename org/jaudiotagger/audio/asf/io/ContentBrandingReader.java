package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContentBranding;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class ContentBrandingReader implements ChunkReader {
   static final boolean $assertionsDisabled = false;
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_CONTENT_BRANDING};

   protected ContentBrandingReader() {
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
      long var5 = Utils.readUINT32(var2);
      byte[] var9 = Utils.readBinary(var2, Utils.readUINT32(var2));
      String var7 = new String(Utils.readBinary(var2, Utils.readUINT32(var2)));
      String var10 = new String(Utils.readBinary(var2, Utils.readUINT32(var2)));
      ContentBranding var11 = new ContentBranding(var3, var8);
      var11.setImage(var5, var9);
      var11.setCopyRightURL(var7);
      var11.setBannerImageURL(var10);
      return var11;
   }
}

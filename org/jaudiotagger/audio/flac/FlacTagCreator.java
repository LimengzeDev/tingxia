package org.jaudiotagger.audio.flac;

import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.logging.Logger;
import org.jaudiotagger.audio.flac.metadatablock.BlockType;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPadding;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockHeader;
import org.jaudiotagger.audio.generic.AbstractTagCreator;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.flac.FlacTag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentCreator;

public class FlacTagCreator extends AbstractTagCreator {
   public static final int DEFAULT_PADDING = 4000;
   private static final VorbisCommentCreator creator = new VorbisCommentCreator();
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac");

   @Override
   public ByteBuffer convert(Tag var1, int var2) throws UnsupportedEncodingException {
      Logger var4 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append("Convert flac tag:padding:");
      var5.append(var2);
      var4.config(var5.toString());
      FlacTag var6 = (FlacTag)var1;
      int var3;
      ByteBuffer var7;
      if (var6.getVorbisCommentTag() != null) {
         var7 = creator.convert(var6.getVorbisCommentTag());
         var3 = var7.capacity() + 4;
      } else {
         var7 = null;
         var3 = 0;
      }

      Iterator var12 = var6.getImages().iterator();

      while (var12.hasNext()) {
         var3 += ((MetadataBlockDataPicture)var12.next()).getBytes().length + 4;
      }

      Logger var18 = logger;
      StringBuilder var13 = new StringBuilder();
      var13.append("Convert flac tag:taglength:");
      var13.append(var3);
      var18.config(var13.toString());
      ByteBuffer var19 = ByteBuffer.allocate(var3 + var2);
      if (var6.getVorbisCommentTag() != null) {
         MetadataBlockHeader var14;
         if (var2 <= 0 && var6.getImages().size() <= 0) {
            var14 = new MetadataBlockHeader(true, BlockType.VORBIS_COMMENT, var7.capacity());
         } else {
            var14 = new MetadataBlockHeader(false, BlockType.VORBIS_COMMENT, var7.capacity());
         }

         var19.put(var14.getBytes());
         var19.put(var7);
      }

      ListIterator var20 = var6.getImages().listIterator();

      while (var20.hasNext()) {
         MetadataBlockDataPicture var15 = (MetadataBlockDataPicture)var20.next();
         MetadataBlockHeader var8;
         if (var2 <= 0 && !var20.hasNext()) {
            var8 = new MetadataBlockHeader(true, BlockType.PICTURE, var15.getLength());
         } else {
            var8 = new MetadataBlockHeader(false, BlockType.PICTURE, var15.getLength());
         }

         var19.put(var8.getBytes());
         var19.put(var15.getBytes());
      }

      Logger var9 = logger;
      StringBuilder var16 = new StringBuilder();
      var16.append("Convert flac tag at");
      var16.append(var19.position());
      var9.config(var16.toString());
      if (var2 > 0) {
         var2 -= 4;
         MetadataBlockHeader var10 = new MetadataBlockHeader(true, BlockType.PADDING, var2);
         MetadataBlockDataPadding var17 = new MetadataBlockDataPadding(var2);
         var19.put(var10.getBytes());
         var19.put(var17.getBytes());
      }

      ((Buffer)var19).rewind();
      return var19;
   }
}

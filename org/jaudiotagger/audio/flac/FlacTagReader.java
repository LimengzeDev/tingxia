package org.jaudiotagger.audio.flac;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockHeader;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.flac.FlacTag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentReader;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

public class FlacTagReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.flac");
   private VorbisCommentReader vorbisCommentReader = new VorbisCommentReader();

   public FlacTag read(RandomAccessFile var1) throws CannotReadException, IOException {
      new FlacStreamReader(var1).findStream();
      ArrayList var6 = new ArrayList();
      VorbisCommentTag var4 = null;
      boolean var3 = false;

      while (!var3) {
         if (logger.isLoggable(Level.CONFIG)) {
            Logger var7 = logger;
            StringBuilder var5 = new StringBuilder();
            var5.append("Looking for MetaBlockHeader at:");
            var5.append(var1.getFilePointer());
            var7.config(var5.toString());
         }

         MetadataBlockHeader var20 = MetadataBlockHeader.readHeader(var1);
         if (var20 == null) {
            break;
         }

         if (logger.isLoggable(Level.CONFIG)) {
            Logger var14 = logger;
            StringBuilder var8 = new StringBuilder();
            var8.append("Reading MetadataBlockHeader:");
            var8.append(var20.toString());
            var8.append(" ending at ");
            var8.append(var1.getFilePointer());
            var14.config(var8.toString());
         }

         VorbisCommentTag var15 = var4;
         if (var20.getBlockType() != null) {
            int var2 = <unrepresentable>.$SwitchMap$org$jaudiotagger$audio$flac$metadatablock$BlockType[var20.getBlockType().ordinal()];
            if (var2 != 1) {
               if (var2 != 2) {
                  if (logger.isLoggable(Level.CONFIG)) {
                     Logger var16 = logger;
                     StringBuilder var21 = new StringBuilder();
                     var21.append("Ignoring MetadataBlock:");
                     var21.append(var20.getBlockType());
                     var16.config(var21.toString());
                  }

                  var1.seek(var1.getFilePointer() + (long)var20.getDataLength());
                  var15 = var4;
               } else {
                  label44: {
                     try {
                        MetadataBlockDataPicture var19 = new MetadataBlockDataPicture(var20, var1);
                        var6.add(var19);
                     } catch (IOException var10) {
                        Logger var22 = logger;
                        StringBuilder var18 = new StringBuilder();
                        var18.append("Unable to read picture metablock, ignoring:");
                        var18.append(var10.getMessage());
                        var22.warning(var18.toString());
                        var15 = var4;
                        break label44;
                     } catch (InvalidFrameException var11) {
                        Logger var9 = logger;
                        StringBuilder var17 = new StringBuilder();
                        var17.append("Unable to read picture metablock, ignoring");
                        var17.append(var11.getMessage());
                        var9.warning(var17.toString());
                        var15 = var4;
                        break label44;
                     }

                     var15 = var4;
                  }
               }
            } else {
               byte[] var13 = new byte[var20.getDataLength()];
               var1.read(var13);
               var15 = this.vorbisCommentReader.read(var13, false);
            }
         }

         var3 = var20.isLastBlock();
         var4 = var15;
      }

      VorbisCommentTag var12 = var4;
      if (var4 == null) {
         var12 = VorbisCommentTag.createNewTag();
      }

      return new FlacTag(var12, var6);
   }
}

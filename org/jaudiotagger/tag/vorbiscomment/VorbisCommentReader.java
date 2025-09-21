package org.jaudiotagger.tag.vorbiscomment;

import java.io.IOException;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;

public class VorbisCommentReader {
   public static final int FIELD_COMMENT_LENGTH_LENGTH = 4;
   public static final int FIELD_USER_COMMENT_LIST_LENGTH = 4;
   public static final int FIELD_VENDOR_LENGTH_LENGTH = 4;
   public static final int FIELD_VENDOR_LENGTH_POS = 0;
   public static final int FIELD_VENDOR_STRING_POS = 4;
   private static final int JAUDIOTAGGER_MAX_COMMENT_LENGTH = 10000000;
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.vorbiscomment.VorbisCommentReader");

   public VorbisCommentTag read(byte[] var1, boolean var2) throws IOException, CannotReadException {
      VorbisCommentTag var7 = new VorbisCommentTag();
      byte[] var8 = new byte[4];
      System.arraycopy(var1, 0, var8, 0, 4);
      int var3 = Utils.getIntLE(var8);
      var8 = new byte[var3];
      System.arraycopy(var1, 4, var8, 0, var3);
      var3 += 4;
      var7.setVendor(new String(var8, "UTF-8"));
      Logger var15 = logger;
      StringBuilder var9 = new StringBuilder();
      var9.append("Vendor is:");
      var9.append(var7.getVendor());
      var15.config(var9.toString());
      var8 = new byte[4];
      System.arraycopy(var1, var3, var8, 0, 4);
      var3 += 4;
      int var6 = Utils.getIntLE(var8);
      Logger var22 = logger;
      StringBuilder var17 = new StringBuilder();
      var17.append("Number of user comments:");
      var17.append(var6);
      var22.config(var17.toString());
      int var4 = 0;

      int var5;
      while (true) {
         var5 = var3;
         if (var4 >= var6) {
            break;
         }

         var8 = new byte[4];
         System.arraycopy(var1, var3, var8, 0, 4);
         var5 = var3 + 4;
         var3 = Utils.getIntLE(var8);
         Logger var23 = logger;
         StringBuilder var19 = new StringBuilder();
         var19.append("Next Comment Length:");
         var19.append(var3);
         var23.config(var19.toString());
         if (var3 > 10000000) {
            logger.warning(ErrorMessage.VORBIS_COMMENT_LENGTH_TOO_LARGE.getMsg(var3));
            break;
         }

         if (var3 > var1.length) {
            logger.warning(ErrorMessage.VORBIS_COMMENT_LENGTH_LARGE_THAN_HEADER.getMsg(var3, var1.length));
            break;
         }

         var8 = new byte[var3];
         System.arraycopy(var1, var5, var8, 0, var3);
         var3 = var5 + var3;
         VorbisCommentTagField var21 = new VorbisCommentTagField(var8);
         Logger var24 = logger;
         StringBuilder var10 = new StringBuilder();
         var10.append("Adding:");
         var10.append(var21.getId());
         var24.config(var10.toString());
         var7.addField(var21);
         var4++;
      }

      if (var2 && (var1[var5] & 1) != 1) {
         throw new CannotReadException(ErrorMessage.OGG_VORBIS_NO_FRAMING_BIT.getMsg(var1[var5] & 1));
      } else {
         return var7;
      }
   }
}

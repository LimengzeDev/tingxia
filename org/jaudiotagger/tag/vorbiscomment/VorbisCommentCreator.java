package org.jaudiotagger.tag.vorbiscomment;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.AbstractTagCreator;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;

public class VorbisCommentCreator extends AbstractTagCreator {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public ByteBuffer convert(Tag var1, int var2) throws UnsupportedEncodingException {
      IOException var10000;
      label40: {
         ByteArrayOutputStream var3;
         try {
            var3 = new ByteArrayOutputStream();
            String var4 = ((VorbisCommentTag)var1).getVendor();
            var3.write(Utils.getSizeLEInt32(Utils.getUTF8Bytes(var4).length));
            var3.write(Utils.getUTF8Bytes(var4));
            var3.write(Utils.getSizeLEInt32(var1.getFieldCount() - 1));
            var9 = var1.getFields();
         } catch (IOException var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label40;
         }

         label39:
         while (true) {
            while (true) {
               TagField var12;
               try {
                  if (!var9.hasNext()) {
                     break;
                  }

                  var12 = (TagField)var9.next();
                  if (var12.getId().equals(VorbisCommentFieldKey.VENDOR.getFieldName())) {
                     continue;
                  }
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var13 = false;
                  break label39;
               }

               try {
                  var3.write(var12.getRawContent());
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var14 = false;
                  break label39;
               }
            }

            try {
               ByteBuffer var11 = ByteBuffer.wrap(var3.toByteArray());
               ((Buffer)var11).rewind();
               return var11;
            } catch (IOException var5) {
               var10000 = var5;
               boolean var15 = false;
               break;
            }
         }
      }

      IOException var10 = var10000;
      throw new RuntimeException(var10);
   }
}

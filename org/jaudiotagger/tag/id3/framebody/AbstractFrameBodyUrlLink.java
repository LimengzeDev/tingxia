package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.logging.Logger;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public abstract class AbstractFrameBodyUrlLink extends AbstractID3v2FrameBody {
   protected AbstractFrameBodyUrlLink() {
   }

   public AbstractFrameBodyUrlLink(String var1) {
      this.setObjectValue("URLLink", var1);
   }

   protected AbstractFrameBodyUrlLink(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   protected AbstractFrameBodyUrlLink(AbstractFrameBodyUrlLink var1) {
      super(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private String encodeURL(String var1) {
      UnsupportedEncodingException var10000;
      label34: {
         String[] var3;
         StringBuffer var4;
         try {
            var3 = var1.split("(?<!/)/(?!/)", -1);
            var4 = new StringBuffer(var3[0]);
         } catch (UnsupportedEncodingException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label34;
         }

         int var2 = 1;

         while (true) {
            try {
               if (var2 >= var3.length) {
                  break;
               }

               var4.append("/");
               var4.append(URLEncoder.encode(var3[var2], "utf-8"));
            } catch (UnsupportedEncodingException var7) {
               var10000 = var7;
               boolean var11 = false;
               break label34;
            }

            var2++;
         }

         try {
            return var4.toString();
         } catch (UnsupportedEncodingException var6) {
            var10000 = var6;
            boolean var12 = false;
         }
      }

      UnsupportedEncodingException var5 = var10000;
      Logger var9 = logger;
      StringBuilder var10 = new StringBuilder();
      var10.append("Uable to url encode because utf-8 charset not available:");
      var10.append(var5.getMessage());
      var9.warning(var10.toString());
      return var1;
   }

   public String getUrlLink() {
      return (String)this.getObjectValue("URLLink");
   }

   @Override
   public String getUserFriendlyValue() {
      return this.getUrlLink();
   }

   public void setUrlLink(String var1) {
      if (var1 != null) {
         this.setObjectValue("URLLink", var1);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("URLLink", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      CharsetEncoder var3 = Charset.forName("ISO-8859-1").newEncoder();
      String var2 = this.getUrlLink();
      if (!var3.canEncode(var2)) {
         this.setUrlLink(this.encodeURL(var2));
         if (!var3.canEncode(this.getUrlLink())) {
            logger.warning(ErrorMessage.MP3_UNABLE_TO_ENCODE_URL.getMsg(var2));
            this.setUrlLink("");
         } else {
            logger.warning(ErrorMessage.MP3_URL_SAVED_ENCODED.getMsg(var2, this.getUrlLink()));
         }
      }

      super.write(var1);
   }
}

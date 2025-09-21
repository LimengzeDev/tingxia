package com.google.android.exoplayer2.metadata.icy;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class IcyDecoder extends SimpleMetadataDecoder {
   private static final Pattern METADATA_ELEMENT = Pattern.compile("(.+?)='(.*?)';", 32);
   private static final String STREAM_KEY_NAME = "streamtitle";
   private static final String STREAM_KEY_URL = "streamurl";
   private final CharsetDecoder iso88591Decoder;
   private final CharsetDecoder utf8Decoder = Charsets.UTF_8.newDecoder();

   public IcyDecoder() {
      this.iso88591Decoder = Charsets.ISO_8859_1.newDecoder();
   }

   private String decodeToString(ByteBuffer var1) {
      try {
         return this.utf8Decoder.decode(var1).toString();
      } catch (CharacterCodingException var13) {
      } finally {
         this.utf8Decoder.reset();
         ((Buffer)var1).rewind();
      }

      try {
         return this.iso88591Decoder.decode(var1).toString();
      } catch (CharacterCodingException var11) {
      } finally {
         this.iso88591Decoder.reset();
         ((Buffer)var1).rewind();
      }

      return null;
   }

   @Override
   protected Metadata decode(MetadataInputBuffer var1, ByteBuffer var2) {
      String var10 = this.decodeToString(var2);
      byte[] var7 = new byte[var2.limit()];
      var2.get(var7);
      String var12 = null;
      if (var10 == null) {
         return new Metadata(new IcyInfo(var7, null, null));
      } else {
         Matcher var8 = METADATA_ELEMENT.matcher(var10);
         String var11 = null;
         int var3 = 0;

         while (var8.find(var3)) {
            String var9 = var8.group(1);
            String var4 = var8.group(2);
            String var5 = var12;
            String var6 = var11;
            if (var9 != null) {
               var5 = Ascii.toLowerCase(var9);
               var5.hashCode();
               if (!var5.equals("streamurl")) {
                  if (!var5.equals("streamtitle")) {
                     var5 = var12;
                     var6 = var11;
                  } else {
                     var5 = var4;
                     var6 = var11;
                  }
               } else {
                  var6 = var4;
                  var5 = var12;
               }
            }

            var3 = var8.end();
            var12 = var5;
            var11 = var6;
         }

         return new Metadata(new IcyInfo(var7, var12, var11));
      }
   }
}

package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;

public final class WebvttDecoder extends SimpleSubtitleDecoder {
   private static final String COMMENT_START = "NOTE";
   private static final int EVENT_COMMENT = 1;
   private static final int EVENT_CUE = 3;
   private static final int EVENT_END_OF_FILE = 0;
   private static final int EVENT_NONE = -1;
   private static final int EVENT_STYLE_BLOCK = 2;
   private static final String STYLE_START = "STYLE";
   private final WebvttCssParser cssParser;
   private final ParsableByteArray parsableWebvttData = new ParsableByteArray();

   public WebvttDecoder() {
      super("WebvttDecoder");
      this.cssParser = new WebvttCssParser();
   }

   private static int getNextEvent(ParsableByteArray var0) {
      byte var1 = -1;
      int var2 = 0;

      while (var1 == -1) {
         var2 = var0.getPosition();
         String var3 = var0.readLine();
         if (var3 == null) {
            var1 = 0;
         } else if ("STYLE".equals(var3)) {
            var1 = 2;
         } else if (var3.startsWith("NOTE")) {
            var1 = 1;
         } else {
            var1 = 3;
         }
      }

      var0.setPosition(var2);
      return var1;
   }

   private static void skipComment(ParsableByteArray var0) {
      while (!TextUtils.isEmpty(var0.readLine())) {
      }
   }

   protected Subtitle decode(byte[] var1, int var2, boolean var3) throws SubtitleDecoderException {
      this.parsableWebvttData.reset(var1, var2);
      ArrayList var4 = new ArrayList();

      try {
         WebvttParserUtil.validateWebvttHeaderLine(this.parsableWebvttData);
      } catch (ParserException var6) {
         throw new SubtitleDecoderException(var6);
      }

      while (!TextUtils.isEmpty(this.parsableWebvttData.readLine())) {
      }

      ArrayList var7 = new ArrayList();

      while (true) {
         var2 = getNextEvent(this.parsableWebvttData);
         if (var2 == 0) {
            return new WebvttSubtitle(var7);
         }

         if (var2 == 1) {
            skipComment(this.parsableWebvttData);
         } else if (var2 == 2) {
            if (!var7.isEmpty()) {
               throw new SubtitleDecoderException("A style block was found after the first cue.");
            }

            this.parsableWebvttData.readLine();
            var4.addAll(this.cssParser.parseBlock(this.parsableWebvttData));
         } else if (var2 == 3) {
            WebvttCueInfo var5 = WebvttCueParser.parseCue(this.parsableWebvttData, var4);
            if (var5 != null) {
               var7.add(var5);
            }
         }
      }
   }
}

package com.google.android.exoplayer2.text.webvtt;

import android.text.SpannedString;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;

public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {
   private static final int BOX_HEADER_SIZE = 8;
   private static final int TYPE_payl = 1885436268;
   private static final int TYPE_sttg = 1937011815;
   private static final int TYPE_vttc = 1987343459;
   private final ParsableByteArray sampleData = new ParsableByteArray();

   public Mp4WebvttDecoder() {
      super("Mp4WebvttDecoder");
   }

   private static Cue parseVttCueBox(ParsableByteArray var0, int var1) throws SubtitleDecoderException {
      SpannedString var4 = null;
      Cue.Builder var5 = null;

      while (var1 > 0) {
         if (var1 < 8) {
            throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
         }

         int var2 = var0.readInt();
         int var3 = var0.readInt();
         var2 -= 8;
         String var6 = Util.fromUtf8Bytes(var0.getData(), var0.getPosition(), var2);
         var0.skipBytes(var2);
         var2 = var1 - 8 - var2;
         if (var3 == 1937011815) {
            var5 = WebvttCueParser.parseCueSettingsList(var6);
            var1 = var2;
         } else {
            var1 = var2;
            if (var3 == 1885436268) {
               var4 = WebvttCueParser.parseCueText(null, var6.trim(), Collections.emptyList());
               var1 = var2;
            }
         }
      }

      Cue var7 = var4;
      if (var4 == null) {
         var7 = "";
      }

      if (var5 != null) {
         var7 = var5.setText(var7).build();
      } else {
         var7 = WebvttCueParser.newCueForText(var7);
      }

      return var7;
   }

   @Override
   protected Subtitle decode(byte[] var1, int var2, boolean var3) throws SubtitleDecoderException {
      this.sampleData.reset(var1, var2);
      ArrayList var4 = new ArrayList();

      while (this.sampleData.bytesLeft() > 0) {
         if (this.sampleData.bytesLeft() < 8) {
            throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
         }

         var2 = this.sampleData.readInt();
         if (this.sampleData.readInt() == 1987343459) {
            var4.add(parseVttCueBox(this.sampleData, var2 - 8));
         } else {
            this.sampleData.skipBytes(var2 - 8);
         }
      }

      return new Mp4WebvttSubtitle(var4);
   }
}

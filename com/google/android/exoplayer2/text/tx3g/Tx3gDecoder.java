package com.google.android.exoplayer2.text.tx3g;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Charsets;
import java.util.List;

public final class Tx3gDecoder extends SimpleSubtitleDecoder {
   private static final char BOM_UTF16_BE = '\ufeff';
   private static final char BOM_UTF16_LE = '\ufffe';
   private static final int DEFAULT_COLOR = -1;
   private static final int DEFAULT_FONT_FACE = 0;
   private static final String DEFAULT_FONT_FAMILY = "sans-serif";
   private static final float DEFAULT_VERTICAL_PLACEMENT = 0.85F;
   private static final int FONT_FACE_BOLD = 1;
   private static final int FONT_FACE_ITALIC = 2;
   private static final int FONT_FACE_UNDERLINE = 4;
   private static final int SIZE_ATOM_HEADER = 8;
   private static final int SIZE_BOM_UTF16 = 2;
   private static final int SIZE_SHORT = 2;
   private static final int SIZE_STYLE_RECORD = 12;
   private static final int SPAN_PRIORITY_HIGH = 0;
   private static final int SPAN_PRIORITY_LOW = 16711680;
   private static final String TAG = "Tx3gDecoder";
   private static final String TX3G_SERIF = "Serif";
   private static final int TYPE_STYL = 1937013100;
   private static final int TYPE_TBOX = 1952608120;
   private final int calculatedVideoTrackHeight;
   private final boolean customVerticalPlacement;
   private final int defaultColorRgba;
   private final int defaultFontFace;
   private final String defaultFontFamily;
   private final float defaultVerticalPlacement;
   private final ParsableByteArray parsableByteArray = new ParsableByteArray();

   public Tx3gDecoder(List<byte[]> var1) {
      super("Tx3gDecoder");
      int var2 = var1.size();
      String var5 = "sans-serif";
      boolean var4 = true;
      if (var2 == 1 && (((byte[])var1.get(0)).length == 48 || ((byte[])var1.get(0)).length == 53)) {
         byte[] var6 = (byte[])var1.get(0);
         this.defaultFontFace = var6[24];
         this.defaultColorRgba = (var6[26] & 255) << 24 | (var6[27] & 255) << 16 | (var6[28] & 255) << 8 | var6[29] & 255;
         String var7 = var5;
         if ("Serif".equals(Util.fromUtf8Bytes(var6, 43, var6.length - 43))) {
            var7 = "serif";
         }

         this.defaultFontFamily = var7;
         var2 = var6[25] * 20;
         this.calculatedVideoTrackHeight = var2;
         if ((var6[0] & 32) == 0) {
            var4 = false;
         }

         this.customVerticalPlacement = var4;
         if (var4) {
            byte var3 = var6[10];
            this.defaultVerticalPlacement = Util.constrainValue((float)(var6[11] & 255 | (var3 & 255) << 8) / (float)var2, 0.0F, 0.95F);
         } else {
            this.defaultVerticalPlacement = 0.85F;
         }
      } else {
         this.defaultFontFace = 0;
         this.defaultColorRgba = -1;
         this.defaultFontFamily = "sans-serif";
         this.customVerticalPlacement = false;
         this.defaultVerticalPlacement = 0.85F;
         this.calculatedVideoTrackHeight = -1;
      }
   }

   private void applyStyleRecord(ParsableByteArray var1, SpannableStringBuilder var2) throws SubtitleDecoderException {
      boolean var8;
      if (var1.bytesLeft() >= 12) {
         var8 = true;
      } else {
         var8 = false;
      }

      assertTrue(var8);
      int var5 = var1.readUnsignedShort();
      int var3 = var1.readUnsignedShort();
      var1.skipBytes(2);
      int var6 = var1.readUnsignedByte();
      var1.skipBytes(1);
      int var4 = var1.readInt();
      if (var3 > var2.length()) {
         int var7 = var2.length();
         StringBuilder var9 = new StringBuilder(68);
         var9.append("Truncating styl end (");
         var9.append(var3);
         var9.append(") to cueText.length() (");
         var9.append(var7);
         var9.append(").");
         Log.w("Tx3gDecoder", var9.toString());
         var3 = var2.length();
      }

      if (var5 >= var3) {
         StringBuilder var10 = new StringBuilder(60);
         var10.append("Ignoring styl with start (");
         var10.append(var5);
         var10.append(") >= end (");
         var10.append(var3);
         var10.append(").");
         Log.w("Tx3gDecoder", var10.toString());
      } else {
         attachFontFace(var2, var6, this.defaultFontFace, var5, var3, 0);
         attachColor(var2, var4, this.defaultColorRgba, var5, var3, 0);
      }
   }

   private static void assertTrue(boolean var0) throws SubtitleDecoderException {
      if (!var0) {
         throw new SubtitleDecoderException("Unexpected subtitle format.");
      }
   }

   private static void attachColor(SpannableStringBuilder var0, int var1, int var2, int var3, int var4, int var5) {
      if (var1 != var2) {
         var0.setSpan(new ForegroundColorSpan(var1 >>> 8 | (var1 & 0xFF) << 24), var3, var4, var5 | 33);
      }
   }

   private static void attachFontFace(SpannableStringBuilder var0, int var1, int var2, int var3, int var4, int var5) {
      if (var1 != var2) {
         int var7 = var5 | 33;
         boolean var6 = true;
         boolean var9;
         if ((var1 & 1) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         boolean var10;
         if ((var1 & 2) != 0) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (var9) {
            if (var10) {
               var0.setSpan(new StyleSpan(3), var3, var4, var7);
            } else {
               var0.setSpan(new StyleSpan(1), var3, var4, var7);
            }
         } else if (var10) {
            var0.setSpan(new StyleSpan(2), var3, var4, var7);
         }

         boolean var8;
         if ((var1 & 4) != 0) {
            var8 = var6;
         } else {
            var8 = false;
         }

         if (var8) {
            var0.setSpan(new UnderlineSpan(), var3, var4, var7);
         }

         if (!var8 && !var9 && !var10) {
            var0.setSpan(new StyleSpan(0), var3, var4, var7);
         }
      }
   }

   private static void attachFontFamily(SpannableStringBuilder var0, String var1, int var2, int var3) {
      if (var1 != "sans-serif") {
         var0.setSpan(new TypefaceSpan(var1), var2, var3, 16711713);
      }
   }

   private static String readSubtitleText(ParsableByteArray var0) throws SubtitleDecoderException {
      boolean var3;
      if (var0.bytesLeft() >= 2) {
         var3 = true;
      } else {
         var3 = false;
      }

      assertTrue(var3);
      int var1 = var0.readUnsignedShort();
      if (var1 == 0) {
         return "";
      } else {
         if (var0.bytesLeft() >= 2) {
            char var2 = var0.peekChar();
            if (var2 == '\ufeff' || var2 == '\ufffe') {
               return var0.readString(var1, Charsets.UTF_16);
            }
         }

         return var0.readString(var1, Charsets.UTF_8);
      }
   }

   @Override
   protected Subtitle decode(byte[] var1, int var2, boolean var3) throws SubtitleDecoderException {
      this.parsableByteArray.reset(var1, var2);
      String var10 = readSubtitleText(this.parsableByteArray);
      if (var10.isEmpty()) {
         return Tx3gSubtitle.EMPTY;
      } else {
         SpannableStringBuilder var11 = new SpannableStringBuilder(var10);
         attachFontFace(var11, this.defaultFontFace, 0, 0, var11.length(), 16711680);
         attachColor(var11, this.defaultColorRgba, -1, 0, var11.length(), 16711680);
         attachFontFamily(var11, this.defaultFontFamily, 0, var11.length());
         float var4 = this.defaultVerticalPlacement;

         while (this.parsableByteArray.bytesLeft() >= 8) {
            int var7 = this.parsableByteArray.getPosition();
            int var6 = this.parsableByteArray.readInt();
            var2 = this.parsableByteArray.readInt();
            boolean var9 = true;
            var3 = true;
            float var5;
            if (var2 == 1937013100) {
               if (this.parsableByteArray.bytesLeft() < 2) {
                  var3 = false;
               }

               assertTrue(var3);
               int var8 = this.parsableByteArray.readUnsignedShort();
               var2 = 0;

               while (true) {
                  var5 = var4;
                  if (var2 >= var8) {
                     break;
                  }

                  this.applyStyleRecord(this.parsableByteArray, var11);
                  var2++;
               }
            } else {
               var5 = var4;
               if (var2 == 1952608120) {
                  var5 = var4;
                  if (this.customVerticalPlacement) {
                     if (this.parsableByteArray.bytesLeft() >= 2) {
                        var3 = var9;
                     } else {
                        var3 = false;
                     }

                     assertTrue(var3);
                     var5 = Util.constrainValue((float)this.parsableByteArray.readUnsignedShort() / (float)this.calculatedVideoTrackHeight, 0.0F, 0.95F);
                  }
               }
            }

            this.parsableByteArray.setPosition(var7 + var6);
            var4 = var5;
         }

         return new Tx3gSubtitle(new Cue.Builder().setText(var11).setLine(var4, 0).setLineAnchor(0).build());
      }
   }
}

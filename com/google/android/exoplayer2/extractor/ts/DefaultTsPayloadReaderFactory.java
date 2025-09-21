package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

public final class DefaultTsPayloadReaderFactory implements TsPayloadReader.Factory {
   private static final int DESCRIPTOR_TAG_CAPTION_SERVICE = 134;
   public static final int FLAG_ALLOW_NON_IDR_KEYFRAMES = 1;
   public static final int FLAG_DETECT_ACCESS_UNITS = 8;
   public static final int FLAG_ENABLE_HDMV_DTS_AUDIO_STREAMS = 64;
   public static final int FLAG_IGNORE_AAC_STREAM = 2;
   public static final int FLAG_IGNORE_H264_STREAM = 4;
   public static final int FLAG_IGNORE_SPLICE_INFO_STREAM = 16;
   public static final int FLAG_OVERRIDE_CAPTION_DESCRIPTORS = 32;
   private final List<Format> closedCaptionFormats;
   private final int flags;

   public DefaultTsPayloadReaderFactory() {
      this(0);
   }

   public DefaultTsPayloadReaderFactory(int var1) {
      this(var1, ImmutableList.of());
   }

   public DefaultTsPayloadReaderFactory(int var1, List<Format> var2) {
      this.flags = var1;
      this.closedCaptionFormats = var2;
   }

   private SeiReader buildSeiReader(TsPayloadReader.EsInfo var1) {
      return new SeiReader(this.getClosedCaptionFormats(var1));
   }

   private UserDataReader buildUserDataReader(TsPayloadReader.EsInfo var1) {
      return new UserDataReader(this.getClosedCaptionFormats(var1));
   }

   private List<Format> getClosedCaptionFormats(TsPayloadReader.EsInfo var1) {
      if (this.isSet(32)) {
         return this.closedCaptionFormats;
      } else {
         ParsableByteArray var12 = new ParsableByteArray(var1.descriptorBytes);
         Object var14 = this.closedCaptionFormats;

         while (var12.bytesLeft() > 0) {
            int var2 = var12.readUnsignedByte();
            int var6 = var12.readUnsignedByte();
            int var5 = var12.getPosition();
            if (var2 == 134) {
               ArrayList var11 = new ArrayList();
               int var7 = var12.readUnsignedByte();
               var2 = 0;

               while (true) {
                  var14 = var11;
                  if (var2 >= (var7 & 31)) {
                     break;
                  }

                  String var13 = var12.readString(3);
                  int var4 = var12.readUnsignedByte();
                  boolean var9 = true;
                  boolean var3;
                  if ((var4 & 128) != 0) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  String var15;
                  if (var3) {
                     var4 &= 63;
                     var15 = "application/cea-708";
                  } else {
                     var15 = "application/cea-608";
                     var4 = 1;
                  }

                  byte var8 = (byte)var12.readUnsignedByte();
                  var12.skipBytes(1);
                  List var10 = null;
                  if (var3) {
                     if ((var8 & 64) == 0) {
                        var9 = false;
                     }

                     var10 = CodecSpecificDataUtil.buildCea708InitializationData(var9);
                  }

                  var11.add(new Format.Builder().setSampleMimeType(var15).setLanguage(var13).setAccessibilityChannel(var4).setInitializationData(var10).build());
                  var2++;
               }
            }

            var12.setPosition(var5 + var6);
         }

         return (List<Format>)var14;
      }
   }

   private boolean isSet(int var1) {
      boolean var2;
      if ((var1 & this.flags) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public SparseArray<TsPayloadReader> createInitialPayloadReaders() {
      return new SparseArray();
   }

   @Override
   public TsPayloadReader createPayloadReader(int var1, TsPayloadReader.EsInfo var2) {
      if (var1 == 2) {
         return new PesReader(new H262Reader(this.buildUserDataReader(var2)));
      } else if (var1 == 3 || var1 == 4) {
         return new PesReader(new MpegAudioReader(var2.language));
      } else if (var1 == 21) {
         return new PesReader(new Id3Reader());
      } else {
         Object var6 = null;
         Object var3 = null;
         Object var4 = null;
         Object var5 = null;
         if (var1 == 27) {
            PesReader var10;
            if (this.isSet(4)) {
               var10 = (PesReader)var4;
            } else {
               var10 = new PesReader(new H264Reader(this.buildSeiReader(var2), this.isSet(1), this.isSet(8)));
            }

            return var10;
         } else if (var1 == 36) {
            return new PesReader(new H265Reader(this.buildSeiReader(var2)));
         } else if (var1 == 89) {
            return new PesReader(new DvbSubtitleReader(var2.dvbSubtitleInfos));
         } else if (var1 == 138) {
            return new PesReader(new DtsReader(var2.language));
         } else if (var1 == 172) {
            return new PesReader(new Ac4Reader(var2.language));
         } else if (var1 == 257) {
            return new SectionReader(new PassthroughSectionPayloadReader("application/vnd.dvb.ait"));
         } else if (var1 == 134) {
            SectionReader var9;
            if (this.isSet(16)) {
               var9 = (SectionReader)var3;
            } else {
               var9 = new SectionReader(new PassthroughSectionPayloadReader("application/x-scte35"));
            }

            return var9;
         } else if (var1 == 135) {
            return new PesReader(new Ac3Reader(var2.language));
         } else {
            switch (var1) {
               case 15:
                  PesReader var8;
                  if (this.isSet(2)) {
                     var8 = (PesReader)var6;
                  } else {
                     var8 = new PesReader(new AdtsReader(false, var2.language));
                  }

                  return var8;
               case 16:
                  return new PesReader(new H263Reader(this.buildUserDataReader(var2)));
               case 17:
                  PesReader var7;
                  if (this.isSet(2)) {
                     var7 = (PesReader)var5;
                  } else {
                     var7 = new PesReader(new LatmReader(var2.language));
                  }

                  return var7;
            }

            switch (var1) {
               case 128:
                  break;
               case 129:
                  return new PesReader(new Ac3Reader(var2.language));
               case 130:
                  if (!this.isSet(64)) {
                     return null;
                  }

                  return new PesReader(new DtsReader(var2.language));
               default:
                  return null;
            }
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}

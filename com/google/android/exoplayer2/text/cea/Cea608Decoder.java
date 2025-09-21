package com.google.android.exoplayer2.text.cea;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Layout.Alignment;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.text.SubtitleOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Cea608Decoder extends CeaDecoder {
   private static final int[] BASIC_CHARACTER_SET = new int[]{
      32,
      33,
      34,
      35,
      36,
      37,
      38,
      39,
      40,
      41,
      225,
      43,
      44,
      45,
      46,
      47,
      48,
      49,
      50,
      51,
      52,
      53,
      54,
      55,
      56,
      57,
      58,
      59,
      60,
      61,
      62,
      63,
      64,
      65,
      66,
      67,
      68,
      69,
      70,
      71,
      72,
      73,
      74,
      75,
      76,
      77,
      78,
      79,
      80,
      81,
      82,
      83,
      84,
      85,
      86,
      87,
      88,
      89,
      90,
      91,
      233,
      93,
      237,
      243,
      250,
      97,
      98,
      99,
      100,
      101,
      102,
      103,
      104,
      105,
      106,
      107,
      108,
      109,
      110,
      111,
      112,
      113,
      114,
      115,
      116,
      117,
      118,
      119,
      120,
      121,
      122,
      231,
      247,
      209,
      241,
      9632
   };
   private static final int CC_FIELD_FLAG = 1;
   private static final byte CC_IMPLICIT_DATA_HEADER = -4;
   private static final int CC_MODE_PAINT_ON = 3;
   private static final int CC_MODE_POP_ON = 2;
   private static final int CC_MODE_ROLL_UP = 1;
   private static final int CC_MODE_UNKNOWN = 0;
   private static final int CC_TYPE_FLAG = 2;
   private static final int CC_VALID_FLAG = 4;
   private static final int[] COLUMN_INDICES = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
   private static final byte CTRL_BACKSPACE = 33;
   private static final byte CTRL_CARRIAGE_RETURN = 45;
   private static final byte CTRL_DELETE_TO_END_OF_ROW = 36;
   private static final byte CTRL_END_OF_CAPTION = 47;
   private static final byte CTRL_ERASE_DISPLAYED_MEMORY = 44;
   private static final byte CTRL_ERASE_NON_DISPLAYED_MEMORY = 46;
   private static final byte CTRL_RESUME_CAPTION_LOADING = 32;
   private static final byte CTRL_RESUME_DIRECT_CAPTIONING = 41;
   private static final byte CTRL_RESUME_TEXT_DISPLAY = 43;
   private static final byte CTRL_ROLL_UP_CAPTIONS_2_ROWS = 37;
   private static final byte CTRL_ROLL_UP_CAPTIONS_3_ROWS = 38;
   private static final byte CTRL_ROLL_UP_CAPTIONS_4_ROWS = 39;
   private static final byte CTRL_TEXT_RESTART = 42;
   private static final int DEFAULT_CAPTIONS_ROW_COUNT = 4;
   public static final long MIN_DATA_CHANNEL_TIMEOUT_MS = 16000L;
   private static final int NTSC_CC_CHANNEL_1 = 0;
   private static final int NTSC_CC_CHANNEL_2 = 1;
   private static final int NTSC_CC_FIELD_1 = 0;
   private static final int NTSC_CC_FIELD_2 = 1;
   private static final boolean[] ODD_PARITY_BYTE_TABLE = new boolean[]{
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false,
      true,
      false,
      false,
      true,
      true,
      false,
      false,
      true,
      false,
      true,
      true,
      false
   };
   private static final int[] ROW_INDICES = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
   private static final int[] SPECIAL_CHARACTER_SET = new int[]{174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
   private static final int[] SPECIAL_ES_FR_CHARACTER_SET = new int[]{
      193,
      201,
      211,
      218,
      220,
      252,
      8216,
      161,
      42,
      39,
      8212,
      169,
      8480,
      8226,
      8220,
      8221,
      192,
      194,
      199,
      200,
      202,
      203,
      235,
      206,
      207,
      239,
      212,
      217,
      249,
      219,
      171,
      187
   };
   private static final int[] SPECIAL_PT_DE_CHARACTER_SET = new int[]{
      195,
      227,
      205,
      204,
      236,
      210,
      242,
      213,
      245,
      123,
      125,
      92,
      94,
      95,
      124,
      126,
      196,
      228,
      214,
      246,
      223,
      165,
      164,
      9474,
      197,
      229,
      216,
      248,
      9484,
      9488,
      9492,
      9496
   };
   private static final int[] STYLE_COLORS = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
   private static final int STYLE_ITALICS = 7;
   private static final int STYLE_UNCHANGED = 8;
   private static final String TAG = "Cea608Decoder";
   private int captionMode;
   private int captionRowCount;
   private final ParsableByteArray ccData = new ParsableByteArray();
   private final ArrayList<Cea608Decoder.CueBuilder> cueBuilders = new ArrayList<>();
   private List<Cue> cues;
   private int currentChannel;
   private Cea608Decoder.CueBuilder currentCueBuilder = new Cea608Decoder.CueBuilder(0, 4);
   private boolean isCaptionValid;
   private boolean isInCaptionService;
   private long lastCueUpdateUs;
   private List<Cue> lastCues;
   private final int packetLength;
   private byte repeatableControlCc1;
   private byte repeatableControlCc2;
   private boolean repeatableControlSet;
   private final int selectedChannel;
   private final int selectedField;
   private final long validDataChannelTimeoutUs;

   public Cea608Decoder(String var1, int var2, long var3) {
      this.currentChannel = 0;
      if (var3 > 0L) {
         var3 *= 1000L;
      } else {
         var3 = -9223372036854775807L;
      }

      this.validDataChannelTimeoutUs = var3;
      byte var5;
      if ("application/x-mp4-cea-608".equals(var1)) {
         var5 = 2;
      } else {
         var5 = 3;
      }

      this.packetLength = var5;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  Log.w("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                  this.selectedChannel = 0;
                  this.selectedField = 0;
               } else {
                  this.selectedChannel = 1;
                  this.selectedField = 1;
               }
            } else {
               this.selectedChannel = 0;
               this.selectedField = 1;
            }
         } else {
            this.selectedChannel = 1;
            this.selectedField = 0;
         }
      } else {
         this.selectedChannel = 0;
         this.selectedField = 0;
      }

      this.setCaptionMode(0);
      this.resetCueBuilders();
      this.isInCaptionService = true;
      this.lastCueUpdateUs = -9223372036854775807L;
   }

   private static char getBasicChar(byte var0) {
      return (char)BASIC_CHARACTER_SET[(var0 & 127) - 32];
   }

   private static int getChannel(byte var0) {
      return var0 >> 3 & 1;
   }

   private List<Cue> getDisplayCues() {
      int var5 = this.cueBuilders.size();
      ArrayList var8 = new ArrayList(var5);
      byte var4 = 0;
      int var1 = 2;
      int var2 = 0;

      while (var2 < var5) {
         Cue var6 = this.cueBuilders.get(var2).build(Integer.MIN_VALUE);
         var8.add(var6);
         int var3 = var1;
         if (var6 != null) {
            var3 = Math.min(var1, var6.positionAnchor);
         }

         var2++;
         var1 = var3;
      }

      ArrayList var9 = new ArrayList(var5);

      for (int var10 = var4; var10 < var5; var10++) {
         Cue var7 = (Cue)var8.get(var10);
         if (var7 != null) {
            Cue var11 = var7;
            if (var7.positionAnchor != var1) {
               var11 = (Cue)Assertions.checkNotNull(this.cueBuilders.get(var10).build(var1));
            }

            var9.add(var11);
         }
      }

      return var9;
   }

   private static char getExtendedEsFrChar(byte var0) {
      return (char)SPECIAL_ES_FR_CHARACTER_SET[var0 & 31];
   }

   private static char getExtendedPtDeChar(byte var0) {
      return (char)SPECIAL_PT_DE_CHARACTER_SET[var0 & 31];
   }

   private static char getExtendedWestEuropeanChar(byte var0, byte var1) {
      return (var0 & 1) == 0 ? getExtendedEsFrChar(var1) : getExtendedPtDeChar(var1);
   }

   private static char getSpecialNorthAmericanChar(byte var0) {
      return (char)SPECIAL_CHARACTER_SET[var0 & 15];
   }

   private void handleMidrowCtrl(byte var1) {
      this.currentCueBuilder.append(' ');
      boolean var2;
      if ((var1 & 1) == 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.currentCueBuilder.setStyle(var1 >> 1 & 7, var2);
   }

   private void handleMiscCode(byte var1) {
      if (var1 != 32) {
         if (var1 == 41) {
            this.setCaptionMode(3);
         } else {
            switch (var1) {
               case 37:
                  this.setCaptionMode(1);
                  this.setCaptionRowCount(2);
                  return;
               case 38:
                  this.setCaptionMode(1);
                  this.setCaptionRowCount(3);
                  return;
               case 39:
                  this.setCaptionMode(1);
                  this.setCaptionRowCount(4);
                  return;
               default:
                  int var2 = this.captionMode;
                  if (var2 != 0) {
                     if (var1 != 33) {
                        switch (var1) {
                           case 44:
                              this.cues = Collections.emptyList();
                              var1 = this.captionMode;
                              if (var1 == 1 || var1 == 3) {
                                 this.resetCueBuilders();
                              }
                              break;
                           case 45:
                              if (var2 == 1 && !this.currentCueBuilder.isEmpty()) {
                                 this.currentCueBuilder.rollUp();
                              }
                              break;
                           case 46:
                              this.resetCueBuilders();
                              break;
                           case 47:
                              this.cues = this.getDisplayCues();
                              this.resetCueBuilders();
                        }
                     } else {
                        this.currentCueBuilder.backspace();
                     }
                  }
            }
         }
      } else {
         this.setCaptionMode(2);
      }
   }

   private void handlePreambleAddressCode(byte var1, byte var2) {
      int var4 = ROW_INDICES[var1 & 7];
      boolean var5 = false;
      boolean var3;
      if ((var2 & 32) != 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      var1 = var4;
      if (var3) {
         var1 = var4 + 1;
      }

      if (var1 != this.currentCueBuilder.row) {
         if (this.captionMode != 1 && !this.currentCueBuilder.isEmpty()) {
            Cea608Decoder.CueBuilder var6 = new Cea608Decoder.CueBuilder(this.captionMode, this.captionRowCount);
            this.currentCueBuilder = var6;
            this.cueBuilders.add(var6);
         }

         this.currentCueBuilder.row = var1;
      }

      boolean var8;
      if ((var2 & 16) == 16) {
         var8 = true;
      } else {
         var8 = false;
      }

      if ((var2 & 1) == 1) {
         var5 = true;
      }

      var3 = var2 >> 1 & 7;
      Cea608Decoder.CueBuilder var11 = this.currentCueBuilder;
      if (var8) {
         var2 = 8;
      } else {
         var2 = var3;
      }

      var11.setStyle(var2, var5);
      if (var8) {
         this.currentCueBuilder.indent = COLUMN_INDICES[var3];
      }
   }

   private static boolean isCtrlCode(byte var0) {
      boolean var1;
      if ((var0 & 224) == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isExtendedWestEuropeanChar(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 246) == 18 && (var1 & 224) == 32) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isMidrowCtrlCode(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 247) == 17 && (var1 & 240) == 32) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isMiscCode(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 246) == 20 && (var1 & 240) == 32) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isPreambleAddressCode(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 240) == 16 && (var1 & 192) == 64) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isRepeatable(byte var0) {
      boolean var1;
      if ((var0 & 240) == 16) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isRepeatedCommand(boolean var1, byte var2, byte var3) {
      if (var1 && isRepeatable(var2)) {
         if (this.repeatableControlSet && this.repeatableControlCc1 == var2 && this.repeatableControlCc2 == var3) {
            this.repeatableControlSet = false;
            return true;
         }

         this.repeatableControlSet = true;
         this.repeatableControlCc1 = var2;
         this.repeatableControlCc2 = var3;
      } else {
         this.repeatableControlSet = false;
      }

      return false;
   }

   private static boolean isServiceSwitchCommand(byte var0) {
      boolean var1;
      if ((var0 & 247) == 20) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isSpecialNorthAmericanChar(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 247) == 17 && (var1 & 240) == 48) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isTabCtrlCode(byte var0, byte var1) {
      boolean var2;
      if ((var0 & 247) == 23 && var1 >= 33 && var1 <= 35) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isXdsControlCode(byte var0) {
      boolean var1 = true;
      if (1 > var0 || var0 > 15) {
         var1 = false;
      }

      return var1;
   }

   private void maybeUpdateIsInCaptionService(byte var1, byte var2) {
      if (isXdsControlCode(var1)) {
         this.isInCaptionService = false;
      } else if (isServiceSwitchCommand(var1)) {
         if (var2 != 32 && var2 != 47) {
            switch (var2) {
               case 37:
               case 38:
               case 39:
                  break;
               default:
                  switch (var2) {
                     case 41:
                        break;
                     case 42:
                     case 43:
                        this.isInCaptionService = false;
                        return;
                     default:
                        return;
                  }
            }
         }

         this.isInCaptionService = true;
      }
   }

   private void resetCueBuilders() {
      this.currentCueBuilder.reset(this.captionMode);
      this.cueBuilders.clear();
      this.cueBuilders.add(this.currentCueBuilder);
   }

   private void setCaptionMode(int var1) {
      int var2 = this.captionMode;
      if (var2 != var1) {
         this.captionMode = var1;
         if (var1 == 3) {
            for (int var3 = 0; var3 < this.cueBuilders.size(); var3++) {
               this.cueBuilders.get(var3).setCaptionMode(var1);
            }
         } else {
            this.resetCueBuilders();
            if (var2 == 3 || var1 == 1 || var1 == 0) {
               this.cues = Collections.emptyList();
            }
         }
      }
   }

   private void setCaptionRowCount(int var1) {
      this.captionRowCount = var1;
      this.currentCueBuilder.setCaptionRowCount(var1);
   }

   private boolean shouldClearStuckCaptions() {
      long var3 = this.validDataChannelTimeoutUs;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != -9223372036854775807L) {
         if (this.lastCueUpdateUs == -9223372036854775807L) {
            var1 = var2;
         } else {
            var1 = var2;
            if (this.getPositionUs() - this.lastCueUpdateUs >= this.validDataChannelTimeoutUs) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   private boolean updateAndVerifyCurrentChannel(byte var1) {
      if (isCtrlCode(var1)) {
         this.currentChannel = getChannel(var1);
      }

      boolean var2;
      if (this.currentChannel == this.selectedChannel) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   protected Subtitle createSubtitle() {
      List var1 = this.cues;
      this.lastCues = var1;
      return new CeaSubtitle((List<Cue>)Assertions.checkNotNull(var1));
   }

   @Override
   protected void decode(SubtitleInputBuffer var1) {
      ByteBuffer var10 = (ByteBuffer)Assertions.checkNotNull(var1.data);
      this.ccData.reset(var10.array(), var10.limit());
      int var4 = 0;

      while (true) {
         int var5 = this.ccData.bytesLeft();
         int var6 = this.packetLength;
         if (var5 < var6) {
            if (var4) {
               var4 = this.captionMode;
               if (var4 == 1 || var4 == 3) {
                  this.cues = this.getDisplayCues();
                  this.lastCueUpdateUs = this.getPositionUs();
               }
            }

            return;
         }

         byte var13;
         if (var6 == 2) {
            var13 = -4;
         } else {
            var13 = (byte)this.ccData.readUnsignedByte();
         }

         var6 = this.ccData.readUnsignedByte();
         int var7 = this.ccData.readUnsignedByte();
         if ((var13 & 2) == 0 && (var13 & 1) == this.selectedField) {
            byte var3 = (byte)(var6 & 127);
            byte var2 = (byte)(var7 & 127);
            if (var3 != 0 || var2 != 0) {
               boolean var8;
               boolean var9;
               label90: {
                  var9 = this.isCaptionValid;
                  if ((var13 & 4) == 4) {
                     boolean[] var11 = ODD_PARITY_BYTE_TABLE;
                     if (var11[var6] && var11[var7]) {
                        var8 = true;
                        break label90;
                     }
                  }

                  var8 = false;
               }

               this.isCaptionValid = var8;
               if (!this.isRepeatedCommand(var8, var3, var2)) {
                  if (!this.isCaptionValid) {
                     if (!var9) {
                        continue;
                     }

                     this.resetCueBuilders();
                  } else {
                     this.maybeUpdateIsInCaptionService(var3, var2);
                     if (!this.isInCaptionService || !this.updateAndVerifyCurrentChannel(var3)) {
                        continue;
                     }

                     if (isCtrlCode(var3)) {
                        if (isSpecialNorthAmericanChar(var3, var2)) {
                           this.currentCueBuilder.append(getSpecialNorthAmericanChar(var2));
                        } else if (isExtendedWestEuropeanChar(var3, var2)) {
                           this.currentCueBuilder.backspace();
                           this.currentCueBuilder.append(getExtendedWestEuropeanChar(var3, var2));
                        } else if (isMidrowCtrlCode(var3, var2)) {
                           this.handleMidrowCtrl(var2);
                        } else if (isPreambleAddressCode(var3, var2)) {
                           this.handlePreambleAddressCode(var3, var2);
                        } else if (isTabCtrlCode(var3, var2)) {
                           this.currentCueBuilder.tabOffset = var2 - 32;
                        } else if (isMiscCode(var3, var2)) {
                           this.handleMiscCode(var2);
                        }
                     } else {
                        this.currentCueBuilder.append(getBasicChar(var3));
                        if ((var2 & 224) != 0) {
                           this.currentCueBuilder.append(getBasicChar(var2));
                        }
                     }
                  }

                  var4 = 1;
               }
            }
         }
      }
   }

   @Override
   public SubtitleOutputBuffer dequeueOutputBuffer() throws SubtitleDecoderException {
      SubtitleOutputBuffer var1 = super.dequeueOutputBuffer();
      if (var1 != null) {
         return var1;
      } else {
         if (this.shouldClearStuckCaptions()) {
            var1 = this.getAvailableOutputBuffer();
            if (var1 != null) {
               this.cues = Collections.emptyList();
               this.lastCueUpdateUs = -9223372036854775807L;
               Subtitle var2 = this.createSubtitle();
               var1.setContent(this.getPositionUs(), var2, Long.MAX_VALUE);
               return var1;
            }
         }

         return null;
      }
   }

   @Override
   public void flush() {
      super.flush();
      this.cues = null;
      this.lastCues = null;
      this.setCaptionMode(0);
      this.setCaptionRowCount(4);
      this.resetCueBuilders();
      this.isCaptionValid = false;
      this.repeatableControlSet = false;
      this.repeatableControlCc1 = 0;
      this.repeatableControlCc2 = 0;
      this.currentChannel = 0;
      this.isInCaptionService = true;
      this.lastCueUpdateUs = -9223372036854775807L;
   }

   @Override
   public String getName() {
      return "Cea608Decoder";
   }

   @Override
   protected boolean isNewSubtitleDataAvailable() {
      boolean var1;
      if (this.cues != this.lastCues) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void release() {
   }

   private static final class CueBuilder {
      private static final int BASE_ROW = 15;
      private static final int SCREEN_CHARWIDTH = 32;
      private int captionMode;
      private int captionRowCount;
      private final StringBuilder captionStringBuilder;
      private final List<Cea608Decoder.CueBuilder.CueStyle> cueStyles = new ArrayList<>();
      private int indent;
      private final List<SpannableString> rolledUpCaptions = new ArrayList<>();
      private int row;
      private int tabOffset;

      public CueBuilder(int var1, int var2) {
         this.captionStringBuilder = new StringBuilder();
         this.reset(var1);
         this.captionRowCount = var2;
      }

      private SpannableString buildCurrentLine() {
         SpannableStringBuilder var17 = new SpannableStringBuilder(this.captionStringBuilder);
         int var13 = var17.length();
         int var11 = 0;
         int var9 = -1;
         int var8 = -1;
         int var7 = 0;
         int var6 = -1;
         int var2 = -1;
         boolean var12 = false;

         while (var11 < this.cueStyles.size()) {
            Cea608Decoder.CueBuilder.CueStyle var16 = this.cueStyles.get(var11);
            boolean var15 = var16.underline;
            int var3 = var16.style;
            int var1 = var2;
            boolean var10 = var12;
            if (var3 != 8) {
               boolean var18;
               if (var3 == 7) {
                  var18 = true;
               } else {
                  var18 = false;
               }

               if (var3 != 7) {
                  var2 = Cea608Decoder.STYLE_COLORS[var3];
               }

               var10 = var18;
               var1 = var2;
            }

            var3 = var16.start;
            int var14 = var11 + 1;
            if (var14 < this.cueStyles.size()) {
               var2 = this.cueStyles.get(var14).start;
            } else {
               var2 = var13;
            }

            if (var3 == var2) {
               var11 = var14;
               var2 = var1;
               var12 = var10;
            } else {
               int var4;
               if (var9 != -1 && !var15) {
                  setUnderlineSpan(var17, var9, var3);
                  var4 = -1;
               } else {
                  var4 = var9;
                  if (var9 == -1) {
                     var4 = var9;
                     if (var15) {
                        var4 = var3;
                     }
                  }
               }

               int var5;
               if (var8 != -1 && !var10) {
                  setItalicSpan(var17, var8, var3);
                  var5 = -1;
               } else {
                  var5 = var8;
                  if (var8 == -1) {
                     var5 = var8;
                     if (var10) {
                        var5 = var3;
                     }
                  }
               }

               var11 = var14;
               var9 = var4;
               var8 = var5;
               var2 = var1;
               var12 = var10;
               if (var1 != var6) {
                  setColorSpan(var17, var7, var3, var6);
                  var6 = var1;
                  var11 = var14;
                  var9 = var4;
                  var8 = var5;
                  var7 = var3;
                  var2 = var1;
                  var12 = var10;
               }
            }
         }

         if (var9 != -1 && var9 != var13) {
            setUnderlineSpan(var17, var9, var13);
         }

         if (var8 != -1 && var8 != var13) {
            setItalicSpan(var17, var8, var13);
         }

         if (var7 != var13) {
            setColorSpan(var17, var7, var13, var6);
         }

         return new SpannableString(var17);
      }

      private static void setColorSpan(SpannableStringBuilder var0, int var1, int var2, int var3) {
         if (var3 != -1) {
            var0.setSpan(new ForegroundColorSpan(var3), var1, var2, 33);
         }
      }

      private static void setItalicSpan(SpannableStringBuilder var0, int var1, int var2) {
         var0.setSpan(new StyleSpan(2), var1, var2, 33);
      }

      private static void setUnderlineSpan(SpannableStringBuilder var0, int var1, int var2) {
         var0.setSpan(new UnderlineSpan(), var1, var2, 33);
      }

      public void append(char var1) {
         if (this.captionStringBuilder.length() < 32) {
            this.captionStringBuilder.append(var1);
         }
      }

      public void backspace() {
         int var2 = this.captionStringBuilder.length();
         if (var2 > 0) {
            this.captionStringBuilder.delete(var2 - 1, var2);

            for (int var1 = this.cueStyles.size() - 1; var1 >= 0; var1--) {
               Cea608Decoder.CueBuilder.CueStyle var3 = this.cueStyles.get(var1);
               if (var3.start != var2) {
                  break;
               }

               var3.start--;
            }
         }
      }

      public Cue build(int var1) {
         int var4 = this.indent + this.tabOffset;
         int var5 = 32 - var4;
         SpannableStringBuilder var6 = new SpannableStringBuilder();

         for (int var3 = 0; var3 < this.rolledUpCaptions.size(); var3++) {
            var6.append(Util.truncateAscii((CharSequence)this.rolledUpCaptions.get(var3), var5));
            var6.append('\n');
         }

         var6.append(Util.truncateAscii(this.buildCurrentLine(), var5));
         if (var6.length() == 0) {
            return null;
         } else {
            int var7 = var5 - var6.length();
            var5 = var4 - var7;
            if (var1 == Integer.MIN_VALUE) {
               if (this.captionMode != 2 || Math.abs(var5) >= 3 && var7 >= 0) {
                  if (this.captionMode == 2 && var5 > 0) {
                     var1 = 2;
                  } else {
                     var1 = 0;
                  }
               } else {
                  var1 = 1;
               }
            }

            float var2;
            if (var1 != 1) {
               if (var1 != 2) {
                  var7 = var4;
               } else {
                  var7 = 32 - var7;
               }

               var2 = (float)var7 / 32.0F * 0.8F + 0.1F;
            } else {
               var2 = 0.5F;
            }

            var4 = this.row;
            if (var4 > 7) {
               var7 = var4 - 15 - 2;
            } else {
               var7 = var4;
               if (this.captionMode == 1) {
                  var7 = var4 - (this.captionRowCount - 1);
               }
            }

            return new Cue.Builder()
               .setText(var6)
               .setTextAlignment(Alignment.ALIGN_NORMAL)
               .setLine((float)var7, 1)
               .setPosition(var2)
               .setPositionAnchor(var1)
               .build();
         }
      }

      public boolean isEmpty() {
         boolean var1;
         if (this.cueStyles.isEmpty() && this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void reset(int var1) {
         this.captionMode = var1;
         this.cueStyles.clear();
         this.rolledUpCaptions.clear();
         this.captionStringBuilder.setLength(0);
         this.row = 15;
         this.indent = 0;
         this.tabOffset = 0;
      }

      public void rollUp() {
         this.rolledUpCaptions.add(this.buildCurrentLine());
         this.captionStringBuilder.setLength(0);
         this.cueStyles.clear();
         int var1 = Math.min(this.captionRowCount, this.row);

         while (this.rolledUpCaptions.size() >= var1) {
            this.rolledUpCaptions.remove(0);
         }
      }

      public void setCaptionMode(int var1) {
         this.captionMode = var1;
      }

      public void setCaptionRowCount(int var1) {
         this.captionRowCount = var1;
      }

      public void setStyle(int var1, boolean var2) {
         this.cueStyles.add(new Cea608Decoder.CueBuilder.CueStyle(var1, var2, this.captionStringBuilder.length()));
      }

      private static class CueStyle {
         public int start;
         public final int style;
         public final boolean underline;

         public CueStyle(int var1, boolean var2, int var3) {
            this.style = var1;
            this.underline = var2;
            this.start = var3;
         }
      }
   }
}

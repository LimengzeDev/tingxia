package com.google.android.exoplayer2.text.cea;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Layout.Alignment;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleInputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class Cea708Decoder extends CeaDecoder {
   private static final int CC_VALID_FLAG = 4;
   private static final int CHARACTER_BIG_CARONS = 42;
   private static final int CHARACTER_BIG_OE = 44;
   private static final int CHARACTER_BOLD_BULLET = 53;
   private static final int CHARACTER_CLOSE_DOUBLE_QUOTE = 52;
   private static final int CHARACTER_CLOSE_SINGLE_QUOTE = 50;
   private static final int CHARACTER_DIAERESIS_Y = 63;
   private static final int CHARACTER_ELLIPSIS = 37;
   private static final int CHARACTER_FIVE_EIGHTHS = 120;
   private static final int CHARACTER_HORIZONTAL_BORDER = 125;
   private static final int CHARACTER_LOWER_LEFT_BORDER = 124;
   private static final int CHARACTER_LOWER_RIGHT_BORDER = 126;
   private static final int CHARACTER_MN = 127;
   private static final int CHARACTER_NBTSP = 33;
   private static final int CHARACTER_ONE_EIGHTH = 118;
   private static final int CHARACTER_OPEN_DOUBLE_QUOTE = 51;
   private static final int CHARACTER_OPEN_SINGLE_QUOTE = 49;
   private static final int CHARACTER_SEVEN_EIGHTHS = 121;
   private static final int CHARACTER_SM = 61;
   private static final int CHARACTER_SMALL_CARONS = 58;
   private static final int CHARACTER_SMALL_OE = 60;
   private static final int CHARACTER_SOLID_BLOCK = 48;
   private static final int CHARACTER_THREE_EIGHTHS = 119;
   private static final int CHARACTER_TM = 57;
   private static final int CHARACTER_TSP = 32;
   private static final int CHARACTER_UPPER_LEFT_BORDER = 127;
   private static final int CHARACTER_UPPER_RIGHT_BORDER = 123;
   private static final int CHARACTER_VERTICAL_BORDER = 122;
   private static final int COMMAND_BS = 8;
   private static final int COMMAND_CLW = 136;
   private static final int COMMAND_CR = 13;
   private static final int COMMAND_CW0 = 128;
   private static final int COMMAND_CW1 = 129;
   private static final int COMMAND_CW2 = 130;
   private static final int COMMAND_CW3 = 131;
   private static final int COMMAND_CW4 = 132;
   private static final int COMMAND_CW5 = 133;
   private static final int COMMAND_CW6 = 134;
   private static final int COMMAND_CW7 = 135;
   private static final int COMMAND_DF0 = 152;
   private static final int COMMAND_DF1 = 153;
   private static final int COMMAND_DF2 = 154;
   private static final int COMMAND_DF3 = 155;
   private static final int COMMAND_DF4 = 156;
   private static final int COMMAND_DF5 = 157;
   private static final int COMMAND_DF6 = 158;
   private static final int COMMAND_DF7 = 159;
   private static final int COMMAND_DLC = 142;
   private static final int COMMAND_DLW = 140;
   private static final int COMMAND_DLY = 141;
   private static final int COMMAND_DSW = 137;
   private static final int COMMAND_ETX = 3;
   private static final int COMMAND_EXT1 = 16;
   private static final int COMMAND_EXT1_END = 23;
   private static final int COMMAND_EXT1_START = 17;
   private static final int COMMAND_FF = 12;
   private static final int COMMAND_HCR = 14;
   private static final int COMMAND_HDW = 138;
   private static final int COMMAND_NUL = 0;
   private static final int COMMAND_P16_END = 31;
   private static final int COMMAND_P16_START = 24;
   private static final int COMMAND_RST = 143;
   private static final int COMMAND_SPA = 144;
   private static final int COMMAND_SPC = 145;
   private static final int COMMAND_SPL = 146;
   private static final int COMMAND_SWA = 151;
   private static final int COMMAND_TGW = 139;
   private static final int DTVCC_PACKET_DATA = 2;
   private static final int DTVCC_PACKET_START = 3;
   private static final int GROUP_C0_END = 31;
   private static final int GROUP_C1_END = 159;
   private static final int GROUP_C2_END = 31;
   private static final int GROUP_C3_END = 159;
   private static final int GROUP_G0_END = 127;
   private static final int GROUP_G1_END = 255;
   private static final int GROUP_G2_END = 127;
   private static final int GROUP_G3_END = 255;
   private static final int NUM_WINDOWS = 8;
   private static final String TAG = "Cea708Decoder";
   private final ParsableByteArray ccData = new ParsableByteArray();
   private final Cea708Decoder.CueInfoBuilder[] cueInfoBuilders;
   private List<Cue> cues;
   private Cea708Decoder.CueInfoBuilder currentCueInfoBuilder;
   private Cea708Decoder.DtvCcPacket currentDtvCcPacket;
   private int currentWindow;
   private final boolean isWideAspectRatio;
   private List<Cue> lastCues;
   private int previousSequenceNumber;
   private final int selectedServiceNumber;
   private final ParsableBitArray serviceBlockPacket = new ParsableBitArray();

   public Cea708Decoder(int var1, List<byte[]> var2) {
      this.previousSequenceNumber = -1;
      boolean var4 = true;
      int var3 = var1;
      if (var1 == -1) {
         var3 = 1;
      }

      this.selectedServiceNumber = var3;
      if (var2 == null || !CodecSpecificDataUtil.parseCea708InitializationData(var2)) {
         var4 = false;
      }

      this.isWideAspectRatio = var4;
      this.cueInfoBuilders = new Cea708Decoder.CueInfoBuilder[8];

      for (int var5 = 0; var5 < 8; var5++) {
         this.cueInfoBuilders[var5] = new Cea708Decoder.CueInfoBuilder();
      }

      this.currentCueInfoBuilder = this.cueInfoBuilders[0];
   }

   private void finalizeCurrentPacket() {
      if (this.currentDtvCcPacket != null) {
         this.processCurrentPacket();
         this.currentDtvCcPacket = null;
      }
   }

   private List<Cue> getDisplayCues() {
      ArrayList var3 = new ArrayList();
      byte var2 = 0;

      for (int var1 = 0; var1 < 8; var1++) {
         if (!this.cueInfoBuilders[var1].isEmpty() && this.cueInfoBuilders[var1].isVisible()) {
            Cea708Decoder.Cea708CueInfo var4 = this.cueInfoBuilders[var1].build();
            if (var4 != null) {
               var3.add(var4);
            }
         }
      }

      Collections.sort(var3, Cea708Decoder.Cea708CueInfo.LEAST_IMPORTANT_FIRST);
      ArrayList var6 = new ArrayList(var3.size());

      for (int var5 = var2; var5 < var3.size(); var5++) {
         var6.add(((Cea708Decoder.Cea708CueInfo)var3.get(var5)).cue);
      }

      return Collections.unmodifiableList(var6);
   }

   private void handleC0Command(int var1) {
      if (var1 != 0) {
         if (var1 != 3) {
            if (var1 != 8) {
               switch (var1) {
                  case 12:
                     this.resetCueBuilders();
                     break;
                  case 13:
                     this.currentCueInfoBuilder.append('\n');
                  case 14:
                     break;
                  default:
                     if (var1 >= 17 && var1 <= 23) {
                        StringBuilder var4 = new StringBuilder(55);
                        var4.append("Currently unsupported COMMAND_EXT1 Command: ");
                        var4.append(var1);
                        Log.w("Cea708Decoder", var4.toString());
                        this.serviceBlockPacket.skipBits(8);
                     } else if (var1 >= 24 && var1 <= 31) {
                        StringBuilder var3 = new StringBuilder(54);
                        var3.append("Currently unsupported COMMAND_P16 Command: ");
                        var3.append(var1);
                        Log.w("Cea708Decoder", var3.toString());
                        this.serviceBlockPacket.skipBits(16);
                     } else {
                        StringBuilder var2 = new StringBuilder(31);
                        var2.append("Invalid C0 command: ");
                        var2.append(var1);
                        Log.w("Cea708Decoder", var2.toString());
                     }
               }
            } else {
               this.currentCueInfoBuilder.backspace();
            }
         } else {
            this.cues = this.getDisplayCues();
         }
      }
   }

   private void handleC1Command(int var1) {
      int var3 = 1;
      int var4 = 1;
      int var2 = 1;
      switch (var1) {
         case 128:
         case 129:
         case 130:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
            var1 -= 128;
            if (this.currentWindow != var1) {
               this.currentWindow = var1;
               this.currentCueInfoBuilder = this.cueInfoBuilders[var1];
            }
            break;
         case 136:
            while (var4 <= 8) {
               if (this.serviceBlockPacket.readBit()) {
                  this.cueInfoBuilders[8 - var4].clear();
               }

               var4++;
            }
            break;
         case 137:
            for (int var8 = 1; var8 <= 8; var8++) {
               if (this.serviceBlockPacket.readBit()) {
                  this.cueInfoBuilders[8 - var8].setVisibility(true);
               }
            }
            break;
         case 138:
            while (var3 <= 8) {
               if (this.serviceBlockPacket.readBit()) {
                  this.cueInfoBuilders[8 - var3].setVisibility(false);
               }

               var3++;
            }
            break;
         case 139:
            for (int var7 = 1; var7 <= 8; var7++) {
               if (this.serviceBlockPacket.readBit()) {
                  Cea708Decoder.CueInfoBuilder var10 = this.cueInfoBuilders[8 - var7];
                  var10.setVisibility(var10.isVisible() ^ true);
               }
            }
            break;
         case 140:
            while (var2 <= 8) {
               if (this.serviceBlockPacket.readBit()) {
                  this.cueInfoBuilders[8 - var2].reset();
               }

               var2++;
            }
            break;
         case 141:
            this.serviceBlockPacket.skipBits(8);
         case 142:
            break;
         case 143:
            this.resetCueBuilders();
            break;
         case 144:
            if (!this.currentCueInfoBuilder.isDefined()) {
               this.serviceBlockPacket.skipBits(16);
            } else {
               this.handleSetPenAttributes();
            }
            break;
         case 145:
            if (!this.currentCueInfoBuilder.isDefined()) {
               this.serviceBlockPacket.skipBits(24);
            } else {
               this.handleSetPenColor();
            }
            break;
         case 146:
            if (!this.currentCueInfoBuilder.isDefined()) {
               this.serviceBlockPacket.skipBits(16);
            } else {
               this.handleSetPenLocation();
            }
            break;
         case 147:
         case 148:
         case 149:
         case 150:
         default:
            StringBuilder var5 = new StringBuilder(31);
            var5.append("Invalid C1 command: ");
            var5.append(var1);
            Log.w("Cea708Decoder", var5.toString());
            break;
         case 151:
            if (!this.currentCueInfoBuilder.isDefined()) {
               this.serviceBlockPacket.skipBits(32);
            } else {
               this.handleSetWindowAttributes();
            }
            break;
         case 152:
         case 153:
         case 154:
         case 155:
         case 156:
         case 157:
         case 158:
         case 159:
            var1 -= 152;
            this.handleDefineWindow(var1);
            if (this.currentWindow != var1) {
               this.currentWindow = var1;
               this.currentCueInfoBuilder = this.cueInfoBuilders[var1];
            }
      }
   }

   private void handleC2Command(int var1) {
      if (var1 > 7) {
         if (var1 <= 15) {
            this.serviceBlockPacket.skipBits(8);
         } else if (var1 <= 23) {
            this.serviceBlockPacket.skipBits(16);
         } else if (var1 <= 31) {
            this.serviceBlockPacket.skipBits(24);
         }
      }
   }

   private void handleC3Command(int var1) {
      if (var1 <= 135) {
         this.serviceBlockPacket.skipBits(32);
      } else if (var1 <= 143) {
         this.serviceBlockPacket.skipBits(40);
      } else if (var1 <= 159) {
         this.serviceBlockPacket.skipBits(2);
         var1 = this.serviceBlockPacket.readBits(6);
         this.serviceBlockPacket.skipBits(var1 * 8);
      }
   }

   private void handleDefineWindow(int var1) {
      Cea708Decoder.CueInfoBuilder var11 = this.cueInfoBuilders[var1];
      this.serviceBlockPacket.skipBits(2);
      boolean var9 = this.serviceBlockPacket.readBit();
      boolean var8 = this.serviceBlockPacket.readBit();
      boolean var10 = this.serviceBlockPacket.readBit();
      int var2 = this.serviceBlockPacket.readBits(3);
      boolean var7 = this.serviceBlockPacket.readBit();
      var1 = this.serviceBlockPacket.readBits(7);
      int var3 = this.serviceBlockPacket.readBits(8);
      int var4 = this.serviceBlockPacket.readBits(4);
      int var6 = this.serviceBlockPacket.readBits(4);
      this.serviceBlockPacket.skipBits(2);
      int var5 = this.serviceBlockPacket.readBits(6);
      this.serviceBlockPacket.skipBits(2);
      var11.defineWindow(var9, var8, var10, var2, var7, var1, var3, var6, var5, var4, this.serviceBlockPacket.readBits(3), this.serviceBlockPacket.readBits(3));
   }

   private void handleG0Character(int var1) {
      if (var1 == 127) {
         this.currentCueInfoBuilder.append('♫');
      } else {
         this.currentCueInfoBuilder.append((char)(var1 & 0xFF));
      }
   }

   private void handleG1Character(int var1) {
      this.currentCueInfoBuilder.append((char)(var1 & 0xFF));
   }

   private void handleG2Character(int var1) {
      if (var1 != 32) {
         if (var1 != 33) {
            if (var1 != 37) {
               if (var1 != 42) {
                  if (var1 != 44) {
                     if (var1 != 63) {
                        if (var1 != 57) {
                           if (var1 != 58) {
                              if (var1 != 60) {
                                 if (var1 != 61) {
                                    switch (var1) {
                                       case 48:
                                          this.currentCueInfoBuilder.append('█');
                                          break;
                                       case 49:
                                          this.currentCueInfoBuilder.append('‘');
                                          break;
                                       case 50:
                                          this.currentCueInfoBuilder.append('’');
                                          break;
                                       case 51:
                                          this.currentCueInfoBuilder.append('“');
                                          break;
                                       case 52:
                                          this.currentCueInfoBuilder.append('”');
                                          break;
                                       case 53:
                                          this.currentCueInfoBuilder.append('•');
                                          break;
                                       default:
                                          switch (var1) {
                                             case 118:
                                                this.currentCueInfoBuilder.append('⅛');
                                                break;
                                             case 119:
                                                this.currentCueInfoBuilder.append('⅜');
                                                break;
                                             case 120:
                                                this.currentCueInfoBuilder.append('⅝');
                                                break;
                                             case 121:
                                                this.currentCueInfoBuilder.append('⅞');
                                                break;
                                             case 122:
                                                this.currentCueInfoBuilder.append('│');
                                                break;
                                             case 123:
                                                this.currentCueInfoBuilder.append('┐');
                                                break;
                                             case 124:
                                                this.currentCueInfoBuilder.append('└');
                                                break;
                                             case 125:
                                                this.currentCueInfoBuilder.append('─');
                                                break;
                                             case 126:
                                                this.currentCueInfoBuilder.append('┘');
                                                break;
                                             case 127:
                                                this.currentCueInfoBuilder.append('┌');
                                                break;
                                             default:
                                                StringBuilder var2 = new StringBuilder(33);
                                                var2.append("Invalid G2 character: ");
                                                var2.append(var1);
                                                Log.w("Cea708Decoder", var2.toString());
                                          }
                                    }
                                 } else {
                                    this.currentCueInfoBuilder.append('℠');
                                 }
                              } else {
                                 this.currentCueInfoBuilder.append('œ');
                              }
                           } else {
                              this.currentCueInfoBuilder.append('š');
                           }
                        } else {
                           this.currentCueInfoBuilder.append('™');
                        }
                     } else {
                        this.currentCueInfoBuilder.append('Ÿ');
                     }
                  } else {
                     this.currentCueInfoBuilder.append('Œ');
                  }
               } else {
                  this.currentCueInfoBuilder.append('Š');
               }
            } else {
               this.currentCueInfoBuilder.append('…');
            }
         } else {
            this.currentCueInfoBuilder.append(' ');
         }
      } else {
         this.currentCueInfoBuilder.append(' ');
      }
   }

   private void handleG3Character(int var1) {
      if (var1 == 160) {
         this.currentCueInfoBuilder.append('㏄');
      } else {
         StringBuilder var2 = new StringBuilder(33);
         var2.append("Invalid G3 character: ");
         var2.append(var1);
         Log.w("Cea708Decoder", var2.toString());
         this.currentCueInfoBuilder.append('_');
      }
   }

   private void handleSetPenAttributes() {
      int var1 = this.serviceBlockPacket.readBits(4);
      int var2 = this.serviceBlockPacket.readBits(2);
      int var4 = this.serviceBlockPacket.readBits(2);
      boolean var6 = this.serviceBlockPacket.readBit();
      boolean var7 = this.serviceBlockPacket.readBit();
      int var3 = this.serviceBlockPacket.readBits(3);
      int var5 = this.serviceBlockPacket.readBits(3);
      this.currentCueInfoBuilder.setPenAttributes(var1, var2, var4, var6, var7, var3, var5);
   }

   private void handleSetPenColor() {
      int var1 = this.serviceBlockPacket.readBits(2);
      var1 = Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(
         this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), var1
      );
      int var2 = this.serviceBlockPacket.readBits(2);
      int var3 = Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(
         this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), var2
      );
      this.serviceBlockPacket.skipBits(2);
      var2 = Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(
         this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2)
      );
      this.currentCueInfoBuilder.setPenColor(var1, var3, var2);
   }

   private void handleSetPenLocation() {
      this.serviceBlockPacket.skipBits(4);
      int var2 = this.serviceBlockPacket.readBits(4);
      this.serviceBlockPacket.skipBits(2);
      int var1 = this.serviceBlockPacket.readBits(6);
      this.currentCueInfoBuilder.setPenLocation(var2, var1);
   }

   private void handleSetWindowAttributes() {
      int var1 = this.serviceBlockPacket.readBits(2);
      int var4 = Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(
         this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), var1
      );
      int var2 = this.serviceBlockPacket.readBits(2);
      int var3 = Cea708Decoder.CueInfoBuilder.getArgbColorFromCeaColor(
         this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2), this.serviceBlockPacket.readBits(2)
      );
      var1 = var2;
      if (this.serviceBlockPacket.readBit()) {
         var1 = var2 | 4;
      }

      boolean var7 = this.serviceBlockPacket.readBit();
      int var5 = this.serviceBlockPacket.readBits(2);
      int var6 = this.serviceBlockPacket.readBits(2);
      var2 = this.serviceBlockPacket.readBits(2);
      this.serviceBlockPacket.skipBits(8);
      this.currentCueInfoBuilder.setWindowAttributes(var4, var3, var7, var1, var5, var6, var2);
   }

   @RequiresNonNull({"currentDtvCcPacket"})
   private void processCurrentPacket() {
      if (this.currentDtvCcPacket.currentIndex != this.currentDtvCcPacket.packetSize * 2 - 1) {
         int var1 = this.currentDtvCcPacket.packetSize;
         int var3 = this.currentDtvCcPacket.currentIndex;
         int var2 = this.currentDtvCcPacket.sequenceNumber;
         StringBuilder var5 = new StringBuilder(115);
         var5.append("DtvCcPacket ended prematurely; size is ");
         var5.append(var1 * 2 - 1);
         var5.append(", but current index is ");
         var5.append(var3);
         var5.append(" (sequence number ");
         var5.append(var2);
         var5.append(");");
         Log.d("Cea708Decoder", var5.toString());
      }

      this.serviceBlockPacket.reset(this.currentDtvCcPacket.packetData, this.currentDtvCcPacket.currentIndex);
      int var8 = this.serviceBlockPacket.readBits(3);
      int var11 = this.serviceBlockPacket.readBits(5);
      int var6 = var8;
      if (var8 == 7) {
         this.serviceBlockPacket.skipBits(2);
         var8 = this.serviceBlockPacket.readBits(6);
         var6 = var8;
         if (var8 < 7) {
            StringBuilder var13 = new StringBuilder(44);
            var13.append("Invalid extended service number: ");
            var13.append(var8);
            Log.w("Cea708Decoder", var13.toString());
            var6 = var8;
         }
      }

      if (var11 == 0) {
         if (var6 != 0) {
            StringBuilder var16 = new StringBuilder(59);
            var16.append("serviceNumber is non-zero (");
            var16.append(var6);
            var16.append(") when blockSize is 0");
            Log.w("Cea708Decoder", var16.toString());
         }
      } else if (var6 == this.selectedServiceNumber) {
         boolean var7 = false;
         var8 = this.serviceBlockPacket.getPosition();

         while (this.serviceBlockPacket.bitsLeft() > 0 && this.serviceBlockPacket.getPosition() < var8 + var11 * 8) {
            int var4 = this.serviceBlockPacket.readBits(8);
            if (var4 != 16) {
               if (var4 <= 31) {
                  this.handleC0Command(var4);
                  continue;
               }

               if (var4 <= 127) {
                  this.handleG0Character(var4);
               } else if (var4 <= 159) {
                  this.handleC1Command(var4);
               } else {
                  if (var4 > 255) {
                     StringBuilder var14 = new StringBuilder(33);
                     var14.append("Invalid base command: ");
                     var14.append(var4);
                     Log.w("Cea708Decoder", var14.toString());
                     continue;
                  }

                  this.handleG1Character(var4);
               }
            } else {
               var4 = this.serviceBlockPacket.readBits(8);
               if (var4 <= 31) {
                  this.handleC2Command(var4);
                  continue;
               }

               if (var4 <= 127) {
                  this.handleG2Character(var4);
               } else {
                  if (var4 <= 159) {
                     this.handleC3Command(var4);
                     continue;
                  }

                  if (var4 > 255) {
                     StringBuilder var15 = new StringBuilder(37);
                     var15.append("Invalid extended command: ");
                     var15.append(var4);
                     Log.w("Cea708Decoder", var15.toString());
                     continue;
                  }

                  this.handleG3Character(var4);
               }
            }

            var7 = true;
         }

         if (var7) {
            this.cues = this.getDisplayCues();
         }
      }
   }

   private void resetCueBuilders() {
      for (int var1 = 0; var1 < 8; var1++) {
         this.cueInfoBuilders[var1].reset();
      }
   }

   @Override
   protected Subtitle createSubtitle() {
      List var1 = this.cues;
      this.lastCues = var1;
      return new CeaSubtitle((List<Cue>)Assertions.checkNotNull(var1));
   }

   @Override
   protected void decode(SubtitleInputBuffer var1) {
      ByteBuffer var8 = (ByteBuffer)Assertions.checkNotNull(var1.data);
      byte[] var9 = var8.array();
      this.ccData.reset(var9, var8.limit());

      while (this.ccData.bytesLeft() >= 3) {
         int var4 = this.ccData.readUnsignedByte() & 7;
         int var5 = var4 & 3;
         boolean var7 = false;
         boolean var16;
         if ((var4 & 4) == 4) {
            var16 = 1;
         } else {
            var16 = 0;
         }

         byte var3 = (byte)this.ccData.readUnsignedByte();
         byte var2 = (byte)this.ccData.readUnsignedByte();
         if ((var5 == 2 || var5 == 3) && var16) {
            if (var5 == 3) {
               this.finalizeCurrentPacket();
               int var6 = (var3 & 192) >> 6;
               var16 = this.previousSequenceNumber;
               if (var16 != -1 && var6 != (var16 + 1) % 4) {
                  this.resetCueBuilders();
                  var16 = this.previousSequenceNumber;
                  StringBuilder var10 = new StringBuilder(71);
                  var10.append("Sequence number discontinuity. previous=");
                  var10.append(var16);
                  var10.append(" current=");
                  var10.append(var6);
                  Log.w("Cea708Decoder", var10.toString());
               }

               this.previousSequenceNumber = var6;
               var5 = var3 & 63;
               var16 = var5;
               if (var5 == 0) {
                  var16 = 64;
               }

               Cea708Decoder.DtvCcPacket var11 = new Cea708Decoder.DtvCcPacket(var6, var16);
               this.currentDtvCcPacket = var11;
               byte[] var12 = var11.packetData;
               Cea708Decoder.DtvCcPacket var24 = this.currentDtvCcPacket;
               var16 = var24.currentIndex++;
               var12[var16] = var2;
            } else {
               if (var5 == 2) {
                  var7 = true;
               }

               Assertions.checkArgument(var7);
               Cea708Decoder.DtvCcPacket var13 = this.currentDtvCcPacket;
               if (var13 == null) {
                  Log.e("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                  continue;
               }

               byte[] var25 = var13.packetData;
               Cea708Decoder.DtvCcPacket var14 = this.currentDtvCcPacket;
               var16 = var14.currentIndex++;
               var25[var16] = var3;
               byte[] var15 = this.currentDtvCcPacket.packetData;
               Cea708Decoder.DtvCcPacket var26 = this.currentDtvCcPacket;
               var16 = var26.currentIndex++;
               var15[var16] = var2;
            }

            if (this.currentDtvCcPacket.currentIndex == this.currentDtvCcPacket.packetSize * 2 - 1) {
               this.finalizeCurrentPacket();
            }
         }
      }
   }

   @Override
   public void flush() {
      super.flush();
      this.cues = null;
      this.lastCues = null;
      this.currentWindow = 0;
      this.currentCueInfoBuilder = this.cueInfoBuilders[0];
      this.resetCueBuilders();
      this.currentDtvCcPacket = null;
   }

   @Override
   public String getName() {
      return "Cea708Decoder";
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

   private static final class Cea708CueInfo {
      private static final Comparator<Cea708Decoder.Cea708CueInfo> LEAST_IMPORTANT_FIRST = Cea708Decoder$Cea708CueInfo$$ExternalSyntheticLambda0.INSTANCE;
      public final Cue cue;
      public final int priority;

      public Cea708CueInfo(
         CharSequence var1, Alignment var2, float var3, int var4, int var5, float var6, int var7, float var8, boolean var9, int var10, int var11
      ) {
         Cue.Builder var12 = new Cue.Builder()
            .setText(var1)
            .setTextAlignment(var2)
            .setLine(var3, var4)
            .setLineAnchor(var5)
            .setPosition(var6)
            .setPositionAnchor(var7)
            .setSize(var8);
         if (var9) {
            var12.setWindowColor(var10);
         }

         this.cue = var12.build();
         this.priority = var11;
      }
   }

   private static final class CueInfoBuilder {
      private static final int BORDER_AND_EDGE_TYPE_NONE = 0;
      private static final int BORDER_AND_EDGE_TYPE_UNIFORM = 3;
      public static final int COLOR_SOLID_BLACK;
      public static final int COLOR_SOLID_WHITE = getArgbColorFromCeaColor(2, 2, 2, 0);
      public static final int COLOR_TRANSPARENT;
      private static final int DEFAULT_PRIORITY = 4;
      private static final int DIRECTION_BOTTOM_TO_TOP = 3;
      private static final int DIRECTION_LEFT_TO_RIGHT = 0;
      private static final int DIRECTION_RIGHT_TO_LEFT = 1;
      private static final int DIRECTION_TOP_TO_BOTTOM = 2;
      private static final int HORIZONTAL_SIZE = 209;
      private static final int JUSTIFICATION_CENTER = 2;
      private static final int JUSTIFICATION_FULL = 3;
      private static final int JUSTIFICATION_LEFT = 0;
      private static final int JUSTIFICATION_RIGHT = 1;
      private static final int MAXIMUM_ROW_COUNT = 15;
      private static final int PEN_FONT_STYLE_DEFAULT = 0;
      private static final int PEN_FONT_STYLE_MONOSPACED_WITHOUT_SERIFS = 3;
      private static final int PEN_FONT_STYLE_MONOSPACED_WITH_SERIFS = 1;
      private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITHOUT_SERIFS = 4;
      private static final int PEN_FONT_STYLE_PROPORTIONALLY_SPACED_WITH_SERIFS = 2;
      private static final int PEN_OFFSET_NORMAL = 1;
      private static final int PEN_SIZE_STANDARD = 1;
      private static final int[] PEN_STYLE_BACKGROUND;
      private static final int[] PEN_STYLE_EDGE_TYPE = new int[]{0, 0, 0, 0, 0, 3, 3};
      private static final int[] PEN_STYLE_FONT_STYLE = new int[]{0, 1, 2, 3, 4, 3, 4};
      private static final int RELATIVE_CUE_SIZE = 99;
      private static final int VERTICAL_SIZE = 74;
      private static final int[] WINDOW_STYLE_FILL;
      private static final int[] WINDOW_STYLE_JUSTIFICATION = new int[]{0, 0, 0, 0, 0, 2, 0};
      private static final int[] WINDOW_STYLE_PRINT_DIRECTION = new int[]{0, 0, 0, 0, 0, 0, 2};
      private static final int[] WINDOW_STYLE_SCROLL_DIRECTION = new int[]{3, 3, 3, 3, 3, 3, 1};
      private static final boolean[] WINDOW_STYLE_WORD_WRAP = new boolean[]{false, false, false, true, true, true, false};
      private int anchorId;
      private int backgroundColor;
      private int backgroundColorStartPosition;
      private final SpannableStringBuilder captionStringBuilder;
      private boolean defined;
      private int foregroundColor;
      private int foregroundColorStartPosition;
      private int horizontalAnchor;
      private int italicsStartPosition;
      private int justification;
      private int penStyleId;
      private int priority;
      private boolean relativePositioning;
      private final List<SpannableString> rolledUpCaptions = new ArrayList<>();
      private int row;
      private int rowCount;
      private boolean rowLock;
      private int underlineStartPosition;
      private int verticalAnchor;
      private boolean visible;
      private int windowFillColor;
      private int windowStyleId;

      static {
         int var0 = getArgbColorFromCeaColor(0, 0, 0, 0);
         COLOR_SOLID_BLACK = var0;
         int var1 = getArgbColorFromCeaColor(0, 0, 0, 3);
         COLOR_TRANSPARENT = var1;
         WINDOW_STYLE_FILL = new int[]{var0, var1, var0, var0, var1, var0, var0};
         PEN_STYLE_BACKGROUND = new int[]{var0, var0, var0, var0, var0, var1, var1};
      }

      public CueInfoBuilder() {
         this.captionStringBuilder = new SpannableStringBuilder();
         this.reset();
      }

      public static int getArgbColorFromCeaColor(int var0, int var1, int var2) {
         return getArgbColorFromCeaColor(var0, var1, var2, 0);
      }

      public static int getArgbColorFromCeaColor(int var0, int var1, int var2, int var3) {
         short var4;
         label33: {
            var4 = 0;
            Assertions.checkIndex(var0, 0, 4);
            Assertions.checkIndex(var1, 0, 4);
            Assertions.checkIndex(var2, 0, 4);
            Assertions.checkIndex(var3, 0, 4);
            if (var3 != 0 && var3 != 1) {
               if (var3 == 2) {
                  var7 = 127;
                  break label33;
               }

               if (var3 == 3) {
                  var7 = 0;
                  break label33;
               }
            }

            var7 = 255;
         }

         short var5;
         if (var0 > 1) {
            var5 = 255;
         } else {
            var5 = 0;
         }

         short var6;
         if (var1 > 1) {
            var6 = 255;
         } else {
            var6 = 0;
         }

         if (var2 > 1) {
            var4 = 255;
         }

         return Color.argb(var7, var5, var6, var4);
      }

      public void append(char var1) {
         if (var1 == '\n') {
            this.rolledUpCaptions.add(this.buildSpannableString());
            this.captionStringBuilder.clear();
            if (this.italicsStartPosition != -1) {
               this.italicsStartPosition = 0;
            }

            if (this.underlineStartPosition != -1) {
               this.underlineStartPosition = 0;
            }

            if (this.foregroundColorStartPosition != -1) {
               this.foregroundColorStartPosition = 0;
            }

            if (this.backgroundColorStartPosition != -1) {
               this.backgroundColorStartPosition = 0;
            }

            while (this.rowLock && this.rolledUpCaptions.size() >= this.rowCount || this.rolledUpCaptions.size() >= 15) {
               this.rolledUpCaptions.remove(0);
            }
         } else {
            this.captionStringBuilder.append(var1);
         }
      }

      public void backspace() {
         int var1 = this.captionStringBuilder.length();
         if (var1 > 0) {
            this.captionStringBuilder.delete(var1 - 1, var1);
         }
      }

      public Cea708Decoder.Cea708CueInfo build() {
         if (this.isEmpty()) {
            return null;
         } else {
            SpannableStringBuilder var7 = new SpannableStringBuilder();
            boolean var5 = false;

            for (int var3 = 0; var3 < this.rolledUpCaptions.size(); var3++) {
               var7.append((CharSequence)this.rolledUpCaptions.get(var3));
               var7.append('\n');
            }

            Alignment var6;
            label53: {
               var7.append(this.buildSpannableString());
               int var8 = this.justification;
               if (var8 != 0) {
                  if (var8 == 1) {
                     var6 = Alignment.ALIGN_OPPOSITE;
                     break label53;
                  }

                  if (var8 == 2) {
                     var6 = Alignment.ALIGN_CENTER;
                     break label53;
                  }

                  if (var8 != 3) {
                     var8 = this.justification;
                     StringBuilder var12 = new StringBuilder(43);
                     var12.append("Unexpected justification value: ");
                     var12.append(var8);
                     throw new IllegalArgumentException(var12.toString());
                  }
               }

               var6 = Alignment.ALIGN_NORMAL;
            }

            float var1;
            float var2;
            if (this.relativePositioning) {
               var1 = (float)this.horizontalAnchor / 99.0F;
               var2 = (float)this.verticalAnchor / 99.0F;
            } else {
               var1 = (float)this.horizontalAnchor / 209.0F;
               var2 = (float)this.verticalAnchor / 74.0F;
            }

            int var4 = this.anchorId;
            byte var10;
            if (var4 / 3 == 0) {
               var10 = 0;
            } else if (var4 / 3 == 1) {
               var10 = 1;
            } else {
               var10 = 2;
            }

            byte var11;
            if (var4 % 3 == 0) {
               var11 = 0;
            } else if (var4 % 3 == 1) {
               var11 = 1;
            } else {
               var11 = 2;
            }

            if (this.windowFillColor != COLOR_SOLID_BLACK) {
               var5 = true;
            }

            return new Cea708Decoder.Cea708CueInfo(
               var7, var6, var2 * 0.9F + 0.05F, 0, var10, var1 * 0.9F + 0.05F, var11, -Float.MAX_VALUE, var5, this.windowFillColor, this.priority
            );
         }
      }

      public SpannableString buildSpannableString() {
         SpannableStringBuilder var2 = new SpannableStringBuilder(this.captionStringBuilder);
         int var1 = var2.length();
         if (var1 > 0) {
            if (this.italicsStartPosition != -1) {
               var2.setSpan(new StyleSpan(2), this.italicsStartPosition, var1, 33);
            }

            if (this.underlineStartPosition != -1) {
               var2.setSpan(new UnderlineSpan(), this.underlineStartPosition, var1, 33);
            }

            if (this.foregroundColorStartPosition != -1) {
               var2.setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, var1, 33);
            }

            if (this.backgroundColorStartPosition != -1) {
               var2.setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, var1, 33);
            }
         }

         return new SpannableString(var2);
      }

      public void clear() {
         this.rolledUpCaptions.clear();
         this.captionStringBuilder.clear();
         this.italicsStartPosition = -1;
         this.underlineStartPosition = -1;
         this.foregroundColorStartPosition = -1;
         this.backgroundColorStartPosition = -1;
         this.row = 0;
      }

      public void defineWindow(
         boolean var1, boolean var2, boolean var3, int var4, boolean var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12
      ) {
         this.defined = true;
         this.visible = var1;
         this.rowLock = var2;
         this.priority = var4;
         this.relativePositioning = var5;
         this.verticalAnchor = var6;
         this.horizontalAnchor = var7;
         this.anchorId = var10;
         var4 = this.rowCount;
         var6 = var8 + 1;
         if (var4 != var6) {
            this.rowCount = var6;

            while (var2 && this.rolledUpCaptions.size() >= this.rowCount || this.rolledUpCaptions.size() >= 15) {
               this.rolledUpCaptions.remove(0);
            }
         }

         if (var11 != 0 && this.windowStyleId != var11) {
            this.windowStyleId = var11;
            var4 = var11 - 1;
            this.setWindowAttributes(
               WINDOW_STYLE_FILL[var4],
               COLOR_TRANSPARENT,
               WINDOW_STYLE_WORD_WRAP[var4],
               0,
               WINDOW_STYLE_PRINT_DIRECTION[var4],
               WINDOW_STYLE_SCROLL_DIRECTION[var4],
               WINDOW_STYLE_JUSTIFICATION[var4]
            );
         }

         if (var12 != 0 && this.penStyleId != var12) {
            this.penStyleId = var12;
            var4 = var12 - 1;
            this.setPenAttributes(0, 1, 1, false, false, PEN_STYLE_EDGE_TYPE[var4], PEN_STYLE_FONT_STYLE[var4]);
            this.setPenColor(COLOR_SOLID_WHITE, PEN_STYLE_BACKGROUND[var4], COLOR_SOLID_BLACK);
         }
      }

      public boolean isDefined() {
         return this.defined;
      }

      public boolean isEmpty() {
         boolean var1;
         if (!this.isDefined() || this.rolledUpCaptions.isEmpty() && this.captionStringBuilder.length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isVisible() {
         return this.visible;
      }

      public void reset() {
         this.clear();
         this.defined = false;
         this.visible = false;
         this.priority = 4;
         this.relativePositioning = false;
         this.verticalAnchor = 0;
         this.horizontalAnchor = 0;
         this.anchorId = 0;
         this.rowCount = 15;
         this.rowLock = true;
         this.justification = 0;
         this.windowStyleId = 0;
         this.penStyleId = 0;
         int var1 = COLOR_SOLID_BLACK;
         this.windowFillColor = var1;
         this.foregroundColor = COLOR_SOLID_WHITE;
         this.backgroundColor = var1;
      }

      public void setPenAttributes(int var1, int var2, int var3, boolean var4, boolean var5, int var6, int var7) {
         if (this.italicsStartPosition != -1) {
            if (!var4) {
               this.captionStringBuilder.setSpan(new StyleSpan(2), this.italicsStartPosition, this.captionStringBuilder.length(), 33);
               this.italicsStartPosition = -1;
            }
         } else if (var4) {
            this.italicsStartPosition = this.captionStringBuilder.length();
         }

         if (this.underlineStartPosition != -1) {
            if (!var5) {
               this.captionStringBuilder.setSpan(new UnderlineSpan(), this.underlineStartPosition, this.captionStringBuilder.length(), 33);
               this.underlineStartPosition = -1;
            }
         } else if (var5) {
            this.underlineStartPosition = this.captionStringBuilder.length();
         }
      }

      public void setPenColor(int var1, int var2, int var3) {
         if (this.foregroundColorStartPosition != -1 && this.foregroundColor != var1) {
            this.captionStringBuilder
               .setSpan(new ForegroundColorSpan(this.foregroundColor), this.foregroundColorStartPosition, this.captionStringBuilder.length(), 33);
         }

         if (var1 != COLOR_SOLID_WHITE) {
            this.foregroundColorStartPosition = this.captionStringBuilder.length();
            this.foregroundColor = var1;
         }

         if (this.backgroundColorStartPosition != -1 && this.backgroundColor != var2) {
            this.captionStringBuilder
               .setSpan(new BackgroundColorSpan(this.backgroundColor), this.backgroundColorStartPosition, this.captionStringBuilder.length(), 33);
         }

         if (var2 != COLOR_SOLID_BLACK) {
            this.backgroundColorStartPosition = this.captionStringBuilder.length();
            this.backgroundColor = var2;
         }
      }

      public void setPenLocation(int var1, int var2) {
         if (this.row != var1) {
            this.append('\n');
         }

         this.row = var1;
      }

      public void setVisibility(boolean var1) {
         this.visible = var1;
      }

      public void setWindowAttributes(int var1, int var2, boolean var3, int var4, int var5, int var6, int var7) {
         this.windowFillColor = var1;
         this.justification = var7;
      }
   }

   private static final class DtvCcPacket {
      int currentIndex;
      public final byte[] packetData;
      public final int packetSize;
      public final int sequenceNumber;

      public DtvCcPacket(int var1, int var2) {
         this.sequenceNumber = var1;
         this.packetSize = var2;
         this.packetData = new byte[var2 * 2 - 1];
         this.currentIndex = 0;
      }
   }
}

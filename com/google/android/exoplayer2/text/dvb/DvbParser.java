package com.google.android.exoplayer2.text.dvb;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.util.SparseArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class DvbParser {
   private static final int DATA_TYPE_24_TABLE_DATA = 32;
   private static final int DATA_TYPE_28_TABLE_DATA = 33;
   private static final int DATA_TYPE_2BP_CODE_STRING = 16;
   private static final int DATA_TYPE_48_TABLE_DATA = 34;
   private static final int DATA_TYPE_4BP_CODE_STRING = 17;
   private static final int DATA_TYPE_8BP_CODE_STRING = 18;
   private static final int DATA_TYPE_END_LINE = 240;
   private static final int OBJECT_CODING_PIXELS = 0;
   private static final int OBJECT_CODING_STRING = 1;
   private static final int PAGE_STATE_NORMAL = 0;
   private static final int REGION_DEPTH_4_BIT = 2;
   private static final int REGION_DEPTH_8_BIT = 3;
   private static final int SEGMENT_TYPE_CLUT_DEFINITION = 18;
   private static final int SEGMENT_TYPE_DISPLAY_DEFINITION = 20;
   private static final int SEGMENT_TYPE_OBJECT_DATA = 19;
   private static final int SEGMENT_TYPE_PAGE_COMPOSITION = 16;
   private static final int SEGMENT_TYPE_REGION_COMPOSITION = 17;
   private static final String TAG = "DvbParser";
   private static final byte[] defaultMap2To4 = new byte[]{0, 7, 8, 15};
   private static final byte[] defaultMap2To8 = new byte[]{0, 119, -120, -1};
   private static final byte[] defaultMap4To8 = new byte[]{0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
   private Bitmap bitmap;
   private final Canvas canvas;
   private final DvbParser.ClutDefinition defaultClutDefinition;
   private final DvbParser.DisplayDefinition defaultDisplayDefinition;
   private final Paint defaultPaint;
   private final Paint fillRegionPaint;
   private final DvbParser.SubtitleService subtitleService;

   public DvbParser(int var1, int var2) {
      Paint var3 = new Paint();
      this.defaultPaint = var3;
      var3.setStyle(Style.FILL_AND_STROKE);
      var3.setXfermode(new PorterDuffXfermode(Mode.SRC));
      var3.setPathEffect(null);
      var3 = new Paint();
      this.fillRegionPaint = var3;
      var3.setStyle(Style.FILL);
      var3.setXfermode(new PorterDuffXfermode(Mode.DST_OVER));
      var3.setPathEffect(null);
      this.canvas = new Canvas();
      this.defaultDisplayDefinition = new DvbParser.DisplayDefinition(719, 575, 0, 719, 0, 575);
      this.defaultClutDefinition = new DvbParser.ClutDefinition(
         0, generateDefault2BitClutEntries(), generateDefault4BitClutEntries(), generateDefault8BitClutEntries()
      );
      this.subtitleService = new DvbParser.SubtitleService(var1, var2);
   }

   private static byte[] buildClutMapTable(int var0, int var1, ParsableBitArray var2) {
      byte[] var4 = new byte[var0];

      for (int var3 = 0; var3 < var0; var3++) {
         var4[var3] = (byte)var2.readBits(var1);
      }

      return var4;
   }

   private static int[] generateDefault2BitClutEntries() {
      return new int[]{0, -1, -16777216, -8421505};
   }

   private static int[] generateDefault4BitClutEntries() {
      int[] var4 = new int[16];
      var4[0] = 0;

      for (int var0 = 1; var0 < 16; var0++) {
         if (var0 < 8) {
            short var1;
            if ((var0 & 1) != 0) {
               var1 = 255;
            } else {
               var1 = 0;
            }

            short var2;
            if ((var0 & 2) != 0) {
               var2 = 255;
            } else {
               var2 = 0;
            }

            short var3;
            if ((var0 & 4) != 0) {
               var3 = 255;
            } else {
               var3 = 0;
            }

            var4[var0] = getColor(255, var1, var2, var3);
         } else {
            byte var7 = 127;
            byte var5;
            if ((var0 & 1) != 0) {
               var5 = 127;
            } else {
               var5 = 0;
            }

            byte var6;
            if ((var0 & 2) != 0) {
               var6 = 127;
            } else {
               var6 = 0;
            }

            if ((var0 & 4) == 0) {
               var7 = 0;
            }

            var4[var0] = getColor(255, var5, var6, var7);
         }
      }

      return var4;
   }

   private static int[] generateDefault8BitClutEntries() {
      int[] var7 = new int[256];
      var7[0] = 0;

      for (int var1 = 0; var1 < 256; var1++) {
         int var3 = 255;
         if (var1 < 8) {
            short var0;
            if ((var1 & 1) != 0) {
               var0 = 255;
            } else {
               var0 = 0;
            }

            short var2;
            if ((var1 & 2) != 0) {
               var2 = 255;
            } else {
               var2 = 0;
            }

            if ((var1 & 4) == 0) {
               var3 = 0;
            }

            var7[var1] = getColor(63, var0, var2, var3);
         } else {
            var3 = var1 & 136;
            short var9 = 170;
            byte var8 = 85;
            if (var3 != 0) {
               if (var3 != 8) {
                  byte var10 = 43;
                  if (var3 != 128) {
                     if (var3 == 136) {
                        byte var12;
                        if ((var1 & 1) != 0) {
                           var12 = 43;
                        } else {
                           var12 = 0;
                        }

                        byte var4;
                        if ((var1 & 16) != 0) {
                           var4 = 85;
                        } else {
                           var4 = 0;
                        }

                        byte var5;
                        if ((var1 & 2) != 0) {
                           var5 = 43;
                        } else {
                           var5 = 0;
                        }

                        byte var6;
                        if ((var1 & 32) != 0) {
                           var6 = 85;
                        } else {
                           var6 = 0;
                        }

                        if ((var1 & 4) == 0) {
                           var10 = 0;
                        }

                        if ((var1 & 64) == 0) {
                           var8 = 0;
                        }

                        var7[var1] = getColor(255, var12 + var4, var5 + var6, var10 + var8);
                     }
                  } else {
                     byte var13;
                     if ((var1 & 1) != 0) {
                        var13 = 43;
                     } else {
                        var13 = 0;
                     }

                     byte var16;
                     if ((var1 & 16) != 0) {
                        var16 = 85;
                     } else {
                        var16 = 0;
                     }

                     byte var19;
                     if ((var1 & 2) != 0) {
                        var19 = 43;
                     } else {
                        var19 = 0;
                     }

                     byte var22;
                     if ((var1 & 32) != 0) {
                        var22 = 85;
                     } else {
                        var22 = 0;
                     }

                     if ((var1 & 4) == 0) {
                        var10 = 0;
                     }

                     if ((var1 & 64) == 0) {
                        var8 = 0;
                     }

                     var7[var1] = getColor(255, var13 + 127 + var16, var19 + 127 + var22, var10 + 127 + var8);
                  }
               } else {
                  byte var14;
                  if ((var1 & 1) != 0) {
                     var14 = 85;
                  } else {
                     var14 = 0;
                  }

                  short var17;
                  if ((var1 & 16) != 0) {
                     var17 = 170;
                  } else {
                     var17 = 0;
                  }

                  byte var20;
                  if ((var1 & 2) != 0) {
                     var20 = 85;
                  } else {
                     var20 = 0;
                  }

                  short var23;
                  if ((var1 & 32) != 0) {
                     var23 = 170;
                  } else {
                     var23 = 0;
                  }

                  if ((var1 & 4) == 0) {
                     var8 = 0;
                  }

                  if ((var1 & 64) == 0) {
                     var9 = 0;
                  }

                  var7[var1] = getColor(127, var14 + var17, var20 + var23, var8 + var9);
               }
            } else {
               byte var15;
               if ((var1 & 1) != 0) {
                  var15 = 85;
               } else {
                  var15 = 0;
               }

               short var18;
               if ((var1 & 16) != 0) {
                  var18 = 170;
               } else {
                  var18 = 0;
               }

               byte var21;
               if ((var1 & 2) != 0) {
                  var21 = 85;
               } else {
                  var21 = 0;
               }

               short var24;
               if ((var1 & 32) != 0) {
                  var24 = 170;
               } else {
                  var24 = 0;
               }

               if ((var1 & 4) == 0) {
                  var8 = 0;
               }

               if ((var1 & 64) == 0) {
                  var9 = 0;
               }

               var7[var1] = getColor(255, var15 + var18, var21 + var24, var8 + var9);
            }
         }
      }

      return var7;
   }

   private static int getColor(int var0, int var1, int var2, int var3) {
      return var0 << 24 | var1 << 16 | var2 << 8 | var3;
   }

   private static int paint2BitPixelCodeString(ParsableBitArray var0, int[] var1, byte[] var2, int var3, int var4, Paint var5, Canvas var6) {
      int var7 = 0;
      int var9 = var3;
      int var11 = var7;

      while (true) {
         int var8;
         label66: {
            var7 = var0.readBits(2);
            label41:
            if (var7 == 0) {
               if (var0.readBit()) {
                  var8 = var0.readBits(3) + 3;
                  var7 = var0.readBits(2);
               } else {
                  label65: {
                     if (var0.readBit()) {
                        var7 = 0;
                        break label41;
                     }

                     var7 = var0.readBits(2);
                     if (var7 != 0) {
                        if (var7 == 1) {
                           var7 = (boolean)var11;
                           var11 = 0;
                           var8 = 2;
                           break label66;
                        }

                        if (var7 == 2) {
                           var8 = var0.readBits(4) + 12;
                           var7 = var0.readBits(2);
                           break label65;
                        }

                        if (var7 == 3) {
                           var8 = var0.readBits(8) + 29;
                           var7 = var0.readBits(2);
                           break label65;
                        }

                        var7 = (boolean)var11;
                     } else {
                        var7 = (boolean)1;
                     }

                     var11 = 0;
                     var8 = 0;
                     break label66;
                  }
               }

               var11 = var7;
               var7 = (boolean)var11;
               break label66;
            }

            byte var10 = 1;
            var11 = var7;
            var7 = (boolean)var11;
            var8 = var10;
         }

         if (var8 != 0 && var5 != null) {
            int var19 = var11;
            if (var2 != null) {
               var19 = var2[var11];
            }

            var5.setColor(var1[var19]);
            var6.drawRect((float)var9, (float)var4, (float)(var9 + var8), (float)(var4 + 1), var5);
         }

         var9 += var8;
         if (var7) {
            return var9;
         }

         var11 = var7;
      }
   }

   private static int paint4BitPixelCodeString(ParsableBitArray var0, int[] var1, byte[] var2, int var3, int var4, Paint var5, Canvas var6) {
      int var7 = 0;
      int var9 = var3;
      int var11 = var7;

      while (true) {
         int var17;
         label68: {
            var7 = var0.readBits(4);
            label44:
            if (var7 == 0) {
               label57: {
                  if (!var0.readBit()) {
                     var17 = var0.readBits(3);
                     if (var17 != 0) {
                        var7 = (boolean)var11;
                        var17 += 2;
                        var11 = 0;
                        break label68;
                     }

                     var7 = (boolean)1;
                  } else {
                     if (!var0.readBit()) {
                        var17 = var0.readBits(2) + 4;
                        var7 = var0.readBits(4);
                        break label57;
                     }

                     var7 = var0.readBits(2);
                     if (var7 == 0) {
                        var7 = 0;
                        break label44;
                     }

                     if (var7 == 1) {
                        var7 = (boolean)var11;
                        var11 = 0;
                        var17 = 2;
                        break label68;
                     }

                     if (var7 == 2) {
                        var17 = var0.readBits(4) + 9;
                        var7 = var0.readBits(4);
                        break label57;
                     }

                     if (var7 == 3) {
                        var17 = var0.readBits(8) + 25;
                        var7 = var0.readBits(4);
                        break label57;
                     }

                     var7 = (boolean)var11;
                  }

                  var11 = 0;
                  var17 = 0;
                  break label68;
               }

               var11 = var7;
               var7 = (boolean)var11;
               break label68;
            }

            byte var10 = 1;
            var11 = var7;
            var7 = (boolean)var11;
            var17 = var10;
         }

         if (var17 != 0 && var5 != null) {
            int var20 = var11;
            if (var2 != null) {
               var20 = var2[var11];
            }

            var5.setColor(var1[var20]);
            var6.drawRect((float)var9, (float)var4, (float)(var9 + var17), (float)(var4 + 1), var5);
         }

         var9 += var17;
         if (var7) {
            return var9;
         }

         var11 = var7;
      }
   }

   private static int paint8BitPixelCodeString(ParsableBitArray var0, int[] var1, byte[] var2, int var3, int var4, Paint var5, Canvas var6) {
      int var7 = 0;
      int var9 = var3;
      boolean var11 = (boolean)var7;

      do {
         var7 = var0.readBits(8);
         int var8;
         if (var7 != 0) {
            var8 = 1;
         } else if (!var0.readBit()) {
            var8 = var0.readBits(7);
            if (var8 != 0) {
               var7 = 0;
            } else {
               var7 = 0;
               var11 = true;
               var8 = 0;
            }
         } else {
            var8 = var0.readBits(7);
            var7 = var0.readBits(8);
         }

         if (var8 != 0 && var5 != null) {
            int var10 = var7;
            if (var2 != null) {
               var10 = var2[var7];
            }

            var5.setColor(var1[var10]);
            var6.drawRect((float)var9, (float)var4, (float)(var9 + var8), (float)(var4 + 1), var5);
         }

         var9 += var8;
      } while (!var11);

      return var9;
   }

   private static void paintPixelDataSubBlock(byte[] var0, int[] var1, int var2, int var3, int var4, Paint var5, Canvas var6) {
      ParsableBitArray var12 = new ParsableBitArray(var0);
      byte[] var11 = null;
      byte[] var10 = null;
      byte[] var9 = var10;
      int var7 = var4;
      var4 = var3;

      while (var12.bitsLeft() != 0) {
         int var8 = var12.readBits(8);
         if (var8 != 240) {
            switch (var8) {
               case 16:
                  if (var2 == 3) {
                     if (var11 == null) {
                        var0 = defaultMap2To8;
                     } else {
                        var0 = var11;
                     }
                  } else if (var2 == 2) {
                     if (var9 == null) {
                        var0 = defaultMap2To4;
                     } else {
                        var0 = var9;
                     }
                  } else {
                     var0 = null;
                  }

                  var4 = paint2BitPixelCodeString(var12, var1, var0, var4, var7, var5, var6);
                  var12.byteAlign();
                  break;
               case 17:
                  if (var2 == 3) {
                     if (var10 == null) {
                        var0 = defaultMap4To8;
                     } else {
                        var0 = var10;
                     }
                  } else {
                     var0 = null;
                  }

                  var4 = paint4BitPixelCodeString(var12, var1, var0, var4, var7, var5, var6);
                  var12.byteAlign();
                  break;
               case 18:
                  var4 = paint8BitPixelCodeString(var12, var1, null, var4, var7, var5, var6);
                  break;
               default:
                  switch (var8) {
                     case 32:
                        var9 = buildClutMapTable(4, 4, var12);
                        break;
                     case 33:
                        var11 = buildClutMapTable(4, 8, var12);
                        break;
                     case 34:
                        var10 = buildClutMapTable(16, 8, var12);
                  }
            }
         } else {
            var7 += 2;
            var4 = var3;
         }
      }
   }

   private static void paintPixelDataSubBlocks(DvbParser.ObjectData var0, DvbParser.ClutDefinition var1, int var2, int var3, int var4, Paint var5, Canvas var6) {
      int[] var7;
      if (var2 == 3) {
         var7 = var1.clutEntries8Bit;
      } else if (var2 == 2) {
         var7 = var1.clutEntries4Bit;
      } else {
         var7 = var1.clutEntries2Bit;
      }

      paintPixelDataSubBlock(var0.topFieldData, var7, var2, var3, var4, var5, var6);
      paintPixelDataSubBlock(var0.bottomFieldData, var7, var2, var3, var4 + 1, var5, var6);
   }

   private static DvbParser.ClutDefinition parseClutDefinition(ParsableBitArray var0, int var1) {
      int var11 = var0.readBits(8);
      var0.skipBits(8);
      var1 -= 2;
      int[] var15 = generateDefault2BitClutEntries();
      int[] var17 = generateDefault4BitClutEntries();
      int[] var16 = generateDefault8BitClutEntries();

      while (var1 > 0) {
         int var13 = var0.readBits(8);
         int var8 = var0.readBits(8);
         var1 -= 2;
         int[] var14;
         if ((var8 & 128) != 0) {
            var14 = var15;
         } else if ((var8 & 64) != 0) {
            var14 = var17;
         } else {
            var14 = var16;
         }

         int var9;
         int var10;
         int var12;
         if ((var8 & 1) != 0) {
            var12 = var0.readBits(8);
            var10 = var0.readBits(8);
            var9 = var0.readBits(8);
            var8 = var0.readBits(8);
            var1 -= 4;
         } else {
            var12 = var0.readBits(6);
            var10 = var0.readBits(4);
            var9 = var0.readBits(4) << 4;
            var8 = var0.readBits(2);
            var1 -= 2;
            var8 <<= 6;
            var12 <<= 2;
            var10 <<= 4;
         }

         if (var12 == 0) {
            var10 = 0;
            var9 = 0;
            var8 = 255;
         }

         byte var22 = (byte)(255 - (var8 & 0xFF));
         double var6 = (double)var12;
         double var4 = (double)(var10 - 128);
         var10 = (int)(var6 + 1.402 * var4);
         double var2 = (double)(var9 - 128);
         var9 = (int)(var6 - 0.34414 * var2 - var4 * 0.71414);
         var12 = (int)(var6 + var2 * 1.772);
         var14[var13] = getColor(var22, Util.constrainValue(var10, 0, 255), Util.constrainValue(var9, 0, 255), Util.constrainValue(var12, 0, 255));
      }

      return new DvbParser.ClutDefinition(var11, var15, var17, var16);
   }

   private static DvbParser.DisplayDefinition parseDisplayDefinition(ParsableBitArray var0) {
      var0.skipBits(4);
      boolean var8 = var0.readBit();
      var0.skipBits(3);
      int var6 = var0.readBits(16);
      int var5 = var0.readBits(16);
      int var2;
      int var3;
      int var4;
      int var9;
      if (var8) {
         var3 = var0.readBits(16);
         var9 = var0.readBits(16);
         var2 = var0.readBits(16);
         int var7 = var0.readBits(16);
         var4 = var9;
         var9 = var7;
      } else {
         var4 = var6;
         var9 = var5;
         var3 = 0;
         var2 = 0;
      }

      return new DvbParser.DisplayDefinition(var6, var5, var3, var4, var2, var9);
   }

   private static DvbParser.ObjectData parseObjectData(ParsableBitArray var0) {
      int var1 = var0.readBits(16);
      var0.skipBits(4);
      int var2 = var0.readBits(2);
      boolean var4 = var0.readBit();
      var0.skipBits(1);
      byte[] var7 = Util.EMPTY_BYTE_ARRAY;
      byte[] var6 = Util.EMPTY_BYTE_ARRAY;
      byte[] var5;
      if (var2 == 1) {
         var0.skipBits(var0.readBits(8) * 16);
         var5 = var7;
      } else {
         var5 = var7;
         if (var2 == 0) {
            int var3 = var0.readBits(16);
            var2 = var0.readBits(16);
            var5 = var7;
            if (var3 > 0) {
               var5 = new byte[var3];
               var0.readBytes(var5, 0, var3);
            }

            if (var2 > 0) {
               var6 = new byte[var2];
               var0.readBytes(var6, 0, var2);
            } else {
               var6 = var5;
            }
         }
      }

      return new DvbParser.ObjectData(var1, var4, var5, var6);
   }

   private static DvbParser.PageComposition parsePageComposition(ParsableBitArray var0, int var1) {
      int var3 = var0.readBits(8);
      int var4 = var0.readBits(4);
      int var2 = var0.readBits(2);
      var0.skipBits(2);
      var1 -= 2;
      SparseArray var8 = new SparseArray();

      while (var1 > 0) {
         int var7 = var0.readBits(8);
         var0.skipBits(8);
         int var6 = var0.readBits(16);
         int var5 = var0.readBits(16);
         var1 -= 6;
         var8.put(var7, new DvbParser.PageRegion(var6, var5));
      }

      return new DvbParser.PageComposition(var3, var4, var2, var8);
   }

   private static DvbParser.RegionComposition parseRegionComposition(ParsableBitArray var0, int var1) {
      int var13 = var0.readBits(8);
      var0.skipBits(4);
      boolean var19 = var0.readBit();
      var0.skipBits(3);
      int var6 = var0.readBits(16);
      int var9 = var0.readBits(16);
      int var12 = var0.readBits(3);
      int var10 = var0.readBits(3);
      var0.skipBits(2);
      int var11 = var0.readBits(8);
      int var8 = var0.readBits(8);
      int var7 = var0.readBits(4);
      int var2 = var0.readBits(2);
      var0.skipBits(2);
      var1 -= 10;
      SparseArray var20 = new SparseArray();

      while (var1 > 0) {
         int var17 = var0.readBits(16);
         int var14 = var0.readBits(2);
         int var16 = var0.readBits(2);
         int var15 = var0.readBits(12);
         var0.skipBits(4);
         int var18 = var0.readBits(12);
         var1 -= 6;
         int var4;
         int var22;
         if (var14 != 1 && var14 != 2) {
            var22 = 0;
            var4 = 0;
         } else {
            var22 = var0.readBits(8);
            var4 = var0.readBits(8);
            int var5 = var1 - 2;
            var22 = var22;
            var1 = var5;
         }

         var20.put(var17, new DvbParser.RegionObject(var14, var16, var15, var18, var22, var4));
      }

      return new DvbParser.RegionComposition(var13, var19, var6, var9, var12, var10, var11, var8, var7, var2, var20);
   }

   private static void parseSubtitlingSegment(ParsableBitArray var0, DvbParser.SubtitleService var1) {
      int var5 = var0.readBits(8);
      int var2 = var0.readBits(16);
      int var3 = var0.readBits(16);
      int var4 = var0.getBytePosition();
      if (var3 * 8 > var0.bitsLeft()) {
         Log.w("DvbParser", "Data field length exceeds limit");
         var0.skipBits(var0.bitsLeft());
      } else {
         switch (var5) {
            case 16:
               if (var2 == var1.subtitlePageId) {
                  DvbParser.PageComposition var12 = var1.pageComposition;
                  DvbParser.PageComposition var14 = parsePageComposition(var0, var3);
                  if (var14.state != 0) {
                     var1.pageComposition = var14;
                     var1.regions.clear();
                     var1.cluts.clear();
                     var1.objects.clear();
                  } else if (var12 != null && var12.version != var14.version) {
                     var1.pageComposition = var14;
                  }
               }
               break;
            case 17:
               DvbParser.PageComposition var7 = var1.pageComposition;
               if (var2 == var1.subtitlePageId && var7 != null) {
                  DvbParser.RegionComposition var11 = parseRegionComposition(var0, var3);
                  if (var7.state == 0) {
                     DvbParser.RegionComposition var13 = (DvbParser.RegionComposition)var1.regions.get(var11.id);
                     if (var13 != null) {
                        var11.mergeFrom(var13);
                     }
                  }

                  var1.regions.put(var11.id, var11);
               }
               break;
            case 18:
               if (var2 == var1.subtitlePageId) {
                  DvbParser.ClutDefinition var9 = parseClutDefinition(var0, var3);
                  var1.cluts.put(var9.id, var9);
               } else if (var2 == var1.ancillaryPageId) {
                  DvbParser.ClutDefinition var10 = parseClutDefinition(var0, var3);
                  var1.ancillaryCluts.put(var10.id, var10);
               }
               break;
            case 19:
               if (var2 == var1.subtitlePageId) {
                  DvbParser.ObjectData var6 = parseObjectData(var0);
                  var1.objects.put(var6.id, var6);
               } else if (var2 == var1.ancillaryPageId) {
                  DvbParser.ObjectData var8 = parseObjectData(var0);
                  var1.ancillaryObjects.put(var8.id, var8);
               }
               break;
            case 20:
               if (var2 == var1.subtitlePageId) {
                  var1.displayDefinition = parseDisplayDefinition(var0);
               }
         }

         var0.skipBytes(var4 + var3 - var0.getBytePosition());
      }
   }

   public List<Cue> decode(byte[] var1, int var2) {
      ParsableBitArray var15 = new ParsableBitArray(var1, var2);

      while (var15.bitsLeft() >= 48 && var15.readBits(8) == 15) {
         parseSubtitlingSegment(var15, this.subtitleService);
      }

      DvbParser.PageComposition var16 = this.subtitleService.pageComposition;
      if (var16 == null) {
         return Collections.emptyList();
      } else {
         DvbParser.DisplayDefinition var7;
         if (this.subtitleService.displayDefinition != null) {
            var7 = this.subtitleService.displayDefinition;
         } else {
            var7 = this.defaultDisplayDefinition;
         }

         if (this.bitmap == null || var7.width + 1 != this.bitmap.getWidth() || var7.height + 1 != this.bitmap.getHeight()) {
            Bitmap var8 = Bitmap.createBitmap(var7.width + 1, var7.height + 1, Config.ARGB_8888);
            this.bitmap = var8;
            this.canvas.setBitmap(var8);
         }

         ArrayList var11 = new ArrayList();
         SparseArray var12 = var16.regions;

         for (int var3 = 0; var3 < var12.size(); var3++) {
            this.canvas.save();
            DvbParser.PageRegion var17 = (DvbParser.PageRegion)var12.valueAt(var3);
            var2 = var12.keyAt(var3);
            DvbParser.RegionComposition var13 = (DvbParser.RegionComposition)this.subtitleService.regions.get(var2);
            int var4 = var17.horizontalAddress + var7.horizontalPositionMinimum;
            int var5 = var17.verticalAddress + var7.verticalPositionMinimum;
            int var6 = Math.min(var13.width + var4, var7.horizontalPositionMaximum);
            var2 = Math.min(var13.height + var5, var7.verticalPositionMaximum);
            this.canvas.clipRect(var4, var5, var6, var2);
            DvbParser.ClutDefinition var24 = (DvbParser.ClutDefinition)this.subtitleService.cluts.get(var13.clutId);
            DvbParser.ClutDefinition var18 = var24;
            if (var24 == null) {
               var24 = (DvbParser.ClutDefinition)this.subtitleService.ancillaryCluts.get(var13.clutId);
               var18 = var24;
               if (var24 == null) {
                  var18 = this.defaultClutDefinition;
               }
            }

            SparseArray var26 = var13.regionObjects;

            for (int var21 = 0; var21 < var26.size(); var21++) {
               var6 = var26.keyAt(var21);
               DvbParser.RegionObject var14 = (DvbParser.RegionObject)var26.valueAt(var21);
               DvbParser.ObjectData var9 = (DvbParser.ObjectData)this.subtitleService.objects.get(var6);
               if (var9 == null) {
                  var9 = (DvbParser.ObjectData)this.subtitleService.ancillaryObjects.get(var6);
               }

               if (var9 != null) {
                  Paint var10;
                  if (var9.nonModifyingColorFlag) {
                     var10 = null;
                  } else {
                     var10 = this.defaultPaint;
                  }

                  paintPixelDataSubBlocks(var9, var18, var13.depth, var14.horizontalPosition + var4, var5 + var14.verticalPosition, var10, this.canvas);
               }
            }

            if (var13.fillFlag) {
               if (var13.depth == 3) {
                  var2 = var18.clutEntries8Bit[var13.pixelCode8Bit];
               } else if (var13.depth == 2) {
                  var2 = var18.clutEntries4Bit[var13.pixelCode4Bit];
               } else {
                  var2 = var18.clutEntries2Bit[var13.pixelCode2Bit];
               }

               this.fillRegionPaint.setColor(var2);
               this.canvas.drawRect((float)var4, (float)var5, (float)(var13.width + var4), (float)(var13.height + var5), this.fillRegionPaint);
            }

            var11.add(
               new Cue.Builder()
                  .setBitmap(Bitmap.createBitmap(this.bitmap, var4, var5, var13.width, var13.height))
                  .setPosition((float)var4 / (float)var7.width)
                  .setPositionAnchor(0)
                  .setLine((float)var5 / (float)var7.height, 0)
                  .setLineAnchor(0)
                  .setSize((float)var13.width / (float)var7.width)
                  .setBitmapHeight((float)var13.height / (float)var7.height)
                  .build()
            );
            this.canvas.drawColor(0, Mode.CLEAR);
            this.canvas.restore();
         }

         return Collections.unmodifiableList(var11);
      }
   }

   public void reset() {
      this.subtitleService.reset();
   }

   private static final class ClutDefinition {
      public final int[] clutEntries2Bit;
      public final int[] clutEntries4Bit;
      public final int[] clutEntries8Bit;
      public final int id;

      public ClutDefinition(int var1, int[] var2, int[] var3, int[] var4) {
         this.id = var1;
         this.clutEntries2Bit = var2;
         this.clutEntries4Bit = var3;
         this.clutEntries8Bit = var4;
      }
   }

   private static final class DisplayDefinition {
      public final int height;
      public final int horizontalPositionMaximum;
      public final int horizontalPositionMinimum;
      public final int verticalPositionMaximum;
      public final int verticalPositionMinimum;
      public final int width;

      public DisplayDefinition(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.width = var1;
         this.height = var2;
         this.horizontalPositionMinimum = var3;
         this.horizontalPositionMaximum = var4;
         this.verticalPositionMinimum = var5;
         this.verticalPositionMaximum = var6;
      }
   }

   private static final class ObjectData {
      public final byte[] bottomFieldData;
      public final int id;
      public final boolean nonModifyingColorFlag;
      public final byte[] topFieldData;

      public ObjectData(int var1, boolean var2, byte[] var3, byte[] var4) {
         this.id = var1;
         this.nonModifyingColorFlag = var2;
         this.topFieldData = var3;
         this.bottomFieldData = var4;
      }
   }

   private static final class PageComposition {
      public final SparseArray<DvbParser.PageRegion> regions;
      public final int state;
      public final int timeOutSecs;
      public final int version;

      public PageComposition(int var1, int var2, int var3, SparseArray<DvbParser.PageRegion> var4) {
         this.timeOutSecs = var1;
         this.version = var2;
         this.state = var3;
         this.regions = var4;
      }
   }

   private static final class PageRegion {
      public final int horizontalAddress;
      public final int verticalAddress;

      public PageRegion(int var1, int var2) {
         this.horizontalAddress = var1;
         this.verticalAddress = var2;
      }
   }

   private static final class RegionComposition {
      public final int clutId;
      public final int depth;
      public final boolean fillFlag;
      public final int height;
      public final int id;
      public final int levelOfCompatibility;
      public final int pixelCode2Bit;
      public final int pixelCode4Bit;
      public final int pixelCode8Bit;
      public final SparseArray<DvbParser.RegionObject> regionObjects;
      public final int width;

      public RegionComposition(
         int var1, boolean var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, SparseArray<DvbParser.RegionObject> var11
      ) {
         this.id = var1;
         this.fillFlag = var2;
         this.width = var3;
         this.height = var4;
         this.levelOfCompatibility = var5;
         this.depth = var6;
         this.clutId = var7;
         this.pixelCode8Bit = var8;
         this.pixelCode4Bit = var9;
         this.pixelCode2Bit = var10;
         this.regionObjects = var11;
      }

      public void mergeFrom(DvbParser.RegionComposition var1) {
         SparseArray var3 = var1.regionObjects;

         for (int var2 = 0; var2 < var3.size(); var2++) {
            this.regionObjects.put(var3.keyAt(var2), (DvbParser.RegionObject)var3.valueAt(var2));
         }
      }
   }

   private static final class RegionObject {
      public final int backgroundPixelCode;
      public final int foregroundPixelCode;
      public final int horizontalPosition;
      public final int provider;
      public final int type;
      public final int verticalPosition;

      public RegionObject(int var1, int var2, int var3, int var4, int var5, int var6) {
         this.type = var1;
         this.provider = var2;
         this.horizontalPosition = var3;
         this.verticalPosition = var4;
         this.foregroundPixelCode = var5;
         this.backgroundPixelCode = var6;
      }
   }

   private static final class SubtitleService {
      public final SparseArray<DvbParser.ClutDefinition> ancillaryCluts;
      public final SparseArray<DvbParser.ObjectData> ancillaryObjects;
      public final int ancillaryPageId;
      public final SparseArray<DvbParser.ClutDefinition> cluts;
      public DvbParser.DisplayDefinition displayDefinition;
      public final SparseArray<DvbParser.ObjectData> objects;
      public DvbParser.PageComposition pageComposition;
      public final SparseArray<DvbParser.RegionComposition> regions;
      public final int subtitlePageId;

      public SubtitleService(int var1, int var2) {
         this.subtitlePageId = var1;
         this.ancillaryPageId = var2;
         this.regions = new SparseArray();
         this.cluts = new SparseArray();
         this.objects = new SparseArray();
         this.ancillaryCluts = new SparseArray();
         this.ancillaryObjects = new SparseArray();
      }

      public void reset() {
         this.regions.clear();
         this.cluts.clear();
         this.objects.clear();
         this.ancillaryCluts.clear();
         this.ancillaryObjects.clear();
         this.displayDefinition = null;
         this.pageComposition = null;
      }
   }
}

package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

final class ScriptTagPayloadReader extends TagPayloadReader {
   private static final int AMF_TYPE_BOOLEAN = 1;
   private static final int AMF_TYPE_DATE = 11;
   private static final int AMF_TYPE_ECMA_ARRAY = 8;
   private static final int AMF_TYPE_END_MARKER = 9;
   private static final int AMF_TYPE_NUMBER = 0;
   private static final int AMF_TYPE_OBJECT = 3;
   private static final int AMF_TYPE_STRICT_ARRAY = 10;
   private static final int AMF_TYPE_STRING = 2;
   private static final String KEY_DURATION = "duration";
   private static final String KEY_FILE_POSITIONS = "filepositions";
   private static final String KEY_KEY_FRAMES = "keyframes";
   private static final String KEY_TIMES = "times";
   private static final String NAME_METADATA = "onMetaData";
   private long durationUs = -9223372036854775807L;
   private long[] keyFrameTagPositions;
   private long[] keyFrameTimesUs = new long[0];

   public ScriptTagPayloadReader() {
      super(new DummyTrackOutput());
      this.keyFrameTagPositions = new long[0];
   }

   private static Boolean readAmfBoolean(ParsableByteArray var0) {
      int var1 = var0.readUnsignedByte();
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private static Object readAmfData(ParsableByteArray var0, int var1) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 8) {
                     if (var1 != 10) {
                        return var1 != 11 ? null : readAmfDate(var0);
                     } else {
                        return readAmfStrictArray(var0);
                     }
                  } else {
                     return readAmfEcmaArray(var0);
                  }
               } else {
                  return readAmfObject(var0);
               }
            } else {
               return readAmfString(var0);
            }
         } else {
            return readAmfBoolean(var0);
         }
      } else {
         return readAmfDouble(var0);
      }
   }

   private static Date readAmfDate(ParsableByteArray var0) {
      Date var1 = new Date((long)readAmfDouble(var0).doubleValue());
      var0.skipBytes(2);
      return var1;
   }

   private static Double readAmfDouble(ParsableByteArray var0) {
      return Double.longBitsToDouble(var0.readLong());
   }

   private static HashMap<String, Object> readAmfEcmaArray(ParsableByteArray var0) {
      int var2 = var0.readUnsignedIntToInt();
      HashMap var4 = new HashMap(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         String var5 = readAmfString(var0);
         Object var3 = readAmfData(var0, readAmfType(var0));
         if (var3 != null) {
            var4.put(var5, var3);
         }
      }

      return var4;
   }

   private static HashMap<String, Object> readAmfObject(ParsableByteArray var0) {
      HashMap var2 = new HashMap();

      while (true) {
         String var4 = readAmfString(var0);
         int var1 = readAmfType(var0);
         if (var1 == 9) {
            return var2;
         }

         Object var3 = readAmfData(var0, var1);
         if (var3 != null) {
            var2.put(var4, var3);
         }
      }
   }

   private static ArrayList<Object> readAmfStrictArray(ParsableByteArray var0) {
      int var2 = var0.readUnsignedIntToInt();
      ArrayList var3 = new ArrayList(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         Object var4 = readAmfData(var0, readAmfType(var0));
         if (var4 != null) {
            var3.add(var4);
         }
      }

      return var3;
   }

   private static String readAmfString(ParsableByteArray var0) {
      int var1 = var0.readUnsignedShort();
      int var2 = var0.getPosition();
      var0.skipBytes(var1);
      return new String(var0.getData(), var2, var1);
   }

   private static int readAmfType(ParsableByteArray var0) {
      return var0.readUnsignedByte();
   }

   public long getDurationUs() {
      return this.durationUs;
   }

   public long[] getKeyFrameTagPositions() {
      return this.keyFrameTagPositions;
   }

   public long[] getKeyFrameTimesUs() {
      return this.keyFrameTimesUs;
   }

   @Override
   protected boolean parseHeader(ParsableByteArray var1) {
      return true;
   }

   @Override
   protected boolean parsePayload(ParsableByteArray var1, long var2) {
      if (readAmfType(var1) != 2) {
         return false;
      } else if (!"onMetaData".equals(readAmfString(var1))) {
         return false;
      } else if (var1.bytesLeft() == 0) {
         return false;
      } else if (readAmfType(var1) != 8) {
         return false;
      } else {
         HashMap var11 = readAmfEcmaArray(var1);
         Map var8 = (Map)var11.get("duration");
         if (var8 instanceof Double) {
            double var4 = (Double)var8;
            if (var4 > 0.0) {
               this.durationUs = (long)(var4 * 1000000.0);
            }
         }

         List var12 = (List)var11.get("keyframes");
         if (var12 instanceof Map) {
            var8 = (Map)var12;
            var12 = var8.get("filepositions");
            var8 = (Map)var8.get("times");
            if (var12 instanceof List && var8 instanceof List) {
               var12 = (List)var12;
               List var17 = (List)var8;
               int var7 = var17.size();
               this.keyFrameTimesUs = new long[var7];
               this.keyFrameTagPositions = new long[var7];

               for (int var6 = 0; var6 < var7; var6++) {
                  Object var10 = var12.get(var6);
                  Object var9 = var17.get(var6);
                  if (!(var9 instanceof Double) || !(var10 instanceof Double)) {
                     this.keyFrameTimesUs = new long[0];
                     this.keyFrameTagPositions = new long[0];
                     break;
                  }

                  this.keyFrameTimesUs[var6] = (long)((Double)var9 * 1000000.0);
                  this.keyFrameTagPositions[var6] = ((Double)var10).longValue();
               }
            }
         }

         return false;
      }
   }

   @Override
   public void seek() {
   }
}

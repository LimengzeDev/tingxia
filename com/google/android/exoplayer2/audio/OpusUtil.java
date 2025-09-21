package com.google.android.exoplayer2.audio;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

public class OpusUtil {
   private static final int DEFAULT_SEEK_PRE_ROLL_SAMPLES = 3840;
   private static final int FULL_CODEC_INITIALIZATION_DATA_BUFFER_COUNT = 3;
   public static final int SAMPLE_RATE = 48000;

   private OpusUtil() {
   }

   public static List<byte[]> buildInitializationData(byte[] var0) {
      long var1 = sampleCountToNanoseconds((long)getPreSkipSamples(var0));
      long var3 = sampleCountToNanoseconds(3840L);
      ArrayList var5 = new ArrayList(3);
      var5.add(var0);
      var5.add(buildNativeOrderByteArray(var1));
      var5.add(buildNativeOrderByteArray(var3));
      return var5;
   }

   private static byte[] buildNativeOrderByteArray(long var0) {
      return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(var0).array();
   }

   public static int getChannelCount(byte[] var0) {
      return var0[9] & 0xFF;
   }

   private static int getPreSkipSamples(byte[] var0) {
      byte var1 = var0[11];
      return var0[10] & 0xFF | (var1 & 0xFF) << 8;
   }

   private static long sampleCountToNanoseconds(long var0) {
      return var0 * 1000000000L / 48000L;
   }
}

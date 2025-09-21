package com.google.ar.core;

import android.util.Rational;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.MetadataNotFoundException;

public class ImageMetadata {
   public static final int BLACK_LEVEL_LOCK = 1441792;
   private static final int BLACK_LEVEL_START = 1441792;
   public static final int COLOR_CORRECTION_ABERRATION_MODE = 3;
   public static final int COLOR_CORRECTION_GAINS = 2;
   public static final int COLOR_CORRECTION_MODE = 0;
   private static final int COLOR_CORRECTION_START = 0;
   public static final int COLOR_CORRECTION_TRANSFORM = 1;
   public static final int CONTROL_AE_ANTIBANDING_MODE = 65536;
   public static final int CONTROL_AE_EXPOSURE_COMPENSATION = 65537;
   public static final int CONTROL_AE_LOCK = 65538;
   public static final int CONTROL_AE_MODE = 65539;
   public static final int CONTROL_AE_PRECAPTURE_TRIGGER = 65542;
   public static final int CONTROL_AE_REGIONS = 65540;
   public static final int CONTROL_AE_STATE = 65567;
   public static final int CONTROL_AE_TARGET_FPS_RANGE = 65541;
   public static final int CONTROL_AF_MODE = 65543;
   public static final int CONTROL_AF_REGIONS = 65544;
   public static final int CONTROL_AF_STATE = 65568;
   public static final int CONTROL_AF_TRIGGER = 65545;
   public static final int CONTROL_AWB_LOCK = 65546;
   public static final int CONTROL_AWB_MODE = 65547;
   public static final int CONTROL_AWB_REGIONS = 65548;
   public static final int CONTROL_AWB_STATE = 65570;
   public static final int CONTROL_CAPTURE_INTENT = 65549;
   public static final int CONTROL_EFFECT_MODE = 65550;
   public static final int CONTROL_MODE = 65551;
   public static final int CONTROL_POST_RAW_SENSITIVITY_BOOST = 65576;
   public static final int CONTROL_SCENE_MODE = 65552;
   private static final int CONTROL_START = 65536;
   public static final int CONTROL_VIDEO_STABILIZATION_MODE = 65553;
   private static final int DEPTH_START = 1638400;
   public static final int EDGE_MODE = 196608;
   private static final int EDGE_START = 196608;
   private static final int FLASH_INFO_START = 327680;
   public static final int FLASH_MODE = 262146;
   private static final int FLASH_START = 262144;
   public static final int FLASH_STATE = 262149;
   public static final int HOT_PIXEL_MODE = 393216;
   private static final int HOT_PIXEL_START = 393216;
   private static final int INFO_START = 1376256;
   public static final int JPEG_GPS_COORDINATES = 458752;
   public static final int JPEG_GPS_PROCESSING_METHOD = 458753;
   public static final int JPEG_GPS_TIMESTAMP = 458754;
   public static final int JPEG_ORIENTATION = 458755;
   public static final int JPEG_QUALITY = 458756;
   private static final int JPEG_START = 458752;
   public static final int JPEG_THUMBNAIL_QUALITY = 458757;
   public static final int JPEG_THUMBNAIL_SIZE = 458758;
   public static final int LENS_APERTURE = 524288;
   public static final int LENS_FILTER_DENSITY = 524289;
   public static final int LENS_FOCAL_LENGTH = 524290;
   public static final int LENS_FOCUS_DISTANCE = 524291;
   public static final int LENS_FOCUS_RANGE = 524296;
   private static final int LENS_INFO_START = 589824;
   public static final int LENS_INTRINSIC_CALIBRATION = 524298;
   public static final int LENS_OPTICAL_STABILIZATION_MODE = 524292;
   public static final int LENS_POSE_ROTATION = 524294;
   public static final int LENS_POSE_TRANSLATION = 524295;
   public static final int LENS_RADIAL_DISTORTION = 524299;
   private static final int LENS_START = 524288;
   public static final int LENS_STATE = 524297;
   public static final int NOISE_REDUCTION_MODE = 655360;
   private static final int NOISE_REDUCTION_START = 655360;
   public static final int REQUEST_PIPELINE_DEPTH = 786441;
   private static final int REQUEST_START = 786432;
   public static final int SCALER_CROP_REGION = 851968;
   private static final int SCALER_START = 851968;
   private static final int SECTION_BLACK_LEVEL = 22;
   private static final int SECTION_COLOR_CORRECTION = 0;
   private static final int SECTION_CONTROL = 1;
   private static final int SECTION_DEPTH = 25;
   private static final int SECTION_EDGE = 3;
   private static final int SECTION_FLASH = 4;
   private static final int SECTION_FLASH_INFO = 5;
   private static final int SECTION_HOT_PIXEL = 6;
   private static final int SECTION_INFO = 21;
   private static final int SECTION_JPEG = 7;
   private static final int SECTION_LENS = 8;
   private static final int SECTION_LENS_INFO = 9;
   private static final int SECTION_NOISE_REDUCTION = 10;
   private static final int SECTION_REQUEST = 12;
   private static final int SECTION_SCALER = 13;
   private static final int SECTION_SENSOR = 14;
   private static final int SECTION_SENSOR_INFO = 15;
   private static final int SECTION_SHADING = 16;
   private static final int SECTION_STATISTICS = 17;
   private static final int SECTION_STATISTICS_INFO = 18;
   private static final int SECTION_SYNC = 23;
   private static final int SECTION_TONEMAP = 19;
   public static final int SENSOR_DYNAMIC_BLACK_LEVEL = 917532;
   public static final int SENSOR_DYNAMIC_WHITE_LEVEL = 917533;
   public static final int SENSOR_EXPOSURE_TIME = 917504;
   public static final int SENSOR_FRAME_DURATION = 917505;
   public static final int SENSOR_GREEN_SPLIT = 917526;
   private static final int SENSOR_INFO_START = 983040;
   public static final int SENSOR_NEUTRAL_COLOR_POINT = 917522;
   public static final int SENSOR_NOISE_PROFILE = 917523;
   public static final int SENSOR_ROLLING_SHUTTER_SKEW = 917530;
   public static final int SENSOR_SENSITIVITY = 917506;
   private static final int SENSOR_START = 917504;
   public static final int SENSOR_TEST_PATTERN_DATA = 917527;
   public static final int SENSOR_TEST_PATTERN_MODE = 917528;
   public static final int SENSOR_TIMESTAMP = 917520;
   public static final int SHADING_MODE = 1048576;
   private static final int SHADING_START = 1048576;
   public static final int STATISTICS_FACE_DETECT_MODE = 1114112;
   public static final int STATISTICS_FACE_IDS = 1114116;
   public static final int STATISTICS_FACE_LANDMARKS = 1114117;
   public static final int STATISTICS_FACE_RECTANGLES = 1114118;
   public static final int STATISTICS_FACE_SCORES = 1114119;
   public static final int STATISTICS_HOT_PIXEL_MAP = 1114127;
   public static final int STATISTICS_HOT_PIXEL_MAP_MODE = 1114115;
   private static final int STATISTICS_INFO_START = 1179648;
   public static final int STATISTICS_LENS_SHADING_MAP = 1114123;
   public static final int STATISTICS_LENS_SHADING_MAP_MODE = 1114128;
   public static final int STATISTICS_SCENE_FLICKER = 1114126;
   private static final int STATISTICS_START = 1114112;
   public static final int SYNC_FRAME_NUMBER = 1507328;
   private static final int SYNC_START = 1507328;
   private static final String TAG = "ARCore-ImageMetadata";
   public static final int TONEMAP_CURVE_BLUE = 1245184;
   public static final int TONEMAP_CURVE_GREEN = 1245185;
   public static final int TONEMAP_CURVE_RED = 1245186;
   public static final int TONEMAP_GAMMA = 1245190;
   public static final int TONEMAP_MODE = 1245187;
   public static final int TONEMAP_PRESET_CURVE = 1245191;
   private static final int TONEMAP_START = 1245184;
   private static final int TYPE_BYTE = 0;
   private static final int TYPE_DOUBLE = 4;
   private static final int TYPE_FLOAT = 2;
   private static final int TYPE_INT = 1;
   private static final int TYPE_LONG = 3;
   private static final int TYPE_RATIONAL = 5;
   private final long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;
   private final n sketchEntry;

   protected ImageMetadata() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
      this.sketchEntry = null;
   }

   ImageMetadata(long var1, Session var3) {
      this.session = var3;
      this.nativeHandle = var1;
      this.nativeSymbolTableHandle = var3.nativeSymbolTableHandle;
      this.sketchEntry = new n();
   }

   private void getMetdataEntry(int var1, n var2) {
      long var3 = this.nativeGetMetadataEntry(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      var2.a = var3;
      if (var3 != 0L) {
         var2.b = this.nativeGetMetadataEntryValueType(this.session.nativeWrapperHandle, var3);
         var2.c = this.nativeGetMetadataEntryValueCount(this.session.nativeWrapperHandle, var2.a);
      } else {
         throw new IllegalArgumentException(String.format("Invalid ImageMetadata key: %1$d", var1));
      }
   }

   private native void nativeDestroyMetadataEntry(long var1, long var3);

   private native long[] nativeGetAllKeys(long var1, long var3);

   private native byte[] nativeGetByteArrayFromMetadataEntry(long var1, long var3);

   private native byte nativeGetByteFromMetadataEntry(long var1, long var3);

   private native double[] nativeGetDoubleArrayFromMetadataEntry(long var1, long var3);

   private native double nativeGetDoubleFromMetadataEntry(long var1, long var3);

   private native float[] nativeGetFloatArrayFromMetadataEntry(long var1, long var3);

   private native float nativeGetFloatFromMetadataEntry(long var1, long var3);

   private native int[] nativeGetIntArrayFromMetadataEntry(long var1, long var3);

   private native int nativeGetIntFromMetadataEntry(long var1, long var3);

   private native long[] nativeGetLongArrayFromMetadataEntry(long var1, long var3);

   private native long nativeGetLongFromMetadataEntry(long var1, long var3);

   private native long nativeGetMetadataEntry(long var1, long var3, int var5);

   private native int nativeGetMetadataEntryValueCount(long var1, long var3);

   private native int nativeGetMetadataEntryValueType(long var1, long var3);

   private native Rational[] nativeGetRationalArrayFromMetadataEntry(long var1, long var3);

   private native Rational nativeGetRationalFromMetadataEntry(long var1, long var3);

   static native void nativeLoadSymbols();

   private static native void nativeReleaseImageMetadata(long var0, long var2);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeReleaseImageMetadata(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public byte getByte(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var3 = this.sketchEntry;
      if (var3.b == 0 && var3.c == 1) {
         byte var2 = this.nativeGetByteFromMetadataEntry(this.session.nativeWrapperHandle, var3.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var2;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public byte[] getByteArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 0) {
         byte[] var3 = this.nativeGetByteArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public double getDouble(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var4 = this.sketchEntry;
      if (var4.b == 4 && var4.c == 1) {
         double var2 = this.nativeGetDoubleFromMetadataEntry(this.session.nativeWrapperHandle, var4.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var2;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public double[] getDoubleArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 4) {
         double[] var3 = this.nativeGetDoubleArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public float getFloat(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var3 = this.sketchEntry;
      if (var3.b == 2 && var3.c == 1) {
         float var2 = this.nativeGetFloatFromMetadataEntry(this.session.nativeWrapperHandle, var3.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var2;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public float[] getFloatArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 2) {
         float[] var3 = this.nativeGetFloatArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public int getInt(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 1 && var2.c == 1) {
         var1 = this.nativeGetIntFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var1;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public int[] getIntArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 1) {
         int[] var3 = this.nativeGetIntArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public long[] getKeys() {
      long[] var1 = this.nativeGetAllKeys(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var1 != null) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ImageMetadata.getKeys().");
      }
   }

   public long getLong(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var4 = this.sketchEntry;
      if (var4.b == 3 && var4.c == 1) {
         long var2 = this.nativeGetLongFromMetadataEntry(this.session.nativeWrapperHandle, var4.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var2;
      } else {
         throw new IllegalArgumentException(
            String.format("Wrong return type for ImageMetadata key: %1$d, type: %2$d, count: %3$d.", var1, this.sketchEntry.b, this.sketchEntry.c)
         );
      }
   }

   public long[] getLongArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 3) {
         long[] var3 = this.nativeGetLongArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public Rational getRational(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 5 && var2.c == 1) {
         Rational var3 = this.nativeGetRationalFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }

   public Rational[] getRationalArray(int var1) throws MetadataNotFoundException {
      this.getMetdataEntry(var1, this.sketchEntry);
      n var2 = this.sketchEntry;
      if (var2.b == 5) {
         Rational[] var3 = this.nativeGetRationalArrayFromMetadataEntry(this.session.nativeWrapperHandle, var2.a);
         this.nativeDestroyMetadataEntry(this.session.nativeWrapperHandle, this.sketchEntry.a);
         return var3;
      } else {
         throw new IllegalArgumentException(String.format("Wrong return type for ImageMetadata key: %1$d.", var1));
      }
   }
}

package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.os.Build;
import android.os.Build.VERSION;
import android.util.Log;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

public final class HardwareConfigState {
   public static final boolean BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED;
   private static final File FD_SIZE_LIST;
   public static final boolean HARDWARE_BITMAPS_SUPPORTED;
   private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_O = 700;
   private static final int MAXIMUM_FDS_FOR_HARDWARE_CONFIGS_P = 20000;
   private static final int MINIMUM_DECODES_BETWEEN_FD_CHECKS = 50;
   static final int MIN_HARDWARE_DIMENSION_O = 128;
   private static final int MIN_HARDWARE_DIMENSION_P = 0;
   public static final int NO_MAX_FD_COUNT = -1;
   private static final String TAG = "HardwareConfig";
   private static volatile HardwareConfigState instance;
   private static volatile int manualOverrideMaxFdCount;
   private int decodesSinceLastFdCheck;
   private boolean isFdSizeBelowHardwareLimit = true;
   private final AtomicBoolean isHardwareConfigAllowedByAppState = new AtomicBoolean(false);
   private final boolean isHardwareConfigAllowedByDeviceModel = isHardwareConfigAllowedByDeviceModel();
   private final int minHardwareDimension;
   private final int sdkBasedMaxFdCount;

   static {
      int var0 = VERSION.SDK_INT;
      boolean var2 = true;
      boolean var1;
      if (var0 < 29) {
         var1 = true;
      } else {
         var1 = false;
      }

      BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED = var1;
      if (VERSION.SDK_INT >= 26) {
         var1 = var2;
      } else {
         var1 = false;
      }

      HARDWARE_BITMAPS_SUPPORTED = var1;
      FD_SIZE_LIST = new File("/proc/self/fd");
      manualOverrideMaxFdCount = -1;
   }

   HardwareConfigState() {
      if (VERSION.SDK_INT >= 28) {
         this.sdkBasedMaxFdCount = 20000;
         this.minHardwareDimension = 0;
      } else {
         this.sdkBasedMaxFdCount = 700;
         this.minHardwareDimension = 128;
      }
   }

   private boolean areHardwareBitmapsBlockedByAppState() {
      boolean var1;
      if (BLOCK_HARDWARE_BITMAPS_WHEN_GL_CONTEXT_MIGHT_NOT_BE_INITIALIZED && !this.isHardwareConfigAllowedByAppState.get()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static HardwareConfigState getInstance() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
      // 03: ifnonnull 27
      // 06: ldc com/bumptech/glide/load/resource/bitmap/HardwareConfigState
      // 08: astore 0
      // 09: aload 0
      // 0a: monitorenter
      // 0b: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
      // 0e: ifnonnull 1d
      // 11: new com/bumptech/glide/load/resource/bitmap/HardwareConfigState
      // 14: astore 1
      // 15: aload 1
      // 16: invokespecial com/bumptech/glide/load/resource/bitmap/HardwareConfigState.<init> ()V
      // 19: aload 1
      // 1a: putstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
      // 1d: aload 0
      // 1e: monitorexit
      // 1f: goto 27
      // 22: astore 1
      // 23: aload 0
      // 24: monitorexit
      // 25: aload 1
      // 26: athrow
      // 27: getstatic com/bumptech/glide/load/resource/bitmap/HardwareConfigState.instance Lcom/bumptech/glide/load/resource/bitmap/HardwareConfigState;
      // 2a: areturn
   }

   private int getMaxFdCount() {
      int var1;
      if (manualOverrideMaxFdCount != -1) {
         var1 = manualOverrideMaxFdCount;
      } else {
         var1 = this.sdkBasedMaxFdCount;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean isFdSizeBelowHardwareLimit() {
      synchronized (this){} // $VF: monitorenter 

      boolean var50;
      label241: {
         Throwable var10000;
         label245: {
            int var1;
            try {
               var1 = this.decodesSinceLastFdCheck;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var10001 = false;
               break label245;
            }

            var50 = true;
            var1++;

            try {
               this.decodesSinceLastFdCheck = var1;
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var52 = false;
               break label245;
            }

            if (var1 >= 50) {
               long var2;
               try {
                  this.decodesSinceLastFdCheck = 0;
                  var1 = FD_SIZE_LIST.list().length;
                  var2 = (long)this.getMaxFdCount();
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var53 = false;
                  break label245;
               }

               if ((long)var1 >= var2) {
                  var50 = false;
               }

               try {
                  this.isFdSizeBelowHardwareLimit = var50;
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var54 = false;
                  break label245;
               }

               if (!var50) {
                  try {
                     if (Log.isLoggable("Downsampler", 5)) {
                        StringBuilder var5 = new StringBuilder();
                        var5.append("Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors ");
                        var5.append(var1);
                        var5.append(", limit ");
                        var5.append(var2);
                        Log.w("Downsampler", var5.toString());
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     boolean var55 = false;
                     break label245;
                  }
               }
            }

            label222:
            try {
               var50 = this.isFdSizeBelowHardwareLimit;
               break label241;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var56 = false;
               break label222;
            }
         }

         Throwable var51 = var10000;
         // $VF: monitorexit
         throw var51;
      }

      // $VF: monitorexit
      return var50;
   }

   private static boolean isHardwareConfigAllowedByDeviceModel() {
      boolean var0;
      if (!isHardwareConfigDisallowedByB112551574() && !isHardwareConfigDisallowedByB147430447()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean isHardwareConfigDisallowedByB112551574() {
      if (VERSION.SDK_INT != 26) {
         return false;
      } else {
         for (String var1 : Arrays.asList(
            "SC-04J",
            "SM-N935",
            "SM-J720",
            "SM-G570F",
            "SM-G570M",
            "SM-G960",
            "SM-G965",
            "SM-G935",
            "SM-G930",
            "SM-A520",
            "SM-A720F",
            "moto e5",
            "moto e5 play",
            "moto e5 plus",
            "moto e5 cruise",
            "moto g(6) forge",
            "moto g(6) play"
         )) {
            if (Build.MODEL.startsWith(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean isHardwareConfigDisallowedByB147430447() {
      return VERSION.SDK_INT != 27
         ? false
         : Arrays.asList(
               "LG-M250",
               "LG-M320",
               "LG-Q710AL",
               "LG-Q710PL",
               "LGM-K121K",
               "LGM-K121L",
               "LGM-K121S",
               "LGM-X320K",
               "LGM-X320L",
               "LGM-X320S",
               "LGM-X401L",
               "LGM-X401S",
               "LM-Q610.FG",
               "LM-Q610.FGN",
               "LM-Q617.FG",
               "LM-Q617.FGN",
               "LM-Q710.FG",
               "LM-Q710.FGN",
               "LM-X220PM",
               "LM-X220QMA",
               "LM-X410PM"
            )
            .contains(Build.MODEL);
   }

   public boolean areHardwareBitmapsBlocked() {
      Util.assertMainThread();
      return this.isHardwareConfigAllowedByAppState.get() ^ true;
   }

   public void blockHardwareBitmaps() {
      Util.assertMainThread();
      this.isHardwareConfigAllowedByAppState.set(false);
   }

   public boolean isHardwareConfigAllowed(int var1, int var2, boolean var3, boolean var4) {
      if (!var3) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by caller");
         }

         return false;
      } else if (!this.isHardwareConfigAllowedByDeviceModel) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by device model");
         }

         return false;
      } else if (!HARDWARE_BITMAPS_SUPPORTED) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by sdk");
         }

         return false;
      } else if (this.areHardwareBitmapsBlockedByAppState()) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed by app state");
         }

         return false;
      } else if (var4) {
         if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
         }

         return false;
      } else {
         int var5 = this.minHardwareDimension;
         if (var1 < var5) {
            if (Log.isLoggable("HardwareConfig", 2)) {
               Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }

            return false;
         } else if (var2 < var5) {
            if (Log.isLoggable("HardwareConfig", 2)) {
               Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }

            return false;
         } else if (!this.isFdSizeBelowHardwareLimit()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
               Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
            }

            return false;
         } else {
            return true;
         }
      }
   }

   boolean setHardwareConfigIfAllowed(int var1, int var2, Options var3, boolean var4, boolean var5) {
      var4 = this.isHardwareConfigAllowed(var1, var2, var4, var5);
      if (var4) {
         var3.inPreferredConfig = Config.HARDWARE;
         var3.inMutable = false;
      }

      return var4;
   }

   public void unblockHardwareBitmaps() {
      Util.assertMainThread();
      this.isHardwareConfigAllowedByAppState.set(true);
   }
}

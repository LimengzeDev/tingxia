package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.os.Build.VERSION;
import androidx.core.util.Preconditions;
import java.util.Iterator;

class GpsStatusWrapper extends GnssStatusCompat {
   private static final int BEIDOU_PRN_COUNT = 35;
   private static final int BEIDOU_PRN_OFFSET = 200;
   private static final int GLONASS_PRN_COUNT = 24;
   private static final int GLONASS_PRN_OFFSET = 64;
   private static final int GPS_PRN_COUNT = 32;
   private static final int GPS_PRN_OFFSET = 0;
   private static final int QZSS_SVID_MAX = 200;
   private static final int QZSS_SVID_MIN = 193;
   private static final int SBAS_PRN_MAX = 64;
   private static final int SBAS_PRN_MIN = 33;
   private static final int SBAS_PRN_OFFSET = -87;
   private Iterator<GpsSatellite> mCachedIterator;
   private int mCachedIteratorPosition;
   private GpsSatellite mCachedSatellite;
   private int mCachedSatelliteCount;
   private final GpsStatus mWrapped;

   GpsStatusWrapper(GpsStatus var1) {
      var1 = Preconditions.checkNotNull(var1);
      this.mWrapped = var1;
      this.mCachedSatelliteCount = -1;
      this.mCachedIterator = var1.getSatellites().iterator();
      this.mCachedIteratorPosition = -1;
      this.mCachedSatellite = null;
   }

   private static int getConstellationFromPrn(int var0) {
      if (var0 > 0 && var0 <= 32) {
         return 1;
      } else if (var0 >= 33 && var0 <= 64) {
         return 2;
      } else if (var0 > 64 && var0 <= 88) {
         return 3;
      } else if (var0 > 200 && var0 <= 235) {
         return 5;
      } else {
         return var0 >= 193 && var0 <= 200 ? 4 : 0;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private GpsSatellite getSatellite(int var1) {
      GpsStatus var3 = this.mWrapped;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label314: {
         try {
            if (var1 < this.mCachedIteratorPosition) {
               this.mCachedIterator = this.mWrapped.getSatellites().iterator();
               this.mCachedIteratorPosition = -1;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            boolean var10001 = false;
            break label314;
         }

         while (true) {
            int var2;
            try {
               var2 = this.mCachedIteratorPosition;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var48 = false;
               break;
            }

            label301:
            if (var2 < var1) {
               try {
                  this.mCachedIteratorPosition = var2 + 1;
                  if (!this.mCachedIterator.hasNext()) {
                     this.mCachedSatellite = null;
                     break label301;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var49 = false;
                  break;
               }

               try {
                  this.mCachedSatellite = this.mCachedIterator.next();
                  continue;
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var50 = false;
                  break;
               }
            }

            try {
               GpsSatellite var47 = this.mCachedSatellite;
               // $VF: monitorexit
               return Preconditions.checkNotNull(var47);
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var51 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var4 = var10000;

         try {
            // $VF: monitorexit
            throw var4;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var52 = false;
            continue;
         }
      }
   }

   private static int getSvidFromPrn(int var0) {
      int var1 = getConstellationFromPrn(var0);
      if (var1 != 2) {
         if (var1 != 3) {
            if (var1 == 5) {
               var0 -= 200;
            }
         } else {
            var0 -= 64;
         }
      } else {
         var0 += 87;
      }

      return var0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof GpsStatusWrapper)) {
         return false;
      } else {
         var1 = var1;
         return this.mWrapped.equals(var1.mWrapped);
      }
   }

   @Override
   public float getAzimuthDegrees(int var1) {
      return this.getSatellite(var1).getAzimuth();
   }

   @Override
   public float getBasebandCn0DbHz(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public float getCarrierFrequencyHz(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public float getCn0DbHz(int var1) {
      return this.getSatellite(var1).getSnr();
   }

   @Override
   public int getConstellationType(int var1) {
      return VERSION.SDK_INT < 24 ? 1 : getConstellationFromPrn(this.getSatellite(var1).getPrn());
   }

   @Override
   public float getElevationDegrees(int var1) {
      return this.getSatellite(var1).getElevation();
   }

   @Override
   public int getSatelliteCount() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield androidx/core/location/GpsStatusWrapper.mWrapped Landroid/location/GpsStatus;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 0b: bipush -1
      // 0c: if_icmpne 47
      // 0f: aload 0
      // 10: getfield androidx/core/location/GpsStatusWrapper.mWrapped Landroid/location/GpsStatus;
      // 13: invokevirtual android/location/GpsStatus.getSatellites ()Ljava/lang/Iterable;
      // 16: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 1b: astore 3
      // 1c: aload 3
      // 1d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 22: ifeq 3d
      // 25: aload 3
      // 26: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2b: checkcast android/location/GpsSatellite
      // 2e: astore 4
      // 30: aload 0
      // 31: aload 0
      // 32: getfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 35: bipush 1
      // 36: iadd
      // 37: putfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 3a: goto 1c
      // 3d: aload 0
      // 3e: aload 0
      // 3f: getfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 42: bipush 1
      // 43: iadd
      // 44: putfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 47: aload 0
      // 48: getfield androidx/core/location/GpsStatusWrapper.mCachedSatelliteCount I
      // 4b: istore 1
      // 4c: aload 2
      // 4d: monitorexit
      // 4e: iload 1
      // 4f: ireturn
      // 50: astore 3
      // 51: aload 2
      // 52: monitorexit
      // 53: aload 3
      // 54: athrow
   }

   @Override
   public int getSvid(int var1) {
      return VERSION.SDK_INT < 24 ? this.getSatellite(var1).getPrn() : getSvidFromPrn(this.getSatellite(var1).getPrn());
   }

   @Override
   public boolean hasAlmanacData(int var1) {
      return this.getSatellite(var1).hasAlmanac();
   }

   @Override
   public boolean hasBasebandCn0DbHz(int var1) {
      return false;
   }

   @Override
   public boolean hasCarrierFrequencyHz(int var1) {
      return false;
   }

   @Override
   public boolean hasEphemerisData(int var1) {
      return this.getSatellite(var1).hasEphemeris();
   }

   @Override
   public int hashCode() {
      return this.mWrapped.hashCode();
   }

   @Override
   public boolean usedInFix(int var1) {
      return this.getSatellite(var1).usedInFix();
   }
}

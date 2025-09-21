package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class Point extends TrackableBase {
   protected Point() {
      super(0L, null);
   }

   Point(long var1, Session var3) {
      super(var1, var3);
   }

   private native int nativeGetOrientationMode(long var1, long var3);

   private native Pose nativeGetPose(long var1, long var3);

   public Point.OrientationMode getOrientationMode() {
      return Point.OrientationMode.forNumber(this.nativeGetOrientationMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Pose getPose() {
      return this.nativeGetPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public static enum OrientationMode {
      ESTIMATED_SURFACE_NORMAL(1),
      INITIALIZED_TO_IDENTITY(0);

      private static final Point.OrientationMode[] $VALUES = $values();
      private final int nativeCode;

      private OrientationMode(int var3) {
         this.nativeCode = var3;
      }

      static Point.OrientationMode forNumber(int var0) {
         for (Point.OrientationMode var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(69);
         var5.append("Unexpected value for native Point Orientation Mode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}

package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;
import java.nio.FloatBuffer;

public class Plane extends TrackableBase {
   protected Plane() {
      super(0L, null);
   }

   Plane(long var1, Session var3) {
      super(var1, var3);
   }

   private native long nativeAcquireSubsumedBy(long var1, long var3);

   private native Pose nativeGetCenterPose(long var1, long var3);

   private native float nativeGetExtentX(long var1, long var3);

   private native float nativeGetExtentZ(long var1, long var3);

   private native float[] nativeGetPolygon(long var1, long var3);

   private native int nativeGetType(long var1, long var3);

   private native boolean nativeIsPoseInExtents(long var1, long var3, Pose var5);

   private native boolean nativeIsPoseInPolygon(long var1, long var3, Pose var5);

   public Pose getCenterPose() {
      return this.nativeGetCenterPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public float getExtentX() {
      return this.nativeGetExtentX(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public float getExtentZ() {
      return this.nativeGetExtentZ(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public FloatBuffer getPolygon() {
      return FloatBuffer.wrap(this.nativeGetPolygon(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Plane getSubsumedBy() {
      long var1 = this.nativeAcquireSubsumedBy(this.session.nativeWrapperHandle, this.nativeHandle);
      return var1 == 0L ? null : new Plane(var1, this.session);
   }

   public Plane.Type getType() {
      return Plane.Type.forNumber(this.nativeGetType(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public boolean isPoseInExtents(Pose var1) {
      return this.nativeIsPoseInExtents(this.session.nativeWrapperHandle, this.nativeHandle, var1);
   }

   public boolean isPoseInPolygon(Pose var1) {
      return this.nativeIsPoseInPolygon(this.session.nativeWrapperHandle, this.nativeHandle, var1);
   }

   public static enum Type {
      HORIZONTAL_DOWNWARD_FACING(1),
      HORIZONTAL_UPWARD_FACING(0),
      VERTICAL(2);

      private static final Plane.Type[] $VALUES = $values();
      final int nativeCode;

      private Type(int var3) {
         this.nativeCode = var3;
      }

      static Plane.Type forNumber(int var0) {
         for (Plane.Type var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(57);
         var5.append("Unexpected value for native Plane.Type, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}

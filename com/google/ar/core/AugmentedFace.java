package com.google.ar.core;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;

public class AugmentedFace extends TrackableBase {
   private static final String TAG = "ARCore-AugmentedFace";
   private FloatBuffer normalsBuffer;
   private FloatBuffer textureCoordinatesBuffer;
   private ShortBuffer triangleIndicesBuffer;
   private FloatBuffer verticesBuffer;

   protected AugmentedFace() {
      super(0L, null);
   }

   AugmentedFace(long var1, Session var3) {
      super(var1, var3);
      this.populateMeshData();
   }

   private native Pose nativeGetCenterPose(long var1, long var3);

   private native ByteBuffer nativeGetMeshNormalsByteBuffer(long var1, long var3);

   private native ByteBuffer nativeGetMeshTextureCoordinatesByteBuffer(long var1, long var3);

   private native ByteBuffer nativeGetMeshTriangleIndicesByteBuffer(long var1, long var3);

   private native ByteBuffer nativeGetMeshVerticesByteBuffer(long var1, long var3);

   private native Pose nativeGetRegionPose(long var1, long var3, int var5);

   public Pose getCenterPose() {
      return this.nativeGetCenterPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public FloatBuffer getMeshNormals() {
      return this.normalsBuffer;
   }

   public FloatBuffer getMeshTextureCoordinates() {
      return this.textureCoordinatesBuffer;
   }

   public ShortBuffer getMeshTriangleIndices() {
      return this.triangleIndicesBuffer;
   }

   public FloatBuffer getMeshVertices() {
      return this.verticesBuffer;
   }

   public Pose getRegionPose(AugmentedFace.RegionType var1) {
      return this.nativeGetRegionPose(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
   }

   void populateMeshData() {
      this.verticesBuffer = Session.directByteBufferOrDefault(this.nativeGetMeshVerticesByteBuffer(this.session.nativeWrapperHandle, this.nativeHandle))
         .asFloatBuffer();
      this.normalsBuffer = Session.directByteBufferOrDefault(this.nativeGetMeshNormalsByteBuffer(this.session.nativeWrapperHandle, this.nativeHandle))
         .asFloatBuffer();
      this.textureCoordinatesBuffer = Session.directByteBufferOrDefault(
            this.nativeGetMeshTextureCoordinatesByteBuffer(this.session.nativeWrapperHandle, this.nativeHandle)
         )
         .asFloatBuffer();
      this.triangleIndicesBuffer = Session.directByteBufferOrDefault(
            this.nativeGetMeshTriangleIndicesByteBuffer(this.session.nativeWrapperHandle, this.nativeHandle)
         )
         .asShortBuffer();
   }

   public static enum RegionType {
      FOREHEAD_LEFT(1),
      FOREHEAD_RIGHT(2),
      NOSE_TIP(0);

      private static final AugmentedFace.RegionType[] $VALUES = $values();
      final int nativeCode;

      private RegionType(int var3) {
         this.nativeCode = var3;
      }
   }
}

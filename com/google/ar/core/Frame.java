package com.google.ar.core;

import android.media.Image;
import android.view.MotionEvent;
import com.google.ar.core.exceptions.NotYetAvailableException;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Frame {
   static final ArrayList<Anchor> ANCHORS_EMPTY_LIST = new ArrayList<>();
   static final ArrayList<Plane> PLANES_EMPTY_LIST = new ArrayList<>();
   private static final String TAG = "ARCore-Frame";
   private LightEstimate lightEstimate;
   long nativeHandle;
   final long nativeSymbolTableHandle;
   final Session session;

   protected Frame() {
      this.nativeHandle = 0L;
      this.session = null;
      this.nativeSymbolTableHandle = 0L;
   }

   Frame(Session var1) {
      this(var1, nativeCreateFrame(var1.nativeWrapperHandle));
   }

   Frame(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private List<HitResult> convertNativeHitResultsToList(long[] var1) {
      int var3 = var1.length;
      ArrayList var5 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         HitResult var4 = new HitResult(var1[var2], this.session);
         if (var4.getTrackable() != null) {
            var5.add(var4);
         }
      }

      return Collections.unmodifiableList(var5);
   }

   private native long nativeAcquireCameraImage(long var1, long var3);

   private native long nativeAcquireDepthImage(long var1, long var3);

   private native long nativeAcquireImageMetadata(long var1, long var3);

   private native long nativeAcquireRawDepthConfidenceImage(long var1, long var3);

   private native long nativeAcquireRawDepthImage(long var1, long var3);

   private native long[] nativeAcquireTrackData(long var1, long var3, byte[] var5);

   private native long[] nativeAcquireUpdatedAnchors(long var1, long var3);

   private static native long nativeCreateFrame(long var0);

   private static native void nativeDestroyFrame(long var0, long var2);

   private native long nativeGetAndroidCameraTimestamp(long var1, long var3);

   private native Pose nativeGetAndroidSensorPose(long var1, long var3);

   private native int nativeGetCameraTextureName(long var1, long var3);

   private native void nativeGetLightEstimate(long var1, long var3, long var5);

   private native long nativeGetTimestamp(long var1, long var3);

   private native boolean nativeHasDisplayGeometryChanged(long var1, long var3);

   private native void nativeRecordTrackData(long var1, long var3, byte[] var5, byte[] var6);

   private native void nativeTransformCoordinates2dFloatArrayOrBuffer(long var1, long var3, int var5, Object var6, int var7, Object var8);

   private native void nativeTransformDisplayUvCoords(long var1, long var3, FloatBuffer var5, FloatBuffer var6);

   public Image acquireCameraImage() throws NotYetAvailableException {
      long var1 = this.nativeAcquireCameraImage(this.session.nativeWrapperHandle, this.nativeHandle);
      return new ArImage(this.session, var1);
   }

   public Image acquireDepthImage() throws NotYetAvailableException {
      long var1 = this.nativeAcquireDepthImage(this.session.nativeWrapperHandle, this.nativeHandle);
      return new ArImage(this.session, var1);
   }

   public PointCloud acquirePointCloud() {
      long var1 = this.nativeAcquirePointCloud(this.session.nativeWrapperHandle, this.nativeHandle);
      return new PointCloud(this.session, var1);
   }

   public Image acquireRawDepthConfidenceImage() throws NotYetAvailableException {
      long var1 = this.nativeAcquireRawDepthConfidenceImage(this.session.nativeWrapperHandle, this.nativeHandle);
      return new ArImage(this.session, var1);
   }

   public Image acquireRawDepthImage() throws NotYetAvailableException {
      long var1 = this.nativeAcquireRawDepthImage(this.session.nativeWrapperHandle, this.nativeHandle);
      return new ArImage(this.session, var1);
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyFrame(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   public long getAndroidCameraTimestamp() {
      return this.nativeGetAndroidCameraTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Pose getAndroidSensorPose() {
      return this.nativeGetAndroidSensorPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Camera getCamera() {
      return new Camera(this.session, this);
   }

   public int getCameraTextureName() {
      return this.nativeGetCameraTextureName(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public ImageMetadata getImageMetadata() throws NotYetAvailableException {
      return new ImageMetadata(this.nativeAcquireImageMetadata(this.session.nativeWrapperHandle, this.nativeHandle), this.session);
   }

   public LightEstimate getLightEstimate() {
      if (this.lightEstimate == null) {
         this.lightEstimate = new LightEstimate(this.session);
      }

      this.nativeGetLightEstimate(this.session.nativeWrapperHandle, this.nativeHandle, this.lightEstimate.nativeHandle);
      return this.lightEstimate;
   }

   public long getTimestamp() {
      return this.nativeGetTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Collection<Anchor> getUpdatedAnchors() {
      Session var1 = this.session;
      return var1.convertNativeAnchorsToCollection(this.nativeAcquireUpdatedAnchors(var1.nativeWrapperHandle, this.nativeHandle));
   }

   public Collection<TrackData> getUpdatedTrackData(UUID var1) {
      ByteBuffer var2 = ByteBuffer.wrap(new byte[16]);
      var2.putLong(var1.getMostSignificantBits());
      var2.putLong(var1.getLeastSignificantBits());
      Session var3 = this.session;
      return var3.convertNativeTrackDataToCollection(this.nativeAcquireTrackData(var3.nativeWrapperHandle, this.nativeHandle, var2.array()));
   }

   public <T extends Trackable> Collection<T> getUpdatedTrackables(Class<T> var1) {
      af var2 = af.a(var1);
      if (var2 == af.b) {
         return Collections.emptyList();
      } else {
         long[] var3 = this.nativeAcquireUpdatedTrackables(this.session.nativeWrapperHandle, this.nativeHandle, var2.i);
         return this.session.convertNativeTrackablesToCollection(var1, var3);
      }
   }

   public boolean hasDisplayGeometryChanged() {
      return this.nativeHasDisplayGeometryChanged(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public List<HitResult> hitTest(float var1, float var2) {
      return this.convertNativeHitResultsToList(this.nativeHitTest(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2));
   }

   public List<HitResult> hitTest(MotionEvent var1) {
      return this.hitTest(var1.getX(), var1.getY());
   }

   public List<HitResult> hitTest(float[] var1, int var2, float[] var3, int var4) {
      return this.convertNativeHitResultsToList(this.nativeHitTestRay(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2, var3, var4));
   }

   public List<HitResult> hitTestInstantPlacement(float var1, float var2, float var3) {
      return this.convertNativeHitResultsToList(this.nativeHitTestInstantPlacement(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2, var3));
   }

   native long nativeAcquirePointCloud(long var1, long var3);

   native long[] nativeAcquireUpdatedTrackables(long var1, long var3, int var5);

   native long[] nativeHitTest(long var1, long var3, float var5, float var6);

   native long[] nativeHitTestInstantPlacement(long var1, long var3, float var5, float var6, float var7);

   native long[] nativeHitTestRay(long var1, long var3, float[] var5, int var6, float[] var7, int var8);

   public void recordTrackData(UUID var1, ByteBuffer var2) {
      ByteBuffer var3 = ByteBuffer.wrap(new byte[16]);
      var3.putLong(var1.getMostSignificantBits());
      var3.putLong(var1.getLeastSignificantBits());
      if (var2.hasArray() && var2.arrayOffset() == 0) {
         this.nativeRecordTrackData(this.session.nativeWrapperHandle, this.nativeHandle, var3.array(), var2.array());
      } else {
         byte[] var4 = new byte[var2.remaining()];
         var2.get(var4);
         this.nativeRecordTrackData(this.session.nativeWrapperHandle, this.nativeHandle, var3.array(), var4);
      }
   }

   public void transformCoordinates2d(Coordinates2d var1, FloatBuffer var2, Coordinates2d var3, FloatBuffer var4) {
      this.nativeTransformCoordinates2dFloatArrayOrBuffer(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode, var2, var3.nativeCode, var4);
   }

   public void transformCoordinates2d(Coordinates2d var1, float[] var2, Coordinates2d var3, float[] var4) {
      this.nativeTransformCoordinates2dFloatArrayOrBuffer(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode, var2, var3.nativeCode, var4);
   }

   @Deprecated
   public void transformDisplayUvCoords(FloatBuffer var1, FloatBuffer var2) {
      if (var1.isDirect() && var2.isDirect()) {
         this.nativeTransformDisplayUvCoords(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
      } else {
         throw new IllegalArgumentException("transformDisplayUvCoords currently requires direct buffers.");
      }
   }
}

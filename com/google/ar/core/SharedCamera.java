package com.google.ar.core;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraCaptureSession.CaptureCallback;
import android.hardware.camera2.CameraDevice.StateCallback;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.ArrayList;
import java.util.List;

public class SharedCamera {
   private static final String TAG = "ArSdk-SharedCamera";
   private boolean cameraSharedWithAr;
   private final Session session;
   private Handler sharedCameraHandler;
   private final aj sharedCameraInfo = new aj(null);

   SharedCamera(Session var1) {
      this.cameraSharedWithAr = false;
      HandlerThread var2 = new HandlerThread("SharedCameraHandlerThread");
      var2.start();
      this.sharedCameraHandler = new Handler(var2.getLooper());
      this.session = var1;
   }

   private void close() {
      this.sharedCameraHandler.removeCallbacksAndMessages(null);
      this.sharedCameraHandler.getLooper().quit();
      this.sharedCameraHandler = null;
   }

   private ImageReader getCpuImageReader() {
      return this.nativeSharedCameraGetImageReader(this.session.nativeWrapperHandle, this.sharedCameraInfo.b());
   }

   private ImageReader getCpuImageReaderMotionTracking() {
      return this.nativeSharedCameraGetImageReaderMotionTracking(this.session.nativeWrapperHandle, this.sharedCameraInfo.b());
   }

   private Surface getGpuSurface() {
      return this.nativeSharedCameraGetSurface(this.session.nativeWrapperHandle, this.sharedCameraInfo.b());
   }

   private SurfaceTexture getGpuSurfaceTexture() {
      return this.nativeSharedCameraGetSurfaceTexture(this.session.nativeWrapperHandle, this.sharedCameraInfo.b());
   }

   private native void nativeSharedCameraCaptureSessionActive(long var1, CameraCaptureSession var3);

   private native void nativeSharedCameraCaptureSessionClosed(long var1, CameraCaptureSession var3);

   private native void nativeSharedCameraCaptureSessionConfigureFailed(long var1, CameraCaptureSession var3);

   private native void nativeSharedCameraCaptureSessionConfigured(long var1, CameraCaptureSession var3);

   private native void nativeSharedCameraCaptureSessionReady(long var1, CameraCaptureSession var3);

   private native ImageReader nativeSharedCameraGetImageReader(long var1, CameraDevice var3);

   private native ImageReader nativeSharedCameraGetImageReaderMotionTracking(long var1, CameraDevice var3);

   private native Surface nativeSharedCameraGetSurface(long var1, CameraDevice var3);

   private native SurfaceTexture nativeSharedCameraGetSurfaceTexture(long var1, CameraDevice var3);

   private native void nativeSharedCameraOnClosed(long var1, CameraDevice var3);

   private native void nativeSharedCameraOnDisconnected(long var1, CameraDevice var3);

   private native void nativeSharedCameraOnOpened(long var1, CameraDevice var3);

   private native void nativeSharedCameraSetAppSurfaces(long var1, String var3, List<Surface> var4);

   private native void nativeSharedCameraSetCaptureCallback(long var1, CaptureCallback var3, Handler var4);

   private void onCaptureSessionActive(CameraCaptureSession var1) {
      this.nativeSharedCameraCaptureSessionActive(this.session.nativeWrapperHandle, var1);
   }

   private void onCaptureSessionClosed(CameraCaptureSession var1) {
      this.nativeSharedCameraCaptureSessionClosed(this.session.nativeWrapperHandle, var1);
   }

   private void onCaptureSessionConfigureFailed(CameraCaptureSession var1) {
      this.nativeSharedCameraCaptureSessionConfigureFailed(this.session.nativeWrapperHandle, var1);
   }

   private void onCaptureSessionConfigured(CameraCaptureSession var1) {
      this.nativeSharedCameraCaptureSessionConfigured(this.session.nativeWrapperHandle, var1);
   }

   private void onCaptureSessionReady(CameraCaptureSession var1) {
      this.nativeSharedCameraCaptureSessionReady(this.session.nativeWrapperHandle, var1);
   }

   private void onDeviceClosed(CameraDevice var1) {
      this.nativeSharedCameraOnClosed(this.session.nativeWrapperHandle, var1);
      this.cameraSharedWithAr = false;
   }

   private void onDeviceDisconnected(CameraDevice var1) {
      this.nativeSharedCameraOnDisconnected(this.session.nativeWrapperHandle, var1);
      this.cameraSharedWithAr = false;
      this.sharedCameraInfo.d(null);
   }

   private void onDeviceOpened(CameraDevice var1) {
      this.sharedCameraInfo.d(var1);
      this.cameraSharedWithAr = true;
      this.nativeSharedCameraOnOpened(this.session.nativeWrapperHandle, var1);
   }

   private void setDummyListenerToAvoidImageBufferStarvation() {
      this.setDummyOnImageAvailableListener(this.getCpuImageReader());
      this.setDummyOnImageAvailableListener(this.getCpuImageReaderMotionTracking());
   }

   private void setDummyOnImageAvailableListener(ImageReader var1) {
      if (var1 != null) {
         var1.setOnImageAvailableListener(SharedCamera$$ExternalSyntheticLambda0.INSTANCE, this.sharedCameraHandler);
      }
   }

   public StateCallback createARDeviceStateCallback(StateCallback var1, Handler var2) {
      return new ah(this, var2, var1);
   }

   public android.hardware.camera2.CameraCaptureSession.StateCallback createARSessionStateCallback(
      android.hardware.camera2.CameraCaptureSession.StateCallback var1, Handler var2
   ) {
      return new ai(this, var2, var1);
   }

   public List<Surface> getArCoreSurfaces() {
      ArrayList var1 = new ArrayList();
      var1.add(this.sharedCameraInfo.c());
      ImageReader var2 = this.getCpuImageReaderMotionTracking();
      if (var2 != null) {
         var1.add(var2.getSurface());
      }

      var1.add(this.getCpuImageReader().getSurface());
      return var1;
   }

   public SurfaceTexture getSurfaceTexture() {
      return this.sharedCameraInfo.a();
   }

   void pause() {
      if (this.sharedCameraInfo.b() != null) {
         this.setDummyListenerToAvoidImageBufferStarvation();
      }
   }

   public void setAppSurfaces(String var1, List<Surface> var2) {
      this.sharedCameraInfo.e(var1, var2);
      this.nativeSharedCameraSetAppSurfaces(this.session.nativeWrapperHandle, var1, var2);
   }

   public void setCaptureCallback(CaptureCallback var1, Handler var2) {
      this.nativeSharedCameraSetCaptureCallback(this.session.nativeWrapperHandle, var1, var2);
   }
}

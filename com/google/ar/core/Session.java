package com.google.ar.core;

import android.content.Context;
import android.net.Uri;
import android.os.Build.VERSION;
import com.google.ar.core.exceptions.CameraNotAvailableException;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.PlaybackFailedException;
import com.google.ar.core.exceptions.RecordingFailedException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class Session {
   private static final String TAG = "ARCore-Session";
   final m faceCache = new m();
   final long nativeSymbolTableHandle;
   long nativeWrapperHandle;
   private SharedCamera sharedCamera = null;

   protected Session() {
      this.nativeWrapperHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   Session(long var1) {
      this.nativeWrapperHandle = var1;
      this.nativeSymbolTableHandle = this.nativeGetSymbolTable(var1);
   }

   public Session(Context var1) throws UnavailableArcoreNotInstalledException, UnavailableApkTooOldException, UnavailableSdkTooOldException, UnavailableDeviceNotCompatibleException {
      this(var1, EnumSet.noneOf(Session.Feature.class));
   }

   public Session(Context var1, Set<Session.Feature> var2) throws UnavailableArcoreNotInstalledException, UnavailableApkTooOldException, UnavailableSdkTooOldException, UnavailableDeviceNotCompatibleException, IllegalArgumentException {
      System.loadLibrary("arcore_sdk_jni");
      int[] var6 = new int[var2.size() + 1];
      Iterator var7 = var2.iterator();

      int var3;
      for (var3 = 0; var7.hasNext(); var3++) {
         var6[var3] = ((Session.Feature)var7.next()).nativeCode;
      }

      var6[var3] = 0;
      long var4 = nativeCreateSessionAndWrapperWithFeatures(var1, var6);
      this.nativeWrapperHandle = var4;
      this.nativeSymbolTableHandle = this.nativeGetSymbolTable(var4);
      if (var2.contains(Session.Feature.SHARED_CAMERA)) {
         this.sharedCamera = new SharedCamera(this);
      }

      loadDynamicSymbolsAfterSessionCreate();
   }

   @Deprecated
   public static Session createForSharedCamera(Context var0) throws UnavailableArcoreNotInstalledException, UnavailableApkTooOldException, UnavailableSdkTooOldException, UnavailableDeviceNotCompatibleException {
      return new Session(var0, EnumSet.of(Session.Feature.SHARED_CAMERA));
   }

   static ByteBuffer directByteBufferOrDefault(ByteBuffer var0) {
      return var0 == null ? ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder()) : var0.order(ByteOrder.nativeOrder());
   }

   static void loadDynamicSymbolsAfterSessionCreate() {
      if (VERSION.SDK_INT >= 24) {
         ArImage.nativeLoadSymbols();
         ImageMetadata.nativeLoadSymbols();
      }
   }

   private native long[] nativeAcquireAllAnchors(long var1);

   private native int nativeCheckModuleAvailability(long var1, int var3);

   private native void nativeCloseSession(long var1);

   private native void nativeConfigure(long var1, long var3);

   private native long nativeCreateAnchor(long var1, Pose var3);

   private static native long nativeCreateSessionAndWrapperWithFeatures(Context var0, int[] var1) throws UnavailableArcoreNotInstalledException, UnavailableApkTooOldException, UnavailableSdkTooOldException, UnavailableDeviceNotCompatibleException;

   static native long nativeCreateSessionWrapperFromHandle(long var0, long var2);

   private native int nativeEstimateFeatureMapQualityForHosting(long var1, Pose var3);

   private native long nativeGetCameraConfig(long var1);

   private native void nativeGetConfig(long var1, long var3);

   private native int nativeGetPlaybackStatus(long var1);

   private native void nativeGetRandomAccessStats(long var1, long var3);

   private native int nativeGetRecordingStatus(long var1);

   private native long[] nativeGetSupportedCameraConfigs(long var1);

   private native long[] nativeGetSupportedCameraConfigsWithFilter(long var1, long var3);

   private native long nativeGetSymbolTable(long var1);

   private native long nativeHostCloudAnchor(long var1, long var3);

   private native long nativeHostCloudAnchorWithTtl(long var1, long var3, int var5);

   private native boolean nativeIsSupported(long var1, long var3);

   private native void nativePause(long var1);

   private native void nativeRequestModuleInstallDeferred(long var1, int[] var3);

   private native void nativeRequestModuleInstallImmediate(long var1, int[] var3);

   private native long nativeResolveCloudAnchor(long var1, String var3);

   private native void nativeResume(long var1);

   private native int nativeSetCameraConfig(long var1, long var3);

   private native void nativeSetCameraTextureName(long var1, int var3);

   private native void nativeSetCameraTextureNames(long var1, int[] var3);

   private native void nativeSetDisplayGeometry(long var1, int var3, int var4, int var5);

   private native void nativeSetPlaybackDataset(long var1, String var3);

   private native void nativeSetPlaybackDatasetUri(long var1, String var3);

   private native void nativeStartRecording(long var1, long var3);

   private native void nativeStopRecording(long var1);

   private native void nativeUpdate(long var1, long var3);

   private void pauseSharedCameraIfInUse() {
      SharedCamera var1 = this.sharedCamera;
      if (var1 != null) {
         var1.pause();
      }
   }

   static void throwExceptionFromArStatus(int var0) throws Exception {
      throwExceptionFromArStatus(null, var0, null, null);
   }

   static void throwExceptionFromArStatus(String var0, int var1, String[] var2, int[] var3) throws Exception {
      ae[] var7 = ae.values();
      int var6 = var7.length;
      byte var5 = 0;

      for (int var4 = 0; var4 < var6; var4++) {
         ae var8 = var7[var4];
         if (var8.E == var1) {
            Class var9 = var8.F;
            if (var9 == null) {
               return;
            }

            label58: {
               if (var2 != null && var3 != null) {
                  var1 = var2.length;
                  var4 = var1;
                  if (var1 == var3.length) {
                     break label58;
                  }
               }

               var4 = 0;
            }

            String var19 = var8.G;
            if (var19 == null && var0 == null) {
               throw (Exception)var9.getConstructor().newInstance();
            }

            if (var19 != null) {
               if (var0 == null) {
                  var0 = var19;
               } else {
                  String var20 = String.valueOf(var19);
                  var0 = String.valueOf(var0);
                  if (var0.length() != 0) {
                     var0 = var20.concat(var0);
                  } else {
                     var0 = new String(var20);
                  }
               }
            }

            Exception var21 = (Exception)var8.F.getConstructor(String.class).newInstance(var0);
            StackTraceElement[] var22 = var21.getStackTrace();
            StackTraceElement[] var11 = new StackTraceElement[var22.length + var4];

            for (var1 = 0; var1 < var4; var1++) {
               var11[var1] = new StackTraceElement("ARCore", "native", var2[var1], var3[var1]);
            }

            var6 = var22.length;
            var4 = var1;

            for (int var15 = var5; var15 < var6; var15++) {
               var11[var4] = var22[var15];
               var4++;
            }

            var21.setStackTrace(var11);
            throw var21;
         }
      }

      StringBuilder var12 = new StringBuilder(34);
      var12.append("Unexpected error code: ");
      var12.append(var1);
      throw new FatalException(var12.toString());
   }

   public void close() {
      this.nativeCloseSession(this.nativeWrapperHandle);
   }

   public void configure(Config var1) {
      this.nativeConfigure(this.nativeWrapperHandle, var1.nativeHandle);
   }

   Collection<Anchor> convertNativeAnchorsToCollection(long[] var1) {
      int var3 = var1.length;
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add(new Anchor(var1[var2], this));
      }

      return Collections.unmodifiableList(var4);
   }

   List<CameraConfig> convertNativeCameraConfigsToCollection(long[] var1) {
      int var3 = var1.length;
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add(new CameraConfig(this, var1[var2]));
      }

      return Collections.unmodifiableList(var4);
   }

   Collection<TrackData> convertNativeTrackDataToCollection(long[] var1) {
      int var3 = var1.length;
      ArrayList var4 = new ArrayList(var3);

      for (int var2 = 0; var2 < var3; var2++) {
         var4.add(new TrackData(var1[var2], this));
      }

      return Collections.unmodifiableList(var4);
   }

   <T extends Trackable> Collection<T> convertNativeTrackablesToCollection(Class<T> var1, long[] var2) {
      int var4 = var2.length;
      ArrayList var6 = new ArrayList(var4);

      for (int var3 = 0; var3 < var4; var3++) {
         Trackable var5 = this.createTrackable(var2[var3]);
         if (var5 != null) {
            var6.add((Trackable)var1.cast(var5));
         }
      }

      return Collections.unmodifiableList(var6);
   }

   public Anchor createAnchor(Pose var1) {
      return new Anchor(this.nativeCreateAnchor(this.nativeWrapperHandle, var1), this);
   }

   Trackable createTrackable(long param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/ar/core/Session.nativeWrapperHandle J
      // 04: lload 1
      // 05: invokestatic com/google/ar/core/TrackableBase.internalGetType (JJ)I
      // 08: istore 5
      // 0a: invokestatic com/google/ar/core/af.values ()[Lcom/google/ar/core/af;
      // 0d: astore 8
      // 0f: aload 8
      // 11: arraylength
      // 12: istore 4
      // 14: bipush 0
      // 15: istore 3
      // 16: aconst_null
      // 17: astore 6
      // 19: iload 3
      // 1a: iload 4
      // 1c: if_icmpge 38
      // 1f: aload 8
      // 21: iload 3
      // 22: aaload
      // 23: astore 7
      // 25: aload 7
      // 27: getfield com/google/ar/core/af.i I
      // 2a: iload 5
      // 2c: if_icmpne 32
      // 2f: goto 3b
      // 32: iinc 3 1
      // 35: goto 16
      // 38: aconst_null
      // 39: astore 7
      // 3b: aload 7
      // 3d: ifnonnull 4a
      // 40: aload 0
      // 41: getfield com/google/ar/core/Session.nativeSymbolTableHandle J
      // 44: lload 1
      // 45: invokestatic com/google/ar/core/TrackableBase.internalReleaseNativeHandle (JJ)V
      // 48: aconst_null
      // 49: areturn
      // 4a: aload 7
      // 4c: invokevirtual java/lang/Enum.ordinal ()I
      // 4f: tableswitch 45 0 7 128 128 117 103 89 75 61 47
      // 7c: aconst_null
      // 7d: athrow
      // 7e: new com/google/ar/core/InstantPlacementPoint
      // 81: dup
      // 82: lload 1
      // 83: aload 0
      // 84: invokespecial com/google/ar/core/InstantPlacementPoint.<init> (JLcom/google/ar/core/Session;)V
      // 87: astore 6
      // 89: goto cf
      // 8c: new com/google/ar/core/DepthPoint
      // 8f: dup
      // 90: lload 1
      // 91: aload 0
      // 92: invokespecial com/google/ar/core/DepthPoint.<init> (JLcom/google/ar/core/Session;)V
      // 95: astore 6
      // 97: goto cf
      // 9a: aload 0
      // 9b: getfield com/google/ar/core/Session.faceCache Lcom/google/ar/core/m;
      // 9e: lload 1
      // 9f: aload 0
      // a0: invokevirtual com/google/ar/core/m.a (JLcom/google/ar/core/Session;)Lcom/google/ar/core/AugmentedFace;
      // a3: astore 6
      // a5: goto cf
      // a8: new com/google/ar/core/AugmentedImage
      // ab: dup
      // ac: lload 1
      // ad: aload 0
      // ae: invokespecial com/google/ar/core/AugmentedImage.<init> (JLcom/google/ar/core/Session;)V
      // b1: astore 6
      // b3: goto cf
      // b6: new com/google/ar/core/Point
      // b9: dup
      // ba: lload 1
      // bb: aload 0
      // bc: invokespecial com/google/ar/core/Point.<init> (JLcom/google/ar/core/Session;)V
      // bf: astore 6
      // c1: goto cf
      // c4: new com/google/ar/core/Plane
      // c7: dup
      // c8: lload 1
      // c9: aload 0
      // ca: invokespecial com/google/ar/core/Plane.<init> (JLcom/google/ar/core/Session;)V
      // cd: astore 6
      // cf: aload 6
      // d1: areturn
   }

   public Session.FeatureMapQuality estimateFeatureMapQualityForHosting(Pose var1) {
      return Session.FeatureMapQuality.forNumber(this.nativeEstimateFeatureMapQualityForHosting(this.nativeWrapperHandle, var1));
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeWrapperHandle;
      if (var1 != 0L) {
         this.nativeDestroySessionWrapper(var1);
         this.nativeWrapperHandle = 0L;
      }

      super.finalize();
   }

   public Collection<Anchor> getAllAnchors() {
      return this.convertNativeAnchorsToCollection(this.nativeAcquireAllAnchors(this.nativeWrapperHandle));
   }

   public <T extends Trackable> Collection<T> getAllTrackables(Class<T> var1) {
      af var2 = af.a(var1);
      return (Collection<T>)(var2 == af.b
         ? Collections.emptyList()
         : this.convertNativeTrackablesToCollection(var1, this.nativeAcquireAllTrackables(this.nativeWrapperHandle, var2.i)));
   }

   public CameraConfig getCameraConfig() {
      return new CameraConfig(this, this.nativeGetCameraConfig(this.nativeWrapperHandle));
   }

   public Config getConfig() {
      Config var1 = new Config(this);
      this.getConfig(var1);
      return var1;
   }

   public void getConfig(Config var1) {
      this.nativeGetConfig(this.nativeWrapperHandle, var1.nativeHandle);
   }

   public PlaybackStatus getPlaybackStatus() {
      return PlaybackStatus.forNumber(this.nativeGetPlaybackStatus(this.nativeWrapperHandle));
   }

   public RecordingStatus getRecordingStatus() {
      return RecordingStatus.forNumber(this.nativeGetRecordingStatus(this.nativeWrapperHandle));
   }

   public SharedCamera getSharedCamera() {
      SharedCamera var1 = this.sharedCamera;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException(
            "Shared camera is not in use, please create session using new Session(context, EnumSet.of(Session.Feature.SHARED_CAMERA))."
         );
      }
   }

   @Deprecated
   public List<CameraConfig> getSupportedCameraConfigs() {
      return this.convertNativeCameraConfigsToCollection(this.nativeGetSupportedCameraConfigs(this.nativeWrapperHandle));
   }

   public List<CameraConfig> getSupportedCameraConfigs(CameraConfigFilter var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         long[] var5 = this.nativeGetSupportedCameraConfigsWithFilter(this.nativeWrapperHandle, var1.nativeHandle);
         int var3 = var5.length;
         ArrayList var4 = new ArrayList(var3);

         for (int var2 = 0; var2 < var3; var2++) {
            var4.add(new CameraConfig(this, var5[var2]));
         }

         return Collections.unmodifiableList(var4);
      }
   }

   public Anchor hostCloudAnchor(Anchor var1) {
      return new Anchor(this.nativeHostCloudAnchor(this.nativeWrapperHandle, var1.nativeHandle), this);
   }

   public Anchor hostCloudAnchorWithTtl(Anchor var1, int var2) {
      return new Anchor(this.nativeHostCloudAnchorWithTtl(this.nativeWrapperHandle, var1.nativeHandle, var2), this);
   }

   public boolean isDepthModeSupported(Config.DepthMode var1) {
      return this.nativeIsDepthModeSupported(this.nativeWrapperHandle, var1.nativeCode);
   }

   boolean isSharedCameraUsed() {
      return this.sharedCamera != null;
   }

   @Deprecated
   public boolean isSupported(Config var1) {
      return this.nativeIsSupported(this.nativeWrapperHandle, var1.nativeHandle);
   }

   native long[] nativeAcquireAllTrackables(long var1, int var3);

   native void nativeDestroySessionWrapper(long var1);

   native long nativeGetSessionNativeHandle(long var1);

   native boolean nativeIsDepthModeSupported(long var1, int var3);

   native long nativeReleaseSessionOwnership(long var1);

   public void pause() {
      this.pauseSharedCameraIfInUse();
      this.nativePause(this.nativeWrapperHandle);
   }

   public Anchor resolveCloudAnchor(String var1) {
      return new Anchor(this.nativeResolveCloudAnchor(this.nativeWrapperHandle, var1), this);
   }

   public void resume() throws CameraNotAvailableException {
      this.nativeResume(this.nativeWrapperHandle);
   }

   public void setCameraConfig(CameraConfig var1) {
      this.nativeSetCameraConfig(this.nativeWrapperHandle, var1.nativeHandle);
   }

   public void setCameraTextureName(int var1) {
      this.nativeSetCameraTextureName(this.nativeWrapperHandle, var1);
   }

   public void setCameraTextureNames(int[] var1) {
      if (var1 != null && var1.length != 0) {
         this.nativeSetCameraTextureNames(this.nativeWrapperHandle, var1);
      } else {
         throw new IllegalArgumentException("textureIds must be an array with at least 1 entry.");
      }
   }

   public void setDisplayGeometry(int var1, int var2, int var3) {
      this.nativeSetDisplayGeometry(this.nativeWrapperHandle, var1, var2, var3);
   }

   @Deprecated
   public void setPlaybackDataset(String var1) throws PlaybackFailedException {
      this.nativeSetPlaybackDataset(this.nativeWrapperHandle, var1);
   }

   public void setPlaybackDatasetUri(Uri var1) throws PlaybackFailedException {
      this.nativeSetPlaybackDatasetUri(this.nativeWrapperHandle, var1.toString());
   }

   public void startRecording(RecordingConfig var1) throws RecordingFailedException {
      if (var1 != null) {
         this.nativeStartRecording(this.nativeWrapperHandle, var1.nativeHandle);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void stopRecording() throws RecordingFailedException {
      this.nativeStopRecording(this.nativeWrapperHandle);
   }

   public Frame update() throws CameraNotAvailableException {
      Frame var1 = new Frame(this);
      this.nativeUpdate(this.nativeWrapperHandle, var1.nativeHandle);
      return var1;
   }

   public static enum Feature {
      @Deprecated
      FRONT_CAMERA(1),
      SHARED_CAMERA(1000);

      private static final Session.Feature[] $VALUES = $values();
      final int nativeCode;

      private Feature(int var3) {
         this.nativeCode = var3;
      }
   }

   public static enum FeatureMapQuality {
      GOOD(2),
      INSUFFICIENT(0),
      SUFFICIENT(1);

      private static final Session.FeatureMapQuality[] $VALUES = $values();
      final int nativeCode;

      private FeatureMapQuality(int var3) {
         this.nativeCode = var3;
      }

      static Session.FeatureMapQuality forNumber(int var0) {
         for (Session.FeatureMapQuality var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(64);
         var5.append("Unexpected value for native FeatureMapQuality, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}

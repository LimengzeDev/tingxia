package com.google.ar.core;

import android.net.Uri;

public class RecordingConfig {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected RecordingConfig() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   public RecordingConfig(Session var1) {
      this.session = var1;
      this.nativeHandle = nativeCreateRecordingConfig(var1.nativeWrapperHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private native void nativeAddTrack(long var1, long var3, long var5);

   private static native long nativeCreateRecordingConfig(long var0);

   private static native void nativeDestroyRecordingConfig(long var0, long var2);

   private native boolean nativeGetAutoStopOnPause(long var1, long var3);

   private native String nativeGetMp4DatasetFilePath(long var1, long var3);

   private native String nativeGetMp4DatasetUri(long var1, long var3);

   private native int nativeGetRecordingRotation(long var1, long var3);

   private native void nativeSetAutoStopOnPause(long var1, long var3, boolean var5);

   private native void nativeSetMp4DatasetFilePath(long var1, long var3, String var5);

   private native void nativeSetMp4DatasetUri(long var1, long var3, String var5);

   private native void nativeSetRecordingRotation(long var1, long var3, int var5);

   public RecordingConfig addTrack(Track var1) {
      this.nativeAddTrack(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeHandle);
      return this;
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyRecordingConfig(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   public boolean getAutoStopOnPause() {
      return this.nativeGetAutoStopOnPause(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   @Deprecated
   public String getMp4DatasetFilePath() {
      return this.nativeGetMp4DatasetFilePath(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Uri getMp4DatasetUri() {
      String var1 = this.nativeGetMp4DatasetUri(this.session.nativeWrapperHandle, this.nativeHandle);
      return var1 == null ? null : Uri.parse(var1);
   }

   public int getRecordingRotation() {
      return this.nativeGetRecordingRotation(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public RecordingConfig setAutoStopOnPause(boolean var1) {
      this.nativeSetAutoStopOnPause(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return this;
   }

   @Deprecated
   public RecordingConfig setMp4DatasetFilePath(String var1) {
      this.nativeSetMp4DatasetFilePath(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return this;
   }

   public RecordingConfig setMp4DatasetUri(Uri var1) {
      this.nativeSetMp4DatasetUri(this.session.nativeWrapperHandle, this.nativeHandle, var1.toString());
      return this;
   }

   public RecordingConfig setRecordingRotation(int var1) {
      this.nativeSetRecordingRotation(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return this;
   }
}

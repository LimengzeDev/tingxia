package com.google.ar.core;

import java.nio.ByteBuffer;

public class TrackData {
   long nativeHandle;
   final long nativeSymbolTableHandle;
   private final Session session;

   TrackData(long var1, Session var3) {
      this.session = var3;
      this.nativeHandle = var1;
      this.nativeSymbolTableHandle = var3.nativeSymbolTableHandle;
   }

   private native ByteBuffer nativeGetData(long var1, long var3);

   private native long nativeGetFrameTimestamp(long var1, long var3);

   private static native void nativeReleaseTrackData(long var0, long var2);

   private void release() {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeReleaseTrackData(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }
   }

   public void close() {
      this.release();
   }

   @Override
   protected void finalize() throws Throwable {
      this.release();
      super.finalize();
   }

   public ByteBuffer getData() {
      return this.nativeGetData(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public long getFrameTimestamp() {
      return this.nativeGetFrameTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
   }
}

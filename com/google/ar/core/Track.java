package com.google.ar.core;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.UUID;

public class Track {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected Track() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   public Track(Session var1) {
      this.session = var1;
      this.nativeHandle = nativeCreateTrack(var1.nativeWrapperHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private static native long nativeCreateTrack(long var0);

   private static native void nativeDestroyTrack(long var0, long var2);

   private native void nativeSetId(long var1, long var3, byte[] var5);

   private native void nativeSetMetadata(long var1, long var3, byte[] var5);

   private native void nativeSetMimeType(long var1, long var3, String var5);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyTrack(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   public Track setId(UUID var1) {
      ByteBuffer var2 = ByteBuffer.wrap(new byte[16]);
      var2.putLong(var1.getMostSignificantBits());
      var2.putLong(var1.getLeastSignificantBits());
      this.nativeSetId(this.session.nativeWrapperHandle, this.nativeHandle, var2.array());
      return this;
   }

   public Track setMetadata(ByteBuffer var1) {
      ((Buffer)var1).position(0);
      byte[] var2 = new byte[var1.remaining()];
      var1.get(var2);
      this.nativeSetMetadata(this.session.nativeWrapperHandle, this.nativeHandle, var2);
      return this;
   }

   public Track setMimeType(String var1) {
      this.nativeSetMimeType(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return this;
   }
}

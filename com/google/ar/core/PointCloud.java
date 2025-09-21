package com.google.ar.core;

import com.google.ar.core.exceptions.DeadlineExceededException;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

public class PointCloud implements Closeable {
   private long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected PointCloud() {
      this.nativeHandle = 0L;
      this.session = null;
      this.nativeSymbolTableHandle = 0L;
   }

   PointCloud(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private native ByteBuffer nativeGetData(long var1, long var3);

   private native ByteBuffer nativeGetIds(long var1, long var3);

   private native long nativeGetTimestamp(long var1, long var3);

   private native void nativeReleasePointCloud(long var1, long var3);

   @Override
   public void close() {
      this.release();
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         this.nativeReleasePointCloud(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public IntBuffer getIds() {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         return Session.directByteBufferOrDefault(this.nativeGetIds(this.session.nativeWrapperHandle, var1)).asIntBuffer();
      } else {
         throw new DeadlineExceededException();
      }
   }

   public FloatBuffer getPoints() {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         return Session.directByteBufferOrDefault(this.nativeGetData(this.session.nativeWrapperHandle, var1)).asFloatBuffer();
      } else {
         throw new DeadlineExceededException();
      }
   }

   public long getTimestamp() {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         return this.nativeGetTimestamp(this.session.nativeWrapperHandle, var1);
      } else {
         throw new DeadlineExceededException();
      }
   }

   public void release() {
      this.nativeReleasePointCloud(this.nativeSymbolTableHandle, this.nativeHandle);
      this.nativeHandle = 0L;
   }
}

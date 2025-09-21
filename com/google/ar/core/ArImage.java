package com.google.ar.core;

import android.graphics.Rect;
import com.google.ar.core.exceptions.FatalException;
import java.nio.ByteBuffer;

public class ArImage extends com.google.ar.core.dependencies.b {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   ArImage(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private native void nativeClose(long var1, long var3);

   private native ByteBuffer nativeGetBuffer(long var1, long var3, int var5);

   private native int nativeGetFormat(long var1, long var3);

   private native int nativeGetHeight(long var1, long var3);

   private native int nativeGetNumberOfPlanes(long var1, long var3);

   private native int nativeGetPixelStride(long var1, long var3, int var5);

   private native int nativeGetRowStride(long var1, long var3, int var5);

   private native long nativeGetTimestamp(long var1, long var3);

   private native int nativeGetWidth(long var1, long var3);

   static native void nativeLoadSymbols();

   public void close() {
      this.nativeClose(this.nativeSymbolTableHandle, this.nativeHandle);
      this.nativeHandle = 0L;
   }

   public Rect getCropRect() {
      return new Rect(0, 0, this.getWidth(), this.getHeight());
   }

   public int getFormat() {
      int var1 = this.nativeGetFormat(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var1 != -1) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.getFormat().");
      }
   }

   public int getHeight() {
      int var1 = this.nativeGetHeight(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var1 != -1) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.getHeight().");
      }
   }

   public android.media.Image.Plane[] getPlanes() {
      int var2 = this.nativeGetNumberOfPlanes(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var2 == -1) {
         throw new FatalException("Unknown error in ArImage.getPlanes().");
      } else {
         k[] var3 = new k[var2];

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1] = new k(this, this.nativeHandle, var1);
         }

         return var3;
      }
   }

   public long getTimestamp() {
      long var1 = this.nativeGetTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var1 != -1L) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.getTimestamp().");
      }
   }

   public int getWidth() {
      int var1 = this.nativeGetWidth(this.session.nativeWrapperHandle, this.nativeHandle);
      if (var1 != -1) {
         return var1;
      } else {
         throw new FatalException("Unknown error in ArImage.getWidth().");
      }
   }

   public void setCropRect(Rect var1) {
      throw new UnsupportedOperationException("This is a read-only image.");
   }

   public void setTimestamp(long var1) {
      throw new UnsupportedOperationException("This is a read-only image.");
   }
}
